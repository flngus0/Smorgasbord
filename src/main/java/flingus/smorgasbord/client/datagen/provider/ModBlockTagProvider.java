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
        valueLookupBuilder(ModTags.MOTH_INTERACTABLE).add(Blocks.BELL, ModBlocks.PORTER).addOptionalTag(BlockTags.BUTTONS).addOptionalTag(BlockTags.FENCE_GATES).addOptionalTag(BlockTags.DOORS).addOptionalTag(BlockTags.TRAPDOORS);
    }
}
