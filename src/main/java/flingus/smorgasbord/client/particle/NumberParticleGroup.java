package flingus.smorgasbord.client.particle;

import flingus.smorgasbord.client.render.state.NumberParticleRenderState;
import net.minecraft.client.Camera;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleGroup;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.state.ParticleGroupRenderState;

public class NumberParticleGroup extends ParticleGroup<NumberParticle> {
    public NumberParticleGroup(ParticleEngine engine) {
        super(engine);
    }

    @Override
    public ParticleGroupRenderState extractRenderState(Frustum frustum, Camera camera, float partialTick) {
        return new NumberParticleRenderState(
                this.particles.stream()
                        .map(particle -> particle.extract(camera, partialTick))
                        .toList()
        );
    }
}