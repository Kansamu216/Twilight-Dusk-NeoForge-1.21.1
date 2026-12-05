package github.gold_block.worldgen;

import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.core.BlockPos;
import twilightforest.init.TFStructures;
import twilightforest.util.WorldUtil;
import twilightforest.util.landmarks.LegacyLandmarkPlacements;

import java.util.Optional;

/**
 * 允许外部注入种子的「品种地标」抽选器。
 *
 * <p>背景：1.21.1 的暮色森林把 {@code pickVarietyLandmark(int, int)} 的内部随机源固定为
 * {@link WorldUtil#getOverworldSeed()}，不再接受外部种子；本模组的三个遗迹（cave / grave / library）
 * 原先依靠 {@code seed + salt} 让同一地标格在不同 salt 下抽到不同结果，迁移后丢失了该能力。
 * 这里以暮色森林<b>对外公开</b>的 {@link LegacyLandmarkPlacements#VARIETY_LANDMARKS} 权重表为数据源，
 * 在本模组内重建同一套抽选算法，但把随机源换成外部传入的 {@code seed + salt} 组合，从而恢复 salt 语义。</p>
 *
 * <p>耦合度评估：只依赖暮色森林的公开静态成员（{@code VARIETY_LANDMARKS}）与公开方法
 * （{@code getNearestCenterXZ} / {@code chunkHasLandmarkCenter}），不触碰其私有字段或内部实现，
 * 升级时若权重或特殊槽位规则变化，只需同步本类，风险可控。</p>
 */
public final class LandmarkVarietyPicker {

    private LandmarkVarietyPicker() {
    }

    /** 与暮色森林 {@code pickVarietyLandmark} 完全一致的特殊槽位规则 + 加权表抽选，但随机源接受外部种子。 */
    public static ResourceKey<Structure> pickVarietyLandmark(int chunkX, int chunkZ, long seed) {
        // 将 chunk 对齐到群系中心（与 1.21.1 原实现完全一致）
        chunkX = Math.round(chunkX / 16F) * 16;
        chunkZ = Math.round(chunkZ / 16F) * 16;

        int regionOffsetX = Math.abs((chunkX + 64 >> 4) % 8);
        int regionOffsetZ = Math.abs((chunkZ + 64 >> 4) % 8);

        // 每 2048x2048 区域中心附近固定生成两座巫妖塔
        // （此处仅复刻 Twilight Forest 自身的特殊槽位规则，便于本模组三个遗迹避开该槽位；
        //   巫妖塔实体结构由 Twilight Forest 提供，本模组不实现）
        if ((regionOffsetX == 4 && regionOffsetZ == 5) || (regionOffsetX == 4 && regionOffsetZ == 3)) {
            return TFStructures.LICH_TOWER;
        }

        // 以及两座娜迦庭院
        if ((regionOffsetX == 5 && regionOffsetZ == 4) || (regionOffsetX == 3 && regionOffsetZ == 4)) {
            return TFStructures.NAGA_COURTYARD;
        }

        // 其余位置按权重表抽选；随机源 = seed + chunkX * 25117 + chunkZ * 151121（与 1.21.1 内部公式一致，
        // 仅把固定的世界种子替换为外部注入的 seed）
        SimpleWeightedRandomList<ResourceKey<Structure>> variety = LegacyLandmarkPlacements.VARIETY_LANDMARKS;
        return variety.getRandomValue(new LegacyRandomSource(seed + chunkX * 25117L + chunkZ * 151121L))
                .orElse(TFStructures.HOLLOW_HILL_SMALL);
    }

    /** 该 chunk 是否位于某个地标格中心（委托暮色森林公开方法）。 */
    public static boolean chunkHasLandmarkCenter(int chunkX, int chunkZ) {
        return LegacyLandmarkPlacements.chunkHasLandmarkCenter(chunkX, chunkZ);
    }

    /** 最近地标中心方块坐标（委托暮色森林公开方法）。 */
    public static BlockPos getNearestCenterXZ(int chunkX, int chunkZ) {
        return LegacyLandmarkPlacements.getNearestCenterXZ(chunkX, chunkZ);
    }
}
