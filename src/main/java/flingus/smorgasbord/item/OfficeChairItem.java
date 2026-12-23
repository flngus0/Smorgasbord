package flingus.smorgasbord.item;

import flingus.smorgasbord.entity.OfficeChairEntity;
import flingus.smorgasbord.index.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

public class OfficeChairItem extends Item {
    public OfficeChairItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext useOnContext) {
        Direction direction = useOnContext.getClickedFace();
        if (direction == Direction.DOWN) {
            return InteractionResult.FAIL;
        }
        else {
            Level level = useOnContext.getLevel();
            BlockPlaceContext blockPlaceContext = new BlockPlaceContext(useOnContext);
            BlockPos blockPos = blockPlaceContext.getClickedPos();
            ItemStack itemStack = useOnContext.getItemInHand();
            Vec3 bottomCenter = Vec3.atBottomCenterOf(blockPos);
            AABB bounds = ModEntities.OFFICE_CHAIR.getDimensions().makeBoundingBox(bottomCenter.x(), bottomCenter.y(), bottomCenter.z());

            if (level.noCollision(null, bounds) && level.getEntities(null, bounds).isEmpty()) {
                if (level instanceof ServerLevel serverLevel) {
                    Consumer<OfficeChairEntity> config = EntityType.createDefaultStackConfig(serverLevel, itemStack, useOnContext.getPlayer());
                    OfficeChairEntity chair = ModEntities.OFFICE_CHAIR.create(serverLevel, config, blockPos, EntitySpawnReason.SPAWN_ITEM_USE, true, true);
                    if (chair == null) {
                        return InteractionResult.FAIL;
                    }

                    float yaw = (float) Mth.floor((Mth.wrapDegrees(useOnContext.getRotation() - 180.0F) + 22.5F) / 45.0F) * 45.0F;

                    chair.snapTo(chair.getX(), chair.getY(), chair.getZ(), yaw, 0.0F);
                    chair.setYBodyRot(yaw);
                    chair.setYHeadRot(yaw);
                    chair.prevYaw = yaw;
                    chair.yaw = yaw;

                    serverLevel.addFreshEntityWithPassengers(chair);
                    level.playSound(null, chair.getX(), chair.getY(), chair.getZ(), SoundEvents.WOOL_PLACE, SoundSource.BLOCKS, 0.75F, 0.8F);
                    chair.gameEvent(GameEvent.ENTITY_PLACE, useOnContext.getPlayer());
                }

                itemStack.shrink(1);
                return InteractionResult.SUCCESS;
            }
            else {
                return InteractionResult.FAIL;
            }
        }
    }
}
