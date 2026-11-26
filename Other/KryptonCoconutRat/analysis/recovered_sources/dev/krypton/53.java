/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.2Q;
import dev.krypton.4X;
import dev.krypton.7H;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_2338;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 53 {
    public static final double 5 = 1.0;
    public static final double 1 = 32.0;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String VrwihpCrWw = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 53() {
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static boolean 9(Object[] var0) {
        block14: {
            block13: {
                block12: {
                    var4_1 = (Integer)var0[2];
                    var3_2 = (4X)var0[0];
                    var5_3 = (Integer)var0[3];
                    var1_4 = (Long)var0[1];
                    var6_5 = ((var1_4 = 53.a ^ var1_4) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21894))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21895));
                    var8_6 = 7H.6();
                    try {
                        if (53.a("Z", (Object)53.a("\u00fc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21896)), (long)var1_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21897)), (long)var1_4) == null) {
                            return false;
                        }
                    }
                    catch (2Q v0) {
                        throw 53.a(v0);
                    }
                    v1 = new Object[1];
                    v1[0] = var6_5;
                    var9_7 = 53.a("b", (Object)var3_2, (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21898)), (long)var1_4);
                    try {
                        try {
                            try {
                                v2 /* !! */  = var4_1;
                                if (var1_4 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21899))) {
                                    v3 = 53.a("Z", (Object)53.a("\u00fc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21900)), (long)var1_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21901)), (long)var1_4);
                                    if (!var8_6) break block12;
                                    if (53.a("s", (int)(v2 /* !! */  - (53.a("b", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21902)), (long)var1_4) >> 4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21903)), (long)var1_4) > var9_7) break block13;
                                }
                                ** GOTO lbl45
                            }
                            catch (2Q v4) {
                                throw 53.a(v4);
                            }
                            v5 = var5_3;
                            if (!var8_6) break block14;
                        }
                        catch (2Q v6) {
                            throw 53.a(v6);
                        }
                        v3 = 53.a("Z", (Object)53.a("\u00fc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21904)), (long)var1_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21905)), (long)var1_4);
                    }
                    catch (2Q v7) {
                        throw 53.a(v7);
                    }
                }
                try {
                    v5 = v5 - (53.a("b", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21906)), (long)var1_4) >> 4);
                    if (var1_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21907))) break block14;
                    v2 /* !! */  = (int)53.a("s", (int)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21908)), (long)var1_4);
lbl45:
                    // 2 sources

                    if (v2 /* !! */  > var9_7) break block13;
                    v5 = 1;
                    break block14;
                }
                catch (2Q v8) {
                    throw 53.a(v8);
                }
            }
            v5 = 0;
        }
        return (boolean)v5;
    }

    public static boolean 4(Object[] objectArray) {
        class_2338 class_23382 = (class_2338)objectArray[2];
        long l = (Long)objectArray[0];
        4X x = (4X)objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21909))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21910));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = (int)(53.a("b", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21912)), (long)l) >> 4);
        objectArray2[2] = (int)(53.a("b", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21911)), (long)l) >> 4);
        objectArray2[1] = l2;
        objectArray2[0] = x;
        return (boolean)53.a("s", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21913)), (long)l);
    }

    public static boolean 0(Object[] objectArray) {
        long l = (Long)objectArray[3];
        4X x = (4X)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21914))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21915));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = (int)(53.a("s", (double)((Double)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21917)), (long)l) >> 4);
        objectArray2[2] = (int)(53.a("s", (double)((Double)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21916)), (long)l) >> 4);
        objectArray2[1] = l2;
        objectArray2[0] = x;
        return (boolean)53.a("s", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21918)), (long)l);
    }

    static {
        a.b804821ee8d998c32.a.init(53.class, 126);
        a = d.a(-3701458144493974843L, 7014995819911740957L, MethodHandles.lookup().lookupClass()).a(266490973111298L);
        b = new Object[24];
        c = new String[24];
        53.a();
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
            case 0 -> 17;
            case 1 -> 5;
            case 2 -> 4;
            case 3 -> 19;
            case 4 -> 20;
            case 5 -> 42;
            case 6 -> 28;
            case 7 -> 7;
            case 8 -> 9;
            case 9 -> 3;
            case 10 -> 58;
            case 11 -> 2;
            case 12 -> 57;
            case 13 -> 22;
            case 14 -> 35;
            case 15 -> 32;
            case 16 -> 34;
            case 17 -> 52;
            case 18 -> 41;
            case 19 -> 60;
            case 20 -> 18;
            case 21 -> 39;
            case 22 -> 56;
            case 23 -> 30;
            case 24 -> 31;
            case 25 -> 15;
            case 26 -> 14;
            case 27 -> 54;
            case 28 -> 25;
            case 29 -> 37;
            case 30 -> 49;
            case 31 -> 33;
            case 32 -> 26;
            case 33 -> 40;
            case 34 -> 63;
            case 35 -> 51;
            case 36 -> 21;
            case 37 -> 44;
            case 38 -> 12;
            case 39 -> 36;
            case 40 -> 47;
            case 41 -> 11;
            case 42 -> 48;
            case 43 -> 23;
            case 44 -> 10;
            case 45 -> 61;
            case 46 -> 1;
            case 47 -> 46;
            case 48 -> 45;
            case 49 -> 50;
            case 50 -> 62;
            case 51 -> 29;
            case 52 -> 0;
            case 53 -> 24;
            case 54 -> 59;
            case 55 -> 27;
            case 56 -> 38;
            case 57 -> 8;
            case 58 -> 13;
            case 59 -> 53;
            case 60 -> 43;
            case 61 -> 55;
            case 62 -> 6;
            default -> 16;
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
        53.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12755);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12756);
        objectArray[2] = Boolean.TYPE;
        53.c[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12757);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12758);
        objectArray[4] = Double.TYPE;
        53.c[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12759);
        objectArray[5] = Integer.TYPE;
        53.c[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12760);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12761);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12762);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12763);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12764);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12765);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12766);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12767);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12768);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12769);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12770);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12771);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12772);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12773);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12774);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12775);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12776);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12777);
        Object[] objectArray2 = objectArray;
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12778);
    }

    private static native Class b(long var0, long var2);

    private static native Field a(Class var0, String var1, Class var2);

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = 53.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 53.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 53.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 53.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 53.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 53.a(clazz3, string2, clazz2)) != null) {
                    53.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 53.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        53.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12779))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 53.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21919), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12780)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 53.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 53.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 53.a(l, l2);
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
                clazz3 = 53.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 53.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 53.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        53.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12781))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 53.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21920), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 53.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        53.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12782))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 53.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 53.class, 21921), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12783)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12784));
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
            if (c == 'Z' || c == 'L' || c == '\u00fc' || c == '\u00ca') {
                field = 53.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Z' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 53.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'b' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 's' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12785)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12786)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12787)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 53.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12788)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12789)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 53.class, 12790)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(53.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

