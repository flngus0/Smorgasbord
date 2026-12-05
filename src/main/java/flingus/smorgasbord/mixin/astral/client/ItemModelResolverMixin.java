package flingus.smorgasbord.mixin.astral.client;

import flingus.smorgasbord.Smorgasbord;
import flingus.smorgasbord.index.ModItems;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.Objects;
import java.util.UUID;

@Mixin(ItemModelResolver.class)
public class ItemModelResolverMixin {
    @ModifyVariable(method = "appendItemLayers", at = @At(value = "STORE", ordinal = 0), ordinal = 0)
    private Identifier smorgasbord$astral$tineaLocketModel(Identifier identifier, ItemStackRenderState itemStackRenderState, ItemStack itemStack, ItemDisplayContext itemDisplayContext, @Nullable Level level, @Nullable ItemOwner itemOwner, int i) {
        if(itemOwner != null && identifier != null && itemStack.is(ModItems.MIRROR_OF_SCYRING) && Objects.requireNonNull(itemOwner.asLivingEntity()).getUUID().equals(UUID.fromString("0ec5dee7-d32a-44db-9b9d-c03b05459c65"))) {
            return Smorgasbord.id("locket_of_tinea");
        }
        return identifier;
    }
}