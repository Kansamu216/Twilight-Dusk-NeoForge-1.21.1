package github.gold_block.mixin;

import github.gold_block.registry.ModTags;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 死亡掉落时跳过带 {@code #twilight_dusk:kept_on_death} 标签的物品。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code mixin/InventoryDropAllMixin}：原版
 * {@code Inventory#dropAll} 会把所有槽位 {@code Player#drop} 后清空，
 * 若只靠 {@code PlayerEvents} 在 {@code PlayerEvent.Clone} 里复制，
 * 读到的已是被清空的背包，功能形同不存在。因此必须在掉落阶段跳过这些物品。</p>
 */
@Mixin(Inventory.class)
public class InventoryDropAllMixin {
    @Inject(method = "dropAll", at = @At("HEAD"), cancellable = true, require = 0)
    private void twilight_dusk$dropAllExceptKeptOnDeath(CallbackInfo ci) {
        Inventory inventory = (Inventory) (Object) this;
        for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
            ItemStack stack = inventory.getItem(slot);
            if (stack.isEmpty() || stack.is(ModTags.KEPT_ON_DEATH)) {
                continue;
            }
            inventory.player.drop(stack, true, false);
            inventory.setItem(slot, ItemStack.EMPTY);
        }
        ci.cancel();
    }
}
