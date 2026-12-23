package flingus.smorgasbord.index;

import flingus.smorgasbord.effect.IrradiatedEffect;
import moriyashiine.strawberrylib.api.module.SLibRegistries;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;

public class ModEffects {
    public static final Holder<MobEffect> IRRADIATED = SLibRegistries.registerStatusEffect("irradiated", new IrradiatedEffect());

    public static void init(){}
}
