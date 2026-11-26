/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.3T;
import dev.krypton.4C;
import dev.krypton.4X;
import dev.krypton.4a;
import dev.krypton.5u;
import dev.krypton.9J;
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
import net.minecraft.class_3965;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5h
extends 5u {
    private 4C 5;
    private 4X 1;
    private 4X 3;
    private int 85;
    private int 2;
    private boolean 8;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String MjQfznNBSz = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5h(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30107))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30108));
        super(l2);
        5h.c("\u00c8", (Object)this, (int)5h.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5h.class, 3434)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30109)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30110)), (long)l);
        5h.c("\u00c8", (Object)this, (int)5h.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5h.class, 3435)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30111)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30112)), (long)l);
        5h.c("\u00c8", (Object)this, (boolean)5h.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5h.class, 3436)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30113)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30114)), (long)l);
    }

    @Override
    public native void 0(Object[] var1);

    /*
     * Unable to fully structure code
     */
    @3T
    public void 4(4a var1_1) {
        block129: {
            block110: {
                block127: {
                    block125: {
                        block123: {
                            block121: {
                                block119: {
                                    block117: {
                                        block115: {
                                            block113: {
                                                block111: {
                                                    block108: {
                                                        block107: {
                                                            block105: {
                                                                block106: {
                                                                    block104: {
                                                                        block102: {
                                                                            block103: {
                                                                                block100: {
                                                                                    block101: {
                                                                                        block98: {
                                                                                            block99: {
                                                                                                block96: {
                                                                                                    block97: {
                                                                                                        v0 = var2_2 = 5h.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30115));
                                                                                                        var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30116))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30117));
                                                                                                        var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30118))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30119));
                                                                                                        var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30120))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30121));
                                                                                                        var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30122))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30123));
                                                                                                        var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30124))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30125));
                                                                                                        var14_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30126))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30127));
                                                                                                        var16_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30128))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30129));
                                                                                                        var18_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30130))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30131));
                                                                                                        var20_11 = 9J.5();
                                                                                                        try {
                                                                                                            try {
                                                                                                                v1 = this;
                                                                                                                if (var20_11 == null) break block96;
                                                                                                                if (5h.c("$", (Object)5h.c("$", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30132)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30133)), (long)var2_2) == null) break block97;
                                                                                                            }
                                                                                                            catch (2Q v2) {
                                                                                                                throw 5h.a(v2);
                                                                                                            }
                                                                                                            return;
                                                                                                        }
                                                                                                        catch (2Q v3) {
                                                                                                            throw 5h.a(v3);
                                                                                                        }
                                                                                                    }
                                                                                                    v1 = this;
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        if (var20_11 == null) break block98;
                                                                                                        if (5h.c("$", (Object)5h.c("$", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30134)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30135)), (long)var2_2) != null) break block99;
                                                                                                    }
                                                                                                    catch (2Q v4) {
                                                                                                        throw 5h.a(v4);
                                                                                                    }
                                                                                                    return;
                                                                                                }
                                                                                                catch (2Q v5) {
                                                                                                    throw 5h.a(v5);
                                                                                                }
                                                                                            }
                                                                                            v1 = this;
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                if (var20_11 == null) break block100;
                                                                                                v6 = new Object[1];
                                                                                                v6[0] = var6_4;
                                                                                                if (5h.c("\u00ee", (Object)v1, (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30136)), (long)var2_2) != false) break block101;
                                                                                            }
                                                                                            catch (2Q v7) {
                                                                                                throw 5h.a(v7);
                                                                                            }
                                                                                            return;
                                                                                        }
                                                                                        catch (2Q v8) {
                                                                                            throw 5h.a(v8);
                                                                                        }
                                                                                    }
                                                                                    v1 = this;
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                if (var20_11 == null) break block102;
                                                                                                if (5h.c("$", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30137)), (long)var2_2) != false) break block103;
                                                                                            }
                                                                                            catch (2Q v9) {
                                                                                                throw 5h.a(v9);
                                                                                            }
                                                                                            v1 = this;
                                                                                            if (var20_11 == null) break block102;
                                                                                        }
                                                                                        catch (2Q v10) {
                                                                                            throw 5h.a(v10);
                                                                                        }
                                                                                        v11 = new Object[1];
                                                                                        v11[0] = var14_8;
                                                                                        if (5h.c("\u00ee", (Object)v1, (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30138)), (long)var2_2) != false) break block103;
                                                                                    }
                                                                                    catch (2Q v12) {
                                                                                        throw 5h.a(v12);
                                                                                    }
                                                                                    return;
                                                                                }
                                                                                catch (2Q v13) {
                                                                                    throw 5h.a(v13);
                                                                                }
                                                                            }
                                                                            v1 = this;
                                                                        }
                                                                        var22_12 = 5h.c("$", (Object)5h.c("$", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30139)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30140)), (long)var2_2);
                                                                        try {
                                                                            if (var20_11 == null) break block104;
                                                                            if (var22_12 instanceof class_3965) {
                                                                            }
                                                                            ** GOTO lbl104
                                                                        }
                                                                        catch (2Q v14) {
                                                                            throw 5h.a(v14);
                                                                        }
                                                                        var21_13 = (class_3965)var22_12;
                                                                        try {
                                                                            try {
                                                                                v15 = new Object[3];
                                                                                v15[2] = var8_5;
                                                                                v15[1] = 5h.c("\u00d1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30142)), (long)var2_2);
                                                                                v15[0] = 5h.c("\u00ee", (Object)var21_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30141)), (long)var2_2);
                                                                                v16 = 5h.c("t", (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30143)), (long)var2_2);
                                                                                if (var20_11 == null) break block105;
                                                                                if (v16 == false) break block106;
                                                                            }
                                                                            catch (2Q v17) {
                                                                                throw 5h.a(v17);
                                                                            }
lbl104:
                                                                            // 2 sources

                                                                            5h.c("\u00c8", (Object)this, (boolean)5h.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5h.class, 3437)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30144)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30145)), (long)var2_2);
                                                                            v18 = new Object[1];
                                                                            v18[0] = var16_9;
                                                                            5h.c("\u00ee", (Object)this, (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30146)), (long)var2_2);
                                                                        }
                                                                        catch (2Q v19) {
                                                                            throw 5h.a(v19);
                                                                        }
                                                                    }
                                                                    return;
                                                                }
                                                                try {
                                                                    v20 = this;
                                                                    if (var20_11 == null) break block107;
                                                                    v16 = 5h.c("$", (Object)v20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30147)), (long)var2_2);
                                                                }
                                                                catch (2Q v21) {
                                                                    throw 5h.a(v21);
                                                                }
                                                            }
                                                            try {
                                                                v22 = new Object[1];
                                                                v22[0] = var18_10;
                                                                if (v16 < 5h.c("\u00ee", (Object)5h.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30148)), (long)var2_2), (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30149)), (long)var2_2)) {
                                                                    v23 = this;
                                                                    5h.c("\u00c8", (Object)v23, (int)(5h.c("$", (Object)v23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30150)), (long)var2_2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30151)), (long)var2_2);
                                                                    return;
                                                                }
                                                            }
                                                            catch (2Q v24) {
                                                                throw 5h.a(v24);
                                                            }
                                                            v20 = this;
                                                        }
                                                        try {
                                                            block109: {
                                                                try {
                                                                    try {
                                                                        if (var20_11 == null) break block108;
                                                                        if (5h.c("$", (Object)v20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30152)), (long)var2_2) != false) break block109;
                                                                    }
                                                                    catch (2Q v25) {
                                                                        throw 5h.a(v25);
                                                                    }
                                                                    v26 = new Object[2];
                                                                    v26[1] = var12_7;
                                                                    v26[0] = 5h.c("\u00d1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30153)), (long)var2_2);
                                                                    5h.c("t", (Object)v26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30154)), (long)var2_2);
                                                                    if (var20_11 != null) break block110;
                                                                }
                                                                catch (2Q v27) {
                                                                    throw 5h.a(v27);
                                                                }
                                                            }
                                                            v20 = this;
                                                        }
                                                        catch (2Q v28) {
                                                            throw 5h.a(v28);
                                                        }
                                                    }
                                                    try {
                                                        block112: {
                                                            try {
                                                                try {
                                                                    if (var20_11 == null) break block111;
                                                                    if (5h.c("$", (Object)v20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30155)), (long)var2_2) != true) break block112;
                                                                }
                                                                catch (2Q v29) {
                                                                    throw 5h.a(v29);
                                                                }
                                                                v30 = new Object[3];
                                                                v30[2] = var4_3;
                                                                v30[1] = true;
                                                                v30[0] = var21_13;
                                                                5h.c("t", (Object)v30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30156)), (long)var2_2);
                                                                if (var20_11 != null) break block110;
                                                            }
                                                            catch (2Q v31) {
                                                                throw 5h.a(v31);
                                                            }
                                                        }
                                                        v20 = this;
                                                    }
                                                    catch (2Q v32) {
                                                        throw 5h.a(v32);
                                                    }
                                                }
                                                try {
                                                    block114: {
                                                        try {
                                                            try {
                                                                if (var20_11 == null) break block113;
                                                                if (5h.c("$", (Object)v20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30157)), (long)var2_2) != 2) break block114;
                                                            }
                                                            catch (2Q v33) {
                                                                throw 5h.a(v33);
                                                            }
                                                            v34 = new Object[2];
                                                            v34[1] = var12_7;
                                                            v34[0] = 5h.c("\u00d1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30158)), (long)var2_2);
                                                            5h.c("t", (Object)v34, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30159)), (long)var2_2);
                                                            if (var20_11 != null) break block110;
                                                        }
                                                        catch (2Q v35) {
                                                            throw 5h.a(v35);
                                                        }
                                                    }
                                                    v20 = this;
                                                }
                                                catch (2Q v36) {
                                                    throw 5h.a(v36);
                                                }
                                            }
                                            try {
                                                block116: {
                                                    try {
                                                        try {
                                                            if (var20_11 == null) break block115;
                                                            if (5h.c("$", (Object)v20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30160)), (long)var2_2) != 3) break block116;
                                                        }
                                                        catch (2Q v37) {
                                                            throw 5h.a(v37);
                                                        }
                                                        v38 = new Object[3];
                                                        v38[2] = var4_3;
                                                        v38[1] = true;
                                                        v38[0] = var21_13;
                                                        5h.c("t", (Object)v38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30161)), (long)var2_2);
                                                        if (var20_11 != null) break block110;
                                                    }
                                                    catch (2Q v39) {
                                                        throw 5h.a(v39);
                                                    }
                                                }
                                                v20 = this;
                                            }
                                            catch (2Q v40) {
                                                throw 5h.a(v40);
                                            }
                                        }
                                        try {
                                            try {
                                                block118: {
                                                    try {
                                                        try {
                                                            v41 = 5h.c("$", (Object)v20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30162)), (long)var2_2);
                                                            if (var20_11 == null) break block117;
                                                            if (v41 != 4) break block118;
                                                        }
                                                        catch (2Q v42) {
                                                            throw 5h.a(v42);
                                                        }
                                                        v43 = new Object[2];
                                                        v43[1] = var12_7;
                                                        v43[0] = 5h.c("\u00d1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30163)), (long)var2_2);
                                                        5h.c("t", (Object)v43, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30164)), (long)var2_2);
                                                        if (var20_11 != null) break block110;
                                                    }
                                                    catch (2Q v44) {
                                                        throw 5h.a(v44);
                                                    }
                                                }
                                                v45 = this;
                                                if (var20_11 == null) break block119;
                                            }
                                            catch (2Q v46) {
                                                throw 5h.a(v46);
                                            }
                                            v41 = 5h.c("$", (Object)v45, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30165)), (long)var2_2);
                                        }
                                        catch (2Q v47) {
                                            throw 5h.a(v47);
                                        }
                                    }
                                    try {
                                        block120: {
                                            try {
                                                if (v41 != 5) break block120;
                                                v48 = new Object[3];
                                                v48[2] = var4_3;
                                                v48[1] = true;
                                                v48[0] = var21_13;
                                                5h.c("t", (Object)v48, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30166)), (long)var2_2);
                                                v49 = new Object[3];
                                                v49[2] = var4_3;
                                                v49[1] = true;
                                                v49[0] = var21_13;
                                                5h.c("t", (Object)v49, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30167)), (long)var2_2);
                                                if (var20_11 != null) break block110;
                                            }
                                            catch (2Q v50) {
                                                throw 5h.a(v50);
                                            }
                                        }
                                        v45 = this;
                                    }
                                    catch (2Q v51) {
                                        throw 5h.a(v51);
                                    }
                                }
                                try {
                                    try {
                                        block122: {
                                            try {
                                                try {
                                                    v52 = 5h.c("$", (Object)v45, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30168)), (long)var2_2);
                                                    if (var20_11 == null) break block121;
                                                    if (v52 != 5h.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5h.class, 3438)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30169)) ^ var2_2))) break block122;
                                                }
                                                catch (2Q v53) {
                                                    throw 5h.a(v53);
                                                }
                                                v54 = new Object[2];
                                                v54[1] = var12_7;
                                                v54[0] = 5h.c("\u00d1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30170)), (long)var2_2);
                                                5h.c("t", (Object)v54, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30171)), (long)var2_2);
                                                if (var20_11 != null) break block110;
                                            }
                                            catch (2Q v55) {
                                                throw 5h.a(v55);
                                            }
                                        }
                                        v56 = this;
                                        if (var20_11 == null) break block123;
                                    }
                                    catch (2Q v57) {
                                        throw 5h.a(v57);
                                    }
                                    v52 = 5h.c("$", (Object)v56, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30172)), (long)var2_2);
                                }
                                catch (2Q v58) {
                                    throw 5h.a(v58);
                                }
                            }
                            try {
                                block124: {
                                    try {
                                        if (v52 != 5h.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5h.class, 3439)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30173)) ^ var2_2))) break block124;
                                        v59 = new Object[3];
                                        v59[2] = var4_3;
                                        v59[1] = true;
                                        v59[0] = var21_13;
                                        5h.c("t", (Object)v59, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30174)), (long)var2_2);
                                        if (var20_11 != null) break block110;
                                    }
                                    catch (2Q v60) {
                                        throw 5h.a(v60);
                                    }
                                }
                                v56 = this;
                            }
                            catch (2Q v61) {
                                throw 5h.a(v61);
                            }
                        }
                        try {
                            try {
                                block126: {
                                    try {
                                        try {
                                            v62 = 5h.c("$", (Object)v56, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30175)), (long)var2_2);
                                            if (var20_11 == null) break block125;
                                            if (v62 != 5h.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5h.class, 3440)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30176)) ^ var2_2))) break block126;
                                        }
                                        catch (2Q v63) {
                                            throw 5h.a(v63);
                                        }
                                        v64 = new Object[1];
                                        v64[0] = var18_10;
                                        v65 = new Object[2];
                                        v65[1] = (int)(5h.c("\u00ee", (Object)5h.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30177)), (long)var2_2), (Object)v64, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30178)), (long)var2_2) - true);
                                        v65[0] = var10_6;
                                        5h.c("t", (Object)v65, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30179)), (long)var2_2);
                                        if (var20_11 != null) break block110;
                                    }
                                    catch (2Q v66) {
                                        throw 5h.a(v66);
                                    }
                                }
                                v67 = this;
                                if (var20_11 == null) break block127;
                            }
                            catch (2Q v68) {
                                throw 5h.a(v68);
                            }
                            v62 = 5h.c("$", (Object)v67, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30180)), (long)var2_2);
                        }
                        catch (2Q v69) {
                            throw 5h.a(v69);
                        }
                    }
                    try {
                        block128: {
                            try {
                                if (v62 != 5h.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5h.class, 3441)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30181)) ^ var2_2))) break block128;
                                v70 = new Object[3];
                                v70[2] = var4_3;
                                v70[1] = true;
                                v70[0] = var21_13;
                                5h.c("t", (Object)v70, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30182)), (long)var2_2);
                                if (var20_11 != null) break block110;
                            }
                            catch (2Q v71) {
                                throw 5h.a(v71);
                            }
                        }
                        v67 = this;
                    }
                    catch (2Q v72) {
                        throw 5h.a(v72);
                    }
                }
                try {
                    try {
                        if (var20_11 == null) break block129;
                        if (5h.c("$", (Object)v67, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30183)), (long)var2_2) != 5h.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5h.class, 3442)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30184)) ^ var2_2))) break block110;
                    }
                    catch (2Q v73) {
                        throw 5h.a(v73);
                    }
                    5h.c("\u00c8", (Object)this, (boolean)5h.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5h.class, 3443)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30185)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30186)), (long)var2_2);
                    5h.c("\u00c8", (Object)this, (int)5h.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5h.class, 3444)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30187)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30188)), (long)var2_2);
                    v74 = new Object[1];
                    v74[0] = var16_9;
                    5h.c("\u00ee", (Object)this, (Object)v74, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30189)), (long)var2_2);
                    return;
                }
                catch (2Q v75) {
                    throw 5h.a(v75);
                }
            }
            v67 = this;
        }
        5h.c("\u00c8", (Object)v67, (int)(5h.c("$", (Object)v67, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30190)), (long)var2_2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30191)), (long)var2_2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean 7(Object[] objectArray) {
        boolean bl;
        0Z[] zArray;
        block14: {
            CallSite callSite;
            long l = (Long)objectArray[0];
            long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30192))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30193));
            CallSite callSite2 = 5h.c("\u00ee", (Object)5h.c("$", (Object)5h.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30194)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30195)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30196)), (long)l);
            boolean bl2 = false;
            boolean bl3 = false;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = 0L;
            int n = (int)5h.c("\u00ee", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30197)), (long)l);
            zArray = 9J.5();
            for (int i = 0; i < n; ++i) {
                Object object;
                block13: {
                    CallSite callSite3;
                    CallSite callSite4;
                    block11: {
                        CallSite callSite5;
                        block12: {
                            callSite5 = 5h.c("\u00ee", (Object)callSite2, (int)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30198)), (long)l);
                            try {
                                try {
                                    if (zArray == null) return false;
                                    CallSite callSite3 = 5h.c("\u00ee", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30199)), (long)l);
                                    callSite3 = 5h.c("\u00d1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30200)), (long)l);
                                    if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30201)) || zArray == null) break block11;
                                }
                                catch (2Q q) {
                                    throw 5h.a(q);
                                }
                                if (5h.c("\u00ee", (Object)callSite4, (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30202)), (long)l) == false) break block12;
                            }
                            catch (2Q q) {
                                throw 5h.a(q);
                            }
                            bl2 = true;
                        }
                        CallSite callSite3 = 5h.c("\u00ee", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30203)), (long)l);
                        callSite3 = 5h.c("\u00d1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30204)), (long)l);
                    }
                    try {
                        object = 5h.c("\u00ee", (Object)callSite4, (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30205)), (long)l);
                        if (zArray == null) break block13;
                        if (object == false) continue;
                    }
                    catch (2Q q) {
                        throw 5h.a(q);
                    }
                    object = true;
                }
                callSite = object;
                if (zArray != null) continue;
            }
            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30206)) <= l) return false;
            try {
                bl = bl2;
                if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30207)) || zArray == null) break block14;
                if (!bl) return false;
            }
            catch (2Q q) {
                throw 5h.a(q);
            }
            bl = callSite;
        }
        try {
            if (zArray == null) return bl;
            if (!bl) return false;
            return true;
        }
        catch (2Q q) {
            throw 5h.a(q);
        }
    }

    private boolean 8(Object[] objectArray) {
        Object object;
        block10: {
            long l;
            block11: {
                block8: {
                    l = (Long)objectArray[0];
                    long l2 = l = b ^ l;
                    long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30208))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30209));
                    long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30210))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30211));
                    long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30212))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30213));
                    0Z[] zArray = 9J.5();
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l5;
                    CallSite callSite = 5h.c("\u00ee", (Object)5h.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30214)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30215)), (long)l);
                    try {
                        block9: {
                            try {
                                try {
                                    try {
                                        if (zArray == null) break block8;
                                        if (callSite == -1) break block9;
                                    }
                                    catch (2Q q) {
                                        throw 5h.a(q);
                                    }
                                    object = callSite;
                                    if (zArray == null) break block10;
                                }
                                catch (2Q q) {
                                    throw 5h.a(q);
                                }
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = l3;
                                objectArray3[0] = (int)object;
                                if (5h.c("t", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30216)), (long)l) != false) break block11;
                            }
                            catch (2Q q) {
                                throw 5h.a(q);
                            }
                        }
                        Object[] objectArray4 = new Object[1];
                        objectArray4[0] = l4;
                        5h.c("\u00ee", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30217)), (long)l);
                    }
                    catch (2Q q) {
                        throw 5h.a(q);
                    }
                }
                return false;
            }
            5h.c("\u00c8", (Object)this, (boolean)5h.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5h.class, 3445)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30218)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30219)), (long)l);
            object = true;
        }
        return (boolean)object;
    }

    private void 8l(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        5h.c("\u00c8", (Object)this, (int)5h.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5h.class, 3446)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30220)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30221)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(5h.class, 102);
                5h.b = dev.krypton.d.a(-971286826174287318L, -2542274597490405605L, MethodHandles.lookup().lookupClass()).a(275056534607062L);
                5h.i = new Object[70];
                5h.j = new String[70];
                5h.b();
                5h.e = new HashMap<K, V>(13);
                var0 = 5h.b ^ 83590774686153L;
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
                var8_3 = new long[13];
                var5_4 = 0;
                var6_5 = "\u00aa\u007f\u00aa\u00f7\u00f38\u001fn\u00ddk\u0002\n\u00d6c\f\u00c1\u00f4R`[\u00ec\u00905\u001d\u0080\u0086\u00d9H\u00d7\u00fa\u00cd_\u00cbi\u0081t\u0080\u009a\u00e2\u00a5\u00ed\u001f.:\u0007\u00e5\u008d\u00eaL\u00a4\u00e4\u0083\u00d7\u0093\u0094y\u00d6isb\u009d5'Z\u00cb\t\u00a0KoPc\u00e0\u00a1\u0095i|\u009d\u00a8\n\u008f\u00d0\u000b\u00ba\u00bd\u00b9\u00d4\u0082\u0012";
                var7_6 = "\u00aa\u007f\u00aa\u00f7\u00f38\u001fn\u00ddk\u0002\n\u00d6c\f\u00c1\u00f4R`[\u00ec\u00905\u001d\u0080\u0086\u00d9H\u00d7\u00fa\u00cd_\u00cbi\u0081t\u0080\u009a\u00e2\u00a5\u00ed\u001f.:\u0007\u00e5\u008d\u00eaL\u00a4\u00e4\u0083\u00d7\u0093\u0094y\u00d6isb\u009d5'Z\u00cb\t\u00a0KoPc\u00e0\u00a1\u0095i|\u009d\u00a8\n\u008f\u00d0\u000b\u00ba\u00bd\u00b9\u00d4\u0082\u0012".length();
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
                    var6_5 = "h\u0005dL\u0084\u00eed<\u0083t\u00a1\u00e31o\u009bQ";
                    var7_6 = "h\u0005dL\u0084\u00eed<\u0083t\u00a1\u00e31o\u009bQ".length();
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
        5h.c = var8_3;
        5h.d = new Integer[13];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30222))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5h.class, 3447));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17345)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17346)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17347), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5h.class, 3448))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5h.class, 3449))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5h.class, 3450))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5h.class, 3451));
            5h.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5h.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17348)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17349)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17350)) + methodType.toString(), exception);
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
            case 0 -> 39;
            case 1 -> 53;
            case 2 -> 31;
            case 3 -> 12;
            case 4 -> 34;
            case 5 -> 36;
            case 6 -> 44;
            case 7 -> 28;
            case 8 -> 42;
            case 9 -> 10;
            case 10 -> 35;
            case 11 -> 22;
            case 12 -> 49;
            case 13 -> 52;
            case 14 -> 43;
            case 15 -> 51;
            case 16 -> 14;
            case 17 -> 62;
            case 18 -> 27;
            case 19 -> 57;
            case 20 -> 48;
            case 21 -> 15;
            case 22 -> 32;
            case 23 -> 63;
            case 24 -> 56;
            case 25 -> 11;
            case 26 -> 25;
            case 27 -> 45;
            case 28 -> 46;
            case 29 -> 19;
            case 30 -> 1;
            case 31 -> 17;
            case 32 -> 4;
            case 33 -> 58;
            case 34 -> 18;
            case 35 -> 8;
            case 36 -> 61;
            case 37 -> 26;
            case 38 -> 3;
            case 39 -> 21;
            case 40 -> 40;
            case 41 -> 7;
            case 42 -> 33;
            case 43 -> 6;
            case 44 -> 50;
            case 45 -> 37;
            case 46 -> 2;
            case 47 -> 30;
            case 48 -> 59;
            case 49 -> 20;
            case 50 -> 5;
            case 51 -> 47;
            case 52 -> 38;
            case 53 -> 16;
            case 54 -> 24;
            case 55 -> 9;
            case 56 -> 41;
            case 57 -> 23;
            case 58 -> 13;
            case 59 -> 54;
            case 60 -> 29;
            case 61 -> 60;
            case 62 -> 0;
            default -> 55;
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
        5h.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17351);
        objectArray[1] = Boolean.TYPE;
        5h.j[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17352);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17353);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17354);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17355);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17356);
        objectArray[6] = Integer.TYPE;
        5h.j[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17357);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17358);
        objectArray[8] = Void.TYPE;
        5h.j[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17359);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17360);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17361);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17362);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17363);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17364);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17365);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17366);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17367);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17368);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17369);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17370);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17371);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17372);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17373);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17374);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17375);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17376);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17377);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17378);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17379);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17380);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17381);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17382);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17383);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17384);
        objectArray[34] = Long.TYPE;
        5h.j[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17385);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17386);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17387);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17388);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17389);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17390);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17391);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17392);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17393);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17394);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17395);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17396);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17397);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17398);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17399);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17400);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17401);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17402);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17403);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17404);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17405);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17406);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17407);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17408);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17409);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17410);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17411);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17412);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17413);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17414);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17415);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17416);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17417);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17418);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17419);
        Object[] objectArray2 = objectArray;
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17420);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5h.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                5h.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 5h.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5h.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5h.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 5h.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5h.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5h.c(clazz3, string2, clazz2)) != null) {
                    5h.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5h.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5h.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17421))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5h.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30223), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17422)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 5h.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5h.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5h.e(l, l2);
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
                clazz3 = 5h.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5h.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5h.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5h.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17423))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5h.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30224), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5h.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5h.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17424))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5h.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5h.class, 30225), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17425)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17426));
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
            if (c == '$' || c == '\u00c8' || c == '\u00d1' || c == 'V') {
                field = 5h.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '$' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c8' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5h.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ee' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 't' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17427)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17428)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17429)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5h.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17430)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17431)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5h.class, 17432)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5h.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5h.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

