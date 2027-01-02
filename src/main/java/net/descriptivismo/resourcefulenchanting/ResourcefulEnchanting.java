package net.descriptivismo.resourcefulenchanting;

import net.descriptivismo.resourcefulenchanting.registry.ModMenuTypes;
import net.descriptivismo.resourcefulenchanting.registry.ModRecipeSerializers;
import net.descriptivismo.resourcefulenchanting.registry.ModRecipeTypes;
import net.minecraft.client.RecipeBookCategories;
import net.minecraft.world.inventory.RecipeBookType;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@Mod(ResourcefulEnchanting.MODID)
public class ResourcefulEnchanting {
    public static final String MODID = "resourcefulenchanting";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final RecipeBookType RECIPE_BOOK_TYPE = RecipeBookType.valueOf("RESOURCEFULENCHANTING_ENCHANTING");
    public static class Categories {
        public static final RecipeBookCategories SEARCH = RecipeBookCategories.valueOf("RESOURCEFULENCHANTING_SEARCH");
        public static final RecipeBookCategories MELEE = RecipeBookCategories.valueOf("RESOURCEFULENCHANTING_MELEE");
        public static final RecipeBookCategories TOOLS = RecipeBookCategories.valueOf("RESOURCEFULENCHANTING_TOOLS");
        public static final RecipeBookCategories RANGED = RecipeBookCategories.valueOf("RESOURCEFULENCHANTING_RANGED");
        public static final RecipeBookCategories SPECIAL = RecipeBookCategories.valueOf("RESOURCEFULENCHANTING_SPECIAL");
        public static final RecipeBookCategories MISC = RecipeBookCategories.valueOf("RESOURCEFULENCHANTING_MISC");
    }

    public ResourcefulEnchanting(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        NeoForge.EVENT_BUS.register(this);

        ModMenuTypes.MENU_TYPES.register(modEventBus);
        ModRecipeTypes.RECIPE_TYPES.register(modEventBus);
        ModRecipeSerializers.RECIPE_SERIALIZERS.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }
}
