package flingus.smorgasbord.index;

import flingus.smorgasbord.block.entity.*;
import moriyashiine.strawberrylib.api.module.SLibRegistries;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntities {
    public static final BlockEntityType<HatStandBlockEntity> HAT_STAND = SLibRegistries.registerBlockEntityType("hat_stand", FabricBlockEntityTypeBuilder.create(HatStandBlockEntity::new, ModBlocks.HAT_STAND));
    public static final BlockEntityType<PorterBlockEntity> PORTER = SLibRegistries.registerBlockEntityType("porter", FabricBlockEntityTypeBuilder.create(PorterBlockEntity::new, ModBlocks.PORTER));
    public static final BlockEntityType<ExtractinatorBlockEntity> EXTRACTINATOR = SLibRegistries.registerBlockEntityType("extractinator", FabricBlockEntityTypeBuilder.create(ExtractinatorBlockEntity::new, ModBlocks.EXTRACTINATOR));
    public static final BlockEntityType<CruncherBlockEntity> CRUNCHER = SLibRegistries.registerBlockEntityType("cruncher", FabricBlockEntityTypeBuilder.create(CruncherBlockEntity::new, ModBlocks.CRUNCHER));
    public static final BlockEntityType<RadiatedBlockEntity> RADIATED = SLibRegistries.registerBlockEntityType("radiated", FabricBlockEntityTypeBuilder.create(RadiatedBlockEntity::new, ModBlocks.RAW_URANIUM_BLOCK, ModBlocks.URANIUM_ROD_BLOCK));

    public static void init(){}
}
