package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * 音效注册。
 *
 * <p>只保留已有音频资源且已确认用途的条目。高塔乐魂、幽魂幼体等音效随对应实体迁移时
 * 再一并加入资源与注册，避免出现「已注册但无音频文件」的悬空引用。</p>
 */
public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(Registries.SOUND_EVENT, TwilightDusk.MODID);

    public static final DeferredHolder<SoundEvent, SoundEvent> SPEAR_USE = register("spear_use");
    public static final DeferredHolder<SoundEvent, SoundEvent> SPEAR_ATTACK = register("spear_attack");
    public static final DeferredHolder<SoundEvent, SoundEvent> SPEAR_HIT = register("spear_hit");

    private static DeferredHolder<SoundEvent, SoundEvent> register(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(TwilightDusk.id(name)));
    }

    private ModSounds() {
    }
}
