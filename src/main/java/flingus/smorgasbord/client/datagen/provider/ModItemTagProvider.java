package flingus.smorgasbord.client.datagen.provider;

import flingus.smorgasbord.index.ModItems;
import flingus.smorgasbord.index.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        valueLookupBuilder(ModTags.MOTH_USABLE).add(ModItems.CROWBAR, ModItems.MIRROR_OF_SCYRING, ModItems.LOCKET_OF_TINEA, Items.WRITABLE_BOOK, Items.WRITTEN_BOOK).addOptionalTag(ConventionalItemTags.FOODS);
        valueLookupBuilder(ModTags.CAN_BE_PICKED_UP_BY_MOTHS).addOptionalTag(ItemTags.BUNDLES).add(ModItems.LOCKET_OF_TINEA, ModItems.MIRROR_OF_SCYRING, Items.WRITABLE_BOOK, Items.WRITTEN_BOOK);
    }
}
