package github.gold_block.event;

import github.gold_block.TwilightDusk;
import github.gold_block.item.FieryTool;
import github.gold_block.registry.ModItems;
import github.gold_block.util.DerivedDamageSource;
import github.gold_block.util.EventGuard;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

/**
 * 幽灵工具的战斗加成与炽铁工具点燃。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code event/ToolEvents}：
 * 幽灵剑对有护甲目标追加魔法伤害；幽灵镐对有护甲目标追加固定伤害；
 * 幽灵斧对无护甲目标追加固定伤害；所有炽铁工具命中时点燃目标。</p>
 */
@EventBusSubscriber(modid = TwilightDusk.MODID)
public class ToolEvents {

    static float pendingBonus;

    private static final float PHANTOM_SWORD_MAGIC_DAMAGE = 3.0F;
    private static final float PHANTOM_PICKAXE_BONUS_DAMAGE = 2.0F;
    private static final float PHANTOM_AXE_BONUS_DAMAGE = 3.0F;

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onLivingHurt(LivingIncomingDamageEvent event) {
        EventGuard.run(() -> {
            LivingEntity target = event.getEntity();
            if (target.level().isClientSide()) {
                return;
            }

            DamageSource source = event.getSource();
            if (source instanceof DerivedDamageSource) {
                return;
            }
            pendingBonus = 0.0F;
            if (!(source.getDirectEntity() instanceof LivingEntity attacker)) {
                return;
            }

            ItemStack weapon = attacker.getMainHandItem();
            if (weapon.isEmpty()) {
                return;
            } else if (weapon.is(ModItems.PHANTOM_SWORD.get())) {
                if (target.getArmorValue() > 0) {
                    pendingBonus = PHANTOM_SWORD_MAGIC_DAMAGE;
                }
            } else if (weapon.is(ModItems.PHANTOM_PICKAXE.get())) {
                phantomPickaxe(event, target);
            } else if (weapon.is(ModItems.PHANTOM_AXE.get())) {
                phantomAxe(event, target);
            }
            if (FieryTool.ignites(weapon)) {
                FieryTool.burn(target);
            }
        });
    }

    private static void phantomPickaxe(LivingIncomingDamageEvent event, LivingEntity target) {
        if (target.getArmorValue() > 0) {
            event.getContainer().setNewDamage(event.getContainer().getNewDamage() + PHANTOM_PICKAXE_BONUS_DAMAGE);
        }
    }

    private static void phantomAxe(LivingIncomingDamageEvent event, LivingEntity target) {
        if (target.getArmorValue() == 0) {
            event.getContainer().setNewDamage(event.getContainer().getNewDamage() + PHANTOM_AXE_BONUS_DAMAGE);
        }
    }
}
