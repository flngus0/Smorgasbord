package flingus.smorgasbord.mixin.astral;

import flingus.smorgasbord.index.ModItems;
import flingus.smorgasbord.index.ModSounds;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Player.class)
public abstract class PlayerMixin {
    @Shadow
    protected abstract void playServerSideSound(SoundEvent soundEvent);

    @Redirect(method = "attackVisualEffects", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;playServerSideSound(Lnet/minecraft/sounds/SoundEvent;)V"))
    private void scythemare$doSweepingAttack(Player player, SoundEvent sound) {
        if (sound == SoundEvents.PLAYER_ATTACK_CRIT && player.getMainHandItem().is(ModItems.CROWBAR)) {
            this.playServerSideSound(sound);
            this.playServerSideSound(ModSounds.CROWBAR_HIT);
        }
        else {
            this.playServerSideSound(sound);
        }
    }
}
