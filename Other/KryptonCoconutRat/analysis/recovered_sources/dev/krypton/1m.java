/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.sun.management.OperatingSystemMXBean;
import com.sun.tools.attach.VirtualMachineDescriptor;
import dev.krypton.2Q;
import dev.krypton.4H;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.fabricmc.loader.api.ModContainer;
import sun.misc.Unsafe;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 1m {
    private static final SecureRandom 5;
    private static final int 1;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final long[] h;
    private static final Long[] i;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;
    private static transient /* synthetic */ String QqXgoZWIOr = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 1m() {
    }

    /*
     * Unable to fully structure code
     */
    public static void 7(Object[] var0) {
        block12: {
            block16: {
                var1_1 = (Long)var0[0];
                v0 = var1_1 = 1m.a ^ var1_1;
                var3_2 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3787))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3788));
                var5_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3789))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3790));
                var7_4 = 4H.2();
                if (1m.d("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3791)), (long)var1_1) == null) break block16;
                try {
                    block17: {
                        v1 = 1m.d("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3792)), (long)var1_1);
                        if (var7_4 != null) ** GOTO lbl30
                        break block17;
                        catch (Throwable v2) {
                            throw 1m.a(v2);
                        }
                    }
                    if (v1 != null) break block12;
                }
                catch (Throwable v3) {
                    throw 1m.a(v3);
                }
            }
            return;
        }
        try {
            block15: {
                block13: {
                    block14: {
                        v4 = new Object[2];
                        v4[1] = var5_3;
                        v4[0] = (int)1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 440)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3793)) ^ var1_1));
                        v1 = 1m.d("q", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3794)), (long)var1_1);
lbl30:
                        // 2 sources

                        var8_5 = v1;
                        v5 = new Object[2];
                        v5[1] = var5_3;
                        v5[0] = (int)1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 441)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3795)) ^ var1_1));
                        var9_6 = 1m.d("q", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3796)), (long)var1_1);
                        v6 = new Object[2];
                        v6[1] = var5_3;
                        v6[0] = (int)1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 442)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3797)) ^ var1_1));
                        var10_7 = 1m.d("q", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3798)), (long)var1_1);
                        var13_8 = 1m.d("\u00f9", (Object)1m.d("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3799)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3800)), (long)var1_1);
                        var11_10 = 1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)new StringBuilder(), (int)1m.d("\u00f9", (Object)var13_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3801)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3802)), (long)var1_1), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3136)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3803)), (long)var1_1), (int)1m.d("\u00f9", (Object)var13_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3804)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3805)), (long)var1_1), (Object)1m.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 443)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3806)) ^ var1_1)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3807)), (long)var1_1), (int)1m.d("\u00f9", (Object)var13_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3808)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3809)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3810)), (long)var1_1);
                        var14_11 = 1m.d("q", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3811)), (long)var1_1);
                        v7 = var14_11;
                        if (var7_4 != null) break block13;
                        try {
                            block18: {
                                if (v7 != 0L) break block14;
                                break block18;
                                catch (Throwable v8) {
                                    throw 1m.a(v8);
                                }
                            }
                            v9 = null;
                            break block15;
                        }
                        catch (Throwable v10) {
                            throw 1m.a(v10);
                        }
                    }
                    v7 = var14_11;
                }
                v9 = 1m.d("q", (long)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3812)), (long)var1_1);
            }
            var16_12 = v9;
            try {
                v11 = var16_12 == null ? ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3137)) : 1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)new StringBuilder(), (int)1m.d("\u00f9", (Object)var16_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3813)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3814)), (long)var1_1), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3138)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3815)), (long)var1_1), (int)1m.d("\u00f9", (Object)var16_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3816)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3817)), (long)var1_1), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3139)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3818)), (long)var1_1), (int)1m.d("\u00f9", (Object)var16_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3819)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3820)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3821)), (long)var1_1);
            }
            catch (Throwable v12) {
                throw 1m.a(v12);
            }
            var12_13 = v11;
        }
        catch (Throwable var13_9) {
            return;
        }
        1m.d("q", (Object)(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, 9(java.lang.String java.lang.String java.lang.String long java.lang.String java.lang.String ), ()V)((String)var8_5, (String)var9_6, (String)var10_7, (long)var3_2, (String)var11_10, (String)var12_13), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3822)), (long)var1_1);
    }

    private static void 8(Object[] objectArray) {
        block9: {
            String string = (String)objectArray[1];
            String string2 = (String)objectArray[3];
            long l = (Long)objectArray[5];
            String string3 = (String)objectArray[2];
            String string4 = (String)objectArray[4];
            String string5 = (String)objectArray[0];
            long l2 = l = a ^ l;
            long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3823))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3824));
            long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3825))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3826));
            long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3827))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3828));
            long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3829))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3830));
            long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3831))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3832));
            long l8 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3833))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3834));
            long l9 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3835))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3836));
            long l10 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3837))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3838));
            int n = (int)(l10 >>> 32);
            int n2 = (int)(l10 << 32 >>> 48);
            int n3 = (int)(l10 << 48 >>> 48);
            long l11 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3839))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3840));
            long l12 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3841))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3842));
            long l13 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3843))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3844));
            long l14 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3845))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3846));
            long l15 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3847))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3848));
            long l16 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3849))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3850));
            long l17 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3851))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3852));
            int[] nArray = 4H.2();
            try {
                Object object;
                block10: {
                    Object object2;
                    block12: {
                        CallSite callSite;
                        block11: {
                            byte[][] byArrayArray;
                            int n4;
                            Object object32;
                            byte[] byArray;
                            byte[][] byArrayArray2;
                            block8: {
                                byArrayArray2 = new byte[1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 444)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3853)) ^ l))][];
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = l16;
                                objectArray2[0] = 1m.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 445)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3854)) ^ l));
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = l16;
                                objectArray3[0] = 1m.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 446)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3858)) ^ l));
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = 1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)new StringBuilder(), (Object)1m.d("q", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3855)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3856)), (long)l), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3140)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3857)), (long)l), (Object)1m.d("q", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3859)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3860)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3861)), (long)l);
                                objectArray4[0] = l7;
                                byArrayArray2[0] = (byte[])1m.d("q", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3862)), (long)l);
                                Object[] objectArray5 = new Object[2];
                                objectArray5[1] = l16;
                                objectArray5[0] = 1m.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 447)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3863)) ^ l));
                                Object[] objectArray6 = new Object[2];
                                objectArray6[1] = 1m.d("q", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3864)), (long)l);
                                objectArray6[0] = l7;
                                byArrayArray2[1] = (byte[])1m.d("q", (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3865)), (long)l);
                                Object[] objectArray7 = new Object[1];
                                objectArray7[0] = l5;
                                Object[] objectArray8 = new Object[2];
                                objectArray8[1] = 1m.d("q", (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3866)), (long)l);
                                objectArray8[0] = l7;
                                byArrayArray2[2] = (byte[])1m.d("q", (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3867)), (long)l);
                                Object[] objectArray9 = new Object[2];
                                objectArray9[1] = 1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)new StringBuilder(), (int)1m.d("\u00f9", (Object)1m.d("q", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3868)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3869)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3870)), (long)l), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3141)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3871)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3872)), (long)l);
                                objectArray9[0] = l7;
                                byArrayArray2[3] = (byte[])1m.d("q", (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3873)), (long)l);
                                Object[] objectArray10 = new Object[3];
                                objectArray10[2] = (int)((char)n3);
                                objectArray10[1] = n2;
                                objectArray10[0] = n;
                                Object[] objectArray11 = new Object[2];
                                objectArray11[1] = l8;
                                objectArray11[0] = (long)1m.d("q", (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3874)), (long)l);
                                Object[] objectArray12 = new Object[2];
                                objectArray12[1] = 1m.d("q", (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3875)), (long)l);
                                objectArray12[0] = l7;
                                byArrayArray2[4] = (byte[])1m.d("q", (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3876)), (long)l);
                                Object[] objectArray13 = new Object[2];
                                objectArray13[1] = string5;
                                objectArray13[0] = l7;
                                byArrayArray2[5] = (byte[])1m.d("q", (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3877)), (long)l);
                                Object[] objectArray14 = new Object[2];
                                objectArray14[1] = string;
                                objectArray14[0] = l7;
                                byArrayArray2[1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 448)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3878)) ^ l))] = (byte[])1m.d("q", (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3879)), (long)l);
                                Object[] objectArray15 = new Object[2];
                                objectArray15[1] = string3;
                                objectArray15[0] = l7;
                                byArrayArray2[1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 449)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3880)) ^ l))] = (byte[])1m.d("q", (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3881)), (long)l);
                                Object[] objectArray16 = new Object[2];
                                objectArray16[1] = l16;
                                objectArray16[0] = 1m.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 451)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3883)) ^ l));
                                Object[] objectArray17 = new Object[2];
                                objectArray17[1] = l16;
                                objectArray17[0] = 1m.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 453)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3888)) ^ l));
                                Object[] objectArray18 = new Object[2];
                                objectArray18[1] = 1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)new StringBuilder(), (Object)1m.d("q", (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3884)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3885)), (long)l), (Object)1m.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 452)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3886)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3887)), (long)l), (Object)1m.d("q", (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3889)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3890)), (long)l), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3142)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3891)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3892)), (long)l);
                                objectArray18[0] = l7;
                                byArrayArray2[1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 450)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3882)) ^ l))] = (byte[])1m.d("q", (Object)objectArray18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3893)), (long)l);
                                Object[] objectArray19 = new Object[2];
                                objectArray19[1] = l8;
                                objectArray19[0] = (long)1m.d("\u00f9", (Object)1m.d("q", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3895)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3896)), (long)l);
                                Object[] objectArray20 = new Object[2];
                                objectArray20[1] = 1m.d("q", (Object)objectArray19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3897)), (long)l);
                                objectArray20[0] = l7;
                                byArrayArray2[1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 454)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3894)) ^ l))] = (byte[])1m.d("q", (Object)objectArray20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3898)), (long)l);
                                Object[] objectArray21 = new Object[1];
                                objectArray21[0] = l11;
                                Object[] objectArray22 = new Object[2];
                                objectArray22[1] = 1m.d("q", (Object)objectArray21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3900)), (long)l);
                                objectArray22[0] = l7;
                                byArrayArray2[1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 455)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3899)) ^ l))] = (byte[])1m.d("q", (Object)objectArray22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3901)), (long)l);
                                Object[] objectArray23 = new Object[2];
                                objectArray23[1] = 1m.d("\u00f9", 1m.d("\u00f9", 1m.class, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3903)), (long)l).getClass(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3904)), (long)l);
                                objectArray23[0] = l7;
                                byArrayArray2[1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 456)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3902)) ^ l))] = (byte[])1m.d("q", (Object)objectArray23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3905)), (long)l);
                                Object[] objectArray24 = new Object[1];
                                objectArray24[0] = l4;
                                Object[] objectArray25 = new Object[2];
                                objectArray25[1] = 1m.d("q", (Object)objectArray24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3907)), (long)l);
                                objectArray25[0] = l7;
                                byArrayArray2[1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 457)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3906)) ^ l))] = (byte[])1m.d("q", (Object)objectArray25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3908)), (long)l);
                                Object[] objectArray26 = new Object[1];
                                objectArray26[0] = l13;
                                byArrayArray2[1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 458)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3909)) ^ l))] = (byte[])1m.d("q", (Object)objectArray26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3910)), (long)l);
                                Object[] objectArray27 = new Object[2];
                                objectArray27[1] = 1m.d("q", (Object)new Object[0], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3912)), (long)l);
                                objectArray27[0] = l7;
                                byArrayArray2[1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 459)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3911)) ^ l))] = (byte[])1m.d("q", (Object)objectArray27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3913)), (long)l);
                                Object[] objectArray28 = new Object[1];
                                objectArray28[0] = l12;
                                Object[] objectArray29 = new Object[2];
                                objectArray29[1] = 1m.d("q", (Object)objectArray28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3915)), (long)l);
                                objectArray29[0] = l7;
                                byArrayArray2[1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 460)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3914)) ^ l))] = (byte[])1m.d("q", (Object)objectArray29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3916)), (long)l);
                                Object[] objectArray30 = new Object[2];
                                objectArray30[1] = l16;
                                objectArray30[0] = 1m.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 462)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3918)) ^ l));
                                Object[] objectArray31 = new Object[2];
                                objectArray31[1] = l16;
                                objectArray31[0] = 1m.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 463)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3922)) ^ l));
                                Object[] objectArray32 = new Object[2];
                                objectArray32[1] = 1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)new StringBuilder(), (Object)1m.d("q", (Object)objectArray30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3919)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3920)), (long)l), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3143)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3921)), (long)l), (Object)1m.d("q", (Object)objectArray31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3923)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3924)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3925)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3926)), (long)l);
                                objectArray32[0] = l7;
                                byArrayArray2[1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 461)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3917)) ^ l))] = (byte[])1m.d("q", (Object)objectArray32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3927)), (long)l);
                                Object[] objectArray33 = new Object[1];
                                objectArray33[0] = l15;
                                Object[] objectArray34 = new Object[2];
                                objectArray34[1] = 1m.d("q", (Object)objectArray33, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3929)), (long)l);
                                objectArray34[0] = l7;
                                byArrayArray2[1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 464)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3928)) ^ l))] = (byte[])1m.d("q", (Object)objectArray34, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3930)), (long)l);
                                Object[] objectArray35 = new Object[2];
                                objectArray35[1] = string2;
                                objectArray35[0] = l7;
                                byArrayArray2[1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 465)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3931)) ^ l))] = (byte[])1m.d("q", (Object)objectArray35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3932)), (long)l);
                                Object[] objectArray36 = new Object[2];
                                objectArray36[1] = string4;
                                objectArray36[0] = l7;
                                byArrayArray2[1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 466)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3933)) ^ l))] = (byte[])1m.d("q", (Object)objectArray36, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3934)), (long)l);
                                byArray = new byte[1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 467)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3935)) ^ l))];
                                1m.d("\u00f9", (Object)1m.d("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3936)), (long)l), (Object)byArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3937)), (long)l);
                                Object object4 = new byte[]{};
                                for (Object object32 : byArrayArray2) {
                                    if (nArray == null) {
                                        object2 = object32;
                                        Object[] objectArray37 = new Object[2];
                                        objectArray37[1] = l3;
                                        objectArray37[0] = new byte[][]{object4, object2};
                                        object4 = 1m.d("q", (Object)objectArray37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3938)), (long)l);
                                        if (nArray == null) continue;
                                    }
                                    break block8;
                                }
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3939)) <= l) break block9;
                                object32 = 1m.d("q", (Object)new Object[]{object4}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3940)), (long)l);
                            }
                            byte[] byArray2 = object32;
                            Object object4 = 1m.d("\u00f9", (Object)1m.d("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3941)), (long)l), (int)byArrayArray2.length, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3942)), (long)l);
                            Object[] objectArray38 = new Object[2];
                            objectArray38[1] = l3;
                            objectArray38[0] = new byte[][]{byArray, byArray2, byArrayArray2[object4]};
                            callSite = 1m.d("q", (Object)new Object[]{1m.d("q", (Object)objectArray38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3943)), (long)l)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3944)), (long)l);
                            object2 = new byte[4 + byArrayArray2.length][];
                            Object[] objectArray39 = new Object[2];
                            objectArray39[1] = 1m.d("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3945)), (long)l);
                            objectArray39[0] = l6;
                            object2[0] = (byte)1m.d("q", (Object)objectArray39, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3946)), (long)l);
                            Object[] objectArray40 = new Object[2];
                            objectArray40[1] = byArray;
                            objectArray40[0] = l9;
                            object2[1] = (byte)1m.d("q", (Object)objectArray40, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3947)), (long)l);
                            object2[2] = (byte)new byte[]{(byte)byArrayArray2.length};
                            for (int callSite2 = 0; callSite2 < byArrayArray2.length; ++callSite2) {
                                try {
                                    object = object2;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3948)) <= l) break block10;
                                    n4 = 3 + callSite2;
                                    byArrayArray = byArrayArray2;
                                    if (nArray != null) break block11;
                                    Object[] objectArray41 = new Object[2];
                                    objectArray41[1] = byArrayArray[callSite2];
                                    objectArray41[0] = l9;
                                    object[n4] = (byte)1m.d("q", (Object)objectArray41, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3949)), (long)l);
                                    if (nArray == null) continue;
                                }
                                catch (Throwable throwable) {
                                    throw 1m.a(throwable);
                                }
                                if (l < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3950))) {
                                    break;
                                }
                                break block12;
                            }
                            Object object5 = object2;
                            n4 = 3;
                            byArrayArray = byArrayArray2;
                        }
                        Object[] objectArray42 = new Object[2];
                        objectArray42[1] = callSite;
                        objectArray42[0] = l9;
                        object5[n4 + byArrayArray.length] = (byte)1m.d("q", (Object)objectArray42, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3951)), (long)l);
                    }
                    Object[] objectArray43 = new Object[3];
                    objectArray43[2] = object2;
                    objectArray43[1] = (int)1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 468)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3952)) ^ l));
                    object = objectArray43;
                    objectArray43[0] = l14;
                }
                CallSite callSite = 1m.d("q", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3953)), (long)l);
                Object[] objectArray44 = new Object[2];
                objectArray44[1] = l17;
                objectArray44[0] = callSite;
                1m.d("\u00f9", (Object)1m.d("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3954)), (long)l), (Object)objectArray44, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3955)), (long)l);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static byte[] 7(Object[] objectArray) {
        Object object;
        CallSite callSite;
        long l;
        block8: {
            Object object2;
            block9: {
                block10: {
                    String string;
                    int[] nArray;
                    block6: {
                        String string2;
                        block7: {
                            string2 = (String)objectArray[1];
                            l = (Long)objectArray[0];
                            l = a ^ l;
                            nArray = 4H.2();
                            try {
                                string = string2;
                                if (nArray != null) break block6;
                                if (string != null) break block7;
                            }
                            catch (2Q q) {
                                throw 1m.a(q);
                            }
                            string2 =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3144);
                        }
                        string = string2;
                    }
                    callSite = 1m.d("\u00f9", string, (Object)1m.d("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3956)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3957)), (long)l);
                    try {
                        try {
                            object = callSite;
                            if (nArray != null) break block8;
                            object2 = ((CallSite)object).length;
                            if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3958))) break block9;
                            if (object2 > 1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 469)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3959)) ^ l))) break block10;
                        }
                        catch (2Q q) {
                            throw 1m.a(q);
                        }
                        return callSite;
                    }
                    catch (2Q q) {
                        throw 1m.a(q);
                    }
                }
                object2 = 1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 470)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3960)) ^ l));
            }
            object = new byte[object2];
        }
        CallSite callSite2 = object;
        1m.d("q", (Object)callSite, (int)0, (Object)callSite2, (int)0, (int)1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 471)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3961)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3962)), (long)l);
        return callSite2;
    }

    private static String 7(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = a ^ l;
        int[] nArray = 4H.2();
        try {
            Object object;
            block4: {
                CallSite callSite;
                block5: {
                    callSite = 1m.d("q", (String)objectArray[0], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3963)), (long)l);
                    try {
                        object = callSite;
                        if (nArray != null) break block4;
                        if (object != null) break block5;
                    }
                    catch (Throwable throwable) {
                        throw 1m.a(throwable);
                    }
                    object =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3145);
                    break block4;
                }
                object = callSite;
            }
            return object;
        }
        catch (Throwable throwable) {
            return  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3146);
        }
    }

    /*
     * Loose catch block
     */
    private static String 4(Object[] objectArray) {
        long l;
        long l2;
        block9: {
            l2 = (Long)objectArray[0];
            l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3964))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3965));
            int[] nArray = 4H.2();
            try {
                CallSite callSite;
                block10: {
                    CallSite callSite2;
                    block8: {
                        callSite2 = 1m.d("q", (Object)1m.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 472)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3966)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3967)), (long)l2);
                        try {
                            callSite = callSite2;
                            if (nArray != null) break block8;
                            if (callSite == null) break block9;
                        }
                        catch (Throwable throwable) {
                            throw 1m.a(throwable);
                        }
                        callSite = callSite2;
                    }
                    if (nArray != null) break block10;
                    try {
                        block11: {
                            if (1m.d("\u00f9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3968)), (long)l2) != false) break block9;
                            break block11;
                            catch (Throwable throwable) {
                                throw 1m.a(throwable);
                            }
                        }
                        callSite = callSite2;
                    }
                    catch (Throwable throwable) {
                        throw 1m.a(throwable);
                    }
                }
                return callSite;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = 1m.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 473)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3969)) ^ l2));
        return 1m.d("q", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3970)), (long)l2);
    }

    /*
     * Loose catch block
     */
    private static long 8(Object[] objectArray) {
        block7: {
            int n = (Integer)objectArray[1];
            int n2 = (Integer)objectArray[0];
            int n3 = (Integer)objectArray[2];
            long l = ((long)n2 << 32 | (long)n << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ a;
            int[] nArray = 4H.2();
            try {
                CallSite callSite;
                block6: {
                    CallSite callSite2 = 1m.d("q", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3971)), (long)l);
                    callSite = callSite2;
                    if (nArray != null) break block6;
                    try {
                        block8: {
                            if (!(callSite instanceof OperatingSystemMXBean)) break block7;
                            break block8;
                            catch (Throwable throwable) {
                                throw 1m.a(throwable);
                            }
                        }
                        callSite = callSite2;
                    }
                    catch (Throwable throwable) {
                        throw 1m.a(throwable);
                    }
                }
                OperatingSystemMXBean operatingSystemMXBean = (OperatingSystemMXBean)((Object)callSite);
                return (long)1m.d("\u00f9", (Object)operatingSystemMXBean, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3972)), (long)l);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return 0L;
    }

    private static String 1(Object[] objectArray) {
        long l;
        long l2;
        block4: {
            long l3;
            Object object;
            block5: {
                long l4;
                block6: {
                    l2 = (Long)objectArray[1];
                    l4 = (Long)objectArray[0];
                    l2 = a ^ l2;
                    int[] nArray = 4H.2();
                    try {
                        try {
                            l = l4;
                            if (nArray != null) break block4;
                            object = 0L;
                            if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3973))) break block5;
                            if (l > object) break block6;
                        }
                        catch (2Q q) {
                            throw 1m.a(q);
                        }
                        return  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3147);
                    }
                    catch (2Q q) {
                        throw 1m.a(q);
                    }
                }
                l3 = l4 * 1m.c("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 474)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3974)) ^ l2));
                object = 1m.c("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 475)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3975)) ^ l2));
            }
            l = l3 / object;
        }
        long l5 = l;
        return 1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)new StringBuilder(), (long)(l5 / 1m.c("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 476)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3976)) ^ l2))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3977)), (long)l2), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3148)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3978)), (long)l2), (long)(l5 % 1m.c("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 477)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3979)) ^ l2))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3980)), (long)l2), (Object)1m.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 478)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3981)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3982)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3983)), (long)l2);
    }

    private static String 8(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = a ^ l;
        int[] nArray = 4H.2();
        try {
            Object object;
            block4: {
                CallSite callSite;
                block5: {
                    callSite = 1m.d("q", (int)((Integer)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3984)), (long)l);
                    try {
                        object = callSite;
                        if (nArray != null) break block4;
                        if (object != null) break block5;
                    }
                    catch (Throwable throwable) {
                        throw 1m.a(throwable);
                    }
                    object =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3149);
                    break block4;
                }
                object = callSite;
            }
            return object;
        }
        catch (Throwable throwable) {
            return  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3150);
        }
    }

    /*
     * Loose catch block
     */
    private static String 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3985))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3986));
        int[] nArray = 4H.2();
        try {
            Object object;
            block12: {
                StringBuilder stringBuilder;
                block11: {
                    List list;
                    block10: {
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l2;
                        CallSite callSite = 1m.d("q", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3987)), (long)l);
                        CallSite callSite2 = 1m.d("q", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3988)), (long)l);
                        CallSite callSite3 = 1m.d("\u00f9", callSite2.getClass(), (Object)1m.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 479)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3989)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3990)), (long)l);
                        1m.d("\u00f9", (Object)callSite, (Object)callSite3, (long)1m.c("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 480)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3991)) ^ l)), (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3992)), (long)l);
                        CallSite callSite4 = 1m.d("\u00f9", (Object)callSite3, (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3993)), (long)l);
                        CallSite callSite5 = 1m.d("\u00f9", callSite4.getClass(), (Object)1m.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 481)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3994)) ^ l)), (Object)new Class[0], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3995)), (long)l);
                        1m.d("\u00f9", (Object)callSite, (Object)callSite5, (long)1m.c("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 482)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3996)) ^ l)), (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3997)), (long)l);
                        List list2 = (List)((Object)1m.d("\u00f9", (Object)callSite5, (Object)callSite4, (Object)new Object[0], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3998)), (long)l));
                        stringBuilder = new StringBuilder();
                        try {
                            list = list2;
                            if (nArray != null) break block10;
                            if (list == null) break block11;
                        }
                        catch (Throwable throwable) {
                            throw 1m.a(throwable);
                        }
                        list = list2;
                    }
                    CallSite callSite = 1m.d("\u00f9", (Object)list, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 3999)), (long)l);
                    while (1m.d("\u00f9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4000)), (long)l) != false) {
                        int[] nArray2;
                        block13: {
                            block14: {
                                Object object2;
                                Object object3;
                                block15: {
                                    object = (String)((Object)1m.d("\u00f9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4001)), (long)l));
                                    if (nArray != null) break block12;
                                    object3 = object;
                                    nArray2 = nArray;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4002)) <= l) break block13;
                                    if (nArray2 != null) break block14;
                                    try {
                                        block16: {
                                            object2 = stringBuilder;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4003)) <= l) break block14;
                                            if (1m.d("\u00f9", (Object)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4004)), (long)l) <= 0) break block15;
                                            break block16;
                                            catch (Throwable throwable) {
                                                throw 1m.a(throwable);
                                            }
                                        }
                                        1m.d("\u00f9", (Object)stringBuilder, (char)1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 483)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4005)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4006)), (long)l);
                                    }
                                    catch (Throwable throwable) {
                                        throw 1m.a(throwable);
                                    }
                                }
                                object2 = 1m.d("\u00f9", (Object)stringBuilder, (Object)object3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4007)), (long)l);
                            }
                            nArray2 = nArray;
                        }
                        if (nArray2 == null) continue;
                    }
                }
                object = 1m.d("\u00f9", (Object)stringBuilder, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4008)), (long)l);
                if (l <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4009))) {
                    // empty if block
                }
            }
            return object;
        }
        catch (Throwable throwable) {
            return  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3151);
        }
    }

    private static Unsafe 0(Object[] objectArray) throws Exception {
        long l = (Long)objectArray[0];
        l = a ^ l;
        CallSite callSite = 1m.d("\u00f9", Unsafe.class, (Object)1m.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 484)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4010)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4011)), (long)l);
        1m.d("\u00f9", (Object)callSite, (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4012)), (long)l);
        return (Unsafe)((Object)1m.d("\u00f9", (Object)callSite, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4013)), (long)l));
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static String 6(Object[] var0) {
        var1_1 = (Long)var0[0];
        var1_1 = 1m.a ^ var1_1;
        var3_2 = 4H.2();
        try {
            var4_3 = new StringBuilder();
            var5_5 = 0;
            var6_6 = 1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("q", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4014)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4015)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4016)), (long)var1_1);
            block12: while (1m.d("\u00f9", (Object)var6_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4017)), (long)var1_1) != false) {
                v0 = 1m.d("\u00f9", (Object)var6_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4018)), (long)var1_1);
                do {
                    block16: {
                        block17: {
                            block15: {
                                block19: {
                                    block18: {
                                        var7_7 = (ModContainer)v0;
                                        v1 /* !! */  = var5_5++;
                                        if (var1_1 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4019)) || var3_2 != null) break block15;
                                        if (v1 /* !! */  < 1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 485)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4020)) ^ var1_1))) ** GOTO lbl31
                                        break block18;
                                        catch (Throwable v2) {
                                            throw 1m.a(v2);
                                        }
                                    }
                                    v0 = var4_3;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4021)) <= var1_1) break block12;
                                    1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)v0, (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3152)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4022)), (long)var1_1), (int)(1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("q", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4023)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4024)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4025)), (long)var1_1) - 1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 486)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4026)) ^ var1_1))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4027)), (long)var1_1), (Object)1m.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 487)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4028)) ^ var1_1)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4029)), (long)var1_1);
                                    if (var3_2 == null) break block16;
                                    break block19;
                                    catch (Throwable v3) {
                                        throw 1m.a(v3);
                                    }
                                }
                                try {
                                    block20: {
                                        v4 = var4_3;
                                        if (var3_2 != null) break block17;
                                        break block20;
                                        catch (Throwable v5) {
                                            throw 1m.a(v5);
                                        }
                                    }
                                    v1 /* !! */  = (int)1m.d("\u00f9", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4030)), (long)var1_1);
                                }
                                catch (Throwable v6) {
                                    throw 1m.a(v6);
                                }
                            }
                            try {
                                if (v1 /* !! */  > 0) {
                                    1m.d("\u00f9", (Object)var4_3, (Object)1m.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 488)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4031)) ^ var1_1)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4032)), (long)var1_1);
                                }
                            }
                            catch (Throwable v7) {
                                throw 1m.a(v7);
                            }
                            v4 = 1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)var4_3, (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)var7_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4033)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4034)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4035)), (long)var1_1), (char)1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 489)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4036)) ^ var1_1)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4037)), (long)var1_1), (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)var7_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4038)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4039)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4040)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4041)), (long)var1_1);
                        }
                        if (var3_2 == null) continue block12;
                    }
                    v0 = var4_3;
                } while (var1_1 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4042)));
            }
            return 1m.d("\u00f9", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4043)), (long)var1_1);
        }
        catch (Throwable var4_4) {
            return  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3153);
        }
    }

    /*
     * Loose catch block
     */
    private static byte[] 2(Object[] objectArray) {
        block13: {
            long l = (Long)objectArray[0];
            long l2 = l = a ^ l;
            long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4044))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4045));
            long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4046))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4047));
            int[] nArray = 4H.2();
            try {
                Object object;
                block17: {
                    CallSite callSite;
                    block15: {
                        CallSite callSite2;
                        block16: {
                            CallSite callSite3;
                            block14: {
                                block12: {
                                    try {
                                        callSite3 = 1m.d("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4048)), (long)l);
                                        if (nArray != null) break block12;
                                        if (callSite3 == null) break block13;
                                    }
                                    catch (Throwable throwable) {
                                        throw 1m.a(throwable);
                                    }
                                    callSite3 = 1m.d("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4049)), (long)l);
                                }
                                if (nArray != null) break block14;
                                try {
                                    block18: {
                                        if (1m.d("\u00f1", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4050)), (long)l) == null) break block13;
                                        break block18;
                                        catch (Throwable throwable) {
                                            throw 1m.a(throwable);
                                        }
                                    }
                                    callSite3 = 1m.d("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4051)), (long)l);
                                }
                                catch (Throwable throwable) {
                                    throw 1m.a(throwable);
                                }
                            }
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = false;
                            objectArray2[0] = l4;
                            callSite2 = 1m.d("\u00f9", (Object)1m.d("\u00f1", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4052)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4053)), (long)l);
                            callSite = callSite2;
                            if (nArray != null) break block15;
                            try {
                                block19: {
                                    if (callSite != null) break block16;
                                    break block19;
                                    catch (Throwable throwable) {
                                        throw 1m.a(throwable);
                                    }
                                }
                                object = new byte[]{};
                                break block17;
                            }
                            catch (Throwable throwable) {
                                throw 1m.a(throwable);
                            }
                        }
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = callSite2;
                        objectArray3[0] = l3;
                        callSite = 1m.d("q", (Object)new Object[]{1m.d("\u00f9", (Object)1m.d("q", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4054)), (long)l), (Object)1m.d("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4055)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4056)), (long)l)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4057)), (long)l);
                    }
                    object = 1m.d("q", (Object)new Object[]{callSite}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4058)), (long)l);
                }
                return object;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return new byte[0];
    }

    /*
     * Loose catch block
     */
    private static String 2(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        int[] nArray = 4H.2();
        try {
            CallSite callSite;
            StringBuilder stringBuilder = new StringBuilder();
            int n = 0;
            CallSite callSite2 = 1m.d("\u00f9", (Object)1m.d("q", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4059)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4060)), (long)l);
            block10: while (1m.d("\u00f9", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4061)), (long)l) != false) {
                callSite = 1m.d("\u00f9", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4062)), (long)l);
                do {
                    block15: {
                        block16: {
                            Object object;
                            Object object2;
                            VirtualMachineDescriptor virtualMachineDescriptor;
                            block13: {
                                block14: {
                                    virtualMachineDescriptor = (VirtualMachineDescriptor)((Object)callSite);
                                    object2 = n++;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4063)) < l || nArray != null) break block13;
                                    try {
                                        if (object2 < 1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 490)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4064)) ^ l))) break block14;
                                        break block15;
                                        catch (Throwable throwable) {
                                            throw 1m.a(throwable);
                                        }
                                    }
                                    catch (Throwable throwable) {
                                        throw 1m.a(throwable);
                                    }
                                }
                                try {
                                    object = stringBuilder;
                                    if (nArray != null) break block16;
                                    object2 = 1m.d("\u00f9", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4065)), (long)l);
                                }
                                catch (Throwable throwable) {
                                    throw 1m.a(throwable);
                                }
                            }
                            try {
                                if (object2 > 0) {
                                    1m.d("\u00f9", (Object)stringBuilder, (Object)1m.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 491)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4066)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4067)), (long)l);
                                }
                            }
                            catch (Throwable throwable) {
                                throw 1m.a(throwable);
                            }
                            object = 1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)stringBuilder, (Object)1m.d("\u00f9", (Object)virtualMachineDescriptor, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4068)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4069)), (long)l), (char)1m.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 492)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4070)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4071)), (long)l), (Object)1m.d("\u00f9", (Object)virtualMachineDescriptor, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4072)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4073)), (long)l);
                        }
                        if (nArray == null) continue block10;
                    }
                    callSite = 1m.d("\u00f9", (Object)stringBuilder, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4074)), (long)l);
                } while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4075)) <= l);
            }
            return callSite;
        }
        catch (Throwable throwable) {
            return  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3154);
        }
    }

    /*
     * Loose catch block
     */
    private static String 9(Object[] objectArray) {
        block9: {
            long l = (Long)objectArray[0];
            l = a ^ l;
            int[] nArray = 4H.2();
            try {
                CallSite callSite;
                block10: {
                    CallSite callSite2;
                    block8: {
                        callSite2 = 1m.d("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4076)), (long)l);
                        try {
                            callSite = callSite2;
                            if (nArray != null) break block8;
                            if (callSite == null) break block9;
                        }
                        catch (Throwable throwable) {
                            throw 1m.a(throwable);
                        }
                        callSite = callSite2;
                    }
                    if (nArray != null) break block10;
                    try {
                        block11: {
                            if (1m.d("\u00f9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4077)), (long)l) == null) break block9;
                            break block11;
                            catch (Throwable throwable) {
                                throw 1m.a(throwable);
                            }
                        }
                        callSite = callSite2;
                    }
                    catch (Throwable throwable) {
                        throw 1m.a(throwable);
                    }
                }
                return 1m.d("\u00f9", (Object)1m.d("\u00f9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4078)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4079)), (long)l);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3155);
    }

    private static void 9(String string, String string2, String string3, long l, String string4, String string5) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4080))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4081));
        Object[] objectArray = new Object[6];
        objectArray[5] = l2;
        objectArray[4] = string5;
        objectArray[3] = string4;
        objectArray[2] = string3;
        objectArray[1] = string2;
        objectArray[0] = string;
        1m.d("q", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4082)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block31: {
            block30: {
                block29: {
                    block28: {
                        block27: {
                            block26: {
                                1m.a = dev.krypton.d.a(-1683713265825648337L, 6242954432205066933L, MethodHandles.lookup().lookupClass()).a(16703836725225L);
                                1m.k = new Object[167];
                                1m.l = new String[167];
                                1m.a();
                                1m.d = new HashMap<K, V>(13);
                                var22 = 1m.a ^ 140072510990656L;
                                var24_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                v0 = SecretKeyFactory.getInstance("DES");
                                v1 = new byte[8];
                                v2 = v1;
                                v1[0] = (byte)(var22 >>> 56);
                                for (var25_2 = 1; var25_2 < 8; ++var25_2) {
                                    v2 = v2;
                                    v2[var25_2] = (byte)(var22 << var25_2 * 8 >>> 56);
                                }
                                var24_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                                var31_3 = new String[18];
                                var29_4 = 0;
                                var28_5 = "\u00d6\u0005r\tx\u00bd\u00d5h\u00eb61\\p\u00e4\u00ac\u0099\u00b7\u00cf\u00b1^\u00a1T[\u00af\u00ce\u00a2\u001e\u00f9\u00eeG\u0083\u00e3G\u00bet_%\u00ec\f\u00ccQ\u00c1\u00af\u0016!8\u00f70,c\u00ff\u001d\u00b2\u001a\u0093\u00f8\u0010\u0001\u001c\u008c\u0010@\u00cfr^v^_B\u0003\u00f0\u0090S \u00890\"i\u0086Vmp\u009c\u00c5f\rr\u000f\\\u0013\u008e\u00c5\u0085u\u0004j\u00c20T\u00eaq\u00cd\u00b0G\u00fd_ \u0000[\u00e9\u00bf\u00c4_\u00f9D\u00b5\u009d\u00b0\u00faT\u00f88\u00d3Z\u0088\u00e6\u00f8\u00fdUI\u009a6 \u0007\u00bc\u0092`\u00dc\u00c0\u0010\u00c508\u00e2\u00db4\u0002v\u00a1M\u00d7)\u00a1u\u00e2\u0095\u0010Y\u00ce8\u001a\u008d\u00a1\u00feR\u00c2\u00ea\u00e2\u00028(\u00ca\u0093\u0010\u0089\u00e2\u0090K\u00fd\u009f\u0099\u00f5#\u00f0Hh\u00f40\u00b8\u0082 F\u0097\u00d1\u00924\u00c9\u000bv\u00b07\u00e6\u00fd\u001e\u00d3\u00af\u008f\u0098\u00df{\u0083J\"=^f\u0093N\u0017\u00d0\u0092\u00dd\u00c6\u0010g\u001e\u00a5BR\u00b7'\u00aa\u001a\u00bb\u0097s\u0092\u00feA\u0001\u0010\u0013IK\u0002\u00faB1\u00e2\u000f\u009d\u00a4\u00cf\u0090\u00ae\u00de\u00b1\u0018\u0012\u009e\u0084\u00fd\u00cd\u0091<|\b\u00d0B_\u00ef<\u00efj6\u00c3\u00d38n>\u0089\u00878c\u00ab-\u00f9Su{\u0015 8\u0096]S\u00aa\u00822\u00b4p\u008cet\u00d2P\u00b5\u0004\u0086\u00ff\n\u00ceKj\u009c\u00c7E\u0093%\u0083T%e\u0088\u00bd\u0097\u0093\u00f8\u0002Y\u00f3$\u00cb\u00c3\u00b4\u00d7\u00e2\u00c65(\u00dc\u00a1\u00c9y\u00d0\u008c\u007fn4z\u00e1{\u00043\tR\u00a9\u009c\u00c0M\u000b\u00ff\u00d8$\u0093!\u0007E\u0088\u00a9\u008e\u00d7\b?\u0097\u00e1\u0015\u00eb\u001d\u0080\u0018\u00d9\u00e8\u0001\u00e7\u00d1\u00d8=K\u00f2|\u00e3\n\u0098\u007f\u00da\u00fa\u00b0\u00df\u00cb\u001fQAg\u00dc\u0010\u0016u9\u0081\u0016\u00a9\u00b2\u00cc\u0089\u0094a\u009f\u00f9V\u00fe\u00cc\u0010\u000bF\u001eW\u0098\u008c\u00ffV\u0005\u00af\u00f8\u001d\u009b]\u0000\u0080";
                                var30_6 = "\u00d6\u0005r\tx\u00bd\u00d5h\u00eb61\\p\u00e4\u00ac\u0099\u00b7\u00cf\u00b1^\u00a1T[\u00af\u00ce\u00a2\u001e\u00f9\u00eeG\u0083\u00e3G\u00bet_%\u00ec\f\u00ccQ\u00c1\u00af\u0016!8\u00f70,c\u00ff\u001d\u00b2\u001a\u0093\u00f8\u0010\u0001\u001c\u008c\u0010@\u00cfr^v^_B\u0003\u00f0\u0090S \u00890\"i\u0086Vmp\u009c\u00c5f\rr\u000f\\\u0013\u008e\u00c5\u0085u\u0004j\u00c20T\u00eaq\u00cd\u00b0G\u00fd_ \u0000[\u00e9\u00bf\u00c4_\u00f9D\u00b5\u009d\u00b0\u00faT\u00f88\u00d3Z\u0088\u00e6\u00f8\u00fdUI\u009a6 \u0007\u00bc\u0092`\u00dc\u00c0\u0010\u00c508\u00e2\u00db4\u0002v\u00a1M\u00d7)\u00a1u\u00e2\u0095\u0010Y\u00ce8\u001a\u008d\u00a1\u00feR\u00c2\u00ea\u00e2\u00028(\u00ca\u0093\u0010\u0089\u00e2\u0090K\u00fd\u009f\u0099\u00f5#\u00f0Hh\u00f40\u00b8\u0082 F\u0097\u00d1\u00924\u00c9\u000bv\u00b07\u00e6\u00fd\u001e\u00d3\u00af\u008f\u0098\u00df{\u0083J\"=^f\u0093N\u0017\u00d0\u0092\u00dd\u00c6\u0010g\u001e\u00a5BR\u00b7'\u00aa\u001a\u00bb\u0097s\u0092\u00feA\u0001\u0010\u0013IK\u0002\u00faB1\u00e2\u000f\u009d\u00a4\u00cf\u0090\u00ae\u00de\u00b1\u0018\u0012\u009e\u0084\u00fd\u00cd\u0091<|\b\u00d0B_\u00ef<\u00efj6\u00c3\u00d38n>\u0089\u00878c\u00ab-\u00f9Su{\u0015 8\u0096]S\u00aa\u00822\u00b4p\u008cet\u00d2P\u00b5\u0004\u0086\u00ff\n\u00ceKj\u009c\u00c7E\u0093%\u0083T%e\u0088\u00bd\u0097\u0093\u00f8\u0002Y\u00f3$\u00cb\u00c3\u00b4\u00d7\u00e2\u00c65(\u00dc\u00a1\u00c9y\u00d0\u008c\u007fn4z\u00e1{\u00043\tR\u00a9\u009c\u00c0M\u000b\u00ff\u00d8$\u0093!\u0007E\u0088\u00a9\u008e\u00d7\b?\u0097\u00e1\u0015\u00eb\u001d\u0080\u0018\u00d9\u00e8\u0001\u00e7\u00d1\u00d8=K\u00f2|\u00e3\n\u0098\u007f\u00da\u00fa\u00b0\u00df\u00cb\u001fQAg\u00dc\u0010\u0016u9\u0081\u0016\u00a9\u00b2\u00cc\u0089\u0094a\u009f\u00f9V\u00fe\u00cc\u0010\u000bF\u001eW\u0098\u008c\u00ffV\u0005\u00af\u00f8\u001d\u009b]\u0000\u0080".length();
                                var27_7 = 56;
                                var26_8 = -1;
lbl23:
                                // 2 sources

                                while (true) {
                                    v3 = ++var26_8;
                                    v4 = var28_5.substring(v3, v3 + var27_7);
                                    v5 = -1;
                                    break block26;
                                    break;
                                }
lbl28:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = 1m.a(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    var28_5 = "8\u009b3\u009d\u0011\u008a4pQ\u00c6\u00f2=\u0013\u00c3\u00d9Y\u0010\u00adI\u00f2\u00bf\b\u0091!iRN>\u008b\u0011\u00d1\u00b3\u00fc";
                                    var30_6 = "8\u009b3\u009d\u0011\u008a4pQ\u00c6\u00f2=\u0013\u00c3\u00d9Y\u0010\u00adI\u00f2\u00bf\b\u0091!iRN>\u008b\u0011\u00d1\u00b3\u00fc".length();
                                    var27_7 = 16;
                                    var26_8 = -1;
lbl37:
                                    // 2 sources

                                    while (true) {
                                        v6 = ++var26_8;
                                        v4 = var28_5.substring(v6, v6 + var27_7);
                                        v5 = 0;
                                        break block26;
                                        break;
                                    }
                                    break;
                                }
lbl42:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = 1m.a(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    break block27;
                                    break;
                                }
                            }
                            var32_9 = var24_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                        1m.b = var31_3;
                        1m.c = new String[18];
                        1m.g = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                        v7 = SecretKeyFactory.getInstance("DES");
                        v8 = new byte[8];
                        v9 = v8;
                        v8[0] = (byte)(var22 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            v9 = v9;
                            v9[var12_11] = (byte)(var22 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                        var17_12 = new long[29];
                        var14_13 = 0;
                        var15_14 = "\u0095c\u00b7;\u00c5\u00f8\u00d0PyD\u0004\u00f6\u00c86j\u00e0\u00f9\u00fc\u00bd?\u00a0\u00c3w\u0092g\u001b\u00a9Q\u00f6\u0013\u00bb\u00e2\u00bb\u0090\u009f,\u00f8\u00e9\u0000M#\u00f1\u008a\u00fb\u0005\u00bf\f\u00c4f\u00c0\u00e5\u00be2\u00b1?S%E\u00d8\u00e7}\r\u00e7\u00e8]\u00cb\u00a1i\u001fn\u0007=\u00b1\u008bG\u00c2\u0015\u008a\u00e3\u00e9\u00cf\u00c6 \u00ca\u00b6P\u0015\u00c7(L\u00c07\u00a6D\u0017\u00a5\u00b1\u00a1s'H\u00af\u00ae\u0000\u001f\u00b2V\u001dY\u00e1\u00ba/\u0012tH(\u00a9\u00b7\u0018\u00fb\u001e\u00aa\u0098^\u0080\u00b2C+G\bz\u009e\u00d5\u00b3\n\u00fc\u00161I\u000f7\u0097\u008fg\u000e\u0084\u0003\u00a7P\u0019\u00ffR&M\u00c37\u00ee\"3\u001b[#A\r!\u00a50\u00e7\u00e8s\u0083b:m\u00b2\u00b4\u0003\r\u00d9\u00de\u00c3$\u00c9V\u00af\u008a\u00fd\u00ca<\u00df_\u00dcj\u00af\u00da\u0090\u00af\u00ccoB\u00b5\u00e1\u0093\u0004\u0089\u0097\u00a9~\u00c7\u00884T\u00cf\u001c\u009f&";
                        var16_15 = "\u0095c\u00b7;\u00c5\u00f8\u00d0PyD\u0004\u00f6\u00c86j\u00e0\u00f9\u00fc\u00bd?\u00a0\u00c3w\u0092g\u001b\u00a9Q\u00f6\u0013\u00bb\u00e2\u00bb\u0090\u009f,\u00f8\u00e9\u0000M#\u00f1\u008a\u00fb\u0005\u00bf\f\u00c4f\u00c0\u00e5\u00be2\u00b1?S%E\u00d8\u00e7}\r\u00e7\u00e8]\u00cb\u00a1i\u001fn\u0007=\u00b1\u008bG\u00c2\u0015\u008a\u00e3\u00e9\u00cf\u00c6 \u00ca\u00b6P\u0015\u00c7(L\u00c07\u00a6D\u0017\u00a5\u00b1\u00a1s'H\u00af\u00ae\u0000\u001f\u00b2V\u001dY\u00e1\u00ba/\u0012tH(\u00a9\u00b7\u0018\u00fb\u001e\u00aa\u0098^\u0080\u00b2C+G\bz\u009e\u00d5\u00b3\n\u00fc\u00161I\u000f7\u0097\u008fg\u000e\u0084\u0003\u00a7P\u0019\u00ffR&M\u00c37\u00ee\"3\u001b[#A\r!\u00a50\u00e7\u00e8s\u0083b:m\u00b2\u00b4\u0003\r\u00d9\u00de\u00c3$\u00c9V\u00af\u008a\u00fd\u00ca<\u00df_\u00dcj\u00af\u00da\u0090\u00af\u00ccoB\u00b5\u00e1\u0093\u0004\u0089\u0097\u00a9~\u00c7\u00884T\u00cf\u001c\u009f&".length();
                        var13_16 = 0;
                        while (true) {
                            var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                            v10 = var17_12;
                            v11 = var14_13++;
                            v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[2] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                            v13 = -1;
                            break block28;
                            break;
                        }
lbl81:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            var15_14 = "I\u00d3|.~\u000b)j\u00b0\u009b)!\u00ff=P\u00db";
                            var16_15 = "I\u00d3|.~\u000b)j\u00b0\u009b)!\u00ff=P\u00db".length();
                            var13_16 = 0;
                            while (true) {
                                var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                                v10 = var17_12;
                                v11 = var14_13++;
                                v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[2] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                                v13 = 0;
                                break block28;
                                break;
                            }
                            break;
                        }
lbl94:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            break block29;
                            break;
                        }
                    }
                    var19_18 = v12;
                    var21_19 = var11_10.doFinal(new byte[]{(byte)(var19_18 >>> 56), (byte)(var19_18 >>> 48), (byte)(var19_18 >>> 40), (byte)(var19_18 >>> 32), (byte)(var19_18 >>> 24), (byte)(var19_18 >>> 16), (byte)(var19_18 >>> 8), (byte)var19_18});
                    v14 = ((long)var21_19[0] & 255L) << 56 | ((long)var21_19[1] & 255L) << 48 | ((long)var21_19[2] & 255L) << 40 | ((long)var21_19[3] & 255L) << 32 | ((long)var21_19[4] & 255L) << 24 | ((long)var21_19[5] & 255L) << 16 | ((long)var21_19[6] & 255L) << 8 | (long)var21_19[7] & 255L;
                    switch (v13) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl107:
                        // 1 sources

                        ** continue;
                    }
                }
                1m.e = var17_12;
                1m.f = new Integer[29];
                1m.1 = (int)1m.b("r", (int)1699, (long)(var22 ^ 7457556657173286565L));
                1m.j = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v15 = SecretKeyFactory.getInstance("DES");
                v16 = new byte[8];
                v17 = v16;
                v16[0] = (byte)(var22 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v17 = v17;
                    v17[var1_21] = (byte)(var22 << var1_21 * 8 >>> 56);
                }
                var0_20.init(2, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[5];
                var3_23 = 0;
                var4_24 = "U\u00fc\u0091\u00ad\u00d5\u00b0\u0007{-\u00e8\u00ef\u0080J\u00df\u00ecA\u00f0O\u0081j\u0081\u00far\u00be";
                var5_25 = "U\u00fc\u0091\u00ad\u00d5\u00b0\u0007{-\u00e8\u00ef\u0080J\u00df\u00ecA\u00f0O\u0081j\u0081\u00far\u00be".length();
                var2_26 = 0;
                while (true) {
                    var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
                    v18 = var6_22;
                    v19 = var3_23++;
                    v20 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[2] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
                    v21 = -1;
                    break block30;
                    break;
                }
lbl135:
                // 1 sources

                while (true) {
                    v18[v19] = v22;
                    if (var2_26 < var5_25) ** continue;
                    var4_24 = "\u00aa\u009a%!\u00b2\u00d3\u00c3\u00a0\u009e o\u00c0\u00d3\u00f1\b\u00f4";
                    var5_25 = "\u00aa\u009a%!\u00b2\u00d3\u00c3\u00a0\u009e o\u00c0\u00d3\u00f1\b\u00f4".length();
                    var2_26 = 0;
                    while (true) {
                        var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
                        v18 = var6_22;
                        v19 = var3_23++;
                        v20 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[2] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
                        v21 = 0;
                        break block30;
                        break;
                    }
                    break;
                }
lbl148:
                // 1 sources

                while (true) {
                    v18[v19] = v22;
                    if (var2_26 < var5_25) ** continue;
                    break block31;
                    break;
                }
            }
            var8_28 = v20;
            var10_29 = var0_20.doFinal(new byte[]{(byte)(var8_28 >>> 56), (byte)(var8_28 >>> 48), (byte)(var8_28 >>> 40), (byte)(var8_28 >>> 32), (byte)(var8_28 >>> 24), (byte)(var8_28 >>> 16), (byte)(var8_28 >>> 8), (byte)var8_28});
            v22 = ((long)var10_29[0] & 255L) << 56 | ((long)var10_29[1] & 255L) << 48 | ((long)var10_29[2] & 255L) << 40 | ((long)var10_29[3] & 255L) << 32 | ((long)var10_29[4] & 255L) << 24 | ((long)var10_29[5] & 255L) << 16 | ((long)var10_29[6] & 255L) << 8 | (long)var10_29[7] & 255L;
            switch (v21) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl161:
                // 1 sources

                ** continue;
            }
        }
        1m.h = var6_22;
        1m.i = new Long[5];
        1m.5 = new SecureRandom();
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 493)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4083))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 494));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3156)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3157)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3158), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3159));
            1m.c[n2] = 1m.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 1m.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3160)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3161)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3162)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4084))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 495));
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3163)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3164)), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3165), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 496))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 497))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 498))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 499));
            1m.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 1m.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3166)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3167)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3168)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4085))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1m.class, 500));
        if (i[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = h[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3169)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3170)), new IvParameterSpec(new byte[8])};
                    j.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3171), exception);
            }
            long l4 = ((long)byArray[0] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4086))) << 56 | ((long)byArray[1] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4087))) << 48 | ((long)byArray[2] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4088))) << 40 | ((long)byArray[3] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4089))) << 32 | ((long)byArray[4] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4090))) << 24 | ((long)byArray[5] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4091))) << 16 | ((long)byArray[6] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4092))) << 8 | (long)byArray[7] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4093));
            1m.i[n2] = l4;
        }
        return i[n2];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = 1m.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3172)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3173)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3174)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (1m.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 20;
            case 1 -> 59;
            case 2 -> 4;
            case 3 -> 50;
            case 4 -> 5;
            case 5 -> 17;
            case 6 -> 7;
            case 7 -> 46;
            case 8 -> 49;
            case 9 -> 27;
            case 10 -> 19;
            case 11 -> 15;
            case 12 -> 53;
            case 13 -> 1;
            case 14 -> 37;
            case 15 -> 16;
            case 16 -> 33;
            case 17 -> 43;
            case 18 -> 26;
            case 19 -> 52;
            case 20 -> 41;
            case 21 -> 24;
            case 22 -> 32;
            case 23 -> 6;
            case 24 -> 31;
            case 25 -> 34;
            case 26 -> 57;
            case 27 -> 42;
            case 28 -> 58;
            case 29 -> 54;
            case 30 -> 60;
            case 31 -> 0;
            case 32 -> 12;
            case 33 -> 45;
            case 34 -> 11;
            case 35 -> 10;
            case 36 -> 22;
            case 37 -> 47;
            case 38 -> 29;
            case 39 -> 23;
            case 40 -> 56;
            case 41 -> 8;
            case 42 -> 48;
            case 43 -> 63;
            case 44 -> 40;
            case 45 -> 2;
            case 46 -> 55;
            case 47 -> 35;
            case 48 -> 44;
            case 49 -> 14;
            case 50 -> 9;
            case 51 -> 38;
            case 52 -> 18;
            case 53 -> 3;
            case 54 -> 13;
            case 55 -> 36;
            case 56 -> 39;
            case 57 -> 28;
            case 58 -> 62;
            case 59 -> 25;
            case 60 -> 30;
            case 61 -> 51;
            case 62 -> 61;
            default -> 21;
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
        1m.l[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = k;
        k[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3175);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3176);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3177);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3178);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3179);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3180);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3181);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3182);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3183);
        objectArray[9] = Character.TYPE;
        1m.l[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3184);
        objectArray[10] = Boolean.TYPE;
        1m.l[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3185);
        objectArray[11] = Integer.TYPE;
        1m.l[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3186);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3187);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3188);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3189);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3190);
        objectArray[16] = Long.TYPE;
        1m.l[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3191);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3192);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3193);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3194);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3195);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3196);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3197);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3198);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3199);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3200);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3201);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3202);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3203);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3204);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3205);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3206);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3207);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3208);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3209);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3210);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3211);
        objectArray[37] = Void.TYPE;
        1m.l[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3212);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3213);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3214);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3215);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3216);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3217);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3218);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3219);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3220);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3221);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3222);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3223);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3224);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3225);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3226);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3227);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3228);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3229);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3230);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3231);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3232);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3233);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3234);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3235);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3236);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3237);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3238);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3239);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3240);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3241);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3242);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3243);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3244);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3245);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3246);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3247);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3248);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3249);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3250);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3251);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3252);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3253);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3254);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3255);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3256);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3257);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3258);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3259);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3260);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3261);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3262);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3263);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3264);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3265);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3266);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3267);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3268);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3269);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3270);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3271);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3272);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3273);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3274);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3275);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3276);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3277);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3278);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3279);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3280);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3281);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3282);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3283);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3284);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3285);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3286);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3287);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3288);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3289);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3290);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3291);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3292);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3293);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3294);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3295);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3296);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3297);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3298);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3299);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3300);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3301);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3302);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3303);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3304);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3305);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3306);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3307);
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3308);
        objectArray[134] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3309);
        objectArray[135] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3310);
        objectArray[136] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3311);
        objectArray[137] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3312);
        objectArray[138] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3313);
        objectArray[139] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3314);
        objectArray[140] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3315);
        objectArray[141] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3316);
        objectArray[142] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3317);
        objectArray[143] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3318);
        objectArray[144] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3319);
        objectArray[145] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3320);
        objectArray[146] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3321);
        objectArray[147] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3322);
        objectArray[148] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3323);
        objectArray[149] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3324);
        objectArray[150] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3325);
        objectArray[151] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3326);
        objectArray[152] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3327);
        objectArray[153] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3328);
        objectArray[154] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3329);
        objectArray[155] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3330);
        objectArray[156] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3331);
        objectArray[157] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3332);
        objectArray[158] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3333);
        objectArray[159] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3334);
        objectArray[160] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3335);
        objectArray[161] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3336);
        objectArray[162] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3337);
        objectArray[163] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3338);
        objectArray[164] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3339);
        objectArray[165] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3340);
        Object[] objectArray2 = objectArray;
        objectArray[166] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3341);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 1m.a(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                1m.k[n] = clazz = Class.forName(1m.l[n]);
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
        Field field = 1m.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 1m.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 1m.a(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = 1m.l[n];
            int n2 = string.indexOf(8);
            Class clazz = 1m.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 1m.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 1m.a(clazz3, string2, clazz2)) != null) {
                    1m.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 1m.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        1m.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3342))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 1m.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4094), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3343)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 1m.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 1m.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 1m.a(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = 1m.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = 1m.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 1m.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 1m.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        1m.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3344))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 1m.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4095), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 1m.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        1m.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3345))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 1m.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1m.class, 4096), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3346)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3347));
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
            if (c == '\u00f1' || c == '\u00f4' || c == 'y' || c == '\u00e5') {
                field = 1m.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f1' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f4' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 1m.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f9' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'q' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3348)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3349)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3350)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 1m.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3351)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3352)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1m.class, 3353)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(1m.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(1m.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(1m.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_3() {
        try {
            return MethodHandles.lookup().findStatic(1m.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

