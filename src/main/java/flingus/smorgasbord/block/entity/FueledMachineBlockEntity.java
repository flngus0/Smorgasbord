package flingus.smorgasbord.block.entity;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;

public interface FueledMachineBlockEntity {
    int MAX_FUEL = 20000;

    int getFuelTicks();

    void setFuelTicks(int fuelTicks);

    default boolean canAcceptFuel(int fuelTicks) {
        return fuelTicks > 0 && this.getFuelTicks() + fuelTicks <= MAX_FUEL;
    }

    default void addFuel(int fuelTicks) {
        if (!this.canAcceptFuel(fuelTicks)) {
            return;
        }

        this.setFuelTicks(this.getFuelTicks() + fuelTicks);
    }

    default void syncFuel() {
        if (this instanceof BlockEntity blockEntity && blockEntity.getLevel() != null && !blockEntity.getLevel().isClientSide()) {
            blockEntity.getLevel().sendBlockUpdated(blockEntity.getBlockPos(), blockEntity.getBlockState(), blockEntity.getBlockState(), Block.UPDATE_CLIENTS);
        }
    }
}