package github.gold_block.item;

import github.gold_block.util.Tooltips;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;

/** 幻影骑士装备，材质由注册处传入。 */
public class PhantomAxeItem extends AxeItem implements PhantomEnchantRestriction {
    public PhantomAxeItem(Tier tier, float damage, float speed, Properties properties) {
        super(tier, properties.attributes(AxeItem.createAttributes(tier, damage, speed)));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        Tooltips.append(this, tooltip);
    }
}
