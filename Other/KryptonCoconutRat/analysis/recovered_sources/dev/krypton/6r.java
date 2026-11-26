/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.6E;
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
import net.minecraft.class_11280;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 6r {
    private static final int 0O;
    private static final 6E 4;
    private static final class_11280 9;
    private static 9s 8;
    private static int 7;
    private static double 1;
    private static double 6;
    private static double 2;
    private static double 0;
    private static final int 5;
    private static final double[] 3;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final long h;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String VUkNNklAYT = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 6r() {
    }

    public static void 6(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[2];
        int n3 = (Integer)objectArray[1];
        long l = ((long)n << 32 | (long)n3 << 48 >>> 32 | (long)n2 << 48 >>> 48) ^ a;
        6r.c("T", (Object)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42035)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42036)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static boolean 1(Object[] var0) {
        block52: {
            block49: {
                block50: {
                    block47: {
                        block48: {
                            block45: {
                                block46: {
                                    block43: {
                                        block44: {
                                            var3_1 = (Double)var0[1];
                                            var5_2 = (Long)var0[2];
                                            var1_3 = (Double)var0[0];
                                            var7_4 = (Double)var0[3];
                                            var9_5 = (Double)var0[4];
                                            var5_2 = 6r.a ^ var5_2;
                                            var11_6 = 7H.5();
                                            try {
                                                try {
                                                    v0 /* !! */  = 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42037)), (long)var5_2);
                                                    if (var11_6 != 0) break block43;
                                                    if (v0 /* !! */  != false) break block44;
                                                }
                                                catch (2Q v1) {
                                                    throw 6r.a(v1);
                                                }
                                                return false;
                                            }
                                            catch (2Q v2) {
                                                throw 6r.a(v2);
                                            }
                                        }
                                        cfr_temp_0 = var7_4 - 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42038)), (long)var5_2);
                                        v0 /* !! */  = (CallSite)(cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1));
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (var11_6 != 0) break block45;
                                                                if (v0 /* !! */  < 0) break block46;
                                                            }
                                                            catch (2Q v3) {
                                                                throw 6r.a(v3);
                                                            }
                                                            cfr_temp_1 = var1_3 - 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42039)), (long)var5_2);
                                                            v0 /* !! */  = (CallSite)(cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1));
                                                            if (var11_6 != 0) break block45;
                                                        }
                                                        catch (2Q v4) {
                                                            throw 6r.a(v4);
                                                        }
                                                        if (v0 /* !! */  > 0) break block46;
                                                    }
                                                    catch (2Q v5) {
                                                        throw 6r.a(v5);
                                                    }
                                                    cfr_temp_2 = var9_5 - 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42040)), (long)var5_2);
                                                    v0 /* !! */  = (CallSite)(cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1));
                                                    if (var11_6 != 0) break block45;
                                                }
                                                catch (2Q v6) {
                                                    throw 6r.a(v6);
                                                }
                                                if (v0 /* !! */  < 0) break block46;
                                            }
                                            catch (2Q v7) {
                                                throw 6r.a(v7);
                                            }
                                            cfr_temp_3 = var3_1 - 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42041)), (long)var5_2);
                                            v8 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                                            if (var5_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42042)) || var11_6 != 0) break block47;
                                        }
                                        catch (2Q v9) {
                                            throw 6r.a(v9);
                                        }
                                        if (v8 <= 0) break block48;
                                    }
                                    catch (2Q v10) {
                                        throw 6r.a(v10);
                                    }
                                }
                                v0 /* !! */  = (CallSite)false;
                            }
                            return (boolean)v0 /* !! */ ;
                        }
                        v8 = (double)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42043)), (long)var5_2);
                    }
                    try {
                        try {
                            v11 /* !! */  = var11_6;
                            if (var5_2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42044))) {
                                if (v11 /* !! */  != 0) break block49;
                                v11 /* !! */  = 6r.b("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6r.class, 5020)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42045)) ^ var5_2));
                            }
                            if (v8 <= v11 /* !! */ ) break block50;
                        }
                        catch (2Q v12) {
                            throw 6r.a(v12);
                        }
                        return true;
                    }
                    catch (2Q v13) {
                        throw 6r.a(v13);
                    }
                }
                v8 = var12_7 = (double)false;
            }
            block38: while (var12_7 < 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42046)), (long)var5_2) * 4) {
                block53: {
                    block56: {
                        block55: {
                            block54: {
                                block51: {
                                    try {
                                        try {
                                            try {
                                                v14 = var7_4;
                                                v15 = 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42047)), (long)var5_2)[var12_7];
                                                if (var5_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42048)) || var11_6 != 0) break block51;
                                                cfr_temp_4 = v14 - v15;
                                                v16 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
                                                if (var11_6 != 0) break block52;
                                            }
                                            catch (2Q v17) {
                                                throw 6r.a(v17);
                                            }
                                            if (v16 < 0) break block53;
                                        }
                                        catch (2Q v18) {
                                            throw 6r.a(v18);
                                        }
                                        v14 = var1_3;
                                        v15 = 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42049)), (long)var5_2)[var12_7 + 2];
                                    }
                                    catch (2Q v19) {
                                        throw 6r.a(v19);
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            if (var11_6 != 0) break block54;
                                            cfr_temp_5 = v14 - v15;
                                            v20 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 > 0.0 ? 1 : -1);
                                            if (var5_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42050))) {
                                                if (v20 > 0) break block53;
                                            }
                                            ** GOTO lbl162
                                        }
                                        catch (2Q v21) {
                                            throw 6r.a(v21);
                                        }
                                        v14 = var9_5;
                                        v22 = 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42051)), (long)var5_2);
                                        if (var5_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42052)) || var11_6 != 0) break block55;
                                    }
                                    catch (2Q v23) {
                                        throw 6r.a(v23);
                                    }
                                    v15 = v22[var12_7 + true];
                                }
                                catch (2Q v24) {
                                    throw 6r.a(v24);
                                }
                            }
                            try {
                                cfr_temp_6 = v14 - v15;
                                v20 = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 < 0.0 ? -1 : 1);
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42053)) > var5_2) {
                                    if (v20 < 0) break block53;
                                    v14 = var3_1;
                                    v22 = 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42054)), (long)var5_2);
                                }
                                ** GOTO lbl162
                            }
                            catch (2Q v25) {
                                throw 6r.a(v25);
                            }
                        }
                        try {
                            cfr_temp_7 = v14 - v22[var12_7 + 3];
                            v26 = cfr_temp_7 == 0.0 ? 0 : (cfr_temp_7 > 0.0 ? 1 : -1);
                            if (var11_6 != 0) break block56;
                            if (v26 > 0) break block53;
                        }
                        catch (2Q v27) {
                            throw 6r.a(v27);
                        }
                        v26 = (double)true;
                    }
                    return (boolean)v26;
                }
                var12_7 += 4;
                do {
                    v20 = var11_6;
lbl162:
                    // 3 sources

                    if (v20 == 0) continue block38;
                } while (var5_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42055)));
            }
            v16 = 0;
        }
        return (boolean)v16;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static void 0(Object[] var0) {
        block51: {
            block56: {
                block55: {
                    block53: {
                        block54: {
                            block52: {
                                block49: {
                                    block50: {
                                        block47: {
                                            block48: {
                                                block45: {
                                                    block46: {
                                                        block43: {
                                                            block44: {
                                                                block41: {
                                                                    block42: {
                                                                        block40: {
                                                                            var8_1 = (Double)var0[2];
                                                                            var22_2 = (Double)var0[9];
                                                                            var10_3 = (Double)var0[3];
                                                                            var16_4 = (Long)var0[6];
                                                                            var20_5 = (Double)var0[8];
                                                                            var12_6 = (Double)var0[4];
                                                                            var14_7 = (Double)var0[5];
                                                                            var4_8 = (Double)var0[0];
                                                                            var3_9 = ((Boolean)var0[11]).booleanValue();
                                                                            var18_10 = (Double)var0[7];
                                                                            var24_11 = (Double)var0[12];
                                                                            var2_12 = (2l)var0[10];
                                                                            var6_13 = (Double)var0[1];
                                                                            v0 = var16_4 = 6r.a ^ var16_4;
                                                                            var26_14 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42056))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42057));
                                                                            var28_15 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42058))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42059));
                                                                            var30_16 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42060))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42061));
                                                                            var32_17 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42062))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42063));
                                                                            var34_18 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42064))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42065));
                                                                            var36_19 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42066))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42067));
                                                                            var38_20 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42068))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42069));
                                                                            var40_21 = 7H.6();
                                                                            try {
                                                                                if (var3_9 == 0) break block40;
                                                                                v1 = var28_15;
                                                                                if (var16_4 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42070))) {
                                                                                    v2 = new Object[1];
                                                                                    v2[0] = v1;
                                                                                    if (6r.c("\u00ef", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42071)), (long)var16_4) != null) break block40;
                                                                                }
                                                                                ** GOTO lbl42
                                                                            }
                                                                            catch (2Q v3) {
                                                                                throw 6r.a(v3);
                                                                            }
                                                                            var3_9 = 0;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                v1 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42072);
lbl42:
                                                                                // 2 sources

                                                                                v4 = 6r.c("V", (long)v1, (long)var16_4);
                                                                                if (var16_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42073)) || !var40_21) break block41;
                                                                                if (v4 != null) break block42;
                                                                            }
                                                                            catch (2Q v5) {
                                                                                throw 6r.a(v5);
                                                                            }
                                                                            6r.c("\u00f9", (9s)new 9s(var36_19, (VertexFormat)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42074)), (long)var16_4), (VertexFormat.class_5596)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42075)), (long)var16_4), (int)6r.b("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6r.class, 5021)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42076)) ^ var16_4)), (int)6r.b("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6r.class, 5022)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42077)) ^ var16_4))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42078)), (long)var16_4);
                                                                        }
                                                                        catch (2Q v6) {
                                                                            throw 6r.a(v6);
                                                                        }
                                                                    }
                                                                    v4 = 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42079)), (long)var16_4);
                                                                }
                                                                try {
                                                                    try {
                                                                        if (!var40_21) break block43;
                                                                        v7 = new Object[1];
                                                                        v7[0] = var30_16;
                                                                        if (6r.c("T", (Object)v4, (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42080)), (long)var16_4) != false) break block44;
                                                                    }
                                                                    catch (2Q v8) {
                                                                        throw 6r.a(v8);
                                                                    }
                                                                    v9 = new Object[1];
                                                                    v9[0] = var32_17;
                                                                    6r.c("T", (Object)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42081)), (long)var16_4), (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42082)), (long)var16_4);
                                                                }
                                                                catch (2Q v10) {
                                                                    throw 6r.a(v10);
                                                                }
                                                            }
                                                            v4 = 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42083)), (long)var16_4);
                                                        }
                                                        try {
                                                            v11 = new Object[1];
                                                            v11[0] = var38_20;
                                                            6r.c("T", (Object)v4, (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42084)), (long)var16_4);
                                                            v12 = (int)6r.c("\u00ef", (long)0L, (long)6r.c("\u00ef", (long)6r.h, (long)6r.c("\u00ef", (double)(var24_11 * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6r.class, 2457))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42085)), (long)var16_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42086)), (long)var16_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42087)), (long)var16_4);
                                                            v13 /* !! */  = var3_9;
                                                            if (!var40_21) break block45;
                                                            if (v13 /* !! */  == 0) break block46;
                                                        }
                                                        catch (2Q v14) {
                                                            throw 6r.a(v14);
                                                        }
                                                        v13 /* !! */  = (int)6r.b("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6r.class, 5023)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42088)) ^ var16_4));
                                                        break block45;
                                                    }
                                                    v13 /* !! */  = 0;
                                                }
                                                var41_22 = v12 + v13 /* !! */ ;
                                                var42_23 = 6r.c("\u00ef", (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6r.class, 785)), (float)6r.c("\u00ef", (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6r.class, 786)), (float)((Float)var0[13]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42089)), (long)var16_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42090)), (long)var16_4) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6r.class, 787)) * (float)var41_22;
                                                var43_24 = (float)var4_8;
                                                var44_25 = (float)var6_13;
                                                var45_26 = (float)var8_1;
                                                var46_27 = (float)var10_3;
                                                var47_28 = (float)var12_6;
                                                var48_29 = (float)var14_7;
                                                var49_30 = (float)var18_10;
                                                var50_31 = (float)var20_5;
                                                var51_32 = (float)6r.c("Z", (Object)var2_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42091)), (long)var16_4) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6r.class, 788));
                                                var52_33 = (float)6r.c("Z", (Object)var2_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42092)), (long)var16_4) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6r.class, 789));
                                                var53_34 = (float)6r.c("Z", (Object)var2_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42093)), (long)var16_4) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6r.class, 790));
                                                var54_35 = (float)6r.c("Z", (Object)var2_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42094)), (long)var16_4) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6r.class, 791));
                                                var55_36 = var4_8 - var22_2;
                                                var57_37 = var6_13 - var22_2;
                                                var59_38 = var8_1 + var22_2;
                                                var61_39 = var10_3 + var22_2;
                                                v15 = new Object[16];
                                                v15[15] = Float.valueOf((float)var42_23);
                                                v15[14] = Float.valueOf(var54_35);
                                                v15[13] = Float.valueOf(var53_34);
                                                v15[12] = Float.valueOf(var52_33);
                                                v15[11] = var26_14;
                                                v15[10] = Float.valueOf(var51_32);
                                                v15[9] = Float.valueOf(var50_31);
                                                v15[8] = Float.valueOf(var49_30);
                                                v15[7] = Float.valueOf(var48_29);
                                                v15[6] = Float.valueOf(var47_28);
                                                v15[5] = Float.valueOf(var46_27);
                                                v15[4] = Float.valueOf(var45_26);
                                                v15[3] = Float.valueOf(var44_25);
                                                v15[2] = Float.valueOf(var43_24);
                                                v15[1] = var57_37;
                                                v15[0] = var55_36;
                                                var63_40 = 6r.c("\u00ef", (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42095)), (long)var16_4);
                                                v16 = new Object[16];
                                                v16[15] = Float.valueOf((float)var42_23);
                                                v16[14] = Float.valueOf(var54_35);
                                                v16[13] = Float.valueOf(var53_34);
                                                v16[12] = Float.valueOf(var52_33);
                                                v16[11] = var26_14;
                                                v16[10] = Float.valueOf(var51_32);
                                                v16[9] = Float.valueOf(var50_31);
                                                v16[8] = Float.valueOf(var49_30);
                                                v16[7] = Float.valueOf(var48_29);
                                                v16[6] = Float.valueOf(var47_28);
                                                v16[5] = Float.valueOf(var46_27);
                                                v16[4] = Float.valueOf(var45_26);
                                                v16[3] = Float.valueOf(var44_25);
                                                v16[2] = Float.valueOf(var43_24);
                                                v16[1] = var61_39;
                                                v16[0] = var55_36;
                                                var64_41 = 6r.c("\u00ef", (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42096)), (long)var16_4);
                                                v17 = new Object[16];
                                                v17[15] = Float.valueOf((float)var42_23);
                                                v17[14] = Float.valueOf(var54_35);
                                                v17[13] = Float.valueOf(var53_34);
                                                v17[12] = Float.valueOf(var52_33);
                                                v17[11] = var26_14;
                                                v17[10] = Float.valueOf(var51_32);
                                                v17[9] = Float.valueOf(var50_31);
                                                v17[8] = Float.valueOf(var49_30);
                                                v17[7] = Float.valueOf(var48_29);
                                                v17[6] = Float.valueOf(var47_28);
                                                v17[5] = Float.valueOf(var46_27);
                                                v17[4] = Float.valueOf(var45_26);
                                                v17[3] = Float.valueOf(var44_25);
                                                v17[2] = Float.valueOf(var43_24);
                                                v17[1] = var61_39;
                                                v17[0] = var59_38;
                                                var65_42 = 6r.c("\u00ef", (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42097)), (long)var16_4);
                                                v18 = new Object[16];
                                                v18[15] = Float.valueOf((float)var42_23);
                                                v18[14] = Float.valueOf(var54_35);
                                                v18[13] = Float.valueOf(var53_34);
                                                v18[12] = Float.valueOf(var52_33);
                                                v18[11] = var26_14;
                                                v18[10] = Float.valueOf(var51_32);
                                                v18[9] = Float.valueOf(var50_31);
                                                v18[8] = Float.valueOf(var49_30);
                                                v18[7] = Float.valueOf(var48_29);
                                                v18[6] = Float.valueOf(var47_28);
                                                v18[5] = Float.valueOf(var46_27);
                                                v18[4] = Float.valueOf(var45_26);
                                                v18[3] = Float.valueOf(var44_25);
                                                v18[2] = Float.valueOf(var43_24);
                                                v18[1] = var57_37;
                                                v18[0] = var59_38;
                                                var66_43 = 6r.c("\u00ef", (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42098)), (long)var16_4);
                                                try {
                                                    v19 = new Object[5];
                                                    v19[4] = (int)var66_43;
                                                    v19[3] = var34_18;
                                                    v19[2] = (int)var65_42;
                                                    v19[1] = (int)var64_41;
                                                    v19[0] = (int)var63_40;
                                                    6r.c("T", (Object)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42099)), (long)var16_4), (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42100)), (long)var16_4);
                                                    v20 = 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42101)), (long)var16_4);
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42102)) <= var16_4 || !var40_21) break block47;
                                                    v21 =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6r.class, 5024);
                                                    if (var16_4 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42103))) {
                                                        if (v20 >= 6r.b("w", (int)v21, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42104)) ^ var16_4))) break block48;
                                                    }
                                                    ** GOTO lbl222
                                                }
                                                catch (2Q v22) {
                                                    throw 6r.a(v22);
                                                }
                                                var67_44 = 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42105)), (long)var16_4) * 4;
                                                6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42106)), (long)var16_4)[var67_44] = (CallSite)var55_36;
                                                6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42107)), (long)var16_4)[var67_44 + true] = (CallSite)var57_37;
                                                6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42108)), (long)var16_4)[var67_44 + 2] = (CallSite)var59_38;
                                                6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42109)), (long)var16_4)[var67_44 + 3] = (CallSite)var61_39;
                                            }
                                            try {
                                                v23 /* !! */  = (double)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42110)), (long)var16_4);
                                                if (var16_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42111))) break block49;
                                                v21 = (int)var40_21;
lbl222:
                                                // 2 sources

                                                if (v21 == 0) break block49;
                                                v20 = v23 /* !! */ ;
                                                6r.c("\u00f9", (int)(v23 /* !! */  + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42112)), (long)var16_4);
                                            }
                                            catch (2Q v24) {
                                                throw 6r.a(v24);
                                            }
                                        }
                                        try {
                                            try {
                                                if (v20 != false) break block50;
                                                6r.c("\u00f9", (double)var55_36, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42113)), (long)var16_4);
                                                6r.c("\u00f9", (double)var57_37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42114)), (long)var16_4);
                                                6r.c("\u00f9", (double)var59_38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42115)), (long)var16_4);
                                                6r.c("\u00f9", (double)var61_39, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42116)), (long)var16_4);
                                                if (var40_21) break block51;
                                            }
                                            catch (2Q v25) {
                                                throw 6r.a(v25);
                                            }
                                            0Z.7(new String[5]);
                                        }
                                        catch (2Q v26) {
                                            throw 6r.a(v26);
                                        }
                                    }
                                    try {
                                        v27 = var55_36;
                                        if (var16_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42117)) || !var40_21) break block52;
                                        cfr_temp_0 = v27 - 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42118)), (long)var16_4);
                                        v23 /* !! */  = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                    }
                                    catch (2Q v28) {
                                        throw 6r.a(v28);
                                    }
                                }
                                try {
                                    if (v23 /* !! */  < 0) {
                                        6r.c("\u00f9", (double)var55_36, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42119)), (long)var16_4);
                                    }
                                }
                                catch (2Q v29) {
                                    throw 6r.a(v29);
                                }
                                v27 = var57_37;
                            }
                            try {
                                try {
                                    v30 = 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42120)), (long)var16_4);
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42121)) <= var16_4 || !var40_21) break block53;
                                    if (!(v27 < v30)) break block54;
                                }
                                catch (2Q v31) {
                                    throw 6r.a(v31);
                                }
                                6r.c("\u00f9", (double)var57_37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42122)), (long)var16_4);
                            }
                            catch (2Q v32) {
                                throw 6r.a(v32);
                            }
                        }
                        try {
                            v27 = var59_38;
                            if (var16_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42123)) || !var40_21) break block55;
                            v30 = 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42124)), (long)var16_4);
                        }
                        catch (2Q v33) {
                            throw 6r.a(v33);
                        }
                    }
                    try {
                        if (v27 > v30) {
                            6r.c("\u00f9", (double)var59_38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42125)), (long)var16_4);
                        }
                    }
                    catch (2Q v34) {
                        throw 6r.a(v34);
                    }
                    v27 = var61_39;
                }
                try {
                    try {
                        if (!var40_21) break block56;
                        if (!(v27 > 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42126)), (long)var16_4))) break block51;
                    }
                    catch (2Q v35) {
                        throw 6r.a(v35);
                    }
                    v27 = var61_39;
                }
                catch (2Q v36) {
                    throw 6r.a(v36);
                }
            }
            6r.c("\u00f9", (double)v27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42127)), (long)var16_4);
        }
    }

    private static int 8(Object[] objectArray) {
        float f = ((Float)objectArray[2]).floatValue();
        float f2 = ((Float)objectArray[6]).floatValue();
        float f3 = ((Float)objectArray[10]).floatValue();
        float f4 = ((Float)objectArray[15]).floatValue();
        double d2 = (Double)objectArray[0];
        float f5 = ((Float)objectArray[8]).floatValue();
        float f6 = ((Float)objectArray[13]).floatValue();
        float f7 = ((Float)objectArray[9]).floatValue();
        long l = (Long)objectArray[11];
        float f8 = ((Float)objectArray[5]).floatValue();
        float f9 = ((Float)objectArray[4]).floatValue();
        float f10 = ((Float)objectArray[3]).floatValue();
        float f11 = ((Float)objectArray[12]).floatValue();
        float f12 = ((Float)objectArray[7]).floatValue();
        double d3 = (Double)objectArray[1];
        float f13 = ((Float)objectArray[14]).floatValue();
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42128))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42129));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42130))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42131));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42132))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42133));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42134))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42135));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l3;
        objectArray2[1] = d3;
        objectArray2[0] = d2;
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = Float.valueOf(f8);
        objectArray3[3] = Float.valueOf(f9);
        objectArray3[2] = l5;
        objectArray3[1] = Float.valueOf(f10);
        objectArray3[0] = Float.valueOf(f);
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = Float.valueOf(f7);
        objectArray4[3] = Float.valueOf(f5);
        objectArray4[2] = l5;
        objectArray4[1] = Float.valueOf(f12);
        objectArray4[0] = Float.valueOf(f2);
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = Float.valueOf(f13);
        objectArray5[3] = Float.valueOf(f6);
        objectArray5[2] = l5;
        objectArray5[1] = Float.valueOf(f11);
        objectArray5[0] = Float.valueOf(f3);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = Float.valueOf(f4);
        objectArray6[0] = l6;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l4;
        return (int)6r.c("T", (Object)6r.c("T", (Object)6r.c("T", (Object)6r.c("T", (Object)6r.c("T", (Object)6r.c("T", (Object)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42136)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42137)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42138)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42139)), (long)l), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42140)), (long)l), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42141)), (long)l), (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42142)), (long)l);
    }

    public static void 3(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        long l8;
        long l9;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        block9: {
            CallSite callSite2;
            block8: {
                Object object;
                boolean bl;
                long l15;
                long l16;
                block6: {
                    block7: {
                        l14 = (Long)objectArray[0];
                        long l17 = l14 = a ^ l14;
                        l13 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42143))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42144));
                        l12 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42145))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42146));
                        l11 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42147))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42148));
                        l10 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42149))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42150));
                        l9 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42151))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42152));
                        l8 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42153))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42154));
                        l7 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42155))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42156));
                        l6 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42157))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42158));
                        l5 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42159))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42160));
                        l16 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42161))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42162));
                        l15 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42163))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42164));
                        l4 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42165))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42166));
                        l3 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42167))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42168));
                        l2 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42169))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42170));
                        l = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42171))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42172));
                        bl = 7H.5();
                        try {
                            object = 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42173)), (long)l14);
                            if (bl) break block6;
                            if (object != false) break block7;
                        }
                        catch (2Q q) {
                            throw 6r.a(q);
                        }
                        return;
                    }
                    object = false;
                }
                6r.c("\u00f9", (int)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42174)), (long)l14);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l16;
                callSite = 6r.c("\u00ef", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42175)), (long)l14);
                try {
                    try {
                        callSite2 = callSite;
                        if (bl) break block8;
                        if (callSite2 != null) break block9;
                    }
                    catch (2Q q) {
                        throw 6r.a(q);
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l15;
                    callSite2 = 6r.c("\u00ef", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42176)), (long)l14);
                }
                catch (2Q q) {
                    throw 6r.a(q);
                }
            }
            callSite = callSite2;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l2;
        CallSite callSite3 = 6r.c("\u00ef", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42177)), (long)l14);
        6r.c("\u00c7", (Object)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42178)), (long)l14), (float)((float)((double)6r.c("Z", (Object)6r.c("T", (Object)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42179)), (long)l14), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42180)), (long)l14), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42181)), (long)l14) / callSite3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42182)), (long)l14);
        6r.c("\u00c7", (Object)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42183)), (long)l14), (float)((float)((double)6r.c("Z", (Object)6r.c("T", (Object)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42184)), (long)l14), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42185)), (long)l14), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42186)), (long)l14) / callSite3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42187)), (long)l14);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l13;
        6r.c("\u00c7", (Object)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42188)), (long)l14), (float)6r.c("\u00ef", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42189)), (long)l14), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42190)), (long)l14);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l3;
        6r.c("\u00c7", (Object)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42191)), (long)l14), (float)6r.c("\u00ef", (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42192)), (long)l14), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42193)), (long)l14);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l11;
        6r.c("\u00c7", (Object)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42194)), (long)l14), (float)6r.c("\u00ef", (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42195)), (long)l14), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42196)), (long)l14);
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l12;
        6r.c("\u00c7", (Object)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42197)), (long)l14), (float)6r.c("\u00ef", (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42198)), (long)l14), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42199)), (long)l14);
        CallSite callSite4 = 6r.c("T", (Object)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42200)), (long)l14), (Object)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42201)), (long)l14), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42202)), (long)l14);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l10;
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = 6r.c("T", (Object)6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42204)), (long)l14), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42205)), (long)l14);
        objectArray10[0] = l6;
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42207)), (long)l14);
        objectArray11[0] = l9;
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = 6r.c("V", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42209)), (long)l14);
        objectArray12[0] = l4;
        Object[] objectArray13 = new Object[3];
        objectArray13[2] = callSite4;
        objectArray13[1] = 6r.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6r.class, 5025)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42211)) ^ l14));
        objectArray13[0] = l5;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l;
        Object[] objectArray15 = new Object[4];
        objectArray15[3] = 6r.c("\u00ef", (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42214)), (long)l14);
        objectArray15[2] = callSite;
        objectArray15[1] = 6r.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6r.class, 5026)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42213)) ^ l14));
        objectArray15[0] = l7;
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l8;
        6r.c("T", (Object)6r.c("T", (Object)6r.c("T", (Object)6r.c("T", (Object)6r.c("T", (Object)6r.c("T", (Object)6r.c("\u00ef", (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42203)), (long)l14), (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42206)), (long)l14), (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42208)), (long)l14), (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42210)), (long)l14), (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42212)), (long)l14), (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42215)), (long)l14), (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42216)), (long)l14);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block17: {
            block16: {
                block15: {
                    block14: {
                        6r.a = dev.krypton.d.a(7017535552573317225L, -1049141496278096445L, MethodHandles.lookup().lookupClass()).a(210825752755123L);
                        var25 = 6r.a ^ 89828549360160L;
                        6r.i = new Object[116];
                        6r.j = new String[116];
                        6r.a();
                        6r.d = new HashMap<K, V>(13);
                        var16_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var25 >>> 56);
                        for (var17_2 = 1; var17_2 < 8; ++var17_2) {
                            v2 = v2;
                            v2[var17_2] = (byte)(var25 << var17_2 * 8 >>> 56);
                        }
                        var16_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var23_3 = new String[3];
                        var21_4 = 0;
                        var20_5 = "\u00c6C\u00f3s\u00b4G\u00b9\u00dd\u00c9\u0084\u00c4\u0090S\u0082\u0002\u001b:\u0002c\u008e\u001e\u0013\u008c\u00f4\u00b8V\u001b\u00ad'\u001cJ| \u0005A\u0018\u00ec\u008e\u009aI\u000fp\u000e'V\u00c8\u0005\u00ca\u0015\u00a7\u0016\u00fb{\u00f82l\u00a0Oo\u00a9\u00ab\u001f\u0014yL8\u00cf\u00e7\u0083\u00b2KG\u00d4\u0083\u0091\u00154\u00e0\u00d8%Ba\u00bf{\"\u001f,\nf\u000b\u009f\u00ddz&\u0005\u0004%h\u00e8\u00054/\u001e4\u00d6\u0000\u00b7\u0081\u00c6ge\u00e05\u00a5\u00fd-{\u00f0\u001e\u00e2\u00a9\u00bb";
                        var22_6 = "\u00c6C\u00f3s\u00b4G\u00b9\u00dd\u00c9\u0084\u00c4\u0090S\u0082\u0002\u001b:\u0002c\u008e\u001e\u0013\u008c\u00f4\u00b8V\u001b\u00ad'\u001cJ| \u0005A\u0018\u00ec\u008e\u009aI\u000fp\u000e'V\u00c8\u0005\u00ca\u0015\u00a7\u0016\u00fb{\u00f82l\u00a0Oo\u00a9\u00ab\u001f\u0014yL8\u00cf\u00e7\u0083\u00b2KG\u00d4\u0083\u0091\u00154\u00e0\u00d8%Ba\u00bf{\"\u001f,\nf\u000b\u009f\u00ddz&\u0005\u0004%h\u00e8\u00054/\u001e4\u00d6\u0000\u00b7\u0081\u00c6ge\u00e05\u00a5\u00fd-{\u00f0\u001e\u00e2\u00a9\u00bb".length();
                        var19_7 = 32;
                        var18_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            continue;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var23_3[var21_4++] = 6r.a(var24_9).intern();
                            if ((var18_8 += var19_7) < var22_6) {
                                var19_7 = var20_5.charAt(var18_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                        v3 = ++var18_8;
                        var24_9 = var16_1.doFinal(var20_5.substring(v3, v3 + var19_7).getBytes("ISO-8859-1"));
                        ** while (true)
                    }
                    6r.b = var23_3;
                    6r.c = new String[3];
                    6r.g = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    v4 = SecretKeyFactory.getInstance("DES");
                    v5 = new byte[8];
                    v6 = v5;
                    v5[0] = (byte)(var25 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        v6 = v6;
                        v6[var6_11] = (byte)(var25 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(2, (Key)v4.generateSecret(new DESKeySpec(v6)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[6];
                    var8_13 = 0;
                    var9_14 = "\u00d1m]\u009d\u0080\u00b7\u00b0\u00e77\u0099\u00af3^c\u001a\u00b8\u009b!a{\u000f\u001c\u0017\u000b\u00b6!\u00e1Q\u00ee\u00b8dN";
                    var10_15 = "\u00d1m]\u009d\u0080\u00b7\u00b0\u00e77\u0099\u00af3^c\u001a\u00b8\u009b!a{\u000f\u001c\u0017\u000b\u00b6!\u00e1Q\u00ee\u00b8dN".length();
                    var7_16 = 0;
                    while (true) {
                        var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                        v7 = var11_12;
                        v8 = var8_13++;
                        v9 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[2] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                        v10 = -1;
                        break block15;
                        break;
                    }
lbl61:
                    // 1 sources

                    while (true) {
                        v7[v8] = v11;
                        if (var7_16 < var10_15) ** continue;
                        var9_14 = ",i\u0015\u00b4o>G\u00e1\u008d'*\u00b3\u00d6A\u0003\u00c1";
                        var10_15 = ",i\u0015\u00b4o>G\u00e1\u008d'*\u00b3\u00d6A\u0003\u00c1".length();
                        var7_16 = 0;
                        while (true) {
                            var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                            v7 = var11_12;
                            v8 = var8_13++;
                            v9 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[2] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                            v10 = 0;
                            break block15;
                            break;
                        }
                        break;
                    }
lbl74:
                    // 1 sources

                    while (true) {
                        v7[v8] = v11;
                        if (var7_16 < var10_15) ** continue;
                        break block16;
                        break;
                    }
                }
                var13_18 = v9;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                v11 = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[2] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
                switch (v10) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl87:
                    // 1 sources

                    ** continue;
                }
            }
            6r.e = var11_12;
            6r.f = new Integer[6];
            6r.5 = (int)6r.b("w", (int)27886, (long)(var25 ^ 8148454995959855792L));
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v12 = SecretKeyFactory.getInstance("DES");
            v13 = new byte[8];
            v14 = v13;
            v13[0] = (byte)(var25 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v14 = v14;
                v14[var1_21] = (byte)(var25 << var1_21 * 8 >>> 56);
            }
            break block17;
lbl102:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(2, (Key)v12.generateSecret(new DESKeySpec(v14)), new IvParameterSpec(new byte[8]));
        var2_22 = -8498597546886681330L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        6r.h = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[2] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
        6r.0O = (int)6r.c("T", (Object)6r.c("T", (Object)6r.c("T", (Object)new Std140SizeCalculator(), (long)-1207267690830517539L, (long)var25), (long)-1207267690830517539L, (long)var25), (long)-1207921088517327740L, (long)var25);
        6r.4 = new 6E();
        6r.9 = new class_11280((String)6r.a("b", (int)16160, (long)(1438840936718483132L ^ var25)), (int)6r.c("V", (long)-1211176174776866887L, (long)var25), (int)6r.b("w", (int)1242, (long)(3831647207513117315L ^ var25)));
        6r.3 = new double[6r.b("w", (int)14798, (long)(3181401577268080530L ^ var25))];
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6r.class, 5027)) & byArray[i];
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42217))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6r.class, 5028));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25137)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25138)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25139), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25140));
            6r.c[n2] = 6r.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 6r.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25141)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25142)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25143)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42218))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6r.class, 5029));
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25144)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25145)), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25146), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6r.class, 5030))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6r.class, 5031))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6r.class, 5032))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6r.class, 5033));
            6r.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 6r.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25147)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25148)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25149)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 47;
            case 1 -> 40;
            case 2 -> 12;
            case 3 -> 39;
            case 4 -> 30;
            case 5 -> 57;
            case 6 -> 2;
            case 7 -> 3;
            case 8 -> 7;
            case 9 -> 24;
            case 10 -> 54;
            case 11 -> 49;
            case 12 -> 8;
            case 13 -> 33;
            case 14 -> 10;
            case 15 -> 51;
            case 16 -> 5;
            case 17 -> 29;
            case 18 -> 62;
            case 19 -> 23;
            case 20 -> 28;
            case 21 -> 32;
            case 22 -> 41;
            case 23 -> 35;
            case 24 -> 18;
            case 25 -> 21;
            case 26 -> 45;
            case 27 -> 42;
            case 28 -> 20;
            case 29 -> 9;
            case 30 -> 25;
            case 31 -> 48;
            case 32 -> 56;
            case 33 -> 0;
            case 34 -> 59;
            case 35 -> 34;
            case 36 -> 36;
            case 37 -> 50;
            case 38 -> 15;
            case 39 -> 38;
            case 40 -> 60;
            case 41 -> 44;
            case 42 -> 1;
            case 43 -> 14;
            case 44 -> 37;
            case 45 -> 19;
            case 46 -> 43;
            case 47 -> 58;
            case 48 -> 17;
            case 49 -> 11;
            case 50 -> 31;
            case 51 -> 63;
            case 52 -> 55;
            case 53 -> 46;
            case 54 -> 61;
            case 55 -> 22;
            case 56 -> 13;
            case 57 -> 53;
            case 58 -> 52;
            case 59 -> 6;
            case 60 -> 26;
            case 61 -> 4;
            case 62 -> 16;
            default -> 27;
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
        6r.j[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25150);
        objectArray[1] = Float.TYPE;
        6r.j[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25151);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25152);
        objectArray[3] = Integer.TYPE;
        6r.j[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25153);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25154);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25155);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25156);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25157);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25158);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25159);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25160);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25161);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25162);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25163);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25164);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25165);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25166);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25167);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25168);
        objectArray[19] = Double.TYPE;
        6r.j[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25169);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25170);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25171);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25172);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25173);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25174);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25175);
        objectArray[26] = Void.TYPE;
        6r.j[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25176);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25177);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25178);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25179);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25180);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25181);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25182);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25183);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25184);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25185);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25186);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25187);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25188);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25189);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25190);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25191);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25192);
        objectArray[43] = Long.TYPE;
        6r.j[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25193);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25194);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25195);
        objectArray[46] = Boolean.TYPE;
        6r.j[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25196);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25197);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25198);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25199);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25200);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25201);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25202);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25203);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25204);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25205);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25206);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25207);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25208);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25209);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25210);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25211);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25212);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25213);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25214);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25215);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25216);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25217);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25218);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25219);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25220);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25221);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25222);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25223);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25224);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25225);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25226);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25227);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25228);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25229);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25230);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25231);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25232);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25233);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25234);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25235);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25236);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25237);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25238);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25239);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25240);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25241);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25242);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25243);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25244);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25245);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25246);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25247);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25248);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25249);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25250);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25251);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25252);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25253);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25254);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25255);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25256);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25257);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25258);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25259);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25260);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25261);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25262);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25263);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25264);
        Object[] objectArray2 = objectArray;
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25265);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 6r.a(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                6r.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 6r.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 6r.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 6r.a(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 6r.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6r.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6r.a(clazz3, string2, clazz2)) != null) {
                    6r.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6r.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6r.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25266))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6r.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42219), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25267)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 6r.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 6r.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 6r.a(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = 6r.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 6r.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6r.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        6r.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25268))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6r.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42220), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6r.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6r.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25269))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6r.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6r.class, 42221), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25270)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25271));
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
            if (c == 'Z' || c == '\u00c7' || c == 'V' || c == '\u00f9') {
                field = 6r.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Z' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c7' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'V' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6r.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'T' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00ef' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25272)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25273)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25274)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 6r.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25275)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25276)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6r.class, 25277)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6r.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(6r.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(6r.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

