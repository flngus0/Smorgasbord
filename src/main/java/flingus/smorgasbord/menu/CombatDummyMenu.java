package flingus.smorgasbord.menu;

import flingus.smorgasbord.entity.CombatDummyEntity;
import flingus.smorgasbord.index.ModMenuTypes;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ArmorSlot;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import org.jetbrains.annotations.Nullable;

public class CombatDummyMenu extends AbstractContainerMenu {
    private final Container inventory;
    private final @Nullable CombatDummyEntity dummy;

    public CombatDummyMenu(int containerId, Inventory playerInventory, CombatDummyEntity dummy) {
        this(containerId, playerInventory, dummy.inventory, dummy);
    }

    public CombatDummyMenu(int containerId, Inventory playerInventory, int dummyId) {
        this(containerId, playerInventory, resolveDummy(playerInventory, dummyId) != null ? resolveDummy(playerInventory, dummyId).inventory : new SimpleContainer(8), resolveDummy(playerInventory, dummyId));
    }

    private static @Nullable CombatDummyEntity resolveDummy(Inventory playerInventory, int dummyId) {
        return playerInventory.player.level().getEntity(dummyId) instanceof CombatDummyEntity dummy ? dummy : null;
    }

    private CombatDummyMenu(int containerId, Inventory playerInventory, Container inventory, @Nullable CombatDummyEntity dummy) {
        super(ModMenuTypes.COMBAT_DUMMY_MENU, containerId);

        checkContainerSize(inventory, 8);

        this.inventory = inventory;
        this.dummy = dummy;

        inventory.startOpen(playerInventory.player);

        this.addSlot(new Slot(inventory, 0, 27, 62) {
            @Override
            public @Nullable Identifier getNoItemIcon() {
                return Identifier.withDefaultNamespace("container/slot/sword");
            }
        });

        this.addSlot(new Slot(inventory, 1, 114, 62) {
            @Override
            public @Nullable Identifier getNoItemIcon() {
                return Identifier.withDefaultNamespace("container/slot/shield");
            }
        });

        if(dummy == null) return;

        this.addSlot(new ArmorSlot(inventory, dummy, EquipmentSlot.HEAD, 2, 45, 8, Identifier.withDefaultNamespace("container/slot/helmet")));
        this.addSlot(new ArmorSlot(inventory, dummy, EquipmentSlot.CHEST, 3, 45, 26, Identifier.withDefaultNamespace("container/slot/chestplate")));
        this.addSlot(new ArmorSlot(inventory, dummy, EquipmentSlot.LEGS, 4, 45, 44, Identifier.withDefaultNamespace("container/slot/leggings")));
        this.addSlot(new ArmorSlot(inventory, dummy, EquipmentSlot.FEET, 5, 45, 62, Identifier.withDefaultNamespace("container/slot/boots")));

        this.addSlot(new DummyTrinketSlot(inventory, 6, 114, 8, 1, this.dummy));
        this.addSlot(new DummyTrinketSlot(inventory, 7, 114, 26, 0, this.dummy));

        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                this.addSlot(new Slot(playerInventory, column + row * 9 + 9, 8 + column * 18, 84 + row * 18));
            }
        }
        for (int column = 0; column < 9; column++) {
            this.addSlot(new Slot(playerInventory, column, 8 + column * 18, 142));
        }
    }

    public @Nullable CombatDummyEntity getDummy() {
        return this.dummy;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);

        if (slot == null || !slot.hasItem()) {
            return ItemStack.EMPTY;
        }

        ItemStack stack = slot.getItem();
        ItemStack result = stack.copy();

        if (index < 8) {
            if (!this.moveItemStackTo(stack, 8, 44, true)) {
                return ItemStack.EMPTY;
            }
        }
        else {
            Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
            int targetSlot = -1;

            if (equippable != null) {
                targetSlot = switch (equippable.slot()) {
                    case HEAD -> 2;
                    case CHEST -> 3;
                    case LEGS -> 4;
                    case FEET -> 5;
                    case OFFHAND -> 1;
                    default -> -1;
                };
            }

            boolean moved = false;

            if (targetSlot != -1 && !this.slots.get(targetSlot).hasItem()) {
                moved = this.moveItemStackTo(stack, targetSlot, targetSlot + 1, false);
            }
            else {
                for (int slotIndex = 6; slotIndex <= 7; slotIndex++) {
                    Slot trinketSlot = this.slots.get(slotIndex);
                    if (!trinketSlot.hasItem() && trinketSlot.mayPlace(stack)) {
                        moved = this.moveItemStackTo(stack, slotIndex, slotIndex + 1, false);
                        break;
                    }
                }

                if (!moved && targetSlot == -1) {
                    moved = this.moveItemStackTo(stack, 0, 1, false);
                }
            }

            if (!moved) {
                return ItemStack.EMPTY;
            }
        }

        if (stack.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        }
        else {
            slot.setChanged();
        }

        if (stack.getCount() == result.getCount()) {
            return ItemStack.EMPTY;
        }

        slot.onTake(player, stack);
        return result;
    }

    @Override
    public boolean stillValid(Player player) {
        if (this.dummy == null) {
            return true;
        }

        return !this.dummy.isRemoved() && player.distanceToSqr(this.dummy) <= 64.0;
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        this.inventory.stopOpen(player);
    }
}