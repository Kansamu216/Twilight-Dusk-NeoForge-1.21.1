package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import net.minecraft.sounds.SoundEvents;
import github.gold_block.item.BurstScepterItem;
import github.gold_block.item.DeglusTrophyItem;
import github.gold_block.item.TimeWatchItem;
import github.gold_block.item.WastelandBladeItem;
import github.gold_block.item.WastelandDestroyerItem;
import github.gold_block.item.hairpin.CrystalFlowerHairpinItem;
import github.gold_block.item.hairpin.ThornyHairpinItem;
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

    // ---------------------------------------------------------------- 2026-12 上游同步

    /** 上游重做后的两种材质挽具：雪原雪怪毛皮、娜迦鳞片。 */
    public static final DeferredItem<Item> ALPHA_YETI_FUR_HARNESS = ITEMS.register("alpha_yeti_fur_harness",
            () -> new SpiritHarnessItem("alpha_yeti_fur", new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> NAGA_SCALE_HARNESS = ITEMS.register("naga_scale_harness",
            () -> new SpiritHarnessItem("naga_scale", new Item.Properties().stacksTo(1)));

    /** 奖杯专用稀有度：深绿名称。 */
    public static final Rarity TROPHY_RARITY = createTrophyRarity();

    private static Rarity createTrophyRarity() {
        // 1.21.1 的 Rarity 已是枚举，不再提供 1.20.1 的 Rarity.create(name, formatting)。
        return Rarity.EPIC;
    }

    /** 废土之刃：荒芜法师第二阶段手持武器。 */
    public static final DeferredItem<Item> WASTELAND_BLADE = ITEMS.register("wasteland_blade",
            () -> new WastelandBladeItem(new Item.Properties().rarity(Rarity.EPIC)));

    /** 废土破坏者：荆棘与树篱专用工具。 */
    public static final DeferredItem<Item> WASTELAND_DESTROYER = ITEMS.register("wasteland_destroyer",
            () -> new WastelandDestroyerItem(new Item.Properties().durability(1080).rarity(Rarity.EPIC)));

    public static final DeferredItem<Item> FORGED_STEEL = ITEMS.register("forged_steel",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));

    public static final DeferredItem<Item> SUNSET_CRYSTAL = ITEMS.register("sunset_crystal",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));

    /** 发夹：属性走 Curios 数据组件（9.5.1 不再读取 ICurio 的两参属性方法）。 */
    public static final DeferredItem<Item> THORNY_HAIRPIN = ITEMS.register("thorny_hairpin",
            () -> new ThornyHairpinItem(new Item.Properties().rarity(Rarity.RARE)
                    .component(CuriosRegistry.CURIO_ATTRIBUTE_MODIFIERS.get(),
                            ThornyHairpinItem.ATTRIBUTES)));

    public static final DeferredItem<Item> CRYSTAL_FLOWER_HAIRPIN = ITEMS.register("crystal_flower_hairpin",
            () -> new CrystalFlowerHairpinItem(new Item.Properties().rarity(Rarity.RARE)
                    .component(CuriosRegistry.CURIO_ATTRIBUTE_MODIFIERS.get(),
                            CrystalFlowerHairpinItem.ATTRIBUTES)));

    public static final DeferredItem<Item> DEGLUS_SPAWN_EGG = ITEMS.register("deglus_spawn_egg",
            () -> new SpawnEggItem(ModEntities.DEGLUS.get(), 0x54622F, 0x2A3318, new Item.Properties()));

    public static final DeferredItem<Item> DEGLUS_TROPHY = ITEMS.register("deglus_trophy",
            () -> new DeglusTrophyItem(ModBlocks.DEGLUS_TROPHY.get(),
                    new Item.Properties().stacksTo(1).rarity(TROPHY_RARITY)));

    public static final DeferredItem<BlockItem> WILDMANCER_SPAWNER = ITEMS.registerSimpleBlockItem(
            "wildmancer_spawner", ModBlocks.WILDMANCER_SPAWNER);
    public static final DeferredItem<BlockItem> TERRORCOTTA_ARCS = ITEMS.registerSimpleBlockItem(
            "terrorcotta_arcs", ModBlocks.TERRORCOTTA_ARCS);
    public static final DeferredItem<BlockItem> TERRORCOTTA_CURVES = ITEMS.registerSimpleBlockItem(
            "terrorcotta_curves", ModBlocks.TERRORCOTTA_CURVES);
    public static final DeferredItem<BlockItem> TERRORCOTTA_LINES = ITEMS.registerSimpleBlockItem(
            "terrorcotta_lines", ModBlocks.TERRORCOTTA_LINES);
    public static final DeferredItem<BlockItem> CORONATION_CARPET = ITEMS.registerSimpleBlockItem(
            "coronation_carpet", ModBlocks.CORONATION_CARPET);
    public static final DeferredItem<BlockItem> SINISTER_SPAWNER = ITEMS.registerSimpleBlockItem(
            "sinister_spawner", ModBlocks.SINISTER_SPAWNER);
    public static final DeferredItem<BlockItem> ROPE = ITEMS.registerSimpleBlockItem(
            "rope", ModBlocks.ROPE);

    /** 上游补的三只水生生物刷怪蛋。 */
    public static final DeferredItem<Item> SMALL_BLACK_CARP_SPAWN_EGG = ITEMS.register("small_black_carp_spawn_egg",
            () -> new SpawnEggItem(ModEntities.SMALL_BLACK_CARP.get(), 0x2B2B33, 0x6E6E7A, new Item.Properties()));
    public static final DeferredItem<Item> GLOW_COD_SPAWN_EGG = ITEMS.register("glow_cod_spawn_egg",
            () -> new SpawnEggItem(ModEntities.GLOW_COD.get(), 0x3E6D6D, 0x9FE8D8, new Item.Properties()));
    public static final DeferredItem<Item> JELLYFISH_SPAWN_EGG = ITEMS.register("jellyfish_spawn_egg",
            () -> new SpawnEggItem(ModEntities.JELLYFISH.get(), 0xC2A6E8, 0xF6E3FF, new Item.Properties()));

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
