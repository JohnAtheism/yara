/*
 * Recovered Java-side source for dev.krypton.6b ("Cord Snapper"), CFR 0.152.
 * Dynamic constants resolved by the native jvmtp Constants bootstrap are shown
 * as DC_LONG(id) / DC_INT(id) / DC_STRING(id); their values are computed in e.dll.
 * The DES-encrypted tables in <clinit> are documented in CordSnapper_analysis.md.
 */
/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.1;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.3T;
import dev.krypton.49;
import dev.krypton.4C;
import dev.krypton.4Q;
import dev.krypton.4a;
import dev.krypton.5u;
import dev.krypton.7f;
import dev.krypton.Constants;
import dev.krypton.d;
import java.io.IOException;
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
public class 6b
extends 5u {
    private 4C 6;
    private 49 1;
    private int 85;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] i;
    private static final Integer[] j;
    private static final Map k;
    private static final Object[] o;
    private static final String[] p;
    private static transient /* synthetic */ String nUxYosUhla = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6b(long l) {
        long l2 = ((l = b ^ l) ^ ( DC_LONG(37854))) & ( DC_LONG(37855));
        super(l2);
        6b.e("\u00a2", (Object)this, (int)6b.c("d", (int)( DC_INT(4488)), (long)(( DC_LONG(37856)) ^ l)), (long)( DC_LONG(37857)), (long)l);
    }

    @Override
    public native void 0(Object[] var1);

    @3T
    public void 1(4a a2) {
        6b b;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        long l8;
        long l9;
        long l10;
        long l11;
        block11: {
            block12: {
                0Z[] zArray;
                block9: {
                    block10: {
                        long l12 = l11 = 6b.b ^ ( DC_LONG(37858));
                        l10 = (l12 ^ ( DC_LONG(37859))) & ( DC_LONG(37860));
                        l9 = (l12 ^ ( DC_LONG(37861))) & ( DC_LONG(37862));
                        l8 = (l12 ^ ( DC_LONG(37863))) & ( DC_LONG(37864));
                        l7 = (l12 ^ ( DC_LONG(37865))) & ( DC_LONG(37866));
                        l6 = (l12 ^ ( DC_LONG(37867))) & ( DC_LONG(37868));
                        l5 = (l12 ^ ( DC_LONG(37869))) & ( DC_LONG(37870));
                        l4 = (l12 ^ ( DC_LONG(37871))) & ( DC_LONG(37872));
                        l3 = (l12 ^ ( DC_LONG(37873))) & ( DC_LONG(37874));
                        l2 = (l12 ^ ( DC_LONG(37875))) & ( DC_LONG(37876));
                        l = (l12 ^ ( DC_LONG(37877))) & ( DC_LONG(37878));
                        zArray = dev.krypton.1.6();
                        try {
                            try {
                                b = this;
                                if (zArray == null) break block9;
                                if (6b.e("\u00a4", (Object)6b.e("\u00a4", (Object)b, (long)( DC_LONG(37879)), (long)l11), (long)( DC_LONG(37880)), (long)l11) != null) break block10;
                            }
                            catch (2Q q) {
                                throw 6b.a(q);
                            }
                            return;
                        }
                        catch (2Q q) {
                            throw 6b.a(q);
                        }
                    }
                    b = this;
                }
                try {
                    try {
                        if (zArray == null) break block11;
                        if (6b.e("\u00a4", (Object)b, (long)( DC_LONG(37881)), (long)l11) <= 0) break block12;
                    }
                    catch (2Q q) {
                        throw 6b.a(q);
                    }
                    6b b2 = this;
                    6b.e("\u00a2", (Object)b2, (int)(6b.e("\u00a4", (Object)b2, (long)( DC_LONG(37882)), (long)l11) - true), (long)( DC_LONG(37883)), (long)l11);
                    return;
                }
                catch (2Q q) {
                    throw 6b.a(q);
                }
            }
            b = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l7;
        objectArray2[0] = (int)6b.e("G", (Object)6b.e("\u00a4", (Object)b, (long)( DC_LONG(37884)), (long)l11), (Object)objectArray, (long)( DC_LONG(37885)), (long)l11);
        if (6b.e("N", (Object)objectArray2, (long)( DC_LONG(37886)), (long)l11) != false) {
            4Q q = new 4Q((String)((Object)6b.e("\u00a4", (Object)6b.e("\u00a4", (Object)this, (long)( DC_LONG(37887)), (long)l11), (long)( DC_LONG(37888)), (long)l11)));
            int n = (int)6b.e("G", (Object)6b.e("\u00a4", (Object)6b.e("\u00a4", (Object)this, (long)( DC_LONG(37889)), (long)l11), (long)( DC_LONG(37890)), (long)l11), (long)( DC_LONG(37891)), (long)l11);
            int n2 = (int)6b.e("G", (Object)6b.e("\u00a4", (Object)6b.e("\u00a4", (Object)this, (long)( DC_LONG(37892)), (long)l11), (long)( DC_LONG(37893)), (long)l11), (long)( DC_LONG(37894)), (long)l11);
            int n3 = (int)6b.e("G", (Object)6b.e("\u00a4", (Object)6b.e("\u00a4", (Object)this, (long)( DC_LONG(37895)), (long)l11), (long)( DC_LONG(37896)), (long)l11), (long)( DC_LONG(37897)), (long)l11);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = 6b.a("c", (int)( DC_INT(4489)), (long)(( DC_LONG(37898)) ^ l11));
            objectArray3[0] = l6;
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = 6b.a("c", (int)( DC_INT(4490)), (long)(( DC_LONG(37900)) ^ l11));
            objectArray4[0] = l2;
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = l10;
            objectArray5[2] = true;
            objectArray5[1] = 6b.e("G", (Object)6b.e("G", (Object)6b.e("G", (Object)6b.e("G", (Object)new StringBuilder(), (Object)6b.a("c", (int)( DC_INT(4491)), (long)(( DC_LONG(37902)) ^ l11)), (long)( DC_LONG(37903)), (long)l11), (int)n, (long)( DC_LONG(37904)), (long)l11), (Object)6b.a("c", (int)( DC_INT(4492)), (long)(( DC_LONG(37905)) ^ l11)), (long)( DC_LONG(37906)), (long)l11), (long)( DC_LONG(37907)), (long)l11);
            objectArray5[0] =  DC_STRING(22492);
            Object[] objectArray6 = new Object[4];
            objectArray6[3] = l10;
            objectArray6[2] = true;
            objectArray6[1] = 6b.e("G", (Object)6b.e("G", (Object)6b.e("G", (Object)6b.e("G", (Object)new StringBuilder(), (Object)6b.a("c", (int)( DC_INT(4493)), (long)(( DC_LONG(37909)) ^ l11)), (long)( DC_LONG(37910)), (long)l11), (int)n2, (long)( DC_LONG(37911)), (long)l11), (Object)6b.a("c", (int)( DC_INT(4494)), (long)(( DC_LONG(37912)) ^ l11)), (long)( DC_LONG(37913)), (long)l11), (long)( DC_LONG(37914)), (long)l11);
            objectArray6[0] =  DC_STRING(22493);
            Object[] objectArray7 = new Object[4];
            objectArray7[3] = l10;
            objectArray7[2] = true;
            objectArray7[1] = 6b.e("G", (Object)6b.e("G", (Object)6b.e("G", (Object)6b.e("G", (Object)new StringBuilder(), (Object)6b.a("c", (int)( DC_INT(4495)), (long)(( DC_LONG(37916)) ^ l11)), (long)( DC_LONG(37917)), (long)l11), (int)n3, (long)( DC_LONG(37918)), (long)l11), (Object)6b.a("c", (int)( DC_INT(4496)), (long)(( DC_LONG(37919)) ^ l11)), (long)( DC_LONG(37920)), (long)l11), (long)( DC_LONG(37921)), (long)l11);
            objectArray7[0] =  DC_STRING(22494);
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = new 2l((int)6b.c("d", (int)( DC_INT(4497)), (long)(( DC_LONG(37923)) ^ l11)), (int)6b.c("d", (int)( DC_INT(4498)), (long)(( DC_LONG(37924)) ^ l11)), l3, (int)6b.c("d", (int)( DC_INT(4499)), (long)(( DC_LONG(37925)) ^ l11)));
            objectArray8[0] = l;
            Object[] objectArray9 = new Object[3];
            objectArray9[2] = null;
            objectArray9[1] = l5;
            objectArray9[0] = 6b.a("c", (int)( DC_INT(4500)), (long)(( DC_LONG(37927)) ^ l11));
            CallSite callSite = 6b.e("G", (Object)6b.e("G", (Object)6b.e("G", (Object)6b.e("G", (Object)6b.e("G", (Object)6b.e("G", (Object)6b.e("G", (Object)new 7f(), (Object)objectArray3, (long)( DC_LONG(37899)), (long)l11), (Object)objectArray4, (long)( DC_LONG(37901)), (long)l11), (Object)objectArray5, (long)( DC_LONG(37908)), (long)l11), (Object)objectArray6, (long)( DC_LONG(37915)), (long)l11), (Object)objectArray7, (long)( DC_LONG(37922)), (long)l11), (Object)objectArray8, (long)( DC_LONG(37926)), (long)l11), (Object)objectArray9, (long)( DC_LONG(37928)), (long)l11);
            Object[] objectArray10 = new Object[2];
            objectArray10[1] = callSite;
            objectArray10[0] = l8;
            6b.e("G", (Object)q, (Object)objectArray10, (long)( DC_LONG(37929)), (long)l11);
            6b.e("N", () -> 6b.7(l9, q), (long)( DC_LONG(37930)), (long)l11);
            6b.e("\u00a2", (Object)this, (int)6b.c("d", (int)( DC_INT(4501)), (long)(( DC_LONG(37931)) ^ l11)), (long)( DC_LONG(37932)), (long)l11);
        }
    }

    private static void 7(long l, 4Q q) {
        long l2 = ((l = b ^ l) ^ ( DC_LONG(37933))) & ( DC_LONG(37934));
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            6b.e("G", (Object)q, (Object)objectArray, (long)( DC_LONG(37935)), (long)l);
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        a.init(6b.class, 168);
                        6b.b = dev.krypton.d.a(4018590221701222373L, 2455367160569284907L, MethodHandles.lookup().lookupClass()).a(104392138241736L);
                        6b.o = new Object[57];
                        6b.p = new String[57];
                        6b.b();
                        6b.e = new HashMap<K, V>(13);
                        var11 = 6b.b ^ 127767825741818L;
                        var13_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            v2 = v2;
                            v2[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[5];
                        var18_4 = 0;
                        var17_5 = "2\u00a3-=\u0080\u00f2\u00ef\u009dH\u00fa\u008a\u00bd\u00a8yx\u001d '\u00e3s\u001cl\u00f0\u00ce\u0018%!\u0081$\u0005\u0007\u000b\u001e?\u00ce\u001a\u0097Q\u009dl\u0013\u0007\u001b\u00a1\u00d5\u00e1]\u009e\u007f\u0010\u00a0f\u0010\t\u00d5\u00f4\u00c3f\rV\u0001\n\u009b\u0018\u00e6\u00cd";
                        var19_6 = "2\u00a3-=\u0080\u00f2\u00ef\u009dH\u00fa\u008a\u00bd\u00a8yx\u001d '\u00e3s\u001cl\u00f0\u00ce\u0018%!\u0081$\u0005\u0007\u000b\u001e?\u00ce\u001a\u0097Q\u009dl\u0013\u0007\u001b\u00a1\u00d5\u00e1]\u009e\u007f\u0010\u00a0f\u0010\t\u00d5\u00f4\u00c3f\rV\u0001\n\u009b\u0018\u00e6\u00cd".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl24:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = 6b.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00dc\u00b7\u0098\u00148\u000f\u00fc\u0082p\u00f5\u00cd\u00e1f\u00fcb\u009f\u00ddFL\u0000\f\u00ab\u00e1\u009aY(\u00f0\u008cn\u00e8\u00c0>\u0089\u0010\u00dc_\t7\nK(\u0091\u00bb\u0095\u00e2\u00004\u00b5\u00b4\u00f7;\u00f6/D?\u00b99\"\u00e4T\u008e\u0099\u00c7\u001c\u00d5\u001c\u00e1\u00ba#\u0010\u00b0\t\u00d3\u00a9\u0006\u0091j{\u00f4\u0002\r";
                            var19_6 = "\u00dc\u00b7\u0098\u00148\u000f\u00fc\u0082p\u00f5\u00cd\u00e1f\u00fcb\u009f\u00ddFL\u0000\f\u00ab\u00e1\u009aY(\u00f0\u008cn\u00e8\u00c0>\u0089\u0010\u00dc_\t7\nK(\u0091\u00bb\u0095\u00e2\u00004\u00b5\u00b4\u00f7;\u00f6/D?\u00b99\"\u00e4T\u008e\u0099\u00c7\u001c\u00d5\u001c\u00e1\u00ba#\u0010\u00b0\t\u00d3\u00a9\u0006\u0091j{\u00f4\u0002\r".length();
                            var16_7 = 40;
                            var15_8 = -1;
lbl38:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = 6b.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13_1.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                6b.c = var20_3;
                6b.d = new String[5];
                6b.k = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[8];
                var3_13 = 0;
                var4_14 = "}\u00b7\u00ef\u0007\u008be\u00a7\u00fbg\u0018\u00ce\u00e5\u00f2\u00bcYS\u000e|>\u00c0m\f\u00ca\u00d2\\\u001c\u00fad\u00ba\u00c7yN\u0011\u00f4M\u0015\u0091+\u00cc\u00af\u00e4\u0087]\u00d3\u0013\u00fd\u0086^";
                var5_15 = "}\u00b7\u00ef\u0007\u008be\u00a7\u00fbg\u0018\u00ce\u00e5\u00f2\u00bcYS\u000e|>\u00c0m\f\u00ca\u00d2\\\u001c\u00fad\u00ba\u00c7yN\u0011\u00f4M\u0015\u0091+\u00cc\u00af\u00e4\u0087]\u00d3\u0013\u00fd\u0086^".length();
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
lbl82:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00ca&t\u0010<\u00f6E\u0017\t;\u00ddJ\u00be\u00cb\u00c1$";
                    var5_15 = "\u00ca&t\u0010<\u00f6E\u0017\t;\u00ddJ\u00be\u00cb\u00c1$".length();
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
lbl95:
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
lbl108:
                // 1 sources

                ** continue;
            }
        }
        6b.i = var6_12;
        6b.j = new Integer[8];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( DC_INT(4502)) & byArray[i];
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & ( DC_LONG(37936))) ^ ( DC_INT(4503));
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( DC_STRING(22495)), SecretKeyFactory.getInstance( DC_STRING(22496)), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( DC_STRING(22497), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes( DC_STRING(22498));
            6b.d[n2] = 6b.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 6b.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( DC_STRING(22499)) + ( DC_STRING(22500)) + string + ( DC_STRING(22501)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & ( DC_LONG(37937))) ^ ( DC_INT(4504));
        if (j[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = i[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( DC_STRING(22502)), SecretKeyFactory.getInstance( DC_STRING(22503)), new IvParameterSpec(new byte[8])};
                    k.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( DC_STRING(22504), exception);
            }
            int n3 = (byArray[4] & ( DC_INT(4505))) << 24 | (byArray[5] & ( DC_INT(4506))) << 16 | (byArray[6] & ( DC_INT(4507))) << 8 | byArray[7] & ( DC_INT(4508));
            6b.j[n2] = n3;
        }
        return j[n2];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 6b.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( DC_STRING(22505)) + ( DC_STRING(22506)) + string + ( DC_STRING(22507)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (p[n3] != null) {
            return n3;
        }
        Object object = o[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 0;
            case 1 -> 14;
            case 2 -> 61;
            case 3 -> 9;
            case 4 -> 62;
            case 5 -> 5;
            case 6 -> 22;
            case 7 -> 24;
            case 8 -> 39;
            case 9 -> 12;
            case 10 -> 25;
            case 11 -> 49;
            case 12 -> 59;
            case 13 -> 35;
            case 14 -> 15;
            case 15 -> 32;
            case 16 -> 33;
            case 17 -> 16;
            case 18 -> 43;
            case 19 -> 42;
            case 20 -> 46;
            case 21 -> 56;
            case 22 -> 45;
            case 23 -> 6;
            case 24 -> 38;
            case 25 -> 26;
            case 26 -> 37;
            case 27 -> 4;
            case 28 -> 36;
            case 29 -> 27;
            case 30 -> 58;
            case 31 -> 19;
            case 32 -> 31;
            case 33 -> 53;
            case 34 -> 23;
            case 35 -> 28;
            case 36 -> 52;
            case 37 -> 21;
            case 38 -> 3;
            case 39 -> 47;
            case 40 -> 60;
            case 41 -> 57;
            case 42 -> 18;
            case 43 -> 30;
            case 44 -> 11;
            case 45 -> 1;
            case 46 -> 8;
            case 47 -> 54;
            case 48 -> 50;
            case 49 -> 29;
            case 50 -> 10;
            case 51 -> 7;
            case 52 -> 34;
            case 53 -> 48;
            case 54 -> 2;
            case 55 -> 13;
            case 56 -> 63;
            case 57 -> 44;
            case 58 -> 55;
            case 59 -> 17;
            case 60 -> 51;
            case 61 -> 20;
            case 62 -> 41;
            default -> 40;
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
        6b.p[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = o;
        o[0] =  DC_STRING(22508);
        objectArray[1] =  DC_STRING(22509);
        objectArray[2] =  DC_STRING(22510);
        objectArray[3] =  DC_STRING(22511);
        objectArray[4] =  DC_STRING(22512);
        objectArray[5] =  DC_STRING(22513);
        objectArray[6] = Void.TYPE;
        6b.p[6] =  DC_STRING(22514);
        objectArray[7] =  DC_STRING(22515);
        objectArray[8] =  DC_STRING(22516);
        objectArray[9] =  DC_STRING(22517);
        objectArray[10] =  DC_STRING(22518);
        objectArray[11] = Integer.TYPE;
        6b.p[11] =  DC_STRING(22519);
        objectArray[12] =  DC_STRING(22520);
        objectArray[13] = Double.TYPE;
        6b.p[13] =  DC_STRING(22521);
        objectArray[14] =  DC_STRING(22522);
        objectArray[15] =  DC_STRING(22523);
        objectArray[16] =  DC_STRING(22524);
        objectArray[17] =  DC_STRING(22525);
        objectArray[18] =  DC_STRING(22526);
        objectArray[19] =  DC_STRING(22527);
        objectArray[20] =  DC_STRING(22528);
        objectArray[21] =  DC_STRING(22529);
        objectArray[22] =  DC_STRING(22530);
        objectArray[23] =  DC_STRING(22531);
        objectArray[24] =  DC_STRING(22532);
        objectArray[25] =  DC_STRING(22533);
        objectArray[26] = Boolean.TYPE;
        6b.p[26] =  DC_STRING(22534);
        objectArray[27] =  DC_STRING(22535);
        objectArray[28] =  DC_STRING(22536);
        objectArray[29] =  DC_STRING(22537);
        objectArray[30] =  DC_STRING(22538);
        objectArray[31] =  DC_STRING(22539);
        objectArray[32] =  DC_STRING(22540);
        objectArray[33] =  DC_STRING(22541);
        objectArray[34] =  DC_STRING(22542);
        objectArray[35] =  DC_STRING(22543);
        objectArray[36] =  DC_STRING(22544);
        objectArray[37] =  DC_STRING(22545);
        objectArray[38] =  DC_STRING(22546);
        objectArray[39] =  DC_STRING(22547);
        objectArray[40] =  DC_STRING(22548);
        objectArray[41] =  DC_STRING(22549);
        objectArray[42] =  DC_STRING(22550);
        objectArray[43] =  DC_STRING(22551);
        objectArray[44] =  DC_STRING(22552);
        objectArray[45] =  DC_STRING(22553);
        objectArray[46] =  DC_STRING(22554);
        objectArray[47] =  DC_STRING(22555);
        objectArray[48] =  DC_STRING(22556);
        objectArray[49] =  DC_STRING(22557);
        objectArray[50] =  DC_STRING(22558);
        objectArray[51] =  DC_STRING(22559);
        objectArray[52] =  DC_STRING(22560);
        objectArray[53] =  DC_STRING(22561);
        objectArray[54] =  DC_STRING(22562);
        objectArray[55] =  DC_STRING(22563);
        Object[] objectArray2 = objectArray;
        objectArray[56] =  DC_STRING(22564);
    }

    private static native Class f(long var0, long var2);

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = 6b.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 6b.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 6b.e(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            String string = p[n];
            int n2 = string.indexOf(8);
            Class clazz = 6b.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6b.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6b.c(clazz3, string2, clazz2)) != null) {
                    6b.o[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6b.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6b.o[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( DC_STRING(22565))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6b.f( DC_LONG(37938), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( DC_STRING(22566)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method h(long l, long l2) {
        int n = 6b.e(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = p[n];
                int n3 = string2.indexOf(8);
                clazz3 = 6b.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 6b.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6b.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        6b.o[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( DC_STRING(22567))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6b.f( DC_LONG(37939), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6b.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6b.o[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( DC_STRING(22568))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6b.f( DC_LONG(37940), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( DC_STRING(22569)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( DC_STRING(22570));
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a4' || c == '\u00a2' || c == '\u00aa' || c == 'B') {
                field = 6b.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00aa' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6b.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'G' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'N' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( DC_STRING(22571)).append(field != null ? field.toString() : (method != null ? method.toString() : ( DC_STRING(22572)))).append( DC_STRING(22573)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static native Object b(MethodHandles.Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( DC_STRING(22574)) + ( DC_STRING(22575)) + string + ( DC_STRING(22576)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6b.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(6b.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(6b.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

