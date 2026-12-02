package github.gold_block.twilightlootr.block.entity;

import github.gold_block.twilightlootr.impl.TFLootFiller;
import github.gold_block.twilightlootr.init.TLBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import noobanidus.mods.lootr.common.api.data.LootFiller;
import noobanidus.mods.lootr.common.block.entity.LootrChestBlockEntity;

/**
 * Boss 专用 Lootr 箱子方块实体（1.21.1）。
 *
 * <p>继承 Lootr 自带的 {@link LootrChestBlockEntity}，在标准 Lootr 个人化战利品的基础上，
 * 额外持有一份「Boss 掉落快照」（{@code BossItems}），用于把 Boss 死亡时已经缓冲的物品
 * 原样注入每个玩家各自的战利品表中。</p>
 *
 * <p>1.21.1 适配要点：原 1.20.1 覆写的
 * {@code unpackLootTable(Player, Container, ResourceLocation, long)} 已不存在，
 * 改为覆写 {@link #getDefaultFiller()} 返回自定义 {@link TFLootFiller}；
 * NBT 读写改用带 {@link HolderLookup.Provider} 的 1.21.1 签名。</p>
 */
public class TFLootrBossChestBlockEntity extends LootrChestBlockEntity {

    private final NonNullList<ItemStack> bossItems =
            NonNullList.withSize(CONTAINERSIZE, ItemStack.EMPTY);

    /** 与原项目一致：Boss 战利品槽位上限为 27（IBossLootBuffer.CONTAINER_SIZE）。 */
    private static final int CONTAINERSIZE = 27;

    public TFLootrBossChestBlockEntity(BlockPos pos, BlockState state) {
        super(TLBlockEntities.BOSS_CHEST.get(), pos, state);
    }

    @Override
    public void loadAdditional(CompoundTag compound, HolderLookup.Provider registries) {
        super.loadAdditional(compound, registries);
        ContainerHelper.loadAllItems(compound.getCompound("BossItems"), this.bossItems, registries);
    }

    @Override
    protected void saveAdditional(CompoundTag compound, HolderLookup.Provider registries) {
        super.saveAdditional(compound, registries);
        CompoundTag items = new CompoundTag();
        ContainerHelper.saveAllItems(items, this.bossItems, registries);
        compound.put("BossItems", items);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return super.getUpdateTag(registries);
    }

    @Override
    public LootFiller getDefaultFiller() {
        return new TFLootFiller(this.bossItems);
    }

    public void setBossItems(NonNullList<ItemStack> items) {
        for (int i = 0; i < this.bossItems.size(); i++) {
            this.bossItems.set(i, ItemStack.EMPTY);
        }
        for (int i = 0; i < items.size() && i < this.bossItems.size(); i++) {
            ItemStack stack = items.get(i);
            if (!stack.isEmpty()) {
                this.bossItems.set(i, stack.copy());
            }
        }
        this.setChanged();
    }

    public NonNullList<ItemStack> getBossItems() {
        return this.bossItems;
    }
}
