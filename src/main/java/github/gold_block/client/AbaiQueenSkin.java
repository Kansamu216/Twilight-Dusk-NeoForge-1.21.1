package github.gold_block.client;

import github.gold_block.TwilightDusk;
import github.gold_block.util.AbaiQueenNames;
import net.minecraft.resources.ResourceLocation;
import twilightforest.client.JappaPackReloadListener;
import twilightforest.entity.boss.SnowQueen;

public final class AbaiQueenSkin {

    public static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(TwilightDusk.MODID, "textures/entity/abai_queen.png");

    private AbaiQueenSkin() {
    }

    public static boolean isAbaiQueen(SnowQueen queen) {
        return AbaiQueenNames.isNamed(queen);
    }

    // 1.21.1：JappaPackReloadListener 只暴露 isJappaPackLoaded()（原 Forge 版为 uncachedJappaPackCheck()）。
    public static boolean jappa() {
        return JappaPackReloadListener.INSTANCE.isJappaPackLoaded();
    }
}
