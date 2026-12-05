package flingus.smorgasbord.mixin.astral;

import flingus.smorgasbord.cca.entity.PlayerComponent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Inject(method = "canAttack", at = @At("HEAD"), cancellable = true)
    private void smorgasbord$astral$dontAttack(LivingEntity target, CallbackInfoReturnable<Boolean> cir) {
        if (target instanceof Player player) {
            if (PlayerComponent.KEY.get(player).isAstralProjecting()) {
                cir.setReturnValue(false);
            }
        }
    }
}
