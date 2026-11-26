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
public class 7O {
    public static final int 1;
    public static final int 7;
    public static final int 6;
    private static final 2l 9;
    private static final 2l 5;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String ckKsggzBzG = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 7O() {
    }

    public static double 1(Object[] objectArray) {
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[0];
        return d3 + d2 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2472)) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2473));
    }

    public static void 0(Object[] objectArray) {
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        3h h = (3h)objectArray[0];
        long l = (Long)objectArray[4];
        2l l2 = (2l)objectArray[5];
        long l3 = l = a ^ l;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43569))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43570));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43571))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43572));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43573))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43574));
        long l7 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43575))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43576));
        long l8 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43577))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43578));
        float f = (float)7O.a("\u00d3", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2474)), (double)7O.a("\u00d3", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2475)), (double)((Double)objectArray[3]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43579)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43580)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l7;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l4;
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = Float.valueOf(f);
        objectArray5[2] = (int)7O.a("j", (Object)l2, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43584)), (long)l);
        objectArray5[1] = (int)7O.a("j", (Object)7O.a("\u00d3", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43582)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43583)), (long)l);
        objectArray5[0] = l8;
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l6;
        objectArray6[0] = (int)7O.a("\u00d3", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43585)), (long)l);
        7O.a("j", (Object)7O.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43581)), (long)l), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43586)), (long)l);
        Object[] objectArray7 = new Object[7];
        objectArray7[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2479);
        objectArray7[5] = d3 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2478));
        objectArray7[4] = l5;
        objectArray7[3] = d2 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2477));
        objectArray7[2] = d3 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2476));
        objectArray7[1] = d2;
        objectArray7[0] = 7O.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43587)), (long)l);
        7O.a("j", (Object)h, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43588)), (long)l);
        double d4 = d2 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2480)) + (double)(( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7O.class, 808)) * f);
        Object[] objectArray8 = new Object[7];
        objectArray8[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2485);
        objectArray8[5] = d3 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2484));
        objectArray8[4] = l5;
        objectArray8[3] = d4 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2483));
        objectArray8[2] = d3 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2482));
        objectArray8[1] = d4 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2481));
        objectArray8[0] = 7O.a("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43589)), (long)l);
        7O.a("j", (Object)h, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43590)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    public static boolean 6(Object[] var0) {
        block19: {
            block16: {
                block18: {
                    block17: {
                        block15: {
                            var3_1 = (Double)var0[1];
                            var1_2 = (Double)var0[0];
                            var9_3 = (Long)var0[4];
                            var7_4 = (Double)var0[3];
                            var5_5 = (Double)var0[2];
                            var9_3 = 7O.a ^ var9_3;
                            var11_6 = 1Z.5();
                            try {
                                try {
                                    try {
                                        v0 = var1_2;
                                        v1 = var5_5;
                                        v2 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2486);
                                        if (var11_6 == 0) break block15;
                                        if (!(v0 >= v1 - v2)) break block16;
                                    }
                                    catch (2Q v3) {
                                        throw 7O.a(v3);
                                    }
                                    v0 = var1_2;
                                    if (var9_3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43591)) || var11_6 == 0) break block17;
                                }
                                catch (2Q v4) {
                                    throw 7O.a(v4);
                                }
                                v1 = var5_5 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2487));
                                v2 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2488);
                            }
                            catch (2Q v5) {
                                throw 7O.a(v5);
                            }
                        }
                        try {
                            if (!(v0 <= v1 + v2)) break block16;
                            v0 = var3_1;
                        }
                        catch (2Q v6) {
                            throw 7O.a(v6);
                        }
                    }
                    try {
                        try {
                            v7 = var7_4;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43592)) >= var9_3) {
                                v8 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2489);
                                if (var11_6 == 0) break block18;
                                if (!(v0 >= v7 - v8 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2490)))) break block16;
                            }
                            ** GOTO lbl58
                        }
                        catch (2Q v9) {
                            throw 7O.a(v9);
                        }
                        v0 = var3_1;
                        v10 = var7_4 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2491));
                        v8 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7O.class, 2492);
                    }
                    catch (2Q v11) {
                        throw 7O.a(v11);
                    }
                }
                try {
                    v7 = v10 + v8;
lbl58:
                    // 2 sources

                    v12 = (cfr_temp_0 = v0 - v7) == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    if (var11_6 == 0) break block19;
                    if (v12 > 0) break block16;
                }
                catch (2Q v13) {
                    throw 7O.a(v13);
                }
                v12 = 1;
                break block19;
            }
            v12 = 0;
        }
        return (boolean)v12;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                7O.a = d.a(6499168470647148110L, 7570660943475295958L, MethodHandles.lookup().lookupClass()).a(53359451401168L);
                v0 = var11 = 7O.a ^ 63926180694268L;
                v1 = (v0 ^ 144522533532471238L) & -174273692514308612L;
                var13_1 = (int)(v1 >>> 48);
                var14_2 = (int)(v1 << 16 >>> 48);
                var15_3 = (int)(v1 << 32 >>> 32);
                var16_4 = (v0 ^ 2893716291249546561L) & -7578883089994614790L;
                7O.b = new Object[24];
                7O.c = new String[24];
                7O.a();
                var1_5 = Cipher.getInstance("DES/CBC/NoPadding");
                v2 = SecretKeyFactory.getInstance("DES");
                v3 = new byte[8];
                v4 = v3;
                v3[0] = (byte)(var11 >>> 56);
                for (var2_6 = 1; var2_6 < 8; ++var2_6) {
                    v4 = v4;
                    v4[var2_6] = (byte)(var11 << var2_6 * 8 >>> 56);
                }
                var1_5.init(2, (Key)v2.generateSecret(new DESKeySpec(v4)), new IvParameterSpec(new byte[8]));
                var0_7 = new long[6];
                var4_8 = 0;
                var5_9 = "V\u0093\u00aa\u00b1\u00e0\u00b2\u001b\u009dE\u00b3H\u00cc\u00e1\u009bC\u008d\u00c4\u00cdGp_\u0092Yq<\f\u0016\u0097\u0081\u0093\u0012\u001c";
                var6_10 = "V\u0093\u00aa\u00b1\u00e0\u00b2\u001b\u009dE\u00b3H\u00cc\u00e1\u009bC\u008d\u00c4\u00cdGp_\u0092Yq<\f\u0016\u0097\u0081\u0093\u0012\u001c".length();
                var3_11 = 0;
                while (true) {
                    var7_12 = var5_9.substring(var3_11, var3_11 += 8).getBytes("ISO-8859-1");
                    v5 = var0_7;
                    v6 = var4_8++;
                    v7 = ((long)var7_12[0] & 255L) << 56 | ((long)var7_12[1] & 255L) << 48 | ((long)var7_12[2] & 255L) << 40 | ((long)var7_12[3] & 255L) << 32 | ((long)var7_12[4] & 255L) << 24 | ((long)var7_12[5] & 255L) << 16 | ((long)var7_12[6] & 255L) << 8 | (long)var7_12[7] & 255L;
                    v8 = -1;
                    break block8;
                    break;
                }
lbl35:
                // 1 sources

                while (true) {
                    v5[v6] = v9;
                    if (var3_11 < var6_10) ** continue;
                    var5_9 = "S\u00a4\u00e4\u007fJ\u00dao\u0081\u00f1k/q\u00d36T\u00f6";
                    var6_10 = "S\u00a4\u00e4\u007fJ\u00dao\u0081\u00f1k/q\u00d36T\u00f6".length();
                    var3_11 = 0;
                    while (true) {
                        var7_12 = var5_9.substring(var3_11, var3_11 += 8).getBytes("ISO-8859-1");
                        v5 = var0_7;
                        v6 = var4_8++;
                        v7 = ((long)var7_12[0] & 255L) << 56 | ((long)var7_12[1] & 255L) << 48 | ((long)var7_12[2] & 255L) << 40 | ((long)var7_12[3] & 255L) << 32 | ((long)var7_12[4] & 255L) << 24 | ((long)var7_12[5] & 255L) << 16 | ((long)var7_12[6] & 255L) << 8 | (long)var7_12[7] & 255L;
                        v8 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl48:
                // 1 sources

                while (true) {
                    v5[v6] = v9;
                    if (var3_11 < var6_10) ** continue;
                    break block9;
                    break;
                }
            }
            var8_13 = v7;
            var10_14 = var1_5.doFinal(new byte[]{(byte)(var8_13 >>> 56), (byte)(var8_13 >>> 48), (byte)(var8_13 >>> 40), (byte)(var8_13 >>> 32), (byte)(var8_13 >>> 24), (byte)(var8_13 >>> 16), (byte)(var8_13 >>> 8), (byte)var8_13});
            v9 = ((long)var10_14[0] & 255L) << 56 | ((long)var10_14[1] & 255L) << 48 | ((long)var10_14[2] & 255L) << 40 | ((long)var10_14[3] & 255L) << 32 | ((long)var10_14[4] & 255L) << 24 | ((long)var10_14[5] & 255L) << 16 | ((long)var10_14[6] & 255L) << 8 | (long)var10_14[7] & 255L;
            switch (v8) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl61:
                // 1 sources

                ** continue;
            }
        }
        7O.1 = (int)var0_7[1];
        7O.7 = (int)var0_7[0];
        7O.6 = (int)var0_7[4];
        7O.9 = new 2l((int)var0_7[5], (int)var0_7[2], var16_4, (int)var0_7[3]);
        7O.5 = new 2l((short)var13_1, (char)var14_2, var15_3);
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
            case 0 -> 49;
            case 1 -> 21;
            case 2 -> 8;
            case 3 -> 50;
            case 4 -> 24;
            case 5 -> 58;
            case 6 -> 4;
            case 7 -> 2;
            case 8 -> 63;
            case 9 -> 52;
            case 10 -> 19;
            case 11 -> 32;
            case 12 -> 53;
            case 13 -> 11;
            case 14 -> 16;
            case 15 -> 47;
            case 16 -> 42;
            case 17 -> 12;
            case 18 -> 7;
            case 19 -> 23;
            case 20 -> 30;
            case 21 -> 55;
            case 22 -> 0;
            case 23 -> 57;
            case 24 -> 54;
            case 25 -> 46;
            case 26 -> 33;
            case 27 -> 34;
            case 28 -> 6;
            case 29 -> 36;
            case 30 -> 56;
            case 31 -> 27;
            case 32 -> 20;
            case 33 -> 31;
            case 34 -> 18;
            case 35 -> 25;
            case 36 -> 41;
            case 37 -> 13;
            case 38 -> 38;
            case 39 -> 45;
            case 40 -> 1;
            case 41 -> 10;
            case 42 -> 59;
            case 43 -> 3;
            case 44 -> 39;
            case 45 -> 51;
            case 46 -> 40;
            case 47 -> 43;
            case 48 -> 5;
            case 49 -> 48;
            case 50 -> 15;
            case 51 -> 22;
            case 52 -> 17;
            case 53 -> 35;
            case 54 -> 62;
            case 55 -> 9;
            case 56 -> 44;
            case 57 -> 26;
            case 58 -> 29;
            case 59 -> 14;
            case 60 -> 37;
            case 61 -> 61;
            case 62 -> 60;
            default -> 28;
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
        7O.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26431);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26432);
        objectArray[2] = Void.TYPE;
        7O.c[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26433);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26434);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26435);
        objectArray[5] = Integer.TYPE;
        7O.c[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26436);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26437);
        objectArray[7] = Double.TYPE;
        7O.c[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26438);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26439);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26440);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26441);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26442);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26443);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26444);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26445);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26446);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26447);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26448);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26449);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26450);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26451);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26452);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26453);
        Object[] objectArray2 = objectArray;
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26454);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 7O.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                7O.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 7O.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 7O.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 7O.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 7O.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 7O.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 7O.a(clazz3, string2, clazz2)) != null) {
                    7O.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 7O.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        7O.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26455))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 7O.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43593), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26456)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 7O.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 7O.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 7O.a(l, l2);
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
                clazz3 = 7O.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 7O.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 7O.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        7O.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26457))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 7O.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43594), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 7O.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        7O.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26458))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 7O.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7O.class, 43595), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26459)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26460));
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
            if (c == 'A' || c == '\u00ee' || c == '\u00a4' || c == 'M') {
                field = 7O.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'A' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 7O.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'j' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00d3' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26461)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26462)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26463)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 7O.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26464)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26465)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7O.class, 26466)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(7O.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

