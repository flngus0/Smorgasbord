package flingus.smorgasbord.entity.ai.goal;

import flingus.smorgasbord.entity.MothEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.AirAndWaterRandomPos;
import net.minecraft.world.entity.ai.util.HoverRandomPos;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class MothWanderGoal extends Goal {
    private final MothEntity moth;

    public MothWanderGoal(MothEntity moth) {
        this.moth = moth;
        this.setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        return this.moth.getNavigation().isDone() && this.moth.getRandom().nextInt(10) == 0;
    }

    @Override
    public boolean canContinueToUse() {
        return this.moth.getNavigation().isInProgress();
    }

    @Override
    public void start() {
        Vec3 pos = this.findPos();

        if (pos != null) {
            this.moth.getNavigation().moveTo(this.moth.getNavigation().createPath(BlockPos.containing(pos), 1), 1.0);
        }
    }

    @Nullable
    private Vec3 findPos() {
        Vec3 direction = this.moth.getViewVector(0.0F);

        Vec3 pos = HoverRandomPos.getPos(this.moth, 8, 7, direction.x, direction.z, (float) Math.PI / 2.0F, 3, 1);

        return pos != null ? pos : AirAndWaterRandomPos.getPos(this.moth, 8, 4, -2, direction.x, direction.z, (float) Math.PI / 2.0F);
    }
}