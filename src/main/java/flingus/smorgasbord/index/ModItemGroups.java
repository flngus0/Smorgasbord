package flingus.smorgasbord.index;

import flingus.smorgasbord.Smorgasbord;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModItemGroups {
    public static final CreativeModeTab SMORGASBORD_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            Smorgasbord.id("smorgasbord"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.WAX_GOGGLES))
                    .title(Component.translatable("itemGroup.smorgasbord"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.WAX_GOGGLES);
                        output.accept(ModItems.WAX_PASTE);
                        output.accept(ModItems.WET_WIPE);

                        output.accept(ModItems.ONYX_CRYSTAL);
                        output.accept(ModItems.ONYX_BLOCK);
                        output.accept(ModItems.NETHER_ONYX_ORE);
                        output.accept(ModItems.PORTER);
                        output.accept(ModItems.MIRROR_OF_SCYRING);
                        output.accept(ModItems.LOCKET_OF_TINEA);
                        output.accept(ModItems.SHIMMERING_BUCKET);
                        output.accept(ModItems.GOLDEN_FLASK);
                        output.accept(ModItems.RECALL_POTION);
                        output.accept(ModItems.MOTH_SPAWN_EGG);
                        output.accept(ModItems.MOTH_FLUFF);
                        output.accept(ModItems.MOTH_FLUFF_BLOCK);

                        output.accept(ModItems.LUMBERMILL);
                        output.accept(ModItems.GOLDEN_SERVICE_BELL);
                        output.accept(ModItems.CAST_IRON_SERVICE_BELL);
                        output.accept(ModItems.HAT_STAND);
                        output.accept(ModItems.COMBAT_DUMMY);
                        output.accept(ModItems.OFFICE_CHAIR);
                        output.accept(ModItems.TOP_HAT);
                        output.accept(ModItems.BOWSER_TOP_HAT);
                        output.accept(ModItems.DIMMADONE);
                        output.accept(ModItems.SANTA_HAT);
                        output.accept(ModItems.CRAZY_CAP);
                        output.accept(ModItems.BASEBALL_CAP);
                        output.accept(ModItems.SALMON_HAT);
                        output.accept(ModItems.SUMMERTIME_HAT);

                        output.accept(ModItems.CAT_EARS);
                        output.accept(ModItems.BUNNY_EARS);
                        output.accept(ModItems.MOTH_ANTENNAE);
                        output.accept(ModItems.HORNS);
                        output.accept(ModItems.WHISKERS);
                        output.accept(ModItems.PINK_FLOWER_CROWN);
                        output.accept(ModItems.FALL_FLOWER_CROWN);
                        output.accept(ModItems.TRANS_FLOWER_CROWN);
                        output.accept(ModItems.BLACK_ROSE_FLOWER_CROWN);
                        output.accept(ModItems.BLUE_FLOWER_CROWN);
                        output.accept(ModItems.DAWN_FLOWER_CROWN);
                        output.accept(ModItems.DARK_ROSE_FLOWER_CROWN);
                        output.accept(ModItems.EYEBLOSSOM_FLOWER_CROWN);
                        output.accept(ModItems.GREEN_FLOWER_CROWN);
                        output.accept(ModItems.LUCKY_FLOWER_CROWN);
                        output.accept(ModItems.PURPLE_FLOWER_CROWN);
                        output.accept(ModItems.RED_FLOWER_CROWN);
                        output.accept(ModItems.ROSE_GOLD_FLOWER_CROWN);
                        output.accept(ModItems.ROYAL_FLOWER_CROWN);
                        output.accept(ModItems.EMPTY_MASK);
                        output.accept(ModItems.JOYOUS_MASK);
                        output.accept(ModItems.SAD_MASK);
                        output.accept(ModItems.FLUSHED_MASK);
                        output.accept(ModItems.ANGRY_MASK);
                        output.accept(ModItems.EVIL_MASK);
                        output.accept(ModItems.SHY_MASK);
                        output.accept(ModItems.STONE_MASK);
                        output.accept(ModItems.SLASHER_MASK);

                        output.accept(ModItems.RAW_URANIUM);
                        output.accept(ModItems.RAW_URANIUM_BLOCK);
                        output.accept(ModItems.URANIUM_ROD);
                        output.accept(ModItems.URANIUM_ROD_BLOCK);

                        output.accept(ModItems.EXTRACTINATOR);
                        output.accept(ModItems.CRUNCHER);

                        output.accept(ModItems.ROACH_SPAWN_EGG);

                        output.accept(ModItems.CAST_IRON_INGOT);
                        output.accept(ModItems.CAST_IRON_NUGGET);
                        output.accept(ModItems.CAST_IRON_BLOCK);
                        output.accept(ModItems.CUT_CAST_IRON);
                        output.accept(ModItems.CUT_CAST_IRON_STAIRS);
                        output.accept(ModItems.CUT_CAST_IRON_SLAB);
                        output.accept(ModItems.CAST_IRON_GRATE);
                        output.accept(ModItems.CAST_IRON_DOOR);
                        output.accept(ModItems.CAST_IRON_TRAPDOOR);

                        output.accept(ModItems.CROWBAR);
                        output.accept(ModItems.SCIENCE_GOGGLES);

                        output.accept(ModItems.MARBLE);
                        output.accept(ModItems.MARBLE_STAIRS);
                        output.accept(ModItems.MARBLE_SLAB);
                        output.accept(ModItems.MARBLE_WALL);

                        output.accept(ModItems.COBBLED_MARBLE);
                        output.accept(ModItems.COBBLED_MARBLE_STAIRS);
                        output.accept(ModItems.COBBLED_MARBLE_SLAB);
                        output.accept(ModItems.COBBLED_MARBLE_WALL);

                        output.accept(ModItems.CHISELED_MARBLE);

                        output.accept(ModItems.POLISHED_MARBLE);
                        output.accept(ModItems.POLISHED_MARBLE_STAIRS);
                        output.accept(ModItems.POLISHED_MARBLE_SLAB);
                        output.accept(ModItems.POLISHED_MARBLE_WALL);

                        output.accept(ModItems.POLISHED_MARBLE_BRICKS);
                        output.accept(ModItems.POLISHED_MARBLE_BRICK_STAIRS);
                        output.accept(ModItems.POLISHED_MARBLE_BRICK_SLAB);
                        output.accept(ModItems.POLISHED_MARBLE_BRICK_WALL);

                        output.accept(ModItems.CUT_MARBLE);
                        output.accept(ModItems.CUT_MARBLE_STAIRS);
                        output.accept(ModItems.CUT_MARBLE_SLAB);

                        output.accept(ModItems.MARBLE_PILLAR);
                    })
                    .build()
    );

    public static void init() {}
}