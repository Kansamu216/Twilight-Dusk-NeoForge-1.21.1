package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.MobBucketItem;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * 物品注册。
 *
 * <p>刷怪蛋与蝌蚪桶均使用 Minecraft 1.21.1 原版物品类实现：
 * 原项目在 1.20.1 使用的 {@code ForgeSpawnEggItem} 属于 Forge 专有类，迁移时不再保留。</p>
 */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TwilightDusk.MODID);

    public static final DeferredItem<BlockItem> DRIED_TOWER_SPIRIT = ITEMS.registerSimpleBlockItem(
            "dried_tower_spirit", ModBlocks.DRIED_TOWER_SPIRIT);
    public static final DeferredItem<BlockItem> DUSK_FROGSPAWN = ITEMS.registerSimpleBlockItem(
            "dusk_frogspawn", ModBlocks.DUSK_FROGSPAWN);

    public static final DeferredItem<Item> PHANTOM_INGOT = ITEMS.registerSimpleItem("phantom_ingot");
    public static final DeferredItem<Item> PHANTOM_ARMOR_PLATE = ITEMS.registerSimpleItem("phantom_armor_plate");
    public static final DeferredItem<Item> EXTREME_COLD_ICE_BONES = ITEMS.registerSimpleItem("extreme_cold_ice_bones");
    public static final DeferredItem<Item> RUSTED_IRON_SHEET = ITEMS.registerSimpleItem("rusted_iron_sheet");
    public static final DeferredItem<Item> AURORA_ICE_HEART = ITEMS.registerSimpleItem("aurora_ice_heart");

    public static final DeferredItem<Item> DUSK_FROG_SPAWN_EGG = ITEMS.register("dusk_frog_spawn_egg",
            () -> new SpawnEggItem(ModEntities.DUSK_FROG.get(), 0x2E3319, 0xA7C64C, new Item.Properties()));
    public static final DeferredItem<Item> SUNSET_ELF_SPAWN_EGG = ITEMS.register("sunset_elf_spawn_egg",
            () -> new SpawnEggItem(ModEntities.SUNSET_ELF.get(), 0xC675E8, 0xFFF4A0, new Item.Properties()));

    public static final DeferredItem<Item> DUSK_TADPOLE_BUCKET = ITEMS.register("dusk_tadpole_bucket",
            () -> new MobBucketItem(ModEntities.DUSK_TADPOLE.get(), Fluids.WATER,
                    SoundEvents.BUCKET_EMPTY_FISH, new Item.Properties().stacksTo(1)));

    private ModItems() {
    }
}
