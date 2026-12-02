package github.gold_block.util;

import net.minecraft.core.Holder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;

/**
 * 派生伤害来源。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code util/DerivedDamageSource}：沿用原始伤害类型，
 * 但替换直接来源与间接来源实体，用于区分「本模组追加的伤害」与玩家原本的攻击，
 * 避免追加伤害再次触发同一套加成判定。</p>
 */
public class DerivedDamageSource extends DamageSource {
    public DerivedDamageSource(Holder<DamageType> type, @Nullable Entity directEntity,
                               @Nullable Entity causingEntity) {
        super(type, directEntity, causingEntity);
    }

    public DerivedDamageSource(DamageSource origin) {
        this(origin.typeHolder(), origin.getDirectEntity(), origin.getEntity());
    }
}
