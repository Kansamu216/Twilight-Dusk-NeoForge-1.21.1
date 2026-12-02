package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(TwilightDusk.MODID);

    public static final DeferredBlock<Block> DRIED_TOWER_SPIRIT = BLOCKS.register(
            "dried_tower_spirit",
            () -> new github.gold_block.block.DriedTowerSpiritBlock(
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY).strength(0.5F)
                            .noOcclusion().sound(github.gold_block.block.DriedTowerSpiritBlock.SOUNDS)));

    public static final DeferredBlock<Block> DUSK_FROGSPAWN = BLOCKS.register(
            "dusk_frogspawn",
            () -> new github.gold_block.block.DuskFrogspawnBlock(
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN).instabreak().noOcclusion()
                            .noCollission().sound(SoundType.FROGSPAWN)
                            .pushReaction(PushReaction.DESTROY)));

    private ModBlocks() {
    }
}
