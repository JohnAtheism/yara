/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.2Q;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 1Z {
    private static long 9;
    private static double 5;
    private static boolean 6;
    private static int 3;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String xAaJRWIiTG = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 1Z() {
    }

    public static void 5(Object[] objectArray) {
        Object object;
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3244))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3245));
        CallSite callSite = 1Z.a("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3246)), (long)l);
        try {
            object = 1Z.a("\u00f5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3247)), (long)l) == 0L ? ( /* dynamic constant */ (Object)Constants.cd("c", MethodHandles.lookup(), "cd", 1Z.class, 183)) : (Object)1Z.a("\u00a3", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1Z.class, 184)), (double)1Z.a("\u00a3", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1Z.class, 185)), (double)((double)(callSite - 1Z.a("\u00f5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3248)), (long)l)) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1Z.class, 186))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3249)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3250)), (long)l);
        }
        catch (2Q q) {
            throw 1Z.a(q);
        }
        1Z.a("\u00da", (double)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3251)), (long)l);
        1Z.a("\u00da", (long)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3252)), (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = 1Z.a("\u00f5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3254)), (long)l);
        objectArray2[0] = l2;
        1Z.a("\u00da", (boolean)1Z.a("d", (Object)1Z.a("\u00f5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3253)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3255)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3256)), (long)l);
    }

    public static double 1(Object[] objectArray) {
        double d2;
        block8: {
            double d3;
            block9: {
                double d4 = (Double)objectArray[1];
                long l = (Long)objectArray[2];
                double d5 = (Double)objectArray[0];
                l = a ^ l;
                int n = 1Z.5();
                try {
                    if (1Z.a("\u00f5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3257)), (long)l) != false) {
                        return d4;
                    }
                }
                catch (2Q q) {
                    throw 1Z.a(q);
                }
                d3 = d5 + (d4 - d5) * -1Z.a("\u00a3", (double)(-1Z.a("\u00f5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3258)), (long)l) * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1Z.class, 187)) / 1Z.a("\u00a3", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1Z.class, 188)), (double)((Double)objectArray[3]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3259)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3260)), (long)l);
                try {
                    try {
                        Object object = d3;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3261)) > l) {
                            if (n == 0) break block8;
                            object = 1Z.a("\u00a3", (double)(object - d4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3262)), (long)l);
                        }
                        if (!(object < ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1Z.class, 189)))) break block9;
                    }
                    catch (2Q q) {
                        throw 1Z.a(q);
                    }
                    d2 = d4;
                    break block8;
                }
                catch (2Q q) {
                    throw 1Z.a(q);
                }
            }
            d2 = d3;
        }
        return d2;
    }

    static {
        a = d.a(-6131086376372415100L, -7374072894385024658L, MethodHandles.lookup().lookupClass()).a(40340105773643L);
        long l = a ^ 0x47362BF6B1C5L;
        b = new Object[22];
        c = new String[22];
        1Z.a();
        1Z.a("\u00da", (double)0.016666666666666666, (long)-7484844771955141770L, (long)l);
        1Z.8(86);
    }

    public static void 8(int n) {
        3 = n;
    }

    public static int 5() {
        return 3;
    }

    public static int 0() {
        int n = 1Z.5();
        if (n == 0) {
            return 12;
        }
        return 0;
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
            case 0 -> 9;
            case 1 -> 60;
            case 2 -> 16;
            case 3 -> 19;
            case 4 -> 13;
            case 5 -> 50;
            case 6 -> 32;
            case 7 -> 25;
            case 8 -> 22;
            case 9 -> 27;
            case 10 -> 12;
            case 11 -> 43;
            case 12 -> 57;
            case 13 -> 51;
            case 14 -> 8;
            case 15 -> 61;
            case 16 -> 48;
            case 17 -> 46;
            case 18 -> 35;
            case 19 -> 58;
            case 20 -> 1;
            case 21 -> 41;
            case 22 -> 3;
            case 23 -> 21;
            case 24 -> 40;
            case 25 -> 37;
            case 26 -> 18;
            case 27 -> 38;
            case 28 -> 29;
            case 29 -> 39;
            case 30 -> 56;
            case 31 -> 45;
            case 32 -> 31;
            case 33 -> 59;
            case 34 -> 23;
            case 35 -> 30;
            case 36 -> 7;
            case 37 -> 63;
            case 38 -> 24;
            case 39 -> 14;
            case 40 -> 15;
            case 41 -> 33;
            case 42 -> 62;
            case 43 -> 36;
            case 44 -> 52;
            case 45 -> 2;
            case 46 -> 53;
            case 47 -> 20;
            case 48 -> 5;
            case 49 -> 6;
            case 50 -> 11;
            case 51 -> 4;
            case 52 -> 17;
            case 53 -> 49;
            case 54 -> 28;
            case 55 -> 0;
            case 56 -> 54;
            case 57 -> 10;
            case 58 -> 55;
            case 59 -> 44;
            case 60 -> 26;
            case 61 -> 34;
            case 62 -> 42;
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
        1Z.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2612);
        objectArray[1] = Double.TYPE;
        1Z.c[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2613);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2614);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2615);
        objectArray[4] = Boolean.TYPE;
        1Z.c[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2616);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2617);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2618);
        objectArray[7] = Long.TYPE;
        1Z.c[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2619);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2620);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2621);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2622);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2623);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2624);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2625);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2626);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2627);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2628);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2629);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2630);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2631);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2632);
        Object[] objectArray2 = objectArray;
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2633);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 1Z.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                1Z.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 1Z.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 1Z.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 1Z.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 1Z.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 1Z.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 1Z.a(clazz3, string2, clazz2)) != null) {
                    1Z.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 1Z.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        1Z.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2634))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 1Z.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3263), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2635)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 1Z.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 1Z.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 1Z.a(l, l2);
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
                clazz3 = 1Z.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 1Z.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 1Z.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        1Z.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2636))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 1Z.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3264), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 1Z.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        1Z.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2637))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 1Z.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1Z.class, 3265), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2638)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2639));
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
            if (c == 'x' || c == 'O' || c == '\u00f5' || c == '\u00da') {
                field = 1Z.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'x' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 1Z.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'd' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00a3' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2640)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2641)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2642)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 1Z.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2643)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2644)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1Z.class, 2645)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(1Z.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

