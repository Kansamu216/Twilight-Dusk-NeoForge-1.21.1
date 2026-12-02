package github.gold_block.item;

import github.gold_block.util.Tooltips;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import twilightforest.init.TFBlocks;

/**
 * 高塔摧毁者：挖掘塔木类方块时获得极高加速。
 *
 * <p>实现对齐 Twilight Dusk 原项目 {@code item/TowerDestroyerItem}。</p>
 */
public class TowerDestroyerItem extends AxeItem {
    /** 塔木类方块标签，用于识别塔木木板。 */
    private static final TagKey<Block> TOWERWOOD = BlockTags.create(
            ResourceLocation.fromNamespaceAndPath("twilightforest", "towerwood"));
    private static final float TOWERWOOD_SPEED_MULTIPLIER = 17.0F;

    public TowerDestroyerItem(Properties properties) {
        super(Tiers.DIAMOND, properties.attributes(AxeItem.createAttributes(Tiers.DIAMOND, 6.0F, -3.0F)));
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        float speed = super.getDestroySpeed(stack, state);
        boolean towerwood = state.is(TOWERWOOD) || state.is(TFBlocks.ENCASED_TOWERWOOD.get());
        return towerwood ? speed * TOWERWOOD_SPEED_MULTIPLIER : speed;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        Tooltips.append(this, tooltip);
    }
}
