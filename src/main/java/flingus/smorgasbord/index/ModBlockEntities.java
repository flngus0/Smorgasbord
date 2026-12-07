package flingus.smorgasbord.index;

import flingus.smorgasbord.block.entity.HatStandBlockEntity;
import flingus.smorgasbord.block.entity.PorterBlockEntity;
import moriyashiine.strawberrylib.api.module.SLibRegistries;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntities {
    public static final BlockEntityType<HatStandBlockEntity> HAT_STAND = SLibRegistries.registerBlockEntityType("hat_stand", FabricBlockEntityTypeBuilder.create(HatStandBlockEntity::new, ModBlocks.HAT_STAND));
    public static final BlockEntityType<PorterBlockEntity> PORTER = SLibRegistries.registerBlockEntityType("porter", FabricBlockEntityTypeBuilder.create(PorterBlockEntity::new, ModBlocks.PORTER));

    public static void init(){}
}
