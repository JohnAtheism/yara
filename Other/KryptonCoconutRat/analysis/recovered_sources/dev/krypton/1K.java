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
public class 1K
extends Enum {
    public static final 1K 8;
    public static final 1K 5;
    public static final 1K 3;
    public static final 1K 2;
    public static final 1K 1;
    public static final 1K 7;
    public final String 9;
    private final String 0;
    private static final 1K[] 6;
    private static final long a;
    private static final long b;
    private static final Object[] c;
    private static final String[] d;

    public static 1K[] values() {
        long l = a ^ 0x43AD61D8E411L;
        return (1K[])((Enum)((Object)1K.a("\u00f1", (long)3387180177945992711L, (long)l))).clone();
    }

    public static 1K valueOf(String string) {
        long l = a ^ 0xC7C01B1B12L;
        return (1K)((Object)1K.a("\u00e7", 1K.class, (Object)string, (long)-3458506537369461043L, (long)l));
    }

    /*
     * WARNING - void declaration
     */
    private 1K() {
        void var4_1;
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.0 = var3_2;
        this.9 = var4_1;
    }

    public String toString() {
        long l = a ^ 0x412B2A4964F3L;
        return 1K.a("\u00ee", (Object)((Object)this), (long)-5772955243177894936L, (long)l);
    }

    private static 1K[] 8() {
        long l = a ^ 0x5F64845B4AFFL;
        1K[] kArray = new 1K[(int)b];
        kArray[0] = 1K.a("\u00f1", (long)-9084178720672418371L, (long)l);
        kArray[1] = 1K.a("\u00f1", (long)-9084041106572744577L, (long)l);
        kArray[2] = 1K.a("\u00f1", (long)-9084285002620405043L, (long)l);
        kArray[3] = 1K.a("\u00f1", (long)-9083820817597523351L, (long)l);
        kArray[4] = 1K.a("\u00f1", (long)-9084108535636025498L, (long)l);
        kArray[5] = 1K.a("\u00f1", (long)-9083935187194704200L, (long)l);
        return kArray;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    a.b804821ee8d998c32.a.init(1K.class, 61);
                    1K.a = dev.krypton.d.a(7098483486164226445L, 4436282779433580316L, MethodHandles.lookup().lookupClass()).a(232236332113449L);
                    var14 = 1K.a ^ 101395443432015L;
                    1K.c = new Object[17];
                    1K.d = new String[17];
                    1K.a();
                    var6_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var14 >>> 56);
                    for (var7_2 = 1; var7_2 < 8; ++var7_2) {
                        v2 = v2;
                        v2[var7_2] = (byte)(var14 << var7_2 * 8 >>> 56);
                    }
                    var6_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var5_3 = new String[17];
                    var11_4 = 0;
                    var10_5 = "\u00bc-\u00d7\u0016\u0090O\u00aag\b\u0000Q\u00e5dM\u009b!P\b\u0012\u00ea>z\u00b96\u001a\u0081\b\u00b2\u00ad \u00e0^\u00e8aI\u0010{\u00a3\u008c\u00e9\u00fe\u008d 2+\u0014\u008e\u0085\u0006?\u00c0\u0015\u0010\u008c\u00c4$X\u00b5O\u001e.\u000b\u00f0&\u00d7\u00968\u00b2#\b\u00e7\u00f3Q,\u0098\u00d6!u\b\u00bc-\u00d7\u0016\u0090O\u00aag\b\u00b5O\u0099\u00db\u00dc\u001e\u00dc\u0004\u0010\u008e\u008d\u0081\u00e3Nj\u009fGV\u0090\u00f1}l\u00c7\u0007-\u0010a\u0011\u00c9)\u0019\u00ad\u00cd\u0085E%\u00c6\u00d2\u008e\b\u00b7\u00b3\b\u00b2\u00ad \u00e0^\u00e8aI\b#\u00d6\u00df\u0081)\u00db\u00a1\u00bf\u0010{\u00a3\u008c\u00e9\u00fe\u008d 2+\u0014\u008e\u0085\u0006?\u00c0\u0015\b\u0000Q\u00e5dM\u009b!P";
                    var12_6 = "\u00bc-\u00d7\u0016\u0090O\u00aag\b\u0000Q\u00e5dM\u009b!P\b\u0012\u00ea>z\u00b96\u001a\u0081\b\u00b2\u00ad \u00e0^\u00e8aI\u0010{\u00a3\u008c\u00e9\u00fe\u008d 2+\u0014\u008e\u0085\u0006?\u00c0\u0015\u0010\u008c\u00c4$X\u00b5O\u001e.\u000b\u00f0&\u00d7\u00968\u00b2#\b\u00e7\u00f3Q,\u0098\u00d6!u\b\u00bc-\u00d7\u0016\u0090O\u00aag\b\u00b5O\u0099\u00db\u00dc\u001e\u00dc\u0004\u0010\u008e\u008d\u0081\u00e3Nj\u009fGV\u0090\u00f1}l\u00c7\u0007-\u0010a\u0011\u00c9)\u0019\u00ad\u00cd\u0085E%\u00c6\u00d2\u008e\b\u00b7\u00b3\b\u00b2\u00ad \u00e0^\u00e8aI\b#\u00d6\u00df\u0081)\u00db\u00a1\u00bf\u0010{\u00a3\u008c\u00e9\u00fe\u008d 2+\u0014\u008e\u0085\u0006?\u00c0\u0015\b\u0000Q\u00e5dM\u009b!P".length();
                    var9_7 = 8;
                    var8_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v3 = ++var8_8;
                        v4 = var10_5.substring(v3, v3 + var9_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var5_3[var11_4++] = 1K.a(var13_9).intern();
                        if ((var8_8 += var9_7) < var12_6) {
                            var9_7 = var10_5.charAt(var8_8);
                            ** continue;
                        }
                        var10_5 = "K\u00be\u008cu\u00a7<\u00d4\u00c5\b#\u00d6\u00df\u0081)\u00db\u00a1\u00bf";
                        var12_6 = "K\u00be\u008cu\u00a7<\u00d4\u00c5\b#\u00d6\u00df\u0081)\u00db\u00a1\u00bf".length();
                        var9_7 = 8;
                        var8_8 = -1;
lbl37:
                        // 2 sources

                        while (true) {
                            v6 = ++var8_8;
                            v4 = var10_5.substring(v6, v6 + var9_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var5_3[var11_4++] = 1K.a(var13_9).intern();
                        if ((var8_8 += var9_7) < var12_6) {
                            var9_7 = var10_5.charAt(var8_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_9 = var6_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var14 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var14 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl66:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = 8116300417071285328L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        1K.b = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        1K.8 = new 1K(var5_3[4], 0, var5_3[13], null);
        1K.5 = new 1K(var5_3[16], 1, var5_3[12], var5_3[6]);
        1K.3 = new 1K(var5_3[0], 2, var5_3[7], var5_3[2]);
        1K.2 = new 1K(var5_3[9], 3, var5_3[10], var5_3[5]);
        1K.1 = new 1K(var5_3[1], 4, var5_3[14], var5_3[15]);
        1K.7 = new 1K(var5_3[11], 5, var5_3[3], var5_3[8]);
        1K.6 = 1K.a("\u00e7", (long)-1055966441920159044L, (long)var14);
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
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 17;
            case 1 -> 26;
            case 2 -> 38;
            case 3 -> 28;
            case 4 -> 3;
            case 5 -> 62;
            case 6 -> 39;
            case 7 -> 36;
            case 8 -> 51;
            case 9 -> 40;
            case 10 -> 60;
            case 11 -> 16;
            case 12 -> 35;
            case 13 -> 41;
            case 14 -> 12;
            case 15 -> 33;
            case 16 -> 54;
            case 17 -> 6;
            case 18 -> 19;
            case 19 -> 23;
            case 20 -> 10;
            case 21 -> 18;
            case 22 -> 43;
            case 23 -> 8;
            case 24 -> 11;
            case 25 -> 34;
            case 26 -> 46;
            case 27 -> 49;
            case 28 -> 15;
            case 29 -> 42;
            case 30 -> 0;
            case 31 -> 29;
            case 32 -> 9;
            case 33 -> 1;
            case 34 -> 37;
            case 35 -> 20;
            case 36 -> 31;
            case 37 -> 2;
            case 38 -> 25;
            case 39 -> 45;
            case 40 -> 48;
            case 41 -> 7;
            case 42 -> 61;
            case 43 -> 59;
            case 44 -> 56;
            case 45 -> 57;
            case 46 -> 13;
            case 47 -> 14;
            case 48 -> 47;
            case 49 -> 21;
            case 50 -> 4;
            case 51 -> 5;
            case 52 -> 53;
            case 53 -> 27;
            case 54 -> 50;
            case 55 -> 32;
            case 56 -> 58;
            case 57 -> 24;
            case 58 -> 63;
            case 59 -> 55;
            case 60 -> 22;
            case 61 -> 30;
            case 62 -> 44;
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
        1K.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "'7\u001d'\u0003[:\"\u001ff\u0006\u0007r\u0019";
        objectArray[1] = "Y/'8<\u0018R 6wA\u0000A'?>";
        objectArray[2] = ",\\h:\fS'SyugQ3P";
        objectArray[3] = "eXq\u00139pnW`\\TpnJt";
        objectArray[4] = "\u0017yRQ\u000e\u0017'GOD\fV\"\u001b\u0007\u007fC";
        objectArray[5] = "{x,z\u001bHKF1o\u0019\tN\u001ayTV";
        objectArray[6] = "\u0015\u0011/wUx\u001e\u001e>84v\u0015\u0015:b";
        objectArray[7] = "OA=0\u0001%\bB;p`a\u001fT}g'qv\nkx\u0001fM\nn;\u0019\u001f\u0006T>5\nzHUm\nYnK\na0\u001emMJ\u0000";
        objectArray[8] = "u\u0012=\u00023\u0016p\u0003nrhpk\u001dmM:\u0015%\u001c>";
        objectArray[9] = ".\nEG\u001bu+\u001b\u00167C\u0013.\nEG\u001bu+\u001b\u0016";
        objectArray[10] = "\u0011\u0014gw]m\u0014\u00054\u0007\u0007\u000b\u0011\u0014gw]m\u0014\u00054";
        objectArray[11] = "/\tE\u001f;W*\u0018\u0016oh1/\tE\u001f;W*\u0018\u0016";
        objectArray[12] = "q*r\u0012oTt;!b32q*r\u0012oTt;!";
        objectArray[13] = "\u0004w#9Z\u001f\u0001fpI\u0004y\u0004w#9Z\u001f\u0001fp";
        objectArray[14] = "\u0013\u007f?W\u0017$\u0016nl'NB\u0013\u007f?W\u0017$\u0016nl";
        objectArray[15] = "J\u001cn\t,\u0004O\r=yqb\u0018N\u007fIq\u001c\u0015Mn\u001a";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\u0011UB>O3\u0014D\u0011N\u001cUC\u0007S~\u0012+N\u0004B-,";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 1K.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                1K.c[n] = clazz = Class.forName(d[n]);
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
        Field field = 1K.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 1K.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 1K.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = 1K.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 1K.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 1K.a(clazz3, string2, clazz2)) != null) {
                    1K.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 1K.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        1K.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 1K.b(468266641579089L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 1K.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 1K.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 1K.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = 1K.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 1K.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 1K.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        1K.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 1K.b(468266641579089L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 1K.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        1K.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 1K.b(468266641579089L, 0L);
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
            if (c == '\u00ee' || c == 'w' || c == '\u00f1' || c == 'Q') {
                field = 1K.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ee' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'w' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 1K.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ea' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00e7' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = 1K.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("dev/krypton/1K" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(1K.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

