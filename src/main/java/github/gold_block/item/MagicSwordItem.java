package github.gold_block.item;

import github.gold_block.util.Tooltips;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.TooltipFlag;

/** 役法之刃：铁级剑，金锭修复。 */
public class MagicSwordItem extends SwordItem {
    public MagicSwordItem(Properties properties) {
        // 玩家基础 1 + 铁材质 2 + 参数 4 = 7；基础攻速 4 - 2.3 = 1.7。
        super(Tiers.IRON, properties.attributes(SwordItem.createAttributes(Tiers.IRON, 4, -2.3F)));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        Tooltips.append(this, tooltip);
    }
}
