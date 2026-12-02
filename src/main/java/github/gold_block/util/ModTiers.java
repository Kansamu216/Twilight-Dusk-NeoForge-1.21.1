package github.gold_block.util;

import github.gold_block.registry.ModItems;
import net.minecraft.tags.BlockTags;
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
            () -> Ingredient.of(ModItems.PHANTOM_INGOT.get()));

    /** 幻影材质：4 级、1024 耐久、9.0 速度、4.0 攻击加成、15 附魔度。 */
    public static final Tier PHANTOM = new SimpleTier(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            1024, 9.0F, 4.0F, 15,
            () -> Ingredient.of(ModItems.PHANTOM_INGOT.get()));

    private ModTiers() {
    }
}
