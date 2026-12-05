package flingus.smorgasbord.client.screen;

import com.mojang.blaze3d.platform.cursor.CursorTypes;
import flingus.smorgasbord.menu.LumbermillMenu;
import flingus.smorgasbord.recipe.LumbermillRecipe;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.crafting.SelectableRecipe;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplayContext;

public class LumbermillScreen extends AbstractContainerScreen<LumbermillMenu> {
    private static final Identifier SCROLLER_SPRITE = Identifier.withDefaultNamespace("container/stonecutter/scroller");
    private static final Identifier SCROLLER_DISABLED_SPRITE = Identifier.withDefaultNamespace("container/stonecutter/scroller_disabled");
    private static final Identifier RECIPE_SELECTED_SPRITE = Identifier.withDefaultNamespace("container/stonecutter/recipe_selected");
    private static final Identifier RECIPE_HIGHLIGHTED_SPRITE = Identifier.withDefaultNamespace("container/stonecutter/recipe_highlighted");
    private static final Identifier RECIPE_SPRITE = Identifier.withDefaultNamespace("container/stonecutter/recipe");
    private static final Identifier BG_LOCATION = Identifier.withDefaultNamespace("textures/gui/container/stonecutter.png");

    private float scrollOffs;
    private boolean scrolling;
    private int startIndex;
    private boolean displayRecipes;

    public LumbermillScreen(LumbermillMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);

        menu.registerUpdateListener(this::containerChanged);
        --this.titleLabelY;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;

        guiGraphics.blit(
                RenderPipelines.GUI_TEXTURED,
                BG_LOCATION,
                x,
                y,
                0.0F,
                0.0F,
                this.imageWidth,
                this.imageHeight,
                256,
                256
        );

        int scrollOffset = (int) (41.0F * this.scrollOffs);

        Identifier scroller = this.isScrollBarActive()
                ? SCROLLER_SPRITE
                : SCROLLER_DISABLED_SPRITE;

        int scrollerX = x + 119;
        int scrollerY = y + 15 + scrollOffset;

        guiGraphics.blitSprite(
                RenderPipelines.GUI_TEXTURED,
                scroller,
                scrollerX,
                scrollerY,
                12,
                15
        );

        if (mouseX >= scrollerX && mouseX < scrollerX + 12
                && mouseY >= scrollerY && mouseY < scrollerY + 15) {
            guiGraphics.requestCursor(
                    this.scrolling ? CursorTypes.RESIZE_NS : CursorTypes.POINTING_HAND
            );
        }

        int recipeX = this.leftPos + 52;
        int recipeY = this.topPos + 14;
        int recipeEnd = this.startIndex + 12;

        this.renderButtons(guiGraphics, mouseX, mouseY, recipeX, recipeY, recipeEnd);
        this.renderRecipes(guiGraphics, recipeX, recipeY, recipeEnd);
    }

    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        super.renderTooltip(guiGraphics, mouseX, mouseY);

        if (this.displayRecipes) {
            int x = this.leftPos + 52;
            int y = this.topPos + 14;
            int end = this.startIndex + 12;

            SelectableRecipe.SingleInputSet<LumbermillRecipe> recipes =
                    this.menu.getVisibleRecipes();

            for (int index = this.startIndex; index < end && index < recipes.size(); index++) {
                int offset = index - this.startIndex;
                int recipeX = x + offset % 4 * 16;
                int recipeY = y + offset / 4 * 18 + 2;

                if (mouseX >= recipeX && mouseX < recipeX + 16
                        && mouseY >= recipeY && mouseY < recipeY + 18) {
                    ContextMap context = SlotDisplayContext.fromLevel(this.minecraft.level);

                    SlotDisplay display = recipes.entries().get(index)
                            .recipe().optionDisplay();

                    guiGraphics.setTooltipForNextFrame(
                            this.font,
                            display.resolveForFirstStack(context),
                            mouseX,
                            mouseY
                    );
                }
            }
        }
    }

    private void renderButtons(GuiGraphics guiGraphics, int mouseX, int mouseY, int x, int y, int end) {
        for (int index = this.startIndex;
             index < end && index < this.menu.getNumberOfVisibleRecipes();
             index++) {

            int offset = index - this.startIndex;
            int recipeX = x + offset % 4 * 16;
            int row = offset / 4;
            int recipeY = y + row * 18 + 2;

            Identifier sprite;

            if (index == this.menu.getSelectedRecipeIndex()) {
                sprite = RECIPE_SELECTED_SPRITE;
            }
            else if (mouseX >= recipeX && mouseY >= recipeY
                    && mouseX < recipeX + 16 && mouseY < recipeY + 18) {
                sprite = RECIPE_HIGHLIGHTED_SPRITE;
            }
            else {
                sprite = RECIPE_SPRITE;
            }

            guiGraphics.blitSprite(
                    RenderPipelines.GUI_TEXTURED,
                    sprite,
                    recipeX,
                    recipeY - 1,
                    16,
                    18
            );

            if (mouseX >= recipeX && mouseY >= recipeY - 1
                    && mouseX < recipeX + 16 && mouseY < recipeY + 17) {
                guiGraphics.requestCursor(CursorTypes.POINTING_HAND);
            }
        }
    }

    private void renderRecipes(GuiGraphics guiGraphics, int x, int y, int end) {
        SelectableRecipe.SingleInputSet<LumbermillRecipe> recipes =
                this.menu.getVisibleRecipes();

        ContextMap context = SlotDisplayContext.fromLevel(this.minecraft.level);

        for (int index = this.startIndex; index < end && index < recipes.size(); index++) {
            int offset = index - this.startIndex;
            int recipeX = x + offset % 4 * 16;
            int row = offset / 4;
            int recipeY = y + row * 18 + 2;

            SlotDisplay display = recipes.entries().get(index)
                    .recipe().optionDisplay();

            guiGraphics.renderItem(
                    display.resolveForFirstStack(context),
                    recipeX,
                    recipeY
            );
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (this.displayRecipes) {
            int x = this.leftPos + 52;
            int y = this.topPos + 14;
            int end = this.startIndex + 12;

            for (int index = this.startIndex; index < end; index++) {
                int offset = index - this.startIndex;

                double dx = event.x() - (x + offset % 4 * 16);
                double dy = event.y() - (y + offset / 4 * 18);

                if (dx >= 0.0 && dy >= 0.0 && dx < 16.0 && dy < 18.0
                        && this.menu.clickMenuButton(this.minecraft.player, index)) {

                    Minecraft.getInstance().getSoundManager().play(
                            SimpleSoundInstance.forUI(
                                    SoundEvents.UI_STONECUTTER_SELECT_RECIPE,
                                    1.0F
                            )
                    );

                    this.minecraft.gameMode.handleInventoryButtonClick(
                            this.menu.containerId,
                            index
                    );

                    return true;
                }
            }

            x = this.leftPos + 119;
            y = this.topPos + 9;

            if (event.x() >= x && event.x() < x + 12
                    && event.y() >= y && event.y() < y + 54) {
                this.scrolling = true;
            }
        }

        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double deltaX, double deltaY) {
        if (this.scrolling && this.isScrollBarActive()) {
            int y = this.topPos + 14;
            int end = y + 54;

            this.scrollOffs = ((float) event.y() - y - 7.5F) / (end - y - 15.0F);
            this.scrollOffs = Mth.clamp(this.scrollOffs, 0.0F, 1.0F);

            this.startIndex = (int) (
                    this.scrollOffs * this.getOffscreenRows() + 0.5F
            ) * 4;

            return true;
        }

        return super.mouseDragged(event, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        this.scrolling = false;
        return super.mouseReleased(event);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount)) {
            return true;
        }

        if (this.isScrollBarActive()) {
            int rows = this.getOffscreenRows();

            float amount = (float) verticalAmount / rows;

            this.scrollOffs = Mth.clamp(this.scrollOffs - amount, 0.0F, 1.0F);

            this.startIndex = (int) (
                    this.scrollOffs * rows + 0.5F
            ) * 4;
        }

        return true;
    }

    private boolean isScrollBarActive() {
        return this.displayRecipes
                && this.menu.getNumberOfVisibleRecipes() > 12;
    }

    protected int getOffscreenRows() {
        return (this.menu.getNumberOfVisibleRecipes() + 3) / 4 - 3;
    }

    private void containerChanged() {
        this.displayRecipes = this.menu.hasInputItem();

        if (!this.displayRecipes) {
            this.scrollOffs = 0.0F;
            this.startIndex = 0;
        }
    }
}