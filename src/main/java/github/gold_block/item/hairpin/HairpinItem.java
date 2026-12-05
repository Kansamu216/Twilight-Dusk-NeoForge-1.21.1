package github.gold_block.item.hairpin;

import github.gold_block.TwilightDusk;
import github.gold_block.util.Tooltips;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import top.theillusivec4.curios.api.CurioAttributeModifiers;

/**
 * 发夹基类。
 *
 * <p>对齐 Twilight Dusk 原项目 {@code item/hairpin/HairpinItem}。原实现在 1.20.1 通过
 * {@code ICurioItem#getAttributeModifiers} 提供属性；Curios 9.5.1 只读取物品上的
 * {@code CURIO_ATTRIBUTE_MODIFIERS} 数据组件，因此属性由子类的静态常量声明、
 * 并在 {@code ModItems} 注册时写入组件。</p>
 */
public class HairpinItem extends Item {
    public HairpinItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        Tooltips.append(this, tooltip);
    }

    protected static void add(CurioAttributeModifiers.Builder builder, Holder<Attribute> attribute,
                              String name, double amount) {
        builder.add(attribute, new AttributeModifier(
                ResourceLocation.fromNamespaceAndPath(TwilightDusk.MODID, "hairpin/" + name),
                amount, AttributeModifier.Operation.ADD_VALUE), "hairpin");
    }
}
