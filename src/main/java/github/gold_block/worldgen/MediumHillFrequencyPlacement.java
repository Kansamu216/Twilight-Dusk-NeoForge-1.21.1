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
 *   <li>1.21.1 的 {@code LegacyLandmarkPlacements#pickVarietyLandmark(int, int)} 内固定使用
 *       {@code WorldUtil.getOverworldSeed()}，不再接受外部种子。为恢复「不同结构以不同 salt 抽不同地标」，
 *       抽选逻辑改由本模组 {@link LandmarkVarietyPicker} 承担，它复用暮色森林公开的权重表但接受注入种子。</li>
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

    /**
     * 返回某个搜索格（{@code chunkX/chunkZ}）内、若本结构命中则该结构的候选 chunk。
     *
     * <p>父类契约（{@code RandomSpreadStructurePlacement#getPotentialStructureChunk}）要求对<b>同一搜索格</b>
     * 恒定返回同一位置，并且 {@code isPlacementChunk} 只在 {@code chunk == 返回位置} 时成立。
     * 因此这里以搜索格为地标格，返回唯一的候选点；而「是否真的命中」交由
     * {@link #isSelectedChunk(long, int, int)} 依据 salt 抽选判定。</p>
     *
     * <p>salt 的体现：候选点 = 地标中心 + 偏移(由 salt 派生)，不同 salt 的结构落在不同格，
     * 再叠加各自 salt 的地标抽选，三者自然使用互不相同的随机结果。</p>
     */
    @Override
    public ChunkPos getPotentialStructureChunk(long seed, int chunkX, int chunkZ) {
        BlockPos center = LandmarkVarietyPicker.getNearestCenterXZ(
                Math.floorDiv(chunkX, 16) * 16, Math.floorDiv(chunkZ, 16) * 16);
        return new ChunkPos((center.getX() >> 4) + this.offsetX, (center.getZ() >> 4) + this.offsetZ);
    }

    @Override
    protected boolean isPlacementChunk(ChunkGeneratorStructureState state, int chunkX, int chunkZ) {
        return this.isSelectedChunk(state.getLevelSeed(), chunkX, chunkZ);
    }

    /**
     * 各结构以「世界种子 + salt」为随机源独立判断是否命中中型矿山的候选地标。
     * <p>恢复原项目语义：salt 注入地标抽选，使 cave / grave / library 在同一地标格上用不同 salt
     * 抽到不同结果。具体：{@link LandmarkVarietyPicker#pickVarietyLandmark(int, int, long)} 用
     * {@code seed + salt} 作为随机源，与 1.21.1 暮色森林内部公式 {@code seed + chunkX*25117 + chunkZ*151121}
     * 的种子部分一致，仅替换了固定的世界种子，因此保留原生权重分布，同时让 salt 生效。</p>
     */
    public boolean isSelectedChunk(long seed, int chunkX, int chunkZ) {
        int referenceX = chunkX - this.offsetX;
        int referenceZ = chunkZ - this.offsetZ;
        return LandmarkVarietyPicker.chunkHasLandmarkCenter(referenceX, referenceZ)
                && LandmarkVarietyPicker.pickVarietyLandmark(referenceX, referenceZ, seed + this.salt())
                == TFStructures.HOLLOW_HILL_MEDIUM;
    }

    @Override
    public StructurePlacementType<?> type() {
        return ModStructures.MEDIUM_HILL_FREQUENCY.get();
    }
}
