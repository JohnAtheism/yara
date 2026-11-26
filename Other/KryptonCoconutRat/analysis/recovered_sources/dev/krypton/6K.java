/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.2l;
import dev.krypton.4T;
import dev.krypton.4X;
import dev.krypton.4e;
import dev.krypton.4j;
import dev.krypton.5c;
import dev.krypton.5u;
import dev.krypton.7G;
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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11658;
import net.minecraft.class_12074;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 6K
extends 5u {
    private static 6K 5;
    private static final double 5v = 2.5;
    private static final double 5E = 22.0;
    private static final double 5L = 16.0;
    private 4e 5S;
    private 4T 4;
    private 4X 5Y;
    private 4j 0;
    private 4X 5a;
    private 4j 9;
    private 4j 5C;
    private 4T 5H;
    private 4j 5k;
    private 4j 5I;
    private final 2l 5Q;
    private final 2l 5B;
    private final Vector3f 1;
    private double 3;
    private double 57;
    private double 8;
    private double 5T;
    private class_265 6;
    private class_2338 5Z;
    private class_2350 5A;
    private boolean 5F;
    private long 2;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final long i;
    private static final Object[] j;
    private static final String[] k;
    private static transient /* synthetic */ String GjprTHtvxx = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6K(long l, char c) {
        long l2;
        long l3 = l2 = (l << 16 | (long)c << 48 >>> 48) ^ b;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35230))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35231));
        int n = (int)(l4 >>> 48);
        int n2 = (int)(l4 << 16 >>> 48);
        int n3 = (int)(l4 << 32 >>> 32);
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35232))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35233));
        super(l5);
        this.5Q = new 2l((short)n, (char)n2, n3);
        this.5B = new 2l((short)n, (char)n2, n3);
        this.1 = new Vector3f();
        6K.c("\u00e5", (Object)this, (class_265)6K.c("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35234)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35235)), (long)l2);
        6K.c("\u00e5", (Object)this, (class_2350)6K.c("\u00d3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35236)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35237)), (long)l2);
    }

    public static 6K 7(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        return 6K.c("\u00d3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35238)), (long)l);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 3();

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void 7y(Object[] var1_1) {
        block54: {
            block53: {
                block50: {
                    block51: {
                        block52: {
                            block47: {
                                block48: {
                                    block49: {
                                        block45: {
                                            block46: {
                                                block44: {
                                                    block43: {
                                                        block41: {
                                                            block42: {
                                                                var2_2 = (class_243)var1_1[5];
                                                                var6_3 = (class_4587)var1_1[2];
                                                                var3_4 = (Long)var1_1[0];
                                                                var7_5 = ((Boolean)var1_1[3]).booleanValue();
                                                                var5_6 = (class_4597.class_4598)var1_1[1];
                                                                var8_7 = (class_12074)var1_1[4];
                                                                v0 = var3_4 = 6K.b ^ var3_4;
                                                                var9_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35239))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35240));
                                                                var11_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35241))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35242));
                                                                var13_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35243))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35244));
                                                                var15_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35245))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35246));
                                                                var17_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35247))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35248));
                                                                var19_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35249))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35250));
                                                                var21_14 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35251))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35252));
                                                                var23_15 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35253))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35254));
                                                                v1 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35255))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35256));
                                                                var25_16 = (int)(v1 >>> 48);
                                                                var26_17 = (int)(v1 << 16 >>> 32);
                                                                var27_18 = (int)(v1 << 48 >>> 48);
                                                                var28_19 = 7G.1();
                                                                try {
                                                                    try {
                                                                        v2 /* !! */  = var7_5;
                                                                        if (var28_19 != null) break block41;
                                                                        if (v2 /* !! */  != 0) break block42;
                                                                    }
                                                                    catch (MatchException v3) {
                                                                        throw 6K.a(v3);
                                                                    }
                                                                    v4 = new Object[2];
                                                                    v4[1] = var8_7;
                                                                    v4[0] = var9_8;
                                                                    6K.c("\u00e3", (Object)this, (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35257)), (long)var3_4);
                                                                }
                                                                catch (MatchException v5) {
                                                                    throw 6K.a(v5);
                                                                }
                                                            }
                                                            try {
                                                                v6 = this;
                                                                if (var3_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35258)) || var28_19 != null) break block43;
                                                                cfr_temp_0 = 6K.c("i", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35259)), (long)var3_4) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6K.class, 2119));
                                                                v2 /* !! */  = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                                                            }
                                                            catch (MatchException v7) {
                                                                throw 6K.a(v7);
                                                            }
                                                        }
                                                        if (v2 /* !! */  <= 0) ** GOTO lbl76
                                                        v6 = this;
                                                    }
                                                    try {
                                                        try {
                                                            v8 = var28_19;
                                                            if (var3_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35260))) ** GOTO lbl71
                                                            if (v8 != null) break block44;
                                                            if (6K.c("\u00e3", (Object)6K.c("i", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35261)), (long)var3_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35262)), (long)var3_4) == false) {
                                                            }
                                                            ** GOTO lbl76
                                                        }
                                                        catch (MatchException v9) {
                                                            throw 6K.a(v9);
                                                        }
                                                        v6 = this;
                                                    }
                                                    catch (MatchException v10) {
                                                        throw 6K.a(v10);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        v8 = var28_19;
lbl71:
                                                        // 2 sources

                                                        if (v8 != null) break block45;
                                                        if (6K.c("i", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35263)), (long)var3_4) == var7_5) break block46;
                                                    }
                                                    catch (MatchException v11) {
                                                        throw 6K.a(v11);
                                                    }
lbl76:
                                                    // 3 sources

                                                    return;
                                                }
                                                catch (MatchException v12) {
                                                    throw 6K.a(v12);
                                                }
                                            }
                                            v6 = this;
                                        }
                                        var29_20 = (float)6K.c("i", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35264)), (long)var3_4);
                                        try {
                                            if (var28_19 != null) break block47;
                                            v13 = this;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35265)) <= var3_4) break block48;
                                            if (6K.c("\u00e3", (Object)6K.c("i", (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35266)), (long)var3_4), (long)var13_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35267)), (long)var3_4) == false) break block49;
                                        }
                                        catch (MatchException v14) {
                                            throw 6K.a(v14);
                                        }
                                        var29_20 *= (float)(( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6K.class, 2120)) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6K.class, 2121)) * 6K.c("\u00fe", (double)((double)6K.c("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35268)), (long)var3_4) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6K.class, 2122))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35269)), (long)var3_4));
                                    }
                                    v13 = this;
                                }
                                v15 = new Object[2];
                                v15[1] = Float.valueOf(var29_20);
                                v15[0] = var11_9;
                                6K.c("\u00e3", (Object)v13, (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35270)), (long)var3_4);
                            }
                            var30_21 = 6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35271)), (long)var3_4) - 6K.c("i", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35272)), (long)var3_4);
                            var32_22 = 6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35273)), (long)var3_4) - 6K.c("i", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35274)), (long)var3_4);
                            var34_23 = 6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35275)), (long)var3_4) - 6K.c("i", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35276)), (long)var3_4);
                            v16 = new Object[1];
                            v16[0] = var23_15;
                            var36_24 = (5c)6K.c("\u00e3", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35277)), (long)var3_4), (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35278)), (long)var3_4);
                            try {
                                v17 = var36_24 == 6K.c("\u00d3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35279)), (long)var3_4) ? 6K.c("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35280)), (long)var3_4) : 6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35281)), (long)var3_4);
                            }
                            catch (MatchException v18) {
                                throw 6K.a(v18);
                            }
                            var37_25 = v17;
                            var38_26 = 6K.c("\u00e3", (Object)var37_25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35282)), (long)var3_4);
                            try {
                                try {
                                    try {
                                        v19 = this;
                                        if (var28_19 != null) break block50;
                                        if (6K.c("\u00e3", (Object)6K.c("i", (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35283)), (long)var3_4), (long)var13_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35284)), (long)var3_4) == false) break block51;
                                    }
                                    catch (MatchException v20) {
                                        throw 6K.a(v20);
                                    }
                                    v19 = this;
                                    if (var28_19 != null) break block50;
                                }
                                catch (MatchException v21) {
                                    throw 6K.a(v21);
                                }
                                if (6K.c("i", (Object)6K.c("i", (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35285)), (long)var3_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35286)), (long)var3_4) <= 0) break block51;
                            }
                            catch (MatchException v22) {
                                throw 6K.a(v22);
                            }
                            var39_27 = 6K.c("\u00e3", (Object)var5_6, (Object)6K.c("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35287)), (long)var3_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35288)), (long)var3_4);
                            v23 = var28_19;
                            var40_28 = 6K.c("\u00e3", (Object)var6_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35289)), (long)var3_4);
                            v24 = new Object[1];
                            v24[0] = var19_13;
                            var41_30 = 6K.c("\u00e3", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35290)), (long)var3_4), (Object)v24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35291)), (long)var3_4);
                            if (var3_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35292))) ** GOTO lbl169
                            try {
                                try {
                                    if (v23 != null) break block52;
                                    if (var36_24 == 6K.c("\u00d3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35293)), (long)var3_4)) {
                                    }
                                    ** GOTO lbl170
                                }
                                catch (MatchException v25) {
                                    throw 6K.a(v25);
                                }
                                v26 = new Object[9];
                                v26[8] = (int)var41_30;
                                v26[7] = (double)var34_23;
                                v26[6] = (double)var32_22;
                                v26[5] = (double)var30_21;
                                v26[4] = var15_11;
                                v26[3] = 6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35294)), (long)var3_4);
                                v26[2] = var38_26;
                                v26[1] = var40_28;
                                v26[0] = var39_27;
                                6K.c("\u00fe", (Object)v26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35295)), (long)var3_4);
                            }
                            catch (MatchException v27) {
                                throw 6K.a(v27);
                            }
                        }
                        try {
                            v23 = var28_19;
lbl169:
                            // 2 sources

                            if (v23 == null) break block51;
lbl170:
                            // 2 sources

                            6K.c("\u00e3", (Object)var37_25, (Object)(class_259.class_260)LambdaMetafactory.metafactory(null, null, null, (DDDDDD)V, 9(net.minecraft.class_4588 net.minecraft.class_4587$class_4665 char double double double int char int double double double double double double ), (DDDDDD)V)((class_4588)var39_27, (class_4587.class_4665)var40_28, (char)((char)var25_16), (double)var30_21, (double)var32_22, (double)var34_23, (int)var26_17, (char)((char)var27_18), (int)var41_30), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35296)), (long)var3_4);
                        }
                        catch (MatchException v28) {
                            throw 6K.a(v28);
                        }
                    }
                    v19 = this;
                }
                if (6K.c("i", (Object)6K.c("i", (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35297)), (long)var3_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35298)), (long)var3_4) <= 0) break block54;
                var39_27 = 6K.c("\u00e3", (Object)var5_6, (Object)6K.c("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35299)), (long)var3_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35300)), (long)var3_4);
                v29 = var28_19;
                v30 = new Object[1];
                v30[0] = var21_14;
                var40_29 = 6K.c("\u00e3", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35301)), (long)var3_4), (Object)v30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35302)), (long)var3_4) * 6K.c("\u00fe", (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6K.class, 512)), (float)((float)6K.c("\u00e3", (Object)6K.c("\u00e3", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35303)), (long)var3_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35304)), (long)var3_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35305)), (long)var3_4) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6K.class, 513))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35306)), (long)var3_4);
                if (var3_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35307))) ** GOTO lbl218
                try {
                    try {
                        if (v29 != null) break block53;
                        if (var36_24 == 6K.c("\u00d3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35308)), (long)var3_4)) {
                        }
                        ** GOTO lbl219
                    }
                    catch (MatchException v31) {
                        throw 6K.a(v31);
                    }
                    v32 = new Object[1];
                    v32[0] = var19_13;
                    v33 = new Object[10];
                    v33[9] = Float.valueOf((float)var40_29);
                    v33[8] = (int)6K.c("\u00e3", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35311)), (long)var3_4), (Object)v32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35312)), (long)var3_4);
                    v33[7] = (double)var34_23;
                    v33[6] = (double)var32_22;
                    v33[5] = (double)var30_21;
                    v33[4] = 6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35310)), (long)var3_4);
                    v33[3] = var38_26;
                    v33[2] = var17_12;
                    v33[1] = 6K.c("\u00e3", (Object)var6_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35309)), (long)var3_4);
                    v33[0] = var39_27;
                    6K.c("\u00e3", (Object)this, (Object)v33, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35313)), (long)var3_4);
                }
                catch (MatchException v34) {
                    throw 6K.a(v34);
                }
            }
            try {
                v29 = var28_19;
lbl218:
                // 2 sources

                if (v29 == null) break block54;
lbl219:
                // 2 sources

                v35 = new Object[1];
                v35[0] = var19_13;
                6K.c("\u00fe", (Object)var6_3, (Object)var39_27, (Object)var37_25, (double)var30_21, (double)var32_22, (double)var34_23, (int)6K.c("\u00e3", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35314)), (long)var3_4), (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35315)), (long)var3_4), (float)var40_29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35316)), (long)var3_4);
            }
            catch (MatchException v36) {
                throw 6K.a(v36);
            }
        }
        6K.c("\u00e3", (Object)var5_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35317)), (long)var3_4);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 0h(Object[] var1_1) {
        block49: {
            block48: {
                block46: {
                    block47: {
                        block44: {
                            block45: {
                                block43: {
                                    block42: {
                                        block41: {
                                            block40: {
                                                block39: {
                                                    block38: {
                                                        block50: {
                                                            block37: {
                                                                block36: {
                                                                    var4_2 = (class_12074)var1_1[1];
                                                                    var2_3 = (Long)var1_1[0];
                                                                    var5_4 = ((var2_3 = 6K.b ^ var2_3) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35318))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35319));
                                                                    var7_5 = 7G.1();
                                                                    var8_6 = 6K.c("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35320)), (long)var2_3);
                                                                    try {
                                                                        v0 /* !! */  = 6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35321)), (long)var2_3) == 0L ? ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6K.class, 2123)) : (double)6K.c("\u00fe", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6K.class, 2124)), (double)((double)(var8_6 - 6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35322)), (long)var2_3)) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6K.class, 2125))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35323)), (long)var2_3);
                                                                    }
                                                                    catch (MatchException v1) {
                                                                        throw 6K.a(v1);
                                                                    }
                                                                    var10_7 = v0 /* !! */ ;
                                                                    try {
                                                                        6K.c("\u00e5", (Object)this, (long)var8_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35324)), (long)var2_3);
                                                                        v2 = var4_2;
                                                                        if (var7_5 != null) break block36;
                                                                        if (v2 == null) break block37;
                                                                    }
                                                                    catch (MatchException v3) {
                                                                        throw 6K.a(v3);
                                                                    }
                                                                    v2 = var4_2;
                                                                }
                                                                v4 = 6K.c("\u00e3", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35325)), (long)var2_3);
                                                                break block50;
                                                            }
                                                            v4 = null;
                                                        }
                                                        var12_8 = v4;
                                                        try {
                                                            try {
                                                                try {
                                                                    v5 = var12_8;
                                                                    if (var2_3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35326)) || var7_5 != null) break block38;
                                                                    if (v5 != null) {
                                                                    }
                                                                    ** GOTO lbl86
                                                                }
                                                                catch (MatchException v6) {
                                                                    throw 6K.a(v6);
                                                                }
                                                                v7 = this;
                                                                if (var7_5 != null) break block39;
                                                            }
                                                            catch (MatchException v8) {
                                                                throw 6K.a(v8);
                                                            }
                                                            v5 = 6K.c("i", (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35327)), (long)var2_3);
                                                        }
                                                        catch (MatchException v9) {
                                                            throw 6K.a(v9);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (v5 != null && !(6K.c("\u00e3", (Object)var12_8, (double)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35328)), (long)var2_3), (double)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35329)), (long)var2_3), (double)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35330)), (long)var2_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35331)), (long)var2_3) > ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6K.class, 2126)))) break block40;
                                                        }
                                                        catch (MatchException v10) {
                                                            throw 6K.a(v10);
                                                        }
                                                        6K.c("\u00e5", (Object)this, (double)((double)6K.c("\u00e3", (Object)var12_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35332)), (long)var2_3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35333)), (long)var2_3);
                                                        6K.c("\u00e5", (Object)this, (double)((double)6K.c("\u00e3", (Object)var12_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35334)), (long)var2_3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35335)), (long)var2_3);
                                                        v7 = this;
                                                    }
                                                    catch (MatchException v11) {
                                                        throw 6K.a(v11);
                                                    }
                                                }
                                                6K.c("\u00e5", (Object)v7, (double)((double)6K.c("\u00e3", (Object)var12_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35336)), (long)var2_3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35337)), (long)var2_3);
                                            }
                                            6K.c("\u00e5", (Object)this, (class_2338)var12_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35338)), (long)var2_3);
                                            6K.c("\u00e5", (Object)this, (class_265)6K.c("\u00e3", (Object)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35339)), (long)var2_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35340)), (long)var2_3);
                                            6K.c("\u00e5", (Object)this, (boolean)6K.c("\u00e3", (Object)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35341)), (long)var2_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35342)), (long)var2_3);
                                            var14_9 = 6K.c("i", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35343)), (long)var2_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35344)), (long)var2_3);
                                            try {
                                                try {
                                                    v12 = var14_9;
                                                    if (var7_5 != null) break block41;
                                                    if (!(v12 instanceof class_3965)) break block42;
                                                }
                                                catch (MatchException v13) {
                                                    throw 6K.a(v13);
                                                }
                                                v12 = var14_9;
                                            }
                                            catch (MatchException v14) {
                                                throw 6K.a(v14);
                                            }
                                        }
                                        var13_10 = (class_3965)v12;
                                        6K.c("\u00e5", (Object)this, (class_2350)6K.c("\u00e3", (Object)var13_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35345)), (long)var2_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35346)), (long)var2_3);
                                    }
                                    try {
                                        if (var7_5 == null) break block43;
lbl86:
                                        // 2 sources

                                        6K.c("\u00e5", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35347)), (long)var2_3);
                                    }
                                    catch (MatchException v15) {
                                        throw 6K.a(v15);
                                    }
                                }
                                try {
                                    try {
                                        if (6K.c("\u00e3", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35348)), (long)var2_3), (long)var5_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35349)), (long)var2_3) != false) break block44;
                                        if (var12_8 == null) break block45;
                                    }
                                    catch (MatchException v16) {
                                        throw 6K.a(v16);
                                    }
                                    6K.c("\u00e5", (Object)this, (double)((double)6K.c("\u00e3", (Object)var12_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35350)), (long)var2_3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35351)), (long)var2_3);
                                    6K.c("\u00e5", (Object)this, (double)((double)6K.c("\u00e3", (Object)var12_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35352)), (long)var2_3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35353)), (long)var2_3);
                                    6K.c("\u00e5", (Object)this, (double)((double)6K.c("\u00e3", (Object)var12_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35354)), (long)var2_3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35355)), (long)var2_3);
                                }
                                catch (MatchException v17) {
                                    throw 6K.a(v17);
                                }
                            }
                            try {
                                v18 = this;
                                v19 = var12_8 != null ? ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6K.class, 2127)) : ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6K.class, 2128));
                            }
                            catch (MatchException v20) {
                                throw 6K.a(v20);
                            }
                            6K.c("\u00e5", (Object)v18, (double)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35356)), (long)var2_3);
                            return;
                        }
                        try {
                            v21 = var12_8;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35357)) <= var2_3 || var7_5 != null) break block46;
                            if (v21 == null) break block47;
                        }
                        catch (MatchException v22) {
                            throw 6K.a(v22);
                        }
                        var13_11 = -6K.c("\u00fe", (double)(-var10_7 * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6K.class, 2129))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35358)), (long)var2_3);
                        v23 = this;
                        6K.c("\u00e5", (Object)v23, (double)(6K.c("i", (Object)v23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35359)), (long)var2_3) + ((double)6K.c("\u00e3", (Object)var12_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35360)), (long)var2_3) - 6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35361)), (long)var2_3)) * var13_11), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35362)), (long)var2_3);
                        v24 = this;
                        6K.c("\u00e5", (Object)v24, (double)(6K.c("i", (Object)v24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35363)), (long)var2_3) + ((double)6K.c("\u00e3", (Object)var12_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35364)), (long)var2_3) - 6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35365)), (long)var2_3)) * var13_11), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35366)), (long)var2_3);
                        v25 = this;
                        6K.c("\u00e5", (Object)v25, (double)(6K.c("i", (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35367)), (long)var2_3) + ((double)6K.c("\u00e3", (Object)var12_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35368)), (long)var2_3) - 6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35369)), (long)var2_3)) * var13_11), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35370)), (long)var2_3);
                    }
                    v21 = var12_8;
                }
                try {
                    v26 = var13_12 = v21 != null ? ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6K.class, 2130)) : ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6K.class, 2131));
                }
                catch (MatchException v27) {
                    throw 6K.a(v27);
                }
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35371)) < var2_3) ** GOTO lbl142
                try {
                    try {
                        v28 = this;
                        v29 = v28;
                        v30 /* !! */  = (double)(6K.c("i", (Object)v28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35372)), (long)var2_3) + (var13_12 - 6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35373)), (long)var2_3)) * -6K.c("\u00fe", (double)(-var10_7 * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6K.class, 2132))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35374)), (long)var2_3));
                        if (var7_5 != null) break block48;
                        6K.c("\u00e5", (Object)v29, (double)v30 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35375)), (long)var2_3);
lbl142:
                        // 2 sources

                        if (!(6K.c("\u00fe", (double)(6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35376)), (long)var2_3) - var13_12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35377)), (long)var2_3) < ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6K.class, 2133)))) break block49;
                    }
                    catch (MatchException v31) {
                        throw 6K.a(v31);
                    }
                    v29 = this;
                    v30 /* !! */  = var13_12;
                }
                catch (MatchException v32) {
                    throw 6K.a(v32);
                }
            }
            6K.c("\u00e5", (Object)v29, (double)v30 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35378)), (long)var2_3);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 2P(Object[] var1_1) {
        block15: {
            block16: {
                block13: {
                    block17: {
                        block12: {
                            block11: {
                                var3_2 = (Long)var1_1[0];
                                var2_3 = ((Float)var1_1[1]).floatValue();
                                v0 = var3_2 = 6K.b ^ var3_2;
                                var5_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35379))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35380));
                                var7_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35381))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35382));
                                var9_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35383))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35384));
                                var11_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35385))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35386));
                                var13_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35387))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35388));
                                var15_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35389))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35390));
                                var17_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35391))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35392));
                                var19_11 = 7G.1();
                                v1 = new Object[1];
                                v1[0] = var17_10;
                                var20_12 = 6K.c("\u00e3", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35393)), (long)var3_2), (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35394)), (long)var3_2);
                                try {
                                    v2 = this;
                                    if (var19_11 != null) break block11;
                                    if (6K.c("\u00e3", (Object)6K.c("i", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35395)), (long)var3_2), (long)var7_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35396)), (long)var3_2) != false) {
                                    }
                                    ** GOTO lbl50
                                }
                                catch (MatchException v3) {
                                    throw 6K.a(v3);
                                }
                                v4 = new Object[1];
                                v4[0] = var13_8;
                                var21_13 = (float)(6K.c("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35397)), (long)var3_2) % 6K.i) * 6K.c("\u00e3", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35398)), (long)var3_2), (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35399)), (long)var3_2) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6K.class, 514)) % ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6K.class, 515));
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35400)) < var3_2) break block17;
                                v5 = new Object[4];
                                v5[3] = var15_9;
                                v5[2] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6K.class, 517));
                                v5[1] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6K.class, 516));
                                v5[0] = Float.valueOf(var21_13);
                                var22_15 = 6K.c("\u00fe", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35401)), (long)var3_2);
                                try {
                                    v6 = new Object[5];
                                    v6[4] = (int)6K.c("i", (Object)var20_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35408)), (long)var3_2);
                                    v6[3] = var22_15 & 6K.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6K.class, 4018)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35407)) ^ var3_2));
                                    v6[2] = var22_15 >> 6K.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6K.class, 4016)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35405)) ^ var3_2)) & 6K.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6K.class, 4017)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35406)) ^ var3_2));
                                    v6[1] = var22_15 >> 6K.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6K.class, 4014)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35403)) ^ var3_2)) & 6K.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6K.class, 4015)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35404)) ^ var3_2));
                                    v6[0] = var5_4;
                                    6K.c("\u00e3", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35402)), (long)var3_2), (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35409)), (long)var3_2);
                                    if (var19_11 == null) break block12;
lbl50:
                                    // 2 sources

                                    v2 = this;
                                }
                                catch (MatchException v7) {
                                    throw 6K.a(v7);
                                }
                            }
                            v8 = new Object[2];
                            v8[1] = var9_6;
                            v8[0] = var20_12;
                            6K.c("\u00e3", (Object)6K.c("i", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35410)), (long)var3_2), (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35411)), (long)var3_2);
                        }
                        v9 = new Object[2];
                        v9[1] = (int)((float)6K.c("i", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35413)), (long)var3_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35414)), (long)var3_2) * var2_3);
                        v9[0] = var11_7;
                        6K.c("\u00e3", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35412)), (long)var3_2), (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35415)), (long)var3_2);
                    }
                    v10 = new Object[1];
                    v10[0] = var17_10;
                    var21_14 = 6K.c("\u00e3", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35416)), (long)var3_2), (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35417)), (long)var3_2);
                    try {
                        block14: {
                            try {
                                try {
                                    v11 = this;
                                    if (var19_11 != null) break block13;
                                    if (6K.c("\u00e3", (Object)6K.c("i", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35418)), (long)var3_2), (long)var7_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35419)), (long)var3_2) == false) break block14;
                                }
                                catch (MatchException v12) {
                                    throw 6K.a(v12);
                                }
                                v13 = 6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35420)), (long)var3_2);
                                v14 = var5_4;
                                v15 = v14;
                                v16 /* !! */  = 6K.c("i", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35421)), (long)var3_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35422)), (long)var3_2);
                                v17 = v14;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35423)) <= var3_2) break block15;
                                v18 = new Object[5];
                                v18[4] = (int)6K.c("i", (Object)var21_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35428)), (long)var3_2);
                                v18[3] = (int)6K.c("i", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35426)), (long)var3_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35427)), (long)var3_2);
                                v18[2] = (int)6K.c("i", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35424)), (long)var3_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35425)), (long)var3_2);
                                v18[1] = (int)v16 /* !! */ ;
                                v18[0] = v17;
                                6K.c("\u00e3", (Object)v13, (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35429)), (long)var3_2);
                                if (var19_11 == null) break block16;
                            }
                            catch (MatchException v19) {
                                throw 6K.a(v19);
                            }
                        }
                        v11 = this;
                    }
                    catch (MatchException v20) {
                        throw 6K.a(v20);
                    }
                }
                v21 = new Object[2];
                v21[1] = var9_6;
                v21[0] = var21_14;
                6K.c("\u00e3", (Object)6K.c("i", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35430)), (long)var3_2), (Object)v21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35431)), (long)var3_2);
            }
            v13 = 6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35432)), (long)var3_2);
            v22 = var11_7;
            v15 = v22;
            v16 /* !! */  = (CallSite)((int)((float)6K.c("i", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35433)), (long)var3_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35434)), (long)var3_2) * var2_3));
            v17 = v22;
        }
        v23 = new Object[2];
        v23[1] = (int)v16 /* !! */ ;
        v23[0] = v17;
        6K.c("\u00e3", (Object)v13, (Object)v23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35435)), (long)var3_2);
    }

    /*
     * Exception decompiling
     */
    private static void 74(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 7[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static void 9Q(Object[] objectArray) {
        class_4588 class_45882 = (class_4588)objectArray[0];
        class_4587.class_4665 class_46652 = (class_4587.class_4665)objectArray[1];
        long l = (Long)objectArray[14];
        int n = (Integer)objectArray[2];
        l = b ^ l;
        6K.c("\u00e3", (Object)6K.c("\u00e3", (Object)class_45882, (Object)class_46652, (float)((Float)objectArray[3]).floatValue(), (float)((Float)objectArray[4]).floatValue(), (float)((Float)objectArray[5]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35453)), (long)l), (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35454)), (long)l);
        6K.c("\u00e3", (Object)6K.c("\u00e3", (Object)class_45882, (Object)class_46652, (float)((Float)objectArray[6]).floatValue(), (float)((Float)objectArray[7]).floatValue(), (float)((Float)objectArray[8]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35455)), (long)l), (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35456)), (long)l);
        6K.c("\u00e3", (Object)6K.c("\u00e3", (Object)class_45882, (Object)class_46652, (float)((Float)objectArray[9]).floatValue(), (float)((Float)objectArray[10]).floatValue(), (float)((Float)objectArray[11]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35457)), (long)l), (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35458)), (long)l);
        6K.c("\u00e3", (Object)6K.c("\u00e3", (Object)class_45882, (Object)class_46652, (float)((Float)objectArray[12]).floatValue(), (float)((Float)objectArray[13]).floatValue(), (float)((Float)objectArray[15]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35459)), (long)l), (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35460)), (long)l);
    }

    /*
     * Exception decompiling
     */
    private void 2j(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 2[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private void 8c(Object[] objectArray) {
        class_4588 class_45882 = (class_4588)objectArray[0];
        float f = ((Float)objectArray[8]).floatValue();
        float f2 = ((Float)objectArray[7]).floatValue();
        float f3 = ((Float)objectArray[6]).floatValue();
        class_4587.class_4665 class_46652 = (class_4587.class_4665)objectArray[1];
        float f4 = ((Float)objectArray[5]).floatValue();
        long l = (Long)objectArray[3];
        int n = (Integer)objectArray[9];
        float f5 = ((Float)objectArray[4]).floatValue();
        float f6 = ((Float)objectArray[10]).floatValue();
        float f7 = ((Float)objectArray[2]).floatValue();
        l = b ^ l;
        6K.c("\u00e3", (Object)6K.c("\u00e3", (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35514)), (long)l), (float)(f3 - f7), (float)(f2 - f5), (float)(f - f4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35515)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35516)), (long)l);
        6K.c("\u00e3", (Object)6K.c("\u00e3", (Object)6K.c("\u00e3", (Object)6K.c("\u00e3", (Object)class_45882, (Object)class_46652, (float)f7, (float)f5, (float)f4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35517)), (long)l), (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35518)), (long)l), (Object)class_46652, (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35519)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35520)), (long)l), (float)f6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35521)), (long)l);
        6K.c("\u00e3", (Object)6K.c("\u00e3", (Object)6K.c("\u00e3", (Object)6K.c("\u00e3", (Object)class_45882, (Object)class_46652, (float)f3, (float)f2, (float)f, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35522)), (long)l), (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35523)), (long)l), (Object)class_46652, (Object)6K.c("i", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35524)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35525)), (long)l), (float)f6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35526)), (long)l);
    }

    public static void 9(class_4597.class_4598 class_45982, class_4587 class_45872, boolean bl, class_11658 class_116582, CallbackInfo callbackInfo) {
        block7: {
            CallSite callSite;
            long l;
            long l2;
            block8: {
                CallSite callSite2;
                0Z[] zArray;
                long l3;
                block6: {
                    long l4 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35527));
                    l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35528))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35529));
                    l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35530))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35531));
                    long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35532))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35533));
                    zArray = 7G.1();
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l5;
                    callSite2 = 6K.c("\u00fe", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35534)), (long)l2);
                    try {
                        callSite = callSite2;
                        if (zArray != null) break block6;
                        if (callSite == null) break block7;
                    }
                    catch (MatchException matchException) {
                        throw 6K.a(matchException);
                    }
                    callSite = callSite2;
                }
                try {
                    try {
                        if (zArray != null) break block8;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l3;
                        if (6K.c("\u00e3", (Object)callSite, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35535)), (long)l2) == false) break block7;
                    }
                    catch (MatchException matchException) {
                        throw 6K.a(matchException);
                    }
                    callSite = callSite2;
                }
                catch (MatchException matchException) {
                    throw 6K.a(matchException);
                }
            }
            Object[] objectArray = new Object[6];
            objectArray[5] = 6K.c("i", (Object)6K.c("i", (Object)class_116582, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35537)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35538)), (long)l2);
            objectArray[4] = 6K.c("i", (Object)class_116582, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35536)), (long)l2);
            objectArray[3] = bl;
            objectArray[2] = class_45872;
            objectArray[1] = class_45982;
            objectArray[0] = l;
            6K.c("\u00e3", (Object)callSite, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35539)), (long)l2);
            6K.c("\u00e3", (Object)callbackInfo, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35540)), (long)l2);
        }
    }

    private static void 9(class_4588 class_45882, class_4587.class_4665 class_46652, char c, double d2, double d3, double d4, int n, char c2, int n2, double d5, double d6, double d7, double d8, double d9, double d10) {
        long l = ((long)c << 48 | (long)n << 32 >>> 16 | (long)c2 << 48 >>> 48) ^ b;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35541))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35542));
        class_238 class_2382 = new class_238(d5, d6, d7, d8, d9, d10);
        CallSite callSite = 6K.c("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35543)), (long)l);
        int n3 = ((CallSite)callSite).length;
        0Z[] zArray = 7G.1();
        for (int i = 0; i < n3; ++i) {
            CallSite callSite2 = callSite[i];
            Object[] objectArray = new Object[9];
            objectArray[8] = n2;
            objectArray[7] = d4;
            objectArray[6] = d3;
            objectArray[5] = d2;
            objectArray[4] = l2;
            objectArray[3] = callSite2;
            objectArray[2] = class_2382;
            objectArray[1] = class_46652;
            objectArray[0] = class_45882;
            6K.c("\u00fe", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35544)), (long)l);
            if (zArray == null) continue;
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block12: {
            block11: {
                block10: {
                    a.init(6K.class, 76);
                    6K.b = dev.krypton.d.a(-7878714063403950613L, -4719584444618251894L, MethodHandles.lookup().lookupClass()).a(30417092129103L);
                    6K.j = new Object[173];
                    6K.k = new String[173];
                    6K.b();
                    6K.e = new HashMap<K, V>(13);
                    var5 = 6K.b ^ 135105801507138L;
                    var7_1 = Cipher.getInstance("DES/CBC/NoPadding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        v2 = v2;
                        v2[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var13_3 = new long[30];
                    var10_4 = 0;
                    var11_5 = "\n\u00cc\u00f7\u00e2\u00f1b\u00b2\u00c1\u00a0B\u00b1\u0002\u0089\u00b6\u00a2oM=\u008dTD(\u000b\u00db\u00ac\u001d|\u0089\u0094\u00ddbX\u00b6\u00fd7UJH\u00df\u00ef<\u00e1\u0016\u0082\u00c18\u00dcwz\u0081\u00c5\u00c4\u00e0\u0082Xf\u0002-\rhvT\u00d3Cq\u00df\u0096\"\u00b2v]u\u009a\u00d4\u00ee\u00e3wV\u0010w\u009a-%?t?\u00bfRj8\u00a7\u00ce\u0015\u001dO\u0007N\u001f\u001f\u00deL\u007fj5}\u0081\u0084\u00e8n\u008e\u00f5_\u0018!\u00fb\u00d7\u00d3\u00b6\u00d6\u00ee\u00c0q\u00b8_@+J\u00fck\u00b6\u008cd\u00ba\u00ac\u00f1\u0094A\u00e4@\u001bb\u00b6\u00b0\u0084\u00ab\u00fcC\u00dc:q\u00eb\u00e4lVq7/7\u00cf@v\u00b8\u00d3\u00b3\u00e3\u00c3\u00c8\u0082\u00e2\u00e2x\u00ff\u00a9[\u0082cfR%\u0002\u00f9g|\u0012\u0087\u0096\u00e7\u00b9\\\u0082\u00e9\u0007\u0082s2\u000f*\u0097\u00f2~\u00f5\u00ee1\u00c1|\u0081\u00e7\u00c9,\u001c\u001e\u0094\u00bd \u00c5\u00b1\u00bb\u00b2M\u00d2\u00f8\u00ea#3";
                    var12_6 = "\n\u00cc\u00f7\u00e2\u00f1b\u00b2\u00c1\u00a0B\u00b1\u0002\u0089\u00b6\u00a2oM=\u008dTD(\u000b\u00db\u00ac\u001d|\u0089\u0094\u00ddbX\u00b6\u00fd7UJH\u00df\u00ef<\u00e1\u0016\u0082\u00c18\u00dcwz\u0081\u00c5\u00c4\u00e0\u0082Xf\u0002-\rhvT\u00d3Cq\u00df\u0096\"\u00b2v]u\u009a\u00d4\u00ee\u00e3wV\u0010w\u009a-%?t?\u00bfRj8\u00a7\u00ce\u0015\u001dO\u0007N\u001f\u001f\u00deL\u007fj5}\u0081\u0084\u00e8n\u008e\u00f5_\u0018!\u00fb\u00d7\u00d3\u00b6\u00d6\u00ee\u00c0q\u00b8_@+J\u00fck\u00b6\u008cd\u00ba\u00ac\u00f1\u0094A\u00e4@\u001bb\u00b6\u00b0\u0084\u00ab\u00fcC\u00dc:q\u00eb\u00e4lVq7/7\u00cf@v\u00b8\u00d3\u00b3\u00e3\u00c3\u00c8\u0082\u00e2\u00e2x\u00ff\u00a9[\u0082cfR%\u0002\u00f9g|\u0012\u0087\u0096\u00e7\u00b9\\\u0082\u00e9\u0007\u0082s2\u000f*\u0097\u00f2~\u00f5\u00ee1\u00c1|\u0081\u00e7\u00c9,\u001c\u001e\u0094\u00bd \u00c5\u00b1\u00bb\u00b2M\u00d2\u00f8\u00ea#3".length();
                    var9_7 = 0;
                    while (true) {
                        var14_9 = var11_5.substring(var9_7, var9_7 += 8).getBytes("ISO-8859-1");
                        v3 = var13_3;
                        v4 = var10_4++;
                        v5 = ((long)var14_9[0] & 255L) << 56 | ((long)var14_9[1] & 255L) << 48 | ((long)var14_9[2] & 255L) << 40 | ((long)var14_9[3] & 255L) << 32 | ((long)var14_9[4] & 255L) << 24 | ((long)var14_9[5] & 255L) << 16 | ((long)var14_9[6] & 255L) << 8 | (long)var14_9[7] & 255L;
                        v6 = -1;
                        break block10;
                        break;
                    }
lbl30:
                    // 1 sources

                    while (true) {
                        v3[v4] = v7;
                        if (var9_7 < var12_6) ** continue;
                        var11_5 = "\u0086a\u001f\u00ef\u0014\u00f3J\u0010\u00ba\u00c9M\u00c0(;\u00de\u00e9";
                        var12_6 = "\u0086a\u001f\u00ef\u0014\u00f3J\u0010\u00ba\u00c9M\u00c0(;\u00de\u00e9".length();
                        var9_7 = 0;
                        while (true) {
                            var14_9 = var11_5.substring(var9_7, var9_7 += 8).getBytes("ISO-8859-1");
                            v3 = var13_3;
                            v4 = var10_4++;
                            v5 = ((long)var14_9[0] & 255L) << 56 | ((long)var14_9[1] & 255L) << 48 | ((long)var14_9[2] & 255L) << 40 | ((long)var14_9[3] & 255L) << 32 | ((long)var14_9[4] & 255L) << 24 | ((long)var14_9[5] & 255L) << 16 | ((long)var14_9[6] & 255L) << 8 | (long)var14_9[7] & 255L;
                            v6 = 0;
                            break block10;
                            break;
                        }
                        break;
                    }
lbl43:
                    // 1 sources

                    while (true) {
                        v3[v4] = v7;
                        if (var9_7 < var12_6) ** continue;
                        break block11;
                        break;
                    }
                }
                var15_10 = v5;
                var17_8 = var7_1.doFinal(new byte[]{(byte)(var15_10 >>> 56), (byte)(var15_10 >>> 48), (byte)(var15_10 >>> 40), (byte)(var15_10 >>> 32), (byte)(var15_10 >>> 24), (byte)(var15_10 >>> 16), (byte)(var15_10 >>> 8), (byte)var15_10});
                v7 = ((long)var17_8[0] & 255L) << 56 | ((long)var17_8[1] & 255L) << 48 | ((long)var17_8[2] & 255L) << 40 | ((long)var17_8[3] & 255L) << 32 | ((long)var17_8[4] & 255L) << 24 | ((long)var17_8[5] & 255L) << 16 | ((long)var17_8[6] & 255L) << 8 | (long)var17_8[7] & 255L;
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
            6K.c = var13_3;
            6K.d = new Integer[30];
            var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
            v8 = SecretKeyFactory.getInstance("DES");
            v9 = new byte[8];
            v10 = v9;
            v9[0] = (byte)(var5 >>> 56);
            for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                v10 = v10;
                v10[var1_12] = (byte)(var5 << var1_12 * 8 >>> 56);
            }
            break block12;
lbl70:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_11.init(2, (Key)v8.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
        var2_13 = 8779179199185482207L;
        var4_14 = var0_11.doFinal(new byte[]{(byte)(var2_13 >>> 56), (byte)(var2_13 >>> 48), (byte)(var2_13 >>> 40), (byte)(var2_13 >>> 32), (byte)(var2_13 >>> 24), (byte)(var2_13 >>> 16), (byte)(var2_13 >>> 8), (byte)var2_13});
        ** while (true)
        6K.i = ((long)var4_14[0] & 255L) << 56 | ((long)var4_14[1] & 255L) << 48 | ((long)var4_14[2] & 255L) << 40 | ((long)var4_14[3] & 255L) << 32 | ((long)var4_14[4] & 255L) << 24 | ((long)var4_14[5] & 255L) << 16 | ((long)var4_14[6] & 255L) << 8 | (long)var4_14[7] & 255L;
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35545))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6K.class, 4061));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20910)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20911)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20912), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6K.class, 4062))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6K.class, 4063))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6K.class, 4064))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6K.class, 4065));
            6K.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 6K.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20913)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20914)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20915)) + methodType.toString(), exception);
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
            case 0 -> 55;
            case 1 -> 47;
            case 2 -> 51;
            case 3 -> 8;
            case 4 -> 9;
            case 5 -> 11;
            case 6 -> 23;
            case 7 -> 50;
            case 8 -> 54;
            case 9 -> 21;
            case 10 -> 7;
            case 11 -> 15;
            case 12 -> 12;
            case 13 -> 1;
            case 14 -> 59;
            case 15 -> 42;
            case 16 -> 43;
            case 17 -> 36;
            case 18 -> 5;
            case 19 -> 6;
            case 20 -> 29;
            case 21 -> 22;
            case 22 -> 30;
            case 23 -> 19;
            case 24 -> 34;
            case 25 -> 31;
            case 26 -> 25;
            case 27 -> 0;
            case 28 -> 14;
            case 29 -> 61;
            case 30 -> 48;
            case 31 -> 35;
            case 32 -> 62;
            case 33 -> 38;
            case 34 -> 3;
            case 35 -> 40;
            case 36 -> 63;
            case 37 -> 17;
            case 38 -> 33;
            case 39 -> 28;
            case 40 -> 39;
            case 41 -> 24;
            case 42 -> 4;
            case 43 -> 53;
            case 44 -> 45;
            case 45 -> 46;
            case 46 -> 32;
            case 47 -> 13;
            case 48 -> 52;
            case 49 -> 26;
            case 50 -> 58;
            case 51 -> 56;
            case 52 -> 20;
            case 53 -> 57;
            case 54 -> 18;
            case 55 -> 2;
            case 56 -> 41;
            case 57 -> 37;
            case 58 -> 60;
            case 59 -> 16;
            case 60 -> 27;
            case 61 -> 44;
            case 62 -> 10;
            default -> 49;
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
        6K.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20916);
        objectArray[1] = Double.TYPE;
        6K.k[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20917);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20918);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20919);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20920);
        objectArray[5] = Integer.TYPE;
        6K.k[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20921);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20922);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20923);
        objectArray[8] = Void.TYPE;
        6K.k[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20924);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20925);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20926);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20927);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20928);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20929);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20930);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20931);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20932);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20933);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20934);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20935);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20936);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20937);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20938);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20939);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20940);
        objectArray[25] = Float.TYPE;
        6K.k[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20941);
        objectArray[26] = Boolean.TYPE;
        6K.k[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20942);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20943);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20944);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20945);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20946);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20947);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20948);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20949);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20950);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20951);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20952);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20953);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20954);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20955);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20956);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20957);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20958);
        objectArray[43] = Long.TYPE;
        6K.k[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20959);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20960);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20961);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20962);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20963);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20964);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20965);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20966);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20967);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20968);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20969);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20970);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20971);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20972);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20973);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20974);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20975);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20976);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20977);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20978);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20979);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20980);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20981);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20982);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20983);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20984);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20985);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20986);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20987);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20988);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20989);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20990);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20991);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20992);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20993);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20994);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20995);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20996);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20997);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20998);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 20999);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21000);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21001);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21002);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21003);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21004);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21005);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21006);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21007);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21008);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21009);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21010);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21011);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21012);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21013);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21014);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21015);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21016);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21017);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21018);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21019);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21020);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21021);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21022);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21023);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21024);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21025);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21026);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21027);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21028);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21029);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21030);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21031);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21032);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21033);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21034);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21035);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21036);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21037);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21038);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21039);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21040);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21041);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21042);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21043);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21044);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21045);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21046);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21047);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21048);
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21049);
        objectArray[134] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21050);
        objectArray[135] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21051);
        objectArray[136] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21052);
        objectArray[137] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21053);
        objectArray[138] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21054);
        objectArray[139] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21055);
        objectArray[140] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21056);
        objectArray[141] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21057);
        objectArray[142] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21058);
        objectArray[143] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21059);
        objectArray[144] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21060);
        objectArray[145] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21061);
        objectArray[146] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21062);
        objectArray[147] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21063);
        objectArray[148] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21064);
        objectArray[149] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21065);
        objectArray[150] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21066);
        objectArray[151] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21067);
        objectArray[152] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21068);
        objectArray[153] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21069);
        objectArray[154] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21070);
        objectArray[155] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21071);
        objectArray[156] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21072);
        objectArray[157] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21073);
        objectArray[158] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21074);
        objectArray[159] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21075);
        objectArray[160] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21076);
        objectArray[161] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21077);
        objectArray[162] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21078);
        objectArray[163] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21079);
        objectArray[164] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21080);
        objectArray[165] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21081);
        objectArray[166] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21082);
        objectArray[167] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21083);
        objectArray[168] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21084);
        objectArray[169] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21085);
        objectArray[170] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21086);
        objectArray[171] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21087);
        Object[] objectArray2 = objectArray;
        objectArray[172] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21088);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 6K.e(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                6K.j[n] = clazz = Class.forName(k[n]);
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
        Field field = 6K.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 6K.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 6K.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = 6K.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6K.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6K.c(clazz3, string2, clazz2)) != null) {
                    6K.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6K.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6K.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21089))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6K.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35546), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21090)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 6K.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 6K.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 6K.e(l, l2);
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
                clazz3 = 6K.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 6K.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6K.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        6K.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21091))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6K.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35547), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6K.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6K.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21092))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6K.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6K.class, 35548), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21093)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21094));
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
            if (c == 'i' || c == '\u00e5' || c == '\u00d3' || c == 'w') {
                field = 6K.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'i' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6K.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e3' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00fe' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21095)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21096)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21097)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 6K.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21098)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21099)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6K.class, 21100)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6K.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(6K.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

