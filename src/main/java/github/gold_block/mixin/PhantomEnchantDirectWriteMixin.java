package github.gold_block.mixin;

import github.gold_block.item.PhantomEnchantRestriction;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 兜底拦截：禁止幻影系装备通过 {@code ItemStack#enchant} 直接写入诅咒附魔。
 *
 * <p>1.21.1 的 {@code ItemStack#enchant(Holder, int)} 只是
 * {@code EnchantmentHelper.updateEnchantments(...)}，**不做任何适用性校验**，
 * 因此 {@code /enchant} 命令、创造模式 NBT 与脚本写入都能绕过
 * {@code Enchantment#canEnchant} / {@code isSupportedItem}。</p>
 *
 * <p>本 Mixin 与 {@link PhantomEnchantRestrictionMixin} 互补：后者管附魔台与铁砧的
 * 判定入口，前者管最终写入，二者合起来覆盖游戏中全部可写入路径。</p>
 */
@Mixin(ItemStack.class)
public abstract class PhantomEnchantDirectWriteMixin {
    @Inject(method = "enchant", at = @At("HEAD"), cancellable = true, require = 0)
    private void twilight_dusk$blockCurseWrite(Holder<Enchantment> enchantment, int level, CallbackInfo ci) {
        ItemStack stack = (ItemStack) (Object) this;
        if (!(stack.getItem() instanceof PhantomEnchantRestriction)) {
            return;
        }
        var key = enchantment.unwrapKey();
        if (key.isPresent() && (key.get().equals(Enchantments.VANISHING_CURSE)
                || key.get().equals(Enchantments.BINDING_CURSE))) {
            ci.cancel();
        }
    }
}
