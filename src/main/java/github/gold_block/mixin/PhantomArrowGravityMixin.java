package github.gold_block.mixin;

import github.gold_block.entity.PhantomKnightArrow;
import net.minecraft.world.entity.projectile.AbstractArrow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * 为幻影箭把原版箭矢更新流程中的重力加速度减半。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code mixin/PhantomArrowGravityMixin}：
 * 保留重力表达式与已有处理链，只把幻影箭拿到的重力值乘以 0.5。</p>
 */
@Mixin(AbstractArrow.class)
public abstract class PhantomArrowGravityMixin {
    /** 原版箭矢重力常量，命中失败时静默降级（与原项目 require = 0 一致）。 */
    @ModifyVariable(method = "tick", at = @At("STORE"), ordinal = 0, require = 0)
    private double twilight_dusk$halfGravity(double gravity) {
        return (Object) this instanceof PhantomKnightArrow ? gravity * 0.5D : gravity;
    }
}
