package github.gold_block.twilightlootr.init;

import github.gold_block.TwilightDusk;
import github.gold_block.twilightlootr.block.entity.TFLootrBossChestBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Boss 箱子方块实体注册（1.21.1）。
 *
 * <p>仅在 {@code lootr} 加载时由 {@link TwilightLootrRegistry} 注册。</p>
 */
public class TLBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, TwilightDusk.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<TFLootrBossChestBlockEntity>> BOSS_CHEST =
            BLOCK_ENTITIES.register("boss_chest",
                    () -> BlockEntityType.Builder.of(TFLootrBossChestBlockEntity::new, TLBlocks.BOSS_CHEST.get())
                            .build(null));
}
