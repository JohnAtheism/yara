/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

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
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 7U {
    public String 3;
    public String 9;
    private static final long a = d.a(6771849187805768732L, 3434543101606308421L, MethodHandles.lookup().lookupClass()).a(261172348679504L);
    private static final Object[] b = new Object[5];
    private static final String[] c = new String[5];
    private static transient /* synthetic */ String TREFvEMOwk = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 7U(long l, String string, String string2) {
        l = a ^ l;
        7U.a("l", (Object)this, (String)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7U.class, 43864)), (long)l);
        7U.a("l", (Object)this, (String)string2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7U.class, 43865)), (long)l);
    }

    static {
        7U.a();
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
            case 0 -> 16;
            case 1 -> 60;
            case 2 -> 18;
            case 3 -> 47;
            case 4 -> 41;
            case 5 -> 34;
            case 6 -> 54;
            case 7 -> 11;
            case 8 -> 45;
            case 9 -> 19;
            case 10 -> 61;
            case 11 -> 32;
            case 12 -> 13;
            case 13 -> 53;
            case 14 -> 0;
            case 15 -> 10;
            case 16 -> 22;
            case 17 -> 39;
            case 18 -> 17;
            case 19 -> 46;
            case 20 -> 58;
            case 21 -> 2;
            case 22 -> 8;
            case 23 -> 37;
            case 24 -> 4;
            case 25 -> 43;
            case 26 -> 50;
            case 27 -> 30;
            case 28 -> 48;
            case 29 -> 56;
            case 30 -> 5;
            case 31 -> 15;
            case 32 -> 6;
            case 33 -> 57;
            case 34 -> 25;
            case 35 -> 29;
            case 36 -> 44;
            case 37 -> 28;
            case 38 -> 21;
            case 39 -> 59;
            case 40 -> 12;
            case 41 -> 51;
            case 42 -> 31;
            case 43 -> 35;
            case 44 -> 62;
            case 45 -> 9;
            case 46 -> 42;
            case 47 -> 52;
            case 48 -> 40;
            case 49 -> 23;
            case 50 -> 20;
            case 51 -> 24;
            case 52 -> 63;
            case 53 -> 26;
            case 54 -> 36;
            case 55 -> 7;
            case 56 -> 3;
            case 57 -> 27;
            case 58 -> 55;
            case 59 -> 1;
            case 60 -> 38;
            case 61 -> 33;
            case 62 -> 14;
            default -> 49;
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
        7U.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7U.class, 26646);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7U.class, 26647);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7U.class, 26648);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7U.class, 26649);
        Object[] objectArray2 = objectArray;
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7U.class, 26650);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 7U.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                7U.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 7U.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 7U.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 7U.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 7U.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 7U.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 7U.a(clazz3, string2, clazz2)) != null) {
                    7U.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 7U.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        7U.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7U.class, 26651))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 7U.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7U.class, 43866), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7U.class, 26652)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 7U.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 7U.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 7U.a(l, l2);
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
                clazz3 = 7U.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 7U.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 7U.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        7U.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7U.class, 26653))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 7U.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7U.class, 43867), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 7U.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        7U.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7U.class, 26654))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 7U.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7U.class, 43868), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7U.class, 26655)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7U.class, 26656));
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
            if (c == 'C' || c == 'l' || c == '\u00d0' || c == '\u00cf') {
                field = 7U.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'C' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 7U.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'j' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00c9' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7U.class, 26657)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7U.class, 26658)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7U.class, 26659)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 7U.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7U.class, 26660)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7U.class, 26661)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7U.class, 26662)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(7U.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

