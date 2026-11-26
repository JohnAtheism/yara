/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2_;
import dev.krypton.71;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_11909;

/*
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 25
extends 2_ {
    public class_11909 4;
    public int 5;
    public long 0;
    private static final long b = d.a(2538578664679620923L, 1723105890977733724L, MethodHandles.lookup().lookupClass()).a(179851180615613L);
    private static final Object[] h = new Object[8];
    private static final String[] i = new String[8];
    private static transient /* synthetic */ String xJNIVjxeub = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 25(class_11909 class_119092, long l, int n) {
        long l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 25.class, 4518));
        String[] stringArray = 71.0();
        25.c("\u00c9", (Object)this, (class_11909)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 25.class, 4519)), (long)l2);
        String[] stringArray2 = stringArray;
        try {
            25.c("\u00c9", (Object)this, (long)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 25.class, 4520)), (long)l2);
            25.c("\u00c9", (Object)this, (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 25.class, 4521)), (long)l2);
            if (0Z.5() == null) {
                71.4(new String[1]);
            }
        }
        catch (2Q q) {
            throw 25.a(q);
        }
    }

    static {
        25.b();
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 35;
            case 1 -> 49;
            case 2 -> 17;
            case 3 -> 38;
            case 4 -> 36;
            case 5 -> 33;
            case 6 -> 61;
            case 7 -> 12;
            case 8 -> 56;
            case 9 -> 53;
            case 10 -> 41;
            case 11 -> 30;
            case 12 -> 25;
            case 13 -> 20;
            case 14 -> 18;
            case 15 -> 5;
            case 16 -> 16;
            case 17 -> 47;
            case 18 -> 4;
            case 19 -> 26;
            case 20 -> 8;
            case 21 -> 46;
            case 22 -> 39;
            case 23 -> 2;
            case 24 -> 50;
            case 25 -> 63;
            case 26 -> 42;
            case 27 -> 27;
            case 28 -> 34;
            case 29 -> 32;
            case 30 -> 45;
            case 31 -> 58;
            case 32 -> 31;
            case 33 -> 0;
            case 34 -> 43;
            case 35 -> 1;
            case 36 -> 13;
            case 37 -> 14;
            case 38 -> 62;
            case 39 -> 3;
            case 40 -> 54;
            case 41 -> 22;
            case 42 -> 24;
            case 43 -> 51;
            case 44 -> 44;
            case 45 -> 15;
            case 46 -> 40;
            case 47 -> 7;
            case 48 -> 60;
            case 49 -> 29;
            case 50 -> 52;
            case 51 -> 21;
            case 52 -> 28;
            case 53 -> 6;
            case 54 -> 19;
            case 55 -> 9;
            case 56 -> 59;
            case 57 -> 48;
            case 58 -> 23;
            case 59 -> 11;
            case 60 -> 37;
            case 61 -> 10;
            case 62 -> 57;
            default -> 55;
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
        25.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = h;
        h[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3775);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3776);
        objectArray[2] = Integer.TYPE;
        25.i[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3777);
        objectArray[3] = Long.TYPE;
        25.i[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3778);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3779);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3780);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3781);
        Object[] objectArray2 = objectArray;
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3782);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 25.e(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                25.h[n] = clazz = Class.forName(i[n]);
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
        Field field = 25.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 25.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 25.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = 25.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 25.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 25.c(clazz3, string2, clazz2)) != null) {
                    25.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 25.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        25.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3783))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 25.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 25.class, 4522), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3784)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 25.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 25.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 25.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = 25.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 25.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 25.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        25.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3785))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 25.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 25.class, 4523), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 25.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        25.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3786))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 25.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 25.class, 4524), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3787)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3788));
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
            if (c == 'D' || c == '\u00c9' || c == '\u00ee' || c == 'C') {
                field = 25.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'D' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 25.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ca' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00db' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3789)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3790)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3791)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 25.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3792)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3793)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 25.class, 3794)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(25.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

