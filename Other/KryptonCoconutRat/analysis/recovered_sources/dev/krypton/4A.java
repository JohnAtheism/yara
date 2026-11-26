/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.1Q;
import dev.krypton.2Q;
import dev.krypton.4I;
import dev.krypton.4q;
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

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 4A
extends 4q {
    private final List 7;
    private static final long a;
    private static final Object[] b;
    private static final String[] g;
    private static transient /* synthetic */ String yTlBPBggAW = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 4A(int n, long l) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19603))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19604));
        super(n, l2);
        this.7 = new ArrayList();
    }

    public List 6(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return new ArrayList(4A.b("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19605)), (long)l));
    }

    public void 2(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19606))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19607));
        4A.b("\u00c3", (Object)4A.b("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19608)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19609)), (long)l);
        4A.b("\u00c3", (Object)4A.b("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19610)), (long)l), (Object)((List)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19611)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        4A.b("\u00c3", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19612)), (long)l);
    }

    public List 7(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 4A.b("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19613)), (long)l);
    }

    public void 2t(Object[] objectArray) {
        long l = (Long)objectArray[1];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19614))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19615));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19616))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19617));
        long l5 = l4 >>> 8;
        int n = (int)(l4 << 56 >>> 56);
        4A.b("\u00c3", (Object)4A.b("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19618)), (long)l), (Object)new 4I((String)objectArray[0], (Integer)objectArray[2], l5, (byte)n), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19619)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        4A.b("\u00c3", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19620)), (long)l);
    }

    public void 5(Object[] objectArray) {
        block6: {
            int n;
            long l;
            int n2;
            long l2;
            block5: {
                l2 = (Long)objectArray[0];
                n2 = (Integer)objectArray[1];
                l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19621))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19622));
                int n3 = 1Q.5();
                try {
                    n = n2;
                    if (n3 == 0) break block5;
                    if (n < 0) break block6;
                }
                catch (2Q q) {
                    throw 4A.a(q);
                }
                n = n2;
            }
            try {
                if (n < 4A.b("\u00c3", (Object)4A.b("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19623)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19624)), (long)l2)) {
                    4A.b("\u00c3", (Object)4A.b("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19625)), (long)l2), (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19626)), (long)l2);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l;
                    4A.b("\u00c3", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19627)), (long)l2);
                }
            }
            catch (2Q q) {
                throw 4A.a(q);
            }
        }
    }

    public int 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)4A.b("\u00c3", (Object)4A.b("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19628)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19629)), (long)l);
    }

    public void 7(Object[] objectArray) {
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[0];
        int n3 = (Integer)objectArray[2];
        long l = ((long)n2 << 32 | (long)n << 40 >>> 32 | (long)n3 << 56 >>> 56) ^ a;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19630))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19631));
        4A.b("\u00c3", (Object)4A.b("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19632)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19633)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        4A.b("\u00c3", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19634)), (long)l);
    }

    public 4I 8(Object[] objectArray) {
        block6: {
            int n;
            int n2;
            long l;
            block5: {
                l = (Long)objectArray[0];
                n2 = (Integer)objectArray[1];
                l = a ^ l;
                int n3 = 1Q.5();
                try {
                    n = n2;
                    if (n3 == 0) break block5;
                    if (n < 0) break block6;
                }
                catch (2Q q) {
                    throw 4A.a(q);
                }
                n = n2;
            }
            try {
                if (n < 4A.b("\u00c3", (Object)4A.b("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19635)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19636)), (long)l)) {
                    return (4I)((Object)4A.b("\u00c3", (Object)4A.b("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19637)), (long)l), (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19638)), (long)l));
                }
            }
            catch (2Q q) {
                throw 4A.a(q);
            }
        }
        return null;
    }

    @Override
    public boolean 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        return (boolean)4A.b("\u00c3", (Object)4A.b("\u00d8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19639)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19640)), (long)l);
    }

    @Override
    public native void 3(Object[] var1);

    @Override
    public native void 9(Object[] var1);

    @Override
    public void 0(Object[] objectArray) {
        int n = (Integer)objectArray[1];
        long l = (Long)objectArray[0];
        long l2 = l << 16 | (long)n << 48 >>> 48;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19641))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19642));
        int n2 = (int)(l3 >>> 32);
        int n3 = (int)(l3 << 32 >>> 40);
        int n4 = (int)(l3 << 56 >>> 56);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (int)((byte)n4);
        objectArray2[1] = n3;
        objectArray2[0] = n2;
        4A.b("\u00c3", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19643)), (long)l2);
    }

    @Override
    public 4A 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19644))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19645));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        super.3(objectArray2);
        return this;
    }

    @Override
    public 4q 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19646))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19647));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return 4A.b("\u00c3", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19648)), (long)l);
    }

    static {
        a.b804821ee8d998c32.a.init(4A.class, 150);
        a = d.a(1681615421170204420L, 1797196775604892720L, MethodHandles.lookup().lookupClass()).a(259591534701719L);
        b = new Object[43];
        g = new String[43];
        4A.b();
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 51;
            case 1 -> 56;
            case 2 -> 27;
            case 3 -> 35;
            case 4 -> 47;
            case 5 -> 46;
            case 6 -> 45;
            case 7 -> 37;
            case 8 -> 55;
            case 9 -> 36;
            case 10 -> 48;
            case 11 -> 18;
            case 12 -> 44;
            case 13 -> 52;
            case 14 -> 19;
            case 15 -> 28;
            case 16 -> 40;
            case 17 -> 14;
            case 18 -> 22;
            case 19 -> 61;
            case 20 -> 50;
            case 21 -> 24;
            case 22 -> 31;
            case 23 -> 4;
            case 24 -> 25;
            case 25 -> 11;
            case 26 -> 41;
            case 27 -> 42;
            case 28 -> 3;
            case 29 -> 12;
            case 30 -> 43;
            case 31 -> 1;
            case 32 -> 8;
            case 33 -> 39;
            case 34 -> 20;
            case 35 -> 2;
            case 36 -> 16;
            case 37 -> 7;
            case 38 -> 17;
            case 39 -> 21;
            case 40 -> 6;
            case 41 -> 59;
            case 42 -> 23;
            case 43 -> 0;
            case 44 -> 58;
            case 45 -> 63;
            case 46 -> 30;
            case 47 -> 33;
            case 48 -> 53;
            case 49 -> 54;
            case 50 -> 49;
            case 51 -> 32;
            case 52 -> 60;
            case 53 -> 5;
            case 54 -> 38;
            case 55 -> 34;
            case 56 -> 62;
            case 57 -> 57;
            case 58 -> 9;
            case 59 -> 29;
            case 60 -> 13;
            case 61 -> 26;
            case 62 -> 10;
            default -> 15;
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
        4A.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10813);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10814);
        objectArray[2] = Void.TYPE;
        4A.g[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10815);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10816);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10817);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10818);
        objectArray[6] = Boolean.TYPE;
        4A.g[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10819);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10820);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10821);
        objectArray[9] = Integer.TYPE;
        4A.g[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10822);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10823);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10824);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10825);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10826);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10827);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10828);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10829);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10830);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10831);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10832);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10833);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10834);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10835);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10836);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10837);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10838);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10839);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10840);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10841);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10842);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10843);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10844);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10845);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10846);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10847);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10848);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10849);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10850);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10851);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10852);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10853);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10854);
        Object[] objectArray2 = objectArray;
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10855);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 4A.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                4A.b[n] = clazz = Class.forName(g[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = 4A.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 4A.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 4A.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = 4A.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 4A.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 4A.c(clazz3, string2, clazz2)) != null) {
                    4A.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 4A.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        4A.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10856))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 4A.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19649), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10857)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 4A.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 4A.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 4A.e(l, l2);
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
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = 4A.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 4A.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 4A.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        4A.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10858))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 4A.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19650), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 4A.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        4A.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10859))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 4A.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4A.class, 19651), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10860)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10861));
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d8' || c == 'M' || c == '\u00e7' || c == 'G') {
                field = 4A.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e7' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 4A.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c3' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'Q' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10862)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10863)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10864)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 4A.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10865)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10866)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4A.class, 10867)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(4A.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

