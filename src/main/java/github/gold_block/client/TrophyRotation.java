package github.gold_block.client;

import github.gold_block.TwilightDusk;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

/** 奖杯在物品栏中的自转角度（暂停时固定 -45°）。 */
@EventBusSubscriber(modid = TwilightDusk.MODID, value = Dist.CLIENT)
public final class TrophyRotation {
    private static final float PAUSED_ANGLE = -45.0F;
    private static int ticker;
    private static float rotation = PAUSED_ANGLE;

    private TrophyRotation() {
    }

    public static float get() {
        return Minecraft.getInstance().isPaused() ? PAUSED_ANGLE : rotation;
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.isPaused()) {
            return;
        }
        ticker = ticker >= 359 ? 0 : ticker + 1;
        rotation = ticker;
    }
}
