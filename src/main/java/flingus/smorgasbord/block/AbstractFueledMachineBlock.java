package flingus.smorgasbord.block;

import com.mojang.serialization.MapCodec;
import flingus.smorgasbord.block.entity.ExtractinatorBlockEntity;
import flingus.smorgasbord.block.entity.FueledMachineBlockEntity;
import flingus.smorgasbord.index.ModCriteria;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public abstract class AbstractFueledMachineBlock extends BaseEntityBlock {
    protected AbstractFueledMachineBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected abstract MapCodec<? extends BaseEntityBlock> codec();

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (stack.isEmpty()) {
            return InteractionResult.TRY_WITH_EMPTY_HAND;
        }

        int fuelTicks = level.fuelValues().burnDuration(stack);
        if (fuelTicks <= 0) {
            return InteractionResult.TRY_WITH_EMPTY_HAND;
        }

        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (!(blockEntity instanceof FueledMachineBlockEntity machine)) {
            return InteractionResult.PASS;
        }

        if (!machine.canAcceptFuel(fuelTicks)) {
            return InteractionResult.CONSUME;
        }

        if (!level.isClientSide()) {
            ItemStack remainder = stack.getRecipeRemainder();

            if(this instanceof ExtractinatorBlock extractinatorBlock && !level.isClientSide()) {
                ModCriteria.FUEL_EXTRACTINATOR.trigger((ServerPlayer) player);
            }
            machine.addFuel(fuelTicks);
            level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.5F, 0.65F);

            if (!player.isCreative()) {
                stack.shrink(1);

                if (!remainder.isEmpty() && !player.getInventory().add(remainder)) {
                    player.drop(remainder, false);
                }
            }
        }

        return InteractionResult.SUCCESS;
    }
}