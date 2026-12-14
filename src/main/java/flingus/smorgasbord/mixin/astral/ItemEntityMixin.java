package flingus.smorgasbord.mixin.astral;

import flingus.smorgasbord.cca.entity.PlayerComponent;
import flingus.smorgasbord.index.ModTags;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntity.class)
public abstract class ItemEntityMixin {
    @Shadow
    public abstract ItemStack getItem();

    @Inject(method = "playerTouch", at = @At("HEAD"), cancellable = true)
    public void smorgasbord$astral$playerTouch(Player player, CallbackInfo ci) {
        if(PlayerComponent.KEY.get(player).isAstralProjecting() && !this.getItem().is(ModTags.CAN_BE_PICKED_UP_BY_MOTHS)) {
            ci.cancel();
        }
    }
}