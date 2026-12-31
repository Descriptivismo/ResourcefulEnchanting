package net.descriptivismo.resourcefulenchanting.registry;

import net.descriptivismo.resourcefulenchanting.ResourcefulEnchanting;
import net.descriptivismo.resourcefulenchanting.container.ResourcefulEnchantmentMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlag;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMenuTypes {

    public static final DeferredRegister<MenuType<?>> MENU_TYPES = DeferredRegister.create(Registries.MENU, ResourcefulEnchanting.MODID);

    public static final DeferredHolder<MenuType<?>, MenuType<ResourcefulEnchantmentMenu>> RESOURCEFUL_ENCHANTMENT =
            register("resourceful_enchantment", ResourcefulEnchantmentMenu::new);

    private static <T extends AbstractContainerMenu> DeferredHolder<MenuType<?>, MenuType<T>> register(String key, MenuType.MenuSupplier<T> factory) {
        return MENU_TYPES.register(key, () -> new MenuType<>(factory, FeatureFlags.VANILLA_SET));
    }

    private static <T extends AbstractContainerMenu> DeferredHolder<MenuType<?>, MenuType<T>> register(String key, MenuType.MenuSupplier<T> factory, FeatureFlag... requiredFeatures) {
        return MENU_TYPES.register(key, () -> new MenuType<>(factory, FeatureFlags.REGISTRY.subset(requiredFeatures)));
    }

}
