package github.gold_block.mixin;

import github.gold_block.entity.PhantomKnightArrow;
import net.minecraft.world.entity.projectile.AbstractArrow;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** 为幻影箭把原版箭矢重力减半。 */
@Mixin(AbstractArrow.class)
public abstract class PhantomArrowGravityMixin {
    /**
     * 1.21.1 已把 0.05 重力常量移入 {@code getDefaultGravity()}，
     * tick 内不存在可安全按 ordinal 定位的重力局部变量。
     */
    @ModifyReturnValue(method = "getDefaultGravity", at = @At("RETURN"), require = 0)
    private double twilight_dusk$halfGravity(double gravity) {
        return (Object) this instanceof PhantomKnightArrow ? gravity * 0.5D : gravity;
    }
}
