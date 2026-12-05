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

    /** 荒野法师庭院：生成荒芜法师的一次性刷怪笼。 */
    public static final DeferredBlock<Block> WILDMANCER_SPAWNER = BLOCKS.register(
            "wildmancer_spawner",
            () -> new github.gold_block.block.WildmancerSpawnerBlock(
                    BlockBehaviour.Properties.of().mapColor(MapColor.STONE).noLootTable()
                            .noOcclusion().strength(-1.0F, 3600000.8F)));

    /** 荒芜法师奖杯方块。 */
    public static final DeferredBlock<Block> DEGLUS_TROPHY = BLOCKS.register(
            "deglus_trophy",
            () -> new github.gold_block.block.DeglusTrophyBlock(
                    BlockBehaviour.Properties.of().mapColor(MapColor.METAL).instabreak()
                            .sound(SoundType.METAL).noOcclusion()));

    /** 恐怖陶瓦三种变体：荒野法师庭院与遗迹的装饰方块。 */
    public static final DeferredBlock<Block> TERRORCOTTA_ARCS = BLOCKS.register(
            "terrorcotta_arcs",
            () -> new github.gold_block.block.TerrorcottaArcsBlock(
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).strength(1.5F)
                            .sound(SoundType.STONE)));

    public static final DeferredBlock<Block> TERRORCOTTA_CURVES = BLOCKS.register(
            "terrorcotta_curves",
            () -> new github.gold_block.block.TerrorcottaCurvesBlock(
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).strength(1.5F)
                            .sound(SoundType.STONE)));

    public static final DeferredBlock<Block> TERRORCOTTA_LINES = BLOCKS.register(
            "terrorcotta_lines",
            () -> new github.gold_block.block.TerrorcottaLinesBlock(
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).strength(1.5F)
                            .sound(SoundType.STONE)));

    /** 加冕地毯：庭院王座区自动连接的地毯。 */
    public static final DeferredBlock<Block> CORONATION_CARPET = BLOCKS.register(
            "coronation_carpet",
            () -> new github.gold_block.block.CoronationCarpetBlock(
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(0.1F)
                            .noOcclusion().sound(SoundType.WOOL)));

    /** 邪恶刷怪笼：庭院内复用原版刷怪笼方块。 */
    public static final DeferredBlock<Block> SINISTER_SPAWNER = BLOCKS.register(
            "sinister_spawner",
            () -> new net.minecraft.world.level.block.SpawnerBlock(
                    BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(5.0F)
                            .noOcclusion().sound(SoundType.METAL)));

    /** 绳索。 */
    public static final DeferredBlock<Block> ROPE = BLOCKS.register(
            "rope",
            () -> new github.gold_block.block.RopeBlock(
                    BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(0.2F)
                            .noOcclusion().noCollission().sound(SoundType.WOOL)));

    private ModBlocks() {
    }
}
