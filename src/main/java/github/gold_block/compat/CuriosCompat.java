package github.gold_block.compat;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import github.gold_block.TwilightDusk;
import github.gold_block.item.TimeWatchItem;
import github.gold_block.registry.ModItems;
import java.util.UUID;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import top.theillusivec4.curios.api.CuriosCapability;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurio;

/**
 * Curios 适配层。
 *
 * <p>把原项目 1.20.1 的 {@code ICurioItem} 实现迁移为 Curios 9.x 的能力注册方式：
 * 通过 {@link RegisterCapabilitiesEvent} 把 {@code CuriosCapability.ITEM} 挂到对应物品上，
 * 属性加成仍由 {@code getAttributeModifiers} 提供。</p>
 */
public final class CuriosCompat {
    private static final int EFFECT_DURATION = 100;
    private static final int EFFECT_REFRESH = 80;

    private CuriosCompat() {
    }

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerItem(CuriosCapability.ITEM, (stack, context) -> new MedalCurio(stack),
                ModItems.MEDAL.get(), ModItems.TWILIGHT_MEDAL.get(), ModItems.FRIGID_MEDAL.get(),
                ModItems.BLAZING_MEDAL.get(), ModItems.KNIGHT_MEDAL.get());
        event.registerItem(CuriosCapability.ITEM, (stack, context) -> new TimeWatchCurio(stack),
                ModItems.TIME_WATCH.get());
    }

    /** 勋章：按物品类型提供护甲/韧性/攻击/生命加成，暮初勋章额外提供生命恢复。 */
    private static final class MedalCurio implements ICurio {
        private final ItemStack stack;

        private MedalCurio(ItemStack stack) {
            this.stack = stack;
        }

        @Override
        public ItemStack getStack() {
            return this.stack;
        }

        /**
         * 属性加成。
         *
         * <p>Curios 9.x 已把推荐入口改为 {@code getDefaultCurioAttributeModifiers()}，
         * 但该方法依赖的 {@code CurioAttributeModifiers.Entry} 构造方式尚无法在离线环境确认，
         * 因此暂时沿用仍可用的 {@code getAttributeModifiers}，待确认新 API 后再切换。</p>
         */
        @Override
        @SuppressWarnings("deprecation")
        public Multimap<Holder<Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext,
                                                                                  UUID uuid) {
            Multimap<Holder<Attribute>, AttributeModifier> map = HashMultimap.create();
            add(map, uuid, Attributes.ARMOR, "armor", 1.0D);
            add(map, uuid, Attributes.ARMOR_TOUGHNESS, "toughness", 0.5D);
            Item item = this.stack.getItem();
            if (item == ModItems.BLAZING_MEDAL.get()) {
                add(map, uuid, Attributes.ARMOR, "blazing_armor", 0.5D);
                add(map, uuid, Attributes.ARMOR_TOUGHNESS, "blazing_toughness", 0.5D);
                add(map, uuid, Attributes.ATTACK_DAMAGE, "damage", 2.0D);
            } else if (item == ModItems.FRIGID_MEDAL.get()) {
                add(map, uuid, Attributes.ARMOR, "frigid_armor", 0.5D);
                add(map, uuid, Attributes.ARMOR_TOUGHNESS, "frigid_toughness", 0.5D);
            } else if (item == ModItems.KNIGHT_MEDAL.get()) {
                add(map, uuid, Attributes.ARMOR, "knight_armor", 2.0D);
                add(map, uuid, Attributes.ARMOR_TOUGHNESS, "knight_toughness", 1.5D);
                add(map, uuid, Attributes.ATTACK_DAMAGE, "damage", 2.0D);
            } else if (item == ModItems.TWILIGHT_MEDAL.get()) {
                add(map, uuid, Attributes.MAX_HEALTH, "health", 2.0D);
            }
            return map;
        }

        @Override
        public void curioTick(SlotContext slotContext) {
            if (this.stack.getItem() != ModItems.TWILIGHT_MEDAL.get()) {
                return;
            }
            LivingEntity wearer = slotContext.entity();
            if (wearer.level().isClientSide() || !wearer.level().dimension().location()
                    .equals(ResourceLocation.fromNamespaceAndPath("twilightforest", "twilight_forest"))) {
                return;
            }
            MobEffectInstance current = wearer.getEffect(MobEffects.REGENERATION);
            if (current == null || current.getDuration() < EFFECT_REFRESH) {
                wearer.addEffect(new MobEffectInstance(MobEffects.REGENERATION, EFFECT_DURATION, 0, false, true, true));
            }
        }
    }

    /** 时光怀表：佩戴时按周期对周围方块追加随机刻。 */
    private static final class TimeWatchCurio implements ICurio {
        private final ItemStack stack;

        private TimeWatchCurio(ItemStack stack) {
            this.stack = stack;
        }

        @Override
        public ItemStack getStack() {
            return this.stack;
        }

        @Override
        public void curioTick(SlotContext slotContext) {
            LivingEntity wearer = slotContext.entity();
            if (wearer.level() instanceof ServerLevel serverLevel) {
                TimeWatchItem.tickAround(serverLevel, wearer.blockPosition(), serverLevel.getRandom());
            }
        }
    }

    private static void add(Multimap<Holder<Attribute>, AttributeModifier> map, UUID uuid,
                            Holder<Attribute> attribute, String name, double amount) {
        String path = "medal/" + name + "/" + uuid;
        map.put(attribute, new AttributeModifier(
                ResourceLocation.fromNamespaceAndPath(TwilightDusk.MODID, path), amount,
                AttributeModifier.Operation.ADD_VALUE));
    }
}
