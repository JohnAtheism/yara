/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 1U
extends Record {
    private final int 0;
    private final String 1;
    private final long 4;
    private final String 8;
    private static 0Z[] 3;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String HxazHZiZgN = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 1U(int n, String string, long l) {
        this(n, string, l,  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2439));
    }

    public 1U(int n, String string, long l, String string2) {
        this.0 = n;
        this.1 = string;
        this.4 = l;
        this.8 = string2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{1U.class, "0;1;4;8", "0", "1", "4", "8"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{1U.class, "0;1;4;8", "0", "1", "4", "8"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{1U.class, "0;1;4;8", "0", "1", "4", "8"}, this, object);
    }

    public int 8() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1U.class, 2973));
        return (int)1U.a("\u00f2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1U.class, 2974)), (long)l);
    }

    public String 1() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1U.class, 2975));
        return 1U.a("\u00f2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1U.class, 2976)), (long)l);
    }

    public long 5() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1U.class, 2977));
        return (long)1U.a("\u00f2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1U.class, 2978)), (long)l);
    }

    public String 2() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1U.class, 2979));
        return 1U.a("\u00f2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1U.class, 2980)), (long)l);
    }

    public static void 9(0Z[] zArray) {
        3 = zArray;
    }

    public static 0Z[] 3() {
        return 3;
    }

    static {
        a = d.a(7352640406156923766L, 3274270049898941745L, MethodHandles.lookup().lookupClass()).a(76761974308388L);
        b = new Object[9];
        c = new String[9];
        1U.a();
        if (1U.3() != null) {
            1U.9(new 0Z[4]);
        }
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
            case 0 -> 7;
            case 1 -> 42;
            case 2 -> 55;
            case 3 -> 58;
            case 4 -> 11;
            case 5 -> 43;
            case 6 -> 30;
            case 7 -> 56;
            case 8 -> 26;
            case 9 -> 4;
            case 10 -> 53;
            case 11 -> 13;
            case 12 -> 34;
            case 13 -> 63;
            case 14 -> 62;
            case 15 -> 8;
            case 16 -> 5;
            case 17 -> 28;
            case 18 -> 1;
            case 19 -> 12;
            case 20 -> 32;
            case 21 -> 2;
            case 22 -> 18;
            case 23 -> 49;
            case 24 -> 39;
            case 25 -> 37;
            case 26 -> 50;
            case 27 -> 27;
            case 28 -> 46;
            case 29 -> 47;
            case 30 -> 3;
            case 31 -> 19;
            case 32 -> 41;
            case 33 -> 24;
            case 34 -> 44;
            case 35 -> 6;
            case 36 -> 33;
            case 37 -> 21;
            case 38 -> 20;
            case 39 -> 38;
            case 40 -> 36;
            case 41 -> 60;
            case 42 -> 59;
            case 43 -> 51;
            case 44 -> 15;
            case 45 -> 23;
            case 46 -> 25;
            case 47 -> 52;
            case 48 -> 16;
            case 49 -> 29;
            case 50 -> 48;
            case 51 -> 57;
            case 52 -> 9;
            case 53 -> 17;
            case 54 -> 0;
            case 55 -> 31;
            case 56 -> 61;
            case 57 -> 40;
            case 58 -> 22;
            case 59 -> 54;
            case 60 -> 35;
            case 61 -> 14;
            case 62 -> 10;
            default -> 45;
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
        1U.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2440);
        objectArray[1] = Integer.TYPE;
        1U.c[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2441);
        objectArray[2] = Long.TYPE;
        1U.c[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2442);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2443);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2444);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2445);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2446);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2447);
        Object[] objectArray2 = objectArray;
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2448);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 1U.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                1U.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 1U.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 1U.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 1U.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 1U.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 1U.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 1U.a(clazz3, string2, clazz2)) != null) {
                    1U.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 1U.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        1U.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2449))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 1U.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1U.class, 2981), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2450)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 1U.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 1U.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 1U.a(l, l2);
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
                clazz3 = 1U.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 1U.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 1U.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        1U.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2451))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 1U.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1U.class, 2982), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 1U.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        1U.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2452))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 1U.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1U.class, 2983), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2453)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2454));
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
            if (c == '\u00f2' || c == 'X' || c == 'N' || c == '\u00d1') {
                field = 1U.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'N' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 1U.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'K' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'Y' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2455)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2456)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2457)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 1U.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2458)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2459)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1U.class, 2460)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(1U.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

