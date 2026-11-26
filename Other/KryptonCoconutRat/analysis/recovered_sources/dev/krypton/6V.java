/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.1;
import dev.krypton.2Q;
import dev.krypton.3T;
import dev.krypton.4C;
import dev.krypton.4X;
import dev.krypton.4a;
import dev.krypton.5u;
import dev.krypton.9b;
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
import net.minecraft.class_1657;
import net.minecraft.class_490;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 6V
extends 5u {
    private 4C 9;
    private 4X 6;
    private 4X 4;
    private int 85;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String DygrJSmgvw = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6V(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36120))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36121));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    /*
     * Unable to fully structure code
     */
    @3T
    public void 2(4a var1_1) {
        block18: {
            block17: {
                block16: {
                    block15: {
                        block13: {
                            block14: {
                                v0 = var2_2 = 6V.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36122));
                                var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36123))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36124));
                                var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36125))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36126));
                                var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36127))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36128));
                                var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36129))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36130));
                                var12_7 = 1.6();
                                try {
                                    try {
                                        v1 = this;
                                        if (var12_7 == null) break block13;
                                        v2 = new Object[1];
                                        v2[0] = var8_5;
                                        v3 = new Object[2];
                                        v3[1] = var4_3;
                                        v3[0] = (int)6V.c("\u00ed", (Object)6V.c("Y", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36131)), (long)var2_2), (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36132)), (long)var2_2);
                                        if (6V.c("\u00a3", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36133)), (long)var2_2) != false) break block14;
                                    }
                                    catch (2Q v4) {
                                        throw 6V.a(v4);
                                    }
                                    return;
                                }
                                catch (2Q v5) {
                                    throw 6V.a(v5);
                                }
                            }
                            v1 = this;
                        }
                        var14_8 = 6V.c("Y", (Object)6V.c("Y", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36134)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36135)), (long)var2_2);
                        try {
                            if (var12_7 == null) break block15;
                            if (var14_8 instanceof class_490) {
                            }
                            ** GOTO lbl40
                        }
                        catch (2Q v6) {
                            throw 6V.a(v6);
                        }
                        var13_9 = (class_490)var14_8;
                        try {
                            if (var12_7 != null) break block16;
lbl40:
                            // 2 sources

                            6V.c("\u00ed", (Object)6V.c("Y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36136)), (long)var2_2), (Object)new 9b((class_1657)6V.c("Y", (Object)6V.c("Y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36137)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36138)), (long)var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36139)), (long)var2_2);
                        }
                        catch (2Q v7) {
                            throw 6V.a(v7);
                        }
                    }
                    return;
                }
                try {
                    try {
                        v8 = this;
                        if (var12_7 == null) break block17;
                        if (6V.c("Y", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36140)), (long)var2_2) <= 0) break block18;
                    }
                    catch (2Q v9) {
                        throw 6V.a(v9);
                    }
                    v8 = this;
                }
                catch (2Q v10) {
                    throw 6V.a(v10);
                }
            }
            6V.c("\u00e2", (Object)v8, (int)(6V.c("Y", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36141)), (long)var2_2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36142)), (long)var2_2);
            return;
        }
        v11 = new Object[1];
        v11[0] = var6_4;
        v12 = new Object[4];
        v12[3] = (int)6V.c("\u00ed", (Object)6V.c("Y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36144)), (long)var2_2), (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36145)), (long)var2_2);
        v12[2] = var13_9;
        v12[1] = var10_6;
        v12[0] = 6V.c("j", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36143)), (long)var2_2);
        6V.c("\u00a3", (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36146)), (long)var2_2);
        v13 = new Object[1];
        v13[0] = var6_4;
        v14 = new Object[4];
        v14[3] = (int)6V.c("\u00ed", (Object)6V.c("Y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36148)), (long)var2_2), (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36149)), (long)var2_2);
        v14[2] = var13_9;
        v14[1] = var10_6;
        v14[0] = 6V.c("j", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36147)), (long)var2_2);
        6V.c("\u00a3", (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36150)), (long)var2_2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(6V.class, 66);
                6V.b = dev.krypton.d.a(-5579351305869796465L, -7164242453054914448L, MethodHandles.lookup().lookupClass()).a(78271034126904L);
                6V.i = new Object[39];
                6V.j = new String[39];
                6V.b();
                6V.e = new HashMap<K, V>(13);
                var0 = 6V.b ^ 19116743729110L;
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
                var6_5 = "\u00fb(\u008e\u00c7\u00bb\u001c\r\u00d8J\u00e1\u00f2\u00f3\u00bf\u0081\u0017\u00a5v \u0090\u0004H\u00b7\u001a,";
                var7_6 = "\u00fb(\u008e\u00c7\u00bb\u001c\r\u00d8J\u00e1\u00f2\u00f3\u00bf\u0081\u0017\u00a5v \u0090\u0004H\u00b7\u001a,".length();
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
                    var6_5 = "\u00bf\u00bdC\u00d2\\Ie\u00b5\u0089V\u00a0l\u0090\u00b9\u00e2\u000e";
                    var7_6 = "\u00bf\u00bdC\u00d2\\Ie\u00b5\u0089V\u00a0l\u0090\u00b9\u00e2\u000e".length();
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
        6V.c = var8_3;
        6V.d = new Integer[5];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36151))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6V.class, 4148));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21636)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21637)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21638), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6V.class, 4149))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6V.class, 4150))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6V.class, 4151))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6V.class, 4152));
            6V.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 6V.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21639)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21640)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21641)) + methodType.toString(), exception);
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
            case 0 -> 47;
            case 1 -> 54;
            case 2 -> 28;
            case 3 -> 3;
            case 4 -> 12;
            case 5 -> 21;
            case 6 -> 22;
            case 7 -> 60;
            case 8 -> 34;
            case 9 -> 53;
            case 10 -> 41;
            case 11 -> 13;
            case 12 -> 63;
            case 13 -> 31;
            case 14 -> 27;
            case 15 -> 58;
            case 16 -> 49;
            case 17 -> 8;
            case 18 -> 57;
            case 19 -> 24;
            case 20 -> 33;
            case 21 -> 9;
            case 22 -> 26;
            case 23 -> 37;
            case 24 -> 52;
            case 25 -> 35;
            case 26 -> 10;
            case 27 -> 23;
            case 28 -> 30;
            case 29 -> 55;
            case 30 -> 48;
            case 31 -> 4;
            case 32 -> 18;
            case 33 -> 62;
            case 34 -> 25;
            case 35 -> 43;
            case 36 -> 16;
            case 37 -> 50;
            case 38 -> 46;
            case 39 -> 45;
            case 40 -> 51;
            case 41 -> 14;
            case 42 -> 0;
            case 43 -> 6;
            case 44 -> 56;
            case 45 -> 36;
            case 46 -> 38;
            case 47 -> 19;
            case 48 -> 2;
            case 49 -> 15;
            case 50 -> 59;
            case 51 -> 1;
            case 52 -> 11;
            case 53 -> 44;
            case 54 -> 29;
            case 55 -> 32;
            case 56 -> 17;
            case 57 -> 7;
            case 58 -> 61;
            case 59 -> 5;
            case 60 -> 42;
            case 61 -> 39;
            case 62 -> 40;
            default -> 20;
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
        6V.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21642);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21643);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21644);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21645);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21646);
        objectArray[5] = Void.TYPE;
        6V.j[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21647);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21648);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21649);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21650);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21651);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21652);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21653);
        objectArray[12] = Integer.TYPE;
        6V.j[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21654);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21655);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21656);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21657);
        objectArray[16] = Boolean.TYPE;
        6V.j[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21658);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21659);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21660);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21661);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21662);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21663);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21664);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21665);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21666);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21667);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21668);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21669);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21670);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21671);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21672);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21673);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21674);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21675);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21676);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21677);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21678);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21679);
        Object[] objectArray2 = objectArray;
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21680);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 6V.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                6V.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 6V.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 6V.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 6V.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 6V.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6V.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6V.c(clazz3, string2, clazz2)) != null) {
                    6V.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6V.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6V.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21681))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6V.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36152), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21682)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 6V.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 6V.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 6V.e(l, l2);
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
                clazz3 = 6V.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 6V.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6V.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        6V.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21683))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6V.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36153), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6V.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6V.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21684))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6V.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6V.class, 36154), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21685)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21686));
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
            if (c == 'Y' || c == '\u00e2' || c == 'j' || c == 'A') {
                field = 6V.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Y' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'j' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6V.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00a3' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21687)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21688)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21689)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 6V.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21690)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21691)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6V.class, 21692)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6V.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(6V.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

