/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.0a;
import dev.krypton.2Q;
import dev.krypton.3T;
import dev.krypton.7G;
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
public class 83 {
    private static final long a = d.a(7112065773579546523L, -4428317106078036146L, MethodHandles.lookup().lookupClass()).a(215548007297974L);
    private static final Object[] b = new Object[19];
    private static final String[] c = new String[19];
    private static transient /* synthetic */ String wVAhdcengx = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @3T(8=4)
    public void 8(0a a2) {
        CallSite callSite;
        long l;
        long l2;
        block12: {
            CallSite callSite2;
            block13: {
                0Z[] zArray;
                long l3;
                block11: {
                    long l4 = l2 = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 83.class, 45427));
                    l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 83.class, 45428))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 83.class, 45429));
                    l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 83.class, 45430))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 83.class, 45431));
                    long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 83.class, 45432))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 83.class, 45433));
                    zArray = 7G.1();
                    try {
                        if (83.a("\u00d4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 83.class, 45434)), (long)l2) == null) {
                            return;
                        }
                    }
                    catch (2Q q) {
                        throw 83.a(q);
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l5;
                    callSite2 = 83.a("\u00ca", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 83.class, 45435)), (long)l2);
                    try {
                        callSite = callSite2;
                        if (zArray != null) break block11;
                        if (callSite == null) return;
                    }
                    catch (2Q q) {
                        throw 83.a(q);
                    }
                    callSite = callSite2;
                }
                try {
                    try {
                        try {
                            if (zArray != null) break block12;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l3;
                            if (83.a("\u00f5", (Object)callSite, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 83.class, 45436)), (long)l2) == false) break block13;
                        }
                        catch (2Q q) {
                            throw 83.a(q);
                        }
                        if (83.a("\u00dc", (Object)83.a("\u00d4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 83.class, 45437)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 83.class, 45438)), (long)l2) == 83.a("\u00dc", (Object)83.a("\u00d4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 83.class, 45439)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 83.class, 45440)), (long)l2)) break block13;
                        return;
                    }
                    catch (2Q q) {
                        throw 83.a(q);
                    }
                }
                catch (2Q q) {
                    throw 83.a(q);
                }
            }
            callSite = callSite2;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = a2;
        83.a("\u00f5", (Object)callSite, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 83.class, 45441)), (long)l2);
    }

    static {
        83.a();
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
            case 0 -> 59;
            case 1 -> 40;
            case 2 -> 16;
            case 3 -> 62;
            case 4 -> 30;
            case 5 -> 45;
            case 6 -> 13;
            case 7 -> 43;
            case 8 -> 19;
            case 9 -> 17;
            case 10 -> 56;
            case 11 -> 14;
            case 12 -> 9;
            case 13 -> 36;
            case 14 -> 34;
            case 15 -> 37;
            case 16 -> 35;
            case 17 -> 50;
            case 18 -> 63;
            case 19 -> 57;
            case 20 -> 12;
            case 21 -> 33;
            case 22 -> 51;
            case 23 -> 2;
            case 24 -> 23;
            case 25 -> 6;
            case 26 -> 44;
            case 27 -> 39;
            case 28 -> 7;
            case 29 -> 26;
            case 30 -> 5;
            case 31 -> 18;
            case 32 -> 3;
            case 33 -> 47;
            case 34 -> 53;
            case 35 -> 42;
            case 36 -> 41;
            case 37 -> 22;
            case 38 -> 21;
            case 39 -> 48;
            case 40 -> 49;
            case 41 -> 11;
            case 42 -> 32;
            case 43 -> 61;
            case 44 -> 10;
            case 45 -> 55;
            case 46 -> 54;
            case 47 -> 1;
            case 48 -> 8;
            case 49 -> 38;
            case 50 -> 27;
            case 51 -> 4;
            case 52 -> 15;
            case 53 -> 24;
            case 54 -> 20;
            case 55 -> 28;
            case 56 -> 46;
            case 57 -> 58;
            case 58 -> 0;
            case 59 -> 31;
            case 60 -> 25;
            case 61 -> 29;
            case 62 -> 60;
            default -> 52;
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
        83.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27774);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27775);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27776);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27777);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27778);
        objectArray[5] = Void.TYPE;
        83.c[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27779);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27780);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27781);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27782);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27783);
        objectArray[10] = Boolean.TYPE;
        83.c[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27784);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27785);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27786);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27787);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27788);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27789);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27790);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27791);
        Object[] objectArray2 = objectArray;
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27792);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 83.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                83.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 83.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 83.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 83.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 83.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 83.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 83.a(clazz3, string2, clazz2)) != null) {
                    83.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 83.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        83.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27793))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 83.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 83.class, 45442), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27794)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 83.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 83.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 83.a(l, l2);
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
                clazz3 = 83.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 83.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 83.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        83.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27795))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 83.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 83.class, 45443), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 83.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        83.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27796))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 83.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 83.class, 45444), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27797)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27798));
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
            if (c == '\u00dc' || c == '\u00db' || c == '\u00d4' || c == 'H') {
                field = 83.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dc' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00db' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 83.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f5' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00ca' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27799)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27800)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27801)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 83.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27802)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27803)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 83.class, 27804)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(83.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

