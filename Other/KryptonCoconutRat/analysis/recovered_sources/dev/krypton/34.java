/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.1Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.3h;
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
public class 34 {
    public static final int 0;
    private static final 2l 4;
    private static final 2l 5;
    private static final 2l 1;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String EDbnDnOsnq = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 34() {
    }

    public static boolean 3(Object[] objectArray) {
        int n;
        block22: {
            block19: {
                int n2;
                int n3;
                long l;
                int n4;
                block21: {
                    int n5;
                    int n6;
                    block20: {
                        int n7;
                        int n8;
                        block18: {
                            n8 = (Integer)objectArray[2];
                            int n9 = (Integer)objectArray[0];
                            n4 = (Integer)objectArray[4];
                            l = (Long)objectArray[3];
                            n6 = (Integer)objectArray[1];
                            n7 = (Integer)objectArray[5];
                            n3 = (Integer)objectArray[6];
                            l = a ^ l;
                            n2 = 1Z.0();
                            try {
                                try {
                                    n = n9;
                                    if (n2 != 0) break block18;
                                    if (n < n8) break block19;
                                }
                                catch (2Q q) {
                                    throw 34.a(q);
                                }
                                n = n9;
                            }
                            catch (2Q q) {
                                throw 34.a(q);
                            }
                        }
                        try {
                            try {
                                try {
                                    int n10 = n8;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8530)) > l) {
                                        if (n2 != 0) break block20;
                                        n10 = n10 + n7;
                                    }
                                    if (n >= n10) break block19;
                                }
                                catch (2Q q) {
                                    throw 34.a(q);
                                }
                                n = n6;
                                if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8531)) || n2 != 0) break block21;
                            }
                            catch (2Q q) {
                                throw 34.a(q);
                            }
                            n5 = n4;
                        }
                        catch (2Q q) {
                            throw 34.a(q);
                        }
                    }
                    if (n < n5) break block19;
                    n = n6;
                }
                try {
                    try {
                        int n11 = n2;
                        if (l < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8532))) {
                            if (n11 != 0) break block22;
                            n11 = n4 + n3;
                        }
                        if (n >= n11) break block19;
                    }
                    catch (2Q q) {
                        throw 34.a(q);
                    }
                    n = 1;
                    break block22;
                }
                catch (2Q q) {
                    throw 34.a(q);
                }
            }
            n = 0;
        }
        return n != 0;
    }

    public static void 0(Object[] objectArray) {
        CallSite callSite;
        3h h;
        int n = (Integer)objectArray[4];
        int n2 = (Integer)objectArray[2];
        long l = (Long)objectArray[1];
        boolean bl = (Boolean)objectArray[5];
        3h h2 = (3h)objectArray[0];
        int n3 = (Integer)objectArray[3];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8533))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8534));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8535))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8536));
        try {
            h = h2;
            callSite = bl ? 34.a("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8537)), (long)l) : 34.a("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8538)), (long)l);
        }
        catch (2Q q) {
            throw 34.a(q);
        }
        Object[] objectArray2 = new Object[7];
        objectArray2[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 34.class, 601);
        objectArray2[5] = (double)(n3 + n);
        objectArray2[4] = (double)(n2 + n);
        objectArray2[3] = (double)n3;
        objectArray2[2] = l3;
        objectArray2[1] = (double)n2;
        objectArray2[0] = callSite;
        34.a("C", (Object)h, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8539)), (long)l);
        CallSite callSite2 = 34.a("p", (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 34.class, 166)), (float)((float)n * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 34.class, 167))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8540)), (long)l);
        Object[] objectArray3 = new Object[6];
        objectArray3[5] = l4;
        objectArray3[4] = 34.a("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8541)), (long)l);
        objectArray3[3] = (double)callSite2;
        objectArray3[2] = (double)((float)n3 + ((float)n - callSite2) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 34.class, 169)));
        objectArray3[1] = (double)((float)n2 + ((float)n - callSite2) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 34.class, 168)));
        objectArray3[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5912);
        34.a("p", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8542)), (long)l);
    }

    public static double 9(Object[] objectArray) {
        double d2 = (Double)objectArray[4];
        double d3 = (Double)objectArray[6];
        3h h = (3h)objectArray[0];
        double d4 = (Double)objectArray[3];
        2l l = (2l)objectArray[5];
        long l2 = (Long)objectArray[2];
        String string = (String)objectArray[1];
        long l3 = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8543))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8544));
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = d3;
        objectArray2[4] = l;
        objectArray2[3] = d2;
        objectArray2[2] = l3;
        objectArray2[1] = d4;
        objectArray2[0] = string;
        return (double)34.a("C", (Object)h, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8545)), (long)l2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                34.a = d.a(5641370356402723850L, 5261158257588543239L, MethodHandles.lookup().lookupClass()).a(50853151883815L);
                v0 = var11 = 34.a ^ 82435211540724L;
                var13_1 = (v0 ^ -4296374622749657142L) & 4078827499166750718L;
                var15_2 = (v0 ^ 6774837596010741246L) & 111177564877355901L;
                34.b = new Object[19];
                34.c = new String[19];
                34.a();
                var1_3 = Cipher.getInstance("DES/CBC/NoPadding");
                v1 = SecretKeyFactory.getInstance("DES");
                v2 = new byte[8];
                v3 = v2;
                v2[0] = (byte)(var11 >>> 56);
                for (var2_4 = 1; var2_4 < 8; ++var2_4) {
                    v3 = v3;
                    v3[var2_4] = (byte)(var11 << var2_4 * 8 >>> 56);
                }
                var1_3.init(2, (Key)v1.generateSecret(new DESKeySpec(v3)), new IvParameterSpec(new byte[8]));
                var0_5 = new long[12];
                var4_6 = 0;
                var5_7 = "r\u00e14>C\u0011\u0095+\u0082\u00c3\u00b2@\u00a8\u0010\u008a\"3o*NF\u00b6\u0013\u0098\f?\u00eb\f\u00e3@\u00c6\u00c1\u008d\u00cd\u00bb\u009f[u\u00f3\u00d4\u00ab\u00b2\u00f6yX\u00aa\u008d\u001c7y\u00f7X\u00d1\u00a2L\u00fa\u00e4\u0082\u00ef\u00cf$\u0099\u00d0B\u00d6\u00cc/\u00c2\u008d\u008a\u000b\u00d9\u000e\u008b\u0005\u00ab2w\u00a7\u0001";
                var6_8 = "r\u00e14>C\u0011\u0095+\u0082\u00c3\u00b2@\u00a8\u0010\u008a\"3o*NF\u00b6\u0013\u0098\f?\u00eb\f\u00e3@\u00c6\u00c1\u008d\u00cd\u00bb\u009f[u\u00f3\u00d4\u00ab\u00b2\u00f6yX\u00aa\u008d\u001c7y\u00f7X\u00d1\u00a2L\u00fa\u00e4\u0082\u00ef\u00cf$\u0099\u00d0B\u00d6\u00cc/\u00c2\u008d\u008a\u000b\u00d9\u000e\u008b\u0005\u00ab2w\u00a7\u0001".length();
                var3_9 = 0;
                while (true) {
                    var7_10 = var5_7.substring(var3_9, var3_9 += 8).getBytes("ISO-8859-1");
                    v4 = var0_5;
                    v5 = var4_6++;
                    v6 = ((long)var7_10[0] & 255L) << 56 | ((long)var7_10[1] & 255L) << 48 | ((long)var7_10[2] & 255L) << 40 | ((long)var7_10[3] & 255L) << 32 | ((long)var7_10[4] & 255L) << 24 | ((long)var7_10[5] & 255L) << 16 | ((long)var7_10[6] & 255L) << 8 | (long)var7_10[7] & 255L;
                    v7 = -1;
                    break block8;
                    break;
                }
lbl31:
                // 1 sources

                while (true) {
                    v4[v5] = v8;
                    if (var3_9 < var6_8) ** continue;
                    var5_7 = "\u00ec;r \u00a9\u001c\u00c5\u000e\u00b4\u0012{0\u00e9-]\u0081";
                    var6_8 = "\u00ec;r \u00a9\u001c\u00c5\u000e\u00b4\u0012{0\u00e9-]\u0081".length();
                    var3_9 = 0;
                    while (true) {
                        var7_10 = var5_7.substring(var3_9, var3_9 += 8).getBytes("ISO-8859-1");
                        v4 = var0_5;
                        v5 = var4_6++;
                        v6 = ((long)var7_10[0] & 255L) << 56 | ((long)var7_10[1] & 255L) << 48 | ((long)var7_10[2] & 255L) << 40 | ((long)var7_10[3] & 255L) << 32 | ((long)var7_10[4] & 255L) << 24 | ((long)var7_10[5] & 255L) << 16 | ((long)var7_10[6] & 255L) << 8 | (long)var7_10[7] & 255L;
                        v7 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl44:
                // 1 sources

                while (true) {
                    v4[v5] = v8;
                    if (var3_9 < var6_8) ** continue;
                    break block9;
                    break;
                }
            }
            var8_11 = v6;
            var10_12 = var1_3.doFinal(new byte[]{(byte)(var8_11 >>> 56), (byte)(var8_11 >>> 48), (byte)(var8_11 >>> 40), (byte)(var8_11 >>> 32), (byte)(var8_11 >>> 24), (byte)(var8_11 >>> 16), (byte)(var8_11 >>> 8), (byte)var8_11});
            v8 = ((long)var10_12[0] & 255L) << 56 | ((long)var10_12[1] & 255L) << 48 | ((long)var10_12[2] & 255L) << 40 | ((long)var10_12[3] & 255L) << 32 | ((long)var10_12[4] & 255L) << 24 | ((long)var10_12[5] & 255L) << 16 | ((long)var10_12[6] & 255L) << 8 | (long)var10_12[7] & 255L;
            switch (v7) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl57:
                // 1 sources

                ** continue;
            }
        }
        34.0 = (int)var0_5[6];
        34.4 = new 2l((int)var0_5[8], (int)var0_5[1], (int)var0_5[0], (int)var0_5[10], var15_2);
        34.5 = new 2l((int)var0_5[4], (int)var0_5[7], (int)var0_5[2], (int)var0_5[11], var15_2);
        34.1 = new 2l((int)var0_5[9], (int)var0_5[3], var13_1, (int)var0_5[5]);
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
            case 0 -> 60;
            case 1 -> 52;
            case 2 -> 24;
            case 3 -> 22;
            case 4 -> 39;
            case 5 -> 19;
            case 6 -> 35;
            case 7 -> 3;
            case 8 -> 15;
            case 9 -> 16;
            case 10 -> 61;
            case 11 -> 63;
            case 12 -> 34;
            case 13 -> 50;
            case 14 -> 28;
            case 15 -> 26;
            case 16 -> 13;
            case 17 -> 17;
            case 18 -> 29;
            case 19 -> 53;
            case 20 -> 57;
            case 21 -> 14;
            case 22 -> 10;
            case 23 -> 4;
            case 24 -> 58;
            case 25 -> 54;
            case 26 -> 9;
            case 27 -> 41;
            case 28 -> 20;
            case 29 -> 49;
            case 30 -> 40;
            case 31 -> 59;
            case 32 -> 0;
            case 33 -> 36;
            case 34 -> 27;
            case 35 -> 1;
            case 36 -> 18;
            case 37 -> 43;
            case 38 -> 25;
            case 39 -> 31;
            case 40 -> 38;
            case 41 -> 11;
            case 42 -> 12;
            case 43 -> 51;
            case 44 -> 8;
            case 45 -> 21;
            case 46 -> 62;
            case 47 -> 44;
            case 48 -> 46;
            case 49 -> 55;
            case 50 -> 42;
            case 51 -> 6;
            case 52 -> 45;
            case 53 -> 37;
            case 54 -> 48;
            case 55 -> 33;
            case 56 -> 32;
            case 57 -> 56;
            case 58 -> 23;
            case 59 -> 30;
            case 60 -> 2;
            case 61 -> 7;
            case 62 -> 5;
            default -> 47;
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
        34.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5913);
        objectArray[1] = Float.TYPE;
        34.c[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5914);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5915);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5916);
        objectArray[4] = Void.TYPE;
        34.c[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5917);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5918);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5919);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5920);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5921);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5922);
        objectArray[10] = Double.TYPE;
        34.c[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5923);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5924);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5925);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5926);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5927);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5928);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5929);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5930);
        Object[] objectArray2 = objectArray;
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5931);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 34.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                34.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 34.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 34.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 34.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 34.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 34.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 34.a(clazz3, string2, clazz2)) != null) {
                    34.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 34.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        34.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5932))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 34.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8546), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5933)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 34.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 34.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 34.a(l, l2);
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
                clazz3 = 34.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 34.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 34.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        34.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5934))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 34.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8547), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 34.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        34.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5935))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 34.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 34.class, 8548), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5936)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5937));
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
            if (c == '\u00a4' || c == 'A' || c == '\u00f1' || c == '$') {
                field = 34.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'A' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 34.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'C' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'p' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5938)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5939)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5940)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 34.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5941)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5942)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 34.class, 5943)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(34.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

