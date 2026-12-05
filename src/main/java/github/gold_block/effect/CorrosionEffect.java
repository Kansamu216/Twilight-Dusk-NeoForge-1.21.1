package github.gold_block.effect;

import github.gold_block.TwilightDusk;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/**
 * 腐蚀：降低护甲。
 *
 * <p>对齐 Twilight Dusk 原项目 {@code effect/CorrosionEffect}。1.21.1 的属性修饰改用
 * {@code ResourceLocation} 作为唯一标识，不再使用 1.20.1 的 UUID 字符串。</p>
 */
public class CorrosionEffect extends MobEffect {
    public CorrosionEffect() {
        super(MobEffectCategory.HARMFUL, 0x8A6A3A);
        addAttributeModifier(Attributes.ARMOR, id("corrosion/armor"), -2.0D,
                AttributeModifier.Operation.ADD_VALUE);
    }

    private static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath(TwilightDusk.MODID, name);
    }
}
