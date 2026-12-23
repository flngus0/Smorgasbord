package flingus.smorgasbord.block.entity;

import flingus.smorgasbord.index.ModBlockEntities;
import flingus.smorgasbord.index.ModRecipeTypes;
import flingus.smorgasbord.index.ModSounds;
import flingus.smorgasbord.recipe.ExtractinatorRecipe;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.base.SingleVariantStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.Optional;

public class ExtractinatorBlockEntity extends BlockEntity implements FueledMachineBlockEntity {
    private static final int PROCESS_DURATION = 20;

    private int fuelTicks;
    private int progressTicks;

    public final SingleVariantStorage<ItemVariant> inputStorage = new SingleVariantStorage<>() {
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
            return !variant.isBlank() && level != null && level.recipeAccess().getSynchronizedRecipes().getFirstMatch(ModRecipeTypes.EXTRACTINATOR, new SingleRecipeInput(variant.toStack(1)), level).isPresent();
        }

        @Override
        protected boolean canExtract(ItemVariant variant) {
            return super.canExtract(variant);
        }

        @Override
        protected void onFinalCommit() {
            ExtractinatorBlockEntity.this.syncState();
        }
    };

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
            return true;
        }

        @Override
        protected void onFinalCommit() {
            ExtractinatorBlockEntity.this.setChanged();
        }
    };

    public ExtractinatorBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.EXTRACTINATOR, pos, state);
    }

    private void syncState() {
        this.setChanged();
        if (this.level != null && !this.level.isClientSide()) {
            this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), Block.UPDATE_CLIENTS);
        }
    }

    @Override
    public int getFuelTicks() {
        return this.fuelTicks;
    }

    @Override
    public void setFuelTicks(int fuelTicks) {
        this.fuelTicks = fuelTicks;
        this.syncState();
    }

    public boolean insertInput(ItemStack stack, boolean simulate) {
        if (stack.isEmpty() || this.level == null) {
            return false;
        }

        try (Transaction transaction = Transaction.openOuter()) {
            long inserted = this.inputStorage.insert(ItemVariant.of(stack), 1, transaction);

            if (inserted <= 0) {
                return false;
            }

            if (!simulate) {
                stack.shrink((int) inserted);
                transaction.commit();
            }

            return true;
        }
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, ExtractinatorBlockEntity machine) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }

        if (machine.inputStorage.isResourceBlank() || machine.inputStorage.amount <= 0) {
            machine.progressTicks = 0;
            return;
        }

        Optional<?> recipe = serverLevel.recipeAccess().getSynchronizedRecipes().getFirstMatch(ModRecipeTypes.EXTRACTINATOR, new SingleRecipeInput(machine.inputStorage.variant.toStack(1)), serverLevel);

        if (recipe.isEmpty()) {
            machine.progressTicks = 0;
            return;
        }

        if (machine.fuelTicks <= 0) {
            return;
        }

        machine.fuelTicks--;
        machine.progressTicks++;

        if (level.getGameTime() % 90 == 0) {
            level.playSound(null, pos, ModSounds.EXTRACTINATOR_AMBIENT, SoundSource.BLOCKS, 1.0F, 1.0F);
        }

        if (serverLevel.getRandom().nextFloat() < 0.35F) {
            double x = pos.getX() + 0.25 + serverLevel.getRandom().nextDouble() * 0.5;
            double y = pos.getY() + 1.05 + serverLevel.getRandom().nextDouble() * 0.2;
            double z = pos.getZ() + 0.25 + serverLevel.getRandom().nextDouble() * 0.5;
            double vx = (serverLevel.getRandom().nextDouble() - 0.5) * 0.02;
            double vy = 0.03 + serverLevel.getRandom().nextDouble() * 0.02;
            double vz = (serverLevel.getRandom().nextDouble() - 0.5) * 0.02;

            serverLevel.sendParticles(ParticleTypes.SMOKE, x, y, z, 1, vx, vy, vz, 0.01);
        }

        if (machine.progressTicks < PROCESS_DURATION) {
            machine.setChanged();
            if (serverLevel.getGameTime() % 5 == 0) {
                machine.syncFuel();
            }
            return;
        }

        machine.progressTicks = 0;

        ItemVariant input = machine.inputStorage.variant;

        try (Transaction transaction = Transaction.openOuter()) {
            if (machine.inputStorage.extract(input, 1, transaction) <= 0) {
                return;
            }

            transaction.commit();
        }

        ItemStack output = ((ExtractinatorRecipe) ((RecipeHolder<?>) recipe.get()).value()).rollOutput(serverLevel.getRandom());

        if (!output.isEmpty()) {
            boolean hopper = false;
            ItemVariant variant = ItemVariant.of(output);
            for (Direction dir : Direction.values()) {
                var storage = ItemStorage.SIDED.find(serverLevel, pos.relative(dir), dir.getOpposite());
                if (storage == null) continue;
                try (Transaction transaction = Transaction.openOuter()) {
                    if (storage.insert(variant, output.getCount(), transaction) > 0) {
                        hopper = true;
                        break;
                    }
                }
            }

            if (!hopper) {
                Containers.dropItemStack(serverLevel, pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5, output);
                level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.5F, 0.9F);
            }
            else {
                long inserted;
                try (Transaction tx = Transaction.openOuter()) {
                    inserted = machine.outputStorage.insert(variant, output.getCount(), tx);
                    tx.commit();
                }
                if (inserted < output.getCount()) {
                    ItemStack remainder = output.copyWithCount(output.getCount() - (int) inserted);
                    Containers.dropItemStack(serverLevel, pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5, remainder);
                    level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.5F, 0.9F);
                }
            }
        }

        machine.syncState();

        if (serverLevel.getGameTime() % 2 == 0) {
            machine.syncFuel();
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);

        output.putInt("FuelTicks", this.fuelTicks);
        output.putInt("ProgressTicks", this.progressTicks);

        SingleVariantStorage.writeData(this.inputStorage, ItemVariant.CODEC, output.child("Input"));
        SingleVariantStorage.writeData(this.outputStorage, ItemVariant.CODEC, output.child("Output"));
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);

        this.fuelTicks = input.getIntOr("FuelTicks", 0);
        this.progressTicks = input.getIntOr("ProgressTicks", 0);

        input.child("Input").ifPresent(in -> SingleVariantStorage.readData(this.inputStorage, ItemVariant.CODEC, ItemVariant::blank, in));
        input.child("Output").ifPresent(out -> SingleVariantStorage.readData(this.outputStorage, ItemVariant.CODEC, ItemVariant::blank, out));
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = super.saveWithoutMetadata(registries);
        tag.putInt("FuelTicks", this.fuelTicks);
        return tag;
    }
}