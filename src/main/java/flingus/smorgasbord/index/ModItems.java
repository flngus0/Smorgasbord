package flingus.smorgasbord.index;

import flingus.smorgasbord.item.*;
import moriyashiine.strawberrylib.api.module.SLibRegistries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.equipment.Equippable;

import java.util.List;

public class ModItems {
    public static final Item LUMBERMILL = SLibRegistries.registerBlockItem("lumbermill", ModBlocks.LUMBERMILL);

    //debugslop
    public static final Item MANNEQUIN_OBLITERATOR = SLibRegistries.registerItem("mannequin_obliterator", MannequinObliteratorItem::new);

    // wax stuff
    public static final Item WAX_PASTE = SLibRegistries.registerItem("wax_paste", WaxPasteItem::new, new Item.Properties().enchantable(15).component(DataComponents.TOOL, new Tool(List.of(), 1.0F, 1, true)).durability(128));
    public static final Item WET_WIPE = SLibRegistries.registerItem("wet_wipe", WetWipeItem::new, new Item.Properties().enchantable(15).component(DataComponents.TOOL, new Tool(List.of(), 1.0F, 1, true)).durability(16));
    public static final Item WAX_GOGGLES = SLibRegistries.registerItem("wax_goggles", Item::new, new Item.Properties().stacksTo(1).component(ModDataComponentTypes.GOGGLE_HEIGHT, 1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));

    // astral stuff
    public static final Item MOTH_FLUFF = SLibRegistries.registerItem("moth_fluff");
    public static final Item MOTH_SPAWN_EGG = SLibRegistries.registerItem("moth_spawn_egg", SpawnEggItem::new, new Item.Properties().spawnEgg(ModEntities.MOTH));

    public static final Item ONYX_CRYSTAL = SLibRegistries.registerItem("onyx_crystal");
    public static final Item GOLDEN_FLASK = SLibRegistries.registerItem("golden_flask");
    public static final Item RECALL_POTION = SLibRegistries.registerItem("recall_potion", RecallPotionItem::new, new Item.Properties().stacksTo(1).usingConvertsTo(GOLDEN_FLASK).component(DataComponents.CONSUMABLE, Consumables.DEFAULT_DRINK));
    public static final Item MIRROR_OF_SCYRING = SLibRegistries.registerItem("mirror_of_scrying", MirrorItem::new, new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON));
    public static final Item LOCKET_OF_TINEA = SLibRegistries.registerItem("locket_of_tinea", MirrorItem::new, new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON));
    public static final Item SHIMMERING_BUCKET = SLibRegistries.registerItem("shimmering_bucket", ShimmeringBucketItem::new, new Item.Properties().stacksTo(1));

    public static final Item ONYX_BLOCK = SLibRegistries.registerBlockItem("onyx_block", ModBlocks.ONYX_BLOCK);
    public static final Item NETHER_ONYX_ORE = SLibRegistries.registerBlockItem("nether_onyx_ore", ModBlocks.NETHER_ONYX_ORE);
    public static final Item PORTER = SLibRegistries.registerBlockItem("porter", ModBlocks.PORTER);

    // ornate
    public static final Item HAT_STAND = SLibRegistries.registerBlockItem("hat_stand", ModBlocks.HAT_STAND);
    public static final Item COMBAT_DUMMY = SLibRegistries.registerItem("combat_dummy", CombatDummyItem::new, new Item.Properties().stacksTo(16));

    public static final Item TOP_HAT = SLibRegistries.registerItem("top_hat", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item BOWSER_TOP_HAT = SLibRegistries.registerItem("bowser_top_hat", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item SANTA_HAT = SLibRegistries.registerItem("santa_hat", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item CRAZY_CAP = SLibRegistries.registerItem("crazy_cap", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item DIMMADONE = SLibRegistries.registerItem("dimmadone", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item SALMON_HAT = SLibRegistries.registerItem("salmon_hat", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item BASEBALL_CAP = SLibRegistries.registerItem("baseball_cap", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));

    public static final Item CAT_EARS = SLibRegistries.registerItem("cat_ears", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item BUNNY_EARS = SLibRegistries.registerItem("bunny_ears", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item MOTH_ANTENNAE = SLibRegistries.registerItem("moth_antennae", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item HORNS = SLibRegistries.registerItem("horns", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item WHISKERS = SLibRegistries.registerItem("whiskers", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));

    public static final Item PINK_FLOWER_CROWN = SLibRegistries.registerItem("pink_flower_crown", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item FALL_FLOWER_CROWN = SLibRegistries.registerItem("fall_flower_crown", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item TRANS_FLOWER_CROWN = SLibRegistries.registerItem("trans_flower_crown", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item BLACK_ROSE_FLOWER_CROWN = SLibRegistries.registerItem("black_rose_flower_crown", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item BLUE_FLOWER_CROWN = SLibRegistries.registerItem("blue_flower_crown", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item DAWN_FLOWER_CROWN = SLibRegistries.registerItem("dawn_flower_crown", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item DARK_ROSE_FLOWER_CROWN = SLibRegistries.registerItem("dark_rose_flower_crown", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item EYEBLOSSOM_FLOWER_CROWN = SLibRegistries.registerItem("eyeblossom_flower_crown", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item GREEN_FLOWER_CROWN = SLibRegistries.registerItem("green_flower_crown", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item LUCKY_FLOWER_CROWN = SLibRegistries.registerItem("lucky_flower_crown", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item PURPLE_FLOWER_CROWN = SLibRegistries.registerItem("purple_flower_crown", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item RED_FLOWER_CROWN = SLibRegistries.registerItem("red_flower_crown", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item ROSE_GOLD_FLOWER_CROWN = SLibRegistries.registerItem("rose_gold_flower_crown", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item ROYAL_FLOWER_CROWN = SLibRegistries.registerItem("royal_flower_crown", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));

    // ornate masks
    public static final Item EMPTY_MASK = SLibRegistries.registerItem("empty_mask", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item JOYOUS_MASK = SLibRegistries.registerItem("joyous_mask", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item SAD_MASK = SLibRegistries.registerItem("sad_mask", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item FLUSHED_MASK = SLibRegistries.registerItem("flushed_mask", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item ANGRY_MASK = SLibRegistries.registerItem("angry_mask", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item EVIL_MASK = SLibRegistries.registerItem("evil_mask", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item SHY_MASK = SLibRegistries.registerItem("shy_mask", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item STONE_MASK = SLibRegistries.registerItem("stone_mask", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item SLASHER_MASK = SLibRegistries.registerItem("slasher_mask", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));

    public static void init() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register((itemGroup) -> {
                itemGroup.addAfter(Items.BONE_MEAL, WAX_PASTE, WET_WIPE);
                itemGroup.addAfter(Items.SADDLE, WAX_GOGGLES);
            }
        );
    }
}
