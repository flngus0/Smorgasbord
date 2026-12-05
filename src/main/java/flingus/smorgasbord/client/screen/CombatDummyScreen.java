package flingus.smorgasbord.client.screen;

import flingus.smorgasbord.Smorgasbord;
import flingus.smorgasbord.entity.CombatDummyEntity;
import flingus.smorgasbord.menu.CombatDummyMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class CombatDummyScreen extends AbstractContainerScreen<CombatDummyMenu> {
    private static final Identifier CONTAINER_LOCATION = Smorgasbord.id("textures/gui/container/combat_dummy.png");

    private float xMouse;
    private float yMouse;

    public CombatDummyScreen(CombatDummyMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int left = (this.width - this.imageWidth) / 2;
        int top = (this.height - this.imageHeight) / 2;

        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, CONTAINER_LOCATION, left, top, 0.0F, 0.0F, this.imageWidth, this.imageHeight, 256, 256);

        CombatDummyEntity dummy = this.menu.getDummy();

        if (dummy != null) {
            InventoryScreen.renderEntityInInventoryFollowsMouse(guiGraphics, left + 63, top + 8, left + 111, top + 77, 29, 0.25F, this.xMouse, this.yMouse, dummy);
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.xMouse = mouseX;
        this.yMouse = mouseY;
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
    }
}