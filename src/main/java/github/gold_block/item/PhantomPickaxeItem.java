package github.gold_block.item;

import github.gold_block.util.Tooltips;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;

/** 幻影骑士装备，材质由注册处传入。 */
public class PhantomPickaxeItem extends PickaxeItem implements PhantomEnchantRestriction {
    public PhantomPickaxeItem(Tier tier, int damage, float speed, Properties properties) {
        super(tier, properties.attributes(PickaxeItem.createAttributes(tier, damage, speed)));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        Tooltips.append(this, tooltip);
    }
}
