package github.gold_block.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import github.gold_block.entity.TowerSpirit;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.world.entity.Entity;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

/**
 * 高塔乐魂停留（{@link TowerSpirit#staysStill()}）时使用完整坐标同步，
 * 使骑乘表面在客户端与服务端保持一致。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code mixin/TowerSpiritPrecisePositionMixin}：
 * 在 {@code ServerEntity#sendChanges} 中，将 {@code wasRiding} 字段读取并入
 * 「是否需要发送完整位置（teleport）包」的判断分支；成年乐魂停留时强制走完整位置分支。</p>
 *
 * <p>注入点经 {@code neoforge-21.1.209} 反编译核对：
 * {@code ServerEntity#sendChanges} 内对 {@code private boolean wasRiding} 的
 * {@code GETFIELD}；影子字段为 {@code private final Entity entity}。</p>
 *
 * <p>服务端通用：注册在 {@code mixins} 数组（非 client）。</p>
 */
@Mixin(ServerEntity.class)
public abstract class TowerSpiritPrecisePositionMixin {
    @Shadow @Final private Entity entity;

    @ModifyExpressionValue(method = "sendChanges",
            at = @At(value = "FIELD",
                    target = "Lnet/minecraft/server/level/ServerEntity;wasRiding:Z",
                    opcode = Opcodes.GETFIELD), require = 0)
    private boolean twilight_dusk$requiresPrecisePosition(boolean wasRiding) {
        return wasRiding || entity instanceof TowerSpirit spirit && !spirit.isBaby() && spirit.staysStill();
    }
}
