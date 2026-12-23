package flingus.smorgasbord.item;

import flingus.smorgasbord.cca.entity.PlayerComponent;
import flingus.smorgasbord.index.ModEntities;
import flingus.smorgasbord.util.AstralProjectionUtil;
import flingus.smorgasbord.util.TrinketsCompatUtil;
import moriyashiine.strawberrylib.api.module.SLibUtils;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.decoration.Mannequin;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.Level;

import java.util.UUID;

public class MirrorItem extends Item {
    private static final UUID TINEA_UUID = UUID.fromString("0ec5dee7-d32a-44db-9b9d-c03b05459c65");
    private static final Component TINEA_LOCKET_NAME = Component.translatable("item.astral.locket_of_tinea");

    public MirrorItem(Properties properties) {
        super(properties);
    }

    @Override
    public int getUseDuration(ItemStack itemStack, LivingEntity livingEntity) {
        return 72000;
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack itemStack) {
        return ItemUseAnimation.BLOCK;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand interactionHand) {
        player.startUsingItem(interactionHand);
        return InteractionResult.CONSUME;
    }

    @Override
    public boolean releaseUsing(ItemStack itemStack, Level level, LivingEntity livingEntity, int remainingTime) {
        if (livingEntity instanceof ServerPlayer player) {
            int timeHeld = this.getUseDuration(itemStack, livingEntity) - remainingTime;
            if (timeHeld < 10) {
                return false;
            }

            if (level instanceof ServerLevel serverLevel) {
                PlayerComponent data = PlayerComponent.KEY.get(player);

                if (data.isAstralProjecting()) {
                    if (data.getBodyMannequinUuid() != null && serverLevel.getEntity(data.getBodyMannequinUuid()) instanceof Mannequin mannequin) {
                        AstralProjectionUtil.handleMannequinHit(serverLevel, mannequin);
                    }
                    else {
                        AstralProjectionUtil.exitProjection(serverLevel, player, false);
                    }
                    return true;
                }

                Mannequin mannequin = EntityType.MANNEQUIN.create(serverLevel, EntitySpawnReason.COMMAND);
                if (mannequin != null) {
                    mannequin.snapTo(player.getX(), player.getY(), player.getZ(), player.getYRot(), player.getXRot());
                    mannequin.setYHeadRot(player.getYHeadRot());
                    mannequin.setProfile(ResolvableProfile.createResolved(player.getGameProfile()));
                    mannequin.setCustomName(player.getDisplayName());
                    mannequin.setCustomNameVisible(true);
                    mannequin.setHideDescription(true);

                    mannequin.setPose(player.getPose());

                    if(mannequin.getPose() == Pose.CROUCHING) {
                        mannequin.setShiftKeyDown(true);
                    }

                    Entity vehicle = mannequin.getVehicle();
                    if (vehicle != null && vehicle.isAlive()) {
                        mannequin.rideTick();

                        var seatPos = vehicle.getPassengerRidingPosition(mannequin);
                        mannequin.setPos(seatPos.x, seatPos.y, seatPos.z);
                        mannequin.setYRot(vehicle.getYRot());
                    }

                    mannequin.setItemSlot(EquipmentSlot.MAINHAND, player.getMainHandItem().copy());
                    mannequin.setItemSlot(EquipmentSlot.OFFHAND, player.getOffhandItem().copy());
                    mannequin.setItemSlot(EquipmentSlot.HEAD, player.getItemBySlot(EquipmentSlot.HEAD).copy());
                    mannequin.setItemSlot(EquipmentSlot.CHEST, player.getItemBySlot(EquipmentSlot.CHEST).copy());
                    mannequin.setItemSlot(EquipmentSlot.LEGS, player.getItemBySlot(EquipmentSlot.LEGS).copy());
                    mannequin.setItemSlot(EquipmentSlot.FEET, player.getItemBySlot(EquipmentSlot.FEET).copy());

                    if (FabricLoader.getInstance().isModLoaded("trinkets")) {
                        TrinketsCompatUtil.copyTrinkets(player, mannequin);
                    }

                    serverLevel.addFreshEntity(mannequin);
                    AstralProjectionUtil.allowChunkLoad(serverLevel, mannequin, true);

                    if (vehicle != null && vehicle.isAlive()) {
                        mannequin.startRiding(vehicle, true, true);
                    }

                    data.startAstralProjection(mannequin.getUUID(), player.getAbilities().getFlyingSpeed());

                    SLibUtils.playAnchoredSound(player, SoundEvents.ILLUSIONER_CAST_SPELL);
                    SLibUtils.addModelReplacementType(player, ModEntities.MOTH);

                    player.teleportTo(player.getX(), player.getY() + 1.5, player.getZ());
                    player.getAbilities().mayfly = true;
                    player.getAbilities().flying = true;
                    player.getAbilities().setFlyingSpeed(0.03F);

                    player.onUpdateAbilities();
                }
            }
            return true;
        }
        return false;
    }
}