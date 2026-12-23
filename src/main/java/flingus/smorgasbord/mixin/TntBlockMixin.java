package flingus.smorgasbord.mixin;

import flingus.smorgasbord.block.ServiceBellBlock;
import flingus.smorgasbord.index.ModCriteria;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TntBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.UUID;

@Mixin(TntBlock.class)
public class TntBlockMixin {
    @Inject(method = "prime(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/LivingEntity;)Z", at = @At("HEAD"))
    private static void prime(Level level, BlockPos blockPos, LivingEntity livingEntity, CallbackInfoReturnable<Boolean> cir) {
        for (Direction dir : Direction.values()) {
            BlockPos checkPos = blockPos.relative(dir);
            BlockState state = level.getBlockState(checkPos);
            if (state.getBlock() instanceof ServiceBellBlock && state.getValue(ServiceBellBlock.POWERED)) {
                UUID ringerId = ServiceBellBlock.RINGUS.get(checkPos);
                if (ringerId != null && level.getServer().getPlayerList().getPlayer(ringerId) instanceof ServerPlayer player) {
                    ModCriteria.SERVICE_BELL_TNT.trigger(player);
                    break;
                }
            }
        }
    }
}
