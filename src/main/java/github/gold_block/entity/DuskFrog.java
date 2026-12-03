package github.gold_block.entity;

import github.gold_block.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

/**
 * 暮光青蛙。
 *
 * <p>已迁移：属性、生成判定、繁殖产出暮光蝌蚪。</p>
 *
 * <p>Brain 已接入 {@link DuskFrogAi}（1.21.1 的 {@code Brain<Tadpole>}/{@code PathType} 等差异已适配）。
 * 生物群系变种仍待后续批次。</p>
 */
public class DuskFrog extends Frog {
    /** 自然生成要求的最低方块光照。与原项目 1.20.1 实现保持一致。 */
    private static final int MIN_SPAWN_LIGHT = 4;

    public DuskFrog(EntityType<? extends Frog> type, Level level) {
        super(type, level);
    }

    @Override
    protected Brain.Provider<Frog> brainProvider() {
        return Brain.provider(Frog.MEMORY_TYPES, DuskFrogAi.SENSOR_TYPES);
    }

    @Override
    protected Brain<?> makeBrain(com.mojang.serialization.Dynamic<?> dynamic) {
        return DuskFrogAi.makeBrain(this.brainProvider().makeBrain(dynamic));
    }

    /**
     * 暮光青蛙的生成判定。
     *
     * <p>要求脚下方块属于 {@link BlockTags#FROGS_SPAWNABLE_ON}，且方块光照高于阈值。
     * 使用自有判定而非原版静态方法，避免与 {@code Frog} 的受保护静态方法产生同擦除签名冲突。</p>
     */
    public static boolean checkDuskFrogSpawnRules(EntityType<DuskFrog> type, LevelAccessor level,
                                                  MobSpawnType reason, BlockPos pos, RandomSource random) {
        if (!level.getBlockState(pos.below()).is(BlockTags.FROGS_SPAWNABLE_ON)) {
            return false;
        }
        return level.getRawBrightness(pos, 0) > MIN_SPAWN_LIGHT;
    }

    /**
     * 繁殖时产出暮光蝌蚪，而不是原版蝌蚪。
     *
     * <p>沿用原版繁殖结算流程，确保经验、进度与统计行为一致。
     * 1.21.1 的 {@code Tadpole} 不是 {@link AgeableMob}，因此幼体参数传 {@code null}。</p>
     */
    @Override
    public void spawnChildFromBreeding(ServerLevel level, Animal partner) {
        DuskTadpole tadpole = ModEntities.DUSK_TADPOLE.get().create(level);
        if (tadpole == null) {
            return;
        }
        tadpole.moveTo(this.getX(), this.getY(), this.getZ(), 0.0F, 0.0F);
        this.finalizeSpawnChildFromBreeding(level, partner, (AgeableMob) null);
        level.addFreshEntityWithPassengers(tadpole);
    }
}
