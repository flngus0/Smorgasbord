package flingus.smorgasbord.client.datagen.provider;

import flingus.smorgasbord.Smorgasbord;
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

        exporter.add(ModSounds.CROWBAR_HIT, SoundTypeBuilder.of()
                .subtitle("subtitles.smorgasbord.item.crowbar.hit")
                .sound(SoundTypeBuilder.EntryBuilder.create(SoundTypeBuilder.RegistrationType.FILE, Smorgasbord.id("crowbar_hit1")))
                .sound(SoundTypeBuilder.EntryBuilder.create(SoundTypeBuilder.RegistrationType.FILE, Smorgasbord.id("crowbar_hit2")))
        );

        exporter.add(ModSounds.CHAIR_SQUEAK, SoundTypeBuilder.of()
                .subtitle("subtitles.smorgasbord.entity.office_chair.squeak")
                .sound(SoundTypeBuilder.EntryBuilder.create(SoundTypeBuilder.RegistrationType.FILE, Smorgasbord.id("chair_squeak")))
        );

        exporter.add(ModSounds.EXTRACTINATOR_AMBIENT, SoundTypeBuilder.of()
                .subtitle("subtitles.smorgasbord.block.extractinator.ambient")
                .sound(SoundTypeBuilder.EntryBuilder.create(SoundTypeBuilder.RegistrationType.FILE, Smorgasbord.id("extractinator_ambient")))
        );

        exporter.add(ModSounds.SERVICE_BELL_USE, SoundTypeBuilder.of()
                .subtitle("subtitles.smorgasbord.block.service_bell.use")
                .sound(SoundTypeBuilder.EntryBuilder.create(SoundTypeBuilder.RegistrationType.FILE, Smorgasbord.id("service_bell_ring")))
        );
    }

    @Override
    public String getName() {
        return "Smorgasbord Sounds";
    }
}
