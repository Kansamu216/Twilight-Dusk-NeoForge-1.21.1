package github.gold_block.item;

import github.gold_block.util.Tooltips;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.TooltipFlag;

/**
 * 废土之刃：荒芜法师第二阶段手持武器。
 *
 * <p>1.20.1 的 {@code SwordItem(Tier, int, float, Properties)} 在 1.21.1 改为
 * {@code SwordItem(Tier, Properties.attributes(SwordItem.createAttributes(...)))}，
 * 数值与原实现一致：铁级 + 5 额外伤害、-2.4 攻速。</p>
 */
public class WastelandBladeItem extends SwordItem {
    public WastelandBladeItem(Properties properties) {
        super(Tiers.IRON, properties.attributes(SwordItem.createAttributes(Tiers.IRON, 5, -2.4F)));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        Tooltips.append(this, tooltip);
    }
}
