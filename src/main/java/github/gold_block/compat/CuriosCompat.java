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
        // 荒芜法师奖杯：仅 head 槽可佩戴。
        event.registerItem(CuriosCapability.ITEM, (stack, context) -> new TrophyCurio(stack),
                ModItems.DEGLUS_TROPHY.get());
    }

    /** 奖杯头饰：只允许放进 head 槽。 */
    private static final class TrophyCurio implements ICurio {
        private final ItemStack stack;

        private TrophyCurio(ItemStack stack) {
            this.stack = stack;
        }

        @Override
        public ItemStack getStack() {
            return this.stack;
        }

        @Override
        public boolean canEquip(SlotContext slotContext) {
            return "head".equals(slotContext.identifier());
        }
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
         * 属性加成不在此处提供。
         *
         * <p>Curios 9.5.1 已改为只读取物品上的
         * {@code CuriosRegistry.CURIO_ATTRIBUTE_MODIFIERS} 数据组件，
         * {@code ICurio#getAttributeModifiers} 的默认实现是空表、不会被调用。
         * 勋章属性因此写在 {@code MedalAttributes} 并在注册时挂到物品组件上。</p>
         */        @Override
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
