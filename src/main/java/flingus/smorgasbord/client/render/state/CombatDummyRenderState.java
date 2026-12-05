package flingus.smorgasbord.client.render.state;

import net.minecraft.client.renderer.entity.state.ArmorStandRenderState;
import net.minecraft.world.entity.AnimationState;

import java.util.UUID;

public class CombatDummyRenderState extends ArmorStandRenderState {
    public int animId;
    public UUID uuid;
    public AnimationState hitState;
}