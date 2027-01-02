package net.descriptivismo.resourcefulenchanting.datagen;

import net.descriptivismo.resourcefulenchanting.ResourcefulEnchanting;
import net.descriptivismo.resourcefulenchanting.recipe.ResourcefulEnchantmentRecipeBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.enchantment.Enchantments;
import net.neoforged.neoforge.common.Tags;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        new ResourcefulEnchantmentRecipeBuilder(Enchantments.FIRE_PROTECTION)
                .setIngredient(0, Ingredient.of(Tags.Items.NUGGETS_IRON))
                .setIngredient(1, Ingredient.of(Items.FIRE_CHARGE))
                .setIngredient(2, Ingredient.of(Tags.Items.NUGGETS_IRON))
                .setIngredient(3, Ingredient.of(Items.FIRE_CHARGE))
                .setIngredient(4, Ingredient.of(Tags.Items.NUGGETS_IRON))
                .setIngredient(5, Ingredient.of(Items.FIRE_CHARGE))
                .setIngredient(6, Ingredient.of(Tags.Items.NUGGETS_IRON))
                .setIngredient(7, Ingredient.of(Items.FIRE_CHARGE))
                .save(recipeOutput);

        new ResourcefulEnchantmentRecipeBuilder(Enchantments.FIRE_ASPECT)
                .setIngredient(0, Ingredient.of(Tags.Items.GEMS_AMETHYST))
                .setIngredient(1, Ingredient.of(Items.FIRE_CHARGE))
                .setIngredient(2, Ingredient.of(Items.BLAZE_POWDER))
                .setIngredient(3, Ingredient.of(Items.FIRE_CHARGE))
                .setIngredient(4, Ingredient.of(Tags.Items.GEMS_AMETHYST))
                .setIngredient(5, Ingredient.of(Items.FIRE_CHARGE))
                .setIngredient(6, Ingredient.of(Items.BLAZE_POWDER))
                .setIngredient(7, Ingredient.of(Items.FIRE_CHARGE))
                .save(recipeOutput);

        new ResourcefulEnchantmentRecipeBuilder(Enchantments.FLAME)
                .setIngredient(0, Ingredient.of(Items.FLINT))
                .setIngredient(1, Ingredient.of(Items.FIRE_CHARGE))
                .setIngredient(2, Ingredient.of(Items.BLAZE_POWDER))
                .setIngredient(3, Ingredient.of(Items.FIRE_CHARGE))
                .setIngredient(4, Ingredient.of(Tags.Items.FEATHERS))
                .setIngredient(5, Ingredient.of(Items.FIRE_CHARGE))
                .setIngredient(6, Ingredient.of(Items.BLAZE_POWDER))
                .setIngredient(7, Ingredient.of(Items.FIRE_CHARGE))
                .save(recipeOutput);
    }
}
