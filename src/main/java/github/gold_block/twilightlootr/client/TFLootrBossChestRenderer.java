package github.gold_block.twilightlootr.client;

import github.gold_block.twilightlootr.block.entity.TFLootrBossChestBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.resources.model.Material;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.properties.ChestType;
import noobanidus.mods.lootr.neoforge.client.block.LootrChestBlockRenderer;

/**
 * Boss 箱子专用渲染器（1.21.1）。
 *
 * <p>本类继承 Lootr 的 {@link LootrChestBlockRenderer}，从而完整保留 Lootr 箱子在
 * 1.21.1 中的全部行为（单箱/双箱合并、开合朝向、箱子盖开合动画），仅覆写
 * {@link #getMaterial(net.minecraft.world.level.block.entity.BlockEntity, ChestType)}
 * 以返回本模组自己的三张贴图：{@code boss_chest} / {@code boss_chest_opened} /
 * {@code boss_chest_invalid}，解决上一轮直接使用 {@code LootrChestBlockRenderer}
 * 导致外观降级（显示 Lootr 贴图）的问题。</p>
 *
 * <p>依据（javap 核实）：</p>
 * <ul>
 *   <li>{@code net.minecraft.client.renderer.blockentity.ChestRenderer#getMaterial(T, ChestType)}
 *       在 1.21.1 中仍为 {@code protected}，其 {@code render(...)} 通过
 *       {@code invokevirtual getMaterial(BlockEntity, ChestType)} 虚调用，可被子类覆写。</li>
 *   <li>{@code LootrChestBlockRenderer} 同样继承自 {@code ChestRenderer}，
 *       自身 {@code getMaterial} 也是 {@code protected}，可直接覆写。</li>
 * </ul>
 */
public class TFLootrBossChestRenderer extends LootrChestBlockRenderer<TFLootrBossChestBlockEntity> {

    public static final Material MATERIAL = new Material(Sheets.CHEST_SHEET,
            ResourceLocation.fromNamespaceAndPath("twilight_dusk", "entity/boss_chest"));
    public static final Material MATERIAL_OPENED = new Material(Sheets.CHEST_SHEET,
            ResourceLocation.fromNamespaceAndPath("twilight_dusk", "entity/boss_chest_opened"));
    public static final Material MATERIAL_INVALID = new Material(Sheets.CHEST_SHEET,
            ResourceLocation.fromNamespaceAndPath("twilight_dusk", "entity/boss_chest_invalid"));

    public TFLootrBossChestRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    /**
     * 与原项目 1.20.1 {@code TFLootrBossChestRenderer#getMaterial} 行为保持一致：
     * 本地玩家已开启该箱子（或客户端已标记开启）时返回开启贴图，否则返回关闭贴图。
     */
    @Override
    protected Material getMaterial(TFLootrBossChestBlockEntity chest, ChestType type) {
        if (chest.isClientOpened()) {
            return MATERIAL_OPENED;
        }
        Player player = Minecraft.getInstance().player;
        if (player != null && chest.hasClientOpened(player)) {
            return MATERIAL_OPENED;
        }
        return MATERIAL;
    }
}
