package flingus.smorgasbord.client.datagen;

import flingus.smorgasbord.client.datagen.provider.HatModelProvider;
import flingus.smorgasbord.client.datagen.provider.ModLangProvider;
import flingus.smorgasbord.client.datagen.provider.ModModelProvider;
import flingus.smorgasbord.client.datagen.provider.ModRecipeProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class SmorgasbordDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(ModModelProvider::new);
        pack.addProvider(ModRecipeProvider::new);
        pack.addProvider(ModLangProvider::new);
        pack.addProvider((FabricDataGenerator.Pack.Factory<HatModelProvider>) HatModelProvider::new);
	}
}
