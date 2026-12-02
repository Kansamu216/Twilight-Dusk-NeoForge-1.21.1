package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * 音效注册。
 *
 * <p>对齐 Twilight Dusk 原项目 {@code registry/ModSounds}。高塔乐魂、幽魂幼体等音效属于
 * 本模组自有内容，暮色森林本体没有对应音效，因此保留注册，并配套提供音频资源。</p>
 */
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

    public static final DeferredHolder<SoundEvent, SoundEvent> DRIED_AMBIENT = register("block.dried_ghast.ambient");
    public static final DeferredHolder<SoundEvent, SoundEvent> DRIED_AMBIENT_WATER = register("block.dried_ghast.ambient_water");
    public static final DeferredHolder<SoundEvent, SoundEvent> DRIED_BREAK = register("block.dried_ghast.break");
    public static final DeferredHolder<SoundEvent, SoundEvent> DRIED_FALL = register("block.dried_ghast.fall");
    public static final DeferredHolder<SoundEvent, SoundEvent> DRIED_PLACE = register("block.dried_ghast.place");
    public static final DeferredHolder<SoundEvent, SoundEvent> DRIED_PLACE_IN_WATER = register("block.dried_ghast.place_in_water");
    public static final DeferredHolder<SoundEvent, SoundEvent> DRIED_STEP = register("block.dried_ghast.step");
    public static final DeferredHolder<SoundEvent, SoundEvent> DRIED_TRANSITION = register("block.dried_ghast.transition");

    public static final DeferredHolder<SoundEvent, SoundEvent> SPIRIT_GOGGLES_UP = register("tower_spirit_goggles_up");
    public static final DeferredHolder<SoundEvent, SoundEvent> SPIRIT_GOGGLES_DOWN = register("tower_spirit_goggles_down");

    public static final DeferredHolder<SoundEvent, SoundEvent> GHASTLING_SPAWN = register("tower_ghastling_spawn");
    public static final DeferredHolder<SoundEvent, SoundEvent> GHASTLING_AMBIENT = register("tower_ghastling_ambient");
    public static final DeferredHolder<SoundEvent, SoundEvent> GHASTLING_HURT = register("tower_ghastling_hurt");
    public static final DeferredHolder<SoundEvent, SoundEvent> GHASTLING_DEATH = register("tower_ghastling_death");

    private static DeferredHolder<SoundEvent, SoundEvent> register(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(TwilightDusk.id(name)));
    }

    private ModSounds() {
    }
}
