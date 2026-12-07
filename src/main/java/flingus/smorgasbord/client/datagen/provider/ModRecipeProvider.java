package flingus.smorgasbord.client.datagen.provider;

import flingus.smorgasbord.index.ModBlocks;
import flingus.smorgasbord.index.ModItems;
import flingus.smorgasbord.recipe.LumbermillRecipe;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SingleItemRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput recipeOutput) {
        return new RecipeProvider(provider, recipeOutput) {
            @Override
            public void buildRecipes() {
                threeByThreePacker(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ONYX_BLOCK, ModItems.ONYX_CRYSTAL);
                oneToOneConversionRecipe(ModItems.ONYX_CRYSTAL, ModBlocks.ONYX_BLOCK, null, 9);

                shaped(RecipeCategory.TOOLS, ModItems.LUMBERMILL)
                        .define('#', ItemTags.PLANKS)
                        .define('I', Items.IRON_INGOT)
                        .define('O', ItemTags.LOGS)
                        .pattern(" I ")
                        .pattern("O#O")
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .save(recipeOutput);

                shaped(RecipeCategory.TOOLS, ModItems.PORTER)
                        .define('#', Items.NETHER_BRICKS)
                        .define('I', Items.IRON_INGOT)
                        .define('G', Items.GOLD_INGOT)
                        .define('*', Items.GOLD_NUGGET)
                        .define('O', ModItems.ONYX_CRYSTAL)
                        .pattern("*O*")
                        .pattern("I#I")
                        .pattern("G#G")
                        .unlockedBy(getHasName(ModItems.ONYX_CRYSTAL), has(ModItems.ONYX_CRYSTAL))
                        .save(recipeOutput);

                shaped(RecipeCategory.TOOLS, ModItems.MIRROR_OF_SCYRING)
                        .define('#', Items.GOLD_INGOT)
                        .define('*', Items.GOLD_NUGGET)
                        .define('O', ModItems.ONYX_CRYSTAL)
                        .pattern(" # ")
                        .pattern("#O#")
                        .pattern("*# ")
                        .unlockedBy(getHasName(ModItems.ONYX_CRYSTAL), has(ModItems.ONYX_CRYSTAL))
                        .save(recipeOutput);

                shaped(RecipeCategory.TOOLS, ModItems.GOLDEN_FLASK)
                        .define('#', Items.GOLD_INGOT)
                        .define('*', Items.GOLD_NUGGET)
                        .define('O', ModItems.ONYX_CRYSTAL)
                        .pattern(" * ")
                        .pattern("#O#")
                        .pattern(" # ")
                        .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                        .save(recipeOutput);

                shapeless(RecipeCategory.TOOLS, ModItems.RECALL_POTION)
                        .requires(ModItems.GOLDEN_FLASK)
                        .requires(ConventionalItemTags.WATERY_DRINKS)
                        .requires(ModItems.ONYX_CRYSTAL)
                        .unlockedBy(getHasName(ModItems.GOLDEN_FLASK), has(ModItems.GOLDEN_FLASK))
                        .save(recipeOutput);

                shaped(RecipeCategory.TOOLS, ModItems.SHIMMERING_BUCKET)
                        .define('U', Items.WATER_BUCKET)
                        .define('O', ModItems.ONYX_CRYSTAL)
                        .pattern("UO")
                        .pattern("OU")
                        .unlockedBy(getHasName(ModItems.ONYX_CRYSTAL), has(ModItems.ONYX_CRYSTAL))
                        .save(recipeOutput);

                shaped(RecipeCategory.DECORATIONS, ModItems.HAT_STAND)
                        .define('#', ItemTags.PLANKS)
                        .define('/', Items.STICK)
                        .pattern("#")
                        .pattern("/")
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .save(recipeOutput);

                shaped(RecipeCategory.COMBAT, ModItems.COMBAT_DUMMY)
                        .define('#', ItemTags.PLANKS)
                        .define('_', ItemTags.WOODEN_SLABS)
                        .define('/', Items.STICK)
                        .define('O', Items.IRON_INGOT)
                        .pattern(" # ")
                        .pattern("/O/")
                        .pattern(" _ ")
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .save(recipeOutput);

                //hat recipes
                shaped(RecipeCategory.MISC, ModItems.MOTH_ANTENNAE)
                        .group("hats")
                        .define('#', ModItems.MOTH_FLUFF)
                        .define('~', Items.STRING)
                        .pattern("# #")
                        .pattern("# #")
                        .pattern("~ ~")
                        .unlockedBy(getHasName(ModItems.MOTH_FLUFF), has(ModItems.MOTH_FLUFF))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.TOP_HAT)
                        .group("hats")
                        .define('#', ModItems.MOTH_FLUFF)
                        .define('O', Items.BLACK_WOOL)
                        .pattern(" O ")
                        .pattern(" # ")
                        .pattern("OOO")
                        .unlockedBy(getHasName(ModItems.MOTH_FLUFF), has(ModItems.MOTH_FLUFF))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.BOWSER_TOP_HAT)
                        .group("hats")
                        .define('#', ModItems.MOTH_FLUFF)
                        .define('O', Items.WHITE_WOOL)
                        .define('*', Items.IRON_NUGGET)
                        .pattern(" O ")
                        .pattern("*#*")
                        .pattern("OOO")
                        .unlockedBy(getHasName(ModItems.MOTH_FLUFF), has(ModItems.MOTH_FLUFF))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.SANTA_HAT)
                        .group("hats")
                        .define('#', ModItems.MOTH_FLUFF)
                        .define('O', Items.RED_WOOL)
                        .pattern(" #")
                        .pattern("OO")
                        .pattern("##")
                        .unlockedBy(getHasName(ModItems.MOTH_FLUFF), has(ModItems.MOTH_FLUFF))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.DIMMADONE)
                        .group("hats")
                        .define('#', ModItems.BOWSER_TOP_HAT)
                        .define('O', Items.WHITE_WOOL)
                        .pattern("O")
                        .pattern("O")
                        .pattern("#")
                        .unlockedBy(getHasName(ModItems.MOTH_FLUFF), has(ModItems.MOTH_FLUFF))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.BASEBALL_CAP)
                        .group("hats")
                        .define('#', ModItems.MOTH_FLUFF)
                        .pattern("## ")
                        .pattern("###")
                        .unlockedBy(getHasName(ModItems.MOTH_FLUFF), has(ModItems.MOTH_FLUFF))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.CRAZY_CAP)
                        .group("hats")
                        .define('#', ModItems.TOP_HAT)
                        .define('L', ModItems.BASEBALL_CAP)
                        .define('Y', Items.YELLOW_DYE)
                        .define('P', Items.PURPLE_DYE)
                        .pattern("#Y")
                        .pattern("LP")
                        .unlockedBy(getHasName(ModItems.MOTH_FLUFF), has(ModItems.MOTH_FLUFF))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.SALMON_HAT)
                        .group("hats")
                        .define('#', ModItems.MOTH_FLUFF)
                        .define('/', Items.SALMON)
                        .pattern("#/#")
                        .unlockedBy(getHasName(ModItems.MOTH_FLUFF), has(ModItems.MOTH_FLUFF))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.CAT_EARS)
                        .group("hats")
                        .define('#', ModItems.MOTH_FLUFF)
                        .define('O', Items.PINK_WOOL)
                        .pattern("# #")
                        .pattern("O O")
                        .unlockedBy(getHasName(ModItems.MOTH_FLUFF), has(ModItems.MOTH_FLUFF))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.BUNNY_EARS)
                        .group("hats")
                        .define('#', ModItems.MOTH_FLUFF)
                        .define('O', Items.PINK_WOOL)
                        .pattern("O O")
                        .pattern("O O")
                        .pattern("# #")
                        .unlockedBy(getHasName(ModItems.MOTH_FLUFF), has(ModItems.MOTH_FLUFF))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.WHISKERS)
                        .group("hats")
                        .define('#', ModItems.MOTH_FLUFF)
                        .define('~', Items.STRING)
                        .pattern("~#~")
                        .pattern("~ ~")
                        .unlockedBy(getHasName(ModItems.MOTH_FLUFF), has(ModItems.MOTH_FLUFF))
                        .save(recipeOutput);

                // flower crowns
                shaped(RecipeCategory.MISC, ModItems.PINK_FLOWER_CROWN)
                        .group("flower_crowns")
                        .define('#', Items.PINK_PETALS)
                        .define('I', Items.ALLIUM)
                        .pattern("I#I")
                        .unlockedBy(getHasName(Items.PINK_PETALS), has(Items.PINK_PETALS))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.FALL_FLOWER_CROWN)
                        .group("flower_crowns")
                        .define('#', Items.AZURE_BLUET)
                        .define('I', Items.WHITE_TULIP)
                        .pattern("I#I")
                        .unlockedBy(getHasName(Items.AZURE_BLUET), has(Items.AZURE_BLUET))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.TRANS_FLOWER_CROWN)
                        .group("flower_crowns")
                        .define('#', Items.CORNFLOWER)
                        .define('I', Items.PINK_PETALS)
                        .pattern("I#I")
                        .unlockedBy(getHasName(Items.CORNFLOWER), has(Items.CORNFLOWER))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.BLACK_ROSE_FLOWER_CROWN)
                        .group("flower_crowns")
                        .define('#', Items.WITHER_ROSE)
                        .define('I', Items.LILY_OF_THE_VALLEY)
                        .pattern("I#I")
                        .unlockedBy(getHasName(Items.WITHER_ROSE), has(Items.WITHER_ROSE))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.BLUE_FLOWER_CROWN)
                        .group("flower_crowns")
                        .define('#', Items.BLUE_ORCHID)
                        .define('I', Items.CORNFLOWER)
                        .pattern("I#I")
                        .unlockedBy(getHasName(Items.BLUE_ORCHID), has(Items.BLUE_ORCHID))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.DAWN_FLOWER_CROWN)
                        .group("flower_crowns")
                        .define('#', Items.SUNFLOWER)
                        .define('I', Items.CORNFLOWER)
                        .pattern("I#I")
                        .unlockedBy(getHasName(Items.SUNFLOWER), has(Items.SUNFLOWER))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.DARK_ROSE_FLOWER_CROWN)
                        .group("flower_crowns")
                        .define('#', Items.WITHER_ROSE)
                        .define('I', Items.CLOSED_EYEBLOSSOM)
                        .pattern("I#I")
                        .unlockedBy(getHasName(Items.WITHER_ROSE), has(Items.WITHER_ROSE))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.EYEBLOSSOM_FLOWER_CROWN)
                        .group("flower_crowns")
                        .define('#', Items.OPEN_EYEBLOSSOM)
                        .define('I', Items.CLOSED_EYEBLOSSOM)
                        .pattern("I#I")
                        .unlockedBy(getHasName(Items.OPEN_EYEBLOSSOM), has(Items.OPEN_EYEBLOSSOM))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.GREEN_FLOWER_CROWN)
                        .group("flower_crowns")
                        .define('#', Items.AZALEA)
                        .define('I', Items.FERN)
                        .pattern("I#I")
                        .unlockedBy(getHasName(Items.AZALEA), has(Items.AZALEA))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.LUCKY_FLOWER_CROWN)
                        .group("flower_crowns")
                        .define('#', Items.FERN)
                        .define('I', Items.WILDFLOWERS)
                        .pattern("I#I")
                        .unlockedBy(getHasName(Items.FERN), has(Items.FERN))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.PURPLE_FLOWER_CROWN)
                        .group("flower_crowns")
                        .define('#', Items.ALLIUM)
                        .define('I', Items.LILAC)
                        .pattern("I#I")
                        .unlockedBy(getHasName(Items.ALLIUM), has(Items.ALLIUM))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.RED_FLOWER_CROWN)
                        .group("flower_crowns")
                        .define('#', Items.POPPY)
                        .define('I', Items.RED_TULIP)
                        .pattern("I#I")
                        .unlockedBy(getHasName(Items.POPPY), has(Items.POPPY))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.ROSE_GOLD_FLOWER_CROWN)
                        .group("flower_crowns")
                        .define('#', Items.RED_TULIP)
                        .define('I', Items.WHITE_TULIP)
                        .pattern("I#I")
                        .unlockedBy(getHasName(Items.RED_TULIP), has(Items.RED_TULIP))
                        .save(recipeOutput);

                shaped(RecipeCategory.MISC, ModItems.ROYAL_FLOWER_CROWN)
                        .group("flower_crowns")
                        .define('#', Items.ALLIUM)
                        .define('I', Items.DANDELION)
                        .pattern("I#I")
                        .unlockedBy(getHasName(Items.ALLIUM), has(Items.ALLIUM))
                        .save(recipeOutput);

                // mask recipes
                shaped(RecipeCategory.MISC, ModItems.EMPTY_MASK)
                        .group("masks")
                        .define('#', ModItems.MOTH_FLUFF)
                        .define('~', Items.STRING)
                        .pattern("~#~")
                        .unlockedBy(getHasName(ModItems.MOTH_FLUFF), has(ModItems.MOTH_FLUFF))
                        .save(recipeOutput);

                shapeless(RecipeCategory.MISC, ModItems.JOYOUS_MASK)
                        .group("masks")
                        .requires(ModItems.EMPTY_MASK)
                        .requires(Items.SUNFLOWER)
                        .requires(Items.YELLOW_DYE)
                        .unlockedBy(getHasName(ModItems.EMPTY_MASK), has(ModItems.EMPTY_MASK))
                        .save(recipeOutput);

                shapeless(RecipeCategory.MISC, ModItems.SAD_MASK)
                        .group("masks")
                        .requires(ModItems.EMPTY_MASK)
                        .requires(Items.GHAST_TEAR)
                        .requires(Items.YELLOW_DYE)
                        .unlockedBy(getHasName(ModItems.EMPTY_MASK), has(ModItems.EMPTY_MASK))
                        .save(recipeOutput);

                shapeless(RecipeCategory.MISC, ModItems.FLUSHED_MASK)
                        .group("masks")
                        .requires(ModItems.EMPTY_MASK)
                        .requires(Items.PINK_DYE)
                        .requires(Items.YELLOW_DYE)
                        .unlockedBy(getHasName(ModItems.EMPTY_MASK), has(ModItems.EMPTY_MASK))
                        .save(recipeOutput);

                shapeless(RecipeCategory.MISC, ModItems.ANGRY_MASK)
                        .group("masks")
                        .requires(ModItems.EMPTY_MASK)
                        .requires(Items.BLAZE_POWDER)
                        .requires(Items.RED_DYE)
                        .unlockedBy(getHasName(ModItems.EMPTY_MASK), has(ModItems.EMPTY_MASK))
                        .save(recipeOutput);

                shapeless(RecipeCategory.MISC, ModItems.EVIL_MASK)
                        .group("masks")
                        .requires(ModItems.ANGRY_MASK)
                        .requires(Items.PURPLE_DYE)
                        .unlockedBy(getHasName(ModItems.EMPTY_MASK), has(ModItems.EMPTY_MASK))
                        .save(recipeOutput);

                shapeless(RecipeCategory.MISC, ModItems.SHY_MASK)
                        .group("masks")
                        .requires(ModItems.EMPTY_MASK)
                        .requires(Items.BLACK_DYE)
                        .unlockedBy(getHasName(ModItems.EMPTY_MASK), has(ModItems.EMPTY_MASK))
                        .save(recipeOutput);

                shapeless(RecipeCategory.MISC, ModItems.STONE_MASK)
                        .group("masks")
                        .requires(ModItems.EMPTY_MASK)
                        .requires(ItemTags.STONE_TOOL_MATERIALS)
                        .unlockedBy(getHasName(ModItems.EMPTY_MASK), has(ModItems.EMPTY_MASK))
                        .save(recipeOutput);

                AxeItem.STRIPPABLES.forEach((unstrippedBlock, strippedBlock) -> {
                    lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, strippedBlock, unstrippedBlock, 1);
                });

                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.OAK_DOOR, Items.OAK_PLANKS, 1);
                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.OAK_TRAPDOOR, Items.OAK_PLANKS, 8);

                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.SPRUCE_DOOR, Items.SPRUCE_PLANKS, 1);
                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.SPRUCE_TRAPDOOR, Items.SPRUCE_PLANKS, 8);

                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.BIRCH_DOOR, Items.BIRCH_PLANKS, 1);
                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.BIRCH_TRAPDOOR, Items.BIRCH_PLANKS, 8);

                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.JUNGLE_DOOR, Items.JUNGLE_PLANKS, 1);
                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.JUNGLE_TRAPDOOR, Items.JUNGLE_PLANKS, 8);

                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.ACACIA_DOOR, Items.ACACIA_PLANKS, 1);
                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.ACACIA_TRAPDOOR, Items.ACACIA_PLANKS, 8);

                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.DARK_OAK_DOOR, Items.DARK_OAK_PLANKS, 1);
                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.DARK_OAK_TRAPDOOR, Items.DARK_OAK_PLANKS, 8);

                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.MANGROVE_DOOR, Items.MANGROVE_PLANKS, 1);
                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.MANGROVE_TRAPDOOR, Items.MANGROVE_PLANKS, 8);

                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.CHERRY_DOOR, Items.CHERRY_PLANKS, 1);
                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.CHERRY_TRAPDOOR, Items.CHERRY_PLANKS, 8);

                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.PALE_OAK_DOOR, Items.PALE_OAK_PLANKS, 1);
                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.PALE_OAK_TRAPDOOR, Items.PALE_OAK_PLANKS, 8);

                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.CRIMSON_DOOR, Items.CRIMSON_PLANKS, 1);
                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.CRIMSON_TRAPDOOR, Items.CRIMSON_PLANKS, 8);

                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.WARPED_DOOR, Items.WARPED_PLANKS, 1);
                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, Items.WARPED_TRAPDOOR, Items.WARPED_PLANKS, 8);

                lumbermillFromItems(RecipeCategory.BUILDING_BLOCKS, Items.OAK_PLANKS, Items.OAK_LOG, 4, Items.STRIPPED_OAK_LOG, Items.OAK_WOOD, Items.STRIPPED_OAK_WOOD);
                lumbermillFromItems(RecipeCategory.BUILDING_BLOCKS, Items.SPRUCE_PLANKS, Items.SPRUCE_LOG, 4, Items.STRIPPED_SPRUCE_LOG, Items.SPRUCE_WOOD, Items.STRIPPED_SPRUCE_WOOD);
                lumbermillFromItems(RecipeCategory.BUILDING_BLOCKS, Items.BIRCH_PLANKS, Items.BIRCH_LOG, 4, Items.STRIPPED_BIRCH_LOG, Items.BIRCH_WOOD, Items.STRIPPED_BIRCH_WOOD);
                lumbermillFromItems(RecipeCategory.BUILDING_BLOCKS, Items.JUNGLE_PLANKS, Items.JUNGLE_LOG, 4, Items.STRIPPED_JUNGLE_LOG, Items.JUNGLE_WOOD, Items.STRIPPED_JUNGLE_WOOD);
                lumbermillFromItems(RecipeCategory.BUILDING_BLOCKS, Items.ACACIA_PLANKS, Items.ACACIA_LOG, 4, Items.STRIPPED_ACACIA_LOG, Items.ACACIA_WOOD, Items.STRIPPED_ACACIA_WOOD);
                lumbermillFromItems(RecipeCategory.BUILDING_BLOCKS, Items.DARK_OAK_PLANKS, Items.DARK_OAK_LOG, 4, Items.STRIPPED_DARK_OAK_LOG, Items.DARK_OAK_WOOD, Items.STRIPPED_DARK_OAK_WOOD);
                lumbermillFromItems(RecipeCategory.BUILDING_BLOCKS, Items.MANGROVE_PLANKS, Items.MANGROVE_LOG, 4, Items.STRIPPED_MANGROVE_LOG, Items.MANGROVE_WOOD, Items.STRIPPED_MANGROVE_WOOD);
                lumbermillFromItems(RecipeCategory.BUILDING_BLOCKS, Items.CHERRY_PLANKS, Items.CHERRY_LOG, 4, Items.STRIPPED_CHERRY_LOG, Items.CHERRY_WOOD, Items.STRIPPED_CHERRY_WOOD);
                lumbermillFromItems(RecipeCategory.BUILDING_BLOCKS, Items.PALE_OAK_PLANKS, Items.PALE_OAK_LOG, 4, Items.STRIPPED_PALE_OAK_LOG, Items.PALE_OAK_WOOD, Items.STRIPPED_PALE_OAK_WOOD);
                lumbermillFromItems(RecipeCategory.BUILDING_BLOCKS, Items.CRIMSON_PLANKS, Items.CRIMSON_STEM, 4, Items.STRIPPED_CRIMSON_STEM, Items.CRIMSON_HYPHAE, Items.STRIPPED_CRIMSON_HYPHAE);
                lumbermillFromItems(RecipeCategory.BUILDING_BLOCKS, Items.WARPED_PLANKS, Items.WARPED_STEM, 4, Items.STRIPPED_WARPED_STEM, Items.WARPED_HYPHAE, Items.STRIPPED_WARPED_HYPHAE);

                lumbermillStairsSlabs(Items.OAK_PLANKS, Items.OAK_STAIRS, Items.OAK_SLAB);
                lumbermillStairsSlabs(Items.SPRUCE_PLANKS, Items.SPRUCE_STAIRS, Items.SPRUCE_SLAB);
                lumbermillStairsSlabs(Items.BIRCH_PLANKS, Items.BIRCH_STAIRS, Items.BIRCH_SLAB);
                lumbermillStairsSlabs(Items.JUNGLE_PLANKS, Items.JUNGLE_STAIRS, Items.JUNGLE_SLAB);
                lumbermillStairsSlabs(Items.ACACIA_PLANKS, Items.ACACIA_STAIRS, Items.ACACIA_SLAB);
                lumbermillStairsSlabs(Items.DARK_OAK_PLANKS, Items.DARK_OAK_STAIRS, Items.DARK_OAK_SLAB);
                lumbermillStairsSlabs(Items.MANGROVE_PLANKS, Items.MANGROVE_STAIRS, Items.MANGROVE_SLAB);
                lumbermillStairsSlabs(Items.CHERRY_PLANKS, Items.CHERRY_STAIRS, Items.CHERRY_SLAB);
                lumbermillStairsSlabs(Items.PALE_OAK_PLANKS, Items.PALE_OAK_STAIRS, Items.PALE_OAK_SLAB);
                lumbermillStairsSlabs(Items.CRIMSON_PLANKS, Items.CRIMSON_STAIRS, Items.CRIMSON_SLAB);
                lumbermillStairsSlabs(Items.WARPED_PLANKS, Items.WARPED_STAIRS, Items.WARPED_SLAB);
            }

            private void lumbermillFromItem(RecipeCategory category, ItemLike result, ItemLike ingredientItem, int count) {
                lumbering(Ingredient.of(ingredientItem), category, result, count)
                        .unlockedBy(getHasName(ingredientItem), has(ingredientItem))
                        .save(recipeOutput, getConversionRecipeName(result, ingredientItem) + "_lumbering");
            }

            private void lumbermillFromItems(RecipeCategory category, ItemLike result, ItemLike ingredientItem, int count, ItemLike... ingredientItems) {
                ItemLike[] ingredients = new ItemLike[ingredientItems.length + 1];
                ingredients[0] = ingredientItem;
                System.arraycopy(ingredientItems, 0, ingredients, 1, ingredientItems.length);

                var builder = lumbering(Ingredient.of(ingredients), category, result, count)
                        .unlockedBy(getHasName(ingredientItem), has(ingredientItem));

                for (ItemLike item : ingredientItems) {
                    builder.unlockedBy(getHasName(item), has(item));
                }

                builder.save(recipeOutput, getConversionRecipeName(result, ingredientItem) + "_lumbering");
            }

            private void lumbermillStairsSlabs(ItemLike planks, ItemLike stairs, ItemLike slab) {
                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, stairs, planks, 4);
                lumbermillFromItem(RecipeCategory.BUILDING_BLOCKS, slab, planks, 2);
            }
        };
    }

    public static SingleItemRecipeBuilder lumbering(Ingredient ingredient, RecipeCategory category, ItemLike result) {
        return new SingleItemRecipeBuilder(category, LumbermillRecipe::new, ingredient, result, 1);
    }

    public static SingleItemRecipeBuilder lumbering(Ingredient ingredient, RecipeCategory category, ItemLike result, int count) {
        return new SingleItemRecipeBuilder(category, LumbermillRecipe::new, ingredient, result, count);
    }

    @Override
    public String getName() {
        return "Smorgasbord Recipes";
    }
}
