package github.gold_block.entity;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Dynamic;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.sensing.Sensor;
import net.minecraft.world.entity.ai.sensing.SensorType;
import net.minecraft.world.entity.animal.frog.Tadpole;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

/**
 * 暮光蝌蚪。
 *
 * <p>已迁移：自定义成长计时（约 24000 tick 后转换为 {@link DuskFrog}）、
 * 生成判定，以及不依赖 Twilight Forest 内部 API 的 Brain 行为。</p>
 */
public class DuskTadpole extends Tadpole {
    /** 碰撞箱宽度，供蛙卵孵化时计算随机落点。 */
    public static final float HITBOX_WIDTH = 0.4F;
    public static final float HITBOX_HEIGHT = 0.3F;

    private static final int TICKS_TO_GROW = 24000;

    private static final ImmutableList<SensorType<? extends Sensor<? super DuskTadpole>>> SENSOR_TYPES =
            ImmutableList.of(
                    SensorType.NEAREST_LIVING_ENTITIES,
                    SensorType.NEAREST_PLAYERS,
                    SensorType.HURT_BY,
                    SensorType.FROG_TEMPTATIONS);

    private static final ImmutableList<MemoryModuleType<?>> MEMORY_TYPES = ImmutableList.of(
            MemoryModuleType.LOOK_TARGET,
            MemoryModuleType.NEAREST_VISIBLE_LIVING_ENTITIES,
            MemoryModuleType.WALK_TARGET,
            MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE,
            MemoryModuleType.PATH,
            MemoryModuleType.NEAREST_VISIBLE_ADULT,
            MemoryModuleType.TEMPTATION_COOLDOWN_TICKS,
            MemoryModuleType.IS_TEMPTED,
            MemoryModuleType.TEMPTING_PLAYER,
            MemoryModuleType.BREED_TARGET,
            MemoryModuleType.IS_PANICKING);

    private int growthAge;

    public DuskTadpole(EntityType<? extends Tadpole> type, Level level) {
        super(type, level);
    }

    /**
     * 暮光蝌蚪生成判定：生成位置必须处于水中。
     *
     * <p>使用自有流体标签判定，避免依赖未核实的原版静态方法。</p>
     */
    public static boolean checkDuskTadpoleSpawnRules(EntityType<DuskTadpole> type, LevelAccessor level,
                                                     MobSpawnType reason, BlockPos pos, RandomSource random) {
        return level.getFluidState(pos).is(FluidTags.WATER);
    }

    @Override
    protected Brain<?> makeBrain(Dynamic<?> dynamic) {
        return DuskTadpoleAi.makeBrain(this.brainProvider().makeBrain(dynamic));
    }

    @Override
    protected void customServerAiStep() {
        this.level().getProfiler().push("duskTadpoleBrain");
        this.getBrain().tick((ServerLevel) this.level(), this);
        this.level().getProfiler().pop();
        this.level().getProfiler().push("duskTadpoleActivityUpdate");
        DuskTadpoleAi.updateActivity(this);
        this.level().getProfiler().pop();
        super.customServerAiStep();
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide()) {
            this.growthAge++;
            if (this.growthAge >= TICKS_TO_GROW) {
                this.growIntoFrog();
            }
        }
    }

    @Override
    public net.minecraft.world.item.ItemStack getBucketItemStack() {
        return new net.minecraft.world.item.ItemStack(
                github.gold_block.registry.ModItems.DUSK_TADPOLE_BUCKET.get());
    }

    @Override
    public net.minecraft.sounds.SoundEvent getPickupSound() {
        return SoundEvents.BUCKET_FILL_TADPOLE;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("TwilightDuskGrowthAge", this.growthAge);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.growthAge = tag.getInt("TwilightDuskGrowthAge");
    }

    /**
     * 原版 {@code Tadpole} 在 1.21.1 不是 {@link net.minecraft.world.entity.AgeableMob}，
     * 没有 {@code setAge}/{@code ageBoundaryReached} 可用，因此成长完全由本类的
     * {@link #growthAge} 计数器驱动，并直接转换为暮光青蛙。
     */
    private void growIntoFrog() {
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        DuskFrog frog = github.gold_block.registry.ModEntities.DUSK_FROG.get().create(serverLevel);
        if (frog == null) {
            return;
        }
        frog.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
        frog.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(frog.blockPosition()),
                MobSpawnType.CONVERSION, (SpawnGroupData) null);
        frog.setNoAi(this.isNoAi());
        if (this.hasCustomName()) {
            frog.setCustomName(this.getCustomName());
            frog.setCustomNameVisible(this.isCustomNameVisible());
        }
        frog.setPersistenceRequired();
        this.playSound(SoundEvents.TADPOLE_GROW_UP, 0.15F, 1.0F);
        serverLevel.addFreshEntityWithPassengers(frog);
        this.discard();
    }
}
