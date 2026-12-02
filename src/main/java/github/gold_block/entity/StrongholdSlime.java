package github.gold_block.entity;

import github.gold_block.TwilightDusk;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootTable;

/**
 * 地牢史莱姆。
 *
 * <p>实现对齐 Twilight Dusk 原项目 {@code entity/StrongholdSlime}：
 * 分裂沿用原版史莱姆逻辑，额外最大生命值只放大外观与碰撞箱，
 * 自然生成限制在暮色森林骑士要塞范围内。</p>
 */
public class StrongholdSlime extends Slime {
    private static final int LARGE_SIZE = 4;
    private static final double HEALTH_PER_SQUARED_SIZE = 2.0;
    private static final double LARGE_HEALTH = LARGE_SIZE * LARGE_SIZE * HEALTH_PER_SQUARED_SIZE;
    private static final float MAX_HEALTH_SCALED_SIZE = 12.0F;

    /** 骑士要塞结构键，按注册名构造，避免绑定某个发布版本可能缺失的常量。 */
    private static final ResourceKey<Structure> KNIGHT_STRONGHOLD = ResourceKey.create(Registries.STRUCTURE,
            ResourceLocation.fromNamespaceAndPath("twilightforest", "knight_stronghold"));

    private static final EntityDataAccessor<Float> HEALTH_SCALE = SynchedEntityData.defineId(
            StrongholdSlime.class, EntityDataSerializers.FLOAT);

    public StrongholdSlime(EntityType<? extends StrongholdSlime> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, HEALTH_PER_SQUARED_SIZE);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(HEALTH_SCALE, 1.0F);
    }

    @Override
    public void setSize(int size, boolean resetHealth) {
        super.setSize(size, false);
        int actualSize = this.getSize();
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(HEALTH_PER_SQUARED_SIZE * actualSize * actualSize);
        if (resetHealth) {
            this.setHealth(this.getMaxHealth());
        }
    }

    @Override
    public void tick() {
        if (!this.level().isClientSide) {
            float maxHealth = this.getMaxHealth();
            float scale = 1.0F;
            if (maxHealth > LARGE_HEALTH) {
                float healthSize = (float) Math.sqrt(maxHealth / HEALTH_PER_SQUARED_SIZE);
                scale = Math.max(1.0F, Math.min(healthSize, MAX_HEALTH_SCALED_SIZE) / this.getSize());
            }
            // 额外最大生命值只放大实体外观和碰撞箱，分裂仍按基础体型计算。
            this.entityData.set(HEALTH_SCALE, scale);
        }
        super.tick();
    }

    public float getHealthScale() {
        return this.entityData.get(HEALTH_SCALE);
    }

    @Override
    public EntityDimensions getDefaultDimensions(Pose pose) {
        return super.getDefaultDimensions(pose).scale(this.getHealthScale());
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (HEALTH_SCALE.equals(key)) {
            this.refreshDimensions();
        }
    }

    @Override
    protected ResourceKey<LootTable> getDefaultLootTable() {
        return this.isTiny() ? super.getDefaultLootTable() : BuiltInLootTables.EMPTY;
    }

    /**
     * 自然生成判定：位置必须位于暮色森林骑士要塞结构内。
     *
     * <p>结构与维度都按注册名查询；暮色森林未提供该结构时一律不生成，
     * 避免在其他维度刷出地牢史莱姆。</p>
     */
    public static boolean checkStrongholdSlimeSpawnRules(EntityType<StrongholdSlime> type, LevelAccessor level,
                                                         MobSpawnType reason, BlockPos pos, RandomSource random) {
        if (!(level instanceof ServerLevel server)) {
            return false;
        }
        if (!server.dimension().location().equals(ResourceLocation.fromNamespaceAndPath("twilightforest",
                "twilight_forest"))) {
            return false;
        }
        Structure structure = server.registryAccess().registryOrThrow(Registries.STRUCTURE)
                .get(KNIGHT_STRONGHOLD);
        if (structure == null) {
            return false;
        }
        return server.structureManager().getStructureAt(pos, structure).isValid()
                && Mob.checkMobSpawnRules(type, level, reason, pos, random);
    }

    /** 供生成事件与测试引用的模组 ID 快捷方式。 */
    public static ResourceLocation id() {
        return TwilightDusk.id("stronghold_slime");
    }
}
