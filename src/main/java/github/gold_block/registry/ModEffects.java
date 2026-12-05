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

    /** 腐蚀：荒芜法师法术弹附加的降甲效果。 */
    public static final DeferredHolder<MobEffect, MobEffect> CORROSION =
            MOB_EFFECTS.register("corrosion", github.gold_block.effect.CorrosionEffect::new);

    private ModEffects() {
    }
}
