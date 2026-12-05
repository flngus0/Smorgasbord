package flingus.smorgasbord.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import flingus.smorgasbord.Smorgasbord;
import flingus.smorgasbord.client.model.entity.CombatDummyModel;
import flingus.smorgasbord.client.render.entity.layers.DummyArmorLayer;
import flingus.smorgasbord.client.render.state.CombatDummyRenderState;
import flingus.smorgasbord.entity.CombatDummyEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.layers.WingsLayer;
import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;

public class CombatDummyRenderer extends LivingEntityRenderer<CombatDummyEntity, CombatDummyRenderState, CombatDummyModel> {
    public CombatDummyRenderer(EntityRendererProvider.Context context) {
        super(context, new CombatDummyModel(context.bakeLayer(CombatDummyModel.LAYER)), 0.2F);
        this.addLayer(new DummyArmorLayer(this, context.getModelSet(), context.getEquipmentRenderer()));
        this.addLayer(new ItemInHandLayer(this));
        this.addLayer(new WingsLayer(this, context.getModelSet(), context.getEquipmentRenderer()));
        this.addLayer(new CustomHeadLayer(this, context.getModelSet(), context.getPlayerSkinRenderCache()));
    }

    @Override
    public Identifier getTextureLocation(CombatDummyRenderState livingEntityRenderState) {
        return Smorgasbord.id("textures/entity/combat_dummy.png");
    }

    @Override
    public void extractRenderState(CombatDummyEntity entity, CombatDummyRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.animId = entity.getAnim();
        state.ageInTicks = entity.tickCount + partialTick;
        state.hitState = entity.getHitState(state.ageInTicks);
        state.uuid = entity.getUUID();

        ArmedEntityRenderState.extractArmedEntityRenderState(entity, state, this.itemModelResolver, partialTick);

        state.leftHandItemStack = entity.getOffhandItem();
        state.headEquipment = entity.getItemBySlot(EquipmentSlot.HEAD).copy();
        state.chestEquipment = entity.getItemBySlot(EquipmentSlot.CHEST).copy();
    }

    @Override
    public CombatDummyRenderState createRenderState() {
        return new CombatDummyRenderState();
    }

    @Override
    protected boolean shouldShowName(CombatDummyEntity combatDummyEntity, double d) {
        return combatDummyEntity.isCustomNameVisible();
    }

    @Override
    protected void scale(CombatDummyRenderState livingEntityRenderState, PoseStack poseStack) {
        float f = 0.9375F;
        poseStack.scale(0.9375F, 0.9375F, 0.9375F);
    }
}
