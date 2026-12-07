package flingus.smorgasbord.client.hud;

import flingus.smorgasbord.Smorgasbord;
import flingus.smorgasbord.client.util.PorterChargeHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

public class PorterChargeHudElement implements HudElement {
    private static final Identifier BACKGROUND_TEXTURE = Identifier.parse("hud/jump_bar_cooldown");
    private static final Identifier PROGRESS_TEXTURE = Smorgasbord.id("hud/charge_bar");

    @Override
    public void render(GuiGraphics context, DeltaTracker tickCounter) {
        Player player = Minecraft.getInstance().player;
        if (player != null && !player.isSpectator()) {
            float chargeProgress = PorterChargeHelper.getChargeProgress(player);
            if (chargeProgress > 0.0f) {
                int x = context.guiWidth() / 2 - 91;
                int y = context.guiHeight() - 29;
                context.blitSprite(RenderPipelines.GUI_TEXTURED, BACKGROUND_TEXTURE, x, y, 182, 5);
                context.blitSprite(RenderPipelines.GUI_TEXTURED, PROGRESS_TEXTURE, 182, 5, 0, 0, x, y, Math.round(182 * chargeProgress), 5);
            }
        }
    }
}