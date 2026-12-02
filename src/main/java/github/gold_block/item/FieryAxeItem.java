package github.gold_block.item;

import github.gold_block.util.Tooltips;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;

/** 炽铁斧：攻击命中附加火焰粒子，点燃由战斗事件统一处理。 */
public class FieryAxeItem extends AxeItem implements FieryTool {
    public FieryAxeItem(Tier tier, float damage, float speed, Properties properties) {
        super(tier, properties.attributes(AxeItem.createAttributes(tier, damage, speed)));
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        boolean result = super.hurtEnemy(stack, target, attacker);
        if (result) {
            FieryTool.flameParticles(target);
        }
        return result;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        Tooltips.append(this, tooltip);
    }
}
