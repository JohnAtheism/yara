/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.1F;
import dev.krypton.1Z;
import dev.krypton.2Q;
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
import net.minecraft.class_1113;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_368;
import net.minecraft.class_374;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 74
implements class_368 {
    private static final int 5;
    private static final int 6J;
    private static final class_2960 3;
    private static final long 8;
    private static final class_1113 65;
    @NotNull
    private final class_2561 7;
    @Nullable
    private final class_2561 6;
    @Nullable
    private final class_1799 9;
    @Nullable
    private final class_1113 4;
    private final long 1;
    private boolean 2;
    private long 6Z;
    private class_368.class_369 0;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final long[] e;
    private static final Long[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;
    private static transient /* synthetic */ String WoOuEPcUhn = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 74(1F f, long l) {
        l = a ^ l;
        74.c("l", (Object)this, (long)74.b("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 74.class, 5093)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42953)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42954)), (long)l);
        74.c("l", (Object)this, (class_368.class_369)74.c("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42955)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42956)), (long)l);
        this.7 = 74.c("O", (Object)f, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42957)), (long)l);
        this.6 = 74.c("O", (Object)f, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42958)), (long)l);
        this.9 = 74.c("O", (Object)f, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42959)), (long)l);
        this.4 = 74.c("O", (Object)f, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42960)), (long)l);
        this.1 = (long)74.c("O", (Object)f, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42961)), (long)l);
    }

    public class_368.class_369 method_61988() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42962));
        return 74.c("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42963)), (long)l);
    }

    public void method_61989(class_374 class_3742, long l) {
        block13: {
            long l2;
            block12: {
                CallSite callSite;
                74 v0;
                int n;
                block10: {
                    block11: {
                        l2 = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42964));
                        n = 1Z.5();
                        try {
                            try {
                                v0 = this;
                                if (n == 0) break block10;
                                if (74.c("O", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42965)), (long)l2) != 74.b("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 74.class, 5094)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42966)) ^ l2))) break block11;
                            }
                            catch (2Q q) {
                                throw 74.a(q);
                            }
                            74.c("l", (Object)this, (long)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42967)), (long)l2);
                        }
                        catch (2Q q) {
                            throw 74.a(q);
                        }
                    }
                    v0 = this;
                }
                try {
                    callSite = l - 74.c("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42968)), (long)l2) >= 74.c("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42969)), (long)l2) ? 74.c("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42970)), (long)l2) : 74.c("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42971)), (long)l2);
                }
                catch (2Q q) {
                    throw 74.a(q);
                }
                try {
                    try {
                        74.c("l", (Object)v0, (class_368.class_369)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42972)), (long)l2);
                        if (n == 0) break block12;
                        if (74.c("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42973)), (long)l2) != false) break block13;
                    }
                    catch (2Q q) {
                        throw 74.a(q);
                    }
                    74.c("\u00cf", (Object)74.c("\u00cf", (Object)74.c("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42974)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42975)), (long)l2), (Object)74.c("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42976)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42977)), (long)l2);
                }
                catch (2Q q) {
                    throw 74.a(q);
                }
            }
            74.c("l", (Object)this, (boolean)74.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 74.class, 5095)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42978)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42979)), (long)l2);
        }
    }

    public void method_1986(class_332 class_3322, class_327 class_3272, long l) {
        block11: {
            class_332 class_3323;
            long l2;
            block10: {
                block8: {
                    CallSite callSite;
                    CallSite callSite2;
                    int n;
                    block9: {
                        CallSite callSite3;
                        l2 = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42980));
                        n = 1Z.0();
                        try {
                            74.c("\u00cf", (Object)class_3322, (Object)74.c("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42981)), (long)l2), (Object)74.c("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42982)), (long)l2), (int)0, (int)0, (int)74.c("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42983)), (long)l2), (int)74.c("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42984)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42985)), (long)l2);
                            callSite3 = 74.c("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42986)), (long)l2) != null ? 74.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 74.class, 5096)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42987)) ^ l2)) : 74.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 74.class, 5097)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42988)) ^ l2));
                        }
                        catch (2Q q) {
                            throw 74.a(q);
                        }
                        callSite2 = callSite3;
                        callSite = 74.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 74.class, 5098)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42989)) ^ l2));
                        try {
                            if (n != 0) break block8;
                            if (74.c("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42990)), (long)l2) == null) break block9;
                        }
                        catch (2Q q) {
                            throw 74.a(q);
                        }
                        74.c("\u00cf", (Object)class_3322, (Object)class_3272, (Object)74.c("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42991)), (long)l2), (int)callSite2, (int)74.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 74.class, 5099)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42992)) ^ l2)), (int)74.c("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42993)), (long)l2), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42994)), (long)l2);
                        callSite = 74.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 74.class, 5100)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42995)) ^ l2));
                    }
                    try {
                        class_3323 = class_3322;
                        if (n != 0) break block10;
                        74.c("\u00cf", (Object)class_3323, (Object)class_3272, (Object)74.c("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42996)), (long)l2), (int)callSite2, (int)callSite, (int)74.c("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42997)), (long)l2), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42998)), (long)l2);
                    }
                    catch (2Q q) {
                        throw 74.a(q);
                    }
                }
                try {
                    if (74.c("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 42999)), (long)l2) == null) break block11;
                    class_3323 = class_3322;
                }
                catch (2Q q) {
                    throw 74.a(q);
                }
            }
            74.c("\u00cf", (Object)class_3323, (Object)74.c("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 43000)), (long)l2), (int)74.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 74.class, 5101)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 43001)) ^ l2)), (int)74.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 74.class, 5102)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 43002)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 43003)), (long)l2);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        block17: {
                            74.a = dev.krypton.d.a(2128891144189377209L, -5036736528064861573L, MethodHandles.lookup().lookupClass()).a(70654339277676L);
                            var26 = 74.a ^ 10069755747335L;
                            var28_1 = (var26 ^ 1153112941905682974L) & -1468332140521325828L;
                            74.h = new Object[60];
                            74.i = new String[60];
                            74.a();
                            var23_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            v0 = SecretKeyFactory.getInstance("DES");
                            v1 = new byte[8];
                            v2 = v1;
                            v1[0] = (byte)(var26 >>> 56);
                            for (var24_3 = 1; var24_3 < 8; ++var24_3) {
                                v2 = v2;
                                v2[var24_3] = (byte)(var26 << var24_3 * 8 >>> 56);
                            }
                            break block17;
lbl18:
                            // 1 sources

                            while (true) {
                                continue;
                                break;
                            }
                        }
                        var23_2.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var25_5 = var23_2.doFinal("E\u00d5\u00db;\u00f4\u0083\u00006\u00bb1d\u0088\u0007P\u00e2\u001by5\u0097c\u00dc\u00aa\u0005\u0086".getBytes("ISO-8859-1"));
                        ** while (true)
                        var22_4 = 74.a(var25_5).intern();
                        74.d = new HashMap<K, V>(13);
                        var11_6 = Cipher.getInstance("DES/CBC/NoPadding");
                        v3 = SecretKeyFactory.getInstance("DES");
                        v4 = new byte[8];
                        v5 = v4;
                        v4[0] = (byte)(var26 >>> 56);
                        for (var12_7 = 1; var12_7 < 8; ++var12_7) {
                            v5 = v5;
                            v5[var12_7] = (byte)(var26 << var12_7 * 8 >>> 56);
                        }
                        var11_6.init(2, (Key)v3.generateSecret(new DESKeySpec(v5)), new IvParameterSpec(new byte[8]));
                        var17_8 = new long[15];
                        var14_9 = 0;
                        var15_10 = "Evp\u0015|\u00a2K\u0000J,3\u00a6{\u0007m\u001b\u001b\t\u008bE\u000eS\u0088\u0088\u0004V\u00f8+\u00fe\u00cb?\u00fc\u00a3\u00c1\u00e7/M\u00a8\u00d22\u0015\u00d1\r:\u000e\u0018in\u00a6\u0088br\u00a6f\u009eV\u00b6\u00e8\u00ac\u00b4\u00e7~\u00e3\u00c3&\u00f9\u00c7B\u00f5_\u000e\u000eT,\u00fb+B\u00a2\u0096\u00181\u000b\u00f8\n\u00f8iJP\u00c3\u00cc>\u007f\u00df\u00e8\u00e8\u0093\u00ff\u0011\u00d5\u00e2\u00b6\u00af\u0095\u00b6";
                        var16_11 = "Evp\u0015|\u00a2K\u0000J,3\u00a6{\u0007m\u001b\u001b\t\u008bE\u000eS\u0088\u0088\u0004V\u00f8+\u00fe\u00cb?\u00fc\u00a3\u00c1\u00e7/M\u00a8\u00d22\u0015\u00d1\r:\u000e\u0018in\u00a6\u0088br\u00a6f\u009eV\u00b6\u00e8\u00ac\u00b4\u00e7~\u00e3\u00c3&\u00f9\u00c7B\u00f5_\u000e\u000eT,\u00fb+B\u00a2\u0096\u00181\u000b\u00f8\n\u00f8iJP\u00c3\u00cc>\u007f\u00df\u00e8\u00e8\u0093\u00ff\u0011\u00d5\u00e2\u00b6\u00af\u0095\u00b6".length();
                        var13_12 = 0;
                        while (true) {
                            var18_13 = var15_10.substring(var13_12, var13_12 += 8).getBytes("ISO-8859-1");
                            v6 = var17_8;
                            v7 = var14_9++;
                            v8 = ((long)var18_13[0] & 255L) << 56 | ((long)var18_13[1] & 255L) << 48 | ((long)var18_13[2] & 255L) << 40 | ((long)var18_13[3] & 255L) << 32 | ((long)var18_13[4] & 255L) << 24 | ((long)var18_13[5] & 255L) << 16 | ((long)var18_13[6] & 255L) << 8 | (long)var18_13[7] & 255L;
                            v9 = -1;
                            break block13;
                            break;
                        }
lbl49:
                        // 1 sources

                        while (true) {
                            v6[v7] = v10;
                            if (var13_12 < var16_11) ** continue;
                            var15_10 = "\u0080%\u00deT\u00dd=\u00a4=L\u00c2b/+h/M";
                            var16_11 = "\u0080%\u00deT\u00dd=\u00a4=L\u00c2b/+h/M".length();
                            var13_12 = 0;
                            while (true) {
                                var18_13 = var15_10.substring(var13_12, var13_12 += 8).getBytes("ISO-8859-1");
                                v6 = var17_8;
                                v7 = var14_9++;
                                v8 = ((long)var18_13[0] & 255L) << 56 | ((long)var18_13[1] & 255L) << 48 | ((long)var18_13[2] & 255L) << 40 | ((long)var18_13[3] & 255L) << 32 | ((long)var18_13[4] & 255L) << 24 | ((long)var18_13[5] & 255L) << 16 | ((long)var18_13[6] & 255L) << 8 | (long)var18_13[7] & 255L;
                                v9 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl62:
                        // 1 sources

                        while (true) {
                            v6[v7] = v10;
                            if (var13_12 < var16_11) ** continue;
                            break block14;
                            break;
                        }
                    }
                    var19_14 = v8;
                    var21_15 = var11_6.doFinal(new byte[]{(byte)(var19_14 >>> 56), (byte)(var19_14 >>> 48), (byte)(var19_14 >>> 40), (byte)(var19_14 >>> 32), (byte)(var19_14 >>> 24), (byte)(var19_14 >>> 16), (byte)(var19_14 >>> 8), (byte)var19_14});
                    v10 = ((long)var21_15[0] & 255L) << 56 | ((long)var21_15[1] & 255L) << 48 | ((long)var21_15[2] & 255L) << 40 | ((long)var21_15[3] & 255L) << 32 | ((long)var21_15[4] & 255L) << 24 | ((long)var21_15[5] & 255L) << 16 | ((long)var21_15[6] & 255L) << 8 | (long)var21_15[7] & 255L;
                    switch (v9) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl75:
                        // 1 sources

                        ** continue;
                    }
                }
                74.b = var17_8;
                74.c = new Integer[15];
                74.g = new HashMap<K, V>(13);
                var0_16 = Cipher.getInstance("DES/CBC/NoPadding");
                v11 = SecretKeyFactory.getInstance("DES");
                v12 = new byte[8];
                v13 = v12;
                v12[0] = (byte)(var26 >>> 56);
                for (var1_17 = 1; var1_17 < 8; ++var1_17) {
                    v13 = v13;
                    v13[var1_17] = (byte)(var26 << var1_17 * 8 >>> 56);
                }
                var0_16.init(2, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
                var6_18 = new long[3];
                var3_19 = 0;
                var4_20 = "\u0003s\u00a6\u00a2P\u00e2\u0082\u00f9\u0015>C\u00ab5\u0093CCg\u00cbL\u009e\u00f3\u001e\u00dc@";
                var5_21 = "\u0003s\u00a6\u00a2P\u00e2\u0082\u00f9\u0015>C\u00ab5\u0093CCg\u00cbL\u009e\u00f3\u001e\u00dc@".length();
                var2_22 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl97:
                // 1 sources

                while (true) {
                    var6_18[v14] = ((long)var10_25[0] & 255L) << 56 | ((long)var10_25[1] & 255L) << 48 | ((long)var10_25[2] & 255L) << 40 | ((long)var10_25[3] & 255L) << 32 | ((long)var10_25[4] & 255L) << 24 | ((long)var10_25[5] & 255L) << 16 | ((long)var10_25[6] & 255L) << 8 | (long)var10_25[7] & 255L;
                    if (var2_22 < var5_21) ** continue;
                    break block16;
                    break;
                }
            }
            var7_23 = var4_20.substring(var2_22, var2_22 += 8).getBytes("ISO-8859-1");
            v14 = var3_19++;
            var8_24 = ((long)var7_23[0] & 255L) << 56 | ((long)var7_23[1] & 255L) << 48 | ((long)var7_23[2] & 255L) << 40 | ((long)var7_23[3] & 255L) << 32 | ((long)var7_23[4] & 255L) << 24 | ((long)var7_23[5] & 255L) << 16 | ((long)var7_23[6] & 255L) << 8 | (long)var7_23[7] & 255L;
            var10_25 = var0_16.doFinal(new byte[]{(byte)(var8_24 >>> 56), (byte)(var8_24 >>> 48), (byte)(var8_24 >>> 40), (byte)(var8_24 >>> 32), (byte)(var8_24 >>> 24), (byte)(var8_24 >>> 16), (byte)(var8_24 >>> 8), (byte)var8_24});
            ** while (true)
        }
        74.e = var6_18;
        74.f = new Long[3];
        74.8 = (long)74.b("q", (int)12150, (long)(var26 ^ 7782083676334254828L));
        v15 = new Object[5];
        v15[4] = (int)74.a("b", (int)25024, (long)(4022831623807598752L ^ var26));
        v15[3] = (int)74.a("b", (int)13850, (long)(7089793262715885433L ^ var26));
        v15[2] = (int)74.a("b", (int)2175, (long)(1056444176594069776L ^ var26));
        v15[1] = var28_1;
        v15[0] = (int)74.a("b", (int)30766, (long)(2483001903094700357L ^ var26));
        74.5 = (int)74.c("i", (Object)v15, (long)6033629784401451202L, (long)var26);
        v16 = new Object[5];
        v16[4] = (int)74.a("b", (int)9742, (long)(6125212116560693092L ^ var26));
        v16[3] = (int)74.a("b", (int)12678, (long)(3348760875609379047L ^ var26));
        v16[2] = (int)74.a("b", (int)12678, (long)(3348760875609379047L ^ var26));
        v16[1] = var28_1;
        v16[0] = (int)74.a("b", (int)27199, (long)(8880039313517022045L ^ var26));
        74.6J = (int)74.c("i", (Object)v16, (long)6033629784401451202L, (long)var26);
        74.3 = 74.c("i", var22_4, (long)6033566635488140233L, (long)var26);
        74.65 = 74.c("i", (Object)((class_3414)74.c("\u00cf", (Object)74.c("\u00d0", (long)6032786752105789756L, (long)var26), (long)6034329150739698433L, (long)var26)), (float)1.2f, (float)1.0f, (long)6033267675182106617L, (long)var26);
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 74.class, 5103)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 43004))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 74.class, 5104));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25891)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25892)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25893), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 74.class, 5105))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 74.class, 5106))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 74.class, 5107))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 74.class, 5108));
            74.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 74.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25894)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25895)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25896)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 43005))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 74.class, 5109));
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25897)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25898)), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25899), exception);
            }
            long l4 = ((long)byArray[0] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 43006))) << 56 | ((long)byArray[1] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 43007))) << 48 | ((long)byArray[2] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 43008))) << 40 | ((long)byArray[3] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 43009))) << 32 | ((long)byArray[4] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 43010))) << 24 | ((long)byArray[5] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 43011))) << 16 | ((long)byArray[6] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 43012))) << 8 | (long)byArray[7] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 43013));
            74.f[n2] = l4;
        }
        return f[n2];
    }

    private static long b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = 74.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25900)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25901)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25902)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 22;
            case 1 -> 34;
            case 2 -> 46;
            case 3 -> 54;
            case 4 -> 43;
            case 5 -> 60;
            case 6 -> 23;
            case 7 -> 17;
            case 8 -> 9;
            case 9 -> 0;
            case 10 -> 6;
            case 11 -> 21;
            case 12 -> 11;
            case 13 -> 15;
            case 14 -> 36;
            case 15 -> 8;
            case 16 -> 49;
            case 17 -> 2;
            case 18 -> 58;
            case 19 -> 13;
            case 20 -> 50;
            case 21 -> 18;
            case 22 -> 41;
            case 23 -> 28;
            case 24 -> 52;
            case 25 -> 12;
            case 26 -> 25;
            case 27 -> 53;
            case 28 -> 27;
            case 29 -> 39;
            case 30 -> 57;
            case 31 -> 24;
            case 32 -> 33;
            case 33 -> 37;
            case 34 -> 20;
            case 35 -> 3;
            case 36 -> 31;
            case 37 -> 1;
            case 38 -> 55;
            case 39 -> 26;
            case 40 -> 45;
            case 41 -> 7;
            case 42 -> 38;
            case 43 -> 59;
            case 44 -> 4;
            case 45 -> 40;
            case 46 -> 44;
            case 47 -> 47;
            case 48 -> 32;
            case 49 -> 51;
            case 50 -> 14;
            case 51 -> 19;
            case 52 -> 48;
            case 53 -> 62;
            case 54 -> 5;
            case 55 -> 63;
            case 56 -> 35;
            case 57 -> 16;
            case 58 -> 10;
            case 59 -> 56;
            case 60 -> 42;
            case 61 -> 61;
            case 62 -> 29;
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
        74.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25903);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25904);
        objectArray[2] = Long.TYPE;
        74.i[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25905);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25906);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25907);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25908);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25909);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25910);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25911);
        objectArray[9] = Integer.TYPE;
        74.i[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25912);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25913);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25914);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25915);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25916);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25917);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25918);
        objectArray[16] = Float.TYPE;
        74.i[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25919);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25920);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25921);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25922);
        objectArray[20] = Boolean.TYPE;
        74.i[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25923);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25924);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25925);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25926);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25927);
        objectArray[25] = Void.TYPE;
        74.i[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25928);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25929);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25930);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25931);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25932);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25933);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25934);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25935);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25936);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25937);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25938);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25939);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25940);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25941);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25942);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25943);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25944);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25945);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25946);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25947);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25948);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25949);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25950);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25951);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25952);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25953);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25954);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25955);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25956);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25957);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25958);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25959);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25960);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25961);
        Object[] objectArray2 = objectArray;
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25962);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 74.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                74.h[n] = clazz = Class.forName(i[n]);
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
        Field field = 74.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 74.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 74.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = 74.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 74.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 74.a(clazz3, string2, clazz2)) != null) {
                    74.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 74.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        74.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25963))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 74.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 43014), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25964)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 74.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 74.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 74.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = 74.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 74.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 74.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        74.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25965))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 74.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 43015), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 74.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        74.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25966))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 74.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 74.class, 43016), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25967)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25968));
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
            if (c == 'O' || c == 'l' || c == '\u00d0' || c == '\u00db') {
                field = 74.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 74.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cf' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'i' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25969)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25970)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25971)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 74.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25972)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25973)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 74.class, 25974)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(74.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(74.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(74.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

