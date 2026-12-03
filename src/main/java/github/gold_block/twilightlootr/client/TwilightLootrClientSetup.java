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

/**
 * Lootr Boss 箱子客户端渲染注册（1.21.1）。
 *
 * <p>方块实体渲染器使用自定义的 {@link TFLootrBossChestRenderer}（继承 Lootr 渲染器
 * 并覆写 {@code getMaterial}），以显示本模组自己的 {@code boss_chest*.png} 贴图，
 * 而非 Lootr 默认贴图；物品渲染仍复用 {@link LootrChestItemRenderer}。
 * 整体仅在 {@code lootr} 加载时生效。</p>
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
        event.registerBlockEntityRenderer(TLBlockEntities.BOSS_CHEST.get(), TFLootrBossChestRenderer::new);
        TwilightDusk.LOGGER.info("Registered TFLootrBossChestRenderer for twilight_dusk:boss_chest");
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
