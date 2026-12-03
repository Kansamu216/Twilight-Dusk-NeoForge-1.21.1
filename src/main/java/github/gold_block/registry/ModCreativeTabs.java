package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import github.gold_block.twilightlootr.init.TLItems;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(net.minecraft.core.registries.Registries.CREATIVE_MODE_TAB, TwilightDusk.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = TABS.register("main", () ->
            CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + TwilightDusk.MODID))
                    .icon(() -> new ItemStack(ModItems.PHANTOM_INGOT.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.PHANTOM_INGOT.get());
                        output.accept(ModItems.PHANTOM_ARMOR_PLATE.get());
                        output.accept(ModItems.EXTREME_COLD_ICE_BONES.get());
                        output.accept(ModItems.MAZE_GEL.get());
                        output.accept(ModItems.RUSTED_IRON_SHEET.get());
                        output.accept(ModItems.AURORA_ICE_HEART.get());
                        output.accept(ModItems.DRIED_TOWER_SPIRIT.get());
                        output.accept(ModItems.DUSK_FROGSPAWN.get());
                        output.accept(ModItems.DUSK_FROG_SPAWN_EGG.get());
                        output.accept(ModItems.SUNSET_ELF_SPAWN_EGG.get());
                        output.accept(ModItems.DUSK_TADPOLE_BUCKET.get());
                        output.accept(ModItems.PHANTOM_SWORD.get());
                        output.accept(ModItems.PHANTOM_PICKAXE.get());
                        output.accept(ModItems.PHANTOM_AXE.get());
                        output.accept(ModItems.MEDAL.get());
                        output.accept(ModItems.TWILIGHT_MEDAL.get());
                        output.accept(ModItems.FRIGID_MEDAL.get());
                        output.accept(ModItems.BLAZING_MEDAL.get());
                        output.accept(ModItems.KNIGHT_MEDAL.get());
                        if (TLItems.BOSS_CHEST.isBound()) {
                            output.accept(TLItems.BOSS_CHEST.get());
                        }
                        output.accept(ModItems.TIME_WATCH.get());
                        output.accept(ModItems.FIERY_AXE.get());
                        output.accept(ModItems.FIERY_SHOVEL.get());
                        output.accept(ModItems.FIERY_SCYTHE.get());
                        output.accept(ModItems.FROSTY_PICK.get());
                        output.accept(ModItems.TOWER_DESTROYER.get());
                        output.accept(ModItems.MAGIC_SWORD.get());
                        output.accept(ModItems.NAGA_CURVED_SWORD.get());
                        output.accept(ModItems.BURST_SCEPTER.get());
                        output.accept(ModItems.KNIGHT_SPEAR.get());
                        output.accept(ModItems.PHANTOM_KNIGHT_SPEAR.get());
                        output.accept(ModItems.KNIGHT_HAMMER.get());
                        output.accept(ModItems.KNIGHT_ARROW.get());
                        output.accept(ModItems.PHANTOM_KNIGHT_ARROW.get());
                        output.accept(ModItems.GOBLIN_DRUID_SPAWN_EGG.get());
                        output.accept(ModItems.STRONGHOLD_SLIME_SPAWN_EGG.get());
                        output.accept(ModItems.TOWER_SPIRIT_SPAWN_EGG.get());
                        ModItems.SPIRIT_HARNESSES.values().forEach(harness -> output.accept(harness.get()));
                    })
                    .build());

    private ModCreativeTabs() {
    }
}
