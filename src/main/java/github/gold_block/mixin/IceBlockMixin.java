package github.gold_block.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import github.gold_block.registry.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.IceBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * 冰方块被霜镐（{@link ModItems#FROSTY_PICK}）采掘时保持不融化。
 *
 * <p>1.21.1 原版 {@code IceBlock#playerDestroy} 不再调用
 * {@code EnchantmentHelper#getItemEnchantmentLevel}，而是改为
 * {@code EnchantmentHelper#hasTag(stack, EnchantmentTags.PREVENTS_ICE_MELTING)} 判断是否阻止融化。</p>
 *
 * <p>原项目包装的是 {@code getItemEnchantmentLevel}（1.20.1 的判定路径），
 * 在 1.21.1 该方法用于 {@code playerDestroy} 时已不存在，需改包装
 * {@code hasTag}。{@code hasTag} 的判定语义是「工具是否带阻止融化的附魔标签
 * （精准采集属于该标签）」，因此这里在结果为否且持有霜镐时允许判定为真，
 * 让霜镐等价于精准采集，保留采掘产物；其余工具沿用原结果。</p>
 *
 * <p>描述符经 {@code neoforge-21.1.209} 反编译核对：
 * {@code EnchantmentHelper#hasTag(ItemStack, TagKey<Enchantment>)Z}。</p>
 */
@Mixin(IceBlock.class)
public class IceBlockMixin {
    // Only the melt check needs silk-touch behavior. The loot table sees the actual tool.
    @WrapOperation(method = "playerDestroy", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;hasTag(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/tags/TagKey;)Z"))
    private boolean twilightDusk$keepHarvestedIceFrozen(ItemStack stack, net.minecraft.tags.TagKey<Enchantment> tag,
                                                        Operation<Boolean> original) {
        boolean hasTag = original.call(stack, tag);
        return hasTag || (tag == EnchantmentTags.PREVENTS_ICE_MELTING && stack.is(ModItems.FROSTY_PICK.get()));
    }
}
