package github.gold_block.entity;

import github.gold_block.registry.ModEntities;
import github.gold_block.registry.ModItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * 带有护甲与附魔减伤穿透比例的骑士箭。
 *
 * <p>实现对齐 Twilight Dusk 原项目 {@code entity/KnightArrow}。</p>
 */
public class KnightArrow extends AbstractArrow {
    public KnightArrow(EntityType<? extends KnightArrow> type, Level level) {
        super(type, level);
    }

    public KnightArrow(Level level, LivingEntity shooter) {
        this(ModEntities.KNIGHT_ARROW.get(), shooter, level);
    }

    protected KnightArrow(EntityType<? extends KnightArrow> type, LivingEntity shooter, Level level) {
        super(type, shooter, level, new ItemStack(ModItems.KNIGHT_ARROW.get()), ItemStack.EMPTY);
        this.setOwner(shooter);
        this.setPos(shooter.getX(), shooter.getEyeY() - 0.1D, shooter.getZ());
    }

    /** 护甲减伤量中返还给箭矢伤害的比例。 */
    public double armorPenetration() {
        return 0.4D;
    }

    /** 附魔减伤量中返还给箭矢伤害的比例。 */
    public double enchantmentPenetration() {
        return 0.1D;
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(ModItems.KNIGHT_ARROW.get());
    }
}
