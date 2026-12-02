package github.gold_block.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.animal.frog.Tadpole;
import net.minecraft.world.level.Level;

/** Initial 1.21.1 NeoForge implementation with isolated custom growth behavior. */
public class DuskTadpole extends Tadpole {
    private static final int TICKS_TO_GROW = 24000;
    private int growthAge;

    public DuskTadpole(EntityType<? extends Tadpole> type, Level level) {
        super(type, level);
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
