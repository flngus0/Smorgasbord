
package flingus.smorgasbord.client.render.entity.block;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import flingus.smorgasbord.block.HatStandBlock;
import flingus.smorgasbord.block.entity.HatStandBlockEntity;
import flingus.smorgasbord.client.render.state.HatStandRenderState;
import flingus.smorgasbord.mixin.astral.client.EntityRenderDispatcherAccessor;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class HatStandRenderer implements BlockEntityRenderer<HatStandBlockEntity, HatStandRenderState> {
    private final ItemModelResolver itemModelResolver;

    private final EquipmentLayerRenderer equipmentRenderer;
    private final ArmorModelSet<HumanoidModel<HumanoidRenderState>> armorModels;

    public HatStandRenderer(BlockEntityRendererProvider.Context context) {
        this.itemModelResolver = context.itemModelResolver();
        EntityRenderDispatcherAccessor dispatcher = (EntityRenderDispatcherAccessor) context.entityRenderer();

        this.equipmentRenderer = new EquipmentLayerRenderer(
                dispatcher.smorgasbord$astral$getEquipmentAssets(),
                dispatcher.smorgasbord$astral$getAtlasManager().getAtlasOrThrow(Identifier.withDefaultNamespace("armor_trims"))
        );

        this.armorModels = ArmorModelSet.bake(
                ModelLayers.ARMOR_STAND_ARMOR,
                context.entityModelSet(),
                HumanoidModel::new
        );
    }

    @Override
    public HatStandRenderState createRenderState() {
        return new HatStandRenderState();
    }

    @Override
    public void extractRenderState(HatStandBlockEntity blockEntity, HatStandRenderState blockEntityRenderState, float partialTick, Vec3 cameraPos, ModelFeatureRenderer.@Nullable CrumblingOverlay crumblingOverlay) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, blockEntityRenderState, partialTick, cameraPos, crumblingOverlay);

        blockEntityRenderState.hat = blockEntity.getHat().copy();
        blockEntityRenderState.facing = blockEntity.getBlockState().hasProperty(HatStandBlock.FACING) ? blockEntity.getBlockState().getValue(HatStandBlock.FACING) : Direction.NORTH;
    }

    @Override
    public void submit(HatStandRenderState blockEntityRenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState) {
        if (blockEntityRenderState.hat.isEmpty()) {
            return;
        }

        poseStack.pushPose();
        poseStack.translate(0.5, 0.39, 0.5);
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - blockEntityRenderState.facing.toYRot()));
        poseStack.scale(0.6F, 0.6F, 0.6F);

        if (HumanoidArmorLayer.shouldRender(blockEntityRenderState.hat, EquipmentSlot.HEAD)) {
            HumanoidRenderState armorState = new HumanoidRenderState();
            armorState.headEquipment = blockEntityRenderState.hat;

            HumanoidModel<HumanoidRenderState> armorModel = this.armorModels.head();
            armorModel.setupAnim(armorState);

            poseStack.translate(0.0f, -0.25f, 0.0f);
            poseStack.mulPose(Axis.YP.rotationDegrees(180.0f));
            poseStack.scale(1.625f, -1.625f, -1.625f);

            this.equipmentRenderer.renderLayers(EquipmentClientInfo.LayerType.HUMANOID, blockEntityRenderState.hat.get(DataComponents.EQUIPPABLE).assetId().orElseThrow(), armorModel, armorState, blockEntityRenderState.hat, poseStack, submitNodeCollector, blockEntityRenderState.lightCoords, 0);
        }
        else {
            this.itemModelResolver.updateForTopItem(blockEntityRenderState.itemRenderState, blockEntityRenderState.hat, ItemDisplayContext.HEAD, null, null, 0);

            blockEntityRenderState.itemRenderState.submit(poseStack, submitNodeCollector, blockEntityRenderState.lightCoords, OverlayTexture.NO_OVERLAY, 0);
        }

        poseStack.popPose();
    }
}
