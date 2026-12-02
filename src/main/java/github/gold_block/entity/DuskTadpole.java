package github.gold_block.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.frog.Tadpole;
import net.minecraft.world.level.Level;

/** Initial 1.21.1 NeoForge shell; custom growth and brain behavior is migrated separately. */
public class DuskTadpole extends Tadpole {
    public DuskTadpole(EntityType<? extends Tadpole> type, Level level) {
        super(type, level);
    }
}
