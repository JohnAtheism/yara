/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.7V;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_1923;
import net.minecraft.class_1944;
import net.minecraft.class_2804;
import net.minecraft.class_3227;
import net.minecraft.class_3568;
import net.minecraft.class_4076;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
@Mixin(value={class_3568.class})
public abstract class 7Q {
    @Unique
    private static final long a = d.a(6971901741724595742L, 2392452482713875686L, MethodHandles.lookup().lookupClass()).a(76059199437408L);

    @Inject(method={"<init>"}, at={@At(value="RETURN")})
    private void 2(CallbackInfo callbackInfo) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Q.class, 43600));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Q.class, 43601))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Q.class, 43602));
        if (!this.5()) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            7V.0(objectArray);
        }
    }

    @Inject(method={"method_15558"}, at={@At(value="HEAD")})
    private void 4(class_1944 class_19442, class_4076 class_40762, class_2804 class_28042, CallbackInfo callbackInfo) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Q.class, 43603));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Q.class, 43604))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Q.class, 43605));
        if (class_19442 == class_1944.field_9282 && !this.5()) {
            Object[] objectArray = new Object[3];
            objectArray[2] = class_28042;
            objectArray[1] = l2;
            objectArray[0] = class_40762.method_18694();
            7V.4(objectArray);
        }
    }

    @Inject(method={"method_15512"}, at={@At(value="HEAD")})
    private void 5(class_1923 class_19232, boolean bl, CallbackInfo callbackInfo) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Q.class, 43606));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Q.class, 43607))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Q.class, 43608));
        int n = (int)(l2 >>> 32);
        int n2 = (int)(l2 << 32 >>> 48);
        int n3 = (int)(l2 << 48 >>> 48);
        if (!bl && !this.5()) {
            Object[] objectArray = new Object[5];
            objectArray[4] = n3;
            objectArray[3] = (int)((short)n2);
            objectArray[2] = n;
            objectArray[1] = class_19232.field_9180;
            objectArray[0] = class_19232.field_9181;
            7V.2(objectArray);
        }
    }

    private boolean 5() {
        return this instanceof class_3227;
    }
}

