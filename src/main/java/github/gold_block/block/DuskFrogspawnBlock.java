package github.gold_block.block;

import net.minecraft.world.level.block.FrogspawnBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

/**
 * 暮光蛙卵。
 *
 * <p>收敛到原版 {@link FrogspawnBlock}：形态、碰撞、随机刻生长等行为直接复用原版实现，
 * 只在需要改变「孵化出暮光蝌蚪」这一步时再覆盖对应逻辑。</p>
 */
public class DuskFrogspawnBlock extends FrogspawnBlock {
    public DuskFrogspawnBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }
}
