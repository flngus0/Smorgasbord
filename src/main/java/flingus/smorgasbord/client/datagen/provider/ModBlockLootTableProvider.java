package flingus.smorgasbord.client.datagen.provider;

import flingus.smorgasbord.index.ModBlocks;
import flingus.smorgasbord.index.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootTableProvider {
    public ModBlockLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.ONYX_BLOCK);
        dropSelf(ModBlocks.HAT_STAND);
        dropSelf(ModBlocks.LUMBERMILL);
        dropSelf(ModBlocks.PORTER);
        dropSelf(ModBlocks.MOTH_FLUFF_BLOCK);
        dropSelf(ModBlocks.GOLDEN_SERVICE_BELL);
        dropSelf(ModBlocks.CAST_IRON_SERVICE_BELL);
        dropSelf(ModBlocks.EXTRACTINATOR);
        dropSelf(ModBlocks.CRUNCHER);
        dropSelf(ModBlocks.RAW_URANIUM_BLOCK);
        dropSelf(ModBlocks.URANIUM_ROD_BLOCK);

        dropSelf(ModBlocks.CAST_IRON_BLOCK);
        dropSelf(ModBlocks.CUT_CAST_IRON);
        dropSelf(ModBlocks.CUT_CAST_IRON_STAIRS);
        add(ModBlocks.CUT_CAST_IRON_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.CAST_IRON_GRATE);

        add(ModBlocks.CAST_IRON_DOOR, this::createDoorTable);
        dropSelf(ModBlocks.CAST_IRON_TRAPDOOR);

        add(ModBlocks.MARBLE, createSingleItemTableWithSilkTouch(ModBlocks.MARBLE, ModBlocks.COBBLED_MARBLE));

        dropSelf(ModBlocks.MARBLE_STAIRS);
        dropSelf(ModBlocks.MARBLE_WALL);

        dropSelf(ModBlocks.COBBLED_MARBLE);
        dropSelf(ModBlocks.COBBLED_MARBLE_STAIRS);
        dropSelf(ModBlocks.COBBLED_MARBLE_WALL);

        dropSelf(ModBlocks.CHISELED_MARBLE);

        dropSelf(ModBlocks.POLISHED_MARBLE);
        dropSelf(ModBlocks.POLISHED_MARBLE_STAIRS);
        dropSelf(ModBlocks.POLISHED_MARBLE_WALL);

        dropSelf(ModBlocks.POLISHED_MARBLE_BRICKS);
        dropSelf(ModBlocks.POLISHED_MARBLE_BRICK_STAIRS);
        dropSelf(ModBlocks.POLISHED_MARBLE_BRICK_WALL);

        dropSelf(ModBlocks.CUT_MARBLE);
        dropSelf(ModBlocks.CUT_MARBLE_STAIRS);

        dropSelf(ModBlocks.MARBLE_PILLAR);

        add(ModBlocks.MARBLE_SLAB, this::createSlabItemTable);
        add(ModBlocks.COBBLED_MARBLE_SLAB, this::createSlabItemTable);
        add(ModBlocks.POLISHED_MARBLE_SLAB, this::createSlabItemTable);
        add(ModBlocks.POLISHED_MARBLE_BRICK_SLAB, this::createSlabItemTable);
        add(ModBlocks.CUT_MARBLE_SLAB, this::createSlabItemTable);
    }
}