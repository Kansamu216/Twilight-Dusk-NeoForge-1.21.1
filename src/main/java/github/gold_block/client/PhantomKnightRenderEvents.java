package github.gold_block.client;

import github.gold_block.TwilightDusk;
import github.gold_block.util.PhantomKnightEquipment;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLivingEvent;
import twilightforest.entity.boss.KnightPhantom;

/**
 * 幻影骑士的武器渲染替换。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code client/PhantomKnightRenderEvents}：
 * 渲染前把骑士金属武器临时换成幻影武器，渲染后恢复原物品，避免改动实体真实装备。</p>
 */
@EventBusSubscriber(modid = TwilightDusk.MODID, value = Dist.CLIENT)
public final class PhantomKnightRenderEvents {
    private static final Map<LivingEntity, ItemStack> HELD = new WeakHashMap<>();

    private PhantomKnightRenderEvents() {
    }

    @SubscribeEvent
    public static void onRenderPre(RenderLivingEvent.Pre<?, ?> event) {
        LivingEntity knight = event.getEntity();
        if (!(knight instanceof KnightPhantom)) {
            return;
        }
        Item phantom = PhantomKnightEquipment.phantomOf(knight.getMainHandItem());
        if (phantom == null) {
            return;
        }
        HELD.putIfAbsent(knight, knight.getMainHandItem());
        knight.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(phantom));
    }

    @SubscribeEvent
    public static void onRenderPost(RenderLivingEvent.Post<?, ?> event) {
        ItemStack held = HELD.remove(event.getEntity());
        if (held != null) {
            event.getEntity().setItemSlot(EquipmentSlot.MAINHAND, held);
        }
    }
}
