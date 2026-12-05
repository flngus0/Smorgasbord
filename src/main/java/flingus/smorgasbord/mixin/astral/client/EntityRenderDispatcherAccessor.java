package flingus.smorgasbord.mixin.astral.client;

import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.resources.model.AtlasManager;
import net.minecraft.client.resources.model.EquipmentAssetManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(EntityRenderDispatcher.class)
public interface EntityRenderDispatcherAccessor {
    @Accessor("equipmentAssets")
    EquipmentAssetManager smorgasbord$astral$getEquipmentAssets();

    @Accessor("atlasManager")
    AtlasManager smorgasbord$astral$getAtlasManager();
}