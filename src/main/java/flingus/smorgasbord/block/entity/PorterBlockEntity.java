package flingus.smorgasbord.block.entity;

import flingus.smorgasbord.index.ModBlockEntities;
import flingus.smorgasbord.index.ModParticleTypes;
import flingus.smorgasbord.index.ModSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class PorterBlockEntity extends BlockEntity {
    private final Map<UUID, Integer> charge = new HashMap<>();
    private final Set<UUID> teleported = new HashSet<>();

    @Nullable
    private BlockPos linkPos;

    public PorterBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModBlockEntities.PORTER, blockPos, blockState);
    }

    public @Nullable BlockPos getLinkPos() {
        return linkPos;
    }

    public void setLinkPos(@Nullable BlockPos linkPos) {
        this.linkPos = linkPos;
        setChanged();
        if(this.level != null && !this.level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, PorterBlockEntity porter) {
        if (porter.linkPos == null) {
            porter.charge.clear();
            return;
        }

        AABB aabb = new AABB(pos.getX() + 0.1, pos.getY() + 0.9, pos.getZ() + 0.1, pos.getX() + 0.9, pos.getY() + 1.25, pos.getZ() + 0.9);

        List<ServerPlayer> players = level.getEntitiesOfClass(ServerPlayer.class, aabb);
        Set<UUID> active = new HashSet<>(players.size());

        BlockPos above1 = porter.linkPos.above();
        BlockPos above2 = porter.linkPos.above(2);

        boolean safe = !level.getBlockState(above1).blocksMotion() && !level.getBlockState(above2).blocksMotion();

        for (ServerPlayer player : players) {
            active.add(player.getUUID());

            if (porter.teleported.contains(player.getUUID())) {
                continue;
            }

            int ticks = porter.charge.getOrDefault(player.getUUID(), 0) + 1;

            if (safe) {
                if (ticks >= 200) {
                    porter.charge.remove(player.getUUID());
                    porter.teleported.add(player.getUUID());

                    if (level.getBlockEntity(porter.linkPos) instanceof PorterBlockEntity destination) {
                        destination.charge.remove(player.getUUID());
                        destination.teleported.add(player.getUUID());
                    }

                    player.teleportTo(porter.linkPos.getX() + 0.5, porter.linkPos.getY() + 1.0, porter.linkPos.getZ() + 0.5);

                    player.connection.send(new ClientboundSetEntityMotionPacket(player));

                    level.playSound(null, pos, ModSounds.PORTER_TELEPORT, SoundSource.BLOCKS, 0.4f, 0.7f);
                    level.playSound(null, porter.linkPos, ModSounds.PORTER_TELEPORT, SoundSource.BLOCKS, 0.4f, 0.7f);

                }
                else {
                    if(ticks == 15) {
                        level.playSound(null, pos, ModSounds.PORTER_CHARGE, SoundSource.BLOCKS, 0.8f, 0.7f);
                    }
                    if (ticks > 60 && ticks % 20 == 0) {
                        ((ServerLevel) level).sendParticles(ModParticleTypes.TELEPORT_RING, player.getX(), player.getY() + 0.1, player.getZ(), 1, 0.0, 0.0, 0.0, 0.0);
                    }
                    porter.charge.put(player.getUUID(), ticks);
                }
            }
            else {
                player.sendSystemMessage(Component.translatable("block.smorgasbord.porter.obstructed").withStyle(ChatFormatting.RED), true);
            }
        }

        porter.teleported.removeIf(uuid -> !active.contains(uuid));
        porter.charge.keySet().removeIf(uuid -> !active.contains(uuid));
    }

    @Override
    protected void saveAdditional(ValueOutput valueOutput) {
        super.saveAdditional(valueOutput);
        if(linkPos != null) {
            valueOutput.putIntArray("LinkPos", new int[]{linkPos.getX(), linkPos.getY(), linkPos.getZ()});
        }
    }

    @Override
    protected void loadAdditional(ValueInput valueInput) {
        super.loadAdditional(valueInput);
        if(valueInput.contains("LinkPos")) {
            Optional<int[]> pos = valueInput.getIntArray("LinkPos");
            if(pos.get().length == 3) {
                linkPos = new BlockPos(pos.get()[0], pos.get()[1], pos.get()[2]);
                return;
            }
        }
        linkPos = null;
    }

    @Override
    public void preRemoveSideEffects(BlockPos blockPos, BlockState blockState) {
        super.preRemoveSideEffects(blockPos, blockState);
        if (this.level != null && !this.level.isClientSide() && this.linkPos != null) {
            if (this.level.getBlockEntity(this.linkPos) instanceof PorterBlockEntity partner) {
                if (blockPos.equals(partner.getLinkPos())) {
                    partner.setLinkPos(null);
                    level.setBlock(linkPos, level.getBlockState(linkPos).setValue(BlockStateProperties.LIT, false), Block.UPDATE_ALL);
                    level.playSound(null, linkPos, ModSounds.PORTER_UNLINK, SoundSource.BLOCKS);
                }
            }
        }
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider provider) {
        return saveWithoutMetadata(provider);
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
