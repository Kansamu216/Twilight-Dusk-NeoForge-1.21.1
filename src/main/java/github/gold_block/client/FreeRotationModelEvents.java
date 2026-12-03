package github.gold_block.client;

import github.gold_block.TwilightDusk;
import github.gold_block.client.model.FreeRotationModel;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;

/**
 * 注册自定义几何加载器 {@code twilight_dusk:free_rotation}。
 *
 * <p>原版元素的 JSON 反序列化只接受 0 / ±22.5 / ±45 三种角度，而模型文件里的
 * 5°、10°、85° 这类角度无法用原版 elements 表达。该加载器绕过反序列化阶段的限制，
 * 让模型可以按 Blockbench 里的真实角度渲染。</p>
 *
 * <p>NeoForge 1.21.1 起 {@code EventBusSubscriber.Bus} 已标记 deprecated（forRemoval），
 * 改为按 {@code @SubscribeEvent} 方法参数的类型自动分流：本类所有事件都实现
 * {@code IModBusEvent}，FML 会自动注册到 mod 事件总线。</p>
 */
@EventBusSubscriber(modid = TwilightDusk.MODID, value = Dist.CLIENT)
public final class FreeRotationModelEvents {

    /** 模型 json 里写 "loader": "twilight_dusk:free_rotation" 即使用该加载器 */
    private static final ResourceLocation FREE_ROTATION = TwilightDusk.id("free_rotation");

    private FreeRotationModelEvents() {
    }

    @SubscribeEvent
    public static void onRegisterGeometryLoaders(ModelEvent.RegisterGeometryLoaders event) {
        event.register(FREE_ROTATION, FreeRotationModel.Loader.INSTANCE);
    }
}
