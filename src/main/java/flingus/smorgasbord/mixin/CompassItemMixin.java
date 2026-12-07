package flingus.smorgasbord.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import flingus.smorgasbord.index.ModDataComponentTypes;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.item.CompassItem;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CompassItem.class)
public class CompassItemMixin {
    @WrapOperation(method = "getName", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;has(Lnet/minecraft/core/component/DataComponentType;)Z"))
    private boolean smorgasbord$ignoreLodestoneNameWhenLinking(ItemStack stack, DataComponentType<?> componentType, Operation<Boolean> original) {
        if (stack.has(ModDataComponentTypes.LINK_SOURCE)) {
            return false;
        }
        return original.call(stack, componentType);
    }
}