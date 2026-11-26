/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.2Q;
import dev.krypton.3P;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 2F {
    private static final Map 3;
    private static final Map 0;
    private static final Map 8;
    private static final Map 5;
    private static final Set 7;
    private static String[] 9;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String fwrGjAOpaL = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public static void 6(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        2F.a("P", (Object)2F.a("\u00ee", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4807)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4808)), (long)l);
    }

    public static Iterable 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 2F.a("\u00ee", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4809)), (long)l);
    }

    public static boolean 4(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = a ^ l;
        return (boolean)2F.a("P", (Object)2F.a("\u00ee", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4810)), (long)l), (Object)objectArray[0], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4811)), (long)l);
    }

    private static void 2(Object[] objectArray) {
        long l = (Long)objectArray[1];
        int n = (Integer)objectArray[4];
        Map map = (Map)objectArray[0];
        String string = (String)objectArray[2];
        int n2 = (Integer)objectArray[3];
        l = a ^ l;
        int[] nArray = (int[])2F.a("P", (Object)map, (Object)string, 2F::7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4812)), (long)l);
        nArray[0] = n2;
        nArray[1] = n;
    }

    public static void 0(Object[] objectArray) {
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[5];
        String string = (String)objectArray[0];
        int n3 = (Integer)objectArray[4];
        long l = (Long)objectArray[2];
        int n4 = (Integer)objectArray[3];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4813))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4814));
        2F.a("P", (Object)2F.a("\u00ee", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4815)), (long)l), (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4816)), (long)l);
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = n2;
        objectArray2[3] = n3;
        objectArray2[2] = string;
        objectArray2[1] = l2;
        objectArray2[0] = 2F.a("\u00ee", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4817)), (long)l);
        2F.a("\u00d1", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4818)), (long)l);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = n4;
        objectArray3[3] = n;
        objectArray3[2] = string;
        objectArray3[1] = l2;
        objectArray3[0] = 2F.a("\u00ee", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4819)), (long)l);
        2F.a("\u00d1", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4820)), (long)l);
    }

    public static void 8(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = a ^ l;
        2F.a("P", (Object)2F.a("\u00ee", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4821)), (long)l), (Object)objectArray[0], (Object)objectArray[2], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4822)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static void 3(Object[] var0) {
        block14: {
            block12: {
                var1_1 = (String)var0[2];
                var5_2 = (Integer)var0[1];
                var4_3 = (int[][])var0[3];
                var2_4 = (Long)var0[0];
                var6_5 = (var2_4 << 16 | (long)var5_2 << 48 >>> 48) ^ 2F.a;
                var8_6 = 2F.2();
                try {
                    block13: {
                        try {
                            try {
                                try {
                                    v0 /* !! */  = var4_3;
                                    if (var8_6 == null) break block12;
                                    if (v0 /* !! */  == null) break block13;
                                }
                                catch (2Q v1) {
                                    throw 2F.a(v1);
                                }
                                v2 /* !! */  = var4_3;
                                if (var8_6 == null) break block14;
                            }
                            catch (2Q v3) {
                                throw 2F.a(v3);
                            }
                            if (v2 /* !! */ .length == 0) {
                            }
                            ** GOTO lbl37
                        }
                        catch (2Q v4) {
                            throw 2F.a(v4);
                        }
                    }
                    v0 /* !! */  = (int[][])2F.a("P", (Object)2F.a("\u00ee", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4823)), (long)var6_5), (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4824)), (long)var6_5);
                }
                catch (2Q v5) {
                    throw 2F.a(v5);
                }
            }
            try {
                v2 /* !! */  = (int[][])var8_6;
                if (var2_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4825)) || v2 /* !! */  != null) break block14;
lbl37:
                // 2 sources

                v2 /* !! */  = (int[][])2F.a("P", (Object)2F.a("\u00ee", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4826)), (long)var6_5), (Object)var1_1, (Object)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4827)), (long)var6_5);
            }
            catch (2Q v6) {
                throw 2F.a(v6);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static boolean 5(Object[] var0) {
        block23: {
            var3_1 = (Double)var0[1];
            var5_2 = (Long)var0[2];
            var1_3 = (Double)var0[0];
            var5_2 = 2F.a ^ var5_2;
            var7_4 = 2F.2();
            var8_5 = 2F.a("P", (Object)2F.a("P", (Object)2F.a("\u00ee", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4828)), (long)var5_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4829)), (long)var5_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4830)), (long)var5_2);
            block18: while (true) {
                try {
                    if (2F.a("P", (Object)var8_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4831)), (long)var5_2) == false) break;
                    v0 = 2F.a("P", (Object)var8_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4832)), (long)var5_2);
                }
                catch (2Q v1) {
                    throw 2F.a(v1);
                }
                block19: while (true) {
                    var9_6 = (Map.Entry)v0;
                    do {
                        block24: {
                            v2 = 2F.a("\u00ee", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4833)), (long)var5_2);
                            if (var7_4 == null) ** GOTO lbl31
                            try {
                                v3 /* !! */  = 2F.a("P", (Object)v2, (Object)2F.a("P", (Object)var9_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4834)), (long)var5_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4835)), (long)var5_2);
                                if (var7_4 == null) break block23;
                                if (v3 /* !! */ ) break block24;
                            }
                            catch (2Q v4) {
                                throw 2F.a(v4);
                            }
                            if (var5_2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4836))) continue block18;
                        }
                        block21: while (true) {
                            v2 = 2F.a("P", (Object)var9_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4837)), (long)var5_2);
lbl31:
                            // 2 sources

                            var11_8 = var10_7 = (int[][])v2;
                            var12_9 = var11_8.length;
                            var13_10 = 0;
                            while (var13_10 < var12_9) {
                                block25: {
                                    block26: {
                                        block27: {
                                            block30: {
                                                block29: {
                                                    block28: {
                                                        v0 = var11_8[var13_10];
                                                        if (var7_4 == null) continue block19;
                                                        var14_11 = v0;
                                                        if (var5_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4838))) continue block21;
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        v5 = var7_4;
                                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4839)) < var5_2) break block25;
                                                                        if (v5 == null) break block26;
                                                                        if (!(var1_3 >= (double)var14_11[0])) break block27;
                                                                    }
                                                                    catch (2Q v6) {
                                                                        throw 2F.a(v6);
                                                                    }
                                                                    v7 = var1_3;
                                                                    v8 = var14_11;
                                                                    v9 = 0;
                                                                    if (var5_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4840)) || var7_4 == null) break block28;
                                                                }
                                                                catch (2Q v10) {
                                                                    throw 2F.a(v10);
                                                                }
                                                                if (!(v7 < (double)(v8[v9] + var14_11[2]))) break block27;
                                                            }
                                                            catch (2Q v11) {
                                                                throw 2F.a(v11);
                                                            }
                                                            v7 = var3_1;
                                                            v8 = var14_11;
                                                            v9 = 1;
                                                        }
                                                        catch (2Q v12) {
                                                            throw 2F.a(v12);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            v13 = (double)v8[v9];
                                                            if (var5_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4841)) || var7_4 == null) break block29;
                                                            if (!(v7 >= v13)) break block27;
                                                        }
                                                        catch (2Q v14) {
                                                            throw 2F.a(v14);
                                                        }
                                                        v7 = var3_1;
                                                        v13 = (double)(var14_11[1] + var14_11[3]);
                                                    }
                                                    catch (2Q v15) {
                                                        throw 2F.a(v15);
                                                    }
                                                }
                                                try {
                                                    cfr_temp_0 = v7 - v13;
                                                    v16 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                    if (var7_4 == null) break block30;
                                                    if (v16 >= 0) break block27;
                                                }
                                                catch (2Q v17) {
                                                    throw 2F.a(v17);
                                                }
                                                v16 = (double)true;
                                            }
                                            return (boolean)v16;
                                        }
                                        ++var13_10;
                                    }
                                    v5 = var7_4;
                                }
                                if (v5 != null) continue;
                            }
                            break;
                        }
                    } while (var5_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4842)));
                    break;
                }
                if (var7_4 == null) break;
            }
            v3 /* !! */  = false;
        }
        return v3 /* !! */ ;
    }

    public static void 5(Object[] objectArray) {
        block9: {
            int n;
            int n2;
            int n3;
            int n4;
            3P p;
            long l;
            block15: {
                block13: {
                    int[] nArray;
                    block12: {
                        int[] nArray2;
                        String[] stringArray;
                        block14: {
                            block11: {
                                int[] nArray3;
                                block10: {
                                    Object object;
                                    3P p2;
                                    int n5;
                                    int n6;
                                    block8: {
                                        n6 = (Integer)objectArray[2];
                                        n5 = (Integer)objectArray[3];
                                        l = (Long)objectArray[0];
                                        String string = (String)objectArray[1];
                                        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4843))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4844));
                                        Object[] objectArray2 = new Object[5];
                                        objectArray2[4] = n5;
                                        objectArray2[3] = n6;
                                        objectArray2[2] = string;
                                        objectArray2[1] = l2;
                                        objectArray2[0] = 2F.a("\u00ee", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4845)), (long)l);
                                        2F.a("\u00d1", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4846)), (long)l);
                                        p2 = (3P)((Object)2F.a("P", (Object)2F.a("\u00ee", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4847)), (long)l), (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4848)), (long)l));
                                        stringArray = 2F.2();
                                        try {
                                            try {
                                                object = p2;
                                                if (stringArray == null) break block8;
                                                if (object == null) break block9;
                                            }
                                            catch (2Q q) {
                                                throw 2F.a(q);
                                            }
                                            object = 2F.a("P", (Object)2F.a("\u00ee", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4849)), (long)l), (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4850)), (long)l);
                                        }
                                        catch (2Q q) {
                                            throw 2F.a(q);
                                        }
                                    }
                                    nArray2 = (int[])object;
                                    try {
                                        p = p2;
                                        n4 = n6;
                                        n3 = n5;
                                        nArray3 = nArray2;
                                        if (stringArray == null) break block10;
                                        if (nArray3 == null) break block11;
                                    }
                                    catch (2Q q) {
                                        throw 2F.a(q);
                                    }
                                    nArray3 = nArray2;
                                }
                                n2 = nArray3[0];
                                break block14;
                            }
                            n2 = 0;
                        }
                        try {
                            nArray = nArray2;
                            if (stringArray == null) break block12;
                            if (nArray == null) break block13;
                        }
                        catch (2Q q) {
                            throw 2F.a(q);
                        }
                        nArray = nArray2;
                    }
                    n = nArray[1];
                    break block15;
                }
                n = 0;
            }
            2F.a("P", (Object)p, (int)n4, (int)n3, (int)n2, (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4851)), (long)l);
        }
    }

    public static Map 7(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = ((long)n << 48 | l << 16 >>> 16) ^ a;
        return 2F.a("\u00ee", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4852)), (long)l2);
    }

    public static Map 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 2F.a("\u00ee", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4853)), (long)l);
    }

    private static int[] 7(String string) {
        return new int[2];
    }

    static {
        a = d.a(5661623676382387162L, -6687388049641044088L, MethodHandles.lookup().lookupClass()).a(116130160195129L);
        b = new Object[32];
        c = new String[32];
        2F.a();
        3 = new LinkedHashMap();
        0 = new LinkedHashMap();
        8 = new LinkedHashMap();
        2F.9(new String[2]);
        5 = new LinkedHashMap();
        7 = new LinkedHashSet();
    }

    public static void 9(String[] stringArray) {
        9 = stringArray;
    }

    public static String[] 2() {
        return 9;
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
            case 0 -> 62;
            case 1 -> 31;
            case 2 -> 41;
            case 3 -> 52;
            case 4 -> 44;
            case 5 -> 34;
            case 6 -> 23;
            case 7 -> 14;
            case 8 -> 19;
            case 9 -> 58;
            case 10 -> 15;
            case 11 -> 36;
            case 12 -> 3;
            case 13 -> 50;
            case 14 -> 16;
            case 15 -> 10;
            case 16 -> 59;
            case 17 -> 7;
            case 18 -> 45;
            case 19 -> 61;
            case 20 -> 56;
            case 21 -> 11;
            case 22 -> 29;
            case 23 -> 60;
            case 24 -> 49;
            case 25 -> 46;
            case 26 -> 48;
            case 27 -> 17;
            case 28 -> 18;
            case 29 -> 51;
            case 30 -> 37;
            case 31 -> 33;
            case 32 -> 57;
            case 33 -> 12;
            case 34 -> 40;
            case 35 -> 4;
            case 36 -> 30;
            case 37 -> 42;
            case 38 -> 26;
            case 39 -> 2;
            case 40 -> 53;
            case 41 -> 28;
            case 42 -> 6;
            case 43 -> 22;
            case 44 -> 1;
            case 45 -> 38;
            case 46 -> 27;
            case 47 -> 55;
            case 48 -> 39;
            case 49 -> 13;
            case 50 -> 47;
            case 51 -> 54;
            case 52 -> 8;
            case 53 -> 0;
            case 54 -> 25;
            case 55 -> 21;
            case 56 -> 63;
            case 57 -> 35;
            case 58 -> 20;
            case 59 -> 9;
            case 60 -> 43;
            case 61 -> 32;
            case 62 -> 24;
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
        2F.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4030);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4031);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4032);
        objectArray[3] = Void.TYPE;
        2F.c[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4033);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4034);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4035);
        objectArray[6] = Boolean.TYPE;
        2F.c[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4036);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4037);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4038);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4039);
        objectArray[10] = Integer.TYPE;
        2F.c[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4040);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4041);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4042);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4043);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4044);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4045);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4046);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4047);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4048);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4049);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4050);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4051);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4052);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4053);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4054);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4055);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4056);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4057);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4058);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4059);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4060);
        Object[] objectArray2 = objectArray;
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4061);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 2F.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                2F.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 2F.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 2F.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 2F.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 2F.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 2F.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 2F.a(clazz3, string2, clazz2)) != null) {
                    2F.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 2F.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        2F.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4062))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 2F.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4854), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4063)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 2F.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 2F.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 2F.a(l, l2);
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
                clazz3 = 2F.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 2F.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 2F.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        2F.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4064))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 2F.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4855), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 2F.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        2F.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4065))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 2F.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2F.class, 4856), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4066)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4067));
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
            if (c == 'B' || c == 'v' || c == '\u00ee' || c == 'k') {
                field = 2F.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'B' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'v' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 2F.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'P' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00d1' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4068)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4069)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4070)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 2F.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4071)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4072)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2F.class, 4073)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(2F.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

