package flingus.smorgasbord.client.compat;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import nl.enjarai.showmeyourskin.ShowMeYourSkinClient;
import nl.enjarai.showmeyourskin.config.ArmorConfig;

public final class ShowMeYourSkinCompat {
    private ShowMeYourSkinCompat() {}

    public static boolean isHeadArmorVisible(LivingEntityRenderState state) {
        if (!FabricLoader.getInstance().isModLoaded("showmeyourskin")) {
            return true;
        }
        return Impl.isHeadArmorVisible(state);
    }

    private static final class Impl {
        private static boolean isHeadArmorVisible(LivingEntityRenderState state) {
            ArmorConfig config = state.getData(ShowMeYourSkinClient.ARMOR_CONFIG_KEY);
            return config == null || config.head.base();
        }
    }
}