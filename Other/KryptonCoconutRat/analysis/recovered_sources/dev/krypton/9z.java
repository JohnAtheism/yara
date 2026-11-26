/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.1u;
import dev.krypton.2Q;
import dev.krypton.Constants;
import dev.krypton.d;
import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_10192;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import net.minecraft.class_9304;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 9z {
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String XhFdchXXIz = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public static boolean 8(Object[] objectArray) {
        long l;
        long l2;
        class_1799 class_17992;
        long l3;
        class_5321 class_53212;
        block3: {
            Object object;
            block2: {
                class_53212 = (class_5321)objectArray[1];
                l3 = (Long)objectArray[2];
                class_17992 = (class_1799)objectArray[0];
                long l4 = l3 = a ^ l3;
                l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50218))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50219));
                l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50220))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50221));
                0Z[] zArray = 1u.5();
                try {
                    object = 9z.a("\u00f2", (Object)class_17992, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50222)), (long)l3);
                    if (zArray != null) break block2;
                    if (object == false) break block3;
                }
                catch (2Q q) {
                    throw 9z.a(q);
                }
                object = false;
            }
            return (boolean)object;
        }
        Object2IntArrayMap object2IntArrayMap = new Object2IntArrayMap();
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = object2IntArrayMap;
        objectArray2[1] = class_17992;
        objectArray2[0] = l;
        9z.a("Y", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50223)), (long)l3);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = class_53212;
        objectArray3[1] = object2IntArrayMap;
        objectArray3[0] = l2;
        return (boolean)9z.a("Y", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50224)), (long)l3);
    }

    public static boolean 4(Object[] objectArray) {
        Object object;
        block14: {
            0Z[] zArray;
            long l;
            long l2;
            class_1799 class_17992;
            int n;
            block12: {
                Object object2;
                block11: {
                    n = (Integer)objectArray[2];
                    class_17992 = (class_1799)objectArray[0];
                    l2 = (Long)objectArray[3];
                    l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50225))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50226));
                    zArray = 1u.5();
                    try {
                        object2 = 9z.a("\u00f2", (Object)class_17992, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50227)), (long)l2);
                        if (zArray != null) break block11;
                        if (object2 == false) break block12;
                    }
                    catch (2Q q) {
                        throw 9z.a(q);
                    }
                    object2 = false;
                }
                return (boolean)object2;
            }
            Object2IntArrayMap object2IntArrayMap = new Object2IntArrayMap();
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = object2IntArrayMap;
            objectArray2[1] = class_17992;
            objectArray2[0] = l;
            9z.a("Y", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50228)), (long)l2);
            CallSite callSite = 9z.a("\u00f2", (Object)9z.a("\u00f2", (Object)object2IntArrayMap, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50229)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50230)), (long)l2);
            while (9z.a("\u00f2", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50231)), (long)l2) != false) {
                block15: {
                    Object object3;
                    block16: {
                        Object2IntMap.Entry entry;
                        block13: {
                            Object2IntMap.Entry entry2 = (Object2IntMap.Entry)9z.a("\u00f2", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50232)), (long)l2);
                            try {
                                try {
                                    entry = entry2;
                                    if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50233)) || zArray != null) break block13;
                                    object = 9z.a("\u00f2", (Object)((class_6880)9z.a("\u00f2", (Object)entry, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50234)), (long)l2)), (Object)((class_5321)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50235)), (long)l2);
                                    if (zArray != null) break block14;
                                }
                                catch (2Q q) {
                                    throw 9z.a(q);
                                }
                                if (!object) break block15;
                            }
                            catch (2Q q) {
                                throw 9z.a(q);
                            }
                            entry = entry2;
                        }
                        try {
                            try {
                                object3 = 9z.a("\u00f2", (Object)entry, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50236)), (long)l2);
                                if (zArray != null) break block16;
                                if (object3 != n) break block15;
                            }
                            catch (2Q q) {
                                throw 9z.a(q);
                            }
                            object3 = true;
                        }
                        catch (2Q q) {
                            throw 9z.a(q);
                        }
                    }
                    return (boolean)object3;
                }
                if (zArray == null) continue;
            }
            object = false;
        }
        return object;
    }

    private static boolean 3(Object[] objectArray) {
        Object object;
        block6: {
            long l = (Long)objectArray[0];
            l = a ^ l;
            0Z[] zArray = 1u.5();
            CallSite callSite = 9z.a("\u00f2", (Object)9z.a("\u00f2", (Object)((Object2IntMap)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50237)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50238)), (long)l);
            while (9z.a("\u00f2", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50239)), (long)l) != false) {
                block8: {
                    boolean bl;
                    block7: {
                        class_6880 class_68802 = (class_6880)9z.a("\u00f2", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50240)), (long)l);
                        try {
                            try {
                                object = 9z.a("\u00f2", (Object)class_68802, (Object)((class_5321)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50241)), (long)l);
                                0Z[] zArray2 = zArray;
                                if (l <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50242))) {
                                    if (zArray2 != null) break block6;
                                    zArray2 = zArray;
                                }
                                if (zArray2 != null) break block7;
                            }
                            catch (2Q q) {
                                throw 9z.a(q);
                            }
                            if (!object) break block8;
                        }
                        catch (2Q q) {
                            throw 9z.a(q);
                        }
                        bl = true;
                    }
                    return bl;
                }
                if (zArray == null) continue;
            }
            object = false;
        }
        return object;
    }

    public static void 9(Object[] objectArray) {
        block10: {
            CallSite callSite;
            0Z[] zArray;
            long l;
            Object2IntMap object2IntMap;
            block13: {
                class_1799 class_17992;
                block11: {
                    class_1799 class_17993;
                    block12: {
                        block9: {
                            object2IntMap = (Object2IntMap)objectArray[2];
                            l = (Long)objectArray[0];
                            class_17993 = (class_1799)objectArray[1];
                            l = a ^ l;
                            zArray = 1u.5();
                            try {
                                try {
                                    9z.a("\u00f2", (Object)object2IntMap, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50243)), (long)l);
                                    class_17992 = class_17993;
                                    if (zArray != null) break block9;
                                    if (9z.a("\u00f2", (Object)class_17992, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50244)), (long)l) != false) break block10;
                                }
                                catch (2Q q) {
                                    throw 9z.a(q);
                                }
                                class_17992 = class_17993;
                            }
                            catch (2Q q) {
                                throw 9z.a(q);
                            }
                        }
                        try {
                            try {
                                if (zArray != null) break block11;
                                if (9z.a("\u00f2", (Object)class_17992, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50245)), (long)l) != 9z.a("\u00dd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50246)), (long)l)) break block12;
                            }
                            catch (2Q q) {
                                throw 9z.a(q);
                            }
                            callSite = 9z.a("\u00f2", (Object)((class_9304)9z.a("\u00f2", (Object)class_17993, (Object)9z.a("\u00dd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50247)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50248)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50249)), (long)l);
                            break block13;
                        }
                        catch (2Q q) {
                            throw 9z.a(q);
                        }
                    }
                    class_17992 = class_17993;
                }
                callSite = 9z.a("\u00f2", (Object)9z.a("\u00f2", (Object)class_17992, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50250)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50251)), (long)l);
            }
            CallSite callSite2 = callSite;
            CallSite callSite3 = 9z.a("\u00f2", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50252)), (long)l);
            while (9z.a("\u00f2", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50253)), (long)l) != false) {
                Object2IntMap.Entry entry = (Object2IntMap.Entry)9z.a("\u00f2", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50254)), (long)l);
                9z.a("\u00f2", (Object)object2IntMap, (Object)((class_6880)9z.a("\u00f2", (Object)entry, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50255)), (long)l)), (int)9z.a("\u00f2", (Object)entry, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50256)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50257)), (long)l);
                if (zArray == null) continue;
            }
        }
    }

    public static boolean 3(int n, short s, char c, class_1792 class_17922) {
        Object object;
        block11: {
            block10: {
                class_10192 class_101922;
                0Z[] zArray;
                long l;
                block9: {
                    l = ((long)n << 32 | (long)s << 48 >>> 32 | (long)c << 48 >>> 48) ^ a;
                    CallSite callSite = 9z.a("\u00f2", (Object)class_17922, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50258)), (long)l);
                    class_10192 class_101923 = (class_10192)9z.a("\u00f2", (Object)callSite, (Object)9z.a("\u00dd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50259)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50260)), (long)l);
                    zArray = 1u.5();
                    try {
                        class_101922 = class_101923;
                        if (zArray != null) break block9;
                        if (class_101922 == null) break block10;
                    }
                    catch (2Q q) {
                        throw 9z.a(q);
                    }
                    class_101922 = class_101923;
                }
                try {
                    try {
                        if (9z.a("\u00f2", (Object)class_101922, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50261)), (long)l) != 9z.a("\u00dd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50262)), (long)l)) break block10;
                        object = 9z.a("\u00f2", (Object)class_17922, (Object)9z.a("\u00dd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50263)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50264)), (long)l);
                        if (zArray != null) break block11;
                    }
                    catch (2Q q) {
                        throw 9z.a(q);
                    }
                    if (object) break block10;
                }
                catch (2Q q) {
                    throw 9z.a(q);
                }
                object = 1;
                break block11;
            }
            object = false;
        }
        try {
            if (0Z.5() == null) {
                1u.4(new 0Z[5]);
            }
        }
        catch (2Q q) {
            throw 9z.a(q);
        }
        return object;
    }

    static {
        a.b804821ee8d998c32.a.init(9z.class, 214);
        a = d.a(-3325258073454381183L, -3415544803949300478L, MethodHandles.lookup().lookupClass()).a(104524876513815L);
        b = new Object[49];
        c = new String[49];
        9z.a();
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
            case 0 -> 24;
            case 1 -> 38;
            case 2 -> 21;
            case 3 -> 47;
            case 4 -> 35;
            case 5 -> 17;
            case 6 -> 34;
            case 7 -> 37;
            case 8 -> 6;
            case 9 -> 18;
            case 10 -> 19;
            case 11 -> 7;
            case 12 -> 1;
            case 13 -> 0;
            case 14 -> 27;
            case 15 -> 26;
            case 16 -> 55;
            case 17 -> 3;
            case 18 -> 41;
            case 19 -> 36;
            case 20 -> 33;
            case 21 -> 40;
            case 22 -> 43;
            case 23 -> 22;
            case 24 -> 57;
            case 25 -> 13;
            case 26 -> 12;
            case 27 -> 48;
            case 28 -> 56;
            case 29 -> 15;
            case 30 -> 61;
            case 31 -> 32;
            case 32 -> 62;
            case 33 -> 9;
            case 34 -> 16;
            case 35 -> 44;
            case 36 -> 29;
            case 37 -> 11;
            case 38 -> 30;
            case 39 -> 63;
            case 40 -> 51;
            case 41 -> 10;
            case 42 -> 4;
            case 43 -> 53;
            case 44 -> 23;
            case 45 -> 49;
            case 46 -> 25;
            case 47 -> 60;
            case 48 -> 52;
            case 49 -> 31;
            case 50 -> 14;
            case 51 -> 8;
            case 52 -> 50;
            case 53 -> 58;
            case 54 -> 59;
            case 55 -> 20;
            case 56 -> 42;
            case 57 -> 45;
            case 58 -> 46;
            case 59 -> 5;
            case 60 -> 2;
            case 61 -> 54;
            case 62 -> 39;
            default -> 28;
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
        9z.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30633);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30634);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30635);
        objectArray[3] = Boolean.TYPE;
        9z.c[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30636);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30637);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30638);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30639);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30640);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30641);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30642);
        objectArray[10] = Void.TYPE;
        9z.c[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30643);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30644);
        objectArray[12] = Integer.TYPE;
        9z.c[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30645);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30646);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30647);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30648);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30649);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30650);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30651);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30652);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30653);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30654);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30655);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30656);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30657);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30658);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30659);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30660);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30661);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30662);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30663);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30664);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30665);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30666);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30667);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30668);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30669);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30670);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30671);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30672);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30673);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30674);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30675);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30676);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30677);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30678);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30679);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30680);
        Object[] objectArray2 = objectArray;
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30681);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 9z.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                9z.b[n] = clazz = Class.forName(c[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static native Field a(Class var0, String var1, Class var2);

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = 9z.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 9z.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 9z.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 9z.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 9z.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 9z.a(clazz3, string2, clazz2)) != null) {
                    9z.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 9z.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        9z.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30682))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 9z.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50265), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30683)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 9z.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 9z.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 9z.a(l, l2);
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
                clazz3 = 9z.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 9z.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 9z.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        9z.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30684))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 9z.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50266), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 9z.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        9z.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30685))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 9z.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9z.class, 50267), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30686)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30687));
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
            if (c == 'T' || c == 'J' || c == '\u00dd' || c == '\u00ed') {
                field = 9z.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'T' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'J' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 9z.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f2' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'Y' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30688)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30689)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30690)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 9z.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30691)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30692)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9z.class, 30693)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(9z.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

