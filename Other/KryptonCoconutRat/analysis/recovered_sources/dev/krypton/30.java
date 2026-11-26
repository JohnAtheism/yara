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
public class 30
extends Enum {
    public static final 30 8;
    public static final 30 5;
    public static final 30 1;
    public static final 30 3;
    private final String 4;
    private static final 30[] 9;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static 30[] values() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 30.class, 7486));
        return (30[])((Enum)((Object)30.a("\u00e1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 30.class, 7487)), (long)l))).clone();
    }

    public static 30 valueOf(String string) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 30.class, 7488));
        return (30)((Object)30.a("\u00c1", 30.class, (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 30.class, 7489)), (long)l));
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private 30() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.4 = var3_2;
    }

    public String toString() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 30.class, 7490));
        return 30.a("v", (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 30.class, 7491)), (long)l);
    }

    private static 30[] 6() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 30.class, 7492));
        return new 30[]{30.a("\u00e1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 30.class, 7493)), (long)l), 30.a("\u00e1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 30.class, 7494)), (long)l), 30.a("\u00e1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 30.class, 7495)), (long)l), 30.a("\u00e1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 30.class, 7496)), (long)l)};
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                30.a = d.a(2360906982107509990L, 6271935302497551355L, MethodHandles.lookup().lookupClass()).a(117478699622381L);
                var9 = 30.a ^ 88350978853437L;
                30.b = new Object[15];
                30.c = new String[15];
                30.a();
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
                var0_3 = new String[8];
                var6_4 = 0;
                var5_5 = "\u00f1\u009b\u0002\u00e6\u0000\u0005\u00df\u00a4\u00eb|\u00f6V'g\u0001 \u0010\u00e2\u00d6\u001ft\u00ac\u00f9*\u00f27Li\u0012BU\u0004\u001e\u00104\u00f9S\u00bd\u00b0\u00a8ht\u00c6\u0019O$\u00bc\u00d4\u000e\u0093\u0010\"H\u001d\u008d\u0007\u00ac\u00b8\u00b7\u00be\u00d9\u00ac\u00aa\u001c*\u00ad\u0094\u0010\u0096\u008e\u001e\u0082\u00bb\u00b5\u00d2\u00dehs\u00f7N\u00bc\u00f9\u00d4;\u0010S\u0086\t\u009e\u00dcM\u00e3\u0096\u00d4\u00c3\u008a\b\u0003Y\u0012]";
                var7_6 = "\u00f1\u009b\u0002\u00e6\u0000\u0005\u00df\u00a4\u00eb|\u00f6V'g\u0001 \u0010\u00e2\u00d6\u001ft\u00ac\u00f9*\u00f27Li\u0012BU\u0004\u001e\u00104\u00f9S\u00bd\u00b0\u00a8ht\u00c6\u0019O$\u00bc\u00d4\u000e\u0093\u0010\"H\u001d\u008d\u0007\u00ac\u00b8\u00b7\u00be\u00d9\u00ac\u00aa\u001c*\u00ad\u0094\u0010\u0096\u008e\u001e\u0082\u00bb\u00b5\u00d2\u00dehs\u00f7N\u00bc\u00f9\u00d4;\u0010S\u0086\t\u009e\u00dcM\u00e3\u0096\u00d4\u00c3\u008a\b\u0003Y\u0012]".length();
                var4_7 = 16;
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
                    var0_3[var6_4++] = 30.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = ";s\u0081y\u0096l\u001e8y%\u00f6\u00b3\u00039\u0099#\u0010\u0094\u00e1\u0000\u00d3\u00a1\u00eb\u00e6\u00eb\u00e8\u00f4\u00a4\u00ce\u00aeQ\u00c0\u00d2";
                    var7_6 = ";s\u0081y\u0096l\u001e8y%\u00f6\u00b3\u00039\u0099#\u0010\u0094\u00e1\u0000\u00d3\u00a1\u00eb\u00e6\u00eb\u00e8\u00f4\u00a4\u00ce\u00aeQ\u00c0\u00d2".length();
                    var4_7 = 16;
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
                    var0_3[var6_4++] = 30.a(var8_9).intern();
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
        30.8 = new 30(var0_3[5], 0, var0_3[2]);
        30.5 = new 30(var0_3[1], 1, var0_3[6]);
        30.1 = new 30(var0_3[7], 2, var0_3[0]);
        30.3 = new 30(var0_3[3], 3, var0_3[4]);
        30.9 = 30.a("\u00c1", (long)-8424418731513792389L, (long)var9);
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 30.class, 893)) & byArray[i];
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
            case 0 -> 45;
            case 1 -> 37;
            case 2 -> 29;
            case 3 -> 41;
            case 4 -> 61;
            case 5 -> 33;
            case 6 -> 38;
            case 7 -> 46;
            case 8 -> 54;
            case 9 -> 31;
            case 10 -> 9;
            case 11 -> 12;
            case 12 -> 51;
            case 13 -> 21;
            case 14 -> 18;
            case 15 -> 14;
            case 16 -> 40;
            case 17 -> 24;
            case 18 -> 43;
            case 19 -> 35;
            case 20 -> 42;
            case 21 -> 34;
            case 22 -> 30;
            case 23 -> 5;
            case 24 -> 2;
            case 25 -> 50;
            case 26 -> 4;
            case 27 -> 63;
            case 28 -> 36;
            case 29 -> 20;
            case 30 -> 53;
            case 31 -> 60;
            case 32 -> 49;
            case 33 -> 44;
            case 34 -> 25;
            case 35 -> 10;
            case 36 -> 3;
            case 37 -> 58;
            case 38 -> 56;
            case 39 -> 55;
            case 40 -> 7;
            case 41 -> 11;
            case 42 -> 16;
            case 43 -> 1;
            case 44 -> 59;
            case 45 -> 23;
            case 46 -> 15;
            case 47 -> 0;
            case 48 -> 48;
            case 49 -> 8;
            case 50 -> 13;
            case 51 -> 26;
            case 52 -> 62;
            case 53 -> 17;
            case 54 -> 47;
            case 55 -> 32;
            case 56 -> 52;
            case 57 -> 22;
            case 58 -> 19;
            case 59 -> 27;
            case 60 -> 6;
            case 61 -> 28;
            case 62 -> 57;
            default -> 39;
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
        30.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5577);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5578);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5579);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5580);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5581);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5582);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5583);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5584);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5585);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5586);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5587);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5588);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5589);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5590);
        Object[] objectArray2 = objectArray;
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5591);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 30.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                30.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 30.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 30.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 30.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 30.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 30.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 30.a(clazz3, string2, clazz2)) != null) {
                    30.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 30.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        30.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5592))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 30.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 30.class, 7497), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5593)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 30.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 30.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 30.a(l, l2);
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
                clazz3 = 30.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 30.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 30.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        30.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5594))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 30.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 30.class, 7498), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 30.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        30.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5595))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 30.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 30.class, 7499), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5596)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5597));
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
            if (c == 'v' || c == '\u00db' || c == '\u00e1' || c == '\u00cb') {
                field = 30.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'v' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00db' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 30.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a2' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00c1' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5598)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5599)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5600)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 30.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5601)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5602)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 30.class, 5603)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(30.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

