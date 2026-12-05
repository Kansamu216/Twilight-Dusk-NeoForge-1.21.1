package github.gold_block.event;

import github.gold_block.TwilightDusk;
import github.gold_block.registry.ModItems;
import github.gold_block.registry.ModTags;
import github.gold_block.util.CurioUtil;
import github.gold_block.util.DerivedDamageSource;
import github.gold_block.util.EventGuard;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

/**
 * 发夹战斗效果。
 *
 * <p>对齐 Twilight Dusk 原项目 {@code event/HairpinEvents}：水晶花发夹降低受到的魔法伤害
 * 40%、提高造成的魔法伤害 10%；荆棘发夹受击时反弹 50% 伤害，且不反弹荆棘伤害本身。
 * 1.21.1 中 Forge 的 {@code LivingHurtEvent} 对应 {@link LivingIncomingDamageEvent}，
 * 伤害改写走 {@code event.getContainer().setNewDamage(...)}。</p>
 */
@EventBusSubscriber(modid = TwilightDusk.MODID)
public final class HairpinEvents {
    private static final float REFLECT_RATIO = 0.5F;
    private static final float MAGIC_RESISTANCE = 0.4F;
    private static final float MAGIC_DAMAGE_BONUS = 0.1F;

    private HairpinEvents() {
    }

    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        EventGuard.run(() -> {
            LivingEntity victim = event.getEntity();
            if (victim.level().isClientSide()) {
                return;
            }
            DamageSource source = event.getSource();
            boolean magic = source.is(ModTags.MAGIC);
            float amount = event.getContainer().getNewDamage();
            if (magic && CurioUtil.isWearing(victim, ModItems.CRYSTAL_FLOWER_HAIRPIN.get())) {
                amount *= 1.0F - MAGIC_RESISTANCE;
            }
            LivingEntity enemy = enemyOf(source);
            if (enemy != null && enemy != victim && magic
                    && CurioUtil.isWearing(enemy, ModItems.CRYSTAL_FLOWER_HAIRPIN.get())) {
                amount *= 1.0F + MAGIC_DAMAGE_BONUS;
            }
            event.getContainer().setNewDamage(amount);

            if (source instanceof DerivedDamageSource || enemy == null || enemy == victim) {
                return;
            }
            if (!CurioUtil.isWearing(victim, ModItems.THORNY_HAIRPIN.get()) || source.is(DamageTypes.THORNS)) {
                return;
            }
            float reflected = amount * REFLECT_RATIO;
            if (reflected <= 0.0F) {
                return;
            }
            DamageSource thorns = new DerivedDamageSource(victim.damageSources().thorns(victim));
            int invulnerableTime = enemy.invulnerableTime;
            enemy.invulnerableTime = 0;
            try {
                enemy.hurt(thorns, reflected);
            } finally {
                if (enemy.invulnerableTime < invulnerableTime) {
                    enemy.invulnerableTime = invulnerableTime;
                }
            }
        });
    }

    private static LivingEntity enemyOf(DamageSource source) {
        if (source.getEntity() instanceof LivingEntity living) {
            return living;
        }
        return source.getDirectEntity() instanceof LivingEntity living ? living : null;
    }
}
