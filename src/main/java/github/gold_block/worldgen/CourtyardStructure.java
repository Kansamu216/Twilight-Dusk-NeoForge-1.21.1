package github.gold_block.worldgen;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.util.Mth;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePiecesBuilder;
import net.minecraft.world.level.levelgen.structure.pools.DimensionPadding;
import net.minecraft.world.level.levelgen.structure.pools.JigsawPlacement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.pools.alias.PoolAliasLookup;
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;

/**
 * 荒野法师庭院：单模板刚性放置、以地标格子中心对齐的大型地表结构。
 *
 * <p>对齐 Twilight Dusk 原项目 {@code worldgen/RuinsStructure} 在 2026-12 的改造：
 * 起点改为「地块最小角向左下各偏移 {@link CourtyardLandmark#HALF_SPAN}
 * 格」，高度取该列首个实体高度加偏移，并跳过原有的地形起伏校验
 * （庭院自带平整地面，不需要检查）。原项目直接复用了 {@code ruins} 类型，
 * 移植时拆成独立类型，避免影响 cave / grave / library 三个既有结构。</p>
 */
public final class CourtyardStructure extends Structure {

    public static final MapCodec<CourtyardStructure> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    settingsCodec(instance),
                    StructureTemplatePool.CODEC.fieldOf("start_pool").forGetter(s -> s.pool),
                    com.mojang.serialization.Codec.INT.fieldOf("surface_offset").forGetter(s -> s.offset),
                    com.mojang.serialization.Codec.intRange(0, 32).fieldOf("max_relief").forGetter(s -> s.maxRelief)
            ).apply(instance, CourtyardStructure::new));

    private final Holder<StructureTemplatePool> pool;
    private final int offset;
    private final int maxRelief;

    private CourtyardStructure(StructureSettings settings, Holder<StructureTemplatePool> pool,
                               int offset, int maxRelief) {
        super(settings);
        this.pool = pool;
        this.offset = offset;
        this.maxRelief = maxRelief;
    }

    @Override
    public Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        int minX = context.chunkPos().getMinBlockX();
        int minZ = context.chunkPos().getMinBlockZ();
        LevelHeightAccessor height = context.heightAccessor();
        int ground = context.chunkGenerator().getFirstOccupiedHeight(minX, minZ,
                Heightmap.Types.WORLD_SURFACE_WG, height, context.randomState()) + this.offset;
        int y = Mth.clamp(ground, height.getMinBuildHeight() + 1, height.getMaxBuildHeight() - 20);
        BlockPos origin = new BlockPos(minX - CourtyardLandmark.HALF_SPAN, y, minZ - CourtyardLandmark.HALF_SPAN);
        return JigsawPlacement.addPieces(context, pool, Optional.empty(), 1, origin, false,
                Optional.empty(), 32,
                PoolAliasLookup.EMPTY, DimensionPadding.ZERO, LiquidSettings.APPLY_WATERLOGGING).flatMap(stub -> {
            StructurePiecesBuilder pieces = stub.getPiecesBuilder();
            if (pieces.isEmpty()) {
                return Optional.empty();
            }
            return Optional.of(new GenerationStub(stub.position(), Either.right(pieces)));
        });
    }

    @Override
    public StructureType<?> type() {
        return github.gold_block.registry.ModStructures.COURTYARD.get();
    }

    /** 供 JSON 反序列化时读取的地形起伏上限（保留字段以兼容原项目结构 JSON）。 */
    public int maxRelief() {
        return maxRelief;
    }
}
