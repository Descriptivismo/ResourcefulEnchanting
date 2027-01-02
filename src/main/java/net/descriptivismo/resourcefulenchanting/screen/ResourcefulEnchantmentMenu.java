package net.descriptivismo.resourcefulenchanting.screen;

import com.mojang.datafixers.util.Pair;
import net.descriptivismo.resourcefulenchanting.ResourcefulEnchanting;
import net.descriptivismo.resourcefulenchanting.recipe.ResourcefulEnchantmentInput;
import net.descriptivismo.resourcefulenchanting.recipe.ResourcefulEnchantmentRecipe;
import net.descriptivismo.resourcefulenchanting.registry.ModMenuTypes;
import net.descriptivismo.resourcefulenchanting.registry.ModRecipeTypes;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.StackedContents;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class ResourcefulEnchantmentMenu extends RecipeBookMenu<ResourcefulEnchantmentInput, ResourcefulEnchantmentRecipe> {
    static final ResourceLocation EMPTY_SLOT_LAPIS_LAZULI = ResourceLocation.withDefaultNamespace("item/empty_slot_lapis_lazuli");
    static final ResourceLocation EMPTY_SLOT_ENCHANTED_BOOK = ResourceLocation.fromNamespaceAndPath(ResourcefulEnchanting.MODID,
            "item/empty_slot_enchanted_book");
    private final ContainerLevelAccess access;
    private final Level level;

    /**
        Slots 0-7 in {@code inputSlots} are the resource slots (starting from the top and going clockwise).
        Slot 8 is for lapis lazuli. Slot 9 is for the enchanted book.
     **/
    private final SimpleContainer inputSlots;
    private final ResultContainer outputSlots;

    public ResourcefulEnchantmentMenu(int containerId, Inventory playerInventory) {
        this(containerId, playerInventory, ContainerLevelAccess.NULL);
    }

    public ResourcefulEnchantmentMenu(int containerId, Inventory playerInventory, ContainerLevelAccess access) {
        super(ModMenuTypes.RESOURCEFUL_ENCHANTMENT.get(), containerId);
        this.access = access;
        this.level = playerInventory.player.level();
        this.inputSlots = createContainer(10);
        this.outputSlots = new ResultContainer();

        addResourceSlot(0, 80, 20);
        addResourceSlot(1, 103, 25);
        addResourceSlot(2, 108, 48);
        addResourceSlot(3, 103, 71);
        addResourceSlot(4, 80, 76);
        addResourceSlot(5, 57, 71);
        addResourceSlot(6, 52, 48);
        addResourceSlot(7, 57, 25);

        // Add lapis lazuli slot
        this.addSlot(new Slot(this.inputSlots, 8, 80, 48) {
            @Override
            public boolean mayPlace(@NotNull ItemStack stack) {
                return stack.is(Tags.Items.GEMS_LAPIS);
            }

            @Override
            public Pair<ResourceLocation, ResourceLocation> getNoItemIcon() {
                return Pair.of(InventoryMenu.BLOCK_ATLAS, EMPTY_SLOT_LAPIS_LAZULI);
            }
        });

        // Add enchanted book input slot
        this.addSlot(new Slot(this.inputSlots, 9, 140, 25) {
            @Override
            public boolean mayPlace(@NotNull ItemStack stack) {
                return stack.is(Items.ENCHANTED_BOOK);
            }

            @Override
            public int getMaxStackSize() {
                return 1;
            }

            @Override
            public Pair<ResourceLocation, ResourceLocation> getNoItemIcon() {
                return Pair.of(InventoryMenu.BLOCK_ATLAS, EMPTY_SLOT_ENCHANTED_BOOK);
            }
        });

        // Add output slot
        this.addSlot(new Slot(this.outputSlots, 0, 140, 72) {
            @Override
            public boolean mayPlace(@NotNull ItemStack stack) {
                return false;
            }

            @Override
            public boolean mayPickup(@NotNull Player player) {
                return ResourcefulEnchantmentMenu.this.mayPickup(player, this.hasItem());
            }

            @Override
            public void onTake(@NotNull Player player, @NotNull ItemStack stack) {
                ResourcefulEnchantmentMenu.this.onTake(player, stack);
            }
        });

        for(int i = 0; i < 3; ++i) {
            for(int j = 0; j < 9; ++j) {
                this.addSlot(new Slot(playerInventory, j + i * 9 + 9, 8 + j * 18, 112 + i * 18));
            }
        }

        for(int k = 0; k < 9; ++k) {
            this.addSlot(new Slot(playerInventory, k, 8 + k * 18, 170));
        }
    }

    private void addResourceSlot(int index, int x, int y) {
        this.addSlot(new Slot(this.inputSlots, index, x, y) {} );
    }

    private SimpleContainer createContainer(int size) {
        return new SimpleContainer(size) {
            public void setChanged() {
                super.setChanged();
                ResourcefulEnchantmentMenu.this.slotsChanged(this);
            }
        };
    }

    @Override
    public void removed(@NotNull Player player) {
        super.removed(player);
        this.access.execute((level, pos) -> this.clearContainer(player, this.inputSlots));
    }

    @Override
    public @NotNull ItemStack quickMoveStack(@NotNull Player player, int index) {
        ItemStack itemStack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot.hasItem()) {
            ItemStack slotItemStack = slot.getItem();
            itemStack = slotItemStack.copy();
            if (index < 11) {
                if (!this.moveItemStackTo(slotItemStack, 11, 11 + 36, index == 10)) {
                    return ItemStack.EMPTY;
                }
            } else if (
                    !this.moveItemStackTo(slotItemStack, 8, 10, false) &&
                    !this.moveItemStackTo(slotItemStack, 0, 8, false)
            ) {
                return ItemStack.EMPTY;
            }

            if (slotItemStack.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }

            if (slotItemStack.getCount() == itemStack.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(player, slotItemStack);
        }

        return itemStack;
    }

    @Override
    public boolean stillValid(@NotNull Player player) {
        return stillValid(this.access, player, Blocks.ENCHANTING_TABLE);
    }

    @Override
    public void slotsChanged(Container container) {
        super.slotsChanged(container);
        if (container == this.inputSlots)
            this.outputSlots.setItem(0, createResult());
    }

    protected ItemStack createResult() {
        ResourcefulEnchantmentInput recipeInput = this.createRecipeInput();
        List<RecipeHolder<ResourcefulEnchantmentRecipe>> validRecipes = this.level.getRecipeManager()
                .getRecipesFor(ModRecipeTypes.RESOURCEFUL_ENCHANTMENT.get(), recipeInput, this.level);

        if (validRecipes.isEmpty())
            return ItemStack.EMPTY;

        // TODO polymorph integration?
        RecipeHolder<ResourcefulEnchantmentRecipe> recipe = validRecipes.getFirst();
        ItemStack result = recipe.value().assemble(recipeInput, this.level.registryAccess());
        if (result.isItemEnabled(this.level.enabledFeatures())) {
            return result;
        }
        return ItemStack.EMPTY;
    }

    protected ResourcefulEnchantmentInput createRecipeInput() {
        List<ItemStack> resourceItems = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            resourceItems.add(this.inputSlots.getItem(i));
        }
        return new ResourcefulEnchantmentInput(resourceItems, this.inputSlots.getItem(8), this.inputSlots.getItem(9));
    }

    protected boolean mayPickup(Player player, boolean hasStack) {
        return hasStack;
    }

    protected void onTake(Player player, ItemStack stack) {

        this.access.execute((level, pos) -> {
            for (int i = 0; i < 10; i++) {
                inputSlots.getItem(i).shrink(1);
            }

            int levelCost = 0;

            player.onEnchantmentPerformed(stack, levelCost);

            player.awardStat(Stats.ENCHANT_ITEM);
            if (player instanceof ServerPlayer) {
                CriteriaTriggers.ENCHANTED_ITEM.trigger((ServerPlayer)player, stack, levelCost);
            }
            this.inputSlots.setChanged();
            level.playSound(
                    null, pos, SoundEvents.ENCHANTMENT_TABLE_USE, SoundSource.BLOCKS,
                    1.0F, level.random.nextFloat() * 0.1F + 0.9F
            );
        });
    }

    @Override
    public void fillCraftSlotsStackedContents(StackedContents stackedContents) {
        this.inputSlots.fillStackedContents(stackedContents);
    }

    @Override
    public void clearCraftingContent() {
        this.inputSlots.clearContent();
        this.outputSlots.clearContent();
    }

    @Override
    public boolean recipeMatches(RecipeHolder<ResourcefulEnchantmentRecipe> recipe) {
        return recipe.value().matches(this.createRecipeInput(), this.level);
    }

    @Override
    public int getResultSlotIndex() {
        return 10;
    }

    @Override
    public int getGridWidth() {
        return 3;
    }

    @Override
    public int getGridHeight() {
        return 3;
    }

    @Override
    public int getSize() {
        return 11;
    }

    @Override
    public @NotNull RecipeBookType getRecipeBookType() {
        return ResourcefulEnchanting.RECIPE_BOOK_TYPE;
    }

    @Override
    public boolean shouldMoveToInventory(int slotIndex) {
        return slotIndex != this.getResultSlotIndex();
    }
}
