package github.gold_block.item;

/**
 * 长矛蓄力参数。
 *
 * <p>逐字对齐 Twilight Dusk 原项目 {@code KnightSpearItem.ChargeProfile}：
 * 时间以秒声明再换算为 tick，伤害倍率参与相对速度加成。</p>
 */
public record SpearProfile(int delayTicks, float damageMultiplier,
                           int dismountTicks, int knockbackTicks, int damageTicks,
                           float dismountMinSpeed) {

    public static SpearProfile of(float delay, float dismountTime, float dismountSpeed,
                                 float knockbackTime, float damageTime, float multiplier) {
        return new SpearProfile((int) (delay * 20.0F), multiplier,
                (int) (dismountTime * 20.0F), (int) (knockbackTime * 20.0F),
                (int) (damageTime * 20.0F), dismountSpeed);
    }

    /** 普通骑士长矛：延迟 0.4s、下马 2.5s 且最低速度 7、击退 5.5s、伤害 8.75s、倍率 0.95。 */
    public static SpearProfile knight() {
        return of(0.4F, 2.5F, 7.0F, 5.5F, 8.75F, 0.95F);
    }
}
