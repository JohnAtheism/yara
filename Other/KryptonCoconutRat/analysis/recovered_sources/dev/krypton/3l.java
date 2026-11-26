/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.google.gson.JsonObject;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.3R;
import dev.krypton.3w;
import dev.krypton.41;
import dev.krypton.9x;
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
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public abstract class 3l {
    private static final String[] 6;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] i;
    private static final Integer[] j;
    private static final Map k;
    private static final Object[] m;
    private static final String[] n;

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static 3l 2(Object[] objectArray) {
        String[] stringArray;
        long l;
        Consumer consumer;
        long l2;
        block31: {
            CallSite callSite;
            block29: {
                void var10_13;
                block30: {
                    block28: {
                        void var10_10;
                        block23: {
                            String[] stringArray2;
                            block24: {
                                Object object;
                                long l3;
                                block22: {
                                    l2 = (Long)objectArray[0];
                                    consumer = (Consumer)objectArray[1];
                                    long l4 = l2 = a ^ l2;
                                    l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16856))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16857));
                                    l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16858))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16859));
                                    stringArray = 9x.9();
                                    CallSite callSite3 = 3l.d("\u00a2", (Object)3l.d("c", (Object)3l.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3l.class, 1892)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16860)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16861)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16862)), (long)l2);
                                    try {
                                        object = 3l.d("\u00a2", (Object)callSite3, (Object)3l.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3l.class, 1893)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16863)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16864)), (long)l2);
                                        if (stringArray == null) break block22;
                                        if (object == false) break block23;
                                    }
                                    catch (IOException iOException) {
                                        throw 3l.b(iOException);
                                    }
                                    object = false;
                                }
                                CallSite callSite2 = object;
                                try {
                                    void callSite3;
                                    while (callSite3 < 3l.c("e", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3l.class, 1894)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16865)) ^ l2))) {
                                        try {
                                            return new 3R(l3, (String)((Object)3l.d("\u00a2", (Object)3l.d("\u00a2", (Object)3l.d("\u00a2", (Object)new StringBuilder(), (Object)3l.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3l.class, 1895)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16866)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16867)), (long)l2), (int)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16868)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16869)), (long)l2)), consumer);
                                        }
                                        catch (IOException iOException) {
                                            stringArray2 = stringArray;
                                            if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16870))) break block24;
                                            ++callSite3;
                                            if (stringArray2 != null) continue;
                                            break;
                                        }
                                    }
                                }
                                catch (2Q q) {
                                    throw 3l.b(q);
                                }
                                stringArray2 = stringArray;
                            }
                            if (stringArray2 != null) return null;
                        }
                        Object var10_9 = null;
                        CallSite callSite4 = 3l.d("\u00d9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16871)), (long)l2);
                        int n = ((CallSite)callSite4).length;
                        int n2 = 0;
                        while (n2 < n) {
                            String[] stringArray3;
                            block26: {
                                block27: {
                                    CallSite callSite5 = callSite4[n2];
                                    try {
                                        stringArray3 = stringArray;
                                        if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16872))) break block26;
                                        if (stringArray3 == null) break block27;
                                        callSite = callSite5;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16873)) < l2) break block28;
                                        callSite = 3l.d("c", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16874)), (long)l2);
                                        if (stringArray == null) break block28;
                                    }
                                    catch (IOException iOException) {
                                        throw 3l.b(iOException);
                                    }
                                    CallSite callSite6 = callSite;
                                    try {
                                        if (callSite6 != null) {
                                            break;
                                        }
                                    }
                                    catch (IOException iOException) {
                                        throw 3l.b(iOException);
                                    }
                                    ++n2;
                                }
                                stringArray3 = stringArray;
                            }
                            if (stringArray3 != null) continue;
                        }
                        if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16875))) break block31;
                        callSite = var10_10;
                    }
                    try {
                        if (stringArray == null) break block29;
                        if (callSite != null) break block30;
                    }
                    catch (IOException iOException) {
                        throw 3l.b(iOException);
                    }
                    CallSite callSite7 = 3l.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3l.class, 1896)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16876)) ^ l2));
                }
                callSite = 3l.d("\u00a2", (Object)3l.d("\u00a2", (Object)3l.d("\u00a2", (Object)new StringBuilder(), (Object)var10_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16877)), (long)l2), (Object)3l.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3l.class, 1897)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16878)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16879)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16880)), (long)l2);
            }
            void var10_14 = callSite;
        }
        int n = 0;
        try {
            while (n < 3l.c("e", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3l.class, 1898)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16881)) ^ l2))) {
                try {
                    void var10_15;
                    return new 3w((String)((Object)3l.d("\u00a2", (Object)3l.d("\u00a2", (Object)3l.d("\u00a2", (Object)new StringBuilder(), (Object)var10_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16882)), (long)l2), (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16883)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16884)), (long)l2)), consumer, l);
                }
                catch (IOException iOException) {
                    if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16885))) continue;
                    ++n;
                    if (stringArray == null) return null;
                }
            }
            return null;
        }
        catch (2Q q) {
            throw 3l.b(q);
        }
    }

    public void 1(Object[] objectArray) {
        long l = (Long)objectArray[2];
        JsonObject jsonObject = (JsonObject)objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16886))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16887));
        3l.d("\u00a2", (Object)jsonObject, (Object)3l.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3l.class, 1899)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16888)) ^ l)), (Object)3l.d("\u00a2", (Object)3l.d("c", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16889)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16890)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16891)), (long)l);
        CallSite callSite = 3l.d("\u00a2", (Object)3l.d("\u00a2", (Object)jsonObject, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16892)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16893)), (long)l);
        CallSite callSite2 = 3l.d("c", (int)(((CallSite)callSite).length + 3l.c("e", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3l.class, 1900)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16894)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16895)), (long)l);
        3l.d("\u00a2", (Object)callSite2, (int)3l.d("c", (int)3l.d("\u00a2", (Object)((Object)((41)((Object)objectArray[0]))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16896)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16897)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16898)), (long)l);
        3l.d("\u00a2", (Object)callSite2, (int)3l.d("c", (int)((CallSite)callSite).length, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16899)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16900)), (long)l);
        String[] stringArray = 9x.9();
        3l.d("\u00a2", (Object)callSite2, (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16901)), (long)l);
        3l.d("\u00a2", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16902)), (long)l);
        String[] stringArray2 = stringArray;
        try {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = callSite2;
            3l.d("\u00a2", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16903)), (long)l);
            if (stringArray2 == null) {
                0Z.7(new String[4]);
            }
        }
        catch (2Q q) {
            throw 3l.b(q);
        }
    }

    protected abstract void 8(Object[] var1);

    public abstract void 2(Object[] var1);

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        3l.a = dev.krypton.d.a(158291962050964680L, -5032049216767997072L, MethodHandles.lookup().lookupClass()).a(89704914003634L);
                        var20 = 3l.a ^ 107473992015028L;
                        3l.m = new Object[38];
                        3l.n = new String[38];
                        3l.a();
                        3l.e = new HashMap<K, V>(13);
                        var11_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            v2 = v2;
                            v2[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[10];
                        var16_4 = 0;
                        var15_5 = "\u00f4Z0\u00d6\u00a2<a%\u00a1\u00e7\u00a2~\u00e3\u00c3\u00fdZ\u009f\u0013\u00da\n\u008e\r\u008a\u00af\u00ec\u00fa\n,~\u00c1\u00ce\u00e0\u0010\u00bcL\u00faI,\u00f2\u00c5#;GR\u00c4\u00e9\u001e\u009f \u0010D\u0011\u00ce\u00b5\u00a4RU\u00b1\u0011\u00deX\u00d1\u00a7\u00ae\u00ed\u00a4\u0010\u00f0\u00db\u00b3\u00e5\u00dbw#x\u00da9`\u0096\u0017G\u0016\u0017\u0010X{i\u00e7\u00ef&\u008eq(\u008d\u00aak\u00fe\u00ebf\u00f6\u0010\u0090@\u0094\u00c82\u0091\u0096\u00c8b\u00f3\u00b1\u0083\u0002\t\u0088=(\u00d9\u0013Z\u00cc-n\u00e9QQje\u008d\u0006%H\u00b6\u00e9c\u00ca\u00a03W%|\u00ee:?\u0005\u008b\u00fa\u00d8/~\u00b0\u00bem\u00a0\u00b2\u008c\u00a5 \u00a8%C\u0004F\u00a5\fP\u008b\u00ff\u00a2GH\u0092\u00ecY\u001b\u0090\u009dlT\u00b3t\u00b9\t37\u0015\u0006\u00d3\u0088\u00ed";
                        var17_6 = "\u00f4Z0\u00d6\u00a2<a%\u00a1\u00e7\u00a2~\u00e3\u00c3\u00fdZ\u009f\u0013\u00da\n\u008e\r\u008a\u00af\u00ec\u00fa\n,~\u00c1\u00ce\u00e0\u0010\u00bcL\u00faI,\u00f2\u00c5#;GR\u00c4\u00e9\u001e\u009f \u0010D\u0011\u00ce\u00b5\u00a4RU\u00b1\u0011\u00deX\u00d1\u00a7\u00ae\u00ed\u00a4\u0010\u00f0\u00db\u00b3\u00e5\u00dbw#x\u00da9`\u0096\u0017G\u0016\u0017\u0010X{i\u00e7\u00ef&\u008eq(\u008d\u00aak\u00fe\u00ebf\u00f6\u0010\u0090@\u0094\u00c82\u0091\u0096\u00c8b\u00f3\u00b1\u0083\u0002\t\u0088=(\u00d9\u0013Z\u00cc-n\u00e9QQje\u008d\u0006%H\u00b6\u00e9c\u00ca\u00a03W%|\u00ee:?\u0005\u008b\u00fa\u00d8/~\u00b0\u00bem\u00a0\u00b2\u008c\u00a5 \u00a8%C\u0004F\u00a5\fP\u008b\u00ff\u00a2GH\u0092\u00ecY\u001b\u0090\u009dlT\u00b3t\u00b9\t37\u0015\u0006\u00d3\u0088\u00ed".length();
                        var14_7 = 32;
                        var13_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = 3l.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00f8J\u00b2\u00d2\u0096\u00a4\u00ea2\u0089\u00ba\u00ba=\u00e2\u0091\u0007p\u0010\u00b7\u00c7\u008e\u00e3\u00b3\t\u00e0\u00ec\u00ac\u0081>=\u00ce\u0087h\u0015";
                            var17_6 = "\u00f8J\u00b2\u00d2\u0096\u00a4\u00ea2\u0089\u00ba\u00ba=\u00e2\u0091\u0007p\u0010\u00b7\u00c7\u008e\u00e3\u00b3\t\u00e0\u00ec\u00ac\u0081>=\u00ce\u0087h\u0015".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = 3l.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_9 = var11_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                3l.c = var18_3;
                3l.d = new String[10];
                3l.k = new HashMap<K, V>(13);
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
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "\u00e8\u00ab\u001c\u0014r\f\u00a6\u001ev\u0013z\u00d5,\u00a3\u00e7\u0088\u0093'Z\u00807\u008d\u0082\u0001";
                var5_15 = "\u00e8\u00ab\u001c\u0014r\f\u00a6\u001ev\u0013z\u00d5,\u00a3\u00e7\u0088\u0093'Z\u00807\u008d\u0082\u0001".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        3l.i = var6_12;
        3l.j = new Integer[3];
        3l.6 = new String[]{3l.a("q", (int)32037, (long)(3301123390593384815L ^ var20)), 3l.a("q", (int)1501, (long)(2733499571330398617L ^ var20)), 3l.a("q", (int)20211, (long)(4452508455983641279L ^ var20)), 3l.a("q", (int)22972, (long)(6743970912870786549L ^ var20))};
    }

    private static Exception b(Exception exception) {
        return exception;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3l.class, 1901)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16904))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3l.class, 1902));
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9277)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9278)), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9279), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9280));
            3l.d[n2] = 3l.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 3l.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9281)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9282)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9283)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16905))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3l.class, 1903));
        if (j[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = i[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9284)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9285)), new IvParameterSpec(new byte[8])};
                    k.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9286), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3l.class, 1904))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3l.class, 1905))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3l.class, 1906))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3l.class, 1907));
            3l.j[n2] = n3;
        }
        return j[n2];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 3l.c(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9287)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9288)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9289)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (3l.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 62;
            case 1 -> 24;
            case 2 -> 43;
            case 3 -> 2;
            case 4 -> 0;
            case 5 -> 7;
            case 6 -> 25;
            case 7 -> 10;
            case 8 -> 18;
            case 9 -> 21;
            case 10 -> 44;
            case 11 -> 38;
            case 12 -> 11;
            case 13 -> 50;
            case 14 -> 13;
            case 15 -> 49;
            case 16 -> 39;
            case 17 -> 52;
            case 18 -> 45;
            case 19 -> 55;
            case 20 -> 5;
            case 21 -> 26;
            case 22 -> 51;
            case 23 -> 60;
            case 24 -> 3;
            case 25 -> 28;
            case 26 -> 41;
            case 27 -> 4;
            case 28 -> 14;
            case 29 -> 6;
            case 30 -> 34;
            case 31 -> 37;
            case 32 -> 9;
            case 33 -> 36;
            case 34 -> 53;
            case 35 -> 32;
            case 36 -> 47;
            case 37 -> 42;
            case 38 -> 59;
            case 39 -> 54;
            case 40 -> 20;
            case 41 -> 23;
            case 42 -> 48;
            case 43 -> 27;
            case 44 -> 12;
            case 45 -> 58;
            case 46 -> 29;
            case 47 -> 16;
            case 48 -> 31;
            case 49 -> 33;
            case 50 -> 15;
            case 51 -> 56;
            case 52 -> 61;
            case 53 -> 22;
            case 54 -> 40;
            case 55 -> 46;
            case 56 -> 19;
            case 57 -> 8;
            case 58 -> 1;
            case 59 -> 17;
            case 60 -> 35;
            case 61 -> 30;
            case 62 -> 63;
            default -> 57;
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
        3l.n[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = m;
        m[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9290);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9291);
        objectArray[2] = Integer.TYPE;
        3l.n[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9292);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9293);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9294);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9295);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9296);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9297);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9298);
        objectArray[9] = Void.TYPE;
        3l.n[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9299);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9300);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9301);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9302);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9303);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9304);
        objectArray[15] = Boolean.TYPE;
        3l.n[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9305);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9306);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9307);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9308);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9309);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9310);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9311);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9312);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9313);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9314);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9315);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9316);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9317);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9318);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9319);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9320);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9321);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9322);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9323);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9324);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9325);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9326);
        Object[] objectArray2 = objectArray;
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9327);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 3l.a(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                3l.m[n] = clazz = Class.forName(3l.n[n]);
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
        Field field = 3l.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 3l.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 3l.a(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = 3l.n[n];
            int n2 = string.indexOf(8);
            Class clazz = 3l.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 3l.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 3l.a(clazz3, string2, clazz2)) != null) {
                    3l.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 3l.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        3l.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9328))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 3l.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16906), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9329)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 3l.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 3l.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 3l.a(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = 3l.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = 3l.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 3l.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 3l.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        3l.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9330))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 3l.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16907), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 3l.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        3l.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9331))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 3l.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3l.class, 16908), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9332)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9333));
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
            if (c == '\u00e5' || c == 'q' || c == '\u00d9' || c == 'k') {
                field = 3l.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'q' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 3l.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a2' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'c' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9334)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9335)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9336)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 3l.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9337)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9338)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3l.class, 9339)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(3l.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(3l.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(3l.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

