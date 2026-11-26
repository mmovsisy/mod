package com.serverforge.mythicarsenal.mixin;

import net.minecraft.core.Holder;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Allows mutually exclusive enchantments (e.g., Mending + Infinity, Sharpness + Smite,
 * Multishot + Piercing, Protection variants) to be combined freely on the server.
 */
@Mixin(Enchantment.class)
public abstract class EnchantmentCompatibilityMixin {
    @Inject(method = "areCompatible", at = @At("HEAD"), cancellable = true)
    private static void mythic_arsenal_allowAllEnchantments(
            Holder<Enchantment> first,
            Holder<Enchantment> second,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!first.equals(second)) {
            cir.setReturnValue(true);
        }
    }
}
