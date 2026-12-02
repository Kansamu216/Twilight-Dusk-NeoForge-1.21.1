package github.gold_block.event;

import github.gold_block.TwilightDusk;
import github.gold_block.entity.DuskFrog;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import twilightforest.entity.monster.MazeSlime;
import twilightforest.init.TFItems;

/**
 * 战斗相关事件。
 *
 * <p>暮光青蛙击杀暮色森林迷宫史莱姆时额外掉落迷宫史莱姆球。</p>
 *
 * <p>掉落的是暮色森林本体物品 {@code twilightforest:maze_slime_ball}，
 * 本模组不再注册等价的「迷宫凝胶」物品。</p>
 */
@EventBusSubscriber(modid = TwilightDusk.MODID, bus = EventBusSubscriber.Bus.GAME)
public final class ModCombatEvents {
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
        int count = 1 + frog.getRandom().nextInt(2);
        slime.spawnAtLocation(new ItemStack(TFItems.MAZE_SLIME_BALL.get(), count));
    }
}
