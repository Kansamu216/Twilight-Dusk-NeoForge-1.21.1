package github.gold_block.block;

import com.mojang.serialization.MapCodec;
import github.gold_block.block.entity.WildmancerSpawnerBlockEntity;
import github.gold_block.registry.ModBlockEntities;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

/**
 * 荒野法师刷怪笼：玩家靠近时生成一次荒芜法师，随后自毁。
 *
 * <p>对齐 Twilight Dusk 原项目 {@code block/WildmancerSpawnerBlock}，
 * 用于荒野法师庭院结构内部。</p>
 */
public class WildmancerSpawnerBlock extends BaseEntityBlock {
    public static final MapCodec<WildmancerSpawnerBlock> CODEC = simpleCodec(WildmancerSpawnerBlock::new);

    public WildmancerSpawnerBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new WildmancerSpawnerBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state,
                                                                 BlockEntityType<T> type) {
        return createTickerHelper(type, ModBlockEntities.WILDMANCER_SPAWNER.get(),
                WildmancerSpawnerBlockEntity::tick);
    }
}
