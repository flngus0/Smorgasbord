package flingus.smorgasbord.menu;

import flingus.smorgasbord.index.ModBlocks;
import flingus.smorgasbord.index.ModMenuTypes;
import flingus.smorgasbord.index.ModRecipeTypes;
import flingus.smorgasbord.recipe.LumbermillRecipe;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.SelectableRecipe;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class LumbermillMenu extends AbstractContainerMenu {
    public static final int INPUT_SLOT = 0;
    public static final int RESULT_SLOT = 1;

    private static final int INV_SLOT_START = 2;
    private static final int INV_SLOT_END = 29;
    private static final int USE_ROW_SLOT_START = 29;
    private static final int USE_ROW_SLOT_END = 38;

    private final ContainerLevelAccess access;
    final DataSlot selectedRecipeIndex;
    private final Level level;

    private SelectableRecipe.SingleInputSet<LumbermillRecipe> recipesForInput;
    private ItemStack input;

    long lastSoundTime;

    final Slot inputSlot;
    final Slot resultSlot;

    private Runnable slotUpdateListener;

    public final Container container;
    final ResultContainer resultContainer;

    public LumbermillMenu(int containerId, Inventory inventory) {
        this(containerId, inventory, ContainerLevelAccess.NULL);
    }

    public LumbermillMenu(int containerId, Inventory inventory, ContainerLevelAccess access) {
        super(ModMenuTypes.LUMBERMILL_MENU, containerId);

        this.selectedRecipeIndex = DataSlot.standalone();
        this.recipesForInput = SelectableRecipe.SingleInputSet.empty();
        this.input = ItemStack.EMPTY;
        this.slotUpdateListener = () -> {};

        this.container = new SimpleContainer(1) {
            @Override
            public void setChanged() {
                super.setChanged();
                LumbermillMenu.this.slotsChanged(this);
                LumbermillMenu.this.slotUpdateListener.run();
            }
        };

        this.resultContainer = new ResultContainer();
        this.access = access;
        this.level = inventory.player.level();

        this.inputSlot = this.addSlot(new Slot(this.container, 0, 20, 33));

        this.resultSlot = this.addSlot(new Slot(this.resultContainer, 1, 143, 33) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }

            @Override
            public void onTake(Player player, ItemStack stack) {
                stack.onCraftedBy(player, stack.getCount());
                LumbermillMenu.this.resultContainer.awardUsedRecipes(player, this.getRelevantItems());

                ItemStack inputStack = LumbermillMenu.this.inputSlot.remove(1);

                if (!inputStack.isEmpty()) {
                    LumbermillMenu.this.setupResultSlot(LumbermillMenu.this.selectedRecipeIndex.get());
                }

                LumbermillMenu.this.access.execute((level, blockPos) -> {
                    long gameTime = level.getGameTime();

                    if (LumbermillMenu.this.lastSoundTime != gameTime) {
                        level.playSound(
                                (Entity) null,
                                blockPos,
                                SoundEvents.UI_STONECUTTER_TAKE_RESULT,
                                SoundSource.BLOCKS,
                                1.0F,
                                1.0F
                        );

                        LumbermillMenu.this.lastSoundTime = gameTime;
                    }
                });

                super.onTake(player, stack);
            }

            private List<ItemStack> getRelevantItems() {
                return List.of(LumbermillMenu.this.inputSlot.getItem());
            }
        });

        this.addStandardInventorySlots(inventory, 8, 84);
        this.addDataSlot(this.selectedRecipeIndex);
    }

    public int getSelectedRecipeIndex() {
        return this.selectedRecipeIndex.get();
    }

    public SelectableRecipe.SingleInputSet<LumbermillRecipe> getVisibleRecipes() {
        return this.recipesForInput;
    }

    public int getNumberOfVisibleRecipes() {
        return this.recipesForInput.size();
    }

    public boolean hasInputItem() {
        return this.inputSlot.hasItem() && !this.recipesForInput.isEmpty();
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(this.access, player, ModBlocks.LUMBERMILL);
    }

    @Override
    public boolean clickMenuButton(Player player, int index) {
        if (this.selectedRecipeIndex.get() == index) {
            return false;
        }

        if (this.isValidRecipeIndex(index)) {
            this.selectedRecipeIndex.set(index);
            this.setupResultSlot(index);
        }

        return true;
    }

    private boolean isValidRecipeIndex(int index) {
        return index >= 0 && index < this.recipesForInput.size();
    }

    @Override
    public void slotsChanged(Container container) {
        ItemStack stack = this.inputSlot.getItem();

        if (!stack.is(this.input.getItem())) {
            this.input = stack.copy();
            this.setupRecipeList(stack);
        }
    }

    private void setupRecipeList(ItemStack stack) {
        this.selectedRecipeIndex.set(-1);
        this.resultSlot.set(ItemStack.EMPTY);

        if (stack.isEmpty()) {
            this.recipesForInput = SelectableRecipe.SingleInputSet.empty();
            return;
        }

        List<SelectableRecipe.SingleInputEntry<LumbermillRecipe>> entries = new ArrayList<>();

        for (RecipeHolder<LumbermillRecipe> holder : this.level.recipeAccess()
                .getSynchronizedRecipes().getAllOfType(ModRecipeTypes.LUMBERMILL)) {

            LumbermillRecipe recipe = holder.value();

            if (recipe.input().test(stack)
                    && recipe.resultDisplay().isEnabled(this.level.enabledFeatures())) {
                entries.add(new SelectableRecipe.SingleInputEntry<>(
                        recipe.input(),
                        new SelectableRecipe<>(
                                recipe.resultDisplay(),
                                Optional.of(holder)
                        )
                ));
            }
        }

        entries.sort(Comparator.comparing(entry ->
                entry.recipe().recipe()
                        .map(holder -> holder.id().identifier().toString())
                        .orElse("")
        ));

        this.recipesForInput = new SelectableRecipe.SingleInputSet<>(entries);
    }

    void setupResultSlot(int index) {
        if (this.level.isClientSide()) {
            return;
        }

        Optional<RecipeHolder<LumbermillRecipe>> optional;

        if (!this.recipesForInput.isEmpty() && this.isValidRecipeIndex(index)) {
            SelectableRecipe.SingleInputEntry<LumbermillRecipe> entry =
                    this.recipesForInput.entries().get(index);

            optional = entry.recipe().recipe();
        }
        else {
            optional = Optional.empty();
        }

        optional.ifPresentOrElse(holder -> {
            this.resultContainer.setRecipeUsed(holder);
            this.resultSlot.set(holder.value().assemble(
                    new SingleRecipeInput(this.container.getItem(0)),
                    this.level.registryAccess()
            ));
        }, () -> {
            this.resultSlot.set(ItemStack.EMPTY);
            this.resultContainer.setRecipeUsed(null);
        });

        this.broadcastChanges();
    }

    @Override
    public MenuType<?> getType() {
        return ModMenuTypes.LUMBERMILL_MENU;
    }

    public void registerUpdateListener(Runnable runnable) {
        this.slotUpdateListener = runnable;
    }

    @Override
    public boolean canTakeItemForPickAll(ItemStack stack, Slot slot) {
        return slot.container != this.resultContainer
                && super.canTakeItemForPickAll(stack, slot);
    }

    private boolean acceptsInput(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }

        return this.level.recipeAccess().getSynchronizedRecipes()
                .getAllOfType(ModRecipeTypes.LUMBERMILL)
                .stream()
                .anyMatch(holder -> holder.value().input().test(stack));
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemStack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);

        if (slot != null && slot.hasItem()) {
            ItemStack itemStack2 = slot.getItem();
            Item item = itemStack2.getItem();

            itemStack = itemStack2.copy();

            if (index == RESULT_SLOT) {
                item.onCraftedBy(itemStack2, player);

                if (!this.moveItemStackTo(itemStack2, INV_SLOT_START, USE_ROW_SLOT_END, true)) {
                    return ItemStack.EMPTY;
                }

                slot.onQuickCraft(itemStack2, itemStack);
            }
            else if (index == INPUT_SLOT) {
                if (!this.moveItemStackTo(itemStack2, INV_SLOT_START, USE_ROW_SLOT_END, false)) {
                    return ItemStack.EMPTY;
                }
            }
            else if (this.acceptsInput(itemStack2)) {
                if (!this.moveItemStackTo(itemStack2, INPUT_SLOT, RESULT_SLOT, false)) {
                    return ItemStack.EMPTY;
                }
            }
            else if (index >= INV_SLOT_START && index < INV_SLOT_END) {
                if (!this.moveItemStackTo(itemStack2, USE_ROW_SLOT_START, USE_ROW_SLOT_END, false)) {
                    return ItemStack.EMPTY;
                }
            }
            else if (index >= USE_ROW_SLOT_START && index < USE_ROW_SLOT_END
                    && !this.moveItemStackTo(itemStack2, INV_SLOT_START, INV_SLOT_END, false)) {
                return ItemStack.EMPTY;
            }

            if (itemStack2.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            }

            slot.setChanged();

            if (itemStack2.getCount() == itemStack.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(player, itemStack2);

            if (index == RESULT_SLOT) {
                player.drop(itemStack2, false);
            }

            this.broadcastChanges();
        }

        return itemStack;
    }

    @Override
    public void removed(Player player) {
        super.removed(player);

        this.resultContainer.removeItemNoUpdate(1);
        this.access.execute((level, blockPos) ->
                this.clearContainer(player, this.container)
        );
    }
}