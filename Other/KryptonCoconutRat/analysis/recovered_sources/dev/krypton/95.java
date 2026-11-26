/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2F;
import dev.krypton.2Q;
import dev.krypton.7n;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 95 {
    private static final long a = d.a(-6750685156720419870L, 5583301519185278407L, MethodHandles.lookup().lookupClass()).a(70751753802608L);
    private static final Object[] b = new Object[32];
    private static final String[] c = new String[32];
    private static transient /* synthetic */ String gsqauoXTvA = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 95() {
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static List 3(Object[] var0) {
        block8: {
            var6_1 = ((Float)var0[3]).floatValue();
            var1_2 = ((Float)var0[2]).floatValue();
            var5_3 = (List)var0[1];
            var2_4 = (Long)var0[4];
            var7_5 = ((var2_4 = 95.a ^ var2_4) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47304))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47305));
            var10_6 = new HashMap<K, V>();
            var11_7 = new HashMap<K, V>();
            var12_8 = new HashMap<K, V>();
            var9_9 = 2F.2();
            var13_10 = 95.a("B", (Object)((List)var0[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47306)), (long)var2_4);
            while (95.a("B", (Object)var13_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47307)), (long)var2_4) != false) {
                v0 = (7n)95.a("B", (Object)var13_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47308)), (long)var2_4);
                if (var9_9 == null) ** GOTO lbl32
                var14_11 = v0;
                95.a("B", var10_6, (Object)95.a("\u00e7", (Object)var14_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47309)), (long)var2_4), (Object)var14_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47310)), (long)var2_4);
                if (var9_9 != null) continue;
                v1 /* !! */  = (CallSite)4;
                if (var2_4 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47311))) {
                    0Z.7(new String[v1 /* !! */ ]);
                    break;
                }
                ** GOTO lbl28
            }
            var13_10 = 95.a("B", (Object)var5_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47312)), (long)var2_4);
            block3: while (true) {
                v1 /* !! */  = 95.a("B", (Object)var13_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47313)), (long)var2_4);
lbl28:
                // 2 sources

                if (v1 /* !! */  == false) ** GOTO lbl36
                v2 = 95.a("B", (Object)var13_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47314)), (long)var2_4);
                do {
                    v0 = (7n)v2;
lbl32:
                    // 2 sources

                    var14_11 = v0;
                    95.a("B", var11_7, (Object)95.a("\u00e7", (Object)var14_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47315)), (long)var2_4), (Object)var14_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47316)), (long)var2_4);
                    if (var9_9 != null) continue block3;
lbl36:
                    // 2 sources

                    v2 = new ArrayList<E>((int)95.a("B", (Object)var5_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47317)), (long)var2_4));
                } while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47318)) < var2_4);
                break;
            }
            var13_10 = v2;
            var14_11 = 95.a("B", (Object)var5_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47319)), (long)var2_4);
            block5: while (95.a("B", (Object)var14_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47320)), (long)var2_4) != false) {
                var15_12 = (7n)95.a("B", (Object)var14_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47321)), (long)var2_4);
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47322)) <= var2_4) ** GOTO lbl58
                do {
                    v3 = var13_10;
                    if (var9_9 == null) break block8;
                    v4 = new Object[7];
                    v4[6] = var7_5;
                    v4[5] = Float.valueOf(var6_1);
                    v4[4] = Float.valueOf(var1_2);
                    v4[3] = var12_8;
                    v4[2] = var11_7;
                    v4[1] = var10_6;
                    v4[0] = var15_12;
                    95.a("B", (Object)v3, (Object)95.a("\u00f3", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47323)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47324)), (long)var2_4);
lbl58:
                    // 2 sources

                    if (var9_9 != null) continue block5;
                } while (var2_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47325)));
                break;
                catch (2Q v5) {
                    throw 95.a(v5);
                }
            }
            v3 = var13_10;
        }
        return v3;
    }

    private static 7n 2(Object[] objectArray) {
        7n n;
        long l;
        7n n2;
        Map map;
        block59: {
            reference var14_12;
            block60: {
                float f;
                block75: {
                    Object object;
                    CallSite callSite;
                    7n n3;
                    block74: {
                        7n n4;
                        long l2;
                        float f2;
                        Map map2;
                        Map map3;
                        block65: {
                            CallSite callSite2;
                            block64: {
                                7n n5;
                                Map map4;
                                block66: {
                                    7n n6;
                                    String[] stringArray;
                                    block62: {
                                        float f3;
                                        block63: {
                                            float f4;
                                            block61: {
                                                7n n7;
                                                block57: {
                                                    block58: {
                                                        map3 = (Map)objectArray[1];
                                                        map2 = (Map)objectArray[2];
                                                        map = (Map)objectArray[3];
                                                        n2 = (7n)objectArray[0];
                                                        f2 = ((Float)objectArray[4]).floatValue();
                                                        f = ((Float)objectArray[5]).floatValue();
                                                        l = (Long)objectArray[6];
                                                        l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47326))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47327));
                                                        stringArray = 2F.2();
                                                        7n n8 = (7n)((Object)95.a("B", (Object)map, (Object)95.a("\u00e7", (Object)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47328)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47329)), (long)l));
                                                        try {
                                                            try {
                                                                n7 = n8;
                                                                if (stringArray == null) break block57;
                                                                if (n7 == null) break block58;
                                                            }
                                                            catch (2Q q) {
                                                                throw 95.a(q);
                                                            }
                                                            return n8;
                                                        }
                                                        catch (2Q q) {
                                                            throw 95.a(q);
                                                        }
                                                    }
                                                    n7 = (7n)((Object)95.a("B", (Object)map3, (Object)95.a("\u00e7", (Object)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47330)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47331)), (long)l));
                                                }
                                                n6 = n7;
                                                var14_12 = 95.a("\u00e7", (Object)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47332)), (long)l);
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    n = n2;
                                                                                    if (stringArray == null) break block59;
                                                                                    if (95.a("\u00e7", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47333)), (long)l) == false) break block60;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 95.a(q);
                                                                                }
                                                                                n = n6;
                                                                                if (stringArray == null) break block59;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 95.a(q);
                                                                            }
                                                                            if (n == null) break block60;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 95.a(q);
                                                                        }
                                                                        n = n6;
                                                                        if (stringArray == null) break block59;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 95.a(q);
                                                                    }
                                                                    if (95.a("\u00e7", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47334)), (long)l) == false) break block60;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 95.a(q);
                                                                }
                                                                n = n2;
                                                                if (stringArray == null) break block59;
                                                            }
                                                            catch (2Q q) {
                                                                throw 95.a(q);
                                                            }
                                                            if (!(95.a("\u00f3", (float)(95.a("\u00e7", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47335)), (long)l) - 95.a("\u00e7", (Object)n6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47336)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47337)), (long)l) < ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 95.class, 913)))) break block60;
                                                        }
                                                        catch (2Q q) {
                                                            throw 95.a(q);
                                                        }
                                                        n = n2;
                                                        if (stringArray == null) break block59;
                                                    }
                                                    catch (2Q q) {
                                                        throw 95.a(q);
                                                    }
                                                    if (!(95.a("\u00f3", (float)(95.a("\u00e7", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47338)), (long)l) - 95.a("\u00e7", (Object)n6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47339)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47340)), (long)l) < ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 95.class, 914)))) break block60;
                                                }
                                                catch (2Q q) {
                                                    throw 95.a(q);
                                                }
                                                f4 = f2 - 95.a("\u00e7", (Object)n6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47341)), (long)l) - 95.a("\u00e7", (Object)n6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47342)), (long)l);
                                                try {
                                                    try {
                                                        f3 = f4;
                                                        if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47343)) || stringArray == null) break block61;
                                                        if (!(f3 >= ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 95.class, 915)))) break block62;
                                                    }
                                                    catch (2Q q) {
                                                        throw 95.a(q);
                                                    }
                                                    f3 = f4;
                                                }
                                                catch (2Q q) {
                                                    throw 95.a(q);
                                                }
                                            }
                                            try {
                                                try {
                                                    if (stringArray == null) break block63;
                                                    if (!(f3 <= ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 95.class, 916)))) break block62;
                                                }
                                                catch (2Q q) {
                                                    throw 95.a(q);
                                                }
                                                f3 = f - 95.a("\u00e7", (Object)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47344)), (long)l) - f4;
                                            }
                                            catch (2Q q) {
                                                throw 95.a(q);
                                            }
                                        }
                                        var14_12 = (reference)f3;
                                        if (stringArray != null) break block75;
                                    }
                                    n3 = null;
                                    callSite = 95.a("B", (Object)95.a("B", (Object)map3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47345)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47346)), (long)l);
                                    while (95.a("B", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47347)), (long)l) != false) {
                                        block73: {
                                            7n n8;
                                            block71: {
                                                CallSite callSite3;
                                                7n n10;
                                                block69: {
                                                    CallSite callSite4;
                                                    CallSite callSite5;
                                                    CallSite callSite6;
                                                    block70: {
                                                        reference v25;
                                                        block68: {
                                                            reference v22;
                                                            block67: {
                                                                callSite2 = 95.a("B", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47348)), (long)l);
                                                                if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47349))) break block64;
                                                                n4 = (7n)((Object)callSite2);
                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47350)) < l) break block65;
                                                                n10 = n4;
                                                                try {
                                                                    try {
                                                                        map4 = map2;
                                                                        n5 = n10;
                                                                        if (stringArray == null) break block66;
                                                                        v22 = 95.a("B", (Object)map4, (Object)95.a("\u00e7", (Object)n5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47351)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47352)), (long)l);
                                                                        if (stringArray == null) break block67;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 95.a(q);
                                                                    }
                                                                    if (v22 == false) continue;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 95.a(q);
                                                                }
                                                                try {
                                                                    v25 = 95.a("\u00e7", (Object)n10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47353)), (long)l);
                                                                    if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47354)) || stringArray == null) break block68;
                                                                    reference v22 = v25 - 95.a("\u00e7", (Object)n6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47355)), (long)l);
                                                                    v22 = v22 == 0 ? 0 : (v22 > 0 ? 1 : -1);
                                                                }
                                                                catch (2Q q) {
                                                                    throw 95.a(q);
                                                                }
                                                            }
                                                            if (v22 >= 0) continue;
                                                            try {
                                                                callSite6 = 95.a("\u00e7", (Object)n10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47356)), (long)l);
                                                                if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47357))) break block69;
                                                                callSite5 = 95.a("\u00e7", (Object)n6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47358)), (long)l);
                                                                if (stringArray == null) break block70;
                                                                v25 = 95.a("\u00f3", (float)(callSite6 - callSite5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47359)), (long)l);
                                                            }
                                                            catch (2Q q) {
                                                                throw 95.a(q);
                                                            }
                                                        }
                                                        try {
                                                            if (v25 > ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 95.class, 917))) {
                                                                continue;
                                                            }
                                                        }
                                                        catch (2Q q) {
                                                            throw 95.a(q);
                                                        }
                                                        CallSite callSite5 = 95.a("\u00e7", (Object)n10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47360)), (long)l);
                                                        callSite5 = 95.a("\u00e7", (Object)n10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47361)), (long)l);
                                                    }
                                                    callSite6 = callSite3 = callSite4 + callSite5;
                                                }
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47362)) >= l) {
                                                    try {
                                                        if (callSite3 > 95.a("\u00e7", (Object)n6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47363)), (long)l) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 95.class, 918))) {
                                                            continue;
                                                        }
                                                    }
                                                    catch (2Q q) {
                                                        throw 95.a(q);
                                                    }
                                                }
                                                try {
                                                    block72: {
                                                        try {
                                                            try {
                                                                n8 = n3;
                                                                if (stringArray == null) break block71;
                                                                if (n8 == null) break block72;
                                                            }
                                                            catch (2Q q) {
                                                                throw 95.a(q);
                                                            }
                                                            if (!(callSite3 > 95.a("\u00e7", (Object)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47364)), (long)l) + 95.a("\u00e7", (Object)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47365)), (long)l))) break block73;
                                                        }
                                                        catch (2Q q) {
                                                            throw 95.a(q);
                                                        }
                                                    }
                                                    n8 = n10;
                                                }
                                                catch (2Q q) {
                                                    throw 95.a(q);
                                                }
                                            }
                                            n3 = n8;
                                        }
                                        if (stringArray != null) continue;
                                    }
                                    try {
                                        try {
                                            object = n3;
                                            if (stringArray == null) break block74;
                                            if (object == null) break block75;
                                        }
                                        catch (2Q q) {
                                            throw 95.a(q);
                                        }
                                        map4 = map2;
                                        n5 = n3;
                                    }
                                    catch (2Q q) {
                                        throw 95.a(q);
                                    }
                                }
                                callSite2 = 95.a("B", (Object)map4, (Object)95.a("\u00e7", n5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47366)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47367)), (long)l);
                            }
                            n4 = (7n)((Object)callSite2);
                        }
                        Object[] objectArray2 = new Object[7];
                        objectArray2[6] = l2;
                        objectArray2[5] = Float.valueOf(f);
                        objectArray2[4] = Float.valueOf(f2);
                        objectArray2[3] = map;
                        objectArray2[2] = map2;
                        objectArray2[1] = map3;
                        objectArray2[0] = n4;
                        object = 95.a("\u00f3", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47368)), (long)l);
                    }
                    callSite = object;
                    var14_12 += 95.a("\u00e7", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47369)), (long)l) + 95.a("\u00e7", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47370)), (long)l) - 95.a("\u00e7", (Object)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47371)), (long)l) - 95.a("\u00e7", (Object)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47372)), (long)l);
                }
                var14_12 = 95.a("\u00f3", (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 95.class, 919)), (float)95.a("\u00f3", (float)var14_12, (float)(f - 95.a("\u00e7", (Object)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47373)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47374)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47375)), (long)l);
            }
            n = new 7n((String)((Object)95.a("\u00e7", (Object)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47376)), (long)l)), (float)var14_12, (float)95.a("\u00e7", (Object)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47377)), (long)l), (float)95.a("\u00e7", (Object)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47378)), (long)l), (boolean)95.a("\u00e7", (Object)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47379)), (long)l));
        }
        7n n11 = n;
        95.a("B", (Object)map, (Object)95.a("\u00e7", (Object)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47380)), (long)l), (Object)n11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47381)), (long)l);
        return n11;
    }

    static {
        95.a();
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
            case 0 -> 40;
            case 1 -> 52;
            case 2 -> 26;
            case 3 -> 4;
            case 4 -> 47;
            case 5 -> 24;
            case 6 -> 28;
            case 7 -> 49;
            case 8 -> 13;
            case 9 -> 63;
            case 10 -> 46;
            case 11 -> 17;
            case 12 -> 50;
            case 13 -> 9;
            case 14 -> 21;
            case 15 -> 0;
            case 16 -> 45;
            case 17 -> 11;
            case 18 -> 62;
            case 19 -> 58;
            case 20 -> 43;
            case 21 -> 19;
            case 22 -> 60;
            case 23 -> 61;
            case 24 -> 2;
            case 25 -> 5;
            case 26 -> 39;
            case 27 -> 37;
            case 28 -> 27;
            case 29 -> 16;
            case 30 -> 57;
            case 31 -> 6;
            case 32 -> 56;
            case 33 -> 34;
            case 34 -> 42;
            case 35 -> 29;
            case 36 -> 14;
            case 37 -> 51;
            case 38 -> 1;
            case 39 -> 22;
            case 40 -> 3;
            case 41 -> 53;
            case 42 -> 7;
            case 43 -> 15;
            case 44 -> 10;
            case 45 -> 59;
            case 46 -> 44;
            case 47 -> 25;
            case 48 -> 30;
            case 49 -> 36;
            case 50 -> 48;
            case 51 -> 31;
            case 52 -> 55;
            case 53 -> 33;
            case 54 -> 32;
            case 55 -> 38;
            case 56 -> 12;
            case 57 -> 20;
            case 58 -> 18;
            case 59 -> 35;
            case 60 -> 41;
            case 61 -> 54;
            case 62 -> 23;
            default -> 8;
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
        95.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29071);
        objectArray[1] = Float.TYPE;
        95.c[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29072);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29073);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29074);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29075);
        objectArray[5] = Boolean.TYPE;
        95.c[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29076);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29077);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29078);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29079);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29080);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29081);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29082);
        objectArray[12] = Integer.TYPE;
        95.c[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29083);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29084);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29085);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29086);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29087);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29088);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29089);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29090);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29091);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29092);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29093);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29094);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29095);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29096);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29097);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29098);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29099);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29100);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29101);
        Object[] objectArray2 = objectArray;
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29102);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 95.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                95.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 95.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 95.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 95.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 95.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 95.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 95.a(clazz3, string2, clazz2)) != null) {
                    95.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 95.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        95.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29103))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 95.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47382), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29104)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 95.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 95.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 95.a(l, l2);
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
                clazz3 = 95.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 95.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 95.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        95.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29105))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 95.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47383), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 95.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        95.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29106))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 95.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 95.class, 47384), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29107)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29108));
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
            if (c == '\u00e7' || c == '\u00c2' || c == '\u00ef' || c == '\u00f1') {
                field = 95.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e7' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ef' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 95.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'B' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00f3' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29109)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29110)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29111)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 95.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29112)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29113)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 95.class, 29114)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(95.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

