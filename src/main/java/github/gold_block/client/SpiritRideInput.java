package github.gold_block.client;

import github.gold_block.TwilightDusk;
import github.gold_block.entity.TowerSpirit;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

/** 读取本地驾驶者的上升按键；座驾位置沿用原版的驾驶同步。 */
@EventBusSubscriber(modid = TwilightDusk.MODID, value = Dist.CLIENT)
public final class SpiritRideInput {
    // 1.21.1：ClientTickEvent 拆分为 Pre/Post 子类，取代原 Forge 的 phase 字段。
    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Pre event) {
        var minecraft = Minecraft.getInstance();
        if (minecraft.player != null && minecraft.player.getVehicle() instanceof TowerSpirit spirit) {
            spirit.setAscending(spirit.getControllingPassenger() == minecraft.player && minecraft.screen == null && minecraft.options.keyJump.isDown());
        }
    }
}
