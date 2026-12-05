package github.gold_block.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

/** 恐怖陶瓦（直线）：横竖两种走向。 */
public class TerrorcottaLinesBlock extends Block {
    public static final MapCodec<TerrorcottaLinesBlock> CODEC = simpleCodec(TerrorcottaLinesBlock::new);
    public static final BooleanProperty ROTATED = BooleanProperty.create("rotated");

    public TerrorcottaLinesBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(ROTATED, false));
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(ROTATED);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(ROTATED,
                context.getHorizontalDirection().getAxis() == Direction.Axis.X);
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        if (rotation == Rotation.CLOCKWISE_90 || rotation == Rotation.COUNTERCLOCKWISE_90) {
            return state.setValue(ROTATED, !state.getValue(ROTATED));
        }
        return state;
    }
}
