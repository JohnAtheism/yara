/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.1Z;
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
public class 7 {
    private String 9;
    private long 7;
    private long 1;
    private long 5;
    private String 3;
    private double 0;
    private double 2;
    private double 4;
    private double 6;
    private static final long a = d.a(5267416091377509698L, 4641984585599565466L, MethodHandles.lookup().lookupClass()).a(251459027650706L);
    private static final Object[] b = new Object[10];
    private static final String[] c = new String[10];
    private static transient /* synthetic */ String texRCjqMFa = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 7() {
    }

    private boolean 7(Object[] objectArray) {
        Object object;
        block23: {
            block19: {
                long l;
                reference v5;
                int n;
                block22: {
                    long l2;
                    long l3;
                    block21: {
                        7 v0;
                        long l4;
                        long l5;
                        block20: {
                            block18: {
                                l5 = (Long)objectArray[3];
                                l3 = (Long)objectArray[0];
                                l4 = (Long)objectArray[2];
                                l2 = (Long)objectArray[4];
                                l3 = a ^ l3;
                                n = 1Z.5();
                                try {
                                    try {
                                        v0 = this;
                                        if (n == 0) break block18;
                                        if (dev.krypton.7.a("b", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.7.class, 42895)), (long)l3) == null) break block19;
                                    }
                                    catch (2Q q) {
                                        throw dev.krypton.7.a(q);
                                    }
                                    v0 = this;
                                }
                                catch (2Q q) {
                                    throw dev.krypton.7.a(q);
                                }
                            }
                            try {
                                try {
                                    if (n == 0) break block20;
                                    if (dev.krypton.7.a("\u00ba", (Object)dev.krypton.7.a("b", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.7.class, 42896)), (long)l3), (Object)objectArray[1], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.7.class, 42897)), (long)l3) == false) break block19;
                                }
                                catch (2Q q) {
                                    throw dev.krypton.7.a(q);
                                }
                                v0 = this;
                            }
                            catch (2Q q) {
                                throw dev.krypton.7.a(q);
                            }
                        }
                        try {
                            try {
                                v5 = dev.krypton.7.a("b", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.7.class, 42898)), (long)l3);
                                l = l4;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.7.class, 42899)) <= l3 || n == 0) break block21;
                                if (v5 != l) break block19;
                            }
                            catch (2Q q) {
                                throw dev.krypton.7.a(q);
                            }
                            v5 = dev.krypton.7.a("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.7.class, 42900)), (long)l3);
                            l = l5;
                        }
                        catch (2Q q) {
                            throw dev.krypton.7.a(q);
                        }
                    }
                    try {
                        try {
                            if (n == 0) break block22;
                            if (v5 != l) break block19;
                        }
                        catch (2Q q) {
                            throw dev.krypton.7.a(q);
                        }
                        v5 = dev.krypton.7.a("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.7.class, 42901)), (long)l3);
                        l = l2;
                    }
                    catch (2Q q) {
                        throw dev.krypton.7.a(q);
                    }
                }
                try {
                    reference cfr_temp_0 = v5 - l;
                    object = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                    if (n == 0) break block23;
                    if (object) break block19;
                }
                catch (2Q q) {
                    throw dev.krypton.7.a(q);
                }
                object = 1;
                break block23;
            }
            object = false;
        }
        return object;
    }

    static {
        dev.krypton.7.a();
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
            case 0 -> 54;
            case 1 -> 40;
            case 2 -> 60;
            case 3 -> 58;
            case 4 -> 23;
            case 5 -> 10;
            case 6 -> 36;
            case 7 -> 27;
            case 8 -> 17;
            case 9 -> 38;
            case 10 -> 12;
            case 11 -> 28;
            case 12 -> 47;
            case 13 -> 35;
            case 14 -> 20;
            case 15 -> 1;
            case 16 -> 43;
            case 17 -> 59;
            case 18 -> 51;
            case 19 -> 18;
            case 20 -> 11;
            case 21 -> 33;
            case 22 -> 42;
            case 23 -> 19;
            case 24 -> 41;
            case 25 -> 5;
            case 26 -> 37;
            case 27 -> 50;
            case 28 -> 6;
            case 29 -> 56;
            case 30 -> 0;
            case 31 -> 26;
            case 32 -> 16;
            case 33 -> 24;
            case 34 -> 63;
            case 35 -> 31;
            case 36 -> 3;
            case 37 -> 14;
            case 38 -> 2;
            case 39 -> 25;
            case 40 -> 30;
            case 41 -> 32;
            case 42 -> 4;
            case 43 -> 61;
            case 44 -> 29;
            case 45 -> 49;
            case 46 -> 8;
            case 47 -> 46;
            case 48 -> 45;
            case 49 -> 9;
            case 50 -> 62;
            case 51 -> 13;
            case 52 -> 34;
            case 53 -> 53;
            case 54 -> 44;
            case 55 -> 21;
            case 56 -> 57;
            case 57 -> 15;
            case 58 -> 48;
            case 59 -> 22;
            case 60 -> 52;
            case 61 -> 55;
            case 62 -> 39;
            default -> 7;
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
        dev.krypton.7.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25800);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25801);
        objectArray[2] = Boolean.TYPE;
        dev.krypton.7.c[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25802);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25803);
        objectArray[4] = Long.TYPE;
        dev.krypton.7.c[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25804);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25805);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25806);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25807);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25808);
        Object[] objectArray2 = objectArray;
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25809);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = dev.krypton.7.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                dev.krypton.7.b[n] = clazz = Class.forName(c[n]);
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
        Field field = dev.krypton.7.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = dev.krypton.7.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = dev.krypton.7.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = dev.krypton.7.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = dev.krypton.7.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = dev.krypton.7.a(clazz3, string2, clazz2)) != null) {
                    dev.krypton.7.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = dev.krypton.7.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        dev.krypton.7.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25810))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = dev.krypton.7.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.7.class, 42902), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25811)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = dev.krypton.7.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = dev.krypton.7.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = dev.krypton.7.a(l, l2);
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
                clazz3 = dev.krypton.7.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = dev.krypton.7.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = dev.krypton.7.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        dev.krypton.7.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25812))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = dev.krypton.7.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.7.class, 42903), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = dev.krypton.7.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        dev.krypton.7.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25813))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = dev.krypton.7.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.7.class, 42904), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25814)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25815));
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
            if (c == 'b' || c == '\u00f6' || c == 'O' || c == 'L') {
                field = dev.krypton.7.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'b' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f6' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = dev.krypton.7.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ba' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00c1' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25816)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25817)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25818)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = dev.krypton.7.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25819)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25820)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.7.class, 25821)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(7.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

