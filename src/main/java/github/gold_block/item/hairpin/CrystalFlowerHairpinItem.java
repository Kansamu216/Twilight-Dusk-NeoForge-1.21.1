package github.gold_block.item.hairpin;

import net.minecraft.world.entity.ai.attributes.Attributes;
import top.theillusivec4.curios.api.CurioAttributeModifiers;

/**
 * 水晶花发夹：+1 护甲、+2 幸运。
 *
 * <p>战斗侧效果在 {@code event/HairpinEvents}：受到的魔法伤害 -40%，
 * 造成的魔法伤害 +10%。</p>
 */
public class CrystalFlowerHairpinItem extends HairpinItem {
    /** 注册用的属性组件。 */
    public static final CurioAttributeModifiers ATTRIBUTES = build();

    public CrystalFlowerHairpinItem(Properties properties) {
        super(properties);
    }

    private static CurioAttributeModifiers build() {
        CurioAttributeModifiers.Builder builder = CurioAttributeModifiers.builder();
        add(builder, Attributes.ARMOR, "crystal_flower_armor", 1.0D);
        add(builder, Attributes.LUCK, "crystal_flower_luck", 2.0D);
        return builder.build();
    }
}
