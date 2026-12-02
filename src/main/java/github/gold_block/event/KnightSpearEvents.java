package github.gold_block.event;

import github.gold_block.TwilightDusk;
import github.gold_block.item.KnightSpearItem;
import github.gold_block.util.DerivedDamageSource;
import github.gold_block.util.EventGuard;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

/**
 * 骑士长矛对护甲目标的额外魔法伤害。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code event/KnightSpearEvents}：
 * 当玩家用骑士长矛攻击有护甲的目标时，追加一次独立来源的魔法伤害，
 * 并以 {@link DerivedDamageSource} 标记，避免递归触发同一套加成。</p>
 */
@EventBusSubscriber(modid = TwilightDusk.MODID)
public final class KnightSpearEvents {
    private KnightSpearEvents() {
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onArmoredTarget(LivingIncomingDamageEvent event) {
        EventGuard.run(() -> {
            LivingEntity attacker = spearAttacker(event);
            LivingEntity victim = event.getEntity();
            if (attacker == null || victim.getArmorValue() <= 0) {
                return;
            }
            KnightSpearItem spear = (KnightSpearItem) attacker.getMainHandItem().getItem();
            DamageSource magic = new DerivedDamageSource(
                    attacker.damageSources().indirectMagic(attacker, attacker));
            int invulnerableTime = victim.invulnerableTime;
            victim.invulnerableTime = 0;
            try {
                victim.hurt(magic, spear.getArmoredMagicDamage());
            } finally {
                if (victim.invulnerableTime < invulnerableTime) {
                    victim.invulnerableTime = invulnerableTime;
                }
            }
        });
    }

    private static LivingEntity spearAttacker(LivingIncomingDamageEvent event) {
        DamageSource source = event.getSource();
        if (event.getEntity().level().isClientSide()
                || event.getContainer().getNewDamage() <= 0.0F
                || source instanceof DerivedDamageSource
                || !(source.is(DamageTypes.PLAYER_ATTACK) || source.is(DamageTypes.MOB_ATTACK)
                || source.is(DamageTypes.MOB_ATTACK_NO_AGGRO))
                || !(source.getDirectEntity() instanceof LivingEntity attacker)
                || attacker == event.getEntity()
                || !(attacker.getMainHandItem().getItem() instanceof KnightSpearItem)) {
            return null;
        }
        return attacker;
    }
}
