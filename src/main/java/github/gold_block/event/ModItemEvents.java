package github.gold_block.event;

import github.gold_block.TwilightDusk;
import github.gold_block.entity.LoyalAbai;
import github.gold_block.registry.ModEntities;
import github.gold_block.util.AbaiQueenNames;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

/**
 * 物品交互事件。
 *
 * <p>原项目用 Mixin 改写 {@code ZombieWandItem#use} 来召唤阿白；
 * 这里改用 NeoForge 的物品右键事件实现同样行为，避免引入 Mixin。</p>
 */
@EventBusSubscriber(modid = TwilightDusk.MODID, bus = EventBusSubscriber.Bus.GAME)
public final class ModItemEvents {
    /** 施法距离，与原项目一致。 */
    private static final double REACH = 4.5D;

    private ModItemEvents() {
    }

    @SubscribeEvent
    public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        Player player = event.getEntity();
        ItemStack stack = event.getItemStack();
        if (!AbaiQueenNames.isAbaiScepter(stack) || player.level().isClientSide()) {
            return;
        }
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);

        if (stack.getDamageValue() >= stack.getMaxDamage()) {
            event.setCancellationResult(InteractionResult.FAIL);
            return;
        }
        if (!(player.pick(REACH, 0.0F, false) instanceof BlockHitResult result)
                || result.getType() == HitResult.Type.MISS) {
            return;
        }
        LoyalAbai abai = ModEntities.LOYAL_ABAI.get().create(player.level());
        if (abai == null) {
            return;
        }
        abai.moveTo(result.getLocation());
        if (!player.level().noCollision(abai, abai.getBoundingBox())) {
            return;
        }
        abai.spawnAnim();
        abai.setTame(true, true);
        abai.setOwnerUUID(player.getUUID());
        abai.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1200, 1));
        player.level().addFreshEntity(abai);
        player.level().gameEvent(player, GameEvent.ENTITY_PLACE, result.getBlockPos());
        stack.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
    }
}
