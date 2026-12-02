package github.gold_block.item;

import github.gold_block.util.ModTiers;

/**
 * 幻影骑士长矛。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code item/PhantomKnightSpearItem}：
 * 使用幻影材质，蓄力窗口比普通长矛更早更短，伤害倍率与护甲魔法伤害更高。</p>
 */
public class PhantomKnightSpearItem extends KnightSpearItem implements PhantomEnchantRestriction {
    public PhantomKnightSpearItem(Properties properties) {
        super(ModTiers.PHANTOM, 1, 0.96F,
                SpearProfile.of(0.35F, 2.25F, 6.5F, 5.0F, 8.0F, 1.3F),
                3.0F, properties);
    }
}
