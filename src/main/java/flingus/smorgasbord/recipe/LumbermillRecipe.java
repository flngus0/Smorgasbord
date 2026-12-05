package flingus.smorgasbord.recipe;

import flingus.smorgasbord.index.ModItems;
import flingus.smorgasbord.index.ModRecipeTypes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.item.crafting.display.StonecutterRecipeDisplay;

import java.util.List;

public class LumbermillRecipe extends SingleItemRecipe {
    public LumbermillRecipe(String string, Ingredient ingredient, ItemStack itemStack) {
        super(string, ingredient, itemStack);
    }

    @Override
    public RecipeType<LumbermillRecipe> getType() {
        return ModRecipeTypes.LUMBERMILL;
    }

    @Override
    public RecipeSerializer<LumbermillRecipe> getSerializer() {
        return ModRecipeTypes.LUMBERING;
    }

    @Override
    public List<RecipeDisplay> display() {
        return List.of(new StonecutterRecipeDisplay(this.input().display(), this.resultDisplay(), new SlotDisplay.ItemSlotDisplay(ModItems.LUMBERMILL)));
    }

    public SlotDisplay resultDisplay() {
        return new SlotDisplay.ItemStackSlotDisplay(this.result());
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.STONECUTTER;
    }
}
