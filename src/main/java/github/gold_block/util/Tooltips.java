package github.gold_block.util;

import github.gold_block.TwilightDusk;
import java.util.List;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

/**
 * 统一的 Shift 展开描述。
 *
 * <p>1.21.1 移除了 Forge 的 {@code @OnlyIn}，客户端专用逻辑改由调用方
 * 只在客户端 tooltip 路径中触发，因此这里不再需要注解。</p>
 */
public final class Tooltips {
    private static final String HOLD_SHIFT = "tooltip." + TwilightDusk.MODID + ".hold_shift";
    private static final String EMPTY = "";

    private Tooltips() {
    }

    public static void append(Item item, List<Component> tooltip) {
        ResourceLocation key = BuiltInRegistries.ITEM.getKey(item);
        String prefix = "tooltip." + TwilightDusk.MODID + "." + (key == null ? EMPTY : key.getPath());
        if (!Screen.hasShiftDown()) {
            tooltip.add(Component.literal(Language.getInstance().getOrDefault(HOLD_SHIFT)));
            return;
        }
        for (String line : Language.getInstance().getOrDefault(prefix + ".desc").split("\n")) {
            tooltip.add(Component.literal(line));
        }
    }
}
