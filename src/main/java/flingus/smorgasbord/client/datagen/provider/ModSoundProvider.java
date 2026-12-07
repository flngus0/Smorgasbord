package flingus.smorgasbord.client.datagen.provider;

import flingus.smorgasbord.index.ModSounds;
import net.fabricmc.fabric.api.client.datagen.v1.builder.SoundTypeBuilder;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricSoundsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.sounds.SoundEvents;

import java.util.concurrent.CompletableFuture;

public class ModSoundProvider extends FabricSoundsProvider {
    public ModSoundProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registryLookup, SoundExporter exporter) {
        exporter.add(ModSounds.PORTER_CHARGE, SoundTypeBuilder.of()
                .subtitle("subtitles.smorgasbord.block.porter.charge")
                .sound(SoundTypeBuilder.EntryBuilder.ofEvent(SoundEvents.BEACON_ACTIVATE))
        );
        exporter.add(ModSounds.PORTER_LINK, SoundTypeBuilder.of()
                .subtitle("subtitles.smorgasbord.block.porter.link")
                .sound(SoundTypeBuilder.EntryBuilder.ofEvent(SoundEvents.LODESTONE_COMPASS_LOCK))
        );
        exporter.add(ModSounds.PORTER_UNLINK, SoundTypeBuilder.of()
                .subtitle("subtitles.smorgasbord.block.porter.unlink")
                .sound(SoundTypeBuilder.EntryBuilder.ofEvent(SoundEvents.BEACON_DEACTIVATE))
        );
        exporter.add(ModSounds.PORTER_TELEPORT, SoundTypeBuilder.of()
                .subtitle("subtitles.smorgasbord.block.porter.teleport")
                .sound(SoundTypeBuilder.EntryBuilder.ofEvent(SoundEvents.PLAYER_TELEPORT))
        );
    }


    @Override
    public String getName() {
        return "Smorgasbord Sounds";
    }
}
