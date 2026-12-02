package github.gold_block.item;

import github.gold_block.util.Tooltips;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.Map;

/**
 * 炽铁镰刀。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code item/FieryScytheItem}：可用作锄头翻地、
 * 铲除作物与蜘蛛网，命中附加火焰粒子，横扫范围与实体触及更远，横扫伤害为 90%。</p>
 *
 * <p>原项目的范围破坏依赖 {@code util/BlockBreaker}；该工具类未随本批迁移，
 * 这里把 {@code area/rayTrace/breakBlock} 三个静态方法内联为私有实现，行为保持逐行一致。</p>
 */
public class FieryScytheItem extends SwordItem implements FieryTool {

    private static final int RANGE = 1;

    public static final float SWEEP_DAMAGE_FRACTION = 0.9F;
    public static final float SWEEPING_EDGE_FRACTION = (1.0F - SWEEP_DAMAGE_FRACTION) / 3.0F;

    private static final double SWEEP_RANGE = 1.0D * 1.5D;
    private static final double SWEEP_HEIGHT = 0.25D * 1.5D;

    private static final Map<Block, Block> TILLABLES = Map.of(
            Blocks.GRASS_BLOCK, Blocks.FARMLAND,
            Blocks.DIRT_PATH, Blocks.FARMLAND,
            Blocks.DIRT, Blocks.FARMLAND,
            Blocks.COARSE_DIRT, Blocks.DIRT,
            Blocks.ROOTED_DIRT, Blocks.DIRT);

    public FieryScytheItem(Tier tier, int damage, float speed, Properties properties) {
        super(tier, properties.attributes(SwordItem.createAttributes(tier, damage, speed)));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);
        Block result = TILLABLES.get(state.getBlock());
        if (result == null || (!state.is(Blocks.ROOTED_DIRT) && !onlyIfAirAbove(context))) {
            return InteractionResult.PASS;
        }
        Player player = context.getPlayer();
        level.playSound(player, pos, SoundEvents.HOE_TILL, SoundSource.BLOCKS, 1.0F, 1.0F);
        if (!level.isClientSide()) {
            if (state.is(Blocks.ROOTED_DIRT)) {
                Block.popResourceFromFace(level, pos, context.getClickedFace(),
                        new ItemStack(Items.HANGING_ROOTS));
            }
            level.setBlock(pos, result.defaultBlockState(), 11);
            level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, state));
            if (player != null) {
                context.getItemInHand().hurtAndBreak(1, player, LivingEntity.getSlotForHand(context.getHand()));
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    private static boolean onlyIfAirAbove(UseOnContext context) {
        return context.getClickedFace() != Direction.DOWN
                && context.getLevel().getBlockState(context.getClickedPos().above()).isAir();
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        boolean result = super.hurtEnemy(stack, target, attacker);
        if (result) {
            FieryTool.flameParticles(target);
        }
        return result;
    }

    private static AABB sweepBox(Entity target) {
        return target.getBoundingBox().inflate(SWEEP_RANGE, SWEEP_HEIGHT, SWEEP_RANGE);
    }

    @Override
    public AABB getSweepHitBox(ItemStack stack, Player player, Entity target) {
        return sweepBox(target);
    }

    @Override
    public boolean isCorrectToolForDrops(ItemStack stack, BlockState state) {
        return canMine(state);
    }

    private boolean canMine(BlockState state) {
        return state.is(BlockTags.MINEABLE_WITH_HOE)
                || state.is(BlockTags.CROPS)
                || state.is(Blocks.COBWEB);
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        if (state.is(Blocks.COBWEB)) {
            return 15.0F;
        }
        return canMine(state) ? 8.0F : 1.0F;
    }

    @Override
    public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity entity) {
        if (state.getDestroySpeed(level, pos) != 0.0F) {
            stack.hurtAndBreak(canMine(state) ? 1 : 2, entity, EquipmentSlot.MAINHAND);
        }
        if (canMine(state)) {
            for (BlockPos target : area(entity, pos, RANGE)) {
                if (level.isClientSide()) {
                    continue;
                }
                BlockState targetState = level.getBlockState(target);
                if (!canMine(targetState)) {
                    continue;
                }
                if (breakBlock(level, target, stack, entity)) {
                    if (targetState.getDestroySpeed(level, target) != 0.0F) {
                        stack.hurtAndBreak(1, entity, EquipmentSlot.MAINHAND);
                    }
                }
            }
        }
        return true;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        Tooltips.append(this, tooltip);
    }

    // ---------------------------------------------------------------------
    // BlockBreaker 内联实现（原 util/BlockBreaker，逐行对齐）
    // ---------------------------------------------------------------------

    private static Iterable<BlockPos> area(LivingEntity entity, BlockPos pos, int range) {
        BlockHitResult hitResult = rayTrace(entity, 10.0D, false);
        Direction direction = hitResult.getDirection();
        boolean hasX = direction.getStepX() == 0;
        boolean hasY = direction.getStepY() == 0;
        boolean hasZ = direction.getStepZ() == 0;
        Vec3i start = new Vec3i(hasX ? -range : 0, hasY ? -range : 0, hasZ ? -range : 0);
        Vec3i end = new Vec3i(hasX ? range : 0, hasY ? (range * 2) - 1 : 0, hasZ ? range : 0);
        return BlockPos.betweenClosed(pos.offset(start), pos.offset(end));
    }

    private static BlockHitResult rayTrace(LivingEntity entity, double distance, boolean fluids) {
        HitResult hit = entity.pick(distance, 1.0F, fluids);
        return hit instanceof BlockHitResult blockHit
                ? blockHit
                : BlockHitResult.miss(entity.getEyePosition(), Direction.UP, entity.blockPosition());
    }

    private static boolean breakBlock(Level level, BlockPos pos, ItemStack stack, LivingEntity entity) {
        BlockState state = level.getBlockState(pos);
        if (state.isAir()) {
            return false;
        }
        FluidState fluidState = level.getFluidState(pos);
        if (!(state.getBlock() instanceof net.minecraft.world.level.block.BaseFireBlock)) {
            level.levelEvent(2001, pos, Block.getId(state));
        }
        BlockEntity blockEntity = state.hasBlockEntity() ? level.getBlockEntity(pos) : null;
        Block.dropResources(state, level, pos, blockEntity, entity, stack);
        boolean flag = level.setBlock(pos, fluidState.createLegacyBlock(), 3, 512);
        if (flag) {
            level.gameEvent(GameEvent.BLOCK_DESTROY, pos, GameEvent.Context.of(entity, state));
        }
        return flag;
    }
}
