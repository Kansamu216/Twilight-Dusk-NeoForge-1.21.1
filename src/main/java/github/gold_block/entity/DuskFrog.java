package github.gold_block.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

/** Initial 1.21.1 NeoForge shell; Twilight Forest behavior is migrated separately. */
public class DuskFrog extends Frog {
    public DuskFrog(EntityType<? extends Frog> type, Level level) {
        super(type, level);
    }

    public static boolean checkFrogSpawnRules(EntityType<DuskFrog> type, LevelAccessor level,
                                              MobSpawnType reason, BlockPos pos, RandomSource random) {
        return Frog.checkFrogSpawnRules(type, level, reason, pos, random);
    }
}
