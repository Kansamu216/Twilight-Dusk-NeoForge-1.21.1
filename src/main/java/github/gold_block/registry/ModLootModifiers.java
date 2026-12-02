package github.gold_block.registry;

import com.mojang.serialization.MapCodec;
import github.gold_block.TwilightDusk;
import github.gold_block.loot.AddItemModifier;
import github.gold_block.loot.FieryToolSmeltingModifier;
import github.gold_block.loot.FrostyPickIceModifier;
import github.gold_block.loot.LichSwordModifier;
import github.gold_block.loot.TowerDestroyerReplaceModifier;
import github.gold_block.loot.YetiBonesModifier;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

/**
 * 全局战利品修饰器注册。
 *
 * <p>1.21.1 的 {@code IGlobalLootModifier#codec()} 返回 {@link MapCodec}，
 * 注册表键为 {@link NeoForgeRegistries.Keys#GLOBAL_LOOT_MODIFIER_SERIALIZERS}。</p>
 */
public final class ModLootModifiers {
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, TwilightDusk.MODID);

    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<AddItemModifier>> ADD_ITEM =
            LOOT_MODIFIERS.register("add_item", () -> AddItemModifier.CODEC);
    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<YetiBonesModifier>> YETI_BONES =
            LOOT_MODIFIERS.register("yeti_bones", () -> YetiBonesModifier.CODEC);
    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<LichSwordModifier>> LICH_SWORD =
            LOOT_MODIFIERS.register("lich_sword", () -> LichSwordModifier.CODEC);
    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<TowerDestroyerReplaceModifier>>
            TOWER_DESTROYER_REPLACE = LOOT_MODIFIERS.register("tower_destroyer_replace",
                    () -> TowerDestroyerReplaceModifier.CODEC);
    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<FieryToolSmeltingModifier>>
            FIERY_TOOL_SMELTING = LOOT_MODIFIERS.register("fiery_tool_smelting",
                    () -> FieryToolSmeltingModifier.CODEC);
    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<FrostyPickIceModifier>>
            FROSTY_PICK_ICE = LOOT_MODIFIERS.register("frosty_pick_ice", () -> FrostyPickIceModifier.CODEC);

    private ModLootModifiers() {
    }
}
