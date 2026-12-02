package github.gold_block.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import github.gold_block.item.KnightSpearItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 让准星选取跟随长矛的攻击距离。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code mixin/SpearPickMixin}：
 * 手持长矛时把实体选取距离放宽到长矛最大距离，
 * 并在选取结束后剔除最小攻击距离以内的目标。</p>
 */
@Mixin(GameRenderer.class)
public abstract class SpearPickMixin {
    @Shadow
    private Minecraft minecraft;

    @WrapOperation(method = "pick", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/player/LocalPlayer;getEntityReach()D"))
    private double twilight_dusk$spearEntityReach(LocalPlayer player, Operation<Double> original) {
        double reach = original.call(player);
        if (player.getMainHandItem().getItem() instanceof KnightSpearItem) {
            return KnightSpearItem.maxReach(player);
        }
        return reach;
    }

    @Inject(method = "pick", at = @At("RETURN"), require = 0)
    private void twilight_dusk$enforceSpearMinReach(CallbackInfo ci) {
        LocalPlayer player = this.minecraft.player;
        Entity crosshair = this.minecraft.crosshairPickEntity;
        if (crosshair == null || player == null) {
            return;
        }
        if (!(player.getMainHandItem().getItem() instanceof KnightSpearItem)) {
            return;
        }
        double minRange = KnightSpearItem.minReach(player);
        if (player.distanceToSqr(crosshair) < minRange * minRange) {
            this.minecraft.crosshairPickEntity = null;
        }
    }
}
