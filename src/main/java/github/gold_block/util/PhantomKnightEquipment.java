package github.gold_block.util;

import github.gold_block.Config;
import github.gold_block.registry.ModItems;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredItem;
import twilightforest.entity.boss.KnightPhantom;

/**
 * 幻影骑士的武器升级。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code util/PhantomKnightEquipment}：
 * 开启配置后把暮色森林骑士金属武器替换为本模组的幻影同名武器。</p>
 */
public final class PhantomKnightEquipment {
    private PhantomKnightEquipment() {
    }

    public static void upgrade(KnightPhantom knight) {
        if (!Config.PHANTOM_KNIGHT_TOOLS.get() || clientSide(knight)) {
            return;
        }
        Item phantom = phantomOf(knight.getMainHandItem());
        if (phantom != null) {
            knight.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(phantom));
        }
    }

    public static boolean holds(KnightPhantom knight, DeferredItem<Item> weapon) {
        return knight.getMainHandItem().is(weapon.get());
    }

    /** 运行时查表，避免绑定到某个可能缺少该物品的暮色森林发布版本。 */
    public static Item phantomOf(ItemStack weapon) {
        if (weapon.is(weaponOf("knightmetal_sword"))) {
            return ModItems.PHANTOM_SWORD.get();
        }
        if (weapon.is(weaponOf("knightmetal_axe"))) {
            return ModItems.PHANTOM_AXE.get();
        }
        if (weapon.is(weaponOf("knightmetal_pickaxe"))) {
            return ModItems.PHANTOM_PICKAXE.get();
        }
        return null;
    }

    private static Item weaponOf(String name) {
        return net.minecraft.core.registries.BuiltInRegistries.ITEM.get(
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("twilightforest", name));
    }

    private static boolean clientSide(KnightPhantom knight) {
        return knight.level() != null && knight.level().isClientSide();
    }
}
