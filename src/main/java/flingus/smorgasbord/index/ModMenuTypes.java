package flingus.smorgasbord.index;

import flingus.smorgasbord.menu.CombatDummyMenu;
import flingus.smorgasbord.menu.LumbermillMenu;
import moriyashiine.strawberrylib.api.module.SLibRegistries;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;

public class ModMenuTypes {
    public static final MenuType<CombatDummyMenu> COMBAT_DUMMY_MENU = SLibRegistries.registerScreenHandlerType("combat_dummy", new ExtendedScreenHandlerType<>(CombatDummyMenu::new, ByteBufCodecs.VAR_INT));
    public static final MenuType<LumbermillMenu> LUMBERMILL_MENU = SLibRegistries.registerScreenHandlerType("lumbermill", new MenuType<>(LumbermillMenu::new, FeatureFlags.VANILLA_SET));

    public static void init(){}
}
