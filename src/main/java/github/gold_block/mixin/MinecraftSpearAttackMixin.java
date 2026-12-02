package github.gold_block.mixin;

import github.gold_block.item.KnightSpearItem;
import github.gold_block.network.TDNetwork;
import github.gold_block.registry.ModSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 客户端用长矛接管左键。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code mixin/MinecraftSpearAttackMixin}：
 * 手持长矛时在 {@code startAttack} 最前面整体取消原版攻击（因此点方块也不会开始挖掘），
 * 满足攻击冷却后改发自定义突刺载荷，并在本地立即播放出刺音效与挥手动作。</p>
 *
 * <p>在 HEAD 取消是必需的：否则一次点击会同时发出原版攻击包与突刺载荷，
 * 服务端两条路径都会结算，造成重复伤害。</p>
 */
@Mixin(Minecraft.class)
public class MinecraftSpearAttackMixin {
    @Shadow
    protected int missTime;

    @Inject(method = "startAttack", at = @At("HEAD"), cancellable = true, require = 0)
    private void twilight_dusk$spearJab(CallbackInfoReturnable<Boolean> ci) {
        Minecraft minecraft = (Minecraft) (Object) this;
        LocalPlayer player = minecraft.player;
        if (player == null) {
            return;
        }
        ItemStack stack = player.getMainHandItem();
        if (!(stack.getItem() instanceof KnightSpearItem)) {
            return;
        }
        ci.cancel();
        if (this.missTime > 0 || !KnightSpearItem.isAttackReady(player)) {
            return;
        }
        PacketDistributor.sendToServer(TDNetwork.SpearJabPayload.INSTANCE);
        player.resetAttackStrengthTicker();
        player.swing(InteractionHand.MAIN_HAND, false);
        player.level().playSound(player, player.getX(), player.getY(), player.getZ(),
                ModSounds.SPEAR_ATTACK.get(), SoundSource.PLAYERS, 1.0F, 1.0F);
    }

    @Inject(method = "continueAttack", at = @At("HEAD"), cancellable = true, require = 0)
    private void twilight_dusk$suppressSpearMining(boolean destroying, CallbackInfo ci) {
        if (!destroying) {
            return;
        }
        Minecraft minecraft = (Minecraft) (Object) this;
        LocalPlayer player = minecraft.player;
        if (player != null && player.getMainHandItem().getItem() instanceof KnightSpearItem) {
            ci.cancel();
        }
    }
}
