/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.1Q;
import dev.krypton.2Q;
import dev.krypton.7J;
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
import net.minecraft.class_1299;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1826;
import net.minecraft.class_1935;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 2w
implements 7J {
    private List 0;
    private final Map 6 = new HashMap();
    private static final long a = d.a(-3496443637234290263L, -7553838352500117077L, MethodHandles.lookup().lookupClass()).a(9459265416201L);
    private static final Object[] b = new Object[47];
    private static final String[] c = new String[47];
    private static transient /* synthetic */ String XOIzBGCoSU = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    2w() {
    }

    @Override
    public List 6(Object[] objectArray) {
        2w w;
        long l;
        block2: {
            block3: {
                l = (Long)objectArray[0];
                long l2 = l;
                long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6435))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6436));
                long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6437))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6438));
                int n = (int)(l4 >>> 32);
                long l5 = l4 << 32 >>> 32;
                int n2 = 1Q.5();
                try {
                    w = this;
                    if (n2 == 0) break block2;
                    if (2w.a("\u00dd", (Object)w, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6439)), (long)l) != null) break block3;
                }
                catch (2Q q) {
                    throw 2w.a(q);
                }
                ArrayList arrayList = new ArrayList();
                2w.a("W", (Object)2w.a("\u00d9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6440)), (long)l), arg_0 -> this.0(n, l5, arrayList, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6441)), (long)l);
                2w.a("W", arrayList, (Object)2w.a("\u00c2", arg_0 -> this.7(l3, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6442)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6443)), (long)l);
                2w.a("O", (Object)this, arrayList, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6444)), (long)l);
            }
            w = this;
        }
        return 2w.a("\u00dd", (Object)w, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6445)), (long)l);
    }

    public String 7(long l, class_1299 class_12992) {
        l = a ^ l;
        return 2w.a("W", (Object)2w.a("W", (Object)class_12992, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6446)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6447)), (long)l);
    }

    public class_1799 9(Object[] objectArray) {
        Object object;
        long l = (Long)objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6448))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6449));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        2w.a("W", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6450)), (long)l);
        class_1792 class_17922 = (class_1792)2w.a("W", (Object)2w.a("\u00dd", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6451)), (long)l), (Object)objectArray[0], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6452)), (long)l);
        try {
            object = class_17922 != null ? new class_1799((class_1935)class_17922) : 2w.a("\u00d9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6453)), (long)l);
        }
        catch (2Q q) {
            throw 2w.a(q);
        }
        return object;
    }

    public String 4(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = a ^ l;
        return 2w.a("W", (Object)2w.a("W", (Object)2w.a("\u00d9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6454)), (long)l), (Object)objectArray[0], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6455)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6456)), (long)l);
    }

    public class_1299 8(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (class_1299)2w.a("W", (Object)2w.a("\u00d9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6457)), (long)l), (Object)2w.a("\u00c2", (String)objectArray[1], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6458)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6459)), (long)l);
    }

    @Override
    public Object 2(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6460))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6461));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string;
        objectArray2[0] = l2;
        return 2w.a("W", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6462)), (long)l);
    }

    @Override
    public String 0(long l, Object object) {
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6463))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6464));
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = (class_1299)object;
        return 2w.a("W", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6465)), (long)l);
    }

    @Override
    public class_1799 8(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6466))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6467));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = (class_1299)objectArray[1];
        return 2w.a("W", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6468)), (long)l);
    }

    @Override
    public String 9(Object[] objectArray) {
        long l = (Long)objectArray[1];
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6469))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6470));
        return 2w.a("W", (Object)this, (long)l2, (Object)((class_1299)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6471)), (long)l);
    }

    private void 0(int n, long l, List list, class_1792 class_17922) {
        block10: {
            class_1792 class_17923;
            int n2;
            long l2;
            block9: {
                l2 = ((long)n << 32 | l << 32 >>> 32) ^ a;
                n2 = 1Q.5();
                try {
                    try {
                        class_17923 = class_17922;
                        if (n2 == 0) break block9;
                        if (!(class_17923 instanceof class_1826)) break block10;
                    }
                    catch (2Q q) {
                        throw 2w.a(q);
                    }
                    class_17923 = class_17922;
                }
                catch (2Q q) {
                    throw 2w.a(q);
                }
            }
            class_1826 class_18262 = (class_1826)class_17923;
            Object object = n2;
            CallSite callSite = 2w.a("W", (Object)class_18262, (Object)2w.a("W", (Object)class_17922, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6472)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6473)), (long)l2);
            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6474)) > l) {
                block11: {
                    try {
                        try {
                            if (object == 0) break block11;
                            if (callSite == null) break block10;
                        }
                        catch (2Q q) {
                            throw 2w.a(q);
                        }
                        2w.a("W", (Object)2w.a("\u00dd", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6475)), (long)l2), (Object)callSite, (Object)class_17922, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6476)), (long)l2);
                    }
                    catch (2Q q) {
                        throw 2w.a(q);
                    }
                }
                object = 2w.a("W", (Object)list, (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6477)), (long)l2);
            }
        }
    }

    static {
        2w.a();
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
            case 0 -> 57;
            case 1 -> 9;
            case 2 -> 41;
            case 3 -> 5;
            case 4 -> 46;
            case 5 -> 42;
            case 6 -> 19;
            case 7 -> 2;
            case 8 -> 44;
            case 9 -> 0;
            case 10 -> 14;
            case 11 -> 33;
            case 12 -> 43;
            case 13 -> 63;
            case 14 -> 11;
            case 15 -> 10;
            case 16 -> 39;
            case 17 -> 62;
            case 18 -> 15;
            case 19 -> 23;
            case 20 -> 45;
            case 21 -> 56;
            case 22 -> 16;
            case 23 -> 8;
            case 24 -> 49;
            case 25 -> 30;
            case 26 -> 36;
            case 27 -> 27;
            case 28 -> 18;
            case 29 -> 25;
            case 30 -> 24;
            case 31 -> 21;
            case 32 -> 6;
            case 33 -> 51;
            case 34 -> 58;
            case 35 -> 54;
            case 36 -> 29;
            case 37 -> 50;
            case 38 -> 3;
            case 39 -> 60;
            case 40 -> 35;
            case 41 -> 48;
            case 42 -> 52;
            case 43 -> 37;
            case 44 -> 13;
            case 45 -> 55;
            case 46 -> 38;
            case 47 -> 12;
            case 48 -> 4;
            case 49 -> 20;
            case 50 -> 32;
            case 51 -> 1;
            case 52 -> 53;
            case 53 -> 31;
            case 54 -> 34;
            case 55 -> 7;
            case 56 -> 17;
            case 57 -> 40;
            case 58 -> 59;
            case 59 -> 61;
            case 60 -> 26;
            case 61 -> 28;
            case 62 -> 22;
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
        2w.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5166);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5167);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5168);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5169);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5170);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5171);
        objectArray[6] = Boolean.TYPE;
        2w.c[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5172);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5173);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5174);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5175);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5176);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5177);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5178);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5179);
        objectArray[14] = Long.TYPE;
        2w.c[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5180);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5181);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5182);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5183);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5184);
        objectArray[19] = Void.TYPE;
        2w.c[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5185);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5186);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5187);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5188);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5189);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5190);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5191);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5192);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5193);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5194);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5195);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5196);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5197);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5198);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5199);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5200);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5201);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5202);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5203);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5204);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5205);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5206);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5207);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5208);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5209);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5210);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5211);
        Object[] objectArray2 = objectArray;
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5212);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 2w.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                2w.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 2w.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 2w.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 2w.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 2w.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 2w.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 2w.a(clazz3, string2, clazz2)) != null) {
                    2w.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 2w.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        2w.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5213))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 2w.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6478), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5214)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 2w.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 2w.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 2w.a(l, l2);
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
                clazz3 = 2w.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 2w.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 2w.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        2w.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5215))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 2w.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6479), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 2w.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        2w.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5216))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 2w.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2w.class, 6480), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5217)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5218));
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
            if (c == '\u00dd' || c == 'O' || c == '\u00d9' || c == '\u00e0') {
                field = 2w.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dd' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 2w.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00c2' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5219)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5220)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5221)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 2w.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5222)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5223)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2w.class, 5224)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(2w.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

