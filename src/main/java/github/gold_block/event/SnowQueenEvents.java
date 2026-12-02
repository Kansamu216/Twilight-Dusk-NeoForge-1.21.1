package github.gold_block.event;

import github.gold_block.TwilightDusk;
import github.gold_block.util.AbaiQueenNames;
import github.gold_block.util.EventGuard;
import java.util.List;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import twilightforest.entity.boss.SnowQueen;

/**
 * 被命名的雪后额外掉落带描述的生猪肉。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code event/SnowQueenEvents}。
 * 1.21.1 移除了 NBT 直接写入，改为写入 {@link DataComponents#LORE} 组件。</p>
 */
@EventBusSubscriber(modid = TwilightDusk.MODID)
public final class SnowQueenEvents {
    private SnowQueenEvents() {
    }

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        EventGuard.run(() -> {
            if (!(event.getEntity() instanceof SnowQueen queen) || queen.level().isClientSide()) {
                return;
            }
            if (AbaiQueenNames.isNamed(queen)) {
                queen.spawnAtLocation(abaiPorkchop());
            }
        });
    }

    private static ItemStack abaiPorkchop() {
        ItemStack porkchop = new ItemStack(Items.PORKCHOP);
        porkchop.set(DataComponents.LORE, new ItemLore(List.of(Component.literal("冰冰冰"))));
        return porkchop;
    }
}
