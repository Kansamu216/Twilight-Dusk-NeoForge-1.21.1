package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import github.gold_block.effect.DizzinessEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** 状态效果注册。 */
public final class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, TwilightDusk.MODID);

    public static final DeferredHolder<MobEffect, MobEffect> DIZZINESS =
            MOB_EFFECTS.register("dizziness", DizzinessEffect::new);

    private ModEffects() {
    }
}
