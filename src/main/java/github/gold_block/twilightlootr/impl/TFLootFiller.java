package github.gold_block.twilightlootr.impl;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.Util;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import noobanidus.mods.lootr.common.api.LootrAPI;
import noobanidus.mods.lootr.common.api.data.ILootrInfoProvider;
import noobanidus.mods.lootr.common.api.data.LootFiller;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Boss 战利品填充器（1.21.1）。
 *
 * <p>忠实迁移原项目 {@code TFLootFiller} 的算法：先按 Lootr 提供的战利品表与种子生成一份
 * 随机战利品，再并入 Boss 死亡时已经缓冲的固定掉落（{@code bossUniqueItems}），
 * 用 {@link LootrAPI#getLootSeed(long)} 派生的随机源洗牌后依次填入可用槽位。</p>
 *
 * <p>1.21.1 适配：{@link LootFiller#unpackLootTable} 签名已变为
 * {@code (ILootrInfoProvider, Player, Container)}，战利品表、坐标、种子均从
 * {@link ILootrInfoProvider} 读取。</p>
 */
public class TFLootFiller implements LootFiller {

    private final NonNullList<ItemStack> bossUniqueItems;

    public TFLootFiller(NonNullList<ItemStack> bossUniqueItems) {
        this.bossUniqueItems = bossUniqueItems;
    }

    @Override
    public void unpackLootTable(@NotNull ILootrInfoProvider provider, Player player, @NotNull Container inventory) {
        if (!(provider.getInfoLevel() instanceof ServerLevel level)) {
            return;
        }
        MinecraftServer server = level.getServer();
        ResourceKey<LootTable> actual = provider.getInfoLootTable();
        LootTable lootTable = actual == null
                ? LootTable.EMPTY
                : server.reloadableRegistries().getLootTable(actual);

        ObjectArrayList<ItemStack> items = new ObjectArrayList<>();
        if (lootTable != LootTable.EMPTY) {
            Vec3 center = Vec3.atCenterOf(provider.getInfoPos());
            LootParams.Builder builder = new LootParams.Builder(level)
                    .withParameter(LootContextParams.ORIGIN, center);
            if (player != null) {
                builder.withLuck(player.getLuck()).withParameter(LootContextParams.THIS_ENTITY, player);
            }
            items.addAll(lootTable.getRandomItems(builder.create(LootContextParamSets.CHEST)));
        }
        if (this.bossUniqueItems != null) {
            for (ItemStack stack : this.bossUniqueItems) {
                if (!stack.isEmpty()) {
                    items.add(stack.copy());
                }
            }
        }

        RandomSource random = RandomSource.create(LootrAPI.getLootSeed(provider.getInfoLootSeed()));
        List<Integer> slots = availableSlots(inventory.getContainerSize(), random);
        shuffle(items, random);

        for (ItemStack stack : items) {
            if (slots.isEmpty()) {
                return;
            }
            inventory.setItem(slots.remove(slots.size() - 1), stack.isEmpty() ? ItemStack.EMPTY : stack);
        }
    }

    private static List<Integer> availableSlots(int size, RandomSource random) {
        ObjectArrayList<Integer> list = new ObjectArrayList<>();
        for (int i = 0; i < size; i++) {
            list.add(i);
        }
        Util.shuffle(list, random);
        return list;
    }

    private static void shuffle(ObjectArrayList<ItemStack> items, RandomSource random) {
        for (int i = items.size(); i > 1; i--) {
            int j = random.nextInt(i);
            ItemStack a = items.get(i - 1);
            items.set(i - 1, items.get(j));
            items.set(j, a);
        }
    }
}
