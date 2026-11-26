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
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 10
extends Enum {
    public static final 10 2;
    public static final 10 9;
    private final String 1;
    private static final 10[] 7;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static 10[] values() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 10.class, 1666));
        return (10[])((Enum)((Object)10.a("\u00e9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 10.class, 1667)), (long)l))).clone();
    }

    public static 10 valueOf(String string) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 10.class, 1668));
        return (10)((Object)10.a("N", 10.class, (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 10.class, 1669)), (long)l));
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private 10() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.1 = var3_2;
    }

    public String toString() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 10.class, 1670));
        return 10.a("\u00cd", (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 10.class, 1671)), (long)l);
    }

    private static 10[] 8() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 10.class, 1672));
        return new 10[]{10.a("\u00e9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 10.class, 1673)), (long)l), 10.a("\u00e9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 10.class, 1674)), (long)l)};
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                10.a = d.a(-366994310427487560L, 7521234508208803339L, MethodHandles.lookup().lookupClass()).a(131997661784526L);
                var9 = 10.a ^ 85615699469598L;
                10.b = new Object[13];
                10.c = new String[13];
                10.a();
                var1_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var2_2 = 1; var2_2 < 8; ++var2_2) {
                    v2 = v2;
                    v2[var2_2] = (byte)(var9 << var2_2 * 8 >>> 56);
                }
                var1_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var0_3 = new String[4];
                var6_4 = 0;
                var5_5 = "\u00cf\u00a7\u00dd~\u00d9w\u00acg\b\u00f8\u00e1\u00d19\u00e2\u00f2\u00c9\u00fd";
                var7_6 = "\u00cf\u00a7\u00dd~\u00d9w\u00acg\b\u00f8\u00e1\u00d19\u00e2\u00f2\u00c9\u00fd".length();
                var4_7 = 8;
                var3_8 = -1;
lbl22:
                // 2 sources

                while (true) {
                    v3 = ++var3_8;
                    v4 = var5_5.substring(v3, v3 + var4_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl27:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = 10.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u00cf\u00a7\u00dd~\u00d9w\u00acg\b\u00f8\u00e1\u00d19\u00e2\u00f2\u00c9\u00fd";
                    var7_6 = "\u00cf\u00a7\u00dd~\u00d9w\u00acg\b\u00f8\u00e1\u00d19\u00e2\u00f2\u00c9\u00fd".length();
                    var4_7 = 8;
                    var3_8 = -1;
lbl36:
                    // 2 sources

                    while (true) {
                        v6 = ++var3_8;
                        v4 = var5_5.substring(v6, v6 + var4_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl41:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = 10.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var1_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl53:
                // 1 sources

                ** continue;
            }
        }
        10.2 = new 10(var0_3[3], 0, var0_3[1]);
        10.9 = new 10(var0_3[0], 1, var0_3[2]);
        10.7 = 10.a("N", (long)-3376830549969034071L, (long)var9);
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 10.class, 228)) & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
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
            case 0 -> 1;
            case 1 -> 32;
            case 2 -> 63;
            case 3 -> 26;
            case 4 -> 25;
            case 5 -> 15;
            case 6 -> 18;
            case 7 -> 55;
            case 8 -> 37;
            case 9 -> 20;
            case 10 -> 3;
            case 11 -> 30;
            case 12 -> 14;
            case 13 -> 16;
            case 14 -> 43;
            case 15 -> 0;
            case 16 -> 57;
            case 17 -> 31;
            case 18 -> 62;
            case 19 -> 53;
            case 20 -> 49;
            case 21 -> 34;
            case 22 -> 8;
            case 23 -> 50;
            case 24 -> 40;
            case 25 -> 58;
            case 26 -> 56;
            case 27 -> 24;
            case 28 -> 48;
            case 29 -> 52;
            case 30 -> 28;
            case 31 -> 44;
            case 32 -> 11;
            case 33 -> 9;
            case 34 -> 5;
            case 35 -> 17;
            case 36 -> 61;
            case 37 -> 10;
            case 38 -> 13;
            case 39 -> 19;
            case 40 -> 54;
            case 41 -> 36;
            case 42 -> 42;
            case 43 -> 38;
            case 44 -> 6;
            case 45 -> 60;
            case 46 -> 51;
            case 47 -> 21;
            case 48 -> 47;
            case 49 -> 33;
            case 50 -> 7;
            case 51 -> 35;
            case 52 -> 4;
            case 53 -> 2;
            case 54 -> 45;
            case 55 -> 27;
            case 56 -> 41;
            case 57 -> 59;
            case 58 -> 39;
            case 59 -> 29;
            case 60 -> 46;
            case 61 -> 22;
            case 62 -> 12;
            default -> 23;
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
        10.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1544);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1545);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1546);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1547);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1548);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1549);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1550);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1551);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1552);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1553);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1554);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1555);
        Object[] objectArray2 = objectArray;
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1556);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 10.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                10.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 10.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 10.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 10.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 10.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 10.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 10.a(clazz3, string2, clazz2)) != null) {
                    10.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 10.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        10.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1557))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 10.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 10.class, 1675), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1558)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 10.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 10.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 10.a(l, l2);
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
                clazz3 = 10.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 10.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 10.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        10.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1559))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 10.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 10.class, 1676), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 10.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        10.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1560))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 10.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 10.class, 1677), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1561)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1562));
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
            if (c == '\u00cd' || c == '\u00dd' || c == '\u00e9' || c == '\u00c6') {
                field = 10.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 10.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c0' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'N' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1563)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1564)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1565)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 10.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1566)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1567)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 10.class, 1568)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(10.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

