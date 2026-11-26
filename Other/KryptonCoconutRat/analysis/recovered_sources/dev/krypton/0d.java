/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2q;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Mixin(value={class_636.class})
public class 0d {
    private static transient /* synthetic */ String zAbgunyJto = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    @Inject(method={"method_2910"}, at={@At(value="HEAD")})
    private void 1(class_2338 class_23382, class_2350 class_23502, CallbackInfoReturnable callbackInfoReturnable) {
        0Z.2(new 2q(class_23382, class_23502));
    }
}

