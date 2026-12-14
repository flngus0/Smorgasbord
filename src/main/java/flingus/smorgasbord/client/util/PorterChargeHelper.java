package flingus.smorgasbord.client.util;

import flingus.smorgasbord.block.PorterBlock;
import flingus.smorgasbord.block.entity.PorterBlockEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

@Environment(EnvType.CLIENT)
public class PorterChargeHelper {
    private static int chargeTicks = 0;
    private static int prevCharge = 0;
    private static boolean triggered = false;

    public static void tickClient(Player player) {
        if (player == null || player.level() == null || !player.level().isClientSide() || player.isSpectator()) {
            reset();
            return;
        }

        if (!isStandingOnLinkedPorter(player)) {
            reset();
            return;
        }

        if (triggered) {
            return;
        }

        prevCharge = chargeTicks;
        chargeTicks = Math.min(chargeTicks + 1, 200);

        if (chargeTicks == 200) {
            triggered = true;
            chargeTicks = 0;
            prevCharge = 0;
        }
    }

    public static void reset() {
        chargeTicks = 0;
        prevCharge = 0;
        triggered = false;
    }

    public static float getChargeProgress(Player player) {
        if (player == null || player.level() == null || player.isSpectator() || !player.level().isClientSide()) {
            return 0.0f;
        }

        if (!isStandingOnLinkedPorter(player)) {
            return 0.0f;
        }

        if (chargeTicks <= 0 && prevCharge <= 0) {
            return 0.0f;
        }

        float partialTick = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(true);
        float interpolated = Mth.lerp(partialTick, prevCharge, chargeTicks);
        return Mth.clamp(interpolated / 200, 0.0f, 1.0f);
    }

    private static boolean isStandingOnLinkedPorter(Player player) {
        AABB box = player.getBoundingBox().inflate(-0.1, 0.0, -0.1);
        int minX = Mth.floor(box.minX);
        int maxX = Mth.floor(box.maxX);
        int minZ = Mth.floor(box.minZ);
        int maxZ = Mth.floor(box.maxZ);
        int y = Mth.floor(player.getY() - 0.1);

        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                pos.set(x, y, z);
                BlockState state = player.level().getBlockState(pos);

                if (state.getBlock() instanceof PorterBlock && state.getValue(PorterBlock.LIT)) {
                    if (player.level().getBlockEntity(pos) instanceof PorterBlockEntity porter && porter.getLinkPos() != null) {
                        BlockPos above1 = porter.getLinkPos().above();
                        BlockPos above2 = porter.getLinkPos().above(2);

                        return !player.level().getBlockState(above1).blocksMotion() && !player.level().getBlockState(above2).blocksMotion();
                    }
                }
            }
        }

        return false;
    }
}