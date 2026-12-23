package flingus.smorgasbord.util;

import flingus.smorgasbord.cca.entity.PlayerComponent;
import flingus.smorgasbord.index.ModEntities;
import flingus.smorgasbord.index.ModItems;
import flingus.smorgasbord.index.ModTags;
import moriyashiine.strawberrylib.api.module.SLibUtils;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.player.*;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.Mannequin;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public final class AstralProjectionUtil {
    private AstralProjectionUtil() {}

    public static @Nullable ServerPlayer findOwner(ServerLevel level, UUID mannequinUuid) {
        MinecraftServer server = level.getServer();
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            PlayerComponent data = PlayerComponent.KEY.get(player);
            if (data.isAstralProjecting() && mannequinUuid.equals(data.getBodyMannequinUuid())) {
                return player;
            }
        }
        return null;
    }

    public static void allowChunkLoad(ServerLevel level, Entity body, boolean forced) {
        ChunkPos chunkPos = body.chunkPosition();
        level.getChunkSource().updateChunkForced(chunkPos, forced);
    }

    public static void handleMannequinHit(ServerLevel level, Mannequin mannequin) {
        handleMannequinHit(level, mannequin, level.damageSources().generic(), 0f);
    }

    public static void handleMannequinHit(ServerLevel level, Mannequin mannequin, @Nullable DamageSource source, float amount) {
        if (!mannequin.isAlive() || mannequin.isRemoved()) {
            return;
        }

        ServerPlayer owner = findOwner(level, mannequin.getUUID());

        allowChunkLoad(level, mannequin, false);

        if (owner != null) {
            exitProjection(level, owner, true);

            if (amount > 0f && source != null) {
                owner.hurtServer(level, source, amount);
            }
        }
        mannequin.discard();
    }

    public static void exitProjection(ServerLevel level, ServerPlayer player, boolean applyGlowing) {
        PlayerComponent data = PlayerComponent.KEY.get(player);

        if (data.getBodyMannequinUuid() != null) {
            UUID bodyUuid = data.getBodyMannequinUuid();
            Entity body = null;
            ServerLevel bodyLevel = level;

            if (level.getServer() != null) {
                for (ServerLevel serverLevel : level.getServer().getAllLevels()) {
                    Entity found = serverLevel.getEntity(bodyUuid);

                    if (found != null) {
                        body = found;
                        bodyLevel = serverLevel;
                        break;
                    }
                }
            }

            if (body != null) {
                allowChunkLoad(bodyLevel, body, false);

                if (body.getVehicle() != null) {
                    player.startRiding(body.getVehicle(), true, true);
                }

                player.teleportTo(bodyLevel, body.getX(), body.getY(), body.getZ(), Set.of(), body.getYRot(), body.getXRot(), false);

                body.discard();
            }
        }

        player.getAbilities().setFlyingSpeed(data.getFlyingSpeed());
        data.stopAstralProjection();

        if (!player.isCreative()) {
            player.getAbilities().mayfly = false;
        }

        player.getAbilities().flying = false;
        player.onUpdateAbilities();

        SLibUtils.playAnchoredSound(player, SoundEvents.ILLUSIONER_MIRROR_MOVE);
        SLibUtils.removeModelReplacementType(player, ModEntities.MOTH);

        if (!player.isCreative()) {
            player.getCooldowns().addCooldown(ModItems.MIRROR_OF_SCYRING.getDefaultInstance(), 600);
            player.getCooldowns().addCooldown(ModItems.LOCKET_OF_TINEA.getDefaultInstance(), 600);
        }

        if (applyGlowing) {
            player.addEffect(new MobEffectInstance(MobEffects.GLOWING, 600, 0, false, true, true));
        }
    }

    public static void initEvents() {
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) -> {
            if (entity instanceof Mannequin mannequin && entity.level() instanceof ServerLevel serverLevel) {
                if (!mannequin.isAlive() || mannequin.isRemoved()) {
                    return false;
                }

                ServerPlayer owner = AstralProjectionUtil.findOwner(serverLevel, mannequin.getUUID());
                if (owner != null) {
                    if (source.getEntity() instanceof Player) {
                        AstralProjectionUtil.handleMannequinHit(serverLevel, mannequin, source, amount);
                    }
                }
                return false;
            }
            return true;
        });

        UseBlockCallback.EVENT.register((player, level, hand, hitResult) -> {
            if (PlayerComponent.KEY.get(player).isAstralProjecting() && !level.getBlockState(hitResult.getBlockPos()).is(ModTags.MOTH_INTERACTABLE)) {
                return InteractionResult.FAIL;
            }
            return InteractionResult.PASS;
        });

        AttackBlockCallback.EVENT.register((player, level, hand, pos, direction) -> {
            if (PlayerComponent.KEY.get(player).isAstralProjecting()) {
                return InteractionResult.FAIL;
            }
            return InteractionResult.PASS;
        });

        UseEntityCallback.EVENT.register((player, level, hand, entity, hitResult) -> {
            if (PlayerComponent.KEY.get(player).isAstralProjecting()) {
                return InteractionResult.FAIL;
            }
            return InteractionResult.PASS;
        });

        UseItemCallback.EVENT.register((player, level, interactionHand) -> {
            PlayerComponent data = PlayerComponent.KEY.get(player);
            if (!data.isAstralProjecting()) {
                return InteractionResult.PASS;
            }

            ItemStack stack = player.getItemInHand(interactionHand);
            if (stack.is(ModTags.MOTH_USABLE)) {
                return InteractionResult.PASS;
            }

            HitResult hit = player.pick(player.blockInteractionRange(), 0.0F, false);
            if (hit instanceof BlockHitResult blockHit && hit.getType() == HitResult.Type.BLOCK) {
                if (level.getBlockState(blockHit.getBlockPos()).is(ModTags.MOTH_INTERACTABLE)) {
                    return InteractionResult.PASS;
                }
            }

            return InteractionResult.FAIL;
        });

        ServerLivingEntityEvents.AFTER_DEATH.register((livingEntity, damageSource) -> {
            if(livingEntity instanceof ServerPlayer player && PlayerComponent.KEY.get(player).isAstralProjecting()) {
                AstralProjectionUtil.exitProjection(player.level(), player, true);
            }
        });

        ServerLivingEntityEvents.AFTER_DAMAGE.register((livingEntity, damageSource, v, v1, b) -> {
            if(livingEntity instanceof ServerPlayer player && PlayerComponent.KEY.get(player).isAstralProjecting() && damageSource.is(DamageTypes.PLAYER_ATTACK)) {
                AstralProjectionUtil.exitProjection(player.level(), player, true);
            }
        });

        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
            ServerPlayer player = handler.player;
            PlayerComponent component = PlayerComponent.KEY.get(player);

            if (!component.isAstralProjecting()) {
                return;
            }

            UUID bodyUuid = component.getBodyMannequinUuid();

            if (bodyUuid != null && player.level() instanceof ServerLevel serverLevel) {
                exitProjection(serverLevel, player, false);
            }
        });

        AttackEntityCallback.EVENT.register((player, level, hand, entity, hitResult) -> {
            PlayerComponent data = PlayerComponent.KEY.get(player);
            if (!data.isAstralProjecting()) {
                return InteractionResult.PASS;
            }

            if (entity instanceof Mannequin mannequin && Objects.equals(mannequin.getUUID(), data.getBodyMannequinUuid())) {
                return InteractionResult.PASS;
            }

            return InteractionResult.FAIL;
        });
    }
}