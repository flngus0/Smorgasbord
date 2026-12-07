package flingus.smorgasbord.index;

import flingus.smorgasbord.Smorgasbord;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public class ModPlacedFeatures {
    public static final ResourceKey<PlacedFeature> ORE_NETHER_ONYX =
            ResourceKey.create(
                    Registries.PLACED_FEATURE,
                    Smorgasbord.id("ore_nether_onyx")
            );

    public static void init(){}
}
