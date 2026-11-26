/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.9Z;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Mixin(value={class_437.class})
public class 1o {
    @Shadow
    @Nullable
    protected class_310 field_22787;
    private static transient /* synthetic */ String eFhnzZeRSy = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    @Inject(method={"method_25420"}, at={@At(value="HEAD")}, cancellable=true)
    private void 0(class_332 class_3322, int n, int n2, float f, CallbackInfo callbackInfo) {
        if (this.field_22787.field_1755 instanceof 9Z) {
            callbackInfo.cancel();
        }
    }
}

