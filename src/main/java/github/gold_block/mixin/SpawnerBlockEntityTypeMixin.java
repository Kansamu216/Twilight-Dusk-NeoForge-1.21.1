package github.gold_block.mixin;

import github.gold_block.registry.ModBlocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 让 `sinister_spawner` 复用原版刷怪笼的方块实体类型。
 *
 * <p>对齐 Twilight Dusk 原项目 {@code mixin/SpawnerBlockEntityTypeMixin}。
 * 本模组的邪恶刷怪笼直接使用原版 {@code SpawnerBlock}，但方块实体类型检查只认
 * `minecraft:spawner` 自身方块；不放开这一层，放置后会因无法创建方块实体而报错。</p>
 */
@Mixin(BlockEntityType.class)
public abstract class SpawnerBlockEntityTypeMixin {

    @Inject(method = "isValid", at = @At("HEAD"), cancellable = true)
    private void twilightDusk$allowSinisterSpawner(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this == BlockEntityType.MOB_SPAWNER && state.is(ModBlocks.SINISTER_SPAWNER.get())) {
            cir.setReturnValue(true);
        }
    }
}
