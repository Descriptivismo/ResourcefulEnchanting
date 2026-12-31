package net.descriptivismo.resourcefulenchanting.registry;

import net.descriptivismo.resourcefulenchanting.ResourcefulEnchanting;
import net.descriptivismo.resourcefulenchanting.recipe.ResourcefulEnchantmentRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipeTypes {

    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES = DeferredRegister.create(Registries.RECIPE_TYPE,
            ResourcefulEnchanting.MODID);

    public static final DeferredHolder<RecipeType<?>, RecipeType<ResourcefulEnchantmentRecipe>> RESOURCEFUL_ENCHANTMENT =
            register("resourceful_enchantment");

    private static <T extends Recipe<?>> DeferredHolder<RecipeType<?>, RecipeType<T>> register(String id) {
        return RECIPE_TYPES.register(id,
            () -> new RecipeType<>() {
                public String toString() {
                    return id;
                }
            }
        );
    }

}
