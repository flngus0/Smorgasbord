
package flingus.smorgasbord.client.particle;

import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SimpleAnimatedParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.state.QuadParticleRenderState;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import org.joml.Quaternionf;

public class TeleportRingParticle extends SimpleAnimatedParticle {
    private float rotation;
    private float oldRotation;

    public TeleportRingParticle(ClientLevel level, double x, double y, double z, SpriteSet sprites) {
        super(level, x, y, z, sprites, 0.0F);

        this.lifetime = 25;
        this.gravity = 0.0F;
        this.hasPhysics = false;

        this.xd = 0.0;
        this.yd = 0.225;
        this.zd = 0.0;

        this.quadSize = 1.0F;
        this.setSpriteFromAge(sprites);
    }

    @Override
    public void tick() {
        super.tick();

        this.oldRotation = this.rotation;
        this.rotation += 0.15F;
    }

    @Override
    public void extract(QuadParticleRenderState state, Camera camera, float partialTick) {
        float rotation = this.oldRotation + (this.rotation - this.oldRotation) * partialTick;

        Quaternionf quaternion = new Quaternionf()
                .rotationX((float) -Math.PI / 2.0F)
                .rotateZ(rotation);

        this.extractRotatedQuad(state, camera, quaternion, partialTick);

        Quaternionf reverseQuaternion = new Quaternionf()
                .rotationX((float) Math.PI / 2.0F)
                .rotateZ(-rotation);

        this.extractRotatedQuad(state, camera, reverseQuaternion, partialTick);
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xd, double yd, double zd, RandomSource random) {
            return new TeleportRingParticle(level, x, y, z, sprites);
        }
    }
}
