package github.gold_block.worldgen;

import java.util.Random;

/**
 * 荒野法师庭院的地标几何常量与抽选规则。
 *
 * <p>对齐 Twilight Dusk 原项目 {@code worldgen/CourtyardLandmark}。
 * 原实现中的 {@code nearestCenter} / {@code isNearCenter} 依赖 Twilight Forest 1.20.1
 * 的 {@code LegacyLandmarkPlacements}，该工具在 1.21.1 已被移除，
 * 因此移植版只保留几何常量与纯种子抽选，地标中心由
 * {@code twilightforest:forced_landmark} 结构集自行决定。</p>
 */
public final class CourtyardLandmark {

    /** 庭院地块半边长（格）。 */
    public static final int HALF_SPAN = 34;
    /** 平坦地形覆盖的区块半径。 */
    public static final int TERRAIN_SIZE = 3;
    /** 相邻地标间距（格）。 */
    public static final int CHUNK_SPACING = 128;

    private CourtyardLandmark() {
    }

    /** 是否把该区块的娜迦庭院替换为庭院（每 5 个中 1 个）。 */
    public static boolean replaceNaga(int chunkX, int chunkZ, long seed) {
        return new Random(seed + chunkX * 25117L + chunkZ * 151121L).nextInt(5) == 0;
    }
}
