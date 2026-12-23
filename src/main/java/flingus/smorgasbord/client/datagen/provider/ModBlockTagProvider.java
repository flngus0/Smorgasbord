package flingus.smorgasbord.client.datagen.provider;

import flingus.smorgasbord.index.ModBlocks;
import flingus.smorgasbord.index.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        valueLookupBuilder(ConventionalBlockTags.ORES_IN_GROUND_NETHERRACK).add(ModBlocks.NETHER_ONYX_ORE);
        valueLookupBuilder(ConventionalBlockTags.ORES).add(ModBlocks.NETHER_ONYX_ORE);
        valueLookupBuilder(BlockTags.OCCLUDES_VIBRATION_SIGNALS).add(ModBlocks.MOTH_FLUFF_BLOCK);
        valueLookupBuilder(BlockTags.DAMPENS_VIBRATIONS).add(ModBlocks.MOTH_FLUFF_BLOCK);
        valueLookupBuilder(ModTags.MOTH_INTERACTABLE).add(ModBlocks.GOLDEN_SERVICE_BELL, ModBlocks.CAST_IRON_SERVICE_BELL, Blocks.BELL, ModBlocks.PORTER).addOptionalTag(BlockTags.ALL_SIGNS).addOptionalTag(BlockTags.BUTTONS).addOptionalTag(BlockTags.FENCE_GATES).addOptionalTag(BlockTags.DOORS).addOptionalTag(BlockTags.TRAPDOORS);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_AXE).add(ModBlocks.HAT_STAND, ModBlocks.LUMBERMILL);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.RAW_URANIUM_BLOCK, ModBlocks.URANIUM_ROD_BLOCK, ModBlocks.GOLDEN_SERVICE_BELL, ModBlocks.CAST_IRON_SERVICE_BELL, ModBlocks.CAST_IRON_BLOCK, ModBlocks.CUT_CAST_IRON, ModBlocks.CUT_CAST_IRON_STAIRS, ModBlocks.CUT_CAST_IRON_SLAB, ModBlocks.CAST_IRON_GRATE, ModBlocks.CAST_IRON_DOOR, ModBlocks.CAST_IRON_TRAPDOOR, ModBlocks.EXTRACTINATOR, ModBlocks.CRUNCHER, ModBlocks.NETHER_ONYX_ORE, ModBlocks.ONYX_BLOCK, ModBlocks.PORTER, ModBlocks.MARBLE, ModBlocks.MARBLE_STAIRS, ModBlocks.MARBLE_SLAB, ModBlocks.MARBLE_WALL, ModBlocks.COBBLED_MARBLE, ModBlocks.COBBLED_MARBLE_STAIRS, ModBlocks.COBBLED_MARBLE_SLAB, ModBlocks.COBBLED_MARBLE_WALL, ModBlocks.CHISELED_MARBLE, ModBlocks.POLISHED_MARBLE, ModBlocks.POLISHED_MARBLE_STAIRS, ModBlocks.POLISHED_MARBLE_SLAB, ModBlocks.POLISHED_MARBLE_WALL, ModBlocks.POLISHED_MARBLE_BRICKS, ModBlocks.POLISHED_MARBLE_BRICK_STAIRS, ModBlocks.POLISHED_MARBLE_BRICK_SLAB, ModBlocks.POLISHED_MARBLE_BRICK_WALL, ModBlocks.CUT_MARBLE, ModBlocks.CUT_MARBLE_STAIRS, ModBlocks.CUT_MARBLE_SLAB, ModBlocks.MARBLE_PILLAR);
        valueLookupBuilder(BlockTags.NEEDS_IRON_TOOL).add(ModBlocks.CAST_IRON_BLOCK, ModBlocks.CUT_CAST_IRON, ModBlocks.CUT_CAST_IRON_STAIRS, ModBlocks.CUT_CAST_IRON_SLAB, ModBlocks.CAST_IRON_GRATE, ModBlocks.CAST_IRON_DOOR, ModBlocks.CAST_IRON_TRAPDOOR, ModBlocks.EXTRACTINATOR, ModBlocks.CRUNCHER, ModBlocks.NETHER_ONYX_ORE, ModBlocks.ONYX_BLOCK, ModBlocks.PORTER);
        valueLookupBuilder(BlockTags.STAIRS).add(ModBlocks.CUT_CAST_IRON_STAIRS, ModBlocks.MARBLE_STAIRS, ModBlocks.COBBLED_MARBLE_STAIRS, ModBlocks.POLISHED_MARBLE_STAIRS, ModBlocks.POLISHED_MARBLE_BRICK_STAIRS, ModBlocks.CUT_MARBLE_STAIRS);
        valueLookupBuilder(BlockTags.SLABS).add(ModBlocks.CUT_CAST_IRON_SLAB, ModBlocks.MARBLE_SLAB, ModBlocks.COBBLED_MARBLE_SLAB, ModBlocks.POLISHED_MARBLE_SLAB, ModBlocks.POLISHED_MARBLE_BRICK_SLAB, ModBlocks.CUT_MARBLE_SLAB);
        valueLookupBuilder(BlockTags.WALLS).add(ModBlocks.MARBLE_WALL, ModBlocks.COBBLED_MARBLE_WALL, ModBlocks.POLISHED_MARBLE_WALL, ModBlocks.POLISHED_MARBLE_BRICK_WALL);
    }
}
