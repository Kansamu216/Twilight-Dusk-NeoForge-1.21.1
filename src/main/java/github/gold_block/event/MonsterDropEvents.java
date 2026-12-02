package github.gold_block.event;

import github.gold_block.TwilightDusk;
import github.gold_block.registry.ModItems;
import github.gold_block.util.EventGuard;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import twilightforest.entity.monster.CarminiteGolem;

/**
 * 红石傀儡额外掉落锈蚀铁片。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code event/MonsterDropEvents}：
 * 基础概率 0.1，每级抢夺增加 0.03，掉落 1–3 个。</p>
 */
@EventBusSubscriber(modid = TwilightDusk.MODID)
public final class MonsterDropEvents {
    private static final float BASE_CHANCE = 0.1F;
    private static final float LOOTING_CHANCE = 0.03F;

    private MonsterDropEvents() {
    }

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        EventGuard.run(() -> {
            LivingEntity victim = event.getEntity();
            if (victim.level().isClientSide()) {
                return;
            }
            if (victim instanceof CarminiteGolem) {
                drop(victim, event, ModItems.RUSTED_IRON_SHEET.get(), 1, 3);
            }
        });
    }

    private static void drop(LivingEntity victim, LivingDeathEvent event, Item item, int min, int max) {
        RandomSource random = victim.getRandom();
        if (random.nextFloat() >= BASE_CHANCE + looting(event) * LOOTING_CHANCE) {
            return;
        }
        victim.spawnAtLocation(new ItemStack(item, Mth.nextInt(random, min, max)));
    }

    private static int looting(LivingDeathEvent event) {
        return event.getSource().getEntity() instanceof LivingEntity killer
                ? EnchantmentHelper.getEnchantmentLevel(
                        killer.level().registryAccess().holderOrThrow(Enchantments.LOOTING), killer)
                : 0;
    }
}
