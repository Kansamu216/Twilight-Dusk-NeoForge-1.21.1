package github.gold_block.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import github.gold_block.registry.ModItems;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import org.jetbrains.annotations.NotNull;

/** 塔钥匙按 50% 概率替换为自带效率 IV、时运 II、耐久 III 的高塔摧毁者。 */
public class TowerDestroyerReplaceModifier extends LootModifier {
    public static final MapCodec<TowerDestroyerReplaceModifier> CODEC =
            RecordCodecBuilder.mapCodec(inst -> LootModifier.codecStart(inst)
                    .apply(inst, TowerDestroyerReplaceModifier::new));

    /** 塔钥匙被替换为高塔摧毁者的概率。 */
    private static final float REPLACE_CHANCE = 0.5F;

    public TowerDestroyerReplaceModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    protected @NotNull ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        // 运行时查表而不是引用常量，避免绑定到可能缺少该物品的暮色森林发布版本。
        Item towerKey = BuiltInRegistries.ITEM.get(
                ResourceLocation.fromNamespaceAndPath("twilightforest", "tower_key"));
        for (int i = 0; i < generatedLoot.size(); i++) {
            ItemStack stack = generatedLoot.get(i);
            if (stack.is(towerKey) && context.getRandom().nextFloat() < REPLACE_CHANCE) {
                generatedLoot.set(i, createTowerDestroyer(context));
            }
        }
        return generatedLoot;
    }

    private static ItemStack createTowerDestroyer(LootContext context) {
        ItemStack stack = new ItemStack(ModItems.TOWER_DESTROYER.get());
        stack.enchant(context.getLevel().registryAccess().holderOrThrow(Enchantments.EFFICIENCY), 4);
        stack.enchant(context.getLevel().registryAccess().holderOrThrow(Enchantments.FORTUNE), 2);
        stack.enchant(context.getLevel().registryAccess().holderOrThrow(Enchantments.UNBREAKING), 3);
        return stack;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
