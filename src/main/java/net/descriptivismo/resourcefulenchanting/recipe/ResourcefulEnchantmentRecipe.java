package net.descriptivismo.resourcefulenchanting.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.descriptivismo.resourcefulenchanting.ResourcefulEnchanting;
import net.descriptivismo.resourcefulenchanting.registry.ModRecipeSerializers;
import net.descriptivismo.resourcefulenchanting.registry.ModRecipeTypes;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.util.RecipeMatcher;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class ResourcefulEnchantmentRecipe implements Recipe<ResourcefulEnchantmentInput> {

    private final List<Ingredient> resources;
    private final ResourceKey<Enchantment> enchantment;
    private final List<Ingredient> nonEmptyResources = new ArrayList<>();

    public ResourcefulEnchantmentRecipe(List<Ingredient> resources, ResourceKey<Enchantment> enchantment) {
        this.resources = resources;
        this.enchantment = enchantment;

        for (Ingredient resource : resources) {
            if (!resource.isEmpty()) {
                nonEmptyResources.add(resource);
            }
        }
    }

    public int resourceCount() { return this.nonEmptyResources.size(); }

    @Override
    public boolean matches(ResourcefulEnchantmentInput resourcefulEnchantmentInput, Level level) {

        if (resourcefulEnchantmentInput.bookStack().isEmpty())
            return false;
        if (resourcefulEnchantmentInput.lapisStack().isEmpty())
            return false;
        if (resourcefulEnchantmentInput.resourceCount() != this.resourceCount())
            return false;

        HolderLookup.Provider registries = level.registryAccess();
        HolderLookup.RegistryLookup<Enchantment> enchantments = registries.lookupOrThrow(Registries.ENCHANTMENT);
        Holder<Enchantment> enchantmentHolder = enchantments.getOrThrow(this.enchantment);
        if (getCurrentEnchantmentLevel(resourcefulEnchantmentInput, registries) >= enchantmentHolder.value().getMaxLevel())
            return false;

        //noinspection ConstantValue
        return RecipeMatcher.findMatches(resourcefulEnchantmentInput.nonEmptyResourceItems(), this.nonEmptyResources) != null;

    }

    protected int getCurrentEnchantmentLevel(ResourcefulEnchantmentInput resourcefulEnchantmentInput, HolderLookup.Provider registries) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = registries.lookupOrThrow(Registries.ENCHANTMENT);
        Holder<Enchantment> enchantmentHolder = enchantments.getOrThrow(this.enchantment);
        ItemEnchantments currentEnchantments = resourcefulEnchantmentInput.bookStack()
                .getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY);
        return currentEnchantments.getLevel(enchantmentHolder);
    }

    @Override
    public ItemStack assemble(ResourcefulEnchantmentInput resourcefulEnchantmentInput, HolderLookup.Provider registries) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = registries.lookupOrThrow(Registries.ENCHANTMENT);

        Holder<Enchantment> enchantmentHolder = enchantments.getOrThrow(this.enchantment);
        ItemStack result = resourcefulEnchantmentInput.bookStack().copy();
        int currentLevel = getCurrentEnchantmentLevel(resourcefulEnchantmentInput, registries);
        result.enchant(enchantmentHolder, currentLevel + 1);

        return result;
    }

    @Override
    public boolean canCraftInDimensions(int i, int i1) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        HolderGetter<Enchantment> enchantments = registries.lookupOrThrow(Registries.ENCHANTMENT);

        ItemStack result = new ItemStack(Items.ENCHANTED_BOOK);
        result.enchant(enchantments.getOrThrow(this.enchantment), 0);
        return result;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipeSerializers.RESOURCEFUL_ENCHANTMENT.get();
    }

    @Override
    public @NotNull RecipeType<?> getType() {
        return ModRecipeTypes.RESOURCEFUL_ENCHANTMENT.get();
    }

    public static class Serializer implements RecipeSerializer<ResourcefulEnchantmentRecipe> {

        private static final MapCodec<ResourcefulEnchantmentRecipe> CODEC = RecordCodecBuilder.mapCodec(
            instance ->
                instance.group(
                    Ingredient.CODEC.listOf(8, 8).fieldOf("resources").forGetter(i -> i.resources),
                    ResourceKey.codec(Registries.ENCHANTMENT).fieldOf("enchantment").forGetter(i -> i.enchantment)
                )
                .apply(instance, ResourcefulEnchantmentRecipe::new)
        );
        public static final StreamCodec<RegistryFriendlyByteBuf, ResourcefulEnchantmentRecipe> STREAM_CODEC =
                StreamCodec.of(Serializer::toNetwork, Serializer::fromNetwork);

        @Override
        public MapCodec<ResourcefulEnchantmentRecipe> codec() { return CODEC; }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, ResourcefulEnchantmentRecipe> streamCodec() { return STREAM_CODEC; }

        private static ResourcefulEnchantmentRecipe fromNetwork(RegistryFriendlyByteBuf buffer) {
            List<Ingredient> resources = new ArrayList<>();
            for (int i = 0; i < 8; i++) {
                resources.add(Ingredient.CONTENTS_STREAM_CODEC.decode(buffer));
            }
            ResourceKey<Enchantment> enchantment = ResourceKey.streamCodec(Registries.ENCHANTMENT).decode(buffer);
            return new ResourcefulEnchantmentRecipe(resources, enchantment);
        }

        private static void toNetwork(RegistryFriendlyByteBuf buffer, ResourcefulEnchantmentRecipe recipe) {
            for (int i = 0; i < recipe.resources.size(); i++) {
                Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, recipe.resources.get(i));
            }
            ResourceKey.streamCodec(Registries.ENCHANTMENT).encode(buffer, recipe.enchantment);
        }
    }
}
