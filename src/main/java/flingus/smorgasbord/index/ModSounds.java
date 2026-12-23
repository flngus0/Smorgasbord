package flingus.smorgasbord.index;

import moriyashiine.strawberrylib.api.module.SLibRegistries;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static final SoundEvent PORTER_CHARGE = SLibRegistries.registerSoundEvent("block.porter.charge");
    public static final SoundEvent PORTER_LINK = SLibRegistries.registerSoundEvent("block.porter.link");
    public static final SoundEvent PORTER_UNLINK = SLibRegistries.registerSoundEvent("block.porter.unlink");
    public static final SoundEvent PORTER_TELEPORT = SLibRegistries.registerSoundEvent("block.porter.teleport");
    public static final SoundEvent CROWBAR_HIT = SLibRegistries.registerSoundEvent("item.crowbar.hit");
    public static final SoundEvent CHAIR_SQUEAK = SLibRegistries.registerSoundEvent("entity.office_chair.squeak");
    public static final SoundEvent SERVICE_BELL_USE = SLibRegistries.registerSoundEvent("block.service_bell.use");
    public static final SoundEvent EXTRACTINATOR_AMBIENT = SLibRegistries.registerSoundEvent("block.extractinator.ambient");

    public static void init(){}
}
