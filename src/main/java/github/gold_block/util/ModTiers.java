package github.gold_block.util;

import github.gold_block.registry.ModItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

/**
 * 本模组的工具材质。
 *
 * <p>1.21.1 用 {@link SimpleTier}，第一个参数是「不能采集的方块标签」。
 * 原项目用的是 1.20.1 的 {@code ForgeTier} + {@code TierSortingRegistry}，
 * 以及语义相反的 {@code needs_*_tool} 标签；这里直接沿用原版下界合金的
 * 不可采集集合，使自定义材质与下界合金同级。</p>
 */
public final class ModTiers {
    /** 炽铁材质：4 级、1024 耐久、9.0 速度、4.0 攻击加成、10 附魔度。 */
    public static final Tier FIERY = new SimpleTier(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            1024, 9.0F, 4.0F, 10,
            () -> Ingredient.of(ItemTags.create(ResourceLocation.fromNamespaceAndPath("twilightforest", "ingots/fiery"))));

    /** 幻影材质：4 级、1024 耐久、9.0 速度、4.0 攻击加成、15 附魔度。 */
    public static final Tier PHANTOM = new SimpleTier(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            1024, 9.0F, 4.0F, 15,
            () -> Ingredient.of(ModItems.PHANTOM_INGOT.get()));

    /**
     * 骑士金属材质。
     *
     * <p>数值对齐暮色森林 1.21.1 {@code TFToolMaterials.KNIGHTMETAL}：
     * 512 耐久、8.0 挖掘速度、+3 攻击、8 附魔度。
     * 采集等级与钻石同级（暮色森林把 {@code INCORRECT_FOR_DIAMOND_TOOL}
     * 并入自己的 {@code incorrect_for_knightmetal_tool}）。
     * 修复材料用标签而不是直接引用物品常量，避免把模组绑定到
     * 某个可能缺少该物品的暮色森林发布版本。</p>
     */
    public static final Tier KNIGHTMETAL = new SimpleTier(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            512, 8.0F, 3.0F, 8,
            () -> Ingredient.of(ItemTags.create(
                    ResourceLocation.fromNamespaceAndPath("twilightforest", "knightmetal_ingots"))));

    private ModTiers() {
    }
}
