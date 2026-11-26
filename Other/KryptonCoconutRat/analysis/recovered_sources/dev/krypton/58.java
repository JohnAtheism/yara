/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0z;
import dev.krypton.2;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.3T;
import dev.krypton.4T;
import dev.krypton.4X;
import dev.krypton.4a;
import dev.krypton.4j;
import dev.krypton.5u;
import dev.krypton.71;
import dev.krypton.7e;
import dev.krypton.Constants;
import dev.krypton.d;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongPredicate;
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

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 58
extends 5u {
    private static final float 3 = 0.25f;
    private static final int 4;
    private static final int 0;
    private static final int[] 1D;
    private static final int[] 2;
    private static final int[] 8;
    private static final byte[] 12;
    private static final int 5;
    private 4T 9;
    private 4X 6;
    private 4X 1;
    private 4j 1p;
    private final 2l[] 1A;
    private final Long2ObjectOpenHashMap 11;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String GkejhHuvje = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 58(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22141))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22142));
        super(l2);
        this.1A = new 2l[58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2456)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22143)) ^ l))];
        this.11 = new Long2ObjectOpenHashMap();
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 3();

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @3T
    public void 2(4a var1_1) {
        block44: {
            block45: {
                block43: {
                    v0 = var2_2 = 58.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22144));
                    var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22145))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22146));
                    var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22147))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22148));
                    var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22149))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22150));
                    var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22151))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22152));
                    var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22153))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22154));
                    var14_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22155))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22156));
                    var16_9 = 7e.3();
                    try {
                        try {
                            v1 = this;
                            if (var16_9 != null) break block43;
                            if (58.c("$", (Object)58.c("$", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22157)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22158)), (long)var2_2) != null) {
                            }
                            ** GOTO lbl32
                        }
                        catch (2Q v2) {
                            throw 58.a(v2);
                        }
                        v1 = this;
                    }
                    catch (2Q v3) {
                        throw 58.a(v3);
                    }
                }
                try {
                    try {
                        v4 = 58.c("$", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22159)), (long)var2_2);
                        if (var16_9 != null) break block44;
                        if (58.c("$", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22160)), (long)var2_2) != null) break block45;
                    }
                    catch (2Q v5) {
                        throw 58.a(v5);
                    }
lbl32:
                    // 2 sources

                    return;
                }
                catch (2Q v6) {
                    throw 58.a(v6);
                }
            }
            v4 = 58.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22161)), (long)var2_2);
        }
        var17_10 = 58.c("\u00c9", (Object)58.c("$", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22162)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22163)), (long)var2_2) >> 4;
        var18_11 = 58.c("\u00c9", (Object)58.c("$", (Object)58.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22164)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22165)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22166)), (long)var2_2) >> 4;
        v7 = new Object[1];
        v7[0] = var12_7;
        var19_12 = 58.c("\u00c9", (Object)58.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22167)), (long)var2_2), (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22168)), (long)var2_2);
        58.c("\u00c9", (Object)58.c("\u00c9", (Object)58.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22169)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22170)), (long)var2_2), (Object)(LongPredicate)LambdaMetafactory.metafactory(null, null, null, (J)Z, 3(int int long int long ), (J)Z)((int)var17_10, (int)var18_11, (long)var14_8, (int)var19_12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22171)), (long)var2_2);
        v8 = new Object[2];
        v8[1] = var6_4;
        v8[0] = 0L;
        var20_13 = (int)58.c("\u00c9", (Object)this, (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22172)), (long)var2_2);
        var21_14 = 0;
        v9 = new Object[1];
        v9[0] = var8_5;
        var22_15 = 58.c("\u00c9", (Object)58.c("\u00c9", (Object)58.c("A", (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22173)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22174)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22175)), (long)var2_2);
        block34: while (58.c("\u00c9", (Object)var22_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22176)), (long)var2_2) != false) {
            block46: {
                var23_16 = (Long2ObjectMap.Entry)58.c("\u00c9", (Object)var22_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22177)), (long)var2_2);
                try {
                    if (var21_14 >= var20_13) {
                        break;
                    }
                }
                catch (2Q v10) {
                    throw 58.a(v10);
                }
                var24_17 = 58.c("\u00c9", (Object)var23_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22178)), (long)var2_2);
                try {
                    v11 = var24_17;
                    if (var16_9 != null) break block46;
                    if (58.c("A", (long)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22179)), (long)var2_2) >= 0) continue;
                }
                catch (2Q v12) {
                    throw 58.a(v12);
                }
                v11 = var24_17;
            }
            try {
                v13 = new Object[5];
                v13[4] = (int)var19_12;
                v13[3] = (int)var18_11;
                v13[2] = (int)var17_10;
                v13[1] = var10_6;
                v13[0] = (long)v11;
                if (58.c("A", (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22180)), (long)var2_2) == false) {
                    continue;
                }
            }
            catch (2Q v14) {
                throw 58.a(v14);
            }
            var26_18 = (0z)58.c("\u00c9", (Object)var23_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22181)), (long)var2_2);
            v15 = 58.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22182)), (long)var2_2);
            v16 = var24_17;
            block35: while (true) {
                block50: {
                    block49: {
                        block48: {
                            var27_19 = (2)58.c("\u00c9", (Object)v15, (long)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22183)), (long)var2_2);
                            if (var16_9 == null) {
                                block47: {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (var27_19 == null) break block47;
                                                        v17 = var27_19;
                                                        if (var16_9 != null) break block48;
                                                    }
                                                    catch (2Q v18) {
                                                        throw 58.a(v18);
                                                    }
                                                    if (58.c("$", (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22184)), (long)var2_2) != 58.c("\u00c9", (Object)var26_18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22185)), (long)var2_2)) break block47;
                                                }
                                                catch (2Q v19) {
                                                    throw 58.a(v19);
                                                }
                                                v17 = var27_19;
                                                if (var16_9 != null) break block48;
                                            }
                                            catch (2Q v20) {
                                                throw 58.a(v20);
                                            }
                                            if (58.c("$", (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22186)), (long)var2_2) == false) {
                                                continue block34;
                                            }
                                        }
                                        catch (2Q v21) {
                                            throw 58.a(v21);
                                        }
                                    }
                                    catch (2Q v22) {
                                        throw 58.a(v22);
                                    }
                                }
                                v23 = new Object[3];
                                v23[2] = var4_3;
                                v23[1] = 58.c("\u00c9", (Object)var26_18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22189)), (long)var2_2);
                                v23[0] = (long)var24_17;
                                58.c("\u00c9", (Object)58.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22187)), (long)var2_2), (long)var24_17, (Object)new 2((int)58.c("\u00c9", (Object)var26_18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22188)), (long)var2_2), (int[])58.c("A", (Object)v23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22190)), (long)var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22191)), (long)var2_2);
                                ++var21_14;
                            }
                            v17 = var27_19;
                        }
                        try {
                            if (var16_9 != null) break block49;
                            if (v17 != null) {
                            }
                            ** GOTO lbl151
                        }
                        catch (2Q v24) {
                            throw 58.a(v24);
                        }
                        v17 = var27_19;
                    }
                    try {
                        try {
                            v25 /* !! */  = 58.c("$", (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22192)), (long)var2_2);
                            if (var16_9 != null) break block50;
                            if (v25 /* !! */  == 58.c("\u00c9", (Object)var26_18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22193)), (long)var2_2)) break;
                        }
                        catch (2Q v26) {
                            throw 58.a(v26);
                        }
lbl151:
                        // 2 sources

                        v25 /* !! */  = 0;
                    }
                    catch (2Q v27) {
                        throw 58.a(v27);
                    }
                }
                var28_20 = v25 /* !! */ ;
                while (var28_20 < 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2457)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22194)) ^ var2_2))) {
                    block51: {
                        block52: {
                            v15 = 58.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22195)), (long)var2_2);
                            v16 = 58.c("A", (long)var24_17, (int)58.c("\u00ce", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22196)), (long)var2_2)[var28_20], (int)58.c("\u00ce", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22197)), (long)var2_2)[var28_20], (int)58.c("\u00ce", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22198)), (long)var2_2)[var28_20], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22199)), (long)var2_2);
                            if (var16_9 != null) continue block35;
                            var29_21 = (2)58.c("\u00c9", (Object)v15, (long)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22200)), (long)var2_2);
                            try {
                                try {
                                    if (var16_9 != null) break block51;
                                    if (var29_21 == null) break block52;
                                }
                                catch (2Q v28) {
                                    throw 58.a(v28);
                                }
                                58.c("o", (Object)var29_21, (boolean)58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2458)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22201)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22202)), (long)var2_2);
                            }
                            catch (2Q v29) {
                                throw 58.a(v29);
                            }
                        }
                        ++var28_20;
                    }
                    if (var16_9 == null) continue;
                }
                break;
            }
            if (var16_9 == null) continue;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @3T
    public void 7(71 var1_1) {
        58 v1;
        String[] stringArray;
        long l;
        long l2;
        block12: {
            long l3;
            block13: {
                block11: {
                    long l4 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22203));
                    l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22204))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22205));
                    l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22206))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22207));
                    stringArray = 7e.3();
                    try {
                        try {
                            v1 = this;
                            if (stringArray != null) break block11;
                            if (58.c("$", (Object)58.c("$", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22208)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22209)), (long)l2) == null) return;
                        }
                        catch (2Q q) {
                            throw 58.a(q);
                        }
                        v1 = this;
                    }
                    catch (2Q q) {
                        throw 58.a(q);
                    }
                }
                try {
                    try {
                        if (stringArray != null) break block12;
                        if (58.c("$", (Object)58.c("$", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22210)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22211)), (long)l2) != null) break block13;
                        return;
                    }
                    catch (2Q q) {
                        throw 58.a(q);
                    }
                }
                catch (2Q q) {
                    throw 58.a(q);
                }
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            58.c("\u00c9", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22212)), (long)l2);
            v1 = this;
        }
        CallSite callSite = 58.c("\u00c9", (Object)58.c("\u00c9", (Object)58.c("$", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22213)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22214)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22215)), (long)l2);
        while (58.c("\u00c9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22216)), (long)l2) != false) {
            Long2ObjectMap.Entry entry = (Long2ObjectMap.Entry)58.c("\u00c9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22217)), (long)l2);
            CallSite callSite2 = 58.c("\u00c9", (Object)entry, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22218)), (long)l2);
            reference var13_9 = 58.c("A", (long)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22219)), (long)l2) << 4;
            reference var14_10 = 58.c("A", (long)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22220)), (long)l2) << 4;
            reference v7 = 58.c("A", (long)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22221)), (long)l2);
            int n = 4;
            block9: while (true) {
                reference var15_11 = v7 << n;
                for (CallSite callSite3 : 58.c("$", (Object)((2)((Object)58.c("\u00c9", (Object)entry, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22222)), (long)l2))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22223)), (long)l2)) {
                    int n2 = callSite3 & 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2459)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22224)) ^ l2));
                    reference var21_17 = var13_9 + (n2 & 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2460)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22225)) ^ l2)));
                    v7 = var15_11;
                    n = n2 >> 4;
                    if (stringArray != null) continue block9;
                    reference var22_18 = v7 + (n & 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2461)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22226)) ^ l2)));
                    reference var23_19 = var14_10 + (n2 >> 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2462)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22227)) ^ l2)));
                    Object[] objectArray = new Object[6];
                    objectArray[5] = (int)(callSite3 >> 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2465)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22232)) ^ l2)));
                    objectArray[4] = l;
                    objectArray[3] = 58.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22229)), (long)l2)[callSite3 >> 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2463)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22230)) ^ l2)) & 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2464)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22231)) ^ l2))];
                    objectArray[2] = (int)var22_18;
                    objectArray[1] = (int)var23_19;
                    objectArray[0] = (int)var21_17;
                    58.c("\u00c9", (Object)58.c("$", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22228)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22233)), (long)l2);
                    if (stringArray == null) continue;
                }
                break;
            }
            if (stringArray == null) continue;
        }
    }

    private static boolean 7(Object[] objectArray) {
        int n;
        block10: {
            block9: {
                CallSite callSite;
                int n2;
                block8: {
                    long l = (Long)objectArray[0];
                    int n3 = (Integer)objectArray[3];
                    int n4 = (Integer)objectArray[2];
                    long l2 = (Long)objectArray[1];
                    n2 = (Integer)objectArray[4];
                    l2 = b ^ l2;
                    String[] stringArray = 7e.3();
                    try {
                        try {
                            try {
                                callSite = 58.c("A", (long)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22234)), (long)l2);
                                if (stringArray != null) break block8;
                                if (58.c("A", (int)(callSite - n4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22235)), (long)l2) > n2) break block9;
                            }
                            catch (2Q q) {
                                throw 58.a(q);
                            }
                            n = 58.c("A", (long)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22236)), (long)l2);
                            if (stringArray != null) break block10;
                        }
                        catch (2Q q) {
                            throw 58.a(q);
                        }
                        callSite = 58.c("A", (int)(n - n3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22237)), (long)l2);
                    }
                    catch (2Q q) {
                        throw 58.a(q);
                    }
                }
                try {
                    if (callSite > n2) break block9;
                    n = true;
                    break block10;
                }
                catch (2Q q) {
                    throw 58.a(q);
                }
            }
            n = false;
        }
        return n != 0;
    }

    private static int[] 6(Object[] objectArray) {
        Object object;
        block37: {
            int n;
            Object object2;
            long l;
            block36: {
                int n2;
                block26: {
                    block35: {
                        byte[] byArray = (byte[])objectArray[1];
                        l = (Long)objectArray[2];
                        long l2 = (Long)objectArray[0];
                        long l3 = l = b ^ l;
                        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22238))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22239));
                        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22240))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22241));
                        CallSite callSite = 58.c("A", (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22242)), (long)l);
                        object2 = new int[58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2466)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22243)) ^ l))];
                        String[] stringArray = 7e.3();
                        n = 0;
                        int n3 = 0;
                        block16: while (true) {
                            int n4 = n3;
                            block17: while (n4 < 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2467)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22244)) ^ l))) {
                                n2 = 0;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22245)) < l || stringArray != null) break block26;
                                int n5 = n2;
                                while (n5 < 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2468)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22246)) ^ l))) {
                                    String[] stringArray2;
                                    block27: {
                                        block28: {
                                            n4 = 0;
                                            if (stringArray != null) continue block17;
                                            for (int i = v2512195; i < 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2469)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22247)) ^ l)); ++i) {
                                                CallSite callSite2;
                                                CallSite callSite3;
                                                block38: {
                                                    Object object3;
                                                    block33: {
                                                        block31: {
                                                            Object object4;
                                                            block29: {
                                                                block30: {
                                                                    Object[] objectArray2 = new Object[5];
                                                                    objectArray2[4] = n5;
                                                                    objectArray2[3] = l4;
                                                                    objectArray2[2] = n3;
                                                                    objectArray2[1] = i;
                                                                    objectArray2[0] = byArray;
                                                                    callSite3 = 58.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22248)), (long)l);
                                                                    try {
                                                                        try {
                                                                            stringArray2 = stringArray;
                                                                            if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22249))) break block27;
                                                                            if (stringArray2 != null) break block28;
                                                                            object4 = callSite3;
                                                                            if (stringArray != null) break block29;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 58.a(q);
                                                                        }
                                                                        if (object4 != false) break block30;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 58.a(q);
                                                                    }
                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22250)) > l) continue;
                                                                }
                                                                object4 = false;
                                                            }
                                                            callSite2 = object4;
                                                            for (int j = 0; j < 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2470)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22251)) ^ l)); ++j) {
                                                                int n6;
                                                                block32: {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                Object[] objectArray3 = new Object[7];
                                                                                objectArray3[6] = (int)callSite;
                                                                                objectArray3[5] = n5 + 58.c("\u00ce", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22254)), (long)l)[j];
                                                                                objectArray3[4] = n3 + 58.c("\u00ce", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22253)), (long)l)[j];
                                                                                objectArray3[3] = l5;
                                                                                objectArray3[2] = i + 58.c("\u00ce", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22252)), (long)l)[j];
                                                                                objectArray3[1] = byArray;
                                                                                objectArray3[0] = l2;
                                                                                object3 = 58.c("A", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22255)), (long)l);
                                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22256)) < l || stringArray != null) break block31;
                                                                                if (stringArray != null) break block32;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 58.a(q);
                                                                            }
                                                                            if (object3 == false) continue;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 58.a(q);
                                                                        }
                                                                        n6 = callSite2 | 58.c("\u00ce", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22257)), (long)l)[j];
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 58.a(q);
                                                                    }
                                                                }
                                                                callSite2 = n6;
                                                                if (stringArray == null) continue;
                                                            }
                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22258)) <= l) break block38;
                                                            object3 = callSite2;
                                                        }
                                                        try {
                                                            try {
                                                                if (stringArray != null) break block33;
                                                                if (object3 == 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2471)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22259)) ^ l))) {
                                                                    continue;
                                                                }
                                                            }
                                                            catch (2Q q) {
                                                                throw 58.a(q);
                                                            }
                                                        }
                                                        catch (2Q q) {
                                                            throw 58.a(q);
                                                        }
                                                        object3 = n;
                                                    }
                                                    if (object3 == ((int[])object2).length) {
                                                        object2 = 58.c("A", (Object)object2, (int)(n * 2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22260)), (long)l);
                                                    }
                                                }
                                                object2[n++] = i | n5 << 4 | n3 << 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2472)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22261)) ^ l)) | callSite3 << 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2473)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22262)) ^ l)) | callSite2 << 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2474)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22263)) ^ l));
                                                if (stringArray == null) continue;
                                            }
                                            if (l <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22264))) {
                                                ++n5;
                                            }
                                        }
                                        stringArray2 = stringArray;
                                    }
                                    if (stringArray2 == null) continue;
                                }
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22265)) <= l) break block35;
                                ++n3;
                                if (stringArray == null) continue block16;
                            }
                            break;
                        }
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22266)) <= l) break block36;
                    }
                    n2 = n;
                }
                try {
                    if (n2 != ((int[])object2).length) break block36;
                    object = object2;
                    break block37;
                }
                catch (2Q q) {
                    throw 58.a(q);
                }
            }
            object = 58.c("A", (Object)object2, (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22267)), (long)l);
        }
        return object;
    }

    private static boolean 8(Object[] objectArray) {
        int n;
        block37: {
            block36: {
                CallSite callSite;
                String[] stringArray;
                long l;
                int n2;
                int n3;
                int n4;
                long l2;
                block35: {
                    int n5;
                    int n6;
                    int n7;
                    long l3;
                    long l4;
                    block34: {
                        boolean bl;
                        block33: {
                            int n8;
                            int n9;
                            block27: {
                                int n10;
                                int n11;
                                block30: {
                                    block28: {
                                        block29: {
                                            Object object;
                                            block31: {
                                                block32: {
                                                    l2 = (Long)objectArray[3];
                                                    l4 = (Long)objectArray[0];
                                                    n4 = (Integer)objectArray[5];
                                                    n3 = (Integer)objectArray[2];
                                                    n9 = (Integer)objectArray[6];
                                                    n2 = (Integer)objectArray[4];
                                                    byte[] byArray = (byte[])objectArray[1];
                                                    long l5 = l2 = b ^ l2;
                                                    l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22268))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22269));
                                                    l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22270))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22271));
                                                    stringArray = 7e.3();
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        n8 = n3;
                                                                                        if (stringArray != null) break block27;
                                                                                        n11 = n8 | n2;
                                                                                        if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22272))) break block28;
                                                                                        if ((n11 | n4) < 0) break block29;
                                                                                    }
                                                                                    catch (2Q q) {
                                                                                        throw 58.a(q);
                                                                                    }
                                                                                    n8 = n3;
                                                                                    if (stringArray != null) break block27;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 58.a(q);
                                                                                }
                                                                                n10 =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2475);
                                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22273)) <= l2) break block30;
                                                                                if (n8 >= 58.a("v", (int)n10, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22274)) ^ l2))) break block29;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 58.a(q);
                                                                            }
                                                                            n8 = n2;
                                                                            if (stringArray != null) break block27;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 58.a(q);
                                                                        }
                                                                        n10 =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2476);
                                                                        if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22275))) break block30;
                                                                        if (n8 >= 58.a("v", (int)n10, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22276)) ^ l2))) break block29;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 58.a(q);
                                                                    }
                                                                    n8 = n4;
                                                                    if (stringArray != null) break block27;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 58.a(q);
                                                                }
                                                                n10 =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2477);
                                                                if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22277))) break block30;
                                                                if (n8 >= 58.a("v", (int)n10, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22278)) ^ l2))) break block29;
                                                            }
                                                            catch (2Q q) {
                                                                throw 58.a(q);
                                                            }
                                                            Object[] objectArray2 = new Object[5];
                                                            objectArray2[4] = n4;
                                                            objectArray2[3] = l;
                                                            objectArray2[2] = n2;
                                                            objectArray2[1] = n3;
                                                            objectArray2[0] = byArray;
                                                            object = 58.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22279)), (long)l2);
                                                            if (stringArray != null) break block31;
                                                        }
                                                        catch (2Q q) {
                                                            throw 58.a(q);
                                                        }
                                                        if (object <= 0) break block32;
                                                    }
                                                    catch (2Q q) {
                                                        throw 58.a(q);
                                                    }
                                                    object = true;
                                                    break block31;
                                                }
                                                object = false;
                                            }
                                            return (boolean)object;
                                        }
                                        n11 = n3;
                                    }
                                    n10 = 4;
                                }
                                n8 = n11 >> n10;
                            }
                            n7 = n8;
                            n6 = n2 >> 4;
                            n5 = n4 >> 4;
                            try {
                                try {
                                    int n12 = n9;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22280)) >= l2) {
                                        if (stringArray != null) break block33;
                                        n12 = n12 + n6;
                                    }
                                    if (n12 < 0) break block34;
                                }
                                catch (2Q q) {
                                    throw 58.a(q);
                                }
                                bl = false;
                            }
                            catch (2Q q) {
                                throw 58.a(q);
                            }
                        }
                        return bl;
                    }
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l3;
                    objectArray3[0] = (long)58.c("A", (long)l4, (int)n7, (int)n6, (int)n5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22281)), (long)l2);
                    CallSite callSite2 = 58.c("A", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22282)), (long)l2);
                    try {
                        callSite = callSite2;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22283)) < l2 || stringArray != null) break block35;
                        if (callSite == null) break block36;
                    }
                    catch (2Q q) {
                        throw 58.a(q);
                    }
                    callSite = callSite2;
                }
                try {
                    Object[] objectArray4 = new Object[5];
                    objectArray4[4] = n4 & 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2480)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22287)) ^ l2));
                    objectArray4[3] = l;
                    objectArray4[2] = n2 & 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2479)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22286)) ^ l2));
                    objectArray4[1] = n3 & 58.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2478)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22285)) ^ l2));
                    objectArray4[0] = 58.c("\u00c9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22284)), (long)l2);
                    n = 58.c("A", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22288)), (long)l2);
                    if (stringArray != null) break block37;
                    if (n <= 0) break block36;
                }
                catch (2Q q) {
                    throw 58.a(q);
                }
                n = 1;
                break block37;
            }
            n = false;
        }
        return n != 0;
    }

    /*
     * Unable to fully structure code
     */
    private void 7Z(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        v0 = var2_2 = 58.b ^ var2_2;
        var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22289))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22290));
        v1 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22291))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22292));
        var6_4 = (int)(v1 >>> 48);
        var7_5 = (int)(v1 << 16 >>> 32);
        var8_6 = (int)(v1 << 48 >>> 48);
        var9_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22293))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22294));
        var11_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22295))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22296));
        var13_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22297))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22298));
        var15_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22299))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22300));
        var17_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22301))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22302));
        v2 = new Object[1];
        v2[0] = var11_8;
        var20_12 = 58.c("\u00c9", (Object)58.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22303)), (long)var2_2), (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22304)), (long)var2_2);
        v3 = new Object[1];
        v3[0] = var15_10;
        var21_13 = 58.c("\u00c9", (Object)58.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22305)), (long)var2_2), (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22306)), (long)var2_2);
        var19_14 = 7e.3();
        v4 = new Object[3];
        v4[2] = var8_6;
        v4[1] = var7_5;
        v4[0] = (int)((short)var6_4);
        var22_15 = 58.c("\u00c9", (Object)58.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22307)), (long)var2_2), (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22308)), (long)var2_2);
        v5 = new Object[1];
        v5[0] = var13_9;
        var23_16 = 58.c("\u00c9", (Object)58.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22309)), (long)var2_2), (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22310)), (long)var2_2);
        var24_17 = 58.c("\u00c9", (Object)58.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22311)), (long)var2_2), (long)var9_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22312)), (long)var2_2);
        var25_18 = 1;
        block8: while (var25_18 < ((CallSite)58.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22313)), (long)var2_2)).length) {
            block11: {
                try {
                    if (var24_17 == false) break block11;
                    v6 = ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 58.class, 275)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 58.class, 276)) * ((float)var25_18 / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 58.class, 277)));
                    ** GOTO lbl46
                }
                catch (2Q v7) {
                    throw 58.a(v7);
                }
            }
            do {
                block13: {
                    block12: {
                        v6 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 58.class, 278);
lbl46:
                        // 2 sources

                        var26_19 = v6;
                        var27_20 = 58.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22314)), (long)var2_2)[var25_18];
                        try {
                            try {
                                try {
                                    v8 = var27_20;
                                    if (var19_14 != null) break block12;
                                    if (v8 != null) ** GOTO lbl64
                                }
                                catch (2Q v9) {
                                    throw 58.a(v9);
                                }
                                58.c("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22315)), (long)var2_2)[var25_18] = new 2l((int)((float)var20_12 * var26_19), (int)((float)var21_13 * var26_19), (int)((float)var22_15 * var26_19), (int)var23_16, var17_11);
                                if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22316))) break block13;
                                if (var19_14 != null) {
                                }
                                break block12;
                            }
                            catch (2Q v10) {
                                throw 58.a(v10);
                            }
lbl64:
                            // 2 sources

                            v11 = new Object[5];
                            v11[4] = (int)var23_16;
                            v11[3] = (int)((float)var22_15 * var26_19);
                            v11[2] = (int)((float)var21_13 * var26_19);
                            v11[1] = (int)((float)var20_12 * var26_19);
                            v11[0] = var4_3;
                            v8 = 58.c("\u00c9", (Object)var27_20, (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22317)), (long)var2_2);
                        }
                        catch (2Q v12) {
                            throw 58.a(v12);
                        }
                    }
                    ++var25_18;
                }
                if (var19_14 == null) continue block8;
            } while (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22318)));
        }
    }

    private static boolean 3(int n, int n2, long l, int n3, long l2) {
        Object object;
        block8: {
            block9: {
                block7: {
                    long l3;
                    String[] stringArray;
                    long l4;
                    block6: {
                        long l5 = l = b ^ l;
                        l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22319))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22320));
                        long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22321))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22322));
                        stringArray = 7e.3();
                        try {
                            try {
                                l3 = l2;
                                if (stringArray != null) break block6;
                                Object[] objectArray = new Object[2];
                                objectArray[1] = l6;
                                objectArray[0] = l3;
                                if (58.c("A", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22323)), (long)l) == null) break block7;
                            }
                            catch (2Q q) {
                                throw 58.a(q);
                            }
                            l3 = l2;
                        }
                        catch (2Q q) {
                            throw 58.a(q);
                        }
                    }
                    try {
                        Object[] objectArray = new Object[5];
                        objectArray[4] = n3;
                        objectArray[3] = n2;
                        objectArray[2] = n;
                        objectArray[1] = l4;
                        objectArray[0] = l3;
                        object = 58.c("A", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22324)), (long)l);
                        if (stringArray != null) break block8;
                        if (object) break block9;
                    }
                    catch (2Q q) {
                        throw 58.a(q);
                    }
                }
                object = true;
                break block8;
            }
            object = 0;
        }
        return object;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(58.class, 118);
                58.b = dev.krypton.d.a(-6170434137577813285L, -5804056284543335840L, MethodHandles.lookup().lookupClass()).a(196657370277335L);
                var11 = 58.b ^ 48319141422690L;
                58.i = new Object[116];
                58.j = new String[116];
                58.b();
                58.e = new HashMap<K, V>(13);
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
                var6_3 = new long[27];
                var3_4 = 0;
                var4_5 = "\rn\u00e7\u00b5iF\u00ed\u0095\u0093~ \u00b5\u00d9\u00c4@\u001f5j\u00e8i\u00ef\u00b8\u00cd\u0010*]#\u0004\u00de\u00f7\u00db\u009d\u00f8\u000f>\u00b1/\u00a3GG\u0017\u00e4@\u0084\u00d2s\u00d4\u00f5\u0014\u00e8\u00be\u00c3V\u00de\u00b1G\u0016\u00b8r\u0001}%7\u00ab\u008f\u001aV\u0019\u001f\u0088\u00fd\u00df]WV\u00c1\u0016\u00cb\u00cb\u00e17s\u00b3\u001cm\u00ddp\u0086\u0098\u00c4\u0019\u00a7r\u00d7T\u00bdR\u0013W\u00e1AE*Y \u0099\u00cd\u00e4\u0003\u001cB&\u00d4\u0004\u00e8\u00e8\u00b8\u00d5\u00ed\u00d3\u00f4\u0082\u00e9\u0095\u009e\u007f\u00a4\u00d6,\u00f2\\\u00e0_\u000565\u008b\u00ad\u0087D\u0015X\u0080K.\u0083\u00d7A\u00b0\u0094\u00c6\f\u00b6A\rk+\u00ae\u001f\u009d\u00cf\u00f0tI=\u0005GT\u0002G\u008e\u00a8\u0001\u00bc\u0013\u0091\u00da\u0087\u00c5\u00b1\u00cf\u0099w+\u001e\u0089\u009e\u009cY\u001d\u00b6Y\u00e7}=\u00c5\u00021\u00b4\u00a4";
                var5_6 = "\rn\u00e7\u00b5iF\u00ed\u0095\u0093~ \u00b5\u00d9\u00c4@\u001f5j\u00e8i\u00ef\u00b8\u00cd\u0010*]#\u0004\u00de\u00f7\u00db\u009d\u00f8\u000f>\u00b1/\u00a3GG\u0017\u00e4@\u0084\u00d2s\u00d4\u00f5\u0014\u00e8\u00be\u00c3V\u00de\u00b1G\u0016\u00b8r\u0001}%7\u00ab\u008f\u001aV\u0019\u001f\u0088\u00fd\u00df]WV\u00c1\u0016\u00cb\u00cb\u00e17s\u00b3\u001cm\u00ddp\u0086\u0098\u00c4\u0019\u00a7r\u00d7T\u00bdR\u0013W\u00e1AE*Y \u0099\u00cd\u00e4\u0003\u001cB&\u00d4\u0004\u00e8\u00e8\u00b8\u00d5\u00ed\u00d3\u00f4\u0082\u00e9\u0095\u009e\u007f\u00a4\u00d6,\u00f2\\\u00e0_\u000565\u008b\u00ad\u0087D\u0015X\u0080K.\u0083\u00d7A\u00b0\u0094\u00c6\f\u00b6A\rk+\u00ae\u001f\u009d\u00cf\u00f0tI=\u0005GT\u0002G\u008e\u00a8\u0001\u00bc\u0013\u0091\u00da\u0087\u00c5\u00b1\u00cf\u0099w+\u001e\u0089\u009e\u009cY\u001d\u00b6Y\u00e7}=\u00c5\u00021\u00b4\u00a4".length();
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
lbl30:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_7 < var5_6) ** continue;
                    var4_5 = "\u00f4\u0004\u0017\u00d9\u0015\u00f0?d\u00be\u0010E0F\u00da&]";
                    var5_6 = "\u00f4\u0004\u0017\u00d9\u0015\u00f0?d\u00be\u0010E0F\u00da&]".length();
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
lbl43:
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
lbl56:
                // 1 sources

                ** continue;
            }
        }
        58.c = var6_3;
        58.d = new Integer[27];
        58.0 = (int)58.a("v", (int)115, (long)(var11 ^ 5484358679063907984L));
        58.5 = (int)58.a("v", (int)21679, (long)(var11 ^ 3158863207175625290L));
        58.4 = (int)58.a("v", (int)14743, (long)(var11 ^ 6348012768043923312L));
        v8 = new int[58.a("v", (int)26783, (long)(6473717620861675112L ^ var11))];
        v8[0] = 0;
        v8[1] = 0;
        v8[2] = 0;
        v8[3] = 0;
        v8[4] = -1;
        v8[5] = 1;
        58.1D = v8;
        v9 = new int[58.a("v", (int)26783, (long)(6473717620861675112L ^ var11))];
        v9[0] = 1;
        v9[1] = -1;
        v9[2] = 0;
        v9[3] = 0;
        v9[4] = 0;
        v9[5] = 0;
        58.2 = v9;
        v10 = new int[58.a("v", (int)26783, (long)(6473717620861675112L ^ var11))];
        v10[0] = 0;
        v10[1] = 0;
        v10[2] = -1;
        v10[3] = 1;
        v10[4] = 0;
        v10[5] = 0;
        58.8 = v10;
        v11 = new byte[58.a("v", (int)26783, (long)(6473717620861675112L ^ var11))];
        v11[0] = 2;
        v11[1] = 4;
        v11[2] = (byte)58.a("v", (int)2328, (long)(7162691001755912183L ^ var11));
        v11[3] = (byte)58.a("v", (int)2061, (long)(6319433436020229856L ^ var11));
        v11[4] = (byte)58.a("v", (int)31761, (long)(6083480759604851443L ^ var11));
        v11[5] = (byte)58.a("v", (int)30524, (long)(138655224191629774L ^ var11));
        58.12 = v11;
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22325))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2481));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13017)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13018)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13019), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2482))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2483))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2484))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 58.class, 2485));
            58.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 58.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13020)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13021)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13022)) + methodType.toString(), exception);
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
            case 0 -> 41;
            case 1 -> 45;
            case 2 -> 3;
            case 3 -> 30;
            case 4 -> 57;
            case 5 -> 50;
            case 6 -> 40;
            case 7 -> 43;
            case 8 -> 18;
            case 9 -> 10;
            case 10 -> 7;
            case 11 -> 11;
            case 12 -> 36;
            case 13 -> 20;
            case 14 -> 53;
            case 15 -> 33;
            case 16 -> 38;
            case 17 -> 60;
            case 18 -> 14;
            case 19 -> 24;
            case 20 -> 6;
            case 21 -> 8;
            case 22 -> 22;
            case 23 -> 17;
            case 24 -> 63;
            case 25 -> 62;
            case 26 -> 42;
            case 27 -> 47;
            case 28 -> 49;
            case 29 -> 39;
            case 30 -> 12;
            case 31 -> 4;
            case 32 -> 31;
            case 33 -> 56;
            case 34 -> 27;
            case 35 -> 0;
            case 36 -> 28;
            case 37 -> 52;
            case 38 -> 37;
            case 39 -> 21;
            case 40 -> 2;
            case 41 -> 26;
            case 42 -> 34;
            case 43 -> 59;
            case 44 -> 46;
            case 45 -> 23;
            case 46 -> 25;
            case 47 -> 48;
            case 48 -> 5;
            case 49 -> 29;
            case 50 -> 1;
            case 51 -> 44;
            case 52 -> 61;
            case 53 -> 32;
            case 54 -> 16;
            case 55 -> 55;
            case 56 -> 58;
            case 57 -> 9;
            case 58 -> 35;
            case 59 -> 51;
            case 60 -> 54;
            case 61 -> 19;
            case 62 -> 13;
            default -> 15;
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
        58.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13023);
        objectArray[1] = Long.TYPE;
        58.j[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13024);
        objectArray[2] = Integer.TYPE;
        58.j[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13025);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13026);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13027);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13028);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13029);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13030);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13031);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13032);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13033);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13034);
        objectArray[12] = Void.TYPE;
        58.j[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13035);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13036);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13037);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13038);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13039);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13040);
        objectArray[18] = Boolean.TYPE;
        58.j[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13041);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13042);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13043);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13044);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13045);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13046);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13047);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13048);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13049);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13050);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13051);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13052);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13053);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13054);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13055);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13056);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13057);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13058);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13059);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13060);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13061);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13062);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13063);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13064);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13065);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13066);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13067);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13068);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13069);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13070);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13071);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13072);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13073);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13074);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13075);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13076);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13077);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13078);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13079);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13080);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13081);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13082);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13083);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13084);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13085);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13086);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13087);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13088);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13089);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13090);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13091);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13092);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13093);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13094);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13095);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13096);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13097);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13098);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13099);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13100);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13101);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13102);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13103);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13104);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13105);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13106);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13107);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13108);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13109);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13110);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13111);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13112);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13113);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13114);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13115);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13116);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13117);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13118);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13119);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13120);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13121);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13122);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13123);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13124);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13125);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13126);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13127);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13128);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13129);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13130);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13131);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13132);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13133);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13134);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13135);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13136);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13137);
        Object[] objectArray2 = objectArray;
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13138);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 58.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                58.i[n] = clazz = Class.forName(j[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static native Field c(Class var0, String var1, Class var2);

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = 58.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 58.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 58.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 58.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 58.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 58.c(clazz3, string2, clazz2)) != null) {
                    58.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 58.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        58.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13139))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 58.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22326), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13140)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 58.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 58.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 58.e(l, l2);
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
                clazz3 = 58.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 58.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 58.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        58.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13141))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 58.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22327), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 58.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        58.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13142))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 58.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 58.class, 22328), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13143)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13144));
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
            if (c == '$' || c == 'o' || c == '\u00ce' || c == '\u00ba') {
                field = 58.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '$' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'o' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 58.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c9' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'A' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13145)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13146)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13147)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 58.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13148)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13149)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 58.class, 13150)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(58.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(58.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

