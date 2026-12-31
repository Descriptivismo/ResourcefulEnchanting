package net.descriptivismo.resourcefulenchanting.recipe;

import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.enchantment.Enchantment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ResourcefulEnchantmentRecipeBuilder {
    private final Ingredient[] resources;
    private final ResourceKey<Enchantment> enchantment;

    public ResourcefulEnchantmentRecipeBuilder(ResourceKey<Enchantment> enchantment) {
        resources = new Ingredient[8];
        Arrays.fill(resources, Ingredient.EMPTY);
        this.enchantment = enchantment;
    }

    public ResourcefulEnchantmentRecipeBuilder setIngredient(int index, Ingredient ingredient) {
        if (index < 0 || index > 7)
            throw new IllegalArgumentException("Ingredient index must be between 0 and 7, is " + index);
        resources[index] = ingredient;
        return this;
    }

    // TODO make overload of save with just the RecipeOutput parameter (generating the id from the enchantment id)
    public void save(RecipeOutput recipeOutput, ResourceLocation recipeId) {
        ResourcefulEnchantmentRecipe recipe = new ResourcefulEnchantmentRecipe(Arrays.asList(this.resources), this.enchantment);
        recipeOutput.accept(recipeId, recipe, null);
    }

    // TODO implement advancements/unlocking
}
