package github.gold_block.item.medal;

import github.gold_block.util.Tooltips;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

/**
 * 勋章基类。
 *
 * <p>属性加成由 Curios 适配层在 {@code compat/CuriosCompat} 中提供；
 * 本类只承载物品本身与提示文本。</p>
 */
public class MedalItem extends Item {
    public MedalItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        Tooltips.append(this, tooltip);
    }
}
