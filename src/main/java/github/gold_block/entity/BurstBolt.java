package github.gold_block.entity;

import github.gold_block.registry.ModEntities;
import java.util.List;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import twilightforest.entity.projectile.TFThrowable;

/**
 * 炎爆弹。
 *
 * <p>实现对齐 Twilight Dusk 原项目 {@code entity/BurstBolt}：
 * 命中方块或生物时爆炸，爆炸期间保护周围掉落物不被销毁。</p>
 */
public class BurstBolt extends TFThrowable {
    private static final float EXPLOSION_POWER = 2.0F;
    /** 保护掉落物的搜索半径。 */
    private static final double PROTECT_RADIUS = 5.0D;

    public BurstBolt(EntityType<? extends BurstBolt> type, Level level) {
        super(type, level);
    }

    public BurstBolt(Level level, LivingEntity thrower) {
        super(ModEntities.BURST_BOLT.get(), level, thrower);
        this.shootFromRotation(thrower, thrower.getXRot(), thrower.getYRot(), 0.0F, 1.5F, 1.0F);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            this.makeTrail(ParticleTypes.FLAME, 1);
        }
    }

    @Override
    protected double getDefaultGravity() {
        return 0.001D;
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        this.burst();
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (result.getEntity() instanceof BurstBolt) {
            return;
        }
        this.burst();
    }

    private void burst() {
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        Entity owner = this.getOwner();
        AABB area = new AABB(this.getX() - PROTECT_RADIUS, this.getY() - PROTECT_RADIUS,
                this.getZ() - PROTECT_RADIUS, this.getX() + PROTECT_RADIUS, this.getY() + PROTECT_RADIUS,
                this.getZ() + PROTECT_RADIUS);
        List<ItemEntity> drops = serverLevel.getEntitiesOfClass(ItemEntity.class, area, drop -> !drop.isInvulnerable());
        for (ItemEntity drop : drops) {
            drop.setInvulnerable(true);
        }
        serverLevel.explode(this, this.getX(), this.getY(), this.getZ(), EXPLOSION_POWER, false,
                Level.ExplosionInteraction.NONE);
        for (ItemEntity drop : drops) {
            drop.setInvulnerable(false);
        }
        this.discard();
    }
}
