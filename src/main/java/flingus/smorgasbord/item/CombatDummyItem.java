package flingus.smorgasbord.item;

import flingus.smorgasbord.entity.CombatDummyEntity;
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

public class CombatDummyItem extends Item {
    public CombatDummyItem(Item.Properties properties) {
        super(properties);
    }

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
            AABB bounds = ModEntities.COMBAT_DUMMY.getDimensions().makeBoundingBox(bottomCenter.x(), bottomCenter.y(), bottomCenter.z());

            if (level.noCollision(null, bounds) && level.getEntities(null, bounds).isEmpty()) {
                if (level instanceof ServerLevel serverLevel) {
                    Consumer<CombatDummyEntity> config = EntityType.createDefaultStackConfig(serverLevel, itemStack, useOnContext.getPlayer());
                    CombatDummyEntity dummy = ModEntities.COMBAT_DUMMY.create(serverLevel, config, blockPos, EntitySpawnReason.SPAWN_ITEM_USE, true, true);
                    if (dummy == null) {
                        return InteractionResult.FAIL;
                    }

                    float yaw = (float) Mth.floor((Mth.wrapDegrees(useOnContext.getRotation() - 180.0F) + 22.5F) / 45.0F) * 45.0F;
                    dummy.snapTo(dummy.getX(), dummy.getY(), dummy.getZ(), yaw, 0.0F);
                    dummy.setYBodyRot(yaw);
                    dummy.setYHeadRot(yaw);
                    dummy.yBodyRotO = yaw;
                    dummy.yHeadRotO = yaw;

                    serverLevel.addFreshEntityWithPassengers(dummy);
                    level.playSound(null, dummy.getX(), dummy.getY(), dummy.getZ(), SoundEvents.ARMOR_STAND_PLACE, SoundSource.BLOCKS, 0.75F, 0.8F);
                    dummy.gameEvent(GameEvent.ENTITY_PLACE, useOnContext.getPlayer());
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
