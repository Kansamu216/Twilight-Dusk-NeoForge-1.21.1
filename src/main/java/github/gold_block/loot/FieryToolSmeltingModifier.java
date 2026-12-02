package github.gold_block.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import org.jetbrains.annotations.NotNull;

/** 炽铁工具挖掘时把掉落物按熔炼配方结果替换。 */
public class FieryToolSmeltingModifier extends LootModifier {
    public static final MapCodec<FieryToolSmeltingModifier> CODEC =
            RecordCodecBuilder.mapCodec(inst -> LootModifier.codecStart(inst)
                    .apply(inst, FieryToolSmeltingModifier::new));

    public FieryToolSmeltingModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    protected @NotNull ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        ObjectArrayList<ItemStack> newLoot = new ObjectArrayList<>();
        generatedLoot.forEach(stack -> newLoot.add(
                context.getLevel().getRecipeManager()
                        .getRecipeFor(RecipeType.SMELTING, new SingleRecipeInput(stack), context.getLevel())
                        .map(recipe -> recipe.value().getResultItem(context.getLevel().registryAccess()))
                        .filter(itemStack -> !itemStack.isEmpty())
                        .map(itemStack -> itemStack.copyWithCount(stack.getCount() * itemStack.getCount()))
                        .orElse(stack)));
        return newLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
