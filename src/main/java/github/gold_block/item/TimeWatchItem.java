package github.gold_block.item;

import github.gold_block.util.Tooltips;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/**
 * 时光怀表：佩戴时周期性地对周围方块追加随机刻，加速作物与随机刻方块。
 *
 * <p>点击逻辑由 Curios 适配层在 {@code compat/CuriosCompat} 中调用 {@link #tickAround}。</p>
 */
public class TimeWatchItem extends Item {
    private static final TagKey<Block> TIME_CORE_EXCLUDED = BlockTags.create(
            ResourceLocation.fromNamespaceAndPath("twilightforest", "time_core_excluded"));
    private static final int RANGE = 11;
    private static final int INTERVAL = 20;
    private static final int SAMPLES = 8 * 3 * INTERVAL;

    public TimeWatchItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    /** 由 Curios 的每 tick 回调驱动。 */
    public static void tickAround(ServerLevel level, BlockPos origin, RandomSource random) {
        if (level.getGameTime() % INTERVAL != 0) {
            return;
        }
        for (int i = 0; i < SAMPLES; i++) {
            BlockPos pos = origin.offset(random.nextInt(RANGE * 2) - RANGE,
                    random.nextInt(RANGE * 2) - RANGE,
                    random.nextInt(RANGE * 2) - RANGE);
            BlockState state = level.getBlockState(pos);
            if (!state.is(TIME_CORE_EXCLUDED) && state.isRandomlyTicking()) {
                state.randomTick(level, pos, random);
            }
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        Tooltips.append(this, tooltip);
    }
}
