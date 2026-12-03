package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.item.Item;

/**
 * 模组自定义标签。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code registry/ModTags} 中的 {@code MAGIC} 标签：
 * 用于识别「魔法伤害类型」，供魅惑剑减伤判定使用。</p>
 */
public final class ModTags {

    public static final TagKey<Item> KEPT_ON_DEATH = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(TwilightDusk.MODID, "kept_on_death"));

    public static final TagKey<DamageType> MAGIC = TagKey.create(Registries.DAMAGE_TYPE,
            ResourceLocation.fromNamespaceAndPath(TwilightDusk.MODID, "magic"));

    public static final TagKey<DamageType> FREEZING = TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(TwilightDusk.MODID, "freezing"));
    public static final TagKey<Biome> COLD_BIOMES = TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("minecraft", "is_cold"));
    public static final TagKey<Biome> HOT_BIOMES = TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("minecraft", "is_hot"));

    private ModTags() {
    }
}
