package github.gold_block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.animal.frog.Tadpole;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

/** Initial 1.21.1 NeoForge shell; custom growth and brain behavior is migrated separately. */
public class DuskTadpole extends Tadpole {
    public DuskTadpole(EntityType<? extends Tadpole> type, Level level) {
        super(type, level);
    }

    public static boolean checkTadpoleSpawnRules(EntityType<DuskTadpole> type, LevelAccessor level,
                                                 MobSpawnType reason, BlockPos pos, RandomSource random) {
        return Tadpole.checkTadpoleSpawnRules(type, level, reason, pos, random);
    }
}
