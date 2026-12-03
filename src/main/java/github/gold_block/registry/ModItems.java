package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import net.minecraft.sounds.SoundEvents;
import github.gold_block.item.BurstScepterItem;
import github.gold_block.item.TimeWatchItem;
import github.gold_block.item.medal.BlazingMedalItem;
import github.gold_block.item.medal.FrigidMedalItem;
import github.gold_block.item.medal.KnightMedalItem;
import github.gold_block.item.medal.MedalAttributes;
import github.gold_block.item.medal.MedalItem;
import github.gold_block.item.medal.TwilightMedalItem;
import github.gold_block.item.FieryAxeItem;
import github.gold_block.item.FieryScytheItem;
import github.gold_block.item.FieryShovelItem;
import github.gold_block.item.FrostyPickItem;
import github.gold_block.item.KnightArrowItem;
import github.gold_block.item.KnightHammerItem;
import github.gold_block.item.KnightSpearItem;
import github.gold_block.item.PhantomKnightSpearItem;
import github.gold_block.item.MagicSwordItem;
import github.gold_block.item.NagaCurvedSwordItem;
import github.gold_block.item.PhantomAxeItem;
import github.gold_block.item.PhantomPickaxeItem;
import github.gold_block.item.PhantomSwordItem;
import github.gold_block.item.TowerDestroyerItem;
import github.gold_block.util.ModTiers;
import github.gold_block.item.SpiritHarnessItem;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.MobBucketItem;
import net.minecraft.world.item.Rarity;
import top.theillusivec4.curios.common.CuriosRegistry;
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

    /**
     * 迷宫凝胶：暮光青蛙击杀迷宫史莱姆时掉落的专属材料。
     *
     * <p>这是本模组自有物品，**不是** TW 1.21.1 的原生内容——1.21.1 的迷宫史莱姆
     * 战利品表只掉 {@code minecraft:slime_ball}，既没有 maze_gel 也没有 maze_slime_ball。
     * 因此不能像药水瓶/骨灰盒那样交给暮色森林原生实现，必须由本模组注册。</p>
     */
    public static final DeferredItem<Item> MAZE_GEL = ITEMS.registerSimpleItem("maze_gel");
    public static final DeferredItem<Item> RUSTED_IRON_SHEET = ITEMS.registerSimpleItem("rusted_iron_sheet");
    public static final DeferredItem<Item> AURORA_ICE_HEART = ITEMS.registerSimpleItem("aurora_ice_heart");

    public static final DeferredItem<Item> DUSK_FROG_SPAWN_EGG = ITEMS.register("dusk_frog_spawn_egg",
            () -> new SpawnEggItem(ModEntities.DUSK_FROG.get(), 0x2E3319, 0xA7C64C, new Item.Properties()));
    public static final DeferredItem<Item> SUNSET_ELF_SPAWN_EGG = ITEMS.register("sunset_elf_spawn_egg",
            () -> new SpawnEggItem(ModEntities.SUNSET_ELF.get(), 0xC675E8, 0xFFF4A0, new Item.Properties()));

    public static final DeferredItem<Item> DUSK_TADPOLE_BUCKET = ITEMS.register("dusk_tadpole_bucket",
            () -> new MobBucketItem(ModEntities.DUSK_TADPOLE.get(), Fluids.WATER,
                    SoundEvents.BUCKET_EMPTY_FISH, new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> PHANTOM_SWORD = ITEMS.register("phantom_sword",
            () -> new PhantomSwordItem(ModTiers.PHANTOM, 4, -2.4F,
                    new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> PHANTOM_PICKAXE = ITEMS.register("phantom_pickaxe",
            () -> new PhantomPickaxeItem(ModTiers.PHANTOM, 2, -2.8F,
                    new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> PHANTOM_AXE = ITEMS.register("phantom_axe",
            () -> new PhantomAxeItem(ModTiers.PHANTOM, 8.0F, -3.0F,
                    new Item.Properties().rarity(Rarity.UNCOMMON)));

    public static final DeferredItem<Item> MEDAL = ITEMS.register("medal",
            () -> new MedalItem(medalProperties(MedalKind.MEDAL)));
    public static final DeferredItem<Item> TWILIGHT_MEDAL = ITEMS.register("twilight_medal",
            () -> new TwilightMedalItem(medalProperties(MedalKind.TWILIGHT)));
    public static final DeferredItem<Item> FRIGID_MEDAL = ITEMS.register("frigid_medal",
            () -> new FrigidMedalItem(medalProperties(MedalKind.FRIGID)));
    public static final DeferredItem<Item> BLAZING_MEDAL = ITEMS.register("blazing_medal",
            () -> new BlazingMedalItem(medalProperties(MedalKind.BLAZING)));
    public static final DeferredItem<Item> KNIGHT_MEDAL = ITEMS.register("knight_medal",
            () -> new KnightMedalItem(medalProperties(MedalKind.KNIGHT)));
    public static final DeferredItem<Item> TIME_WATCH = ITEMS.register("time_watch",
            () -> new TimeWatchItem(new Item.Properties().rarity(Rarity.UNCOMMON)));

    public static final DeferredItem<Item> FIERY_AXE = ITEMS.register("fiery_axe",
            () -> new FieryAxeItem(ModTiers.FIERY, 8.0F, -3.0F,
                    new Item.Properties().fireResistant().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> FIERY_SHOVEL = ITEMS.register("fiery_shovel",
            () -> new FieryShovelItem(ModTiers.FIERY, 2.5F, -3.0F,
                    new Item.Properties().fireResistant().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> FIERY_SCYTHE = ITEMS.register("fiery_scythe",
            () -> new FieryScytheItem(ModTiers.FIERY, 5, -2.8F,
                    new Item.Properties().fireResistant().rarity(Rarity.UNCOMMON)));

    public static final DeferredItem<Item> KNIGHT_HAMMER = ITEMS.register("knight_hammer",
            () -> new KnightHammerItem(new Item.Properties().rarity(Rarity.UNCOMMON)));

    public static final DeferredItem<Item> FROSTY_PICK = ITEMS.register("frosty_pick",
            () -> new FrostyPickItem(new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> TOWER_DESTROYER = ITEMS.register("tower_destroyer",
            () -> new TowerDestroyerItem(new Item.Properties().rarity(Rarity.UNCOMMON)));

    public static final DeferredItem<Item> MAGIC_SWORD = ITEMS.register("magic_sword",
            () -> new MagicSwordItem(new Item.Properties().durability(250).rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> NAGA_CURVED_SWORD = ITEMS.register("naga_curved_sword",
            () -> new NagaCurvedSwordItem(new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> BURST_SCEPTER = ITEMS.register("burst_scepter",
            () -> new BurstScepterItem(new Item.Properties().durability(99).rarity(Rarity.UNCOMMON)));

    public static final DeferredItem<Item> KNIGHT_SPEAR = ITEMS.register("knight_spear",
            () -> new KnightSpearItem(new Item.Properties().durability(1240).rarity(Rarity.UNCOMMON)));

    public static final DeferredItem<Item> PHANTOM_KNIGHT_SPEAR = ITEMS.register("phantom_knight_spear",
            () -> new PhantomKnightSpearItem(new Item.Properties().durability(1240).rarity(Rarity.RARE)));

    public static final DeferredItem<Item> KNIGHT_ARROW = ITEMS.register("knight_arrow",
            () -> new KnightArrowItem(false, new Item.Properties()));
    public static final DeferredItem<Item> PHANTOM_KNIGHT_ARROW = ITEMS.register("phantom_knight_arrow",
            () -> new KnightArrowItem(true, new Item.Properties()));

    public static final DeferredItem<Item> GOBLIN_DRUID_SPAWN_EGG = ITEMS.register("goblin_druid_spawn_egg",
            () -> new SpawnEggItem(ModEntities.GOBLIN_DRUID.get(), 0x405124, 0x798047, new Item.Properties()));

    public static final DeferredItem<Item> STRONGHOLD_SLIME_SPAWN_EGG = ITEMS.register("stronghold_slime_spawn_egg",
            () -> new SpawnEggItem(ModEntities.STRONGHOLD_SLIME.get(), 0x526042, 0x262626, new Item.Properties()));

    public static final DeferredItem<Item> TOWER_SPIRIT_SPAWN_EGG = ITEMS.register("tower_spirit_spawn_egg",
            () -> new SpawnEggItem(ModEntities.TOWER_SPIRIT.get(), 0xFFF0E9, 0xE66F68, new Item.Properties()));

    /** 16 色挽具，颜色作为物品字段保存，装备与装卸由高塔乐魂处理。 */
    public static final Map<DyeColor, DeferredItem<Item>> SPIRIT_HARNESSES = registerHarnesses();

    private static Map<DyeColor, DeferredItem<Item>> registerHarnesses() {
        Map<DyeColor, DeferredItem<Item>> harnesses = new EnumMap<>(DyeColor.class);
        for (DyeColor color : DyeColor.values()) {
            harnesses.put(color, ITEMS.register(color.getName() + "_harness",
                    () -> new SpiritHarnessItem(color, new Item.Properties().stacksTo(1))));
        }
        return Collections.unmodifiableMap(harnesses);
    }

    private ModItems() {
    }

    /** 勋章属性写在 Curios 数据组件里，Curios 9.5.1 只读组件、不再调用 ICurio 两参方法。 */
    private static Item.Properties medalProperties(MedalKind kind) {
        return new Item.Properties().rarity(Rarity.UNCOMMON)
                .component(CuriosRegistry.CURIO_ATTRIBUTE_MODIFIERS.get(), MedalAttributes.forKind(kind));
    }

    /** 勋章种类，用于在注册前生成对应的属性组件。 */
    public enum MedalKind { MEDAL, TWILIGHT, FRIGID, BLAZING, KNIGHT }
}
