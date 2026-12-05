package flingus.smorgasbord.util;

import dev.emi.trinkets.api.TrinketComponent;
import dev.emi.trinkets.api.TrinketsApi;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.Optional;

public final class TrinketsCompatUtil {
    private TrinketsCompatUtil() {}

    public static void copyTrinkets(LivingEntity source, LivingEntity target) {
        Optional<TrinketComponent> sourceOpt = TrinketsApi.getTrinketComponent(source);
        Optional<TrinketComponent> targetOpt = TrinketsApi.getTrinketComponent(target);
        if (sourceOpt.isEmpty() || targetOpt.isEmpty()) {
            return;
        }

        TrinketComponent sourceComp = sourceOpt.get();
        TrinketComponent targetComp = targetOpt.get();

        sourceComp.getAllEquipped().forEach(tuple -> {
            var slotRef = tuple.getA();
            ItemStack stack = tuple.getB();
            if (stack.isEmpty()) {
                return;
            }

            String groupName = slotRef.inventory().getSlotType().getGroup();
            String slotName = slotRef.inventory().getSlotType().getName();
            var targetGroup = targetComp.getInventory().get(groupName);
            if (targetGroup != null) {
                var targetInv = targetGroup.get(slotName);
                if (targetInv != null && slotRef.index() < targetInv.getContainerSize()) {
                    targetInv.setItem(slotRef.index(), stack.copy());
                }
            }
        });
    }
}