package github.gold_block.event;

import github.gold_block.TwilightDusk;
import github.gold_block.registry.ModItems;
import github.gold_block.util.EventGuard;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

/**
 * 娜迦弯刀招架与冲刺加伤。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code event/NagaCurvedSwordEvents}：
 * 持娜迦弯刀受击时有 10% 概率将伤害降低 10%（招架）；
 * 玩家持娜迦弯刀冲刺攻击时伤害提高 10%。</p>
 */
@EventBusSubscriber(modid = TwilightDusk.MODID)
public class NagaCurvedSwordEvents {

    private static final float PARRY_CHANCE = 0.1F;
    private static final float PARRY_REDUCTION = 0.1F;
    private static final float SPRINT_BONUS = 0.1F;

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onLivingHurt(LivingIncomingDamageEvent event) {
        EventGuard.run(() -> {
            LivingEntity target = event.getEntity();
            if (target.level().isClientSide()) {
                return;
            }

            if (target.getMainHandItem().is(ModItems.NAGA_CURVED_SWORD.get())
                    && target.getRandom().nextFloat() < PARRY_CHANCE) {
                event.getContainer().setNewDamage(event.getContainer().getNewDamage() * (1.0F - PARRY_REDUCTION));
            }

            if (event.getSource().getDirectEntity() instanceof Player attacker
                    && attacker.isSprinting()
                    && attacker.getMainHandItem().is(ModItems.NAGA_CURVED_SWORD.get())) {
                event.getContainer().setNewDamage(event.getContainer().getNewDamage() * (1.0F + SPRINT_BONUS));
            }
        });
    }
}
