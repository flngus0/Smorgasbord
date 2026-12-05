package flingus.smorgasbord.client.render.entity.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import flingus.smorgasbord.client.model.entity.MothModel;
import flingus.smorgasbord.client.render.state.MothRenderState;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;

@Environment(EnvType.CLIENT)
public class MothHeldItemLayer extends RenderLayer<MothRenderState, MothModel> {
    public MothHeldItemLayer(RenderLayerParent<MothRenderState, MothModel> renderLayerParent) {
        super(renderLayerParent);
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int packedLight, MothRenderState state, float netHeadYaw, float headPitch) {
        ItemStackRenderState itemStackRenderState = state.heldItem;

        if (itemStackRenderState.isEmpty()) {
            return;
        }

        poseStack.pushPose();

        MothModel model = this.getParentModel();

        model.root.translateAndRotate(poseStack);
        model.body.translateAndRotate(poseStack);

        poseStack.translate(0.15F, 0.55F, 0.12F);

        poseStack.scale(1.3f, 1.3f, 1.3f);

        poseStack.mulPose(Axis.XP.rotationDegrees(90f));
        poseStack.mulPose(Axis.ZP.rotationDegrees(180));

        itemStackRenderState.submit(poseStack, submitNodeCollector, packedLight, OverlayTexture.NO_OVERLAY, state.outlineColor);

        poseStack.popPose();
    }
}
