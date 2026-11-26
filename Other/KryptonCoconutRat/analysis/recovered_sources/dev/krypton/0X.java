/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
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
public class 0X
extends Enum {
    public static final 0X 6;
    public static final 0X 9;
    public static final 0X 7;
    public static final 0X 4;
    private static final 0X[] 8;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static 0X[] values() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0X.class, 1107));
        return (0X[])((Enum)((Object)0X.a("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0X.class, 1108)), (long)l))).clone();
    }

    public static 0X valueOf(String string) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0X.class, 1109));
        return (0X)((Object)0X.a("l", 0X.class, (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0X.class, 1110)), (long)l));
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private 0X() {
        void var2_-1;
        void var1_-1;
    }

    private static 0X[] 4() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0X.class, 1111));
        return new 0X[]{0X.a("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0X.class, 1112)), (long)l), 0X.a("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0X.class, 1113)), (long)l), 0X.a("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0X.class, 1114)), (long)l), 0X.a("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0X.class, 1115)), (long)l)};
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                a.b804821ee8d998c32.a.init(0X.class, 107);
                0X.a = d.a(-5676049239985005556L, 7960150577368307955L, MethodHandles.lookup().lookupClass()).a(146540030384286L);
                var9 = 0X.a ^ 82798244000427L;
                0X.b = new Object[14];
                0X.c = new String[14];
                0X.a();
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
                var5_5 = ".\u00dbN\u00bc\u0093\u00ac\u0013\u00dbr\u00f6\u001b\u001e\u00f8Y\u00af\u008a]\u00dd\u00b40?\u00f7\u00bcJ\u0010\u00a8Q\u008e\u00cc\u0093v\u009b\u0000\u00bc\u0081\u001e\u0001*\u001c\b\u00c1";
                var7_6 = ".\u00dbN\u00bc\u0093\u00ac\u0013\u00dbr\u00f6\u001b\u001e\u00f8Y\u00af\u008a]\u00dd\u00b40?\u00f7\u00bcJ\u0010\u00a8Q\u008e\u00cc\u0093v\u009b\u0000\u00bc\u0081\u001e\u0001*\u001c\b\u00c1".length();
                var4_7 = 24;
                var3_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var3_8;
                    v4 = var5_5.substring(v3, v3 + var4_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = 0X.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "S\u00ea\u0091\u00b6ni\u00b21\u0018\f\u00bf\u00bf\u00d9X/\u0005\u00cb\r\t\u00cf\u00e2o7!\u0081CC\u00ad\u001f\u00f2\u00c8O\u0085";
                    var7_6 = "S\u00ea\u0091\u00b6ni\u00b21\u0018\f\u00bf\u00bf\u00d9X/\u0005\u00cb\r\t\u00cf\u00e2o7!\u0081CC\u00ad\u001f\u00f2\u00c8O\u0085".length();
                    var4_7 = 8;
                    var3_8 = -1;
lbl37:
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
lbl42:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = 0X.a(var8_9).intern();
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
lbl54:
                // 1 sources

                ** continue;
            }
        }
        0X.6 = new 0X(var0_3[1], 0);
        0X.9 = new 0X(var0_3[3], 1);
        0X.7 = new 0X(var0_3[2], 2);
        0X.4 = new 0X(var0_3[0], 3);
        0X.8 = 0X.a("l", (long)1514999376792596783L, (long)var9);
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 0X.class, 195)) & byArray[i];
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
            case 0 -> 5;
            case 1 -> 21;
            case 2 -> 44;
            case 3 -> 7;
            case 4 -> 60;
            case 5 -> 47;
            case 6 -> 11;
            case 7 -> 24;
            case 8 -> 33;
            case 9 -> 45;
            case 10 -> 4;
            case 11 -> 35;
            case 12 -> 19;
            case 13 -> 8;
            case 14 -> 28;
            case 15 -> 10;
            case 16 -> 49;
            case 17 -> 58;
            case 18 -> 38;
            case 19 -> 50;
            case 20 -> 22;
            case 21 -> 13;
            case 22 -> 1;
            case 23 -> 43;
            case 24 -> 36;
            case 25 -> 6;
            case 26 -> 37;
            case 27 -> 14;
            case 28 -> 39;
            case 29 -> 9;
            case 30 -> 2;
            case 31 -> 18;
            case 32 -> 34;
            case 33 -> 20;
            case 34 -> 59;
            case 35 -> 62;
            case 36 -> 29;
            case 37 -> 42;
            case 38 -> 57;
            case 39 -> 55;
            case 40 -> 53;
            case 41 -> 15;
            case 42 -> 61;
            case 43 -> 30;
            case 44 -> 16;
            case 45 -> 32;
            case 46 -> 51;
            case 47 -> 3;
            case 48 -> 12;
            case 49 -> 17;
            case 50 -> 0;
            case 51 -> 52;
            case 52 -> 54;
            case 53 -> 31;
            case 54 -> 40;
            case 55 -> 63;
            case 56 -> 41;
            case 57 -> 27;
            case 58 -> 26;
            case 59 -> 56;
            case 60 -> 25;
            case 61 -> 23;
            case 62 -> 46;
            default -> 48;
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
        0X.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 902);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 903);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 904);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 905);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 906);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 907);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 908);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 909);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 910);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 911);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 912);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 913);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 914);
        Object[] objectArray2 = objectArray;
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 915);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 0X.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                0X.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 0X.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 0X.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 0X.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 0X.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 0X.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 0X.a(clazz3, string2, clazz2)) != null) {
                    0X.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 0X.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        0X.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 916))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 0X.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0X.class, 1116), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 917)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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

    private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method d(long l, long l2) {
        int n = 0X.a(l, l2);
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
                clazz3 = 0X.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 0X.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 0X.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        0X.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 918))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 0X.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0X.class, 1117), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 0X.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        0X.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 919))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 0X.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0X.class, 1118), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 920)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 921));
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
            if (c == 'T' || c == 'o' || c == 'O' || c == '\u00dd') {
                field = 0X.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'T' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'o' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 0X.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00df' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'l' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 922)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 923)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 924)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 0X.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 925)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 926)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0X.class, 927)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(0X.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

