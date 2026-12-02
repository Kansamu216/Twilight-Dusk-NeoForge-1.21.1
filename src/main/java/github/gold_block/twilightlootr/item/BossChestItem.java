package github.gold_block.twilightlootr.item;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;

/**
 * Boss 箱子物品（1.21.1）。
 *
 * <p>自定义的 {@code BlockEntityWithoutLevelRenderer} 不再通过覆写
 * {@code initializeClient}（该 Forge 钩子在 NeoForge 1.21.1 已移除）挂载，
 * 改由 {@link github.gold_block.twilightlootr.client.TwilightLootrClientSetup}
 * 通过 {@code RegisterClientExtensionsEvent} 注册，复用 Lootr 自带的箱子物品渲染器。</p>
 */
public class BossChestItem extends BlockItem {

    public BossChestItem(Block block, Properties properties) {
        super(block, properties);
    }
}
