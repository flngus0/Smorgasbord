package flingus.smorgasbord.index;

import flingus.smorgasbord.block.*;
import moriyashiine.strawberrylib.api.module.SLibRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class ModBlocks {
    public static final Block ONYX_BLOCK = SLibRegistries.registerBlock("onyx_block", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK));
    public static final Block NETHER_ONYX_ORE = SLibRegistries.registerBlock("nether_onyx_ore", (properties) -> new DropExperienceBlock(UniformInt.of(0, 2), properties), BlockBehaviour.Properties.ofFullCopy(Blocks.NETHER_QUARTZ_ORE));
    public static final Block HAT_STAND = SLibRegistries.registerBlock("hat_stand", HatStandBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS));

    public static final Block GOLDEN_SERVICE_BELL = SLibRegistries.registerBlock("golden_service_bell", properties -> new ServiceBellBlock(properties, ModSounds.SERVICE_BELL_USE, 1.0f), BlockBehaviour.Properties.ofFullCopy(Blocks.BELL));
    public static final Block CAST_IRON_SERVICE_BELL = SLibRegistries.registerBlock("cast_iron_service_bell", properties -> new ServiceBellBlock(properties, ModSounds.SERVICE_BELL_USE, 0.97f), BlockBehaviour.Properties.ofFullCopy(Blocks.BELL));

    public static final Block LUMBERMILL = SLibRegistries.registerBlock("lumbermill", LumbermillBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS));
    public static final Block PORTER = SLibRegistries.registerBlock("porter", PorterBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BULB));
    public static final Block MOTH_FLUFF_BLOCK = SLibRegistries.registerBlock("moth_fluff_block", MothFluffBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL));

    // uranium machines baby!!!!!! (thank yo i pickel)
    public static final Block EXTRACTINATOR = SLibRegistries.registerBlock("extractinator", ExtractinatorBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.COPPER_BULB));
    public static final Block CRUNCHER = SLibRegistries.registerBlock("cruncher", CruncherBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.COPPER_BULB));

    public static final Block RAW_URANIUM_BLOCK = SLibRegistries.registerBlock("raw_uranium_block", RadiatedBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.RAW_IRON_BLOCK));
    public static final Block URANIUM_ROD_BLOCK = SLibRegistries.registerBlock("uranium_rod_block", RadiatedBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.RAW_IRON_BLOCK));

    // cast iron blocks....
    public static final Block CAST_IRON_BLOCK = SLibRegistries.registerBlock("cast_iron_block", Block::new, BlockBehaviour.Properties.of().sound(SoundType.IRON).requiresCorrectToolForDrops().strength(10, 1200));
    public static final Block CUT_CAST_IRON = SLibRegistries.registerBlock("cut_cast_iron", Block::new, BlockBehaviour.Properties.ofFullCopy(CAST_IRON_BLOCK));
    public static final Block CUT_CAST_IRON_STAIRS = SLibRegistries.registerBlock("cut_cast_iron_stairs", properties -> new StairBlock(CUT_CAST_IRON.defaultBlockState(), properties), BlockBehaviour.Properties.ofFullCopy(CAST_IRON_BLOCK));
    public static final Block CUT_CAST_IRON_SLAB = SLibRegistries.registerBlock("cut_cast_iron_slab", SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(CAST_IRON_BLOCK));
    public static final Block CAST_IRON_GRATE = SLibRegistries.registerBlock("cast_iron_grate", TransparentBlock::new, BlockBehaviour.Properties.ofFullCopy(CAST_IRON_BLOCK).sound(SoundType.COPPER_GRATE).noOcclusion());
    public static final Block CAST_IRON_DOOR = SLibRegistries.registerBlock("cast_iron_door", properties -> new DoorBlock(BlockSetType.IRON, properties), BlockBehaviour.Properties.ofFullCopy(CAST_IRON_BLOCK).noOcclusion());
    public static final Block CAST_IRON_TRAPDOOR = SLibRegistries.registerBlock("cast_iron_trapdoor", properties -> new TrapDoorBlock(BlockSetType.IRON, properties), BlockBehaviour.Properties.ofFullCopy(CAST_IRON_BLOCK).noOcclusion());

    // marble blocks
    public static final Block MARBLE = SLibRegistries.registerBlock("marble", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CALCITE));
    public static final Block MARBLE_STAIRS = SLibRegistries.registerBlock("marble_stairs", properties -> new StairBlock(MARBLE.defaultBlockState(), properties), BlockBehaviour.Properties.ofFullCopy(MARBLE));
    public static final Block MARBLE_SLAB = SLibRegistries.registerBlock("marble_slab", SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(MARBLE));
    public static final Block MARBLE_WALL = SLibRegistries.registerBlock("marble_wall", WallBlock::new, BlockBehaviour.Properties.ofFullCopy(MARBLE));

    public static final Block COBBLED_MARBLE = SLibRegistries.registerBlock("cobbled_marble", Block::new, BlockBehaviour.Properties.ofFullCopy(MARBLE));
    public static final Block COBBLED_MARBLE_STAIRS = SLibRegistries.registerBlock("cobbled_marble_stairs", properties -> new StairBlock(COBBLED_MARBLE.defaultBlockState(), properties), BlockBehaviour.Properties.ofFullCopy(COBBLED_MARBLE));
    public static final Block COBBLED_MARBLE_SLAB = SLibRegistries.registerBlock("cobbled_marble_slab", SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(COBBLED_MARBLE));
    public static final Block COBBLED_MARBLE_WALL = SLibRegistries.registerBlock("cobbled_marble_wall", WallBlock::new, BlockBehaviour.Properties.ofFullCopy(COBBLED_MARBLE));

    public static final Block CHISELED_MARBLE = SLibRegistries.registerBlock("chiseled_marble", Block::new, BlockBehaviour.Properties.ofFullCopy(MARBLE));

    public static final Block POLISHED_MARBLE = SLibRegistries.registerBlock("polished_marble", Block::new, BlockBehaviour.Properties.ofFullCopy(MARBLE));
    public static final Block POLISHED_MARBLE_STAIRS = SLibRegistries.registerBlock("polished_marble_stairs", properties -> new StairBlock(POLISHED_MARBLE.defaultBlockState(), properties), BlockBehaviour.Properties.ofFullCopy(POLISHED_MARBLE));
    public static final Block POLISHED_MARBLE_SLAB = SLibRegistries.registerBlock("polished_marble_slab", SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(POLISHED_MARBLE));
    public static final Block POLISHED_MARBLE_WALL = SLibRegistries.registerBlock("polished_marble_wall", WallBlock::new, BlockBehaviour.Properties.ofFullCopy(POLISHED_MARBLE));

    public static final Block POLISHED_MARBLE_BRICKS = SLibRegistries.registerBlock("polished_marble_bricks", Block::new, BlockBehaviour.Properties.ofFullCopy(MARBLE));
    public static final Block POLISHED_MARBLE_BRICK_STAIRS = SLibRegistries.registerBlock("polished_marble_brick_stairs", properties -> new StairBlock(POLISHED_MARBLE_BRICKS.defaultBlockState(), properties), BlockBehaviour.Properties.ofFullCopy(POLISHED_MARBLE_BRICKS));
    public static final Block POLISHED_MARBLE_BRICK_SLAB = SLibRegistries.registerBlock("polished_marble_brick_slab", SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(POLISHED_MARBLE_BRICKS));
    public static final Block POLISHED_MARBLE_BRICK_WALL = SLibRegistries.registerBlock("polished_marble_brick_wall", WallBlock::new, BlockBehaviour.Properties.ofFullCopy(POLISHED_MARBLE_BRICKS));

    public static final Block CUT_MARBLE = SLibRegistries.registerBlock("cut_marble", Block::new, BlockBehaviour.Properties.ofFullCopy(MARBLE));
    public static final Block CUT_MARBLE_STAIRS = SLibRegistries.registerBlock("cut_marble_stairs", properties -> new StairBlock(CUT_MARBLE.defaultBlockState(), properties), BlockBehaviour.Properties.ofFullCopy(CUT_MARBLE));
    public static final Block CUT_MARBLE_SLAB = SLibRegistries.registerBlock("cut_marble_slab", SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(CUT_MARBLE));

    public static final Block MARBLE_PILLAR = SLibRegistries.registerBlock("marble_pillar", RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(MARBLE));

    public static void init() {}
}