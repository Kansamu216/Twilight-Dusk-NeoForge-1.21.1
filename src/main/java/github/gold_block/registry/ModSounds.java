package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(Registries.SOUND_EVENT, TwilightDusk.MODID);

    public static final DeferredHolder<SoundEvent, SoundEvent> TOWER_SPIRIT_AMBIENT = register("tower_spirit_ambient");
    public static final DeferredHolder<SoundEvent, SoundEvent> TOWER_SPIRIT_HURT = register("tower_spirit_hurt");
    public static final DeferredHolder<SoundEvent, SoundEvent> TOWER_SPIRIT_DEATH = register("tower_spirit_death");
    public static final DeferredHolder<SoundEvent, SoundEvent> SPIRIT_HARNESS_EQUIP = register("tower_spirit_harness_equip");
    public static final DeferredHolder<SoundEvent, SoundEvent> SPIRIT_HARNESS_UNEQUIP = register("tower_spirit_harness_unequip");
    public static final DeferredHolder<SoundEvent, SoundEvent> SPEAR_USE = register("spear_use");
    public static final DeferredHolder<SoundEvent, SoundEvent> SPEAR_ATTACK = register("spear_attack");
    public static final DeferredHolder<SoundEvent, SoundEvent> SPEAR_HIT = register("spear_hit");

    private static DeferredHolder<SoundEvent, SoundEvent> register(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(TwilightDusk.id(name)));
    }

    private ModSounds() {
    }
}
