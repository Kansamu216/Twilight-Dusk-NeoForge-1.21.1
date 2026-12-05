package github.gold_block.event;

import github.gold_block.TwilightDusk;
import github.gold_block.util.EventGuard;
import github.gold_block.worldgen.CourtyardMapMarkers;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import twilightforest.item.MagicMapItem;
import twilightforest.item.mapdata.TFMagicMapData;

/**
 * 玩家携带暮色森林魔法地图时，定期把附近的荒野法师庭院标注到地图上。
 *
 * <p>对应 Twilight Dusk 原项目 {@code mixin/MagicMapInventoryTickMixin}
 * （1.20.1 用 Mixin 拦截 {@code MapItem#inventoryTick}）。1.21.1 不需要 Mixin：
 * NeoForge 提供 {@link PlayerTickEvent.Post}，这里按 40 tick 节流遍历背包即可，
 * 行为等价且不依赖目标方法签名。</p>
 */
@EventBusSubscriber(modid = TwilightDusk.MODID)
public final class MagicMapCourtyardEvents {

    private static final ResourceKey<Level> TWILIGHT_FOREST =
            ResourceKey.create(net.minecraft.core.registries.Registries.DIMENSION,
                    ResourceLocation.fromNamespaceAndPath("twilightforest", "twilight_forest"));

    private MagicMapCourtyardEvents() {
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        if (!(player.level() instanceof ServerLevel level) || !level.dimension().equals(TWILIGHT_FOREST)) {
            return;
        }
        if (!CourtyardMapMarkers.ready(level.getGameTime())) {
            return;
        }
        EventGuard.run(() -> {
            Inventory inventory = player.getInventory();
            for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
                ItemStack stack = inventory.getItem(slot);
                if (!(stack.getItem() instanceof MagicMapItem)) {
                    continue;
                }
                TFMagicMapData data = MagicMapItem.getData(stack, level);
                if (data == null || !data.dimension.equals(level.dimension())) {
                    continue;
                }
                CourtyardMapMarkers.addMarkers(level, data);
            }
        });
    }
}
