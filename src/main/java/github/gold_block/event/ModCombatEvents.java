package github.gold_block.event;

import github.gold_block.TwilightDusk;
import github.gold_block.entity.DuskFrog;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import twilightforest.entity.monster.MazeSlime;

/**
 * 战斗相关事件。
 *
 * <p>暮光青蛙击杀暮色森林迷宫史莱姆时，额外掉落暮色森林本体物品 {@code twilightforest:maze_slime_ball}。
 * 本模组不再注册等价的「迷宫凝胶」物品。</p>
 *
 * <p>物品按注册名运行时查找而不是引用 {@code TFItems} 常量：
 * 暮色森林 1.21.1 的已发布构建与源码主干在该物品上存在版本差异，
 * 运行时查找可在两种构建上都正常降级，避免把模组绑定到某个未发布的常量。</p>
 */
@EventBusSubscriber(modid = TwilightDusk.MODID, bus = EventBusSubscriber.Bus.GAME)
public final class ModCombatEvents {
    private static final ResourceLocation TWILIGHT_MAZE_SLIME_BALL =
            ResourceLocation.fromNamespaceAndPath("twilightforest", "maze_slime_ball");

    private ModCombatEvents() {
    }

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        if (!(event.getSource().getDirectEntity() instanceof DuskFrog frog)) {
            return;
        }
        if (!(event.getEntity() instanceof MazeSlime slime)) {
            return;
        }
        if (slime.level().isClientSide()) {
            return;
        }
        Item drop = BuiltInRegistries.ITEM.get(TWILIGHT_MAZE_SLIME_BALL);
        if (drop == net.minecraft.world.item.Items.AIR) {
            // 当前暮色森林构建未提供该物品，静默跳过，不影响其他逻辑。
            return;
        }
        int count = 1 + frog.getRandom().nextInt(2);
        slime.spawnAtLocation(new ItemStack(drop, count));
    }
}
