package github.gold_block.compat;

import net.neoforged.fml.ModList;

/**
 * Lootr 可选依赖探测。
 *
 * <p>对齐原项目 {@code compat/LootrCompat}：仅在 {@code lootr} 被加载时返回 true，
 * 供区块/方块/物品注册以及 Boss 宝箱回填逻辑做前置门控。</p>
 */
public final class LootrCompat {

    public static final String MOD_ID = "lootr";

    private LootrCompat() {
    }

    public static boolean isLoaded() {
        return ModList.get().isLoaded(MOD_ID);
    }
}
