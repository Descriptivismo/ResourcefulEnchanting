package net.descriptivismo.resourcefulenchanting;

import net.minecraft.client.RecipeBookCategories;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.fml.common.asm.enumextension.EnumProxy;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class ResourcefulEnchantingEnumParams {

    public static final EnumProxy<RecipeBookCategories> ENCHANTING_SEARCH_ENUM_PROXY = new EnumProxy<>(
            RecipeBookCategories.class, icons(Items.COMPASS)
    );
    public static final EnumProxy<RecipeBookCategories> ENCHANTING_MELEE_ENUM_PROXY = new EnumProxy<>(
            RecipeBookCategories.class, icons(Items.GOLDEN_SWORD)
    );
    public static final EnumProxy<RecipeBookCategories> ENCHANTING_TOOLS_ENUM_PROXY = new EnumProxy<>(
            RecipeBookCategories.class, icons(Items.IRON_PICKAXE)
    );
    public static final EnumProxy<RecipeBookCategories> ENCHANTING_RANGED_ENUM_PROXY = new EnumProxy<>(
            RecipeBookCategories.class, icons(Items.BOW)
    );
    public static final EnumProxy<RecipeBookCategories> ENCHANTING_SPECIAL_ENUM_PROXY = new EnumProxy<>(
            RecipeBookCategories.class, icons(Items.TRIDENT, Items.FISHING_ROD)
    );
    public static final EnumProxy<RecipeBookCategories> ENCHANTING_MISC_ENUM_PROXY = new EnumProxy<>(
            RecipeBookCategories.class, icons(Items.FLINT_AND_STEEL, Items.SHEARS)
    );

    private static Supplier<List<ItemStack>> icons(Item... items) {
        return () -> Arrays.stream(items).map(ItemStack::new).toList();
    }

}
