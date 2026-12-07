package flingus.smorgasbord.client.event;

import flingus.smorgasbord.client.util.PorterChargeHelper;
import moriyashiine.strawberrylib.api.event.client.DisableHudBarEvent;
import net.fabricmc.fabric.api.util.TriState;
import net.minecraft.world.entity.player.Player;

public class PorterChargeHudEvent implements DisableHudBarEvent {
    @Override
    public TriState shouldDisableHudBar(Player player) {
        if (player != null && !player.isSpectator() && PorterChargeHelper.getChargeProgress(player) > 0.0f) {
            return TriState.TRUE;
        }
        return TriState.DEFAULT;
    }
}