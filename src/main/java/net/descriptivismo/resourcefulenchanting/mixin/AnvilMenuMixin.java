package net.descriptivismo.resourcefulenchanting.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.descriptivismo.resourcefulenchanting.Config;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AnvilMenu.class)
public class AnvilMenuMixin {

    @Redirect(
            method = "createResult",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/ItemStack;getOrDefault(Lnet/minecraft/core/component/DataComponentType;Ljava/lang/Object;)Ljava/lang/Object;"
            )
    )
    private static Object overrideRepairCostComponent(ItemStack instance, DataComponentType<?> dataComponentType, Object obj) {
        if (Config.REMOVE_INCREASING_COSTS.isTrue() && dataComponentType.equals(DataComponents.REPAIR_COST))
            return obj;

        return instance.getOrDefault(dataComponentType, obj);
    }

    @Inject(
            method = "calculateIncreasedRepairCost",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void cancelIncreasingRepairCost(int oldRepairCost, CallbackInfoReturnable<Integer> cir) {
        if (Config.REMOVE_INCREASING_COSTS.isTrue())
            cir.setReturnValue(0);
    }

    @Definition(id = "cost", field = "Lnet/minecraft/world/inventory/AnvilMenu;cost:Lnet/minecraft/world/inventory/DataSlot;")
    @Definition(id = "get", method = "Lnet/minecraft/world/inventory/DataSlot;get()I")
    @Expression("this.cost.get() >= 40")
    @ModifyExpressionValue(
            method = "createResult",
            at = @At(value = "MIXINEXTRAS:EXPRESSION")
    )
    private static boolean removeLevelCap(boolean original) {
        return Config.REMOVE_TOO_EXPENSIVE.isFalse() && original;
    }

}
