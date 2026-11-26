/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.1E;
import dev.krypton.1t;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.3T;
import dev.krypton.3W;
import dev.krypton.4X;
import dev.krypton.4a;
import dev.krypton.4j;
import dev.krypton.5u;
import dev.krypton.6Z;
import dev.krypton.71;
import dev.krypton.7e;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_5321;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5y
extends 5u {
    private 4X 1;
    private 4X 0;
    private 4j 5;
    private 4j 3;
    private 4X 2;
    private final Map 4;
    private final Map 2Y;
    private final Set 2x;
    private ExecutorService 6;
    private class_5321 9;
    private volatile int 85;
    private int 8;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String QyBmEdPYao = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5y(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32800))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32801));
        super(l2);
        this.4 = new ConcurrentHashMap();
        this.2Y = new ConcurrentHashMap();
        this.2x = 5y.c("\u00d4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32802)), (long)l);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @Override
    public native void 3();

    @3T
    public void 0(1t t) {
        long l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32803));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32804))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32805));
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        5y.c("\u00f8", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32806)), (long)l);
        5y.c("O", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32807)), (long)l);
    }

    @3T
    public void 0(1E e) {
        long l;
        long l2 = l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32808));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32809))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32810));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32811))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32812));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32813))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32814));
        try {
            if (5y.c("\u00e2", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32815)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32816)), (long)l) == null) {
                return;
            }
        }
        catch (2Q q) {
            throw 5y.a(q);
        }
        CallSite callSite = 5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32817)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32818)), (long)l);
        CallSite callSite2 = 5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32819)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32820)), (long)l);
        try {
            Object[] objectArray = new Object[3];
            objectArray[2] = l4;
            objectArray[1] = (int)callSite2;
            objectArray[0] = (int)callSite;
            if (5y.c("\u00f8", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32821)), (long)l) == false) {
                return;
            }
        }
        catch (2Q q) {
            throw 5y.a(q);
        }
        class_1923 class_19232 = new class_1923((int)callSite, (int)callSite2);
        Object[] objectArray = new Object[2];
        objectArray[1] = l5;
        objectArray[0] = class_19232;
        5y.c("\u00f8", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32822)), (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = class_19232;
        5y.c("\u00f8", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32823)), (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @3T
    public void 8(4a a2) {
        5y y;
        long l;
        long l2;
        block21: {
            long l3;
            block22: {
                String[] stringArray;
                block20: {
                    CallSite callSite;
                    block19: {
                        5y y2;
                        long l4;
                        block17: {
                            block18: {
                                block16: {
                                    long l5 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32824));
                                    l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32825))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32826));
                                    l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32827))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32828));
                                    l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32829))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32830));
                                    stringArray = 7e.3();
                                    try {
                                        try {
                                            y2 = this;
                                            if (stringArray != null) break block16;
                                            if (5y.c("\u00e2", (Object)5y.c("\u00e2", (Object)y2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32831)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32832)), (long)l2) == null) return;
                                        }
                                        catch (2Q q) {
                                            throw 5y.a(q);
                                        }
                                        y2 = this;
                                    }
                                    catch (2Q q) {
                                        throw 5y.a(q);
                                    }
                                }
                                try {
                                    try {
                                        if (stringArray != null) break block17;
                                        if (5y.c("\u00e2", (Object)5y.c("\u00e2", (Object)y2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32833)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32834)), (long)l2) != null) break block18;
                                        return;
                                    }
                                    catch (2Q q) {
                                        throw 5y.a(q);
                                    }
                                }
                                catch (2Q q) {
                                    throw 5y.a(q);
                                }
                            }
                            y2 = this;
                        }
                        callSite = 5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)5y.c("\u00e2", (Object)y2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32835)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32836)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32837)), (long)l2);
                        try {
                            try {
                                if (stringArray != null) break block19;
                                if (callSite == 5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32838)), (long)l2)) break block20;
                            }
                            catch (2Q q) {
                                throw 5y.a(q);
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l4;
                            5y.c("\u00f8", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32839)), (long)l2);
                        }
                        catch (2Q q) {
                            throw 5y.a(q);
                        }
                    }
                    5y.c("O", (Object)this, (class_5321)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32840)), (long)l2);
                }
                try {
                    try {
                        y = this;
                        if (stringArray != null) break block21;
                        reference v10 = 5y.c("\u00e2", (Object)y, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32841)), (long)l2) + true;
                        5y.c("O", (Object)y, (int)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32842)), (long)l2);
                        if (v10 >= 5y.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5y.class, 3699)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32843)) ^ l2))) break block22;
                        return;
                    }
                    catch (2Q q) {
                        throw 5y.a(q);
                    }
                }
                catch (2Q q) {
                    throw 5y.a(q);
                }
            }
            5y.c("O", (Object)this, (int)5y.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5y.class, 3700)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32844)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32845)), (long)l2);
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            5y.c("\u00f8", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32846)), (long)l2);
            y = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        5y.c("\u00f8", (Object)y, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32847)), (long)l2);
    }

    /*
     * Unable to fully structure code
     */
    @3T
    public void 5(71 var1_1) {
        block43: {
            block42: {
                block37: {
                    block39: {
                        block38: {
                            block35: {
                                block36: {
                                    block34: {
                                        v0 = var2_2 = 5y.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32848));
                                        var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32849))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32850));
                                        var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32851))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32852));
                                        var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32853))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32854));
                                        var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32855))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32856));
                                        var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32857))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32858));
                                        var14_8 = 7e.3();
                                        try {
                                            try {
                                                v1 = this;
                                                if (var14_8 != null) break block34;
                                                if (5y.c("\u00e2", (Object)5y.c("\u00e2", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32859)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32860)), (long)var2_2) != null) {
                                                }
                                                ** GOTO lbl30
                                            }
                                            catch (2Q v2) {
                                                throw 5y.a(v2);
                                            }
                                            v1 = this;
                                        }
                                        catch (2Q v3) {
                                            throw 5y.a(v3);
                                        }
                                    }
                                    try {
                                        try {
                                            if (var14_8 != null) break block35;
                                            if (5y.c("\u00e2", (Object)5y.c("\u00e2", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32861)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32862)), (long)var2_2) != null) break block36;
                                        }
                                        catch (2Q v4) {
                                            throw 5y.a(v4);
                                        }
lbl30:
                                        // 2 sources

                                        return;
                                    }
                                    catch (2Q v5) {
                                        throw 5y.a(v5);
                                    }
                                }
                                v1 = this;
                            }
                            v6 = new Object[1];
                            v6[0] = var10_6;
                            var15_9 = 5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32863)), (long)var2_2), (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32864)), (long)var2_2);
                            var16_10 = new 2l((int)5y.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5y.class, 3701)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32865)) ^ var2_2)), 0, 0, (int)var15_9, var12_7);
                            var17_11 = new 2l((int)5y.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5y.class, 3702)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32866)) ^ var2_2)), (int)5y.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5y.class, 3703)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32867)) ^ var2_2)), 0, (int)var15_9, var12_7);
                            try {
                                v7 = 5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32868)), (long)var2_2);
                                if (var14_8 != null) break block37;
                                if (5y.c("\u00f8", (Object)v7, (long)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32869)), (long)var2_2) == false) break block38;
                            }
                            catch (2Q v8) {
                                throw 5y.a(v8);
                            }
                            var18_12 = 5y.c("\u00f8", (Object)5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32870)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32871)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32872)), (long)var2_2);
                            while (5y.c("\u00f8", (Object)var18_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32873)), (long)var2_2) != false) {
                                block40: {
                                    var19_13 = (Map.Entry)5y.c("\u00f8", (Object)var18_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32874)), (long)var2_2);
                                    var20_14 = (class_1923)5y.c("\u00f8", (Object)var19_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32875)), (long)var2_2);
                                    try {
                                        try {
                                            try {
                                                v9 = this;
                                                if (var14_8 != null) break block39;
                                                if (var14_8 != null) break block40;
                                            }
                                            catch (2Q v10) {
                                                throw 5y.a(v10);
                                            }
                                            v11 = new Object[3];
                                            v11[2] = var6_4;
                                            v11[1] = (int)5y.c("\u00e2", (Object)var20_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32877)), (long)var2_2);
                                            v11[0] = (int)5y.c("\u00e2", (Object)var20_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32876)), (long)var2_2);
                                            if (5y.c("\u00f8", (Object)v9, (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32878)), (long)var2_2) == false) {
                                                continue;
                                            }
                                        }
                                        catch (2Q v12) {
                                            throw 5y.a(v12);
                                        }
                                    }
                                    catch (2Q v13) {
                                        throw 5y.a(v13);
                                    }
                                    v14 = 5y.c("\u00f8", (Object)var19_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32879)), (long)var2_2);
                                }
                                var21_15 = 5y.c("\u00f8", (Object)((List)v14), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32880)), (long)var2_2);
                                while (5y.c("\u00f8", (Object)var21_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32881)), (long)var2_2) != false) {
                                    var22_16 = (3W)5y.c("\u00f8", (Object)var21_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32882)), (long)var2_2);
                                    try {
                                        v15 = 5y.c("\u00e2", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32883)), (long)var2_2);
                                        v16 = (double)5y.c("\u00e2", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32884)), (long)var2_2);
                                        v17 = (double)5y.c("\u00e2", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32885)), (long)var2_2);
                                        v18 = var22_16;
                                        if (var14_8 == null) {
                                            v19 = new Object[11];
                                            v19[10] = var8_5;
                                            v19[9] = 0;
                                            v19[8] = 5y.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32890)), (long)var2_2);
                                            v19[7] = var16_10;
                                            v19[6] = var16_10;
                                            v19[5] = (double)(5y.c("\u00e2", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32889)), (long)var2_2) + true);
                                            v19[4] = (double)5y.c("\u00e2", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32888)), (long)var2_2);
                                            v19[3] = (double)(5y.c("\u00e2", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32887)), (long)var2_2) + true);
                                            v19[2] = (double)5y.c("\u00e2", (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32886)), (long)var2_2);
                                            v19[1] = v17;
                                            v19[0] = v16;
                                            5y.c("\u00f8", (Object)v15, (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32891)), (long)var2_2);
                                            if (var14_8 == null) continue;
                                            break;
                                        }
                                        ** GOTO lbl158
                                    }
                                    catch (2Q v20) {
                                        throw 5y.a(v20);
                                    }
                                }
                                if (var14_8 == null) continue;
                            }
                        }
                        v9 = this;
                    }
                    try {
                        if (var14_8 != null) break block42;
                        v7 = 5y.c("\u00e2", (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32892)), (long)var2_2);
                    }
                    catch (2Q v21) {
                        throw 5y.a(v21);
                    }
                }
                try {
                    if (5y.c("\u00f8", (Object)v7, (long)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32893)), (long)var2_2) == false) break block43;
                    v9 = this;
                }
                catch (2Q v22) {
                    throw 5y.a(v22);
                }
            }
            var18_12 = 5y.c("\u00f8", (Object)5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32894)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32895)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32896)), (long)var2_2);
            block26: while (5y.c("\u00f8", (Object)var18_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32897)), (long)var2_2) != false) {
                var19_13 = (Map.Entry)5y.c("\u00f8", (Object)var18_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32898)), (long)var2_2);
                v23 = 5y.c("\u00f8", (Object)var19_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32899)), (long)var2_2);
                block27: while (true) {
                    var20_14 = (class_1923)v23;
                    v24 = this;
                    if (var14_8 == null) {
                        try {
                            v25 = new Object[3];
                            v25[2] = var6_4;
                            v25[1] = (int)5y.c("\u00e2", (Object)var20_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32901)), (long)var2_2);
                            v25[0] = (int)5y.c("\u00e2", (Object)var20_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32900)), (long)var2_2);
                            if (5y.c("\u00f8", (Object)v24, (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32902)), (long)var2_2) == false) {
                                continue block26;
                            }
                        }
                        catch (2Q v26) {
                            throw 5y.a(v26);
                        }
                        v24 = 5y.c("\u00f8", (Object)var19_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32903)), (long)var2_2);
                    }
                    var21_15 = 5y.c("\u00f8", (Object)((List)v24), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32904)), (long)var2_2);
                    while (5y.c("\u00f8", (Object)var21_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32905)), (long)var2_2) != false) {
                        var22_16 = (3W)5y.c("\u00f8", (Object)var21_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32906)), (long)var2_2);
                        v23 = var1_1;
                        if (var14_8 != null) continue block27;
                        v15 = 5y.c("\u00e2", (Object)v23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32907)), (long)var2_2);
                        v16 = (double)5y.c("\u00e2", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32908)), (long)var2_2);
                        v17 = (double)5y.c("\u00e2", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32909)), (long)var2_2);
                        v18 = var22_16;
lbl158:
                        // 2 sources

                        v27 = new Object[11];
                        v27[10] = var8_5;
                        v27[9] = 0;
                        v27[8] = 5y.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32916)), (long)var2_2);
                        v27[7] = var17_11;
                        v27[6] = var17_11;
                        v27[5] = (double)(5y.c("\u00e2", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32914)), (long)var2_2) + 5y.c("\u00e2", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32915)), (long)var2_2));
                        v27[4] = (double)5y.c("\u00e2", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32913)), (long)var2_2);
                        v27[3] = (double)(5y.c("\u00e2", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32911)), (long)var2_2) + 5y.c("\u00e2", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32912)), (long)var2_2));
                        v27[2] = (double)5y.c("\u00e2", (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32910)), (long)var2_2);
                        v27[1] = v17;
                        v27[0] = v16;
                        5y.c("\u00f8", (Object)v15, (Object)v27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32917)), (long)var2_2);
                        if (var14_8 == null) continue;
                    }
                    break;
                }
                if (var14_8 == null) continue;
            }
        }
    }

    private void 4B(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        5y y = this;
        5y.c("O", (Object)y, (int)(5y.c("\u00e2", (Object)y, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32918)), (long)l) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32919)), (long)l);
        5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32920)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32921)), (long)l);
        5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32922)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32923)), (long)l);
        5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32924)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32925)), (long)l);
        5y.c("O", (Object)this, (int)5y.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5y.class, 3704)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32926)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32927)), (long)l);
    }

    private boolean 9(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32928))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32929));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = n2;
        objectArray2[2] = n;
        objectArray2[1] = l2;
        objectArray2[0] = 5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32930)), (long)l);
        return (boolean)5y.c("\u00d4", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32931)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 4T(Object[] var1_1) {
        block20: {
            block21: {
                block19: {
                    var2_2 = (Long)var1_1[0];
                    v0 = var2_2 = 5y.b ^ var2_2;
                    var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32932))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32933));
                    var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32934))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32935));
                    var8_5 = 7e.3();
                    try {
                        try {
                            v1 = this;
                            if (var8_5 != null) break block19;
                            if (5y.c("\u00e2", (Object)5y.c("\u00e2", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32936)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32937)), (long)var2_2) != null) {
                            }
                            ** GOTO lbl29
                        }
                        catch (2Q v2) {
                            throw 5y.a(v2);
                        }
                        v1 = this;
                    }
                    catch (2Q v3) {
                        throw 5y.a(v3);
                    }
                }
                try {
                    try {
                        if (var8_5 != null) break block20;
                        if (5y.c("\u00e2", (Object)5y.c("\u00e2", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32938)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32939)), (long)var2_2) != null) break block21;
                    }
                    catch (2Q v4) {
                        throw 5y.a(v4);
                    }
lbl29:
                    // 2 sources

                    return;
                }
                catch (2Q v5) {
                    throw 5y.a(v5);
                }
            }
            v1 = this;
        }
        v6 = new Object[1];
        v6[0] = var6_4;
        var9_6 = 5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32940)), (long)var2_2), (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32941)), (long)var2_2);
        var10_7 = 5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32942)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32943)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32944)), (long)var2_2) >> 4;
        var11_8 = 5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32945)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32946)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32947)), (long)var2_2) >> 4;
        var12_9 = var10_7 - var9_6;
        block10: while (true) {
            v7 = var12_9;
            block11: while (v7 <= var10_7 + var9_6) {
                v8 = var13_10 = var11_8 - var9_6;
                while (var13_10 <= var11_8 + var9_6) {
                    block24: {
                        block22: {
                            block23: {
                                try {
                                    v9 = this;
                                    v10 = var8_5;
                                    if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32948))) break block22;
                                    if (v10 != null) break block23;
                                    v7 = 5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)5y.c("\u00e2", (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32949)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32950)), (long)var2_2), (int)var12_9, (int)var13_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32951)), (long)var2_2);
                                    if (var8_5 != null) continue block11;
                                }
                                catch (2Q v11) {
                                    throw 5y.a(v11);
                                }
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32952)) <= var2_2) continue;
                                if (v7 == false) break block24;
                                v9 = this;
                            }
                            v12 = new Object[2];
                            v12[1] = var4_3;
                            v10 = v12;
                            v12[0] = new class_1923((int)var12_9, (int)var13_10);
                        }
                        5y.c("\u00f8", (Object)v9, (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32953)), (long)var2_2);
                    }
                    ++var13_10;
lbl70:
                    // 2 sources

                    ** while (var8_5 != null)
lbl71:
                    // 1 sources

                }
lbl72:
                // 2 sources

                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32954)) <= var2_2) ** GOTO lbl70
                ++var12_9;
                if (var8_5 == null) continue block10;
            }
            break;
        }
    }

    private void 4m(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32955))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32956));
        5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32957)), (long)l), arg_0 -> this.5(l2, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32958)), (long)l);
        5y.c("\u00f8", (Object)5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32959)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32960)), (long)l), arg_0 -> this.5(l2, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32961)), (long)l);
        5y.c("\u00f8", (Object)5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32962)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32963)), (long)l), arg_0 -> this.5(l2, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32964)), (long)l);
    }

    private void 8n(Object[] objectArray) {
        long l = (Long)objectArray[1];
        class_1923 class_19232 = (class_1923)objectArray[0];
        l = b ^ l;
        5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32965)), (long)l), (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32966)), (long)l);
        5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32967)), (long)l), (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32968)), (long)l);
        5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32969)), (long)l), (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32970)), (long)l);
    }

    private void 83(Object[] objectArray) {
        5y y;
        CallSite callSite;
        int n;
        int n2;
        int n3;
        class_1923 class_19232;
        long l;
        block11: {
            CallSite callSite2;
            block9: {
                String[] stringArray;
                block10: {
                    block8: {
                        CallSite callSite3;
                        block7: {
                            l = (Long)objectArray[1];
                            class_19232 = (class_1923)objectArray[0];
                            long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32971))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32972));
                            n3 = (int)(l2 >>> 32);
                            n2 = (int)(l2 << 32 >>> 48);
                            n = (int)(l2 << 48 >>> 48);
                            stringArray = 7e.3();
                            callSite = 5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32973)), (long)l);
                            try {
                                callSite3 = callSite;
                                if (stringArray != null) break block7;
                                if (callSite3 == null) break block8;
                            }
                            catch (2Q q) {
                                throw 5y.a(q);
                            }
                            callSite3 = callSite;
                        }
                        try {
                            callSite2 = 5y.c("\u00f8", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32974)), (long)l);
                            if (stringArray != null) break block9;
                            if (callSite2 == false) break block10;
                        }
                        catch (2Q q) {
                            throw 5y.a(q);
                        }
                    }
                    return;
                }
                try {
                    y = this;
                    if (stringArray != null) break block11;
                    callSite2 = 5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)y, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32975)), (long)l), (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32976)), (long)l);
                }
                catch (2Q q) {
                    throw 5y.a(q);
                }
            }
            if (callSite2 == false) {
                return;
            }
            y = this;
        }
        CallSite callSite4 = 5y.c("\u00e2", (Object)y, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32977)), (long)l);
        5y.c("\u00f8", (Object)callSite, () -> this.2((int)callSite4, class_19232, n3, (short)n2, (char)n), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32978)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 8o(Object[] var1_1) {
        block31: {
            block24: {
                var7_2 = (Integer)var1_1[6];
                var8_3 = (Integer)var1_1[5];
                var4_4 = (Integer)var1_1[3];
                var9_5 = (Integer)var1_1[7];
                var10_6 = (List)var1_1[0];
                var6_7 = (Integer)var1_1[4];
                var5_8 = (6Z)var1_1[1];
                var2_9 = (Long)var1_1[2];
                var11_10 = ((var2_9 = 5y.b ^ var2_9) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32979))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32980));
                var14_11 = 0;
                var15_12 = 0;
                var16_13 = var8_3;
                var13_14 = 7e.3();
                while (var16_13 < var7_2) {
                    block26: {
                        block27: {
                            block28: {
                                block29: {
                                    block30: {
                                        block25: {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            v0 = new Object[5];
                                                            v0[4] = var6_7;
                                                            v0[3] = var16_13;
                                                            v0[2] = var11_10;
                                                            v0[1] = var4_4;
                                                            v0[0] = var5_8;
                                                            v1 /* !! */  = (int)5y.c("\u00d4", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32981)), (long)var2_9);
                                                            if (var2_9 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32982)) || var13_14 != null) break block24;
                                                            v2 = var13_14;
                                                            if (var2_9 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32983))) {
                                                                if (v2 != null) break block25;
                                                            }
                                                            ** GOTO lbl66
                                                        }
                                                        catch (2Q v3) {
                                                            throw 5y.a(v3);
                                                        }
                                                        if (v1 /* !! */  != 0) {
                                                        }
                                                        ** GOTO lbl58
                                                    }
                                                    catch (2Q v4) {
                                                        throw 5y.a(v4);
                                                    }
                                                    ++var14_11;
                                                    v5 = var13_14;
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32984)) <= var2_9) break block26;
                                                    if (v5 != null) break block27;
                                                }
                                                catch (2Q v6) {
                                                    throw 5y.a(v6);
                                                }
                                                if (var15_12 != 0) break block28;
                                            }
                                            catch (2Q v7) {
                                                throw 5y.a(v7);
                                            }
                                            v8 = var16_13;
                                            if (var2_9 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32985))) break block25;
                                            var15_12 = v8;
                                            try {
                                                if (var13_14 == null) break block28;
lbl58:
                                                // 2 sources

                                                v8 = var14_11;
                                            }
                                            catch (2Q v9) {
                                                throw 5y.a(v9);
                                            }
                                        }
                                        try {
                                            try {
                                                v2 = var13_14;
lbl66:
                                                // 2 sources

                                                if (v2 != null) break block29;
                                                if (v8 < var9_5) break block30;
                                            }
                                            catch (2Q v10) {
                                                throw 5y.a(v10);
                                            }
                                            5y.c("\u00f8", (Object)var10_6, (Object)new 3W(var4_4, var6_7, var15_12, var15_12 + var14_11, 1, 1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32986)), (long)var2_9);
                                        }
                                        catch (2Q v11) {
                                            throw 5y.a(v11);
                                        }
                                    }
                                    var14_11 = 0;
                                    v8 = 0;
                                }
                                var15_12 = v8;
                            }
                            ++var16_13;
                        }
                        v5 = var13_14;
                    }
                    if (v5 == null) continue;
                }
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32987)) < var2_9) break block31;
                v1 /* !! */  = var14_11;
            }
            try {
                try {
                    if (var13_14 != null || v1 /* !! */  < var9_5) break block31;
                }
                catch (2Q v12) {
                    throw 5y.a(v12);
                }
                v1 /* !! */  = (int)5y.c("\u00f8", (Object)var10_6, (Object)new 3W(var4_4, var6_7, var15_12, var15_12 + var14_11, 1, 1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32988)), (long)var2_9);
            }
            catch (2Q v13) {
                throw 5y.a(v13);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 8O(Object[] var1_1) {
        block31: {
            block24: {
                var5_2 = (Integer)var1_1[3];
                var8_3 = (Long)var1_1[1];
                var6_4 = (Integer)var1_1[7];
                var2_5 = (Integer)var1_1[6];
                var10_6 = (List)var1_1[0];
                var4_7 = (Integer)var1_1[4];
                var3_8 = (Integer)var1_1[5];
                var7_9 = (6Z)var1_1[2];
                var11_10 = ((var8_3 = 5y.b ^ var8_3) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32989))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32990));
                var14_11 = 0;
                var15_12 = 0;
                var13_13 = 7e.3();
                var16_14 = var3_8;
                while (var16_14 < var2_5) {
                    block26: {
                        block27: {
                            block28: {
                                block29: {
                                    block30: {
                                        block25: {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            v0 = new Object[5];
                                                            v0[4] = var4_7;
                                                            v0[3] = var16_14;
                                                            v0[2] = var11_10;
                                                            v0[1] = var5_2;
                                                            v0[0] = var7_9;
                                                            v1 /* !! */  = (int)5y.c("\u00d4", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32991)), (long)var8_3);
                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32992)) < var8_3 || var13_13 != null) break block24;
                                                            v2 = var13_13;
                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32993)) > var8_3) {
                                                                if (v2 != null) break block25;
                                                            }
                                                            ** GOTO lbl66
                                                        }
                                                        catch (2Q v3) {
                                                            throw 5y.a(v3);
                                                        }
                                                        if (v1 /* !! */  != 0) {
                                                        }
                                                        ** GOTO lbl58
                                                    }
                                                    catch (2Q v4) {
                                                        throw 5y.a(v4);
                                                    }
                                                    ++var14_11;
                                                    v5 = var13_13;
                                                    if (var8_3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32994))) break block26;
                                                    if (v5 != null) break block27;
                                                }
                                                catch (2Q v6) {
                                                    throw 5y.a(v6);
                                                }
                                                if (var15_12 != 0) break block28;
                                            }
                                            catch (2Q v7) {
                                                throw 5y.a(v7);
                                            }
                                            v8 = var16_14;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32995)) <= var8_3) break block25;
                                            var15_12 = v8;
                                            try {
                                                if (var13_13 == null) break block28;
lbl58:
                                                // 2 sources

                                                v8 = var14_11;
                                            }
                                            catch (2Q v9) {
                                                throw 5y.a(v9);
                                            }
                                        }
                                        try {
                                            try {
                                                v2 = var13_13;
lbl66:
                                                // 2 sources

                                                if (v2 != null) break block29;
                                                if (v8 < var6_4) break block30;
                                            }
                                            catch (2Q v10) {
                                                throw 5y.a(v10);
                                            }
                                            5y.c("\u00f8", (Object)var10_6, (Object)new 3W(var5_2, var4_7, var15_12, var15_12 + var14_11, 3, 1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32996)), (long)var8_3);
                                        }
                                        catch (2Q v11) {
                                            throw 5y.a(v11);
                                        }
                                    }
                                    var14_11 = 0;
                                    v8 = 0;
                                }
                                var15_12 = v8;
                            }
                            ++var16_14;
                        }
                        v5 = var13_13;
                    }
                    if (v5 == null) continue;
                }
                if (var8_3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32997))) break block31;
                v1 /* !! */  = var14_11;
            }
            try {
                try {
                    if (var13_13 != null || v1 /* !! */  < var6_4) break block31;
                }
                catch (2Q v12) {
                    throw 5y.a(v12);
                }
                v1 /* !! */  = (int)5y.c("\u00f8", (Object)var10_6, (Object)new 3W(var5_2, var4_7, var15_12, var15_12 + var14_11, 3, 1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32998)), (long)var8_3);
            }
            catch (2Q v13) {
                throw 5y.a(v13);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 8i(Object[] var1_1) {
        block31: {
            block24: {
                var7_2 = (Long)var1_1[2];
                var3_3 = (Integer)var1_1[3];
                var9_4 = (Integer)var1_1[6];
                var6_5 = (Integer)var1_1[7];
                var5_6 = (Integer)var1_1[5];
                var10_7 = (6Z)var1_1[1];
                var2_8 = (Integer)var1_1[4];
                var4_9 = (List)var1_1[0];
                var11_10 = ((var7_2 = 5y.b ^ var7_2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 32999))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33000));
                var14_11 = 0;
                var15_12 = 0;
                var13_13 = 7e.3();
                var16_14 = var5_6;
                while (var16_14 < var9_4) {
                    block26: {
                        block27: {
                            block28: {
                                block29: {
                                    block30: {
                                        block25: {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            v0 = new Object[5];
                                                            v0[4] = var2_8;
                                                            v0[3] = var16_14;
                                                            v0[2] = var3_3;
                                                            v0[1] = var11_10;
                                                            v0[0] = var10_7;
                                                            v1 /* !! */  = (int)5y.c("\u00d4", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33001)), (long)var7_2);
                                                            if (var7_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33002)) || var13_13 != null) break block24;
                                                            v2 = var13_13;
                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33003)) > var7_2) {
                                                                if (v2 != null) break block25;
                                                            }
                                                            ** GOTO lbl66
                                                        }
                                                        catch (2Q v3) {
                                                            throw 5y.a(v3);
                                                        }
                                                        if (v1 /* !! */  != 0) {
                                                        }
                                                        ** GOTO lbl58
                                                    }
                                                    catch (2Q v4) {
                                                        throw 5y.a(v4);
                                                    }
                                                    ++var14_11;
                                                    v5 = var13_13;
                                                    if (var7_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33004))) break block26;
                                                    if (v5 != null) break block27;
                                                }
                                                catch (2Q v6) {
                                                    throw 5y.a(v6);
                                                }
                                                if (var15_12 != 0) break block28;
                                            }
                                            catch (2Q v7) {
                                                throw 5y.a(v7);
                                            }
                                            v8 = var16_14;
                                            if (var7_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33005))) break block25;
                                            var15_12 = v8;
                                            try {
                                                if (var13_13 == null) break block28;
lbl58:
                                                // 2 sources

                                                v8 = var14_11;
                                            }
                                            catch (2Q v9) {
                                                throw 5y.a(v9);
                                            }
                                        }
                                        try {
                                            try {
                                                v2 = var13_13;
lbl66:
                                                // 2 sources

                                                if (v2 != null) break block29;
                                                if (v8 < var6_5) break block30;
                                            }
                                            catch (2Q v10) {
                                                throw 5y.a(v10);
                                            }
                                            5y.c("\u00f8", (Object)var4_9, (Object)new 3W(var3_3, var2_8, var15_12, var15_12 + var14_11, 1, 3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33006)), (long)var7_2);
                                        }
                                        catch (2Q v11) {
                                            throw 5y.a(v11);
                                        }
                                    }
                                    var14_11 = 0;
                                    v8 = 0;
                                }
                                var15_12 = v8;
                            }
                            ++var16_14;
                        }
                        v5 = var13_13;
                    }
                    if (v5 == null) continue;
                }
                if (var7_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33007))) break block31;
                v1 /* !! */  = var14_11;
            }
            try {
                try {
                    if (var13_13 != null || v1 /* !! */  < var6_5) break block31;
                }
                catch (2Q v12) {
                    throw 5y.a(v12);
                }
                v1 /* !! */  = (int)5y.c("\u00f8", (Object)var4_9, (Object)new 3W(var3_3, var2_8, var15_12, var15_12 + var14_11, 1, 3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33008)), (long)var7_2);
            }
            catch (2Q v13) {
                throw 5y.a(v13);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 2(int var1_1, class_1923 var2_2, int var3_3, short var4_4, char var5_5) {
        block53: {
            block60: {
                block61: {
                    block58: {
                        block59: {
                            block52: {
                                block50: {
                                    block51: {
                                        block48: {
                                            block49: {
                                                block47: {
                                                    v0 = var6_6 = ((long)var3_3 << 32 | (long)var4_4 << 48 >>> 32 | (long)var5_5 << 48 >>> 48) ^ 5y.b;
                                                    var8_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33009))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33010));
                                                    var10_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33011))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33012));
                                                    var12_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33013))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33014));
                                                    var14_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33015))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33016));
                                                    var16_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33017))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33018));
                                                    var18_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33019))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33020));
                                                    var20_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33021))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33022));
                                                    var22_14 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33023))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33024));
                                                    var24_15 = 7e.3();
                                                    try {
                                                        try {
                                                            try {
                                                                if (var1_1 == 5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33025)), (long)var6_6)) {
                                                                    v1 = this;
                                                                    if (var3_3 <= 0 || var24_15 != null) break block47;
                                                                }
                                                                ** GOTO lbl45
                                                            }
                                                            catch (2Q v2) {
                                                                throw 5y.a(v2);
                                                            }
                                                            if (5y.c("\u00e2", (Object)5y.c("\u00e2", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33026)), (long)var6_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33027)), (long)var6_6) != null) {
                                                            }
                                                            ** GOTO lbl45
                                                        }
                                                        catch (2Q v3) {
                                                            throw 5y.a(v3);
                                                        }
                                                        v1 = this;
                                                    }
                                                    catch (2Q v4) {
                                                        throw 5y.a(v4);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        v5 = var24_15;
                                                        if (var4_4 < 0) {
                                                            if (v5 != null) break block48;
                                                            v6 = new Object[1];
                                                            v6[0] = var10_8;
                                                            if (5y.c("\u00f8", (Object)v1, (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33028)), (long)var6_6) != false) break block49;
                                                        }
                                                        ** GOTO lbl59
                                                    }
                                                    catch (2Q v7) {
                                                        throw 5y.a(v7);
                                                    }
lbl45:
                                                    // 3 sources

                                                    return;
                                                }
                                                catch (2Q v8) {
                                                    throw 5y.a(v8);
                                                }
                                            }
                                            v1 = this;
                                        }
                                        try {
                                            try {
                                                v9 = new Object[3];
                                                v9[2] = var18_12;
                                                v9[1] = (int)5y.c("\u00e2", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33030)), (long)var6_6);
                                                v5 = v9;
                                                v9[0] = (int)5y.c("\u00e2", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33029)), (long)var6_6);
lbl59:
                                                // 2 sources

                                                v10 = 5y.c("\u00f8", (Object)v1, (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33031)), (long)var6_6);
                                                if (var24_15 != null) break block50;
                                                if (v10 != false) break block51;
                                            }
                                            catch (2Q v11) {
                                                throw 5y.a(v11);
                                            }
                                            5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33032)), (long)var6_6), (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33033)), (long)var6_6);
                                            return;
                                        }
                                        catch (2Q v12) {
                                            throw 5y.a(v12);
                                        }
                                    }
                                    v10 = 5y.c("\u00f8", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33034)), (long)var6_6);
                                }
                                var25_16 = v10;
                                var26_17 = 5y.c("\u00f8", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33035)), (long)var6_6);
                                var27_18 = 5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33036)), (long)var6_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33037)), (long)var6_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33038)), (long)var6_6);
                                var28_19 = 5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33039)), (long)var6_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33040)), (long)var6_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33041)), (long)var6_6);
                                var29_20 = new 6Z((class_1937)5y.c("\u00e2", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33042)), (long)var6_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33043)), (long)var6_6));
                                v13 = new Object[1];
                                v13[0] = var22_14;
                                var30_21 = 5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33044)), (long)var6_6), (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33045)), (long)var6_6);
                                v14 = new Object[2];
                                v14[1] = var12_9;
                                v14[0] = 0L;
                                var31_22 = (int)5y.c("\u00f8", (Object)this, (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33046)), (long)var6_6);
                                var32_23 = new ArrayList<E>();
                                var33_24 = new ArrayList<E>();
                                for (var34_25 = var25_16; var34_25 < var25_16 + var31_22; ++var34_25) {
                                    v15 /* !! */  = var26_17;
                                    if (var4_4 > 0 || var24_15 != null) break block52;
                                    for (var35_26 = v1165836 /* !! */ ; var35_26 < var26_17 + 5y.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5y.class, 3705)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33047)) ^ var6_6)); ++var35_26) {
                                        block56: {
                                            block57: {
                                                block54: {
                                                    block55: {
                                                        try {
                                                            try {
                                                                try {
                                                                    v16 = 5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33048)), (long)var6_6);
                                                                    v17 = var24_15;
                                                                    if (var5_5 >= '\u0000') {
                                                                        if (v17 != null) break block53;
                                                                        v17 = var24_15;
                                                                    }
                                                                    if (v17 != null) break block54;
                                                                }
                                                                catch (2Q v18) {
                                                                    throw 5y.a(v18);
                                                                }
                                                                if (5y.c("\u00f8", (Object)v16, (long)var16_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33049)), (long)var6_6) == false) break block55;
                                                            }
                                                            catch (2Q v19) {
                                                                throw 5y.a(v19);
                                                            }
                                                            v20 = new Object[8];
                                                            v20[7] = (int)var30_21;
                                                            v20[6] = (int)var28_19;
                                                            v20[5] = (int)var27_18;
                                                            v20[4] = (int)var35_26;
                                                            v20[3] = (int)var34_25;
                                                            v20[2] = var8_7;
                                                            v20[1] = var29_20;
                                                            v20[0] = var32_23;
                                                            5y.c("\u00f8", (Object)this, (Object)v20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33050)), (long)var6_6);
                                                        }
                                                        catch (2Q v21) {
                                                            throw 5y.a(v21);
                                                        }
                                                    }
                                                    try {
                                                        v22 = this;
                                                        v23 = var24_15;
                                                        if (var5_5 < '\u0000') break block56;
                                                        if (v23 != null) break block57;
                                                        v24 = 5y.c("\u00e2", (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33051)), (long)var6_6);
                                                    }
                                                    catch (2Q v25) {
                                                        throw 5y.a(v25);
                                                    }
                                                }
                                                try {
                                                    if (5y.c("\u00f8", (Object)v24, (long)var16_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33052)), (long)var6_6) == false) continue;
                                                    v26 = new Object[8];
                                                    v26[7] = (int)var30_21;
                                                    v26[6] = (int)var28_19;
                                                    v26[5] = (int)var27_18;
                                                    v26[4] = (int)var35_26;
                                                    v26[3] = (int)var34_25;
                                                    v26[2] = var29_20;
                                                    v26[1] = var20_13;
                                                    v26[0] = var33_24;
                                                    5y.c("\u00f8", (Object)this, (Object)v26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33053)), (long)var6_6);
                                                    v22 = this;
                                                }
                                                catch (2Q v27) {
                                                    throw 5y.a(v27);
                                                }
                                            }
                                            v28 = new Object[8];
                                            v28[7] = (int)var30_21;
                                            v28[6] = (int)var28_19;
                                            v28[5] = (int)var27_18;
                                            v28[4] = (int)var35_26;
                                            v28[3] = (int)var34_25;
                                            v28[2] = var14_10;
                                            v28[1] = var29_20;
                                            v23 = v28;
                                            v28[0] = var33_24;
                                        }
                                        5y.c("\u00f8", (Object)v22, (Object)v23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33054)), (long)var6_6);
                                        if (var24_15 == null) continue;
                                    }
                                    if (var3_3 >= 0) {
                                        if (var24_15 == null) continue;
                                    }
                                    break block53;
                                }
                                if (var3_3 < 0) break block61;
                                v15 /* !! */  = (CallSite)var1_1;
                            }
                            try {
                                try {
                                    if (var24_15 != null) break block58;
                                    if (v15 /* !! */  == 5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33055)), (long)var6_6)) break block59;
                                }
                                catch (2Q v29) {
                                    throw 5y.a(v29);
                                }
                                return;
                            }
                            catch (2Q v30) {
                                throw 5y.a(v30);
                            }
                        }
                        try {
                            v16 = var32_23;
                            if (var4_4 >= 0 || var24_15 != null) break block60;
                            v15 /* !! */  = 5y.c("\u00f8", v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33056)), (long)var6_6);
                        }
                        catch (2Q v31) {
                            throw 5y.a(v31);
                        }
                    }
                    try {
                        if (v15 /* !! */  == false) {
                            5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33057)), (long)var6_6), (Object)var2_2, var32_23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33058)), (long)var6_6);
                        }
                    }
                    catch (2Q v32) {
                        throw 5y.a(v32);
                    }
                }
                v16 = var33_24;
            }
            try {
                try {
                    if (var24_15 != null || 5y.c("\u00f8", v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33059)), (long)var6_6) != false) break block53;
                }
                catch (2Q v33) {
                    throw 5y.a(v33);
                }
                v16 = 5y.c("\u00f8", (Object)5y.c("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33060)), (long)var6_6), (Object)var2_2, var33_24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33061)), (long)var6_6);
            }
            catch (2Q v34) {
                throw 5y.a(v34);
            }
        }
    }

    private boolean 5(long l, class_1923 class_19232) {
        Object object;
        block2: {
            block3: {
                long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33062))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33063));
                String[] stringArray = 7e.3();
                try {
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l2;
                    objectArray[1] = (int)5y.c("\u00e2", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33065)), (long)l);
                    objectArray[0] = (int)5y.c("\u00e2", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33064)), (long)l);
                    object = 5y.c("\u00f8", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33066)), (long)l);
                    if (stringArray != null) break block2;
                    if (object != false) break block3;
                }
                catch (2Q q) {
                    throw 5y.a(q);
                }
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(5y.class, 72);
                5y.b = dev.krypton.d.a(2004061017085735973L, 1052617263159375453L, MethodHandles.lookup().lookupClass()).a(98061278241623L);
                5y.i = new Object[133];
                5y.j = new String[133];
                5y.b();
                5y.e = new HashMap<K, V>(13);
                var0 = 5y.b ^ 9040492728622L;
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
                var6_5 = "%\u00c7h\u0013a\u000fE\fH\u00a5\u0084Y\u00f3o\u0084\u00f6\u009dg\u00ad\u00cbsH\u008a\u00c9\u00173\u00f8)R\n~\u00e3\u0097\u00e39\u00ab\u00f1\u00b1\u00b8]\u00e1YI\u009b42`\f }\u00b7\u009e5\u00f3u\u0007\u000bY\u0007l\u00b9p\u00880\u0087T\u00f8Po\u0000\u009b\u0000o\u008c\u0096\u0011\u00d3\u00e7\u0019\u00a0D\u0096Lz\u00b3\u00c1\u0012\u0099";
                var7_6 = "%\u00c7h\u0013a\u000fE\fH\u00a5\u0084Y\u00f3o\u0084\u00f6\u009dg\u00ad\u00cbsH\u008a\u00c9\u00173\u00f8)R\n~\u00e3\u0097\u00e39\u00ab\u00f1\u00b1\u00b8]\u00e1YI\u009b42`\f }\u00b7\u009e5\u00f3u\u0007\u000bY\u0007l\u00b9p\u00880\u0087T\u00f8Po\u0000\u009b\u0000o\u008c\u0096\u0011\u00d3\u00e7\u0019\u00a0D\u0096Lz\u00b3\u00c1\u0012\u0099".length();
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
                    var6_5 = "\u0001]\u007f\u00bc\u00d6\u00c1\u009aYh\u00ab\u00b5\u00f1\u00c6\u00fd?\u000b";
                    var7_6 = "\u0001]\u007f\u00bc\u00d6\u00c1\u009aYh\u00ab\u00b5\u00f1\u00c6\u00fd?\u000b".length();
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
        5y.c = var8_3;
        5y.d = new Integer[13];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33067))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5y.class, 3706));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19160)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19161)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19162), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5y.class, 3707))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5y.class, 3708))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5y.class, 3709))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5y.class, 3710));
            5y.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5y.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19163)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19164)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19165)) + methodType.toString(), exception);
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
            case 0 -> 42;
            case 1 -> 33;
            case 2 -> 55;
            case 3 -> 14;
            case 4 -> 38;
            case 5 -> 47;
            case 6 -> 35;
            case 7 -> 18;
            case 8 -> 31;
            case 9 -> 62;
            case 10 -> 32;
            case 11 -> 13;
            case 12 -> 11;
            case 13 -> 51;
            case 14 -> 36;
            case 15 -> 56;
            case 16 -> 8;
            case 17 -> 15;
            case 18 -> 59;
            case 19 -> 6;
            case 20 -> 17;
            case 21 -> 24;
            case 22 -> 4;
            case 23 -> 50;
            case 24 -> 23;
            case 25 -> 37;
            case 26 -> 60;
            case 27 -> 49;
            case 28 -> 53;
            case 29 -> 9;
            case 30 -> 58;
            case 31 -> 29;
            case 32 -> 26;
            case 33 -> 21;
            case 34 -> 0;
            case 35 -> 48;
            case 36 -> 57;
            case 37 -> 40;
            case 38 -> 45;
            case 39 -> 41;
            case 40 -> 12;
            case 41 -> 61;
            case 42 -> 63;
            case 43 -> 28;
            case 44 -> 16;
            case 45 -> 44;
            case 46 -> 34;
            case 47 -> 5;
            case 48 -> 27;
            case 49 -> 43;
            case 50 -> 7;
            case 51 -> 19;
            case 52 -> 20;
            case 53 -> 52;
            case 54 -> 54;
            case 55 -> 1;
            case 56 -> 39;
            case 57 -> 10;
            case 58 -> 30;
            case 59 -> 25;
            case 60 -> 3;
            case 61 -> 22;
            case 62 -> 46;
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
        5y.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19166);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19167);
        objectArray[2] = Void.TYPE;
        5y.j[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19168);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19169);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19170);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19171);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19172);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19173);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19174);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19175);
        objectArray[10] = Integer.TYPE;
        5y.j[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19176);
        objectArray[11] = Boolean.TYPE;
        5y.j[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19177);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19178);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19179);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19180);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19181);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19182);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19183);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19184);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19185);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19186);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19187);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19188);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19189);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19190);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19191);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19192);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19193);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19194);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19195);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19196);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19197);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19198);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19199);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19200);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19201);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19202);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19203);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19204);
        objectArray[39] = Long.TYPE;
        5y.j[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19205);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19206);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19207);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19208);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19209);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19210);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19211);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19212);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19213);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19214);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19215);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19216);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19217);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19218);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19219);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19220);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19221);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19222);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19223);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19224);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19225);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19226);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19227);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19228);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19229);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19230);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19231);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19232);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19233);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19234);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19235);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19236);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19237);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19238);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19239);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19240);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19241);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19242);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19243);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19244);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19245);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19246);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19247);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19248);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19249);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19250);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19251);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19252);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19253);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19254);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19255);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19256);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19257);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19258);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19259);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19260);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19261);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19262);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19263);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19264);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19265);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19266);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19267);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19268);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19269);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19270);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19271);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19272);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19273);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19274);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19275);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19276);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19277);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19278);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19279);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19280);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19281);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19282);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19283);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19284);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19285);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19286);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19287);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19288);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19289);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19290);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19291);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19292);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19293);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19294);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19295);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19296);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19297);
        Object[] objectArray2 = objectArray;
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19298);
    }

    private static native Class f(long var0, long var2);

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = 5y.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5y.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5y.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 5y.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5y.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5y.c(clazz3, string2, clazz2)) != null) {
                    5y.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5y.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5y.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19299))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5y.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33068), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19300)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 5y.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5y.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5y.e(l, l2);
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
                clazz3 = 5y.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5y.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5y.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5y.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19301))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5y.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33069), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5y.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5y.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19302))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5y.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5y.class, 33070), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19303)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19304));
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
            if (c == '\u00e2' || c == 'O' || c == '\u00a4' || c == '\u00e9') {
                field = 5y.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5y.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f8' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00d4' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19305)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19306)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19307)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5y.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19308)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19309)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5y.class, 19310)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5y.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5y.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

