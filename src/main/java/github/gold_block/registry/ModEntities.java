package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import github.gold_block.entity.DuskFrog;
import github.gold_block.entity.DuskTadpole;
import github.gold_block.entity.GoblinDruid;
import github.gold_block.entity.LakeFish;
import github.gold_block.entity.LoyalAbai;
import github.gold_block.entity.TowerSpirit;
import github.gold_block.entity.StrongholdSlime;
import github.gold_block.entity.SunsetElf;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.animal.Squid;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, TwilightDusk.MODID);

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
}
