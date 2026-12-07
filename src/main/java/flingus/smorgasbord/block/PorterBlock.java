package flingus.smorgasbord.block;

import flingus.smorgasbord.block.entity.PorterBlockEntity;
import flingus.smorgasbord.index.ModBlockEntities;
import flingus.smorgasbord.index.ModCriteria;
import flingus.smorgasbord.index.ModDataComponentTypes;
import flingus.smorgasbord.index.ModSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.LodestoneTracker;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class PorterBlock extends Block implements EntityBlock {
    public static final BooleanProperty LIT = BlockStateProperties.LIT;

    public PorterBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(LIT, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LIT);
    }

    public InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos clickedPos, Player player, InteractionHand hand, BlockHitResult hit) {
        if(level.getBlockEntity(clickedPos) instanceof PorterBlockEntity porterBlockEntity && porterBlockEntity.getLinkPos() != null) {
            return InteractionResult.TRY_WITH_EMPTY_HAND;
        }

        if (!stack.is(Items.COMPASS)) {
            return InteractionResult.TRY_WITH_EMPTY_HAND;
        }

        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        GlobalPos firstPos = stack.get(ModDataComponentTypes.LINK_SOURCE);

        if (firstPos == null) {
            stack.set(ModDataComponentTypes.LINK_SOURCE, GlobalPos.of(level.dimension(), clickedPos));
            stack.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);

            stack.set(DataComponents.ITEM_NAME, Component.translatable("item.smorgasbord.linking_compass"));
            stack.set(DataComponents.LODESTONE_TRACKER, new LodestoneTracker(Optional.of(GlobalPos.of(level.dimension(), clickedPos)), false));

            level.playSound(null, clickedPos, ModSounds.PORTER_LINK, SoundSource.BLOCKS, 1.0f, 0.45f);
            return InteractionResult.SUCCESS;
        }

        BlockPos posA = firstPos.pos();

        if (posA.equals(clickedPos) || !firstPos.dimension().equals(level.dimension())) {
            stack.remove(ModDataComponentTypes.LINK_SOURCE);
            stack.remove(DataComponents.ENCHANTMENT_GLINT_OVERRIDE);
            stack.remove(DataComponents.LODESTONE_TRACKER);
            stack.set(DataComponents.ITEM_NAME, Items.COMPASS.getName());

            level.playSound(null, clickedPos, ModSounds.PORTER_LINK, SoundSource.BLOCKS, 1.0f, 0.25f);
            return InteractionResult.PASS;
        }

        double maxDistance = 350;
        double maxDistSq = maxDistance * maxDistance;

        if (posA.distSqr(clickedPos) > maxDistSq) {
            player.displayClientMessage(Component.translatable("item.smorgasbord.linking_compass.too_far").withStyle(ChatFormatting.RED), true);
            return InteractionResult.TRY_WITH_EMPTY_HAND;
        }

        if (level.getBlockEntity(posA) instanceof PorterBlockEntity porterA && level.getBlockEntity(clickedPos) instanceof PorterBlockEntity porterB) {
            porterA.setLinkPos(clickedPos);
            porterB.setLinkPos(posA);
            porterA.setChanged();
            porterB.setChanged();

            stack.remove(ModDataComponentTypes.LINK_SOURCE);
            stack.remove(DataComponents.ENCHANTMENT_GLINT_OVERRIDE);
            stack.remove(DataComponents.LODESTONE_TRACKER);
            stack.set(DataComponents.ITEM_NAME, Items.COMPASS.getName());

            level.setBlock(posA, level.getBlockState(posA).setValue(BlockStateProperties.LIT, true), Block.UPDATE_ALL);
            level.setBlock(clickedPos, level.getBlockState(clickedPos).setValue(BlockStateProperties.LIT, true), Block.UPDATE_ALL);

            level.playSound(null, clickedPos, ModSounds.PORTER_LINK, SoundSource.BLOCKS, 1.0f, 1.0f);

            ModCriteria.PORTER_LINK.trigger((ServerPlayer) player);
        }

        return InteractionResult.SUCCESS;
    }

    public BlockPos getTargetPos(Level level, BlockPos blockPos) {
        if (level.getBlockEntity(blockPos) instanceof PorterBlockEntity porterBlockEntity) {
            return porterBlockEntity.getLinkPos();
        }
        return null;
    }

    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide()) return null;
        return type == ModBlockEntities.PORTER ? (chudLevel, blockPos, blockState, blockEntity) -> PorterBlockEntity.serverTick(chudLevel, blockPos, blockState, (PorterBlockEntity) blockEntity) : null;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new PorterBlockEntity(blockPos, blockState);
    }
}
