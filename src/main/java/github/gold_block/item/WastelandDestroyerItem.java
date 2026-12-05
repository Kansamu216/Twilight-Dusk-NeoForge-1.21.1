package github.gold_block.item;

import github.gold_block.util.Tooltips;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.state.BlockState;
import twilightforest.init.TFBlocks;

/**
 * 高塔摧毁者的废土版：对荆棘与树篱有极高破坏倍率。
 *
 * <p>对齐 Twilight Dusk 原项目 {@code item/WastelandDestroyerItem}：
 * 荆棘 17 倍、树篱 17 倍、其余可采掘方块 2 倍。强制掉落与荆棘免疫伤害
 * 由 {@code event/WastelandDestroyerEvents} 处理。</p>
 */
public class WastelandDestroyerItem extends ShearsItem {
    private static final float THORNS_MULTIPLIER = 17.0F;
    private static final float HEDGE_MULTIPLIER = 17.0F;
    private static final float TOOL_MULTIPLIER = 2.0F;

    public WastelandDestroyerItem(Properties properties) {
        super(properties);
    }

    public static boolean isThorns(BlockState state) {
        return state.is(TFBlocks.BROWN_THORNS.get()) || state.is(TFBlocks.GREEN_THORNS.get())
                || state.is(TFBlocks.BURNT_THORNS.get()) || state.is(TFBlocks.THORN_ROSE.get());
    }

    public static boolean isHedge(BlockState state) {
        return state.is(TFBlocks.HEDGE.get());
    }

    public static boolean needsForcedDrop(BlockState state) {
        return state.is(TFBlocks.BROWN_THORNS.get()) || state.is(TFBlocks.GREEN_THORNS.get())
                || state.is(TFBlocks.BURNT_THORNS.get());
    }

    @Override
    public boolean isCorrectToolForDrops(ItemStack stack, BlockState state) {
        return super.isCorrectToolForDrops(stack, state) || isThorns(state);
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        float speed = super.getDestroySpeed(stack, state);
        if (isThorns(state)) {
            return speed * THORNS_MULTIPLIER;
        }
        if (isHedge(state)) {
            return speed * HEDGE_MULTIPLIER;
        }
        return speed > 1.0F || isCorrectToolForDrops(stack, state) ? speed * TOOL_MULTIPLIER : speed;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        Tooltips.append(this, tooltip);
    }
}
