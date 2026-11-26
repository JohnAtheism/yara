/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.20;
import dev.krypton.25;
import dev.krypton.42;
import dev.krypton.6p;
import dev.krypton.9y;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_1041;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
@Mixin(value={class_312.class})
public abstract class 29 {
    @Shadow
    @Final
    private class_310 field_1779;
    @Unique
    private static final long a = d.a(3657992917652779725L, -6487326676152391539L, MethodHandles.lookup().lookupClass()).a(254794373182506L);

    @Shadow
    public abstract double method_68879(class_1041 var1);

    @Shadow
    public abstract double method_68883(class_1041 var1);

    @Inject(method={"method_1601"}, at={@At(value="HEAD")}, cancellable=true)
    private void 7(long l, class_11910 class_119102, int n, CallbackInfo callbackInfo) {
        long l2 = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 29.class, 4551));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 29.class, 4552))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 29.class, 4553));
        if (class_119102.comp_4801() == -1) {
            return;
        }
        class_11909 class_119092 = new class_11909(this.method_68879(this.field_1779.method_22683()), this.method_68883(this.field_1779.method_22683()), class_119102);
        if (l == this.field_1779.method_22683().method_4490()) {
            Object[] objectArray = new Object[5];
            objectArray[4] = n;
            objectArray[3] = class_119102.comp_4801();
            objectArray[2] = class_119092.comp_4799();
            objectArray[1] = l3;
            objectArray[0] = class_119092.comp_4798();
            if (42.1(objectArray)) {
                callbackInfo.cancel();
                return;
            }
        }
        25 var11_8 = new 25(class_119092, l, n);
        0Z.2(var11_8);
        if (var11_8.2()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"method_1598"}, at={@At(value="HEAD")}, cancellable=true)
    private void 9(long l, double d2, double d3, CallbackInfo callbackInfo) {
        long l2;
        long l3 = l2 = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 29.class, 4554));
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 29.class, 4555))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 29.class, 4556));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 29.class, 4557))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 29.class, 4558));
        if (l == this.field_1779.method_22683().method_4490()) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l5;
            if (42.0(objectArray)) {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = d3;
                objectArray2[0] = l4;
                if (9y.7(objectArray2)) {
                    callbackInfo.cancel();
                    return;
                }
            }
        }
        20 var14_8 = new 20(d3);
        0Z.2(var14_8);
        if (var14_8.2()) {
            callbackInfo.cancel();
        }
    }

    @Redirect(method={"method_1606"}, at=@At(value="INVOKE", target="Lnet/minecraft/class_746;method_5872(DD)V"))
    private void 8(class_746 class_7462, double d2, double d3) {
        6p.9(class_7462, d2, d3);
    }
}

