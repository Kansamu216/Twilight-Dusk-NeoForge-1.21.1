package github.gold_block.twilightlootr.init;

import github.gold_block.TwilightDusk;
import github.gold_block.twilightlootr.block.TFLootrBossChestBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Boss 箱子方块注册（1.21.1）。
 *
 * <p>仅在 {@code lootr} 加载时由 {@link TwilightLootrRegistry} 注册到
 * {@code modEventBus}。</p>
 */
public class TLBlocks {

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(Registries.BLOCK, TwilightDusk.MODID);

    public static final DeferredHolder<Block, Block> BOSS_CHEST = BLOCKS.register("boss_chest",
            () -> new TFLootrBossChestBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHEST).strength(2.5F)));
}
