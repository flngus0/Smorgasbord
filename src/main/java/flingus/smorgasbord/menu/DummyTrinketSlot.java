package flingus.smorgasbord.menu;

import dev.emi.trinkets.api.*;
import flingus.smorgasbord.Smorgasbord;
import flingus.smorgasbord.entity.CombatDummyEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.Comparator;
import java.util.List;

public class DummyTrinketSlot extends Slot {
    private final int trinketSlotIndex;
    private final @Nullable CombatDummyEntity dummy;

    public DummyTrinketSlot(Container container, int index, int x, int y, int trinketSlotIndex, @Nullable CombatDummyEntity dummy) {
        super(container, index, x, y);
        this.trinketSlotIndex = trinketSlotIndex;
        this.dummy = dummy;
    }

    private @Nullable TrinketInventory getTrinketInventory() {
        if (this.dummy == null) {
            return null;
        }
        return TrinketsApi.getTrinketComponent(this.dummy)
                .map(component -> {
                    List<TrinketInventory> slots = component.getInventory().values().stream()
                            .flatMap(group -> group.values().stream())
                            .filter(inv -> inv.getContainerSize() > 0)
                            .sorted(Comparator.comparingInt(inv -> inv.getSlotType().getOrder()))
                            .toList();
                    return this.trinketSlotIndex < slots.size() ? slots.get(this.trinketSlotIndex) : null;
                })
                .orElse(null);
    }

    private static boolean matchesSlotTag(ItemStack stack, SlotType slotType) {
        TagKey<Item> fullSlotTag = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("trinkets", slotType.getId()));
        TagKey<Item> groupTag = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("trinkets", slotType.getGroup()));
        return stack.is(fullSlotTag) || stack.is(groupTag);
    }

    private boolean canStackFitSlot(ItemStack stack, @Nullable TrinketInventory trinketInv) {
        if (stack.isEmpty() || this.dummy == null || trinketInv == null) {
            return false;
        }

        SlotType slotType = trinketInv.getSlotType();
        if (!matchesSlotTag(stack, slotType)) {
            return false;
        }

        Trinket trinket = TrinketsApi.getTrinket(stack.getItem());
        return trinket.canEquip(stack, new SlotReference(trinketInv, 0), this.dummy);
    }

    private void syncToTrinketInventory(ItemStack stack) {
        if (this.dummy == null || this.dummy.level().isClientSide()) {
            return;
        }
        TrinketInventory trinketInv = this.getTrinketInventory();
        if (trinketInv == null) {
            return;
        }
        ItemStack current = trinketInv.getItem(0);
        if (!ItemStack.matches(current, stack)) {
            trinketInv.setItem(0, stack.copy());
            trinketInv.setChanged();
        }
    }

    @Override
    public @Nullable Identifier getNoItemIcon() {
        TrinketInventory inventory = this.getTrinketInventory();

        if (inventory != null) return Smorgasbord.id("container/slot/" + inventory.getSlotType().getName());

        return this.trinketSlotIndex == 1 ? Smorgasbord.id("container/slot/hat") : Smorgasbord.id("container/slot/face");
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        return this.canStackFitSlot(stack, this.getTrinketInventory());
    }

    @Override
    public boolean mayPickup(Player player) {
        ItemStack stack = this.getItem();
        TrinketInventory trinketInv = this.getTrinketInventory();
        if (stack.isEmpty() || trinketInv == null) {
            return true;
        }
        return TrinketsApi.getTrinket(stack.getItem())
                .canUnequip(stack, new SlotReference(trinketInv, 0), this.dummy);
    }

    @Override
    public void set(ItemStack stack) {
        super.set(stack);
        this.syncToTrinketInventory(stack);
    }

    @Override
    public void setChanged() {
        super.setChanged();
        this.syncToTrinketInventory(this.getItem());
    }

    @Override
    public void onTake(Player player, ItemStack stack) {
        super.onTake(player, stack);
        this.syncToTrinketInventory(this.getItem());
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }
}