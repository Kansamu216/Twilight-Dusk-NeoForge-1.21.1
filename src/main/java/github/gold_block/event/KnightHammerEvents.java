package github.gold_block.event;

import github.gold_block.TwilightDusk;
import github.gold_block.registry.ModEffects;
import github.gold_block.registry.ModItems;
import github.gold_block.util.DerivedDamageSource;
import github.gold_block.util.EventGuard;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.CriticalHitEvent;

/**
 * 骑士战锤的暴击高度加成与范围眩晕。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code event/KnightHammerEvents}：
 * 暴击事件记录本次攻击的目标、下落高度与蓄力倍率；
 * 伤害事件在护甲结算前追加高度加成；实际命中后对脚下圆柱范围内目标造成范围伤害并附加眩晕。</p>
 */
@EventBusSubscriber(modid = TwilightDusk.MODID)
public final class KnightHammerEvents {
    private static final double RADIUS = 2.5D;
    private static final double HALF_HEIGHT = 0.5D;
    private static final int STUN_DURATION = 40;
    /** 下落高度达到该值后开始计入加成。 */
    private static final float FALL_THRESHOLD = 3.0F;
    private static final float MAX_HEIGHT_BONUS = 6.0F;
    private static final Map<Player, Attack> ATTACKS = new WeakHashMap<>();

    private KnightHammerEvents() {
    }

    /** 在重置攻击冷却前记录本次攻击最终的暴击判定与下落高度。 */
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onCriticalHit(CriticalHitEvent event) {
        EventGuard.run(() -> {
            Player player = event.getEntity();
            if (player.level().isClientSide()) {
                return;
            }
            ATTACKS.remove(player);
            if (!player.getMainHandItem().is(ModItems.KNIGHT_HAMMER.get())) {
                return;
            }
            boolean critical = event.getResult() == Event.Result.ALLOW
                    || event.getResult() == Event.Result.DEFAULT && event.isVanillaCritical();
            float charge = player.getAttackStrengthScale(0.5F);
            ATTACKS.put(player, new Attack(event.getTarget(), player.level().getGameTime(),
                    Mth.clamp(player.fallDistance - FALL_THRESHOLD, 0.0F, MAX_HEIGHT_BONUS), critical,
                    (0.2F + charge * charge * 0.8F) * (critical ? event.getDamageModifier() : 1.0F)));
        });
    }

    /** 高度加成属于普通攻击，在护甲结算之前加入，并沿用攻击冷却及暴击倍率。 */
    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        EventGuard.run(() -> {
            DamageSource source = event.getSource();
            if (event.getEntity().level().isClientSide() || source instanceof DerivedDamageSource
                    || !source.is(DamageTypes.PLAYER_ATTACK)
                    || !(source.getDirectEntity() instanceof Player player)
                    || !player.getMainHandItem().is(ModItems.KNIGHT_HAMMER.get())) {
                return;
            }
            Attack attack = ATTACKS.get(player);
            if (attack != null && attack.matches(player, event.getEntity()) && !attack.bonusApplied) {
                attack.bonusApplied = true;
                event.getContainer().setNewDamage(
                        event.getContainer().getNewDamage() + attack.heightBonus * attack.multiplier);
            }
        });
    }

    /** 只有主攻击实际命中后才产生范围伤害；空挥、格挡、无敌帧拒绝命中都不会触发。 */
    public static void finishAttack(Player player, LivingEntity target) {
        Attack attack = ATTACKS.remove(player);
        if (attack == null || !attack.matches(player, target) || !attack.critical) {
            return;
        }
        float damage = 2.0F + attack.heightBonus * 0.5F;
        Vec3 origin = player.position();
        // 以玩家脚下位置为中心：直径 5 格、高度 1 格的完整圆柱。
        AABB bounds = new AABB(origin.x - RADIUS, origin.y - HALF_HEIGHT, origin.z - RADIUS,
                origin.x + RADIUS, origin.y + HALF_HEIGHT, origin.z + RADIUS);
        DamageSource source = new DerivedDamageSource(player.damageSources().playerAttack(player));
        for (LivingEntity victim : player.level().getEntitiesOfClass(LivingEntity.class, bounds)) {
            if (victim == player || !victim.isAlive() || player.isAlliedTo(victim)) {
                continue;
            }
            double dx = victim.getX() - origin.x;
            double dz = victim.getZ() - origin.z;
            if (dx * dx + dz * dz > RADIUS * RADIUS) {
                continue;
            }
            // 主目标也承受一次范围物理伤害，避免被刚才普通攻击产生的无敌帧吞掉。
            int invulnerableTime = victim.invulnerableTime;
            if (victim == target) {
                victim.invulnerableTime = 0;
            }
            try {
                if (victim.hurt(source, damage)) {
                    victim.addEffect(new MobEffectInstance(ModEffects.DIZZINESS, STUN_DURATION), player);
                }
            } finally {
                if (victim == target && victim.invulnerableTime < invulnerableTime) {
                    victim.invulnerableTime = invulnerableTime;
                }
            }
        }
    }

    private static final class Attack {
        private final Entity target;
        private final long tick;
        private final float heightBonus;
        private final boolean critical;
        private final float multiplier;
        private boolean bonusApplied;

        private Attack(Entity target, long tick, float heightBonus, boolean critical, float multiplier) {
            this.target = target;
            this.tick = tick;
            this.heightBonus = heightBonus;
            this.critical = critical;
            this.multiplier = multiplier;
        }

        private boolean matches(Player player, Entity victim) {
            return target == victim && tick == player.level().getGameTime();
        }
    }
}
