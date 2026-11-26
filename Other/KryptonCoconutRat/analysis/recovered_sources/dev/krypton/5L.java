/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.1;
import dev.krypton.2Q;
import dev.krypton.3T;
import dev.krypton.4X;
import dev.krypton.4a;
import dev.krypton.4e;
import dev.krypton.4j;
import dev.krypton.5u;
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
import net.minecraft.class_1811;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5L
extends 5u {
    private 4j 3;
    private 4X 5;
    private 4X 8;
    private 4e 4;
    private long 1;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final long i;
    private static final Object[] j;
    private static final String[] k;
    private static transient /* synthetic */ String dseDBsQTKp = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5L(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25173))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25174));
        super(l2);
        5L.c("\u00c6", (Object)this, (long)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25175)), (long)l);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @3T
    public void 4(4a a2) {
        block36: {
            5L l;
            long l2;
            long l3;
            block35: {
                CallSite callSite;
                CallSite callSite2;
                long l4;
                block33: {
                    0Z[] zArray;
                    block34: {
                        5L l5;
                        long l6;
                        block32: {
                            Object object;
                            long l7;
                            block30: {
                                long l8;
                                block31: {
                                    5L l9;
                                    long l10;
                                    block28: {
                                        block29: {
                                            block26: {
                                                block27: {
                                                    long l11 = l3 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25176));
                                                    l4 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25177))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25178));
                                                    l7 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25179))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25180));
                                                    l2 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25181))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25182));
                                                    l10 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25183))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25184));
                                                    l8 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25185))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25186));
                                                    l6 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25187))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25188));
                                                    zArray = dev.krypton.1.6();
                                                    try {
                                                        try {
                                                            l9 = this;
                                                            if (zArray == null) break block26;
                                                            if (5L.c("\u00fc", (Object)5L.c("\u00fc", (Object)l9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25189)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25190)), (long)l3) != null) break block27;
                                                        }
                                                        catch (2Q q) {
                                                            throw 5L.a(q);
                                                        }
                                                        return;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5L.a(q);
                                                    }
                                                }
                                                l9 = this;
                                            }
                                            try {
                                                try {
                                                    if (zArray == null) break block28;
                                                    if (5L.c("\u00fc", (Object)5L.c("\u00fc", (Object)l9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25191)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25192)), (long)l3) == null) break block29;
                                                }
                                                catch (2Q q) {
                                                    throw 5L.a(q);
                                                }
                                                return;
                                            }
                                            catch (2Q q) {
                                                throw 5L.a(q);
                                            }
                                        }
                                        l9 = this;
                                    }
                                    try {
                                        if (5L.c("\u00fc", (Object)5L.c("\u00fc", (Object)l9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25193)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25194)), (long)l3) == null) {
                                            return;
                                        }
                                    }
                                    catch (2Q q) {
                                        throw 5L.a(q);
                                    }
                                    CallSite callSite3 = 5L.c("\u00e0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25195)), (long)l3);
                                    try {
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l10;
                                        float f = (float)(callSite3 - 5L.c("\u00fc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25196)), (long)l3)) - 5L.c("\u00c5", (Object)5L.c("\u00fc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25197)), (long)l3), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25198)), (long)l3);
                                        object = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                                        if (zArray == null) break block30;
                                        if (object >= 0) break block31;
                                    }
                                    catch (2Q q) {
                                        throw 5L.a(q);
                                    }
                                    return;
                                }
                                try {
                                    l5 = this;
                                    if (zArray == null) break block32;
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l8;
                                    object = 5L.c("\u00c5", (Object)5L.c("\u00fc", (Object)l5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25199)), (long)l3), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25200)), (long)l3);
                                }
                                catch (2Q q) {
                                    throw 5L.a(q);
                                }
                            }
                            try {
                                Object[] objectArray = new Object[3];
                                objectArray[2] = l7;
                                objectArray[1] = (int)5L.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5L.class, 2789)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25201)) ^ l3));
                                objectArray[0] = 1;
                                if (object < 5L.c("\u00c5", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25202)), (long)l3)) {
                                    return;
                                }
                            }
                            catch (2Q q) {
                                throw 5L.a(q);
                            }
                            l5 = this;
                        }
                        try {
                            try {
                                callSite2 = 5L.c("\u00fc", (Object)l5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25203)), (long)l3);
                                callSite = 5L.c("g", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25204)), (long)l3);
                                if (zArray == null) break block33;
                                Object[] objectArray = new Object[2];
                                objectArray[1] = callSite;
                                objectArray[0] = l4;
                                if (5L.c("\u00c5", (Object)callSite2, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25205)), (long)l3) == false) break block34;
                            }
                            catch (2Q q) {
                                throw 5L.a(q);
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l6;
                            5L.c("\u00c5", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25206)), (long)l3);
                        }
                        catch (2Q q) {
                            throw 5L.a(q);
                        }
                    }
                    try {
                        l = this;
                        if (zArray == null) break block35;
                        callSite2 = 5L.c("\u00fc", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25207)), (long)l3);
                        callSite = 5L.c("g", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25208)), (long)l3);
                    }
                    catch (2Q q) {
                        throw 5L.a(q);
                    }
                }
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = callSite;
                    objectArray[0] = l4;
                    if (5L.c("\u00c5", (Object)callSite2, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25209)), (long)l3) == false) break block36;
                    l = this;
                }
                catch (2Q q) {
                    throw 5L.a(q);
                }
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            5L.c("\u00c5", (Object)l, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25210)), (long)l3);
        }
    }

    private void 2j(Object[] objectArray) {
        5L l;
        long l2;
        block30: {
            Object object;
            block32: {
                block31: {
                    Object object2;
                    0Z[] zArray;
                    block28: {
                        long l3;
                        block29: {
                            block27: {
                                CallSite callSite;
                                block26: {
                                    CallSite callSite2;
                                    block25: {
                                        CallSite callSite3;
                                        CallSite callSite4;
                                        block23: {
                                            block24: {
                                                l2 = (Long)objectArray[0];
                                                l3 = ((l2 = b ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25211))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25212));
                                                callSite4 = 5L.c("\u00c5", (Object)5L.c("\u00c5", (Object)5L.c("\u00fc", (Object)5L.c("\u00fc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25213)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25214)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25215)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25216)), (long)l2);
                                                callSite2 = 5L.c("\u00c5", (Object)5L.c("\u00c5", (Object)5L.c("\u00fc", (Object)5L.c("\u00fc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25217)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25218)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25219)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25220)), (long)l2);
                                                zArray = dev.krypton.1.6();
                                                try {
                                                    try {
                                                        callSite3 = 5L.c("\u00c5", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25221)), (long)l2);
                                                        if (zArray == null) break block23;
                                                        if (5L.c("\u00c5", (Object)callSite3, (Object)5L.c("g", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25222)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25223)), (long)l2) == false) break block24;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5L.a(q);
                                                    }
                                                    return;
                                                }
                                                catch (2Q q) {
                                                    throw 5L.a(q);
                                                }
                                            }
                                            try {
                                                callSite = callSite2;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25224)) < l2 || zArray == null) break block25;
                                                callSite3 = 5L.c("\u00c5", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25225)), (long)l2);
                                            }
                                            catch (2Q q) {
                                                throw 5L.a(q);
                                            }
                                        }
                                        try {
                                            if (5L.c("\u00c5", (Object)callSite3, (Object)5L.c("g", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25226)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25227)), (long)l2) != false) {
                                                return;
                                            }
                                        }
                                        catch (2Q q) {
                                            throw 5L.a(q);
                                        }
                                        callSite = callSite4;
                                    }
                                    try {
                                        try {
                                            if (zArray == null) break block26;
                                            if (callSite instanceof class_1811) break block27;
                                        }
                                        catch (2Q q) {
                                            throw 5L.a(q);
                                        }
                                        callSite = callSite2;
                                    }
                                    catch (2Q q) {
                                        throw 5L.a(q);
                                    }
                                }
                                try {
                                    object2 = callSite instanceof class_1811;
                                    if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25228)) || zArray == null) break block28;
                                    if (!object2) break block29;
                                }
                                catch (2Q q) {
                                    throw 5L.a(q);
                                }
                            }
                            return;
                        }
                        try {
                            l = this;
                            if (zArray == null) break block30;
                            object2 = 5L.c("\u00c5", (Object)5L.c("\u00fc", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25229)), (long)l2), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25230)), (long)l2);
                        }
                        catch (2Q q) {
                            throw 5L.a(q);
                        }
                    }
                    try {
                        try {
                            try {
                                if (!object2) break block31;
                                l = this;
                                if (zArray == null) break block30;
                            }
                            catch (2Q q) {
                                throw 5L.a(q);
                            }
                            object = 5L.c("\u00c5", (Object)5L.c("\u00c5", (Object)5L.c("\u00fc", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25231)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25232)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25233)), (long)l2);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25234)) <= l2) break block32;
                            if (5L.c("\u00e0", (long)object, (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25235)), (long)l2) == true) break block31;
                        }
                        catch (2Q q) {
                            throw 5L.a(q);
                        }
                        return;
                    }
                    catch (2Q q) {
                        throw 5L.a(q);
                    }
                }
                object =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25236);
            }
            5L.c("\u00e0", (Object)5L.c("\u00c5", (Object)5L.c("g", (long)object, (long)l2), (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25237)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25238)), (long)l2);
            l = this;
        }
        5L.c("\u00c6", (Object)l, (long)5L.c("\u00e0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25239)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25240)), (long)l2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 2h(Object[] var1_1) {
        block22: {
            block21: {
                block20: {
                    block18: {
                        block19: {
                            block16: {
                                block17: {
                                    var2_2 = (Long)var1_1[0];
                                    var4_3 = ((var2_2 = 5L.b ^ var2_2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25241))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25242));
                                    var6_4 = dev.krypton.1.6();
                                    try {
                                        try {
                                            v0 = this;
                                            if (var6_4 == null) break block16;
                                            if (5L.c("\u00c5", (Object)5L.c("\u00fc", (Object)5L.c("\u00fc", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25243)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25244)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25245)), (long)var2_2) != 5L.c("g", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25246)), (long)var2_2)) break block17;
                                        }
                                        catch (2Q v1) {
                                            throw 5L.a(v1);
                                        }
                                        return;
                                    }
                                    catch (2Q v2) {
                                        throw 5L.a(v2);
                                    }
                                }
                                v0 = this;
                            }
                            try {
                                try {
                                    v3 = var6_4;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25247)) > var2_2) {
                                        if (v3 == null) break block18;
                                        if (5L.c("\u00c5", (Object)5L.c("\u00fc", (Object)5L.c("\u00fc", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25248)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25249)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25250)), (long)var2_2) == false) break block19;
                                    }
                                    ** GOTO lbl39
                                }
                                catch (2Q v4) {
                                    throw 5L.a(v4);
                                }
                                return;
                            }
                            catch (2Q v5) {
                                throw 5L.a(v5);
                            }
                        }
                        v0 = this;
                    }
                    try {
                        try {
                            v3 = var6_4;
lbl39:
                            // 2 sources

                            if (v3 == null) break block20;
                            if (5L.c("\u00c5", (Object)5L.c("\u00fc", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25251)), (long)var2_2), (long)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25252)), (long)var2_2) == false) break block21;
                        }
                        catch (2Q v6) {
                            throw 5L.a(v6);
                        }
                        v0 = this;
                    }
                    catch (2Q v7) {
                        throw 5L.a(v7);
                    }
                }
                try {
                    v8 /* !! */  = (long)5L.c("\u00c5", (Object)5L.c("\u00c5", (Object)5L.c("\u00fc", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25253)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25254)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25255)), (long)var2_2);
                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25256)) <= var2_2) break block22;
                    if (5L.c("\u00e0", (long)v8 /* !! */ , (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25257)), (long)var2_2) != true) {
                        return;
                    }
                }
                catch (2Q v9) {
                    throw 5L.a(v9);
                }
            }
            v8 /* !! */  =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25258);
        }
        5L.c("\u00e0", (Object)5L.c("\u00c5", (Object)5L.c("g", (long)v8 /* !! */ , (long)var2_2), (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25259)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25260)), (long)var2_2);
    }

    private int 9(Object[] objectArray) {
        int n = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        int n2 = (Integer)objectArray[0];
        l = b ^ l;
        return n2 + (int)(5L.c("\u00e0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25261)), (long)l) * (double)(n - n2 + 1));
    }

    /*
     * Unable to fully structure code
     */
    static {
        block12: {
            block11: {
                block10: {
                    a.init(5L.class, 40);
                    5L.b = dev.krypton.d.a(3235763533417304307L, -2814017904634705172L, MethodHandles.lookup().lookupClass()).a(206165945457325L);
                    5L.j = new Object[77];
                    5L.k = new String[77];
                    5L.b();
                    5L.e = new HashMap<K, V>(13);
                    var5 = 5L.b ^ 11255036498543L;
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
                    var13_3 = new long[6];
                    var10_4 = 0;
                    var11_5 = "\u00a0\u00bf3\u00cd\u00c9l\u00e3\u0097j\u00dd\u00a2\u0086\u00c2(\u00bd\u0083\u00fa\u00d6\u00b0n\u00a3{_\u0080\u00b5*\u0095\u0019\u0000\u00cesn";
                    var12_6 = "\u00a0\u00bf3\u00cd\u00c9l\u00e3\u0097j\u00dd\u00a2\u0086\u00c2(\u00bd\u0083\u00fa\u00d6\u00b0n\u00a3{_\u0080\u00b5*\u0095\u0019\u0000\u00cesn".length();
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
                        var11_5 = "\u00c7\u00a5\u00f5`\u00ba^0\u00d7\u0096\u00cc6*\u00fbP\u00ce&";
                        var12_6 = "\u00c7\u00a5\u00f5`\u00ba^0\u00d7\u0096\u00cc6*\u00fbP\u00ce&".length();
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
            5L.c = var13_3;
            5L.d = new Integer[6];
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
        var2_13 = -364281486384642417L;
        var4_14 = var0_11.doFinal(new byte[]{(byte)(var2_13 >>> 56), (byte)(var2_13 >>> 48), (byte)(var2_13 >>> 40), (byte)(var2_13 >>> 32), (byte)(var2_13 >>> 24), (byte)(var2_13 >>> 16), (byte)(var2_13 >>> 8), (byte)var2_13});
        ** while (true)
        5L.i = ((long)var4_14[0] & 255L) << 56 | ((long)var4_14[1] & 255L) << 48 | ((long)var4_14[2] & 255L) << 40 | ((long)var4_14[3] & 255L) << 32 | ((long)var4_14[4] & 255L) << 24 | ((long)var4_14[5] & 255L) << 16 | ((long)var4_14[6] & 255L) << 8 | (long)var4_14[7] & 255L;
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25262))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5L.class, 2790));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14670)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14671)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14672), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5L.class, 2791))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5L.class, 2792))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5L.class, 2793))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5L.class, 2794));
            5L.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5L.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14673)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14674)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14675)) + methodType.toString(), exception);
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
            case 0 -> 52;
            case 1 -> 1;
            case 2 -> 13;
            case 3 -> 56;
            case 4 -> 27;
            case 5 -> 61;
            case 6 -> 38;
            case 7 -> 35;
            case 8 -> 20;
            case 9 -> 62;
            case 10 -> 48;
            case 11 -> 40;
            case 12 -> 53;
            case 13 -> 12;
            case 14 -> 19;
            case 15 -> 34;
            case 16 -> 31;
            case 17 -> 49;
            case 18 -> 36;
            case 19 -> 50;
            case 20 -> 5;
            case 21 -> 55;
            case 22 -> 26;
            case 23 -> 0;
            case 24 -> 30;
            case 25 -> 47;
            case 26 -> 16;
            case 27 -> 25;
            case 28 -> 37;
            case 29 -> 11;
            case 30 -> 6;
            case 31 -> 9;
            case 32 -> 32;
            case 33 -> 42;
            case 34 -> 17;
            case 35 -> 44;
            case 36 -> 46;
            case 37 -> 8;
            case 38 -> 2;
            case 39 -> 58;
            case 40 -> 10;
            case 41 -> 14;
            case 42 -> 59;
            case 43 -> 45;
            case 44 -> 43;
            case 45 -> 41;
            case 46 -> 4;
            case 47 -> 63;
            case 48 -> 60;
            case 49 -> 57;
            case 50 -> 3;
            case 51 -> 22;
            case 52 -> 54;
            case 53 -> 28;
            case 54 -> 33;
            case 55 -> 23;
            case 56 -> 18;
            case 57 -> 51;
            case 58 -> 7;
            case 59 -> 24;
            case 60 -> 29;
            case 61 -> 21;
            case 62 -> 15;
            default -> 39;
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
        5L.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14676);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14677);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14678);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14679);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14680);
        objectArray[5] = Integer.TYPE;
        5L.k[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14681);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14682);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14683);
        objectArray[8] = Boolean.TYPE;
        5L.k[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14684);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14685);
        objectArray[10] = Long.TYPE;
        5L.k[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14686);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14687);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14688);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14689);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14690);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14691);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14692);
        objectArray[17] = Void.TYPE;
        5L.k[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14693);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14694);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14695);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14696);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14697);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14698);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14699);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14700);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14701);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14702);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14703);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14704);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14705);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14706);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14707);
        objectArray[32] = Float.TYPE;
        5L.k[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14708);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14709);
        objectArray[34] = Double.TYPE;
        5L.k[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14710);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14711);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14712);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14713);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14714);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14715);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14716);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14717);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14718);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14719);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14720);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14721);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14722);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14723);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14724);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14725);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14726);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14727);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14728);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14729);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14730);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14731);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14732);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14733);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14734);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14735);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14736);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14737);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14738);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14739);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14740);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14741);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14742);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14743);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14744);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14745);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14746);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14747);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14748);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14749);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14750);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14751);
        Object[] objectArray2 = objectArray;
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14752);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5L.e(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                5L.j[n] = clazz = Class.forName(k[n]);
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

    private static native Field d(Class var0, String var1, Class var2);

    private static Field g(long l, long l2) {
        int n = 5L.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = 5L.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5L.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5L.c(clazz3, string2, clazz2)) != null) {
                    5L.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5L.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5L.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14753))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5L.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25263), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14754)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 5L.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5L.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5L.e(l, l2);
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
                clazz3 = 5L.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5L.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5L.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5L.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14755))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5L.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25264), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5L.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5L.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14756))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5L.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5L.class, 25265), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14757)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14758));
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
            if (c == '\u00fc' || c == '\u00c6' || c == 'g' || c == '\u00eb') {
                field = 5L.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fc' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'g' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5L.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c5' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00e0' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14759)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14760)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14761)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5L.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14762)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14763)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5L.class, 14764)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5L.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5L.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

