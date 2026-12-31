package net.descriptivismo.resourcefulenchanting.registry;

import net.descriptivismo.resourcefulenchanting.ResourcefulEnchanting;
import net.descriptivismo.resourcefulenchanting.recipe.ResourcefulEnchantmentRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipeSerializers {

    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER,
            ResourcefulEnchanting.MODID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<ResourcefulEnchantmentRecipe>> RESOURCEFUL_ENCHANTMENT =
            RECIPE_SERIALIZERS.register("resourceful_enchantment", ResourcefulEnchantmentRecipe.Serializer::new);

}
