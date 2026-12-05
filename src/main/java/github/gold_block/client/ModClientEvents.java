package github.gold_block.client;

import github.gold_block.TwilightDusk;
import github.gold_block.registry.ModBlocks;
import github.gold_block.registry.ModEntities;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.FrogRenderer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import twilightforest.client.renderer.entity.CustomProjectileTextureRenderer;
import twilightforest.client.renderer.entity.DefaultArrowRenderer;
import twilightforest.init.TFEntities;

@EventBusSubscriber(modid = TwilightDusk.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModClientEvents {

    @SubscribeEvent
    public static void onRegisterLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(GoblinDruidRenderer.LAYER, GoblinDruidModel::createBodyLayer);
        event.registerLayerDefinition(TowerSpiritRenderer.LAYER, TowerSpiritModel::createBodyLayer);
        event.registerLayerDefinition(TowerSpiritRenderer.BABY_LAYER, TowerSpiritModel::createBabyBodyLayer);
        event.registerLayerDefinition(SpiritHarnessLayer.LAYER, SpiritHarnessLayer::createLayer);
        event.registerLayerDefinition(DeglusRenderer.LAYER, DeglusModel::createBodyLayer);
        event.registerLayerDefinition(DeglusTrophyRenderer.HEAD_LAYER, DeglusTrophyModel::createHeadLayer);
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.GOBLIN_DRUID.get(), GoblinDruidRenderer::new);
        event.registerEntityRenderer(ModEntities.STRONGHOLD_SLIME.get(), StrongholdSlimeRenderer::new);
        event.registerEntityRenderer(ModEntities.TOWER_SPIRIT.get(), TowerSpiritRenderer::new);
        event.registerEntityRenderer(ModEntities.SUNSET_ELF.get(), SunsetElfRenderer::new);
        event.registerEntityRenderer(ModEntities.DUSK_FROG.get(), FrogRenderer::new);
        event.registerEntityRenderer(ModEntities.KNIGHT_ARROW.get(), DefaultArrowRenderer::new);
        event.registerEntityRenderer(ModEntities.PHANTOM_KNIGHT_ARROW.get(), DefaultArrowRenderer::new);
        event.registerEntityRenderer(ModEntities.DUSK_TADPOLE.get(), DuskTadpoleRenderer::new);
        event.registerEntityRenderer(TFEntities.SNOW_QUEEN.get(), AbaiQueenRenderer::new);
        event.registerEntityRenderer(ModEntities.LOYAL_ABAI.get(), LoyalAbaiRenderer::new);
        event.registerEntityRenderer(ModEntities.BURST_BOLT.get(),
                ctx -> new CustomProjectileTextureRenderer(ctx, BURST_BOLT_TEXTURE));
        event.registerEntityRenderer(ModEntities.DEGLUS.get(), DeglusRenderer::new);
        event.registerEntityRenderer(ModEntities.WILDMANCER_BOLT.get(),
                ctx -> new CustomProjectileTextureRenderer(ctx, WILDMANCER_BOLT_TEXTURE));
        event.registerBlockEntityRenderer(github.gold_block.registry.ModBlockEntities.DEGLUS_TROPHY.get(),
                DeglusTrophyRenderer::new);
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> ItemBlockRenderTypes.setRenderLayer(ModBlocks.DUSK_FROGSPAWN.get(), RenderType.cutout()));
        event.enqueueWork(() -> top.theillusivec4.curios.api.client.CuriosRendererRegistry.register(
                github.gold_block.registry.ModItems.DEGLUS_TROPHY.get(),
                github.gold_block.compat.curios.DeglusTrophyCurioRenderer::new));
    }

    private static final ResourceLocation BURST_BOLT_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(TwilightDusk.MODID, "textures/entity/burst_bolt.png");
    private static final ResourceLocation WILDMANCER_BOLT_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(TwilightDusk.MODID,
                    "textures/entity/deglus/wildmancer_bolt.png");
}
