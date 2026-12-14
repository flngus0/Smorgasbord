package flingus.smorgasbord.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import flingus.smorgasbord.Smorgasbord;
import flingus.smorgasbord.cca.entity.PlayerComponent;
import flingus.smorgasbord.client.model.entity.MothModel;
import flingus.smorgasbord.client.render.entity.layers.MothHeldItemLayer;
import flingus.smorgasbord.client.render.state.ModRenderStateDataKeys;
import flingus.smorgasbord.client.render.state.MothRenderState;
import flingus.smorgasbord.entity.MothEntity;
import moriyashiine.strawberrylib.api.module.SLibUtils;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.HoldingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;

public class MothRenderer extends MobRenderer<MothEntity, MothRenderState, MothModel> {
    public MothRenderer(EntityRendererProvider.Context context) {
        super(context, new MothModel(context.bakeLayer(MothModel.LAYER)), 0.2F);
        this.addLayer(new MothHeldItemLayer(this));
    }

    @Override
    public Identifier getTextureLocation(MothRenderState livingEntityRenderState) {
        return Smorgasbord.id("textures/entity/moth.png");
    }

    @Override
    public MothRenderState createRenderState() {
        return new MothRenderState();
    }

    @Override
    protected int getModelTint(MothRenderState livingEntityRenderState) {
        if(Boolean.TRUE.equals(livingEntityRenderState.getData(ModRenderStateDataKeys.ASTRAL_PROJECTING))) {
            int baseColor = super.getModelTint(livingEntityRenderState);

            int astralTint = ARGB.color(125, 170, 236, 255);
            return ARGB.multiply(baseColor, astralTint);
        }
        return super.getModelTint(livingEntityRenderState);
    }

    @Override
    protected void scale(MothRenderState livingEntityRenderState, PoseStack poseStack) {
        if (livingEntityRenderState.isBaby) {
            poseStack.scale(0.56F, 0.56F, 0.56F);
        }
    }

    @Override
    protected @Nullable RenderType getRenderType(MothRenderState state, boolean bodyVisible, boolean translucent, boolean glowing) {
        if (Boolean.TRUE.equals(state.getData(ModRenderStateDataKeys.ASTRAL_PROJECTING))) {
            return RenderTypes.entityTranslucent(this.getTextureLocation(state));
        }
        return super.getRenderType(state, bodyVisible, translucent, glowing);
    }

    @Override
    public void extractRenderState(MothEntity moth, MothRenderState state, float partialTick) {
        super.extractRenderState(moth, state, partialTick);

        boolean projecting = false;
        for (Player player : moth.level().players()) {
            if (SLibUtils.getModelReplacement(player) == moth && PlayerComponent.KEY.get(player).isAstralProjecting()) {
                projecting = true;
                break;
            }
        }

        state.setData(ModRenderStateDataKeys.ASTRAL_PROJECTING, projecting);
        HoldingEntityRenderState.extractHoldingEntityRenderState(moth, state, this.itemModelResolver);
    }
}