/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.1;
import dev.krypton.2Q;
import dev.krypton.2m;
import dev.krypton.3T;
import dev.krypton.4X;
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
import net.minecraft.class_1747;
import net.minecraft.class_1811;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 6c
extends 5u {
    private 4j 8;
    private 4j 1;
    private 4j 5;
    private 4X 4;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String VdcTvQFgQx = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6c(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37941))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37942));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @3T
    public void 6(2m m) {
        CallSite callSite;
        long l;
        long l2;
        block68: {
            Object object;
            CallSite callSite2;
            block66: {
                0Z[] zArray;
                CallSite callSite3;
                block67: {
                    CallSite callSite4;
                    block65: {
                        CallSite callSite5;
                        CallSite callSite6;
                        block64: {
                            block63: {
                                CallSite callSite7;
                                CallSite callSite8;
                                block62: {
                                    Object object2;
                                    block56: {
                                        block57: {
                                            Object object3;
                                            block60: {
                                                long l3;
                                                block61: {
                                                    Object object4;
                                                    block58: {
                                                        CallSite callSite9;
                                                        block53: {
                                                            block55: {
                                                                block54: {
                                                                    long l4 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37943));
                                                                    l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37944))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37945));
                                                                    l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37946))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37947));
                                                                    callSite8 = 6c.c("s", (Object)6c.c("E", (Object)6c.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37948)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37949)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37950)), (long)l2);
                                                                    callSite6 = 6c.c("s", (Object)6c.c("E", (Object)6c.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37951)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37952)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37953)), (long)l2);
                                                                    callSite3 = 6c.c("s", (Object)callSite8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37954)), (long)l2);
                                                                    callSite2 = 6c.c("s", (Object)6c.c("s", (Object)6c.c("E", (Object)6c.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37955)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37956)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37957)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37958)), (long)l2);
                                                                    zArray = dev.krypton.1.6();
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            callSite9 = 6c.c("s", (Object)callSite8, (Object)6c.c("\u00f4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37959)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37960)), (long)l2);
                                                                                            if (zArray == null) break block53;
                                                                                            if (callSite9 != false) break block54;
                                                                                        }
                                                                                        catch (2Q q) {
                                                                                            throw 6c.a(q);
                                                                                        }
                                                                                        callSite9 = 6c.c("s", (Object)callSite6, (Object)6c.c("\u00f4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37961)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37962)), (long)l2);
                                                                                        if (zArray == null) break block53;
                                                                                    }
                                                                                    catch (2Q q) {
                                                                                        throw 6c.a(q);
                                                                                    }
                                                                                    if (callSite9 != false) break block54;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 6c.a(q);
                                                                                }
                                                                                object2 = this;
                                                                                if (zArray == null) break block55;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 6c.a(q);
                                                                            }
                                                                            if (6c.c("s", (Object)6c.c("E", (Object)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37963)), (long)l2), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37964)), (long)l2) == false) break block54;
                                                                            return;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 6c.a(q);
                                                                        }
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 6c.a(q);
                                                                    }
                                                                }
                                                                object2 = this;
                                                            }
                                                            try {
                                                                if (zArray == null) break block56;
                                                                callSite9 = 6c.c("s", (Object)6c.c("E", (Object)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37965)), (long)l2), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37966)), (long)l2);
                                                            }
                                                            catch (2Q q) {
                                                                throw 6c.a(q);
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                block59: {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    if (callSite9 != false) break block57;
                                                                                    object4 = callSite3 instanceof class_1747;
                                                                                    if (zArray == null) break block58;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 6c.a(q);
                                                                                }
                                                                                if (object4) break block59;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 6c.a(q);
                                                                            }
                                                                            object3 = callSite2 instanceof class_1747;
                                                                            if (zArray == null) break block60;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 6c.a(q);
                                                                        }
                                                                        if (!object3) break block61;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 6c.a(q);
                                                                    }
                                                                }
                                                                object2 = this;
                                                                if (zArray == null) break block56;
                                                            }
                                                            catch (2Q q) {
                                                                throw 6c.a(q);
                                                            }
                                                            object4 = 6c.c("s", (Object)6c.c("E", (Object)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37967)), (long)l2), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37968)), (long)l2);
                                                        }
                                                        catch (2Q q) {
                                                            throw 6c.a(q);
                                                        }
                                                    }
                                                    if (!object4) {
                                                        return;
                                                    }
                                                    break block57;
                                                }
                                                try {
                                                    object2 = this;
                                                    if (zArray == null) break block56;
                                                    object3 = 6c.c("s", (Object)6c.c("E", (Object)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37969)), (long)l2), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37970)), (long)l2);
                                                }
                                                catch (2Q q) {
                                                    throw 6c.a(q);
                                                }
                                            }
                                            if (!object3) {
                                                return;
                                            }
                                        }
                                        try {
                                            callSite7 = callSite3;
                                            if (zArray == null) break block62;
                                            object2 = 6c.c("s", (Object)6c.c("s", (Object)callSite7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37971)), (long)l2), (Object)6c.c("\u00f4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37972)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37973)), (long)l2);
                                        }
                                        catch (2Q q) {
                                            throw 6c.a(q);
                                        }
                                    }
                                    if (object2 != null) {
                                        return;
                                    }
                                    callSite7 = 6c.c("s", (Object)6c.c("s", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37974)), (long)l2), (Object)6c.c("\u00f4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37975)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37976)), (long)l2);
                                }
                                if (callSite7 != null) {
                                    return;
                                }
                                try {
                                    try {
                                        CallSite callSite5 = callSite8;
                                        callSite5 = 6c.c("\u00f4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37977)), (long)l2);
                                        if (zArray == null) break block63;
                                        if (6c.c("s", (Object)callSite4, (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37978)), (long)l2) != false) return;
                                    }
                                    catch (2Q q) {
                                        throw 6c.a(q);
                                    }
                                    CallSite callSite5 = callSite8;
                                    callSite5 = 6c.c("\u00f4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37979)), (long)l2);
                                }
                                catch (2Q q) {
                                    throw 6c.a(q);
                                }
                            }
                            try {
                                try {
                                    try {
                                        if (zArray == null) break block64;
                                        if (6c.c("s", (Object)callSite4, (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37980)), (long)l2) != false) return;
                                    }
                                    catch (2Q q) {
                                        throw 6c.a(q);
                                    }
                                    callSite4 = callSite6;
                                    if (zArray == null) break block65;
                                }
                                catch (2Q q) {
                                    throw 6c.a(q);
                                }
                                callSite5 = 6c.c("\u00f4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37981)), (long)l2);
                            }
                            catch (2Q q) {
                                throw 6c.a(q);
                            }
                        }
                        try {
                            if (6c.c("s", (Object)callSite4, (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37982)), (long)l2) != false) return;
                            callSite4 = callSite6;
                        }
                        catch (2Q q) {
                            throw 6c.a(q);
                        }
                    }
                    try {
                        object = 6c.c("s", (Object)callSite4, (Object)6c.c("\u00f4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37983)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37984)), (long)l2);
                        if (zArray == null) break block66;
                        if (object == false) break block67;
                        return;
                    }
                    catch (2Q q) {
                        throw 6c.a(q);
                    }
                }
                try {
                    callSite = callSite3;
                    if (zArray == null) break block68;
                    object = callSite instanceof class_1811;
                }
                catch (2Q q) {
                    throw 6c.a(q);
                }
            }
            if (object != false) return;
            callSite = callSite2;
        }
        try {
            if (callSite instanceof class_1811) {
                return;
            }
        }
        catch (2Q q) {
            throw 6c.a(q);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        6c.c("K", (Object)m, (int)6c.c("s", (Object)6c.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37985)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37986)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37987)), (long)l2);
    }

    private Boolean 1(long l) {
        Object object;
        block2: {
            block3: {
                long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37988))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37989));
                0Z[] zArray = dev.krypton.1.6();
                try {
                    object = 6c.c("s", (Object)6c.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37990)), (long)l), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37991)), (long)l);
                    if (zArray == null) break block2;
                    if (object != false) break block3;
                }
                catch (2Q q) {
                    throw 6c.a(q);
                }
                object = true;
                break block2;
            }
            object = false;
        }
        return 6c.c("N", (boolean)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37992)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(6c.class, 169);
                6c.b = dev.krypton.d.a(-5550404770195290701L, -1467840023478689339L, MethodHandles.lookup().lookupClass()).a(145593436198530L);
                6c.i = new Object[49];
                6c.j = new String[49];
                6c.b();
                6c.e = new HashMap<K, V>(13);
                var0 = 6c.b ^ 86787537769851L;
                var2_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var8_3 = new long[5];
                var5_4 = 0;
                var6_5 = "l\u00ca)\u00dbT\u00f5\u0013\u00820\u0002\u00fb\u0095\u007fA\u00bdo\u00bb\u00caG\u00f0\u00f9\u008a\u001c\u0006";
                var7_6 = "l\u00ca)\u00dbT\u00f5\u0013\u00820\u0002\u00fb\u0095\u007fA\u00bdo\u00bb\u00caG\u00f0\u00f9\u008a\u001c\u0006".length();
                var4_7 = 0;
                while (true) {
                    var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                    v3 = var8_3;
                    v4 = var5_4++;
                    v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl30:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = "\u00a5)9\u0015/\u00faT3\u001cu\u00af\u00ee6w\u00a5\u00f3";
                    var7_6 = "\u00a5)9\u0015/\u00faT3\u001cu\u00af\u00ee6w\u00a5\u00f3".length();
                    var4_7 = 0;
                    while (true) {
                        var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                        v3 = var8_3;
                        v4 = var5_4++;
                        v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl43:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    break block9;
                    break;
                }
            }
            var10_9 = v5;
            var12_10 = var2_1.doFinal(new byte[]{(byte)(var10_9 >>> 56), (byte)(var10_9 >>> 48), (byte)(var10_9 >>> 40), (byte)(var10_9 >>> 32), (byte)(var10_9 >>> 24), (byte)(var10_9 >>> 16), (byte)(var10_9 >>> 8), (byte)var10_9});
            v7 = ((long)var12_10[0] & 255L) << 56 | ((long)var12_10[1] & 255L) << 48 | ((long)var12_10[2] & 255L) << 40 | ((long)var12_10[3] & 255L) << 32 | ((long)var12_10[4] & 255L) << 24 | ((long)var12_10[5] & 255L) << 16 | ((long)var12_10[6] & 255L) << 8 | (long)var12_10[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl56:
                // 1 sources

                ** continue;
            }
        }
        6c.c = var8_3;
        6c.d = new Integer[5];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37993))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6c.class, 4509));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22577)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22578)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22579), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6c.class, 4510))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6c.class, 4511))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6c.class, 4512))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6c.class, 4513));
            6c.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 6c.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22580)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22581)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22582)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 14;
            case 1 -> 52;
            case 2 -> 32;
            case 3 -> 7;
            case 4 -> 55;
            case 5 -> 58;
            case 6 -> 62;
            case 7 -> 31;
            case 8 -> 4;
            case 9 -> 16;
            case 10 -> 57;
            case 11 -> 54;
            case 12 -> 24;
            case 13 -> 60;
            case 14 -> 27;
            case 15 -> 26;
            case 16 -> 35;
            case 17 -> 61;
            case 18 -> 41;
            case 19 -> 42;
            case 20 -> 43;
            case 21 -> 34;
            case 22 -> 28;
            case 23 -> 40;
            case 24 -> 19;
            case 25 -> 47;
            case 26 -> 39;
            case 27 -> 13;
            case 28 -> 53;
            case 29 -> 15;
            case 30 -> 23;
            case 31 -> 48;
            case 32 -> 49;
            case 33 -> 12;
            case 34 -> 5;
            case 35 -> 10;
            case 36 -> 37;
            case 37 -> 18;
            case 38 -> 59;
            case 39 -> 36;
            case 40 -> 1;
            case 41 -> 17;
            case 42 -> 25;
            case 43 -> 51;
            case 44 -> 21;
            case 45 -> 8;
            case 46 -> 56;
            case 47 -> 9;
            case 48 -> 6;
            case 49 -> 29;
            case 50 -> 2;
            case 51 -> 20;
            case 52 -> 0;
            case 53 -> 3;
            case 54 -> 38;
            case 55 -> 45;
            case 56 -> 44;
            case 57 -> 30;
            case 58 -> 33;
            case 59 -> 50;
            case 60 -> 63;
            case 61 -> 46;
            case 62 -> 22;
            default -> 11;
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
        6c.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22583);
        objectArray[1] = Integer.TYPE;
        6c.j[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22584);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22585);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22586);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22587);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22588);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22589);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22590);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22591);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22592);
        objectArray[10] = Long.TYPE;
        6c.j[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22593);
        objectArray[11] = Boolean.TYPE;
        6c.j[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22594);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22595);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22596);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22597);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22598);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22599);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22600);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22601);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22602);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22603);
        objectArray[21] = Void.TYPE;
        6c.j[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22604);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22605);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22606);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22607);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22608);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22609);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22610);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22611);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22612);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22613);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22614);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22615);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22616);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22617);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22618);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22619);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22620);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22621);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22622);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22623);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22624);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22625);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22626);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22627);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22628);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22629);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22630);
        Object[] objectArray2 = objectArray;
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22631);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 6c.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                6c.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 6c.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 6c.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 6c.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 6c.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6c.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6c.c(clazz3, string2, clazz2)) != null) {
                    6c.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6c.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6c.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22632))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6c.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37994), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22633)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 6c.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 6c.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 6c.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = 6c.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 6c.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6c.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        6c.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22634))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6c.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37995), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6c.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6c.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22635))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6c.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6c.class, 37996), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22636)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22637));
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
            if (c == 'E' || c == 'K' || c == '\u00f4' || c == '\u00d2') {
                field = 6c.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'E' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'K' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6c.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 's' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'N' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22638)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22639)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22640)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 6c.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22641)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22642)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6c.class, 22643)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6c.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(6c.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

