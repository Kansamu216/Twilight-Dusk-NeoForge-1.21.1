package github.gold_block.mixin;

import github.gold_block.item.KnightSpearItem;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** 长矛使用专属挥击动画时长（原项目为 20 tick）。 */
@Mixin(LivingEntity.class)
public class SpearSwingDurationMixin {
    @Inject(method = "getCurrentSwingDuration", at = @At("HEAD"), cancellable = true, require = 0)
    private void twilight_dusk$spearSwingDuration(CallbackInfoReturnable<Integer> cir) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (self.getMainHandItem().getItem() instanceof KnightSpearItem spear) {
            cir.setReturnValue(spear.getStabDurationTicks());
        }
    }
}
