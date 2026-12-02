package github.gold_block.item;

import github.gold_block.entity.KnightArrow;
import github.gold_block.entity.PhantomKnightArrow;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** 为弓与弩提供两种骑士箭的物品入口。 */
public class KnightArrowItem extends ArrowItem {
    /** 决定创建普通骑士箭还是幻影骑士箭。 */
    private final boolean phantom;

    public KnightArrowItem(boolean phantom, Properties properties) {
        super(properties);
        this.phantom = phantom;
    }

    @Override
    public AbstractArrow createArrow(Level level, ItemStack ammo, LivingEntity shooter, ItemStack weapon) {
        return phantom ? new PhantomKnightArrow(level, shooter) : new KnightArrow(level, shooter);
    }

    /**
     * 骑士箭与幻影箭在无限附魔下仍然照常被消耗。
     *
     * <p>对齐原项目 Forge 1.20.1 的 {@code KnightArrowItem#isInfinite} 覆写（恒返回 {@code false}）。
     * 1.21.1 里该方法从 {@code ArrowItem} 上暂时消失，但 NeoForge 21.1.209 重新引入了
     * {@link ArrowItem#isInfinite(ItemStack, ItemStack, LivingEntity)}（第三个参数由原来的
     * {@code Player} 改为 {@code LivingEntity}），并在 {@code ProjectileWeaponItem#useAmmo}
     * 里以「{@code hasInfiniteMaterials} 或 {@code isInfinite} 为真 → 不消耗」的短路形式参与箭矢
     * 是否免费的判定。原项目删除覆写后之所以「变得不消耗」，正是因为旧签名与新签名不匹配而无法编译。</p>
     *
     * <p>显式返回 {@code false} 与 NeoForge 默认一致，同时把「这两种箭不享受无限」的约定固化下来，
     * 避免未来 NeoForge/数据包行为漂移（例如无限附魔的 {@code ammo_use} 效果扩展到全部箭矢）时
     * 又退回「不消耗」。{@link PhantomKnightArrow} 继承自 {@link KnightArrow}，两者物品同为
     * {@code KnightArrowItem}，因此这一处覆写同时覆盖骑士箭与幻影箭。</p>
     */
    @Override
    public boolean isInfinite(ItemStack ammo, ItemStack bow, LivingEntity shooter) {
        return false;
    }

}
