package flingus.smorgasbord.item;

import flingus.smorgasbord.cca.entity.PlayerComponent;
import flingus.smorgasbord.index.ModSounds;
import flingus.smorgasbord.util.AstralProjectionUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.*;

public class CrowbarItem extends Item {
    public CrowbarItem(Properties properties) {
        super(properties);
    }

    @Override
    public int getUseDuration(ItemStack itemStack, LivingEntity livingEntity) {
        return 72000;
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack itemStack) {
        return ItemUseAnimation.BOW;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand interactionHand) {
        player.startUsingItem(interactionHand);
        return InteractionResult.CONSUME;
    }

    @Override
    public boolean useOnRelease(ItemStack itemStack) {
        return true;
    }

    @Override
    public boolean releaseUsing(ItemStack stack, Level level, LivingEntity entity, int timeLeft) {
        if (!(entity instanceof Player player)) {
            return false;
        }

        int heldTicks = this.getUseDuration(stack, entity) - timeLeft;
        if (heldTicks < 20) {
            return false;
        }

        if (!level.isClientSide()) {
            HitResult hit = player.pick(player.getAttribute(Attributes.BLOCK_INTERACTION_RANGE).getValue(), 0.0F, false);
            if (hit instanceof BlockHitResult blockHit && hit.getType() == HitResult.Type.BLOCK) {
                BlockPos pos = blockHit.getBlockPos();
                BlockState state = level.getBlockState(pos);
                level.playSound(null, pos, ModSounds.CROWBAR_HIT, SoundSource.PLAYERS, 1, 0.9f);

                if (state.getBlock() instanceof DoorBlock doorBlock && doorBlock.type() == BlockSetType.IRON) {
                    boolean open = !state.getValue(DoorBlock.OPEN);
                    level.setBlock(pos, state.setValue(DoorBlock.OPEN, open), Block.UPDATE_ALL_IMMEDIATE);
                    level.gameEvent(player, open ? GameEvent.BLOCK_OPEN : GameEvent.BLOCK_CLOSE, pos);
                    level.playSound(null, pos, open ? doorBlock.type().doorOpen() : doorBlock.type().doorClose(), SoundSource.BLOCKS, 1.0F, level.getRandom().nextFloat() * 0.1F + 0.9F);

                    boolean isProjecting = PlayerComponent.KEY.get(player).isAstralProjecting();
                    if (!isProjecting) {
                        stack.hurtAndBreak(1, player, player.getEquipmentSlotForItem(stack));
                    }
                }
                else if (state.getBlock() instanceof TrapDoorBlock trapDoorBlock && trapDoorBlock.type == BlockSetType.IRON) {
                    boolean open = !state.getValue(TrapDoorBlock.OPEN);
                    level.setBlock(pos, state.setValue(TrapDoorBlock.OPEN, open), Block.UPDATE_ALL_IMMEDIATE);
                    level.gameEvent(player, open ? GameEvent.BLOCK_OPEN : GameEvent.BLOCK_CLOSE, pos);
                    level.playSound(null, pos, open ? trapDoorBlock.type.trapdoorOpen() : trapDoorBlock.type.trapdoorClose(), SoundSource.BLOCKS, 1, level.getRandom().nextFloat() * 0.1f + 0.9f);

                    boolean isProjecting = PlayerComponent.KEY.get(player).isAstralProjecting();
                    if (!isProjecting) {
                        stack.hurtAndBreak(1, player, player.getEquipmentSlotForItem(stack));
                    }
                }
            }
        }

        if (!level.isClientSide()) {
            EntityHitResult hitResult = findTargetEntity(player, player.getAttribute(Attributes.ENTITY_INTERACTION_RANGE).getValue());
            if (hitResult != null && hitResult.getEntity() instanceof LivingEntity target) {
                boolean isProjecting = PlayerComponent.KEY.get(player).isAstralProjecting();
                DamageSource source = level.damageSources().playerAttack(player);
                int prevInvuln = target.invulnerableTime;

                if (!isProjecting) {
                    target.hurt(source, 10);
                }

                boolean hitLanded = isProjecting || target.invulnerableTime > prevInvuln || target.isDeadOrDying();
                if (hitLanded) {
                    double dx = player.getX() - target.getX();
                    double dz = player.getZ() - target.getZ();
                    target.knockback(2.2, dx, dz);
                    target.push(player.getHeadLookAngle());
                    target.hurtMarked = true;

                    if (!isProjecting) {
                        stack.hurtAndBreak(1, player, player.getEquipmentSlotForItem(stack));
                    }

                    level.playSound(null, target.blockPosition(), SoundEvents.PLAYER_ATTACK_KNOCKBACK, SoundSource.PLAYERS, 1, 0.85f);
                    level.playSound(null, target.blockPosition(), ModSounds.CROWBAR_HIT, SoundSource.PLAYERS, 1, 0.85f);
                }
            }
        }

        player.swing(player.getUsedItemHand(), false);

        if(!player.isCreative()) player.getCooldowns().addCooldown(stack, 60);
        return true;
    }

    private static EntityHitResult findTargetEntity(Player player, double reach) {
        Vec3 eyePos = player.getEyePosition();
        Vec3 lookVec = player.getLookAngle();
        Vec3 endPos = eyePos.add(lookVec.scale(reach));

        AABB searchBox = player.getBoundingBox()
                .expandTowards(lookVec.scale(reach))
                .inflate(1.0D, 1.0D, 1.0D);

        return ProjectileUtil.getEntityHitResult(
                player,
                eyePos,
                endPos,
                searchBox,
                candidate -> !candidate.isSpectator() && candidate.isPickable() && candidate instanceof LivingEntity,
                reach * reach
        );
    }
}