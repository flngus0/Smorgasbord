package flingus.smorgasbord.client.datagen.provider;

import com.mojang.math.Quadrant;
import flingus.smorgasbord.Smorgasbord;
import flingus.smorgasbord.index.ModBlocks;
import flingus.smorgasbord.index.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.block.model.Variant;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.Optional;

import static net.minecraft.client.data.models.BlockModelGenerators.ROTATION_HORIZONTAL_FACING;
import static net.minecraft.client.data.models.BlockModelGenerators.variant;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        Identifier model = Smorgasbord.id("block/hat_stand");

        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.HAT_STAND)
                        .with(PropertyDispatch.initial(HorizontalDirectionalBlock.FACING)
                                .select(Direction.NORTH, variant(new Variant(model)))
                                .select(Direction.EAST, variant(new Variant(model).withYRot(Quadrant.R90)))
                                .select(Direction.SOUTH, variant(new Variant(model).withYRot(Quadrant.R180)))
                                .select(Direction.WEST, variant(new Variant(model).withYRot(Quadrant.R270)))
                        )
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

        Identifier modelId = customStonecutterTemplate.create(ModBlocks.LUMBERMILL, mapping, blockModelGenerators.modelOutput);

        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.LUMBERMILL, blockModelGenerators.plainVariant(modelId))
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

        itemModelGenerators.createFlatItemModel(ModItems.TOP_HAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.BOWSER_TOP_HAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.SANTA_HAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.CRAZY_CAP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.DIMMADONE, ModelTemplates.FLAT_ITEM);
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
