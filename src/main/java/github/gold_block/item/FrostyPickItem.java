package github.gold_block.item;

import github.gold_block.util.Tooltips;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import twilightforest.init.TFMobEffects;

/**
 * 极寒冰镐：对高硬度方块额外加速，命中附加霜冻，可正常采集斧类方块。
 *
 * <p>实现对齐 Twilight Dusk 原项目 {@code item/FrostyPickItem}。</p>
 */
public class FrostyPickItem extends PickaxeItem {
    private static final int FREEZE_TICKS = 60;
    private static final float HARD_BLOCK_THRESHOLD = 30.0F;
    private static final float HARD_BLOCK_BONUS = 1.5F;

    public FrostyPickItem(Properties properties) {
        super(Tiers.DIAMOND, properties.attributes(PickaxeItem.createAttributes(Tiers.DIAMOND, 5, -2.9F)));
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        float speed = super.getDestroySpeed(stack, state);
        return state.getDestroySpeed(EmptyBlockGetter.INSTANCE, BlockPos.ZERO) >= HARD_BLOCK_THRESHOLD
                ? speed * HARD_BLOCK_BONUS
                : speed;
    }

    @Override
    public boolean isCorrectToolForDrops(ItemStack stack, BlockState state) {
        if (state.is(BlockTags.MINEABLE_WITH_AXE)) {
            return this.getTier().createToolProperties(BlockTags.MINEABLE_WITH_AXE).isCorrectForDrops(state);
        }
        return super.isCorrectToolForDrops(stack, state);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        target.addEffect(new MobEffectInstance(TFMobEffects.FROSTY, FREEZE_TICKS, 0), attacker);
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        Tooltips.append(this, tooltip);
    }
}
