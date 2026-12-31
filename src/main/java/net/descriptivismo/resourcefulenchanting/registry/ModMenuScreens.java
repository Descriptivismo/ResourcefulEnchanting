package net.descriptivismo.resourcefulenchanting.registry;

import net.descriptivismo.resourcefulenchanting.ResourcefulEnchanting;
import net.descriptivismo.resourcefulenchanting.container.ResourcefulEnchantmentScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@EventBusSubscriber(modid = ResourcefulEnchanting.MODID, value = Dist.CLIENT)
public class ModMenuScreens {

    @SubscribeEvent
    public static void registerMenuScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenuTypes.RESOURCEFUL_ENCHANTMENT.get(), ResourcefulEnchantmentScreen::new);
    }

}
