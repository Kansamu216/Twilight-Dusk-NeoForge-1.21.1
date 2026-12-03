package github.gold_block.item.medal;

import github.gold_block.TwilightDusk;
import github.gold_block.registry.ModItems;
import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import top.theillusivec4.curios.api.CurioAttributeModifiers;

/**
 * 勋章的数据组件属性表。
 *
 * <p>Curios 9.5.1 不再调用 {@code ICurio#getAttributeModifiers}，而是读取物品上的
 * {@code CuriosRegistry.CURIO_ATTRIBUTE_MODIFIERS} 数据组件。因此属性必须写进组件，
 * 否则勋章只显示 tooltip、不提供任何属性加成。</p>
 */
public final class MedalAttributes {
    private MedalAttributes() {
    }

    /** 为 5 枚勋章构建各自的属性组件。 */
    public static CurioAttributeModifiers forKind(ModItems.MedalKind kind) {
        CurioAttributeModifiers.Builder builder = CurioAttributeModifiers.builder();
        add(builder, Attributes.ARMOR, "armor", 1.0D);
        add(builder, Attributes.ARMOR_TOUGHNESS, "toughness", 0.5D);
        if (kind == ModItems.MedalKind.BLAZING) {
            add(builder, Attributes.ARMOR, "blazing_armor", 0.5D);
            add(builder, Attributes.ARMOR_TOUGHNESS, "blazing_toughness", 0.5D);
            add(builder, Attributes.ATTACK_DAMAGE, "damage", 2.0D);
        } else if (kind == ModItems.MedalKind.FRIGID) {
            add(builder, Attributes.ARMOR, "frigid_armor", 0.5D);
            add(builder, Attributes.ARMOR_TOUGHNESS, "frigid_toughness", 0.5D);
        } else if (kind == ModItems.MedalKind.KNIGHT) {
            add(builder, Attributes.ARMOR, "knight_armor", 2.0D);
            add(builder, Attributes.ARMOR_TOUGHNESS, "knight_toughness", 1.5D);
            add(builder, Attributes.ATTACK_DAMAGE, "damage", 2.0D);
        } else if (kind == ModItems.MedalKind.TWILIGHT) {
            add(builder, Attributes.MAX_HEALTH, "health", 2.0D);
        }
        return builder.build();
    }

    private static void add(CurioAttributeModifiers.Builder builder, net.minecraft.core.Holder<Attribute> attribute,
                            String name, double amount) {
        String path = "medal/" + name;
        builder.add(attribute, new AttributeModifier(
                ResourceLocation.fromNamespaceAndPath(TwilightDusk.MODID, path), amount,
                AttributeModifier.Operation.ADD_VALUE), "medal");
    }
}
