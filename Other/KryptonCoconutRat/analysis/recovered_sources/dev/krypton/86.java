/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0L;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.38;
import dev.krypton.3b;
import dev.krypton.3h;
import dev.krypton.49;
import dev.krypton.4q;
import dev.krypton.5M;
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
import net.minecraft.class_11909;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 86
extends 0L {
    private final 49 3;
    private static final 2l 6;
    private static final 2l 0;
    private static final 2l 8;
    private static final 2l 0d;
    private static final 2l 5;
    private static final float 0_ = 5.0f;
    private static final float 4 = 10.0f;
    private static final float 7 = 50.0f;
    private static final int 2;
    private static final long a;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] j;
    private static final Integer[] k;
    private static final Map l;
    private static final Object[] m;
    private static final String[] p;
    private static transient /* synthetic */ String NHKqxtbgdb = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 86(5M m, long l, 4q q, int n) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45445))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45446));
        super(m, q, l2, n);
        this.3 = (49)q;
    }

    @Override
    protected void 7(Object[] objectArray) {
        CallSite callSite;
        int n;
        int n2;
        3h h;
        86 v1;
        long l;
        long l2;
        block6: {
            86 v5;
            long l3;
            block4: {
                block5: {
                    l2 = (Long)objectArray[3];
                    3h h2 = (3h)objectArray[0];
                    int n3 = (Integer)objectArray[2];
                    int n4 = (Integer)objectArray[1];
                    long l4 = l2;
                    l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45447))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45448));
                    l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45449))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45450));
                    String[] stringArray = 38.9();
                    try {
                        try {
                            v1 = this;
                            h = h2;
                            n2 = n4;
                            n = n3;
                            v5 = this;
                            if (stringArray == null) break block4;
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l3;
                            if (86.e("\u00f3", (Object)86.e("\u00f3", (Object)86.e("\u00e6", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45451)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45452)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45453)), (long)l2) == false) break block5;
                        }
                        catch (2Q q) {
                            throw 86.a(q);
                        }
                        callSite = 86.a("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 86.class, 5367)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45454)) ^ l2));
                        break block6;
                    }
                    catch (2Q q) {
                        throw 86.a(q);
                    }
                }
                v5 = this;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l3;
            callSite = 86.e("\u00f3", (Object)86.e("\u00e6", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45455)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45456)), (long)l2);
        }
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = l;
        objectArray4[3] = callSite;
        objectArray4[2] = n;
        objectArray4[1] = n2;
        objectArray4[0] = h;
        86.e("\u00f3", (Object)v1, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45457)), (long)l2);
    }

    private String 0(Object[] objectArray) {
        Object object;
        block4: {
            String string;
            long l;
            block5: {
                l = (Long)objectArray[0];
                string = (String)objectArray[1];
                l = a ^ l;
                String[] stringArray = 38.9();
                try {
                    try {
                        object = string;
                        if (stringArray == null) break block4;
                        if (86.e("\u00f3", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45458)), (long)l) > 86.c("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 86.class, 5368)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45459)) ^ l))) break block5;
                    }
                    catch (2Q q) {
                        throw 86.a(q);
                    }
                    return string;
                }
                catch (2Q q) {
                    throw 86.a(q);
                }
            }
            object = 86.e("\u00f3", (Object)86.e("\u00f3", (Object)86.e("\u00f3", (Object)new StringBuilder(), (Object)86.e("\u00f3", string, (int)0, (int)86.c("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 86.class, 5369)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45460)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45461)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45462)), (long)l), (Object)86.a("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 86.class, 5370)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45463)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45464)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45465)), (long)l);
        }
        return object;
    }

    @Override
    public void 2(Object[] objectArray) {
        86 v1;
        long l;
        boolean bl;
        class_11909 class_119092;
        block6: {
            block7: {
                class_119092 = (class_11909)objectArray[1];
                long l2 = (Long)objectArray[0];
                bl = (Boolean)objectArray[2];
                long l3 = l2;
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45466))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45467));
                long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45468))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45469));
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45470))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45471));
                String[] stringArray = 38.9();
                try {
                    try {
                        try {
                            v1 = this;
                            if (stringArray == null) break block6;
                            Object[] objectArray2 = new Object[3];
                            objectArray2[2] = (double)86.e("\u00f3", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45473)), (long)l2);
                            objectArray2[1] = (double)86.e("\u00f3", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45472)), (long)l2);
                            objectArray2[0] = l4;
                            if (86.e("\u00f3", (Object)v1, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45474)), (long)l2) == false) break block7;
                        }
                        catch (2Q q) {
                            throw 86.a(q);
                        }
                        if (86.e("\u00f3", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45475)), (long)l2) != false) break block7;
                    }
                    catch (2Q q) {
                        throw 86.a(q);
                    }
                    86.e("\u00f3", (Object)86.e("\u00e4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45476)), (long)l2), (Object)new 3b((49)((Object)86.e("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45477)), (long)l2)), l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45478)), (long)l2);
                }
                catch (2Q q) {
                    throw 86.a(q);
                }
            }
            v1 = this;
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = bl;
        objectArray3[1] = class_119092;
        objectArray3[0] = l;
        super.2(objectArray3);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    86.a = dev.krypton.d.a(8594439877751325689L, 7354614570184898859L, MethodHandles.lookup().lookupClass()).a(96633258273476L);
                    v0 = var20 = 86.a ^ 126509340357680L;
                    var22_1 = (v0 ^ 327565811087387776L) & -4512547543285661729L;
                    var24_2 = (v0 ^ 4039800895305877045L) & -4256610489323880963L;
                    86.m = new Object[31];
                    86.p = new String[31];
                    86.b();
                    86.f = new HashMap<K, V>(13);
                    var11_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v1 = SecretKeyFactory.getInstance("DES");
                    v2 = new byte[8];
                    v3 = v2;
                    v2[0] = (byte)(var20 >>> 56);
                    for (var12_4 = 1; var12_4 < 8; ++var12_4) {
                        v3 = v3;
                        v3[var12_4] = (byte)(var20 << var12_4 * 8 >>> 56);
                    }
                    var11_3.init(2, (Key)v1.generateSecret(new DESKeySpec(v3)), new IvParameterSpec(new byte[8]));
                    var18_5 = new String[2];
                    var16_6 = 0;
                    var15_7 = "ZO\u00123\u0015A\u00f4\\\u0086o\u00e5bJ>-\u001e\u0010\u00bb0|K\u0099)m4\u00e2<\u00df\u00c6\u0099\u00b7\u00b2\u009c";
                    var17_8 = "ZO\u00123\u0015A\u00f4\\\u0086o\u00e5bJ>-\u001e\u0010\u00bb0|K\u0099)m4\u00e2<\u00df\u00c6\u0099\u00b7\u00b2\u009c".length();
                    var14_9 = 16;
                    var13_10 = -1;
lbl26:
                    // 2 sources

                    while (true) {
                        continue;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var18_5[var16_6++] = 86.b(var19_11).intern();
                        if ((var13_10 += var14_9) < var17_8) {
                            var14_9 = var15_7.charAt(var13_10);
                            ** continue;
                        }
                        break block12;
                        break;
                    }
                    v4 = ++var13_10;
                    var19_11 = var11_3.doFinal(var15_7.substring(v4, v4 + var14_9).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                86.d = var18_5;
                86.e = new String[2];
                86.l = new HashMap<K, V>(13);
                var0_12 = Cipher.getInstance("DES/CBC/NoPadding");
                v5 = SecretKeyFactory.getInstance("DES");
                v6 = new byte[8];
                v7 = v6;
                v6[0] = (byte)(var20 >>> 56);
                for (var1_13 = 1; var1_13 < 8; ++var1_13) {
                    v7 = v7;
                    v7[var1_13] = (byte)(var20 << var1_13 * 8 >>> 56);
                }
                var0_12.init(2, (Key)v5.generateSecret(new DESKeySpec(v7)), new IvParameterSpec(new byte[8]));
                var6_14 = new long[17];
                var3_15 = 0;
                var4_16 = "\t}\u001cNq\u00bbV\u00061\u00ca\u0097!cH\u00b8\u0085\u001eT.'\u00c2\u00e7\u00d5\u0015D)\u00aa\u00e0\nJ\u0014B\u00f2\u00bc\u00c1?\u00b3\u0088$W\u00dew\u00cadQ\u00af\u00da\u00c0Q\u00df3\u00e0\u00c6$\r\u00ba@\u00865\u00a5\u00f32R\u00b36\u0000\u00be\u00d1ywQ}\u00c4\u00df\u00f3p\u008fB]\u008f\u00c9G\u00bf\u008f\n\u00a5\u00fb\u0014\u00e4\u009a\u00f5j\u0080\u00fc\u008b\u0080\u00d4\u00ef\u00ec0\u00e8\u008dmEo'\u00c3\u0015\u00cb\u00e6k\u008a\u009d5U\u00e2\u0016\u00af\u0095W";
                var5_17 = "\t}\u001cNq\u00bbV\u00061\u00ca\u0097!cH\u00b8\u0085\u001eT.'\u00c2\u00e7\u00d5\u0015D)\u00aa\u00e0\nJ\u0014B\u00f2\u00bc\u00c1?\u00b3\u0088$W\u00dew\u00cadQ\u00af\u00da\u00c0Q\u00df3\u00e0\u00c6$\r\u00ba@\u00865\u00a5\u00f32R\u00b36\u0000\u00be\u00d1ywQ}\u00c4\u00df\u00f3p\u008fB]\u008f\u00c9G\u00bf\u008f\n\u00a5\u00fb\u0014\u00e4\u009a\u00f5j\u0080\u00fc\u008b\u0080\u00d4\u00ef\u00ec0\u00e8\u008dmEo'\u00c3\u0015\u00cb\u00e6k\u008a\u009d5U\u00e2\u0016\u00af\u0095W".length();
                var2_18 = 0;
                while (true) {
                    var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                    v8 = var6_14;
                    v9 = var3_15++;
                    v10 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[2] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                    v11 = -1;
                    break block13;
                    break;
                }
lbl64:
                // 1 sources

                while (true) {
                    v8[v9] = v12;
                    if (var2_18 < var5_17) ** continue;
                    var4_16 = "\u00e5tb\u00ca\u00fa\u00be\u00c1P\u0092\u0019\u00b0\u001e\u00e2\u0016\u0004:";
                    var5_17 = "\u00e5tb\u00ca\u00fa\u00be\u00c1P\u0092\u0019\u00b0\u001e\u00e2\u0016\u0004:".length();
                    var2_18 = 0;
                    while (true) {
                        var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                        v8 = var6_14;
                        v9 = var3_15++;
                        v10 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[2] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                        v11 = 0;
                        break block13;
                        break;
                    }
                    break;
                }
lbl77:
                // 1 sources

                while (true) {
                    v8[v9] = v12;
                    if (var2_18 < var5_17) ** continue;
                    break block14;
                    break;
                }
            }
            var8_20 = v10;
            var10_21 = var0_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            v12 = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[2] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
            switch (v11) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl90:
                // 1 sources

                ** continue;
            }
        }
        86.j = var6_14;
        86.k = new Integer[17];
        86.2 = (int)86.c("m", (int)9700, (long)(var20 ^ 6012508239607976836L));
        86.6 = new 2l((int)86.c("m", (int)1945, (long)(5411948256545763828L ^ var20)), (int)86.c("m", (int)10511, (long)(5297045043521314662L ^ var20)), (int)86.c("m", (int)23908, (long)(8278942445605530374L ^ var20)), (int)86.c("m", (int)21510, (long)(7813255875865092706L ^ var20)), var24_2);
        86.0 = new 2l((int)86.c("m", (int)3931, (long)(7654677015659149604L ^ var20)), (int)86.c("m", (int)5363, (long)(7482220846326768276L ^ var20)), (int)86.c("m", (int)17453, (long)(6355190496952332872L ^ var20)), (int)86.c("m", (int)18157, (long)(7807293659178152067L ^ var20)), var24_2);
        86.8 = new 2l((int)86.c("m", (int)6423, (long)(4624925962927337329L ^ var20)), (int)86.c("m", (int)24778, (long)(2244863059460789925L ^ var20)), (int)86.c("m", (int)24778, (long)(2244863059460789925L ^ var20)), (int)86.c("m", (int)10511, (long)(5297045043521314662L ^ var20)), var24_2);
        86.0d = new 2l((int)86.c("m", (int)24778, (long)(2244863059460789925L ^ var20)), (int)86.c("m", (int)24778, (long)(2244863059460789925L ^ var20)), (int)86.c("m", (int)24778, (long)(2244863059460789925L ^ var20)), (int)86.c("m", (int)21541, (long)(9095715057300447814L ^ var20)), var24_2);
        86.5 = new 2l((int)86.c("m", (int)2443, (long)(6649428641470447584L ^ var20)), (int)86.c("m", (int)32018, (long)(5126318002714020723L ^ var20)), var22_1, (int)86.c("m", (int)22976, (long)(2330064505247543210L ^ var20)));
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static String b(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 86.class, 5371)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45479))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 86.class, 5372));
        if (e[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27805)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27806)), new IvParameterSpec(new byte[8])};
                    f.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27807), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = d[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27808));
            86.e[n2] = 86.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 86.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27809)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27810)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27811)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45480))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 86.class, 5373));
        if (k[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = j[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])86.l.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27812)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27813)), new IvParameterSpec(new byte[8])};
                    86.l.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27814), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 86.class, 5374))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 86.class, 5375))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 86.class, 5376))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 86.class, 5377));
            86.k[n2] = n3;
        }
        return k[n2];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 86.c(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27815)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27816)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27817)) + methodType.toString(), exception);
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
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 50;
            case 1 -> 13;
            case 2 -> 61;
            case 3 -> 59;
            case 4 -> 5;
            case 5 -> 46;
            case 6 -> 47;
            case 7 -> 38;
            case 8 -> 60;
            case 9 -> 10;
            case 10 -> 28;
            case 11 -> 54;
            case 12 -> 44;
            case 13 -> 2;
            case 14 -> 25;
            case 15 -> 3;
            case 16 -> 58;
            case 17 -> 51;
            case 18 -> 14;
            case 19 -> 35;
            case 20 -> 43;
            case 21 -> 36;
            case 22 -> 40;
            case 23 -> 49;
            case 24 -> 22;
            case 25 -> 45;
            case 26 -> 16;
            case 27 -> 27;
            case 28 -> 29;
            case 29 -> 15;
            case 30 -> 39;
            case 31 -> 57;
            case 32 -> 55;
            case 33 -> 19;
            case 34 -> 63;
            case 35 -> 41;
            case 36 -> 42;
            case 37 -> 18;
            case 38 -> 26;
            case 39 -> 20;
            case 40 -> 24;
            case 41 -> 4;
            case 42 -> 31;
            case 43 -> 17;
            case 44 -> 11;
            case 45 -> 56;
            case 46 -> 9;
            case 47 -> 33;
            case 48 -> 48;
            case 49 -> 21;
            case 50 -> 62;
            case 51 -> 6;
            case 52 -> 7;
            case 53 -> 32;
            case 54 -> 23;
            case 55 -> 34;
            case 56 -> 8;
            case 57 -> 53;
            case 58 -> 52;
            case 59 -> 0;
            case 60 -> 37;
            case 61 -> 1;
            case 62 -> 12;
            default -> 30;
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
        86.p[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = m;
        m[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27818);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27819);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27820);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27821);
        objectArray[4] = Boolean.TYPE;
        86.p[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27822);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27823);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27824);
        objectArray[7] = Void.TYPE;
        86.p[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27825);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27826);
        objectArray[9] = Integer.TYPE;
        86.p[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27827);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27828);
        objectArray[11] = Double.TYPE;
        86.p[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27829);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27830);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27831);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27832);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27833);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27834);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27835);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27836);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27837);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27838);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27839);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27840);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27841);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27842);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27843);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27844);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27845);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27846);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27847);
        Object[] objectArray2 = objectArray;
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27848);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 86.e(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                86.m[n] = clazz = Class.forName(p[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = 86.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 86.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 86.e(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = p[n];
            int n2 = string.indexOf(8);
            Class clazz = 86.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 86.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 86.c(clazz3, string2, clazz2)) != null) {
                    86.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 86.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        86.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27849))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 86.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45481), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27850)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 86.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 86.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 86.e(l, l2);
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
                String string2 = p[n];
                int n3 = string2.indexOf(8);
                clazz3 = 86.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 86.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 86.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        86.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27851))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 86.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45482), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 86.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        86.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27852))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 86.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 86.class, 45483), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27853)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27854));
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
            if (c == '\u00e6' || c == 'T' || c == '\u00e4' || c == 'd') {
                field = 86.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e6' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 86.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f3' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00c7' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27855)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27856)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27857)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 86.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27858)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27859)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 86.class, 27860)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(86.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(86.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(86.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

