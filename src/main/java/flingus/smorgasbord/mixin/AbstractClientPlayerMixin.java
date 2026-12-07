package flingus.smorgasbord.mixin;

import flingus.smorgasbord.client.util.PorterChargeHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractClientPlayer.class)
public class AbstractClientPlayerMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void smorgasbord$onTick(CallbackInfo ci) {
        AbstractClientPlayer player = (AbstractClientPlayer) (Object) this;
        PorterChargeHelper.tickClient(player);
    }

    @Inject(method = "getFieldOfViewModifier", at = @At("RETURN"), cancellable = true)
    private void dingus$getFieldOfViewModifier(CallbackInfoReturnable<Float> cir) {
        AbstractClientPlayer player = (AbstractClientPlayer) (Object) this;

        float progress = PorterChargeHelper.getChargeProgress(player);
        double fovEffectScale = Minecraft.getInstance().options.fovEffectScale().get();

        if (progress > 0.0F && fovEffectScale > 0.0) {
            float mult = (float) (1.0F + progress * 0.12F * fovEffectScale);
            cir.setReturnValue(cir.getReturnValue() * mult);
        }
    }
}