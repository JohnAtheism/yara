/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.2E;
import dev.krypton.6Q;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_412;
import net.minecraft.class_4185;
import net.minecraft.class_419;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_8021;
import net.minecraft.class_8667;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
@Mixin(value={class_419.class})
public abstract class 1W
extends class_437 {
    @Shadow
    @Final
    private class_8667 field_44552;
    @Unique
    private class_4185 2;
    @Unique
    private double 0;
    @Unique
    private static final long a = d.a(-8631141795229564537L, 8565962267884765019L, MethodHandles.lookup().lookupClass()).a(182520018318618L);

    protected 1W(class_2561 class_25612) {
        super(class_25612);
    }

    @Inject(method={"method_25426"}, at={@At(value="INVOKE", target="Lnet/minecraft/class_8667;method_48222()V", shift=At.Shift.BEFORE)})
    private void 3(CallbackInfo callbackInfo) {
        long l;
        long l2 = l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 2997));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 2998))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 2999));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3000))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3001));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3002))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3003));
        6Q q = this.9();
        if (q == null) {
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        this.0 = q.8(objectArray) * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1W.class, 179));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        if (q.8(objectArray2) != null) {
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l4;
            if (!q.7(objectArray3)) {
                this.2 = new class_4185.class_7840((class_2561)class_2561.method_43470((String)this.8()), this::8).method_46431();
                this.field_44552.method_52736((class_8021)this.2);
            }
        }
    }

    public void method_25393() {
        block7: {
            block6: {
                long l;
                long l2 = l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3004));
                long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3005))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3006));
                long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3007))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3008));
                6Q q = this.9();
                if (q == null) break block6;
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                if (!q.0(objectArray)) break block6;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                if (q.8(objectArray2) != null) break block7;
            }
            return;
        }
        if (this.0 <= ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1W.class, 180))) {
            this.1();
        } else {
            this.0 -= ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1W.class, 181));
            if (this.2 != null) {
                this.2.method_25355((class_2561)class_2561.method_43470((String)this.8()));
            }
        }
    }

    @Unique
    private 6Q 9() {
        long l;
        long l2;
        block3: {
            block2: {
                long l3;
                long l4 = l3 = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3009));
                l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3010))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3011));
                l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3012))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3013));
                if (2E.4 == null) break block2;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (2E.4.1(objectArray) != null) break block3;
            }
            return null;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = 6Q.class;
        return (6Q)2E.4.1(objectArray).4(objectArray2);
    }

    @Unique
    private String 8() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3014));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3015))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3016));
        6Q q = this.9();
        String string =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1W.class, 2487);
        if (q != null) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (q.0(objectArray)) {
                string = string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1W.class, 2488)) + String.format( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1W.class, 2489), this.0 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1W.class, 182)));
            }
        }
        return string;
    }

    @Unique
    private void 1() {
        6Q q;
        long l;
        long l2;
        block3: {
            block2: {
                long l3;
                long l4 = l3 = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3017));
                l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3018))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3019));
                l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3020))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1W.class, 3021));
                q = this.9();
                if (q == null) break block2;
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                if (q.8(objectArray) != null) break block3;
            }
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        class_412.method_36877((class_437)new class_442(), (class_310)this.field_22787, (class_639)q.8(objectArray), (class_642)q.1(objectArray2), (boolean)false, null);
    }

    private void 8(class_4185 class_41852) {
        this.1();
    }
}

