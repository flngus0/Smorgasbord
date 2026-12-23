package flingus.smorgasbord.client.datagen.provider;

import com.mojang.math.Quadrant;
import flingus.smorgasbord.Smorgasbord;
import flingus.smorgasbord.index.ModBlocks;
import flingus.smorgasbord.index.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.block.model.Variant;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.Optional;

import static net.minecraft.client.data.models.BlockModelGenerators.*;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.family(ModBlocks.MARBLE)
                .stairs(ModBlocks.MARBLE_STAIRS)
                .slab(ModBlocks.MARBLE_SLAB)
                .wall(ModBlocks.MARBLE_WALL);

        blockModelGenerators.family(ModBlocks.COBBLED_MARBLE)
                .stairs(ModBlocks.COBBLED_MARBLE_STAIRS)
                .slab(ModBlocks.COBBLED_MARBLE_SLAB)
                .wall(ModBlocks.COBBLED_MARBLE_WALL);

        blockModelGenerators.family(ModBlocks.POLISHED_MARBLE)
                .stairs(ModBlocks.POLISHED_MARBLE_STAIRS)
                .slab(ModBlocks.POLISHED_MARBLE_SLAB)
                .wall(ModBlocks.POLISHED_MARBLE_WALL);

        blockModelGenerators.family(ModBlocks.POLISHED_MARBLE_BRICKS)
                .stairs(ModBlocks.POLISHED_MARBLE_BRICK_STAIRS)
                .slab(ModBlocks.POLISHED_MARBLE_BRICK_SLAB)
                .wall(ModBlocks.POLISHED_MARBLE_BRICK_WALL);

        blockModelGenerators.family(ModBlocks.CUT_MARBLE)
                .stairs(ModBlocks.CUT_MARBLE_STAIRS)
                .slab(ModBlocks.CUT_MARBLE_SLAB);

        blockModelGenerators.family(ModBlocks.CUT_CAST_IRON)
                .stairs(ModBlocks.CUT_CAST_IRON_STAIRS)
                .slab(ModBlocks.CUT_CAST_IRON_SLAB);

        blockModelGenerators.createTrivialCube(ModBlocks.CAST_IRON_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.CAST_IRON_GRATE);
        blockModelGenerators.createDoor(ModBlocks.CAST_IRON_DOOR);
        blockModelGenerators.createOrientableTrapdoor(ModBlocks.CAST_IRON_TRAPDOOR);

        blockModelGenerators.createTrivialBlock(ModBlocks.MOTH_FLUFF_BLOCK, TexturedModel.CUBE_TOP_BOTTOM);
        blockModelGenerators.createTrivialBlock(ModBlocks.EXTRACTINATOR, TexturedModel.CUBE_TOP_BOTTOM);

        blockModelGenerators.createTrivialCube(ModBlocks.RAW_URANIUM_BLOCK);
        blockModelGenerators.createTrivialBlock(ModBlocks.URANIUM_ROD_BLOCK, TexturedModel.CUBE_TOP);

        Identifier cruncher = TexturedModel.ORIENTABLE.create(ModBlocks.CRUNCHER, blockModelGenerators.modelOutput);
        MultiVariant variant = BlockModelGenerators.plainVariant(cruncher);

        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.CRUNCHER)
                        .with(
                                PropertyDispatch.initial(BlockStateProperties.FACING)
                                        .select(Direction.NORTH, variant)
                                        .select(Direction.EAST, variant.with(Y_ROT_90))
                                        .select(Direction.SOUTH, variant.with(Y_ROT_180))
                                        .select(Direction.WEST, variant.with(Y_ROT_270))
                                        .select(Direction.UP, variant.with(X_ROT_270))
                                        .select(Direction.DOWN, variant.with(X_ROT_90))
                        )
        );
        blockModelGenerators.createTrivialCube(ModBlocks.CHISELED_MARBLE);

        Identifier pillar = TextureMapping.getBlockTexture(ModBlocks.MARBLE_PILLAR);

        Identifier pillarModel = ModelTemplates.CUBE_COLUMN.create(
                ModBlocks.MARBLE_PILLAR,
                new TextureMapping()
                        .put(TextureSlot.END, pillar.withSuffix("_top"))
                        .put(TextureSlot.SIDE, pillar.withSuffix("_side_vertical")),
                blockModelGenerators.modelOutput
        );

        Identifier horizontalPillarModel = ModelTemplates.CUBE_COLUMN_HORIZONTAL.create(
                Smorgasbord.id("block/marble_pillar_horizontal"),
                new TextureMapping()
                        .put(TextureSlot.END, pillar.withSuffix("_top"))
                        .put(TextureSlot.SIDE, pillar.withSuffix("_side_horizontal")),
                blockModelGenerators.modelOutput
        );

        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.MARBLE_PILLAR)
                        .with(PropertyDispatch.initial(BlockStateProperties.AXIS)
                                .select(Direction.Axis.Y, variant(new Variant(pillarModel)))
                                .select(Direction.Axis.Z, variant(new Variant(horizontalPillarModel).withXRot(Quadrant.R90)))
                                .select(Direction.Axis.X, variant(new Variant(horizontalPillarModel).withXRot(Quadrant.R90).withYRot(Quadrant.R90)))
                        )
        );

        Identifier hatStand = Smorgasbord.id("block/hat_stand");

        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.HAT_STAND)
                        .with(PropertyDispatch.initial(HorizontalDirectionalBlock.FACING)
                                .select(Direction.NORTH, variant(new Variant(hatStand)))
                                .select(Direction.EAST, variant(new Variant(hatStand).withYRot(Quadrant.R90)))
                                .select(Direction.SOUTH, variant(new Variant(hatStand).withYRot(Quadrant.R180)))
                                .select(Direction.WEST, variant(new Variant(hatStand).withYRot(Quadrant.R270)))
                        )
        );

        TextureSlot PLANKS = TextureSlot.create("planks");
        TextureSlot BELL = TextureSlot.create("bell");

        ModelTemplate serviceBellTemplate = new ModelTemplate(
                Optional.of(Smorgasbord.id("block/template_service_bell")),
                Optional.empty(),
                TextureSlot.PARTICLE,
                PLANKS,
                BELL
        );

        Identifier goldenServiceBell = serviceBellTemplate.create(
                ModBlocks.GOLDEN_SERVICE_BELL,
                new TextureMapping()
                        .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(Blocks.OAK_PLANKS))
                        .put(PLANKS, TextureMapping.getBlockTexture(Blocks.OAK_PLANKS))
                        .put(BELL, TextureMapping.getBlockTexture(ModBlocks.GOLDEN_SERVICE_BELL)),
                blockModelGenerators.modelOutput
        );

        Identifier castIronServiceBell = serviceBellTemplate.create(
                ModBlocks.CAST_IRON_SERVICE_BELL,
                new TextureMapping()
                        .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(Blocks.DARK_OAK_PLANKS))
                        .put(PLANKS, TextureMapping.getBlockTexture(Blocks.DARK_OAK_PLANKS))
                        .put(BELL, TextureMapping.getBlockTexture(ModBlocks.CAST_IRON_SERVICE_BELL)),
                blockModelGenerators.modelOutput
        );

        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.GOLDEN_SERVICE_BELL, variant(new Variant(goldenServiceBell)))
        );

        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.CAST_IRON_SERVICE_BELL, variant(new Variant(castIronServiceBell)))
        );

        TextureSlot SAW = TextureSlot.create("saw");
        ModelTemplate customStonecutterTemplate = new ModelTemplate(
                Optional.of(Identifier.parse("minecraft:block/stonecutter")),
                Optional.empty(),
                TextureSlot.PARTICLE,
                TextureSlot.BOTTOM,
                TextureSlot.TOP,
                TextureSlot.SIDE,
                SAW
        );

        TextureMapping mapping = new TextureMapping()
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(ModBlocks.LUMBERMILL).withSuffix("_top"))
                .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(ModBlocks.LUMBERMILL).withSuffix("_bottom"))
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(ModBlocks.LUMBERMILL).withSuffix("_top"))
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(ModBlocks.LUMBERMILL).withSuffix("_side"))
                .put(SAW, Identifier.parse("minecraft:block/stonecutter_saw"));

        Identifier lumbermill = customStonecutterTemplate.create(ModBlocks.LUMBERMILL, mapping, blockModelGenerators.modelOutput);

        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.LUMBERMILL, blockModelGenerators.plainVariant(lumbermill))
                        .with(ROTATION_HORIZONTAL_FACING)
        );

        Identifier porter = TextureMapping.getBlockTexture(ModBlocks.PORTER);

        Identifier porterModel = ModelTemplates.CUBE_BOTTOM_TOP.create(
                ModBlocks.PORTER,
                new TextureMapping()
                        .put(TextureSlot.PARTICLE, porter.withSuffix("side"))
                        .put(TextureSlot.SIDE, porter.withSuffix("_side"))
                        .put(TextureSlot.BOTTOM, porter.withSuffix("_bottom"))
                        .put(TextureSlot.TOP, porter.withSuffix("_top")),
                blockModelGenerators.modelOutput
        );

        Identifier porterActivatedModel = ModelTemplates.CUBE_BOTTOM_TOP.create(
                Smorgasbord.id("block/porter_lit"),
                new TextureMapping()
                        .put(TextureSlot.PARTICLE, porter.withSuffix("side"))
                        .put(TextureSlot.SIDE, porter.withSuffix("_side"))
                        .put(TextureSlot.BOTTOM, porter.withSuffix("_bottom"))
                        .put(TextureSlot.TOP, porter.withSuffix("_top_activated")),
                blockModelGenerators.modelOutput
        );

        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.PORTER)
                        .with(PropertyDispatch.initial(BlockStateProperties.LIT)
                                .select(false, variant(new Variant(porterModel)))
                                .select(true, variant(new Variant(porterActivatedModel)))
                        )
        );

        blockModelGenerators.createTrivialCube(ModBlocks.ONYX_BLOCK);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.MOTH_FLUFF, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GOLDEN_FLASK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RECALL_POTION, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SHIMMERING_BUCKET, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COMBAT_DUMMY, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MANNEQUIN_OBLITERATOR, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.RAW_URANIUM, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.URANIUM_ROD, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.ROACH_SPAWN_EGG, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.CAST_IRON_INGOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CAST_IRON_NUGGET, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.createFlatItemModel(ModItems.TOP_HAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.BOWSER_TOP_HAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.SANTA_HAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.CRAZY_CAP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.DIMMADONE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.SUMMERTIME_HAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.SALMON_HAT, ModelTemplates.FLAT_ITEM);
        generateDyed(itemModelGenerators, ModItems.BASEBALL_CAP);

        itemModelGenerators.createFlatItemModel(ModItems.PINK_FLOWER_CROWN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.FALL_FLOWER_CROWN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.TRANS_FLOWER_CROWN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.BLACK_ROSE_FLOWER_CROWN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.BLUE_FLOWER_CROWN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.DAWN_FLOWER_CROWN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.DARK_ROSE_FLOWER_CROWN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.EYEBLOSSOM_FLOWER_CROWN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.GREEN_FLOWER_CROWN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.LUCKY_FLOWER_CROWN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.PURPLE_FLOWER_CROWN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.RED_FLOWER_CROWN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.ROSE_GOLD_FLOWER_CROWN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.ROYAL_FLOWER_CROWN, ModelTemplates.FLAT_ITEM);

        generateDyed(itemModelGenerators, ModItems.CAT_EARS);
        generateDyed(itemModelGenerators, ModItems.BUNNY_EARS);
        itemModelGenerators.createFlatItemModel(ModItems.MOTH_ANTENNAE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.HORNS, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.WHISKERS, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.createFlatItemModel(ModItems.EMPTY_MASK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.JOYOUS_MASK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.SAD_MASK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.FLUSHED_MASK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.ANGRY_MASK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.EVIL_MASK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.SHY_MASK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.STONE_MASK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.SLASHER_MASK, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.MOTH_SPAWN_EGG, ModelTemplates.FLAT_ITEM);
    }

    private void generateDyed(ItemModelGenerators generators, Item item) {
        ModelTemplates.TWO_LAYERED_ITEM.create(
                ModelLocationUtils.getModelLocation(item),
                TextureMapping.layered(
                        TextureMapping.getItemTexture(item),
                        TextureMapping.getItemTexture(item, "_overlay")
                ),
                generators.modelOutput
        );
    }
}
