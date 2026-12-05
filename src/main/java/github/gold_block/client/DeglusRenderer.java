package github.gold_block.client;

import com.mojang.blaze3d.vertex.PoseStack;
import github.gold_block.TwilightDusk;
import github.gold_block.entity.Deglus;
import java.util.Locale;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

/**
 * 荒芜法师渲染器。
 *
 * <p>对齐 Twilight Dusk 原项目 {@code client/DeglusRenderer}：主贴图 + 发光眼层 +
 * 手持物品层；自定义名为 {@code marble} 时改用大理石贴图。</p>
 */
public class DeglusRenderer extends MobRenderer<Deglus, DeglusModel> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            TwilightDusk.id("deglus"), "main");

    private static final ResourceLocation TEXTURE =
            TwilightDusk.id("textures/entity/deglus/deglus.png");
    private static final ResourceLocation MARBLE_TEXTURE =
            TwilightDusk.id("textures/entity/deglus/marble.png");
    private static final ResourceLocation GLOW_TEXTURE =
            TwilightDusk.id("textures/entity/deglus/deglus_glow.png");

    public DeglusRenderer(EntityRendererProvider.Context context) {
        super(context, new DeglusModel(context.bakeLayer(LAYER)), 0.6F);
        this.addLayer(new EyesLayer<>(this) {
            @Override
            public RenderType renderType() {
                return RenderType.eyes(GLOW_TEXTURE);
            }
        });
        this.addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
    }

    @Override
    protected void scale(Deglus entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(1.45F, 1.45F, 1.45F);
    }

    @Override
    public ResourceLocation getTextureLocation(Deglus entity) {
        Component name = entity.getCustomName();
        if (name != null && "marble".equals(name.getString().trim().toLowerCase(Locale.ROOT))) {
            return MARBLE_TEXTURE;
        }
        return TEXTURE;
    }
}
