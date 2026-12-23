package flingus.smorgasbord.block.entity;

import flingus.smorgasbord.index.ModBlockEntities;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.base.SingleVariantStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.List;

public class CruncherBlockEntity extends BlockEntity implements FueledMachineBlockEntity {
    private static final int BASE_BREAK_TICKS = 3;
    private static final int FUEL_SYNC_INTERVAL = 5;

    private int fuelTicks;
    private int breakTicks;
    private BlockPos currentTarget = BlockPos.ZERO;
    private BlockState currentTargetState = Blocks.AIR.defaultBlockState();

    public final SingleVariantStorage<ItemVariant> outputStorage = new SingleVariantStorage<>() {
        @Override
        protected ItemVariant getBlankVariant() {
            return ItemVariant.blank();
        }

        @Override
        protected long getCapacity(ItemVariant variant) {
            return variant.isBlank() ? 64 : Math.min(64, variant.getItem().getDefaultMaxStackSize());
        }

        @Override
        protected boolean canInsert(ItemVariant variant) {
            return false;
        }

        @Override
        protected void onFinalCommit() {
            CruncherBlockEntity.this.setChanged();
        }
    };

    public CruncherBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.CRUNCHER, pos, state);
    }

    @Override
    public int getFuelTicks() {
        return this.fuelTicks;
    }

    @Override
    public void setFuelTicks(int fuelTicks) {
        this.fuelTicks = fuelTicks;
        this.setChanged();
        this.syncFuel();
    }

    private int getBreakerId() {
        return (int) this.worldPosition.asLong();
    }

    private void resetProgress(ServerLevel level) {
        if (!this.currentTarget.equals(BlockPos.ZERO)) {
            level.destroyBlockProgress(this.getBreakerId(), this.currentTarget, -1);
            this.currentTarget = BlockPos.ZERO;
        }

        this.breakTicks = 0;
    }

    public static void serverTick(Level level, BlockPos blockPos, BlockState blockState, CruncherBlockEntity machine) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }

        BlockPos targetPos = blockPos.relative(blockState.getValue(DirectionalBlock.FACING));
        BlockState targetState = serverLevel.getBlockState(targetPos);

        if (targetState.isAir() || targetState.getDestroySpeed(serverLevel, targetPos) < 0) {
            machine.resetProgress(serverLevel);
            return;
        }

        if (!targetPos.equals(machine.currentTarget) || !targetState.equals(machine.currentTargetState)) {
            machine.resetProgress(serverLevel);
            machine.currentTarget = targetPos.immutable();
            machine.currentTargetState = targetState;
        }

        if (machine.fuelTicks <= 0) {
            return;
        }

        int requiredTicks = Math.max(10, Math.round(BASE_BREAK_TICKS * Math.max(0.5F, targetState.getDestroySpeed(serverLevel, targetPos))));

        machine.fuelTicks--;
        machine.breakTicks++;

        serverLevel.destroyBlockProgress(machine.getBreakerId(), targetPos, Math.min(9, machine.breakTicks * 10 / requiredTicks));

        if (machine.breakTicks == 1 || machine.breakTicks % 5 == 0) {
            SoundType sound = targetState.getSoundType();

            serverLevel.playSound(null, targetPos, sound.getHitSound(), SoundSource.BLOCKS, (sound.getVolume() + 1.0F) * 0.25F, sound.getPitch() * 0.4F);
        }

        if (machine.breakTicks >= requiredTicks) {
            List<ItemStack> drops = Block.getDrops(targetState, serverLevel, targetPos, serverLevel.getBlockEntity(targetPos));

            serverLevel.destroyBlock(targetPos, false);
            machine.resetProgress(serverLevel);

            for (ItemStack drop : drops) {
                if (drop.isEmpty()) {
                    continue;
                }

                try (Transaction transaction = Transaction.openOuter()) {
                    long inserted = machine.outputStorage.insert(ItemVariant.of(drop), drop.getCount(), transaction);
                    transaction.commit();

                    if (inserted < drop.getCount()) {
                        Direction outputDirection = switch (blockState.getValue(DirectionalBlock.FACING)) {
                            case UP -> Direction.SOUTH;
                            case DOWN -> Direction.NORTH;
                            default -> Direction.UP;
                        };

                        ItemEntity itemEntity = new ItemEntity(serverLevel, blockPos.relative(outputDirection).getX() + 0.5, blockPos.relative(outputDirection).getY() + 0.5, blockPos.relative(outputDirection).getZ() + 0.5, drop.copyWithCount(drop.getCount() - (int) inserted));

                        itemEntity.setDeltaMovement(outputDirection.getStepX() * 0.05, outputDirection.getStepY() * 0.05, outputDirection.getStepZ() * 0.05);

                        serverLevel.addFreshEntity(itemEntity);
                    }
                }
            }

            machine.setChanged();
        }

        machine.setChanged();

        if (serverLevel.getGameTime() % FUEL_SYNC_INTERVAL == 0) {
            machine.syncFuel();
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);

        output.putInt("FuelTicks", this.fuelTicks);
        output.putInt("BreakTicks", this.breakTicks);
        SingleVariantStorage.writeData(this.outputStorage, ItemVariant.CODEC, output.child("Output"));
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);

        this.fuelTicks = input.getIntOr("FuelTicks", 0);
        this.breakTicks = input.getIntOr("BreakTicks", 0);

        input.child("Output").ifPresent(out -> SingleVariantStorage.readData(this.outputStorage, ItemVariant.CODEC, ItemVariant::blank, out));
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = super.getUpdateTag(registries);
        tag.putInt("FuelTicks", this.fuelTicks);
        return tag;
    }
}