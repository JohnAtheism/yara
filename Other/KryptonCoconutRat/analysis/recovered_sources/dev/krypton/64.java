/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.0a;
import dev.krypton.2Q;
import dev.krypton.3T;
import dev.krypton.4T;
import dev.krypton.4X;
import dev.krypton.4j;
import dev.krypton.5u;
import dev.krypton.6X;
import dev.krypton.7G;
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
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 64
extends 5u {
    private static 64 0;
    private static final float 2 = 10.0f;
    private static final float 3k = 0.5f;
    private 4X 3j;
    private 4X 5;
    private 4X 3W;
    private 4T 3;
    private 4j 4;
    private 4j 3t;
    private 4j 1;
    private 4j 8;
    private 4j 6;
    private 4j 9;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String xaxhZYjRKH = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 64(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34110))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34111));
        super(l2);
    }

    public static 64 7(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        int n3 = (Integer)objectArray[2];
        long l = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ b;
        return 64.c("\u00e0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34112)), (long)l);
    }

    @Override
    public native void 0(Object[] var1);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @3T
    public void 8(0a a2) {
        CallSite callSite;
        long l;
        block54: {
            CallSite callSite2;
            64 v39;
            float f;
            Object object;
            float f2;
            0Z[] zArray;
            long l2;
            long l3;
            block53: {
                CallSite callSite3;
                long l4;
                block50: {
                    block52: {
                        block51: {
                            CallSite callSite4;
                            float f3;
                            float f4;
                            float f5;
                            float f6;
                            long l5;
                            block48: {
                                float f7;
                                float f8;
                                float f9;
                                Object object2;
                                float f10;
                                float f11;
                                float f12;
                                float f13;
                                float f14;
                                0a a3;
                                64 v23;
                                long l6;
                                block55: {
                                    block49: {
                                        Object object3;
                                        CallSite callSite5;
                                        long l7;
                                        block47: {
                                            CallSite callSite6;
                                            long l8;
                                            block46: {
                                                block45: {
                                                    boolean bl;
                                                    long l9;
                                                    block44: {
                                                        block43: {
                                                            64 v8;
                                                            block42: {
                                                                64 v1;
                                                                long l10;
                                                                block41: {
                                                                    long l11 = l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34113));
                                                                    l5 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34114))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34115));
                                                                    l3 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34116))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34117));
                                                                    l7 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34118))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34119));
                                                                    l10 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34120))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34121));
                                                                    l4 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34122))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34123));
                                                                    l6 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34124))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34125));
                                                                    l8 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34126))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34127));
                                                                    l2 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34128))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34129));
                                                                    l9 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34130))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34131));
                                                                    zArray = 7G.1();
                                                                    try {
                                                                        try {
                                                                            v1 = this;
                                                                            if (zArray != null) break block41;
                                                                            if (64.c("\u00ce", (Object)64.c("\u00ce", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34132)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34133)), (long)l) == null) return;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 64.a(q);
                                                                        }
                                                                        v1 = this;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 64.a(q);
                                                                    }
                                                                }
                                                                try {
                                                                    if (64.c("y", (Object)64.c("\u00ce", (Object)64.c("\u00ce", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34134)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34135)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34136)), (long)l) != 64.c("\u00e0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34137)), (long)l)) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (2Q q) {
                                                                    throw 64.a(q);
                                                                }
                                                                f2 = (float)64.c("y", (Object)64.c("\u00ce", (Object)a2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34138)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34139)), (long)l) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 432));
                                                                f6 = (float)64.c("y", (Object)64.c("\u00ce", (Object)a2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34140)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34141)), (long)l) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 433));
                                                                Object[] objectArray = new Object[1];
                                                                objectArray[0] = l10;
                                                                f5 = (float)64.c("y", (Object)64.c("\u00ce", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34142)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34143)), (long)l);
                                                                Object[] objectArray2 = new Object[1];
                                                                objectArray2[0] = l10;
                                                                f4 = (float)64.c("y", (Object)64.c("\u00ce", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34144)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34145)), (long)l);
                                                                Object[] objectArray3 = new Object[1];
                                                                objectArray3[0] = l10;
                                                                f3 = (float)64.c("y", (Object)64.c("\u00ce", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34146)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34147)), (long)l) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 434));
                                                                try {
                                                                    try {
                                                                        v8 = this;
                                                                        if (zArray != null) break block42;
                                                                        if (64.c("\u00ce", (Object)64.c("\u00ce", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34148)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34149)), (long)l) == null) break block43;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 64.a(q);
                                                                    }
                                                                    v8 = this;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 64.a(q);
                                                                }
                                                            }
                                                            try {
                                                                if (64.c("y", (Object)64.c("\u00ce", (Object)64.c("\u00ce", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34150)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34151)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34152)), (long)l) != 64.c("\u00e0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34153)), (long)l)) break block43;
                                                                bl = true;
                                                                break block44;
                                                            }
                                                            catch (2Q q) {
                                                                throw 64.a(q);
                                                            }
                                                        }
                                                        bl = false;
                                                    }
                                                    boolean bl2 = bl;
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l9;
                                                    callSite6 = 64.c("y", (Object)64.c("\u00ce", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34154)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34155)), (long)l);
                                                    callSite5 = 64.c("\u00ce", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34156)), (long)l);
                                                    try {
                                                        object3 = 64.c("y", (Object)64.c("\u00ce", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34157)), (long)l), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34158)), (long)l);
                                                        if (zArray != null) break block45;
                                                        if (object3 == false) break block46;
                                                    }
                                                    catch (2Q q) {
                                                        throw 64.a(q);
                                                    }
                                                    object3 = bl2;
                                                }
                                                try {
                                                    try {
                                                        if (zArray != null) break block47;
                                                        if (object3 == false) break block46;
                                                    }
                                                    catch (2Q q) {
                                                        throw 64.a(q);
                                                    }
                                                    Object[] objectArray = new Object[5];
                                                    objectArray[4] = (int)callSite5;
                                                    objectArray[3] = (int)64.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 64.class, 3805)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34161)) ^ l));
                                                    objectArray[2] = (int)64.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 64.class, 3804)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34160)) ^ l));
                                                    objectArray[1] = l7;
                                                    objectArray[0] = (int)64.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 64.class, 3803)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34159)) ^ l));
                                                    object3 = 64.c("\u00ea", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34162)), (long)l);
                                                    break block47;
                                                }
                                                catch (2Q q) {
                                                    throw 64.a(q);
                                                }
                                            }
                                            Object[] objectArray = new Object[1];
                                            objectArray[0] = l8;
                                            object3 = 64.c("y", (Object)callSite6, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34163)), (long)l);
                                        }
                                        object = object3;
                                        callSite = 64.c("y", (Object)64.c("\u00ce", (Object)a2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34164)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34165)), (long)l);
                                        try {
                                            64.c("y", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34166)), (long)l);
                                            64.c("y", (Object)callSite, (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 435)), (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 436)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34167)), (long)l);
                                            callSite4 = 64.c("\u00ce", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34168)), (long)l);
                                            if (zArray != null) break block48;
                                            if (64.c("y", (Object)callSite4, (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34169)), (long)l) == false) break block49;
                                        }
                                        catch (2Q q) {
                                            throw 64.a(q);
                                        }
                                        Object[] objectArray = new Object[5];
                                        objectArray[4] = (int)64.c("\u00ea", (int)64.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 64.class, 3806)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34170)) ^ l)), (int)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34171)), (long)l);
                                        objectArray[3] = 0;
                                        objectArray[2] = 0;
                                        objectArray[1] = l7;
                                        objectArray[0] = 0;
                                        CallSite callSite7 = 64.c("\u00ea", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34172)), (long)l);
                                        v23 = this;
                                        a3 = a2;
                                        float f10 = f2;
                                        f10 = f6;
                                        f10 = f5;
                                        f10 = f4;
                                        f10 = f3;
                                        object2 = callSite7;
                                        if (zArray == null) {
                                            f9 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 437);
                                            Object object4 = object2;
                                            f8 = f10;
                                            f7 = f11;
                                            try {
                                                Object[] objectArray4 = new Object[9];
                                                objectArray4[8] = Float.valueOf(f9);
                                                objectArray4[7] = (int)object4;
                                                objectArray4[6] = Float.valueOf(f8);
                                                objectArray4[5] = Float.valueOf(f7);
                                                objectArray4[4] = l6;
                                                objectArray4[3] = Float.valueOf(f12);
                                                objectArray4[2] = Float.valueOf(f13);
                                                objectArray4[1] = Float.valueOf(f14);
                                                objectArray4[0] = a3;
                                                64.c("y", (Object)v23, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34173)), (long)l);
                                                if (64.c("y", (Object)64.c("\u00ce", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34174)), (long)l), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34175)), (long)l) != false) {
                                                    Object[] objectArray5 = new Object[7];
                                                    objectArray5[6] = (int)callSite7;
                                                    objectArray5[5] = Float.valueOf(f6 + f3 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 441)));
                                                    objectArray5[4] = Float.valueOf(f2 + f3 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 440)));
                                                    objectArray5[3] = Float.valueOf(f6 - f3 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 439)));
                                                    objectArray5[2] = Float.valueOf(f2 - f3 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 438)));
                                                    objectArray5[1] = a2;
                                                    objectArray5[0] = l5;
                                                    64.c("\u00ea", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34176)), (long)l);
                                                }
                                            }
                                            catch (2Q q) {
                                                throw 64.a(q);
                                            }
                                        }
                                        break block55;
                                    }
                                    v23 = this;
                                    a3 = a2;
                                    float f10 = f2;
                                    f10 = f6;
                                    f10 = f5;
                                    f10 = f4;
                                    f10 = f3;
                                    object2 = object;
                                }
                                f9 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 442);
                                Object object5 = object2;
                                f8 = f10;
                                f7 = f11;
                                Object[] objectArray = new Object[9];
                                objectArray[8] = Float.valueOf(f9);
                                objectArray[7] = (int)object5;
                                objectArray[6] = Float.valueOf(f8);
                                objectArray[5] = Float.valueOf(f7);
                                objectArray[4] = l6;
                                objectArray[3] = Float.valueOf(f12);
                                objectArray[2] = Float.valueOf(f13);
                                objectArray[1] = Float.valueOf(f14);
                                objectArray[0] = a3;
                                64.c("y", (Object)v23, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34177)), (long)l);
                                callSite4 = 64.c("\u00ce", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34178)), (long)l);
                            }
                            try {
                                if (64.c("y", (Object)callSite4, (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34179)), (long)l) != false) {
                                    Object[] objectArray = new Object[7];
                                    objectArray[6] = (int)object;
                                    objectArray[5] = Float.valueOf(f6 + f3);
                                    objectArray[4] = Float.valueOf(f2 + f3);
                                    objectArray[3] = Float.valueOf(f6 - f3);
                                    objectArray[2] = Float.valueOf(f2 - f3);
                                    objectArray[1] = a2;
                                    objectArray[0] = l5;
                                    64.c("\u00ea", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34180)), (long)l);
                                }
                            }
                            catch (2Q q) {
                                throw 64.a(q);
                            }
                            f = f6 + f5 + f4 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 443));
                            try {
                                try {
                                    callSite3 = 64.c("\u00ce", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34181)), (long)l);
                                    if (zArray != null) break block50;
                                    if (64.c("y", (Object)callSite3, (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34182)), (long)l) == false) break block51;
                                }
                                catch (2Q q) {
                                    throw 64.a(q);
                                }
                                v39 = this;
                                if (zArray != null) break block52;
                            }
                            catch (2Q q) {
                                throw 64.a(q);
                            }
                            callSite2 = 64.c("y", (Object)64.c("\u00ce", (Object)64.c("\u00ce", (Object)v39, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34183)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34184)), (long)l), (float)64.c("\u00ce", (Object)a2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34185)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34186)), (long)l);
                            if (callSite2 < ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 444))) {
                                Object[] objectArray = new Object[6];
                                objectArray[5] = (int)object;
                                objectArray[4] = l2;
                                objectArray[3] = Float.valueOf((float)callSite2);
                                objectArray[2] = Float.valueOf(f);
                                objectArray[1] = Float.valueOf(f2);
                                objectArray[0] = a2;
                                64.c("\u00ea", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34187)), (long)l);
                                f += ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 445));
                            }
                        }
                        v39 = this;
                    }
                    try {
                        if (zArray != null) break block53;
                        callSite3 = 64.c("\u00ce", (Object)v39, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34188)), (long)l);
                    }
                    catch (2Q q) {
                        throw 64.a(q);
                    }
                }
                try {
                    if (64.c("y", (Object)callSite3, (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34189)), (long)l) == false) break block54;
                    v39 = this;
                }
                catch (2Q q) {
                    throw 64.a(q);
                }
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            callSite2 = 64.c("y", (Object)v39, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34190)), (long)l);
            try {
                try {
                    if (zArray != null) return;
                    if (!(callSite2 >= ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 446)))) break block54;
                }
                catch (2Q q) {
                    throw 64.a(q);
                }
                Object[] objectArray6 = new Object[6];
                objectArray6[5] = (int)object;
                objectArray6[4] = l2;
                objectArray6[3] = Float.valueOf((float)callSite2);
                objectArray6[2] = Float.valueOf(f);
                objectArray6[1] = Float.valueOf(f2);
                objectArray6[0] = a2;
                64.c("\u00ea", (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34191)), (long)l);
            }
            catch (2Q q) {
                throw 64.a(q);
            }
        }
        64.c("y", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34192)), (long)l);
    }

    private void 7H(Object[] objectArray) {
        float f = ((Float)objectArray[1]).floatValue();
        float f2 = ((Float)objectArray[3]).floatValue();
        float f3 = ((Float)objectArray[6]).floatValue();
        float f4 = ((Float)objectArray[2]).floatValue();
        0a a2 = (0a)objectArray[0];
        float f5 = ((Float)objectArray[8]).floatValue();
        long l = (Long)objectArray[4];
        float f6 = ((Float)objectArray[5]).floatValue();
        int n = (Integer)objectArray[7];
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34193))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34194));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34195))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34196));
        try {
            if (64.c("y", (Object)64.c("\u00ce", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34197)), (long)l), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34198)), (long)l) == false) {
                Object[] objectArray2 = new Object[7];
                objectArray2[6] = n;
                objectArray2[5] = Float.valueOf(f4 - f2 + f5);
                objectArray2[4] = Float.valueOf(f + f3 + f5);
                objectArray2[3] = Float.valueOf(f4 - f2 - f6 - f5);
                objectArray2[2] = Float.valueOf(f - f3 - f5);
                objectArray2[1] = a2;
                objectArray2[0] = l3;
                64.c("\u00ea", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34199)), (long)l);
            }
        }
        catch (2Q q) {
            throw 64.a(q);
        }
        Object[] objectArray3 = new Object[7];
        objectArray3[6] = n;
        objectArray3[5] = Float.valueOf(f4 + f2 + f6 + f5);
        objectArray3[4] = Float.valueOf(f + f3 + f5);
        objectArray3[3] = Float.valueOf(f4 + f2 - f5);
        objectArray3[2] = Float.valueOf(f - f3 - f5);
        objectArray3[1] = a2;
        objectArray3[0] = l3;
        64.c("\u00ea", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34200)), (long)l);
        Object[] objectArray4 = new Object[7];
        objectArray4[6] = n;
        objectArray4[5] = Float.valueOf(f4 + f3 + f5);
        objectArray4[4] = Float.valueOf(f - f2 + f5);
        objectArray4[3] = Float.valueOf(f4 - f3 - f5);
        objectArray4[2] = Float.valueOf(f - f2 - f6 - f5);
        objectArray4[1] = a2;
        objectArray4[0] = l3;
        64.c("\u00ea", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34201)), (long)l);
        Object[] objectArray5 = new Object[7];
        objectArray5[6] = n;
        objectArray5[5] = Float.valueOf(f4 + f3 + f5);
        objectArray5[4] = Float.valueOf(f + f2 + f6 + f5);
        objectArray5[3] = Float.valueOf(f4 - f3 - f5);
        objectArray5[2] = Float.valueOf(f + f2 - f5);
        objectArray5[1] = a2;
        objectArray5[0] = l3;
        64.c("\u00ea", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34202)), (long)l);
    }

    private float 0(Object[] objectArray) {
        CallSite callSite;
        long l;
        block18: {
            CallSite callSite2;
            block19: {
                CallSite callSite3;
                0Z[] zArray;
                block17: {
                    64 v0;
                    block15: {
                        block16: {
                            l = (Long)objectArray[0];
                            l = b ^ l;
                            zArray = 7G.1();
                            try {
                                try {
                                    v0 = this;
                                    if (zArray != null) break block15;
                                    if (64.c("y", (Object)64.c("\u00ce", (Object)64.c("\u00ce", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34203)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34204)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34205)), (long)l) != false) break block16;
                                }
                                catch (2Q q) {
                                    throw 64.a(q);
                                }
                                return  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 447);
                            }
                            catch (2Q q) {
                                throw 64.a(q);
                            }
                        }
                        v0 = this;
                    }
                    callSite = 64.c("y", (Object)64.c("\u00ce", (Object)64.c("\u00ce", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34206)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34207)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34208)), (long)l);
                    callSite3 = 64.c("y", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34209)), (long)l);
                    try {
                        try {
                            callSite2 = callSite3;
                            if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34210)) || zArray != null) break block17;
                            if (callSite2 == 64.c("\u00e0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34211)), (long)l)) break block18;
                        }
                        catch (2Q q) {
                            throw 64.a(q);
                        }
                        callSite2 = callSite3;
                    }
                    catch (2Q q) {
                        throw 64.a(q);
                    }
                }
                try {
                    try {
                        if (zArray != null) break block19;
                        if (callSite2 == 64.c("\u00e0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34212)), (long)l)) break block18;
                    }
                    catch (2Q q) {
                        throw 64.a(q);
                    }
                    callSite2 = callSite3;
                }
                catch (2Q q) {
                    throw 64.a(q);
                }
            }
            try {
                if (callSite2 != 64.c("\u00e0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34213)), (long)l)) {
                    return  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 448);
                }
            }
            catch (2Q q) {
                throw 64.a(q);
            }
        }
        float f = (float)(64.c("y", (Object)callSite, (Object)64.c("\u00ce", (Object)64.c("\u00ce", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34214)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34215)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34216)), (long)l) - 64.c("y", (Object)64.c("\u00ce", (Object)64.c("\u00ce", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34217)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34218)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34219)), (long)l));
        return (float)64.c("\u00ea", (float)(f / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 449))), (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 450)), (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 451)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34220)), (long)l);
    }

    private static void 7N(Object[] objectArray) {
        int n = (Integer)objectArray[5];
        long l = (Long)objectArray[4];
        float f = ((Float)objectArray[3]).floatValue();
        0a a2 = (0a)objectArray[0];
        float f2 = ((Float)objectArray[1]).floatValue();
        float f3 = ((Float)objectArray[2]).floatValue();
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34221))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34222));
        float f4 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 452);
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = (int)64.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 64.class, 3807)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34223)) ^ l));
        objectArray2[5] = Float.valueOf(f3 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 453)));
        objectArray2[4] = Float.valueOf(f2 + f4);
        objectArray2[3] = Float.valueOf(f3);
        objectArray2[2] = Float.valueOf(f2 - f4);
        objectArray2[1] = a2;
        objectArray2[0] = l2;
        64.c("\u00ea", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34224)), (long)l);
        Object[] objectArray3 = new Object[7];
        objectArray3[6] = n;
        objectArray3[5] = Float.valueOf(f3 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 455)));
        objectArray3[4] = Float.valueOf(f2 - f4 + f4 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 454)) * f);
        objectArray3[3] = Float.valueOf(f3);
        objectArray3[2] = Float.valueOf(f2 - f4);
        objectArray3[1] = a2;
        objectArray3[0] = l2;
        64.c("\u00ea", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34225)), (long)l);
    }

    private static void 2D(Object[] objectArray) {
        0a a2 = (0a)objectArray[1];
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[3]).floatValue();
        float f2 = ((Float)objectArray[4]).floatValue();
        float f3 = ((Float)objectArray[5]).floatValue();
        float f4 = ((Float)objectArray[2]).floatValue();
        l = b ^ l;
        64.c("y", (Object)64.c("\u00ce", (Object)a2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34226)), (long)l), (int)64.c("\u00ea", (float)(f4 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 456))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34227)), (long)l), (int)64.c("\u00ea", (float)(f * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 457))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34228)), (long)l), (int)64.c("\u00ea", (float)(f2 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 458))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34229)), (long)l), (int)64.c("\u00ea", (float)(f3 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 64.class, 459))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34230)), (long)l), (int)((Integer)objectArray[6]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34231)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    public static void 0(CallbackInfo var0) {
        block9: {
            block8: {
                v0 = var1_1 = 64.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34232));
                var3_2 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34233))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34234));
                v1 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34235))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34236));
                var5_3 = (int)(v1 >>> 32);
                var6_4 = (int)(v1 << 32 >>> 48);
                var7_5 = (int)(v1 << 48 >>> 48);
                var8_6 = 7G.1();
                v2 = new Object[3];
                v2[2] = var7_5;
                v2[1] = (int)((char)var6_4);
                v2[0] = var5_3;
                var9_7 = 64.c("\u00ea", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34237)), (long)var1_1);
                try {
                    try {
                        if (!(64.c("\u00ce", (Object)64.c("\u00e0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34238)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34239)), (long)var1_1) instanceof 6X)) {
                            v3 = var9_7;
                            if (var8_6 != null) break block8;
                        }
                        ** GOTO lbl35
                    }
                    catch (2Q v4) {
                        throw 64.a(v4);
                    }
                    if (v3 == null) break block9;
                }
                catch (2Q v5) {
                    throw 64.a(v5);
                }
                v3 = var9_7;
            }
            try {
                v6 = new Object[1];
                v6[0] = var3_2;
                if (64.c("y", (Object)v3, (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34240)), (long)var1_1) == false) break block9;
lbl35:
                // 2 sources

                64.c("y", (Object)var0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34241)), (long)var1_1);
            }
            catch (2Q v7) {
                throw 64.a(v7);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(64.class, 116);
                64.b = dev.krypton.d.a(-5451295791949062193L, -9155793469789108810L, MethodHandles.lookup().lookupClass()).a(31672724084997L);
                64.i = new Object[102];
                64.j = new String[102];
                64.b();
                64.e = new HashMap<K, V>(13);
                var0 = 64.b ^ 138971404111151L;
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
                var8_3 = new long[22];
                var5_4 = 0;
                var6_5 = "\u0015\u0014\u00d0\u00931Qo\u00a7\u00fb\u0093\u0005\u00f3O\u00ca\u008b\u001f\u00f7n\u00991\u00a3\u0080m\u00c0\u0003\u00ba\u00cf\u00b0\u00a8\u00e1\u001e\u00aa\u00d6\u00bc;E\nH\u00fb\u007fY\u0097$4\u001d\u0084\u00f5\u00a3'\u00a2X\u00ce\u00f5\u00c4\u00ab8\u00f8\u001f\u00f7(\u00aeP\u001d\u00d4\u00a0w.\u00ad\u00f3R-88{ES\u0099)\u00d9\u00bf\u00fb\u00f1\u00c9\u0000\u00e6\u001f]\u00f2\u00e9\u009f<\u00cc\u00a9\u00ef|\u00c2\u0084\u001f\u0087\"\u0088\u0089\u009d\u0006\u00d0\u0018\u00ady\u00940\u00992\u00d6~\u00d9^X\u00196\u0080\u001eqS\u00e2\u0092\u009f\u00d8/JN\u0096\u00d0\u00a9\u00e1\u00fcN\u00f6w\u0091\u0017p\u0087\u00fb\u009d\u00e8\nI\u0092&FQ1\u00bc?\u008a\u0087@d\u00f8W";
                var7_6 = "\u0015\u0014\u00d0\u00931Qo\u00a7\u00fb\u0093\u0005\u00f3O\u00ca\u008b\u001f\u00f7n\u00991\u00a3\u0080m\u00c0\u0003\u00ba\u00cf\u00b0\u00a8\u00e1\u001e\u00aa\u00d6\u00bc;E\nH\u00fb\u007fY\u0097$4\u001d\u0084\u00f5\u00a3'\u00a2X\u00ce\u00f5\u00c4\u00ab8\u00f8\u001f\u00f7(\u00aeP\u001d\u00d4\u00a0w.\u00ad\u00f3R-88{ES\u0099)\u00d9\u00bf\u00fb\u00f1\u00c9\u0000\u00e6\u001f]\u00f2\u00e9\u009f<\u00cc\u00a9\u00ef|\u00c2\u0084\u001f\u0087\"\u0088\u0089\u009d\u0006\u00d0\u0018\u00ady\u00940\u00992\u00d6~\u00d9^X\u00196\u0080\u001eqS\u00e2\u0092\u009f\u00d8/JN\u0096\u00d0\u00a9\u00e1\u00fcN\u00f6w\u0091\u0017p\u0087\u00fb\u009d\u00e8\nI\u0092&FQ1\u00bc?\u008a\u0087@d\u00f8W".length();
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
                    var6_5 = "\u00f3\u00f7\u00d1}\u0084\u00e9\u007f\u0095e0\u00ea\u0015\u00e8n9h";
                    var7_6 = "\u00f3\u00f7\u00d1}\u0084\u00e9\u007f\u0095e0\u00ea\u0015\u00e8n9h".length();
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
        64.c = var8_3;
        64.d = new Integer[22];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34242))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 64.class, 3808));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20037)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20038)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20039), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 64.class, 3809))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 64.class, 3810))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 64.class, 3811))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 64.class, 3812));
            64.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 64.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20040)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20041)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20042)) + methodType.toString(), exception);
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
            case 0 -> 13;
            case 1 -> 35;
            case 2 -> 54;
            case 3 -> 23;
            case 4 -> 60;
            case 5 -> 24;
            case 6 -> 19;
            case 7 -> 38;
            case 8 -> 62;
            case 9 -> 8;
            case 10 -> 61;
            case 11 -> 41;
            case 12 -> 18;
            case 13 -> 11;
            case 14 -> 34;
            case 15 -> 37;
            case 16 -> 26;
            case 17 -> 21;
            case 18 -> 17;
            case 19 -> 47;
            case 20 -> 33;
            case 21 -> 22;
            case 22 -> 57;
            case 23 -> 42;
            case 24 -> 48;
            case 25 -> 56;
            case 26 -> 59;
            case 27 -> 12;
            case 28 -> 44;
            case 29 -> 14;
            case 30 -> 5;
            case 31 -> 63;
            case 32 -> 9;
            case 33 -> 10;
            case 34 -> 53;
            case 35 -> 36;
            case 36 -> 7;
            case 37 -> 58;
            case 38 -> 28;
            case 39 -> 43;
            case 40 -> 20;
            case 41 -> 49;
            case 42 -> 15;
            case 43 -> 4;
            case 44 -> 25;
            case 45 -> 50;
            case 46 -> 29;
            case 47 -> 39;
            case 48 -> 30;
            case 49 -> 51;
            case 50 -> 52;
            case 51 -> 46;
            case 52 -> 31;
            case 53 -> 0;
            case 54 -> 32;
            case 55 -> 1;
            case 56 -> 3;
            case 57 -> 16;
            case 58 -> 45;
            case 59 -> 55;
            case 60 -> 6;
            case 61 -> 2;
            case 62 -> 27;
            default -> 40;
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
        64.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20043);
        objectArray[1] = Boolean.TYPE;
        64.j[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20044);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20045);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20046);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20047);
        objectArray[5] = Float.TYPE;
        64.j[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20048);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20049);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20050);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20051);
        objectArray[9] = Integer.TYPE;
        64.j[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20052);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20053);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20054);
        objectArray[12] = Void.TYPE;
        64.j[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20055);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20056);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20057);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20058);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20059);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20060);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20061);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20062);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20063);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20064);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20065);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20066);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20067);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20068);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20069);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20070);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20071);
        objectArray[29] = Double.TYPE;
        64.j[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20072);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20073);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20074);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20075);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20076);
        objectArray[34] = Long.TYPE;
        64.j[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20077);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20078);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20079);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20080);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20081);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20082);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20083);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20084);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20085);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20086);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20087);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20088);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20089);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20090);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20091);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20092);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20093);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20094);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20095);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20096);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20097);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20098);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20099);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20100);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20101);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20102);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20103);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20104);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20105);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20106);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20107);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20108);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20109);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20110);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20111);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20112);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20113);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20114);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20115);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20116);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20117);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20118);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20119);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20120);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20121);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20122);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20123);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20124);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20125);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20126);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20127);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20128);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20129);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20130);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20131);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20132);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20133);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20134);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20135);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20136);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20137);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20138);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20139);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20140);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20141);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20142);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20143);
        Object[] objectArray2 = objectArray;
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20144);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 64.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                64.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 64.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 64.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 64.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 64.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 64.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 64.c(clazz3, string2, clazz2)) != null) {
                    64.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 64.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        64.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20145))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 64.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34243), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20146)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 64.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 64.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 64.e(l, l2);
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
                clazz3 = 64.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 64.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 64.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        64.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20147))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 64.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34244), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 64.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        64.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20148))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 64.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 64.class, 34245), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20149)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20150));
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
            if (c == '\u00ce' || c == 'P' || c == '\u00e0' || c == '\u00ec') {
                field = 64.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ce' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 64.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'y' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00ea' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20151)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20152)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20153)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 64.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20154)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20155)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 64.class, 20156)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(64.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(64.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

