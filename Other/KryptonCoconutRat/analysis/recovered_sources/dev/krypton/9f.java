/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.2l;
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
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1935;
import net.minecraft.class_3414;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 9f
extends Enum {
    public static final 9f 8;
    public static final 9f 0;
    public static final 9f 1;
    public static final 9f 5;
    private final String 6;
    private final 2l 3;
    private final class_1792 4;
    private final class_3414 9;
    private static final 9f[] 7;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static 9f[] values() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47890));
        return (9f[])((Enum)((Object)9f.a("F", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47891)), (long)l))).clone();
    }

    public static 9f valueOf(String string) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47892));
        return (9f)((Object)9f.a("\u00ed", 9f.class, (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47893)), (long)l));
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private 9f(class_1792 class_17922, class_3414 class_34142) {
        void var6_4;
        void var5_3;
        void var2_-1;
        void var1_-1;
        this.6 = class_17922;
        this.3 = class_34142;
        this.4 = var5_3;
        this.9 = var6_4;
    }

    public String 3() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47894));
        return 9f.a("j", (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47895)), (long)l);
    }

    public 2l 4() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47896));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47897))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47898));
        return new 2l((int)9f.a("j", (Object)9f.a("j", (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47899)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47900)), (long)l), (int)9f.a("j", (Object)9f.a("j", (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47901)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47902)), (long)l), (int)9f.a("j", (Object)9f.a("j", (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47903)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47904)), (long)l), (int)9f.a("j", (Object)9f.a("j", (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47905)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47906)), (long)l), l2);
    }

    public class_1799 9() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47907));
        return new class_1799((class_1935)9f.a("j", (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47908)), (long)l));
    }

    public class_3414 1() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47909));
        return 9f.a("j", (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47910)), (long)l);
    }

    private static 9f[] 5() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47911));
        return new 9f[]{9f.a("F", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47912)), (long)l), 9f.a("F", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47913)), (long)l), 9f.a("F", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47914)), (long)l), 9f.a("F", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47915)), (long)l)};
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        a.b804821ee8d998c32.a.init(9f.class, 11);
                        9f.a = d.a(-5669629943485422394L, -8774434564339242844L, MethodHandles.lookup().lookupClass()).a(127242650734345L);
                        var20 = 9f.a ^ 76826666458593L;
                        var22_1 = (var20 ^ 2355397105645310211L) & -2662052032641368193L;
                        9f.b = new Object[38];
                        9f.c = new String[38];
                        9f.a();
                        var12_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var13_3 = 1; var13_3 < 8; ++var13_3) {
                            v2 = v2;
                            v2[var13_3] = (byte)(var20 << var13_3 * 8 >>> 56);
                        }
                        var12_2.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var11_4 = new String[8];
                        var17_5 = 0;
                        var16_6 = "Bs9\u00e0\u00c0Q.K\b\u00faj\"\fv}\u0085\u00a7\b\u009a$\u00aek\u00c8v\u0019\u00df\bPt\u00ca\tk\u00fec\u00bc\b\u0096r\u00cf\u00fd\u00e3L\u00bd\u000e\b\u00ca\u00e5d\u00ce\u00be/\u00ba\u009a";
                        var18_7 = "Bs9\u00e0\u00c0Q.K\b\u00faj\"\fv}\u0085\u00a7\b\u009a$\u00aek\u00c8v\u0019\u00df\bPt\u00ca\tk\u00fec\u00bc\b\u0096r\u00cf\u00fd\u00e3L\u00bd\u000e\b\u00ca\u00e5d\u00ce\u00be/\u00ba\u009a".length();
                        var15_8 = 8;
                        var14_9 = -1;
lbl25:
                        // 2 sources

                        while (true) {
                            v3 = ++var14_9;
                            v4 = var16_6.substring(v3, v3 + var15_8);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl30:
                        // 1 sources

                        while (true) {
                            var11_4[var17_5++] = 9f.a(var19_10).intern();
                            if ((var14_9 += var15_8) < var18_7) {
                                var15_8 = var16_6.charAt(var14_9);
                                ** continue;
                            }
                            var16_6 = "^\u00fe6b)?|>\b\u00ef\u00b1\u0012D\u00eb`!\u00a5";
                            var18_7 = "^\u00fe6b)?|>\b\u00ef\u00b1\u0012D\u00eb`!\u00a5".length();
                            var15_8 = 8;
                            var14_9 = -1;
lbl39:
                            // 2 sources

                            while (true) {
                                v6 = ++var14_9;
                                v4 = var16_6.substring(v6, v6 + var15_8);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl44:
                        // 1 sources

                        while (true) {
                            var11_4[var17_5++] = 9f.a(var19_10).intern();
                            if ((var14_9 += var15_8) < var18_7) {
                                var15_8 = var16_6.charAt(var14_9);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_10 = var12_2.doFinal(v4.getBytes("ISO-8859-1"));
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
                var1_11 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var2_12 = 1; var2_12 < 8; ++var2_12) {
                    v9 = v9;
                    v9[var2_12] = (byte)(var20 << var2_12 * 8 >>> 56);
                }
                var1_11.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var0_13 = new long[12];
                var4_14 = 0;
                var5_15 = "\u009a>4\\\u00b0\u00ec\u001dM\u00a5l\u000eI\u00c8\u00df\u00beS*\u00b7\u00e5:\u00cd\u00b3\u00b9\u00c9\u0081\u001d\u0096\u001e\u00e9_\u008b\u0098-\u00d0\u00e8\u00178>\u00a89\u0005\u0006\u00c5\u00e6\u00d4\u00bb\u00df\u00c8\u00df\u00a3M \u001f\u00042@\u00b2\u008c\u009f\u00d9\r\tl\u00f1\u0095d&\u00cb$/\u0003\u0098\u00b4\u00898\u00ca\u00e6\u00f8v\u0003";
                var6_16 = "\u009a>4\\\u00b0\u00ec\u001dM\u00a5l\u000eI\u00c8\u00df\u00beS*\u00b7\u00e5:\u00cd\u00b3\u00b9\u00c9\u0081\u001d\u0096\u001e\u00e9_\u008b\u0098-\u00d0\u00e8\u00178>\u00a89\u0005\u0006\u00c5\u00e6\u00d4\u00bb\u00df\u00c8\u00df\u00a3M \u001f\u00042@\u00b2\u008c\u009f\u00d9\r\tl\u00f1\u0095d&\u00cb$/\u0003\u0098\u00b4\u00898\u00ca\u00e6\u00f8v\u0003".length();
                var3_17 = 0;
                while (true) {
                    var7_18 = var5_15.substring(var3_17, var3_17 += 8).getBytes("ISO-8859-1");
                    v10 = var0_13;
                    v11 = var4_14++;
                    v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[2] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl80:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var3_17 < var6_16) ** continue;
                    var5_15 = "\u00e1\u00e20\u00e8\u00e9mQE&\u000bX\u00f5C\u009aF|";
                    var6_16 = "\u00e1\u00e20\u00e8\u00e9mQE&\u000bX\u00f5C\u009aF|".length();
                    var3_17 = 0;
                    while (true) {
                        var7_18 = var5_15.substring(var3_17, var3_17 += 8).getBytes("ISO-8859-1");
                        v10 = var0_13;
                        v11 = var4_14++;
                        v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[2] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl93:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var3_17 < var6_16) ** continue;
                    break block21;
                    break;
                }
            }
            var8_19 = v12;
            var10_20 = var1_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            v14 = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[2] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl106:
                // 1 sources

                ** continue;
            }
        }
        9f.8 = new 9f(var11_4[1], 0, var11_4[3], new 2l((int)var0_13[7], (int)var0_13[10], (int)var0_13[6], (int)var0_13[3], var22_1), (class_1792)9f.a("F", (long)2911126733050734118L, (long)var20), (class_3414)9f.a("\u00aa", (Object)9f.a("F", (long)2911978060399399074L, (long)var20), (long)2911278708691526275L, (long)var20));
        9f.0 = new 9f(var11_4[4], 1, var11_4[6], new 2l((int)var0_13[1], (int)var0_13[9], (int)var0_13[11], (int)var0_13[3], var22_1), (class_1792)9f.a("F", (long)2911720514081686847L, (long)var20), (class_3414)9f.a("\u00aa", (Object)9f.a("F", (long)2912101980666172709L, (long)var20), (long)2911278708691526275L, (long)var20));
        9f.1 = new 9f(var11_4[2], 2, var11_4[0], new 2l((int)var0_13[8], (int)var0_13[5], (int)var0_13[2], (int)var0_13[3], var22_1), (class_1792)9f.a("F", (long)2912235571186533648L, (long)var20), (class_3414)9f.a("\u00aa", (Object)9f.a("F", (long)2912501114476882321L, (long)var20), (long)2911278708691526275L, (long)var20));
        9f.5 = new 9f(var11_4[7], 3, var11_4[5], new 2l((int)var0_13[0], (int)var0_13[4], (int)var0_13[4], (int)var0_13[3], var22_1), (class_1792)9f.a("F", (long)2912467122694190930L, (long)var20), (class_3414)9f.a("F", (long)2911579418045912519L, (long)var20));
        9f.7 = 9f.a("\u00ed", (long)2912199199379393159L, (long)var20);
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9f.class, 5631)) & byArray[i];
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

    private static native int a(long var0, long var2);

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29647);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29648);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29649);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29650);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29651);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29652);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29653);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29654);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29655);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29656);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29657);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29658);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29659);
        objectArray[13] = Integer.TYPE;
        9f.c[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29660);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29661);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29662);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29663);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29664);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29665);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29666);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29667);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29668);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29669);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29670);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29671);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29672);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29673);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29674);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29675);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29676);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29677);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29678);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29679);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29680);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29681);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29682);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29683);
        Object[] objectArray2 = objectArray;
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29684);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 9f.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                9f.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 9f.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 9f.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 9f.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 9f.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 9f.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 9f.a(clazz3, string2, clazz2)) != null) {
                    9f.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 9f.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        9f.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29685))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 9f.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47916), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29686)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        int n = 9f.a(l, l2);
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
                clazz3 = 9f.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 9f.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 9f.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        9f.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29687))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 9f.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47917), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 9f.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        9f.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29688))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 9f.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9f.class, 47918), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29689)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29690));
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
            if (c == 'j' || c == 'M' || c == 'F' || c == 'I') {
                field = 9f.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'j' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'F' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 9f.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00aa' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00ed' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29691)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29692)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29693)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 9f.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29694)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29695)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9f.class, 29696)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(9f.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

