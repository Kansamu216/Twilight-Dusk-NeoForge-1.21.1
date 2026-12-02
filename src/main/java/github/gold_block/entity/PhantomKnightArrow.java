package github.gold_block.entity;

import github.gold_block.registry.ModEntities;
import github.gold_block.registry.ModItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * 具有额外目标穿透与较低重力的幻影骑士箭。
 *
 * <p>实现对齐 Twilight Dusk 原项目 {@code entity/PhantomKnightArrow}：
 * 在弩提供的穿透等级之上额外多命中两个目标。</p>
 *
 * <p>1.21.1 的 {@code AbstractArrow} 不提供可用的穿透等级写入接口，
 * 因此改为在读取时叠加，效果与原项目「设置时 +2」一致。</p>
 */
public class PhantomKnightArrow extends KnightArrow {
    /** 在弩的穿透等级之上额外命中的目标数。 */
    private static final int EXTRA_PIERCE = 2;

    public PhantomKnightArrow(EntityType<? extends PhantomKnightArrow> type, Level level) {
        super(type, level);
    }

    public PhantomKnightArrow(Level level, LivingEntity shooter) {
        super(ModEntities.PHANTOM_KNIGHT_ARROW.get(), shooter, level);
    }

    @Override
    public double armorPenetration() {
        return 0.5D;
    }

    @Override
    public double enchantmentPenetration() {
        return 0.15D;
    }

    /** 弩提供的穿透等级与箭自身的两个额外目标叠加。 */
    @Override
    public byte getPierceLevel() {
        int effective = super.getPierceLevel() + EXTRA_PIERCE;
        return (byte) Math.min(Byte.MAX_VALUE, effective);
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(ModItems.PHANTOM_KNIGHT_ARROW.get());
    }
}
