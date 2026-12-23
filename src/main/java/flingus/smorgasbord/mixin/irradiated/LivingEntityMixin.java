package flingus.smorgasbord.mixin.irradiated;

import flingus.smorgasbord.index.ModEffects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @ModifyVariable(method = "heal", at = @At("HEAD"), argsOnly = true)
    private float smorgasbord$heal(float amount) {
        LivingEntity livingEntity = (LivingEntity) (Object) this;
        if (amount > 0.0f && livingEntity.hasEffect(ModEffects.IRRADIATED)) {
            return amount * 0.5f;
        }
        return amount;
    }
}