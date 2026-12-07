package flingus.smorgasbord.item;

import moriyashiine.strawberrylib.api.module.SLibUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.portal.TeleportTransition;

public class RecallPotionItem extends Item {
    public RecallPotionItem(Properties properties) {
        super(properties);
    }

    @Override
    public int getUseDuration(ItemStack itemStack, LivingEntity livingEntity) {
        return 30;
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack itemStack) {
        return ItemUseAnimation.DRINK;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand interactionHand) {
        player.startUsingItem(interactionHand);
        return InteractionResult.CONSUME;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack itemStack, Level level, LivingEntity livingEntity) {
        if (livingEntity instanceof ServerPlayer player && level instanceof ServerLevel serverLevel) {
            var respawn = player.getRespawnConfig() != null ? player.getRespawnConfig().respawnData() : null;
            ServerLevel targetLevel = respawn != null ? serverLevel.getServer().getLevel(respawn.dimension()) : null;

            if (targetLevel == null) {
                targetLevel = serverLevel.getServer().overworld();
            }

            BlockPos pos = respawn != null && respawn.pos() != null ? respawn.pos() : targetLevel.getRespawnData().pos();

            var respawnPosition = player.findRespawnPositionAndUseSpawnBlock(false, TeleportTransition.DO_NOTHING);

            player.teleport(new TeleportTransition(
                    targetLevel,
                    respawnPosition.position(),
                    player.getDeltaMovement(),
                    player.getYRot(),
                    player.getXRot(),
                    TeleportTransition.DO_NOTHING
            ));
            itemStack.consume(1, player);

            SLibUtils.playAnchoredSound(player, SoundEvents.PLAYER_TELEPORT);
        }

        return itemStack;
    }
}