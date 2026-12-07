package flingus.smorgasbord.index;

import moriyashiine.strawberrylib.api.module.SLibRegistries;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static final SoundEvent PORTER_CHARGE = SLibRegistries.registerSoundEvent("block.porter.charge");
    public static final SoundEvent PORTER_LINK = SLibRegistries.registerSoundEvent("block.porter.link");
    public static final SoundEvent PORTER_UNLINK = SLibRegistries.registerSoundEvent("block.porter.unlink");
    public static final SoundEvent PORTER_TELEPORT = SLibRegistries.registerSoundEvent("block.porter.teleport");

    public static void init(){}
}
