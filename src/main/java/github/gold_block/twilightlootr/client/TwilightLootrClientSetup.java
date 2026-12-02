package github.gold_block.twilightlootr.client;

import github.gold_block.TwilightDusk;
import github.gold_block.compat.LootrCompat;
import github.gold_block.twilightlootr.init.TLBlockEntities;
import github.gold_block.twilightlootr.init.TLItems;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import noobanidus.mods.lootr.common.client.item.LootrChestItemRenderer;
import noobanidus.mods.lootr.neoforge.client.block.LootrChestBlockRenderer;

/**
 * Lootr Boss 箱子客户端渲染注册（1.21.1）。
 *
 * <p>复用 Lootr 自带的 {@link LootrChestBlockRenderer} 与 {@link LootrChestItemRenderer}，
 * 避免自行维护基于 {@code ChestRenderer.getMaterial} 的自定义渲染器（该钩子在 1.21.1
 * 的方块实体渲染体系中已发生较大变化）。整体仅在 {@code lootr} 加载时生效。</p>
 */
@EventBusSubscriber(modid = TwilightDusk.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class TwilightLootrClientSetup {

    private TwilightLootrClientSetup() {
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        if (!LootrCompat.isLoaded() || !TLBlockEntities.BOSS_CHEST.isBound()) {
            return;
        }
        event.registerBlockEntityRenderer(TLBlockEntities.BOSS_CHEST.get(), LootrChestBlockRenderer::new);
    }

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        if (!LootrCompat.isLoaded() || !TLItems.BOSS_CHEST.isBound()) {
            return;
        }
        event.registerItem(new IClientItemExtensions() {
            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return LootrChestItemRenderer.getInstance();
            }
        }, TLItems.BOSS_CHEST.get());
    }
}
