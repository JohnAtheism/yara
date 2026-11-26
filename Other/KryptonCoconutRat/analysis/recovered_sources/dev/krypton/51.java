/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.krypton.0Z;
import dev.krypton.0a;
import dev.krypton.1Z;
import dev.krypton.2E;
import dev.krypton.2F;
import dev.krypton.3g;
import dev.krypton.42;
import dev.krypton.48;
import dev.krypton.56;
import dev.krypton.5S;
import dev.krypton.63;
import dev.krypton.6_;
import dev.krypton.6y;
import dev.krypton.71;
import dev.krypton.9Z;
import dev.krypton.9p;
import dev.krypton.9x;
import dev.krypton.9y;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_11228;
import net.minecraft.class_11246;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4184;
import net.minecraft.class_437;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_758;
import net.minecraft.class_9779;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
@Mixin(value={class_757.class})
public abstract class 51 {
    @Shadow
    @Final
    class_11246 field_59966;
    @Shadow
    @Final
    private class_4184 field_18765;
    @Shadow
    @Final
    private class_310 field_4015;
    @Shadow
    @Final
    private class_11228 field_59965;
    @Shadow
    @Final
    private class_758 field_60793;
    @Unique
    private 9x 9;
    @Unique
    private static final long a = d.a(-5991318686317739389L, 4422642432652102235L, MethodHandles.lookup().lookupClass()).a(232252831206416L);

    @Shadow
    protected abstract void method_3186(class_4587 var1, float var2);

    @Shadow
    protected abstract void method_3198(class_4587 var1, float var2);

    @Inject(method={"method_3188"}, at={@At(value="INVOKE_STRING", target="Lnet/minecraft/class_3695;method_15405(Ljava/lang/String;)V", args={"ldc=hand"})}, locals=LocalCapture.CAPTURE_FAILEXCEPTION)
    private void 6(class_9779 class_97792, CallbackInfo callbackInfo, @Local(ordinal=0) Matrix4f matrix4f, @Local(ordinal=1) Matrix4f matrix4f2, @Local(ordinal=0) float f, @Local class_4587 class_45872) {
        long l;
        long l2 = l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21743));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21744))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21745));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21746))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21747));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21748))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21749));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21750))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21751));
        if (2E.1f == null || 2E.1f.field_1687 == null || 2E.1f.field_1724 == null) {
            return;
        }
        if (this.9 == null) {
            this.9 = new 9x(l6, 48.7D, 48.75);
        }
        RenderSystem.getModelViewStack().pushMatrix().mul((Matrix4fc)matrix4f2);
        2E.1d.method_22903();
        this.method_3198(2E.1d, this.field_18765.method_55437());
        if (((Boolean)2E.1f.field_1690.method_42448().method_41753()).booleanValue()) {
            this.method_3186(2E.1d, this.field_18765.method_55437());
        }
        Matrix4f matrix4f3 = new Matrix4f((Matrix4fc)2E.1d.method_23760().method_23761()).invert();
        RenderSystem.getModelViewStack().mul((Matrix4fc)matrix4f3);
        2E.1d.method_22909();
        Object[] objectArray = new Object[3];
        objectArray[2] = l5;
        objectArray[1] = new Matrix4f((Matrix4fc)matrix4f2);
        objectArray[0] = matrix4f;
        9x.35(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        this.9.9f(objectArray2);
        0Z.2(new 71(class_45872, this.9, f, this.field_18765.method_71156().field_1352, this.field_18765.method_71156().field_1351, this.field_18765.method_71156().field_1350));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = class_45872;
        objectArray3[0] = l4;
        this.9.3(objectArray3);
        RenderSystem.getModelViewStack().popMatrix();
    }

    @Inject(method={"method_22973"}, at={@At(value="RETURN")})
    private void 2(float f, CallbackInfoReturnable callbackInfoReturnable) {
        6_ _;
        long l;
        long l2;
        block5: {
            block4: {
                long l3;
                long l4 = l3 = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21752));
                long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21753))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21754));
                long l6 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21755))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21756));
                l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21757))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21758));
                l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21759))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21760));
                Object[] objectArray = new Object[1];
                objectArray[0] = l6;
                _ = 6_.1(objectArray);
                if (_ == null) break block4;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                if (_.0(objectArray2)) break block5;
            }
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        float f2 = _.8(objectArray);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l2;
        float f3 = _.9(objectArray3);
        if (f2 != ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 51.class, 272)) || f3 != ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 51.class, 273))) {
            ((Matrix4f)callbackInfoReturnable.getReturnValue()).scale(f2, f3,  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 51.class, 274));
        }
    }

    @ModifyArgs(method={"method_3188"}, at=@At(value="INVOKE", target="Lnet/minecraft/class_11279;method_71095(IIF)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"))
    private void 2(Args args) {
        6_ _;
        long l;
        long l2;
        long l3;
        block3: {
            block2: {
                long l4;
                long l5 = l4 = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21761));
                long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21762))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21763));
                l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21764))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21765));
                long l7 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21766))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21767));
                l2 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21768))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21769));
                l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21770))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21771));
                Object[] objectArray = new Object[1];
                objectArray[0] = l7;
                _ = 6_.1(objectArray);
                if (_ == null) break block2;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l6;
                if (_.8(objectArray2)) break block3;
            }
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        float f = _.8(objectArray);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l2;
        float f2 = _.9(objectArray3);
        int n = (Integer)args.get(0);
        float f3 = ((Float)args.get(2)).floatValue();
        args.set(0, (Object)Math.max(1, Math.round((float)n * f2 / f)));
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l3;
        objectArray4[1] = Float.valueOf(f2);
        objectArray4[0] = Float.valueOf(f3);
        args.set(2, (Object)Float.valueOf(6_.0(objectArray4)));
    }

    @Inject(method={"method_3202"}, at={@At(value="HEAD")}, cancellable=true)
    private void 1(CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l2 = l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21772));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21773))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21774));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21775))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21776));
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        if (63.8(objectArray).0(objectArray2)) {
            callbackInfoReturnable.setReturnValue((Object)false);
        }
    }

    @Inject(method={"method_3192"}, at={@At(value="HEAD")})
    private void 0(class_9779 class_97792, boolean bl, CallbackInfo callbackInfo) {
        long l;
        long l2 = l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21777));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21778))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21779));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21780))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21781));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21782))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21783));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21784))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21785));
        long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21786))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21787));
        long l8 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21788))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21789));
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        1Z.5(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        3g.4(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l6;
        6y.6y(objectArray3);
        if (!(this.field_4015.field_1755 instanceof 56) || !this.field_4015.method_1569()) {
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l4;
            5S.4(objectArray4);
        }
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l8;
        if (!42.0(objectArray5) || this.field_4015.field_1690.field_1842) {
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l7;
            9y.9(objectArray6);
        }
    }

    @Inject(method={"method_3192"}, at={@At(value="INVOKE", target="Lnet/minecraft/class_11228;method_70890(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V", shift=At.Shift.AFTER)})
    private void 2(class_9779 class_97792, boolean bl, CallbackInfo callbackInfo) {
        9Z z;
        class_437 class_4372;
        int n;
        int n2;
        long l;
        long l2;
        long l3;
        block9: {
            long l4;
            block8: {
                long l5;
                long l6 = l5 = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21790));
                long l7 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21791))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21792));
                l3 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21793))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21794));
                l4 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21795))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21796));
                l2 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21797))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21798));
                long l8 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21799))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21800));
                l = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21801))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21802));
                long l9 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21803))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21804));
                long l10 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21805))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21806));
                long l11 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21807))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21808));
                long l12 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21809))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21810));
                if (2E.4 == null) {
                    return;
                }
                n2 = (int)this.field_4015.field_1729.method_68879(this.field_4015.method_22683());
                n = (int)this.field_4015.field_1729.method_68883(this.field_4015.method_22683());
                this.4(n2, n);
                Object[] objectArray = new Object[1];
                objectArray[0] = l9;
                if (9y.1(objectArray)) {
                    this.field_59966.method_70926();
                    class_332 class_3322 = new class_332(this.field_4015, this.field_59966, n2, n);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l7;
                    objectArray2[0] = class_3322;
                    9y.8(objectArray2);
                    this.1();
                    return;
                }
                class_4372 = this.field_4015.field_1755;
                if (!(class_4372 instanceof 9Z)) {
                    return;
                }
                z = (9Z)class_4372;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l10;
                objectArray3[0] = this.field_4015;
                if (9Z.6(objectArray3)) {
                    this.field_59966.method_70926();
                    class_4372 = new class_332(this.field_4015, this.field_59966, n2, n);
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l12;
                    2F.6(objectArray4);
                    0Z.2(new 0a((class_332)class_4372, class_97792.method_60637(true)));
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l11;
                    objectArray5[0] = class_4372;
                    42.5(objectArray5);
                    this.1();
                    this.4(n2, n);
                }
                if (!(z instanceof 56)) break block8;
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l8;
                if (9p.3(objectArray6)) break block9;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = z.1(new Object[0]);
            objectArray[0] = l4;
            9p.9(objectArray);
        }
        this.field_59966.method_70926();
        class_4372 = new class_332(this.field_4015, this.field_59966, n2, n);
        Object[] objectArray = new Object[5];
        objectArray[4] = Float.valueOf(class_97792.method_60636());
        objectArray[3] = n;
        objectArray[2] = l;
        objectArray[1] = n2;
        objectArray[0] = class_4372;
        z.0Y(objectArray);
        this.1();
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l3;
        if (!z.9(objectArray7)) {
            return;
        }
        this.field_59966.method_70926();
        class_332 class_3323 = new class_332(this.field_4015, this.field_59966, n2, n);
        Object[] objectArray8 = new Object[5];
        objectArray8[4] = Float.valueOf(class_97792.method_60636());
        objectArray8[3] = n;
        objectArray8[2] = n2;
        objectArray8[1] = l2;
        objectArray8[0] = class_3323;
        z.04(objectArray8);
        this.1();
    }

    @Unique
    private void 4(int n, int n2) {
        long l;
        long l2 = l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21811));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21812))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21813));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21814))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 51.class, 21815));
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        if (!3g.2(objectArray)) {
            return;
        }
        this.field_59966.method_70926();
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = new class_332(this.field_4015, this.field_59966, n, n2);
        3g.3(objectArray2);
    }

    @Unique
    private void 1() {
        RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(this.field_4015.method_1522().method_30278(),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 51.class, 1907));
        this.field_59965.method_70890(this.field_60793.method_71109(class_758.class_4596.field_60101));
        this.field_59965.method_70879();
    }
}

