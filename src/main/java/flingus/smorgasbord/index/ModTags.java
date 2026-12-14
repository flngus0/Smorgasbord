package flingus.smorgasbord.index;

import flingus.smorgasbord.Smorgasbord;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static final TagKey<Block> WAX_LOCKABLE = create("wax_lockable");
    public static final TagKey<Block> ATTACK_INTERACTABLE = create("attack_interactable");
    public static final TagKey<Block> MOTH_INTERACTABLE = create("moth_interactable");

    public static final TagKey<Item> SCALED_HATS = createItem("scaled_hats");
    public static final TagKey<Item> HATS = createItem("hats");
    public static final TagKey<Item> MASKS = createItem("masks");

    public static final TagKey<Item> MOTH_USABLE = createItem("moth_usable");
    public static final TagKey<Item> CAN_BE_PICKED_UP_BY_MOTHS = createItem("can_be_picked_up_by_moths");

    private static TagKey<Block> create(String string) {
        return TagKey.create(Registries.BLOCK, Smorgasbord.id(string));
    }

    private static TagKey<Item> createItem(String string) {
        return TagKey.create(Registries.ITEM, Smorgasbord.id(string));
    }
}
