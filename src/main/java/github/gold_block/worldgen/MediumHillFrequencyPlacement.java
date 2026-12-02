package github.gold_block.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import github.gold_block.registry.ModStructures;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType;
import twilightforest.init.TFStructures;
import twilightforest.util.landmarks.LegacyLandmarkPlacements;

import java.util.Optional;

/**
 * 在错开的地标网格中，以中型矿山的抽选规则决定结构候选位置。
 *
 * <p>1.21.1 适配要点：</p>
 * <ul>
 *   <li>placement 的 codec 由 {@link Codec} 改为 {@link MapCodec}，且必须包含
 *       {@link RandomSpreadStructurePlacement} 的全部父类字段，否则结构集 JSON 反序列化会失败。</li>
 *   <li>{@code twilightforest.init.TFLandmark} 在 1.21.1 已不存在，改以
 *       {@link TFStructures#HOLLOW_HILL_MEDIUM} 的 {@link net.minecraft.resources.ResourceKey} 判定。</li>
 *   <li>{@code LegacyLandmarkPlacements} 由 {@code twilightforest.util} 迁到
 *       {@code twilightforest.util.landmarks}；{@code pickVarietyLandmark} 只剩 (chunkX, chunkZ)
 *       两个参数，不再接受外部注入的种子，返回 {@link net.minecraft.resources.ResourceKey}。</li>
 * </ul>
 */
public class MediumHillFrequencyPlacement extends RandomSpreadStructurePlacement {

    public static final MapCodec<MediumHillFrequencyPlacement> CODEC = RecordCodecBuilder.<MediumHillFrequencyPlacement>mapCodec(instance -> instance.group(
            Vec3i.offsetCodec(16).optionalFieldOf("locate_offset", Vec3i.ZERO).forGetter(MediumHillFrequencyPlacement::locateOffset),
            StructurePlacement.FrequencyReductionMethod.CODEC
                    .optionalFieldOf("frequency_reduction_method", StructurePlacement.FrequencyReductionMethod.DEFAULT)
                    .forGetter(MediumHillFrequencyPlacement::frequencyReductionMethod),
            Codec.floatRange(0.0F, 1.0F).optionalFieldOf("frequency", 1.0F).forGetter(MediumHillFrequencyPlacement::frequency),
            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("salt").forGetter(MediumHillFrequencyPlacement::salt),
            StructurePlacement.ExclusionZone.CODEC.optionalFieldOf("exclusion_zone").forGetter(MediumHillFrequencyPlacement::exclusionZone),
            Codec.intRange(0, 4096).optionalFieldOf("spacing", 16).forGetter(MediumHillFrequencyPlacement::spacing),
            Codec.intRange(0, 4096).optionalFieldOf("separation", 8).forGetter(MediumHillFrequencyPlacement::separation),
            RandomSpreadType.CODEC.optionalFieldOf("spread_type", RandomSpreadType.LINEAR).forGetter(MediumHillFrequencyPlacement::spreadType),
            Codec.intRange(-4, 4).fieldOf("offset_x").forGetter(placement -> placement.offsetX),
            Codec.intRange(-4, 4).fieldOf("offset_z").forGetter(placement -> placement.offsetZ)
    ).apply(instance, MediumHillFrequencyPlacement::new));

    /** 平移结构候选位置，避免与其他结构共用同一个地标中心。 */
    private final int offsetX;
    private final int offsetZ;

    public MediumHillFrequencyPlacement(Vec3i locateOffset, FrequencyReductionMethod reductionMethod,
                                        float frequency, int salt, Optional<ExclusionZone> exclusionZone,
                                        int spacing, int separation, RandomSpreadType spreadType,
                                        int offsetX, int offsetZ) {
        super(locateOffset, reductionMethod, frequency, salt, exclusionZone, spacing, separation, spreadType);
        this.offsetX = offsetX;
        this.offsetZ = offsetZ;
    }

    /** 按网格区域返回唯一候选点，供结构定位命令搜索。 */
    @Override
    public ChunkPos getPotentialStructureChunk(long seed, int chunkX, int chunkZ) {
        BlockPos center = LegacyLandmarkPlacements.getNearestCenterXZ(
                Math.floorDiv(chunkX, 16) * 16, Math.floorDiv(chunkZ, 16) * 16);
        return new ChunkPos((center.getX() >> 4) + this.offsetX, (center.getZ() >> 4) + this.offsetZ);
    }

    @Override
    protected boolean isPlacementChunk(ChunkGeneratorStructureState state, int chunkX, int chunkZ) {
        return this.isSelectedChunk(state.getLevelSeed(), chunkX, chunkZ);
    }

    /**
     * 各结构按平移后的参考坐标独立判断是否命中地标中心。
     * <p>注意：1.21.1 的 {@code pickVarietyLandmark} 不再接受注入种子，salt 无法参与本次抽选，
     * 因此原本「不同结构以不同 salt 抽到不同地标」的效果无法保留，所有结构共享同一世界种子抽选结果。
     * 平移量仍生效，用于把不同结构错开到不同格子。</p>
     */
    public boolean isSelectedChunk(long seed, int chunkX, int chunkZ) {
        int referenceX = chunkX - this.offsetX;
        int referenceZ = chunkZ - this.offsetZ;
        return LegacyLandmarkPlacements.chunkHasLandmarkCenter(referenceX, referenceZ)
                && LegacyLandmarkPlacements.pickVarietyLandmark(referenceX, referenceZ)
                == TFStructures.HOLLOW_HILL_MEDIUM;
    }

    @Override
    public StructurePlacementType<?> type() {
        return ModStructures.MEDIUM_HILL_FREQUENCY.get();
    }
}
