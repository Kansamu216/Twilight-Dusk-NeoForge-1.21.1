package github.gold_block.event;

import github.gold_block.TwilightDusk;
import github.gold_block.item.FieryScytheItem;
import github.gold_block.item.FieryTool;
import github.gold_block.util.EventGuard;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.ItemAttributeModifierEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/**
 * 炽铁镰刀横扫与触及加成。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code event/ScytheSweepEvents}：
 * 记录本 tick 玩家近战攻击的主目标，其余被同一攻击波及的目标按 90% 攻击力结算并点燃。</p>
 *
 * <p>原项目通过 {@code PlayerScytheSweepMixin} 包裹 {@code Player.attack} 来划分一次攻击的
 * 起止。本次迁移不引入/改动 Mixin，改用 NeoForge 的 {@link AttackEntityEvent}（同样在
 * {@code Player.attack} 起点触发、携带主目标）作为攻击上下文入口；上下文以单槽位保存，
 * 新攻击开始时覆盖旧值，避免重新设计横扫机制。</p>
 */
@EventBusSubscriber(modid = TwilightDusk.MODID)
public final class ScytheSweepEvents {

    /** 原项目实体触及加成 UUID，迁移为稳定 ResourceLocation id。 */
    private static final ResourceLocation ENTITY_REACH_ID =
            ResourceLocation.fromNamespaceAndPath(TwilightDusk.MODID, "fiery_scythe_entity_reach");
    private static final double ENTITY_REACH_AMOUNT = 1.0D;

    /** 单次近战攻击上下文；不引入 Mixin，用单槽位保存最近一次攻击。 */
    private static final ThreadLocal<Attack> CURRENT_ATTACK = new ThreadLocal<>();

    private ScytheSweepEvents() {
    }

    /** 记录一次近战攻击的主目标（由 {@link AttackEntityEvent} 驱动）。 */
    public static void beginAttack(Player player, Entity target) {
        CURRENT_ATTACK.set(new Attack(player, target));
    }

    public static void endAttack() {
        CURRENT_ATTACK.remove();
    }

    /** 攻击起点：进入 {@code Player.attack} 时记录主目标。 */
    @SubscribeEvent
    public static void onAttackEntity(AttackEntityEvent event) {
        EventGuard.run(() -> beginAttack(event.getEntity(), event.getTarget()));
    }

    /** 清理当前 tick 后的攻击上下文，避免后续非横扫伤害继承旧主目标。 */
    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        CURRENT_ATTACK.remove();
    }

    /** 为手持炽铁镰刀的玩家在主手附加实体触及加成（对齐原 getDefaultAttributeModifiers）。 */
    @SubscribeEvent
    public static void onItemAttributeModifier(ItemAttributeModifierEvent event) {
        EventGuard.run(() -> {
            if (!(event.getItemStack().getItem() instanceof FieryScytheItem)) {
                return;
            }
            event.addModifier(Attributes.ENTITY_INTERACTION_RANGE,
                    new AttributeModifier(ENTITY_REACH_ID, ENTITY_REACH_AMOUNT,
                            AttributeModifier.Operation.ADD_VALUE),
                    EquipmentSlotGroup.MAINHAND);
        });
    }

    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        EventGuard.run(() -> {
            Attack attack = CURRENT_ATTACK.get();
            if (attack == null) {
                return;
            }
            LivingEntity victim = event.getEntity();

            if (victim == attack.target) {
                return;
            }
            DamageSource source = event.getSource();
            if (source.getEntity() != attack.player) {
                return;
            }
            Player player = attack.player;
            ItemStack weapon = player.getMainHandItem();
            if (!(weapon.getItem() instanceof FieryScytheItem)) {
                return;
            }

            float baseDamage = (float) player.getAttributeValue(Attributes.ATTACK_DAMAGE);
            if (victim.level() instanceof ServerLevel serverLevel) {
                baseDamage = EnchantmentHelper.modifyDamage(serverLevel, weapon, victim, source, baseDamage);
            }
            float fraction = FieryScytheItem.SWEEP_DAMAGE_FRACTION
                    + FieryScytheItem.SWEEPING_EDGE_FRACTION
                    * EnchantmentHelper.getEnchantmentLevel(
                            player.level().registryAccess().holderOrThrow(Enchantments.SWEEPING_EDGE), player);
            event.getContainer().setNewDamage(baseDamage * fraction);
            FieryTool.burn(victim);
        });
    }

    private record Attack(Player player, Entity target) {
    }
}
