/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.1L;
import dev.krypton.25;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.30;
import dev.krypton.4X;
import dev.krypton.4e;
import dev.krypton.4j;
import dev.krypton.4r;
import dev.krypton.5Q;
import dev.krypton.6n;
import dev.krypton.7G;
import dev.krypton.9f;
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
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1799;
import net.minecraft.class_1935;
import net.minecraft.class_332;
import net.minecraft.class_3414;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 1i
implements 4r {
    private static final int 0;
    private static final float 3X = 68.0f;
    private static final float 3a = 16.0f;
    private static final float 5 = 0.9f;
    private static final float 3d = 0.72f;
    private static final float 3W = 0.35f;
    private static final class_1799 3y;
    private static final class_1799 3z;
    private static final class_1799 3c;
    private static final class_1799 3;
    private static final class_1799 3k;
    private static final class_1799 39;
    private final 4j 3O;
    private final 4X 4;
    private final 4e 9;
    private final 4j 7;
    private final List 3Y;
    private final Queue 33;
    private final float[] 3H;
    private final 2l 6;
    private final 2l 8;
    private final 2l 2;
    private final 2l 1;
    private int 3g;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String PNyyPudXzB = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    1i(4j j, 4X x, 4e e, int n, char c, int n2, 4j j2) {
        long l = ((long)n << 32 | (long)c << 48 >>> 32 | (long)n2 << 48 >>> 48) ^ a;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3394))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3395));
        this.3Y = new CopyOnWriteArrayList();
        this.33 = new ConcurrentLinkedQueue();
        this.3H = new float[1i.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1i.class, 407)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3396)) ^ l))];
        this.6 = new 2l(0, 0, 0, 0, l2);
        this.8 = new 2l(0, 0, 0, 0, l2);
        this.2 = new 2l(0, 0, 0, 0, l2);
        this.1 = new 2l(0, 0, 0, 0, l2);
        this.3O = j;
        this.4 = x;
        this.9 = e;
        this.7 = j2;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void 4(Object[] var1_1) {
        block69: {
            block84: {
                block68: {
                    block67: {
                        block83: {
                            block66: {
                                block65: {
                                    block64: {
                                        block63: {
                                            block62: {
                                                block61: {
                                                    block60: {
                                                        block59: {
                                                            block58: {
                                                                block57: {
                                                                    var3_2 = (Long)var1_1[4];
                                                                    var6_3 = (class_332)var1_1[1];
                                                                    var5_4 = ((Integer)var1_1[3]).intValue();
                                                                    var7_5 = (6n)var1_1[0];
                                                                    var2_6 = (Integer)var1_1[2];
                                                                    v0 = var3_2;
                                                                    var8_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3397))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3398));
                                                                    var10_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3399))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3400));
                                                                    var12_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3401))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3402));
                                                                    var14_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3403))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3404));
                                                                    var16_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3405))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3406));
                                                                    var18_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3407))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3408));
                                                                    var20_13 = 7G.1();
                                                                    v1 = new Object[1];
                                                                    v1[0] = var10_8;
                                                                    1i.b("\u00e9", (Object)this, (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3409)), (long)var3_2);
                                                                    while (1i.b("\u00e9", (Object)1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3410)), (long)var3_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3411)), (long)var3_2) < 5) {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    v2 = this;
                                                                                    v3 = var20_13;
                                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3412)) >= var3_2) {
                                                                                        if (v3 != null) break block57;
                                                                                        v3 = var20_13;
                                                                                    }
                                                                                    if (v3 != null) break block57;
                                                                                }
                                                                                catch (2Q v4) {
                                                                                    throw 1i.a(v4);
                                                                                }
                                                                                if (1i.b("\u00e9", (Object)1i.b("m", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3413)), (long)var3_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3414)), (long)var3_2) != false) break;
                                                                            }
                                                                            catch (2Q v5) {
                                                                                throw 1i.a(v5);
                                                                            }
                                                                            1i.b("\u00e9", (Object)1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3415)), (long)var3_2), (Object)((5Q)1i.b("\u00e9", (Object)1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3416)), (long)var3_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3417)), (long)var3_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3418)), (long)var3_2);
                                                                            if (var20_13 == null) continue;
                                                                        }
                                                                        catch (2Q v6) {
                                                                            throw 1i.a(v6);
                                                                        }
                                                                        if (var3_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3419))) {
                                                                            break;
                                                                        }
                                                                        break block58;
                                                                    }
                                                                    1i.b("J", (Object)this, (int)1i.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1i.class, 408)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3420)) ^ var3_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3421)), (long)var3_2);
                                                                    v2 = this;
                                                                }
                                                                try {
                                                                    if (1i.b("\u00e9", (Object)1i.b("m", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3422)), (long)var3_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3423)), (long)var3_2) != false) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (2Q v7) {
                                                                    throw 1i.a(v7);
                                                                }
                                                            }
                                                            var21_14 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 10);
                                                            var22_15 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 11);
                                                            var23_16 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 12);
                                                            v8 = new Object[1];
                                                            v8[0] = var14_10;
                                                            var24_17 = (30)1i.b("\u00e9", (Object)1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3424)), (long)var3_2), (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3425)), (long)var3_2);
                                                            try {
                                                                try {
                                                                    v9 = var24_17;
                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3426)) <= var3_2 || var20_13 != null) break block59;
                                                                    if (v9 != 1i.b("\u00b5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3427)), (long)var3_2)) {
                                                                    }
                                                                    ** GOTO lbl78
                                                                }
                                                                catch (2Q v10) {
                                                                    throw 1i.a(v10);
                                                                }
                                                                v9 = var24_17;
                                                            }
                                                            catch (2Q v11) {
                                                                throw 1i.a(v11);
                                                            }
                                                        }
                                                        try {
                                                            if (v9 != 1i.b("\u00b5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3428)), (long)var3_2)) break block60;
lbl78:
                                                            // 2 sources

                                                            v12 = 1;
                                                            break block61;
                                                        }
                                                        catch (2Q v13) {
                                                            throw 1i.a(v13);
                                                        }
                                                    }
                                                    v12 = 0;
                                                }
                                                var25_18 = v12;
                                                try {
                                                    try {
                                                        v14 = var24_17;
                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3429)) <= var3_2 || var20_13 != null) break block62;
                                                        if (v14 != 1i.b("\u00b5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3430)), (long)var3_2)) {
                                                        }
                                                        ** GOTO lbl102
                                                    }
                                                    catch (2Q v15) {
                                                        throw 1i.a(v15);
                                                    }
                                                    v14 = var24_17;
                                                }
                                                catch (2Q v16) {
                                                    throw 1i.a(v16);
                                                }
                                            }
                                            try {
                                                if (v14 != 1i.b("\u00b5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3431)), (long)var3_2)) break block63;
lbl102:
                                                // 2 sources

                                                v17 = true;
                                                break block64;
                                            }
                                            catch (2Q v18) {
                                                throw 1i.a(v18);
                                            }
                                        }
                                        v17 = false;
                                    }
                                    var26_19 = v17;
                                    var27_20 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 13);
                                    try {
                                        v19 = var25_18;
                                        if (var20_13 != null) break block65;
                                        if (v19 == 0) break block66;
                                    }
                                    catch (2Q v20) {
                                        throw 1i.a(v20);
                                    }
                                    v19 = var2_6;
                                }
                                v21 = (float)v19 - var21_14 - var27_20;
                                break block83;
                            }
                            v21 = var27_20;
                        }
                        var28_21 = v21;
                        try {
                            v22 = var26_19;
                            if (var20_13 != null) break block67;
                            if (!v22) break block68;
                        }
                        catch (2Q v23) {
                            throw 1i.a(v23);
                        }
                        v22 = var5_4;
                    }
                    v24 = (float)v22 - var22_15 - var27_20;
                    break block84;
                }
                v24 = var27_20;
            }
            var29_22 /* !! */  = v24;
            var30_23 = (double)1i.b("\u00e9", (Object)1i.b("\u00e9", (Object)1i.b("a", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3432)), (long)var3_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3433)), (long)var3_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3434)), (long)var3_2);
            var32_24 = 0;
            for (var33_25 = 0; var33_25 < 1i.b("\u00e9", (Object)1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3435)), (long)var3_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3436)), (long)var3_2); ++var33_25) {
                block82: {
                    block81: {
                        block80: {
                            block78: {
                                block79: {
                                    block85: {
                                        block77: {
                                            block76: {
                                                block75: {
                                                    block74: {
                                                        block73: {
                                                            block70: {
                                                                block71: {
                                                                    var34_26 = (5Q)1i.b("\u00e9", (Object)1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3437)), (long)var3_2), (int)var33_25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3438)), (long)var3_2);
                                                                    v25 = new Object[2];
                                                                    v25[1] = var18_12;
                                                                    v25[0] = 1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3439)), (long)var3_2);
                                                                    1i.b("\u00e9", (Object)var34_26, (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3440)), (long)var3_2);
                                                                    if (var20_13 != null) break block69;
                                                                    v26 = new Object[2];
                                                                    v26[1] = 1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3441)), (long)var3_2);
                                                                    v26[0] = var16_11;
                                                                    var35_27 = 1i.b("\u00e9", (Object)var34_26, (Object)v26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3442)), (long)var3_2);
                                                                    try {
                                                                        try {
                                                                            v27 = var35_27;
                                                                            if (var20_13 != null) break block70;
                                                                            v28 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 14);
                                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3443)) < var3_2) break block71;
                                                                            if (v27 <= v28) {
                                                                                continue;
                                                                            }
                                                                        }
                                                                        catch (2Q v29) {
                                                                            throw 1i.a(v29);
                                                                        }
                                                                    }
                                                                    catch (2Q v30) {
                                                                        throw 1i.a(v30);
                                                                    }
                                                                    v31 = var21_14 + var27_20;
                                                                    v28 = ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 15)) - 1i.b("m", (Object)var34_26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3444)), (long)var3_2);
                                                                }
                                                                v27 = v31 * v28;
                                                            }
                                                            var36_28 = v27;
                                                            try {
                                                                try {
                                                                    v32 = var34_26;
                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3445)) < var3_2 || var20_13 != null) break block73;
                                                                    if (1i.b("m", (Object)v32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3446)), (long)var3_2) == false) break block74;
                                                                }
                                                                catch (2Q v33) {
                                                                    throw 1i.a(v33);
                                                                }
                                                                v32 = var34_26;
                                                            }
                                                            catch (2Q v34) {
                                                                throw 1i.a(v34);
                                                            }
                                                        }
                                                        try {
                                                            if (1i.b("m", (Object)v32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3447)), (long)var3_2) != null) break block74;
                                                            v35 = 1;
                                                            break block75;
                                                        }
                                                        catch (2Q v36) {
                                                            throw 1i.a(v36);
                                                        }
                                                    }
                                                    v35 = 0;
                                                }
                                                var37_29 = v35;
                                                try {
                                                    v37 = var37_29;
                                                    if (var20_13 != null) break block76;
                                                    if (v37 == 0) break block77;
                                                }
                                                catch (2Q v38) {
                                                    throw 1i.a(v38);
                                                }
                                                v37 = var2_6;
                                            }
                                            v39 = ((float)v37 - var21_14) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 16));
                                            break block85;
                                        }
                                        v39 = var28_21;
                                    }
                                    var38_30 = v39;
                                    try {
                                        try {
                                            v40 = var37_29;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3448)) < var3_2 || var20_13 != null) break block78;
                                            if (v40 == 0) break block79;
                                        }
                                        catch (2Q v41) {
                                            throw 1i.a(v41);
                                        }
                                        v42 = var38_30;
                                        break block80;
                                    }
                                    catch (2Q v43) {
                                        throw 1i.a(v43);
                                    }
                                }
                                v40 = var25_18;
                            }
                            try {
                                v42 = v40 != 0 ? var28_21 + var36_28 : var28_21 - var36_28;
                            }
                            catch (2Q v44) {
                                throw 1i.a(v44);
                            }
                        }
                        var39_31 = v42;
                        v45 = new Object[8];
                        v45[7] = var30_23;
                        v45[6] = var26_19;
                        v45[5] = Float.valueOf(var23_16);
                        v45[4] = Float.valueOf(var22_15);
                        v45[3] = Float.valueOf(var21_14);
                        v45[2] = var8_7;
                        v45[1] = Float.valueOf(var29_22 /* !! */ );
                        v45[0] = Float.valueOf(var38_30);
                        var40_32 = 1i.b("a", (Object)v45, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3449)), (long)var3_2);
                        try {
                            v46 = var26_19 != false ? var40_32 - (var22_15 + var23_16) : var40_32 + var22_15 + var23_16;
                        }
                        catch (2Q v47) {
                            throw 1i.a(v47);
                        }
                        var29_22 /* !! */  = (float)v46;
                        if (var3_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3450))) ** GOTO lbl269
                        try {
                            try {
                                if (var20_13 != null) break block81;
                                v48 = new Object[9];
                                v48[8] = Float.valueOf((float)var35_27);
                                v48[7] = var12_9;
                                v48[6] = Float.valueOf(var22_15);
                                v48[5] = Float.valueOf(var21_14);
                                v48[4] = Float.valueOf((float)var40_32);
                                v48[3] = Float.valueOf(var39_31);
                                v48[2] = var34_26;
                                v48[1] = var6_3;
                                v48[0] = var7_5;
                                1i.b("\u00e9", (Object)this, (Object)v48, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3451)), (long)var3_2);
lbl269:
                                // 2 sources

                                if (var32_24 >= 5) break block82;
                            }
                            catch (2Q v49) {
                                throw 1i.a(v49);
                            }
                            1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3452)), (long)var3_2)[var32_24 * 4] = (CallSite)var39_31;
                            1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3453)), (long)var3_2)[var32_24 * 4 + 1] = var40_32;
                            1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3454)), (long)var3_2)[var32_24 * 4 + 2] = (CallSite)var21_14;
                        }
                        catch (2Q v50) {
                            throw 1i.a(v50);
                        }
                    }
                    1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3455)), (long)var3_2)[var32_24 * 4 + 3] = (CallSite)var22_15;
                }
                ++var32_24;
                if (var20_13 == null) continue;
            }
            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3456)) > var3_2) {
                1i.b("J", (Object)this, (int)var32_24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3457)), (long)var3_2);
            }
        }
    }

    private static float 2(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        boolean bl = (Boolean)objectArray[6];
        float f2 = ((Float)objectArray[5]).floatValue();
        float f3 = ((Float)objectArray[4]).floatValue();
        float f4 = ((Float)objectArray[1]).floatValue();
        double d2 = (Double)objectArray[7];
        long l = (Long)objectArray[2];
        float f5 = ((Float)objectArray[3]).floatValue();
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3458))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3459));
        int n = (int)(l3 >>> 48);
        long l4 = l3 << 16 >>> 16;
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3460))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3461));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3462))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3463));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = (int)((char)n);
        CallSite callSite = 1i.b("a", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3464)), (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l6;
        CallSite callSite2 = 1i.b("a", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3465)), (long)l);
        0Z[] zArray = 7G.1();
        int n2 = 0;
        while (n2 < 1i.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1i.class, 409)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3466)) ^ l))) {
            0Z[] zArray2;
            block21: {
                block22: {
                    boolean bl2 = false;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l5;
                    CallSite callSite3 = 1i.b("\u00e9", (Object)1i.b("a", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3467)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3468)), (long)l);
                    block17: while (true) {
                        Object object = 1i.b("\u00e9", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3469)), (long)l);
                        while (object != false) {
                            float f6;
                            float f7;
                            float f8;
                            block29: {
                                block30: {
                                    float f9;
                                    block28: {
                                        float f10;
                                        float f11;
                                        block27: {
                                            float f12;
                                            float f13;
                                            float f14;
                                            block26: {
                                                int[] nArray;
                                                int[] nArray2;
                                                int[] nArray3;
                                                block24: {
                                                    block25: {
                                                        block23: {
                                                            String string = (String)((Object)1i.b("\u00e9", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3470)), (long)l));
                                                            zArray2 = zArray;
                                                            if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3471)) || l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3472))) break block21;
                                                            nArray3 = (int[])1i.b("\u00e9", (Object)callSite, (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3473)), (long)l);
                                                            if (zArray2 != null) break block22;
                                                            nArray2 = (int[])1i.b("\u00e9", (Object)callSite2, (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3474)), (long)l);
                                                            try {
                                                                nArray = nArray3;
                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3475)) <= l || zArray != null) break block23;
                                                                if (nArray == null) continue block17;
                                                            }
                                                            catch (2Q q) {
                                                                throw 1i.a(q);
                                                            }
                                                            nArray = nArray2;
                                                        }
                                                        try {
                                                            if (zArray != null) break block24;
                                                            if (nArray != null) break block25;
                                                        }
                                                        catch (2Q q) {
                                                            throw 1i.a(q);
                                                        }
                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3476)) > l) continue block17;
                                                    }
                                                    nArray = nArray3;
                                                }
                                                float f15 = (float)((double)nArray[0] * d2);
                                                f8 = (float)((double)nArray3[1] * d2);
                                                float f16 = (float)((double)(nArray3[0] + nArray2[0]) * d2);
                                                f7 = (float)((double)(nArray3[1] + nArray2[1]) * d2);
                                                try {
                                                    f14 = f;
                                                    f13 = f16;
                                                    if (zArray != null) break block26;
                                                    float f17 = f14 - f13;
                                                    object = f17 == 0.0f ? 0 : (f17 > 0.0f ? 1 : -1);
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3477)) <= l) continue;
                                                    if (object >= 0) continue block17;
                                                }
                                                catch (2Q q) {
                                                    throw 1i.a(q);
                                                }
                                                try {
                                                    f14 = f;
                                                    if (l < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3478))) {
                                                        f11 = f5;
                                                        if (zArray != null) break block27;
                                                        f14 = f14 + f11;
                                                    }
                                                    f13 = f15;
                                                }
                                                catch (2Q q) {
                                                    throw 1i.a(q);
                                                }
                                            }
                                            object = (f12 = f14 - f13) == 0.0f ? 0 : (f12 < 0.0f ? -1 : 1);
                                            if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3479))) continue;
                                            if (object <= 0) continue block17;
                                            try {
                                                f9 = f4;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3480)) <= l || zArray != null) break block28;
                                                f11 = f7;
                                            }
                                            catch (2Q q) {
                                                throw 1i.a(q);
                                            }
                                        }
                                        object = (f10 = f9 - f11) == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3481)) <= l) continue;
                                        if (object >= 0) continue block17;
                                        f9 = f4 + f3;
                                    }
                                    try {
                                        float f18 = f9 - f8;
                                        f6 = f18 == 0.0f ? 0 : (f18 < 0.0f ? -1 : 1);
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3482)) < l || zArray != null) break block29;
                                        if (f6 > 0) break block30;
                                    }
                                    catch (2Q q) {
                                        throw 1i.a(q);
                                    }
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3483)) >= l) continue block17;
                                }
                                f6 = (float)bl;
                            }
                            try {
                                float f19 = f4 = f6 != false ? f8 - f2 - f3 : f7 + f2;
                            }
                            catch (2Q q) {
                                throw 1i.a(q);
                            }
                            if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3484))) break block17;
                            bl2 = true;
                            if (zArray != null) break block17;
                            continue block17;
                        }
                        break;
                    }
                    try {
                        if (!bl2) {
                            break;
                        }
                    }
                    catch (2Q q) {
                        throw 1i.a(q);
                    }
                    ++n2;
                }
                zArray2 = zArray;
            }
            if (zArray2 == null) continue;
        }
        return f4;
    }

    void 6(Object[] objectArray) {
        block5: {
            1i i;
            long l;
            long l2;
            long l3;
            String string;
            String string2;
            class_1799 class_17992;
            long l4;
            block4: {
                l4 = (Long)objectArray[3];
                class_17992 = (class_1799)objectArray[2];
                string2 = (String)objectArray[1];
                string = (String)objectArray[0];
                l3 = (Long)objectArray[5];
                long l5 = l4 = a ^ l4;
                long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3485))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3486));
                l2 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3487))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3488));
                l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3489))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3490));
                0Z[] zArray = 7G.1();
                try {
                    try {
                        i = this;
                        if (zArray != null) break block4;
                        if (1i.b("\u00e9", (Object)1i.b("m", (Object)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3491)), (long)l4), (long)l6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3492)), (long)l4) == false) break block5;
                    }
                    catch (2Q q) {
                        throw 1i.a(q);
                    }
                    i = this;
                }
                catch (2Q q) {
                    throw 1i.a(q);
                }
            }
            Object[] objectArray2 = new Object[5];
            objectArray2[4] = l3;
            objectArray2[3] = class_17992;
            objectArray2[2] = string2;
            objectArray2[1] = string;
            objectArray2[0] = l2;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = 1i.b("a", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3493)), (long)l4);
            1i.b("\u00e9", (Object)i, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3494)), (long)l4);
        }
    }

    void 2(Object[] objectArray) {
        block5: {
            1i i;
            long l;
            long l2;
            long l3;
            class_1799 class_17992;
            String string;
            String string2;
            long l4;
            9f f;
            block4: {
                int n = (Integer)objectArray[7];
                f = (9f)((Object)objectArray[0]);
                l4 = (Long)objectArray[6];
                string2 = (String)objectArray[4];
                string = (String)objectArray[1];
                int n2 = (Integer)objectArray[3];
                int n3 = (Integer)objectArray[2];
                class_17992 = (class_1799)objectArray[5];
                long l5 = l3 = ((long)n3 << 32 | (long)n2 << 40 >>> 32 | (long)n << 56 >>> 56) ^ a;
                l2 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3495))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3496));
                long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3497))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3498));
                l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3499))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3500));
                0Z[] zArray = 7G.1();
                try {
                    try {
                        i = this;
                        if (zArray != null) break block4;
                        if (1i.b("\u00e9", (Object)1i.b("m", (Object)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3501)), (long)l3), (long)l6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3502)), (long)l3) == false) break block5;
                    }
                    catch (2Q q) {
                        throw 1i.a(q);
                    }
                    i = this;
                }
                catch (2Q q) {
                    throw 1i.a(q);
                }
            }
            Object[] objectArray2 = new Object[6];
            objectArray2[5] = l4;
            objectArray2[4] = class_17992;
            objectArray2[3] = string2;
            objectArray2[2] = string;
            objectArray2[1] = f;
            objectArray2[0] = l2;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = 1i.b("a", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3503)), (long)l3);
            1i.b("\u00e9", (Object)i, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3504)), (long)l3);
        }
    }

    void 8(Object[] objectArray) {
        9f f = (9f)((Object)objectArray[1]);
        String string = (String)objectArray[3];
        String string2 = (String)objectArray[2];
        class_1799 class_17992 = (class_1799)objectArray[4];
        long l = (Long)objectArray[5];
        long l2 = (Long)objectArray[0];
        long l3 = l2 = a ^ l2;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3505))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3506));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3507))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3508));
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = l;
        objectArray2[4] = class_17992;
        objectArray2[3] = string;
        objectArray2[2] = string2;
        objectArray2[1] = f;
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l5;
        objectArray3[0] = 1i.b("a", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3509)), (long)l2);
        1i.b("\u00e9", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3510)), (long)l2);
    }

    void 0(Object[] objectArray) {
        block5: {
            1i i;
            long l;
            long l2;
            long l3;
            1L l4;
            block4: {
                l4 = (1L)objectArray[1];
                l3 = (Long)objectArray[0];
                long l5 = l3 = a ^ l3;
                l2 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3511))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3512));
                long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3513))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3514));
                l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3515))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3516));
                0Z[] zArray = 7G.1();
                try {
                    try {
                        i = this;
                        if (zArray != null) break block4;
                        if (1i.b("\u00e9", (Object)1i.b("m", (Object)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3517)), (long)l3), (long)l6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3518)), (long)l3) == false) break block5;
                    }
                    catch (2Q q) {
                        throw 1i.a(q);
                    }
                    i = this;
                }
                catch (2Q q) {
                    throw 1i.a(q);
                }
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = l2;
            objectArray2[2] = 1i.b("m", (Object)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3521)), (long)l3);
            objectArray2[1] = (boolean)1i.b("m", (Object)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3520)), (long)l3);
            objectArray2[0] = 1i.b("m", (Object)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3519)), (long)l3);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = 1i.b("a", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3522)), (long)l3);
            1i.b("\u00e9", (Object)i, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3523)), (long)l3);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    void 7(Object[] objectArray) {
        CallSite callSite;
        0Z[] zArray;
        long l;
        25 var4_2;
        block38: {
            CallSite callSite2;
            block39: {
                25 v6;
                block37: {
                    CallSite callSite3;
                    block36: {
                        block35: {
                            var4_2 = (25)objectArray[1];
                            l = (Long)objectArray[0];
                            long l2 = l = a ^ l;
                            long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3524))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3525));
                            long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3526))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3527));
                            zArray = 7G.1();
                            callSite2 = 1i.b("a", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3528)), (long)l);
                            try {
                                try {
                                    callSite3 = 1i.b("\u00e9", (Object)1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3529)), (long)l), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3530)), (long)l);
                                    if (zArray != null) break block35;
                                    if (callSite3 == false) return;
                                }
                                catch (2Q q) {
                                    throw 1i.a(q);
                                }
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l4;
                                callSite3 = 1i.b("a", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3531)), (long)l);
                            }
                            catch (2Q q) {
                                throw 1i.a(q);
                            }
                        }
                        try {
                            try {
                                try {
                                    if (zArray != null) break block36;
                                    if (callSite3 == false) return;
                                }
                                catch (2Q q) {
                                    throw 1i.a(q);
                                }
                                v6 = var4_2;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3532)) <= l || zArray != null) break block37;
                            }
                            catch (2Q q) {
                                throw 1i.a(q);
                            }
                            callSite3 = 1i.b("m", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3533)), (long)l);
                        }
                        catch (2Q q) {
                            throw 1i.a(q);
                        }
                    }
                    try {
                        if (callSite3 != true) return;
                        v6 = var4_2;
                    }
                    catch (2Q q) {
                        throw 1i.a(q);
                    }
                }
                try {
                    try {
                        try {
                            if (1i.b("\u00e9", (Object)1i.b("m", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3534)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3535)), (long)l) != false) return;
                            callSite = callSite2;
                            if (zArray != null) break block38;
                        }
                        catch (2Q q) {
                            throw 1i.a(q);
                        }
                        if (1i.b("m", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3536)), (long)l) != 1i.b("m", (Object)1i.b("\u00b5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3537)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3538)), (long)l)) break block39;
                        return;
                    }
                    catch (2Q q) {
                        throw 1i.a(q);
                    }
                }
                catch (2Q q) {
                    throw 1i.a(q);
                }
            }
            callSite = callSite2;
        }
        double d2 = (double)1i.b("\u00e9", (Object)1i.b("\u00e9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3539)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3540)), (long)l);
        float f = (float)(1i.b("\u00e9", (Object)1i.b("m", (Object)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3541)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3542)), (long)l) * d2);
        float f2 = (float)(1i.b("\u00e9", (Object)1i.b("m", (Object)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3543)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3544)), (long)l) * d2);
        CallSite callSite4 = 1i.b("a", (int)1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3545)), (long)l), (int)1i.b("\u00e9", (Object)1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3546)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3547)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3548)), (long)l);
        int n = 0;
        while (n < callSite4) {
            CallSite callSite5 = 1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3549)), (long)l)[n * 4];
            0Z[] zArray2 = zArray;
            CallSite callSite6 = 1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3550)), (long)l)[n * 4 + 1];
            CallSite callSite7 = 1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3551)), (long)l)[n * 4 + 2];
            CallSite callSite8 = 1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3552)), (long)l)[n * 4 + 3];
            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3553)) > l) {
                block40: {
                    block41: {
                        float f3;
                        block43: {
                            CallSite callSite9;
                            block42: {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (zArray2 != null) break block40;
                                                    if (!(f >= callSite5)) break block41;
                                                }
                                                catch (2Q q) {
                                                    throw 1i.a(q);
                                                }
                                                f3 = f;
                                                callSite9 = callSite5;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3554)) < l || zArray != null) break block42;
                                            }
                                            catch (2Q q) {
                                                throw 1i.a(q);
                                            }
                                            if (!(f3 <= callSite9 + callSite7)) break block41;
                                        }
                                        catch (2Q q) {
                                            throw 1i.a(q);
                                        }
                                        f3 = f2;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3555)) <= l || zArray != null) break block43;
                                    }
                                    catch (2Q q) {
                                        throw 1i.a(q);
                                    }
                                    callSite9 = callSite6;
                                }
                                catch (2Q q) {
                                    throw 1i.a(q);
                                }
                            }
                            try {
                                if (!(f3 >= callSite9)) break block41;
                                f3 = f2;
                            }
                            catch (2Q q) {
                                throw 1i.a(q);
                            }
                        }
                        try {
                            if (f3 <= callSite6 + callSite8) {
                                1i.b("J", (Object)((5Q)((Object)1i.b("\u00e9", (Object)1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3556)), (long)l), (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3557)), (long)l))), (boolean)1i.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1i.class, 410)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3558)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3559)), (long)l);
                                1i.b("\u00e9", (Object)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3560)), (long)l);
                                return;
                            }
                        }
                        catch (2Q q) {
                            throw 1i.a(q);
                        }
                    }
                    ++n;
                }
                zArray2 = zArray;
            }
            if (zArray2 == null) continue;
        }
    }

    private void 9(Object[] objectArray) {
        1i i;
        long l;
        long l2;
        5Q q;
        block8: {
            block9: {
                1i i2;
                block6: {
                    q = (5Q)objectArray[0];
                    l2 = (Long)objectArray[1];
                    l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3561))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3562));
                    0Z[] zArray = 7G.1();
                    try {
                        block7: {
                            try {
                                try {
                                    i2 = this;
                                    if (zArray != null) break block6;
                                    if (1i.b("\u00e9", (Object)1i.b("m", (Object)i2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3563)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3564)), (long)l2) >= 5) break block7;
                                }
                                catch (2Q q2) {
                                    throw 1i.a(q2);
                                }
                                i = this;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3565)) < l2) break block8;
                                1i.b("\u00e9", (Object)1i.b("m", (Object)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3566)), (long)l2), (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3567)), (long)l2);
                                if (zArray == null) break block9;
                            }
                            catch (2Q q3) {
                                throw 1i.a(q3);
                            }
                        }
                        i2 = this;
                    }
                    catch (2Q q4) {
                        throw 1i.a(q4);
                    }
                }
                1i.b("\u00e9", (Object)1i.b("m", (Object)i2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3568)), (long)l2), (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3569)), (long)l2);
            }
            i = this;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = q;
        objectArray2[0] = l;
        1i.b("\u00e9", (Object)i, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3570)), (long)l2);
    }

    private void 5(Object[] objectArray) {
        class_3414 class_34142;
        CallSite callSite;
        long l;
        block15: {
            Object object;
            Object object2;
            block13: {
                block14: {
                    0Z[] zArray;
                    5Q q;
                    block12: {
                        q = (5Q)objectArray[1];
                        l = (Long)objectArray[0];
                        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3571))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3572));
                        zArray = 7G.1();
                        callSite = 1i.b("a", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3573)), (long)l);
                        try {
                            try {
                                if (1i.b("\u00e9", (Object)1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3574)), (long)l), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3575)), (long)l) != false && 1i.b("\u00e9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3576)), (long)l) != null) break block12;
                            }
                            catch (2Q q2) {
                                throw 1i.a(q2);
                            }
                            return;
                        }
                        catch (2Q q3) {
                            throw 1i.a(q3);
                        }
                    }
                    try {
                        try {
                            object2 = q;
                            if (zArray != null) break block13;
                            if (1i.b("m", (Object)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3577)), (long)l) == null) break block14;
                        }
                        catch (2Q q4) {
                            throw 1i.a(q4);
                        }
                        object = 1i.b("\u00e9", (Object)1i.b("m", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3578)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3579)), (long)l);
                        break block15;
                    }
                    catch (2Q q5) {
                        throw 1i.a(q5);
                    }
                }
                object2 = 1i.b("\u00e9", (Object)1i.b("\u00b5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3580)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3581)), (long)l);
            }
            object = class_34142 = (class_3414)object2;
        }
        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3582)) >= l) {
            try {
                if (class_34142 != null) {
                    1i.b("\u00e9", (Object)1i.b("\u00e9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3583)), (long)l), (Object)1i.b("a", (Object)class_34142, (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 17)), (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 18)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3584)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3585)), (long)l);
                }
            }
            catch (2Q q) {
                throw 1i.a(q);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 3F(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        v0 = ((var2_2 = 1i.a ^ var2_2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3586))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3587));
        var4_3 = (int)(v0 >>> 48);
        var5_4 = (int)(v0 << 16 >>> 32);
        var6_5 = (int)(v0 << 48 >>> 48);
        var7_6 = 7G.1();
        var8_7 = 1i.b("\u00e9", (Object)1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3588)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3589)), (long)var2_2) - true;
        while (var8_7 >= 0) {
            block6: {
                try {
                    try {
                        v1 = 1i.b("\u00e9", (Object)1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3590)), (long)var2_2), (int)var8_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3591)), (long)var2_2);
                        if (var7_6 != null) break block6;
                        v2 = new Object[4];
                        v2[3] = var6_5;
                        v2[2] = 1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3592)), (long)var2_2);
                        v2[1] = var5_4;
                        v2[0] = (int)((short)var4_3);
                        if (1i.b("\u00e9", (Object)((5Q)v1), (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3593)), (long)var2_2) == false) break block6;
                    }
                    catch (2Q v3) {
                        throw 1i.a(v3);
                    }
                    v1 = 1i.b("\u00e9", (Object)1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3594)), (long)var2_2), (int)var8_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3595)), (long)var2_2);
                }
                catch (2Q v4) {
                    throw 1i.a(v4);
                }
            }
            --var8_7;
lbl31:
            // 2 sources

            ** while (var7_6 != null)
lbl32:
            // 1 sources

        }
lbl33:
        // 2 sources

        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3596)) < var2_2) ** GOTO lbl31
    }

    private void 1(Object[] objectArray) {
        float f;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        float f2;
        float f3;
        5Q q;
        float f4;
        long l7;
        6n n;
        block4: {
            float f5;
            float f6;
            block5: {
                float f7;
                block6: {
                    n = (6n)objectArray[0];
                    l7 = (Long)objectArray[7];
                    float f8 = ((Float)objectArray[6]).floatValue();
                    f7 = ((Float)objectArray[5]).floatValue();
                    f4 = ((Float)objectArray[8]).floatValue();
                    q = (5Q)objectArray[2];
                    f3 = ((Float)objectArray[3]).floatValue();
                    f2 = ((Float)objectArray[4]).floatValue();
                    long l8 = l7 = a ^ l7;
                    long l9 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3597))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3598));
                    l6 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3599))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3600));
                    long l10 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3601))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3602));
                    long l11 = l10 >>> 16;
                    int n2 = (int)(l10 << 48 >>> 48);
                    l5 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3603))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3604));
                    l4 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3605))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3606));
                    long l12 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3607))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3608));
                    long l13 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3609))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3610));
                    l3 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3611))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3612));
                    long l14 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3613))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3614));
                    long l15 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3615))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3616));
                    long l16 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3617))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3618));
                    long l17 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3619))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3620));
                    long l18 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3621))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3622));
                    l2 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3623))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3624));
                    l = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3625))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3626));
                    long l19 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3627))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3628));
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l14;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l5;
                    objectArray3[0] = 1i.b("a", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3630)), (long)l7);
                    Object[] objectArray4 = new Object[8];
                    objectArray4[7] = (double)f4;
                    objectArray4[6] = 1i.b("\u00e9", (Object)1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3629)), (long)l7), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3631)), (long)l7);
                    objectArray4[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1i.class, 190);
                    objectArray4[4] = (double)(f2 + f8);
                    objectArray4[3] = (double)(f3 + f7);
                    objectArray4[2] = (double)f2;
                    objectArray4[1] = (double)f3;
                    objectArray4[0] = l16;
                    1i.b("a", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3632)), (long)l7);
                    0Z[] zArray = 7G.1();
                    float f9 = f3 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 19));
                    float f10 = f2 + f8 / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 20));
                    float f11 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 21);
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l13;
                    objectArray5[0] = Float.valueOf(f4);
                    Object[] objectArray6 = new Object[14];
                    objectArray6[13] = false;
                    objectArray6[12] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1i.class, 191);
                    objectArray6[11] = 1i.b("\u00b5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3635)), (long)l7);
                    objectArray6[10] = 1i.b("\u00b5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3634)), (long)l7);
                    objectArray6[9] = 1i.b("\u00e9", (Object)q, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3633)), (long)l7);
                    objectArray6[8] = (double)f11;
                    objectArray6[7] = (double)f11;
                    objectArray6[6] = l19;
                    objectArray6[5] = (double)f11;
                    objectArray6[4] = (double)f11;
                    objectArray6[3] = (double)(f10 + f11);
                    objectArray6[2] = (double)(f9 + f11);
                    objectArray6[1] = (double)(f10 - f11);
                    objectArray6[0] = (double)(f9 - f11);
                    1i.b("a", (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3636)), (long)l7);
                    CallSite callSite = 1i.b("a", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3637)), (long)l7);
                    0Z[] zArray2 = zArray;
                    double d2 = (double)1i.b("\u00e9", (Object)1i.b("\u00e9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3638)), (long)l7), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3639)), (long)l7);
                    int n3 = (int)1i.b("a", (double)((double)f9 / d2 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1i.class, 192))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3640)), (long)l7);
                    int n4 = (int)1i.b("a", (double)((double)f10 / d2 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1i.class, 193))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3641)), (long)l7);
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l17;
                    1i.b("a", (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3642)), (long)l7);
                    1i.b("\u00e9", (Object)((class_332)objectArray[1]), (Object)1i.b("m", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3643)), (long)l7), (int)n3, (int)n4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3644)), (long)l7);
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l18;
                    1i.b("a", (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3645)), (long)l7);
                    float f12 = f7 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 22));
                    float f13 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 23);
                    float f14 = f3 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 24));
                    float f15 = f2 + f8 - f13 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 25));
                    Object[] objectArray9 = new Object[5];
                    objectArray9[4] = (int)(( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 26)) * f4);
                    objectArray9[3] = (int)1i.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1i.class, 413)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3649)) ^ l7));
                    objectArray9[2] = (int)1i.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1i.class, 412)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3648)) ^ l7));
                    objectArray9[1] = (int)1i.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1i.class, 411)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3647)) ^ l7));
                    objectArray9[0] = l9;
                    Object[] objectArray10 = new Object[8];
                    objectArray10[7] = (double)(f13 / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 27)));
                    objectArray10[6] = (double)(f15 + f13);
                    objectArray10[5] = (int)((short)n2);
                    objectArray10[4] = (double)(f14 + f12);
                    objectArray10[3] = (double)f15;
                    objectArray10[2] = l11;
                    objectArray10[1] = (double)f14;
                    objectArray10[0] = 1i.b("\u00e9", (Object)1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3646)), (long)l7), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3650)), (long)l7);
                    1i.b("a", (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3651)), (long)l7);
                    Object[] objectArray11 = new Object[2];
                    objectArray11[1] = l15;
                    objectArray11[0] = 1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3652)), (long)l7);
                    float f16 = f12 * 1i.b("\u00e9", (Object)q, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3653)), (long)l7);
                    try {
                        try {
                            f = f16;
                            if (zArray2 != null) break block4;
                            f6 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 28);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3654)) < l7) break block5;
                            if (!(f > f6)) break block6;
                        }
                        catch (2Q q2) {
                            throw 1i.a(q2);
                        }
                        Object[] objectArray12 = new Object[2];
                        objectArray12[1] = Float.valueOf(f4);
                        objectArray12[0] = l12;
                        Object[] objectArray13 = new Object[8];
                        objectArray13[7] = (double)(f13 / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 29)));
                        objectArray13[6] = (double)(f15 + f13);
                        objectArray13[5] = (int)((short)n2);
                        objectArray13[4] = (double)(f14 + f16);
                        objectArray13[3] = (double)f15;
                        objectArray13[2] = l11;
                        objectArray13[1] = (double)f14;
                        objectArray13[0] = 1i.b("\u00e9", (Object)q, (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3655)), (long)l7);
                        1i.b("a", (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3656)), (long)l7);
                    }
                    catch (2Q q3) {
                        throw 1i.a(q3);
                    }
                }
                f5 = f7 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 30));
                f6 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 31);
            }
            f = f5 - f6;
        }
        float f17 = f;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l;
        1i.b("\u00e9", (Object)q, (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3657)), (long)l7);
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = l3;
        Object[] objectArray16 = new Object[2];
        objectArray16[1] = l5;
        objectArray16[0] = 1i.b("\u00e9", (Object)n, (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3661)), (long)l7);
        Object[] objectArray17 = new Object[2];
        objectArray17[1] = (int)(( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 35)) * f4);
        objectArray17[0] = l4;
        Object[] objectArray18 = new Object[8];
        objectArray18[7] = 1i.b("\u00e9", (Object)1i.b("\u00e9", (Object)1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3660)), (long)l7), (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3662)), (long)l7), (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3663)), (long)l7);
        objectArray18[6] = Float.valueOf(f17);
        objectArray18[5] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 34));
        objectArray18[4] = Float.valueOf(f2 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 33)));
        objectArray18[3] = Float.valueOf(f3 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 32)));
        objectArray18[2] = l2;
        objectArray18[1] = (double)1i.b("m", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3659)), (long)l7);
        objectArray18[0] = 1i.b("m", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3658)), (long)l7);
        1i.b("a", (Object)objectArray18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3664)), (long)l7);
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l6;
        Object[] objectArray20 = new Object[2];
        objectArray20[1] = l5;
        objectArray20[0] = 1i.b("\u00e9", (Object)n, (Object)objectArray19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3668)), (long)l7);
        Object[] objectArray21 = new Object[2];
        objectArray21[1] = (int)(( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 39)) * f4);
        objectArray21[0] = l4;
        Object[] objectArray22 = new Object[8];
        objectArray22[7] = 1i.b("\u00e9", (Object)1i.b("\u00e9", (Object)1i.b("m", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3667)), (long)l7), (Object)objectArray20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3669)), (long)l7), (Object)objectArray21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3670)), (long)l7);
        objectArray22[6] = Float.valueOf(f17);
        objectArray22[5] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 38));
        objectArray22[4] = Float.valueOf(f2 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 37)));
        objectArray22[3] = Float.valueOf(f3 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 36)));
        objectArray22[2] = l2;
        objectArray22[1] = (double)1i.b("m", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3666)), (long)l7);
        objectArray22[0] = 1i.b("m", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3665)), (long)l7);
        1i.b("a", (Object)objectArray22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3671)), (long)l7);
    }

    private static void 3(Object[] objectArray) {
        block2: {
            Object object;
            Object object2;
            CallSite callSite;
            long l;
            long l2;
            String string;
            float f;
            2l l3;
            float f2;
            block3: {
                f2 = ((Float)objectArray[4]).floatValue();
                float f3 = ((Float)objectArray[5]).floatValue();
                l3 = (2l)objectArray[7];
                f = ((Float)objectArray[3]).floatValue();
                string = (String)objectArray[0];
                double d2 = (Double)objectArray[1];
                float f4 = ((Float)objectArray[6]).floatValue();
                l2 = (Long)objectArray[2];
                long l4 = l2 = a ^ l2;
                long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3672))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3673));
                l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3674))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3675));
                0Z[] zArray = 7G.1();
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                callSite = 1i.b("a", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3676)), (long)l2);
                object2 = f3;
                try {
                    if (zArray != null) break block2;
                    object = d2;
                    if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3677))) break block2;
                    if (!(object > (double)f4)) break block3;
                }
                catch (2Q q) {
                    throw 1i.a(q);
                }
                object2 = 1i.b("a", (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 1i.class, 40)), (float)((float)((double)(f3 * f4) / d2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3678)), (long)l2);
            }
            Object[] objectArray3 = new Object[7];
            objectArray3[6] = (double)object2;
            objectArray3[5] = l;
            objectArray3[4] = false;
            objectArray3[3] = l3;
            objectArray3[2] = (double)f2;
            objectArray3[1] = (double)f;
            objectArray3[0] = string;
            object = 1i.b("\u00e9", (Object)callSite, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3679)), (long)l2);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                1i.a = dev.krypton.d.a(3787540095852585386L, -1201695038639338398L, MethodHandles.lookup().lookupClass()).a(266461662998653L);
                var11 = 1i.a ^ 78219278561481L;
                1i.e = new Object[191];
                1i.f = new String[191];
                1i.a();
                1i.d = new HashMap<K, V>(13);
                var0_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var11 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var11 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var6_3 = new long[8];
                var3_4 = 0;
                var4_5 = "\u00dfM\u0000%&\n2\u00b8\u00c1\u009a\u00dd\u00b1\u00ae\u0017\u008f\r\u00d1\u00fd\u00f7-\u00a6dT\u00c2s\u0080\u0011\u0095\u0091\u00b1\u00b8\u00e4\u001e\u001d\u001c^\u000b\u00e0\u00da\u00a1S\u00f1f}}\u00b5\u000e\u00c0";
                var5_6 = "\u00dfM\u0000%&\n2\u00b8\u00c1\u009a\u00dd\u00b1\u00ae\u0017\u008f\r\u00d1\u00fd\u00f7-\u00a6dT\u00c2s\u0080\u0011\u0095\u0091\u00b1\u00b8\u00e4\u001e\u001d\u001c^\u000b\u00e0\u00da\u00a1S\u00f1f}}\u00b5\u000e\u00c0".length();
                var2_7 = 0;
                while (true) {
                    var7_8 = var4_5.substring(var2_7, var2_7 += 8).getBytes("ISO-8859-1");
                    v3 = var6_3;
                    v4 = var3_4++;
                    v5 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[2] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_7 < var5_6) ** continue;
                    var4_5 = "RJ\u00c5\u00a8^\u00e6\u0088\u00ddO\u000f_\u00d8\u008d\u000f2\n";
                    var5_6 = "RJ\u00c5\u00a8^\u00e6\u0088\u00ddO\u000f_\u00d8\u008d\u000f2\n".length();
                    var2_7 = 0;
                    while (true) {
                        var7_8 = var4_5.substring(var2_7, var2_7 += 8).getBytes("ISO-8859-1");
                        v3 = var6_3;
                        v4 = var3_4++;
                        v5 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[2] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_7 < var5_6) ** continue;
                    break block9;
                    break;
                }
            }
            var8_9 = v5;
            var10_10 = var0_1.doFinal(new byte[]{(byte)(var8_9 >>> 56), (byte)(var8_9 >>> 48), (byte)(var8_9 >>> 40), (byte)(var8_9 >>> 32), (byte)(var8_9 >>> 24), (byte)(var8_9 >>> 16), (byte)(var8_9 >>> 8), (byte)var8_9});
            v7 = ((long)var10_10[0] & 255L) << 56 | ((long)var10_10[1] & 255L) << 48 | ((long)var10_10[2] & 255L) << 40 | ((long)var10_10[3] & 255L) << 32 | ((long)var10_10[4] & 255L) << 24 | ((long)var10_10[5] & 255L) << 16 | ((long)var10_10[6] & 255L) << 8 | (long)var10_10[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl55:
                // 1 sources

                ** continue;
            }
        }
        1i.b = var6_3;
        1i.c = new Integer[8];
        1i.0 = (int)1i.a("a", (int)3350, (long)(var11 ^ 4409497682845873445L));
        1i.3y = new class_1799((class_1935)1i.b("\u00b5", (long)3997814448100564812L, (long)var11));
        1i.3z = new class_1799((class_1935)1i.b("\u00b5", (long)3995291805139414234L, (long)var11));
        1i.3c = new class_1799((class_1935)1i.b("\u00b5", (long)3985517781197126892L, (long)var11));
        1i.3 = new class_1799((class_1935)1i.b("\u00b5", (long)3998545336667787872L, (long)var11));
        1i.3k = new class_1799((class_1935)1i.b("\u00b5", (long)3985010456602808064L, (long)var11));
        1i.39 = new class_1799((class_1935)1i.b("\u00b5", (long)3984444650316353317L, (long)var11));
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3680))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1i.class, 414));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2798)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2799)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2800), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1i.class, 415))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1i.class, 416))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1i.class, 417))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1i.class, 418));
            1i.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 1i.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2801)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2802)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2803)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 13;
            case 1 -> 25;
            case 2 -> 12;
            case 3 -> 60;
            case 4 -> 18;
            case 5 -> 28;
            case 6 -> 0;
            case 7 -> 4;
            case 8 -> 7;
            case 9 -> 44;
            case 10 -> 54;
            case 11 -> 26;
            case 12 -> 11;
            case 13 -> 55;
            case 14 -> 1;
            case 15 -> 49;
            case 16 -> 24;
            case 17 -> 45;
            case 18 -> 62;
            case 19 -> 17;
            case 20 -> 47;
            case 21 -> 23;
            case 22 -> 53;
            case 23 -> 31;
            case 24 -> 20;
            case 25 -> 15;
            case 26 -> 37;
            case 27 -> 29;
            case 28 -> 33;
            case 29 -> 52;
            case 30 -> 30;
            case 31 -> 57;
            case 32 -> 10;
            case 33 -> 21;
            case 34 -> 56;
            case 35 -> 43;
            case 36 -> 35;
            case 37 -> 39;
            case 38 -> 32;
            case 39 -> 36;
            case 40 -> 27;
            case 41 -> 3;
            case 42 -> 9;
            case 43 -> 38;
            case 44 -> 61;
            case 45 -> 51;
            case 46 -> 46;
            case 47 -> 6;
            case 48 -> 50;
            case 49 -> 58;
            case 50 -> 16;
            case 51 -> 40;
            case 52 -> 34;
            case 53 -> 2;
            case 54 -> 42;
            case 55 -> 41;
            case 56 -> 14;
            case 57 -> 59;
            case 58 -> 8;
            case 59 -> 63;
            case 60 -> 19;
            case 61 -> 48;
            case 62 -> 22;
            default -> 5;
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
        1i.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2804);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2805);
        objectArray[2] = Void.TYPE;
        1i.f[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2806);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2807);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2808);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2809);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2810);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2811);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2812);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2813);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2814);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2815);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2816);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2817);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2818);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2819);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2820);
        objectArray[17] = Integer.TYPE;
        1i.f[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2821);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2822);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2823);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2824);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2825);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2826);
        objectArray[23] = Double.TYPE;
        1i.f[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2827);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2828);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2829);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2830);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2831);
        objectArray[28] = Float.TYPE;
        1i.f[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2832);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2833);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2834);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2835);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2836);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2837);
        objectArray[34] = Long.TYPE;
        1i.f[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2838);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2839);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2840);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2841);
        objectArray[38] = Boolean.TYPE;
        1i.f[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2842);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2843);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2844);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2845);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2846);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2847);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2848);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2849);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2850);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2851);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2852);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2853);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2854);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2855);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2856);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2857);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2858);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2859);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2860);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2861);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2862);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2863);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2864);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2865);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2866);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2867);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2868);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2869);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2870);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2871);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2872);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2873);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2874);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2875);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2876);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2877);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2878);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2879);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2880);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2881);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2882);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2883);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2884);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2885);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2886);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2887);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2888);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2889);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2890);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2891);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2892);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2893);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2894);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2895);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2896);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2897);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2898);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2899);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2900);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2901);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2902);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2903);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2904);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2905);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2906);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2907);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2908);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2909);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2910);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2911);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2912);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2913);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2914);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2915);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2916);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2917);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2918);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2919);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2920);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2921);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2922);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2923);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2924);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2925);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2926);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2927);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2928);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2929);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2930);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2931);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2932);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2933);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2934);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2935);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2936);
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2937);
        objectArray[134] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2938);
        objectArray[135] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2939);
        objectArray[136] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2940);
        objectArray[137] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2941);
        objectArray[138] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2942);
        objectArray[139] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2943);
        objectArray[140] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2944);
        objectArray[141] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2945);
        objectArray[142] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2946);
        objectArray[143] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2947);
        objectArray[144] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2948);
        objectArray[145] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2949);
        objectArray[146] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2950);
        objectArray[147] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2951);
        objectArray[148] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2952);
        objectArray[149] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2953);
        objectArray[150] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2954);
        objectArray[151] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2955);
        objectArray[152] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2956);
        objectArray[153] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2957);
        objectArray[154] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2958);
        objectArray[155] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2959);
        objectArray[156] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2960);
        objectArray[157] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2961);
        objectArray[158] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2962);
        objectArray[159] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2963);
        objectArray[160] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2964);
        objectArray[161] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2965);
        objectArray[162] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2966);
        objectArray[163] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2967);
        objectArray[164] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2968);
        objectArray[165] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2969);
        objectArray[166] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2970);
        objectArray[167] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2971);
        objectArray[168] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2972);
        objectArray[169] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2973);
        objectArray[170] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2974);
        objectArray[171] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2975);
        objectArray[172] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2976);
        objectArray[173] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2977);
        objectArray[174] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2978);
        objectArray[175] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2979);
        objectArray[176] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2980);
        objectArray[177] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2981);
        objectArray[178] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2982);
        objectArray[179] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2983);
        objectArray[180] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2984);
        objectArray[181] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2985);
        objectArray[182] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2986);
        objectArray[183] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2987);
        objectArray[184] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2988);
        objectArray[185] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2989);
        objectArray[186] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2990);
        objectArray[187] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2991);
        objectArray[188] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2992);
        objectArray[189] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2993);
        Object[] objectArray2 = objectArray;
        objectArray[190] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2994);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 1i.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                1i.e[n] = clazz = Class.forName(f[n]);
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
        Field field = 1i.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 1i.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 1i.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 1i.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 1i.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 1i.a(clazz3, string2, clazz2)) != null) {
                    1i.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 1i.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        1i.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2995))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 1i.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3681), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2996)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 1i.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 1i.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 1i.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = 1i.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 1i.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 1i.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        1i.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2997))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 1i.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3682), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 1i.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        1i.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2998))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 1i.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1i.class, 3683), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 2999)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 3000));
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
            if (c == 'm' || c == 'J' || c == '\u00b5' || c == '\u00cc') {
                field = 1i.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'm' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'J' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00b5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 1i.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e9' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'a' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 3001)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 3002)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 3003)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 1i.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 3004)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 3005)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1i.class, 3006)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(1i.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(1i.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

