package net.descriptivismo.resourcefulenchanting.recipe;

import net.minecraft.world.entity.player.StackedContents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeInput;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class ResourcefulEnchantmentInput implements RecipeInput {

    private final List<ItemStack> resourceItems;
    private final ItemStack lapisStack, bookStack;
    private final List<ItemStack> nonEmptyResourceItems = new ArrayList<>();

    public ResourcefulEnchantmentInput(List<ItemStack> resourceItems, ItemStack lapisStack, ItemStack bookStack) {
        this.resourceItems = resourceItems;
        this.lapisStack = lapisStack;
        this.bookStack = bookStack;
        for (ItemStack stack : resourceItems) {
            if (!stack.isEmpty()) {
                nonEmptyResourceItems.add(stack.copyWithCount(1));
            }
        }
    }

    @Override
    public @NotNull ItemStack getItem(int i) {
        if (i < 8)
            return this.resourceItems.get(i);
        else if (i == 8)
            return this.lapisStack;
        else if (i == 9)
            return this.bookStack;
        throw new IllegalArgumentException("Recipe does not contain slot " + i);
    }

    @Override
    public int size() { return 10; }

    @Override
    public boolean isEmpty() {
        return this.resourceCount() == 0;
    }

    public ItemStack lapisStack() { return this.lapisStack; }

    public ItemStack bookStack() { return this.bookStack; }

    public List<ItemStack> resourceItems() {
        return this.resourceItems;
    }

    public List<ItemStack> nonEmptyResourceItems() {
        return this.nonEmptyResourceItems;
    }

    public int resourceCount() {
        return this.nonEmptyResourceItems.size();
    }

    public boolean equals(Object other) {
        if (other == this)
            return true;
        if (other instanceof ResourcefulEnchantmentInput otherInput) {
            return listMatches(this.nonEmptyResourceItems, otherInput.nonEmptyResourceItems()) &&
                    ItemStack.matches(this.lapisStack, otherInput.lapisStack()) &&
                    ItemStack.matches(this.bookStack, otherInput.bookStack());
        }
        return false;
    }

    private static boolean listMatches(List<ItemStack> list, List<ItemStack> other) {
        if (list.size() != other.size()) {
            return false;
        } else {
            for(int i = 0; i < list.size(); ++i) {
                if (!ItemStack.matches(list.get(i), other.get(i))) {
                    return false;
                }
            }

            return true;
        }
    }
}
