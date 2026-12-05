
package flingus.smorgasbord.client.render.entity.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import flingus.smorgasbord.client.model.entity.CombatDummyModel;
import flingus.smorgasbord.client.render.state.CombatDummyRenderState;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class DummyArmorLayer extends RenderLayer<CombatDummyRenderState, CombatDummyModel> {
    private final EntityModelSet entityModelSet;
    private final EquipmentLayerRenderer equipmentRenderer;
    private final Map<UUID, ArmorModelSet<HumanoidModel<CombatDummyRenderState>>> models = new HashMap<>();

    public DummyArmorLayer(RenderLayerParent<CombatDummyRenderState, CombatDummyModel> renderer, EntityModelSet modelSet, EquipmentLayerRenderer equipmentRenderer) {
        super(renderer);
        this.entityModelSet = modelSet;
        this.equipmentRenderer = equipmentRenderer;
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int packedLight, CombatDummyRenderState state, float yRot, float partialTick) {
        ArmorModelSet<HumanoidModel<CombatDummyRenderState>> modelSet = this.models.computeIfAbsent(state.uuid, uuid ->
                ArmorModelSet.bake(ModelLayers.ARMOR_STAND_ARMOR, this.entityModelSet, root ->
                        new DummyArmorModel(root, new CombatDummyModel(this.entityModelSet.bakeLayer(CombatDummyModel.LAYER)))
                )
        );

        this.renderArmorPiece(modelSet, poseStack, submitNodeCollector, state.chestEquipment, EquipmentSlot.CHEST, packedLight, state);
        this.renderArmorPiece(modelSet, poseStack, submitNodeCollector, state.legsEquipment, EquipmentSlot.LEGS, packedLight, state);
        this.renderArmorPiece(modelSet, poseStack, submitNodeCollector, state.feetEquipment, EquipmentSlot.FEET, packedLight, state);
        this.renderArmorPiece(modelSet, poseStack, submitNodeCollector, state.headEquipment, EquipmentSlot.HEAD, packedLight, state);
    }

    private void renderArmorPiece(ArmorModelSet<HumanoidModel<CombatDummyRenderState>> modelSet, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, ItemStack stack, EquipmentSlot slot, int packedLight, CombatDummyRenderState state) {
        Equippable equippable = stack.get(DataComponents.EQUIPPABLE);

        if (equippable == null || equippable.assetId().isEmpty() || equippable.slot() != slot) {
            return;
        }

        HumanoidModel<CombatDummyRenderState> armorModel = modelSet.get(slot);

        EquipmentClientInfo.LayerType layerType = slot == EquipmentSlot.LEGS ? EquipmentClientInfo.LayerType.HUMANOID_LEGGINGS : EquipmentClientInfo.LayerType.HUMANOID;

        armorModel.setupAnim(state);

        this.equipmentRenderer.renderLayers(layerType, equippable.assetId().get(), armorModel, state, stack, poseStack, submitNodeCollector, packedLight, state.outlineColor);
    }

    private static class DummyArmorModel extends HumanoidModel<CombatDummyRenderState> {
        private final CombatDummyModel parent;

        public DummyArmorModel(ModelPart root, CombatDummyModel parent) {
            super(root);
            this.parent = parent;
        }

        @Override
        public void setupAnim(CombatDummyRenderState state) {
            this.parent.setupAnim(state);
            super.setupAnim(state);

            copyPart(this.parent.head, this.head);
            copyPart(this.parent.body, this.body);
            copyPart(this.parent.leftArm, this.leftArm);
            copyPart(this.parent.rightArm, this.rightArm);
            copyPart(this.parent.leftLeg, this.leftLeg);
            copyPart(this.parent.rightLeg, this.rightLeg);
        }
    }

    private static void copyPart(ModelPart from, ModelPart to) {
        to.x = from.x;
        to.y = from.y;
        to.z = from.z;
        to.xRot = from.xRot;
        to.yRot = from.yRot;
        to.zRot = from.zRot;
        to.xScale = from.xScale;
        to.yScale = from.yScale;
        to.zScale = from.zScale;
    }
}
