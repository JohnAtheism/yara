/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.3h;
import dev.krypton.45;
import dev.krypton.9Z;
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
import net.minecraft.class_1799;
import net.minecraft.class_332;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 3g {
    private static final int 2;
    private static final String[] 8;
    private static final String[] 1;
    private static final double[] 4;
    private static final 2l 9;
    private static int 5;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String FhZABeOfqF = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 3g() {
    }

    public static String 4(Object[] objectArray) {
        double d2 = (Double)objectArray[2];
        long l = (Long)objectArray[1];
        class_1799 class_17992 = (class_1799)objectArray[0];
        double d3 = (Double)objectArray[3];
        double d4 = (Double)objectArray[4];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15786))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15787));
        Object[] objectArray2 = new Object[9];
        objectArray2[8] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3g.class, 1617);
        objectArray2[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3g.class, 1616);
        objectArray2[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3g.class, 1615);
        objectArray2[5] = l2;
        objectArray2[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3g.class, 1614);
        objectArray2[3] = d4;
        objectArray2[2] = d3;
        objectArray2[1] = d2;
        objectArray2[0] = class_17992;
        return 3g.b("\u00d5", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15788)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static String 9(Object[] var0) {
        block24: {
            block22: {
                block23: {
                    block20: {
                        block21: {
                            block19: {
                                block18: {
                                    var3_1 = (Double)var0[2];
                                    var5_2 = (Double)var0[3];
                                    var13_3 = (Double)var0[7];
                                    var11_4 = (Double)var0[6];
                                    var9_5 = (Long)var0[5];
                                    var1_6 = (Double)var0[1];
                                    var15_7 = (Double)var0[8];
                                    var7_8 = (Double)var0[4];
                                    var18_9 = ((var9_5 = 3g.a ^ var9_5) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15789))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15790));
                                    var20_10 = 3h.1();
                                    var21_11 = 3g.b("\u00ff", (Object)((class_1799)var0[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15791)), (long)var9_5);
                                    try {
                                        try {
                                            v0 = var21_11;
                                            if (var20_10 != null) break block18;
                                            if (v0 != true) {
                                            }
                                            ** GOTO lbl54
                                        }
                                        catch (2Q v1) {
                                            throw 3g.a(v1);
                                        }
                                        v0 = 3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15792)), (long)var9_5);
                                    }
                                    catch (2Q v2) {
                                        throw 3g.a(v2);
                                    }
                                }
                                try {
                                    try {
                                        v3 = var20_10;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15793)) < var9_5) ** GOTO lbl49
                                        if (v3 != null) break block19;
                                        if (v0 != 3g.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3g.class, 1799)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15794)) ^ var9_5))) {
                                        }
                                        ** GOTO lbl54
                                    }
                                    catch (2Q v4) {
                                        throw 3g.a(v4);
                                    }
                                    v5 = new Object[1];
                                    v5[0] = var18_9;
                                    v0 = 3g.b("\u00d5", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15795)), (long)var9_5);
                                }
                                catch (2Q v6) {
                                    throw 3g.a(v6);
                                }
                            }
                            try {
                                try {
                                    v3 = var20_10;
lbl49:
                                    // 2 sources

                                    if (v3 != null) break block20;
                                    if (v0 != false) break block21;
                                }
                                catch (2Q v7) {
                                    throw 3g.a(v7);
                                }
lbl54:
                                // 3 sources

                                return null;
                            }
                            catch (2Q v8) {
                                throw 3g.a(v8);
                            }
                        }
                        v9 = 3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15796)), (long)var9_5);
                        v0 = v9;
                        3g.b("\u00fe", (int)(v9 + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15797)), (long)var9_5);
                    }
                    var22_12 = v0;
                    var23_13 = var22_12 * 3g.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3g.class, 1800)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15798)) ^ var9_5));
                    try {
                        try {
                            v10 = 3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15799)), (long)var9_5);
                            v11 = var22_12;
                            v12 = var21_11;
                            if (var20_10 != null) break block22;
                            if (v12 >= ((CallSite)3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15800)), (long)var9_5)).length) break block23;
                        }
                        catch (2Q v13) {
                            throw 3g.a(v13);
                        }
                        v14 = 3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15801)), (long)var9_5)[var21_11];
                        break block24;
                    }
                    catch (2Q v15) {
                        throw 3g.a(v15);
                    }
                }
                v12 = var21_11;
            }
            v14 = 3g.b("\u00d5", (int)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15802)), (long)var9_5);
        }
        v10[v11] = v14;
        3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15803)), (long)var9_5)[var23_13] = (CallSite)var1_6;
        3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15804)), (long)var9_5)[var23_13 + true] = (CallSite)var3_1;
        3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15805)), (long)var9_5)[var23_13 + 2] = (CallSite)var5_2;
        3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15806)), (long)var9_5)[var23_13 + 3] = (CallSite)var7_8;
        3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15807)), (long)var9_5)[var23_13 + 4] = (CallSite)var11_4;
        3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15808)), (long)var9_5)[var23_13 + 5] = (CallSite)var13_3;
        3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15809)), (long)var9_5)[var23_13 + 3g.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3g.class, 1801)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15810)) ^ var9_5))] = (CallSite)var15_7;
        return  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8873);
    }

    private static boolean 3(Object[] objectArray) {
        boolean bl;
        block11: {
            block8: {
                block10: {
                    CallSite callSite;
                    0Z[] zArray;
                    long l;
                    block9: {
                        l = (Long)objectArray[0];
                        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15811))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15812));
                        zArray = 3h.1();
                        try {
                            try {
                                try {
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l2;
                                    if (3g.b("\u00d5", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15813)), (long)l) instanceof 45) break block8;
                                    callSite = 3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15814)), (long)l);
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15815)) <= l || zArray != null) break block9;
                                }
                                catch (2Q q) {
                                    throw 3g.a(q);
                                }
                                if (3g.b("l", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15816)), (long)l) == null) break block10;
                            }
                            catch (2Q q) {
                                throw 3g.a(q);
                            }
                            callSite = 3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15817)), (long)l);
                        }
                        catch (2Q q) {
                            throw 3g.a(q);
                        }
                    }
                    try {
                        bl = 3g.b("l", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15818)), (long)l) instanceof 9Z;
                        if (zArray != null) break block11;
                        if (!bl) break block8;
                    }
                    catch (2Q q) {
                        throw 3g.a(q);
                    }
                }
                bl = true;
                break block11;
            }
            bl = false;
        }
        return bl;
    }

    public static boolean 2(Object[] objectArray) {
        Object object;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = a ^ l;
                0Z[] zArray = 3h.1();
                try {
                    object = 3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15819)), (long)l);
                    if (zArray != null) break block2;
                    if (object <= 0) break block3;
                }
                catch (2Q q) {
                    throw 3g.a(q);
                }
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Could not resolve type clashes
     */
    public static void 3(Object[] objectArray) {
        block17: {
            long l = (Long)objectArray[1];
            class_332 class_3322 = (class_332)objectArray[0];
            long l2 = l = a ^ l;
            long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15820))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15821));
            long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15822))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15823));
            long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15824))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15825));
            long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15826))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15827));
            long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15828))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15829));
            long l8 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15830))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15831));
            long l9 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15832))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15833));
            long l10 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15834))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15835));
            0Z[] zArray = 3h.1();
            try {
                if (3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15836)), (long)l) == false) {
                    return;
                }
            }
            catch (2Q q) {
                throw 3g.a(q);
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l4;
            CallSite callSite = 3g.b("\u00d5", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15837)), (long)l);
            CallSite callSite2 = 3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15838)), (long)l);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = class_3322;
            objectArray3[0] = l3;
            3g.b("\u00ff", (Object)callSite2, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15839)), (long)l);
            try {
                int n = 0;
                while (n < 3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15840)), (long)l)) {
                    0Z[] zArray2;
                    block22: {
                        block25: {
                            block23: {
                                Object object;
                                block20: {
                                    reference var36_17;
                                    reference var34_16;
                                    CallSite callSite3;
                                    reference var31_23;
                                    block21: {
                                        int n2;
                                        block18: {
                                            Object object2;
                                            block19: {
                                                n2 = n * 3g.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3g.class, 1802)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15841)) ^ l));
                                                if (zArray != null) break block17;
                                                CallSite callSite4 = 3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15842)), (long)l)[n2];
                                                CallSite callSite5 = 3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15843)), (long)l)[n2 + 1];
                                                CallSite callSite6 = 3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15844)), (long)l)[n2 + 2];
                                                var31_23 = callSite6 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3g.class, 1618));
                                                callSite3 = 3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15845)), (long)l)[n];
                                                Object[] objectArray4 = new Object[4];
                                                objectArray4[3] = (double)var31_23;
                                                objectArray4[2] = false;
                                                objectArray4[1] = l5;
                                                objectArray4[0] = callSite3;
                                                var34_16 = callSite4 + callSite6 * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3g.class, 1619)) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3g.class, 1620)) - 3g.b("\u00ff", (Object)callSite, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15846)), (long)l);
                                                Object[] objectArray5 = new Object[3];
                                                objectArray5[2] = (double)var31_23;
                                                objectArray5[1] = callSite3;
                                                objectArray5[0] = l8;
                                                var36_17 = callSite5 + callSite6 * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3g.class, 1621)) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3g.class, 1622)) - 3g.b("\u00ff", (Object)callSite, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15847)), (long)l);
                                                try {
                                                    reference cfr_temp_0 = 3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15848)), (long)l)[n2 + 5] - 3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15849)), (long)l)[n2 + 3];
                                                    object2 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                                                    if (zArray != null) break block18;
                                                    if (object2 <= 0) break block19;
                                                }
                                                catch (2Q q) {
                                                    throw 3g.a(q);
                                                }
                                                object2 = true;
                                                break block18;
                                            }
                                            object2 = object = (Object)false;
                                        }
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15850)) < l) break block20;
                                        if (zArray != null) break block20;
                                        try {
                                            block24: {
                                                if (object == false) break block21;
                                                break block24;
                                                catch (2Q q) {
                                                    throw 3g.a(q);
                                                }
                                            }
                                            Object[] objectArray6 = new Object[5];
                                            objectArray6[4] = (double)(3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15855)), (long)l)[n2 + 3g.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3g.class, 1803)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15856)) ^ l))] - 3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15857)), (long)l)[n2 + 4]);
                                            objectArray6[3] = l7;
                                            objectArray6[2] = (double)(3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15853)), (long)l)[n2 + 5] - 3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15854)), (long)l)[n2 + 3]);
                                            objectArray6[1] = (double)3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15852)), (long)l)[n2 + 4];
                                            objectArray6[0] = (double)3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15851)), (long)l)[n2 + 3];
                                            3g.b("\u00ff", (Object)callSite2, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15858)), (long)l);
                                        }
                                        catch (2Q q) {
                                            throw 3g.a(q);
                                        }
                                    }
                                    Object[] objectArray7 = new Object[7];
                                    objectArray7[6] = (double)var31_23;
                                    objectArray7[5] = true;
                                    objectArray7[4] = 3g.b("\u00f0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15859)), (long)l);
                                    objectArray7[3] = (double)var36_17;
                                    objectArray7[2] = l6;
                                    objectArray7[1] = (double)var34_16;
                                    objectArray7[0] = callSite3;
                                    3g.b("\u00ff", (Object)callSite2, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15860)), (long)l);
                                }
                                zArray2 = zArray;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15861)) <= l) break block22;
                                if (zArray2 != null) break block25;
                                try {
                                    block26: {
                                        if (object == false) break block23;
                                        break block26;
                                        catch (2Q q) {
                                            throw 3g.a(q);
                                        }
                                    }
                                    Object[] objectArray8 = new Object[1];
                                    objectArray8[0] = l10;
                                    3g.b("\u00ff", (Object)callSite2, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15862)), (long)l);
                                }
                                catch (2Q q) {
                                    throw 3g.a(q);
                                }
                            }
                            ++n;
                        }
                        zArray2 = zArray;
                    }
                    if (zArray2 == null) continue;
                }
            }
            catch (Throwable throwable) {
                3g.b("\u00fe", (int)3g.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3g.class, 1805)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15867)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15868)), (long)l);
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l9;
                3g.b("\u00ff", (Object)callSite2, (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15869)), (long)l);
                throw throwable;
            }
            if (l < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15863))) {
                3g.b("\u00fe", (int)3g.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3g.class, 1804)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15864)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15865)), (long)l);
                Object[] objectArray10 = new Object[1];
                objectArray10[0] = l9;
                3g.b("\u00ff", (Object)callSite2, (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15866)), (long)l);
            }
        }
    }

    public static void 4(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        3g.b("\u00fe", (int)3g.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3g.class, 1806)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15870)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15871)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block12: {
            block11: {
                3g.a = dev.krypton.d.a(-2888103799523143472L, -7047941561501438351L, MethodHandles.lookup().lookupClass()).a(266157148284880L);
                var11 = 3g.a ^ 40402424882568L;
                var13_1 = (var11 ^ 5224196785444562437L) & 3980997334856586203L;
                3g.e = new Object[48];
                3g.f = new String[48];
                3g.a();
                3g.d = new HashMap<K, V>(13);
                var0_2 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var11 >>> 56);
                for (var1_3 = 1; var1_3 < 8; ++var1_3) {
                    v2 = v2;
                    v2[var1_3] = (byte)(var11 << var1_3 * 8 >>> 56);
                }
                var0_2.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var6_4 = new long[13];
                var3_5 = 0;
                var4_6 = "\u00d2L\u001c\u0010\u00c6\u00abT\u00ad\u0090\u0013N~?\u00fe\u00eaR\u0098vA,\u00e8\u00fa\u0084\u00f0\u0002d\u001a\u008a\u00d1\u00b7\u00f9\u00b6\u00d6\u00a1a\u001d8\u00c1i=@\u00b6^\u00b7\u0098\u00fc\u008eS\u00969*GV\u0000\u00a9c\u00b3\u00ed\u00cc)0x\u00ba\u00a2\u00c0F\u00aa\u00d5\u000b\u0018\u00dev\u009f\u00f6V\u00de]\u00d4\u00c5\u00a3\u00e2[\f\u009f`\u0095\u00dc\u0099";
                var5_7 = "\u00d2L\u001c\u0010\u00c6\u00abT\u00ad\u0090\u0013N~?\u00fe\u00eaR\u0098vA,\u00e8\u00fa\u0084\u00f0\u0002d\u001a\u008a\u00d1\u00b7\u00f9\u00b6\u00d6\u00a1a\u001d8\u00c1i=@\u00b6^\u00b7\u0098\u00fc\u008eS\u00969*GV\u0000\u00a9c\u00b3\u00ed\u00cc)0x\u00ba\u00a2\u00c0F\u00aa\u00d5\u000b\u0018\u00dev\u009f\u00f6V\u00de]\u00d4\u00c5\u00a3\u00e2[\f\u009f`\u0095\u00dc\u0099".length();
                var2_8 = 0;
                while (true) {
                    var7_9 = var4_6.substring(var2_8, var2_8 += 8).getBytes("ISO-8859-1");
                    v3 = var6_4;
                    v4 = var3_5++;
                    v5 = ((long)var7_9[0] & 255L) << 56 | ((long)var7_9[1] & 255L) << 48 | ((long)var7_9[2] & 255L) << 40 | ((long)var7_9[3] & 255L) << 32 | ((long)var7_9[4] & 255L) << 24 | ((long)var7_9[5] & 255L) << 16 | ((long)var7_9[6] & 255L) << 8 | (long)var7_9[7] & 255L;
                    v6 = -1;
                    break block11;
                    break;
                }
lbl31:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_8 < var5_7) ** continue;
                    var4_6 = "\u00c8K\u0080\u00c8\fq\u00a0L\u009e\u00d1\u00a1\u001a(Z\u00f1\u00a3";
                    var5_7 = "\u00c8K\u0080\u00c8\fq\u00a0L\u009e\u00d1\u00a1\u001a(Z\u00f1\u00a3".length();
                    var2_8 = 0;
                    while (true) {
                        var7_9 = var4_6.substring(var2_8, var2_8 += 8).getBytes("ISO-8859-1");
                        v3 = var6_4;
                        v4 = var3_5++;
                        v5 = ((long)var7_9[0] & 255L) << 56 | ((long)var7_9[1] & 255L) << 48 | ((long)var7_9[2] & 255L) << 40 | ((long)var7_9[3] & 255L) << 32 | ((long)var7_9[4] & 255L) << 24 | ((long)var7_9[5] & 255L) << 16 | ((long)var7_9[6] & 255L) << 8 | (long)var7_9[7] & 255L;
                        v6 = 0;
                        break block11;
                        break;
                    }
                    break;
                }
lbl44:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_8 < var5_7) ** continue;
                    break block12;
                    break;
                }
            }
            var8_10 = v5;
            var10_11 = var0_2.doFinal(new byte[]{(byte)(var8_10 >>> 56), (byte)(var8_10 >>> 48), (byte)(var8_10 >>> 40), (byte)(var8_10 >>> 32), (byte)(var8_10 >>> 24), (byte)(var8_10 >>> 16), (byte)(var8_10 >>> 8), (byte)var8_10});
            v7 = ((long)var10_11[0] & 255L) << 56 | ((long)var10_11[1] & 255L) << 48 | ((long)var10_11[2] & 255L) << 40 | ((long)var10_11[3] & 255L) << 32 | ((long)var10_11[4] & 255L) << 24 | ((long)var10_11[5] & 255L) << 16 | ((long)var10_11[6] & 255L) << 8 | (long)var10_11[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl57:
                // 1 sources

                ** continue;
            }
        }
        3g.b = var6_4;
        3g.c = new Integer[13];
        3g.2 = (int)3g.a("q", (int)2096, (long)(var11 ^ 891603172231339200L));
        3g.8 = new String[3g.a("q", (int)7463, (long)(3828577131347397074L ^ var11))];
        3g.1 = new String[3g.a("q", (int)13572, (long)(6035161077045453308L ^ var11))];
        3g.4 = new double[3g.a("q", (int)3289, (long)(2367937736389187618L ^ var11))];
        3g.9 = new 2l((int)3g.a("q", (int)31611, (long)(5039422841682407311L ^ var11)), (int)3g.a("q", (int)3375, (long)(8924534337848039893L ^ var11)), var13_1, (int)3g.a("q", (int)3375, (long)(8924534337848039893L ^ var11)));
        try {
            for (var15_12 = 0; var15_12 < ((CallSite)3g.b("\u00f0", (long)-3318435245824164933L, (long)var11)).length; ++var15_12) {
                3g.b("\u00f0", (long)-3318435245824164933L, (long)var11)[var15_12] = 3g.b("\u00d5", (int)var15_12, (long)-3318920330645368803L, (long)var11);
            }
        }
        catch (2Q v8) {
            throw 3g.a(v8);
        }
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15872))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3g.class, 1807));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8874)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8875)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8876), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3g.class, 1808))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3g.class, 1809))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3g.class, 1810))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3g.class, 1811));
            3g.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 3g.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8877)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8878)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8879)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 10;
            case 1 -> 33;
            case 2 -> 39;
            case 3 -> 18;
            case 4 -> 54;
            case 5 -> 16;
            case 6 -> 26;
            case 7 -> 44;
            case 8 -> 19;
            case 9 -> 45;
            case 10 -> 13;
            case 11 -> 37;
            case 12 -> 51;
            case 13 -> 8;
            case 14 -> 60;
            case 15 -> 27;
            case 16 -> 62;
            case 17 -> 36;
            case 18 -> 15;
            case 19 -> 1;
            case 20 -> 24;
            case 21 -> 42;
            case 22 -> 31;
            case 23 -> 59;
            case 24 -> 30;
            case 25 -> 48;
            case 26 -> 49;
            case 27 -> 20;
            case 28 -> 34;
            case 29 -> 11;
            case 30 -> 9;
            case 31 -> 23;
            case 32 -> 41;
            case 33 -> 56;
            case 34 -> 61;
            case 35 -> 43;
            case 36 -> 46;
            case 37 -> 14;
            case 38 -> 6;
            case 39 -> 40;
            case 40 -> 5;
            case 41 -> 47;
            case 42 -> 21;
            case 43 -> 32;
            case 44 -> 12;
            case 45 -> 29;
            case 46 -> 25;
            case 47 -> 63;
            case 48 -> 28;
            case 49 -> 3;
            case 50 -> 0;
            case 51 -> 50;
            case 52 -> 4;
            case 53 -> 58;
            case 54 -> 35;
            case 55 -> 52;
            case 56 -> 38;
            case 57 -> 57;
            case 58 -> 55;
            case 59 -> 17;
            case 60 -> 2;
            case 61 -> 53;
            case 62 -> 7;
            default -> 22;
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
        3g.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8880);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8881);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8882);
        objectArray[3] = Integer.TYPE;
        3g.f[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8883);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8884);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8885);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8886);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8887);
        objectArray[8] = Boolean.TYPE;
        3g.f[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8888);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8889);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8890);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8891);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8892);
        objectArray[13] = Double.TYPE;
        3g.f[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8893);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8894);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8895);
        objectArray[16] = Void.TYPE;
        3g.f[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8896);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8897);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8898);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8899);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8900);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8901);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8902);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8903);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8904);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8905);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8906);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8907);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8908);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8909);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8910);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8911);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8912);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8913);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8914);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8915);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8916);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8917);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8918);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8919);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8920);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8921);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8922);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8923);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8924);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8925);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8926);
        Object[] objectArray2 = objectArray;
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8927);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 3g.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                3g.e[n] = clazz = Class.forName(f[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = 3g.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 3g.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 3g.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 3g.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 3g.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 3g.a(clazz3, string2, clazz2)) != null) {
                    3g.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 3g.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        3g.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8928))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 3g.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15873), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8929)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 3g.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 3g.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 3g.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = 3g.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 3g.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 3g.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        3g.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8930))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 3g.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15874), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 3g.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        3g.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8931))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 3g.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3g.class, 15875), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8932)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8933));
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'l' || c == '\u00ba' || c == '\u00f0' || c == '\u00fe') {
                field = 3g.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'l' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ba' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 3g.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3g.class, 1812)) ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00d5' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8934)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8935)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8936)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 3g.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8937)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8938)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3g.class, 8939)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(3g.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(3g.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

