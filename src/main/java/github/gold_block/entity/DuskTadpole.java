package github.gold_block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.animal.frog.Tadpole;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

/**
 * 暮光蝌蚪。
 *
 * <p>已迁移自定义成长计时：约 24000 tick 后转换为 {@link DuskFrog}，
 * 并保留自定义名称、无敌与持久化状态。</p>
 */
public class DuskTadpole extends Tadpole {
    private static final int TICKS_TO_GROW = 24000;
    private int growthAge;

    public DuskTadpole(EntityType<? extends Tadpole> type, Level level) {
        super(type, level);
    }

    /**
     * 暮光蝌蚪生成判定：生成位置必须处于水中。
     *
     * <p>使用自有流体标签判定，避免依赖未核实的原版静态方法。</p>
     */
    public static boolean checkDuskTadpoleSpawnRules(EntityType<DuskTadpole> type, LevelAccessor level,
                                                     MobSpawnType reason, BlockPos pos, RandomSource random) {
        return level.getFluidState(pos).is(FluidTags.WATER);
    }


    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide()) {
            this.growthAge++;
            if (this.growthAge >= TICKS_TO_GROW) {
                this.growIntoFrog();
            }
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("TwilightDuskGrowthAge", this.growthAge);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.growthAge = tag.getInt("TwilightDuskGrowthAge");
    }

    /**
     * 抑制原版「年龄到点转换为原版青蛙」的路径。
     *
     * <p>本实体的成长统一由 {@link #growthAge} 驱动，转换目标是暮光青蛙。
     * 若同时走原版路径，会在同一时刻产出原版青蛙与暮光青蛙两只实体。</p>
     */
    @Override
    protected void ageBoundaryReached() {
        // 由 growthAge 统一驱动成长，避免双份生成。
    }

    private void growIntoFrog() {
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        DuskFrog frog = github.gold_block.registry.ModEntities.DUSK_FROG.get().create(serverLevel);
        if (frog == null) {
            return;
        }
        frog.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
        frog.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(frog.blockPosition()),
                MobSpawnType.CONVERSION, (SpawnGroupData) null);
        frog.setNoAi(this.isNoAi());
        if (this.hasCustomName()) {
            frog.setCustomName(this.getCustomName());
            frog.setCustomNameVisible(this.isCustomNameVisible());
        }
        frog.setPersistenceRequired();
        this.playSound(SoundEvents.TADPOLE_GROW_UP, 0.15F, 1.0F);
        serverLevel.addFreshEntityWithPassengers(frog);
        this.discard();
    }
}
