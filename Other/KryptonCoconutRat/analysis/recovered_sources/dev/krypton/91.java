/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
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
import net.minecraft.class_1937;
import net.minecraft.class_1959;
import net.minecraft.class_2338;
import net.minecraft.class_2404;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 91 {
    public static final int 1;
    public static final int 4;
    public static final int 5;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String ILVdGSMBvJ = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 91() {
    }

    public static int 2(Object[] objectArray) {
        Object object;
        block2: {
            long l;
            block3: {
                l = (Long)objectArray[0];
                int n = ((Boolean)objectArray[1]).booleanValue();
                l = a ^ l;
                String[] stringArray = 39.3();
                try {
                    object = n;
                    if (stringArray == null) break block2;
                    if (object == 0) break block3;
                }
                catch (2Q q) {
                    throw 91.a(q);
                }
                object = 91.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 91.class, 5556)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47159)) ^ l));
                break block2;
            }
            object = 91.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 91.class, 5557)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47160)) ^ l));
        }
        return object;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static boolean 8(Object[] var0) {
        block21: {
            block22: {
                block23: {
                    block20: {
                        block19: {
                            block17: {
                                block18: {
                                    block15: {
                                        block16: {
                                            var9_1 = (6Z)var0[1];
                                            var6_2 = (Integer)var0[2];
                                            var1_3 = (Integer)var0[6];
                                            var3_4 = (Integer)var0[4];
                                            var4_5 = (Integer)var0[3];
                                            var2_6 = (class_1937)var0[0];
                                            var7_7 = (Integer)var0[7];
                                            var5_8 = (Integer)var0[8];
                                            v0 = var10_9 = ((long)var7_7 << 32 | (long)var5_8 << 32 >>> 32) ^ 91.a;
                                            var12_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47161))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47162));
                                            var14_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47163))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47164));
                                            var16_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47165))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47166));
                                            var18_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47167))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47168));
                                            var20_14 = 39.3();
                                            try {
                                                try {
                                                    v1 /* !! */  = 91.b("x", (Object)var2_6, (int)var4_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47169)), (long)var10_9);
                                                    if (var20_14 == null) break block15;
                                                    if (v1 /* !! */  == false) break block16;
                                                }
                                                catch (2Q v2) {
                                                    throw 91.a(v2);
                                                }
                                                return false;
                                            }
                                            catch (2Q v3) {
                                                throw 91.a(v3);
                                            }
                                        }
                                        v4 = new Object[4];
                                        v4[3] = var3_4;
                                        v4[2] = var12_10;
                                        v4[1] = var4_5;
                                        v4[0] = var6_2;
                                        v1 /* !! */  = 91.b("x", (Object)91.b("x", (Object)var9_1, (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47170)), (long)var10_9), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47171)), (long)var10_9);
                                    }
                                    try {
                                        try {
                                            v5 = var20_14;
                                            if (var5_8 > 0) {
                                                if (v5 == null) break block17;
                                                if (v1 /* !! */  != false) break block18;
                                            }
                                            ** GOTO lbl63
                                        }
                                        catch (2Q v6) {
                                            throw 91.a(v6);
                                        }
                                        return false;
                                    }
                                    catch (2Q v7) {
                                        throw 91.a(v7);
                                    }
                                }
                                v8 = new Object[6];
                                v8[5] = var3_4;
                                v8[4] = var4_5;
                                v8[3] = var6_2;
                                v8[2] = var9_1;
                                v8[1] = var2_6;
                                v8[0] = var16_12;
                                v1 /* !! */  = 91.b("m", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47172)), (long)var10_9);
                            }
                            try {
                                v5 = var20_14;
lbl63:
                                // 2 sources

                                if (v5 == null) break block19;
                                if (v1 /* !! */  != false) break block20;
                            }
                            catch (2Q v9) {
                                throw 91.a(v9);
                            }
                            v1 /* !! */  = (CallSite)false;
                        }
                        return (boolean)v1 /* !! */ ;
                    }
                    var21_15 = new class_2338(var6_2, var4_5, var3_4);
                    try {
                        try {
                            v10 = var2_6;
                            v11 = var20_14;
                            if (var5_8 < 0) break block21;
                            if (v11 == null) break block22;
                            v12 = new Object[3];
                            v12[2] = var18_13;
                            v12[1] = var21_15;
                            v12[0] = v10;
                            if (91.b("x", (Object)91.b("m", (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47173)), (long)var10_9), (Object)var21_15, (int)((Integer)var0[5]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47174)), (long)var10_9) == 91.b("\u00cb", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47175)), (long)var10_9)) break block23;
                        }
                        catch (2Q v13) {
                            throw 91.a(v13);
                        }
                        return false;
                    }
                    catch (2Q v14) {
                        throw 91.a(v14);
                    }
                }
                v10 = var2_6;
            }
            v15 = new Object[7];
            v15[6] = var1_3;
            v15[5] = var3_4;
            v15[4] = var4_5;
            v15[3] = var6_2;
            v15[2] = var14_11;
            v11 = v15;
            v15[1] = var9_1;
        }
        v11[0] = v10;
        return (boolean)91.b("m", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47176)), (long)var10_9);
    }

    public static boolean 4(Object[] objectArray) {
        Object[] objectArray2;
        class_1937 class_19372;
        long l;
        block61: {
            int n;
            long l2;
            int n2;
            int n3;
            6Z z;
            int n4;
            block62: {
                Object object;
                class_1937 class_19373;
                block59: {
                    String[] stringArray;
                    long l3;
                    int n5;
                    block60: {
                        Object object2;
                        block58: {
                            block55: {
                                int n6;
                                int n7;
                                int n8;
                                6Z z2;
                                long l4;
                                block57: {
                                    block56: {
                                        int n9;
                                        int n10;
                                        block54: {
                                            CallSite callSite;
                                            block52: {
                                                block53: {
                                                    Object object3;
                                                    block50: {
                                                        block51: {
                                                            CallSite callSite2;
                                                            long l5;
                                                            block48: {
                                                                CallSite callSite3;
                                                                block49: {
                                                                    long l6;
                                                                    block47: {
                                                                        Object object4;
                                                                        block46: {
                                                                            n4 = (Integer)objectArray[3];
                                                                            class_19373 = (class_1937)objectArray[0];
                                                                            n5 = (Integer)objectArray[4];
                                                                            z = (6Z)objectArray[1];
                                                                            l = (Long)objectArray[2];
                                                                            n3 = (Integer)objectArray[5];
                                                                            n2 = (Integer)objectArray[7];
                                                                            long l7 = l = a ^ l;
                                                                            l6 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47177))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47178));
                                                                            l4 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47179))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47180));
                                                                            l2 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47181))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47182));
                                                                            l5 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47183))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47184));
                                                                            l3 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47185))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47186));
                                                                            stringArray = 39.3();
                                                                            n = n5 - 1;
                                                                            try {
                                                                                object4 = 91.b("x", (Object)class_19373, (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47187)), (long)l);
                                                                                if (stringArray == null) break block46;
                                                                                if (object4 == false) break block47;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 91.a(q);
                                                                            }
                                                                            object4 = false;
                                                                        }
                                                                        return (boolean)object4;
                                                                    }
                                                                    Object[] objectArray3 = new Object[4];
                                                                    objectArray3[3] = n3;
                                                                    objectArray3[2] = l6;
                                                                    objectArray3[1] = n;
                                                                    objectArray3[0] = n4;
                                                                    callSite3 = 91.b("x", (Object)z, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47188)), (long)l);
                                                                    try {
                                                                        try {
                                                                            callSite2 = callSite3;
                                                                            if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47189)) || stringArray == null) break block48;
                                                                            if (91.b("x", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47190)), (long)l) instanceof class_2404) break block49;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 91.a(q);
                                                                        }
                                                                        return false;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 91.a(q);
                                                                    }
                                                                }
                                                                callSite2 = callSite3;
                                                            }
                                                            try {
                                                                if (91.b("x", (Object)91.b("x", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47191)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47192)), (long)l) != 91.b("\u00cb", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47193)), (long)l)) {
                                                                    return false;
                                                                }
                                                            }
                                                            catch (2Q q) {
                                                                throw 91.a(q);
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        Object[] objectArray4 = new Object[4];
                                                                                        objectArray4[3] = n3;
                                                                                        objectArray4[2] = n4 - 1;
                                                                                        objectArray4[1] = class_19373;
                                                                                        objectArray4[0] = l5;
                                                                                        object3 = 91.b("m", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47194)), (long)l);
                                                                                        if (stringArray == null) break block50;
                                                                                        if (object3 == false) break block51;
                                                                                    }
                                                                                    catch (2Q q) {
                                                                                        throw 91.a(q);
                                                                                    }
                                                                                    Object[] objectArray5 = new Object[4];
                                                                                    objectArray5[3] = n3;
                                                                                    objectArray5[2] = n4 + 1;
                                                                                    objectArray5[1] = class_19373;
                                                                                    objectArray5[0] = l5;
                                                                                    object3 = 91.b("m", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47195)), (long)l);
                                                                                    if (stringArray == null) break block50;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 91.a(q);
                                                                                }
                                                                                if (object3 == false) break block51;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 91.a(q);
                                                                            }
                                                                            Object[] objectArray6 = new Object[4];
                                                                            objectArray6[3] = n3 - 1;
                                                                            objectArray6[2] = n4;
                                                                            objectArray6[1] = class_19373;
                                                                            objectArray6[0] = l5;
                                                                            object3 = 91.b("m", (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47196)), (long)l);
                                                                            if (stringArray == null) break block50;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 91.a(q);
                                                                        }
                                                                        if (object3 == false) break block51;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 91.a(q);
                                                                    }
                                                                    Object[] objectArray7 = new Object[4];
                                                                    objectArray7[3] = n3 + 1;
                                                                    objectArray7[2] = n4;
                                                                    objectArray7[1] = class_19373;
                                                                    objectArray7[0] = l5;
                                                                    callSite = 91.b("m", (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47197)), (long)l);
                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47198)) <= l || stringArray == null) break block52;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 91.a(q);
                                                                }
                                                                if (callSite != false) break block53;
                                                            }
                                                            catch (2Q q) {
                                                                throw 91.a(q);
                                                            }
                                                        }
                                                        object3 = false;
                                                    }
                                                    return (boolean)object3;
                                                }
                                                try {
                                                    z2 = z;
                                                    n10 = n4;
                                                    n9 = 1;
                                                    if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47199)) || stringArray == null) break block54;
                                                    Object[] objectArray8 = new Object[5];
                                                    objectArray8[4] = n3;
                                                    objectArray8[3] = l4;
                                                    objectArray8[2] = n;
                                                    objectArray8[1] = n10 - n9;
                                                    objectArray8[0] = z2;
                                                    callSite = 91.b("m", (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47200)), (long)l);
                                                }
                                                catch (2Q q) {
                                                    throw 91.a(q);
                                                }
                                            }
                                            try {
                                                try {
                                                    if (callSite == false) break block55;
                                                    z2 = z;
                                                    n8 = n4;
                                                    n7 = 1;
                                                    if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47201)) || stringArray == null) break block56;
                                                }
                                                catch (2Q q) {
                                                    throw 91.a(q);
                                                }
                                                n10 = n8 + n7;
                                                n9 = n;
                                            }
                                            catch (2Q q) {
                                                throw 91.a(q);
                                            }
                                        }
                                        try {
                                            Object[] objectArray9 = new Object[5];
                                            objectArray9[4] = n3;
                                            objectArray9[3] = l4;
                                            objectArray9[2] = n9;
                                            objectArray9[1] = n10;
                                            objectArray9[0] = z2;
                                            if (91.b("m", (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47202)), (long)l) == false) break block55;
                                            z2 = z;
                                            n8 = n4;
                                            n7 = n;
                                        }
                                        catch (2Q q) {
                                            throw 91.a(q);
                                        }
                                    }
                                    try {
                                        try {
                                            n6 = n3;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47203)) <= l) break block57;
                                            n6 = n6 - 1;
                                            if (stringArray == null) break block57;
                                            Object[] objectArray10 = new Object[5];
                                            objectArray10[4] = n6;
                                            objectArray10[3] = l4;
                                            objectArray10[2] = n7;
                                            objectArray10[1] = n8;
                                            objectArray10[0] = z2;
                                            if (91.b("m", (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47204)), (long)l) == false) break block55;
                                        }
                                        catch (2Q q) {
                                            throw 91.a(q);
                                        }
                                        z2 = z;
                                        n8 = n4;
                                        n7 = n;
                                        n6 = n3 + 1;
                                    }
                                    catch (2Q q) {
                                        throw 91.a(q);
                                    }
                                }
                                try {
                                    Object[] objectArray11 = new Object[5];
                                    objectArray11[4] = n6;
                                    objectArray11[3] = l4;
                                    objectArray11[2] = n7;
                                    objectArray11[1] = n8;
                                    objectArray11[0] = z2;
                                    object2 = 91.b("m", (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47205)), (long)l);
                                    if (stringArray == null) break block58;
                                    if (!object2) break block55;
                                }
                                catch (2Q q) {
                                    throw 91.a(q);
                                }
                                object2 = 1;
                                break block58;
                            }
                            object2 = false;
                        }
                        boolean bl = object2;
                        try {
                            try {
                                object = bl;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47206)) < l || stringArray == null) break block59;
                                if (!object) break block60;
                            }
                            catch (2Q q) {
                                throw 91.a(q);
                            }
                            return false;
                        }
                        catch (2Q q) {
                            throw 91.a(q);
                        }
                    }
                    try {
                        class_19372 = class_19373;
                        objectArray2 = stringArray;
                        if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47207))) break block61;
                        if (objectArray2 == null) break block62;
                        Object[] objectArray12 = new Object[3];
                        objectArray12[2] = l3;
                        objectArray12[1] = new class_2338(n4, n5, n3);
                        objectArray12[0] = class_19372;
                        object = 91.b("x", (Object)91.b("m", (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47208)), (long)l), (Object)new class_2338(n4, n, n3), (int)((Integer)objectArray[6]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47209)), (long)l);
                    }
                    catch (2Q q) {
                        throw 91.a(q);
                    }
                }
                try {
                    if (object) {
                        return false;
                    }
                }
                catch (2Q q) {
                    throw 91.a(q);
                }
                class_19372 = class_19373;
            }
            Object[] objectArray13 = new Object[7];
            objectArray13[6] = n2;
            objectArray13[5] = n3;
            objectArray13[4] = n;
            objectArray13[3] = n4;
            objectArray13[2] = l2;
            objectArray2 = objectArray13;
            objectArray13[1] = z;
        }
        objectArray2[0] = class_19372;
        return (boolean)91.b("m", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47210)), (long)l);
    }

    public static boolean 9(Object[] objectArray) {
        long l = (Long)objectArray[3];
        int n = (Integer)objectArray[4];
        6Z z = (6Z)objectArray[0];
        int n2 = (Integer)objectArray[1];
        int n3 = (Integer)objectArray[2];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47211))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47212));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = n;
        objectArray2[2] = l2;
        objectArray2[1] = n3 - 1;
        objectArray2[0] = n2;
        return (boolean)91.b("x", (Object)91.b("x", (Object)z, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47213)), (long)l), (Object)91.b("\u00cb", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47214)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47215)), (long)l);
    }

    private static class_1959 2(Object[] objectArray) {
        long l = (Long)objectArray[2];
        l = a ^ l;
        return (class_1959)91.b("x", (Object)91.b("x", (Object)((class_1937)objectArray[0]), (Object)((class_2338)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47216)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47217)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    private static boolean 3(Object[] var0) {
        block21: {
            block22: {
                block19: {
                    block20: {
                        block17: {
                            block18: {
                                var7_1 = (Integer)var0[5];
                                var1_2 = (Integer)var0[3];
                                var5_3 = (Long)var0[0];
                                var3_4 = (Integer)var0[4];
                                var2_5 = (class_1937)var0[1];
                                var4_6 = (6Z)var0[2];
                                var8_7 = ((var5_3 = 91.a ^ var5_3) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47218))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47219));
                                var10_8 = 39.3();
                                v0 = new Object[4];
                                v0[3] = var7_1;
                                v0[2] = var8_7;
                                v0[1] = var3_4 - 1;
                                v0[0] = var1_2;
                                var11_9 = 91.b("x", (Object)var4_6, (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47220)), (long)var5_3);
                                try {
                                    try {
                                        v1 = var11_9;
                                        if (var10_8 == null) break block17;
                                        if (91.b("x", (Object)v1, (Object)91.b("\u00cb", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47221)), (long)var5_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47222)), (long)var5_3) == false) break block18;
                                    }
                                    catch (2Q v2) {
                                        throw 91.a(v2);
                                    }
                                    return false;
                                }
                                catch (2Q v3) {
                                    throw 91.a(v3);
                                }
                            }
                            v1 = var11_9;
                        }
                        try {
                            try {
                                v4 = var10_8;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47223)) >= var5_3) {
                                    if (v4 == null) break block19;
                                    if (91.b("x", (Object)v1, (Object)91.b("\u00cb", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47224)), (long)var5_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47225)), (long)var5_3) == false) break block20;
                                }
                                ** GOTO lbl53
                            }
                            catch (2Q v5) {
                                throw 91.a(v5);
                            }
                            return true;
                        }
                        catch (2Q v6) {
                            throw 91.a(v6);
                        }
                    }
                    v1 = var11_9;
                }
                try {
                    try {
                        try {
                            try {
                                v4 = var10_8;
lbl53:
                                // 2 sources

                                if (v4 == null) break block21;
                                if (91.b("x", (Object)v1, (Object)91.b("\u00cb", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47226)), (long)var5_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47227)), (long)var5_3) == false) break block22;
                            }
                            catch (2Q v7) {
                                throw 91.a(v7);
                            }
                            v1 = var11_9;
                            if (var10_8 == null) break block21;
                        }
                        catch (2Q v8) {
                            throw 91.a(v8);
                        }
                        if (91.b("x", (Object)((Integer)91.b("x", (Object)v1, (Object)91.b("\u00cb", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47228)), (long)var5_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47229)), (long)var5_3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47230)), (long)var5_3) != 91.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 91.class, 5558)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47231)) ^ var5_3))) break block22;
                    }
                    catch (2Q v9) {
                        throw 91.a(v9);
                    }
                    return true;
                }
                catch (2Q v10) {
                    throw 91.a(v10);
                }
            }
            v1 = var11_9;
        }
        return (boolean)91.b("m", (Object)91.b("x", (Object)v1, (Object)var2_5, (Object)new class_2338(var1_2, var3_4 - 1, var7_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47232)), (long)var5_3), (Object)91.b("\u00cb", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47233)), (long)var5_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47234)), (long)var5_3);
    }

    private static boolean 1(Object[] objectArray) {
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[4];
        int n3 = (Integer)objectArray[2];
        long l = (Long)objectArray[3];
        6Z z = (6Z)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47235))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47236));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = n2;
        objectArray2[2] = l2;
        objectArray2[1] = n3;
        objectArray2[0] = n;
        return (boolean)91.b("x", (Object)91.b("x", (Object)91.b("x", (Object)z, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47237)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47238)), (long)l), (Object)91.b("\u00cb", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47239)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47240)), (long)l);
    }

    private static boolean 5(Object[] objectArray) {
        int n = (Integer)objectArray[3];
        long l = (Long)objectArray[0];
        int n2 = (Integer)objectArray[2];
        l = a ^ l;
        return (boolean)91.b("x", (Object)((class_1937)objectArray[1]), (int)(n2 >> 4), (int)(n >> 4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47241)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static boolean 0(Object[] var0) {
        block37: {
            block33: {
                block34: {
                    block35: {
                        block31: {
                            block32: {
                                var2_1 = (6Z)var0[1];
                                var4_2 = (Integer)var0[4];
                                var7_3 = (Long)var0[2];
                                var1_4 = (Integer)var0[3];
                                var5_5 = (Integer)var0[6];
                                var6_6 = (Integer)var0[5];
                                var9_7 = ((var7_3 = 91.a ^ var7_3) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47242))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47243));
                                var11_8 = 39.3();
                                var12_9 = 91.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 91.class, 5559)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47244)) ^ var7_3)) - var5_5;
                                try {
                                    try {
                                        v0 = var12_9;
                                        if (var11_8 == null) break block31;
                                        if (v0 >= 0) break block32;
                                    }
                                    catch (2Q v1) {
                                        throw 91.a(v1);
                                    }
                                    return true;
                                }
                                catch (2Q v2) {
                                    throw 91.a(v2);
                                }
                            }
                            v0 = var12_9;
                        }
                        try {
                            if (var11_8 == null) break block33;
                            v3 =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 91.class, 5560);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47245)) < var7_3) break block34;
                            if (v0 <= 91.a("c", (int)v3, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47246)) ^ var7_3))) break block35;
                        }
                        catch (2Q v4) {
                            throw 91.a(v4);
                        }
                        var12_9 = 91.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 91.class, 5561)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47247)) ^ var7_3));
                    }
                    v5 = var1_4 - var12_9;
                    v3 = 4;
                }
                v0 = v5 >> v3;
            }
            var13_10 = v0;
            block16: while (true) {
                v6 = var13_10;
                block17: while (v6 <= var1_4 + var12_9 >> 4) {
                    v7 /* !! */  = var6_6;
                    block18: while (true) {
                        v8 = var12_9;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47248)) >= var7_3 && var11_8 != null) {
                            for (var14_11 /* !! */  = (v358614 /* !! */ ) - (v358615) >> 4; var14_11 /* !! */  <= var6_6 + var12_9 >> 4; ++var14_11 /* !! */ ) {
                                block36: {
                                    v6 = 91.b("x", (Object)((class_1937)var0[0]), (int)var13_10, (int)var14_11 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47249)), (long)var7_3);
                                    if (var11_8 == null) continue block17;
                                    try {
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47250)) <= var7_3) continue block18;
                                        if (var11_8 == null) break block36;
                                        if (v6 != false) continue;
                                    }
                                    catch (2Q v9) {
                                        throw 91.a(v9);
                                    }
                                    v10 = false;
                                }
                                return v10;
                            }
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47251)) >= var7_3) {
                                ++var13_10;
                                if (var11_8 != null) continue block16;
                            } else {
                                ** GOTO lbl66
                            }
                        }
                        ** GOTO lbl74
lbl66:
                        // 4 sources

                        v11 = var12_9;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47252)) >= var7_3) break block16;
                    }
                }
                break;
            }
            var13_10 = -v11;
            block20: do {
                v7 /* !! */  = (int)var13_10;
                block21: while (true) {
                    v8 = var12_9;
lbl74:
                    // 2 sources

                    block22: while (true) {
                        try {
                            if (v7 /* !! */  > v8) break block20;
                            v12 /* !! */  = var12_9;
                            if (var11_8 == null) break block37;
                        }
                        catch (2Q v13) {
                            throw 91.a(v13);
                        }
                        var14_11 /* !! */  = (int)(v12 /* !! */  - 91.b("m", (int)var13_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47253)), (long)var7_3));
                        var15_12 /* !! */  = -var14_11 /* !! */ ;
                        block23: while (true) {
                            v14 /* !! */  = var15_12 /* !! */ ;
                            block24: while (v14 /* !! */  <= var14_11 /* !! */ ) {
                                v7 /* !! */  = var14_11 /* !! */ ;
                                if (var11_8 == null) continue block21;
                                v8 = 91.b("m", (int)var15_12 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47254)), (long)var7_3);
                                if (var7_3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47255))) continue block22;
                                var16_13 = v7 /* !! */  - v8;
                                var17_14 = -var16_13;
                                while (var17_14 <= var16_13) {
                                    block40: {
                                        block41: {
                                            block42: {
                                                block38: {
                                                    block39: {
                                                        v15 = new Object[4];
                                                        v15[3] = var6_6 + var17_14;
                                                        v15[2] = var9_7;
                                                        v15[1] = var4_2 + var15_12 /* !! */ ;
                                                        v15[0] = var1_4 + var13_10;
                                                        v14 /* !! */  = (int)91.b("x", (Object)91.b("x", (Object)var2_1, (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47256)), (long)var7_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47257)), (long)var7_3);
                                                        if (var11_8 == null) continue block24;
                                                        var18_15 /* !! */  = v14 /* !! */ ;
                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47258)) <= var7_3) break block20;
                                                        try {
                                                            v16 /* !! */  = var18_15 /* !! */ ;
                                                            if (var11_8 == null) break block38;
                                                            if (v16 /* !! */  != 0) break block39;
                                                        }
                                                        catch (2Q v17) {
                                                            throw 91.a(v17);
                                                        }
                                                        if (var7_3 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47259))) break block42;
                                                    }
                                                    v16 /* !! */  = (int)(91.b("m", (int)var13_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47260)), (long)var7_3) + 91.b("m", (int)var15_12 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47261)), (long)var7_3) + 91.b("m", (int)var17_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47262)), (long)var7_3));
                                                }
                                                var19_16 /* !! */  = v16 /* !! */ ;
                                                try {
                                                    try {
                                                        v18 = var11_8;
                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47263)) < var7_3) break block40;
                                                        if (v18 == null) break block41;
                                                        if (var18_15 /* !! */  - var19_16 /* !! */  < var5_5) break block42;
                                                    }
                                                    catch (2Q v19) {
                                                        throw 91.a(v19);
                                                    }
                                                    return false;
                                                }
                                                catch (2Q v20) {
                                                    throw 91.a(v20);
                                                }
                                            }
                                            ++var17_14;
                                        }
                                        v18 = var11_8;
                                    }
                                    if (v18 != null) continue;
                                }
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47264)) <= var7_3) continue block20;
                                ++var15_12 /* !! */ ;
                                if (var11_8 != null) continue block23;
                            }
                            break block21;
                            break;
                        }
                        break;
                    }
                    break;
                }
                if (var7_3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47265))) break;
                ++var13_10;
            } while (var11_8 != null);
            v12 /* !! */  = (CallSite)true;
        }
        return (boolean)v12 /* !! */ ;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.b804821ee8d998c32.a.init(91.class, 105);
                91.a = dev.krypton.d.a(1372087799133519977L, -2090897707358979190L, MethodHandles.lookup().lookupClass()).a(52256961655363L);
                91.e = new Object[69];
                91.f = new String[69];
                91.a();
                91.d = new HashMap<K, V>(13);
                var0 = 91.a ^ 103806117326100L;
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
                var8_3 = new long[8];
                var5_4 = 0;
                var6_5 = "\u00dbh\u00a0\u00eb6\u0011vx\u009fP\u00a6HW~\u00cd\u0089\u00cd\u0093\u001a/\u00edVXT\u00d9\u007fn\u009b\u0019\u0092g\u00b3\u00e2\u00a3\u00df\u0007\u0083\u0012Nr\u001d\u00cd\u0012\u00e1\u00d8X\u00b7\u00d7";
                var7_6 = "\u00dbh\u00a0\u00eb6\u0011vx\u009fP\u00a6HW~\u00cd\u0089\u00cd\u0093\u001a/\u00edVXT\u00d9\u007fn\u009b\u0019\u0092g\u00b3\u00e2\u00a3\u00df\u0007\u0083\u0012Nr\u001d\u00cd\u0012\u00e1\u00d8X\u00b7\u00d7".length();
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
lbl30:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = ";\u00fa|\u00f6\u00ee\u009d\u0085\n\u0085e\u00b0-u\u00bc\u008c\u00dd";
                    var7_6 = ";\u00fa|\u00f6\u00ee\u009d\u0085\n\u0085e\u00b0-u\u00bc\u008c\u00dd".length();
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
lbl43:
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
lbl56:
                // 1 sources

                ** continue;
            }
        }
        91.b = var8_3;
        91.c = new Integer[8];
        91.4 = (int)91.a("c", (int)2944, (long)(var0 ^ 2639625228128710902L));
        91.5 = (int)91.a("c", (int)14302, (long)(var0 ^ 8796400319854398636L));
        91.1 = (int)91.a("c", (int)30542, (long)(var0 ^ 813102646169799738L));
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47266))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 91.class, 5562));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28935)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28936)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28937), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 91.class, 5563))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 91.class, 5564))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 91.class, 5565))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 91.class, 5566));
            91.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 91.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28938)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28939)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28940)) + methodType.toString(), exception);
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
            case 0 -> 0;
            case 1 -> 55;
            case 2 -> 42;
            case 3 -> 48;
            case 4 -> 1;
            case 5 -> 3;
            case 6 -> 58;
            case 7 -> 12;
            case 8 -> 27;
            case 9 -> 47;
            case 10 -> 56;
            case 11 -> 7;
            case 12 -> 29;
            case 13 -> 30;
            case 14 -> 18;
            case 15 -> 20;
            case 16 -> 49;
            case 17 -> 15;
            case 18 -> 61;
            case 19 -> 63;
            case 20 -> 25;
            case 21 -> 59;
            case 22 -> 4;
            case 23 -> 34;
            case 24 -> 52;
            case 25 -> 14;
            case 26 -> 36;
            case 27 -> 24;
            case 28 -> 46;
            case 29 -> 39;
            case 30 -> 31;
            case 31 -> 16;
            case 32 -> 26;
            case 33 -> 41;
            case 34 -> 22;
            case 35 -> 54;
            case 36 -> 38;
            case 37 -> 57;
            case 38 -> 6;
            case 39 -> 50;
            case 40 -> 37;
            case 41 -> 2;
            case 42 -> 45;
            case 43 -> 62;
            case 44 -> 17;
            case 45 -> 23;
            case 46 -> 13;
            case 47 -> 51;
            case 48 -> 28;
            case 49 -> 60;
            case 50 -> 8;
            case 51 -> 10;
            case 52 -> 35;
            case 53 -> 43;
            case 54 -> 44;
            case 55 -> 33;
            case 56 -> 19;
            case 57 -> 9;
            case 58 -> 5;
            case 59 -> 21;
            case 60 -> 32;
            case 61 -> 53;
            case 62 -> 40;
            default -> 11;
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
        91.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28941);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28942);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28943);
        objectArray[3] = Boolean.TYPE;
        91.f[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28944);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28945);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28946);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28947);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28948);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28949);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28950);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28951);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28952);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28953);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28954);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28955);
        objectArray[15] = Integer.TYPE;
        91.f[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28956);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28957);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28958);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28959);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28960);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28961);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28962);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28963);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28964);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28965);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28966);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28967);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28968);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28969);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28970);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28971);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28972);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28973);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28974);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28975);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28976);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28977);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28978);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28979);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28980);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28981);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28982);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28983);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28984);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28985);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28986);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28987);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28988);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28989);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28990);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28991);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28992);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28993);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28994);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28995);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28996);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28997);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28998);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 28999);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29000);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29001);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29002);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29003);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29004);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29005);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29006);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29007);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29008);
        Object[] objectArray2 = objectArray;
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29009);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 91.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                91.e[n] = clazz = Class.forName(f[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static native Field a(Class var0, String var1, Class var2);

    private static native Field b(Class var0, String var1, Class var2);

    private static Field c(long l, long l2) {
        int n = 91.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 91.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 91.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 91.a(clazz3, string2, clazz2)) != null) {
                    91.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 91.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        91.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29010))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 91.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47267), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29011)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 91.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 91.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 91.a(l, l2);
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
                clazz3 = 91.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 91.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 91.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        91.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29012))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 91.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47268), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 91.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        91.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29013))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 91.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 91.class, 47269), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29014)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29015));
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
            if (c == '\u00c7' || c == 'p' || c == '\u00cb' || c == '\u00f0') {
                field = 91.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c7' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 91.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'x' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'm' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29016)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29017)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29018)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 91.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29019)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29020)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 91.class, 29021)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(91.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(91.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

