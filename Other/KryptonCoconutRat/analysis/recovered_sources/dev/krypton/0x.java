/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.3Z;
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
public class 0x {
    public 3Z 2;
    public 0x 4;
    public int 8;
    public int 9;
    public int 6;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String HUfRAFKoEa = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 0x(3Z z, long l, 0x x, int n, int n2) {
        l = a ^ l;
        0x.a("\u00c8", (Object)this, (3Z)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0x.class, 1585)), (long)l);
        0x.a("\u00c8", (Object)this, (0x)x, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0x.class, 1586)), (long)l);
        0x.a("\u00c8", (Object)this, (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0x.class, 1587)), (long)l);
        String string = 3Z.3();
        0x.a("\u00c8", (Object)this, (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0x.class, 1588)), (long)l);
        String string2 = string;
        try {
            0x.a("\u00c8", (Object)this, (int)(n + n2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0x.class, 1589)), (long)l);
            if (string2 == null) {
                0Z.7(new String[2]);
            }
        }
        catch (2Q q) {
            throw 0x.a(q);
        }
    }

    static {
        a.b804821ee8d998c32.a.init(0x.class, 178);
        a = d.a(-5698328507703305029L, 102419860238074430L, MethodHandles.lookup().lookupClass()).a(271905046360804L);
        b = new Object[9];
        c = new String[9];
        0x.a();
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
            case 1 -> 6;
            case 2 -> 22;
            case 3 -> 56;
            case 4 -> 18;
            case 5 -> 17;
            case 6 -> 44;
            case 7 -> 57;
            case 8 -> 60;
            case 9 -> 52;
            case 10 -> 50;
            case 11 -> 11;
            case 12 -> 61;
            case 13 -> 49;
            case 14 -> 42;
            case 15 -> 20;
            case 16 -> 35;
            case 17 -> 63;
            case 18 -> 47;
            case 19 -> 27;
            case 20 -> 13;
            case 21 -> 39;
            case 22 -> 38;
            case 23 -> 33;
            case 24 -> 26;
            case 25 -> 1;
            case 26 -> 21;
            case 27 -> 9;
            case 28 -> 55;
            case 29 -> 16;
            case 30 -> 3;
            case 31 -> 30;
            case 32 -> 59;
            case 33 -> 4;
            case 34 -> 46;
            case 35 -> 7;
            case 36 -> 8;
            case 37 -> 24;
            case 38 -> 2;
            case 39 -> 58;
            case 40 -> 32;
            case 41 -> 15;
            case 42 -> 29;
            case 43 -> 43;
            case 44 -> 40;
            case 45 -> 0;
            case 46 -> 28;
            case 47 -> 19;
            case 48 -> 5;
            case 49 -> 48;
            case 50 -> 54;
            case 51 -> 36;
            case 52 -> 14;
            case 53 -> 41;
            case 54 -> 23;
            case 55 -> 53;
            case 56 -> 37;
            case 57 -> 31;
            case 58 -> 51;
            case 59 -> 34;
            case 60 -> 45;
            case 61 -> 12;
            case 62 -> 10;
            default -> 25;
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
        0x.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1411);
        objectArray[1] = Integer.TYPE;
        0x.c[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1412);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1413);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1414);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1415);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1416);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1417);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1418);
        Object[] objectArray2 = objectArray;
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1419);
    }

    private static native Class b(long var0, long var2);

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = 0x.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 0x.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 0x.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 0x.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 0x.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 0x.a(clazz3, string2, clazz2)) != null) {
                    0x.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 0x.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        0x.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1420))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 0x.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0x.class, 1590), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1421)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 0x.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 0x.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 0x.a(l, l2);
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
                clazz3 = 0x.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 0x.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 0x.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        0x.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1422))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 0x.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0x.class, 1591), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 0x.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        0x.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1423))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 0x.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0x.class, 1592), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1424)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1425));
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
            if (c == 'F' || c == '\u00c8' || c == 'X' || c == 'g') {
                field = 0x.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 0x.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d3' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00ee' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1426)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1427)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1428)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 0x.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1429)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1430)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0x.class, 1431)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(0x.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

