package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;

/**
 * 模组自定义标签。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code registry/ModTags} 中的 {@code MAGIC} 标签：
 * 用于识别「魔法伤害类型」，供魅惑剑减伤判定使用。</p>
 */
public final class ModTags {

    public static final TagKey<DamageType> MAGIC = TagKey.create(Registries.DAMAGE_TYPE,
            ResourceLocation.fromNamespaceAndPath(TwilightDusk.MODID, "magic"));

    private ModTags() {
    }
}
