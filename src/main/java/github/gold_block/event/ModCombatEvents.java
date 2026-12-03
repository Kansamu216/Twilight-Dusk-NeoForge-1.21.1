package github.gold_block.event;

import github.gold_block.TwilightDusk;
import github.gold_block.entity.DuskFrog;
import github.gold_block.registry.ModItems;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import twilightforest.entity.monster.MazeSlime;

/**
 * 战斗相关事件。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code event/FrogEvents}：暮光青蛙击杀暮色森林迷宫史莱姆时，
 * 额外掉落 1–2 个本模组的「迷宫凝胶」。</p>
 *
 * <p>为什么掉落本模组物品而不是暮色森林物品：1.21.1 的迷宫史莱姆战利品表只掉
 * {@code minecraft:slime_ball}，暮色森林既没有 {@code maze_gel} 也没有 {@code maze_slime_ball}。
 * 本物品因此不属于「原项目超前移植了 1.21.1 内容」的范畴，而是本模组自有物品，必须保留。</p>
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
        slime.spawnAtLocation(new ItemStack(ModItems.MAZE_GEL.get(), count));
    }
}
