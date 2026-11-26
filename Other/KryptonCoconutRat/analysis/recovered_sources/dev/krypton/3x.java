/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.4Q;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 3x {
    private final HashMap 8 = new HashMap();
    private static final long a = d.a(7129562129328942180L, 7533332537161182504L, MethodHandles.lookup().lookupClass()).a(74573944923842L);
    private static final Object[] b = new Object[33];
    private static final String[] c = new String[33];
    private static transient /* synthetic */ String VFIFckodga = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 3x(4Q q) {
    }

    void 0(Object[] objectArray) {
        block4: {
            long l = (Long)objectArray[1];
            Object object = objectArray[2];
            l = a ^ l;
            boolean bl = 4Q.7();
            try {
                Object object2;
                try {
                    object2 = object;
                    if (!bl || object2 == null) break block4;
                }
                catch (2Q q) {
                    throw 3x.a(q);
                }
                object2 = 3x.a("\u00fd", (Object)3x.a("k", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18842)), (long)l), (Object)objectArray[0], (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18843)), (long)l);
            }
            catch (2Q q) {
                throw 3x.a(q);
            }
        }
    }

    public String toString() {
        CallSite callSite;
        block58: {
            boolean bl;
            block60: {
                block59: {
                    Object object;
                    boolean bl2;
                    long l;
                    block45: {
                        l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18844));
                        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18845))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18846));
                        StringBuilder stringBuilder = new StringBuilder();
                        boolean bl3 = 4Q.7();
                        CallSite callSite2 = 3x.a("\u00fd", (Object)3x.a("k", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18847)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18848)), (long)l);
                        3x.a("\u00fd", (Object)stringBuilder, (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10142)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18849)), (long)l);
                        int n = 0;
                        bl2 = bl3;
                        CallSite callSite3 = 3x.a("\u00fd", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18850)), (long)l);
                        while (3x.a("\u00fd", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18851)), (long)l) != false) {
                            String string;
                            StringBuilder stringBuilder2;
                            block48: {
                                Object object2;
                                Object object3;
                                CallSite callSite4;
                                block55: {
                                    CallSite callSite5;
                                    block53: {
                                        block51: {
                                            block49: {
                                                block46: {
                                                    Map.Entry entry = (Map.Entry)((Object)3x.a("\u00fd", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18852)), (long)l));
                                                    callSite4 = 3x.a("\u00fd", (Object)entry, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18853)), (long)l);
                                                    try {
                                                        block47: {
                                                            try {
                                                                try {
                                                                    try {
                                                                        Object[] objectArray = new Object[2];
                                                                        objectArray[1] = (String)((Object)3x.a("\u00fd", (Object)entry, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18854)), (long)l));
                                                                        objectArray[0] = l2;
                                                                        object = 3x.a("\u00fd", (Object)stringBuilder, (Object)3x.a("\u00fd", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18855)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18856)), (long)l);
                                                                        if (!bl2) break block45;
                                                                        3x.a("\u00fd", (Object)object, (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10143)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18857)), (long)l);
                                                                        callSite5 = callSite4;
                                                                        if (!bl2) break block46;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 3x.a(q);
                                                                    }
                                                                    if (callSite5 instanceof String) {
                                                                    }
                                                                    break block47;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 3x.a(q);
                                                                }
                                                                Object[] objectArray = new Object[2];
                                                                objectArray[1] = 3x.a("\u00d6", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18858)), (long)l);
                                                                objectArray[0] = l2;
                                                                3x.a("\u00fd", (Object)stringBuilder, (Object)3x.a("\u00fd", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18859)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18860)), (long)l);
                                                                if (bl2) break block48;
                                                            }
                                                            catch (2Q q) {
                                                                throw 3x.a(q);
                                                            }
                                                        }
                                                        callSite5 = callSite4;
                                                    }
                                                    catch (2Q q) {
                                                        throw 3x.a(q);
                                                    }
                                                }
                                                try {
                                                    block50: {
                                                        try {
                                                            try {
                                                                if (!bl2) break block49;
                                                                if (!(callSite5 instanceof Integer)) break block50;
                                                            }
                                                            catch (2Q q) {
                                                                throw 3x.a(q);
                                                            }
                                                            3x.a("\u00fd", (Object)stringBuilder, (Object)3x.a("\u00d6", (Object)3x.a("\u00d6", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18861)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18862)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18863)), (long)l);
                                                            if (bl2) break block48;
                                                        }
                                                        catch (2Q q) {
                                                            throw 3x.a(q);
                                                        }
                                                    }
                                                    callSite5 = callSite4;
                                                }
                                                catch (2Q q) {
                                                    throw 3x.a(q);
                                                }
                                            }
                                            try {
                                                block52: {
                                                    try {
                                                        try {
                                                            if (!bl2) break block51;
                                                            if (!(callSite5 instanceof Boolean)) break block52;
                                                        }
                                                        catch (2Q q) {
                                                            throw 3x.a(q);
                                                        }
                                                        3x.a("\u00fd", (Object)stringBuilder, (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18864)), (long)l);
                                                        if (bl2) break block48;
                                                    }
                                                    catch (2Q q) {
                                                        throw 3x.a(q);
                                                    }
                                                }
                                                callSite5 = callSite4;
                                            }
                                            catch (2Q q) {
                                                throw 3x.a(q);
                                            }
                                        }
                                        try {
                                            block54: {
                                                try {
                                                    try {
                                                        if (!bl2) break block53;
                                                        if (!(callSite5 instanceof 3x)) break block54;
                                                    }
                                                    catch (2Q q) {
                                                        throw 3x.a(q);
                                                    }
                                                    3x.a("\u00fd", (Object)stringBuilder, (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18865)), (long)l);
                                                    if (bl2) break block48;
                                                }
                                                catch (2Q q) {
                                                    throw 3x.a(q);
                                                }
                                            }
                                            callSite5 = callSite4;
                                        }
                                        catch (2Q q) {
                                            throw 3x.a(q);
                                        }
                                    }
                                    try {
                                        try {
                                            object3 = callSite5.getClass();
                                            if (!bl2) break block55;
                                            if (3x.a("\u00fd", object3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18866)), (long)l) == false) break block48;
                                        }
                                        catch (2Q q) {
                                            throw 3x.a(q);
                                        }
                                        3x.a("\u00fd", (Object)stringBuilder, (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10144)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18867)), (long)l);
                                        object3 = callSite4;
                                    }
                                    catch (2Q q) {
                                        throw 3x.a(q);
                                    }
                                }
                                Object object4 = 3x.a("\u00d6", object3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18868)), (long)l);
                                for (int i = 0; i < object4; ++i) {
                                    Object object5;
                                    block56: {
                                        block57: {
                                            try {
                                                try {
                                                    try {
                                                        object2 = stringBuilder;
                                                        object5 = 3x.a("\u00fd", (Object)3x.a("\u00d6", (Object)callSite4, (int)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18869)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18870)), (long)l);
                                                        if (!bl2) break block56;
                                                        object2 = 3x.a("\u00fd", (Object)object2, (Object)object5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18871)), (long)l);
                                                        if (!bl2) break block48;
                                                    }
                                                    catch (2Q q) {
                                                        throw 3x.a(q);
                                                    }
                                                    if (i == object4 - true) break block57;
                                                }
                                                catch (2Q q) {
                                                    throw 3x.a(q);
                                                }
                                                object5 =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10145);
                                                break block56;
                                            }
                                            catch (2Q q) {
                                                throw 3x.a(q);
                                            }
                                        }
                                        object5 =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10146);
                                    }
                                    3x.a("\u00fd", (Object)object2, (Object)object5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18872)), (long)l);
                                    if (bl2) continue;
                                }
                                object2 = 3x.a("\u00fd", (Object)stringBuilder, (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10147)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18873)), (long)l);
                            }
                            try {
                                stringBuilder2 = stringBuilder;
                                string = ++n == 3x.a("\u00fd", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18874)), (long)l) ? ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10148)) : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10149));
                            }
                            catch (2Q q) {
                                throw 3x.a(q);
                            }
                            3x.a("\u00fd", (Object)stringBuilder2, (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18875)), (long)l);
                            if (bl2) continue;
                        }
                        object = stringBuilder;
                    }
                    try {
                        try {
                            callSite = 3x.a("\u00fd", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18876)), (long)l);
                            if (0Z.5() != null) break block58;
                            if (!bl2) break block59;
                        }
                        catch (2Q q) {
                            throw 3x.a(q);
                        }
                        bl = false;
                        break block60;
                    }
                    catch (2Q q) {
                        throw 3x.a(q);
                    }
                }
                bl = true;
            }
            4Q.7(bl);
        }
        return callSite;
    }

    private String 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 3x.a("\u00fd", (Object)3x.a("\u00fd", (Object)3x.a("\u00fd", (Object)3x.a("\u00fd", (Object)new StringBuilder(), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10150)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18877)), (long)l), (Object)((String)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18878)), (long)l), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10151)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18879)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18880)), (long)l);
    }

    static {
        3x.a();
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
            case 0 -> 36;
            case 1 -> 52;
            case 2 -> 39;
            case 3 -> 2;
            case 4 -> 61;
            case 5 -> 7;
            case 6 -> 48;
            case 7 -> 56;
            case 8 -> 1;
            case 9 -> 38;
            case 10 -> 3;
            case 11 -> 21;
            case 12 -> 45;
            case 13 -> 23;
            case 14 -> 40;
            case 15 -> 24;
            case 16 -> 57;
            case 17 -> 49;
            case 18 -> 51;
            case 19 -> 18;
            case 20 -> 20;
            case 21 -> 62;
            case 22 -> 13;
            case 23 -> 50;
            case 24 -> 15;
            case 25 -> 58;
            case 26 -> 32;
            case 27 -> 59;
            case 28 -> 31;
            case 29 -> 28;
            case 30 -> 12;
            case 31 -> 44;
            case 32 -> 27;
            case 33 -> 43;
            case 34 -> 17;
            case 35 -> 19;
            case 36 -> 54;
            case 37 -> 5;
            case 38 -> 53;
            case 39 -> 42;
            case 40 -> 47;
            case 41 -> 22;
            case 42 -> 14;
            case 43 -> 63;
            case 44 -> 9;
            case 45 -> 55;
            case 46 -> 41;
            case 47 -> 33;
            case 48 -> 6;
            case 49 -> 11;
            case 50 -> 8;
            case 51 -> 10;
            case 52 -> 0;
            case 53 -> 35;
            case 54 -> 29;
            case 55 -> 25;
            case 56 -> 4;
            case 57 -> 37;
            case 58 -> 30;
            case 59 -> 16;
            case 60 -> 46;
            case 61 -> 34;
            case 62 -> 26;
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
        3x.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10152);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10153);
        objectArray[2] = Integer.TYPE;
        3x.c[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10154);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10155);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10156);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10157);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10158);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10159);
        objectArray[8] = Boolean.TYPE;
        3x.c[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10160);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10161);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10162);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10163);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10164);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10165);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10166);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10167);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10168);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10169);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10170);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10171);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10172);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10173);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10174);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10175);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10176);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10177);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10178);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10179);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10180);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10181);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10182);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10183);
        Object[] objectArray2 = objectArray;
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10184);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 3x.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                3x.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 3x.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 3x.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 3x.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 3x.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 3x.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 3x.a(clazz3, string2, clazz2)) != null) {
                    3x.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 3x.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        3x.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10185))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 3x.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18881), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10186)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 3x.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 3x.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 3x.a(l, l2);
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
                clazz3 = 3x.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 3x.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 3x.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        3x.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10187))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 3x.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18882), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 3x.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        3x.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10188))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 3x.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3x.class, 18883), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10189)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10190));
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
            if (c == 'k' || c == '\u00c6' || c == '\u00f3' || c == 'd') {
                field = 3x.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'k' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 3x.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fd' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00d6' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10191)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10192)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10193)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 3x.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10194)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10195)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3x.class, 10196)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(3x.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

