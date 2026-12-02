package github.gold_block.mixin;

import github.gold_block.client.SpearAnimations;
import github.gold_block.item.KnightSpearItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 第三人称生物持长矛蓄力时的抬臂姿势。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code mixin/SpearChargeArmMixin}：
 * 在 {@code HumanoidModel#poseRightArm}/{@code poseLeftArm} 的 HEAD 拦截，
 * 若该手持有本模组长矛则交给 {@link SpearAnimations#thirdPersonHandUse} 摆姿势，
 * 随后取消原版姿势。</p>
 *
 * <p>注入点经 {@code neoforge-21.1.209} 反编译核对：
 * {@code HumanoidModel#poseRightArm(LivingEntity;)V}、
 * {@code HumanoidModel#poseLeftArm(LivingEntity;)V}（均为私有方法，泛型擦除后参数为 LivingEntity），
 * 影子字段 {@code head}、{@code rightArm}、{@code leftArm} 均为 {@code public final ModelPart}。</p>
 *
 * <p>客户端专属：注册在 {@code twilight_dusk.mixins.json} 的 {@code client} 数组。</p>
 */
@Mixin(HumanoidModel.class)
public class SpearChargeArmMixin {

    @Shadow
    @Final
    public ModelPart head;

    @Shadow
    @Final
    public ModelPart rightArm;

    @Shadow
    @Final
    public ModelPart leftArm;

    @Inject(method = "poseRightArm", at = @At("HEAD"), cancellable = true, require = 0)
    private void twilightdusk$poseRightArm(LivingEntity entity, CallbackInfo ci) {
        twilightdusk$pose(entity, HumanoidArm.RIGHT, this.rightArm, ci);
    }

    @Inject(method = "poseLeftArm", at = @At("HEAD"), cancellable = true, require = 0)
    private void twilightdusk$poseLeftArm(LivingEntity entity, CallbackInfo ci) {
        twilightdusk$pose(entity, HumanoidArm.LEFT, this.leftArm, ci);
    }

    @Unique
    private void twilightdusk$pose(LivingEntity entity, HumanoidArm side, ModelPart arm, CallbackInfo ci) {
        InteractionHand hand = side == entity.getMainArm() ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
        ItemStack stack = entity.getItemInHand(hand);
        if (!(stack.getItem() instanceof KnightSpearItem spear)) {
            return;
        }
        float partial = Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(false);
        boolean using = entity.isUsingItem();
        float ticksUsing = using ? (float) entity.getTicksUsingItem() + partial : 0.0F;
        SpearAnimations.thirdPersonHandUse(arm, this.head, side == HumanoidArm.RIGHT, hand,
                spear.getProfile(), ticksUsing, using, entity.getUsedItemHand(),
                entity.isFallFlying(), entity.getSwimAmount(partial));
        ci.cancel();
    }
}
