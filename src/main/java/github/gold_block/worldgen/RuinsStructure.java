package github.gold_block.worldgen;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import github.gold_block.registry.ModStructures;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePiecesBuilder;
import net.minecraft.world.level.levelgen.structure.pools.DimensionPadding;
import net.minecraft.world.level.levelgen.structure.pools.JigsawPlacement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.pools.alias.PoolAliasLookup;
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;

import java.util.Optional;

/**
 * 以单一模板池起点拼装而成的表面遗迹结构。
 * <p>1.21.1 适配：{@link #CODEC} 由 {@link com.mojang.serialization.Codec} 改为 {@link MapCodec}；
 * {@link JigsawPlacement#addPieces} 新增 {@link PoolAliasLookup} / {@link DimensionPadding} / {@link LiquidSettings}
 * 三个参数，这里取空别名、零内边距与默认流体设置以保持原始拼装语义。</p>
 */
public final class RuinsStructure extends Structure {

    public static final MapCodec<RuinsStructure> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    settingsCodec(instance),
                    StructureTemplatePool.CODEC.fieldOf("start_pool").forGetter(s -> s.pool),
                    com.mojang.serialization.Codec.INT.fieldOf("surface_offset").forGetter(s -> s.offset),
                    com.mojang.serialization.Codec.intRange(0, 32).fieldOf("max_relief").forGetter(s -> s.maxRelief)
            ).apply(instance, RuinsStructure::new));

    private final Holder<StructureTemplatePool> pool;
    private final int offset;
    private final int maxRelief;

    private RuinsStructure(StructureSettings settings, Holder<StructureTemplatePool> pool,
                           int offset, int maxRelief) {
        super(settings);
        this.pool = pool;
        this.offset = offset;
        this.maxRelief = maxRelief;
    }

    @Override
    public Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        BlockPos origin = context.chunkPos().getBlockAt(0, offset, 0);
        return JigsawPlacement.addPieces(context, pool, Optional.empty(), 1, origin, false,
                Optional.of(Heightmap.Types.WORLD_SURFACE_WG), 32,
                PoolAliasLookup.EMPTY, DimensionPadding.ZERO, LiquidSettings.APPLY_WATERLOGGING).flatMap(stub -> {
            StructurePiecesBuilder pieces = stub.getPiecesBuilder();
            if (pieces.isEmpty() || !fitsTerrain(context, pieces.getBoundingBox())) {
                return Optional.empty();
            }
            // 保留已校验足迹的旋转与拼装结果。
            return Optional.of(new GenerationStub(stub.position(), Either.right(pieces)));
        });
    }

    private boolean fitsTerrain(GenerationContext context, BoundingBox box) {
        int lowest = Integer.MAX_VALUE;
        int highest = Integer.MIN_VALUE;
        // 遍历每个噪声群系格，末端采样裁剪到外边界。
        for (int x = box.minX(); ; x = Math.min(x + 4, box.maxX())) {
            for (int z = box.minZ(); ; z = Math.min(z + 4, box.maxZ())) {
                int surface = context.chunkGenerator().getBaseHeight(x, z, Heightmap.Types.WORLD_SURFACE_WG,
                        context.heightAccessor(), context.randomState());
                if (!this.biomes().contains(context.biomeSource().getNoiseBiome(QuartPos.fromBlock(x),
                        QuartPos.fromBlock(surface - 1), QuartPos.fromBlock(z), context.randomState().sampler()))) {
                    return false;
                }
                int floor = context.chunkGenerator().getBaseHeight(x, z, Heightmap.Types.OCEAN_FLOOR_WG,
                        context.heightAccessor(), context.randomState());
                lowest = Math.min(lowest, floor);
                highest = Math.max(highest, floor);
                if (floor <= context.heightAccessor().getMinBuildHeight() || surface != floor
                        || highest - lowest > maxRelief) {
                    return false;
                }
                if (z == box.maxZ()) break;
            }
            if (x == box.maxX()) break;
        }
        return true;
    }

    @Override
    public StructureType<?> type() {
        return ModStructures.RUINS.get();
    }
}
