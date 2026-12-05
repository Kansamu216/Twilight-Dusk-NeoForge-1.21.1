package github.gold_block;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue TWILIGHT_LOOTR_ENABLED = BUILDER
            .define("twilight_lootr_enabled", true);
    public static final ModConfigSpec.BooleanValue FIX_WEATHER_COMMAND = BUILDER
            .define("fix_weather_command", true);
    public static final ModConfigSpec.BooleanValue PHANTOM_KNIGHT_TOOLS = BUILDER
            .define("phantom_knight_tools", true);
    public static final ModConfigSpec.BooleanValue SCEPTER_RETEXURE = BUILDER
            .define("scepter_retexture", true);

    /**
     * 权杖在**物品栏 / GUI**（背包、快捷栏、JEI 列表等）里的图标是否使用 3D 模型。
     *
     * <p>默认 {@code false}：用本包手绘的 2D 平面贴图，图标填满格子、辨识度更好。
     * 改为 {@code true} 则用 3D 模型按投影显示（会比 2D 略小）。</p>
     */
    public static final ModConfigSpec.BooleanValue SCEPTER_3D_GUI = BUILDER
            .comment("权杖在物品栏（背包 / 快捷栏 / JEI 列表）里的图标是否使用 3D 模型。",
                    "false（默认）＝ 使用本包手绘的 2D 平面贴图，图标填满格子；",
                    "true        ＝ 使用 3D 模型，图标按模型投影显示（会比 2D 略小）。",
                    "本项与 scepter_3d_world 相互独立，可以「物品栏 2D ＋ 手持 3D」。")
            .define("scepter_3d_gui", false);

    /**
     * 权杖在**世界里**的场景（手持、掉落物、物品展示框）是否使用 3D 模型。
     *
     * <p>默认 {@code true}：这些场景看的是立体造型，3D 模型才对。
     * 改为 {@code false} 则全部退回 2D 平面贴图。</p>
     */
    public static final ModConfigSpec.BooleanValue SCEPTER_3D_WORLD = BUILDER
            .comment("权杖在手持、掉落物、物品展示框等非物品栏场景是否使用 3D 模型。",
                    "true（默认）＝ 使用 3D 模型；",
                    "false       ＝ 退回 2D 平面贴图。",
                    "本项与 scepter_3d_gui 相互独立。")
            .define("scepter_3d_world", true);

    public static final ModConfigSpec SPEC = BUILDER.build();

    /** 荒芜法师的最大生命值（默认 320）。 */
    public static final ModConfigSpec.DoubleValue DEGLUS_MAX_HEALTH = BUILDER
            .comment("荒芜法师的最大生命值。")
            .defineInRange("deglus_max_health", 320.0D, 1.0D, 10000.0D);

    /** 荒芜法师的近战伤害（默认 8）。 */
    public static final ModConfigSpec.DoubleValue DEGLUS_ATTACK_DAMAGE = BUILDER
            .comment("荒芜法师的近战伤害。")
            .defineInRange("deglus_attack_damage", 8.0D, 0.0D, 1000.0D);

    /** 荒野弹伤害（默认 6）。 */
    public static final ModConfigSpec.DoubleValue DEGLUS_SPELL_DAMAGE = BUILDER
            .comment("荒野弹的魔法伤害。")
            .defineInRange("deglus_spell_damage", 6.0D, 0.0D, 1000.0D);

    private Config() {
    }

    public static boolean fixWeatherCommand() {
        return read(FIX_WEATHER_COMMAND);
    }

    public static boolean scepterRetexture() {
        return read(SCEPTER_RETEXURE);
    }

    /** 权杖在物品栏图标里是否用 3D 模型（默认 false ⇒ 用 2D 平面贴图） */
    public static boolean scepter3dGui() {
        return read(SCEPTER_3D_GUI);
    }

    /** 权杖在手持 / 掉落物 / 展示框等世界场景是否用 3D 模型（默认 true） */
    public static boolean scepter3dWorld() {
        return read(SCEPTER_3D_WORLD);
    }

    public static double deglusMaxHealth() {
        return SPEC.isLoaded() ? DEGLUS_MAX_HEALTH.get() : DEGLUS_MAX_HEALTH.getDefault();
    }

    public static double deglusAttackDamage() {
        return SPEC.isLoaded() ? DEGLUS_ATTACK_DAMAGE.get() : DEGLUS_ATTACK_DAMAGE.getDefault();
    }

    public static float deglusSpellDamage() {
        return SPEC.isLoaded() ? DEGLUS_SPELL_DAMAGE.get().floatValue() : DEGLUS_SPELL_DAMAGE.getDefault().floatValue();
    }

    /** 配置尚未加载时退回默认值，避免模型烘焙早期读到 null */    private static boolean read(final ModConfigSpec.BooleanValue option) {
        Boolean value = SPEC.isLoaded() ? option.get() : null;
        return value != null ? value : option.getDefault();
    }
}
