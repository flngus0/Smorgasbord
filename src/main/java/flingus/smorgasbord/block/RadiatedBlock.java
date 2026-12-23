package flingus.smorgasbord.block;

import com.mojang.serialization.MapCodec;
import flingus.smorgasbord.block.entity.ExtractinatorBlockEntity;
import flingus.smorgasbord.block.entity.RadiatedBlockEntity;
import flingus.smorgasbord.index.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public class RadiatedBlock extends BaseEntityBlock {
    public static final MapCodec<RadiatedBlock> CODEC = simpleCodec(RadiatedBlock::new);

    public RadiatedBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new RadiatedBlockEntity(blockPos, blockState);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> blockEntityType) {
        if (level.isClientSide()) {
            return null;
        }

        return createTickerHelper(blockEntityType, ModBlockEntities.RADIATED, RadiatedBlockEntity::serverTick);
    }
}
