package github.gold_block.network;

import github.gold_block.TwilightDusk;
import github.gold_block.item.KnightSpearItem;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/**
 * 本模组网络层。
 *
 * <p>1.21.1 移除了 Forge 的 {@code SimpleChannel}，改用
 * {@link CustomPacketPayload} + {@link RegisterPayloadHandlersEvent} 注册。</p>
 *
 * <p>关于通道版本：这里使用 {@code versioned("1")} 且**不**调用 {@code optional()}。
 * 取舍理由——本模组在 {@code neoforge.mods.toml} 中声明为两端必需依赖，
 * 因此「只有一端装模组」不是合法场景；版本化且非可选时，
 * 两端协议不一致会在握手阶段直接拒绝连接并给出明确原因，
 * 而不是让长矛攻击静默失效。若将来需要「服务端可不装」的用法，
 * 再改为 {@code optional()} 并在发送侧加能力判断。</p>
 */
public final class TDNetwork {
    /** 协议版本号，长矛突刺载荷格式变化时必须同步提升。 */
    public static final String PROTOCOL_VERSION = "1";

    private TDNetwork() {
    }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar(TwilightDusk.MODID).versioned(PROTOCOL_VERSION)
                .playToServer(SpearJabPayload.TYPE, SpearJabPayload.STREAM_CODEC, SpearJabPayload::handle);
    }

    /**
     * 长矛突刺请求（客户端 → 服务端）。
     *
     * <p>对应原项目 {@code ModNetwork.SpearJabPacket}：原版攻击包只能携带一个目标实体 ID，
     * 无法表达「一次突刺沿视线扫多个目标」与「准星未指向实体也能出手」，
     * 因此需要独立载荷，由服务端 {@code performJab} 自行扫描结算。</p>
     */
    public record SpearJabPayload() implements CustomPacketPayload {
        public static final SpearJabPayload INSTANCE = new SpearJabPayload();
        public static final Type<SpearJabPayload> TYPE =
                new Type<>(TwilightDusk.id("spear_jab"));
        public static final StreamCodec<RegistryFriendlyByteBuf, SpearJabPayload> STREAM_CODEC =
                StreamCodec.unit(INSTANCE);

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }

        public static void handle(SpearJabPayload payload, IPayloadContext context) {
            context.enqueueWork(() -> {
                if (!(context.player() instanceof ServerPlayer player)) {
                    return;
                }
                ItemStack stack = player.getMainHandItem();
                if (stack.getItem() instanceof KnightSpearItem spear && KnightSpearItem.isAttackReady(player)) {
                    spear.performJab(player, stack);
                }
            });
        }
    }
}
