/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.7H;
import dev.krypton.9s;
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

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 7m {
    private static 9s 3;
    private static int 5;
    private static double 6;
    private static double 9;
    private static double 7;
    private static double 4;
    private static final int 2;
    private static final double[] 8;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final long e;
    private static final Object[] f;
    private static final String[] g;
    private static transient /* synthetic */ String bDFtNSrDDA = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 7m() {
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static boolean 5(Object[] var0) {
        block60: {
            block57: {
                block58: {
                    block55: {
                        block56: {
                            block53: {
                                block54: {
                                    block52: {
                                        block51: {
                                            block49: {
                                                block50: {
                                                    var1_1 = (Double)var0[0];
                                                    var7_2 = (Double)var0[3];
                                                    var9_3 = (Long)var0[4];
                                                    var3_4 = (Double)var0[1];
                                                    var5_5 = (Double)var0[2];
                                                    var9_3 = 7m.a ^ var9_3;
                                                    var11_6 = 7H.5();
                                                    try {
                                                        try {
                                                            v0 /* !! */  = 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44417)), (long)var9_3);
                                                            if (var11_6 != 0) break block49;
                                                            if (v0 /* !! */  != false) break block50;
                                                        }
                                                        catch (2Q v1) {
                                                            throw 7m.a(v1);
                                                        }
                                                        return false;
                                                    }
                                                    catch (2Q v2) {
                                                        throw 7m.a(v2);
                                                    }
                                                }
                                                try {
                                                    v3 = var5_5;
                                                    v4 = var1_1;
                                                    if (var11_6 != 0) break block51;
                                                    cfr_temp_0 = v3 - v4;
                                                    v0 /* !! */  = (CallSite)(cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1));
                                                }
                                                catch (2Q v5) {
                                                    throw 7m.a(v5);
                                                }
                                            }
                                            if (v0 /* !! */  < 0) {
                                                var12_7 = var1_1;
                                                var1_1 = var5_5;
                                                var5_5 = var12_7;
                                            }
                                            try {
                                                v3 = var7_2;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44418)) <= var9_3 || var11_6 != 0) break block52;
                                                v4 = var3_4;
                                            }
                                            catch (2Q v6) {
                                                throw 7m.a(v6);
                                            }
                                        }
                                        if (v3 < v4) {
                                            var12_7 = var3_4;
                                            var3_4 = var7_2;
                                            var7_2 = var12_7;
                                        }
                                        v3 = var5_5;
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                cfr_temp_1 = v3 - 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44419)), (long)var9_3);
                                                                v7 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                                                if (var11_6 != 0) break block53;
                                                                if (v7 < 0) break block54;
                                                            }
                                                            catch (2Q v8) {
                                                                throw 7m.a(v8);
                                                            }
                                                            cfr_temp_2 = var1_1 - 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44420)), (long)var9_3);
                                                            v7 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                            if (var11_6 != 0) break block53;
                                                        }
                                                        catch (2Q v9) {
                                                            throw 7m.a(v9);
                                                        }
                                                        if (v7 > 0) break block54;
                                                    }
                                                    catch (2Q v10) {
                                                        throw 7m.a(v10);
                                                    }
                                                    cfr_temp_3 = var7_2 - 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44421)), (long)var9_3);
                                                    v7 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                                    if (var11_6 != 0) break block53;
                                                }
                                                catch (2Q v11) {
                                                    throw 7m.a(v11);
                                                }
                                                if (v7 < 0) break block54;
                                            }
                                            catch (2Q v12) {
                                                throw 7m.a(v12);
                                            }
                                            cfr_temp_4 = var3_4 - 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44422)), (long)var9_3);
                                            v13 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                                            if (var9_3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44423)) || var11_6 != 0) break block55;
                                        }
                                        catch (2Q v14) {
                                            throw 7m.a(v14);
                                        }
                                        if (v13 <= 0) break block56;
                                    }
                                    catch (2Q v15) {
                                        throw 7m.a(v15);
                                    }
                                }
                                v7 = (double)false;
                            }
                            return (boolean)v7;
                        }
                        v13 = (double)7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44424)), (long)var9_3);
                    }
                    try {
                        try {
                            v16 /* !! */  = var11_6;
                            if (var9_3 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44425))) {
                                if (v16 /* !! */  != 0) break block57;
                                v16 /* !! */  = 7m.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7m.class, 5276)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44426)) ^ var9_3));
                            }
                            if (v13 <= v16 /* !! */ ) break block58;
                        }
                        catch (2Q v17) {
                            throw 7m.a(v17);
                        }
                        return true;
                    }
                    catch (2Q v18) {
                        throw 7m.a(v18);
                    }
                }
                v13 = var12_8 = (double)false;
            }
            block42: while (var12_8 < 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44427)), (long)var9_3) * 4) {
                block61: {
                    block64: {
                        block63: {
                            block62: {
                                block59: {
                                    try {
                                        try {
                                            try {
                                                v19 = var5_5;
                                                v20 = 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44428)), (long)var9_3);
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44429)) < var9_3 || var11_6 != 0) break block59;
                                                cfr_temp_5 = v19 - v20[var12_8];
                                                v21 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                                                if (var11_6 != 0) break block60;
                                            }
                                            catch (2Q v22) {
                                                throw 7m.a(v22);
                                            }
                                            if (v21 < 0) break block61;
                                        }
                                        catch (2Q v23) {
                                            throw 7m.a(v23);
                                        }
                                        v19 = var1_1;
                                        v20 = 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44430)), (long)var9_3);
                                    }
                                    catch (2Q v24) {
                                        throw 7m.a(v24);
                                    }
                                }
                                try {
                                    try {
                                        v25 = var12_8;
                                        v26 = 2;
                                        if (var9_3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44431))) ** GOTO lbl164
                                        v25 = v25 + v26;
                                        if (var11_6 != 0) break block62;
                                        cfr_temp_6 = v19 - v20[v25];
                                        v27 = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 > 0.0 ? 1 : -1);
                                        if (var9_3 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44432))) {
                                            if (v27 > 0) break block61;
                                        }
                                        ** GOTO lbl195
                                    }
                                    catch (2Q v28) {
                                        throw 7m.a(v28);
                                    }
                                    v19 = var7_2;
                                    v20 = 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44433)), (long)var9_3);
                                    v25 = var12_8 + true;
                                }
                                catch (2Q v29) {
                                    throw 7m.a(v29);
                                }
                            }
                            try {
                                try {
                                    v26 = var11_6;
lbl164:
                                    // 2 sources

                                    if (v26 != 0) break block63;
                                    cfr_temp_7 = v19 - v20[v25];
                                    v27 = cfr_temp_7 == 0.0 ? 0 : (cfr_temp_7 < 0.0 ? -1 : 1);
                                    if (var9_3 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44434))) {
                                        if (v27 < 0) break block61;
                                    }
                                    ** GOTO lbl195
                                }
                                catch (2Q v30) {
                                    throw 7m.a(v30);
                                }
                                v19 = var3_4;
                                v20 = 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44435)), (long)var9_3);
                                v25 = var12_8 + 3;
                            }
                            catch (2Q v31) {
                                throw 7m.a(v31);
                            }
                        }
                        try {
                            cfr_temp_8 = v19 - v20[v25];
                            v32 = cfr_temp_8 == 0.0 ? 0 : (cfr_temp_8 > 0.0 ? 1 : -1);
                            if (var11_6 != 0) break block64;
                            if (v32 > 0) break block61;
                        }
                        catch (2Q v33) {
                            throw 7m.a(v33);
                        }
                        v32 = (double)true;
                    }
                    return (boolean)v32;
                }
                var12_8 += 4;
                do {
                    v27 = var11_6;
lbl195:
                    // 3 sources

                    if (v27 == 0) continue block42;
                } while (var9_3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44436)));
            }
            v21 = 0;
        }
        return (boolean)v21;
    }

    public static void 7(Object[] objectArray) {
        float f = ((Float)objectArray[11]).floatValue();
        double d2 = (Double)objectArray[2];
        long l = (Long)objectArray[0];
        double d3 = (Double)objectArray[1];
        double d4 = (Double)objectArray[4];
        double d5 = (Double)objectArray[3];
        double d6 = (Double)objectArray[5];
        double d7 = (Double)objectArray[8];
        2l l2 = (2l)objectArray[10];
        double d8 = (Double)objectArray[7];
        double d9 = (Double)objectArray[6];
        double d10 = (Double)objectArray[9];
        long l3 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44437))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44438));
        Object[] objectArray2 = new Object[13];
        objectArray2[12] = Float.valueOf(f);
        objectArray2[11] = l2;
        objectArray2[10] = l2;
        objectArray2[9] = d10;
        objectArray2[8] = d7;
        objectArray2[7] = d8;
        objectArray2[6] = d9;
        objectArray2[5] = d6;
        objectArray2[4] = d4;
        objectArray2[3] = d5;
        objectArray2[2] = l3;
        objectArray2[1] = d2;
        objectArray2[0] = d3;
        7m.b("R", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44439)), (long)l);
    }

    public static void 0(Object[] objectArray) {
        2l l = (2l)objectArray[10];
        double d2 = (Double)objectArray[7];
        double d3 = (Double)objectArray[1];
        double d4 = (Double)objectArray[4];
        double d5 = (Double)objectArray[6];
        long l2 = (Long)objectArray[5];
        double d6 = (Double)objectArray[3];
        double d7 = (Double)objectArray[12];
        double d8 = (Double)objectArray[9];
        double d9 = (Double)objectArray[0];
        double d10 = (Double)objectArray[8];
        double d11 = (Double)objectArray[2];
        long l3 = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44440))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44441));
        int n = (int)7m.b("R", (long)1L, (long)7m.b("R", (long)e, (long)7m.b("R", (double)(d7 * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7m.class, 2548))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44442)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44443)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44444)), (long)l2);
        Object[] objectArray2 = new Object[13];
        objectArray2[12] = Float.valueOf((float)(7m.b("R", (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7m.class, 813)), (float)((Float)objectArray[11]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44445)), (long)l2) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7m.class, 814)) * (float)n));
        objectArray2[11] = l;
        objectArray2[10] = l;
        objectArray2[9] = d8;
        objectArray2[8] = d10;
        objectArray2[7] = d2;
        objectArray2[6] = d5;
        objectArray2[5] = d4;
        objectArray2[4] = d6;
        objectArray2[3] = d11;
        objectArray2[2] = l3;
        objectArray2[1] = d3;
        objectArray2[0] = d9;
        7m.b("R", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44446)), (long)l2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static void 1(Object[] var0) {
        block54: {
            block56: {
                block55: {
                    block47: {
                        block53: {
                            block51: {
                                block52: {
                                    block49: {
                                        block50: {
                                            block48: {
                                                block45: {
                                                    block43: {
                                                        block44: {
                                                            block41: {
                                                                block42: {
                                                                    block39: {
                                                                        block40: {
                                                                            var3_1 = (Double)var0[1];
                                                                            var17_2 = (Double)var0[8];
                                                                            var1_3 = (Double)var0[0];
                                                                            var23_4 = ((Float)var0[12]).floatValue();
                                                                            var21_5 = (2l)var0[11];
                                                                            var5_6 = (Long)var0[2];
                                                                            var9_7 = (Double)var0[4];
                                                                            var13_8 = (Double)var0[6];
                                                                            var7_9 = (Double)var0[3];
                                                                            var11_10 = (Double)var0[5];
                                                                            var15_11 = (Double)var0[7];
                                                                            var19_12 = (Double)var0[9];
                                                                            var22_13 = (2l)var0[10];
                                                                            v0 = var5_6 = 7m.a ^ var5_6;
                                                                            var24_14 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44447))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44448));
                                                                            var26_15 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44449))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44450));
                                                                            var28_16 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44451))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44452));
                                                                            var30_17 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44453))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44454));
                                                                            var32_18 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44455))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44456));
                                                                            var34_19 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44457))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44458));
                                                                            var36_20 = 7H.5();
                                                                            try {
                                                                                try {
                                                                                    v1 = 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44459)), (long)var5_6);
                                                                                    if (var36_20) break block39;
                                                                                    if (v1 != null) break block40;
                                                                                }
                                                                                catch (2Q v2) {
                                                                                    throw 7m.a(v2);
                                                                                }
                                                                                7m.b("\u00ee", (9s)new 9s(var30_17, (VertexFormat)7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44460)), (long)var5_6), (VertexFormat.class_5596)7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44461)), (long)var5_6), (int)7m.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7m.class, 5277)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44462)) ^ var5_6)), (int)7m.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7m.class, 5278)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44463)) ^ var5_6))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44464)), (long)var5_6);
                                                                            }
                                                                            catch (2Q v3) {
                                                                                throw 7m.a(v3);
                                                                            }
                                                                        }
                                                                        v1 = 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44465)), (long)var5_6);
                                                                    }
                                                                    try {
                                                                        try {
                                                                            if (var36_20) break block41;
                                                                            v4 = new Object[1];
                                                                            v4[0] = var24_14;
                                                                            if (7m.b("m", (Object)v1, (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44466)), (long)var5_6) != false) break block42;
                                                                        }
                                                                        catch (2Q v5) {
                                                                            throw 7m.a(v5);
                                                                        }
                                                                        v6 = new Object[1];
                                                                        v6[0] = var26_15;
                                                                        7m.b("m", (Object)7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44467)), (long)var5_6), (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44468)), (long)var5_6);
                                                                    }
                                                                    catch (2Q v7) {
                                                                        throw 7m.a(v7);
                                                                    }
                                                                }
                                                                v1 = 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44469)), (long)var5_6);
                                                            }
                                                            v8 = new Object[1];
                                                            v8[0] = var32_18;
                                                            7m.b("m", (Object)v1, (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44470)), (long)var5_6);
                                                            var37_21 = (float)var1_3;
                                                            var38_22 = (float)var3_1;
                                                            var39_23 = (float)var7_9;
                                                            var40_24 = (float)var9_7;
                                                            var41_25 = (float)var11_10;
                                                            var42_26 = (float)var13_8;
                                                            var43_27 = (float)var15_11;
                                                            var44_28 = (float)var17_2;
                                                            var45_29 = (float)7m.b("\u00f4", (Object)var22_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44471)), (long)var5_6) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7m.class, 815));
                                                            var46_30 = (float)7m.b("\u00f4", (Object)var22_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44472)), (long)var5_6) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7m.class, 816));
                                                            var47_31 = (float)7m.b("\u00f4", (Object)var22_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44473)), (long)var5_6) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7m.class, 817));
                                                            var48_32 = (float)7m.b("\u00f4", (Object)var22_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44474)), (long)var5_6) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7m.class, 818));
                                                            var49_33 = (float)7m.b("\u00f4", (Object)var21_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44475)), (long)var5_6) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7m.class, 819));
                                                            var50_34 = (float)7m.b("\u00f4", (Object)var21_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44476)), (long)var5_6) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7m.class, 820));
                                                            var51_35 = (float)7m.b("\u00f4", (Object)var21_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44477)), (long)var5_6) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7m.class, 821));
                                                            var52_36 = (float)7m.b("\u00f4", (Object)var21_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44478)), (long)var5_6) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7m.class, 822));
                                                            var53_37 = var1_3 - var19_12;
                                                            var55_38 = var3_1 - var19_12;
                                                            var57_39 = var7_9 + var19_12;
                                                            var59_40 = var9_7 + var19_12;
                                                            v9 = new Object[16];
                                                            v9[15] = Float.valueOf(var23_4);
                                                            v9[14] = Float.valueOf(var48_32);
                                                            v9[13] = Float.valueOf(var47_31);
                                                            v9[12] = Float.valueOf(var46_30);
                                                            v9[11] = Float.valueOf(var45_29);
                                                            v9[10] = Float.valueOf(var44_28);
                                                            v9[9] = var34_19;
                                                            v9[8] = Float.valueOf(var43_27);
                                                            v9[7] = Float.valueOf(var42_26);
                                                            v9[6] = Float.valueOf(var41_25);
                                                            v9[5] = Float.valueOf(var40_24);
                                                            v9[4] = Float.valueOf(var39_23);
                                                            v9[3] = Float.valueOf(var38_22);
                                                            v9[2] = Float.valueOf(var37_21);
                                                            v9[1] = var55_38;
                                                            v9[0] = var53_37;
                                                            var61_41 = 7m.b("R", (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44479)), (long)var5_6);
                                                            v10 = new Object[16];
                                                            v10[15] = Float.valueOf(var23_4);
                                                            v10[14] = Float.valueOf(var48_32);
                                                            v10[13] = Float.valueOf(var47_31);
                                                            v10[12] = Float.valueOf(var46_30);
                                                            v10[11] = Float.valueOf(var45_29);
                                                            v10[10] = Float.valueOf(var44_28);
                                                            v10[9] = var34_19;
                                                            v10[8] = Float.valueOf(var43_27);
                                                            v10[7] = Float.valueOf(var42_26);
                                                            v10[6] = Float.valueOf(var41_25);
                                                            v10[5] = Float.valueOf(var40_24);
                                                            v10[4] = Float.valueOf(var39_23);
                                                            v10[3] = Float.valueOf(var38_22);
                                                            v10[2] = Float.valueOf(var37_21);
                                                            v10[1] = var59_40;
                                                            v10[0] = var53_37;
                                                            var62_42 = 7m.b("R", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44480)), (long)var5_6);
                                                            v11 = new Object[16];
                                                            v11[15] = Float.valueOf(var23_4);
                                                            v11[14] = Float.valueOf(var52_36);
                                                            v11[13] = Float.valueOf(var51_35);
                                                            v11[12] = Float.valueOf(var50_34);
                                                            v11[11] = Float.valueOf(var49_33);
                                                            v11[10] = Float.valueOf(var44_28);
                                                            v11[9] = var34_19;
                                                            v11[8] = Float.valueOf(var43_27);
                                                            v11[7] = Float.valueOf(var42_26);
                                                            v11[6] = Float.valueOf(var41_25);
                                                            v11[5] = Float.valueOf(var40_24);
                                                            v11[4] = Float.valueOf(var39_23);
                                                            v11[3] = Float.valueOf(var38_22);
                                                            v11[2] = Float.valueOf(var37_21);
                                                            v11[1] = var59_40;
                                                            v11[0] = var57_39;
                                                            var63_43 = 7m.b("R", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44481)), (long)var5_6);
                                                            v12 = new Object[16];
                                                            v12[15] = Float.valueOf(var23_4);
                                                            v12[14] = Float.valueOf(var52_36);
                                                            v12[13] = Float.valueOf(var51_35);
                                                            v12[12] = Float.valueOf(var50_34);
                                                            v12[11] = Float.valueOf(var49_33);
                                                            v12[10] = Float.valueOf(var44_28);
                                                            v12[9] = var34_19;
                                                            v12[8] = Float.valueOf(var43_27);
                                                            v12[7] = Float.valueOf(var42_26);
                                                            v12[6] = Float.valueOf(var41_25);
                                                            v12[5] = Float.valueOf(var40_24);
                                                            v12[4] = Float.valueOf(var39_23);
                                                            v12[3] = Float.valueOf(var38_22);
                                                            v12[2] = Float.valueOf(var37_21);
                                                            v12[1] = var55_38;
                                                            v12[0] = var57_39;
                                                            var64_44 = 7m.b("R", (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44482)), (long)var5_6);
                                                            try {
                                                                v13 = new Object[5];
                                                                v13[4] = (int)var64_44;
                                                                v13[3] = var28_16;
                                                                v13[2] = (int)var63_43;
                                                                v13[1] = (int)var62_42;
                                                                v13[0] = (int)var61_41;
                                                                7m.b("m", (Object)7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44483)), (long)var5_6), (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44484)), (long)var5_6);
                                                                v14 = 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44485)), (long)var5_6);
                                                                if (var5_6 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44486)) || var36_20) break block43;
                                                                v15 =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7m.class, 5279);
                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44487)) >= var5_6) {
                                                                    if (v14 >= 7m.a("x", (int)v15, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44488)) ^ var5_6))) break block44;
                                                                }
                                                                ** GOTO lbl195
                                                            }
                                                            catch (2Q v16) {
                                                                throw 7m.a(v16);
                                                            }
                                                            var65_45 = 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44489)), (long)var5_6) * 4;
                                                            7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44490)), (long)var5_6)[var65_45] = (CallSite)var53_37;
                                                            7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44491)), (long)var5_6)[var65_45 + true] = (CallSite)var55_38;
                                                            7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44492)), (long)var5_6)[var65_45 + 2] = (CallSite)var57_39;
                                                            7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44493)), (long)var5_6)[var65_45 + 3] = (CallSite)var59_40;
                                                        }
                                                        try {
                                                            v17 /* !! */  = 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44494)), (long)var5_6);
                                                            if (var5_6 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44495))) break block45;
                                                            v15 = (int)var36_20;
lbl195:
                                                            // 2 sources

                                                            if (v15 != 0) break block45;
                                                            v14 = v17 /* !! */ ;
                                                            7m.b("\u00ee", (int)(v17 /* !! */  + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44496)), (long)var5_6);
                                                        }
                                                        catch (2Q v18) {
                                                            throw 7m.a(v18);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            block46: {
                                                                try {
                                                                    if (v14 != false) break block46;
                                                                    7m.b("\u00ee", (double)var53_37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44497)), (long)var5_6);
                                                                    if (var5_6 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44498))) break block47;
                                                                    7m.b("\u00ee", (double)var55_38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44499)), (long)var5_6);
                                                                    7m.b("\u00ee", (double)var57_39, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44500)), (long)var5_6);
                                                                    7m.b("\u00ee", (double)var59_40, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44501)), (long)var5_6);
                                                                    if (!var36_20) break block47;
                                                                }
                                                                catch (2Q v19) {
                                                                    throw 7m.a(v19);
                                                                }
                                                            }
                                                            v20 = var53_37;
                                                            v21 = 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44502)), (long)var5_6);
                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44503)) <= var5_6 || var36_20) break block48;
                                                        }
                                                        catch (2Q v22) {
                                                            throw 7m.a(v22);
                                                        }
                                                        cfr_temp_0 = v20 - v21;
                                                        v17 /* !! */  = (CallSite)(cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1));
                                                    }
                                                    catch (2Q v23) {
                                                        throw 7m.a(v23);
                                                    }
                                                }
                                                try {
                                                    if (v17 /* !! */  < 0) {
                                                        7m.b("\u00ee", (double)var53_37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44504)), (long)var5_6);
                                                    }
                                                }
                                                catch (2Q v24) {
                                                    throw 7m.a(v24);
                                                }
                                                v20 = var55_38;
                                                v21 = 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44505)), (long)var5_6);
                                            }
                                            try {
                                                try {
                                                    v25 = var36_20;
                                                    if (var5_6 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44506))) {
                                                        if (v25) break block49;
                                                        if (!(v20 < v21)) break block50;
                                                    }
                                                    ** GOTO lbl258
                                                }
                                                catch (2Q v26) {
                                                    throw 7m.a(v26);
                                                }
                                                7m.b("\u00ee", (double)var55_38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44507)), (long)var5_6);
                                            }
                                            catch (2Q v27) {
                                                throw 7m.a(v27);
                                            }
                                        }
                                        v20 = var57_39;
                                        v21 = 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44508)), (long)var5_6);
                                    }
                                    try {
                                        try {
                                            v25 = var36_20;
lbl258:
                                            // 2 sources

                                            if (v25) break block51;
                                            if (!(v20 > v21)) break block52;
                                        }
                                        catch (2Q v28) {
                                            throw 7m.a(v28);
                                        }
                                        7m.b("\u00ee", (double)var57_39, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44509)), (long)var5_6);
                                    }
                                    catch (2Q v29) {
                                        throw 7m.a(v29);
                                    }
                                }
                                try {
                                    v20 = var59_40;
                                    if (var36_20) break block53;
                                    v21 = 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44510)), (long)var5_6);
                                }
                                catch (2Q v30) {
                                    throw 7m.a(v30);
                                }
                            }
                            try {
                                if (!(v20 > v21)) break block47;
                                v20 = var59_40;
                            }
                            catch (2Q v31) {
                                throw 7m.a(v31);
                            }
                        }
                        7m.b("\u00ee", (double)v20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44511)), (long)var5_6);
                    }
                    try {
                        try {
                            if (0Z.5() != null) break block54;
                            if (!var36_20) break block55;
                        }
                        catch (2Q v32) {
                            throw 7m.a(v32);
                        }
                        v33 = false;
                        break block56;
                    }
                    catch (2Q v34) {
                        throw 7m.a(v34);
                    }
                }
                v33 = true;
            }
            7H.1(v33);
        }
    }

    private static int 6(Object[] objectArray) {
        float f = ((Float)objectArray[10]).floatValue();
        float f2 = ((Float)objectArray[6]).floatValue();
        float f3 = ((Float)objectArray[8]).floatValue();
        float f4 = ((Float)objectArray[4]).floatValue();
        float f5 = ((Float)objectArray[11]).floatValue();
        float f6 = ((Float)objectArray[5]).floatValue();
        double d2 = (Double)objectArray[1];
        float f7 = ((Float)objectArray[7]).floatValue();
        float f8 = ((Float)objectArray[15]).floatValue();
        float f9 = ((Float)objectArray[3]).floatValue();
        float f10 = ((Float)objectArray[14]).floatValue();
        float f11 = ((Float)objectArray[2]).floatValue();
        float f12 = ((Float)objectArray[13]).floatValue();
        long l = (Long)objectArray[9];
        double d3 = (Double)objectArray[0];
        float f13 = ((Float)objectArray[12]).floatValue();
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44512))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44513));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44514))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44515));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44516))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44517));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44518))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44519));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l3;
        objectArray2[1] = d2;
        objectArray2[0] = d3;
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = Float.valueOf(f6);
        objectArray3[3] = Float.valueOf(f4);
        objectArray3[2] = l5;
        objectArray3[1] = Float.valueOf(f9);
        objectArray3[0] = Float.valueOf(f11);
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = Float.valueOf(f);
        objectArray4[3] = Float.valueOf(f3);
        objectArray4[2] = l5;
        objectArray4[1] = Float.valueOf(f7);
        objectArray4[0] = Float.valueOf(f2);
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = Float.valueOf(f10);
        objectArray5[3] = Float.valueOf(f12);
        objectArray5[2] = l5;
        objectArray5[1] = Float.valueOf(f13);
        objectArray5[0] = Float.valueOf(f5);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = Float.valueOf(f8);
        objectArray6[0] = l6;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l4;
        return (int)7m.b("m", (Object)7m.b("m", (Object)7m.b("m", (Object)7m.b("m", (Object)7m.b("m", (Object)7m.b("m", (Object)7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44520)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44521)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44522)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44523)), (long)l), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44524)), (long)l), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44525)), (long)l), (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44526)), (long)l);
    }

    public static void 6(Object[] objectArray) {
        Object object;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        block2: {
            block3: {
                l6 = (Long)objectArray[0];
                long l7 = l6 = a ^ l6;
                l5 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44527))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44528));
                l4 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44529))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44530));
                l3 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44531))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44532));
                l2 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44533))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44534));
                l = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44535))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44536));
                boolean bl = 7H.5();
                try {
                    object = 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44537)), (long)l6);
                    if (bl) break block2;
                    if (object != false) break block3;
                }
                catch (2Q q) {
                    throw 7m.a(q);
                }
                return;
            }
            object = false;
        }
        7m.b("\u00ee", (int)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44538)), (long)l6);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = 7m.b("m", (Object)7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44540)), (long)l6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44541)), (long)l6);
        objectArray3[0] = l3;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44543)), (long)l6);
        objectArray4[0] = l5;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = 7m.b("\u00e5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44545)), (long)l6);
        objectArray5[0] = l2;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l4;
        7m.b("m", (Object)7m.b("m", (Object)7m.b("m", (Object)7m.b("m", (Object)7m.b("R", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44539)), (long)l6), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44542)), (long)l6), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44544)), (long)l6), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44546)), (long)l6), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44547)), (long)l6);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block12: {
            block11: {
                block10: {
                    a.b804821ee8d998c32.a.init(7m.class, 69);
                    7m.a = dev.krypton.d.a(-2156641756299952007L, -8509490905779470648L, MethodHandles.lookup().lookupClass()).a(13529235138475L);
                    var16 = 7m.a ^ 74836103801697L;
                    7m.f = new Object[71];
                    7m.g = new String[71];
                    7m.a();
                    7m.d = new HashMap<K, V>(13);
                    var5_1 = Cipher.getInstance("DES/CBC/NoPadding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var16 >>> 56);
                    for (var6_2 = 1; var6_2 < 8; ++var6_2) {
                        v2 = v2;
                        v2[var6_2] = (byte)(var16 << var6_2 * 8 >>> 56);
                    }
                    var5_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var11_3 = new long[6];
                    var8_4 = 0;
                    var9_5 = "\u00ff\u00ce\u008a\u000b5\u00e8Z\u00ff\u001d\u0099\u000b@\u00ea>\u001c\u00f97\u00c9\u009d\u00af\u0017F\u0013O\u00b8\u0082\u001b\u0098\u0005u\u00ba~";
                    var10_6 = "\u00ff\u00ce\u008a\u000b5\u00e8Z\u00ff\u001d\u0099\u000b@\u00ea>\u001c\u00f97\u00c9\u009d\u00af\u0017F\u0013O\u00b8\u0082\u001b\u0098\u0005u\u00ba~".length();
                    var7_7 = 0;
                    while (true) {
                        var12_8 = var9_5.substring(var7_7, var7_7 += 8).getBytes("ISO-8859-1");
                        v3 = var11_3;
                        v4 = var8_4++;
                        v5 = ((long)var12_8[0] & 255L) << 56 | ((long)var12_8[1] & 255L) << 48 | ((long)var12_8[2] & 255L) << 40 | ((long)var12_8[3] & 255L) << 32 | ((long)var12_8[4] & 255L) << 24 | ((long)var12_8[5] & 255L) << 16 | ((long)var12_8[6] & 255L) << 8 | (long)var12_8[7] & 255L;
                        v6 = -1;
                        break block10;
                        break;
                    }
lbl30:
                    // 1 sources

                    while (true) {
                        v3[v4] = v7;
                        if (var7_7 < var10_6) ** continue;
                        var9_5 = "U\u001fv\u008a<\u00ef\u00b6\u00fb\u0001l\u0091\u0019\u008f\u0085r\u00cf";
                        var10_6 = "U\u001fv\u008a<\u00ef\u00b6\u00fb\u0001l\u0091\u0019\u008f\u0085r\u00cf".length();
                        var7_7 = 0;
                        while (true) {
                            var12_8 = var9_5.substring(var7_7, var7_7 += 8).getBytes("ISO-8859-1");
                            v3 = var11_3;
                            v4 = var8_4++;
                            v5 = ((long)var12_8[0] & 255L) << 56 | ((long)var12_8[1] & 255L) << 48 | ((long)var12_8[2] & 255L) << 40 | ((long)var12_8[3] & 255L) << 32 | ((long)var12_8[4] & 255L) << 24 | ((long)var12_8[5] & 255L) << 16 | ((long)var12_8[6] & 255L) << 8 | (long)var12_8[7] & 255L;
                            v6 = 0;
                            break block10;
                            break;
                        }
                        break;
                    }
lbl43:
                    // 1 sources

                    while (true) {
                        v3[v4] = v7;
                        if (var7_7 < var10_6) ** continue;
                        break block11;
                        break;
                    }
                }
                var13_9 = v5;
                var15_10 = var5_1.doFinal(new byte[]{(byte)(var13_9 >>> 56), (byte)(var13_9 >>> 48), (byte)(var13_9 >>> 40), (byte)(var13_9 >>> 32), (byte)(var13_9 >>> 24), (byte)(var13_9 >>> 16), (byte)(var13_9 >>> 8), (byte)var13_9});
                v7 = ((long)var15_10[0] & 255L) << 56 | ((long)var15_10[1] & 255L) << 48 | ((long)var15_10[2] & 255L) << 40 | ((long)var15_10[3] & 255L) << 32 | ((long)var15_10[4] & 255L) << 24 | ((long)var15_10[5] & 255L) << 16 | ((long)var15_10[6] & 255L) << 8 | (long)var15_10[7] & 255L;
                switch (v6) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl56:
                    // 1 sources

                    ** continue;
                }
            }
            7m.b = var11_3;
            7m.c = new Integer[6];
            7m.2 = (int)7m.a("x", (int)26736, (long)(var16 ^ 7856585925272708008L));
            var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
            v8 = SecretKeyFactory.getInstance("DES");
            v9 = new byte[8];
            v10 = v9;
            v9[0] = (byte)(var16 >>> 56);
            for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                v10 = v10;
                v10[var1_12] = (byte)(var16 << var1_12 * 8 >>> 56);
            }
            break block12;
lbl71:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_11.init(2, (Key)v8.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
        var2_13 = -8104463063614279102L;
        var4_14 = var0_11.doFinal(new byte[]{(byte)(var2_13 >>> 56), (byte)(var2_13 >>> 48), (byte)(var2_13 >>> 40), (byte)(var2_13 >>> 32), (byte)(var2_13 >>> 24), (byte)(var2_13 >>> 16), (byte)(var2_13 >>> 8), (byte)var2_13});
        ** while (true)
        7m.e = ((long)var4_14[0] & 255L) << 56 | ((long)var4_14[1] & 255L) << 48 | ((long)var4_14[2] & 255L) << 40 | ((long)var4_14[3] & 255L) << 32 | ((long)var4_14[4] & 255L) << 24 | ((long)var4_14[5] & 255L) << 16 | ((long)var4_14[6] & 255L) << 8 | (long)var4_14[7] & 255L;
        7m.8 = new double[7m.a("x", (int)2144, (long)(8345339247830647742L ^ var16))];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44548))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7m.class, 5280));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27087)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27088)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27089), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7m.class, 5281))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7m.class, 5282))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7m.class, 5283))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7m.class, 5284));
            7m.c[n2] = n3;
        }
        return c[n2];
    }

    private static native int a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27090)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27091)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27092)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 1;
            case 1 -> 63;
            case 2 -> 39;
            case 3 -> 0;
            case 4 -> 55;
            case 5 -> 29;
            case 6 -> 16;
            case 7 -> 45;
            case 8 -> 33;
            case 9 -> 10;
            case 10 -> 40;
            case 11 -> 48;
            case 12 -> 20;
            case 13 -> 31;
            case 14 -> 61;
            case 15 -> 47;
            case 16 -> 21;
            case 17 -> 15;
            case 18 -> 28;
            case 19 -> 37;
            case 20 -> 58;
            case 21 -> 12;
            case 22 -> 42;
            case 23 -> 19;
            case 24 -> 52;
            case 25 -> 60;
            case 26 -> 26;
            case 27 -> 14;
            case 28 -> 62;
            case 29 -> 43;
            case 30 -> 56;
            case 31 -> 7;
            case 32 -> 11;
            case 33 -> 17;
            case 34 -> 53;
            case 35 -> 51;
            case 36 -> 36;
            case 37 -> 30;
            case 38 -> 25;
            case 39 -> 41;
            case 40 -> 9;
            case 41 -> 38;
            case 42 -> 13;
            case 43 -> 50;
            case 44 -> 5;
            case 45 -> 34;
            case 46 -> 49;
            case 47 -> 59;
            case 48 -> 22;
            case 49 -> 4;
            case 50 -> 23;
            case 51 -> 54;
            case 52 -> 8;
            case 53 -> 6;
            case 54 -> 18;
            case 55 -> 2;
            case 56 -> 32;
            case 57 -> 24;
            case 58 -> 35;
            case 59 -> 46;
            case 60 -> 57;
            case 61 -> 27;
            case 62 -> 3;
            default -> 44;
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
        7m.g[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = f;
        f[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27093);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27094);
        objectArray[2] = Integer.TYPE;
        7m.g[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27095);
        objectArray[3] = Double.TYPE;
        7m.g[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27096);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27097);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27098);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27099);
        objectArray[7] = Void.TYPE;
        7m.g[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27100);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27101);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27102);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27103);
        objectArray[11] = Boolean.TYPE;
        7m.g[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27104);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27105);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27106);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27107);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27108);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27109);
        objectArray[17] = Float.TYPE;
        7m.g[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27110);
        objectArray[18] = Long.TYPE;
        7m.g[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27111);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27112);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27113);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27114);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27115);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27116);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27117);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27118);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27119);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27120);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27121);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27122);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27123);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27124);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27125);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27126);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27127);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27128);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27129);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27130);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27131);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27132);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27133);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27134);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27135);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27136);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27137);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27138);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27139);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27140);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27141);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27142);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27143);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27144);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27145);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27146);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27147);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27148);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27149);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27150);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27151);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27152);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27153);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27154);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27155);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27156);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27157);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27158);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27159);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27160);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27161);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27162);
        Object[] objectArray2 = objectArray;
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27163);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 7m.a(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                7m.f[n] = clazz = Class.forName(g[n]);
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

    private static native Field b(Class var0, String var1, Class var2);

    private static Field c(long l, long l2) {
        int n = 7m.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = 7m.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 7m.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 7m.a(clazz3, string2, clazz2)) != null) {
                    7m.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 7m.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        7m.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27164))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 7m.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44549), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27165)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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

    private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method d(long l, long l2) {
        int n = 7m.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = 7m.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 7m.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 7m.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        7m.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27166))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 7m.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44550), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 7m.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        7m.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27167))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 7m.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7m.class, 44551), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27168)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27169));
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
            if (c == '\u00f4' || c == '\u00f6' || c == '\u00e5' || c == '\u00ee') {
                field = 7m.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 7m.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'm' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'R' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27170)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27171)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27172)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 7m.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27173)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27174)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7m.class, 27175)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(7m.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(7m.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

