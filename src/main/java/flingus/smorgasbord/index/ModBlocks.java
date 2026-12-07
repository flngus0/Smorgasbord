package flingus.smorgasbord.index;

import flingus.smorgasbord.block.HatStandBlock;
import flingus.smorgasbord.block.LumbermillBlock;
import flingus.smorgasbord.block.PorterBlock;
import moriyashiine.strawberrylib.api.module.SLibRegistries;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {
    public static final Block ONYX_BLOCK = SLibRegistries.registerBlock("onyx_block", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK));
    public static final Block NETHER_ONYX_ORE = SLibRegistries.registerBlock("nether_onyx_ore", (properties) -> new DropExperienceBlock(UniformInt.of(0, 2), properties), BlockBehaviour.Properties.ofFullCopy(Blocks.NETHER_QUARTZ_ORE));
    public static final Block HAT_STAND = SLibRegistries.registerBlock("hat_stand", HatStandBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS));

    public static final Block LUMBERMILL = SLibRegistries.registerBlock("lumbermill", LumbermillBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS));
    public static final Block PORTER = SLibRegistries.registerBlock("porter", PorterBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BULB));

    public static void init() {}
}