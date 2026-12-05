package flingus.smorgasbord.entity.ai.goal;

import flingus.smorgasbord.entity.MothEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class MothSeekLightGoal extends Goal {
    private final MothEntity moth;
    private final int radius;
    private final double speedModifier;
    private final int minLightLevel;

    @Nullable
    private BlockPos lightPos;

    @Nullable
    private BlockPos hoverTarget;
    private int cooldown;
    private int stayTicks;

    public MothSeekLightGoal(MothEntity moth, int radius, double speedModifier, int minLightLevel) {
        this.moth = moth;
        this.radius = radius;
        this.speedModifier = speedModifier;
        this.minLightLevel = minLightLevel;
        this.setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        if (this.moth.isOrderedToSit()) {
            return false;
        }
        if (this.cooldown > 0) {
            this.cooldown--;
            return false;
        }
        if (this.moth.getRandom().nextInt(10) != 0) {
            return false;
        }

        BlockPos lightPos = this.findLight();
        if (lightPos == null) {
            this.cooldown = 40;
            return false;
        }

        this.lightPos = lightPos;
        this.hoverTarget = this.findIdlePos(lightPos);
        this.stayTicks = 200 + this.moth.getRandom().nextInt(160);
        return this.hoverTarget != null;
    }

    @Override
    public boolean canContinueToUse() {
        if (this.lightPos == null || this.moth.isOrderedToSit() || this.stayTicks <= 0) {
            return false;
        }

        return this.moth.level().getBlockState(this.lightPos).getLightEmission() >= this.minLightLevel;
    }

    @Override
    public void start() {
        this.navigateToHoverTarget();
    }

    @Override
    public void tick() {
        this.stayTicks--;
        if (this.lightPos == null) {
            return;
        }

        boolean reachedSpot = this.hoverTarget == null || this.moth.distanceToSqr(Vec3.atCenterOf(this.hoverTarget)) <= 1.5;

        if (reachedSpot || this.moth.getNavigation().isDone()) {
            this.hoverTarget = this.findIdlePos(this.lightPos);
            this.navigateToHoverTarget();
        }
    }

    @Override
    public void stop() {
        this.lightPos = null;
        this.hoverTarget = null;
        this.cooldown = 40;
        this.stayTicks = 0;
    }

    private void navigateToHoverTarget() {
        if (this.hoverTarget != null) {
            this.moth.getNavigation().moveTo(
                    this.hoverTarget.getX() + 0.5,
                    this.hoverTarget.getY() + 0.5,
                    this.hoverTarget.getZ() + 0.5,
                    this.speedModifier
            );
        }
    }

    @Nullable
    private BlockPos findLight() {
        Level level = this.moth.level();
        BlockPos origin = this.moth.blockPosition();

        BlockPos bestPos = null;
        int highestEmission = this.minLightLevel - 1;

        for (BlockPos pos : BlockPos.betweenClosed(origin.offset(-this.radius, -4, -this.radius), origin.offset(this.radius, 6, this.radius))) {
            int emission = level.getBlockState(pos).getLightEmission();
            if (emission > highestEmission) {
                highestEmission = emission;
                bestPos = pos.immutable();
            }
        }

        return bestPos;
    }

    @Nullable
    private BlockPos findIdlePos(BlockPos center) {
        Level level = this.moth.level();
        for (int attempt = 0; attempt < 8; attempt++) {
            int dx = this.moth.getRandom().nextInt(4) - 1;
            int dy = this.moth.getRandom().nextInt(3);
            int dz = this.moth.getRandom().nextInt(4) - 1;

            if (dx == 0 && dy == 0 && dz == 0) {
                dy = 1;
            }

            BlockPos candidate = center.offset(dx, dy, dz);
            if (level.getBlockState(candidate).isAir()) {
                return candidate;
            }
        }
        return level.getBlockState(center.above()).isAir() ? center.above() : null;
    }
}