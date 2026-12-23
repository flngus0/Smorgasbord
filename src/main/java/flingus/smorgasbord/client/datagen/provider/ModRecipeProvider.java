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
import net.minecraft.world.level.block.Blocks;

import java.util.List;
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
                threeByThreePacker(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOTH_FLUFF_BLOCK, ModItems.MOTH_FLUFF);
                oneToOneConversionRecipe(ModItems.MOTH_FLUFF, ModBlocks.MOTH_FLUFF_BLOCK, null, 9);

                threeByThreePacker(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ONYX_BLOCK, ModItems.ONYX_CRYSTAL);
                oneToOneConversionRecipe(ModItems.ONYX_CRYSTAL, ModBlocks.ONYX_BLOCK, null, 9);

                threeByThreePacker(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CAST_IRON_BLOCK, ModItems.CAST_IRON_INGOT);
                threeByThreePacker(RecipeCategory.BUILDING_BLOCKS, ModItems.CAST_IRON_INGOT, ModItems.CAST_IRON_NUGGET);
                oneToOneConversionRecipe(ModItems.CAST_IRON_INGOT, ModBlocks.CAST_IRON_BLOCK, "cast_iron_ingot_from_block", 9);
                oneToOneConversionRecipe(ModItems.CAST_IRON_NUGGET, ModItems.CAST_IRON_INGOT, null, 9);

                doorBuilder(ModBlocks.CAST_IRON_DOOR, Ingredient.of(ModItems.CAST_IRON_INGOT)).unlockedBy(getHasName(ModItems.CAST_IRON_INGOT), has(ModItems.CAST_IRON_INGOT)).save(recipeOutput);
                twoByTwoPacker(RecipeCategory.REDSTONE, ModBlocks.CAST_IRON_TRAPDOOR, ModItems.CAST_IRON_INGOT);

                threeByThreePacker(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_URANIUM_BLOCK, ModItems.RAW_URANIUM);
                oneToOneConversionRecipe(ModItems.RAW_URANIUM, ModBlocks.RAW_URANIUM_BLOCK, null, 9);

                threeByThreePacker(RecipeCategory.BUILDING_BLOCKS, ModBlocks.URANIUM_ROD_BLOCK, ModItems.URANIUM_ROD);
                oneToOneConversionRecipe(ModItems.URANIUM_ROD, ModBlocks.URANIUM_ROD_BLOCK, null, 9);

                shapeless(RecipeCategory.MISC, ModItems.CAST_IRON_INGOT, 2)
                        .requires(Items.IRON_INGOT)
                        .requires(Items.COAL)
                        .requires(Items.COAL)
                        .requires(Items.IRON_NUGGET)
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .save(recipeOutput, "cast_iron_ingot_crafting");

                cut(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CUT_CAST_IRON, ModBlocks.CAST_IRON_BLOCK);

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CUT_CAST_IRON_SLAB, ModBlocks.CUT_CAST_IRON);

                stairBuilder(ModBlocks.CUT_CAST_IRON_STAIRS, Ingredient.of(ModBlocks.CUT_CAST_IRON))
                        .unlockedBy(getHasName(ModBlocks.CUT_CAST_IRON), this.has(ModBlocks.CUT_CAST_IRON))
                        .save(this.output);

                grate(ModBlocks.CAST_IRON_GRATE, ModBlocks.CAST_IRON_BLOCK);

                shaped(RecipeCategory.TOOLS, ModItems.CROWBAR)
                        .define('#', ModItems.CAST_IRON_INGOT)
                        .define('*', ModItems.CAST_IRON_NUGGET)
                        .pattern("## ")
                        .pattern(" # ")
                        .pattern(" #*")
                        .unlockedBy(getHasName(ModItems.CAST_IRON_INGOT), has(ModItems.CAST_IRON_INGOT))
                        .save(recipeOutput);

                shaped(RecipeCategory.TOOLS, ModItems.SCIENCE_GOGGLES)
                        .define('#', ModItems.CAST_IRON_INGOT)
                        .define('*', ModItems.CAST_IRON_NUGGET)
                        .define('L', Items.LEATHER)
                        .define('O', Items.GLASS_PANE)
                        .pattern("###")
                        .pattern("O*O")
                        .pattern("L L")
                        .unlockedBy(getHasName(ModItems.CAST_IRON_INGOT), has(ModItems.CAST_IRON_INGOT))
                        .save(recipeOutput);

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

                smeltingResultFromBase(ModItems.URANIUM_ROD, ModItems.RAW_URANIUM);

                shaped(RecipeCategory.TOOLS, ModItems.EXTRACTINATOR)
                        .define('#', ModItems.CAST_IRON_INGOT)
                        .define('T', Items.TUFF)
                        .define('D', Items.POLISHED_DEEPSLATE)
                        .define('R', Items.REDSTONE)
                        .pattern("T#T")
                        .pattern("#R#")
                        .pattern("DDD")
                        .unlockedBy(getHasName(Items.REDSTONE), has(Items.REDSTONE))
                        .save(recipeOutput);

                shaped(RecipeCategory.TOOLS, ModItems.CRUNCHER)
                        .define('#', ModItems.CAST_IRON_INGOT)
                        .define('T', Items.TUFF)
                        .define('S', Items.SMOOTH_BASALT)
                        .define('U', ModItems.URANIUM_ROD)
                        .define('I', Items.IRON_INGOT)
                        .define('_', ModItems.CAST_IRON_TRAPDOOR)
                        .pattern("#_#")
                        .pattern("TIT")
                        .pattern("USU")
                        .unlockedBy(getHasName(ModItems.URANIUM_ROD), has(ModItems.URANIUM_ROD))
                        .save(recipeOutput);

                shaped(RecipeCategory.TOOLS, ModItems.GOLDEN_SERVICE_BELL)
                        .define('*', Items.GOLD_NUGGET)
                        .define('#', Items.GOLD_INGOT)
                        .define('_', ItemTags.WOODEN_SLABS)
                        .pattern("*")
                        .pattern("#")
                        .pattern("_")
                        .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                        .save(recipeOutput);

                shaped(RecipeCategory.TOOLS, ModItems.CAST_IRON_SERVICE_BELL)
                        .define('*', ModItems.CAST_IRON_NUGGET)
                        .define('#', ModItems.CAST_IRON_INGOT)
                        .define('_', ItemTags.WOODEN_SLABS)
                        .pattern("*")
                        .pattern("#")
                        .pattern("_")
                        .unlockedBy(getHasName(ModItems.CAST_IRON_INGOT), has(ModItems.CAST_IRON_INGOT))
                        .save(recipeOutput);

                shaped(RecipeCategory.TOOLS, ModItems.OFFICE_CHAIR)
                        .define('*', ModItems.CAST_IRON_NUGGET)
                        .define('#', ModItems.MOTH_FLUFF)
                        .define('L', Items.LEATHER)
                        .pattern("#  ")
                        .pattern("#L ")
                        .pattern("** ")
                        .unlockedBy(getHasName(ModItems.MOTH_FLUFF), has(ModItems.MOTH_FLUFF))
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

                shaped(RecipeCategory.MISC, ModItems.SUMMERTIME_HAT)
                        .group("hats")
                        .define('#', ModItems.MOTH_FLUFF)
                        .define('W', Items.BLACK_WOOL)
                        .define('P', Items.POPPY)
                        .define('C', Items.CORNFLOWER)
                        .pattern("C  ")
                        .pattern("PW ")
                        .pattern("W#W")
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

                shapeless(RecipeCategory.TOOLS, ModItems.HORNS)
                        .requires(ModItems.MOTH_FLUFF)
                        .requires(ModItems.MOTH_FLUFF)
                        .requires(Items.GOAT_HORN)
                        .unlockedBy(getHasName(Items.GOAT_HORN), has(Items.GOAT_HORN))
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

                lumbermillFromItem(RecipeCategory.MISC, ModItems.JOYOUS_MASK, ModItems.EMPTY_MASK, 1);
                lumbermillFromItem(RecipeCategory.MISC, ModItems.SAD_MASK, ModItems.EMPTY_MASK, 1);
                lumbermillFromItem(RecipeCategory.MISC, ModItems.FLUSHED_MASK, ModItems.EMPTY_MASK, 1);
                lumbermillFromItem(RecipeCategory.MISC, ModItems.ANGRY_MASK, ModItems.EMPTY_MASK, 1);
                lumbermillFromItem(RecipeCategory.MISC, ModItems.EVIL_MASK, ModItems.EMPTY_MASK, 1);
                lumbermillFromItem(RecipeCategory.MISC, ModItems.SHY_MASK, ModItems.EMPTY_MASK, 1);
                lumbermillFromItem(RecipeCategory.MISC, ModItems.STONE_MASK, ModItems.EMPTY_MASK, 1);
                lumbermillFromItem(RecipeCategory.MISC, ModItems.SLASHER_MASK, ModItems.EMPTY_MASK, 1);

                // lumbermill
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

                lumbermillFromItem(RecipeCategory.DECORATIONS, Items.OAK_SHELF, Items.STRIPPED_OAK_LOG, 1);
                lumbermillFromItem(RecipeCategory.DECORATIONS, Items.SPRUCE_SHELF, Items.STRIPPED_SPRUCE_LOG, 1);
                lumbermillFromItem(RecipeCategory.DECORATIONS, Items.BIRCH_SHELF, Items.STRIPPED_BIRCH_LOG, 1);
                lumbermillFromItem(RecipeCategory.DECORATIONS, Items.JUNGLE_SHELF, Items.STRIPPED_JUNGLE_LOG, 1);
                lumbermillFromItem(RecipeCategory.DECORATIONS, Items.ACACIA_SHELF, Items.STRIPPED_ACACIA_LOG, 1);
                lumbermillFromItem(RecipeCategory.DECORATIONS, Items.DARK_OAK_SHELF, Items.STRIPPED_DARK_OAK_LOG, 1);
                lumbermillFromItem(RecipeCategory.DECORATIONS, Items.MANGROVE_SHELF, Items.STRIPPED_MANGROVE_LOG, 1);
                lumbermillFromItem(RecipeCategory.DECORATIONS, Items.CHERRY_SHELF, Items.STRIPPED_CHERRY_LOG, 1);
                lumbermillFromItem(RecipeCategory.DECORATIONS, Items.PALE_OAK_SHELF, Items.STRIPPED_PALE_OAK_LOG, 1);
                lumbermillFromItem(RecipeCategory.DECORATIONS, Items.CRIMSON_SHELF, Items.STRIPPED_CRIMSON_STEM, 1);
                lumbermillFromItem(RecipeCategory.DECORATIONS, Items.WARPED_SHELF, Items.STRIPPED_WARPED_STEM, 1);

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

                // marbleslop
                shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MARBLE, 2)
                        .requires(Blocks.CALCITE)
                        .requires(Items.QUARTZ)
                        .requires(Items.QUARTZ)
                        .requires(Blocks.CALCITE)
                        .unlockedBy("has_calcite", this.has(Blocks.CALCITE))
                        .save(this.output, "marble_crafting");

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MARBLE_SLAB, ModBlocks.MARBLE);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MARBLE_WALL, ModBlocks.MARBLE);

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_MARBLE_SLAB, ModBlocks.COBBLED_MARBLE);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_MARBLE_WALL, ModBlocks.COBBLED_MARBLE);

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MARBLE_SLAB, ModBlocks.POLISHED_MARBLE);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MARBLE_WALL, ModBlocks.POLISHED_MARBLE);

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MARBLE_BRICK_SLAB, ModBlocks.POLISHED_MARBLE_BRICKS);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MARBLE_BRICK_WALL, ModBlocks.POLISHED_MARBLE_BRICKS);

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CUT_MARBLE_SLAB, ModBlocks.CUT_MARBLE);

                stairBuilder(ModBlocks.MARBLE_STAIRS, Ingredient.of(ModBlocks.MARBLE))
                        .unlockedBy(getHasName(ModBlocks.MARBLE), this.has(ModBlocks.MARBLE))
                        .save(this.output);

                stairBuilder(ModBlocks.COBBLED_MARBLE_STAIRS, Ingredient.of(ModBlocks.COBBLED_MARBLE))
                        .unlockedBy(getHasName(ModBlocks.COBBLED_MARBLE), this.has(ModBlocks.COBBLED_MARBLE))
                        .save(this.output);

                stairBuilder(ModBlocks.POLISHED_MARBLE_STAIRS, Ingredient.of(ModBlocks.POLISHED_MARBLE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_MARBLE), this.has(ModBlocks.POLISHED_MARBLE))
                        .save(this.output);

                stairBuilder(ModBlocks.POLISHED_MARBLE_BRICK_STAIRS, Ingredient.of(ModBlocks.POLISHED_MARBLE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_MARBLE_BRICKS), this.has(ModBlocks.POLISHED_MARBLE_BRICKS))
                        .save(this.output);

                stairBuilder(ModBlocks.CUT_MARBLE_STAIRS, Ingredient.of(ModBlocks.CUT_MARBLE))
                        .unlockedBy(getHasName(ModBlocks.CUT_MARBLE), this.has(ModBlocks.CUT_MARBLE))
                        .save(this.output);

                polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MARBLE, ModBlocks.MARBLE);
                grate(ModBlocks.CHISELED_MARBLE, ModBlocks.POLISHED_MARBLE_SLAB);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MARBLE_BRICKS, 4)
                        .define('#', ModBlocks.POLISHED_MARBLE)
                        .pattern("##")
                        .pattern("##")
                        .unlockedBy(getHasName(ModBlocks.POLISHED_MARBLE), this.has(ModBlocks.POLISHED_MARBLE))
                        .save(this.output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CUT_MARBLE, 4)
                        .define('#', ModBlocks.POLISHED_MARBLE_BRICKS)
                        .pattern("##")
                        .pattern("##")
                        .unlockedBy(getHasName(ModBlocks.POLISHED_MARBLE_BRICKS), this.has(ModBlocks.POLISHED_MARBLE_BRICKS))
                        .save(this.output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MARBLE_PILLAR, 2)
                        .define('#', ModBlocks.POLISHED_MARBLE)
                        .pattern("#")
                        .pattern("#")
                        .unlockedBy(getHasName(ModBlocks.POLISHED_MARBLE), this.has(ModBlocks.POLISHED_MARBLE))
                        .save(this.output);

                oreBlasting(List.of(Blocks.BASALT), RecipeCategory.BUILDING_BLOCKS, Blocks.SMOOTH_BASALT, 0.1F, 70, "smooth_basalt");
                smeltingResultFromBase(ModBlocks.MARBLE, ModBlocks.COBBLED_MARBLE);

                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_MARBLE, ModBlocks.MARBLE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MARBLE_STAIRS, ModBlocks.MARBLE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MARBLE_SLAB, ModBlocks.MARBLE, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MARBLE_WALL, ModBlocks.MARBLE);

                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_MARBLE_STAIRS, ModBlocks.COBBLED_MARBLE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_MARBLE_SLAB, ModBlocks.COBBLED_MARBLE, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_MARBLE_WALL, ModBlocks.COBBLED_MARBLE);

                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MARBLE, ModBlocks.MARBLE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MARBLE_STAIRS, ModBlocks.POLISHED_MARBLE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MARBLE_SLAB, ModBlocks.POLISHED_MARBLE, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MARBLE_WALL, ModBlocks.POLISHED_MARBLE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MARBLE_STAIRS, ModBlocks.MARBLE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MARBLE_SLAB, ModBlocks.MARBLE, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MARBLE_WALL, ModBlocks.MARBLE);

                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MARBLE_BRICKS, ModBlocks.POLISHED_MARBLE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MARBLE_BRICKS, ModBlocks.MARBLE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MARBLE_BRICK_STAIRS, ModBlocks.POLISHED_MARBLE_BRICKS);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MARBLE_BRICK_SLAB, ModBlocks.POLISHED_MARBLE_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MARBLE_BRICK_WALL, ModBlocks.POLISHED_MARBLE_BRICKS);

                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CUT_MARBLE, ModBlocks.POLISHED_MARBLE_BRICKS);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CUT_MARBLE, ModBlocks.MARBLE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CUT_MARBLE_STAIRS, ModBlocks.CUT_MARBLE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CUT_MARBLE_SLAB, ModBlocks.CUT_MARBLE, 2);

                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_MARBLE, ModBlocks.POLISHED_MARBLE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_MARBLE, ModBlocks.MARBLE);

                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MARBLE_PILLAR, ModBlocks.POLISHED_MARBLE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MARBLE_PILLAR, ModBlocks.MARBLE);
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
