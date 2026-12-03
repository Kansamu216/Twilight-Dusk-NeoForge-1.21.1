package github.gold_block.compat.jade;

import github.gold_block.entity.TowerSpirit;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.JadeIds;
import snownee.jade.api.WailaPlugin;

/**
 * 隐藏高塔乐魂信息框中不适用的自然成长时间。
 *
 * <p>Jade 15.x 移除了旧版 {@code Identifiers} 常量类，改为 {@link JadeIds}；
 * 移除组件也改为按 UID 删除。</p>
 */
@WailaPlugin
public class TowerSpiritJadePlugin implements IWailaPlugin {
    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.addTooltipCollectedCallback((tooltip, accessor) -> {
            if (accessor instanceof EntityAccessor entityAccessor
                    && entityAccessor.getEntity() instanceof TowerSpirit) {
                tooltip.getTooltip().remove(JadeIds.MC_MOB_GROWTH);
            }
        });
    }
}
