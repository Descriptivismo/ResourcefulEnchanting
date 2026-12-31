package net.descriptivismo.resourcefulenchanting.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.descriptivismo.resourcefulenchanting.container.ResourcefulEnchantmentMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuConstructor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EnchantingTableBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(EnchantingTableBlock.class)
public class EnchantingTableBlockMixin {

    @Redirect(
            method = "getMenuProvider",
            at = @At(
                    value = "NEW",
                    target = "(Lnet/minecraft/world/inventory/MenuConstructor;Lnet/minecraft/network/chat/Component;)Lnet/minecraft/world/SimpleMenuProvider;")
    )
    public SimpleMenuProvider changeEnchantingMenu(MenuConstructor menuConstructor, Component title,
                                                   @Local Level level, @Local BlockPos pos) {
        return new SimpleMenuProvider(
                (containerId, inventory, player) ->
                        new ResourcefulEnchantmentMenu(containerId, inventory, ContainerLevelAccess.create(level, pos)),
                title
        );
    }


}
