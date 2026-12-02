package github.gold_block.twilightlootr.init;

import github.gold_block.compat.LootrCompat;
import net.neoforged.bus.api.IEventBus;

/**
 * Lootr 相关内容注册门控（1.21.1）。
 *
 * <p>对齐原项目 {@code TwilightLootrRegistry}：只有在 {@code lootr} 加载时
 * 才把 Boss 箱子的方块/方块实体/物品注册到 mod 事件总线，未安装 Lootr 时
 * 整体跳过，保证 {@code twilightlootr} 包内的 Lootr 类不会被加载。</p>
 */
public class TwilightLootrRegistry {

    public static void register(IEventBus modEventBus) {
        if (!LootrCompat.isLoaded()) {
            return;
        }
        TLBlocks.BLOCKS.register(modEventBus);
        TLBlockEntities.BLOCK_ENTITIES.register(modEventBus);
        TLItems.ITEMS.register(modEventBus);
    }
}
