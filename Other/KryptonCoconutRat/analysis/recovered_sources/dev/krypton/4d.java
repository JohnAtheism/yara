/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.1Q;
import dev.krypton.2Q;
import dev.krypton.4q;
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

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 4d
extends 4q {
    private final int 7;
    private final int 2;
    private int 5;
    private int 3;
    private int 1;
    private int 9;
    private int 0;
    private int 4;
    private static final long a;
    private static final long[] b;
    private static final Integer[] g;
    private static final Map h;
    private static final long i;
    private static final Object[] l;
    private static final String[] m;
    private static transient /* synthetic */ String VImFVGwIMu = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 4d(int n, int n2, short s, int n3) {
        long l = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)s << 48 >>> 48) ^ a;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20356))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20357));
        super(n3, l2);
        this.7 = (int)4d.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4d.class, 2245)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20358)) ^ l));
        this.2 = (int)4d.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4d.class, 2246)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20359)) ^ l));
        4d.d("j", (Object)this, (int)4d.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4d.class, 2247)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20360)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20361)), (long)l);
        4d.d("j", (Object)this, (int)4d.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4d.class, 2248)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20362)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20363)), (long)l);
    }

    public int 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)4d.d("\u00fb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20364)), (long)l);
    }

    public int 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)4d.d("\u00fb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20365)), (long)l);
    }

    public int 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)4d.d("\u00fb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20366)), (long)l);
    }

    public int 7(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)4d.d("\u00fb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20367)), (long)l);
    }

    public boolean 4(Object[] objectArray) {
        Object object;
        block8: {
            block7: {
                4d d2;
                int n;
                long l;
                block6: {
                    l = (Long)objectArray[0];
                    l = a ^ l;
                    n = 1Q.5();
                    try {
                        try {
                            d2 = this;
                            if (n == 0) break block6;
                            if (4d.d("\u00fb", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20368)), (long)l) < 0) break block7;
                        }
                        catch (2Q q) {
                            throw 4d.a(q);
                        }
                        d2 = this;
                    }
                    catch (2Q q) {
                        throw 4d.a(q);
                    }
                }
                try {
                    object = 4d.d("\u00fb", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20369)), (long)l);
                    if (n == 0) break block8;
                    if (object < 0) break block7;
                }
                catch (2Q q) {
                    throw 4d.a(q);
                }
                object = true;
                break block8;
            }
            object = false;
        }
        return (boolean)object;
    }

    public boolean 5(Object[] objectArray) {
        Object object;
        block8: {
            block7: {
                4d d2;
                int n;
                long l;
                block6: {
                    l = (Long)objectArray[0];
                    l = a ^ l;
                    n = 1Q.5();
                    try {
                        try {
                            d2 = this;
                            if (n == 0) break block6;
                            if (4d.d("\u00fb", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20370)), (long)l) <= 0) break block7;
                        }
                        catch (2Q q) {
                            throw 4d.a(q);
                        }
                        d2 = this;
                    }
                    catch (2Q q) {
                        throw 4d.a(q);
                    }
                }
                try {
                    object = 4d.d("\u00fb", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20371)), (long)l);
                    if (n == 0) break block8;
                    if (object <= 0) break block7;
                }
                catch (2Q q) {
                    throw 4d.a(q);
                }
                object = true;
                break block8;
            }
            object = false;
        }
        return (boolean)object;
    }

    public int 9(Object[] objectArray) {
        int n = (Integer)objectArray[2];
        long l = (Long)objectArray[0];
        int n2 = (Integer)objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20372))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20373));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (double)n;
        objectArray2[1] = (double)n2;
        objectArray2[0] = l2;
        return (int)4d.d("\u00a4", (double)4d.d("\u00a3", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20374)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20375)), (long)l);
    }

    public int 8(Object[] objectArray) {
        int n = (Integer)objectArray[2];
        int n2 = (Integer)objectArray[1];
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20376))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20377));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (double)n;
        objectArray2[1] = l2;
        objectArray2[0] = (double)n2;
        return (int)4d.d("\u00a4", (double)4d.d("\u00a3", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20378)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20379)), (long)l);
    }

    public double 2(Object[] objectArray) {
        double d2 = (Double)objectArray[2];
        long l = (Long)objectArray[0];
        double d3 = (Double)objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20380))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20381));
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = d2;
        objectArray2[4] = d3;
        objectArray2[3] = l2;
        objectArray2[2] = (int)4d.d("\u00fb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20384)), (long)l);
        objectArray2[1] = (int)4d.d("\u00fb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20383)), (long)l);
        objectArray2[0] = (int)4d.d("\u00fb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20382)), (long)l);
        return (double)4d.d("\u00a4", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20385)), (long)l);
    }

    public double 0(Object[] objectArray) {
        double d2 = (Double)objectArray[0];
        double d3 = (Double)objectArray[2];
        long l = (Long)objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20386))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20387));
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = d3;
        objectArray2[4] = d2;
        objectArray2[3] = l2;
        objectArray2[2] = (int)4d.d("\u00fb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20390)), (long)l);
        objectArray2[1] = (int)4d.d("\u00fb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20389)), (long)l);
        objectArray2[0] = (int)4d.d("\u00fb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20388)), (long)l);
        return (double)4d.d("\u00a4", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20391)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static double 5(Object[] var0) {
        block36: {
            block34: {
                block35: {
                    block32: {
                        block33: {
                            block30: {
                                block31: {
                                    block29: {
                                        block27: {
                                            block28: {
                                                var3_1 = (Double)var0[4];
                                                var5_2 = (Double)var0[5];
                                                var1_3 = (Long)var0[3];
                                                var7_4 = (Integer)var0[1];
                                                var9_5 = (Integer)var0[0];
                                                var8_6 = (Integer)var0[2];
                                                var1_3 = 4d.a ^ var1_3;
                                                var10_7 = 1Q.3();
                                                try {
                                                    try {
                                                        v0 = var7_4;
                                                        if (var10_7 != 0) break block27;
                                                        if (v0 > 0) break block28;
                                                    }
                                                    catch (2Q v1) {
                                                        throw 4d.a(v1);
                                                    }
                                                    return var9_5;
                                                }
                                                catch (2Q v2) {
                                                    throw 4d.a(v2);
                                                }
                                            }
                                            v0 = var7_4 - var8_6;
                                        }
                                        var11_8 = v0;
                                        var12_9 = 4d.d("\u00a4", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4d.class, 1888)), (double)(var5_2 - var3_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20392)), (long)var1_3);
                                        try {
                                            v3 /* !! */  = var11_8;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20393)) < var1_3 || var10_7 != 0) break block29;
                                            if (v3 /* !! */  > 0) {
                                            }
                                            ** GOTO lbl46
                                        }
                                        catch (2Q v4) {
                                            throw 4d.a(v4);
                                        }
                                        v3 /* !! */  = var9_5;
                                    }
                                    try {
                                        try {
                                            v5 = var10_7;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20394)) >= var1_3) {
                                                if (v5 != 0) break block30;
                                                if (v3 /* !! */  > 0) break block31;
                                            }
                                            ** GOTO lbl55
                                        }
                                        catch (2Q v6) {
                                            throw 4d.a(v6);
                                        }
lbl46:
                                        // 2 sources

                                        return  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4d.class, 1889);
                                    }
                                    catch (2Q v7) {
                                        throw 4d.a(v7);
                                    }
                                }
                                v3 /* !! */  = var9_5;
                            }
                            try {
                                try {
                                    v5 = var10_7;
lbl55:
                                    // 2 sources

                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20395)) >= var1_3) {
                                        if (v5 != 0) break block32;
                                        if (v3 /* !! */  < var11_8) break block33;
                                    }
                                    ** GOTO lbl72
                                }
                                catch (2Q v8) {
                                    throw 4d.a(v8);
                                }
                                return (double)var12_9;
                            }
                            catch (2Q v9) {
                                throw 4d.a(v9);
                            }
                        }
                        cfr_temp_0 = 4d.d("\u00a4", (long)(4d.i * (long)var9_5 - (long)var11_8), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20396)), (long)var1_3) - 1L;
                        v3 /* !! */  = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                    }
                    try {
                        try {
                            v5 = var10_7;
lbl72:
                            // 2 sources

                            if (v5 != 0) break block34;
                            if (v3 /* !! */  > 0) break block35;
                        }
                        catch (2Q v10) {
                            throw 4d.a(v10);
                        }
                        return (double)(var12_9 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4d.class, 1890)));
                    }
                    catch (2Q v11) {
                        throw 4d.a(v11);
                    }
                }
                try {
                    v12 = var5_2;
                    v13 = var10_7;
                    if (var1_3 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20397))) {
                        if (v13 != 0) break block36;
                        v13 = var7_4;
                    }
                    v3 /* !! */  = (cfr_temp_1 = v12 - (double)v13) == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                }
                catch (2Q v14) {
                    throw 4d.a(v14);
                }
            }
            try {
                if (v3 /* !! */  == 0) {
                    return var9_5;
                }
            }
            catch (2Q v15) {
                throw 4d.a(v15);
            }
            v12 = (double)var9_5 / (double)var11_8 * var12_9;
        }
        return v12;
    }

    public void 8(long l, int n, int n2, int n3, int n4) {
        int n5;
        int n6;
        int n7;
        int n8;
        4d d2;
        long l2;
        block14: {
            block11: {
                CallSite callSite;
                block10: {
                    CallSite callSite2;
                    int n9;
                    block13: {
                        block9: {
                            CallSite callSite3;
                            block8: {
                                CallSite callSite4;
                                block12: {
                                    block7: {
                                        CallSite callSite5;
                                        block6: {
                                            l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20398))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20399));
                                            n9 = 1Q.5();
                                            try {
                                                callSite5 = 4d.d("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20400)), (long)l);
                                                if (n9 == 0) break block6;
                                                if (callSite5 == null) break block7;
                                            }
                                            catch (2Q q) {
                                                throw 4d.a(q);
                                            }
                                            callSite5 = 4d.d("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20401)), (long)l);
                                        }
                                        callSite4 = 4d.d("\u00a3", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20402)), (long)l);
                                        break block12;
                                    }
                                    callSite4 = null;
                                }
                                callSite2 = callSite4;
                                try {
                                    d2 = this;
                                    int n7 = n;
                                    n7 = n2;
                                    callSite3 = callSite2;
                                    if (n9 == 0) break block8;
                                    if (callSite3 == null) break block9;
                                }
                                catch (2Q q) {
                                    throw 4d.a(q);
                                }
                                callSite3 = callSite2;
                            }
                            n6 = 4d.d("\u00a3", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20403)), (long)l);
                            break block13;
                        }
                        n6 = false;
                    }
                    try {
                        callSite = callSite2;
                        if (n9 == 0) break block10;
                        if (callSite == null) break block11;
                    }
                    catch (2Q q) {
                        throw 4d.a(q);
                    }
                    callSite = callSite2;
                }
                n5 = 4d.d("\u00a3", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20404)), (long)l);
                break block14;
            }
            n5 = false;
        }
        int n10 = n4;
        int n11 = n3;
        int n12 = n5;
        int n13 = n6;
        int n14 = n7;
        int n15 = n8;
        Object[] objectArray = new Object[7];
        objectArray[6] = n10;
        objectArray[5] = n11;
        objectArray[4] = n12;
        objectArray[3] = n13;
        objectArray[2] = n14;
        objectArray[1] = n15;
        objectArray[0] = l2;
        4d.d("\u00a3", (Object)d2, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20405)), (long)l);
    }

    public void 2(Object[] objectArray) {
        int n = (Integer)objectArray[2];
        int n2 = (Integer)objectArray[1];
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20406))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20407));
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = 0;
        objectArray2[5] = 0;
        objectArray2[4] = 0;
        objectArray2[3] = 0;
        objectArray2[2] = n;
        objectArray2[1] = n2;
        objectArray2[0] = l2;
        4d.d("\u00a3", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20408)), (long)l);
    }

    private void 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20409))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20410));
        4d.d("j", (Object)this, (int)((Integer)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20411)), (long)l);
        4d.d("j", (Object)this, (int)((Integer)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20412)), (long)l);
        4d.d("j", (Object)this, (int)((Integer)objectArray[3]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20413)), (long)l);
        4d.d("j", (Object)this, (int)((Integer)objectArray[4]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20414)), (long)l);
        4d.d("j", (Object)this, (int)((Integer)objectArray[5]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20415)), (long)l);
        4d.d("j", (Object)this, (int)((Integer)objectArray[6]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20416)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        4d.d("\u00a3", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20417)), (long)l);
    }

    @Override
    public void 0(Object[] objectArray) {
        int n = (Integer)objectArray[1];
        long l = (Long)objectArray[0];
        long l2 = l << 16 | (long)n << 48 >>> 48;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20418))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20419));
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = 0;
        objectArray2[5] = 0;
        objectArray2[4] = 0;
        objectArray2[3] = 0;
        objectArray2[2] = (int)4d.d("\u00fb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20421)), (long)l2);
        objectArray2[1] = (int)4d.d("\u00fb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20420)), (long)l2);
        objectArray2[0] = l3;
        4d.d("\u00a3", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20422)), (long)l2);
    }

    @Override
    public boolean 1(Object[] objectArray) {
        Object object;
        block10: {
            block9: {
                4d d2;
                long l;
                block8: {
                    l = (Long)objectArray[0];
                    int n = 1Q.5();
                    try {
                        try {
                            try {
                                object = 4d.d("\u00fb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20423)), (long)l);
                                d2 = this;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20424)) <= l || n == 0) break block8;
                                if (object != 4d.d("\u00fb", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20425)), (long)l)) break block9;
                            }
                            catch (2Q q) {
                                throw 4d.a(q);
                            }
                            object = 4d.d("\u00fb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20426)), (long)l);
                            if (n == 0) break block10;
                        }
                        catch (2Q q) {
                            throw 4d.a(q);
                        }
                        d2 = this;
                    }
                    catch (2Q q) {
                        throw 4d.a(q);
                    }
                }
                try {
                    if (object != 4d.d("\u00fb", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20427)), (long)l)) break block9;
                    object = true;
                    break block10;
                }
                catch (2Q q) {
                    throw 4d.a(q);
                }
            }
            object = false;
        }
        return (boolean)object;
    }

    @Override
    public native void 3(Object[] var1);

    @Override
    public native void 9(Object[] var1);

    /*
     * Enabled aggressive block sorting
     */
    static {
        a.b804821ee8d998c32.a.init(4d.class, 197);
        a = d.a(941581203853449740L, -1037336710753043747L, MethodHandles.lookup().lookupClass()).a(123949953268848L);
        l = new Object[42];
        m = new String[42];
        4d.b();
        h = new HashMap(13);
        long l = a ^ 0x76811249EE2L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[3];
        int n = 0;
        String string = "\u00d4\u0092ji\u0010\u00a8\u001d\u0016\u00ab\u0007h\u0080E\u008d\u0001y{\u00f822\u00e7\u00bb\u0081\u008f";
        int n2 = "\u00d4\u0092ji\u0010\u00a8\u001d\u0016\u00ab\u0007h\u0080E\u008d\u0001y{\u00f822\u00e7\u00bb\u0081\u008f".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        b = lArray;
        g = new Integer[3];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray5 = new byte[8];
        byte[] byArray6 = byArray5;
        byArray5[0] = (byte)(l >>> 56);
        int n5 = 1;
        while (true) {
            if (n5 >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray6)), new IvParameterSpec(new byte[8]));
                long l3 = -7615606458648721529L;
                byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                i = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
                return;
            }
            byArray6 = byArray6;
            byArray6[n5] = (byte)(l << n5 * 8 >>> 56);
            ++n5;
        }
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20428))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4d.class, 2249));
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11546)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11547)), new IvParameterSpec(new byte[8])};
                    h.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11548), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4d.class, 2250))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4d.class, 2251))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4d.class, 2252))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4d.class, 2253));
            4d.g[n2] = n3;
        }
        return g[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 4d.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11549)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11550)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11551)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (m[n3] != null) {
            return n3;
        }
        Object object = 4d.l[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 46;
            case 1 -> 11;
            case 2 -> 1;
            case 3 -> 15;
            case 4 -> 30;
            case 5 -> 14;
            case 6 -> 12;
            case 7 -> 40;
            case 8 -> 9;
            case 9 -> 23;
            case 10 -> 54;
            case 11 -> 5;
            case 12 -> 60;
            case 13 -> 39;
            case 14 -> 0;
            case 15 -> 10;
            case 16 -> 3;
            case 17 -> 51;
            case 18 -> 26;
            case 19 -> 59;
            case 20 -> 36;
            case 21 -> 42;
            case 22 -> 17;
            case 23 -> 35;
            case 24 -> 38;
            case 25 -> 20;
            case 26 -> 22;
            case 27 -> 52;
            case 28 -> 24;
            case 29 -> 37;
            case 30 -> 16;
            case 31 -> 34;
            case 32 -> 31;
            case 33 -> 29;
            case 34 -> 47;
            case 35 -> 27;
            case 36 -> 33;
            case 37 -> 57;
            case 38 -> 13;
            case 39 -> 8;
            case 40 -> 6;
            case 41 -> 45;
            case 42 -> 56;
            case 43 -> 28;
            case 44 -> 44;
            case 45 -> 49;
            case 46 -> 25;
            case 47 -> 55;
            case 48 -> 7;
            case 49 -> 48;
            case 50 -> 58;
            case 51 -> 61;
            case 52 -> 32;
            case 53 -> 2;
            case 54 -> 53;
            case 55 -> 18;
            case 56 -> 21;
            case 57 -> 62;
            case 58 -> 41;
            case 59 -> 4;
            case 60 -> 63;
            case 61 -> 50;
            case 62 -> 19;
            default -> 43;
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
        4d.m[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = l;
        l[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11552);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11553);
        objectArray[2] = Void.TYPE;
        4d.m[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11554);
        objectArray[3] = Integer.TYPE;
        4d.m[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11555);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11556);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11557);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11558);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11559);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11560);
        objectArray[9] = Double.TYPE;
        4d.m[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11561);
        objectArray[10] = Long.TYPE;
        4d.m[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11562);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11563);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11564);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11565);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11566);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11567);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11568);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11569);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11570);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11571);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11572);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11573);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11574);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11575);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11576);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11577);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11578);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11579);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11580);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11581);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11582);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11583);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11584);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11585);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11586);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11587);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11588);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11589);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11590);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11591);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11592);
        Object[] objectArray2 = objectArray;
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11593);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 4d.e(l, l2);
            object = 4d.l[n];
            try {
                if (!(object instanceof String)) break block2;
                4d.l[n] = clazz = Class.forName(m[n]);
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
        Field field = 4d.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 4d.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 4d.e(l, l2);
        Object object = 4d.l[n];
        if (object instanceof String) {
            String string = m[n];
            int n2 = string.indexOf(8);
            Class clazz = 4d.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 4d.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 4d.c(clazz3, string2, clazz2)) != null) {
                    4d.l[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 4d.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        4d.l[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11594))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 4d.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20429), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11595)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 4d.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 4d.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 4d.e(l, l2);
        Object object = 4d.l[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = m[n];
                int n3 = string2.indexOf(8);
                clazz3 = 4d.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 4d.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 4d.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        4d.l[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11596))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 4d.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20430), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 4d.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        4d.l[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11597))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 4d.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4d.class, 20431), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11598)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11599));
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
            if (c == '\u00fb' || c == 'j' || c == '\u00cf' || c == '\u00dc') {
                field = 4d.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fb' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'j' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cf' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 4d.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a3' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00a4' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11600)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11601)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11602)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 4d.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11603)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11604)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4d.class, 11605)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(4d.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(4d.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

