package github.gold_block.mixin;

import github.gold_block.item.KnightSpearItem;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 长矛命中期间抑制原版击退。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code mixin/SpearKnockbackMixin}：
 * 长矛自行施加击退，命中过程中通过 {@link KnightSpearItem#isSuppressingKnockback} 标记，
 * 让原版 {@code knockback} 提前返回，避免两段击退叠加。</p>
 */
@Mixin(LivingEntity.class)
public class SpearKnockbackMixin {
    @Inject(method = "knockback(DDD)V", at = @At("HEAD"), cancellable = true, require = 0)
    private void twilight_dusk$skipSpearKnockback(double strength, double x, double z, CallbackInfo ci) {
        if (KnightSpearItem.isSuppressingKnockback((LivingEntity) (Object) this)) {
            ci.cancel();
        }
    }
}
