package github.gold_block.compat.curios;

import github.gold_block.registry.ModItems;
import net.minecraft.world.entity.LivingEntity;
import top.theillusivec4.curios.api.CuriosApi;

/** 荒芜法师奖杯的 Curios 佩戴判定。 */
public final class DeglusCuriosCompat {

    private DeglusCuriosCompat() {
    }

    /** 是否在可见槽位佩戴奖杯。 */
    public static boolean isEquipped(LivingEntity entity) {
        return CuriosApi.getCuriosInventory(entity)
                .map(handler -> handler.isEquipped(ModItems.DEGLUS_TROPHY.get()))
                .orElse(false);
    }
}
