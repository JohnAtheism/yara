/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0L;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.38;
import dev.krypton.3h;
import dev.krypton.4X;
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
import net.minecraft.class_11908;
import net.minecraft.class_11909;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 8b
extends 0L {
    private final 4X 5;
    private static final 2l 0d;
    private static final float 0_ = 4.0f;
    private static final float 3 = 2.0f;
    public static final double 4 = 40.0;
    public boolean 2K;
    public double 1;
    public double 7;
    public float 0;
    private double 20;
    private String 0O;
    private static final long a;
    private static final long[] d;
    private static final Integer[] e;
    private static final Map f;
    private static final Object[] j;
    private static final String[] k;
    private static transient /* synthetic */ String iDnIncfAGh = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 8b(5M m, 4q q, long l, int n) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46479))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46480));
        super(m, q, l2, n);
        8b.c("T", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8b.class, 2627)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46481)), (long)l);
        8b.c("T", (Object)this, (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8b.class, 885)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46482)), (long)l);
        8b.c("T", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8b.class, 2628)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46483)), (long)l);
        8b.c("T", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28488)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46484)), (long)l);
        this.5 = (4X)q;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    protected void 7(Object[] var1_1) {
        block23: {
            block22: {
                block18: {
                    block17: {
                        block16: {
                            var4_2 = (Long)var1_1[3];
                            var3_3 = (Integer)var1_1[1];
                            var6_4 = (3h)var1_1[0];
                            var2_5 = (Integer)var1_1[2];
                            var7_6 = ((Float)var1_1[4]).floatValue();
                            v0 = var4_2;
                            var8_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46485))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46486));
                            var10_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46487))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46488));
                            var12_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46489))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46490));
                            var14_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46491))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46492));
                            var16_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46493))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46494));
                            var18_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46495))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46496));
                            var20_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46497))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46498));
                            var22_14 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46499))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46500));
                            var24_15 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46501))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46502));
                            var26_16 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46503))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46504));
                            var28_17 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46505))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46506));
                            var30_18 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46507))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46508));
                            var32_19 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46509))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46510));
                            var34_20 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46511))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46512));
                            var36_21 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46513))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46514));
                            var38_22 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46515))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46516));
                            var40_23 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46517))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46518));
                            v1 = new Object[1];
                            v1[0] = var20_13;
                            var47_24 = 8b.c("\u00c8", (Object)this, (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46519)), (long)var4_2) + 8b.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8b.class, 5471)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46520)) ^ var4_2));
                            v2 = 38.9();
                            v3 = new Object[1];
                            v3[0] = var26_16;
                            var48_25 = 8b.c("\u00c8", (Object)this, (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46521)), (long)var4_2) - 8b.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8b.class, 5472)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46522)) ^ var4_2));
                            v4 = new Object[1];
                            v4[0] = var18_12;
                            v5 = new Object[1];
                            v5[0] = var38_22;
                            v6 = new Object[1];
                            v6[0] = var34_20;
                            v7 = new Object[1];
                            v7[0] = var38_22;
                            var49_26 = (8b.c("\u00c8", (Object)8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46523)), (long)var4_2), (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46524)), (long)var4_2) - 8b.c("\u00c8", (Object)8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46525)), (long)var4_2), (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46526)), (long)var4_2)) / (8b.c("\u00c8", (Object)8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46527)), (long)var4_2), (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46528)), (long)var4_2) - 8b.c("\u00c8", (Object)8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46529)), (long)var4_2), (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46530)), (long)var4_2));
                            var49_26 = 8b.c("l", (double)var49_26, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8b.class, 2629)), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8b.class, 2630)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46531)), (long)var4_2);
                            8b.c("T", (Object)this, (double)(( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8b.class, 2631)) + var49_26 * (double)var48_25), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46532)), (long)var4_2);
                            var46_27 = v2;
                            8b.c("T", (Object)this, (double)8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46533)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46534)), (long)var4_2);
                            var51_28 = var7_6 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8b.class, 886));
                            try {
                                try {
                                    v8 = this;
                                    if (var46_27 == null) break block16;
                                    if (8b.c("\u00de", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46535)), (long)var4_2) == false) {
                                    }
                                    ** GOTO lbl77
                                }
                                catch (2Q v9) {
                                    throw 8b.a(v9);
                                }
                                v8 = this;
                            }
                            catch (2Q v10) {
                                throw 8b.a(v10);
                            }
                        }
                        try {
                            v11 = new Object[3];
                            v11[2] = (double)var2_5;
                            v11[1] = (double)var3_3;
                            v11[0] = var12_9;
                            if (8b.c("\u00c8", (Object)v8, (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46536)), (long)var4_2) == false) break block17;
lbl77:
                            // 2 sources

                            v12 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8b.class, 887);
                            break block18;
                        }
                        catch (2Q v13) {
                            throw 8b.a(v13);
                        }
                    }
                    v12 = var52_29 = ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8b.class, 888));
                }
                if (var4_2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46537))) {
                    block19: {
                        block20: {
                            block21: {
                                try {
                                    try {
                                        v14 = this;
                                        v15 = this;
                                        if (var46_27 == null) break block19;
                                        v16 = new Object[4];
                                        v16[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8b.class, 2632);
                                        v16[2] = var30_18;
                                        v16[1] = (double)var52_29;
                                        v16[0] = (double)8b.c("\u00de", (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46538)), (long)var4_2);
                                        8b.c("T", (Object)v14, (float)((float)8b.c("l", (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46539)), (long)var4_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46540)), (long)var4_2);
                                        v14 = this;
                                        if (var4_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46541))) break block20;
                                        if (!(8b.c("l", (float)(8b.c("\u00de", (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46542)), (long)var4_2) - var52_29), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46543)), (long)var4_2) < ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8b.class, 889)))) break block21;
                                    }
                                    catch (2Q v17) {
                                        throw 8b.a(v17);
                                    }
                                    8b.c("T", (Object)this, (float)var52_29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46544)), (long)var4_2);
                                }
                                catch (2Q v18) {
                                    throw 8b.a(v18);
                                }
                            }
                            v14 = this;
                        }
                        v15 = this;
                    }
                    8b.c("T", (Object)v14, (float)8b.c("l", (float)8b.c("\u00de", (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46545)), (long)var4_2), (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8b.class, 890)), (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8b.class, 891)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46546)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46547)), (long)var4_2);
                }
                v19 = new Object[1];
                v19[0] = var24_15;
                v20 = new Object[1];
                v20[0] = var36_21;
                var53_30 = (double)(8b.c("\u00c8", (Object)this, (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46548)), (long)var4_2) + 8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46549)), (long)var4_2) + 8b.c("\u00c8", (Object)this, (Object)v20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46550)), (long)var4_2)) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8b.class, 2633)) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8b.class, 2634));
                v21 = new Object[1];
                v21[0] = var20_13;
                var55_31 = (double)8b.c("\u00c8", (Object)this, (Object)v21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46552)), (long)var4_2) + 8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46553)), (long)var4_2);
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46551)) <= var4_2) ** GOTO lbl154
                try {
                    try {
                        v22 = var6_4;
                        v23 = 8b.c("\u00d4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46554)), (long)var4_2);
                        v24 = (double)var47_24;
                        v25 = var53_30;
                        v26 = (double)(var47_24 + var48_25);
                        v27 = var53_30;
                        v28 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8b.class, 2635);
                        if (var46_27 == null) break block22;
                        v29 = new Object[7];
                        v29[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8b.class, 2636);
                        v29[5] = v27 + v28;
                        v29[4] = var32_19;
                        v29[3] = v26;
                        v29[2] = v25;
                        v29[1] = v24;
                        v29[0] = v23;
                        8b.c("\u00c8", (Object)v22, (Object)v29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46555)), (long)var4_2);
lbl154:
                        // 2 sources

                        if (!(var55_31 > (double)var47_24 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8b.class, 2637)))) break block23;
                    }
                    catch (2Q v30) {
                        throw 8b.a(v30);
                    }
                    v22 = var6_4;
                    v23 = 8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46556)), (long)var4_2);
                    v24 = (double)var47_24;
                    v25 = var53_30;
                    v26 = var55_31;
                    v27 = var53_30 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8b.class, 2638));
                    v28 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8b.class, 2639);
                }
                catch (2Q v31) {
                    throw 8b.a(v31);
                }
            }
            var42_32 = v28;
            var44_33 = v27;
            v32 = new Object[7];
            v32[6] = var42_32;
            v32[5] = var44_33;
            v32[4] = var32_19;
            v32[3] = v26;
            v32[2] = v25;
            v32[1] = v24;
            v32[0] = v23;
            8b.c("\u00c8", (Object)v22, (Object)v32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46557)), (long)var4_2);
        }
        v33 = new Object[1];
        v33[0] = var40_23;
        var57_34 = 8b.c("\u00c8", (Object)this, (Object)v33, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46558)), (long)var4_2);
        v34 = new Object[1];
        v34[0] = var28_17;
        v35 = new Object[3];
        v35[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8b.class, 2640);
        v35[1] = var8_7;
        v35[0] = (double)8b.c("\u00c8", (Object)this, (Object)v34, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46559)), (long)var4_2);
        var58_35 = 8b.c("\u00c8", (Object)var6_4, (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46560)), (long)var4_2);
        v36 = new Object[2];
        v36[1] = var57_34;
        v36[0] = var14_10;
        var60_36 = 8b.c("\u00c8", (Object)var6_4, (Object)v36, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46561)), (long)var4_2);
        v37 = new Object[1];
        v37[0] = var20_13;
        v38 = new Object[1];
        v38[0] = var26_16;
        var62_37 = (int)((double)(8b.c("\u00c8", (Object)this, (Object)v37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46562)), (long)var4_2) + 8b.c("\u00c8", (Object)this, (Object)v38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46563)), (long)var4_2)) - var60_36 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8b.class, 2641)));
        v39 = new Object[1];
        v39[0] = var16_11;
        v40 = new Object[1];
        v40[0] = var20_13;
        v41 = new Object[3];
        v41[2] = (double)(var62_37 - 8b.c("\u00c8", (Object)this, (Object)v40, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46565)), (long)var4_2) - 8b.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8b.class, 5473)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46566)) ^ var4_2)));
        v41[1] = 8b.c("\u00c8", (Object)this, (Object)v39, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46564)), (long)var4_2);
        v41[0] = var22_14;
        v42 = new Object[1];
        v42[0] = var20_13;
        v43 = new Object[5];
        v43[4] = 8b.c("\u00d4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46570)), (long)var4_2);
        v43[3] = var10_8;
        v43[2] = (double)var58_35;
        v43[1] = (double)(8b.c("\u00c8", (Object)this, (Object)v42, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46568)), (long)var4_2) + 8b.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8b.class, 5474)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46569)) ^ var4_2)));
        v43[0] = 8b.c("\u00c8", (Object)var6_4, (Object)v41, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46567)), (long)var4_2);
        8b.c("\u00c8", (Object)var6_4, (Object)v43, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46571)), (long)var4_2);
        v44 = new Object[5];
        v44[4] = 8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46572)), (long)var4_2);
        v44[3] = var10_8;
        v44[2] = (double)var58_35;
        v44[1] = (double)var62_37;
        v44[0] = var57_34;
        8b.c("\u00c8", (Object)var6_4, (Object)v44, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46573)), (long)var4_2);
    }

    private String 3(Object[] objectArray) {
        long l;
        block9: {
            CallSite callSite;
            8b b;
            block13: {
                Object[] objectArray2;
                CallSite callSite2;
                block10: {
                    long l2;
                    long l3;
                    block11: {
                        CallSite callSite3;
                        block12: {
                            block8: {
                                l = (Long)objectArray[0];
                                long l4 = l = a ^ l;
                                long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46574))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46575));
                                l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46576))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46577));
                                l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46578))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46579));
                                String[] stringArray = 38.9();
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l5;
                                callSite3 = 8b.c("\u00c8", (Object)8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46580)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46581)), (long)l);
                                try {
                                    try {
                                        try {
                                            if (stringArray == null) break block8;
                                            if (callSite3 == 8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46582)), (long)l)) break block9;
                                        }
                                        catch (2Q q) {
                                            throw 8b.a(q);
                                        }
                                        b = this;
                                        callSite2 = callSite3;
                                        objectArray2 = stringArray;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46583)) < l) break block10;
                                        if (objectArray2 == null) break block11;
                                    }
                                    catch (2Q q) {
                                        throw 8b.a(q);
                                    }
                                    8b.c("T", (Object)b, (double)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46584)), (long)l);
                                }
                                catch (2Q q) {
                                    throw 8b.a(q);
                                }
                            }
                            try {
                                b = this;
                                if (8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46585)), (long)l) != 8b.c("\u00d4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46586)), (long)l)) break block12;
                                Object[] objectArray4 = new Object[1];
                                objectArray4[0] = l3;
                                Object[] objectArray5 = new Object[3];
                                objectArray5[2] = l2;
                                objectArray5[1] = (double)8b.c("\u00c8", (Object)8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46587)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46588)), (long)l);
                                objectArray5[0] = (double)callSite3;
                                callSite = 8b.c("\u00c8", (Object)8b.c("\u00c8", (Object)8b.c("\u00c8", (Object)new StringBuilder(), (Object)8b.c("l", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46589)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46590)), (long)l), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28489)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46591)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46592)), (long)l);
                                break block13;
                            }
                            catch (2Q q) {
                                throw 8b.a(q);
                            }
                        }
                        callSite2 = callSite3;
                    }
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l3;
                    Object[] objectArray7 = new Object[3];
                    objectArray7[2] = l2;
                    objectArray2 = objectArray7;
                    objectArray7[1] = (double)8b.c("\u00c8", (Object)8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46593)), (long)l), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46594)), (long)l);
                }
                objectArray2[0] = (double)callSite2;
                callSite = 8b.c("l", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46595)), (long)l);
            }
            8b.c("T", (Object)b, (String)((Object)callSite), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46596)), (long)l);
        }
        return 8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46597)), (long)l);
    }

    private void 0m(Object[] objectArray) {
        double d2 = (Double)objectArray[1];
        long l = (Long)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46598))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46599));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46600))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46601));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46602))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46603));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46604))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46605));
        long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46606))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46607));
        long l8 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46608))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46609));
        long l9 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46610))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46611));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        double d3 = d2 - (double)(8b.c("\u00c8", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46612)), (long)l) + 8b.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8b.class, 5475)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46613)) ^ l)));
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        CallSite callSite = 8b.c("l", (double)(d3 / (double)(8b.c("\u00c8", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46614)), (long)l) - 8b.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8b.class, 5476)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46615)) ^ l)))), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8b.class, 2642)), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8b.class, 2643)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46616)), (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l6;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l8;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l8;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l4;
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = (double)8b.c("\u00c8", (Object)8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46624)), (long)l), (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46625)), (long)l);
        objectArray8[1] = (double)(callSite * (8b.c("\u00c8", (Object)8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46618)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46619)), (long)l) - 8b.c("\u00c8", (Object)8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46620)), (long)l), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46621)), (long)l)) + 8b.c("\u00c8", (Object)8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46622)), (long)l), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46623)), (long)l));
        objectArray8[0] = l9;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = (double)8b.c("l", (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46626)), (long)l);
        objectArray9[0] = l7;
        8b.c("\u00c8", (Object)8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46617)), (long)l), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46627)), (long)l);
    }

    @Override
    public void 6L(Object[] objectArray) {
        Object[] objectArray2;
        8b b;
        block12: {
            long l;
            class_11908 class_119082;
            block10: {
                block11: {
                    long l2 = (Long)objectArray[0];
                    class_119082 = (class_11908)objectArray[1];
                    long l3 = l2;
                    l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46628))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46629));
                    long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46630))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46631));
                    long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46632))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46633));
                    String[] stringArray = 38.9();
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        b = this;
                                        if (stringArray == null) break block10;
                                        if (8b.c("\u00de", (Object)b, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46634)), (long)l2) == false) break block11;
                                    }
                                    catch (2Q q) {
                                        throw 8b.a(q);
                                    }
                                    b = this;
                                    objectArray2 = stringArray;
                                    if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46635))) break block12;
                                    if (objectArray2 == null) break block10;
                                }
                                catch (2Q q) {
                                    throw 8b.a(q);
                                }
                                if (8b.c("\u00de", (Object)8b.c("\u00de", (Object)b, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46636)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46637)), (long)l2) == false) break block11;
                            }
                            catch (2Q q) {
                                throw 8b.a(q);
                            }
                            if (8b.c("\u00c8", (Object)class_119082, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46638)), (long)l2) != 8b.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8b.class, 5477)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46639)) ^ l2))) break block11;
                        }
                        catch (2Q q) {
                            throw 8b.a(q);
                        }
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l5;
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = (double)8b.c("\u00c8", (Object)8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46641)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46642)), (long)l2);
                        objectArray4[0] = l4;
                        8b.c("\u00c8", (Object)8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46640)), (long)l2), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46643)), (long)l2);
                    }
                    catch (2Q q) {
                        throw 8b.a(q);
                    }
                }
                b = this;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = class_119082;
            objectArray2 = objectArray5;
            objectArray5[0] = l;
        }
        super.6L(objectArray2);
    }

    @Override
    public void 2(Object[] objectArray) {
        8b b;
        long l;
        class_11909 class_119092;
        boolean bl;
        block10: {
            block11: {
                Object[] objectArray2;
                8b b2;
                long l2;
                block12: {
                    long l3;
                    block13: {
                        block14: {
                            bl = (Boolean)objectArray[2];
                            l2 = (Long)objectArray[0];
                            class_119092 = (class_11909)objectArray[1];
                            long l4 = l2;
                            long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46644))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46645));
                            l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46646))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46647));
                            long l6 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46648))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46649));
                            l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46650))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46651));
                            String[] stringArray = 38.9();
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                b = this;
                                                if (stringArray == null) break block10;
                                                Object[] objectArray3 = new Object[3];
                                                objectArray3[2] = (double)8b.c("\u00c8", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46653)), (long)l2);
                                                objectArray3[1] = (double)8b.c("\u00c8", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46652)), (long)l2);
                                                objectArray3[0] = l5;
                                                if (8b.c("\u00c8", (Object)b, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46654)), (long)l2) == false) break block11;
                                            }
                                            catch (2Q q) {
                                                throw 8b.a(q);
                                            }
                                            if (8b.c("\u00c8", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46655)), (long)l2) != false) break block11;
                                        }
                                        catch (2Q q) {
                                            throw 8b.a(q);
                                        }
                                        b2 = this;
                                        objectArray2 = stringArray;
                                        if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46656))) break block12;
                                        if (objectArray2 == null) break block13;
                                    }
                                    catch (2Q q) {
                                        throw 8b.a(q);
                                    }
                                    8b.c("T", (Object)b2, (boolean)8b.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8b.class, 5478)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46657)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46658)), (long)l2);
                                    if (8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46659)), (long)l2) != 8b.c("\u00d4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46660)), (long)l2)) break block14;
                                }
                                catch (2Q q) {
                                    throw 8b.a(q);
                                }
                                Object[] objectArray4 = new Object[1];
                                objectArray4[0] = l6;
                                8b.c("l", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46661)), (long)l2);
                            }
                            catch (2Q q) {
                                throw 8b.a(q);
                            }
                        }
                        b2 = this;
                    }
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = (double)8b.c("\u00c8", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46662)), (long)l2);
                    objectArray2 = objectArray5;
                    objectArray5[0] = l3;
                }
                8b.c("\u00c8", (Object)b2, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46663)), (long)l2);
            }
            b = this;
        }
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = bl;
        objectArray6[1] = class_119092;
        objectArray6[0] = l;
        super.2(objectArray6);
    }

    @Override
    public void 4(Object[] objectArray) {
        Object[] objectArray2;
        8b b;
        block12: {
            long l;
            class_11909 class_119092;
            block10: {
                block11: {
                    long l2 = (Long)objectArray[0];
                    class_119092 = (class_11909)objectArray[1];
                    long l3 = l2;
                    long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46664))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46665));
                    l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46666))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46667));
                    String[] stringArray = 38.9();
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        b = this;
                                        if (stringArray == null) break block10;
                                        if (8b.c("\u00de", (Object)b, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46668)), (long)l2) == false) break block11;
                                    }
                                    catch (2Q q) {
                                        throw 8b.a(q);
                                    }
                                    if (8b.c("\u00c8", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46669)), (long)l2) != false) break block11;
                                }
                                catch (2Q q) {
                                    throw 8b.a(q);
                                }
                                b = this;
                                objectArray2 = stringArray;
                                if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46670))) break block12;
                                if (objectArray2 == null) break block10;
                            }
                            catch (2Q q) {
                                throw 8b.a(q);
                            }
                            8b.c("T", (Object)b, (boolean)8b.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8b.class, 5479)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46671)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46672)), (long)l2);
                            if (8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46673)), (long)l2) != 8b.c("\u00d4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46674)), (long)l2)) break block11;
                        }
                        catch (2Q q) {
                            throw 8b.a(q);
                        }
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l4;
                        8b.c("l", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46675)), (long)l2);
                    }
                    catch (2Q q) {
                        throw 8b.a(q);
                    }
                }
                b = this;
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = class_119092;
            objectArray2 = objectArray4;
            objectArray4[0] = l;
        }
        super.4(objectArray2);
    }

    @Override
    public void 8(Object[] objectArray) {
        8b b;
        long l;
        block4: {
            block5: {
                long l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46676))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46677));
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46678))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46679));
                String[] stringArray = 38.9();
                try {
                    try {
                        b = this;
                        if (stringArray == null) break block4;
                        8b.c("T", (Object)b, (boolean)8b.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8b.class, 5480)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46680)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46681)), (long)l2);
                        if (8b.c("\u00de", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46682)), (long)l2) != 8b.c("\u00d4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46683)), (long)l2)) break block5;
                    }
                    catch (2Q q) {
                        throw 8b.a(q);
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    8b.c("l", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46684)), (long)l2);
                }
                catch (2Q q) {
                    throw 8b.a(q);
                }
            }
            b = this;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        super.8(objectArray3);
    }

    @Override
    public void 6(Object[] objectArray) {
        8b b;
        long l;
        double d2;
        class_11909 class_119092;
        double d3;
        block5: {
            block6: {
                d3 = (Double)objectArray[1];
                long l2 = (Long)objectArray[3];
                class_119092 = (class_11909)objectArray[0];
                d2 = (Double)objectArray[2];
                long l3 = l2;
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46685))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46686));
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46687))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46688));
                String[] stringArray = 38.9();
                try {
                    try {
                        b = this;
                        if (stringArray == null) break block5;
                        if (8b.c("\u00de", (Object)b, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46689)), (long)l2) != false) {
                        }
                        break block6;
                    }
                    catch (2Q q) {
                        throw 8b.a(q);
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = (double)8b.c("\u00c8", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46690)), (long)l2);
                    objectArray2[0] = l4;
                    8b.c("\u00c8", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46691)), (long)l2);
                }
                catch (2Q q) {
                    throw 8b.a(q);
                }
            }
            b = this;
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = l;
        objectArray3[2] = d2;
        objectArray3[1] = d3;
        objectArray3[0] = class_119092;
        super.6(objectArray3);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                8b.a = dev.krypton.d.a(-1935295965232199392L, 5790385613858530637L, MethodHandles.lookup().lookupClass()).a(168199417294927L);
                var11 = 8b.a ^ 85941691753409L;
                var13_1 = (var11 ^ 23255841372590890L) & -4825187572267089923L;
                8b.j = new Object[96];
                8b.k = new String[96];
                8b.b();
                8b.f = new HashMap<K, V>(13);
                var0_2 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var11 >>> 56);
                for (var1_3 = 1; var1_3 < 8; ++var1_3) {
                    v2 = v2;
                    v2[var1_3] = (byte)(var11 << var1_3 * 8 >>> 56);
                }
                var0_2.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var6_4 = new long[12];
                var3_5 = 0;
                var4_6 = "w\u00f6\u001fXv\u00ca\u0099{\u001c?\u00b0\u00c2r<g\u00ab\u00a9\u00ccs\u00cd\u0015\"&\"\u00ac\u00c5O\u00d4\u00e6\u00ac\u00a69i\u00b2\u00d1\u008f\u00d3\u0002\u00f2\u00c9\u00e7\u00aa\u00046'\u00d9T\u0095\u00b2D|\u0081\u00e7\u00fag\u00df\u0003}o\u00fe\u001a\u0097\u00c2\u0000\u00b0\u00d5\u00987\u00ff\u00c8\u0007\u00db\u00f6\u00b15p5\u00cc\u0002\u008e";
                var5_7 = "w\u00f6\u001fXv\u00ca\u0099{\u001c?\u00b0\u00c2r<g\u00ab\u00a9\u00ccs\u00cd\u0015\"&\"\u00ac\u00c5O\u00d4\u00e6\u00ac\u00a69i\u00b2\u00d1\u008f\u00d3\u0002\u00f2\u00c9\u00e7\u00aa\u00046'\u00d9T\u0095\u00b2D|\u0081\u00e7\u00fag\u00df\u0003}o\u00fe\u001a\u0097\u00c2\u0000\u00b0\u00d5\u00987\u00ff\u00c8\u0007\u00db\u00f6\u00b15p5\u00cc\u0002\u008e".length();
                var2_8 = 0;
                while (true) {
                    var7_9 = var4_6.substring(var2_8, var2_8 += 8).getBytes("ISO-8859-1");
                    v3 = var6_4;
                    v4 = var3_5++;
                    v5 = ((long)var7_9[0] & 255L) << 56 | ((long)var7_9[1] & 255L) << 48 | ((long)var7_9[2] & 255L) << 40 | ((long)var7_9[3] & 255L) << 32 | ((long)var7_9[4] & 255L) << 24 | ((long)var7_9[5] & 255L) << 16 | ((long)var7_9[6] & 255L) << 8 | (long)var7_9[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl31:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_8 < var5_7) ** continue;
                    var4_6 = "\\\u00c9A\u00ebY\u0000\u00dcI\u00eb\u0001\u00c4\nE\u00e9!4";
                    var5_7 = "\\\u00c9A\u00ebY\u0000\u00dcI\u00eb\u0001\u00c4\nE\u00e9!4".length();
                    var2_8 = 0;
                    while (true) {
                        var7_9 = var4_6.substring(var2_8, var2_8 += 8).getBytes("ISO-8859-1");
                        v3 = var6_4;
                        v4 = var3_5++;
                        v5 = ((long)var7_9[0] & 255L) << 56 | ((long)var7_9[1] & 255L) << 48 | ((long)var7_9[2] & 255L) << 40 | ((long)var7_9[3] & 255L) << 32 | ((long)var7_9[4] & 255L) << 24 | ((long)var7_9[5] & 255L) << 16 | ((long)var7_9[6] & 255L) << 8 | (long)var7_9[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl44:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_8 < var5_7) ** continue;
                    break block9;
                    break;
                }
            }
            var8_10 = v5;
            var10_11 = var0_2.doFinal(new byte[]{(byte)(var8_10 >>> 56), (byte)(var8_10 >>> 48), (byte)(var8_10 >>> 40), (byte)(var8_10 >>> 32), (byte)(var8_10 >>> 24), (byte)(var8_10 >>> 16), (byte)(var8_10 >>> 8), (byte)var8_10});
            v7 = ((long)var10_11[0] & 255L) << 56 | ((long)var10_11[1] & 255L) << 48 | ((long)var10_11[2] & 255L) << 40 | ((long)var10_11[3] & 255L) << 32 | ((long)var10_11[4] & 255L) << 24 | ((long)var10_11[5] & 255L) << 16 | ((long)var10_11[6] & 255L) << 8 | (long)var10_11[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl57:
                // 1 sources

                ** continue;
            }
        }
        8b.d = var6_4;
        8b.e = new Integer[12];
        8b.0d = new 2l((int)8b.a("u", (int)14726, (long)(3653365186158679480L ^ var11)), (int)8b.a("u", (int)1559, (long)(2881647284428761640L ^ var11)), (int)8b.a("u", (int)24589, (long)(7829898375736757306L ^ var11)), (int)8b.a("u", (int)21530, (long)(2356910030379694112L ^ var11)), var13_1);
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46692))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8b.class, 5481));
        if (e[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = d[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])f.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28490)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28491)), new IvParameterSpec(new byte[8])};
                    f.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28492), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8b.class, 5482))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8b.class, 5483))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8b.class, 5484))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8b.class, 5485));
            8b.e[n2] = n3;
        }
        return e[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 8b.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28493)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28494)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28495)) + methodType.toString(), exception);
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
            case 0 -> 19;
            case 1 -> 59;
            case 2 -> 48;
            case 3 -> 39;
            case 4 -> 44;
            case 5 -> 24;
            case 6 -> 43;
            case 7 -> 20;
            case 8 -> 36;
            case 9 -> 25;
            case 10 -> 57;
            case 11 -> 49;
            case 12 -> 16;
            case 13 -> 54;
            case 14 -> 7;
            case 15 -> 55;
            case 16 -> 58;
            case 17 -> 45;
            case 18 -> 31;
            case 19 -> 35;
            case 20 -> 34;
            case 21 -> 46;
            case 22 -> 47;
            case 23 -> 13;
            case 24 -> 27;
            case 25 -> 17;
            case 26 -> 32;
            case 27 -> 0;
            case 28 -> 18;
            case 29 -> 42;
            case 30 -> 15;
            case 31 -> 60;
            case 32 -> 14;
            case 33 -> 62;
            case 34 -> 30;
            case 35 -> 38;
            case 36 -> 50;
            case 37 -> 10;
            case 38 -> 29;
            case 39 -> 23;
            case 40 -> 41;
            case 41 -> 4;
            case 42 -> 1;
            case 43 -> 52;
            case 44 -> 6;
            case 45 -> 9;
            case 46 -> 40;
            case 47 -> 28;
            case 48 -> 53;
            case 49 -> 37;
            case 50 -> 8;
            case 51 -> 33;
            case 52 -> 5;
            case 53 -> 26;
            case 54 -> 56;
            case 55 -> 61;
            case 56 -> 22;
            case 57 -> 63;
            case 58 -> 11;
            case 59 -> 12;
            case 60 -> 51;
            case 61 -> 21;
            case 62 -> 3;
            default -> 2;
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
        8b.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28496);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28497);
        objectArray[2] = Void.TYPE;
        8b.k[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28498);
        objectArray[3] = Boolean.TYPE;
        8b.k[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28499);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28500);
        objectArray[5] = Double.TYPE;
        8b.k[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28501);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28502);
        objectArray[7] = Float.TYPE;
        8b.k[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28503);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28504);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28505);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28506);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28507);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28508);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28509);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28510);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28511);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28512);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28513);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28514);
        objectArray[19] = Integer.TYPE;
        8b.k[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28515);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28516);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28517);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28518);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28519);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28520);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28521);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28522);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28523);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28524);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28525);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28526);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28527);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28528);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28529);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28530);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28531);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28532);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28533);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28534);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28535);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28536);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28537);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28538);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28539);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28540);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28541);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28542);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28543);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28544);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28545);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28546);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28547);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28548);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28549);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28550);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28551);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28552);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28553);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28554);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28555);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28556);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28557);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28558);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28559);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28560);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28561);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28562);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28563);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28564);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28565);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28566);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28567);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28568);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28569);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28570);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28571);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28572);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28573);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28574);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28575);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28576);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28577);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28578);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28579);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28580);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28581);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28582);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28583);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28584);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28585);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28586);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28587);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28588);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28589);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28590);
        Object[] objectArray2 = objectArray;
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28591);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 8b.e(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                8b.j[n] = clazz = Class.forName(k[n]);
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
        Field field = 8b.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 8b.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 8b.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = 8b.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 8b.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 8b.c(clazz3, string2, clazz2)) != null) {
                    8b.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 8b.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        8b.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28592))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 8b.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46693), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28593)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 8b.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 8b.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 8b.e(l, l2);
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
                clazz3 = 8b.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 8b.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 8b.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        8b.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28594))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 8b.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46694), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 8b.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        8b.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28595))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 8b.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8b.class, 46695), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28596)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28597));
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
            if (c == '\u00de' || c == 'T' || c == '\u00d4' || c == '\u00cc') {
                field = 8b.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00de' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 8b.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c8' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'l' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28598)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28599)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28600)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 8b.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28601)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28602)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8b.class, 28603)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(8b.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(8b.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

