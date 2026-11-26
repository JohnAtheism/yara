/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.1r;
import dev.krypton.2Q;
import dev.krypton.2Y;
import dev.krypton.4;
import dev.krypton.6L;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 35 {
    public static final int 8;
    public static final int 7;
    public static final int 4;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String hgzsrQXcMr = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 35() {
    }

    public static byte[] 7(Object[] objectArray) {
        2Y y = (2Y)objectArray[1];
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[3];
        int n2 = (Integer)objectArray[2];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8549))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8550));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = l2;
        objectArray2[3] = 2;
        objectArray2[2] = n;
        objectArray2[1] = n2;
        objectArray2[0] = y;
        return 35.a("\u00e7", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8551)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static byte[] 1(Object[] var0) {
        block43: {
            block41: {
                block42: {
                    block39: {
                        block40: {
                            var5_1 = (Integer)var0[1];
                            var1_2 = (Long)var0[4];
                            var6_3 = (2Y)var0[0];
                            var3_4 = (Integer)var0[3];
                            var4_5 = (Integer)var0[2];
                            v0 = var1_2 = 35.a ^ var1_2;
                            var7_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8552))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8553));
                            var9_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8554))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8555));
                            var11_8 = dev.krypton.4.4();
                            try {
                                try {
                                    v1 = ((CallSite)35.a("o", (Object)var6_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8556)), (long)var1_2)).length;
                                    if (var11_8 != null) break block39;
                                    if (v1 != 0) break block40;
                                }
                                catch (2Q v2) {
                                    throw 35.a(v2);
                                }
                                return new byte[var5_1 * var5_1];
                            }
                            catch (2Q v3) {
                                throw 35.a(v3);
                            }
                        }
                        v1 = var3_4;
                    }
                    try {
                        if (var11_8 != null) break block41;
                        if (v1 >= 1) break block42;
                    }
                    catch (2Q v4) {
                        throw 35.a(v4);
                    }
                    var3_4 = 1;
                }
                v1 = var5_1;
            }
            var12_9 = (double)v1 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 602)) * (double)var4_5;
            var14_10 = var12_9 / 35.a("\u00e7", (double)35.a("o", (Object)var6_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8557)), (long)var1_2), (double)35.a("o", (Object)var6_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8558)), (long)var1_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8559)), (long)var1_2);
            var16_11 = ((double)var5_1 - 35.a("o", (Object)var6_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8560)), (long)var1_2) * var14_10) * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 603)) - 35.a("o", (Object)var6_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8561)), (long)var1_2) * var14_10;
            var18_12 = ((double)var5_1 - 35.a("o", (Object)var6_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8562)), (long)var1_2) * var14_10) * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 604)) - 35.a("o", (Object)var6_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8563)), (long)var1_2) * var14_10;
            var20_13 = new 1r[((CallSite)35.a("o", (Object)var6_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8564)), (long)var1_2)).length];
            for (var21_14 = 0; var21_14 < ((CallSite)35.a("o", (Object)var6_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8565)), (long)var1_2)).length; ++var21_14) {
                block56: {
                    block44: {
                        block45: {
                            var22_16 = 35.a("o", (Object)var6_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8566)), (long)var1_2)[var21_14];
                            v5 /* !! */  = (int)35.a("o", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8567)), (long)var1_2);
                            if (var11_8 != null) break block43;
                            var23_18 /* !! */  = v5 /* !! */ ;
                            var24_19 = new double[var23_18 /* !! */  * 4];
                            block25: for (var25_22 = 0; var25_22 < var23_18 /* !! */ ; ++var25_22) {
                                try {
                                    v6 = var24_19;
                                    v7 = var25_22 * 4;
                                    v8 = 35.a("o", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8568)), (long)var1_2)[var25_22 * 4] * var14_10;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8569)) <= var1_2) ** GOTO lbl61
                                    v6[v7] = (double)(v8 + var16_11);
                                    while (true) lbl-1000:
                                    // 2 sources

                                    {
                                        var24_19[var25_22 * 4 + 1] = (double)(35.a("o", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8570)), (long)var1_2)[var25_22 * 4 + 1] * var14_10 + var18_12);
                                        var24_19[var25_22 * 4 + 2] = (double)(35.a("o", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8571)), (long)var1_2)[var25_22 * 4 + 2] * var14_10 + var16_11);
                                        if (var11_8 != null) break block44;
                                        v6 = var24_19;
                                        v7 = var25_22 * 4 + 3;
                                        v8 = 35.a("o", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8572)), (long)var1_2)[var25_22 * 4 + 3] * var14_10 + var18_12;
lbl61:
                                        // 2 sources

                                        v6[v7] = (double)v8;
                                        if (var11_8 == null) continue block25;
                                        break;
                                    }
                                }
                                catch (2Q v9) {
                                    throw 35.a(v9);
                                }
                                {
                                    ** while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8573)) <= var1_2)
                                }
lbl66:
                                // 1 sources

                                break;
                            }
                            try {
                                try {
                                    v10 = var22_16;
                                    if (var11_8 != null) break block45;
                                    if (35.a("o", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8574)), (long)var1_2) != 35.a("\u00fb", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8575)), (long)var1_2)) break block44;
                                }
                                catch (2Q v11) {
                                    throw 35.a(v11);
                                }
                                v10 = var22_16;
                            }
                            catch (2Q v12) {
                                throw 35.a(v12);
                            }
                        }
                        v13 /* !! */  = 35.a("o", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8576)), (long)var1_2) * var14_10 * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 605));
                        break block56;
                    }
                    v13 /* !! */  =  /* dynamic constant */ (reference)(reference)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 606);
                }
                var25_21 /* !! */  = (double)v13 /* !! */ ;
                var20_13[var21_14] = new 1r((6L)35.a("o", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8577)), (long)var1_2), var25_21 /* !! */ , var24_19, var23_18 /* !! */ );
                if (var11_8 == null) continue;
            }
            v5 /* !! */  = var5_1;
            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8578)) > var1_2) {
                v5 /* !! */  = v5 /* !! */  * var5_1;
            }
        }
        var21_15 = new byte[v5 /* !! */ ];
        var22_17 = ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 607)) * (double)var4_5;
        var24_20 = var3_4;
        var25_21 /* !! */  = ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 608)) / (double)var24_20;
        var27_23 = var25_21 /* !! */  * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 609));
        var29_24 = ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 610)) / (double)(var24_20 * var24_20);
        var31_25 = 0;
        while (var31_25 < var5_1) {
            block46: {
                block47: {
                    var32_26 = 0;
                    block28: while (var32_26 < var5_1) {
                        block57: {
                            block54: {
                                block55: {
                                    block53: {
                                        block48: {
                                            var33_27 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 611);
                                            v14 = var11_8;
                                            if (var1_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8579))) break block46;
                                            if (v14 != null) break block47;
                                            for (var35_28 = 0; var35_28 < var24_20; ++var35_28) {
                                                v15 = (double)var31_25 + var27_23 + (double)var35_28 * var25_21 /* !! */ ;
                                                if (var11_8 != null) break block48;
                                                var36_30 = v15;
                                                block30: for (var38_32 = 0; var38_32 < var24_20; ++var38_32) {
                                                    v16 = var32_26;
                                                    if (var1_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8580))) {
                                                        if (var11_8 != null) break block48;
                                                        v16 = v16 + var27_23 + (double)var38_32 * var25_21 /* !! */ ;
                                                    }
                                                    var39_33 = v16;
                                                    var41_34 /* !! */  =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 612);
                                                    v17 = var43_35 = var20_13;
                                                    block31: while (true) {
                                                        var44_36 = v17.length;
                                                        do {
                                                            var45_37 = 0;
                                                            while (var45_37 < var44_36) {
                                                                block50: {
                                                                    block51: {
                                                                        block52: {
                                                                            v17 = var43_35;
                                                                            if (var11_8 != null) continue block31;
                                                                            var46_38 = v17[var45_37];
                                                                            if (var1_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8581))) continue block30;
                                                                            try {
                                                                                if (35.a("\u00f6", (Object)var46_38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8582)), (long)var1_2) == 35.a("\u00fb", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8583)), (long)var1_2)) {
                                                                                    v18 = new Object[5];
                                                                                    v18[4] = (int)35.a("\u00f6", (Object)var46_38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8585)), (long)var1_2);
                                                                                    v18[3] = 35.a("\u00f6", (Object)var46_38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8584)), (long)var1_2);
                                                                                    v18[2] = var7_6;
                                                                                    v18[1] = var36_30;
                                                                                    v18[0] = var39_33;
                                                                                    v19 = 35.a("\u00e7", (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8586)), (long)var1_2);
                                                                                }
                                                                            }
                                                                            catch (2Q v20) {
                                                                                throw 35.a(v20);
                                                                            }
                                                                            v21 = new Object[6];
                                                                            v21[5] = (double)35.a("\u00f6", (Object)var46_38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8589)), (long)var1_2);
                                                                            v21[4] = (int)35.a("\u00f6", (Object)var46_38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8588)), (long)var1_2);
                                                                            v21[3] = 35.a("\u00f6", (Object)var46_38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8587)), (long)var1_2);
                                                                            v21[2] = var9_7;
                                                                            v21[1] = var36_30;
                                                                            v21[0] = var39_33;
                                                                            v19 = 35.a("\u00e7", (Object)v21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8590)), (long)var1_2);
                                                                            var47_39 = v19;
                                                                            try {
                                                                                v22 = var11_8;
                                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8591)) <= var1_2) break block50;
                                                                                if (v22 != null) break block51;
                                                                                if (!(var47_39 > var41_34 /* !! */ )) break block52;
                                                                            }
                                                                            catch (2Q v23) {
                                                                                throw 35.a(v23);
                                                                            }
                                                                            var41_34 /* !! */  = (double)var47_39;
                                                                        }
                                                                        ++var45_37;
                                                                    }
                                                                    v22 = var11_8;
                                                                }
                                                                if (v22 == null) continue;
                                                            }
                                                        } while (var1_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8592)));
                                                        break;
                                                    }
                                                    var33_27 += var41_34 /* !! */ ;
                                                    if (var11_8 == null) continue;
                                                }
                                                if (var1_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8593))) continue block28;
                                                if (var11_8 == null) continue;
                                            }
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8594)) < var1_2) continue;
                                            v15 = var33_27 * var29_24;
                                        }
                                        var35_29 = v15;
                                        var37_31 = ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 613)) + var35_29 / var22_17;
                                        try {
                                            v24 = var37_31;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8595)) < var1_2 || var11_8 != null) break block53;
                                            if (v24 < ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 614))) {
                                            }
                                            ** GOTO lbl195
                                        }
                                        catch (2Q v25) {
                                            throw 35.a(v25);
                                        }
                                        var37_31 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 615);
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8596)) < var1_2) break block57;
                                        try {
                                            if (var11_8 == null) break block54;
lbl195:
                                            // 2 sources

                                            v24 = var37_31;
                                        }
                                        catch (2Q v26) {
                                            throw 35.a(v26);
                                        }
                                    }
                                    try {
                                        try {
                                            if (var11_8 != null) break block55;
                                            if (!(v24 > ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 616)))) break block54;
                                        }
                                        catch (2Q v27) {
                                            throw 35.a(v27);
                                        }
                                        v24 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 617);
                                    }
                                    catch (2Q v28) {
                                        throw 35.a(v28);
                                    }
                                }
                                var37_31 = v24;
                            }
                            var21_15[var31_25 * var5_1 + var32_26] = (byte)((int)35.a("\u00e7", (double)(var37_31 * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 618))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8597)), (long)var1_2));
                        }
                        ++var32_26;
                        if (var11_8 == null) continue;
                    }
                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8598)) > var1_2) {
                        ++var31_25;
                    }
                }
                v14 = var11_8;
            }
            if (v14 == null) continue;
        }
        return var21_15;
    }

    private static double 1(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        boolean bl;
        block17: {
            double d2;
            double[] dArray = (double[])objectArray[3];
            int n = (Integer)objectArray[4];
            long l = (Long)objectArray[2];
            double d3 = (Double)objectArray[0];
            double d4 = (Double)objectArray[1];
            long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8599))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8600));
            double d5 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 619);
            bl = false;
            int n2 = 0;
            String string = dev.krypton.4.4();
            block14: while (n2 < n) {
                d2 = dArray[n2 * 4];
                do {
                    String string2;
                    block24: {
                        block25: {
                            block26: {
                                boolean bl2;
                                block27: {
                                    block28: {
                                        double d6;
                                        double d7;
                                        double d8;
                                        double d9;
                                        double d10;
                                        double d11;
                                        block22: {
                                            block23: {
                                                block20: {
                                                    block21: {
                                                        double d12;
                                                        double d13;
                                                        block18: {
                                                            block19: {
                                                                d11 = d2;
                                                                d10 = dArray[n2 * 4 + 1];
                                                                d9 = dArray[n2 * 4 + 2];
                                                                d8 = dArray[n2 * 4 + 3];
                                                                Object object = d3;
                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8601)) >= l) {
                                                                    if (string != null) break block17;
                                                                    Object[] objectArray2 = new Object[7];
                                                                    objectArray2[6] = l2;
                                                                    objectArray2[5] = d8;
                                                                    objectArray2[4] = d9;
                                                                    objectArray2[3] = d10;
                                                                    objectArray2[2] = d11;
                                                                    objectArray2[1] = d4;
                                                                    objectArray2[0] = object;
                                                                    object = 35.a("\u00e7", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8602)), (long)l);
                                                                }
                                                                double d14 = object;
                                                                try {
                                                                    d13 = d14;
                                                                    d12 = d5;
                                                                    if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8603)) || string != null) break block18;
                                                                    if (!(d13 < d12)) break block19;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 35.a(q);
                                                                }
                                                                d5 = d14;
                                                            }
                                                            d13 = d10;
                                                            d12 = d4;
                                                        }
                                                        try {
                                                            double d15 = d13 - d12;
                                                            d7 = d15 == 0.0 ? 0 : (d15 < 0.0 ? -1 : 1);
                                                            if (string != null) break block20;
                                                            if (d7 > 0) break block21;
                                                        }
                                                        catch (2Q q) {
                                                            throw 35.a(q);
                                                        }
                                                        d7 = 1.0;
                                                        break block20;
                                                    }
                                                    d7 = 0.0;
                                                }
                                                try {
                                                    d6 = d8 == d4 ? 0 : (d8 < d4 ? -1 : 1);
                                                    if (string != null) break block22;
                                                    if (d6 > 0) break block23;
                                                }
                                                catch (2Q q) {
                                                    throw 35.a(q);
                                                }
                                                d6 = 1.0;
                                                break block22;
                                            }
                                            d6 = 0.0;
                                        }
                                        if (d7 == d6) break block26;
                                        double d16 = d11 + (d4 - d10) * (d9 - d11) / (d8 - d10);
                                        try {
                                            try {
                                                try {
                                                    string2 = string;
                                                    if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8604))) break block24;
                                                    if (string2 != null) break block25;
                                                    if (!(d16 > d3)) break block26;
                                                }
                                                catch (2Q q) {
                                                    throw 35.a(q);
                                                }
                                                bl2 = bl;
                                                if (string != null) break block27;
                                            }
                                            catch (2Q q) {
                                                throw 35.a(q);
                                            }
                                            if (bl2) break block28;
                                        }
                                        catch (2Q q) {
                                            throw 35.a(q);
                                        }
                                        bl2 = true;
                                        break block27;
                                    }
                                    bl2 = false;
                                }
                                bl = bl2;
                            }
                            ++n2;
                        }
                        string2 = string;
                    }
                    if (string2 == null) continue block14;
                    d2 = d5;
                } while (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8605)));
            }
            callSite2 = 35.a("\u00e7", (double)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8606)), (long)l);
        }
        CallSite callSite3 = callSite2;
        try {
            callSite = bl ? callSite3 : -callSite3;
        }
        catch (2Q q) {
            throw 35.a(q);
        }
        return (double)callSite;
    }

    private static double 8(Object[] objectArray) {
        double d2;
        block5: {
            double d3;
            double d4 = (Double)objectArray[5];
            int n = (Integer)objectArray[4];
            double d5 = (Double)objectArray[0];
            double[] dArray = (double[])objectArray[3];
            double d6 = (Double)objectArray[1];
            long l = (Long)objectArray[2];
            long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8607))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8608));
            Object object =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 620);
            int n2 = 0;
            String string = dev.krypton.4.4();
            block2: while (n2 < n) {
                d3 = dArray[n2 * 4];
                do {
                    double d7 = d3;
                    double d8 = dArray[n2 * 4 + 1];
                    double d9 = dArray[n2 * 4 + 2];
                    d2 = dArray[n2 * 4 + 3];
                    if (string != null) break block5;
                    double d10 = d2;
                    String string2 = string;
                    Object[] objectArray2 = new Object[7];
                    objectArray2[6] = l2;
                    objectArray2[5] = d10;
                    objectArray2[4] = d9;
                    objectArray2[3] = d8;
                    objectArray2[2] = d7;
                    objectArray2[1] = d6;
                    objectArray2[0] = d5;
                    CallSite callSite = 35.a("\u00e7", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8609)), (long)l);
                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8610)) > l) {
                        block6: {
                            block7: {
                                try {
                                    if (string2 != null) break block6;
                                    if (!(callSite < object)) break block7;
                                }
                                catch (2Q q) {
                                    throw 35.a(q);
                                }
                                object = callSite;
                            }
                            ++n2;
                        }
                        string2 = string;
                    }
                    if (string2 == null) continue block2;
                    d3 = d4;
                } while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8611)) <= l);
            }
            d2 = d3 - 35.a("\u00e7", (double)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8612)), (long)l);
        }
        return d2;
    }

    /*
     * Unable to fully structure code
     */
    private static double 7(Object[] var0) {
        block15: {
            block16: {
                block17: {
                    block13: {
                        block14: {
                            block12: {
                                var5_1 = (Double)var0[2];
                                var11_2 = (Double)var0[5];
                                var3_3 = (Double)var0[1];
                                var13_4 = (Long)var0[6];
                                var7_5 = (Double)var0[3];
                                var9_6 = (Double)var0[4];
                                var1_7 = (Double)var0[0];
                                var13_4 = 35.a ^ var13_4;
                                var16_8 = var9_6 - var5_1;
                                var18_9 = var11_2 - var7_5;
                                var20_10 = var16_8 * var16_8 + var18_9 * var18_9;
                                var15_11 = dev.krypton.4.4();
                                try {
                                    v0 = var20_10;
                                    if (var15_11 != null) break block12;
                                    v1 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 621);
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8613)) < var13_4) ** GOTO lbl31
                                    if (v0 < v1) {
                                    }
                                    ** GOTO lbl29
                                }
                                catch (2Q v2) {
                                    throw 35.a(v2);
                                }
                                v0 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 622);
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8614)) <= var13_4) break block12;
                                var22_12 = v0;
                                try {
                                    if (var15_11 == null) break block13;
lbl29:
                                    // 2 sources

                                    v3 = (var1_7 - var5_1) * var16_8 + (var3_3 - var7_5) * var18_9;
                                    v1 = var20_10;
lbl31:
                                    // 2 sources

                                    v0 = v3 / v1;
                                }
                                catch (2Q v4) {
                                    throw 35.a(v4);
                                }
                            }
                            var22_12 = v0;
                            try {
                                v5 = var22_12;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8615)) <= var13_4 || var15_11 != null) break block14;
                                if (v5 < ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 623))) {
                                }
                                ** GOTO lbl50
                            }
                            catch (2Q v6) {
                                throw 35.a(v6);
                            }
                            v7 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 624);
                            if (var13_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8616))) break block17;
                            var22_12 = v7;
                            try {
                                if (var15_11 == null) break block13;
lbl50:
                                // 2 sources

                                v5 = var22_12;
                            }
                            catch (2Q v8) {
                                throw 35.a(v8);
                            }
                        }
                        try {
                            if (var15_11 != null) break block15;
                            v9 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 625);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8617)) <= var13_4) break block16;
                            if (!(v5 > v9)) break block13;
                        }
                        catch (2Q v10) {
                            throw 35.a(v10);
                        }
                        var22_12 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 35.class, 626);
                    }
                    v7 = var5_1;
                }
                v9 = var22_12 * var16_8;
            }
            v5 = v7 + v9;
        }
        var24_13 = v5;
        var26_14 = var7_5 + var22_12 * var18_9;
        var28_15 = var1_7 - var24_13;
        var30_16 = var3_3 - var26_14;
        return var28_15 * var28_15 + var30_16 * var30_16;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = d.a(6114207980015441615L, 8448954340789121618L, MethodHandles.lookup().lookupClass()).a(190104507453020L);
        b = new Object[40];
        c = new String[40];
        35.a();
        long l = a ^ 0x34A2E5C7637DL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[3];
        int n = 0;
        String string = "\u00e9(\bZ\u00aa\u00cbN\u00a6\u008cP\u0092\u00a2\u00c1M\u00f8\u00f9;\u0080$\u00a9:\u00b6\u0011W";
        int n2 = "\u00e9(\bZ\u00aa\u00cbN\u00a6\u008cP\u0092\u00a2\u00c1M\u00f8\u00f9;\u0080$\u00a9:\u00b6\u0011W".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        4 = (int)lArray[2];
        8 = (int)lArray[0];
        7 = (int)lArray[1];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 14;
            case 1 -> 1;
            case 2 -> 17;
            case 3 -> 30;
            case 4 -> 46;
            case 5 -> 12;
            case 6 -> 59;
            case 7 -> 61;
            case 8 -> 40;
            case 9 -> 39;
            case 10 -> 23;
            case 11 -> 47;
            case 12 -> 42;
            case 13 -> 21;
            case 14 -> 20;
            case 15 -> 27;
            case 16 -> 9;
            case 17 -> 18;
            case 18 -> 34;
            case 19 -> 51;
            case 20 -> 11;
            case 21 -> 2;
            case 22 -> 33;
            case 23 -> 44;
            case 24 -> 63;
            case 25 -> 24;
            case 26 -> 36;
            case 27 -> 38;
            case 28 -> 16;
            case 29 -> 41;
            case 30 -> 4;
            case 31 -> 13;
            case 32 -> 49;
            case 33 -> 50;
            case 34 -> 5;
            case 35 -> 15;
            case 36 -> 53;
            case 37 -> 57;
            case 38 -> 32;
            case 39 -> 45;
            case 40 -> 54;
            case 41 -> 52;
            case 42 -> 8;
            case 43 -> 10;
            case 44 -> 35;
            case 45 -> 43;
            case 46 -> 55;
            case 47 -> 22;
            case 48 -> 26;
            case 49 -> 19;
            case 50 -> 3;
            case 51 -> 56;
            case 52 -> 7;
            case 53 -> 58;
            case 54 -> 6;
            case 55 -> 31;
            case 56 -> 62;
            case 57 -> 0;
            case 58 -> 48;
            case 59 -> 25;
            case 60 -> 29;
            case 61 -> 37;
            case 62 -> 28;
            default -> 60;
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
        35.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5944);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5945);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5946);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5947);
        objectArray[4] = Integer.TYPE;
        35.c[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5948);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5949);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5950);
        objectArray[7] = Double.TYPE;
        35.c[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5951);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5952);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5953);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5954);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5955);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5956);
        objectArray[13] = Long.TYPE;
        35.c[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5957);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5958);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5959);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5960);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5961);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5962);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5963);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5964);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5965);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5966);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5967);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5968);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5969);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5970);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5971);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5972);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5973);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5974);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5975);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5976);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5977);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5978);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5979);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5980);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5981);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5982);
        Object[] objectArray2 = objectArray;
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5983);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 35.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                35.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 35.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 35.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 35.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 35.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 35.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 35.a(clazz3, string2, clazz2)) != null) {
                    35.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 35.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        35.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5984))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 35.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8618), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5985)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 35.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 35.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 35.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = 35.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 35.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 35.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        35.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5986))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 35.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8619), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 35.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        35.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5987))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 35.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 35.class, 8620), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5988)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5989));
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
            if (c == '\u00f6' || c == '\u00d3' || c == '\u00fb' || c == '\u00f2') {
                field = 35.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f6' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 35.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'o' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00e7' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5990)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5991)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5992)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 35.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5993)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5994)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 35.class, 5995)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(35.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

