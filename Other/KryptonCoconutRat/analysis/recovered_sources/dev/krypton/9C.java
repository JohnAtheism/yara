/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.2Q;
import dev.krypton.39;
import dev.krypton.8c;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Set;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 9C {
    private static final Set 9;
    private static volatile boolean 8;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String dGnqIYyYyO = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 9C() {
    }

    public static boolean 7(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (boolean)9C.a("\u00f8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9C.class, 47455)), (long)l);
    }

    public static synchronized void 1(Object[] objectArray) {
        Object object;
        long l;
        block19: {
            block20: {
                CallSite callSite;
                String[] stringArray;
                block16: {
                    block17: {
                        block18: {
                            Object object2;
                            block14: {
                                8c c;
                                block15: {
                                    boolean bl = (Boolean)objectArray[2];
                                    l = (Long)objectArray[0];
                                    c = (8c)((Object)objectArray[1]);
                                    l = a ^ l;
                                    stringArray = 39.3();
                                    try {
                                        try {
                                            try {
                                                try {
                                                    object2 = bl;
                                                    if (stringArray == null) break block14;
                                                    if (!object2) break block15;
                                                }
                                                catch (2Q q) {
                                                    throw 9C.a(q);
                                                }
                                                callSite = 9C.a("\u00f8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9C.class, 47456)), (long)l);
                                                if (stringArray == null) break block16;
                                            }
                                            catch (2Q q) {
                                                throw 9C.a(q);
                                            }
                                            if (9C.a("\u00f3", (Object)callSite, (Object)((Object)c), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9C.class, 47457)), (long)l) != false) break block17;
                                            break block18;
                                        }
                                        catch (2Q q) {
                                            throw 9C.a(q);
                                        }
                                    }
                                    catch (2Q q) {
                                        throw 9C.a(q);
                                    }
                                }
                                try {
                                    callSite = 9C.a("\u00f8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9C.class, 47458)), (long)l);
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9C.class, 47459)) < l || stringArray == null) break block16;
                                    object2 = 9C.a("\u00f3", (Object)callSite, (Object)((Object)c), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9C.class, 47460)), (long)l);
                                }
                                catch (2Q q) {
                                    throw 9C.a(q);
                                }
                            }
                            if (object2) break block17;
                        }
                        return;
                    }
                    callSite = 9C.a("\u00f8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9C.class, 47461)), (long)l);
                }
                try {
                    object = 9C.a("\u00f3", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9C.class, 47462)), (long)l);
                    if (stringArray == null) break block19;
                    if (object != false) break block20;
                }
                catch (2Q q) {
                    throw 9C.a(q);
                }
                object = true;
                break block19;
            }
            object = false;
        }
        9C.a("G", (boolean)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9C.class, 47463)), (long)l);
    }

    static {
        a.b804821ee8d998c32.a.init(9C.class, 151);
        a = d.a(-8554240739029115928L, -591186015048159252L, MethodHandles.lookup().lookupClass()).a(132067605886043L);
        long l = a ^ 0xC23A8378F37L;
        b = new Object[12];
        c = new String[12];
        9C.a();
        9 = 9C.a("\u00ff", 8c.class, (long)8913105955162002347L, (long)l);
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
            case 0 -> 14;
            case 1 -> 10;
            case 2 -> 1;
            case 3 -> 17;
            case 4 -> 15;
            case 5 -> 59;
            case 6 -> 38;
            case 7 -> 30;
            case 8 -> 60;
            case 9 -> 51;
            case 10 -> 0;
            case 11 -> 58;
            case 12 -> 41;
            case 13 -> 22;
            case 14 -> 46;
            case 15 -> 36;
            case 16 -> 3;
            case 17 -> 63;
            case 18 -> 16;
            case 19 -> 50;
            case 20 -> 24;
            case 21 -> 32;
            case 22 -> 43;
            case 23 -> 44;
            case 24 -> 7;
            case 25 -> 42;
            case 26 -> 11;
            case 27 -> 57;
            case 28 -> 37;
            case 29 -> 35;
            case 30 -> 5;
            case 31 -> 8;
            case 32 -> 56;
            case 33 -> 34;
            case 34 -> 54;
            case 35 -> 52;
            case 36 -> 6;
            case 37 -> 61;
            case 38 -> 33;
            case 39 -> 26;
            case 40 -> 40;
            case 41 -> 39;
            case 42 -> 4;
            case 43 -> 29;
            case 44 -> 19;
            case 45 -> 28;
            case 46 -> 20;
            case 47 -> 31;
            case 48 -> 21;
            case 49 -> 13;
            case 50 -> 62;
            case 51 -> 12;
            case 52 -> 25;
            case 53 -> 49;
            case 54 -> 48;
            case 55 -> 18;
            case 56 -> 45;
            case 57 -> 23;
            case 58 -> 55;
            case 59 -> 2;
            case 60 -> 27;
            case 61 -> 47;
            case 62 -> 9;
            default -> 53;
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
        9C.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29218);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29219);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29220);
        objectArray[3] = Boolean.TYPE;
        9C.c[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29221);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29222);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29223);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29224);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29225);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29226);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29227);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29228);
        Object[] objectArray2 = objectArray;
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29229);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 9C.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                9C.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 9C.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 9C.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 9C.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 9C.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 9C.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 9C.a(clazz3, string2, clazz2)) != null) {
                    9C.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 9C.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        9C.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29230))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 9C.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9C.class, 47464), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29231)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 9C.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 9C.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 9C.a(l, l2);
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
                clazz3 = 9C.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 9C.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 9C.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        9C.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29232))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 9C.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9C.class, 47465), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 9C.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        9C.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29233))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 9C.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9C.class, 47466), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29234)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29235));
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
            if (c == '\u00ca' || c == '\u00d6' || c == '\u00f8' || c == 'G') {
                field = 9C.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ca' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 9C.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f3' ? lookup.findVirtual(clazz, string3, methodType2) : (c == ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9C.class, 5579)) ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29236)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29237)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29238)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static native Object a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29239)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29240)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9C.class, 29241)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(9C.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

