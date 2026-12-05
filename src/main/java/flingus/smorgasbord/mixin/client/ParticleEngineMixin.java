package flingus.smorgasbord.mixin.client;

import flingus.smorgasbord.client.index.ModParticleRenderTypes;
import flingus.smorgasbord.client.particle.NumberParticleGroup;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleGroup;
import net.minecraft.client.particle.ParticleRenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ParticleEngine.class)
public abstract class ParticleEngineMixin {
    @Inject(method = "createParticleGroup", at = @At("HEAD"), cancellable = true)
    private void smorgasbord$createParticleGroup(ParticleRenderType type, CallbackInfoReturnable<ParticleGroup<?>> cir) {
        if (type.equals(ModParticleRenderTypes.NUMBER)) {
            cir.setReturnValue(new NumberParticleGroup((ParticleEngine) (Object) this));
        }
    }
}