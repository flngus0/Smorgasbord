package flingus.smorgasbord.mixin.astral;

import flingus.smorgasbord.cca.entity.PlayerComponent;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntity.class)
public class ItemEntityMixin {
    @Inject(method = "playerTouch", at = @At("HEAD"), cancellable = true)
    public void smorgasbord$astral$playerTouch(Player player, CallbackInfo ci) {
        if(PlayerComponent.KEY.get(player).isAstralProjecting()) {
            ci.cancel();
        }
    }
}