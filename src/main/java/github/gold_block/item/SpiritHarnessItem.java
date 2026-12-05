package github.gold_block.item;

import github.gold_block.entity.TowerSpirit;
import github.gold_block.registry.ModSounds;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.phys.AABB;

/**
 * 灵挽具。
 *
 * <p>只保存颜色；装备与装卸由 {@link TowerSpirit} 自身处理。
 * 发射器可把挽具直接装到前方未装备的成年个体身上。</p>
 */
public class SpiritHarnessItem extends Item {
    private final DyeColor color;
    private final String texture;

    public SpiritHarnessItem(DyeColor color, Properties properties) {
        this(color, color.getName(), properties);
        registerDispenserBehavior();
    }

    /**
     * 上游 2026-12 重做后的挽具：只保留材质名（alpha_yeti_fur / naga_scale），
     * 不再用 16 色染料。渲染层按材质名取 {@code <texture>_harness.png}。
     */
    public SpiritHarnessItem(String texture, Properties properties) {
        this(null, texture, properties);
        registerDispenserBehavior();
    }

    private SpiritHarnessItem(DyeColor color, String texture, Properties properties) {
        super(properties);
        this.color = color;
        this.texture = texture;
    }

    private void registerDispenserBehavior() {
        DispenserBlock.registerBehavior(this, new DefaultDispenseItemBehavior() {
            @Override
            protected ItemStack execute(BlockSource source, ItemStack stack) {
                var pos = source.pos().relative(source.state().getValue(DispenserBlock.FACING));
                for (var spirit : source.level().getEntitiesOfClass(TowerSpirit.class,
                        new AABB(pos), entity -> entity.isAlive() && !entity.isBaby() && !entity.hasHarness())) {
                    spirit.setItemSlot(EquipmentSlot.CHEST, stack.copyWithCount(1));
                    spirit.setDropChance(EquipmentSlot.CHEST, 2.0F);
                    spirit.playSound(ModSounds.SPIRIT_HARNESS_EQUIP.get(), 1, 1);
                    stack.shrink(1);
                    return stack;
                }
                return super.execute(source, stack);
            }
        });
    }

    /** 材质名，渲染层用 {@code <texture>_harness.png}。 */
    public String texture() {
        return texture;
    }

    /** 16 色挽具的颜色；上游新增的材质挽具返回 null。 */
    public DyeColor color() {
        return color;
    }
}
