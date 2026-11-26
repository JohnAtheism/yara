/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.4S;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3965;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 39 {
    private static String[] 5;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String ggddjFjOyZ = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static List 7(Object[] var0) {
        var1_1 = (Long)var0[0];
        var1_1 = 39.a ^ var1_1;
        var4_2 = 39.a("\u00e1", (int)2, (int)39.a("t", (Object)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9778)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9779)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9780)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9781)), (long)var1_1) + 3;
        var5_3 = 2 * var4_2 + 1;
        var6_4 = new ArrayList<E>(var5_3 * var5_3);
        var7_5 = 39.a("t", (Object)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9782)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9783)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9784)), (long)var1_1);
        var3_6 = 39.3();
        var8_7 = 39.a("\u00c9", (Object)var7_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9785)), (long)var1_1);
        var9_8 = 39.a("\u00c9", (Object)var7_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9786)), (long)var1_1);
        var10_9 = var8_7 - var4_2;
        var11_10 = var8_7 + var4_2;
        var12_11 = var9_8 - var4_2;
        var13_12 = var9_8 + var4_2;
        var14_13 = var10_9;
        block8: while (true) {
            v0 = var14_13;
            block9: while (v0 <= var11_10) {
                v1 = var15_14 = var12_11;
                block10: while (var15_14 <= var13_12) {
                    block15: {
                        block16: {
                            block14: {
                                try {
                                    v2 = 39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9787)), (long)var1_1);
                                    if (var3_6 == null) break block14;
                                    v0 = 39.a("t", (Object)39.a("\u00c9", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9788)), (long)var1_1), (int)var14_13, (int)var15_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9789)), (long)var1_1);
                                    if (var3_6 == null) continue block9;
                                }
                                catch (2Q v3) {
                                    throw 39.a(v3);
                                }
                                if (var1_1 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9790))) continue;
                                if (v0 == false) break block16;
                                v2 = 39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9791)), (long)var1_1);
                            }
                            var16_15 = 39.a("t", (Object)39.a("\u00c9", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9792)), (long)var1_1), (int)var14_13, (int)var15_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9793)), (long)var1_1);
                            try {
                                try {
                                    v4 = var3_6;
                                    if (var1_1 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9794))) {
                                        if (v4 == null) break block15;
                                        if (var16_15 == null) break block16;
                                    }
                                    ** GOTO lbl54
                                }
                                catch (2Q v5) {
                                    throw 39.a(v5);
                                }
                                39.a("t", var6_4, (Object)var16_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9795)), (long)var1_1);
                            }
                            catch (2Q v6) {
                                throw 39.a(v6);
                            }
                        }
                        ++var15_14;
                    }
                    do {
                        v4 = var3_6;
lbl54:
                        // 2 sources

                        if (v4 != null) continue block10;
                    } while (var1_1 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9796)));
                }
                ++var14_13;
                if (var3_6 != null) continue block8;
            }
            break;
        }
        try {
            v7 = var6_4;
            if (var1_1 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9797)) && 0Z.5() == null) {
                39.2(new String[5]);
            }
        }
        catch (2Q v8) {
            throw 39.a(v8);
        }
        return v7;
    }

    public static boolean 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        String[] stringArray = 39.3();
        CallSite callSite = 39.a("t", (Object)39.a("t", (Object)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9798)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9799)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9800)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9801)), (long)l);
        while (39.a("t", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9802)), (long)l) != false) {
            block12: {
                Object object;
                block14: {
                    class_1657 class_16572;
                    block13: {
                        class_1657 class_16573;
                        block11: {
                            class_16573 = (class_1657)39.a("t", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9803)), (long)l);
                            try {
                                try {
                                    class_16572 = class_16573;
                                    if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9804)) || stringArray == null) break block11;
                                    if (class_16572 == 39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9805)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9806)), (long)l)) break block12;
                                }
                                catch (2Q q) {
                                    throw 39.a(q);
                                }
                                class_16572 = class_16573;
                            }
                            catch (2Q q) {
                                throw 39.a(q);
                            }
                        }
                        try {
                            try {
                                if (stringArray == null) break block13;
                                if (!(39.a("t", (Object)class_16572, (Object)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9807)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9808)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9809)), (long)l) <= ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 39.class, 763)))) break block12;
                            }
                            catch (2Q q) {
                                throw 39.a(q);
                            }
                            class_16572 = class_16573;
                        }
                        catch (2Q q) {
                            throw 39.a(q);
                        }
                    }
                    try {
                        object = 39.a("t", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9810)), (long)l);
                        if (stringArray == null) break block14;
                        if (object == false) break block12;
                    }
                    catch (2Q q) {
                        throw 39.a(q);
                    }
                    object = true;
                }
                return (boolean)object;
            }
            if (stringArray != null) continue;
        }
        return false;
    }

    public static boolean 6(Object[] objectArray) {
        boolean bl;
        class_2248 class_22482 = (class_2248)objectArray[1];
        long l = (Long)objectArray[2];
        l = a ^ l;
        try {
            bl = 39.a("t", (Object)39.a("t", (Object)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9811)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9812)), (long)l), (Object)((class_2338)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9813)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9814)), (long)l) == class_22482;
        }
        catch (2Q q) {
            throw 39.a(q);
        }
        return bl;
    }

    public static boolean 4(Object[] objectArray) {
        Object object;
        block6: {
            block7: {
                Object object2;
                block8: {
                    block9: {
                        class_2338 class_23382 = (class_2338)objectArray[1];
                        long l = (Long)objectArray[0];
                        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9815))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9816));
                        String[] stringArray = 39.3();
                        try {
                            try {
                                try {
                                    Object[] objectArray2 = new Object[3];
                                    objectArray2[2] = l2;
                                    objectArray2[1] = 39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9817)), (long)l);
                                    objectArray2[0] = class_23382;
                                    object = 39.a("\u00e1", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9818)), (long)l);
                                    if (stringArray == null) break block6;
                                    if (object == false) break block7;
                                }
                                catch (2Q q) {
                                    throw 39.a(q);
                                }
                                object2 = 39.a("t", (Object)((Integer)((Object)39.a("t", (Object)39.a("t", (Object)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9819)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9820)), (long)l), (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9821)), (long)l), (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9822)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9823)), (long)l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9824)), (long)l);
                                if (stringArray == null) break block8;
                            }
                            catch (2Q q) {
                                throw 39.a(q);
                            }
                            if (object2 == false) break block9;
                        }
                        catch (2Q q) {
                            throw 39.a(q);
                        }
                        object2 = true;
                        break block8;
                    }
                    object2 = false;
                }
                return (boolean)object2;
            }
            object = false;
        }
        return (boolean)object;
    }

    public static boolean 0(Object[] objectArray) {
        Object object;
        block6: {
            block7: {
                Object object2;
                block8: {
                    block9: {
                        int n = (Integer)objectArray[2];
                        class_2338 class_23382 = (class_2338)objectArray[0];
                        long l = (Long)objectArray[1];
                        long l2 = (l << 32 | (long)n << 32 >>> 32) ^ a;
                        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9825))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9826));
                        String[] stringArray = 39.3();
                        try {
                            try {
                                try {
                                    Object[] objectArray2 = new Object[3];
                                    objectArray2[2] = l3;
                                    objectArray2[1] = 39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9827)), (long)l2);
                                    objectArray2[0] = class_23382;
                                    object = 39.a("\u00e1", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9828)), (long)l2);
                                    if (stringArray == null) break block6;
                                    if (object == false) break block7;
                                }
                                catch (2Q q) {
                                    throw 39.a(q);
                                }
                                object2 = 39.a("t", (Object)((Integer)((Object)39.a("t", (Object)39.a("t", (Object)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9829)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9830)), (long)l2), (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9831)), (long)l2), (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9832)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9833)), (long)l2))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9834)), (long)l2);
                                if (stringArray == null) break block8;
                            }
                            catch (2Q q) {
                                throw 39.a(q);
                            }
                            if (object2 != false) break block9;
                        }
                        catch (2Q q) {
                            throw 39.a(q);
                        }
                        object2 = true;
                        break block8;
                    }
                    object2 = false;
                }
                return (boolean)object2;
            }
            object = false;
        }
        return (boolean)object;
    }

    public static void 0(Object[] objectArray) {
        block10: {
            Object object;
            long l;
            block11: {
                CallSite callSite;
                String[] stringArray;
                boolean bl;
                block9: {
                    l = (Long)objectArray[2];
                    bl = (Boolean)objectArray[1];
                    l = a ^ l;
                    stringArray = 39.3();
                    CallSite callSite2 = 39.a("t", (Object)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9835)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9836)), (long)l), (Object)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9837)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9838)), (long)l), (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9839)), (long)l), (Object)((class_3965)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9840)), (long)l);
                    try {
                        try {
                            callSite = callSite2;
                            if (stringArray == null) break block9;
                            if (39.a("t", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9841)), (long)l) == false) break block10;
                        }
                        catch (2Q q) {
                            throw 39.a(q);
                        }
                        callSite = callSite2;
                    }
                    catch (2Q q) {
                        throw 39.a(q);
                    }
                }
                try {
                    object = 39.a("t", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9842)), (long)l);
                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9843)) <= l || stringArray == null) break block11;
                    if (object == false) break block10;
                }
                catch (2Q q) {
                    throw 39.a(q);
                }
                object = bl;
            }
            try {
                if (object != false) {
                    39.a("t", (Object)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9844)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9845)), (long)l), (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9846)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9847)), (long)l);
                }
            }
            catch (2Q q) {
                throw 39.a(q);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static void 7(Object[] var0) {
        block38: {
            block40: {
                block42: {
                    block39: {
                        block35: {
                            block37: {
                                block33: {
                                    block34: {
                                        var1_1 = (Long)var0[0];
                                        var4_2 = (Boolean)var0[2];
                                        var3_3 = (Boolean)var0[1];
                                        var1_1 = 39.a ^ var1_1;
                                        var5_4 = 39.3();
                                        try {
                                            try {
                                                v0 /* !! */  = var3_3;
                                                if (var5_4 == null) break block33;
                                                if (v0 /* !! */ ) break block34;
                                            }
                                            catch (2Q v1) {
                                                throw 39.a(v1);
                                            }
                                            39.a("\u00c1", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9848)), (long)var1_1), (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9849)), (long)var1_1);
                                        }
                                        catch (2Q v2) {
                                            throw 39.a(v2);
                                        }
                                    }
                                    v0 /* !! */  = var4_2;
                                }
                                try {
                                    block36: {
                                        try {
                                            try {
                                                try {
                                                    v3 = var5_4;
                                                    if (var1_1 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9850))) {
                                                        if (v3 == null) break block35;
                                                        if (v0 /* !! */ ) break block36;
                                                    }
                                                    ** GOTO lbl53
                                                }
                                                catch (2Q v4) {
                                                    throw 39.a(v4);
                                                }
                                                v5 = 39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9851)), (long)var1_1);
                                                if (var5_4 == null) break block37;
                                            }
                                            catch (2Q v6) {
                                                throw 39.a(v6);
                                            }
                                            if (39.a("\u00c9", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9852)), (long)var1_1) > 0) break block38;
                                        }
                                        catch (2Q v7) {
                                            throw 39.a(v7);
                                        }
                                    }
                                    v5 = 39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9853)), (long)var1_1);
                                }
                                catch (2Q v8) {
                                    throw 39.a(v8);
                                }
                            }
                            v0 /* !! */  = 39.a("t", (Object)39.a("\u00c9", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9854)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9855)), (long)var1_1);
                        }
                        try {
                            v3 = var5_4;
lbl53:
                            // 2 sources

                            if (v3 == null) break block39;
                            if (v0 /* !! */ ) break block38;
                        }
                        catch (2Q v9) {
                            throw 39.a(v9);
                        }
                        v0 /* !! */  = var3_3;
                    }
                    try {
                        try {
                            try {
                                try {
                                    if (v0 /* !! */ ) {
                                        v10 = 39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9856)), (long)var1_1);
                                        if (var5_4 == null) break block40;
                                    }
                                    ** GOTO lbl106
                                }
                                catch (2Q v11) {
                                    throw 39.a(v11);
                                }
                                if (39.a("\u00c9", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9857)), (long)var1_1) != null) {
                                }
                                ** GOTO lbl106
                            }
                            catch (2Q v12) {
                                throw 39.a(v12);
                            }
                            v10 = 39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9858)), (long)var1_1);
                            if (var5_4 == null) break block40;
                        }
                        catch (2Q v13) {
                            throw 39.a(v13);
                        }
                        if (39.a("t", (Object)39.a("\u00c9", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9859)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9860)), (long)var1_1) == 39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9861)), (long)var1_1)) {
                        }
                        ** GOTO lbl106
                    }
                    catch (2Q v14) {
                        throw 39.a(v14);
                    }
                    var6_5 = (class_3965)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9862)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9863)), (long)var1_1);
                    var7_6 = 39.a("t", (Object)var6_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9864)), (long)var1_1);
                    if (var1_1 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9865)) && 39.a("t", (Object)39.a("t", (Object)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9866)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9867)), (long)var1_1), (Object)var7_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9868)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9869)), (long)var1_1) == false) {
                        block41: {
                            var8_7 = 39.a("t", (Object)var6_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9870)), (long)var1_1);
                            try {
                                try {
                                    if (var5_4 == null) break block41;
                                    if (39.a("t", (Object)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9871)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9872)), (long)var1_1), (Object)var7_6, (Object)var8_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9873)), (long)var1_1) == false) break block42;
                                }
                                catch (2Q v15) {
                                    throw 39.a(v15);
                                }
                                39.a("t", (Object)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9874)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9875)), (long)var1_1), (Object)var7_6, (Object)var8_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9876)), (long)var1_1);
                            }
                            catch (2Q v16) {
                                throw 39.a(v16);
                            }
                        }
                        39.a("t", (Object)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9877)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9878)), (long)var1_1), (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9879)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9880)), (long)var1_1);
                    }
                }
                try {
                    if (var5_4 != null) break block38;
lbl106:
                    // 4 sources

                    v10 = 39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9881)), (long)var1_1);
                }
                catch (2Q v17) {
                    throw 39.a(v17);
                }
            }
            39.a("t", (Object)39.a("\u00c9", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9882)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9883)), (long)var1_1);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean 8(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            String[] stringArray;
            long l;
            class_1657 class_16572;
            block7: {
                class_16572 = (class_1657)objectArray[1];
                l = (Long)objectArray[0];
                l = a ^ l;
                stringArray = 39.3();
                try {
                    callSite = 39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9884)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9885)), (long)l);
                    if (stringArray == null) break block7;
                    if (callSite == null) return false;
                }
                catch (2Q q) {
                    throw 39.a(q);
                }
                callSite = class_16572;
            }
            try {
                if (callSite == null) {
                    return false;
                }
            }
            catch (2Q q) {
                throw 39.a(q);
            }
            CallSite callSite2 = 39.a("t", (Object)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9886)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9887)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9888)), (long)l);
            CallSite callSite3 = 39.a("t", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9889)), (long)l);
            CallSite callSite4 = 39.a("t", (Object)39.a("t", (Object)callSite2, (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9890)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9891)), (long)l);
            CallSite callSite5 = 39.a("t", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9892)), (long)l);
            CallSite callSite6 = 39.a("t", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9893)), (long)l);
            CallSite callSite7 = 39.a("t", (Object)new class_243((double)(-39.a("\u00e1", (double)39.a("\u00e1", (double)((double)callSite5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9894)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9895)), (long)l) * 39.a("\u00e1", (double)39.a("\u00e1", (double)((double)callSite6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9896)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9897)), (long)l)), (double)(-39.a("\u00e1", (double)39.a("\u00e1", (double)((double)callSite6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9898)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9899)), (long)l)), (double)(39.a("\u00e1", (double)39.a("\u00e1", (double)((double)callSite5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9900)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9901)), (long)l) * 39.a("\u00e1", (double)39.a("\u00e1", (double)((double)callSite6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9902)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9903)), (long)l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9904)), (long)l);
            reference var11_10 = 39.a("t", (Object)callSite7, (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9905)), (long)l);
            try {
                reference cfr_temp_0 = var11_10 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 39.class, 764));
                object = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                if (stringArray == null) return (boolean)object;
                if (object >= 0) break block8;
            }
            catch (2Q q) {
                throw 39.a(q);
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    public static boolean 3(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        long l;
        block4: {
            block5: {
                l = (Long)objectArray[1];
                l = a ^ l;
                String[] stringArray = 39.3();
                callSite2 = 39.a("t", (Object)((class_2338)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9906)), (long)l);
                try {
                    try {
                        callSite = 39.a("t", (Object)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9907)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9908)), (long)l), (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9909)), (long)l);
                        if (stringArray == null) break block4;
                        if (callSite != false) break block5;
                    }
                    catch (2Q q) {
                        throw 39.a(q);
                    }
                    return false;
                }
                catch (2Q q) {
                    throw 39.a(q);
                }
            }
            callSite = 39.a("t", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9910)), (long)l);
        }
        double d2 = (double)callSite;
        double d3 = (double)39.a("t", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9911)), (long)l);
        double d4 = (double)39.a("t", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9912)), (long)l);
        CallSite callSite3 = 39.a("t", (Object)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9913)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9914)), (long)l), null, (Object)new class_238(d2, d3, d4, d2 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 39.class, 765)), d3 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 39.class, 766)), d4 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 39.class, 767))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9915)), (long)l);
        39.a("t", (Object)callSite3, 39::8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9916)), (long)l);
        return (boolean)39.a("t", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9917)), (long)l);
    }

    public static void 3(Object[] objectArray) {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                boolean bl = (Boolean)objectArray[1];
                l = (Long)objectArray[2];
                l = a ^ l;
                String[] stringArray = 39.3();
                try {
                    try {
                        callSite = 39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9918)), (long)l);
                        if (stringArray == null) break block4;
                        39.a("t", (Object)39.a("\u00c9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9919)), (long)l), (Object)39.a("\u00c9", (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9920)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9921)), (long)l), (Object)((class_1297)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9922)), (long)l);
                        if (!bl) break block5;
                    }
                    catch (2Q q) {
                        throw 39.a(q);
                    }
                    callSite = 39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9923)), (long)l);
                }
                catch (2Q q) {
                    throw 39.a(q);
                }
            }
            39.a("t", (Object)39.a("\u00c9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9924)), (long)l), (Object)39.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9925)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9926)), (long)l);
        }
    }

    public static 4S 7(Object[] objectArray) {
        class_243 class_2432 = (class_243)objectArray[1];
        class_1297 class_12972 = (class_1297)objectArray[0];
        long l = (Long)objectArray[2];
        l = a ^ l;
        reference var5_4 = 39.a("\u00c9", (Object)class_2432, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9927)), (long)l) - 39.a("t", (Object)class_12972, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9928)), (long)l);
        reference var7_5 = 39.a("\u00c9", (Object)class_2432, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9929)), (long)l) - 39.a("t", (Object)class_12972, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9930)), (long)l);
        reference var9_6 = 39.a("\u00c9", (Object)class_2432, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9931)), (long)l) - 39.a("t", (Object)class_12972, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9932)), (long)l);
        double d2 = (double)39.a("\u00e1", (float)((float)(var5_4 * var5_4 + var9_6 * var9_6)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9933)), (long)l);
        return new 4S((double)39.a("\u00e1", (double)(39.a("\u00e1", (double)39.a("\u00e1", (double)var9_6, (double)var5_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9934)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9935)), (long)l) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 39.class, 768))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9936)), (long)l), (double)(-39.a("\u00e1", (double)39.a("\u00e1", (double)39.a("\u00e1", (double)var7_5, (double)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9937)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9938)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9939)), (long)l)));
    }

    private static boolean 8(class_1297 class_12972) {
        return class_12972 instanceof class_1542;
    }

    public static void 2(String[] stringArray) {
        5 = stringArray;
    }

    public static String[] 3() {
        return 5;
    }

    static {
        a.b804821ee8d998c32.a.init(39.class, 43);
        a = d.a(-7186700255899719137L, -701948345282605536L, MethodHandles.lookup().lookupClass()).a(82520797436747L);
        b = new Object[110];
        c = new String[110];
        39.a();
        if (39.3() == null) {
            39.2(new String[5]);
        }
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
            case 0 -> 35;
            case 1 -> 7;
            case 2 -> 45;
            case 3 -> 24;
            case 4 -> 55;
            case 5 -> 61;
            case 6 -> 32;
            case 7 -> 2;
            case 8 -> 4;
            case 9 -> 44;
            case 10 -> 47;
            case 11 -> 21;
            case 12 -> 49;
            case 13 -> 50;
            case 14 -> 52;
            case 15 -> 40;
            case 16 -> 42;
            case 17 -> 27;
            case 18 -> 11;
            case 19 -> 43;
            case 20 -> 13;
            case 21 -> 20;
            case 22 -> 36;
            case 23 -> 1;
            case 24 -> 10;
            case 25 -> 28;
            case 26 -> 12;
            case 27 -> 39;
            case 28 -> 9;
            case 29 -> 34;
            case 30 -> 53;
            case 31 -> 57;
            case 32 -> 25;
            case 33 -> 60;
            case 34 -> 6;
            case 35 -> 41;
            case 36 -> 59;
            case 37 -> 22;
            case 38 -> 58;
            case 39 -> 30;
            case 40 -> 51;
            case 41 -> 29;
            case 42 -> 37;
            case 43 -> 0;
            case 44 -> 19;
            case 45 -> 54;
            case 46 -> 18;
            case 47 -> 17;
            case 48 -> 8;
            case 49 -> 5;
            case 50 -> 38;
            case 51 -> 62;
            case 52 -> 31;
            case 53 -> 15;
            case 54 -> 46;
            case 55 -> 48;
            case 56 -> 23;
            case 57 -> 14;
            case 58 -> 56;
            case 59 -> 26;
            case 60 -> 3;
            case 61 -> 33;
            case 62 -> 16;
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
        39.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6418);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6419);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6420);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6421);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6422);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6423);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6424);
        objectArray[7] = Double.TYPE;
        39.c[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6425);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6426);
        objectArray[9] = Boolean.TYPE;
        39.c[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6427);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6428);
        objectArray[11] = Integer.TYPE;
        39.c[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6429);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6430);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6431);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6432);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6433);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6434);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6435);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6436);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6437);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6438);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6439);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6440);
        objectArray[23] = Void.TYPE;
        39.c[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6441);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6442);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6443);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6444);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6445);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6446);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6447);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6448);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6449);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6450);
        objectArray[33] = Float.TYPE;
        39.c[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6451);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6452);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6453);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6454);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6455);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6456);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6457);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6458);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6459);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6460);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6461);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6462);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6463);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6464);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6465);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6466);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6467);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6468);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6469);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6470);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6471);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6472);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6473);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6474);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6475);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6476);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6477);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6478);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6479);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6480);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6481);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6482);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6483);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6484);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6485);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6486);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6487);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6488);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6489);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6490);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6491);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6492);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6493);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6494);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6495);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6496);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6497);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6498);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6499);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6500);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6501);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6502);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6503);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6504);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6505);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6506);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6507);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6508);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6509);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6510);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6511);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6512);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6513);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6514);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6515);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6516);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6517);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6518);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6519);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6520);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6521);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6522);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6523);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6524);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6525);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6526);
        Object[] objectArray2 = objectArray;
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6527);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 39.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                39.b[n] = clazz = Class.forName(c[n]);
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
        int n = 39.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 39.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 39.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 39.a(clazz3, string2, clazz2)) != null) {
                    39.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 39.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        39.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6528))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 39.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9940), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6529)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        int n = 39.a(l, l2);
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
                clazz3 = 39.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 39.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 39.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        39.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6530))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 39.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9941), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 39.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        39.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6531))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 39.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 39.class, 9942), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6532)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6533));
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
            if (c == '\u00c9' || c == '\u00c1' || c == '\u00a4' || c == '\u00a2') {
                field = 39.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c1' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 39.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 't' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00e1' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6534)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6535)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6536)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 39.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6537)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6538)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 39.class, 6539)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(39.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

