package github.gold_block.event;

import github.gold_block.entity.DuskFrog;
import github.gold_block.entity.DuskTadpole;
import github.gold_block.entity.SunsetElf;
import github.gold_block.entity.GoblinDruid;
import github.gold_block.entity.LoyalAbai;
import github.gold_block.entity.StrongholdSlime;
import github.gold_block.entity.TowerSpirit;
import github.gold_block.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.entity.animal.Squid;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.animal.frog.Tadpole;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

/** 实体属性与生成放置注册。 */
public final class ModEntityEvents {
    private ModEntityEvents() {
    }

    public static void register(IEventBus modEventBus) {
        modEventBus.addListener(ModEntityEvents::registerAttributes);
        modEventBus.addListener(ModEntityEvents::registerSpawnPlacements);
    }

    private static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.DUSK_FROG.get(), Frog.createAttributes().build());
        event.put(ModEntities.DUSK_TADPOLE.get(), Tadpole.createAttributes().build());
        event.put(ModEntities.SMALL_BLACK_CARP.get(), AbstractFish.createAttributes().build());
        event.put(ModEntities.GLOW_COD.get(), AbstractFish.createAttributes().build());
        event.put(ModEntities.JELLYFISH.get(), Squid.createAttributes().build());
        event.put(ModEntities.SUNSET_ELF.get(), Allay.createAttributes().build());
        event.put(ModEntities.TOWER_SPIRIT.get(), TowerSpirit.createAttributes().build());
        event.put(ModEntities.STRONGHOLD_SLIME.get(), StrongholdSlime.createAttributes().build());
        event.put(ModEntities.LOYAL_ABAI.get(), twilightforest.entity.monster.LoyalZombie.registerAttributes().build());
        event.put(ModEntities.GOBLIN_DRUID.get(), GoblinDruid.createAttributes().build());
        event.put(ModEntities.DEGLUS.get(), github.gold_block.entity.Deglus.createAttributes().build());
    }

    private static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(ModEntities.DUSK_FROG.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DuskFrog::checkDuskFrogSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(ModEntities.DUSK_TADPOLE.get(), SpawnPlacementTypes.IN_WATER,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DuskTadpole::checkDuskTadpoleSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE);

        event.register(ModEntities.SMALL_BLACK_CARP.get(), SpawnPlacementTypes.IN_WATER,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ModEntityEvents::checkInWater,
                RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(ModEntities.GLOW_COD.get(), SpawnPlacementTypes.IN_WATER,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ModEntityEvents::checkInWater,
                RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(ModEntities.JELLYFISH.get(), SpawnPlacementTypes.IN_WATER,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ModEntityEvents::checkInWater,
                RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(ModEntities.STRONGHOLD_SLIME.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, StrongholdSlime::checkStrongholdSlimeSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(ModEntities.SUNSET_ELF.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, SunsetElf::checkSunsetElfSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(ModEntities.GOBLIN_DRUID.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, GoblinDruid::checkDruidSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }

    /** 水中生成判定，供湖鱼与水母复用。 */
    private static <T extends net.minecraft.world.entity.Entity> boolean checkInWater(
            EntityType<T> type, LevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random) {
        return level.getFluidState(pos).is(FluidTags.WATER);
    }
}
