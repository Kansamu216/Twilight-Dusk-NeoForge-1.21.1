package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import github.gold_block.block.entity.DeglusTrophyBlockEntity;
import github.gold_block.block.entity.WildmancerSpawnerBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** 方块实体注册。 */
public final class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, TwilightDusk.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WildmancerSpawnerBlockEntity>>
            WILDMANCER_SPAWNER = BLOCK_ENTITIES.register("wildmancer_spawner",
            () -> BlockEntityType.Builder.of(WildmancerSpawnerBlockEntity::new,
                    ModBlocks.WILDMANCER_SPAWNER.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DeglusTrophyBlockEntity>>
            DEGLUS_TROPHY = BLOCK_ENTITIES.register("deglus_trophy",
            () -> BlockEntityType.Builder.of(DeglusTrophyBlockEntity::new,
                    ModBlocks.DEGLUS_TROPHY.get()).build(null));

    private ModBlockEntities() {
    }
}
