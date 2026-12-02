package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TwilightDusk.MODID);

    public static final DeferredItem<BlockItem> DRIED_TOWER_SPIRIT = ITEMS.registerSimpleBlockItem(
            "dried_tower_spirit", ModBlocks.DRIED_TOWER_SPIRIT);
    public static final DeferredItem<BlockItem> DUSK_FROGSPAWN = ITEMS.registerSimpleBlockItem(
            "dusk_frogspawn", ModBlocks.DUSK_FROGSPAWN);

    public static final DeferredItem<Item> PHANTOM_INGOT = ITEMS.registerSimpleItem("phantom_ingot");
    public static final DeferredItem<Item> PHANTOM_ARMOR_PLATE = ITEMS.registerSimpleItem("phantom_armor_plate");
    public static final DeferredItem<Item> MAZE_GEL = ITEMS.registerSimpleItem("maze_gel");
    public static final DeferredItem<Item> EXTREME_COLD_ICE_BONES = ITEMS.registerSimpleItem("extreme_cold_ice_bones");
    public static final DeferredItem<Item> RUSTED_IRON_SHEET = ITEMS.registerSimpleItem("rusted_iron_sheet");
    public static final DeferredItem<Item> AURORA_ICE_HEART = ITEMS.registerSimpleItem("aurora_ice_heart");

    private ModItems() {
    }
}
