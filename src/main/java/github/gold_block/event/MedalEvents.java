package github.gold_block.event;

import github.gold_block.TwilightDusk;
import github.gold_block.registry.ModItems;
import github.gold_block.registry.ModTags;
import github.gold_block.util.DerivedDamageSource;
import github.gold_block.util.EventGuard;
import java.util.Optional;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import top.theillusivec4.curios.api.CuriosApi;

/** 勋章攻防战斗效果，逐项对齐原项目 MedalEvents。 */
@EventBusSubscriber(modid = TwilightDusk.MODID)
public final class MedalEvents {
    private static final ResourceKey<DamageType> FROST_CONVERSION = ResourceKey.create(Registries.DAMAGE_TYPE,
            ResourceLocation.fromNamespaceAndPath(TwilightDusk.MODID, "frost_conversion"));
    private static final float FROST_CONVERSION_RATIO = 0.2F;
    private static final float FROST_RESISTANCE = 0.7F;
    private static final float CLIMATE_RESISTANCE = 0.1F;
    private static final float BONUS_DAMAGE = 0.2F;
    private static final int SLOWNESS_DURATION = 100;
    private static final int WEAKNESS_DURATION = 60;

    private MedalEvents() {
    }

    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        EventGuard.run(() -> {
            LivingEntity victim = event.getEntity();
            if (victim.level().isClientSide()) return;
            DamageSource source = event.getSource();
            if (source.is(DamageTypeTags.IS_FIRE) && wearing(victim, ModItems.BLAZING_MEDAL.get())) {
                event.getContainer().setNewDamage(event.getContainer().getNewDamage() * 0.15F);
            }
            if (source instanceof DerivedDamageSource) return;
            float converted = 0.0F;
            if (source.getDirectEntity() instanceof LivingEntity attacker && attacker != victim) {
                if (wearing(attacker, ModItems.KNIGHT_MEDAL.get())) {
                    if (victim.getArmorValue() > 0) {
                        event.getContainer().setNewDamage(event.getContainer().getNewDamage() * (1.0F + BONUS_DAMAGE));
                    }
                    victim.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, SLOWNESS_DURATION, 0), attacker);
                    victim.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, WEAKNESS_DURATION, 0), attacker);
                }
                if (wearing(attacker, ModItems.BLAZING_MEDAL.get()) && victim.isOnFire()) {
                    event.getContainer().setNewDamage(event.getContainer().getNewDamage() * (1.0F + BONUS_DAMAGE));
                }
                if (wearing(attacker, ModItems.FRIGID_MEDAL.get())) {
                    converted = event.getContainer().getNewDamage() * FROST_CONVERSION_RATIO;
                    event.getContainer().setNewDamage(event.getContainer().getNewDamage() - converted);
                }
            }
            if (wearing(victim, ModItems.FRIGID_MEDAL.get())) {
                if (source.is(ModTags.FREEZING)) event.getContainer().setNewDamage(event.getContainer().getNewDamage() * (1.0F - FROST_RESISTANCE));
                if (inBiome(victim, ModTags.COLD_BIOMES)) event.getContainer().setNewDamage(event.getContainer().getNewDamage() * (1.0F - CLIMATE_RESISTANCE));
            }
            if (wearing(victim, ModItems.BLAZING_MEDAL.get()) && inBiome(victim, ModTags.HOT_BIOMES)) {
                event.getContainer().setNewDamage(event.getContainer().getNewDamage() * (1.0F - CLIMATE_RESISTANCE));
            }
            float magic = ToolEvents.pendingBonus;
            ToolEvents.pendingBonus = 0.0F;
            float extra = converted + magic;
            if (extra > 0.0F && source.getDirectEntity() instanceof LivingEntity attacker) {
                DamageSource strike;
                if (converted > 0.0F) {
                    Holder<DamageType> holder = victim.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(FROST_CONVERSION);
                    strike = new DerivedDamageSource(holder, attacker, attacker);
                } else {
                    strike = new DerivedDamageSource(attacker.damageSources().indirectMagic(attacker, attacker));
                }
                int inv = victim.invulnerableTime; victim.invulnerableTime = 0;
                victim.hurt(strike, extra);
                if (victim.invulnerableTime < inv) victim.invulnerableTime = inv;
            }
        });
    }

    private static boolean wearing(LivingEntity entity, net.minecraft.world.item.Item item) {
        return CuriosApi.getCuriosInventory(entity).map(handler -> handler.isEquipped(item)).orElse(false);
    }
    private static boolean inBiome(LivingEntity entity, net.minecraft.tags.TagKey<Biome> tag) {
        return entity.level().getBiome(entity.blockPosition()).is(tag);
    }
}
