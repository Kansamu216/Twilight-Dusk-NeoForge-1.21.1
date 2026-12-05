package github.gold_block.worldgen;

import github.gold_block.TwilightDusk;
import github.gold_block.registry.ModMapDecorations;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import twilightforest.item.mapdata.TFMagicMapData;
import twilightforest.util.landmarks.LegacyLandmarkPlacements;

/**
 * 在暮色森林魔法地图上标注荒野法师庭院。
 *
 * <p>对齐 Twilight Dusk 原项目 {@code worldgen/CourtyardMapMarkers} 的意图，按 1.21.1 的地图体系重写：</p>
 * <ul>
 *   <li>1.20.1 版把自定义 {@code TFMapDecoration} 塞进 {@code data.tfDecorations}；1.21.1 的
 *       {@code TFMagicMapData} 已无该字段，改用 {@link TFMagicMapData#addTFDecoration}
 *       （内部委托原版 {@code MapItemSavedData#addDecoration}，入参为世界坐标，缩放与像素换算
 *       由地图自身处理）。</li>
 *   <li>1.20.1 版按固定 {@code FEATURE_ID} 索引贴图；1.21.1 改为
 *       {@link ModMapDecorations#WILDMANCER_COURTYARD} 这个数据驱动的装饰类型。</li>
 *   <li>候选位置直接用结构集自身的 {@link StructurePlacement#isStructureChunk} 判定，
 *       不再复刻 {@code pickLandmarkForChunk} 的地标枚举。</li>
 *   <li>固定 {@code label} 让同一座庭院的标记在原版 {@code decorations} 映射里天然覆盖，
 *       不会随扫描重复堆叠。</li>
 * </ul>
 */
public final class CourtyardMapMarkers {

    private static final ResourceKey<Structure> COURTYARD =
            ResourceKey.create(Registries.STRUCTURE, TwilightDusk.id("wildmancer_courtyard"));

    /** 地图标记的固定键：同名覆盖，保证一图一标记。 */
    public static final String MARKER_LABEL = "wildmancer_courtyard";

    /** 扫描半径（方块）。 */
    private static final int SCAN_RADIUS = 1024;
    /** 地标网格步长（区块）。 */
    private static final int LANDMARK_STEP = 16;
    /** 两次扫描的最小间隔（tick）。 */
    private static final int SCAN_INTERVAL = 40;

    private CourtyardMapMarkers() {
    }

    /** 是否到了下一次扫描的 tick（供调用方节流）。 */
    public static boolean ready(long gameTime) {
        return gameTime % SCAN_INTERVAL == 0L;
    }

    /**
     * 把地图数据中心附近的庭院写进地图数据。
     *
     * @return 本次尝试写入的标记数量
     */
    public static int addMarkers(ServerLevel level, TFMagicMapData data) {
        // 地图上只需要一个庭院图标；已有则直接跳过，避免每 40 tick 重复写装饰
        // 触发 setDirty 与同步包（超出显示范围时原版会自动移除，下次扫描会补上）。
        if (hasMarker(data)) {
            return 0;
        }
        Holder<Structure> courtyard = level.registryAccess()
                .registryOrThrow(Registries.STRUCTURE)
                .getHolder(COURTYARD)
                .orElse(null);
        if (courtyard == null) {
            return 0;
        }
        ChunkGeneratorStructureState state = level.getChunkSource().getGeneratorState();
        List<StructurePlacement> placements = state.getPlacementsForStructure(courtyard);
        if (placements.isEmpty()) {
            return 0;
        }

        int minCX = Math.floorDiv(data.centerX - SCAN_RADIUS, LANDMARK_STEP) * LANDMARK_STEP;
        int minCZ = Math.floorDiv(data.centerZ - SCAN_RADIUS, LANDMARK_STEP) * LANDMARK_STEP;
        int maxCX = (data.centerX + SCAN_RADIUS) / LANDMARK_STEP * LANDMARK_STEP;
        int maxCZ = (data.centerZ + SCAN_RADIUS) / LANDMARK_STEP * LANDMARK_STEP;

        int added = 0;
        for (int cx = minCX; cx <= maxCX; cx += LANDMARK_STEP) {
            for (int cz = minCZ; cz <= maxCZ; cz += LANDMARK_STEP) {
                if (!isCandidate(placements, state, cx, cz)) {
                    continue;
                }
                BlockPos center = LegacyLandmarkPlacements.getNearestCenterXZ(cx, cz);
                if (!hasBiome(level, courtyard.value(), center)) {
                    continue;
                }
                data.addTFDecoration(ModMapDecorations.WILDMANCER_COURTYARD, level, MARKER_LABEL,
                        center.getX(), center.getZ(), 180.0D, false);
                added++;
            }
        }
        return added;
    }

    private static boolean hasMarker(TFMagicMapData data) {
        var marker = ModMapDecorations.WILDMANCER_COURTYARD.get();
        for (net.minecraft.world.level.saveddata.maps.MapDecoration decoration : data.getDecorations()) {
            if (decoration.type().value() == marker) {
                return true;
            }
        }
        return false;
    }

    private static boolean isCandidate(List<StructurePlacement> placements,
                                       ChunkGeneratorStructureState state, int chunkX, int chunkZ) {
        for (StructurePlacement placement : placements) {
            if (placement.isStructureChunk(state, chunkX, chunkZ)) {
                return true;
            }
        }
        return false;
    }

    private static boolean hasBiome(ServerLevel level, Structure structure, BlockPos pos) {
        Holder<Biome> biome = level.getBiome(pos);
        return structure.biomes().contains(biome);
    }
}
