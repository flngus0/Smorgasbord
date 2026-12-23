package flingus.smorgasbord.client.compat.trinkets;

import dev.emi.trinkets.api.TrinketsApi;
import dev.emi.trinkets.api.client.TrinketRenderer;
import dev.emi.trinkets.api.client.TrinketRendererRegistry;
import flingus.smorgasbord.client.render.HatTrinketRenderer;
import flingus.smorgasbord.index.ModItems;
import flingus.smorgasbord.index.ModTags;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.event.lifecycle.v1.CommonLifecycleEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

@Environment(EnvType.CLIENT)
public final class HatTrinketsCompat {
    private static final TrinketRenderer HAT_RENDERER = new HatTrinketRenderer();

    private HatTrinketsCompat() {}

    public static void init() {
        TrinketRendererRegistry.registerRenderer(ModItems.WAX_GOGGLES, HAT_RENDERER);
        TrinketRendererRegistry.registerRenderer(ModItems.SCIENCE_GOGGLES, HAT_RENDERER);

        CommonLifecycleEvents.TAGS_LOADED.register((registries, client) -> {
            if (!client) {
                return;
            }

            for (Holder<Item> holder : BuiltInRegistries.ITEM.getTagOrEmpty(ModTags.HATS)) {
                Item item = holder.value();
                TrinketRendererRegistry.registerRenderer(item, HAT_RENDERER);
            }

            for (Holder<Item> holder : BuiltInRegistries.ITEM.getTagOrEmpty(ModTags.MASKS)) {
                Item item = holder.value();
                TrinketRendererRegistry.registerRenderer(item, HAT_RENDERER);
            }
        });
    }

    public static boolean hasWaxGoggles() {
        if (Minecraft.getInstance().player == null) return false;

        return TrinketsApi.getTrinketComponent(Minecraft.getInstance().player).map(c -> !c.getEquipped(ModItems.WAX_GOGGLES).isEmpty()).orElse(false);
    }

    public static boolean hasScienceGoggles() {
        if (Minecraft.getInstance().player == null) return false;

        return TrinketsApi.getTrinketComponent(Minecraft.getInstance().player).map(c -> !c.getEquipped(ModItems.SCIENCE_GOGGLES).isEmpty()).orElse(false);
    }
}