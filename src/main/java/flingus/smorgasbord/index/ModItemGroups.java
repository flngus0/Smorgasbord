package flingus.smorgasbord.index;

import flingus.smorgasbord.Smorgasbord;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;

import static flingus.smorgasbord.Smorgasbord.MOD;

public class ModItemGroups {
    public static final CreativeModeTab SMORGASBORD_TAB =
            MOD.tabBuilder("smorgasbord")
                    .icon(ModItems.WAX_GOGGLES)
                    .translationKey("itemGroup.smorgasbord")
                    .category("wax_on", Component.translatable("itemGroup.smorgasbord.category.wax_on"), category -> category
                            .backgroundTexture(Smorgasbord.id("textures/gui/wax_on_tab.png"))
                            .alignLeft()
                            .borderColor("#9e3107")
                            .add(ModItems.WAX_GOGGLES, ModItems.WAX_PASTE, ModItems.WET_WIPE)
                    )
                    .category("astral", Component.translatable("itemGroup.smorgasbord.category.astral"), category -> category
                            .backgroundTexture(Smorgasbord.id("textures/gui/astral_tab.png"))
                            .alignLeft()
                            .borderColor("#06081a")
                            .add(ModItems.ONYX_CRYSTAL, ModItems.ONYX_BLOCK, ModItems.NETHER_ONYX_ORE, ModItems.PORTER, ModItems.MIRROR_OF_SCYRING, ModItems.LOCKET_OF_TINEA, ModItems.SHIMMERING_BUCKET, ModItems.GOLDEN_FLASK, ModItems.RECALL_POTION, ModItems.MOTH_SPAWN_EGG)
                    )
                    .category("ornate", Component.translatable("itemGroup.smorgasbord.category.ornate"), category -> category
                            .backgroundTexture(Smorgasbord.id("textures/gui/ornate_tab.png"))
                            .alignLeft()
                            .borderColor("#67502c")
                            .add(
                                    ModItems.LUMBERMILL,
                                    ModItems.HAT_STAND,
                                    ModItems.COMBAT_DUMMY,
                                    ModItems.MOTH_FLUFF,
                                    ModItems.TOP_HAT,
                                    ModItems.BOWSER_TOP_HAT,
                                    ModItems.DIMMADONE,
                                    ModItems.SANTA_HAT,
                                    ModItems.CRAZY_CAP,
                                    ModItems.BASEBALL_CAP,
                                    ModItems.SALMON_HAT,
                                    ModItems.CAT_EARS,
                                    ModItems.BUNNY_EARS,
                                    ModItems.MOTH_ANTENNAE,
                                    ModItems.HORNS,
                                    ModItems.WHISKERS,
                                    ModItems.PINK_FLOWER_CROWN,
                                    ModItems.FALL_FLOWER_CROWN,
                                    ModItems.TRANS_FLOWER_CROWN,
                                    ModItems.BLACK_ROSE_FLOWER_CROWN,
                                    ModItems.BLUE_FLOWER_CROWN,
                                    ModItems.DAWN_FLOWER_CROWN,
                                    ModItems.DARK_ROSE_FLOWER_CROWN,
                                    ModItems.EYEBLOSSOM_FLOWER_CROWN,
                                    ModItems.GREEN_FLOWER_CROWN,
                                    ModItems.LUCKY_FLOWER_CROWN,
                                    ModItems.PURPLE_FLOWER_CROWN,
                                    ModItems.RED_FLOWER_CROWN,
                                    ModItems.ROSE_GOLD_FLOWER_CROWN,
                                    ModItems.ROYAL_FLOWER_CROWN,
                                    ModItems.EMPTY_MASK,
                                    ModItems.JOYOUS_MASK,
                                    ModItems.SAD_MASK,
                                    ModItems.FLUSHED_MASK,
                                    ModItems.ANGRY_MASK,
                                    ModItems.EVIL_MASK,
                                    ModItems.SHY_MASK,
                                    ModItems.STONE_MASK,
                                    ModItems.SLASHER_MASK
                                    )
                    )
                    .categoryOrder("wax_on", "astral", "ornate")
                    .build();

    public static void init(){}
}
