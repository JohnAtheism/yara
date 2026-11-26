/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.0a;
import dev.krypton.1t;
import dev.krypton.2Q;
import dev.krypton.3T;
import dev.krypton.4X;
import dev.krypton.4a;
import dev.krypton.4e;
import dev.krypton.4j;
import dev.krypton.5u;
import dev.krypton.7G;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 6p
extends 5u {
    private static 6p 7R;
    public 4e 8;
    public 4X 7t;
    public 4e 7s;
    public 4j 7Z;
    4j 3;
    4X 7o;
    4j 7M;
    4j 7h;
    public float 6;
    public float 0;
    private float 1;
    private float 5;
    private float 9;
    private float 4;
    static final boolean 2;
    private static final long b;
    private static final String c;
    private static final long[] d;
    private static final Integer[] e;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;
    private static transient /* synthetic */ String uThsycGaeE = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6p(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41294))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41295));
        super(l2);
    }

    public static 6p 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        return 6p.c("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41296)), (long)l);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public boolean 4(Object[] objectArray) {
        return false;
    }

    @Override
    public boolean 2(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41297))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41298));
        return (boolean)6p.c("C", (Object)6p.c("\u00d3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41299)), (long)l), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41300)), (long)l);
    }

    @3T
    public void 3(1t t) {
        long l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41301));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41302))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41303));
        Object[] objectArray = new Object[2];
        objectArray[1] = false;
        objectArray[0] = l2;
        6p.c("C", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41304)), (long)l);
    }

    public static double 0(Object[] objectArray) {
        double d2 = (Double)objectArray[1];
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[4]).floatValue();
        double d3 = (Double)objectArray[3];
        int n = (Integer)objectArray[2];
        long l2 = (l << 16 | (long)n << 48 >>> 48) ^ b;
        double d4 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6p.class, 2395);
        double d5 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6p.class, 2396);
        double d6 = ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6p.class, 2397)) - 6p.c("\u00f0", (double)(( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6p.class, 2398)) - (double)f), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6p.class, 2399)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41305)), (long)l2);
        return d2 + 6p.c("\u00f0", (double)(d3 - d2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41306)), (long)l2) * (( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6p.class, 2400)) + d5 * 6p.c("\u00f0", (double)(d6 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6p.class, 2401))), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6p.class, 2402)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41307)), (long)l2) + d4 * 6p.c("\u00f0", (double)(d6 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6p.class, 2403))), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6p.class, 2404)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41308)), (long)l2));
    }

    @Override
    public native void 4();

    @Override
    public native void 3();

    @3T
    public void 5(4a a2) {
        block17: {
            6p p;
            long l;
            block16: {
                CallSite callSite;
                block14: {
                    0Z[] zArray;
                    block15: {
                        6p p2;
                        block12: {
                            block13: {
                                l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41309));
                                long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41310))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41311));
                                zArray = 7G.1();
                                try {
                                    try {
                                        p2 = this;
                                        if (zArray != null) break block12;
                                        if (6p.c("C", (Object)6p.c("\u00d3", (Object)p2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41312)), (long)l), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41313)), (long)l) != false) break block13;
                                    }
                                    catch (2Q q) {
                                        throw 6p.a(q);
                                    }
                                    return;
                                }
                                catch (2Q q) {
                                    throw 6p.a(q);
                                }
                            }
                            p2 = this;
                        }
                        try {
                            try {
                                callSite = 6p.c("\u00d3", (Object)p2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41314)), (long)l);
                                if (zArray != null) break block14;
                                if (6p.c("C", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41315)), (long)l) != null) break block15;
                            }
                            catch (2Q q) {
                                throw 6p.a(q);
                            }
                            return;
                        }
                        catch (2Q q) {
                            throw 6p.a(q);
                        }
                    }
                    try {
                        p = this;
                        if (zArray != null) break block16;
                        callSite = 6p.c("\u00d3", (Object)p, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41316)), (long)l);
                    }
                    catch (2Q q) {
                        throw 6p.a(q);
                    }
                }
                try {
                    if (6p.c("C", (Object)6p.c("C", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41317)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41318)), (long)l) == false) break block17;
                    p = this;
                }
                catch (2Q q) {
                    throw 6p.a(q);
                }
            }
            6p.c("\u00c0", (Object)6p.c("C", (Object)6p.c("\u00d3", (Object)p, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41319)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41320)), (long)l), (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41321)), (long)l);
        }
    }

    private void 2(long l) {
        Object object;
        CallSite callSite;
        long l2;
        block8: {
            block7: {
                6p p;
                0Z[] zArray;
                long l3;
                block6: {
                    long l4 = l = b ^ l;
                    long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41322))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41323));
                    l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41324))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41325));
                    l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41326))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41327));
                    zArray = 7G.1();
                    try {
                        try {
                            callSite = 6p.c("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41328)), (long)l);
                            p = this;
                            if (zArray != null) break block6;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l5;
                            if (6p.c("C", (Object)p, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41329)), (long)l) == false) break block7;
                        }
                        catch (2Q q) {
                            throw 6p.a(q);
                        }
                        p = this;
                    }
                    catch (2Q q) {
                        throw 6p.a(q);
                    }
                }
                try {
                    object = 6p.c("C", (Object)6p.c("\u00d3", (Object)p, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41330)), (long)l), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41331)), (long)l);
                    if (zArray != null) break block8;
                    if (object == false) break block7;
                }
                catch (2Q q) {
                    throw 6p.a(q);
                }
                object = true;
                break block8;
            }
            object = false;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = (boolean)object;
        objectArray[1] = callSite;
        objectArray[0] = l2;
        6p.c("\u00f0", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41332)), (long)l);
    }

    /*
     * Exception decompiling
     */
    @3T
    public void 6(0a var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public float 9(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        float f2 = ((Float)objectArray[1]).floatValue();
        float f3 = ((Float)objectArray[2]).floatValue();
        long l = (Long)objectArray[3];
        l = b ^ l;
        return f2 + 6p.c("\u00f0", (float)(f3 - f2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41522)), (long)l) * f;
    }

    public double 3(Object[] objectArray) {
        double d2 = (Double)objectArray[3];
        Object object = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        long l = (Long)objectArray[0];
        l = b ^ l;
        object = 6p.c("\u00f0", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6p.class, 2405)), (double)6p.c("\u00f0", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6p.class, 2406)), (double)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41523)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41524)), (long)l);
        double d4 = object * object * (( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6p.class, 2407)) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6p.class, 2408)) * object);
        return d3 + 6p.c("\u00f0", (double)(d2 - d3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41525)), (long)l) * d4;
    }

    public static void 7(Args args) {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                long l2 = l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41526));
                long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41527))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41528));
                long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41529))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41530));
                0Z[] zArray = 7G.1();
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                callSite = 6p.c("\u00f0", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41531)), (long)l);
                try {
                    try {
                        if (zArray != null) break block4;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l4;
                        if (6p.c("C", (Object)callSite, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41532)), (long)l) == false) break block5;
                    }
                    catch (2Q q) {
                        throw 6p.a(q);
                    }
                    6p.c("C", (Object)args, (int)0, (Object)6p.c("\u00f0", (float)6p.c("\u00d3", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41533)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41534)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41535)), (long)l);
                }
                catch (2Q q) {
                    throw 6p.a(q);
                }
            }
            6p.c("C", (Object)args, (int)1, (Object)6p.c("\u00f0", (float)6p.c("\u00d3", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41536)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41537)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41538)), (long)l);
        }
    }

    public static void 7(float f, CallbackInfoReturnable callbackInfoReturnable) {
        block8: {
            CallSite callSite;
            long l;
            long l2;
            block7: {
                long l3 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41539));
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41540))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41541));
                long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41542))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41543));
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41544))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41545));
                0Z[] zArray = 7G.1();
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                CallSite callSite2 = 6p.c("\u00f0", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41546)), (long)l2);
                try {
                    try {
                        callSite = callSite2;
                        if (zArray != null) break block7;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l5;
                        if (6p.c("C", (Object)callSite, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41547)), (long)l2) == false) break block8;
                    }
                    catch (2Q q) {
                        throw 6p.a(q);
                    }
                    callSite = callSite2;
                }
                catch (2Q q) {
                    throw 6p.a(q);
                }
            }
            try {
                if (6p.c("C", (Object)6p.c("\u00d3", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41548)), (long)l2), (long)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41549)), (long)l2) != false) {
                    6p.c("C", (Object)callbackInfoReturnable, (Object)6p.c("\u00f0", (float)f, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41550)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41551)), (long)l2);
                }
            }
            catch (2Q q) {
                throw 6p.a(q);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static void 9(class_746 var0, double var1_1, double var3_2) {
        block29: {
            block30: {
                block31: {
                    block28: {
                        block27: {
                            block26: {
                                block25: {
                                    v0 = var5_3 = 6p.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41552));
                                    var7_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41553))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41554));
                                    var9_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41555))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41556));
                                    var11_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41557))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41558));
                                    var13_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41559))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41560));
                                    var15_8 = 7G.1();
                                    v1 = new Object[1];
                                    v1[0] = var9_5;
                                    var16_9 = 6p.c("\u00f0", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41561)), (long)var5_3);
                                    try {
                                        v2 = var16_9;
                                        if (var15_8 != null) break block25;
                                        if (v2 != null) {
                                        }
                                        ** GOTO lbl103
                                    }
                                    catch (2Q v3) {
                                        throw 6p.a(v3);
                                    }
                                    v2 = var16_9;
                                }
                                try {
                                    try {
                                        if (var15_8 != null) break block26;
                                        v4 = new Object[1];
                                        v4[0] = var11_6;
                                        if (6p.c("C", (Object)v2, (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41562)), (long)var5_3) != false) {
                                        }
                                        ** GOTO lbl103
                                    }
                                    catch (2Q v5) {
                                        throw 6p.a(v5);
                                    }
                                    v2 = var16_9;
                                }
                                catch (2Q v6) {
                                    throw 6p.a(v6);
                                }
                            }
                            try {
                                try {
                                    try {
                                        if (var15_8 != null) break block27;
                                        v7 = new Object[2];
                                        v7[1] = 6p.c("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41564)), (long)var5_3);
                                        v7[0] = var7_4;
                                        if (6p.c("C", (Object)6p.c("\u00d3", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41563)), (long)var5_3), (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41565)), (long)var5_3) != false) {
                                        }
                                        ** GOTO lbl98
                                    }
                                    catch (2Q v8) {
                                        throw 6p.a(v8);
                                    }
                                    v9 = var16_9;
                                    v10 = v9;
                                    v11 = new Object[1];
                                    v11[0] = var13_7;
                                    v12 = 6p.c("\u00d3", (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41566)), (long)var5_3) + (float)(var1_1 / (( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6p.class, 2409)) / 6p.c("C", (Object)6p.c("\u00d3", (Object)var16_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41567)), (long)var5_3), (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41568)), (long)var5_3)));
                                    if (var15_8 != null) break block28;
                                }
                                catch (2Q v13) {
                                    throw 6p.a(v13);
                                }
                                6p.c("\u00c0", (Object)v10, (float)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41569)), (long)var5_3);
                                v14 = var16_9;
                                v15 = new Object[1];
                                v15[0] = var13_7;
                                6p.c("\u00c0", (Object)v14, (float)(6p.c("\u00d3", (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41570)), (long)var5_3) + (float)(var3_2 / (( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6p.class, 2410)) / 6p.c("C", (Object)6p.c("\u00d3", (Object)var16_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41571)), (long)var5_3), (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41572)), (long)var5_3)))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41573)), (long)var5_3);
                                v2 = var16_9;
                            }
                            catch (2Q v16) {
                                throw 6p.a(v16);
                            }
                        }
                        try {
                            if (!(6p.c("\u00f0", (float)6p.c("\u00d3", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41574)), (long)var5_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41575)), (long)var5_3) > ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6p.class, 775)))) break block29;
                            v10 = var16_9;
                            v12 = 6p.c("\u00d3", (Object)var16_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41576)), (long)var5_3);
                        }
                        catch (2Q v17) {
                            throw 6p.a(v17);
                        }
                    }
                    try {
                        try {
                            if (var15_8 != null) break block30;
                            if (!(v12 > ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6p.class, 776)))) break block31;
                        }
                        catch (2Q v18) {
                            throw 6p.a(v18);
                        }
                        v12 =  /* dynamic constant */ (reference)(reference)Constants.cf("c", MethodHandles.lookup(), "cf", 6p.class, 777);
                        break block30;
                    }
                    catch (2Q v19) {
                        throw 6p.a(v19);
                    }
                }
                v12 =  /* dynamic constant */ (reference)(reference)Constants.cf("c", MethodHandles.lookup(), "cf", 6p.class, 778);
            }
            try {
                try {
                    6p.c("\u00c0", (Object)v10, (float)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41577)), (long)var5_3);
                    if (var15_8 == null) break block29;
lbl98:
                    // 2 sources

                    6p.c("C", (Object)var0, (double)var1_1, (double)var3_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41578)), (long)var5_3);
                    if (var15_8 == null) break block29;
                }
                catch (2Q v20) {
                    throw 6p.a(v20);
                }
lbl103:
                // 3 sources

                6p.c("C", (Object)var0, (double)var1_1, (double)var3_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41579)), (long)var5_3);
            }
            catch (2Q v21) {
                throw 6p.a(v21);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block13: {
            block12: {
                block14: {
                    a.init(6p.class, 111);
                    6p.b = dev.krypton.d.a(4288651855369174392L, -6270947517786101185L, MethodHandles.lookup().lookupClass()).a(118251614815128L);
                    var14 = 6p.b ^ 98756849385203L;
                    6p.j = new Object[122];
                    6p.k = new String[122];
                    6p.b();
                    var11_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var14 >>> 56);
                    for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                        v2 = v2;
                        v2[var12_2] = (byte)(var14 << var12_2 * 8 >>> 56);
                    }
                    break block14;
lbl17:
                    // 1 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var13_3 = var11_1.doFinal("\u00b6\u00f1\u000e\u0018\u0092\r\u00b9\u0001\u00d6T\nu\u0084\u00bd\u0083\u0089\u00b6b\u0084P|0^\u00f9>\u00b3\u00a3\u00c3\u00e8\u00d5\u00a4\u0081".getBytes("ISO-8859-1"));
                ** while (true)
                6p.c = 6p.a(var13_3).intern();
                6p.i = new HashMap<K, V>(13);
                var0_4 = Cipher.getInstance("DES/CBC/NoPadding");
                v3 = SecretKeyFactory.getInstance("DES");
                v4 = new byte[8];
                v5 = v4;
                v4[0] = (byte)(var14 >>> 56);
                for (var1_5 = 1; var1_5 < 8; ++var1_5) {
                    v5 = v5;
                    v5[var1_5] = (byte)(var14 << var1_5 * 8 >>> 56);
                }
                var0_4.init(2, (Key)v3.generateSecret(new DESKeySpec(v5)), new IvParameterSpec(new byte[8]));
                var6_6 = new long[20];
                var3_7 = 0;
                var4_8 = "!:d`\u001d\u0015\u00c3\u00f8\u008a\u009f\u0089\u00f2\u0003\u0094;>\u008fw8\u0001l\u00afV\u00f4}\u00b4*\u00c7\u00d2Le\u0010\u0095\u00a0I\u00af\u00ebk\u00fa\u0005\u00ef\u00e8K\u00d3\u0011\u00a1s\u00d6:\u0015\u00b9\u0014\u0094\u00c3\u00a1\f\u00a8\u0014:\u00b0\u0013\u00e7\u007f\u00d2\u00e2<\u00fa\u008c\u00f7V$U\u00df\u00d0\u0088#\u001c\u0080\u001c\u00a91\u001e'q\u0004\u001f\u001b\u00b4\u001f\u00cc\u001d\u0000\u0094v\u00c1\u00b9\u00a0L\u0098/\u00a5\u00f7\u000eu\u000f\u00ad\u0093\u00bcc\u00f1h\u00b2O\u00b55}\u00f6|\u00b66nU\u00f2\u00c0d\u00d8\u00b9\u008f:\u00e9\u00f8<\u00d4>\r\u00f5\u00d8\\\u00899\u00a6\u00ea\u0080\u00e2";
                var5_9 = "!:d`\u001d\u0015\u00c3\u00f8\u008a\u009f\u0089\u00f2\u0003\u0094;>\u008fw8\u0001l\u00afV\u00f4}\u00b4*\u00c7\u00d2Le\u0010\u0095\u00a0I\u00af\u00ebk\u00fa\u0005\u00ef\u00e8K\u00d3\u0011\u00a1s\u00d6:\u0015\u00b9\u0014\u0094\u00c3\u00a1\f\u00a8\u0014:\u00b0\u0013\u00e7\u007f\u00d2\u00e2<\u00fa\u008c\u00f7V$U\u00df\u00d0\u0088#\u001c\u0080\u001c\u00a91\u001e'q\u0004\u001f\u001b\u00b4\u001f\u00cc\u001d\u0000\u0094v\u00c1\u00b9\u00a0L\u0098/\u00a5\u00f7\u000eu\u000f\u00ad\u0093\u00bcc\u00f1h\u00b2O\u00b55}\u00f6|\u00b66nU\u00f2\u00c0d\u00d8\u00b9\u008f:\u00e9\u00f8<\u00d4>\r\u00f5\u00d8\\\u00899\u00a6\u00ea\u0080\u00e2".length();
                var2_10 = 0;
                while (true) {
                    var7_11 = var4_8.substring(var2_10, var2_10 += 8).getBytes("ISO-8859-1");
                    v6 = var6_6;
                    v7 = var3_7++;
                    v8 = ((long)var7_11[0] & 255L) << 56 | ((long)var7_11[1] & 255L) << 48 | ((long)var7_11[2] & 255L) << 40 | ((long)var7_11[3] & 255L) << 32 | ((long)var7_11[4] & 255L) << 24 | ((long)var7_11[5] & 255L) << 16 | ((long)var7_11[6] & 255L) << 8 | (long)var7_11[7] & 255L;
                    v9 = -1;
                    break block12;
                    break;
                }
lbl48:
                // 1 sources

                while (true) {
                    v6[v7] = v10;
                    if (var2_10 < var5_9) ** continue;
                    var4_8 = "\u000bqzi\u00d2\u007f\u00cc^n\u00d2\u00e0e\u001a\u00f2\u00ee\u000b";
                    var5_9 = "\u000bqzi\u00d2\u007f\u00cc^n\u00d2\u00e0e\u001a\u00f2\u00ee\u000b".length();
                    var2_10 = 0;
                    while (true) {
                        var7_11 = var4_8.substring(var2_10, var2_10 += 8).getBytes("ISO-8859-1");
                        v6 = var6_6;
                        v7 = var3_7++;
                        v8 = ((long)var7_11[0] & 255L) << 56 | ((long)var7_11[1] & 255L) << 48 | ((long)var7_11[2] & 255L) << 40 | ((long)var7_11[3] & 255L) << 32 | ((long)var7_11[4] & 255L) << 24 | ((long)var7_11[5] & 255L) << 16 | ((long)var7_11[6] & 255L) << 8 | (long)var7_11[7] & 255L;
                        v9 = 0;
                        break block12;
                        break;
                    }
                    break;
                }
lbl61:
                // 1 sources

                while (true) {
                    v6[v7] = v10;
                    if (var2_10 < var5_9) ** continue;
                    break block13;
                    break;
                }
            }
            var8_12 = v8;
            var10_13 = var0_4.doFinal(new byte[]{(byte)(var8_12 >>> 56), (byte)(var8_12 >>> 48), (byte)(var8_12 >>> 40), (byte)(var8_12 >>> 32), (byte)(var8_12 >>> 24), (byte)(var8_12 >>> 16), (byte)(var8_12 >>> 8), (byte)var8_12});
            v10 = ((long)var10_13[0] & 255L) << 56 | ((long)var10_13[1] & 255L) << 48 | ((long)var10_13[2] & 255L) << 40 | ((long)var10_13[3] & 255L) << 32 | ((long)var10_13[4] & 255L) << 24 | ((long)var10_13[5] & 255L) << 16 | ((long)var10_13[6] & 255L) << 8 | (long)var10_13[7] & 255L;
            switch (v9) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl74:
                // 1 sources

                ** continue;
            }
        }
        6p.d = var6_6;
        6p.e = new Integer[20];
        try {
            v11 = 6p.c("C", 6p.class, (long)2353159440518161903L, (long)var14) == false;
        }
        catch (2Q v12) {
            throw 6p.a(v12);
        }
        6p.2 = v11;
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6p.class, 4990)) & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41580))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6p.class, 4991));
        if (e[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = d[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24758)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24759)), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24760), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6p.class, 4992))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6p.class, 4993))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6p.class, 4994))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6p.class, 4995));
            6p.e[n2] = n3;
        }
        return e[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 6p.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24761)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24762)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24763)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 40;
            case 1 -> 19;
            case 2 -> 48;
            case 3 -> 21;
            case 4 -> 49;
            case 5 -> 11;
            case 6 -> 45;
            case 7 -> 4;
            case 8 -> 14;
            case 9 -> 51;
            case 10 -> 53;
            case 11 -> 23;
            case 12 -> 10;
            case 13 -> 6;
            case 14 -> 59;
            case 15 -> 2;
            case 16 -> 29;
            case 17 -> 44;
            case 18 -> 27;
            case 19 -> 47;
            case 20 -> 58;
            case 21 -> 37;
            case 22 -> 17;
            case 23 -> 26;
            case 24 -> 57;
            case 25 -> 25;
            case 26 -> 54;
            case 27 -> 18;
            case 28 -> 42;
            case 29 -> 5;
            case 30 -> 62;
            case 31 -> 12;
            case 32 -> 52;
            case 33 -> 24;
            case 34 -> 55;
            case 35 -> 34;
            case 36 -> 35;
            case 37 -> 46;
            case 38 -> 31;
            case 39 -> 56;
            case 40 -> 43;
            case 41 -> 13;
            case 42 -> 33;
            case 43 -> 9;
            case 44 -> 7;
            case 45 -> 1;
            case 46 -> 15;
            case 47 -> 16;
            case 48 -> 20;
            case 49 -> 61;
            case 50 -> 36;
            case 51 -> 22;
            case 52 -> 0;
            case 53 -> 3;
            case 54 -> 38;
            case 55 -> 41;
            case 56 -> 60;
            case 57 -> 28;
            case 58 -> 39;
            case 59 -> 50;
            case 60 -> 30;
            case 61 -> 32;
            case 62 -> 8;
            default -> 63;
        };
        int[] nArray = new int[6];
        int n5 = 0;
        while (n5 < 6) {
            n2 = 7 * (5 - n5);
            n = (int)(l >>> n2 & 0x7FL);
            if ((n -= n4) < 0) {
                n += 128;
            }
            nArray[n5] = n;
            ++n5;
        }
        char[] cArray = ((String)object).toCharArray();
        n2 = 0;
        while (n2 < cArray.length) {
            n = nArray[n2 % nArray.length];
            if (n == 0) break;
            cArray[n2] = (char)(cArray[n2] ^ n);
            ++n2;
        }
        6p.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24764);
        objectArray[1] = Double.TYPE;
        6p.k[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24765);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24766);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24767);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24768);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24769);
        objectArray[6] = Boolean.TYPE;
        6p.k[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24770);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24771);
        objectArray[8] = Long.TYPE;
        6p.k[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24772);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24773);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24774);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24775);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24776);
        objectArray[13] = Void.TYPE;
        6p.k[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24777);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24778);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24779);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24780);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24781);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24782);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24783);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24784);
        objectArray[21] = Float.TYPE;
        6p.k[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24785);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24786);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24787);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24788);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24789);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24790);
        objectArray[27] = Integer.TYPE;
        6p.k[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24791);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24792);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24793);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24794);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24795);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24796);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24797);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24798);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24799);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24800);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24801);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24802);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24803);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24804);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24805);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24806);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24807);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24808);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24809);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24810);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24811);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24812);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24813);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24814);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24815);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24816);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24817);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24818);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24819);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24820);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24821);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24822);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24823);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24824);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24825);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24826);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24827);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24828);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24829);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24830);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24831);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24832);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24833);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24834);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24835);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24836);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24837);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24838);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24839);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24840);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24841);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24842);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24843);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24844);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24845);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24846);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24847);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24848);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24849);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24850);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24851);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24852);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24853);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24854);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24855);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24856);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24857);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24858);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24859);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24860);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24861);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24862);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24863);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24864);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24865);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24866);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24867);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24868);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24869);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24870);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24871);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24872);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24873);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24874);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24875);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24876);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24877);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24878);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24879);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24880);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24881);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24882);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24883);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24884);
        Object[] objectArray2 = objectArray;
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24885);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 6p.e(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                6p.j[n] = clazz = Class.forName(k[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = 6p.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 6p.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 6p.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = 6p.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6p.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6p.c(clazz3, string2, clazz2)) != null) {
                    6p.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6p.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6p.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24886))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6p.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41581), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24887)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method;
        }
        return null;
    }

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 6p.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 6p.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 6p.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = 6p.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
                int n4 = string2.indexOf(8, ++n3);
                string = string2.substring(n3, n4);
                int n5 = -1;
                int n6 = n4;
                do {
                    ++n5;
                    ++n6;
                } while ((n6 = string2.indexOf(8, n6)) > -1);
                n2 = n5 - 1;
                classArray2 = new Class[n2];
                clazz2 = null;
                n6 = n4 + 1;
                for (int i = 0; i < n5; ++i) {
                    int n7 = string2.indexOf(8, n6);
                    clazz2 = 6p.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6p.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        6p.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24888))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6p.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41582), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6p.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6p.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24889))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6p.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6p.class, 41583), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24890)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24891));
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d3' || c == '\u00c0' || c == 'i' || c == '\u00d8') {
                field = 6p.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6p.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'C' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00f0' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24892)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24893)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24894)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 6p.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24895)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24896)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6p.class, 24897)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6p.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(6p.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

