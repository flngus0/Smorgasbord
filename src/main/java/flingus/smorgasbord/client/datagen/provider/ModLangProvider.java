package flingus.smorgasbord.client.datagen.provider;

import flingus.smorgasbord.index.ModBlocks;
import flingus.smorgasbord.index.ModEntities;
import flingus.smorgasbord.index.ModItems;
import flingus.smorgasbord.index.ModSounds;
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

        translationBuilder.add("advancements.smorgasbord.link_porters.title", "Now You're Thinking With Porters");
        translationBuilder.add("advancements.smorgasbord.link_porters.description", "Link two Porters together using a Compass");

        translationBuilder.add(ModBlocks.LUMBERMILL, "Lumbermill");
        translationBuilder.add("container.smorgasbord.lumbermill", "Lumbermill");

        translationBuilder.add(ModBlocks.ONYX_BLOCK, "Block of Onyx");
        translationBuilder.add(ModBlocks.NETHER_ONYX_ORE, "Nether Onyx Ore");
        translationBuilder.add(ModBlocks.PORTER, "Porter");
        translationBuilder.add("block.smorgasbord.porter.obstructed", "Linked Porter is obstructed!");
        translationBuilder.add("item.smorgasbord.linking_compass", "Linking Compass");
        translationBuilder.add("item.smorgasbord.linking_compass.tooltip", "Linking [%s]...");
        translationBuilder.add("item.smorgasbord.linking_compass.tooltip.distance", "%sm");
        translationBuilder.add("item.smorgasbord.linking_compass.too_far", "Too far away!");

        translationBuilder.add(ModSounds.PORTER_CHARGE, "Porter Charges");
        translationBuilder.add(ModSounds.PORTER_LINK, "Linking Compass locks onto Porter");
        translationBuilder.add(ModSounds.PORTER_UNLINK, "Porter Disconnects");
        translationBuilder.add(ModSounds.PORTER_TELEPORT, "Porter Ports");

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

        translationBuilder.add(ModBlocks.HAT_STAND, "Hat Stand");
        translationBuilder.add(ModItems.COMBAT_DUMMY, "Combat Dummy");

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
