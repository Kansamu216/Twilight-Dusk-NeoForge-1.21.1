package github.gold_block.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import github.gold_block.registry.ModItems;
import github.gold_block.util.ArrowPenetrationMath;
import github.gold_block.util.CurioUtil;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * 荆棘发夹：佩戴者造成伤害时无视 15% 护甲减伤。
 *
 * <p>对齐 Twilight Dusk 原项目 {@code mixin/HairpinArmorMixin}。
 * {@code require = 0} 保证目标方法签名变化时不至于让整个包启动失败。</p>
 */
@Mixin(LivingEntity.class)
public abstract class HairpinArmorMixin {

    @WrapOperation(method = "actuallyHurt", require = 0,
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;getDamageAfterArmorAbsorb(Lnet/minecraft/world/damagesource/DamageSource;F)F"))
    private float twilightDusk$hairpinPenetration(LivingEntity victim, DamageSource source,
                                                  float amount, Operation<Float> original) {
        float result = original.call(victim, source, amount);
        return source.getDirectEntity() instanceof LivingEntity attacker
                && CurioUtil.isWearing(attacker, ModItems.THORNY_HAIRPIN.get())
                ? ArrowPenetrationMath.restore(amount, result, 0.15D) : result;
    }
}
