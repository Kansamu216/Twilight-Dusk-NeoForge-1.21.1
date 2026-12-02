package github.gold_block.event;

import github.gold_block.TwilightDusk;
import github.gold_block.registry.ModItems;
import github.gold_block.registry.ModTags;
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
 * 魅惑剑的伤害转换与减伤。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code event/MagicSwordEvents}：
 * 持魅惑剑受到的魔法伤害降低 20%；用魅惑剑攻击时把 25% 物理伤害转换为
 * 独立来源的魔法伤害（从物理部分扣除，不会凭空多加）。</p>
 */
@EventBusSubscriber(modid = TwilightDusk.MODID)
public final class MagicSwordEvents {

    private static final float MAGIC_CONVERSION_RATIO = 0.25F;
    private static final float MAGIC_DAMAGE_REDUCTION = 0.2F;

    private MagicSwordEvents() {
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onLivingHurt(LivingIncomingDamageEvent event) {
        EventGuard.run(() -> {
            LivingEntity victim = event.getEntity();
            if (victim.level().isClientSide()) {
                return;
            }
            DamageSource source = event.getSource();
            // 减伤也处理追加的魔法伤害；只将攻击侧的转换排除在递归之外。
            if (source.is(ModTags.MAGIC) && victim.getMainHandItem().is(ModItems.MAGIC_SWORD.get())) {
                event.getContainer().setNewDamage(event.getContainer().getNewDamage() * (1.0F - MAGIC_DAMAGE_REDUCTION));
            }
            if (source instanceof DerivedDamageSource
                    || !(source.is(DamageTypes.PLAYER_ATTACK) || source.is(DamageTypes.MOB_ATTACK)
                    || source.is(DamageTypes.MOB_ATTACK_NO_AGGRO))
                    || !(source.getDirectEntity() instanceof LivingEntity attacker)
                    || attacker == victim || !attacker.getMainHandItem().is(ModItems.MAGIC_SWORD.get())) {
                return;
            }
            float converted = event.getContainer().getNewDamage() * MAGIC_CONVERSION_RATIO;
            if (converted <= 0.0F) {
                return;
            }
            // 从物理部分扣除同等数值，转换不会凭空多加一份伤害。
            event.getContainer().setNewDamage(event.getContainer().getNewDamage() - converted);
            DamageSource magic = new DerivedDamageSource(attacker.damageSources().indirectMagic(attacker, attacker));
            int invulnerableTime = victim.invulnerableTime;
            victim.invulnerableTime = 0;
            try {
                victim.hurt(magic, converted);
            } finally {
                if (victim.invulnerableTime < invulnerableTime) {
                    victim.invulnerableTime = invulnerableTime;
                }
            }
        });
    }
}
