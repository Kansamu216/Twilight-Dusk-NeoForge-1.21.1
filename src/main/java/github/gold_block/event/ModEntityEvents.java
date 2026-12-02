package github.gold_block.event;

import github.gold_block.TwilightDusk;
import github.gold_block.entity.DuskFrog;
import github.gold_block.entity.DuskTadpole;
import github.gold_block.registry.ModEntities;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Tadpole;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

public final class ModEntityEvents {
    private ModEntityEvents() {
    }

    public static void register(IEventBus modEventBus) {
        modEventBus.addListener(ModEntityEvents::registerAttributes);
        modEventBus.addListener(ModEntityEvents::registerSpawnPlacements);
    }

    private static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.DUSK_FROG, Frog.createAttributes().build());
        event.put(ModEntities.DUSK_TADPOLE, Tadpole.createAttributes().build());
    }

    private static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(ModEntities.DUSK_FROG, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DuskFrog::checkFrogSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(ModEntities.DUSK_TADPOLE, SpawnPlacementTypes.IN_WATER,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DuskTadpole::checkTadpoleSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }
}
