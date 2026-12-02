package github.gold_block.twilightlootr.block;

import github.gold_block.twilightlootr.block.entity.TFLootrBossChestBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import noobanidus.mods.lootr.common.block.LootrChestBlock;

/**
 * Boss 专用 Lootr 箱子方块（1.21.1）。
 *
 * <p>直接继承 Lootr 自带的 {@link LootrChestBlock}，只覆写 {@link #newBlockEntity}
 * 以使用 {@link TFLootrBossChestBlockEntity}。1.21.1 中原 Twilight Forest 的
 * {@code TFChestBlock} 已移除，所有原版箱子统一基于 {@code ChestBlock}，
 * Lootr 自身即继承 {@code ChestBlock}，故此处无需再做桥接。</p>
 */
public class TFLootrBossChestBlock extends LootrChestBlock {

    public TFLootrBossChestBlock(Properties properties) {
        super(properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TFLootrBossChestBlockEntity(pos, state);
    }
}
