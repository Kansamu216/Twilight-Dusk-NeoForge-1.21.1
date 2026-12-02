package github.gold_block.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import github.gold_block.registry.ModItems;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import org.jetbrains.annotations.NotNull;

/** 巫妖额外掉落一把带亡灵杀手 II 与耐久 II 的役法之刃，剩余耐久 40–140。 */
public class LichSwordModifier extends LootModifier {
    public static final MapCodec<LichSwordModifier> CODEC =
            RecordCodecBuilder.mapCodec(instance -> LootModifier.codecStart(instance)
                    .apply(instance, LichSwordModifier::new));

    private static final int MIN_REMAINING_DURABILITY = 40;
    private static final int MAX_REMAINING_DURABILITY = 140;
    /** 基础掉落概率，每级抢夺追加 0.05（原项目 data 条件实为 0.3 + 0.05×等级）。 */
    private static final float BASE_CHANCE = 0.3F;
    private static final float LOOTING_BONUS = 0.05F;

    public LichSwordModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    protected @NotNull ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        if (context.getRandom().nextFloat() >= BASE_CHANCE + looting(context) * LOOTING_BONUS) {
            return generatedLoot;
        }
        ItemStack sword = new ItemStack(ModItems.MAGIC_SWORD.get());
        sword.enchant(context.getLevel().registryAccess().holderOrThrow(Enchantments.SMITE), 2);
        sword.enchant(context.getLevel().registryAccess().holderOrThrow(Enchantments.UNBREAKING), 2);
        int remaining = Mth.nextInt(context.getRandom(), MIN_REMAINING_DURABILITY, MAX_REMAINING_DURABILITY);
        // Damage 是已经损耗的耐久，需求给的是剩余耐久。
        sword.setDamageValue(sword.getMaxDamage() - remaining);
        generatedLoot.add(sword);
        return generatedLoot;
    }

    private static int looting(LootContext context) {
        return context.getParamOrNull(LootContextParams.ATTACKING_ENTITY) instanceof LivingEntity killer
                ? net.minecraft.world.item.enchantment.EnchantmentHelper.getEnchantmentLevel(
                        context.getLevel().registryAccess()
                                .holderOrThrow(net.minecraft.world.item.enchantment.Enchantments.LOOTING), killer)
                : 0;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
