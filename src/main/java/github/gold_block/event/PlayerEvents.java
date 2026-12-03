package github.gold_block.event;

import github.gold_block.TwilightDusk;
import github.gold_block.registry.ModTags;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

/** 死亡后保留带 #twilight_dusk:kept_on_death 标签的物品。 */
@EventBusSubscriber(modid = TwilightDusk.MODID)
public final class PlayerEvents {
    private PlayerEvents() {
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        if (!event.isWasDeath() || !(event.getEntity() instanceof ServerPlayer serverPlayer)
                || serverPlayer.level().getGameRules().getBoolean(GameRules.RULE_KEEPINVENTORY)) {
            return;
        }
        Inventory source = event.getOriginal().getInventory();
        Inventory target = serverPlayer.getInventory();
        for (int slot = 0; slot < source.getContainerSize(); slot++) {
            ItemStack stack = source.getItem(slot);
            if (!stack.isEmpty() && stack.is(ModTags.KEPT_ON_DEATH)) {
                target.setItem(slot, stack.copy());
            }
        }
    }
}
