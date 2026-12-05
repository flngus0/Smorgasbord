package flingus.smorgasbord.client.compat.trinkets;

import dev.emi.trinkets.api.TrinketsApi;
import dev.emi.trinkets.api.client.TrinketRendererRegistry;
import flingus.smorgasbord.client.render.HatTrinketRenderer;
import flingus.smorgasbord.index.ModItems;
import flingus.smorgasbord.index.ModTags;
import net.fabricmc.fabric.api.event.lifecycle.v1.CommonLifecycleEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

import java.util.HashSet;
import java.util.Set;

public final class WaxTrinketsCompat {
    private WaxTrinketsCompat() {}

    public static void init() {
        TrinketRendererRegistry.registerRenderer(ModItems.WAX_GOGGLES, new HatTrinketRenderer());

        Set<Item> hats = new HashSet<>();
        
        CommonLifecycleEvents.TAGS_LOADED.register((registries, client) -> {
            if (!client) {
                return;
            }

            for (Holder<Item> holder : BuiltInRegistries.ITEM.getTagOrEmpty(ModTags.HATS)) {
                Item item = holder.value();
                if (hats.add(item)) {
                    TrinketRendererRegistry.registerRenderer(item, new HatTrinketRenderer());
                }
            }
            for (Holder<Item> holder : BuiltInRegistries.ITEM.getTagOrEmpty(ModTags.MASKS)) {
                Item item = holder.value();
                if (hats.add(item)) {
                    TrinketRendererRegistry.registerRenderer(item, new HatTrinketRenderer());
                }
            }
        });
    }

    public static boolean hasTrinket() {
        return TrinketsApi.getTrinketComponent(Minecraft.getInstance().player).map(c -> !c.getEquipped(ModItems.WAX_GOGGLES).isEmpty()).orElse(false);
    }
}
