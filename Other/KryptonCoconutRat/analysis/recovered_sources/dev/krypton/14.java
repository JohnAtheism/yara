/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0M;
import dev.krypton.2A;
import dev.krypton.2O;
import dev.krypton.45;
import dev.krypton.4g;
import dev.krypton.4p;
import dev.krypton.7R;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
public class 14 {
    public static final String[] 6;
    public static final List 9;
    private static final Map 7;
    public static String 5;
    public static 4p 0;
    public static 7R 4;
    private static boolean 3;
    private static String 2;
    private static long 8;
    private static String 1;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String rQyOsMDhvT = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 14() {
    }

    public static void 4(Object[] objectArray) {
        Object object;
        long l;
        long l2;
        block2: {
            block3: {
                l2 = (Long)objectArray[0];
                l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2104))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2105));
                String string = 14.0();
                try {
                    object = 14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2106)), (long)l2);
                    if (string != null) break block2;
                    if (object == false) break block3;
                }
                catch (RuntimeException runtimeException) {
                    throw 14.a(runtimeException);
                }
                return;
            }
            object = true;
        }
        14.b("w", (boolean)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2107)), (long)l2);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        14.b("\u00e2", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2108)), (long)l2);
    }

    /*
     * Unable to fully structure code
     */
    public static void 0(Object[] var0) {
        block23: {
            block22: {
                block21: {
                    block18: {
                        block19: {
                            block20: {
                                block14: {
                                    var1_1 = (Long)var0[0];
                                    v0 = var1_1 = 14.a ^ var1_1;
                                    var3_2 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2109))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2110));
                                    v1 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2111))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2112));
                                    var5_3 = (int)(v1 >>> 32);
                                    var6_4 = (int)(v1 << 32 >>> 48);
                                    var7_5 = (int)(v1 << 48 >>> 48);
                                    var8_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2113))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2114));
                                    14.b("G", (Object)14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2115)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2116)), (long)var1_1);
                                    v2 = 14.0();
                                    14.b("G", (Object)14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2117)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2118)), (long)var1_1);
                                    var11_7 = 14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2119)), (long)var1_1);
                                    var12_8 = ((CallSite)var11_7).length;
                                    var13_9 = 0;
                                    var10_10 = v2;
                                    while (var13_9 < var12_8) {
                                        block15: {
                                            block16: {
                                                block17: {
                                                    v3 = var11_7[var13_9];
                                                    if (var1_1 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2120))) break block14;
                                                    v3 = var14_11 = v3;
                                                    if (var10_10 != null) break block14;
                                                    v4 = new Object[2];
                                                    v4[1] = var3_2;
                                                    v4[0] = v3;
                                                    var15_12 = 14.b("\u00e2", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2121)), (long)var1_1);
                                                    try {
                                                        try {
                                                            v5 = var10_10;
                                                            if (var1_1 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2122))) break block15;
                                                            if (v5 != null) break block16;
                                                            if (var15_12 == null) break block17;
                                                        }
                                                        catch (RuntimeException v6) {
                                                            throw 14.a(v6);
                                                        }
                                                        14.b("G", (Object)14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2123)), (long)var1_1), (Object)var14_11, (Object)new 4g((2O)var15_12, (String)var14_11), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2124)), (long)var1_1);
                                                        v7 = new Object[5];
                                                        v7[4] = (int)((char)var7_5);
                                                        v7[3] = var14_11;
                                                        v7[2] = (int)((char)var6_4);
                                                        v7[1] = 14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2125)), (long)var1_1);
                                                        v7[0] = var5_3;
                                                        14.b("\u00e2", (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2126)), (long)var1_1);
                                                    }
                                                    catch (RuntimeException v8) {
                                                        throw 14.a(v8);
                                                    }
                                                }
                                                ++var13_9;
                                            }
                                            v5 = var10_10;
                                        }
                                        if (v5 == null) continue;
                                    }
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2127)) <= var1_1) ** GOTO lbl86
                                    v3 = 14.b("G", (Object)14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2128)), (long)var1_1), (Object)14.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 14.class, 282)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2129)) ^ var1_1)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2130)), (long)var1_1);
                                }
                                try {
                                    try {
                                        v9 = (4p)v3;
                                        if (var1_1 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2131))) {
                                            if (var10_10 != null) break block18;
                                            14.b("w", (4p)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2132)), (long)var1_1);
                                            v10 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2133);
                                            if (var1_1 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2134))) break block19;
                                            v9 = 14.b("i", (long)v10, (long)var1_1);
                                        }
                                        if (v9 != null) break block20;
                                    }
                                    catch (RuntimeException v11) {
                                        throw 14.a(v11);
                                    }
                                    v12 =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1769);
                                    break block21;
                                }
                                catch (RuntimeException v13) {
                                    throw 14.a(v13);
                                }
                            }
                            v10 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2135);
                        }
                        v14 = 14.b("i", (long)v10, (long)var1_1);
                    }
                    v12 = 14.b("G", (Object)14.b("\u00f8", (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2136)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2137)), (long)var1_1);
                }
                try {
                    try {
                        14.b("w", (String)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2138)), (long)var1_1);
lbl86:
                        // 2 sources

                        v15 = 14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2139)), (long)var1_1);
                        if (var10_10 != null) break block22;
                        if (v15 == null) break block23;
                    }
                    catch (RuntimeException v16) {
                        throw 14.a(v16);
                    }
                    v15 = 14.b("G", (Object)14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2140)), (long)var1_1), (Object)14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2141)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2142)), (long)var1_1);
                }
                catch (RuntimeException v17) {
                    throw 14.a(v17);
                }
            }
            v18 = new Object[2];
            v18[1] = var8_6;
            v18[0] = (4p)v15;
            14.b("\u00e2", (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2143)), (long)var1_1);
        }
    }

    /*
     * Unable to fully structure code
     */
    public static void 8(Object[] var0) {
        block24: {
            block22: {
                block23: {
                    block20: {
                        block21: {
                            block18: {
                                block19: {
                                    var1_1 = (String)var0[1];
                                    var2_2 = (Long)var0[0];
                                    v0 = var2_2 = 14.a ^ var2_2;
                                    var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2144))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2145));
                                    var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2146))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2147));
                                    var8_5 = 14.0();
                                    try {
                                        try {
                                            v1 = 14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2148)), (long)var2_2);
                                            if (var8_5 != null) break block18;
                                            if (14.b("\u00e2", (Object)v1, (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2149)), (long)var2_2) == false) break block19;
                                        }
                                        catch (RuntimeException v2) {
                                            throw 14.a(v2);
                                        }
                                        return;
                                    }
                                    catch (RuntimeException v3) {
                                        throw 14.a(v3);
                                    }
                                }
                                v1 = var1_1;
                            }
                            try {
                                try {
                                    v4 = var8_5;
                                    if (var2_2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2150))) {
                                        if (v4 != null) break block20;
                                        14.b("w", (String)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2151)), (long)var2_2);
                                        14.b("w", (long)(14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2152)), (long)var2_2) + 1L), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2153)), (long)var2_2);
                                        if (14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2154)), (long)var2_2) != false) break block21;
                                    }
                                    ** GOTO lbl45
                                }
                                catch (RuntimeException v5) {
                                    throw 14.a(v5);
                                }
                                return;
                            }
                            catch (RuntimeException v6) {
                                throw 14.a(v6);
                            }
                        }
                        v1 = var1_1;
                    }
                    try {
                        try {
                            try {
                                v4 = var8_5;
lbl45:
                                // 2 sources

                                if (v4 != null) break block22;
                                if (v1 == null) {
                                }
                                ** GOTO lbl69
                            }
                            catch (RuntimeException v7) {
                                throw 14.a(v7);
                            }
                            if (14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2155)), (long)var2_2) == null) break block23;
                        }
                        catch (RuntimeException v8) {
                            throw 14.a(v8);
                        }
                        v9 = 14.b("\u00e2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2156)), (long)var2_2);
                        v10 = 14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2157)), (long)var2_2);
                        14.b("\u00e2", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2158)), (long)var2_2);
                        14.b("G", (Object)v9, (Object)(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, 1(long ), ()V)((7R)v10, (long)var4_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2159)), (long)var2_2);
                    }
                    catch (RuntimeException v11) {
                        throw 14.a(v11);
                    }
                }
                try {
                    14.b("w", null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2160)), (long)var2_2);
                    v1 = var8_5;
                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2161)) <= var2_2) break block22;
                    if (v1 == null) break block24;
lbl69:
                    // 2 sources

                    v1 = 14.b("G", (Object)14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2162)), (long)var2_2), (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2163)), (long)var2_2);
                }
                catch (RuntimeException v12) {
                    throw 14.a(v12);
                }
            }
            v13 = new Object[2];
            v13[1] = var6_4;
            v13[0] = (4p)v1;
            14.b("\u00e2", (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2164)), (long)var2_2);
        }
    }

    public static long 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (long)14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2165)), (long)l);
    }

    public static boolean 2(Object[] objectArray) {
        Object object;
        block16: {
            block14: {
                0M m;
                4p p;
                String string;
                long l;
                block15: {
                    Object object2;
                    0M m2;
                    block12: {
                        block13: {
                            l = (Long)objectArray[0];
                            m2 = (0M)objectArray[1];
                            l = a ^ l;
                            string = 14.0();
                            try {
                                try {
                                    object2 = m2;
                                    if (string != null) break block12;
                                    if (!(object2 instanceof 45)) break block13;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw 14.a(runtimeException);
                                }
                                return true;
                            }
                            catch (RuntimeException runtimeException) {
                                throw 14.a(runtimeException);
                            }
                        }
                        object2 = 14.b("G", (Object)14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2166)), (long)l), (Object)14.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 14.class, 283)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2167)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2168)), (long)l);
                    }
                    p = (4p)object2;
                    try {
                        try {
                            try {
                                if (p == null) break block14;
                                m = m2;
                                if (string != null) break block15;
                            }
                            catch (RuntimeException runtimeException) {
                                throw 14.a(runtimeException);
                            }
                            if (!(m instanceof 7R)) break block14;
                        }
                        catch (RuntimeException runtimeException) {
                            throw 14.a(runtimeException);
                        }
                        m = m2;
                    }
                    catch (RuntimeException runtimeException) {
                        throw 14.a(runtimeException);
                    }
                }
                7R r2 = (7R)m;
                try {
                    object = 14.b("G", (Object)p, (Object)14.b("\u00f8", (Object)r2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2169)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2170)), (long)l);
                    if (string != null) break block16;
                    if (!object) break block14;
                }
                catch (RuntimeException runtimeException) {
                    throw 14.a(runtimeException);
                }
                object = 1;
                break block16;
            }
            object = false;
        }
        return object;
    }

    public static 0M 4(Object[] objectArray) {
        CallSite callSite;
        long l = (Long)objectArray[0];
        l = a ^ l;
        try {
            callSite = 14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2171)), (long)l) == null ? 14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2172)), (long)l) : 14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2173)), (long)l);
        }
        catch (RuntimeException runtimeException) {
            throw 14.a(runtimeException);
        }
        return callSite;
    }

    /*
     * Unable to fully structure code
     */
    public static void 2(Object[] var0) {
        block19: {
            block17: {
                block21: {
                    block20: {
                        var1_1 = (Long)var0[1];
                        var3_2 = (4p)var0[0];
                        v0 = var1_1 = 14.a ^ var1_1;
                        var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2174))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2175));
                        var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2176))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2177));
                        var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2178))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2179));
                        var10_6 = 14.0();
                        try {
                            if (var3_2 == null) {
                                return;
                            }
                        }
                        catch (RuntimeException v1) {
                            throw 14.a(v1);
                        }
                        v2 = 14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2180)), (long)var1_1);
                        if (var10_6 != null) ** GOTO lbl44
                        if (v2 == null) break block17;
                        break block20;
                        catch (RuntimeException v3) {
                            throw 14.a(v3);
                        }
                    }
                    v2 = 14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2181)), (long)var1_1);
                    if (var10_6 != null) ** GOTO lbl44
                    break block21;
                    catch (RuntimeException v4) {
                        throw 14.a(v4);
                    }
                }
                try {
                    block22: {
                        if (14.b("G", (Object)14.b("\u00f8", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2182)), (long)var1_1), (Object)var3_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2183)), (long)var1_1) == false) break block17;
                        break block22;
                        catch (RuntimeException v5) {
                            throw 14.a(v5);
                        }
                    }
                    return;
                }
                catch (RuntimeException v6) {
                    throw 14.a(v6);
                }
            }
            try {
                block18: {
                    v2 = new 7R(var4_3, var3_2);
lbl44:
                    // 3 sources

                    var11_7 = v2;
                    v7 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2184);
                    var12_9 = 14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2185)), (long)var1_1);
                    14.b("w", (7R)var11_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2186)), (long)var1_1);
                    cfr_temp_0 = v7 - var1_1;
                    v8 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                    14.b("w", (long)(14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2187)), (long)var1_1) + 1L), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2188)), (long)var1_1);
                    var13_10 = 14.b("\u00e2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2189)), (long)var1_1);
                    if (v8 <= 0) ** GOTO lbl60
                    v9 = var13_10;
                    v10 = var11_7;
                    if (var10_6 != null) break block18;
                    try {
                        block23: {
                            14.b("G", (Object)v9, (Object)(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, 7(long dev.krypton.7R ), ()V)((long)var6_4, (7R)v10), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2190)), (long)var1_1);
lbl60:
                            // 2 sources

                            if (var12_9 == null) break block19;
                            break block23;
                            catch (RuntimeException v11) {
                                throw 14.a(v11);
                            }
                        }
                        v9 = var13_10;
                        v12 = var12_9;
                        v10 = v12;
                        14.b("\u00e2", (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2191)), (long)var1_1);
                    }
                    catch (RuntimeException v13) {
                        throw 14.a(v13);
                    }
                }
                14.b("G", (Object)v9, (Object)(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, 1(long ), ()V)((7R)v10, (long)var8_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2192)), (long)var1_1);
            }
            catch (RuntimeException var11_8) {
                14.b("G", (Object)14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2193)), (long)var1_1), (Object)14.b("G", (Object)14.b("G", (Object)14.b("G", (Object)new StringBuilder(), (Object)14.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 14.class, 284)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2194)) ^ var1_1)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2195)), (long)var1_1), (Object)14.b("G", (Object)var11_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2196)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2197)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2198)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2199)), (long)var1_1);
            }
        }
    }

    public static 2A 8(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2200))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2201));
        String string = 14.0();
        CallSite callSite = 14.b("G", (Object)14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2202)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2203)), (long)l);
        while (14.b("G", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2204)), (long)l) != false) {
            Object object;
            block6: {
                block7: {
                    2A a2;
                    block5: {
                        2A a3 = (2A)((Object)14.b("G", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2205)), (long)l));
                        try {
                            try {
                                a2 = a3;
                                if (string != null) break block5;
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l2;
                                object = 14.b("G", (Object)a2, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2206)), (long)l);
                                if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2207))) break block6;
                                if (14.b("G", (Object)object, (Object)((String)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2208)), (long)l) == false) break block7;
                            }
                            catch (RuntimeException runtimeException) {
                                throw 14.a(runtimeException);
                            }
                            a2 = a3;
                        }
                        catch (RuntimeException runtimeException) {
                            throw 14.a(runtimeException);
                        }
                    }
                    return a2;
                }
                object = string;
            }
            if (object == null) continue;
        }
        return null;
    }

    public static void 7(Object[] objectArray) {
        long l;
        block3: {
            CallSite callSite;
            long l2;
            block2: {
                l = (Long)objectArray[0];
                l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2209))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2210));
                String string = 14.0();
                try {
                    callSite = 14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2211)), (long)l);
                    if (string != null) break block2;
                    if (callSite == null) break block3;
                }
                catch (RuntimeException runtimeException) {
                    throw 14.a(runtimeException);
                }
                callSite = 14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2212)), (long)l);
            }
            14.b("G", (Object)callSite, (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2213)), (long)l);
        }
        14.b("w", null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2214)), (long)l);
    }

    private static void 7(long l, 7R r2) {
        block5: {
            Object object;
            long l2;
            block4: {
                l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2215))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2216));
                String string = 14.0();
                try {
                    try {
                        object = 14.b("i", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2217)), (long)l);
                        if (string != null) break block4;
                        if (object != r2) break block5;
                    }
                    catch (RuntimeException runtimeException) {
                        throw 14.a(runtimeException);
                    }
                    object = r2;
                }
                catch (RuntimeException runtimeException) {
                    throw 14.a(runtimeException);
                }
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            14.b("G", (Object)object, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2218)), (long)l);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                14.a = dev.krypton.d.a(-3798416256987054719L, -5007692478664531627L, MethodHandles.lookup().lookupClass()).a(115556985461122L);
                var9 = 14.a ^ 91411850752759L;
                14.e = new Object[67];
                14.f = new String[67];
                14.a();
                14.d = new HashMap<K, V>(13);
                14.4(null);
                var0_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[7];
                var5_4 = 0;
                var4_5 = "\u0096V\u0098\u00be@\u008e\u0088Y\u00ae\u0085w\u007f\u0084\\NPH\u00eb\u00c0\u001e\u00fb\u00c7J3<n\u009f\u00950\u00a6\u009a\u00b5\u0085E\u00bf'DaS\u00ec\u0005$a\u0094\u00ab\u008e\u001f`\u00f2\t\u008beT\u0007\u0084\u0011-C\u0014\rb\u000b\u00e5\u00af\u00ec\u0002\u001eu\u00cb\u007f\u00dd\u00c0\u009brk\u00bb\t\u001b\u001a4\u0092\u00c8oSq\u001ag\u001f\u00f1\u00ecU!\u0085|,\"Um>\u00e4\u00ce\u00fa\u009d5M\u00a3 \u0015\u0019\u00a0\u00a13\u0010\u009a\"@\r\u00ceT>\u00aa\u00c4D4\u00a0gr\u00bd\u00f8\u0010j+B\u00c033#;\u00d0\u00c4:\u00d02)NF\u0010|\u00d3\u00b3\u00cf\u00d2J\u00f9\u000e5swY=\u0098\u00e8\u00c2\u0010\u00a9()t6\u00e0\u00f1s \u008b\u0016\u000b|\u00dd\u00ca\r";
                var6_6 = "\u0096V\u0098\u00be@\u008e\u0088Y\u00ae\u0085w\u007f\u0084\\NPH\u00eb\u00c0\u001e\u00fb\u00c7J3<n\u009f\u00950\u00a6\u009a\u00b5\u0085E\u00bf'DaS\u00ec\u0005$a\u0094\u00ab\u008e\u001f`\u00f2\t\u008beT\u0007\u0084\u0011-C\u0014\rb\u000b\u00e5\u00af\u00ec\u0002\u001eu\u00cb\u007f\u00dd\u00c0\u009brk\u00bb\t\u001b\u001a4\u0092\u00c8oSq\u001ag\u001f\u00f1\u00ecU!\u0085|,\"Um>\u00e4\u00ce\u00fa\u009d5M\u00a3 \u0015\u0019\u00a0\u00a13\u0010\u009a\"@\r\u00ceT>\u00aa\u00c4D4\u00a0gr\u00bd\u00f8\u0010j+B\u00c033#;\u00d0\u00c4:\u00d02)NF\u0010|\u00d3\u00b3\u00cf\u00d2J\u00f9\u000e5swY=\u0098\u00e8\u00c2\u0010\u00a9()t6\u00e0\u00f1s \u008b\u0016\u000b|\u00dd\u00ca\r".length();
                var3_7 = 112;
                var2_8 = -1;
lbl24:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = 14.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "D\u00eb\\I\u001b\u000f\u009a\u00e8\u00d5\u009a\u00a0\u00a9\u00d7OG\u00e7 \u00f4\u009e\u0087W\u00a3\u00f8\u009e\u0013\u00bd\u009f.\u00b7\u0088\u00ac\u00ed\u0087\u00b5d^he\u0091%l\u00ef\u0000 \nE\u0090@\u00a4";
                    var6_6 = "D\u00eb\\I\u001b\u000f\u009a\u00e8\u00d5\u009a\u00a0\u00a9\u00d7OG\u00e7 \u00f4\u009e\u0087W\u00a3\u00f8\u009e\u0013\u00bd\u009f.\u00b7\u0088\u00ac\u00ed\u0087\u00b5d^he\u0091%l\u00ef\u0000 \nE\u0090@\u00a4".length();
                    var3_7 = 16;
                    var2_8 = -1;
lbl38:
                    // 2 sources

                    while (true) {
                        v6 = ++var2_8;
                        v4 = var4_5.substring(v6, v6 + var3_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl43:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = 14.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl55:
                // 1 sources

                ** continue;
            }
        }
        14.b = var7_3;
        14.c = new String[7];
        14.6 = new String[]{14.a("u", (int)24753, (long)(9151788315313299741L ^ var9)), 14.a("u", (int)6517, (long)(262938892174956760L ^ var9)), 14.a("u", (int)5000, (long)(6732945858685080103L ^ var9)), 14.a("u", (int)7871, (long)(5350829890719719188L ^ var9)), 14.a("u", (int)19389, (long)(3150627431210797591L ^ var9))};
        14.9 = new ArrayList<E>();
        14.7 = new HashMap<K, V>();
    }

    public static void 4(String string) {
        1 = string;
    }

    public static String 0() {
        return 1;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 14.class, 285)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2219))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 14.class, 286));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1770)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1771)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1772), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1773));
            14.c[n2] = 14.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 14.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1774)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1775)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1776)) + methodType.toString(), exception);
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
            case 0 -> 30;
            case 1 -> 57;
            case 2 -> 37;
            case 3 -> 59;
            case 4 -> 28;
            case 5 -> 5;
            case 6 -> 46;
            case 7 -> 16;
            case 8 -> 2;
            case 9 -> 19;
            case 10 -> 26;
            case 11 -> 14;
            case 12 -> 8;
            case 13 -> 13;
            case 14 -> 9;
            case 15 -> 60;
            case 16 -> 51;
            case 17 -> 58;
            case 18 -> 53;
            case 19 -> 4;
            case 20 -> 23;
            case 21 -> 44;
            case 22 -> 20;
            case 23 -> 10;
            case 24 -> 12;
            case 25 -> 42;
            case 26 -> 43;
            case 27 -> 11;
            case 28 -> 41;
            case 29 -> 22;
            case 30 -> 52;
            case 31 -> 61;
            case 32 -> 3;
            case 33 -> 38;
            case 34 -> 45;
            case 35 -> 56;
            case 36 -> 35;
            case 37 -> 40;
            case 38 -> 33;
            case 39 -> 0;
            case 40 -> 31;
            case 41 -> 18;
            case 42 -> 39;
            case 43 -> 63;
            case 44 -> 36;
            case 45 -> 32;
            case 46 -> 15;
            case 47 -> 55;
            case 48 -> 54;
            case 49 -> 48;
            case 50 -> 25;
            case 51 -> 21;
            case 52 -> 34;
            case 53 -> 6;
            case 54 -> 17;
            case 55 -> 24;
            case 56 -> 62;
            case 57 -> 7;
            case 58 -> 1;
            case 59 -> 49;
            case 60 -> 50;
            case 61 -> 29;
            case 62 -> 27;
            default -> 47;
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
        14.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1777);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1778);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1779);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1780);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1781);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1782);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1783);
        objectArray[7] = Void.TYPE;
        14.f[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1784);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1785);
        objectArray[9] = Long.TYPE;
        14.f[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1786);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1787);
        objectArray[11] = Boolean.TYPE;
        14.f[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1788);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1789);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1790);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1791);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1792);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1793);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1794);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1795);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1796);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1797);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1798);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1799);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1800);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1801);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1802);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1803);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1804);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1805);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1806);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1807);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1808);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1809);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1810);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1811);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1812);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1813);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1814);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1815);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1816);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1817);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1818);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1819);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1820);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1821);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1822);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1823);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1824);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1825);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1826);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1827);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1828);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1829);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1830);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1831);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1832);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1833);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1834);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1835);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1836);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1837);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1838);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1839);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1840);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1841);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1842);
        Object[] objectArray2 = objectArray;
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1843);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 14.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                14.e[n] = clazz = Class.forName(f[n]);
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
        Field field = 14.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 14.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 14.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 14.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 14.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 14.a(clazz3, string2, clazz2)) != null) {
                    14.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 14.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        14.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1844))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 14.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2220), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1845)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 14.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 14.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 14.a(l, l2);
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
                clazz3 = 14.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 14.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 14.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        14.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1846))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 14.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2221), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 14.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        14.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1847))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 14.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 14.class, 2222), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1848)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1849));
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
            if (c == '\u00f8' || c == '\u00cb' || c == 'i' || c == 'w') {
                field = 14.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f8' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cb' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 14.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'G' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00e2' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1850)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1851)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1852)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 14.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1853)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1854)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 14.class, 1855)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(14.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(14.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

