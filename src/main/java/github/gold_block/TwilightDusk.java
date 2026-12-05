package github.gold_block;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

import github.gold_block.registry.ModBlocks;
import github.gold_block.registry.ModBlockEntities;
import github.gold_block.registry.ModMapDecorations;
import github.gold_block.registry.ModItems;
import github.gold_block.registry.ModSounds;
import github.gold_block.registry.ModCreativeTabs;
import github.gold_block.registry.ModEffects;
import github.gold_block.registry.ModLootModifiers;
import github.gold_block.registry.ModEntities;
import github.gold_block.registry.ModSpiritRecipes;
import github.gold_block.registry.ModStructures;
import github.gold_block.compat.CuriosCompat;
import github.gold_block.event.ModEntityEvents;
import github.gold_block.network.TDNetwork;
import github.gold_block.twilightlootr.init.TwilightLootrRegistry;

@Mod(TwilightDusk.MODID)
public final class TwilightDusk {
    public static final String MODID = "twilight_dusk";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }

    public TwilightDusk(IEventBus modEventBus, ModContainer modContainer) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modEventBus);
        ModMapDecorations.DECORATION_TYPES.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModSounds.SOUND_EVENTS.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
        ModEffects.MOB_EFFECTS.register(modEventBus);
        ModSpiritRecipes.SERIALIZERS.register(modEventBus);
        modEventBus.addListener(CuriosCompat::registerCapabilities);
        modEventBus.addListener(TDNetwork::register);
        ModEntities.ENTITY_TYPES.register(modEventBus);
        ModEntities.FROG_VARIANTS.register(modEventBus);
        ModEntities.SENSORS.register(modEventBus);
        ModStructures.STRUCTURE_TYPES.register(modEventBus);
        ModStructures.STRUCTURE_PLACEMENT_TYPES.register(modEventBus);
        ModLootModifiers.LOOT_MODIFIERS.register(modEventBus);
        ModEntityEvents.register(modEventBus);
        TwilightLootrRegistry.register(modEventBus);
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.COMMON, Config.SPEC);
        LOGGER.info("Twilight Dusk NeoForge 1.21.1 core registries loaded");
    }
}
