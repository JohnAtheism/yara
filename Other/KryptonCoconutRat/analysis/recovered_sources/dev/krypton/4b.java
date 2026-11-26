/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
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
 */
public class 4b
extends Enum {
    public static final 4b 5;
    public static final 4b 4;
    public static final 4b 9;
    private final String 3;
    private static final 4b[] 1;
    private static boolean 6;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static 4b[] values() {
        long l = a ^ 0x58623B7D6504L;
        return (4b[])((Enum)((Object)4b.a("U", (long)-720550450120030669L, (long)l))).clone();
    }

    public static 4b valueOf(String string) {
        long l = a ^ 0x2E07F0BF522FL;
        return (4b)((Object)4b.a("\u00e6", 4b.class, (Object)string, (long)-4528170786525503945L, (long)l));
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private 4b() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.3 = var3_2;
    }

    public String toString() {
        long l = a ^ 0x75CAF1C8B381L;
        return 4b.a("M", (Object)((Object)this), (long)2343137958013794849L, (long)l);
    }

    private static 4b[] 7() {
        long l = a ^ 0x7E22008CE471L;
        return new 4b[]{4b.a("U", (long)8607506127869004717L, (long)l), 4b.a("U", (long)8608010853082363561L, (long)l), 4b.a("U", (long)8607970149289571559L, (long)l)};
    }

    /*
     * Unable to fully structure code
     */
    static {
        block12: {
            block11: {
                a.b804821ee8d998c32.a.init(4b.class, 97);
                4b.a = d.a(7525990134835189943L, 5337499297732767622L, MethodHandles.lookup().lookupClass()).a(73338163265427L);
                var9 = 4b.a ^ 79696669904959L;
                4b.b = new Object[14];
                4b.c = new String[14];
                4b.a();
                if (!4b.4()) {
                    4b.9(true);
                }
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
                var0_3 = new String[6];
                var6_4 = 0;
                var5_5 = "\u0084X\u00c9\u008b\u00bc\u0006\u00fc=\u0010O\u00a4p\u00f0\t\u0082\u00c6\u008b\u00bcLot\u00d2+Y\u00be\bL\u00fd\u0012\u00a0\u008f\u00bd\u00f6\u00f6\bL\u00fd\u0012\u00a0\u008f\u00bd\u00f6\u00f6";
                var7_6 = "\u0084X\u00c9\u008b\u00bc\u0006\u00fc=\u0010O\u00a4p\u00f0\t\u0082\u00c6\u008b\u00bcLot\u00d2+Y\u00be\bL\u00fd\u0012\u00a0\u008f\u00bd\u00f6\u00f6\bL\u00fd\u0012\u00a0\u008f\u00bd\u00f6\u00f6".length();
                var4_7 = 8;
                var3_8 = -1;
lbl25:
                // 2 sources

                while (true) {
                    v3 = ++var3_8;
                    v4 = var5_5.substring(v3, v3 + var4_7);
                    v5 = -1;
                    break block11;
                    break;
                }
lbl30:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = 4b.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u0084X\u00c9\u008b\u00bc\u0006\u00fc=\u0010O\u00a4p\u00f0\t\u0082\u00c6\u008b\u00bcLot\u00d2+Y\u00be";
                    var7_6 = "\u0084X\u00c9\u008b\u00bc\u0006\u00fc=\u0010O\u00a4p\u00f0\t\u0082\u00c6\u008b\u00bcLot\u00d2+Y\u00be".length();
                    var4_7 = 8;
                    var3_8 = -1;
lbl39:
                    // 2 sources

                    while (true) {
                        v6 = ++var3_8;
                        v4 = var5_5.substring(v6, v6 + var4_7);
                        v5 = 0;
                        break block11;
                        break;
                    }
                    break;
                }
lbl44:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = 4b.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    break block12;
                    break;
                }
            }
            var8_9 = var1_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl56:
                // 1 sources

                ** continue;
            }
        }
        4b.5 = new 4b(var0_3[4], 0, var0_3[0]);
        4b.4 = new 4b(var0_3[5], 1, var0_3[1]);
        4b.9 = new 4b(var0_3[2], 2, var0_3[3]);
        4b.1 = 4b.a("\u00e6", (long)-8990489093762794291L, (long)var9);
    }

    public static void 9(boolean bl) {
        6 = bl;
    }

    public static boolean 4() {
        return 6;
    }

    public static boolean 1() {
        boolean bl = 4b.4();
        return !bl;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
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
            case 0 -> 3;
            case 1 -> 53;
            case 2 -> 7;
            case 3 -> 11;
            case 4 -> 8;
            case 5 -> 19;
            case 6 -> 22;
            case 7 -> 15;
            case 8 -> 14;
            case 9 -> 58;
            case 10 -> 44;
            case 11 -> 31;
            case 12 -> 46;
            case 13 -> 48;
            case 14 -> 54;
            case 15 -> 21;
            case 16 -> 6;
            case 17 -> 41;
            case 18 -> 40;
            case 19 -> 33;
            case 20 -> 50;
            case 21 -> 32;
            case 22 -> 23;
            case 23 -> 57;
            case 24 -> 55;
            case 25 -> 9;
            case 26 -> 52;
            case 27 -> 24;
            case 28 -> 16;
            case 29 -> 4;
            case 30 -> 13;
            case 31 -> 28;
            case 32 -> 2;
            case 33 -> 17;
            case 34 -> 51;
            case 35 -> 26;
            case 36 -> 61;
            case 37 -> 63;
            case 38 -> 59;
            case 39 -> 38;
            case 40 -> 29;
            case 41 -> 56;
            case 42 -> 47;
            case 43 -> 60;
            case 44 -> 42;
            case 45 -> 34;
            case 46 -> 49;
            case 47 -> 18;
            case 48 -> 43;
            case 49 -> 27;
            case 50 -> 5;
            case 51 -> 12;
            case 52 -> 30;
            case 53 -> 20;
            case 54 -> 0;
            case 55 -> 36;
            case 56 -> 37;
            case 57 -> 45;
            case 58 -> 25;
            case 59 -> 1;
            case 60 -> 39;
            case 61 -> 35;
            case 62 -> 10;
            default -> 62;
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
        4b.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0012z .\t#\u0019u1ab!\rv";
        objectArray[1] = "\u001b)Opw\u0001\u0010&^?\u001a\u0001\u0010;J";
        objectArray[2] = "s_3Hq4xP\"\u0007\f,kW+N";
        objectArray[3] = ";d|\u001f4g&q~^1;kc";
        objectArray[4] = "\u0004\u0002~{'r4<cn%31`.|j";
        objectArray[5] = "C\u0007-\u00108ss90\u0005:2ve}\u0017u";
        objectArray[6] = "\u000786Ra|\f7'\u001d\u0000r\u0007<#G";
        objectArray[7] = "?\u0004Rif\u0017=\u0005_\ne\u0012d\t[Mu{9HDwb\u0012bE\f;\u001bBzLF0|\u0007p\u001a\u0007\n$\u000bd\u0017Kf&\nit";
        objectArray[8] = "N\u001dhy&x\u0005\u001f3(E/t@&h{q\u0010\nm&x";
        objectArray[9] = "\u001dc9\n55Vab[Vd'>w\u001bh<Ct<Uk[";
        objectArray[10] = "qe\u0004.nh:g_\u007f\r7K9^sle%r\\(=";
        objectArray[11] = "#TVv\u0001#hV\r'bq\u0019\b\f+\u0003.wC\u000epR";
        objectArray[12] = "y_\r#TF2]Vr7\u0015C\u0003W~VK-HU%\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "N6o:h\u0012\u000544k\u000bGti)c{F\u0013,#5:";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 4b.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                4b.b[n] = clazz = Class.forName(c[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static native Field a(Class var0, String var1, Class var2);

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = 4b.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 4b.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 4b.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 4b.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 4b.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 4b.a(clazz3, string2, clazz2)) != null) {
                    4b.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 4b.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        4b.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 4b.b(472005624972748L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 4b.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 4b.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 4b.a(l, l2);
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
                clazz3 = 4b.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 4b.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 4b.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        4b.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 4b.b(472005624972748L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 4b.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        4b.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 4b.b(472005624972748L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchMethodException in ").append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append(", ");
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
            if (c == 'M' || c == '\u00cb' || c == 'U' || c == '\u00ef') {
                field = 4b.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'M' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cb' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'U' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 4b.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00e6' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 4b.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("dev/krypton/4b" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(4b.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

