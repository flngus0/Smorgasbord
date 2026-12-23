package flingus.smorgasbord.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import flingus.smorgasbord.entity.OfficeChairEntity;
import flingus.smorgasbord.item.CrowbarItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Gui.class)
public class GuiMixin {
    @Unique
    private static final Identifier CROWBAR_FULL = Identifier.fromNamespaceAndPath("smorgasbord", "hud/crowbar_indicator_full");
    @Unique private static final Identifier CROWBAR_BG = Identifier.fromNamespaceAndPath("smorgasbord", "hud/crowbar_indicator_background");
    @Unique private static final Identifier CROWBAR_PROGRESS = Identifier.fromNamespaceAndPath("smorgasbord", "hud/crowbar_indicator_progress");

    @WrapOperation(method = "renderCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 1))
    private void flingus$crowbarIndicatorFull(GuiGraphics instance, RenderPipeline pipeline, Identifier sprite, int x, int y, int width, int height, @NotNull Operation<Void> original) {
        original.call(instance, pipeline, Minecraft.getInstance().player.getMainHandItem().getItem() instanceof CrowbarItem ? CROWBAR_FULL : sprite, x, y, width, height);
    }

    @WrapOperation(method = "renderCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 2))
    private void flingus$crowbarIndicatorBg(GuiGraphics instance, RenderPipeline pipeline, Identifier sprite, int x, int y, int width, int height, @NotNull Operation<Void> original) {
        boolean crowbar = Minecraft.getInstance().player.getMainHandItem().getItem() instanceof CrowbarItem;
        original.call(instance, pipeline, crowbar ? CROWBAR_BG : sprite, x, crowbar ? y - 1 : y, width, crowbar ? 6 : height);
    }

    @WrapOperation(method = "renderCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIIIIIII)V", ordinal = 0))
    private void smorgasbord$crowbarIndicatorProgress(GuiGraphics instance, RenderPipeline pipeline, Identifier sprite, int textureWidth, int textureHeight, int u, int v, int x, int y, int width, int height, @NotNull Operation<Void> original) {
        boolean crowbar = Minecraft.getInstance().player.getMainHandItem().getItem() instanceof CrowbarItem;
        original.call(instance, pipeline, crowbar ? CROWBAR_PROGRESS : sprite, textureWidth, crowbar ? 6 : textureHeight, u, v, x, crowbar ? y - 1 : y, width, crowbar ? 6 : height);
    }
    @Inject(method = "getVehicleMaxHearts", at = @At("HEAD"), cancellable = true)
    private void smorgasbord$getVehicleMaxHearts(LivingEntity vehicle, CallbackInfoReturnable<Integer> cir) {
        if (vehicle instanceof OfficeChairEntity) {
            cir.setReturnValue(0);
        }
    }

    @Inject(method = "renderVehicleHealth", at = @At("HEAD"), cancellable = true)
    private void smorgasbord$killVehicleHealth(GuiGraphics guiGraphics, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null && mc.player.getVehicle() instanceof OfficeChairEntity) {
            ci.cancel();
        }
    }
}