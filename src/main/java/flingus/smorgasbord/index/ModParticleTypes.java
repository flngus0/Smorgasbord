package flingus.smorgasbord.index;

import moriyashiine.strawberrylib.api.module.SLibRegistries;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;

public class ModParticleTypes {
    public static final SimpleParticleType NUMBER = SLibRegistries.registerParticleType("number", FabricParticleTypes.simple());
    public static final SimpleParticleType TELEPORT_RING = SLibRegistries.registerParticleType("teleport_ring", FabricParticleTypes.simple());

    public static void init() {}
}
