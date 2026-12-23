package flingus.smorgasbord.block.entity;

import flingus.smorgasbord.index.ModBlockEntities;
import flingus.smorgasbord.index.ModEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

import java.util.List;

public class RadiatedBlockEntity extends BlockEntity {
    public RadiatedBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModBlockEntities.RADIATED, blockPos, blockState);
    }

    public static void serverTick(Level level, BlockPos blockPos, BlockState blockState, RadiatedBlockEntity blockEntity) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }

        if (serverLevel.getGameTime() % 20 != 0) {
            return;
        }

        AABB box = new AABB(blockPos).inflate(2);
        List<LivingEntity> entities = serverLevel.getEntitiesOfClass(LivingEntity.class, box, entity -> entity.isAlive() && !entity.isSpectator());

        for (LivingEntity entity : entities) {
            entity.addEffect(new MobEffectInstance(ModEffects.IRRADIATED, 200, 0, false, true, true));
        }

    }
}
