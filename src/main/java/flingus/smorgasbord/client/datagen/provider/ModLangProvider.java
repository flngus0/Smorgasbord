package flingus.smorgasbord.client.datagen.provider;

import flingus.smorgasbord.index.*;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModLangProvider extends FabricLanguageProvider {
    public ModLangProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider provider, TranslationBuilder translationBuilder) {
        translationBuilder.add("itemGroup.smorgasbord", "Smorgasbord");
        translationBuilder.add("itemGroup.smorgasbord.category.wax_on", "Wax On");
        translationBuilder.add("itemGroup.smorgasbord.category.astral", "Astral");
        translationBuilder.add("itemGroup.smorgasbord.category.ornate", "Ornate");

        translationBuilder.add("advancements.smorgasbord.obtain_mask.title", "That's what the point of the Mask is");
        translationBuilder.add("advancements.smorgasbord.obtain_mask.description", "Obtain any Mask");

        translationBuilder.add("advancements.smorgasbord.obtain_moth_fluff.title", "Fluffy...");
        translationBuilder.add("advancements.smorgasbord.obtain_moth_fluff.description", "Brush a Moth to get it's fluff");

        translationBuilder.add("advancements.smorgasbord.fall_on_fluff_block.title", "Tough as Fluff");
        translationBuilder.add("advancements.smorgasbord.fall_on_fluff_block.description", "Dampen a fatal fall with a Moth Fluff Block");

        translationBuilder.add("advancements.smorgasbord.extractinator.title", "They call me the Extractinator...");
        translationBuilder.add("advancements.smorgasbord.extractinator.description", "Interact with an Extractinator");

        translationBuilder.add("advancements.smorgasbord.service_bell_tnt.title", "Last chance to look at me...");
        translationBuilder.add("advancements.smorgasbord.service_bell_tnt.description", "Prime TNT using any Service Bell");

        translationBuilder.add("advancements.smorgasbord.link_porters.title", "Now You're Thinking With Porters");
        translationBuilder.add("advancements.smorgasbord.link_porters.description", "Link two Porters together using a Compass");

        translationBuilder.add(ModBlocks.LUMBERMILL, "Lumbermill");
        translationBuilder.add("container.smorgasbord.lumbermill", "Lumbermill");

        translationBuilder.add(ModBlocks.ONYX_BLOCK, "Block of Onyx");
        translationBuilder.add(ModBlocks.NETHER_ONYX_ORE, "Nether Onyx Ore");
        translationBuilder.add(ModBlocks.PORTER, "Porter");

        translationBuilder.add("block.smorgasbord.machine.fuel", "Fuel: %s");

        translationBuilder.add(ModBlocks.EXTRACTINATOR, "Extractinator");
        translationBuilder.add(ModBlocks.EXTRACTINATOR.getDescriptionId() + ".desc", "Extracts materials out of certain\nblocks by sifting through them");
        translationBuilder.add(ModBlocks.CRUNCHER, "Cruncher");
        translationBuilder.add(ModBlocks.CRUNCHER.getDescriptionId() + ".desc", "Breaks blocks in front of it while fueled");
        translationBuilder.add(ModBlocks.MOTH_FLUFF_BLOCK, "Moth Fluff Block");

        translationBuilder.add(ModItems.ROACH_SPAWN_EGG, "Roach Spawn Egg");

        translationBuilder.add(ModItems.RAW_URANIUM, "Raw Uranium");
        translationBuilder.add(ModBlocks.RAW_URANIUM_BLOCK, "Raw Uranium Block");
        translationBuilder.add(ModItems.URANIUM_ROD, "Uranium Rod");
        translationBuilder.add(ModBlocks.URANIUM_ROD_BLOCK, "Uranium Rod Block");

        translationBuilder.add(ModItems.SCIENCE_GOGGLES, "Science Goggles");

        translationBuilder.add(ModBlocks.GOLDEN_SERVICE_BELL, "Golden Service Bell");
        translationBuilder.add(ModBlocks.CAST_IRON_SERVICE_BELL, "Cast Iron Service Bell");

        translationBuilder.add(ModItems.CAST_IRON_INGOT, "Cast Iron Ingot");
        translationBuilder.add(ModItems.CAST_IRON_NUGGET, "Cast Iron Nugget");
        translationBuilder.add(ModBlocks.CAST_IRON_BLOCK, "Cast Iron Block");
        translationBuilder.add(ModBlocks.CUT_CAST_IRON, "Cut Cast Iron");
        translationBuilder.add(ModBlocks.CUT_CAST_IRON_STAIRS, "Cut Cast Iron Stairs");
        translationBuilder.add(ModBlocks.CUT_CAST_IRON_SLAB, "Cut Cast Iron Slab");
        translationBuilder.add(ModBlocks.CAST_IRON_GRATE, "Cast Iron Grate");
        translationBuilder.add(ModBlocks.CAST_IRON_DOOR, "Cast Iron Door");
        translationBuilder.add(ModBlocks.CAST_IRON_TRAPDOOR, "Cast Iron Trapdoor");

        translationBuilder.add(ModBlocks.MARBLE, "Marble");
        translationBuilder.add(ModBlocks.MARBLE_STAIRS, "Marble Stairs");
        translationBuilder.add(ModBlocks.MARBLE_SLAB, "Marble Slab");
        translationBuilder.add(ModBlocks.MARBLE_WALL, "Marble Wall");

        translationBuilder.add(ModBlocks.COBBLED_MARBLE, "Cobbled Marble");
        translationBuilder.add(ModBlocks.COBBLED_MARBLE_STAIRS, "Cobbled Marble Stairs");
        translationBuilder.add(ModBlocks.COBBLED_MARBLE_SLAB, "Cobbled Marble Slab");
        translationBuilder.add(ModBlocks.COBBLED_MARBLE_WALL, "Cobbled Marble Wall");

        translationBuilder.add(ModBlocks.CHISELED_MARBLE, "Chiseled Marble");

        translationBuilder.add(ModBlocks.POLISHED_MARBLE, "Polished Marble");
        translationBuilder.add(ModBlocks.POLISHED_MARBLE_STAIRS, "Polished Marble Stairs");
        translationBuilder.add(ModBlocks.POLISHED_MARBLE_SLAB, "Polished Marble Slab");
        translationBuilder.add(ModBlocks.POLISHED_MARBLE_WALL, "Polished Marble Wall");

        translationBuilder.add(ModBlocks.POLISHED_MARBLE_BRICKS, "Polished Marble Bricks");
        translationBuilder.add(ModBlocks.POLISHED_MARBLE_BRICK_STAIRS, "Polished Marble Brick Stairs");
        translationBuilder.add(ModBlocks.POLISHED_MARBLE_BRICK_SLAB, "Polished Marble Brick Slab");
        translationBuilder.add(ModBlocks.POLISHED_MARBLE_BRICK_WALL, "Polished Marble Brick Wall");

        translationBuilder.add(ModBlocks.CUT_MARBLE, "Cut Marble");
        translationBuilder.add(ModBlocks.CUT_MARBLE_STAIRS, "Cut Marble Stairs");
        translationBuilder.add(ModBlocks.CUT_MARBLE_SLAB, "Cut Marble Slab");

        translationBuilder.add(ModBlocks.MARBLE_PILLAR, "Marble Pillar");

        translationBuilder.add("block.smorgasbord.porter.obstructed", "Linked Porter is obstructed!");
        translationBuilder.add("item.smorgasbord.linking_compass", "Linking Compass");
        translationBuilder.add("item.smorgasbord.linking_compass.tooltip", "Linking [%s]...");
        translationBuilder.add("item.smorgasbord.linking_compass.tooltip.distance", "%sm");
        translationBuilder.add("item.smorgasbord.linking_compass.too_far", "Too far away!");

        translationBuilder.add(ModSounds.PORTER_CHARGE, "Porter charges");
        translationBuilder.add(ModSounds.PORTER_LINK, "Linking Compass locks onto Porter");
        translationBuilder.add(ModSounds.PORTER_UNLINK, "Porter disconnects");
        translationBuilder.add(ModSounds.PORTER_TELEPORT, "Porter ports");

        translationBuilder.add(ModSounds.CROWBAR_HIT, "Crowbar clangs");
        translationBuilder.add(ModSounds.CHAIR_SQUEAK, "Office Chair squeaks");
        translationBuilder.add(ModSounds.EXTRACTINATOR_AMBIENT, "Extractinator drones");
        translationBuilder.add(ModSounds.SERVICE_BELL_USE, "Service Bell rings");

        translationBuilder.add(ModItems.MIRROR_OF_SCYRING, "Mirror of Scrying");
        translationBuilder.add(ModItems.LOCKET_OF_TINEA, "Locket of Tinea");
        translationBuilder.add(ModItems.ONYX_CRYSTAL, "Onyx Crystal");
        translationBuilder.add(ModItems.MOTH_FLUFF, "Moth Fluff");
        translationBuilder.add(ModItems.MOTH_SPAWN_EGG, "Moth Spawn Egg");
        translationBuilder.add(ModItems.GOLDEN_FLASK, "Golden Flask");
        translationBuilder.add(ModItems.RECALL_POTION, "Flask of Recalling");
        translationBuilder.add(ModItems.SHIMMERING_BUCKET, "Shimmering Bucket");

        translationBuilder.add(ModItems.WAX_PASTE, "Wax Paste");
        translationBuilder.add(ModItems.WET_WIPE, "Wet Wipe");
        translationBuilder.add(ModItems.WAX_GOGGLES, "Wax Goggles");
        translationBuilder.add(ModItems.CROWBAR, "Crowbar");

        translationBuilder.add(ModBlocks.HAT_STAND, "Hat Stand");
        translationBuilder.add(ModItems.COMBAT_DUMMY, "Combat Dummy");
        translationBuilder.add(ModItems.OFFICE_CHAIR, "Office Chair");

        translationBuilder.add(ModItems.TOP_HAT, "Top Hat");
        translationBuilder.add(ModItems.BOWSER_TOP_HAT, "Bowser's Top Hat");
        translationBuilder.add(ModItems.SANTA_HAT, "Santa Hat");
        translationBuilder.add(ModItems.CAT_EARS, "Cat Ears");
        translationBuilder.add(ModItems.BUNNY_EARS, "Bunny Ears");
        translationBuilder.add(ModItems.MOTH_ANTENNAE, "Moth Antennae");
        translationBuilder.add(ModItems.HORNS, "Horns");
        translationBuilder.add(ModItems.WHISKERS, "Whiskers");
        translationBuilder.add(ModItems.CRAZY_CAP, "Crazy Cap");
        translationBuilder.add(ModItems.DIMMADONE, "Dimmadome");
        translationBuilder.add(ModItems.SUMMERTIME_HAT, "Summertime Hat");
        translationBuilder.add(ModItems.SALMON_HAT, "Salmon...?");
        translationBuilder.add(ModItems.PINK_FLOWER_CROWN, "Pink Flower Crown");
        translationBuilder.add(ModItems.FALL_FLOWER_CROWN, "Fall Flower Crown");
        translationBuilder.add(ModItems.TRANS_FLOWER_CROWN, "Trans Flower Crown");
        translationBuilder.add(ModItems.BLACK_ROSE_FLOWER_CROWN, "Black Rose Flower Crown");
        translationBuilder.add(ModItems.BLUE_FLOWER_CROWN, "Blue Flower Crown");
        translationBuilder.add(ModItems.DAWN_FLOWER_CROWN, "Dawn Flower Crown");
        translationBuilder.add(ModItems.DARK_ROSE_FLOWER_CROWN, "Dark Rose Flower Crown");
        translationBuilder.add(ModItems.EYEBLOSSOM_FLOWER_CROWN, "Eyeblossom Flower Crown");
        translationBuilder.add(ModItems.GREEN_FLOWER_CROWN, "Green Flower Crown");
        translationBuilder.add(ModItems.LUCKY_FLOWER_CROWN, "Lucky Flower Crown");
        translationBuilder.add(ModItems.PURPLE_FLOWER_CROWN, "Purple Flower Crown");
        translationBuilder.add(ModItems.RED_FLOWER_CROWN, "Red Flower Crown");
        translationBuilder.add(ModItems.ROSE_GOLD_FLOWER_CROWN, "Rose Gold Flower Crown");
        translationBuilder.add(ModItems.ROYAL_FLOWER_CROWN, "Royal Flower Crown");
        translationBuilder.add(ModItems.BASEBALL_CAP, "Baseball Cap");

        translationBuilder.add(ModItems.EMPTY_MASK, "Empty Mask");
        translationBuilder.add(ModItems.JOYOUS_MASK, "Joyous Mask");
        translationBuilder.add(ModItems.SAD_MASK, "Sad Mask");
        translationBuilder.add(ModItems.FLUSHED_MASK, "Flushed Mask");
        translationBuilder.add(ModItems.ANGRY_MASK, "Angry Mask");
        translationBuilder.add(ModItems.EVIL_MASK, "Evil Mask");
        translationBuilder.add(ModItems.SHY_MASK, "Shy Mask");
        translationBuilder.add(ModItems.STONE_MASK, "Stone Mask");
        translationBuilder.add(ModItems.SLASHER_MASK, "Slasher Mask");

        translationBuilder.add(ModItems.MANNEQUIN_OBLITERATOR, "MANNEQUIN OBLITERATOR 2000000");

        translationBuilder.add(ModEntities.MOTH, "Moth");
        translationBuilder.add(ModEntities.COMBAT_DUMMY, "Combat Dummy");
        translationBuilder.add(ModEntities.OFFICE_CHAIR, "Office Chair");
        translationBuilder.add(ModEntities.ROACH, "Roach");

        translationBuilder.add(ModEffects.IRRADIATED.value(), "Irradiated");

        translationBuilder.add("item.smorgasbord.wax_goggles.height", "Height: %s");

        translationBuilder.add("smorgasbord.midnightconfig.title", "Smorgasbord Config");

        translationBuilder.add("smorgasbord.midnightconfig.wax", "Wax");
        translationBuilder.add("smorgasbord.midnightconfig.renderWax", "Render Waxed Blocks");
        translationBuilder.add("smorgasbord.midnightconfig.renderWax.tooltip", "Enables or disables rendering waxed blocks when wearing Wax Goggles");

        translationBuilder.add("smorgasbord.midnightconfig.astral", "Astral");
        translationBuilder.add("smorgasbord.midnightconfig.applyProjectionShader", "Apply Projection Shader");
        translationBuilder.add("smorgasbord.midnightconfig.applyProjectionShader.tooltip", "Enables or disables the shader that gets applied while astral projecting with a Mirror of Scrying");
    }
}
