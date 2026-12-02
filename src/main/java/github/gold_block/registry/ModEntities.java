package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import github.gold_block.entity.DuskFrog;
import github.gold_block.entity.DuskTadpole;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, TwilightDusk.MODID);
    public static final DeferredHolder<EntityType<?>, EntityType<DuskFrog>> DUSK_FROG = ENTITY_TYPES.register(
            "dusk_frog", () -> EntityType.Builder.of(DuskFrog::new, MobCategory.CREATURE)
                    .sized(0.5F, 0.5F).clientTrackingRange(10).build("twilight_dusk:dusk_frog"));
    public static final DeferredHolder<EntityType<?>, EntityType<DuskTadpole>> DUSK_TADPOLE = ENTITY_TYPES.register(
            "dusk_tadpole", () -> EntityType.Builder.of(DuskTadpole::new, MobCategory.CREATURE)
                    .sized(0.4F, 0.3F).clientTrackingRange(10).build("twilight_dusk:dusk_tadpole"));

    private ModEntities() {
    }
}
