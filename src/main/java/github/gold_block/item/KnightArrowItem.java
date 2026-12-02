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

    /** 无限附魔仍然消耗此类箭矢，与原项目一致。 */
    @Override
    public boolean isInfinite(ItemStack stack, ItemStack bow, net.minecraft.world.entity.player.Player player) {
        return false;
    }
}
