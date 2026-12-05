package github.gold_block.block.entity;

import github.gold_block.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/** 荒芜法师奖杯方块实体：本体无状态，仅用于挂载奖杯渲染器。 */
public class DeglusTrophyBlockEntity extends BlockEntity {
    public DeglusTrophyBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.DEGLUS_TROPHY.get(), pos, state);
    }
}
