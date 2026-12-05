package github.gold_block.item;

import javax.annotation.Nullable;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

/**
 * 荒芜法师奖杯：空手使用时直接戴到头上，也可作为方块放置。
 *
 * <p>对齐 Twilight Dusk 原项目 {@code item/DeglusTrophyItem}。
 * 头饰渲染复用方块模型（{@code client/DeglusTrophyRenderer}）。</p>
 */
public class DeglusTrophyItem extends BlockItem {
    public DeglusTrophyItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.getItemBySlot(EquipmentSlot.HEAD).isEmpty()) {
            player.setItemSlot(EquipmentSlot.HEAD, stack.split(1));
            if (!level.isClientSide()) {
                player.awardStat(Stats.ITEM_USED.get(this));
            }
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
        }
        return InteractionResultHolder.fail(stack);
    }

    @Override
    public boolean canEquip(ItemStack stack, EquipmentSlot slot, net.minecraft.world.entity.LivingEntity entity) {
        return slot == EquipmentSlot.HEAD;
    }

    @Nullable
    @Override
    public EquipmentSlot getEquipmentSlot(ItemStack stack) {
        return EquipmentSlot.HEAD;
    }
}
