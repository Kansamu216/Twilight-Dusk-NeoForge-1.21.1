package github.gold_block.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.IceBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

/** 极寒冰镐挖掘冰类方块时保证掉落冰本身。 */
public final class FrostyPickIceModifier extends LootModifier {
    public static final MapCodec<FrostyPickIceModifier> CODEC = RecordCodecBuilder.mapCodec(instance ->
            codecStart(instance).apply(instance, FrostyPickIceModifier::new));

    private FrostyPickIceModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> drops, LootContext context) {
        BlockState state = context.getParamOrNull(LootContextParams.BLOCK_STATE);
        if (state == null || !(state.is(BlockTags.ICE) || state.getBlock() instanceof IceBlock)
                || !state.getBlock().getLootTable().equals(context.getQueriedLootTableId())) {
            return drops;
        }
        Item ice = state.getBlock().asItem();
        if (ice != Items.AIR && drops.stream().noneMatch(stack -> stack.is(ice))) {
            drops.add(new ItemStack(ice));
        }
        return drops;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
