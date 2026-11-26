/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.5R;
import net.minecraft.class_2561;
import net.minecraft.class_268;
import net.minecraft.class_270;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Mixin(value={class_268.class})
public class 9D {
    private static transient /* synthetic */ String KklJUXyqtm = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    @Inject(method={"method_1142(Lnet/minecraft/class_270;Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;"}, at={@At(value="RETURN")}, cancellable=true)
    private static void 5(class_270 class_2702, class_2561 class_25612, CallbackInfoReturnable callbackInfoReturnable) {
        5R.4(callbackInfoReturnable);
    }
}

