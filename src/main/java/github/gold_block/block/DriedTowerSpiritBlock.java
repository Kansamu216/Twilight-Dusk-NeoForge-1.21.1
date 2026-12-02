package github.gold_block.block;

import github.gold_block.registry.ModSounds;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

/**
 * 干燥高塔乐魂。
 *
 * <p>实现对齐 Twilight Dusk 原项目 {@code block/DriedTowerSpiritBlock}：
 * 四阶段失水方块，含水只影响流体状态，阶段仅由喂食推进。</p>
 *
 * <p>喂食物品通过数据标签 {@code #twilight_dusk:tower_spirit_food} 判定，
 * 避免在代码中硬编码暮色森林物品，同时保持与原设计一致的「用卡米尼特喂养」行为。</p>
 */
public class DriedTowerSpiritBlock extends HorizontalDirectionalBlock implements SimpleWaterloggedBlock {
    public static final TagKey<Item> FOOD = ItemTags.create(
            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("twilight_dusk", "tower_spirit_food"));

    public static final SoundType SOUNDS = new SoundType(
            1, 1, SoundEvents.EMPTY, SoundEvents.EMPTY, SoundEvents.EMPTY, SoundEvents.EMPTY, SoundEvents.EMPTY) {
        @Override
        public SoundEvent getBreakSound() {
            return ModSounds.DRIED_BREAK.get();
        }

        @Override
        public SoundEvent getStepSound() {
            return ModSounds.DRIED_STEP.get();
        }

        @Override
        public SoundEvent getFallSound() {
            return ModSounds.DRIED_FALL.get();
        }
    };

    public static final IntegerProperty STAGE = IntegerProperty.create("stage", 0, 3);
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    private static final VoxelShape SHAPE = Block.box(3, 0, 3, 13, 10, 13);
    /** 最高阶段。第 4 次喂食需要生成高塔乐魂幼体，待该实体迁移后接入。 */
    public static final int MAX_STAGE = 3;

    public static final MapCodec<DriedTowerSpiritBlock> CODEC = simpleCodec(DriedTowerSpiritBlock::new);

    @Override
    public MapCodec<DriedTowerSpiritBlock> codec() {
        return CODEC;
    }

    public DriedTowerSpiritBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH)
                .setValue(STAGE, 0).setValue(WATERLOGGED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, STAGE, WATERLOGGED);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite())
                .setValue(WATERLOGGED,
                        context.getLevel().getFluidState(context.getClickedPos()).getType() == Fluids.WATER);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighbor,
                                  LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (state.getValue(WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        return super.updateShape(state, direction, neighbor, level, pos, neighborPos);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (!level.isClientSide) {
            level.playSound(null, pos, state.getValue(WATERLOGGED)
                    ? ModSounds.DRIED_PLACE_IN_WATER.get()
                    : ModSounds.DRIED_PLACE.get(), SoundSource.BLOCKS, 1, 1);
        }
    }

    @Override
    public ItemInteractionResult useItemOn(ItemStack food, BlockState state, Level level, BlockPos pos,
                                           Player player, InteractionHand hand, BlockHitResult hit) {
        if (!food.is(FOOD)) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (level.isClientSide) {
            return ItemInteractionResult.SUCCESS;
        }
        if (!(level instanceof net.minecraft.server.level.ServerLevel server)) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (!advance(server, pos, state)) {
            return ItemInteractionResult.FAIL;
        }
        if (!player.getAbilities().instabuild) {
            food.shrink(1);
        }
        level.playSound(null, pos, ModSounds.DRIED_TRANSITION.get(), SoundSource.BLOCKS, 1, 1);
        server.sendParticles(ParticleTypes.HAPPY_VILLAGER,
                pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 15, 0.35, 0.35, 0.35, 0.02);
        return ItemInteractionResult.CONSUME;
    }

    /**
     * 推进一个阶段。
     *
     * <p>阶段 0→3 直接推进。原项目在达到阶段 3 后再次喂食会生成高塔乐魂幼体；
     * 该实体尚未迁移，此处返回 {@code false}，保持方块与材料不变，避免出现无产物的消耗。</p>
     */
    public static boolean advance(net.minecraft.server.level.ServerLevel level, BlockPos pos, BlockState state) {
        if (state.getValue(STAGE) < MAX_STAGE) {
            return level.setBlock(pos, state.setValue(STAGE, state.getValue(STAGE) + 1), 3);
        }
        return false;
    }
}
