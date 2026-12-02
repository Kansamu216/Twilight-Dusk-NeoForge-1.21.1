package github.gold_block.item;

import github.gold_block.event.KnightHammerEvents;
import github.gold_block.util.Tooltips;
import github.gold_block.util.ModTiers;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.TooltipFlag;

/**
 * 骑士战锤。
 *
 * <p>1.21.1 基础物品迁移：使用 NeoForge {@code SimpleTier} 属性，
 * 战锤暴击、下落高度和范围眩晕由后续战斗事件批次接入。</p>
 */
public class KnightHammerItem extends SwordItem implements PhantomEnchantRestriction {
    public KnightHammerItem(Properties properties) {
        super(ModTiers.KNIGHTMETAL,
                properties.attributes(SwordItem.createAttributes(ModTiers.KNIGHTMETAL, 6, -3.1F)));
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!attacker.level().isClientSide() && attacker instanceof Player player) {
            KnightHammerEvents.finishAttack(player, target);
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        Tooltips.append(this, tooltip);
    }
}
