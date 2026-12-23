package flingus.smorgasbord.index;

import flingus.smorgasbord.Smorgasbord;
import flingus.smorgasbord.item.*;
import moriyashiine.strawberrylib.api.module.SLibRegistries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.equipment.Equippable;

import java.util.List;

public class ModItems {
    public static final Item LUMBERMILL = SLibRegistries.registerBlockItem("lumbermill", ModBlocks.LUMBERMILL);
    public static final Item GOLDEN_SERVICE_BELL = SLibRegistries.registerBlockItem("golden_service_bell", ModBlocks.GOLDEN_SERVICE_BELL);
    public static final Item CAST_IRON_SERVICE_BELL = SLibRegistries.registerBlockItem("cast_iron_service_bell", ModBlocks.CAST_IRON_SERVICE_BELL);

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
    public static final Item MOTH_FLUFF_BLOCK = SLibRegistries.registerBlockItem("moth_fluff_block", ModBlocks.MOTH_FLUFF_BLOCK);

    // ornate
    public static final Item HAT_STAND = SLibRegistries.registerBlockItem("hat_stand", ModBlocks.HAT_STAND);
    public static final Item COMBAT_DUMMY = SLibRegistries.registerItem("combat_dummy", CombatDummyItem::new, new Item.Properties().stacksTo(16));
    public static final Item OFFICE_CHAIR = SLibRegistries.registerItem("office_chair", OfficeChairItem::new);

    public static final Item TOP_HAT = SLibRegistries.registerItem("top_hat", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item BOWSER_TOP_HAT = SLibRegistries.registerItem("bowser_top_hat", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item SANTA_HAT = SLibRegistries.registerItem("santa_hat", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item CRAZY_CAP = SLibRegistries.registerItem("crazy_cap", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item DIMMADONE = SLibRegistries.registerItem("dimmadone", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item SALMON_HAT = SLibRegistries.registerItem("salmon_hat", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item BASEBALL_CAP = SLibRegistries.registerItem("baseball_cap", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item SUMMERTIME_HAT = SLibRegistries.registerItem("summertime_hat", Item::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));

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

    // uranium,... yummemrs..
    public static final Item RAW_URANIUM = SLibRegistries.registerItem("raw_uranium");
    public static final Item RAW_URANIUM_BLOCK = SLibRegistries.registerBlockItem("raw_uranium_block", ModBlocks.RAW_URANIUM_BLOCK);

    public static final Item URANIUM_ROD = SLibRegistries.registerItem("uranium_rod", new Item.Properties().stacksTo(16));
    public static final Item URANIUM_ROD_BLOCK = SLibRegistries.registerBlockItem("uranium_rod_block", ModBlocks.URANIUM_ROD_BLOCK);

    public static final Item EXTRACTINATOR = SLibRegistries.registerBlockItem("extractinator", ModBlocks.EXTRACTINATOR);
    public static final Item CRUNCHER = SLibRegistries.registerBlockItem("cruncher", ModBlocks.CRUNCHER);

    public static final Item ROACH_SPAWN_EGG = SLibRegistries.registerItem("roach_spawn_egg", SpawnEggItem::new, new Item.Properties().spawnEgg(ModEntities.ROACH));

    // cast iron
    public static final Item CAST_IRON_INGOT = SLibRegistries.registerItem("cast_iron_ingot");
    public static final Item CAST_IRON_NUGGET = SLibRegistries.registerItem("cast_iron_nugget");
    public static final Item CAST_IRON_BLOCK = SLibRegistries.registerBlockItem("cast_iron_block", ModBlocks.CAST_IRON_BLOCK);
    public static final Item CUT_CAST_IRON = SLibRegistries.registerBlockItem("cut_cast_iron", ModBlocks.CUT_CAST_IRON);
    public static final Item CUT_CAST_IRON_STAIRS = SLibRegistries.registerBlockItem("cut_cast_iron_stairs", ModBlocks.CUT_CAST_IRON_STAIRS);
    public static final Item CUT_CAST_IRON_SLAB = SLibRegistries.registerBlockItem("cut_cast_iron_slab", ModBlocks.CUT_CAST_IRON_SLAB);
    public static final Item CAST_IRON_GRATE = SLibRegistries.registerBlockItem("cast_iron_grate", ModBlocks.CAST_IRON_GRATE);
    public static final Item CAST_IRON_DOOR = SLibRegistries.registerBlockItem("cast_iron_door", ModBlocks.CAST_IRON_DOOR);
    public static final Item CAST_IRON_TRAPDOOR = SLibRegistries.registerBlockItem("cast_iron_trapdoor", ModBlocks.CAST_IRON_TRAPDOOR);

    public static final Item CROWBAR = SLibRegistries.registerItem("crowbar", CrowbarItem::new, new Item.Properties().component(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder().add(Attributes.ATTACK_DAMAGE, new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 7.0, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND).add(Attributes.ATTACK_SPEED, new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -3.1, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND).add(Attributes.ATTACK_KNOCKBACK, new AttributeModifier(Smorgasbord.id("attack_knockback"), 1.5, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND).build()).stacksTo(1).durability(250));
    public static final Item SCIENCE_GOGGLES = SLibRegistries.registerItem("science_goggles", Item::new, new Item.Properties().stacksTo(1).component(ModDataComponentTypes.GOGGLE_HEIGHT, 1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));

    // random tung blocsk
    public static final Item MARBLE = SLibRegistries.registerBlockItem("marble", ModBlocks.MARBLE);
    public static final Item MARBLE_STAIRS = SLibRegistries.registerBlockItem("marble_stairs", ModBlocks.MARBLE_STAIRS);
    public static final Item MARBLE_SLAB = SLibRegistries.registerBlockItem("marble_slab", ModBlocks.MARBLE_SLAB);
    public static final Item MARBLE_WALL = SLibRegistries.registerBlockItem("marble_wall", ModBlocks.MARBLE_WALL);

    public static final Item COBBLED_MARBLE = SLibRegistries.registerBlockItem("cobbled_marble", ModBlocks.COBBLED_MARBLE);
    public static final Item COBBLED_MARBLE_STAIRS = SLibRegistries.registerBlockItem("cobbled_marble_stairs", ModBlocks.COBBLED_MARBLE_STAIRS);
    public static final Item COBBLED_MARBLE_SLAB = SLibRegistries.registerBlockItem("cobbled_marble_slab", ModBlocks.COBBLED_MARBLE_SLAB);
    public static final Item COBBLED_MARBLE_WALL = SLibRegistries.registerBlockItem("cobbled_marble_wall", ModBlocks.COBBLED_MARBLE_WALL);

    public static final Item CHISELED_MARBLE = SLibRegistries.registerBlockItem("chiseled_marble", ModBlocks.CHISELED_MARBLE);

    public static final Item POLISHED_MARBLE = SLibRegistries.registerBlockItem("polished_marble", ModBlocks.POLISHED_MARBLE);
    public static final Item POLISHED_MARBLE_STAIRS = SLibRegistries.registerBlockItem("polished_marble_stairs", ModBlocks.POLISHED_MARBLE_STAIRS);
    public static final Item POLISHED_MARBLE_SLAB = SLibRegistries.registerBlockItem("polished_marble_slab", ModBlocks.POLISHED_MARBLE_SLAB);
    public static final Item POLISHED_MARBLE_WALL = SLibRegistries.registerBlockItem("polished_marble_wall", ModBlocks.POLISHED_MARBLE_WALL);

    public static final Item POLISHED_MARBLE_BRICKS = SLibRegistries.registerBlockItem("polished_marble_bricks", ModBlocks.POLISHED_MARBLE_BRICKS);
    public static final Item POLISHED_MARBLE_BRICK_STAIRS = SLibRegistries.registerBlockItem("polished_marble_brick_stairs", ModBlocks.POLISHED_MARBLE_BRICK_STAIRS);
    public static final Item POLISHED_MARBLE_BRICK_SLAB = SLibRegistries.registerBlockItem("polished_marble_brick_slab", ModBlocks.POLISHED_MARBLE_BRICK_SLAB);
    public static final Item POLISHED_MARBLE_BRICK_WALL = SLibRegistries.registerBlockItem("polished_marble_brick_wall", ModBlocks.POLISHED_MARBLE_BRICK_WALL);

    public static final Item CUT_MARBLE = SLibRegistries.registerBlockItem("cut_marble", ModBlocks.CUT_MARBLE);
    public static final Item CUT_MARBLE_STAIRS = SLibRegistries.registerBlockItem("cut_marble_stairs", ModBlocks.CUT_MARBLE_STAIRS);
    public static final Item CUT_MARBLE_SLAB = SLibRegistries.registerBlockItem("cut_marble_slab", ModBlocks.CUT_MARBLE_SLAB);

    public static final Item MARBLE_PILLAR = SLibRegistries.registerBlockItem("marble_pillar", ModBlocks.MARBLE_PILLAR);

    public static void init() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register((itemGroup) -> {
                itemGroup.addAfter(Items.BONE_MEAL, WAX_PASTE, WET_WIPE);
                itemGroup.addAfter(Items.SADDLE, WAX_GOGGLES);
            }
        );
    }
}
