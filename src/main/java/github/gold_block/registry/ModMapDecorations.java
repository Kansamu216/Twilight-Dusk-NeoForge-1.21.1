package github.gold_block.registry;

import github.gold_block.TwilightDusk;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.saveddata.maps.MapDecorationType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * 地图装饰类型注册。
 *
 * <p>1.21.1 的地图装饰改为数据驱动：{@link MapDecorationType} 只携带
 * 图标 {@code assetId}、物品展示框可见性、地图上的染色与探索计数标记，
 * 图标本身取自 {@code assets/<namespace>/textures/map/decorations/<path>.png}。
 * 因此本模组不再需要像 1.20.1 那样用 Mixin 拦截 {@code TFMapDecoration#render}
 * 手绘图标。</p>
 */
public final class ModMapDecorations {

    public static final DeferredRegister<MapDecorationType> DECORATION_TYPES =
            DeferredRegister.create(Registries.MAP_DECORATION_TYPE, TwilightDusk.MODID);

    /** 荒野法师庭院：深绿色调，仅在地图上显示，不参与探索计数。 */
    public static final DeferredHolder<MapDecorationType, MapDecorationType> WILDMANCER_COURTYARD =
            DECORATION_TYPES.register("wildmancer_courtyard", () -> new MapDecorationType(
                    ResourceLocation.fromNamespaceAndPath(TwilightDusk.MODID, "wildmancer_courtyard"),
                    true, 0x2F5A22, false, false));

    private ModMapDecorations() {
    }
}
