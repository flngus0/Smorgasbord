package flingus.smorgasbord.client.render.entity;

import flingus.smorgasbord.Smorgasbord;
import flingus.smorgasbord.client.model.entity.RoachModel;
import flingus.smorgasbord.entity.RoachEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class RoachRenderer extends MobRenderer<RoachEntity, LivingEntityRenderState, RoachModel> {
    public RoachRenderer(EntityRendererProvider.Context context) {
        super(context, new RoachModel(context.bakeLayer(RoachModel.LAYER)), 0.2F);
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState livingEntityRenderState) {
        return Smorgasbord.id("textures/entity/roach.png");
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }
}
