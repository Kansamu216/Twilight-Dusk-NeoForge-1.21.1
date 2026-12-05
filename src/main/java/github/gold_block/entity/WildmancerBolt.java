package github.gold_block.entity;

import github.gold_block.Config;
import github.gold_block.registry.ModEffects;
import github.gold_block.registry.ModEntities;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.neoforged.fml.ModList;
import twilightforest.entity.projectile.TFThrowable;

/**
 * 荒野弹：荒芜法师的远程法术弹，无重力、命中附加腐蚀与中毒。
 *
 * <p>对齐 Twilight Dusk 原项目 {@code entity/WildmancerBolt}。
 * 1.21.1 的重力钩子由 {@code getGravity()} 改名为 {@code getDefaultGravity()}。
 * 安装 Goety 时中毒替换为其酸液剧毒，否则用原版中毒。</p>
 */
public class WildmancerBolt extends TFThrowable {
    private static final int EFFECT_TICKS = 100;

    public WildmancerBolt(EntityType<? extends WildmancerBolt> type, Level level) {
        super(type, level);
    }

    public WildmancerBolt(Level level, LivingEntity thrower) {
        super(ModEntities.WILDMANCER_BOLT.get(), level, thrower);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            this.makeTrail(ParticleTypes.HAPPY_VILLAGER, 1);
        }
    }

    @Override
    protected double getDefaultGravity() {
        return 0.0D;
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        if (!this.level().isClientSide()) {
            this.discard();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (this.level().isClientSide()) {
            return;
        }
        Entity entity = result.getEntity();
        if (entity instanceof Deglus || entity.getPersistentData().getBoolean(Deglus.SUMMON_TAG)) {
            this.discard();
            return;
        }
        Entity owner = this.getOwner();
        LivingEntity caster = owner instanceof LivingEntity living ? living : null;
        if (entity instanceof LivingEntity target) {
            target.hurt(this.level().damageSources().indirectMagic(this, owner), Config.deglusSpellDamage());
            if (target.isAlive()) {
                target.addEffect(new MobEffectInstance(ModEffects.CORROSION, EFFECT_TICKS, 0), caster);
                net.minecraft.core.Holder<MobEffect> poison = ModList.get().isLoaded("goety")
                        ? goetyVenom() : MobEffects.POISON;
                if (poison != null) {
                    target.addEffect(new MobEffectInstance(poison, EFFECT_TICKS, 0), caster);
                }
            }
        }
        this.discard();
    }

    private static net.minecraft.core.Holder<MobEffect> goetyVenom() {
        return BuiltInRegistries.MOB_EFFECT.getHolder(
                ResourceLocation.fromNamespaceAndPath("goety", "acid_venom")).orElse(null);
    }
}
