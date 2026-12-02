package github.gold_block.event;

import github.gold_block.Config;
import github.gold_block.TwilightDusk;
import github.gold_block.twilightlootr.impl.BossChestHandler;
import github.gold_block.util.EventGuard;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import twilightforest.config.TFConfig;
import twilightforest.entity.EnforcedHomePoint;
import twilightforest.entity.boss.IBossLootBuffer;
import twilightforest.entity.boss.Lich;
import twilightforest.util.entities.EntityUtil;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Boss 宝箱回填事件（1.21.1）。
 *
 * <p>忠实迁移原项目 {@code event/BossChestFallbackEvents}：监听 Boss 死亡事件记录
 * 预期的 Boss 宝箱位置，随后在服务端 tick 中反复尝试把该位置出现的普通箱子
 * 转换为 Lootr Boss 箱子（见 {@link BossChestHandler}）。</p>
 *
 * <p>1.21.1 适配：{@code LivingDeathEvent} 改到
 * {@code net.neoforged.neoforge.event.entity.living} 包；{@code @Mod.EventBusSubscriber}
 * → {@code @EventBusSubscriber}；旧的 {@code TickEvent.ServerTickEvent} + phase 判断
 * 改为监听 {@link ServerTickEvent.Post}（等价于 END 阶段）；{@code @OnlyIn} 已删除。</p>
 */
@EventBusSubscriber(modid = TwilightDusk.MODID)
public class BossChestFallbackEvents {

    private static final int WATCH_TICKS = 600;
    private static final List<Watcher> WATCHERS = new ArrayList<>();

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        EventGuard.run(() -> {
            if (!(event.getEntity() instanceof Mob boss) || !(boss instanceof EnforcedHomePoint)
                    || !(boss.level() instanceof ServerLevel level)
                    || !TFConfig.bossDropChests) {
                return;
            }
            boolean lichChest = boss instanceof Lich;
            if (!lichChest && !Config.TWILIGHT_LOOTR_ENABLED.get()) {
                return;
            }
            BlockPos pos = EntityUtil.bossChestLocation((Mob & EnforcedHomePoint) boss);
            boolean buffered = boss instanceof IBossLootBuffer;
            WATCHERS.add(new Watcher(level, pos, level.getBlockState(pos),
                    buffered ? null : boss.getLootTable(), buffered ? 0L : boss.getLootTableSeed(),
                    lichChest, WATCH_TICKS));
        });
    }

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        if (WATCHERS.isEmpty()) {
            return;
        }
        EventGuard.run(() -> {
            Iterator<Watcher> iterator = WATCHERS.iterator();
            while (iterator.hasNext()) {
                Watcher watcher = iterator.next();
                if (BossChestHandler.convertExistingChest(watcher.level, watcher.pos, watcher.before,
                        watcher.lootTable, watcher.seed, watcher.lichChest) || --watcher.ticks <= 0) {
                    iterator.remove();
                }
            }
        });
    }

    private static final class Watcher {

        private final ServerLevel level;
        private final BlockPos pos;
        private final BlockState before;
        private final ResourceKey<LootTable> lootTable;
        private final long seed;
        private final boolean lichChest;
        private int ticks;

        private Watcher(ServerLevel level, BlockPos pos, BlockState before,
                        ResourceKey<LootTable> lootTable, long seed, boolean lichChest, int ticks) {
            this.level = level;
            this.pos = pos;
            this.before = before;
            this.lootTable = lootTable;
            this.seed = seed;
            this.lichChest = lichChest;
            this.ticks = ticks;
        }
    }
}
