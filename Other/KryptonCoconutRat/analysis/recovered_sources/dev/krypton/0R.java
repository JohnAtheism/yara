/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.llamalad7.mixinextras.sugar.Local;
import dev.krypton.63;
import dev.krypton.6p;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
@Mixin(value={class_4184.class})
public class 0R {
    @Shadow
    private boolean field_18719;
    @Unique
    private float 6;
    @Unique
    private static final long a = d.a(193848467726348975L, -5755053364385431082L, MethodHandles.lookup().lookupClass()).a(39577065627473L);
    private static transient /* synthetic */ String jhAnbecOVZ = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    @Inject(method={"method_19321"}, at={@At(value="HEAD")})
    private void 1(class_1937 class_19372, class_1297 class_12972, boolean bl, boolean bl2, float f, CallbackInfo callbackInfo) {
        this.6 = f;
    }

    @ModifyArgs(method={"method_19321"}, at=@At(value="INVOKE", target="Lnet/minecraft/class_4184;method_19327(DDD)V"))
    private void 8(Args args) {
        63.8(args, this.6);
    }

    @ModifyArgs(method={"method_19321"}, at=@At(value="INVOKE", target="Lnet/minecraft/class_4184;method_19325(FF)V"))
    private void 2(Args args) {
        6p.7(args);
        63.1(args, this.6);
    }

    @ModifyArgs(method={"method_19321"}, at=@At(value="INVOKE", target="Lnet/minecraft/class_4184;method_19327(DDD)V"))
    private void 8(Args args, @Local(argsOnly=true) float f) {
        63.8(args, f);
    }

    @Inject(method={"method_19321"}, at={@At(value="TAIL")})
    private void 6(class_1937 class_19372, class_1297 class_12972, boolean bl, boolean bl2, float f, CallbackInfo callbackInfo) {
        long l;
        long l2 = l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0R.class, 1000));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0R.class, 1001))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0R.class, 1002));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0R.class, 1003))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0R.class, 1004));
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        63 var13_10 = 63.8(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        if (var13_10.0(objectArray2)) {
            this.field_18719 = true;
        }
    }

    @Inject(method={"method_19318"}, at={@At(value="HEAD")}, cancellable=true)
    private void 9(float f, CallbackInfoReturnable callbackInfoReturnable) {
        if (63.0(callbackInfoReturnable)) {
            return;
        }
        6p.7(f, callbackInfoReturnable);
    }
}

