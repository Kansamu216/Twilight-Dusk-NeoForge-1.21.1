package github.gold_block.twilightlootr.init;

import github.gold_block.TwilightDusk;
import github.gold_block.twilightlootr.item.BossChestItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Boss 箱子物品注册（1.21.1）。
 *
 * <p>仅在 {@code lootr} 加载时由 {@link TwilightLootrRegistry} 注册。</p>
 */
public class TLItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(net.minecraft.core.registries.Registries.ITEM, TwilightDusk.MODID);

    public static final DeferredHolder<Item, Item> BOSS_CHEST = ITEMS.register("boss_chest",
            () -> new BossChestItem(TLBlocks.BOSS_CHEST.get(), new Item.Properties()));
}
