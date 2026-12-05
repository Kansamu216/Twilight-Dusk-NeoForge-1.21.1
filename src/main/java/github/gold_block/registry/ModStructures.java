package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import github.gold_block.worldgen.MediumHillFrequencyPlacement;
import github.gold_block.worldgen.RuinsStructure;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * 注册可供结构 / 结构集 JSON 使用的结构类型与候选位置分布规则。
 * <p>1.21.1 起结构系统改为数据驱动 + MapCodec：
 * {@link StructureType} 与 {@link StructurePlacementType} 的 codec() 均返回 {@code MapCodec}。</p>
 */
public final class ModStructures {

    public static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_TYPE, TwilightDusk.MODID);
    public static final DeferredRegister<StructurePlacementType<?>> STRUCTURE_PLACEMENT_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_PLACEMENT, TwilightDusk.MODID);

    /** 以模板池拼装的遗迹结构（cave / grave / library 共用）。 */
    public static final DeferredHolder<StructureType<?>, StructureType<RuinsStructure>> RUINS =
            STRUCTURE_TYPES.register("ruins", () -> () -> RuinsStructure.CODEC);

    /** 荒野法师庭院：固定偏移的大型地表结构，与遗迹结构分开以免影响既有三结构。 */
    public static final DeferredHolder<StructureType<?>, StructureType<github.gold_block.worldgen.CourtyardStructure>>
            COURTYARD = STRUCTURE_TYPES.register("courtyard",
            () -> () -> github.gold_block.worldgen.CourtyardStructure.CODEC);

    /** 在地标网格中抽选中型矿山候选位置的结构集分布规则。 */
    public static final DeferredHolder<StructurePlacementType<?>, StructurePlacementType<MediumHillFrequencyPlacement>> MEDIUM_HILL_FREQUENCY =
            STRUCTURE_PLACEMENT_TYPES.register("medium_hill_frequency",
                    () -> () -> MediumHillFrequencyPlacement.CODEC);

    private ModStructures() {
    }
}
