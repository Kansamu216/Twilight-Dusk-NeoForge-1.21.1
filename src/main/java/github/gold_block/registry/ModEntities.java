package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import github.gold_block.entity.DuskFrog;
import github.gold_block.entity.DuskTadpole;
import github.gold_block.entity.BurstBolt;
import github.gold_block.entity.GoblinDruid;
import github.gold_block.entity.KnightArrow;
import github.gold_block.entity.PhantomKnightArrow;
import github.gold_block.entity.LakeFish;
import github.gold_block.entity.LoyalAbai;
import github.gold_block.entity.TowerSpirit;
import github.gold_block.entity.StrongholdSlime;
import github.gold_block.entity.SunsetElf;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.animal.FrogVariant;
import net.minecraft.world.entity.animal.Squid;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.world.entity.ai.sensing.SensorType;
import net.minecraft.world.entity.ai.sensing.TemptingSensor;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, TwilightDusk.MODID);

    public static final DeferredRegister<SensorType<?>> SENSORS =
            DeferredRegister.create(Registries.SENSOR_TYPE, TwilightDusk.MODID);

    /**
     * 暮光青蛙的生物群系变种注册表。
     *
     * <p>1.21.1 的 {@link FrogVariant} 是数据驱动的普通 {@code Registry}（不像 1.20.1 是
     * {@code ForgeRegistries} 里的静态注册表），可以直接追加自定义条目；
     * 原版 {@code FrogRenderer#getTextureLocation} 直接读取
     * {@code Frog#getVariant().value().texture()}，因此无需自定义渲染器。</p>
     */
    public static final DeferredRegister<FrogVariant> FROG_VARIANTS =
            DeferredRegister.create(Registries.FROG_VARIANT, TwilightDusk.MODID);

    /** 沼泽变种：贴图 {@code textures/entity/frog/swamp_frog.png}。 */
    public static final DeferredHolder<FrogVariant, FrogVariant> SWAMP_VARIANT =
            FROG_VARIANTS.register("swamp", () -> new FrogVariant(TwilightDusk.id("textures/entity/frog/swamp_frog.png")));

    /** 湖泊变种：贴图 {@code textures/entity/frog/lake_frog.png}。 */
    public static final DeferredHolder<FrogVariant, FrogVariant> LAKE_VARIANT =
            FROG_VARIANTS.register("lake", () -> new FrogVariant(TwilightDusk.id("textures/entity/frog/lake_frog.png")));

    /** 迷宫变种：贴图 {@code textures/entity/frog/labyrinth_frog.png}。 */
    public static final DeferredHolder<FrogVariant, FrogVariant> LABYRINTH_VARIANT =
            FROG_VARIANTS.register("labyrinth", () -> new FrogVariant(TwilightDusk.id("textures/entity/frog/labyrinth_frog.png")));

    public static final DeferredHolder<EntityType<?>, EntityType<DuskFrog>> DUSK_FROG = register(
            "dusk_frog", DuskFrog::new, MobCategory.CREATURE, 0.5F, 0.5F, 10);
    public static final DeferredHolder<EntityType<?>, EntityType<DuskTadpole>> DUSK_TADPOLE = register(
            "dusk_tadpole", DuskTadpole::new, MobCategory.CREATURE, 0.4F, 0.3F, 10);

    public static final DeferredHolder<EntityType<?>, EntityType<LakeFish.BlackCarp>> SMALL_BLACK_CARP = register(
            "small_black_carp", LakeFish.BlackCarp::new, MobCategory.WATER_AMBIENT, 0.46F, 0.29F, 6);
    public static final DeferredHolder<EntityType<?>, EntityType<LakeFish.GlowCod>> GLOW_COD = register(
            "glow_cod", LakeFish.GlowCod::new, MobCategory.WATER_AMBIENT, 0.42F, 0.32F, 6);
    public static final DeferredHolder<EntityType<?>, EntityType<Squid>> JELLYFISH = register(
            "jellyfish", Squid::new, MobCategory.WATER_CREATURE, 0.43F, 1.04F, 6);

    public static final DeferredHolder<EntityType<?>, EntityType<KnightArrow>> KNIGHT_ARROW = ENTITY_TYPES.register(
            "knight_arrow", () -> EntityType.Builder.<KnightArrow>of(KnightArrow::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20)
                    .build(TwilightDusk.id("knight_arrow").toString()));
    public static final DeferredHolder<EntityType<?>, EntityType<PhantomKnightArrow>> PHANTOM_KNIGHT_ARROW =
            ENTITY_TYPES.register("phantom_knight_arrow",
                    () -> EntityType.Builder.<PhantomKnightArrow>of(PhantomKnightArrow::new, MobCategory.MISC)
                            .sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20)
                            .build(TwilightDusk.id("phantom_knight_arrow").toString()));
    public static final DeferredHolder<EntityType<?>, EntityType<BurstBolt>> BURST_BOLT = ENTITY_TYPES.register(
            "burst_bolt", () -> EntityType.Builder.<BurstBolt>of(BurstBolt::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F).clientTrackingRange(4).updateInterval(10)
                    .build(TwilightDusk.id("burst_bolt").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<GoblinDruid>> GOBLIN_DRUID = register(
            "goblin_druid", GoblinDruid::new, MobCategory.MONSTER, 0.75F, 1.375F, 8);

    public static final DeferredHolder<EntityType<?>, EntityType<LoyalAbai>> LOYAL_ABAI = register(
            "loyal_abai", LoyalAbai::new, MobCategory.MONSTER, 0.6F, 1.8F, 8);

    public static final DeferredHolder<EntityType<?>, EntityType<StrongholdSlime>> STRONGHOLD_SLIME = register(
            "stronghold_slime", StrongholdSlime::new, MobCategory.MONSTER, 2.04F, 2.04F, 10);

    public static final DeferredHolder<EntityType<?>, EntityType<TowerSpirit>> TOWER_SPIRIT = register(
            "tower_spirit", TowerSpirit::new, MobCategory.CREATURE, 4.0F, 4.0F, 10);

    public static final DeferredHolder<EntityType<?>, EntityType<SunsetElf>> SUNSET_ELF = ENTITY_TYPES.register(
            "sunset_elf", () -> EntityType.Builder.of(SunsetElf::new, MobCategory.CREATURE)
                    .sized(0.35F, 0.6F)
                    .clientTrackingRange(8)
                    .updateInterval(2)
                    .build(TwilightDusk.id("sunset_elf").toString()));

    /** 荒芜法师：荒野法师庭院 Boss。 */
    public static final DeferredHolder<EntityType<?>, EntityType<github.gold_block.entity.Deglus>> DEGLUS =
            ENTITY_TYPES.register("deglus",
                    () -> EntityType.Builder.of(github.gold_block.entity.Deglus::new, MobCategory.MONSTER)
                            .sized(0.75F, 2.8875F).clientTrackingRange(10)
                            .build(TwilightDusk.id("deglus").toString()));

    /** 荒野弹：荒芜法师的远程投射物。 */
    public static final DeferredHolder<EntityType<?>, EntityType<github.gold_block.entity.WildmancerBolt>>
            WILDMANCER_BOLT = ENTITY_TYPES.register("wildmancer_bolt",
            () -> EntityType.Builder.<github.gold_block.entity.WildmancerBolt>of(
                            github.gold_block.entity.WildmancerBolt::new, MobCategory.MISC)
                    .sized(0.35F, 0.35F).clientTrackingRange(4).updateInterval(10)
                    .build(TwilightDusk.id("wildmancer_bolt").toString()));

    private static <T extends net.minecraft.world.entity.Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(
            String name, EntityType.EntityFactory<T> factory, MobCategory category,
            float width, float height, int trackingRange) {
        return ENTITY_TYPES.register(name, () -> EntityType.Builder.of(factory, category)
                .sized(width, height)
                .clientTrackingRange(trackingRange)
                .build(TwilightDusk.id(name).toString()));
    }

    private ModEntities() {
    }

    /** 暮光青蛙的引诱感应器：以萤火虫/蝉方块物品为引诱物。 */
    public static final DeferredHolder<SensorType<?>, SensorType<TemptingSensor>> DUSK_FROG_TEMPTATIONS =
            SENSORS.register("dusk_frog_temptations",
                    () -> new SensorType<>(() -> new TemptingSensor(
                            github.gold_block.entity.DuskFrogAi.BREEDING_ITEM)));
}
