package flingus.smorgasbord.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import flingus.smorgasbord.Smorgasbord;
import flingus.smorgasbord.client.model.entity.OfficeChairModel;
import flingus.smorgasbord.client.render.state.OfficeChairRenderState;
import flingus.smorgasbord.entity.OfficeChairEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;

public class OfficeChairRenderer extends LivingEntityRenderer<OfficeChairEntity, OfficeChairRenderState, OfficeChairModel> {
    public OfficeChairRenderer(EntityRendererProvider.Context context) {
        super(context, new OfficeChairModel(context.bakeLayer(OfficeChairModel.LAYER)), 0.2F);
    }

    @Override
    public Identifier getTextureLocation(OfficeChairRenderState livingEntityRenderState) {
        return Smorgasbord.id("textures/entity/office_chair.png");
    }

    @Override
    public OfficeChairRenderState createRenderState() {
        return new OfficeChairRenderState();
    }

    @Override
    public void extractRenderState(OfficeChairEntity entity, OfficeChairRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        if (entity.getControllingPassenger() != null) {
            state.yaw = Mth.rotLerp(partialTick, entity.prevYaw, entity.yaw);
        }
        else {
            state.yaw = state.bodyRot;
        }
    }

    @Override
    protected boolean shouldShowName(OfficeChairEntity livingEntity, double d) {
        return false;
    }

    @Override
    protected void scale(OfficeChairRenderState livingEntityRenderState, PoseStack poseStack) {
        poseStack.scale(1.2f, 1.2f, 1.2f);
    }

    @Override
    protected float getShadowStrength(OfficeChairRenderState entityRenderState) {
        return 0;
    }
}