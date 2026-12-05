package flingus.smorgasbord.client.particle;

import com.mojang.blaze3d.vertex.PoseStack;
import flingus.smorgasbord.client.index.ModParticleRenderTypes;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.util.ARGB;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public class NumberParticle extends Particle {
    private static final int BLACK_TEXT_OUTLINE_COLOR = -988212;

    private final Component text;
    private final int color;

    public NumberParticle(ClientLevel level, double x, double y, double z, double vx, double vy, double vz, Component text, int color, float damage) {
        super(level, x, y, z, vx, vy, vz);

        this.text = text;
        this.color = color;
        this.lifetime = 7;
        this.gravity = 0;
        this.hasPhysics = false;
        this.lifetime = Mth.clamp(Math.round(7 + damage * 1.5F), 7, 40);
    }

    public Component getText() {
        return this.text;
    }

    public int getColor() {
        return this.color;
    }

    public float getAlpha(float partialTick) {
        return 1.0f;
    }

    public State extract(Camera camera, float partialTick) {
        Vec3 cameraPos = camera.position();

        float particleX = (float) (Mth.lerp(partialTick, this.xo, this.x) - cameraPos.x);
        float particleY = (float) (Mth.lerp(partialTick, this.yo, this.y) - cameraPos.y);
        float particleZ = (float) (Mth.lerp(partialTick, this.zo, this.z) - cameraPos.z);

        float distance = (float) new Vec3(particleX, particleY, particleZ).length() / 2;

        PoseStack poseStack = new PoseStack();
        poseStack.translate(particleX, particleY, particleZ);
        poseStack.mulPose(camera.rotation());

        float scale = 0.045F;
        poseStack.scale(scale, -scale, scale);

        int baseRgb = this.color & 0x00FFFFFF;
        int darkOutlineRgb = baseRgb == 0
                ? BLACK_TEXT_OUTLINE_COLOR
                : ARGB.scaleRGB(0xFF000000 | baseRgb, 0.4F) & 0x00FFFFFF;

        float alpha = this.getAlpha(partialTick);
        int renderColor = withAlpha(0xFF000000 | baseRgb, alpha);
        int outlineColor = withAlpha(0xFF000000 | darkOutlineRgb, alpha);

        Font font = Minecraft.getInstance().font;
        float textX = 0.5F - font.width(this.text) / 2.0F;

        return new State(poseStack, this.text.getVisualOrderText(), textX, renderColor, outlineColor, 15728880);
    }

    private static int withAlpha(int color, float multiplier) {
        int alpha = Mth.clamp((int) (((color >>> 24) & 0xFF) * multiplier), 4, 255);
        return (color & 0x00FFFFFF) | (alpha << 24);
    }

    public record State(PoseStack pose, FormattedCharSequence text, float x, int color, int outlineColor, int light) {}

    @Override
    public void tick() {
        if (this.age++ >= this.lifetime) {
            this.remove();
        }
    }

    @Override
    public ParticleRenderType getGroup() {
        return ModParticleRenderTypes.NUMBER;
    }
}