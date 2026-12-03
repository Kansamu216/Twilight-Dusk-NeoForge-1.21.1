package github.gold_block.mixin;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.ServerAdvancementManager;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import java.util.Map;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 把本模组的炎爆权杖加入暮色森林「巫妖权杖」收集进度。
 *
 * <p>行为对齐 Twilight Dusk 原项目 {@code mixin/ServerAdvancementManagerMixin}：
 * 在进度数据加载前，把 {@code twilight_dusk:burst_scepter} 补进
 * {@code twilightforest:lich_scepters} 的 {@code scepters} 条件物品列表。</p>
 */
@Mixin(ServerAdvancementManager.class)
public class ServerAdvancementManagerMixin {
    private static final ResourceLocation LICH_SCEPTERS =
            ResourceLocation.fromNamespaceAndPath("twilightforest", "lich_scepters");

    @Inject(method = "apply", at = @At("HEAD"), require = 0)
    private void twilight_dusk$addBurstScepter(Map<ResourceLocation, JsonElement> advancements,
                                               ResourceManager resourceManager, ProfilerFiller profiler,
                                               CallbackInfo ci) {
        JsonElement element = advancements.get(LICH_SCEPTERS);
        if (element == null || !element.isJsonObject()) {
            return;
        }
        JsonObject criteria = child(element.getAsJsonObject(), "criteria");
        JsonObject scepters = criteria == null ? null : child(criteria, "scepters");
        JsonObject conditions = scepters == null ? null : child(scepters, "conditions");
        JsonElement items = conditions == null ? null : conditions.get("items");
        if (items == null || !items.isJsonArray()) {
            return;
        }
        JsonArray names = new JsonArray();
        names.add("twilight_dusk:burst_scepter");
        JsonObject predicate = new JsonObject();
        predicate.add("items", names);
        items.getAsJsonArray().add(predicate);
    }

    private static JsonObject child(JsonObject parent, String key) {
        JsonElement element = parent.get(key);
        return element != null && element.isJsonObject() ? element.getAsJsonObject() : null;
    }
}
