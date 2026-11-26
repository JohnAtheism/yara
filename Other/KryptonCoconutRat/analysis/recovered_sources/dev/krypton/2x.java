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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 2x
extends Enum {
    public static final 2x 0;
    public static final 2x 1_;
    public static final 2x 1;
    public static final 2x 9;
    public static final 2x 7;
    public static final 2x 3;
    public static final 2x 6;
    public static final 2x 2;
    public static final 2x 1p;
    public static final 2x 4;
    public static final 2x 5;
    public static final 2x 1T;
    public static final 2x 1l;
    public static final 2x 1M;
    private static final 2x[] 8;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public static 2x[] values() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6481));
        return (2x[])((Enum)((Object)2x.b("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6482)), (long)l))).clone();
    }

    public static 2x valueOf(String string) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6483));
        return (2x)((Object)2x.b("\u00da", 2x.class, (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6484)), (long)l));
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private 2x() {
        void var2_-1;
        void var1_-1;
    }

    private static 2x[] 3() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6485));
        2x[] xArray = new 2x[2x.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2x.class, 857)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6486)) ^ l))];
        xArray[0] = 2x.b("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6487)), (long)l);
        xArray[1] = 2x.b("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6488)), (long)l);
        xArray[2] = 2x.b("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6489)), (long)l);
        xArray[3] = 2x.b("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6490)), (long)l);
        xArray[4] = 2x.b("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6491)), (long)l);
        xArray[5] = 2x.b("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6492)), (long)l);
        xArray[2x.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2x.class, 858)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6493)) ^ l))] = 2x.b("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6494)), (long)l);
        xArray[2x.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2x.class, 859)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6495)) ^ l))] = 2x.b("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6496)), (long)l);
        xArray[2x.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2x.class, 860)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6497)) ^ l))] = 2x.b("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6498)), (long)l);
        xArray[2x.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2x.class, 861)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6499)) ^ l))] = 2x.b("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6500)), (long)l);
        xArray[2x.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2x.class, 862)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6501)) ^ l))] = 2x.b("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6502)), (long)l);
        xArray[2x.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2x.class, 863)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6503)) ^ l))] = 2x.b("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6504)), (long)l);
        xArray[2x.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2x.class, 864)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6505)) ^ l))] = 2x.b("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6506)), (long)l);
        xArray[2x.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2x.class, 865)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6507)) ^ l))] = 2x.b("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6508)), (long)l);
        return xArray;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        a.b804821ee8d998c32.a.init(2x.class, 167);
                        2x.a = dev.krypton.d.a(8676345932031224046L, -4912303083043022592L, MethodHandles.lookup().lookupClass()).a(232976565658421L);
                        var20 = 2x.a ^ 76468275722069L;
                        2x.e = new Object[24];
                        2x.f = new String[24];
                        2x.a();
                        var12_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var13_2 = 1; var13_2 < 8; ++var13_2) {
                            v2 = v2;
                            v2[var13_2] = (byte)(var20 << var13_2 * 8 >>> 56);
                        }
                        var12_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var11_3 = new String[14];
                        var17_4 = 0;
                        var16_5 = "?\u00d8i\u00803NYo'~\u00b3\u0081%3\u00f9~\b\u00d8\u009cF'\u001b\u00c0\u00cf\u0017\u0010I|&\u00b7\"\u00ff\"\u0080\u00ed\u001c3\u00e6!@\u0001\u0092\b\u00c7\u00c7\u001e`\u000b\u00b3\u00bdY\b\u00d3\u00d7\u00cd\u00cfW2\u00c1\u00e1\bb\u00ac\u008c\u00ec,\u0003g\u00ff\b\u00eb\u00d9&\u00da[\u00e2\u00b9q\u0010\u00ff\t\u00abZ'\u00f1\r\u00a8\u00c9\u00ad\u0011\u00a7\u008a\u009a@\u00f6\u0010\u0085\u00d1`\u0001\u00a2,\u0017\u0090\u00a6\u0005\u009a\u00f2\u0006\u00fc:\u0099\b\u0085\u00a0x\u00f1\u00cd\u00d9\u00ba\u00ee\u0010h\u0005\u00ab\u0094y\u00db\u00d3u\u009bc\u0003+%U{W\b\u0010\u00d8\u00f3\u0002_\u0091A\u00b2";
                        var18_6 = "?\u00d8i\u00803NYo'~\u00b3\u0081%3\u00f9~\b\u00d8\u009cF'\u001b\u00c0\u00cf\u0017\u0010I|&\u00b7\"\u00ff\"\u0080\u00ed\u001c3\u00e6!@\u0001\u0092\b\u00c7\u00c7\u001e`\u000b\u00b3\u00bdY\b\u00d3\u00d7\u00cd\u00cfW2\u00c1\u00e1\bb\u00ac\u008c\u00ec,\u0003g\u00ff\b\u00eb\u00d9&\u00da[\u00e2\u00b9q\u0010\u00ff\t\u00abZ'\u00f1\r\u00a8\u00c9\u00ad\u0011\u00a7\u008a\u009a@\u00f6\u0010\u0085\u00d1`\u0001\u00a2,\u0017\u0090\u00a6\u0005\u009a\u00f2\u0006\u00fc:\u0099\b\u0085\u00a0x\u00f1\u00cd\u00d9\u00ba\u00ee\u0010h\u0005\u00ab\u0094y\u00db\u00d3u\u009bc\u0003+%U{W\b\u0010\u00d8\u00f3\u0002_\u0091A\u00b2".length();
                        var15_7 = 16;
                        var14_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var14_8;
                            v4 = var16_5.substring(v3, v3 + var15_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var11_3[var17_4++] = 2x.a(var19_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            var16_5 = "\u0085/\u00efe(da\u0094\bC\u00b0\u009e\u00aePq\u007f\u00fc";
                            var18_6 = "\u0085/\u00efe(da\u0094\bC\u00b0\u009e\u00aePq\u007f\u00fc".length();
                            var15_7 = 8;
                            var14_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var14_8;
                                v4 = var16_5.substring(v6, v6 + var15_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var11_3[var17_4++] = 2x.a(var19_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var12_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                2x.d = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[17];
                var3_13 = 0;
                var4_14 = "\u00fbi\u00cc\u009d\"z9\u00a9\u000e\u00d2\u009c\u0014\u00c5;m\u00d8\t\u0080\u00b6\u00e0\u00ad\u0017\u0010\u00c8*!\u0093\u00e1\u001axsb\u00bb@\u00ef\u00cd\u00dd\u0080\f#\u0086O@\u00c1\u00c5\u00a5d\u008b>/\u00b1e\u00a3\u00b9\u00d3\u008ck\u00e1\u00a6\u0088:\u00cf\u00a0\u00da/Q\u0081\u00a4\u00b1\u0001RuNEc\u008f\u0014\u0018y\u0090k~o\u001a\u00fe\u00c5n\u0099\u007f\u009f\u00ef\u00fc\u00c8\u0007\u00d4(\u00e4\u0081\u008dcw,\u0099\u00a2\u0086\u00bfL\u0086Ok^\u00ff\rz\u000e\u00b2\u0097&\u0084\u0002";
                var5_15 = "\u00fbi\u00cc\u009d\"z9\u00a9\u000e\u00d2\u009c\u0014\u00c5;m\u00d8\t\u0080\u00b6\u00e0\u00ad\u0017\u0010\u00c8*!\u0093\u00e1\u001axsb\u00bb@\u00ef\u00cd\u00dd\u0080\f#\u0086O@\u00c1\u00c5\u00a5d\u008b>/\u00b1e\u00a3\u00b9\u00d3\u008ck\u00e1\u00a6\u0088:\u00cf\u00a0\u00da/Q\u0081\u00a4\u00b1\u0001RuNEc\u008f\u0014\u0018y\u0090k~o\u001a\u00fe\u00c5n\u0099\u007f\u009f\u00ef\u00fc\u00c8\u0007\u00d4(\u00e4\u0081\u008dcw,\u0099\u00a2\u0086\u00bfL\u0086Ok^\u00ff\rz\u000e\u00b2\u0097&\u0084\u0002".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl79:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "j\u00a6\u00f2\u00ebPH)\u0086l\u00bd\u0099r\u0002\u009c\u00c5y";
                    var5_15 = "j\u00a6\u00f2\u00ebPH)\u0086l\u00bd\u0099r\u0002\u009c\u00c5y".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl92:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl105:
                // 1 sources

                ** continue;
            }
        }
        2x.b = var6_12;
        2x.c = new Integer[17];
        2x.0 = new 2x(var11_3[5], 0);
        2x.1_ = new 2x(var11_3[7], 1);
        2x.1 = new 2x(var11_3[8], 2);
        2x.9 = new 2x(var11_3[9], 3);
        2x.7 = new 2x(var11_3[2], 4);
        2x.3 = new 2x(var11_3[13], 5);
        2x.6 = new 2x(var11_3[11], (int)2x.a("b", (int)11578, (long)(6114134086797305177L ^ var20)));
        2x.2 = new 2x(var11_3[12], (int)2x.a("b", (int)3145, (long)(5928010291232572455L ^ var20)));
        2x.1p = new 2x(var11_3[10], (int)2x.a("b", (int)18507, (long)(8639875669406793770L ^ var20)));
        2x.4 = new 2x(var11_3[3], (int)2x.a("b", (int)5815, (long)(7877742937570647771L ^ var20)));
        2x.5 = new 2x(var11_3[1], (int)2x.a("b", (int)15981, (long)(2434902126134081032L ^ var20)));
        2x.1T = new 2x(var11_3[0], (int)2x.a("b", (int)17785, (long)(9011332300900355355L ^ var20)));
        2x.1l = new 2x(var11_3[4], (int)2x.a("b", (int)16316, (long)(327017454305621976L ^ var20)));
        2x.1M = new 2x(var11_3[6], (int)2x.a("b", (int)2979, (long)(3737184551012467658L ^ var20)));
        2x.8 = 2x.b("\u00da", (long)-6042216962650969756L, (long)var20);
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2x.class, 866)) & byArray[i];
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

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6509))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2x.class, 867));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5225)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5226)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5227), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2x.class, 868))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2x.class, 869))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2x.class, 870))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2x.class, 871));
            2x.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 2x.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5228)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5229)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5230)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static native int a(long var0, long var2);

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5231);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5232);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5233);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5234);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5235);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5236);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5237);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5238);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5239);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5240);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5241);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5242);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5243);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5244);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5245);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5246);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5247);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5248);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5249);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5250);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5251);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5252);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5253);
        Object[] objectArray2 = objectArray;
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5254);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 2x.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                2x.e[n] = clazz = Class.forName(f[n]);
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

    private static native Field b(Class var0, String var1, Class var2);

    private static Field c(long l, long l2) {
        int n = 2x.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 2x.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 2x.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 2x.a(clazz3, string2, clazz2)) != null) {
                    2x.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 2x.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        2x.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5255))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 2x.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6510), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5256)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 2x.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 2x.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 2x.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = 2x.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 2x.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 2x.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        2x.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5257))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 2x.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6511), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 2x.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        2x.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5258))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 2x.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2x.class, 6512), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5259)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5260));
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
            if (c == 'b' || c == 'U' || c == 't' || c == '\u00b5') {
                field = 2x.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'b' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'U' ? lookup.findSetter(clazz, string2, clazz2) : (c == 't' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 2x.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c7' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00da' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5261)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5262)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5263)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 2x.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5264)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5265)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2x.class, 5266)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(2x.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(2x.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

