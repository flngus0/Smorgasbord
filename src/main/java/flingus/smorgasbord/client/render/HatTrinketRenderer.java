package flingus.smorgasbord.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.emi.trinkets.api.SlotReference;
import dev.emi.trinkets.api.client.TrinketRenderer;
import flingus.smorgasbord.client.compat.ShowMeYourSkinCompat;
import flingus.smorgasbord.index.ModTags;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import nl.enjarai.showmeyourskin.ShowMeYourSkin;
import nl.enjarai.showmeyourskin.ShowMeYourSkinClient;
import nl.enjarai.showmeyourskin.config.ArmorConfig;
import nl.enjarai.showmeyourskin.config.HideableEquipment;
import nl.enjarai.showmeyourskin.pond.ArmorConfigContraband;
import nl.enjarai.showmeyourskin.util.ArmorConfigComponent;

public class HatTrinketRenderer implements TrinketRenderer {
    private final Minecraft client = Minecraft.getInstance();

    @Override
    public void render(ItemStack itemStack, SlotReference slotReference, EntityModel<? extends LivingEntityRenderState> entityModel, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int i, LivingEntityRenderState livingEntityRenderState, float v, float v1) {
        if (!(entityModel instanceof HumanoidModel<?> humanoidModel)) {
            return;
        }

        ItemStackRenderState renderState = new ItemStackRenderState();
        this.client.getItemModelResolver().updateForTopItem(renderState, itemStack, ItemDisplayContext.HEAD, null, null, 0);

        poseStack.pushPose();
        humanoidModel.head.translateAndRotate(poseStack);

        if (itemStack.is(ItemTags.SKULLS)) {
            poseStack.translate(0.0F, -0.59375F, 0.0F);
            poseStack.scale(1.1875F, -1.1875F, -1.1875F);
        }
        else {
            poseStack.translate(0.0F, -0.25F, 0.0F);
            poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
            poseStack.scale(0.625F, -0.625F, -0.625F);
        }

        if (livingEntityRenderState instanceof HumanoidRenderState humanoidState && slotReference.inventory() != null && "hat".equals(slotReference.inventory().getSlotType().getName()) && itemStack.is(ModTags.SCALED_HATS)) {
            boolean helmetVisible = !humanoidState.headEquipment.isEmpty() && humanoidState.headEquipment.is(ItemTags.HEAD_ARMOR) && ShowMeYourSkinCompat.isHeadArmorVisible(humanoidState);
            if(helmetVisible) {
                poseStack.scale(1.1F, 1.1F, 1.1F);
            }
        }

        renderState.submit(poseStack, submitNodeCollector, i, OverlayTexture.NO_OVERLAY, livingEntityRenderState.outlineColor);
        poseStack.popPose();
    }
}