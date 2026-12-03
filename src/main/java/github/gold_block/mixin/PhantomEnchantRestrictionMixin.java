package github.gold_block.mixin;

import github.gold_block.item.PhantomEnchantRestriction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 禁止幻影系装备获得消失诅咒与绑定诅咒。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code item/PhantomEnchantRestriction}：
 * 原项目通过 Forge 的 {@code IForgeItem#canApplyAtEnchantingTable} 与
 * {@code isBookEnchantable} 读取 {@code #twilight_dusk:banned_enchants} 标签。
 * 1.21.1 已移除这两个钩子，附魔适用性改由附魔定义的 {@code supported_items} 决定。</p>
 *
 * <p>本 Mixin 不覆盖原版附魔数据、不枚举物品，而是直接拦截附魔的适用性判定：</p>
 * <ul>
 *   <li>{@link Enchantment#canEnchant(ItemStack)} —— 铁砧合并附魔书时使用（{@code AnvilMenu:183}）</li>
 *   <li>{@link Enchantment#isSupportedItem(ItemStack)} —— 附魔台候选生成链
 *       {@code EnchantmentHelper#getAvailableEnchantmentResults} → {@code isPrimaryItem} → {@code isSupportedItem}</li>
 * </ul>
 *
 *
 * <p>附魔身份用 {@code description().getContents()} 的翻译键判断：{@code description().getString()}
 * 返回的是已翻译文本（如 "Curse of Vanishing"），不能用于比较。</p>
 */
@Mixin(Enchantment.class)
public abstract class PhantomEnchantRestrictionMixin {
    @Inject(method = "canEnchant", at = @At("HEAD"), cancellable = true, require = 0)
    private void twilight_dusk$blockCurseOnAnvil(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (this.twilight_dusk$isBannedOnPhantom(stack)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "isSupportedItem", at = @At("HEAD"), cancellable = true, require = 0)
    private void twilight_dusk$blockCurseOnTable(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (this.twilight_dusk$isBannedOnPhantom(stack)) {
            cir.setReturnValue(false);
        }
    }

    /**
     * 仅当「当前附魔是消失/绑定诅咒」且「传入物品是幻影系装备」时返回 true。
     *
     * <p>附魔按翻译键判断，物品按 {@link PhantomEnchantRestriction} 标记接口判断，
     * 不硬编码任何物品 ID。</p>
     */
    private boolean twilight_dusk$isBannedOnPhantom(ItemStack stack) {
        if (stack == null || stack.isEmpty() || !(stack.getItem() instanceof PhantomEnchantRestriction)) {
            return false;
        }
        String key = ((Enchantment) (Object) this).description().getContents().toString();
        return key.contains(Enchantments.VANISHING_CURSE.location().getPath())
                || key.contains(Enchantments.BINDING_CURSE.location().getPath());
    }

}
