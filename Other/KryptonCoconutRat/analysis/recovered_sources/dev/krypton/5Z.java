/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.3T;
import dev.krypton.4X;
import dev.krypton.4a;
import dev.krypton.4j;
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
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2846;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5Z
extends 5u {
    private 4X 1;
    private 4X 5;
    private 4j 0;
    private 4j 4;
    private 4X 6;
    private int 2;
    private int 85;
    private boolean 9;
    private boolean 8;
    private boolean 3;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String sAEtNMkBRb = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5Z(int n, char c, int n2) {
        long l = ((long)n << 32 | (long)c << 48 >>> 32 | (long)n2 << 48 >>> 48) ^ b;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28199))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28200));
        super(l2);
        5Z.c("\u00c4", (Object)this, (int)5Z.a("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Z.class, 3064)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28201)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28202)), (long)l);
        5Z.c("\u00c4", (Object)this, (int)5Z.a("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Z.class, 3065)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28203)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28204)), (long)l);
        5Z.c("\u00c4", (Object)this, (boolean)5Z.a("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Z.class, 3066)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28205)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28206)), (long)l);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @3T
    public void 9(4a a2) {
        5Z z;
        long l;
        long l2;
        block59: {
            block60: {
                0Z[] zArray;
                long l3;
                block55: {
                    block56: {
                        5Z z2;
                        block57: {
                            block58: {
                                long l4;
                                long l5;
                                block54: {
                                    CallSite callSite;
                                    block52: {
                                        block53: {
                                            block50: {
                                                long l6;
                                                block51: {
                                                    5Z z3;
                                                    block46: {
                                                        block47: {
                                                            5Z z4;
                                                            block48: {
                                                                block49: {
                                                                    long l7;
                                                                    int n;
                                                                    block44: {
                                                                        block45: {
                                                                            block42: {
                                                                                block43: {
                                                                                    long l8 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28207));
                                                                                    l3 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28208))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28209));
                                                                                    l = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28210))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28211));
                                                                                    l5 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28212))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28213));
                                                                                    l6 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28214))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28215));
                                                                                    long l9 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28216))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28217));
                                                                                    n = (int)(l9 >>> 48);
                                                                                    l7 = l9 << 16 >>> 16;
                                                                                    l4 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28218))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28219));
                                                                                    zArray = 9J.5();
                                                                                    try {
                                                                                        try {
                                                                                            z3 = this;
                                                                                            if (zArray == null) break block42;
                                                                                            if (5Z.c("G", (Object)5Z.c("G", (Object)z3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28220)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28221)), (long)l2) == null) break block43;
                                                                                        }
                                                                                        catch (2Q q) {
                                                                                            throw 5Z.a(q);
                                                                                        }
                                                                                        return;
                                                                                    }
                                                                                    catch (2Q q) {
                                                                                        throw 5Z.a(q);
                                                                                    }
                                                                                }
                                                                                z3 = this;
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    if (zArray == null) break block44;
                                                                                    if (5Z.c("G", (Object)z3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28222)), (long)l2) <= 0) break block45;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 5Z.a(q);
                                                                                }
                                                                                5Z z5 = this;
                                                                                5Z.c("\u00c4", (Object)z5, (int)(5Z.c("G", (Object)z5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28223)), (long)l2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28224)), (long)l2);
                                                                                return;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 5Z.a(q);
                                                                            }
                                                                        }
                                                                        z3 = this;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    if (zArray == null) break block46;
                                                                                    if (5Z.c("G", (Object)z3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28225)), (long)l2) != false) break block47;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 5Z.a(q);
                                                                                }
                                                                                z4 = this;
                                                                                if (zArray == null) break block48;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 5Z.a(q);
                                                                            }
                                                                            Object[] objectArray = new Object[2];
                                                                            objectArray[1] = l7;
                                                                            objectArray[0] = (int)((char)n);
                                                                            if (5Z.c("v", (Object)z4, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28226)), (long)l2) != false) break block49;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 5Z.a(q);
                                                                        }
                                                                        return;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 5Z.a(q);
                                                                    }
                                                                }
                                                                Object[] objectArray = new Object[1];
                                                                objectArray[0] = l;
                                                                5Z.c("v", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28227)), (long)l2);
                                                                5Z.c("\u00c4", (Object)this, (boolean)5Z.a("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Z.class, 3067)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28228)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28229)), (long)l2);
                                                                z4 = this;
                                                            }
                                                            Object[] objectArray = new Object[1];
                                                            objectArray[0] = l4;
                                                            5Z.c("\u00c4", (Object)z4, (int)5Z.c("v", (Object)5Z.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28230)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28231)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28232)), (long)l2);
                                                            return;
                                                        }
                                                        z3 = this;
                                                    }
                                                    try {
                                                        try {
                                                            callSite = 5Z.c("G", (Object)z3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28233)), (long)l2);
                                                            if (zArray == null) break block50;
                                                            if (callSite != -1) break block51;
                                                        }
                                                        catch (2Q q) {
                                                            throw 5Z.a(q);
                                                        }
                                                        5Z.c("\u00c4", (Object)this, (int)5Z.c("v", (Object)5Z.c("v", (Object)5Z.c("G", (Object)5Z.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28234)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28235)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28236)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28237)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28238)), (long)l2);
                                                    }
                                                    catch (2Q q) {
                                                        throw 5Z.a(q);
                                                    }
                                                }
                                                Object[] objectArray = new Object[2];
                                                objectArray[1] = l6;
                                                objectArray[0] = 5Z.c("\u00ce", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28239)), (long)l2);
                                                callSite = 5Z.c("\u00ec", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28240)), (long)l2);
                                            }
                                            try {
                                                try {
                                                    if (zArray == null) break block52;
                                                    if (callSite != false) break block53;
                                                }
                                                catch (2Q q) {
                                                    throw 5Z.a(q);
                                                }
                                                Object[] objectArray = new Object[1];
                                                objectArray[0] = l;
                                                5Z.c("v", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28241)), (long)l2);
                                                return;
                                            }
                                            catch (2Q q) {
                                                throw 5Z.a(q);
                                            }
                                        }
                                        try {
                                            z = this;
                                            if (zArray == null) break block54;
                                            callSite = 5Z.c("G", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28242)), (long)l2);
                                        }
                                        catch (2Q q) {
                                            throw 5Z.a(q);
                                        }
                                    }
                                    try {
                                        if (callSite == false) {
                                            Object[] objectArray = new Object[1];
                                            objectArray[0] = l4;
                                            5Z.c("\u00c4", (Object)this, (int)5Z.c("v", (Object)5Z.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28243)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28244)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28245)), (long)l2);
                                            5Z.c("\u00c4", (Object)this, (boolean)5Z.a("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Z.class, 3068)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28246)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28247)), (long)l2);
                                            return;
                                        }
                                    }
                                    catch (2Q q) {
                                        throw 5Z.a(q);
                                    }
                                    z = this;
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (zArray == null) break block55;
                                                if (5Z.c("G", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28248)), (long)l2) != false) break block56;
                                            }
                                            catch (2Q q) {
                                                throw 5Z.a(q);
                                            }
                                            5Z.c("v", (Object)5Z.c("v", (Object)5Z.c("v", (Object)5Z.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28249)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28250)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28251)), (long)l2), (Object)new class_2846((class_2846.class_2847)5Z.c("\u00ce", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28252)), (long)l2), (class_2338)5Z.c("\u00ce", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28253)), (long)l2), (class_2350)5Z.c("\u00ce", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28254)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28255)), (long)l2);
                                            z2 = this;
                                            if (zArray == null) break block57;
                                        }
                                        catch (2Q q) {
                                            throw 5Z.a(q);
                                        }
                                        5Z.c("\u00c4", (Object)z2, (boolean)5Z.a("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Z.class, 3069)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28256)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28257)), (long)l2);
                                        if (5Z.c("v", (Object)5Z.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28258)), (long)l2), (long)l5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28259)), (long)l2) == false) break block58;
                                    }
                                    catch (2Q q) {
                                        throw 5Z.a(q);
                                    }
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l4;
                                    5Z.c("\u00c4", (Object)this, (int)5Z.c("v", (Object)5Z.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28260)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28261)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28262)), (long)l2);
                                    return;
                                }
                                catch (2Q q) {
                                    throw 5Z.a(q);
                                }
                            }
                            z2 = this;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l;
                        5Z.c("v", (Object)z2, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28263)), (long)l2);
                        return;
                    }
                    z = this;
                }
                try {
                    try {
                        if (zArray == null) break block59;
                        if (5Z.c("G", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28264)), (long)l2) != -1) {
                        }
                        break block60;
                    }
                    catch (2Q q) {
                        throw 5Z.a(q);
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = (int)5Z.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28265)), (long)l2);
                    objectArray[0] = l3;
                    5Z.c("\u00ec", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28266)), (long)l2);
                }
                catch (2Q q) {
                    throw 5Z.a(q);
                }
            }
            z = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        5Z.c("v", (Object)z, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28267)), (long)l2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private boolean 7(Object[] var1_1) {
        block26: {
            block29: {
                block27: {
                    block28: {
                        block25: {
                            block22: {
                                var2_2 = (Integer)var1_1[0];
                                var3_3 = (Long)var1_1[1];
                                v0 = var5_4 = ((long)var2_2 << 48 | var3_3 << 16 >>> 16) ^ 5Z.b;
                                var7_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28268))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28269));
                                var9_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28270))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28271));
                                var11_7 = 9J.5();
                                try {
                                    v1 = 5Z.c("v", (Object)5Z.c("v", (Object)5Z.c("G", (Object)5Z.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28272)), (long)var5_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28273)), (long)var5_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28274)), (long)var5_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28275)), (long)var5_4) != 5Z.c("\u00ce", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28276)), (long)var5_4) ? 1 : 0;
                                }
                                catch (2Q v2) {
                                    throw 5Z.a(v2);
                                }
                                var12_8 = v1;
                                try {
                                    try {
                                        try {
                                            v3 /* !! */  = var12_8;
                                            if (var11_7 == null) break block22;
                                            if (v3 /* !! */  == 0) ** break block23
                                        }
                                        catch (2Q v4) {
                                            throw 5Z.a(v4);
                                        }
                                        v5 = this;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28277)) <= var3_3 || var11_7 == null) break block24;
                                    }
                                    catch (2Q v6) {
                                        throw 5Z.a(v6);
                                    }
                                    v3 /* !! */  = 5Z.c("v", (Object)5Z.c("G", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28278)), (long)var5_4), (long)var9_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28279)), (long)var5_4);
                                }
                                catch (2Q v7) {
                                    throw 5Z.a(v7);
                                }
                            }
                            if (v3 /* !! */  != 0) {
                                block24: {
                                    v5 = this;
                                }
                                try {
                                    v8 = new Object[1];
                                    v8[0] = var7_5;
                                    cfr_temp_0 = (double)5Z.c("v", (Object)5Z.c("G", (Object)5Z.c("G", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28280)), (long)var5_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28281)), (long)var5_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28282)), (long)var5_4) - 5Z.c("v", (Object)5Z.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28283)), (long)var5_4), (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28284)), (long)var5_4);
                                    v9 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                    if (var11_7 == null) break block25;
                                    if (v9 > 0) ** break block23
                                }
                                catch (2Q v10) {
                                    throw 5Z.a(v10);
                                }
                                v9 = 1;
                            } else {
                                v9 = 0;
                            }
                        }
                        var13_9 = v9;
                        try {
                            try {
                                try {
                                    try {
                                        v11 /* !! */  = var13_9;
                                        if (var11_7 == null) break block26;
                                        if (v11 /* !! */  != 0) break block27;
                                    }
                                    catch (2Q v12) {
                                        throw 5Z.a(v12);
                                    }
                                    v11 /* !! */  = var12_8;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28285)) < var3_3 || var11_7 == null) break block28;
                                }
                                catch (2Q v13) {
                                    throw 5Z.a(v13);
                                }
                                if (v11 /* !! */  == 0) break block29;
                            }
                            catch (2Q v14) {
                                throw 5Z.a(v14);
                            }
                            v11 /* !! */  = 5Z.c("v", (Object)5Z.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28286)), (long)var5_4), (long)var9_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28287)), (long)var5_4);
                        }
                        catch (2Q v15) {
                            throw 5Z.a(v15);
                        }
                    }
                    try {
                        if (var11_7 == null) break block26;
                        if (v11 /* !! */  != 0) break block29;
                    }
                    catch (2Q v16) {
                        throw 5Z.a(v16);
                    }
                }
                v11 /* !! */  = 1;
                break block26;
            }
            v11 /* !! */  = 0;
        }
        return (boolean)v11 /* !! */ ;
    }

    private void 1z(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        5Z.c("\u00c4", (Object)this, (int)5Z.a("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Z.class, 3070)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28288)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28289)), (long)l);
        5Z.c("\u00c4", (Object)this, (int)5Z.a("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Z.class, 3071)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28290)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28291)), (long)l);
        5Z.c("\u00c4", (Object)this, (boolean)5Z.a("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Z.class, 3072)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28292)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28293)), (long)l);
        5Z.c("\u00c4", (Object)this, (boolean)5Z.a("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Z.class, 3073)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28294)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28295)), (long)l);
        5Z.c("\u00c4", (Object)this, (boolean)5Z.a("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Z.class, 3074)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28296)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28297)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(5Z.class, 25);
                5Z.b = dev.krypton.d.a(-1380219237604714599L, -6151665743309343774L, MethodHandles.lookup().lookupClass()).a(190056619308456L);
                5Z.i = new Object[74];
                5Z.j = new String[74];
                5Z.b();
                5Z.e = new HashMap<K, V>(13);
                var0 = 5Z.b ^ 87772335407731L;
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
                var8_3 = new long[12];
                var5_4 = 0;
                var6_5 = "\u00e5v9\u00ad\u00c4\u00a4\u00cf\u00a9n\u0003\u001a\u00a3^\u000ebG\u0083o\u008bOF'U[\u0098\u00bb\u0098\u00c8\u00e2Bh\u00f5/\u00f5O\u00c6\u00d4\u0084//\u000b\u00f2\u00ed\u00ad\u00a7\u00ff\u00fe4\u00b4\u00de\u0003F\u00a8\u00e3\u00df\"t\u008d\u0012\u007f\u000e\u0017\u0092\u00c0\u0081\u00e9\u00b7\u0098\u0084\u0004\u00f8\u000f\u00a2Z\u00ac\u007f\u00aa\u00fe\u0016\u00e8";
                var7_6 = "\u00e5v9\u00ad\u00c4\u00a4\u00cf\u00a9n\u0003\u001a\u00a3^\u000ebG\u0083o\u008bOF'U[\u0098\u00bb\u0098\u00c8\u00e2Bh\u00f5/\u00f5O\u00c6\u00d4\u0084//\u000b\u00f2\u00ed\u00ad\u00a7\u00ff\u00fe4\u00b4\u00de\u0003F\u00a8\u00e3\u00df\"t\u008d\u0012\u007f\u000e\u0017\u0092\u00c0\u0081\u00e9\u00b7\u0098\u0084\u0004\u00f8\u000f\u00a2Z\u00ac\u007f\u00aa\u00fe\u0016\u00e8".length();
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
                    var6_5 = "\b-\u00aecp\u00d9\u00b5\u009f\u00ab`3\u00ec\u009b\u00ab\u0080\u0017";
                    var7_6 = "\b-\u00aecp\u00d9\u00b5\u009f\u00ab`3\u00ec\u009b\u00ab\u0080\u0017".length();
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
        5Z.c = var8_3;
        5Z.d = new Integer[12];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28298))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Z.class, 3075));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16361)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16362)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16363), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Z.class, 3076))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Z.class, 3077))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Z.class, 3078))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Z.class, 3079));
            5Z.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5Z.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16364)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16365)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16366)) + methodType.toString(), exception);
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
            case 0 -> 4;
            case 1 -> 39;
            case 2 -> 16;
            case 3 -> 53;
            case 4 -> 21;
            case 5 -> 62;
            case 6 -> 36;
            case 7 -> 63;
            case 8 -> 8;
            case 9 -> 52;
            case 10 -> 55;
            case 11 -> 10;
            case 12 -> 61;
            case 13 -> 2;
            case 14 -> 42;
            case 15 -> 25;
            case 16 -> 54;
            case 17 -> 28;
            case 18 -> 37;
            case 19 -> 56;
            case 20 -> 7;
            case 21 -> 22;
            case 22 -> 30;
            case 23 -> 59;
            case 24 -> 29;
            case 25 -> 34;
            case 26 -> 45;
            case 27 -> 20;
            case 28 -> 46;
            case 29 -> 13;
            case 30 -> 1;
            case 31 -> 15;
            case 32 -> 48;
            case 33 -> 19;
            case 34 -> 17;
            case 35 -> 32;
            case 36 -> 47;
            case 37 -> 49;
            case 38 -> 26;
            case 39 -> 18;
            case 40 -> 11;
            case 41 -> 51;
            case 42 -> 41;
            case 43 -> 35;
            case 44 -> 24;
            case 45 -> 40;
            case 46 -> 14;
            case 47 -> 50;
            case 48 -> 23;
            case 49 -> 6;
            case 50 -> 3;
            case 51 -> 58;
            case 52 -> 9;
            case 53 -> 12;
            case 54 -> 33;
            case 55 -> 38;
            case 56 -> 43;
            case 57 -> 27;
            case 58 -> 60;
            case 59 -> 44;
            case 60 -> 0;
            case 61 -> 5;
            case 62 -> 57;
            default -> 31;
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
        5Z.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16367);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16368);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16369);
        objectArray[3] = Void.TYPE;
        5Z.j[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16370);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16371);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16372);
        objectArray[6] = Integer.TYPE;
        5Z.j[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16373);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16374);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16375);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16376);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16377);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16378);
        objectArray[12] = Boolean.TYPE;
        5Z.j[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16379);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16380);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16381);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16382);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16383);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16384);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16385);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16386);
        objectArray[20] = Long.TYPE;
        5Z.j[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16387);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16388);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16389);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16390);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16391);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16392);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16393);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16394);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16395);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16396);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16397);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16398);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16399);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16400);
        objectArray[34] = Double.TYPE;
        5Z.j[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16401);
        objectArray[35] = Float.TYPE;
        5Z.j[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16402);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16403);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16404);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16405);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16406);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16407);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16408);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16409);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16410);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16411);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16412);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16413);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16414);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16415);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16416);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16417);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16418);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16419);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16420);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16421);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16422);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16423);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16424);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16425);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16426);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16427);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16428);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16429);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16430);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16431);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16432);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16433);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16434);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16435);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16436);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16437);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16438);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16439);
        Object[] objectArray2 = objectArray;
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16440);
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
        Field field = 5Z.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5Z.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5Z.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 5Z.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5Z.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5Z.c(clazz3, string2, clazz2)) != null) {
                    5Z.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5Z.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5Z.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16441))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5Z.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28299), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16442)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5Z.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5Z.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5Z.e(l, l2);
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
                clazz3 = 5Z.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5Z.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5Z.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5Z.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16443))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5Z.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28300), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5Z.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5Z.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16444))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5Z.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Z.class, 28301), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16445)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16446));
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
            if (c == 'G' || c == '\u00c4' || c == '\u00ce' || c == '\u00d2') {
                field = 5Z.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'G' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c4' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5Z.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'v' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00ec' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16447)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16448)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16449)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5Z.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16450)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16451)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Z.class, 16452)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5Z.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5Z.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

