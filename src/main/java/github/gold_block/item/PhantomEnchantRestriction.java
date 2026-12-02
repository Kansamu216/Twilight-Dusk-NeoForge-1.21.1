package github.gold_block.item;

/**
 * 幻影系装备的附魔限制标记。
 *
 * <p>原项目通过 Forge 的 {@code IForgeItem#canApplyAtEnchantingTable} 与
 * {@code isBookEnchantable} 读取 {@code #twilight_dusk:banned_enchants} 标签。
 * 1.21.1 的附魔适用性改为由附魔与物品标签数据驱动，这两个钩子已不存在，
 * 因此本接口退化为标记，限制逻辑待接入 1.21.1 的附魔标签数据后另行实现。</p>
 */
public interface PhantomEnchantRestriction {
}
