package flingus.smorgasbord.client.render.state;

import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;

public interface ModRenderStateDataKeys {
    RenderStateDataKey<Boolean> ASTRAL_PROJECTING = RenderStateDataKey.create(() -> "AstralProjecting");
}
