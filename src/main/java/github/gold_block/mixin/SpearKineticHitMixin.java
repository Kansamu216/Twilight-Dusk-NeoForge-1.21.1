package github.gold_block.mixin;

import github.gold_block.client.SpearAnimations;
import github.gold_block.item.KnightSpearItem;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 长矛冲锋命中的本地动画反馈。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code mixin/SpearKineticHitMixin}：
 * 服务端广播自定义实体事件 {@link KnightSpearItem#KINETIC_HIT_EVENT} 后，
 * 本地玩家据此触发命中反馈动画，并在窗口内去重。</p>
 *
 * <p>该 Mixin 是已迁移的第一/第三人称长矛动画的消费端；缺失时
 * {@code SpearAnimations.ticksSinceHit} 会恒为无命中状态，命中反馈静默失效。</p>
 */
@Mixin(Entity.class)
public class SpearKineticHitMixin {
    @Unique
    private long twilight_dusk$lastKineticHit;
    @Unique
    private boolean twilight_dusk$hasKineticHit;

    @Inject(method = "handleEntityEvent", at = @At("HEAD"), cancellable = true, require = 0)
    private void twilight_dusk$kineticHit(byte id, CallbackInfo ci) {
        if (id != KnightSpearItem.KINETIC_HIT_EVENT || !((Object) this instanceof Player player)) {
            return;
        }
        ci.cancel();
        if (!(player instanceof LocalPlayer localPlayer)) {
            return;
        }
        long now = player.level().getGameTime();
        if (this.twilight_dusk$hasKineticHit
                && now - this.twilight_dusk$lastKineticHit <= SpearAnimations.HIT_FEEDBACK_TICKS) {
            return;
        }
        this.twilight_dusk$hasKineticHit = true;
        this.twilight_dusk$lastKineticHit = now;
        SpearAnimations.onKineticHit(localPlayer);
    }
}
