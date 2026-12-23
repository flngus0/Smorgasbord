package flingus.smorgasbord.index;

import flingus.smorgasbord.Smorgasbord;
import flingus.smorgasbord.recipe.ExtractinatorRecipe;
import flingus.smorgasbord.recipe.LumbermillRecipe;
import moriyashiine.strawberrylib.api.module.SLibRegistries;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleItemRecipe.Serializer;

public class ModRecipeTypes {
    public static final RecipeSerializer<LumbermillRecipe> LUMBERING = SLibRegistries.registerRecipeSerializer("lumbermill", new Serializer<>(LumbermillRecipe::new));
    public static final RecipeType<LumbermillRecipe> LUMBERMILL = Registry.register(BuiltInRegistries.RECIPE_TYPE, Smorgasbord.id("lumbermill"), new RecipeType<LumbermillRecipe>() {
        @Override
        public String toString() {
            return "lumbermill";
        }
    });

    public static final RecipeSerializer<ExtractinatorRecipe> EXTRACTING = SLibRegistries.registerRecipeSerializer("extractinator", new ExtractinatorRecipe.Serializer<>(ExtractinatorRecipe::new));
    public static final RecipeType<ExtractinatorRecipe> EXTRACTINATOR = Registry.register(BuiltInRegistries.RECIPE_TYPE, Smorgasbord.id("extractinator"), new RecipeType<ExtractinatorRecipe>() {
        @Override
        public String toString() {
            return "extractinator";
        }
    });

    public static void init(){}
}
