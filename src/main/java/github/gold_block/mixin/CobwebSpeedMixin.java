package github.gold_block.mixin;

import github.gold_block.registry.ModItems;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 荒芜崩坏者：主手持有时不会被蜘蛛网减速。
 *
 * <p>对齐 Twilight Dusk 原项目 {@code mixin/CobwebSpeedMixin}，
 * 对应上游提交 {@code 6ee0063}「荒芜崩坏者支持树篱」。</p>
 */
@Mixin(Entity.class)
public abstract class CobwebSpeedMixin {

    @Inject(method = "makeStuckInBlock", at = @At("HEAD"), cancellable = true)
    private void twilightDusk$skipCobwebSlow(BlockState state, Vec3 multiplier, CallbackInfo ci) {
        if (!state.is(Blocks.COBWEB)) {
            return;
        }
        if ((Object) this instanceof LivingEntity living
                && living.getMainHandItem().is(ModItems.WASTELAND_DESTROYER.get())) {
            ci.cancel();
        }
    }
}
