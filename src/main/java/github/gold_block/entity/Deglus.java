package github.gold_block.entity;

import github.gold_block.Config;
import github.gold_block.entity.ai.DeglusCastGoal;
import github.gold_block.entity.ai.DeglusSummonGoal;
import github.gold_block.registry.ModEntities;
import github.gold_block.registry.ModItems;
import github.gold_block.registry.ModTags;
import github.gold_block.twilightlootr.impl.BossChestHandler;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.CaveSpider;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.event.EventHooks;
import twilightforest.config.TFConfig;
import twilightforest.init.TFEntities;

/**
 * 荒芜法师（Deglus）：荒野法师庭院的 Boss。
 *
 * <p>对齐 Twilight Dusk 原项目 {@code entity/Deglus}：320 点生命、绿血条、两阶段。
 * 一阶段远程施法并召唤随从；血量过半进入二阶段，拔剑近战、召唤上限降低并周期性
 * 随机传送。1.20.1 → 1.21.1 的改动集中在同步数据初始化、
 * {@code EventHooks#onFinalizeSpawn}、{@code TFConfig#bossDropChests}
 * 与 4 参 {@code finalizeSpawn}；1.21.1 已移除 {@code MobType}，
 * 亡灵分类改由 {@code #minecraft:undead} 实体标签声明。</p>
 */
public class Deglus extends Monster {
    public static final String SUMMON_TAG = "TwilightDuskSummon";

    private static final EntityDataAccessor<Boolean> PHASE_TWO =
            SynchedEntityData.defineId(Deglus.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> CAST_TICKS =
            SynchedEntityData.defineId(Deglus.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> SUMMON_TICKS =
            SynchedEntityData.defineId(Deglus.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> SPELL_TICKS =
            SynchedEntityData.defineId(Deglus.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> MELEE_TICKS =
            SynchedEntityData.defineId(Deglus.class, EntityDataSerializers.INT);

    private static final int MELEE_WINDUP_TICKS = 5;
    private static final double MELEE_STRIKE_REACH_SQR = 9.0D;

    private static final ResourceKey<LootTable> CHEST_LOOT =
            ResourceKey.create(Registries.LOOT_TABLE, TwilightDuskId("entities/deglus"));

    @Nullable
    private LivingEntity pendingMeleeTarget;
    private int pendingMeleeTicks;

    private final ServerBossEvent bossEvent = new ServerBossEvent(this.getDisplayName(),
            BossEvent.BossBarColor.GREEN, BossEvent.BossBarOverlay.NOTCHED_10);

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();
    public final AnimationState summonAnimationState = new AnimationState();
    public final AnimationState spellAnimationState = new AnimationState();
    public final AnimationState meleeAnimationState = new AnimationState();

    public int castCooldown;
    public int summonCooldown;

    public Deglus(EntityType<? extends Deglus> type, Level level) {
        super(type, level);
        this.xpReward = 60;
        this.setPersistenceRequired();
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(Config.deglusMaxHealth());
        this.setHealth(this.getMaxHealth());
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(Config.deglusAttackDamage());
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 320.0D)
                .add(Attributes.ARMOR, 6.0D)
                .add(Attributes.ATTACK_DAMAGE, 8.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.28D)
                .add(Attributes.FOLLOW_RANGE, 40.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6D);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(PHASE_TWO, false);
        builder.define(CAST_TICKS, 0);
        builder.define(SUMMON_TICKS, 0);
        builder.define(SPELL_TICKS, 0);
        builder.define(MELEE_TICKS, 0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new DeglusSummonGoal(this));
        this.goalSelector.addGoal(2, new DeglusCastGoal(this));
        this.goalSelector.addGoal(3, new PhaseTwoMeleeGoal(this));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 16.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(9, new WaterAvoidingRandomStrollGoal(this, 0.6D));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    public boolean isPhaseTwo() {
        return this.entityData.get(PHASE_TWO);
    }

    public boolean isCasting() {
        return this.entityData.get(CAST_TICKS) > 0;
    }

    public boolean isSummoning() {
        return this.entityData.get(SUMMON_TICKS) > 0;
    }

    public void setCastTicks(int ticks) {
        this.entityData.set(CAST_TICKS, ticks);
    }

    public void setSummonTicks(int ticks) {
        this.entityData.set(SUMMON_TICKS, ticks);
    }

    public void setSpellTicks(int ticks) {
        this.entityData.set(SPELL_TICKS, ticks);
    }

    public void setMeleeTicks(int ticks) {
        this.entityData.set(MELEE_TICKS, ticks);
    }

    public void beginMeleeWindup(LivingEntity target) {
        this.swing(InteractionHand.MAIN_HAND);
        this.pendingMeleeTarget = target;
        this.pendingMeleeTicks = MELEE_WINDUP_TICKS;
    }

    @Override
    public void swing(InteractionHand hand) {
        super.swing(hand);
        if (hand == InteractionHand.MAIN_HAND && this.isPhaseTwo() && !this.isBusy()
                && this.entityData.get(MELEE_TICKS) <= 0) {
            this.setMeleeTicks(16);
        }
    }

    public void decrementCastTicks() {
        this.entityData.set(CAST_TICKS, this.entityData.get(CAST_TICKS) - 1);
    }

    public boolean isBusy() {
        return this.isCasting() || this.isSummoning() || this.entityData.get(SPELL_TICKS) > 0;
    }

    /** 无任何动作时为 true：客户端用它决定播放站立动画。 */
    public boolean isIdleOrNoAnimation() {
        return !this.isBusy() && this.entityData.get(MELEE_TICKS) <= 0;
    }

    /** 施法动画速度倍率。 */
    public float getAttackSpeed() {
        return 1.0F;
    }

    public int summonCap() {
        return this.isPhaseTwo() ? 8 : 12;
    }

    public int countSummons() {
        AABB area = this.getBoundingBox().inflate(48.0D);
        return this.level().getEntitiesOfClass(Mob.class, area,
                mob -> mob.getPersistentData().getBoolean(SUMMON_TAG)).size();
    }

    public void beginSummon() {
        this.setSummonTicks(36);
        this.getNavigation().stop();
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
                goetySound("necromancer_summon", SoundEvents.WITHER_SKELETON_AMBIENT),
                SoundSource.HOSTILE, 1.4F, 0.8F);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            this.idleAnimationState.animateWhen(!this.isBusy()
                    && this.getDeltaMovement().horizontalDistanceSqr() < 0.0025D, this.tickCount);
            this.attackAnimationState.animateWhen(this.isCasting(), this.tickCount);
            this.summonAnimationState.animateWhen(this.isSummoning(), this.tickCount);
            this.spellAnimationState.animateWhen(this.entityData.get(SPELL_TICKS) > 0, this.tickCount);
            this.meleeAnimationState.animateWhen(this.entityData.get(MELEE_TICKS) > 0, this.tickCount);
            if (this.tickCount % 4 == 0 && this.isSummoning()) {
                this.level().addParticle(ParticleTypes.HAPPY_VILLAGER,
                        this.getX() + (this.random.nextDouble() - 0.5D) * 2.0D,
                        this.getY() + this.random.nextDouble() * 2.0D,
                        this.getZ() + (this.random.nextDouble() - 0.5D) * 2.0D, 0.0D, 0.0D, 0.0D);
            }
            return;
        }

        if (this.castCooldown > 0) {
            this.castCooldown--;
        }
        if (this.summonCooldown > 0) {
            this.summonCooldown--;
        }
        if (this.entityData.get(SPELL_TICKS) > 0) {
            this.setSpellTicks(this.entityData.get(SPELL_TICKS) - 1);
        }
        if (this.entityData.get(MELEE_TICKS) > 0) {
            this.setMeleeTicks(this.entityData.get(MELEE_TICKS) - 1);
        }
        if (this.pendingMeleeTicks > 0) {
            this.pendingMeleeTicks--;
            if (this.pendingMeleeTicks == 0 && this.pendingMeleeTarget != null) {
                LivingEntity victim = this.pendingMeleeTarget;
                this.pendingMeleeTarget = null;
                if (victim.isAlive() && this.distanceToSqr(victim) <= MELEE_STRIKE_REACH_SQR) {
                    this.doHurtTarget(victim);
                }
            }
        }
        if (this.entityData.get(SUMMON_TICKS) > 0) {
            this.setSummonTicks(this.entityData.get(SUMMON_TICKS) - 1);
            if (!this.isPhaseTwo()) {
                this.getNavigation().stop();
                this.setDeltaMovement(0.0D, this.getDeltaMovement().y, 0.0D);
            }
            if (this.entityData.get(SUMMON_TICKS) == 0) {
                this.finishSummon();
            }
        }

        if (this.tickCount % 60 == 0) {
            this.heal(this.isPhaseTwo() ? 2.0F : 1.0F);
        }
        if (this.tickCount % (this.isPhaseTwo() ? 120 : 200) == 0) {
            this.healDruids();
        }
        if (this.isPhaseTwo() && this.tickCount % 20 == 0) {
            this.strengthenMinions();
        }
        if (!this.isPhaseTwo() && this.getHealth() <= this.getMaxHealth() * 0.5F) {
            this.enterPhaseTwo();
        }
        this.updateHeldItem();
        this.bossEvent.setProgress(this.getHealth() / this.getMaxHealth());
    }

    private void enterPhaseTwo() {
        this.entityData.set(PHASE_TWO, true);
        this.summonCooldown = 0;
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
                goetySound("necromancer_laugh", SoundEvents.WITHER_SKELETON_AMBIENT),
                SoundSource.HOSTILE, 2.0F, 0.6F);
        this.beginSummon();
    }

    private void updateHeldItem() {
        boolean holdSword = this.isPhaseTwo() && (!this.isBusy() || this.pendingMeleeTicks > 0);
        ItemStack current = this.getMainHandItem();
        if (holdSword) {
            if (current.getItem() != ModItems.WASTELAND_BLADE.get()) {
                this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ModItems.WASTELAND_BLADE.get()));
            }
        } else if (!current.isEmpty()) {
            this.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
        }
    }

    private void finishSummon() {
        int total = 2 + this.random.nextInt(2);
        for (int i = 0; i < total; i++) {
            Mob mob = this.randomSummon();
            if (mob != null) {
                this.placeSummon(mob);
            }
        }
        this.summonCooldown = 300;
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
                goetySound("necromancer_summon", SoundEvents.WITHER_SKELETON_AMBIENT),
                SoundSource.HOSTILE, 1.6F, 0.9F);
    }

    private Mob randomSummon() {
        return switch (this.random.nextInt(3)) {
            case 0 -> new GoblinDruid(ModEntities.GOBLIN_DRUID.get(), this.level());
            case 1 -> TFEntities.SKELETON_DRUID.get().create(this.level());
            default -> this.isPhaseTwo()
                    ? EntityType.CAVE_SPIDER.create(this.level())
                    : TFEntities.HEDGE_SPIDER.get().create(this.level());
        };
    }

    private void placeSummon(Mob mob) {
        double angle = this.random.nextDouble() * Math.PI * 2.0D;
        double radius = 3.0D + this.random.nextDouble() * 2.0D;
        double x = this.getX() + Math.cos(angle) * radius;
        double z = this.getZ() + Math.sin(angle) * radius;
        mob.moveTo(x, this.getY(), z, this.random.nextFloat() * 360.0F, 0.0F);
        mob.getPersistentData().putBoolean(SUMMON_TAG, true);
        mob.setPersistenceRequired();
        if (this.level() instanceof ServerLevel serverLevel) {
            EventHooks.finalizeMobSpawn(mob, serverLevel,
                    serverLevel.getCurrentDifficultyAt(mob.blockPosition()),
                    MobSpawnType.MOB_SUMMONED, null);
        }
        if (this.getTarget() != null) {
            mob.setTarget(this.getTarget());
        }
        this.level().addFreshEntity(mob);
    }

    private void healDruids() {
        List<GoblinDruid> druids = this.level().getEntitiesOfClass(GoblinDruid.class,
                this.getBoundingBox().inflate(16.0D), LivingEntity::isAlive);
        for (GoblinDruid druid : druids) {
            druid.heal(1.0F);
        }
    }

    private void strengthenMinions() {
        List<Mob> minions = this.level().getEntitiesOfClass(Mob.class,
                this.getBoundingBox().inflate(32.0D),
                mob -> mob.getPersistentData().getBoolean(SUMMON_TAG) && mob.isAlive());
        for (Mob mob : minions) {
            if (mob instanceof GoblinDruid || mob instanceof CaveSpider) {
                mob.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 0), this);
            }
        }
    }

    @Override
    protected boolean shouldDropLoot() {
        return !TFConfig.bossDropChests;
    }

    @Override
    public void die(DamageSource cause) {
        super.die(cause);
        if (this.level() instanceof ServerLevel level && TFConfig.bossDropChests) {
            this.placeChest(level);
        }
    }

    /** Boss 箱：先放普通箱子写入战利品表，再交给 Lootr 适配层转换。 */
    private void placeChest(ServerLevel level) {
        BlockPos pos = this.chestPos(level);
        BlockState before = level.getBlockState(pos);
        BlockState chest = Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, Direction.NORTH);
        if (!level.setBlock(pos, chest, 3)) {
            return;
        }
        long seed = level.getRandom().nextLong();
        if (level.getBlockEntity(pos) instanceof RandomizableContainerBlockEntity container) {
            container.setLootTable(CHEST_LOOT, seed);
        }
        BossChestHandler.convertExistingChest(level, pos, before, CHEST_LOOT, seed, false);
    }

    private BlockPos chestPos(ServerLevel level) {
        BlockPos pos = this.blockPosition();
        for (int i = 0; i < 5 && level.isEmptyBlock(pos.below()); i++) {
            pos = pos.below();
        }
        return pos;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        float multiplier = this.resistance(source);
        boolean hurt = super.hurt(source, amount * multiplier);
        if (hurt && this.isPhaseTwo() && !this.level().isClientSide() && this.random.nextFloat() < 0.2F) {
            this.teleportNearTarget();
        }
        return hurt;
    }

    private float resistance(DamageSource source) {
        if (source.is(ModTags.MAGIC)) {
            return 0.15F;
        }
        ResourceLocation id = source.typeHolder().unwrapKey().map(ResourceKey::location).orElse(null);
        if (id == null) {
            return 1.0F;
        }
        if ("goety".equals(id.getNamespace())) {
            return 0.15F;
        }
        return id.getPath().contains("nature") ? 0.5F : 1.0F;
    }

    private void teleportNearTarget() {
        LivingEntity target = this.getTarget();
        if (target == null) {
            return;
        }
        for (int attempt = 0; attempt < 12; attempt++) {
            double x = target.getX() + (this.random.nextDouble() - 0.5D) * 5.0D;
            double z = target.getZ() + (this.random.nextDouble() - 0.5D) * 5.0D;
            BlockPos base = BlockPos.containing(x, target.getY(), z);
            for (int dy = 1; dy >= -2; dy--) {
                BlockPos pos = base.offset(0, dy, 0);
                if (this.level().isEmptyBlock(pos) && this.level().isEmptyBlock(pos.above())
                        && !this.level().isEmptyBlock(pos.below())) {
                    this.teleportTo(x, pos.getY(), z);
                    this.level().playSound(null, x, pos.getY(), z,
                            SoundEvents.ENDERMAN_TELEPORT, SoundSource.HOSTILE, 1.0F, 1.2F);
                    return;
                }
            }
        }
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        boolean hit = super.doHurtTarget(entity);
        if (hit && entity instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.HUNGER, 100, 0), this);
            living.addEffect(new MobEffectInstance(MobEffects.WITHER, 60, 0), this);
        }
        return hit;
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossEvent.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossEvent.removePlayer(player);
    }

    @Override
    public void setCustomName(@Nullable Component name) {
        super.setCustomName(name);
        this.bossEvent.setName(this.getDisplayName());
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("PhaseTwo", this.isPhaseTwo());
        tag.putInt("SummonCooldown", this.summonCooldown);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.entityData.set(PHASE_TWO, tag.getBoolean("PhaseTwo"));
        this.summonCooldown = tag.getInt("SummonCooldown");
        if (this.isPhaseTwo()) {
            this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ModItems.WASTELAND_BLADE.get()));
        }
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty,
                                        MobSpawnType reason, @Nullable SpawnGroupData spawnData) {
        SpawnGroupData data = super.finalizeSpawn(level, difficulty, reason, spawnData);
        this.setPersistenceRequired();
        return data;
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }

    @Override
    protected boolean isSunBurnTick() {
        return false;
    }

    @Override
    protected float getSoundVolume() {
        return 1.2F;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return goetySound("necromancer_ambient", SoundEvents.SKELETON_AMBIENT);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return goetySound("necromancer_hurt", SoundEvents.SKELETON_HURT);
    }

    @Override
    protected SoundEvent getDeathSound() {
        return goetySound("necromancer_death", SoundEvents.SKELETON_DEATH);
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(goetySound("necromancer_step", SoundEvents.SKELETON_STEP), 0.25F, 1.0F);
    }

    private static SoundEvent goetySound(String name, SoundEvent fallback) {
        SoundEvent sound = BuiltInRegistries.SOUND_EVENT.get(
                ResourceLocation.fromNamespaceAndPath("goety", name));
        return sound != null ? sound : fallback;
    }

    private static ResourceLocation TwilightDuskId(String path) {
        return ResourceLocation.fromNamespaceAndPath(github.gold_block.TwilightDusk.MODID, path);
    }

    /** 二阶段近战：5 tick 起手后判定命中。 */
    private static class PhaseTwoMeleeGoal extends MeleeAttackGoal {
        private final Deglus boss;

        PhaseTwoMeleeGoal(Deglus boss) {
            super(boss, 1.1D, true);
            this.boss = boss;
        }

        @Override
        public boolean canUse() {
            return this.boss.isPhaseTwo() && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return this.boss.isPhaseTwo() && super.canContinueToUse();
        }

        @Override
        protected void checkAndPerformAttack(LivingEntity enemy) {
            if (this.canPerformAttack(enemy)) {
                this.resetAttackCooldown();
                this.boss.beginMeleeWindup(enemy);
            }
        }
    }
}
