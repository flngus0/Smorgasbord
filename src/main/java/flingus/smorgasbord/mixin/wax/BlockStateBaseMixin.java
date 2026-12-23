package flingus.smorgasbord.mixin.wax;

import flingus.smorgasbord.index.ModItems;
import flingus.smorgasbord.index.ModSounds;
import flingus.smorgasbord.util.WaxUtil;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.BlockStateBase.class)
public class BlockStateBaseMixin {
    @Inject(method = "useWithoutItem", at = @At("HEAD"), cancellable = true)
    private void smorgasbord$skipUseWithoutItem(Level level, Player player, BlockHitResult blockHitResult, CallbackInfoReturnable<InteractionResult> cir) {
        if (WaxUtil.isWaxed(level, blockHitResult.getBlockPos())) {
            if(player.getCooldowns().isOnCooldown(ModItems.CROWBAR.getDefaultInstance()) && !player.isCreative()) {
                cir.setReturnValue(InteractionResult.FAIL);
                return;
            }
            if (player.getActiveItem().is(ModItems.CROWBAR)) {
                level.playSound(null, player.getX(), player.getY(), player.getZ(), ModSounds.CROWBAR_HIT, SoundSource.PLAYERS);
                if(!player.isCreative()) {
                    player.getCooldowns().addCooldown(ModItems.CROWBAR.getDefaultInstance(), 40);
                }
                return;
            }
            cir.setReturnValue(InteractionResult.PASS);
        }
    }

    @Inject(method = "useItemOn", at = @At("HEAD"), cancellable = true)
    private void smorgasbord$skipUseItemOn(ItemStack itemStack, Level level, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult, CallbackInfoReturnable<InteractionResult> cir) {
        if (WaxUtil.isWaxed(level, blockHitResult.getBlockPos())) {
            if (itemStack.is(ModItems.CROWBAR)) {
                return;
            }
            cir.setReturnValue(InteractionResult.PASS);
        }
    }
}
