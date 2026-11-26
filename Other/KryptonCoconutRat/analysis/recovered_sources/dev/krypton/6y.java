/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.1;
import dev.krypton.2Q;
import dev.krypton.49;
import dev.krypton.4j;
import dev.krypton.5u;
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
import net.minecraft.class_10055;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 6y
extends 5u {
    private static 6y 2;
    private static boolean 7;
    private static String 1;
    private static String 8;
    private 49 0;
    private 4j 4;
    private static final long b;
    private static final String c;
    private static final long[] d;
    private static final Integer[] e;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;
    private static transient /* synthetic */ String MAnVHEFpol = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6y(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42842))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42843));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    public String 4(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42844))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42845));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return 6y.c("\u00b5", (Object)6y.c("V", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42846)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42847)), (long)l);
    }

    public boolean 8(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42848))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42849));
        return (boolean)6y.c("\u00b5", (Object)6y.c("V", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42850)), (long)l), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42851)), (long)l);
    }

    public static String 0(Object[] objectArray) {
        Object object;
        block18: {
            String string;
            long l;
            long l2;
            block19: {
                String string2;
                block20: {
                    0Z[] zArray;
                    block16: {
                        block17: {
                            String string3;
                            block15: {
                                l2 = (Long)objectArray[1];
                                string2 = (String)objectArray[0];
                                l2 = b ^ l2;
                                zArray = dev.krypton.1.6();
                                try {
                                    block14: {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (6y.c("\u00da", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42852)), (long)l2) == false) break block14;
                                                        string3 = string2;
                                                        if (zArray == null) break block15;
                                                    }
                                                    catch (2Q q) {
                                                        throw 6y.a(q);
                                                    }
                                                    if (string3 == null) break block14;
                                                }
                                                catch (2Q q) {
                                                    throw 6y.a(q);
                                                }
                                                object = string2;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42853)) < l2 || zArray == null) break block16;
                                            }
                                            catch (2Q q) {
                                                throw 6y.a(q);
                                            }
                                            if (6y.c("\u00b5", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42854)), (long)l2) == false) break block17;
                                        }
                                        catch (2Q q) {
                                            throw 6y.a(q);
                                        }
                                    }
                                    string3 = string2;
                                }
                                catch (2Q q) {
                                    throw 6y.a(q);
                                }
                            }
                            return string3;
                        }
                        object = string2;
                    }
                    try {
                        try {
                            if (zArray == null) break block18;
                            l =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42855);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42856)) < l2) break block19;
                            if (6y.c("\u00b5", (Object)object, (Object)6y.c("\u00da", (long)l, (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42857)), (long)l2) >= 0) break block20;
                        }
                        catch (2Q q) {
                            throw 6y.a(q);
                        }
                        return string2;
                    }
                    catch (2Q q) {
                        throw 6y.a(q);
                    }
                }
                string = string2;
                l =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42858);
            }
            object = 6y.c("\u00b5", string, (Object)6y.c("\u00da", (long)l, (long)l2), (Object)6y.c("\u00da", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42859)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42860)), (long)l2);
        }
        return object;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void 6y(Object[] objectArray) {
        CallSite callSite;
        long l;
        block13: {
            CallSite callSite2;
            long l2;
            long l3;
            block14: {
                CallSite callSite3;
                block15: {
                    0Z[] zArray;
                    block12: {
                        Object object;
                        block11: {
                            l = (Long)objectArray[0];
                            long l4 = l = b ^ l;
                            long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42861))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42862));
                            l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42863))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42864));
                            zArray = dev.krypton.1.6();
                            try {
                                try {
                                    object = false;
                                    if (zArray == null) break block11;
                                    6y.c("\u00ce", (boolean)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42865)), (long)l);
                                    if (6y.c("\u00da", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42866)), (long)l) == null) return;
                                }
                                catch (2Q q) {
                                    throw 6y.a(q);
                                }
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l5;
                                object = 6y.c("\u00b5", (Object)6y.c("\u00da", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42867)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42868)), (long)l);
                            }
                            catch (2Q q) {
                                throw 6y.a(q);
                            }
                        }
                        if (!object) {
                            return;
                        }
                        callSite3 = 6y.c("\u00b5", (Object)6y.c("\u00b5", (Object)6y.c("\u00da", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42869)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42870)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42871)), (long)l);
                        try {
                            callSite = callSite3;
                            if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42872)) || zArray == null) break block12;
                            if (callSite == null) return;
                        }
                        catch (2Q q) {
                            throw 6y.a(q);
                        }
                        callSite = callSite3;
                    }
                    try {
                        try {
                            if (zArray == null) break block13;
                            l2 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42873);
                            if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42874))) break block14;
                            if (6y.c("\u00b5", (Object)callSite, (long)l2, (long)l) == false) break block15;
                            return;
                        }
                        catch (2Q q) {
                            throw 6y.a(q);
                        }
                    }
                    catch (2Q q) {
                        throw 6y.a(q);
                    }
                }
                callSite2 = callSite3;
                l2 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42875);
            }
            6y.c("\u00ce", (String)((Object)callSite2), (long)l2, (long)l);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l3;
            callSite = 6y.c("\u00b5", (Object)6y.c("\u00da", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42876)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42877)), (long)l);
        }
        6y.c("\u00ce", (String)((Object)callSite), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42878)), (long)l);
        6y.c("\u00ce", (boolean)6y.a("e", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6y.class, 5085)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42879)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42880)), (long)l);
    }

    public static void 2(class_10055 class_100552, boolean bl) {
        block13: {
            CallSite callSite;
            long l;
            long l2;
            block14: {
                CallSite callSite2;
                0Z[] zArray;
                long l3;
                block12: {
                    long l4 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42881));
                    l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42882))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42883));
                    l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42884))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42885));
                    zArray = dev.krypton.1.6();
                    try {
                        if (bl) {
                            return;
                        }
                    }
                    catch (2Q q) {
                        throw 6y.a(q);
                    }
                    callSite2 = 6y.c("\u00da", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42886)), (long)l2);
                    try {
                        callSite = callSite2;
                        if (zArray == null) break block12;
                        if (callSite == null) break block13;
                    }
                    catch (2Q q) {
                        throw 6y.a(q);
                    }
                    callSite = callSite2;
                }
                try {
                    try {
                        if (zArray == null) break block14;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l3;
                        if (6y.c("\u00b5", (Object)callSite, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42887)), (long)l2) == false) break block13;
                    }
                    catch (2Q q) {
                        throw 6y.a(q);
                    }
                    callSite = callSite2;
                }
                catch (2Q q) {
                    throw 6y.a(q);
                }
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                if (6y.c("\u00b5", (Object)callSite, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42888)), (long)l2) != false) {
                    6y.c("S", (Object)class_100552, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42889)), (long)l2);
                    6y.c("S", (Object)class_100552, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42890)), (long)l2);
                }
            }
            catch (2Q q) {
                throw 6y.a(q);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                block12: {
                    a.init(6y.class, 55);
                    6y.b = dev.krypton.d.a(8959632688209745776L, -2298594563773920990L, MethodHandles.lookup().lookupClass()).a(41647020158408L);
                    var14 = 6y.b ^ 35182507958433L;
                    6y.j = new Object[45];
                    6y.k = new String[45];
                    6y.b();
                    var11_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var14 >>> 56);
                    for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                        v2 = v2;
                        v2[var12_2] = (byte)(var14 << var12_2 * 8 >>> 56);
                    }
                    break block12;
lbl17:
                    // 1 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var13_3 = var11_1.doFinal("\u00bd\u0088&\u00bd\u00fc\u0092\u00b23".getBytes("ISO-8859-1"));
                ** while (true)
                6y.c = 6y.a(var13_3).intern();
                6y.i = new HashMap<K, V>(13);
                var0_4 = Cipher.getInstance("DES/CBC/NoPadding");
                v3 = SecretKeyFactory.getInstance("DES");
                v4 = new byte[8];
                v5 = v4;
                v4[0] = (byte)(var14 >>> 56);
                for (var1_5 = 1; var1_5 < 8; ++var1_5) {
                    v5 = v5;
                    v5[var1_5] = (byte)(var14 << var1_5 * 8 >>> 56);
                }
                var0_4.init(2, (Key)v3.generateSecret(new DESKeySpec(v5)), new IvParameterSpec(new byte[8]));
                var6_6 = new long[4];
                var3_7 = 0;
                var4_8 = "rRf\u008c\u009d\u0087\u00f2\u001aI[\u00cb\u007f\u00d3\u0012i\u00dd";
                var5_9 = "rRf\u008c\u009d\u0087\u00f2\u001aI[\u00cb\u007f\u00d3\u0012i\u00dd".length();
                var2_10 = 0;
                while (true) {
                    var7_11 = var4_8.substring(var2_10, var2_10 += 8).getBytes("ISO-8859-1");
                    v6 = var6_6;
                    v7 = var3_7++;
                    v8 = ((long)var7_11[0] & 255L) << 56 | ((long)var7_11[1] & 255L) << 48 | ((long)var7_11[2] & 255L) << 40 | ((long)var7_11[3] & 255L) << 32 | ((long)var7_11[4] & 255L) << 24 | ((long)var7_11[5] & 255L) << 16 | ((long)var7_11[6] & 255L) << 8 | (long)var7_11[7] & 255L;
                    v9 = -1;
                    break block10;
                    break;
                }
lbl48:
                // 1 sources

                while (true) {
                    v6[v7] = v10;
                    if (var2_10 < var5_9) ** continue;
                    var4_8 = "\u0090|\u000b\u00c3\u00a6/\u0091\u0010\r#\u00d6u\u00e4\u00bc%\u007f";
                    var5_9 = "\u0090|\u000b\u00c3\u00a6/\u0091\u0010\r#\u00d6u\u00e4\u00bc%\u007f".length();
                    var2_10 = 0;
                    while (true) {
                        var7_11 = var4_8.substring(var2_10, var2_10 += 8).getBytes("ISO-8859-1");
                        v6 = var6_6;
                        v7 = var3_7++;
                        v8 = ((long)var7_11[0] & 255L) << 56 | ((long)var7_11[1] & 255L) << 48 | ((long)var7_11[2] & 255L) << 40 | ((long)var7_11[3] & 255L) << 32 | ((long)var7_11[4] & 255L) << 24 | ((long)var7_11[5] & 255L) << 16 | ((long)var7_11[6] & 255L) << 8 | (long)var7_11[7] & 255L;
                        v9 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl61:
                // 1 sources

                while (true) {
                    v6[v7] = v10;
                    if (var2_10 < var5_9) ** continue;
                    break block11;
                    break;
                }
            }
            var8_12 = v8;
            var10_13 = var0_4.doFinal(new byte[]{(byte)(var8_12 >>> 56), (byte)(var8_12 >>> 48), (byte)(var8_12 >>> 40), (byte)(var8_12 >>> 32), (byte)(var8_12 >>> 24), (byte)(var8_12 >>> 16), (byte)(var8_12 >>> 8), (byte)var8_12});
            v10 = ((long)var10_13[0] & 255L) << 56 | ((long)var10_13[1] & 255L) << 48 | ((long)var10_13[2] & 255L) << 40 | ((long)var10_13[3] & 255L) << 32 | ((long)var10_13[4] & 255L) << 24 | ((long)var10_13[5] & 255L) << 16 | ((long)var10_13[6] & 255L) << 8 | (long)var10_13[7] & 255L;
            switch (v9) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl74:
                // 1 sources

                ** continue;
            }
        }
        6y.d = var6_6;
        6y.e = new Integer[4];
        6y.c("\u00ce", "", (long)-2054387338261290186L, (long)var14);
        6y.c("\u00ce", "", (long)-2054019751060933000L, (long)var14);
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6y.class, 5086)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42891))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6y.class, 5087));
        if (e[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = d[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25737)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25738)), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25739), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6y.class, 5088))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6y.class, 5089))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6y.class, 5090))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6y.class, 5091));
            6y.e[n2] = n3;
        }
        return e[n2];
    }

    private static native int a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25740)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25741)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25742)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 41;
            case 1 -> 5;
            case 2 -> 49;
            case 3 -> 16;
            case 4 -> 37;
            case 5 -> 45;
            case 6 -> 27;
            case 7 -> 24;
            case 8 -> 20;
            case 9 -> 8;
            case 10 -> 2;
            case 11 -> 21;
            case 12 -> 18;
            case 13 -> 23;
            case 14 -> 0;
            case 15 -> 17;
            case 16 -> 19;
            case 17 -> 9;
            case 18 -> 57;
            case 19 -> 52;
            case 20 -> 60;
            case 21 -> 25;
            case 22 -> 42;
            case 23 -> 43;
            case 24 -> 22;
            case 25 -> 59;
            case 26 -> 55;
            case 27 -> 39;
            case 28 -> 32;
            case 29 -> 29;
            case 30 -> 36;
            case 31 -> 30;
            case 32 -> 4;
            case 33 -> 50;
            case 34 -> 62;
            case 35 -> 3;
            case 36 -> 28;
            case 37 -> 34;
            case 38 -> 38;
            case 39 -> 35;
            case 40 -> 54;
            case 41 -> 7;
            case 42 -> 51;
            case 43 -> 61;
            case 44 -> 12;
            case 45 -> 58;
            case 46 -> 47;
            case 47 -> 44;
            case 48 -> 14;
            case 49 -> 63;
            case 50 -> 53;
            case 51 -> 6;
            case 52 -> 56;
            case 53 -> 40;
            case 54 -> 31;
            case 55 -> 33;
            case 56 -> 13;
            case 57 -> 26;
            case 58 -> 10;
            case 59 -> 11;
            case 60 -> 15;
            case 61 -> 1;
            case 62 -> 48;
            default -> 46;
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
        6y.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25743);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25744);
        objectArray[2] = Boolean.TYPE;
        6y.k[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25745);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25746);
        objectArray[4] = Integer.TYPE;
        6y.k[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25747);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25748);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25749);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25750);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25751);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25752);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25753);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25754);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25755);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25756);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25757);
        objectArray[15] = Void.TYPE;
        6y.k[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25758);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25759);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25760);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25761);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25762);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25763);
        objectArray[21] = Long.TYPE;
        6y.k[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25764);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25765);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25766);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25767);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25768);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25769);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25770);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25771);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25772);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25773);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25774);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25775);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25776);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25777);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25778);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25779);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25780);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25781);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25782);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25783);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25784);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25785);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25786);
        Object[] objectArray2 = objectArray;
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25787);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 6y.e(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                6y.j[n] = clazz = Class.forName(k[n]);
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
        Field field = 6y.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 6y.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 6y.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = 6y.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6y.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6y.c(clazz3, string2, clazz2)) != null) {
                    6y.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6y.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6y.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25788))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6y.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42892), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25789)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 6y.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 6y.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 6y.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = 6y.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 6y.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6y.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        6y.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25790))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6y.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42893), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6y.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6y.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25791))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6y.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6y.class, 42894), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25792)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25793));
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
            if (c == 'V' || c == 'S' || c == '\u00da' || c == '\u00ce') {
                field = 6y.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'V' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'S' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00da' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6y.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00b5' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'e' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25794)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25795)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25796)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 6y.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25797)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25798)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6y.class, 25799)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6y.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(6y.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

