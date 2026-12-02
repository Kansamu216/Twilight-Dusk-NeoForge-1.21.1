package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import github.gold_block.recipe.SpiritHarnessDyeRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** 配方序列化器注册。 */
public final class ModSpiritRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, TwilightDusk.MODID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<SpiritHarnessDyeRecipe>> HARNESS_DYE =
            SERIALIZERS.register("spirit_harness_dye",
                    () -> new SimpleCraftingRecipeSerializer<>(SpiritHarnessDyeRecipe::new));

    private ModSpiritRecipes() {
    }
}
