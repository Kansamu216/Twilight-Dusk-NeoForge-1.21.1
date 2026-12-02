package github.gold_block.effect;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/**
 * 眩晕：大幅降低移动、飞行与攻击速度。
 *
 * <p>属性修饰会按效果等级自动相乘，属性到达下限后不会继续降为负数。
 * 1.21.1 移除了 Forge 的游泳速度属性，因此只保留原版可用的三项。</p>
 */
public class DizzinessEffect extends MobEffect {
    public DizzinessEffect() {
        super(MobEffectCategory.HARMFUL, 0xE6C449);
        addAttributeModifier(Attributes.MOVEMENT_SPEED, id("movement_speed"), -1.0D,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
        addAttributeModifier(Attributes.FLYING_SPEED, id("flying_speed"), -1.0D,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
        addAttributeModifier(Attributes.ATTACK_SPEED, id("attack_speed"), -0.8D,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
    }

    private static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath("twilight_dusk", "dizziness/" + name);
    }
}
