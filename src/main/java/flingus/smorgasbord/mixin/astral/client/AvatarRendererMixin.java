package flingus.smorgasbord.mixin.astral.client;

import com.mojang.blaze3d.vertex.PoseStack;
import flingus.smorgasbord.cca.entity.PlayerComponent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public abstract class AvatarRendererMixin {
    @Inject(method = "renderHand", cancellable = true, at = @At("HEAD"))
    private void smorgasbord$astral$renderAllayArm(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int i, Identifier identifier, ModelPart modelPart, boolean bl, CallbackInfo ci) {
        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.player != null && PlayerComponent.KEY.get(minecraft.player).isAstralProjecting()) {
            ci.cancel();
        }
    }
}