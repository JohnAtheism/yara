/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.14;
import dev.krypton.1l;
import dev.krypton.22;
import dev.krypton.2E;
import dev.krypton.2a;
import dev.krypton.2m;
import dev.krypton.2n;
import dev.krypton.2v;
import dev.krypton.4;
import dev.krypton.4a;
import dev.krypton.5p;
import dev.krypton.78;
import dev.krypton.9p;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_1041;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_239;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_437;
import net.minecraft.class_638;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
@Mixin(value={class_310.class})
public class 4M {
    @Shadow
    @Nullable
    public class_638 field_1687;
    @Shadow
    @Final
    private class_1041 field_1704;
    @Shadow
    private int field_1752;
    @Unique
    private static final long a = d.a(-5201500872335146023L, -3273113822130401320L, MethodHandles.lookup().lookupClass()).a(34979837229667L);
    private static transient /* synthetic */ String YxcayrcjUO = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    @Inject(method={"method_1574"}, at={@At(value="HEAD")})
    private void 6(CallbackInfo callbackInfo) {
        78 var2_2 = new 78();
        0Z.2(var2_2);
        if (this.field_1687 != null) {
            4a a2 = new 4a();
            0Z.2(a2);
        }
    }

    @Inject(method={"method_1583"}, at={@At(value="RETURN")}, cancellable=true)
    private void 0(CallbackInfo callbackInfo) {
        2m m = new 2m(this.field_1752);
        0Z.2(m);
        if (m.2()) {
            callbackInfo.cancel();
        }
        this.field_1752 = m.2;
    }

    @Inject(method={"method_1583"}, at={@At(value="HEAD")}, cancellable=true)
    private void 9(CallbackInfo callbackInfo) {
        2n n = new 2n(this.field_1752);
        0Z.2(n);
        if (n.2()) {
            callbackInfo.cancel();
        }
        this.field_1752 = n.1;
    }

    @Inject(method={"method_1536"}, at={@At(value="HEAD")}, cancellable=true)
    private void 3(CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l2 = l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19818));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19819))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19820));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19821))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19822));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19823))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19824));
        2v v = new 2v();
        0Z.2(v);
        if (v.2()) {
            callbackInfoReturnable.cancel();
            callbackInfoReturnable.setReturnValue((Object)false);
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = 5p.class;
        5p p = (5p)2E.4.8.4(objectArray);
        if (!p.1.7(l3)) {
            return;
        }
        if (2E.1f.field_1724 == null) {
            return;
        }
        if (2E.1f.field_1755 != null) {
            return;
        }
        class_239 class_2392 = 2E.1f.field_1765;
        if (!(class_2392 instanceof class_3966)) {
            return;
        }
        class_3966 class_39662 = (class_3966)class_2392;
        class_1297 class_12972 = class_39662.method_17782();
        if (!(class_12972 instanceof class_1657)) {
            return;
        }
        class_2392 = (class_1657)class_12972;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l5;
        objectArray2[0] = class_2392;
        if (p.7(objectArray2)) {
            v.2();
        }
    }

    @Inject(method={"method_1590"}, at={@At(value="HEAD")}, cancellable=true)
    private void 9(boolean bl, CallbackInfo callbackInfo) {
        22 var3_3 = new 22();
        0Z.2(var3_3);
        if (var3_3.2()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"method_1507"}, at={@At(value="HEAD")}, cancellable=true)
    private void 8(class_437 class_4372, CallbackInfo callbackInfo) {
        2a a2 = new 2a(class_4372);
        0Z.2(a2);
        if (a2.2()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"method_1490"}, at={@At(value="HEAD")})
    private void 4(CallbackInfo callbackInfo) {
        long l;
        long l2 = l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19825));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19826))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19827));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19828))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19829));
        if (2E.4 != null) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            if (2E.4.2(objectArray) != null) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l3;
                2E.4.2(objectArray2).6(objectArray3);
            }
        }
    }

    @Inject(method={"close"}, at={@At(value="HEAD")})
    private void 2(CallbackInfo callbackInfo) {
        long l;
        long l2 = l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19830));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19831))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19832));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19833))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19834));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19835))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19836));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19837))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4M.class, 19838));
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        9p.8(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l6;
        1l.4(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        14.7(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l5;
        4.8(objectArray4);
    }
}

