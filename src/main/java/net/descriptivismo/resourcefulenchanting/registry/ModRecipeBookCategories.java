package net.descriptivismo.resourcefulenchanting.registry;

import net.descriptivismo.resourcefulenchanting.ResourcefulEnchanting;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterRecipeBookCategoriesEvent;

import java.util.List;

@EventBusSubscriber(modid = ResourcefulEnchanting.MODID)
public class ModRecipeBookCategories {

    @SubscribeEvent
    public static void registerRecipeBookCategories(RegisterRecipeBookCategoriesEvent event) {
        event.registerBookCategories(ResourcefulEnchanting.RECIPE_BOOK_TYPE, List.of(
                ResourcefulEnchanting.Categories.SEARCH,
                ResourcefulEnchanting.Categories.MELEE,
                ResourcefulEnchanting.Categories.TOOLS,
                ResourcefulEnchanting.Categories.RANGED,
                ResourcefulEnchanting.Categories.SPECIAL,
                ResourcefulEnchanting.Categories.MISC
        ));
    }

}
