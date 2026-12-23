package flingus.smorgasbord.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.redstone.ExperimentalRedstoneUtils;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

public class ServiceBellBlock extends Block {
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    public static final IntegerProperty POWER = BlockStateProperties.POWER;

    public static final Map<BlockPos, UUID> RINGUS = new WeakHashMap<>();

    private final SoundEvent soundEvent;
    private final float pitch;

    public ServiceBellBlock(Properties properties, SoundEvent soundEvent, float pitch) {
        super(properties);
        this.soundEvent = soundEvent;
        this.pitch = pitch;

        registerDefaultState(stateDefinition.any().setValue(POWERED, false).setValue(POWER, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(POWERED, POWER);
    }

    @Override
    protected VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return Shapes.or(column(10, 0, 2), column(8, 2, 7));
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }
        return useWithoutItem(blockState, level, blockPos, player, blockHitResult);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState blockState, Level level, BlockPos blockPos, Player player, BlockHitResult blockHitResult) {
        if (!level.isClientSide()) {
            level.playSound(null, blockPos, soundEvent, SoundSource.BLOCKS, 1.0f, pitch);
            level.gameEvent(player, GameEvent.BLOCK_ACTIVATE, blockPos);

            if (level instanceof ServerLevel && player instanceof ServerPlayer serverPlayer) {
                RINGUS.put(blockPos.immutable(), serverPlayer.getUUID());
            }

            int nextPower = blockState.getValue(POWERED) ? Math.min(15, blockState.getValue(POWER) + 1) : 1;

            BlockState nextState = blockState.setValue(POWERED, true).setValue(POWER, nextPower);

            level.setBlock(blockPos, nextState, Block.UPDATE_ALL);
            level.scheduleTick(blockPos, this, 10);
            updateNeighbours(level, blockPos);

            return InteractionResult.SUCCESS_SERVER;
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public boolean isSignalSource(BlockState blockState) {
        return true;
    }

    @Override
    public int getSignal(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, Direction direction) {
        return blockState.getValue(POWERED) ? blockState.getValue(POWER) : 0;
    }

    @Override
    protected int getDirectSignal(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, Direction direction) {
        return blockState.getValue(POWERED) && direction == Direction.UP ? blockState.getValue(POWER) : 0;
    }

    @Override
    public void tick(BlockState blockState, ServerLevel level, BlockPos blockPos, RandomSource random) {
        int power = blockState.getValue(POWER);
        if (power > 1) {
            BlockState nextState = blockState.setValue(POWERED, true).setValue(POWER, power - 1);

            level.setBlock(blockPos, nextState, Block.UPDATE_ALL);
            level.scheduleTick(blockPos, this, 5);

            updateNeighbours(level, blockPos);
        }
        else if (power == 1 || blockState.getValue(POWERED)) {
            BlockState resetState = blockState.setValue(POWERED, false).setValue(POWER, 0);
            level.setBlock(blockPos, resetState, Block.UPDATE_ALL);
            RINGUS.remove(blockPos);

            updateNeighbours(level, blockPos);
        }
    }

    @Override
    protected void affectNeighborsAfterRemoval(BlockState state, ServerLevel level, BlockPos pos, boolean movedByPiston) {
        RINGUS.remove(pos);
        super.affectNeighborsAfterRemoval(state, level, pos, movedByPiston);
    }

    @Override
    protected void neighborChanged(BlockState blockState, Level level, BlockPos blockPos, Block block, @Nullable Orientation orientation, boolean bl) {
        if (level.isClientSide()) {
            return;
        }

        if (blockState.getValue(POWERED)) {
            return;
        }

        boolean hasSignal = level.hasNeighborSignal(blockPos);
        if (hasSignal && !level.getBlockTicks().hasScheduledTick(blockPos, this)) {
            level.playSound(null, blockPos, soundEvent, SoundSource.BLOCKS, 1.0f, pitch);
            level.gameEvent(null, GameEvent.BLOCK_ACTIVATE, blockPos);

            level.scheduleTick(blockPos, this, 4);
        }
    }

    private void updateNeighbours(Level level, BlockPos pos) {
        Orientation orientation = ExperimentalRedstoneUtils.initialOrientation(level, Direction.DOWN, Direction.UP);
        level.updateNeighborsAt(pos, this, orientation);
        level.updateNeighborsAt(pos.below(), this, orientation);
    }
}