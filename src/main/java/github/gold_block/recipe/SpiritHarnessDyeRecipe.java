package github.gold_block.recipe;

import github.gold_block.item.SpiritHarnessItem;
import github.gold_block.registry.ModItems;
import github.gold_block.registry.ModSpiritRecipes;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

/**
 * 任意颜色挽具加一份染料改色。
 *
 * <p>实现对齐 Twilight Dusk 原项目 {@code recipe/SpiritHarnessDyeRecipe}：
 * 保留原挽具上的全部组件（自定义名称等），只替换颜色。
 * 1.21.1 起物品数据改为组件，因此用 {@code applyComponents} 复制而不是复制 NBT。</p>
 */
public class SpiritHarnessDyeRecipe extends CustomRecipe {
    public SpiritHarnessDyeRecipe(CraftingBookCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        int harnesses = 0;
        int dyes = 0;
        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (stack.isEmpty()) {
                continue;
            }
            if (stack.getItem() instanceof SpiritHarnessItem) {
                harnesses++;
            } else if (stack.getItem() instanceof DyeItem) {
                dyes++;
            } else {
                return false;
            }
        }
        return harnesses == 1 && dyes == 1;
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        ItemStack original = ItemStack.EMPTY;
        DyeItem dye = null;
        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (stack.getItem() instanceof SpiritHarnessItem) {
                original = stack;
            }
            if (stack.getItem() instanceof DyeItem found) {
                dye = found;
            }
        }
        if (original.isEmpty() || dye == null) {
            return ItemStack.EMPTY;
        }
        ItemStack result = new ItemStack(ModItems.SPIRIT_HARNESSES.get(dye.getDyeColor()).get());
        result.applyComponents(original.getComponents());
        return result;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModSpiritRecipes.HARNESS_DYE.get();
    }
}
