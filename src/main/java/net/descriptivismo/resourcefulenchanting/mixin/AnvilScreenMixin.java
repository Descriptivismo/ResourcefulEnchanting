package net.descriptivismo.resourcefulenchanting.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.descriptivismo.resourcefulenchanting.Config;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(AnvilScreen.class)
public class AnvilScreenMixin {

    @Expression("? >= 40")
    @ModifyExpressionValue(
            method = "renderLabels",
            at = @At(value = "MIXINEXTRAS:EXPRESSION")
    )
    private static boolean removeTooExpensive(boolean original) {
        return Config.REMOVE_TOO_EXPENSIVE.isFalse() && original;
    }

}
