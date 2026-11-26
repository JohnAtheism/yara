/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.2Q;
import dev.krypton.39;
import dev.krypton.6Z;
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
import net.minecraft.class_2680;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 1a {
    private static final int 9;
    private static final int 7;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String RfgkRkNVJl = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 1a() {
    }

    public static boolean 9(Object[] objectArray) {
        Object object;
        block6: {
            block8: {
                block7: {
                    class_2680 class_26802 = (class_2680)objectArray[0];
                    long l = (Long)objectArray[1];
                    long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3273))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3274));
                    String[] stringArray = 39.3();
                    try {
                        try {
                            try {
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = l2;
                                objectArray2[0] = class_26802;
                                object = 1a.b("\u00a5", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3275)), (long)l);
                                if (stringArray == null) break block6;
                                if (object != false) break block7;
                            }
                            catch (2Q q) {
                                throw 1a.a(q);
                            }
                            object = 1a.b("\u00f1", (Object)class_26802, (Object)1a.b("\u00d5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3276)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3277)), (long)l);
                            if (stringArray == null) break block6;
                        }
                        catch (2Q q) {
                            throw 1a.a(q);
                        }
                        if (object == false) break block8;
                    }
                    catch (2Q q) {
                        throw 1a.a(q);
                    }
                }
                object = true;
                break block6;
            }
            object = false;
        }
        return (boolean)object;
    }

    public static boolean 2(Object[] objectArray) {
        Object object;
        block6: {
            block8: {
                block7: {
                    class_2680 class_26802 = (class_2680)objectArray[0];
                    long l = (Long)objectArray[1];
                    l = a ^ l;
                    String[] stringArray = 39.3();
                    try {
                        try {
                            try {
                                object = 1a.b("\u00f1", (Object)class_26802, (Object)1a.b("\u00d5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3278)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3279)), (long)l);
                                if (stringArray == null) break block6;
                                if (object != false) break block7;
                            }
                            catch (2Q q) {
                                throw 1a.a(q);
                            }
                            object = 1a.b("\u00f1", (Object)class_26802, (Object)1a.b("\u00d5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3280)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3281)), (long)l);
                            if (stringArray == null) break block6;
                        }
                        catch (2Q q) {
                            throw 1a.a(q);
                        }
                        if (object == false) break block8;
                    }
                    catch (2Q q) {
                        throw 1a.a(q);
                    }
                }
                object = true;
                break block6;
            }
            object = false;
        }
        return (boolean)object;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static boolean 3(Object[] var0) {
        block24: {
            block25: {
                block22: {
                    block23: {
                        block20: {
                            block21: {
                                block18: {
                                    block19: {
                                        var7_1 = (class_2680)var0[5];
                                        var5_2 = (6Z)var0[0];
                                        var1_3 = (Long)var0[2];
                                        var4_4 = (Integer)var0[1];
                                        var6_5 = (Integer)var0[4];
                                        var3_6 = (Integer)var0[3];
                                        v0 = var1_3 = 1a.a ^ var1_3;
                                        var8_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3282))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3283));
                                        var10_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3284))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3285));
                                        var12_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3286))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3287));
                                        var14_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3288))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3289));
                                        var16_11 = 39.3();
                                        v1 = new Object[4];
                                        v1[3] = var6_5;
                                        v1[2] = var8_7;
                                        v1[1] = var3_6 + 1;
                                        v1[0] = var4_4;
                                        var17_12 = 1a.b("\u00f1", (Object)var5_2, (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3290)), (long)var1_3);
                                        try {
                                            try {
                                                v2 /* !! */  = var7_1;
                                                if (var16_11 == null) break block18;
                                                v3 = new Object[2];
                                                v3[1] = var12_9;
                                                v3[0] = v2 /* !! */ ;
                                                if (1a.b("\u00a5", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3291)), (long)var1_3) == false) break block19;
                                            }
                                            catch (2Q v4) {
                                                throw 1a.a(v4);
                                            }
                                            v5 = new Object[2];
                                            v5[1] = var14_10;
                                            v5[0] = var17_12;
                                            return (boolean)1a.b("\u00a5", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3292)), (long)var1_3);
                                        }
                                        catch (2Q v6) {
                                            throw 1a.a(v6);
                                        }
                                    }
                                    v2 /* !! */  = var7_1;
                                }
                                try {
                                    try {
                                        v7 = var16_11;
                                        if (var1_3 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3293))) {
                                            if (v7 == null) break block20;
                                            if (1a.b("\u00f1", (Object)v2 /* !! */ , (Object)1a.b("\u00d5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3294)), (long)var1_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3295)), (long)var1_3) != false) break block21;
                                        }
                                        ** GOTO lbl63
                                    }
                                    catch (2Q v8) {
                                        throw 1a.a(v8);
                                    }
                                    return false;
                                }
                                catch (2Q v9) {
                                    throw 1a.a(v9);
                                }
                            }
                            v2 /* !! */  = var17_12;
                        }
                        try {
                            try {
                                v7 = var16_11;
lbl63:
                                // 2 sources

                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3296)) >= var1_3) {
                                    if (v7 == null) break block22;
                                    v10 = new Object[2];
                                    v7 = v10;
                                    v10[1] = var14_10;
                                }
                                v7[0] = v2 /* !! */ ;
                                if (1a.b("\u00a5", (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3297)), (long)var1_3) == false) break block23;
                            }
                            catch (2Q v11) {
                                throw 1a.a(v11);
                            }
                            return false;
                        }
                        catch (2Q v12) {
                            throw 1a.a(v12);
                        }
                    }
                    v2 /* !! */  = var17_12;
                }
                try {
                    try {
                        v13 = 1a.b("\u00f1", (Object)1a.b("\u00f1", (Object)v2 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3298)), (long)var1_3), (Object)1a.b("\u00d5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3299)), (long)var1_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3300)), (long)var1_3);
                        if (var16_11 == null) break block24;
                        if (v13 == false) break block25;
                    }
                    catch (2Q v14) {
                        throw 1a.a(v14);
                    }
                    return false;
                }
                catch (2Q v15) {
                    throw 1a.a(v15);
                }
            }
            v16 = new Object[5];
            v16[4] = var6_5;
            v16[3] = var3_6;
            v16[2] = var4_4;
            v16[1] = var10_8;
            v16[0] = var5_2;
            v13 = 1a.b("\u00a5", (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3301)), (long)var1_3);
        }
        return (boolean)v13;
    }

    public static boolean 8(Object[] objectArray) {
        Object object;
        block20: {
            block21: {
                Object object2;
                String[] stringArray;
                long l;
                class_2680 class_26802;
                block18: {
                    block19: {
                        block16: {
                            block17: {
                                class_26802 = (class_2680)objectArray[0];
                                l = (Long)objectArray[1];
                                l = a ^ l;
                                stringArray = 39.3();
                                try {
                                    try {
                                        try {
                                            try {
                                                object2 = class_26802;
                                                if (stringArray == null) break block16;
                                                if (1a.b("\u00f1", (Object)object2, (Object)1a.b("\u00d5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3302)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3303)), (long)l) == false) break block17;
                                            }
                                            catch (2Q q) {
                                                throw 1a.a(q);
                                            }
                                            object2 = class_26802;
                                            if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3304)) || stringArray == null) break block16;
                                        }
                                        catch (2Q q) {
                                            throw 1a.a(q);
                                        }
                                        if (1a.b("\u00f1", (Object)((Integer)((Object)1a.b("\u00f1", (Object)object2, (Object)1a.b("\u00d5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3305)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3306)), (long)l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3307)), (long)l) != true) break block17;
                                    }
                                    catch (2Q q) {
                                        throw 1a.a(q);
                                    }
                                    return false;
                                }
                                catch (2Q q) {
                                    throw 1a.a(q);
                                }
                            }
                            object2 = class_26802;
                        }
                        try {
                            try {
                                if (stringArray == null) break block18;
                                if (1a.b("\u00f1", (Object)1a.b("\u00f1", (Object)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3308)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3309)), (long)l) != 1a.a("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1a.class, 397)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3310)) ^ l))) break block19;
                            }
                            catch (2Q q) {
                                throw 1a.a(q);
                            }
                            return true;
                        }
                        catch (2Q q) {
                            throw 1a.a(q);
                        }
                    }
                    object2 = 1a.b("\u00f1", (Object)1a.b("\u00d5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3311)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3312)), (long)l);
                }
                class_2680 class_26803 = object2;
                try {
                    try {
                        object = 1a.b("\u00a5", (Object)class_26803, (Object)class_26802, (Object)1a.b("\u00d5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3313)), (long)l), (int)1a.b("\u00f1", (Object)class_26802, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3314)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3315)), (long)l);
                        if (stringArray == null) break block20;
                        if (object < 1a.a("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1a.class, 398)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3316)) ^ l))) break block21;
                    }
                    catch (2Q q) {
                        throw 1a.a(q);
                    }
                    object = true;
                    break block20;
                }
                catch (2Q q) {
                    throw 1a.a(q);
                }
            }
            object = false;
        }
        return (boolean)object;
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean 6(Object[] objectArray) {
        6Z z = (6Z)objectArray[0];
        int n = (Integer)objectArray[4];
        long l = (Long)objectArray[1];
        int n2 = (Integer)objectArray[3];
        int n3 = (Integer)objectArray[2];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3317))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3318));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3319))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3320));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3321))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3322));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3323))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3324));
        String[] stringArray = 39.3();
        int n4 = -1;
        block24: do {
            int n5 = n4;
            int n6 = 1;
            block25: while (true) {
                if (n5 > n6) return 0 != 0;
                int n7 = -1;
                block26: while (true) {
                    if (stringArray == null) return n7 != 0;
                    int n8 = n7;
                    block27: while (true) {
                        int n9 = n8;
                        block28: while (n9 <= 1) {
                            n5 = n2;
                            block29: while (true) {
                                n6 = 1;
                                if (stringArray == null) continue block25;
                                int n10 = n5 - n6;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3325)) <= l) continue block26;
                                for (int i = v3461179; i <= n2 + 3; ++i) {
                                    Object object;
                                    int n11;
                                    int n12;
                                    void v16;
                                    6Z z2;
                                    block40: {
                                        int n13;
                                        block41: {
                                            void var19_14;
                                            block38: {
                                                int n14;
                                                block35: {
                                                    int n15;
                                                    int n16;
                                                    block37: {
                                                        block36: {
                                                            n9 = n4;
                                                            if (stringArray == null) continue block28;
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3326))) continue block29;
                                                                                    if (stringArray == null) break block35;
                                                                                    if (n9 != 0) break block36;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 1a.a(q);
                                                                                }
                                                                                n14 = n8;
                                                                                if (stringArray == null) break block35;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 1a.a(q);
                                                                            }
                                                                            if (n14 != 0) break block36;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 1a.a(q);
                                                                        }
                                                                        n14 = i;
                                                                        if (stringArray == null) break block35;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 1a.a(q);
                                                                    }
                                                                    n16 = n2;
                                                                    if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3327))) break block37;
                                                                    if (n14 == n16) {
                                                                        continue;
                                                                    }
                                                                }
                                                                catch (2Q q) {
                                                                    throw 1a.a(q);
                                                                }
                                                            }
                                                            catch (2Q q) {
                                                                throw 1a.a(q);
                                                            }
                                                        }
                                                        n15 = n3;
                                                        n16 = n4;
                                                    }
                                                    n14 = n15 + n16;
                                                }
                                                var19_14 = n14;
                                                n13 = n + n8;
                                                try {
                                                    try {
                                                        z2 = z;
                                                        v16 = var19_14;
                                                        if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3328)) || stringArray == null) break block38;
                                                        Object[] objectArray2 = new Object[4];
                                                        objectArray2[3] = n13;
                                                        objectArray2[2] = l4;
                                                        objectArray2[1] = i;
                                                        objectArray2[0] = (int)v16;
                                                        Object[] objectArray3 = new Object[2];
                                                        objectArray3[1] = l5;
                                                        objectArray3[0] = 1a.b("\u00f1", (Object)z2, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3329)), (long)l);
                                                        if (1a.b("\u00a5", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3330)), (long)l) == false) {
                                                            continue;
                                                        }
                                                    }
                                                    catch (2Q q) {
                                                        throw 1a.a(q);
                                                    }
                                                }
                                                catch (2Q q) {
                                                    throw 1a.a(q);
                                                }
                                                z2 = z;
                                                v16 = var19_14;
                                            }
                                            try {
                                                try {
                                                    n12 = i;
                                                    n11 = 1;
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3331)) <= l || stringArray == null) break block40;
                                                    n12 = n12 + n11;
                                                    if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3332))) break block41;
                                                    Object[] objectArray4 = new Object[4];
                                                    objectArray4[3] = n13;
                                                    objectArray4[2] = l4;
                                                    objectArray4[1] = n12;
                                                    objectArray4[0] = (int)v16;
                                                    Object[] objectArray5 = new Object[2];
                                                    objectArray5[1] = l6;
                                                    objectArray5[0] = 1a.b("\u00f1", (Object)z2, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3333)), (long)l);
                                                    if (1a.b("\u00a5", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3334)), (long)l) != false) {
                                                        continue;
                                                    }
                                                }
                                                catch (2Q q) {
                                                    throw 1a.a(q);
                                                }
                                            }
                                            catch (2Q q) {
                                                throw 1a.a(q);
                                            }
                                            z2 = z;
                                            v16 = var19_14;
                                            n12 = i + 1;
                                        }
                                        n11 = n13;
                                    }
                                    try {
                                        try {
                                            Object[] objectArray6 = new Object[4];
                                            objectArray6[3] = n11;
                                            objectArray6[2] = l3;
                                            objectArray6[1] = n12;
                                            objectArray6[0] = (int)v16;
                                            object = 1a.b("\u00f1", (Object)z2, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3335)), (long)l);
                                            if (stringArray == null) return (boolean)object;
                                            if (object < 1a.a("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1a.class, 399)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3336)) ^ l))) {
                                                continue;
                                            }
                                        }
                                        catch (2Q q) {
                                            throw 1a.a(q);
                                        }
                                    }
                                    catch (2Q q) {
                                        throw 1a.a(q);
                                    }
                                    object = true;
                                    return (boolean)object;
                                }
                                break;
                            }
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3337)) <= l) continue block24;
                            ++n8;
                            if (stringArray != null) continue block27;
                        }
                        break block25;
                        break;
                    }
                    break;
                }
                break;
            }
            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3338)) < l) return 0 != 0;
            ++n4;
        } while (stringArray != null);
        return 0 != 0;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                1a.a = dev.krypton.d.a(5100631864690877119L, 6393027328641083555L, MethodHandles.lookup().lookupClass()).a(187798290866649L);
                1a.e = new Object[44];
                1a.f = new String[44];
                1a.a();
                1a.d = new HashMap<K, V>(13);
                var0 = 1a.a ^ 47410929709897L;
                var2_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var8_3 = new long[5];
                var5_4 = 0;
                var6_5 = "\u00bb\u00f1X\u00c9\u00b0B\u00c8\u00b4B\u0087\u00c8#\u0001\u009b\u009f\u0096i\u001a\u00cd\u009c\u00ca\u00f8\u00d0|";
                var7_6 = "\u00bb\u00f1X\u00c9\u00b0B\u00c8\u00b4B\u0087\u00c8#\u0001\u009b\u009f\u0096i\u001a\u00cd\u009c\u00ca\u00f8\u00d0|".length();
                var4_7 = 0;
                while (true) {
                    var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                    v3 = var8_3;
                    v4 = var5_4++;
                    v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = "\u0011\"%\u00db\u0003\u00f4\u0083\u001e{$U\u00be\u00a9\u0018\u0081\u00ab";
                    var7_6 = "\u0011\"%\u00db\u0003\u00f4\u0083\u001e{$U\u00be\u00a9\u0018\u0081\u00ab".length();
                    var4_7 = 0;
                    while (true) {
                        var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                        v3 = var8_3;
                        v4 = var5_4++;
                        v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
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
                    if (var4_7 < var7_6) ** continue;
                    break block9;
                    break;
                }
            }
            var10_9 = v5;
            var12_10 = var2_1.doFinal(new byte[]{(byte)(var10_9 >>> 56), (byte)(var10_9 >>> 48), (byte)(var10_9 >>> 40), (byte)(var10_9 >>> 32), (byte)(var10_9 >>> 24), (byte)(var10_9 >>> 16), (byte)(var10_9 >>> 8), (byte)var10_9});
            v7 = ((long)var12_10[0] & 255L) << 56 | ((long)var12_10[1] & 255L) << 48 | ((long)var12_10[2] & 255L) << 40 | ((long)var12_10[3] & 255L) << 32 | ((long)var12_10[4] & 255L) << 24 | ((long)var12_10[5] & 255L) << 16 | ((long)var12_10[6] & 255L) << 8 | (long)var12_10[7] & 255L;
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
        1a.b = var8_3;
        1a.c = new Integer[5];
        1a.7 = (int)1a.a("s", (int)27872, (long)(var0 ^ 4034759269408242003L));
        1a.9 = (int)1a.a("s", (int)17911, (long)(var0 ^ 6115257065209155649L));
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3339))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1a.class, 400));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2664)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2665)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2666), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1a.class, 401))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1a.class, 402))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1a.class, 403))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1a.class, 404));
            1a.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 1a.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2667)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2668)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2669)) + methodType.toString(), exception);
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
            case 0 -> 39;
            case 1 -> 25;
            case 2 -> 56;
            case 3 -> 47;
            case 4 -> 22;
            case 5 -> 50;
            case 6 -> 15;
            case 7 -> 9;
            case 8 -> 18;
            case 9 -> 52;
            case 10 -> 36;
            case 11 -> 14;
            case 12 -> 44;
            case 13 -> 8;
            case 14 -> 21;
            case 15 -> 41;
            case 16 -> 17;
            case 17 -> 4;
            case 18 -> 12;
            case 19 -> 58;
            case 20 -> 19;
            case 21 -> 57;
            case 22 -> 42;
            case 23 -> 26;
            case 24 -> 49;
            case 25 -> 23;
            case 26 -> 31;
            case 27 -> 7;
            case 28 -> 38;
            case 29 -> 59;
            case 30 -> 35;
            case 31 -> 10;
            case 32 -> 51;
            case 33 -> 43;
            case 34 -> 55;
            case 35 -> 13;
            case 36 -> 48;
            case 37 -> 63;
            case 38 -> 61;
            case 39 -> 6;
            case 40 -> 46;
            case 41 -> 45;
            case 42 -> 37;
            case 43 -> 16;
            case 44 -> 53;
            case 45 -> 20;
            case 46 -> 33;
            case 47 -> 62;
            case 48 -> 29;
            case 49 -> 34;
            case 50 -> 2;
            case 51 -> 54;
            case 52 -> 24;
            case 53 -> 32;
            case 54 -> 40;
            case 55 -> 27;
            case 56 -> 1;
            case 57 -> 11;
            case 58 -> 3;
            case 59 -> 28;
            case 60 -> 30;
            case 61 -> 60;
            case 62 -> 0;
            default -> 5;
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
        1a.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2670);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2671);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2672);
        objectArray[3] = Boolean.TYPE;
        1a.f[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2673);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2674);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2675);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2676);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2677);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2678);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2679);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2680);
        objectArray[11] = Integer.TYPE;
        1a.f[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2681);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2682);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2683);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2684);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2685);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2686);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2687);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2688);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2689);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2690);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2691);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2692);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2693);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2694);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2695);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2696);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2697);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2698);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2699);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2700);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2701);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2702);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2703);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2704);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2705);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2706);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2707);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2708);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2709);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2710);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2711);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2712);
        Object[] objectArray2 = objectArray;
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2713);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 1a.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                1a.e[n] = clazz = Class.forName(f[n]);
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
        Field field = 1a.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 1a.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 1a.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 1a.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 1a.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 1a.a(clazz3, string2, clazz2)) != null) {
                    1a.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 1a.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        1a.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2714))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 1a.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3340), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2715)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 1a.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 1a.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 1a.a(l, l2);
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
                clazz3 = 1a.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 1a.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 1a.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        1a.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2716))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 1a.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3341), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 1a.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        1a.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2717))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 1a.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1a.class, 3342), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2718)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2719));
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
            if (c == '\u00f3' || c == '\u00cd' || c == '\u00d5' || c == '\u00e0') {
                field = 1a.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 1a.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f1' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00a5' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2720)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2721)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2722)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 1a.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2723)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2724)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1a.class, 2725)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(1a.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(1a.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

