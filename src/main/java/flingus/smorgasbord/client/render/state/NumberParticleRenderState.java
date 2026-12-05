package flingus.smorgasbord.client.render.state;

import flingus.smorgasbord.client.particle.NumberParticle;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.state.ParticleGroupRenderState;

import java.util.List;

public record NumberParticleRenderState(List<NumberParticle.State> particles) implements ParticleGroupRenderState {
    @Override
    public void submit(SubmitNodeCollector collector, CameraRenderState camera) {
        for (NumberParticle.State state : this.particles) {
            collector.submitText(
                    state.pose(),
                    state.x(),
                    0.0F,
                    state.text(),
                    false,
                    Font.DisplayMode.NORMAL,
                    state.light(),
                    state.color(),
                    0,
                    state.outlineColor()
            );
        }
    }
}