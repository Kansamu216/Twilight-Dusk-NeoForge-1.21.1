package github.gold_block.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import github.gold_block.entity.TowerSpirit;
import net.minecraft.client.Camera;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

/**
 * 为高塔乐魂乘客提供第三人称相机距离，仍由相机执行方块遮挡检测。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code mixin/TowerSpiritCameraMixin}：
 * 在 {@code Camera#setup} 里，把传给 {@code getMaxZoom} 的基础距离常量（{@code 4.0}）
 * 替换为至少 {@link TowerSpirit#getPassengerCameraDistance()} 的值。</p>
 *
 * <p>1.21.1 的实际调用形态为
 * {@code this.getMaxZoom(ClientHooks.getDetachedCameraDistance(this, thirdPersonReverse, f, 4.0F) * f)}，
 * 其中 {@code 4.0F} 是内联 {@code float} 常量（字节码 {@code ldc float 4.0f}）。
 * 这里用 {@code ModifyExpressionValue} 匹配该处的 {@code floatValue=4.0} 常量，
 * 处理器按 {@code float} 收/发。只影响第三人称分支，且 {@code entity} 影子字段
 * 已在 {@code setup} 开头赋值为当前相机实体。</p>
 *
 * <p>客户端专属：注册在 {@code client} 数组。</p>
 */
@Mixin(Camera.class)
public abstract class TowerSpiritCameraMixin {
    @Shadow private Entity entity;

    @ModifyExpressionValue(method = "setup",
            at = @At(value = "CONSTANT", args = "floatValue=4.0"), require = 0)
    private float twilight_dusk$passengerCameraDistance(float distance) {
        if (entity != null && entity.getVehicle() instanceof TowerSpirit spirit && !spirit.isBaby()) {
            return (float) Math.max(distance, spirit.getPassengerCameraDistance());
        }
        return distance;
    }
}
