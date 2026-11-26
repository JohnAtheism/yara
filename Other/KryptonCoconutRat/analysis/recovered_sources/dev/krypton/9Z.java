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
import net.minecraft.class_310;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public interface 9Z {
    public static final long d = dev.krypton.d.a(-2510138612301209286L, 5782759203929427434L, MethodHandles.lookup().lookupClass()).a(97968164055362L);
    public static final Object[] w = new Object[18];
    public static final String[] x = new String[18];

    public void 0Y(Object[] var1);

    default public boolean 1(Object[] objectArray) {
        return true;
    }

    default public boolean 9(Object[] objectArray) {
        return false;
    }

    default public void 04(Object[] objectArray) {
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static boolean 6(Object[] var0) {
        block29: {
            block24: {
                block28: {
                    block27: {
                        block26: {
                            block25: {
                                block23: {
                                    var1_1 = (class_310)var0[0];
                                    var2_2 = (Long)var0[1];
                                    var4_3 = ((var2_2 = 9Z.d ^ var2_2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9Z.class, 47586))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9Z.class, 47587));
                                    var6_4 = 1Z.0();
                                    try {
                                        try {
                                            v0 = var1_1;
                                            if (var6_4 != 0) break block23;
                                            if (9Z.g("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9Z.class, 47588)), (long)var2_2) == null) break block24;
                                        }
                                        catch (2Q v1) {
                                            throw 9Z.b(v1);
                                        }
                                        v0 = var1_1;
                                    }
                                    catch (2Q v2) {
                                        throw 9Z.b(v2);
                                    }
                                }
                                try {
                                    try {
                                        v3 = var6_4;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9Z.class, 47589)) >= var2_2) {
                                            if (v3 != 0) break block25;
                                            if (9Z.g("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9Z.class, 47590)), (long)var2_2) == null) break block24;
                                        }
                                        ** GOTO lbl38
                                    }
                                    catch (2Q v4) {
                                        throw 9Z.b(v4);
                                    }
                                    v0 = var1_1;
                                }
                                catch (2Q v5) {
                                    throw 9Z.b(v5);
                                }
                            }
                            try {
                                try {
                                    v3 = var6_4;
lbl38:
                                    // 2 sources

                                    if (v3 != 0) break block26;
                                    if (9Z.g("t", (Object)9Z.g("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9Z.class, 47591)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9Z.class, 47592)), (long)var2_2) != false) break block24;
                                }
                                catch (2Q v6) {
                                    throw 9Z.b(v6);
                                }
                                v0 = var1_1;
                            }
                            catch (2Q v7) {
                                throw 9Z.b(v7);
                            }
                        }
                        var8_5 = 9Z.g("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9Z.class, 47593)), (long)var2_2);
                        try {
                            try {
                                v8 = var8_5;
                                if (var6_4 != 0) break block27;
                                if (!(v8 instanceof 9Z)) break block24;
                            }
                            catch (2Q v9) {
                                throw 9Z.b(v9);
                            }
                            v8 = var8_5;
                        }
                        catch (2Q v10) {
                            throw 9Z.b(v10);
                        }
                    }
                    var7_6 = (9Z)v8;
                    try {
                        try {
                            v11 /* !! */  = 9Z.g("D", (Object)var7_6, (Object)new Object[0], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9Z.class, 47594)), (long)var2_2);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9Z.class, 47595)) <= var2_2 || var6_4 != 0) break block28;
                            if (!v11 /* !! */ ) break block24;
                        }
                        catch (2Q v12) {
                            throw 9Z.b(v12);
                        }
                        v13 = new Object[1];
                        v13[0] = var4_3;
                        v11 /* !! */  = 9Z.g("\u00c3", (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9Z.class, 47596)), (long)var2_2);
                    }
                    catch (2Q v14) {
                        throw 9Z.b(v14);
                    }
                }
                try {
                    if (var6_4 != 0) break block29;
                    if (!v11 /* !! */ ) break block24;
                }
                catch (2Q v15) {
                    throw 9Z.b(v15);
                }
                v11 /* !! */  = true;
                break block29;
            }
            v11 /* !! */  = false;
        }
        return v11 /* !! */ ;
    }

    static {
        9Z.a();
    }

    private static 2Q b(2Q q) {
        return q;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (x[n3] != null) {
            return n3;
        }
        Object object = w[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 16;
            case 1 -> 8;
            case 2 -> 22;
            case 3 -> 57;
            case 4 -> 24;
            case 5 -> 35;
            case 6 -> 46;
            case 7 -> 36;
            case 8 -> 0;
            case 9 -> 34;
            case 10 -> 14;
            case 11 -> 59;
            case 12 -> 6;
            case 13 -> 39;
            case 14 -> 12;
            case 15 -> 50;
            case 16 -> 42;
            case 17 -> 47;
            case 18 -> 15;
            case 19 -> 1;
            case 20 -> 3;
            case 21 -> 32;
            case 22 -> 17;
            case 23 -> 20;
            case 24 -> 29;
            case 25 -> 48;
            case 26 -> 61;
            case 27 -> 41;
            case 28 -> 63;
            case 29 -> 40;
            case 30 -> 33;
            case 31 -> 13;
            case 32 -> 60;
            case 33 -> 37;
            case 34 -> 23;
            case 35 -> 21;
            case 36 -> 9;
            case 37 -> 53;
            case 38 -> 62;
            case 39 -> 27;
            case 40 -> 51;
            case 41 -> 45;
            case 42 -> 56;
            case 43 -> 25;
            case 44 -> 2;
            case 45 -> 30;
            case 46 -> 58;
            case 47 -> 11;
            case 48 -> 49;
            case 49 -> 44;
            case 50 -> 5;
            case 51 -> 38;
            case 52 -> 7;
            case 53 -> 31;
            case 54 -> 43;
            case 55 -> 10;
            case 56 -> 52;
            case 57 -> 4;
            case 58 -> 55;
            case 59 -> 18;
            case 60 -> 28;
            case 61 -> 26;
            case 62 -> 54;
            default -> 19;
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
        9Z.x[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = w;
        w[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29410);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29411);
        objectArray[2] = Boolean.TYPE;
        9Z.x[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29412);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29413);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29414);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29415);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29416);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29417);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29418);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29419);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29420);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29421);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29422);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29423);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29424);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29425);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29426);
        Object[] objectArray2 = objectArray;
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29427);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 9Z.a(l, l2);
            object = w[n];
            try {
                if (!(object instanceof String)) break block2;
                9Z.w[n] = clazz = Class.forName(x[n]);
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
        Field field = 9Z.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 9Z.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 9Z.a(l, l2);
        Object object = w[n];
        if (object instanceof String) {
            String string = x[n];
            int n2 = string.indexOf(8);
            Class clazz = 9Z.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 9Z.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 9Z.a(clazz3, string2, clazz2)) != null) {
                    9Z.w[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 9Z.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        9Z.w[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29428))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 9Z.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9Z.class, 47597), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29429)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 9Z.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 9Z.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 9Z.a(l, l2);
        Object object = w[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = x[n];
                int n3 = string2.indexOf(8);
                clazz3 = 9Z.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 9Z.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 9Z.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        9Z.w[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29430))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 9Z.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9Z.class, 47598), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 9Z.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        9Z.w[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29431))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 9Z.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9Z.class, 47599), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29432)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29433));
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
            if (c == 't' || c == 'Y' || c == 'z' || c == '\u00fd') {
                field = 9Z.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'Y' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'z' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 9Z.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'D' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00c3' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29434)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29435)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29436)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 9Z.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29437)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29438)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9Z.class, 29439)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(9Z.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

