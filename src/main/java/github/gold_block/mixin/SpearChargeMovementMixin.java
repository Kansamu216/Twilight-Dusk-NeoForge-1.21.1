package github.gold_block.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import github.gold_block.item.KnightSpearItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** 保留长矛蓄力时的移动输入与冲刺能力。 */
@Mixin(LocalPlayer.class)
public class SpearChargeMovementMixin {
    @WrapOperation(method = "aiStep", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/player/LocalPlayer;isUsingItem()Z"))
    private boolean twilight_dusk$keepChargeInput(LocalPlayer player, Operation<Boolean> original) {
        boolean usingItem = original.call(player);
        return usingItem && !twilight_dusk$chargingSpear(player);
    }

    @WrapOperation(method = "canStartSprinting", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/player/LocalPlayer;isUsingItem()Z"))
    private boolean twilight_dusk$allowSprintWhileCharging(LocalPlayer player, Operation<Boolean> original) {
        boolean usingItem = original.call(player);
        return usingItem && !twilight_dusk$chargingSpear(player);
    }

    @Inject(method = "aiStep", at = @At("TAIL"), require = 0)
    private void twilight_dusk$startSprintWhileCharging(CallbackInfo ci) {
        LocalPlayer player = (LocalPlayer) (Object) this;
        if (player.isSprinting() || !twilight_dusk$chargingSpear(player) || player.isPassenger()) {
            return;
        }
        if (!Minecraft.getInstance().options.keySprint.isDown() || player.isFallFlying()) {
            return;
        }
        if (!player.input.hasForwardImpulse() || (player.isInWater() && !player.isUnderWater())) {
            return;
        }
        player.setSprinting(true);
    }

    @Unique
    private static boolean twilight_dusk$chargingSpear(LocalPlayer player) {
        if (!player.isUsingItem()) {
            return false;
        }
        ItemStack stack = player.getUseItem();
        return stack.getItem() instanceof KnightSpearItem;
    }
}
