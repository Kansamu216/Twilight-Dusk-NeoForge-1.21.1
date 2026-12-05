package github.gold_block.item.hairpin;

import net.minecraft.world.entity.ai.attributes.Attributes;
import top.theillusivec4.curios.api.CurioAttributeModifiers;

/** 荆棘发夹：+1 护甲，受击时反弹 50% 伤害（见 {@code event/HairpinEvents}）。 */
public class ThornyHairpinItem extends HairpinItem {
    /** 注册用的属性组件。 */
    public static final CurioAttributeModifiers ATTRIBUTES = build();

    public ThornyHairpinItem(Properties properties) {
        super(properties);
    }

    private static CurioAttributeModifiers build() {
        CurioAttributeModifiers.Builder builder = CurioAttributeModifiers.builder();
        add(builder, Attributes.ARMOR, "thorny_armor", 1.0D);
        return builder.build();
    }
}
