/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.2F;
import dev.krypton.2Q;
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
import net.minecraft.class_332;
import net.minecraft.class_408;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 42 {
    private static final int 3;
    private static final int 1;
    private static String 0;
    private static int 21;
    private static int 9;
    private static boolean 5;
    private static double 8;
    private static double 2;
    private static boolean 7;
    private static int 2E;
    private static int 4;
    private static boolean 6;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String EbIjtOIsNm = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static boolean 1(Object[] var0) {
        block53: {
            block54: {
                block43: {
                    block44: {
                        block50: {
                            block52: {
                                block49: {
                                    block48: {
                                        block45: {
                                            block46: {
                                                block47: {
                                                    block41: {
                                                        block42: {
                                                            block39: {
                                                                var1_1 = (Integer)var0[4];
                                                                var2_2 = (Integer)var0[3];
                                                                var7_3 = (Double)var0[2];
                                                                var5_4 = (Long)var0[1];
                                                                var3_5 = (Double)var0[0];
                                                                v0 = var5_4 = 42.a ^ var5_4;
                                                                var9_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19092))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19093));
                                                                var11_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19094))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19095));
                                                                var13_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19096))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19097));
                                                                var15_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19098))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19099));
                                                                var17_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19100))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19101));
                                                                var19_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19102))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19103));
                                                                var21_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19104))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19105));
                                                                var23_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19106))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19107));
                                                                var29_14 = 2F.2();
                                                                try {
                                                                    block40: {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    v1 = new Object[1];
                                                                                    v1[0] = var21_12;
                                                                                    v2 /* !! */  = 42.b("\u00e9", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19108)), (long)var5_4);
                                                                                    if (var29_14 == null) break block39;
                                                                                    if (v2 /* !! */  == false) break block40;
                                                                                }
                                                                                catch (2Q v3) {
                                                                                    throw 42.a(v3);
                                                                                }
                                                                                v4 = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19109)), (long)var5_4);
                                                                                if (var29_14 == null) break block41;
                                                                            }
                                                                            catch (2Q v5) {
                                                                                throw 42.a(v5);
                                                                            }
                                                                            if (42.b("J", (Object)42.b("J", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19110)), (long)var5_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19111)), (long)var5_4) == false) break block42;
                                                                        }
                                                                        catch (2Q v6) {
                                                                            throw 42.a(v6);
                                                                        }
                                                                    }
                                                                    v2 /* !! */  = (CallSite)false;
                                                                }
                                                                catch (2Q v7) {
                                                                    throw 42.a(v7);
                                                                }
                                                            }
                                                            return (boolean)v2 /* !! */ ;
                                                        }
                                                        v4 = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19112)), (long)var5_4);
                                                    }
                                                    var30_15 = (double)42.b("\u00df", (Object)42.b("\u00df", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19113)), (long)var5_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19114)), (long)var5_4);
                                                    var32_16 = var3_5 * var30_15;
                                                    var34_17 = var7_3 * var30_15;
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    v8 /* !! */  = var2_2;
                                                                    if (var29_14 == null) break block43;
                                                                    if (v8 /* !! */  != 1) break block44;
                                                                }
                                                                catch (2Q v9) {
                                                                    throw 42.a(v9);
                                                                }
                                                                v8 /* !! */  = var1_1;
                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19115)) <= var5_4 || var29_14 == null) break block43;
                                                            }
                                                            catch (2Q v10) {
                                                                throw 42.a(v10);
                                                            }
                                                            if (v8 /* !! */  != 1) break block44;
                                                        }
                                                        catch (2Q v11) {
                                                            throw 42.a(v11);
                                                        }
                                                        v12 = var32_16;
                                                        v13 = var29_14;
                                                        if (var5_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19116))) break block45;
                                                        if (v13 == null) break block46;
                                                    }
                                                    catch (2Q v14) {
                                                        throw 42.a(v14);
                                                    }
                                                    var25_18 = var34_17;
                                                    var27_19 = v12;
                                                    try {
                                                        v15 = new Object[3];
                                                        v15[2] = var25_18;
                                                        v15[1] = var27_19;
                                                        v16 = v15;
                                                        v15[0] = var13_8;
                                                        v17 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19117);
                                                        v18 = var5_4;
                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19118)) >= var5_4) {
                                                            if (42.b("\u00e9", (Object)v16, (long)v17, (long)v18) == false) break block47;
                                                            v19 = new Object[5];
                                                            v19[4] = var1_1;
                                                            v19[3] = var2_2;
                                                            v19[2] = var23_13;
                                                            v19[1] = var34_17;
                                                            v16 = v19;
                                                            v19[0] = var32_16;
                                                            v17 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19119);
                                                            v18 = var5_4;
                                                        }
                                                        return (boolean)42.b("\u00e9", (Object)v16, (long)v17, (long)v18);
                                                    }
                                                    catch (2Q v20) {
                                                        throw 42.a(v20);
                                                    }
                                                }
                                                v12 = var3_5;
                                            }
                                            v21 = new Object[3];
                                            v21[2] = var7_3;
                                            v13 = v21;
                                            v21[1] = var19_11;
                                        }
                                        v13[0] = v12;
                                        var36_20 = 42.b("\u00e9", (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19120)), (long)var5_4);
                                        v22 = var29_14;
                                        v23 = new Object[1];
                                        v23[0] = var17_10;
                                        var37_21 = 42.b("\u00e9", (Object)v23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19121)), (long)var5_4);
                                        if (var5_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19122))) ** GOTO lbl151
                                        try {
                                            try {
                                                if (v22 == null) break block48;
                                                if (var36_20 != null) {
                                                }
                                                ** GOTO lbl154
                                            }
                                            catch (2Q v24) {
                                                throw 42.a(v24);
                                            }
                                            v25 = new Object[4];
                                            v25[3] = var34_17;
                                            v25[2] = var11_7;
                                            v25[1] = var32_16;
                                            v25[0] = var36_20;
                                            42.b("\u00e9", (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19123)), (long)var5_4);
                                        }
                                        catch (2Q v26) {
                                            throw 42.a(v26);
                                        }
                                    }
                                    try {
                                        v22 = var29_14;
lbl151:
                                        // 2 sources

                                        if (var5_4 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19124))) {
                                            if (v22 != null) break block49;
                                        }
                                        ** GOTO lbl170
lbl154:
                                        // 2 sources

                                        v27 = new Object[1];
                                        v27[0] = var15_9;
                                        42.b("\u00e9", (Object)v27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19125)), (long)var5_4);
                                    }
                                    catch (2Q v28) {
                                        throw 42.a(v28);
                                    }
                                }
                                try {
                                    block51: {
                                        try {
                                            try {
                                                42.b("\u00a5", null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19126)), (long)var5_4);
                                                v29 = new Object[1];
                                                v22 = v29;
                                                v29[0] = var9_6;
lbl170:
                                                // 2 sources

                                                42.b("\u00e9", (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19127)), (long)var5_4);
                                                v30 /* !! */  = var37_21;
                                                if (var29_14 == null) break block50;
                                                if (v30 /* !! */  != false) break block51;
                                            }
                                            catch (2Q v31) {
                                                throw 42.a(v31);
                                            }
                                            if (var36_20 == null) break block52;
                                        }
                                        catch (2Q v32) {
                                            throw 42.a(v32);
                                        }
                                    }
                                    v30 /* !! */  = (CallSite)true;
                                    break block50;
                                }
                                catch (2Q v33) {
                                    throw 42.a(v33);
                                }
                            }
                            v30 /* !! */  = (CallSite)false;
                        }
                        return (boolean)v30 /* !! */ ;
                    }
                    v34 = new Object[1];
                    v34[0] = var17_10;
                    v8 /* !! */  = 42.b("\u00e9", (Object)v34, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19128)), (long)var5_4);
                }
                try {
                    try {
                        if (var29_14 == null) break block53;
                        if (v8 /* !! */  == 0) break block54;
                    }
                    catch (2Q v35) {
                        throw 42.a(v35);
                    }
                    42.b("\u00a5", (boolean)42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2132)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19129)) ^ var5_4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19130)), (long)var5_4);
                    v36 = new Object[5];
                    v36[4] = var1_1;
                    v36[3] = var2_2;
                    v36[2] = var23_13;
                    v36[1] = var34_17;
                    v36[0] = var32_16;
                    return (boolean)42.b("\u00e9", (Object)v36, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19131)), (long)var5_4);
                }
                catch (2Q v37) {
                    throw 42.a(v37);
                }
            }
            v8 /* !! */  = 0;
        }
        return (boolean)v8 /* !! */ ;
    }

    private static String 2(Object[] objectArray) {
        String string;
        block18: {
            double d2 = (Double)objectArray[0];
            double d3 = (Double)objectArray[2];
            long l = (Long)objectArray[1];
            long l2 = l = a ^ l;
            long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19132))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19133));
            int n = (int)(l3 >>> 48);
            long l4 = l3 << 16 >>> 16;
            long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19134))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19135));
            long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19136))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19137));
            String string2 = null;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l5;
            CallSite callSite = 42.b("\u00df", (Object)42.b("\u00e9", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19138)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19139)), (long)l);
            String[] stringArray = 2F.2();
            while (42.b("\u00df", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19140)), (long)l) != false) {
                block20: {
                    double d4;
                    double d5;
                    String string3;
                    block23: {
                        int[] nArray;
                        int[] nArray2;
                        block22: {
                            double d6;
                            block21: {
                                int[] nArray3;
                                block19: {
                                    string = (String)((Object)42.b("\u00df", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19141)), (long)l));
                                    if (stringArray == null) break block18;
                                    string3 = string;
                                    Object[] objectArray3 = new Object[2];
                                    objectArray3[1] = l4;
                                    objectArray3[0] = (int)((char)n);
                                    nArray2 = (int[])42.b("\u00df", (Object)42.b("\u00e9", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19142)), (long)l), (Object)string3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19143)), (long)l);
                                    Object[] objectArray4 = new Object[1];
                                    objectArray4[0] = l6;
                                    nArray = (int[])42.b("\u00df", (Object)42.b("\u00e9", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19144)), (long)l), (Object)string3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19145)), (long)l);
                                    try {
                                        nArray3 = nArray2;
                                        if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19146)) || stringArray == null) break block19;
                                        if (nArray3 == null) break block20;
                                    }
                                    catch (2Q q) {
                                        throw 42.a(q);
                                    }
                                    nArray3 = nArray;
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (nArray3 == null) break block20;
                                                d5 = d2;
                                                d6 = nArray2[0];
                                                if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19147)) || stringArray == null) break block21;
                                            }
                                            catch (2Q q) {
                                                throw 42.a(q);
                                            }
                                            if (!(d5 >= d6)) break block20;
                                        }
                                        catch (2Q q) {
                                            throw 42.a(q);
                                        }
                                        d5 = d2;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19148)) < l || stringArray == null) break block22;
                                    }
                                    catch (2Q q) {
                                        throw 42.a(q);
                                    }
                                    d6 = nArray2[0] + nArray[0];
                                }
                                catch (2Q q) {
                                    throw 42.a(q);
                                }
                            }
                            try {
                                if (!(d5 < d6)) break block20;
                                d5 = d3;
                            }
                            catch (2Q q) {
                                throw 42.a(q);
                            }
                        }
                        try {
                            try {
                                d4 = nArray2[1];
                                if (stringArray == null) break block23;
                                if (!(d5 >= d4)) break block20;
                            }
                            catch (2Q q) {
                                throw 42.a(q);
                            }
                            d5 = d3;
                            d4 = nArray2[1] + nArray[1];
                        }
                        catch (2Q q) {
                            throw 42.a(q);
                        }
                    }
                    if (d5 < d4) {
                        string2 = string3;
                    }
                }
                if (stringArray != null) continue;
            }
            string = string2;
        }
        return string;
    }

    public static boolean 0(Object[] objectArray) {
        Object object;
        block13: {
            block11: {
                CallSite callSite;
                String[] stringArray;
                long l;
                block12: {
                    block10: {
                        l = (Long)objectArray[0];
                        l = a ^ l;
                        stringArray = 2F.2();
                        try {
                            try {
                                callSite = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19149)), (long)l);
                                if (stringArray == null) break block10;
                                if (!(42.b("J", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19150)), (long)l) instanceof class_408)) break block11;
                            }
                            catch (2Q q) {
                                throw 42.a(q);
                            }
                            callSite = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19151)), (long)l);
                        }
                        catch (2Q q) {
                            throw 42.a(q);
                        }
                    }
                    try {
                        try {
                            if (stringArray == null) break block12;
                            if (42.b("\u00df", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19152)), (long)l) == false) break block11;
                        }
                        catch (2Q q) {
                            throw 42.a(q);
                        }
                        callSite = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19153)), (long)l);
                    }
                    catch (2Q q) {
                        throw 42.a(q);
                    }
                }
                try {
                    object = 42.b("\u00df", (Object)42.b("J", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19154)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19155)), (long)l);
                    if (stringArray == null) break block13;
                    if (object) break block11;
                }
                catch (2Q q) {
                    throw 42.a(q);
                }
                object = 1;
                break block13;
            }
            object = false;
        }
        return object;
    }

    public static void 5(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        CallSite callSite3;
        CallSite callSite4;
        CallSite callSite5;
        long l;
        long l2;
        long l3;
        class_332 class_3322;
        block28: {
            block29: {
                CallSite callSite6;
                block27: {
                    String[] stringArray;
                    long l4;
                    block25: {
                        block26: {
                            Object object;
                            long l5;
                            long l6;
                            block23: {
                                block24: {
                                    CallSite callSite7;
                                    block21: {
                                        block22: {
                                            class_3322 = (class_332)objectArray[0];
                                            l3 = (Long)objectArray[1];
                                            long l7 = l3 = a ^ l3;
                                            l4 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19156))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19157));
                                            l6 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19158))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19159));
                                            l2 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19160))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19161));
                                            long l8 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19162))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19163));
                                            l5 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19164))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19165));
                                            l = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19166))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19167));
                                            long l9 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19168))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19169));
                                            stringArray = 2F.2();
                                            try {
                                                try {
                                                    Object[] objectArray2 = new Object[1];
                                                    objectArray2[0] = l9;
                                                    callSite7 = 42.b("\u00e9", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19170)), (long)l3);
                                                    if (stringArray == null) break block21;
                                                    if (callSite7 != false) break block22;
                                                }
                                                catch (2Q q) {
                                                    throw 42.a(q);
                                                }
                                                42.b("\u00a5", null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19171)), (long)l3);
                                                42.b("\u00a5", (boolean)42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2133)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19172)) ^ l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19173)), (long)l3);
                                                42.b("\u00a5", (boolean)42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2134)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19174)) ^ l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19175)), (long)l3);
                                                Object[] objectArray3 = new Object[1];
                                                objectArray3[0] = l4;
                                                42.b("\u00e9", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19176)), (long)l3);
                                                Object[] objectArray4 = new Object[1];
                                                objectArray4[0] = l8;
                                                42.b("\u00e9", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19177)), (long)l3);
                                                return;
                                            }
                                            catch (2Q q) {
                                                throw 42.a(q);
                                            }
                                        }
                                        callSite7 = 42.b("\u00df", (Object)42.b("\u00df", (Object)42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19178)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19179)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19180)), (long)l3);
                                    }
                                    callSite5 = callSite7;
                                    callSite4 = 42.b("\u00df", (Object)42.b("\u00df", (Object)42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19181)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19182)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19183)), (long)l3);
                                    callSite3 = 42.b("\u00df", (Object)42.b("J", (Object)42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19184)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19185)), (long)l3), (Object)42.b("\u00df", (Object)42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19186)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19187)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19188)), (long)l3);
                                    callSite2 = 42.b("\u00df", (Object)42.b("J", (Object)42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19189)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19190)), (long)l3), (Object)42.b("\u00df", (Object)42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19191)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19192)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19193)), (long)l3);
                                    try {
                                        try {
                                            object = 42.b("\u00e9", (long)42.b("\u00df", (Object)42.b("\u00df", (Object)42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19194)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19195)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19196)), (long)l3), (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19197)), (long)l3);
                                            if (stringArray == null) break block23;
                                            if (object != true) break block24;
                                        }
                                        catch (2Q q) {
                                            throw 42.a(q);
                                        }
                                        object = true;
                                        break block23;
                                    }
                                    catch (2Q q) {
                                        throw 42.a(q);
                                    }
                                }
                                object = false;
                            }
                            callSite = object;
                            double d2 = (double)42.b("\u00df", (Object)42.b("\u00df", (Object)42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19198)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19199)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19200)), (long)l3);
                            try {
                                try {
                                    Object[] objectArray5 = new Object[4];
                                    objectArray5[3] = l6;
                                    objectArray5[2] = (boolean)callSite;
                                    objectArray5[1] = (double)(callSite2 * d2);
                                    objectArray5[0] = (double)(callSite3 * d2);
                                    42.b("\u00e9", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19201)), (long)l3);
                                    Object[] objectArray6 = new Object[1];
                                    objectArray6[0] = l5;
                                    callSite6 = 42.b("\u00e9", (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19202)), (long)l3);
                                    if (l3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19203)) || stringArray == null) break block25;
                                    if (callSite6 == false) break block26;
                                }
                                catch (2Q q) {
                                    throw 42.a(q);
                                }
                                42.b("\u00a5", null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19204)), (long)l3);
                                Object[] objectArray7 = new Object[1];
                                objectArray7[0] = l4;
                                42.b("\u00e9", (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19205)), (long)l3);
                                42.b("\u00a5", (boolean)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19206)), (long)l3);
                                return;
                            }
                            catch (2Q q) {
                                throw 42.a(q);
                            }
                        }
                        callSite6 = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19207)), (long)l3);
                    }
                    try {
                        try {
                            try {
                                if (stringArray == null) break block27;
                                if (callSite6 == false) break block28;
                            }
                            catch (2Q q) {
                                throw 42.a(q);
                            }
                            Object[] objectArray8 = new Object[1];
                            objectArray8[0] = l4;
                            42.b("\u00e9", (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19208)), (long)l3);
                            if (stringArray == null) break block29;
                        }
                        catch (2Q q) {
                            throw 42.a(q);
                        }
                        callSite6 = callSite;
                    }
                    catch (2Q q) {
                        throw 42.a(q);
                    }
                }
                try {
                    if (callSite6 == false) {
                        42.b("\u00a5", (boolean)42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2135)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19209)) ^ l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19210)), (long)l3);
                    }
                }
                catch (2Q q) {
                    throw 42.a(q);
                }
                42.b("\u00a5", (boolean)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19211)), (long)l3);
            }
            return;
        }
        Object[] objectArray9 = new Object[6];
        objectArray9[5] = (int)callSite4;
        objectArray9[4] = (int)callSite5;
        objectArray9[3] = l;
        objectArray9[2] = (boolean)callSite;
        objectArray9[1] = (double)callSite2;
        objectArray9[0] = (double)callSite3;
        42.b("\u00e9", (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19212)), (long)l3);
        Object[] objectArray10 = new Object[6];
        objectArray10[5] = (int)callSite4;
        objectArray10[4] = (int)callSite5;
        objectArray10[3] = (double)callSite2;
        objectArray10[2] = (double)callSite3;
        objectArray10[1] = l2;
        objectArray10[0] = class_3322;
        42.b("\u00e9", (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19213)), (long)l3);
    }

    private static void 1(Object[] objectArray) {
        CallSite callSite;
        int n;
        class_332 class_3322;
        long l;
        block25: {
            block26: {
                String[] stringArray;
                block22: {
                    int[] nArray;
                    int[] nArray2;
                    int[] nArray3;
                    block24: {
                        block23: {
                            CallSite callSite2;
                            CallSite callSite3;
                            long l2;
                            block21: {
                                CallSite callSite4;
                                long l3;
                                int n2;
                                block19: {
                                    block20: {
                                        l = (Long)objectArray[1];
                                        double d2 = (Double)objectArray[3];
                                        double d3 = (Double)objectArray[2];
                                        class_3322 = (class_332)objectArray[0];
                                        long l4 = l = a ^ l;
                                        long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19214))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19215));
                                        long l6 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19216))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19217));
                                        n2 = (int)(l6 >>> 48);
                                        l3 = l6 << 16 >>> 16;
                                        long l7 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19218))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19219));
                                        l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19220))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19221));
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l5;
                                        CallSite callSite5 = 42.b("\u00e9", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19222)), (long)l);
                                        n = 42.b("J", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19223)), (long)l) << 42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2136)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19224)) ^ l)) | 42.b("J", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19225)), (long)l) << 42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2137)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19226)) ^ l)) | 42.b("J", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19227)), (long)l);
                                        stringArray = 2F.2();
                                        try {
                                            try {
                                                callSite4 = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19228)), (long)l);
                                                if (stringArray == null) break block19;
                                                if (callSite4 != null) break block20;
                                            }
                                            catch (2Q q) {
                                                throw 42.a(q);
                                            }
                                            Object[] objectArray3 = new Object[3];
                                            objectArray3[2] = d2;
                                            objectArray3[1] = l7;
                                            objectArray3[0] = d3;
                                            callSite4 = 42.b("\u00e9", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19229)), (long)l);
                                            break block19;
                                        }
                                        catch (2Q q) {
                                            throw 42.a(q);
                                        }
                                    }
                                    callSite4 = null;
                                }
                                callSite3 = callSite4;
                                try {
                                    try {
                                        callSite2 = callSite3;
                                        if (stringArray == null) break block21;
                                        if (callSite2 == null) break block22;
                                    }
                                    catch (2Q q) {
                                        throw 42.a(q);
                                    }
                                    Object[] objectArray4 = new Object[2];
                                    objectArray4[1] = l3;
                                    objectArray4[0] = (int)((char)n2);
                                    callSite2 = 42.b("\u00df", (Object)42.b("\u00e9", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19230)), (long)l), (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19231)), (long)l);
                                }
                                catch (2Q q) {
                                    throw 42.a(q);
                                }
                            }
                            nArray3 = (int[])callSite2;
                            Object[] objectArray5 = new Object[1];
                            objectArray5[0] = l2;
                            nArray2 = (int[])42.b("\u00df", (Object)42.b("\u00e9", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19232)), (long)l), (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19233)), (long)l);
                            try {
                                nArray = nArray3;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19234)) < l || stringArray == null) break block23;
                                if (nArray == null) break block22;
                            }
                            catch (2Q q) {
                                throw 42.a(q);
                            }
                            nArray = nArray2;
                        }
                        try {
                            if (stringArray == null) break block24;
                            if (nArray == null) break block22;
                        }
                        catch (2Q q) {
                            throw 42.a(q);
                        }
                        nArray = nArray3;
                    }
                    int n3 = nArray[0];
                    int n4 = nArray3[1];
                    int n5 = nArray2[0];
                    int n6 = nArray2[1];
                    42.b("\u00df", (Object)class_3322, (int)n3, (int)n4, (int)(n3 + n5), (int)(n4 + n6), (int)(42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2138)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19235)) ^ l)) | n), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19236)), (long)l);
                }
                try {
                    try {
                        callSite = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19237)), (long)l);
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19238)) <= l || stringArray == null) break block25;
                        if (callSite == 42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2139)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19239)) ^ l))) break block26;
                    }
                    catch (2Q q) {
                        throw 42.a(q);
                    }
                    42.b("\u00df", (Object)class_3322, (int)42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19240)), (long)l), (int)0, (int)(42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19241)), (long)l) + true), (int)((Integer)objectArray[5]), (int)(42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2140)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19242)) ^ l)) | n), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19243)), (long)l);
                }
                catch (2Q q) {
                    throw 42.a(q);
                }
            }
            callSite = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19244)), (long)l);
        }
        try {
            if (callSite != 42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2141)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19245)) ^ l))) {
                42.b("\u00df", (Object)class_3322, (int)0, (int)42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19246)), (long)l), (int)((Integer)objectArray[4]), (int)(42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19247)), (long)l) + true), (int)(42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2142)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19248)) ^ l)) | n), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19249)), (long)l);
            }
        }
        catch (2Q q) {
            throw 42.a(q);
        }
    }

    private static void 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        42.b("\u00a5", (int)42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2143)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19250)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19251)), (long)l);
        42.b("\u00a5", (int)42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2144)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19252)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19253)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static void 6(Object[] var0) {
        block152: {
            block151: {
                block168: {
                    block187: {
                        block185: {
                            block186: {
                                block183: {
                                    block184: {
                                        block181: {
                                            block182: {
                                                block163: {
                                                    block164: {
                                                        block166: {
                                                            block167: {
                                                                block165: {
                                                                    block162: {
                                                                        block160: {
                                                                            block192: {
                                                                                block161: {
                                                                                    block158: {
                                                                                        block159: {
                                                                                            block157: {
                                                                                                block190: {
                                                                                                    block156: {
                                                                                                        block155: {
                                                                                                            block189: {
                                                                                                                block154: {
                                                                                                                    block153: {
                                                                                                                        block147: {
                                                                                                                            block148: {
                                                                                                                                block150: {
                                                                                                                                    block149: {
                                                                                                                                        block146: {
                                                                                                                                            block145: {
                                                                                                                                                block144: {
                                                                                                                                                    block141: {
                                                                                                                                                        block140: {
                                                                                                                                                            block188: {
                                                                                                                                                                block142: {
                                                                                                                                                                    block143: {
                                                                                                                                                                        block139: {
                                                                                                                                                                            var2_1 = (Boolean)var0[2];
                                                                                                                                                                            var7_2 = (Integer)var0[5];
                                                                                                                                                                            var1_3 = (Integer)var0[4];
                                                                                                                                                                            var8_4 = (Long)var0[3];
                                                                                                                                                                            var3_5 = (Double)var0[0];
                                                                                                                                                                            var5_6 = (Double)var0[1];
                                                                                                                                                                            v0 = var8_4 = 42.a ^ var8_4;
                                                                                                                                                                            var10_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19254))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19255));
                                                                                                                                                                            var12_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19256))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19257));
                                                                                                                                                                            var14_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19258))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19259));
                                                                                                                                                                            v1 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19260))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19261));
                                                                                                                                                                            var16_10 = (int)(v1 >>> 48);
                                                                                                                                                                            var17_11 = v1 << 16 >>> 16;
                                                                                                                                                                            var19_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19262))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19263));
                                                                                                                                                                            var21_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19264))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19265));
                                                                                                                                                                            var23_14 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19266))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19267));
                                                                                                                                                                            var25_15 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19268))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19269));
                                                                                                                                                                            v2 = new Object[1];
                                                                                                                                                                            v2[0] = var10_7;
                                                                                                                                                                            42.b("\u00e9", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19270)), (long)var8_4);
                                                                                                                                                                            v3 = new Object[2];
                                                                                                                                                                            v3[1] = var17_11;
                                                                                                                                                                            v3[0] = (int)((char)var16_10);
                                                                                                                                                                            var31_16 = 42.b("\u00e9", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19271)), (long)var8_4);
                                                                                                                                                                            var30_17 = 2F.2();
                                                                                                                                                                            v4 = new Object[1];
                                                                                                                                                                            v4[0] = var25_15;
                                                                                                                                                                            var32_18 = 42.b("\u00e9", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19272)), (long)var8_4);
                                                                                                                                                                            try {
                                                                                                                                                                                v5 /* !! */  = var2_1;
                                                                                                                                                                                if (var30_17 == null) break block139;
                                                                                                                                                                                if (!v5 /* !! */ ) break block140;
                                                                                                                                                                            }
                                                                                                                                                                            catch (2Q v6) {
                                                                                                                                                                                throw 42.a(v6);
                                                                                                                                                                            }
                                                                                                                                                                            v5 /* !! */  = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19273)), (long)var8_4);
                                                                                                                                                                        }
                                                                                                                                                                        try {
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        try {
                                                                                                                                                                                            if (v5 /* !! */ ) break block140;
                                                                                                                                                                                            v7 = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19274)), (long)var8_4);
                                                                                                                                                                                            if (var30_17 == null) break block141;
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (2Q v8) {
                                                                                                                                                                                            throw 42.a(v8);
                                                                                                                                                                                        }
                                                                                                                                                                                        if (v7 != null) break block140;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (2Q v9) {
                                                                                                                                                                                        throw 42.a(v9);
                                                                                                                                                                                    }
                                                                                                                                                                                    v10 = var3_5;
                                                                                                                                                                                    v11 = var30_17;
                                                                                                                                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19275)) < var8_4) break block142;
                                                                                                                                                                                    if (v11 == null) break block143;
                                                                                                                                                                                }
                                                                                                                                                                                catch (2Q v12) {
                                                                                                                                                                                    throw 42.a(v12);
                                                                                                                                                                                }
                                                                                                                                                                                v13 = new Object[3];
                                                                                                                                                                                v13[2] = var12_8;
                                                                                                                                                                                v13[1] = var5_6;
                                                                                                                                                                                v13[0] = v10;
                                                                                                                                                                                if (42.b("\u00e9", (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19276)), (long)var8_4) != false) break block140;
                                                                                                                                                                            }
                                                                                                                                                                            catch (2Q v14) {
                                                                                                                                                                                throw 42.a(v14);
                                                                                                                                                                            }
                                                                                                                                                                            v10 = var3_5;
                                                                                                                                                                        }
                                                                                                                                                                        catch (2Q v15) {
                                                                                                                                                                            throw 42.a(v15);
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    v16 = new Object[3];
                                                                                                                                                                    v16[2] = var5_6;
                                                                                                                                                                    v11 = v16;
                                                                                                                                                                    v16[1] = var21_13;
                                                                                                                                                                }
                                                                                                                                                                v11[0] = v10;
                                                                                                                                                                v7 = 42.b("\u00e9", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19277)), (long)var8_4);
                                                                                                                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19278)) < var8_4 || var30_17 == null) break block141;
                                                                                                                                                                var33_19 = v7;
                                                                                                                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19279)) < var8_4) break block188;
                                                                                                                                                                if (var33_19 == null) break block140;
                                                                                                                                                                42.b("\u00a5", (String)var33_19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19280)), (long)var8_4);
                                                                                                                                                                v17 =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2145);
                                                                                                                                                                42.b("\u00a5", (double)var3_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19281)), (long)var8_4);
                                                                                                                                                                v18 = ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19282)) ^ var8_4;
                                                                                                                                                                42.b("\u00a5", (double)var5_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19283)), (long)var8_4);
                                                                                                                                                                42.b("\u00a5", (boolean)42.a("z", (int)v17, (long)v18), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19284)), (long)var8_4);
                                                                                                                                                            }
                                                                                                                                                            var34_20 = (int[])42.b("\u00df", (Object)var31_16, (Object)var33_19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19285)), (long)var8_4);
                                                                                                                                                            42.b("\u00a5", (int)((int)var3_5 - var34_20[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19286)), (long)var8_4);
                                                                                                                                                            42.b("\u00a5", (int)((int)var5_6 - var34_20[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19287)), (long)var8_4);
                                                                                                                                                        }
                                                                                                                                                        v7 = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19288)), (long)var8_4);
                                                                                                                                                    }
                                                                                                                                                    try {
                                                                                                                                                        v19 = var30_17;
                                                                                                                                                        if (var8_4 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19289))) {
                                                                                                                                                            if (v19 == null) break block144;
                                                                                                                                                            if (v7 == null) break block145;
                                                                                                                                                        }
                                                                                                                                                        ** GOTO lbl126
                                                                                                                                                    }
                                                                                                                                                    catch (2Q v20) {
                                                                                                                                                        throw 42.a(v20);
                                                                                                                                                    }
                                                                                                                                                    v7 = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19290)), (long)var8_4);
                                                                                                                                                }
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        v21 = new Object[2];
                                                                                                                                                        v19 = v21;
                                                                                                                                                        v21[1] = var14_9;
lbl126:
                                                                                                                                                        // 2 sources

                                                                                                                                                        v19[0] = v7;
                                                                                                                                                        v22 /* !! */  = 42.b("\u00e9", (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19291)), (long)var8_4);
                                                                                                                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19292)) < var8_4 || var30_17 == null) break block146;
                                                                                                                                                        if (v22 /* !! */ ) break block145;
                                                                                                                                                    }
                                                                                                                                                    catch (2Q v23) {
                                                                                                                                                        throw 42.a(v23);
                                                                                                                                                    }
                                                                                                                                                    42.b("\u00a5", null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19293)), (long)var8_4);
                                                                                                                                                }
                                                                                                                                                catch (2Q v24) {
                                                                                                                                                    throw 42.a(v24);
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            v22 /* !! */  = var2_1;
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            if (!v22 /* !! */ ) {
                                                                                                                                                42.b("\u00a5", null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19294)), (long)var8_4);
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        catch (2Q v25) {
                                                                                                                                            throw 42.a(v25);
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        v26 = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19295)), (long)var8_4);
                                                                                                                                                        if (var8_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19296)) || var30_17 == null) break block147;
                                                                                                                                                        if (v26 == null) break block148;
                                                                                                                                                    }
                                                                                                                                                    catch (2Q v27) {
                                                                                                                                                        throw 42.a(v27);
                                                                                                                                                    }
                                                                                                                                                    v28 /* !! */  = var2_1;
                                                                                                                                                    if (var8_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19297)) || var30_17 == null) break block149;
                                                                                                                                                }
                                                                                                                                                catch (2Q v29) {
                                                                                                                                                    throw 42.a(v29);
                                                                                                                                                }
                                                                                                                                                if (!v28 /* !! */ ) break block148;
                                                                                                                                            }
                                                                                                                                            catch (2Q v30) {
                                                                                                                                                throw 42.a(v30);
                                                                                                                                            }
                                                                                                                                            cfr_temp_0 = 42.b("\u00e9", (double)(var3_5 - 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19298)), (long)var8_4)), (double)(var5_6 - 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19299)), (long)var8_4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19300)), (long)var8_4) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 42.class, 1873));
                                                                                                                                            v28 /* !! */  = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                                                                                                                                        }
                                                                                                                                        catch (2Q v31) {
                                                                                                                                            throw 42.a(v31);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        if (var30_17 == null) break block150;
                                                                                                                                        if (v28 /* !! */  < false) break block148;
                                                                                                                                    }
                                                                                                                                    catch (2Q v32) {
                                                                                                                                        throw 42.a(v32);
                                                                                                                                    }
                                                                                                                                    v28 /* !! */  = true;
                                                                                                                                }
                                                                                                                                42.b("\u00a5", (boolean)v28 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19301)), (long)var8_4);
                                                                                                                            }
                                                                                                                            v26 = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19302)), (long)var8_4);
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        if (v26 == null) break block151;
                                                                                                                                        v33 /* !! */  = var2_1;
                                                                                                                                        if (var30_17 == null) break block152;
                                                                                                                                    }
                                                                                                                                    catch (2Q v34) {
                                                                                                                                        throw 42.a(v34);
                                                                                                                                    }
                                                                                                                                    if (!v33 /* !! */ ) break block151;
                                                                                                                                }
                                                                                                                                catch (2Q v35) {
                                                                                                                                    throw 42.a(v35);
                                                                                                                                }
                                                                                                                                v33 /* !! */  = (boolean)42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19303)), (long)var8_4);
                                                                                                                                if (var30_17 == null) break block152;
                                                                                                                            }
                                                                                                                            catch (2Q v36) {
                                                                                                                                throw 42.a(v36);
                                                                                                                            }
                                                                                                                            if (!v33 /* !! */ ) break block151;
                                                                                                                        }
                                                                                                                        catch (2Q v37) {
                                                                                                                            throw 42.a(v37);
                                                                                                                        }
                                                                                                                        var33_19 = (int[])42.b("\u00df", (Object)var32_18, (Object)42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19304)), (long)var8_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19305)), (long)var8_4);
                                                                                                                        try {
                                                                                                                            v38 = var33_19;
                                                                                                                            if (var30_17 == null) break block153;
                                                                                                                            if (v38 == null) break block154;
                                                                                                                        }
                                                                                                                        catch (2Q v39) {
                                                                                                                            throw 42.a(v39);
                                                                                                                        }
                                                                                                                        v38 = var33_19;
                                                                                                                    }
                                                                                                                    v40 = v38[0];
                                                                                                                    break block189;
                                                                                                                }
                                                                                                                v40 = 42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2146)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19306)) ^ var8_4));
                                                                                                            }
                                                                                                            var34_21 = v40;
                                                                                                            try {
                                                                                                                v41 = var33_19;
                                                                                                                if (var30_17 == null) break block155;
                                                                                                                if (v41 == null) break block156;
                                                                                                            }
                                                                                                            catch (2Q v42) {
                                                                                                                throw 42.a(v42);
                                                                                                            }
                                                                                                            v41 = var33_19;
                                                                                                        }
                                                                                                        v43 = v41[1];
                                                                                                        break block190;
                                                                                                    }
                                                                                                    v43 = 42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2147)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19307)) ^ var8_4));
                                                                                                }
                                                                                                var35_22 = v43;
                                                                                                var36_23 /* !! */  = 42.b("\u00e9", (int)0, (int)42.b("\u00e9", (int)(var1_3 - var34_21), (int)((int)var3_5 - 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19308)), (long)var8_4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19309)), (long)var8_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19310)), (long)var8_4);
                                                                                                var37_24 /* !! */  = 42.b("\u00e9", (int)0, (int)42.b("\u00e9", (int)(var7_2 - var35_22), (int)((int)var5_6 - 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19311)), (long)var8_4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19312)), (long)var8_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19313)), (long)var8_4);
                                                                                                var38_25 = var36_23 /* !! */ ;
                                                                                                var39_26 = var37_24 /* !! */ ;
                                                                                                var40_27 = var1_3 / 2;
                                                                                                var41_28 = var7_2 / 2;
                                                                                                try {
                                                                                                    block191: {
                                                                                                        v44 = var36_23 /* !! */ ;
                                                                                                        v45 /* !! */  = var34_21;
                                                                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19314)) <= var8_4) break block191;
                                                                                                        v46 = v44 + v45 /* !! */  / 2;
                                                                                                        v47 = var40_27;
                                                                                                        if (var30_17 == null) break block157;
                                                                                                        v46 = v46 - v47;
                                                                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19315)) < var8_4) ** GOTO lbl269
                                                                                                        v44 = 42.b("\u00e9", (int)v46, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19316)), (long)var8_4);
                                                                                                        v45 /* !! */  = 5;
                                                                                                    }
                                                                                                    if (v44 <= v45 /* !! */ ) {
                                                                                                    }
                                                                                                    ** GOTO lbl268
                                                                                                }
                                                                                                catch (2Q v48) {
                                                                                                    throw 42.a(v48);
                                                                                                }
                                                                                                v49 /* !! */  = var40_27;
                                                                                                v50 /* !! */  = var34_21;
                                                                                                if (var8_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19317))) break block161;
                                                                                                var36_23 /* !! */  = (CallSite)(v49 /* !! */  - v50 /* !! */  / 2);
                                                                                                try {
                                                                                                    try {
                                                                                                        42.b("\u00a5", (int)var40_27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19318)), (long)var8_4);
                                                                                                        if (var30_17 != null) break block158;
lbl268:
                                                                                                        // 2 sources

                                                                                                        v46 = var36_23 /* !! */ ;
lbl269:
                                                                                                        // 2 sources

                                                                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19319)) < var8_4 || var30_17 == null) break block159;
                                                                                                    }
                                                                                                    catch (2Q v51) {
                                                                                                        throw 42.a(v51);
                                                                                                    }
                                                                                                    v47 = 5;
                                                                                                }
                                                                                                catch (2Q v52) {
                                                                                                    throw 42.a(v52);
                                                                                                }
                                                                                            }
                                                                                            if (v46 > v47) ** GOTO lbl285
                                                                                            v53 = 0;
                                                                                            if (var8_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19320))) break block192;
                                                                                            var36_23 /* !! */  = (CallSite)v53;
                                                                                            try {
                                                                                                42.b("\u00a5", (int)42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2148)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19321)) ^ var8_4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19322)), (long)var8_4);
                                                                                                if (var30_17 != null) break block158;
lbl285:
                                                                                                // 2 sources

                                                                                                v46 = 42.b("\u00e9", (int)(var36_23 /* !! */  + var34_21 - var1_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19323)), (long)var8_4);
                                                                                            }
                                                                                            catch (2Q v54) {
                                                                                                throw 42.a(v54);
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            v55 = var30_17;
                                                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19324)) >= var8_4) {
                                                                                                if (v55 == null) break block160;
                                                                                                v50 /* !! */  = 5;
                                                                                                if (var8_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19325))) break block161;
                                                                                                if (v46 > v50 /* !! */ ) break block158;
                                                                                            }
                                                                                            ** GOTO lbl313
                                                                                        }
                                                                                        catch (2Q v56) {
                                                                                            throw 42.a(v56);
                                                                                        }
                                                                                        var36_23 /* !! */  = (CallSite)(var1_3 - var34_21);
                                                                                        42.b("\u00a5", (int)var1_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19326)), (long)var8_4);
                                                                                    }
                                                                                    v49 /* !! */  = (int)(var37_24 /* !! */  + var35_22 / 2);
                                                                                    v50 /* !! */  = var41_28;
                                                                                }
                                                                                v53 = v49 /* !! */  - v50 /* !! */ ;
                                                                            }
                                                                            v46 = 42.b("\u00e9", (int)v53, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19327)), (long)var8_4);
                                                                        }
                                                                        try {
                                                                            v55 = var30_17;
lbl313:
                                                                            // 2 sources

                                                                            if (var8_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19328))) ** GOTO lbl333
                                                                            if (v55 == null) break block162;
                                                                            if (v46 <= 5) {
                                                                            }
                                                                            ** GOTO lbl326
                                                                        }
                                                                        catch (2Q v57) {
                                                                            throw 42.a(v57);
                                                                        }
                                                                        var37_24 /* !! */  = (reference)(var41_28 - var35_22 / 2);
                                                                        try {
                                                                            v58 = var30_17;
                                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19329)) < var8_4) break block163;
                                                                            42.b("\u00a5", (int)var41_28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19330)), (long)var8_4);
                                                                            if (v58 != null) break block164;
lbl326:
                                                                            // 2 sources

                                                                            v46 = var37_24 /* !! */ ;
                                                                        }
                                                                        catch (2Q v59) {
                                                                            throw 42.a(v59);
                                                                        }
                                                                    }
                                                                    try {
                                                                        v55 = var30_17;
lbl333:
                                                                        // 2 sources

                                                                        if (v55 == null) break block165;
                                                                        v60 /* !! */  = 5;
                                                                        if (var8_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19331))) ** GOTO lbl352
                                                                        if (v46 <= v60 /* !! */ ) {
                                                                        }
                                                                        ** GOTO lbl348
                                                                    }
                                                                    catch (2Q v61) {
                                                                        throw 42.a(v61);
                                                                    }
                                                                    var37_24 /* !! */  = (reference)false;
                                                                    try {
                                                                        try {
                                                                            v58 = var30_17;
                                                                            if (var8_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19332))) break block163;
                                                                            42.b("\u00a5", (int)42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2149)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19333)) ^ var8_4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19334)), (long)var8_4);
                                                                            if (v58 != null) break block164;
lbl348:
                                                                            // 2 sources

                                                                            v62 /* !! */  = var37_24 /* !! */ ;
                                                                            if (var8_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19335))) break block166;
                                                                            v46 = v62 /* !! */  + var35_22;
                                                                            v60 /* !! */  = var7_2;
lbl352:
                                                                            // 2 sources

                                                                            if (var30_17 == null) break block167;
                                                                        }
                                                                        catch (2Q v63) {
                                                                            throw 42.a(v63);
                                                                        }
                                                                        v46 = 42.b("\u00e9", (int)(v46 - v60 /* !! */ ), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19336)), (long)var8_4);
                                                                    }
                                                                    catch (2Q v64) {
                                                                        throw 42.a(v64);
                                                                    }
                                                                }
                                                                try {
                                                                    v60 /* !! */  = 5;
                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19337)) < var8_4) break block167;
                                                                    if (v46 > v60 /* !! */ ) break block164;
                                                                    v46 = (reference)var7_2;
                                                                    v60 /* !! */  = (int)var35_22;
                                                                }
                                                                catch (2Q v65) {
                                                                    throw 42.a(v65);
                                                                }
                                                            }
                                                            var37_24 /* !! */  = v46 - v60 /* !! */ ;
                                                            v62 /* !! */  = (reference)var7_2;
                                                        }
                                                        42.b("\u00a5", (int)v62 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19338)), (long)var8_4);
                                                    }
                                                    v66 = new Object[1];
                                                    v58 = v66;
                                                    v66[0] = var23_14;
                                                }
                                                var42_29 = 42.b("\u00df", (Object)42.b("\u00e9", (Object)v58, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19339)), (long)var8_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19340)), (long)var8_4);
                                                while (42.b("\u00df", (Object)var42_29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19341)), (long)var8_4) != false) {
                                                    block194: {
                                                        block180: {
                                                            block179: {
                                                                block175: {
                                                                    block176: {
                                                                        block193: {
                                                                            block177: {
                                                                                block178: {
                                                                                    block172: {
                                                                                        block173: {
                                                                                            block174: {
                                                                                                block171: {
                                                                                                    block169: {
                                                                                                        var43_30 = (String)42.b("\u00df", (Object)var42_29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19342)), (long)var8_4);
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    if (var8_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19343))) break;
                                                                                                                    v67 = var43_30;
                                                                                                                    v68 = var30_17;
                                                                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19344)) > var8_4) {
                                                                                                                        if (v68 == null) break block168;
                                                                                                                        v68 = var30_17;
                                                                                                                    }
                                                                                                                    if (v68 == null) break block169;
                                                                                                                }
                                                                                                                catch (2Q v69) {
                                                                                                                    throw 42.a(v69);
                                                                                                                }
                                                                                                                if (42.b("\u00df", (Object)v67, (Object)42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19345)), (long)var8_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19346)), (long)var8_4) != false) {
                                                                                                                    continue;
                                                                                                                }
                                                                                                            }
                                                                                                            catch (2Q v70) {
                                                                                                                throw 42.a(v70);
                                                                                                            }
                                                                                                        }
                                                                                                        catch (2Q v71) {
                                                                                                            throw 42.a(v71);
                                                                                                        }
                                                                                                        v72 = 42.b("\u00df", (Object)var31_16, (Object)var43_30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19347)), (long)var8_4);
                                                                                                    }
                                                                                                    var44_31 = (int[])v72;
                                                                                                    var45_32 = (int[])42.b("\u00df", (Object)var32_18, (Object)var43_30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19348)), (long)var8_4);
                                                                                                    try {
                                                                                                        v73 = var44_31;
                                                                                                        if (var30_17 == null) break block171;
                                                                                                        if (v73 == null) continue;
                                                                                                    }
                                                                                                    catch (2Q v74) {
                                                                                                        throw 42.a(v74);
                                                                                                    }
                                                                                                    v73 = var45_32;
                                                                                                }
                                                                                                if (v73 == null) continue;
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            v75 /* !! */  = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19349)), (long)var8_4);
                                                                                                            if (var30_17 == null) break block172;
                                                                                                            if (v75 /* !! */  != 42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2150)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19350)) ^ var8_4))) break block173;
                                                                                                        }
                                                                                                        catch (2Q v76) {
                                                                                                            throw 42.a(v76);
                                                                                                        }
                                                                                                        v75 /* !! */  = var36_23 /* !! */ ;
                                                                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19351)) <= var8_4 || var30_17 == null) break block174;
                                                                                                    }
                                                                                                    catch (2Q v77) {
                                                                                                        throw 42.a(v77);
                                                                                                    }
                                                                                                    v75 /* !! */  = 42.b("\u00e9", (int)(v75 /* !! */  - var44_31[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19352)), (long)var8_4);
                                                                                                    if (var8_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19353))) break block174;
                                                                                                    if (v75 /* !! */  <= 5) {
                                                                                                    }
                                                                                                    ** GOTO lbl446
                                                                                                }
                                                                                                catch (2Q v78) {
                                                                                                    throw 42.a(v78);
                                                                                                }
                                                                                                v75 /* !! */  = (reference)var44_31[0];
                                                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19354)) < var8_4) break block174;
                                                                                                var36_23 /* !! */  = v75 /* !! */ ;
                                                                                                try {
                                                                                                    42.b("\u00a5", (int)var44_31[0], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19355)), (long)var8_4);
                                                                                                    if (var30_17 != null) break block173;
lbl446:
                                                                                                    // 2 sources

                                                                                                    v75 /* !! */  = 42.b("\u00e9", (int)(var36_23 /* !! */  + var34_21 - (var44_31[0] + var45_32[0])), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19356)), (long)var8_4);
                                                                                                }
                                                                                                catch (2Q v79) {
                                                                                                    throw 42.a(v79);
                                                                                                }
                                                                                            }
                                                                                            try {
                                                                                                v80 = var30_17;
                                                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19357)) > var8_4) {
                                                                                                    if (v80 == null) break block172;
                                                                                                    if (v75 /* !! */  > 5) break block173;
                                                                                                }
                                                                                                ** GOTO lbl469
                                                                                            }
                                                                                            catch (2Q v81) {
                                                                                                throw 42.a(v81);
                                                                                            }
                                                                                            var36_23 /* !! */  = (CallSite)(var44_31[0] + var45_32[0] - var34_21);
                                                                                            42.b("\u00a5", (int)(var44_31[0] + var45_32[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19358)), (long)var8_4);
                                                                                        }
                                                                                        v75 /* !! */  = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19359)), (long)var8_4);
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                v80 = var30_17;
lbl469:
                                                                                                // 2 sources

                                                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19360)) >= var8_4) {
                                                                                                    if (v80 == null) break block175;
                                                                                                    if (v75 /* !! */  != 42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2151)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19361)) ^ var8_4))) break block176;
                                                                                                }
                                                                                                ** GOTO lbl523
                                                                                            }
                                                                                            catch (2Q v82) {
                                                                                                throw 42.a(v82);
                                                                                            }
                                                                                            v83 /* !! */  = var37_24 /* !! */ ;
                                                                                            v84 = var44_31[1];
                                                                                            if (var8_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19362))) break block177;
                                                                                            v83 /* !! */  = v83 /* !! */  - v84;
                                                                                            if (var30_17 == null) break block178;
                                                                                        }
                                                                                        catch (2Q v85) {
                                                                                            throw 42.a(v85);
                                                                                        }
                                                                                        v75 /* !! */  = 42.b("\u00e9", (int)v83 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19363)), (long)var8_4);
                                                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19364)) < var8_4) ** GOTO lbl499
                                                                                        if (v75 /* !! */  <= 5) {
                                                                                        }
                                                                                        ** GOTO lbl498
                                                                                    }
                                                                                    catch (2Q v86) {
                                                                                        throw 42.a(v86);
                                                                                    }
                                                                                    v75 /* !! */  = (reference)var44_31[1];
                                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19365)) < var8_4) ** GOTO lbl499
                                                                                    var37_24 /* !! */  = v75 /* !! */ ;
                                                                                    try {
                                                                                        try {
                                                                                            42.b("\u00a5", (int)var44_31[1], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19366)), (long)var8_4);
                                                                                            if (var30_17 != null) break block176;
lbl498:
                                                                                            // 2 sources

                                                                                            v75 /* !! */  = var37_24 /* !! */  + var35_22;
lbl499:
                                                                                            // 3 sources

                                                                                            v87 /* !! */  = (CallSite)(var44_31[1] + var45_32[1]);
                                                                                            if (var30_17 == null) break block179;
                                                                                        }
                                                                                        catch (2Q v88) {
                                                                                            throw 42.a(v88);
                                                                                        }
                                                                                        v83 /* !! */  = 42.b("\u00e9", (int)(v75 /* !! */  - v87 /* !! */ ), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19367)), (long)var8_4);
                                                                                    }
                                                                                    catch (2Q v89) {
                                                                                        throw 42.a(v89);
                                                                                    }
                                                                                }
                                                                                v84 = 5;
                                                                            }
                                                                            if (var8_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19368))) break block193;
                                                                            if (v83 /* !! */  > v84) break block176;
                                                                            var37_24 /* !! */  = (reference)(var44_31[1] + var45_32[1] - var35_22);
                                                                            v83 /* !! */  = (reference)var44_31[1];
                                                                            v84 = var45_32[1];
                                                                        }
                                                                        42.b("\u00a5", (int)(v83 /* !! */  + v84), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19369)), (long)var8_4);
                                                                    }
                                                                    v75 /* !! */  = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19370)), (long)var8_4);
                                                                }
                                                                try {
                                                                    v80 = var30_17;
lbl523:
                                                                    // 2 sources

                                                                    if (v80 == null) break block180;
                                                                    v87 /* !! */  = 42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2152)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19371)) ^ var8_4));
                                                                }
                                                                catch (2Q v90) {
                                                                    throw 42.a(v90);
                                                                }
                                                            }
                                                            if (v75 /* !! */  == v87 /* !! */ ) break block194;
                                                            v75 /* !! */  = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19372)), (long)var8_4);
                                                        }
                                                        try {
                                                            if (v75 /* !! */  != 42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2153)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19373)) ^ var8_4))) {
                                                                break;
                                                            }
                                                        }
                                                        catch (2Q v91) {
                                                            throw 42.a(v91);
                                                        }
                                                    }
                                                    if (var30_17 != null) continue;
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            v92 /* !! */  = var36_23 /* !! */ ;
                                                            if (var30_17 == null) break block181;
                                                            if (v92 /* !! */  < 0) break block182;
                                                        }
                                                        catch (2Q v93) {
                                                            throw 42.a(v93);
                                                        }
                                                        v94 = var36_23 /* !! */ ;
                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19374)) < var8_4 || var30_17 == null) break block183;
                                                    }
                                                    catch (2Q v95) {
                                                        throw 42.a(v95);
                                                    }
                                                    if (v94 <= 42.b("\u00e9", (int)0, (int)(var1_3 - var34_21), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19375)), (long)var8_4)) break block184;
                                                }
                                                catch (2Q v96) {
                                                    throw 42.a(v96);
                                                }
                                            }
                                            var36_23 /* !! */  = var38_25;
                                            v92 /* !! */  = 42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2154)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19376)) ^ var8_4));
                                        }
                                        42.b("\u00a5", (int)v92 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19377)), (long)var8_4);
                                    }
                                    v94 = var37_24 /* !! */ ;
                                }
                                try {
                                    try {
                                        try {
                                            if (var30_17 == null) break block185;
                                            if (v94 < 0) break block186;
                                        }
                                        catch (2Q v97) {
                                            throw 42.a(v97);
                                        }
                                        v94 = var37_24 /* !! */ ;
                                        if (var30_17 == null) break block185;
                                    }
                                    catch (2Q v98) {
                                        throw 42.a(v98);
                                    }
                                    if (v94 <= 42.b("\u00e9", (int)0, (int)(var7_2 - var35_22), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19378)), (long)var8_4)) break block187;
                                }
                                catch (2Q v99) {
                                    throw 42.a(v99);
                                }
                            }
                            var37_24 /* !! */  = var39_26;
                            v94 = 42.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2155)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19379)) ^ var8_4));
                        }
                        42.b("\u00a5", (int)v94, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19380)), (long)var8_4);
                    }
                    v67 = 42.b("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19381)), (long)var8_4);
                }
                var27_33 = var37_24 /* !! */ ;
                var28_34 /* !! */  = var36_23 /* !! */ ;
                var29_35 = v67;
                v100 = new Object[4];
                v100[3] = (int)var27_33;
                v100[2] = (int)var28_34 /* !! */ ;
                v100[1] = var29_35;
                v100[0] = var19_12;
                42.b("\u00e9", (Object)v100, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19382)), (long)var8_4);
            }
            v33 /* !! */  = var2_1;
        }
        42.b("\u00a5", (boolean)v33 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19383)), (long)var8_4);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                42.a = dev.krypton.d.a(-963502264751885354L, -5484304942222268900L, MethodHandles.lookup().lookupClass()).a(165755689377273L);
                var11 = 42.a ^ 78706932355739L;
                42.e = new Object[98];
                42.f = new String[98];
                42.a();
                42.d = new HashMap<K, V>(13);
                var0_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var11 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var11 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var6_3 = new long[14];
                var3_4 = 0;
                var4_5 = "\u00fc\u00ac\u00b8\u0010\u00b2X\u00828Y\u00aa\u00ab\u009a_Q\u0091\u0083\u0095\u00e6\u00abg\u00fe\u008an\u00c5r\u00b4\u00c6l|\u00b4\u00ee\u00af\u008e\u00dfrk\u00cc3.*\u008b\u00e5\u0080\u00da]\u00b4i\u0014\u00b9\u00d6m\u00a3g\u00c8D\u000e\u008az4\u00e6'T\u00819\u00e6\u00a1b\u008e\u0095\u00d3\u00da~\u008f\u00f9\u00d0\u00bd\b\u009d\u00ca\u000b\u001d\u00cc\u00d5\b\u00e4\u00daUg\u00c52\u0082\u00d68'\u00c3\u00cb";
                var5_6 = "\u00fc\u00ac\u00b8\u0010\u00b2X\u00828Y\u00aa\u00ab\u009a_Q\u0091\u0083\u0095\u00e6\u00abg\u00fe\u008an\u00c5r\u00b4\u00c6l|\u00b4\u00ee\u00af\u008e\u00dfrk\u00cc3.*\u008b\u00e5\u0080\u00da]\u00b4i\u0014\u00b9\u00d6m\u00a3g\u00c8D\u000e\u008az4\u00e6'T\u00819\u00e6\u00a1b\u008e\u0095\u00d3\u00da~\u008f\u00f9\u00d0\u00bd\b\u009d\u00ca\u000b\u001d\u00cc\u00d5\b\u00e4\u00daUg\u00c52\u0082\u00d68'\u00c3\u00cb".length();
                var2_7 = 0;
                while (true) {
                    var7_8 = var4_5.substring(var2_7, var2_7 += 8).getBytes("ISO-8859-1");
                    v3 = var6_3;
                    v4 = var3_4++;
                    v5 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[2] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_7 < var5_6) ** continue;
                    var4_5 = "M9\u00d0\u009f\u00b7\u00d9`\u0085\u00d8\u0082D\u009bT\u00de\u008a\u0005";
                    var5_6 = "M9\u00d0\u009f\u00b7\u00d9`\u0085\u00d8\u0082D\u009bT\u00de\u008a\u0005".length();
                    var2_7 = 0;
                    while (true) {
                        var7_8 = var4_5.substring(var2_7, var2_7 += 8).getBytes("ISO-8859-1");
                        v3 = var6_3;
                        v4 = var3_4++;
                        v5 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[2] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_7 < var5_6) ** continue;
                    break block9;
                    break;
                }
            }
            var8_9 = v5;
            var10_10 = var0_1.doFinal(new byte[]{(byte)(var8_9 >>> 56), (byte)(var8_9 >>> 48), (byte)(var8_9 >>> 40), (byte)(var8_9 >>> 32), (byte)(var8_9 >>> 24), (byte)(var8_9 >>> 16), (byte)(var8_9 >>> 8), (byte)var8_9});
            v7 = ((long)var10_10[0] & 255L) << 56 | ((long)var10_10[1] & 255L) << 48 | ((long)var10_10[2] & 255L) << 40 | ((long)var10_10[3] & 255L) << 32 | ((long)var10_10[4] & 255L) << 24 | ((long)var10_10[5] & 255L) << 16 | ((long)var10_10[6] & 255L) << 8 | (long)var10_10[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl55:
                // 1 sources

                ** continue;
            }
        }
        42.b = var6_3;
        42.c = new Integer[14];
        42.1 = (int)42.a("z", (int)11367, (long)(var11 ^ 2247474938829975432L));
        42.3 = (int)42.a("z", (int)12603, (long)(var11 ^ 1879206755445682903L));
        42.b("\u00a5", (int)42.a("z", (int)17488, (long)(2902507816239450043L ^ var11)), (long)-132763367023179308L, (long)var11);
        42.b("\u00a5", (int)42.a("z", (int)17488, (long)(2902507816239450043L ^ var11)), (long)-127097820777369587L, (long)var11);
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19384))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2156));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10377)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10378)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10379), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2157))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2158))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2159))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 42.class, 2160));
            42.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 42.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10380)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10381)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10382)) + methodType.toString(), exception);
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
            case 0 -> 50;
            case 1 -> 46;
            case 2 -> 7;
            case 3 -> 13;
            case 4 -> 31;
            case 5 -> 22;
            case 6 -> 53;
            case 7 -> 52;
            case 8 -> 60;
            case 9 -> 19;
            case 10 -> 12;
            case 11 -> 28;
            case 12 -> 24;
            case 13 -> 29;
            case 14 -> 54;
            case 15 -> 2;
            case 16 -> 38;
            case 17 -> 35;
            case 18 -> 34;
            case 19 -> 18;
            case 20 -> 57;
            case 21 -> 32;
            case 22 -> 15;
            case 23 -> 62;
            case 24 -> 45;
            case 25 -> 16;
            case 26 -> 1;
            case 27 -> 61;
            case 28 -> 63;
            case 29 -> 3;
            case 30 -> 58;
            case 31 -> 51;
            case 32 -> 27;
            case 33 -> 21;
            case 34 -> 6;
            case 35 -> 33;
            case 36 -> 56;
            case 37 -> 5;
            case 38 -> 44;
            case 39 -> 42;
            case 40 -> 25;
            case 41 -> 59;
            case 42 -> 4;
            case 43 -> 49;
            case 44 -> 9;
            case 45 -> 10;
            case 46 -> 17;
            case 47 -> 20;
            case 48 -> 0;
            case 49 -> 48;
            case 50 -> 55;
            case 51 -> 11;
            case 52 -> 23;
            case 53 -> 8;
            case 54 -> 14;
            case 55 -> 39;
            case 56 -> 36;
            case 57 -> 47;
            case 58 -> 26;
            case 59 -> 43;
            case 60 -> 41;
            case 61 -> 40;
            case 62 -> 37;
            default -> 30;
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
        42.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10383);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10384);
        objectArray[2] = Boolean.TYPE;
        42.f[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10385);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10386);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10387);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10388);
        objectArray[6] = Integer.TYPE;
        42.f[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10389);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10390);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10391);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10392);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10393);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10394);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10395);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10396);
        objectArray[14] = Void.TYPE;
        42.f[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10397);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10398);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10399);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10400);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10401);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10402);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10403);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10404);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10405);
        objectArray[23] = Double.TYPE;
        42.f[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10406);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10407);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10408);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10409);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10410);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10411);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10412);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10413);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10414);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10415);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10416);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10417);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10418);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10419);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10420);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10421);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10422);
        objectArray[40] = Long.TYPE;
        42.f[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10423);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10424);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10425);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10426);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10427);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10428);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10429);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10430);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10431);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10432);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10433);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10434);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10435);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10436);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10437);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10438);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10439);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10440);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10441);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10442);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10443);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10444);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10445);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10446);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10447);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10448);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10449);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10450);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10451);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10452);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10453);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10454);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10455);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10456);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10457);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10458);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10459);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10460);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10461);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10462);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10463);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10464);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10465);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10466);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10467);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10468);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10469);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10470);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10471);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10472);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10473);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10474);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10475);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10476);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10477);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10478);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10479);
        Object[] objectArray2 = objectArray;
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10480);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 42.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                42.e[n] = clazz = Class.forName(f[n]);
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
        Field field = 42.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 42.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 42.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 42.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 42.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 42.a(clazz3, string2, clazz2)) != null) {
                    42.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 42.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        42.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10481))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 42.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19385), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10482)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 42.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 42.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 42.a(l, l2);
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
                clazz3 = 42.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 42.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 42.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        42.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10483))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 42.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19386), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 42.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        42.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10484))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 42.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 42.class, 19387), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10485)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10486));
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
            if (c == 'J' || c == '\u00cd' || c == '\u00f9' || c == '\u00a5') {
                field = 42.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'J' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 42.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00df' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00e9' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10487)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10488)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10489)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 42.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10490)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10491)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 42.class, 10492)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(42.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(42.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

