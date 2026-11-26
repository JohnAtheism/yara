/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.krypton.0D;
import dev.krypton.0Z;
import dev.krypton.2E;
import dev.krypton.5u;
import dev.krypton.63;
import dev.krypton.6A;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_4048;
import net.minecraft.class_4050;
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
@Mixin(value={class_1297.class})
public abstract class 9B {
    @Shadow
    private class_4048 field_18065;
    @Unique
    private static final long a = d.a(7222260497880608651L, 1222946181406144500L, MethodHandles.lookup().lookupClass()).a(48914233176078L);

    @Inject(method={"method_5871"}, at={@At(value="HEAD")}, cancellable=true)
    private void 4(CallbackInfoReturnable callbackInfoReturnable) {
        0Z.2(new 0D((class_1297)this, callbackInfoReturnable));
    }

    @Inject(method={"method_5872"}, at={@At(value="HEAD")}, cancellable=true)
    private void 9(double d2, double d3, CallbackInfo callbackInfo) {
        63.4((class_1297)this, d2, d3, callbackInfo);
    }

    @Inject(method={"method_33332"}, at={@At(value="HEAD")}, cancellable=true)
    private void 7(CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l2 = l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9B.class, 47450));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9B.class, 47451))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9B.class, 47452));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9B.class, 47453))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9B.class, 47454));
        9B b = this;
        if (b instanceof class_1309) {
            Object object;
            class_1309 class_13092 = (class_1309)b;
            if (class_13092 instanceof class_1657 && (object = (class_1657)class_13092).method_7340()) {
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            object = 6A.5(objectArray);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l4;
            if (!((5u)object).0(objectArray2)) {
                return;
            }
            callbackInfoReturnable.setReturnValue((Object)this.field_18065.method_30231(class_13092.field_6014, class_13092.field_6036, class_13092.field_5969));
        }
    }

    @ModifyReturnValue(method={"method_18376"}, at={@At(value="RETURN")})
    private class_4050 1(class_4050 class_40502) {
        if (this != 2E.1f.field_1724) {
            return class_40502;
        }
        if (class_40502 == class_4050.field_18081 && !2E.1f.field_1724.method_5715()) {
            return class_4050.field_18076;
        }
        return class_40502;
    }
}

