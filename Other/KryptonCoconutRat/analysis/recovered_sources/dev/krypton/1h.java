/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.0a;
import dev.krypton.2E;
import dev.krypton.2F;
import dev.krypton.42;
import dev.krypton.64;
import dev.krypton.6n;
import dev.krypton.9Z;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_329;
import net.minecraft.class_332;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
@Mixin(value={class_329.class})
public class 1h {
    @Unique
    private static final long a = d.a(1349772178377896654L, 1286068851222880356L, MethodHandles.lookup().lookupClass()).a(238823931041805L);
    private static transient /* synthetic */ String ynhDOWAICk = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    @Inject(method={"method_1753"}, at={@At(value="TAIL")})
    private void 1(class_332 class_3322, class_9779 class_97792, CallbackInfo callbackInfo) {
        long l;
        long l2 = l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1h.class, 3387));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1h.class, 3388))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1h.class, 3389));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1h.class, 3390))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1h.class, 3391));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1h.class, 3392))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1h.class, 3393));
        Object[] objectArray = new Object[2];
        objectArray[1] = l3;
        objectArray[0] = 2E.1f;
        if (9Z.6(objectArray)) {
            return;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        2F.6(objectArray2);
        0Z.2(new 0a(class_3322, class_97792.method_60637(true)));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l4;
        objectArray3[0] = class_3322;
        42.5(objectArray3);
    }

    @Inject(method={"method_1765"}, at={@At(value="HEAD")}, cancellable=true)
    private void 4(class_332 class_3322, class_9779 class_97792, CallbackInfo callbackInfo) {
        6n.9(callbackInfo);
    }

    @Inject(method={"method_1736"}, at={@At(value="HEAD")}, cancellable=true)
    private void 5(class_332 class_3322, class_9779 class_97792, CallbackInfo callbackInfo) {
        64.0(callbackInfo);
    }
}

