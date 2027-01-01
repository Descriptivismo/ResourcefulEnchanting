package net.descriptivismo.resourcefulenchanting.recipe;

import net.descriptivismo.resourcefulenchanting.ResourcefulEnchanting;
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

    public void save(RecipeOutput recipeOutput, ResourceLocation recipeId) {
        ResourcefulEnchantmentRecipe recipe = new ResourcefulEnchantmentRecipe(Arrays.asList(this.resources), this.enchantment);
        recipeOutput.accept(recipeId, recipe, null);
    }

    /**
     * Do not use this overload if you are saving these recipes under a namespace other than "resourcefulenchanting". Instead, add a second parameter specifying the {@code ResourceLocation} under which to save the recipe.
     */
    public void save(RecipeOutput recipeOutput) {
        //ResourcefulEnchanting.LOGGER.info(enchantment.location().getPath());
        this.save(recipeOutput, ResourceLocation.fromNamespaceAndPath(ResourcefulEnchanting.MODID,
                enchantment.location().getPath()));
    }

    // TODO implement advancements/unlocking
}
