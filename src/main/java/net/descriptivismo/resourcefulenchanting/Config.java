package net.descriptivismo.resourcefulenchanting;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue REMOVE_TOO_EXPENSIVE = BUILDER
            .comment("Disables the \"Too Expensive!\" XP cost limit on anvils")
            .define("removeTooExpensive", false);

    public static final ModConfigSpec.BooleanValue REMOVE_INCREASING_COSTS = BUILDER
            .comment("Disables the increasing repair costs when using an item in an anvil multiple times")
            .define("removeIncreasingCosts", false);

    public static final ModConfigSpec.BooleanValue APPLY_BOOKSHELF_LIMIT = BUILDER
            .comment("Applies a limit on how many enchantments can be applied to a book based on the number of surrounding bookshelves")
            .define("applyBookshelfLimit", true);

    static final ModConfigSpec SPEC = BUILDER.build();

}
