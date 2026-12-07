package flingus.smorgasbord.item;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.Nullable;

public class ShimmeringBucketItem extends Item {
    public ShimmeringBucketItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand interactionHand) {
        ItemStack itemStack = player.getItemInHand(interactionHand);

        BlockHitResult sourceHit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        if (sourceHit.getType() == HitResult.Type.BLOCK) {
            BlockPos sourcePos = sourceHit.getBlockPos();
            BlockState sourceState = level.getBlockState(sourcePos);
            if (sourceState.getFluidState().is(FluidTags.WATER) && sourceState.getBlock() instanceof BucketPickup bucketPickup && level.mayInteract(player, sourcePos) && player.mayUseItemAt(sourcePos, sourceHit.getDirection(), itemStack)) {
                ItemStack pickedUp = bucketPickup.pickupBlock(player, level, sourcePos, sourceState);
                if (!pickedUp.isEmpty()) {
                    player.awardStat(Stats.ITEM_USED.get(this));
                    bucketPickup.getPickupSound().ifPresent(sound -> player.playSound(sound, 1.0F, 1.0F));
                    level.gameEvent(player, GameEvent.FLUID_PICKUP, sourcePos);
                    if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer) {
                        CriteriaTriggers.FILLED_BUCKET.trigger(serverPlayer, pickedUp);
                    }
                    return InteractionResult.SUCCESS;
                }
            }
        }

        BlockHitResult placeHit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.NONE);
        if (placeHit.getType() != HitResult.Type.BLOCK) {
            return InteractionResult.PASS;
        }

        BlockPos blockPos = placeHit.getBlockPos();
        Direction direction = placeHit.getDirection();
        BlockPos blockPos2 = blockPos.relative(direction);

        if (!level.mayInteract(player, blockPos) || !player.mayUseItemAt(blockPos2, direction, itemStack)) {
            return InteractionResult.FAIL;
        }

        BlockState hitState = level.getBlockState(blockPos);
        BlockPos targetPos = hitState.getBlock() instanceof LiquidBlockContainer container && container.canPlaceLiquid(player, level, blockPos, hitState, Fluids.WATER) ? blockPos : blockPos2;

        if (emptyWaterContents(player, level, targetPos, placeHit)) {
            if (player instanceof ServerPlayer serverPlayer) {
                CriteriaTriggers.PLACED_BLOCK.trigger(serverPlayer, targetPos, itemStack);
            }
            player.awardStat(Stats.ITEM_USED.get(this));
            return InteractionResult.SUCCESS;
        }

        return InteractionResult.FAIL;
    }

    private boolean emptyWaterContents(@Nullable LivingEntity livingEntity, Level level, BlockPos blockPos, @Nullable BlockHitResult blockHitResult) {
        if (!(Fluids.WATER instanceof FlowingFluid flowingFluid)) {
            return false;
        }

        BlockState blockState = level.getBlockState(blockPos);
        Block block = blockState.getBlock();
        boolean replaceable = blockState.canBeReplaced(Fluids.WATER);
        boolean shiftDown = livingEntity != null && livingEntity.isShiftKeyDown();

        boolean canContain = replaceable || (block instanceof LiquidBlockContainer container && container.canPlaceLiquid(livingEntity, level, blockPos, blockState, Fluids.WATER));

        boolean canPlaceHere = blockState.isAir() || (canContain && (!shiftDown || blockHitResult == null));
        if (!canPlaceHere) {
            return blockHitResult != null
                    && this.emptyWaterContents(livingEntity, level, blockHitResult.getBlockPos().relative(blockHitResult.getDirection()), null);
        }

        if (Boolean.TRUE.equals(level.environmentAttributes().getValue(EnvironmentAttributes.WATER_EVAPORATES, blockPos))) {
            int x = blockPos.getX();
            int y = blockPos.getY();
            int z = blockPos.getZ();
            level.playSound(livingEntity, blockPos, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 0.5F, 2.6F + (level.random.nextFloat() - level.random.nextFloat()) * 0.8F);

            for (int i = 0; i < 8; ++i) {
                level.addParticle(ParticleTypes.LARGE_SMOKE, x + level.random.nextFloat(), y + level.random.nextFloat(), z + level.random.nextFloat(), 0.0, 0.0, 0.0);
            }
            return true;
        }

        if (block instanceof LiquidBlockContainer liquidBlockContainer && liquidBlockContainer.canPlaceLiquid(livingEntity, level, blockPos, blockState, Fluids.WATER)) {
            liquidBlockContainer.placeLiquid(level, blockPos, blockState, flowingFluid.getSource(false));
            this.playEmptySound(livingEntity, level, blockPos);
            return true;
        }

        if (!level.isClientSide() && replaceable && !blockState.liquid()) {
            level.destroyBlock(blockPos, true);
        }

        if (!level.setBlock(blockPos, Fluids.WATER.defaultFluidState().createLegacyBlock(), Block.UPDATE_ALL) && !blockState.getFluidState().isSource()) {
            return false;
        }

        this.playEmptySound(livingEntity, level, blockPos);
        return true;
    }

    private void playEmptySound(@Nullable LivingEntity livingEntity, LevelAccessor levelAccessor, BlockPos blockPos) {
        levelAccessor.playSound(livingEntity, blockPos, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
        levelAccessor.gameEvent(livingEntity, GameEvent.FLUID_PLACE, blockPos);
    }
}