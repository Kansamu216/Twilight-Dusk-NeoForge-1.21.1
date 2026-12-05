package github.gold_block.client;

import github.gold_block.TwilightDusk;
import github.gold_block.compat.curios.DeglusCuriosCompat;
import github.gold_block.registry.ModItems;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLivingEvent;

/**
 * 戴奖杯时隐藏人类模型的头与帽层，避免与原版头部模型穿插。
 *
 * <p>对齐 Twilight Dusk 原项目 {@code client/TrophyHeadHider}：
 * 1.20.1 的 {@code RenderLivingEvent.Pre/Post} 在 1.21.1 位于
 * {@code net.neoforged.neoforge.client.event}。</p>
 */
@EventBusSubscriber(modid = TwilightDusk.MODID, value = Dist.CLIENT)
public final class TrophyHeadHider {
    private static final Map<EntityModel<?>, ModelPart[]> HIDDEN = new WeakHashMap<>();

    private TrophyHeadHider() {
    }

    @SubscribeEvent
    public static void onRenderPre(RenderLivingEvent.Pre<?, ?> event) {
        EntityModel<?> model = event.getRenderer().getModel();
        if (!(model instanceof HumanoidModel<?> humanoid) || !wearsTrophy(event.getEntity())) {
            return;
        }
        HIDDEN.put(model, new ModelPart[]{humanoid.head, humanoid.hat});
        humanoid.head.visible = false;
        humanoid.hat.visible = false;
    }

    @SubscribeEvent
    public static void onRenderPost(RenderLivingEvent.Post<?, ?> event) {
        ModelPart[] parts = HIDDEN.remove(event.getRenderer().getModel());
        if (parts == null) {
            return;
        }
        parts[0].visible = true;
        if (parts[1] != null) {
            parts[1].visible = true;
        }
    }

    private static boolean wearsTrophy(LivingEntity entity) {
        if (entity.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.DEGLUS_TROPHY.get())) {
            return true;
        }
        return ModList.get().isLoaded("curios") && DeglusCuriosCompat.isEquipped(entity);
    }
}
