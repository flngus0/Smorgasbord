package flingus.smorgasbord.mixin.astral;

import flingus.smorgasbord.cca.entity.PlayerComponent;
import moriyashiine.strawberrylib.impl.common.component.entity.ModelReplacementComponent;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ModelReplacementComponent.class)
public class ModelReplacementComponentMixin {
    @Shadow @Final
    private Player obj;

    @Shadow
    private int ambientSoundChance;

    @Inject(method = "tick", at = @At("HEAD"))
    private void smorgasbord$astral$shutUp(CallbackInfo ci) {
        if (obj != null && PlayerComponent.KEY.get(obj).isAstralProjecting()) {
            ambientSoundChance = 0;
        }
    }
}