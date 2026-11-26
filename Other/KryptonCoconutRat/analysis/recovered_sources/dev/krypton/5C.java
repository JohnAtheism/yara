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
import dev.krypton.4j;
import dev.krypton.5u;
import dev.krypton.9J;
import dev.krypton.9z;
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
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1792;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5C
extends 5u {
    private 4C 4;
    private 4X 3;
    private 4j 5E;
    private 4X 6;
    private 4j 1;
    private 4X 5;
    private boolean 5d;
    private boolean 8;
    private boolean 9;
    private int 5O;
    private int 2;
    private int 85;
    private int 0;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String GSwiAUpqfc = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5C(int n, long l) {
        long l2 = ((long)n << 32 | l << 32 >>> 32) ^ b;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22474))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22475));
        super(l3);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    /*
     * Could not resolve type clashes
     */
    @3T
    public void 9(4a a2) {
        block88: {
            5C c;
            long l;
            long l2;
            block86: {
                0Z[] zArray;
                long l3;
                long l4;
                block84: {
                    block85: {
                        block76: {
                            block77: {
                                block79: {
                                    CallSite callSite;
                                    CallSite callSite2;
                                    long l5;
                                    block82: {
                                        Object object;
                                        Predicate<class_1792> predicate;
                                        block80: {
                                            block81: {
                                                block78: {
                                                    Predicate<class_1792> predicate2;
                                                    5C c2;
                                                    long l6;
                                                    int n;
                                                    int n2;
                                                    int n3;
                                                    long l7;
                                                    block75: {
                                                        CallSite callSite3;
                                                        block73: {
                                                            block74: {
                                                                5C c3;
                                                                block72: {
                                                                    CallSite callSite4;
                                                                    block71: {
                                                                        block70: {
                                                                            5C c4;
                                                                            long l8;
                                                                            long l9;
                                                                            block68: {
                                                                                block66: {
                                                                                    block67: {
                                                                                        block64: {
                                                                                            block65: {
                                                                                                long l10 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22476));
                                                                                                l7 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22477))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22478));
                                                                                                l9 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22479))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22480));
                                                                                                long l11 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22481))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22482));
                                                                                                n3 = (int)(l11 >>> 32);
                                                                                                n2 = (int)(l11 << 32 >>> 48);
                                                                                                n = (int)(l11 << 48 >>> 48);
                                                                                                l4 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22483))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22484));
                                                                                                l3 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22485))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22486));
                                                                                                l6 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22487))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22488));
                                                                                                l = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22489))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22490));
                                                                                                l5 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22491))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22492));
                                                                                                l8 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22493))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22494));
                                                                                                zArray = 9J.5();
                                                                                                try {
                                                                                                    try {
                                                                                                        c4 = this;
                                                                                                        if (zArray == null) break block64;
                                                                                                        if (5C.c("X", (Object)5C.c("X", (Object)c4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22495)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22496)), (long)l2) == null) break block65;
                                                                                                    }
                                                                                                    catch (2Q q) {
                                                                                                        throw 5C.a(q);
                                                                                                    }
                                                                                                    return;
                                                                                                }
                                                                                                catch (2Q q) {
                                                                                                    throw 5C.a(q);
                                                                                                }
                                                                                            }
                                                                                            c4 = this;
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                if (zArray == null) break block66;
                                                                                                if (5C.c("X", (Object)5C.c("X", (Object)c4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22497)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22498)), (long)l2) != null) break block67;
                                                                                            }
                                                                                            catch (2Q q) {
                                                                                                throw 5C.a(q);
                                                                                            }
                                                                                            return;
                                                                                        }
                                                                                        catch (2Q q) {
                                                                                            throw 5C.a(q);
                                                                                        }
                                                                                    }
                                                                                    c4 = this;
                                                                                }
                                                                                try {
                                                                                    block69: {
                                                                                        try {
                                                                                            try {
                                                                                                if (zArray == null) break block68;
                                                                                                if (5C.c("X", (Object)c4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22499)), (long)l2) <= 0) break block69;
                                                                                            }
                                                                                            catch (2Q q) {
                                                                                                throw 5C.a(q);
                                                                                            }
                                                                                            5C c5 = this;
                                                                                            5C.c("A", (Object)c5, (int)(5C.c("X", (Object)c5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22500)), (long)l2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22501)), (long)l2);
                                                                                            if (zArray != null) break block70;
                                                                                        }
                                                                                        catch (2Q q) {
                                                                                            throw 5C.a(q);
                                                                                        }
                                                                                    }
                                                                                    c4 = this;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 5C.a(q);
                                                                                }
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    Object[] objectArray = new Object[1];
                                                                                    objectArray[0] = l8;
                                                                                    callSite4 = 5C.c("\u00f8", (Object)5C.c("X", (Object)c4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22502)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22503)), (long)l2);
                                                                                    if (zArray == null) break block71;
                                                                                    Object[] objectArray2 = new Object[2];
                                                                                    objectArray2[1] = l9;
                                                                                    objectArray2[0] = (int)callSite4;
                                                                                    if (5C.c("H", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22504)), (long)l2) == false) break block70;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 5C.a(q);
                                                                                }
                                                                                5C.c("A", (Object)this, (boolean)5C.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5C.class, 2492)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22505)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22506)), (long)l2);
                                                                                5C.c("A", (Object)this, (int)5C.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5C.class, 2493)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22507)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22508)), (long)l2);
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 5C.a(q);
                                                                            }
                                                                        }
                                                                        try {
                                                                            c3 = this;
                                                                            if (zArray == null) break block72;
                                                                            callSite4 = 5C.c("X", (Object)c3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22509)), (long)l2);
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 5C.a(q);
                                                                        }
                                                                    }
                                                                    if (callSite4 == false) break block88;
                                                                    c3 = this;
                                                                }
                                                                try {
                                                                    try {
                                                                        callSite3 = 5C.c("X", (Object)c3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22510)), (long)l2);
                                                                        if (zArray == null) break block73;
                                                                        if (callSite3 != -1) break block74;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 5C.a(q);
                                                                    }
                                                                    5C.c("A", (Object)this, (int)5C.c("\u00f8", (Object)5C.c("\u00f8", (Object)5C.c("X", (Object)5C.c("X", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22511)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22512)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22513)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22514)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22515)), (long)l2);
                                                                }
                                                                catch (2Q q) {
                                                                    throw 5C.a(q);
                                                                }
                                                            }
                                                            try {
                                                                c2 = this;
                                                                if (zArray == null) break block75;
                                                                callSite3 = 5C.c("X", (Object)c2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22516)), (long)l2);
                                                            }
                                                            catch (2Q q) {
                                                                throw 5C.a(q);
                                                            }
                                                        }
                                                        try {
                                                            Object[] objectArray = new Object[1];
                                                            objectArray[0] = l5;
                                                            if (callSite3 < 5C.c("\u00f8", (Object)5C.c("X", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22517)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22518)), (long)l2)) {
                                                                5C c6 = this;
                                                                5C.c("A", (Object)c6, (int)(5C.c("X", (Object)c6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22519)), (long)l2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22520)), (long)l2);
                                                                return;
                                                            }
                                                        }
                                                        catch (2Q q) {
                                                            throw 5C.a(q);
                                                        }
                                                        c2 = this;
                                                    }
                                                    CallSite callSite5 = 5C.c("\u00f8", (Object)5C.c("X", (Object)5C.c("X", (Object)c2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22521)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22522)), (long)l2), (Object)5C.c("\u00d1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22523)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22524)), (long)l2);
                                                    try {
                                                        predicate2 = 5C.c("\u00f8", (Object)callSite5, (Object)5C.c("\u00d1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22525)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22526)), (long)l2) != false ? arg_0 -> 9z.3(n3, (short)n2, (char)n, arg_0) : arg_0 -> 5C.2(l6, arg_0);
                                                    }
                                                    catch (2Q q) {
                                                        throw 5C.a(q);
                                                    }
                                                    predicate = predicate2;
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    c = this;
                                                                    if (zArray == null) break block76;
                                                                    if (5C.c("X", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22527)), (long)l2) != false) break block77;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 5C.a(q);
                                                                }
                                                                Object[] objectArray = new Object[2];
                                                                objectArray[1] = l7;
                                                                objectArray[0] = predicate;
                                                                object = 5C.c("H", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22528)), (long)l2);
                                                                if (zArray == null) break block78;
                                                            }
                                                            catch (2Q q) {
                                                                throw 5C.a(q);
                                                            }
                                                            if (object != false) break block79;
                                                        }
                                                        catch (2Q q) {
                                                            throw 5C.a(q);
                                                        }
                                                        object = 5C.c("\u00f8", (Object)5C.c("X", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22529)), (long)l2), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22530)), (long)l2);
                                                    }
                                                    catch (2Q q) {
                                                        throw 5C.a(q);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (zArray == null) break block80;
                                                        if (object != false) break block81;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5C.a(q);
                                                    }
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l;
                                                    5C.c("\u00f8", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22531)), (long)l2);
                                                    return;
                                                }
                                                catch (2Q q) {
                                                    throw 5C.a(q);
                                                }
                                            }
                                            object = -1;
                                        }
                                        callSite2 = object;
                                        for (reference var27_18 = 5C.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5C.class, 2494)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22532)) ^ l2)); var27_18 < 5C.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5C.class, 2495)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22533)) ^ l2)); ++var27_18) {
                                            reference v41;
                                            block83: {
                                                try {
                                                    try {
                                                        callSite = 5C.c("\u00f8", predicate, (Object)5C.c("\u00f8", (Object)5C.c("\u00f8", (Object)5C.c("\u00f8", (Object)5C.c("X", (Object)5C.c("X", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22534)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22535)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22536)), (long)l2), (int)var27_18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22537)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22538)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22539)), (long)l2);
                                                        if (zArray == null) break block82;
                                                        if (zArray == null) break block83;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5C.a(q);
                                                    }
                                                    if (callSite == false) continue;
                                                }
                                                catch (2Q q) {
                                                    throw 5C.a(q);
                                                }
                                                v41 = var27_18;
                                            }
                                            callSite2 = v41;
                                            try {
                                                if (zArray != null) break;
                                                if (zArray != null) continue;
                                                break;
                                            }
                                            catch (2Q q) {
                                                throw 5C.a(q);
                                            }
                                        }
                                        callSite = callSite2;
                                    }
                                    try {
                                        if (callSite == -1) {
                                            Object[] objectArray = new Object[1];
                                            objectArray[0] = l;
                                            5C.c("\u00f8", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22540)), (long)l2);
                                            return;
                                        }
                                    }
                                    catch (2Q q) {
                                        throw 5C.a(q);
                                    }
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l5;
                                    5C.c("\u00f8", (Object)5C.c("X", (Object)5C.c("X", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22541)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22542)), (long)l2), (int)5C.c("X", (Object)5C.c("X", (Object)5C.c("X", (Object)5C.c("X", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22543)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22544)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22545)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22546)), (long)l2), (int)callSite2, (int)(5C.c("\u00f8", (Object)5C.c("X", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22547)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22548)), (long)l2) - true), (Object)5C.c("\u00d1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22549)), (long)l2), (Object)5C.c("X", (Object)5C.c("X", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22550)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22551)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22552)), (long)l2);
                                    5C.c("A", (Object)this, (int)5C.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5C.class, 2496)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22553)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22554)), (long)l2);
                                    return;
                                }
                                5C.c("A", (Object)this, (boolean)5C.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5C.class, 2497)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22555)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22556)), (long)l2);
                            }
                            c = this;
                        }
                        try {
                            try {
                                if (zArray == null) break block84;
                                if (5C.c("X", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22557)), (long)l2) != false) break block85;
                            }
                            catch (2Q q) {
                                throw 5C.a(q);
                            }
                            5C.c("\u00f8", (Object)5C.c("X", (Object)5C.c("X", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22558)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22559)), (long)l2), (Object)5C.c("X", (Object)5C.c("X", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22560)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22561)), (long)l2), (Object)5C.c("\u00d1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22562)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22563)), (long)l2);
                            5C.c("\u00f8", (Object)5C.c("X", (Object)5C.c("X", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22564)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22565)), (long)l2), (Object)5C.c("\u00d1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22566)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22567)), (long)l2);
                            5C.c("A", (Object)this, (boolean)5C.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5C.class, 2498)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22568)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22569)), (long)l2);
                        }
                        catch (2Q q) {
                            throw 5C.a(q);
                        }
                    }
                    c = this;
                }
                try {
                    block87: {
                        try {
                            try {
                                if (zArray == null) break block86;
                                if (5C.c("\u00f8", (Object)5C.c("X", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22570)), (long)l2), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22571)), (long)l2) == false) break block87;
                            }
                            catch (2Q q) {
                                throw 5C.a(q);
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l3;
                            5C.c("\u00f8", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22572)), (long)l2);
                            if (zArray != null) break block88;
                        }
                        catch (2Q q) {
                            throw 5C.a(q);
                        }
                    }
                    c = this;
                }
                catch (2Q q) {
                    throw 5C.a(q);
                }
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            5C.c("\u00f8", (Object)c, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22573)), (long)l2);
        }
    }

    private void 6o(Object[] objectArray) {
        5C c;
        long l;
        long l2;
        block4: {
            5C c2;
            long l3;
            long l4;
            long l5;
            block5: {
                block6: {
                    l2 = (Long)objectArray[0];
                    long l6 = l2 = b ^ l2;
                    l5 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22574))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22575));
                    l = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22576))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22577));
                    long l7 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22578))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22579));
                    0Z[] zArray = 9J.5();
                    try {
                        try {
                            c = this;
                            if (zArray == null) break block4;
                            l4 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22580);
                            l3 = l2;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22581)) < l2) break block5;
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l7;
                            if (5C.c("X", (Object)c, (long)l4, (long)l3) >= 5C.c("\u00f8", (Object)5C.c("X", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22582)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22583)), (long)l2)) break block6;
                        }
                        catch (2Q q) {
                            throw 5C.a(q);
                        }
                        5C c3 = this;
                        5C.c("A", (Object)c3, (int)(5C.c("X", (Object)c3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22584)), (long)l2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22585)), (long)l2);
                        return;
                    }
                    catch (2Q q) {
                        throw 5C.a(q);
                    }
                }
                c2 = this;
                l4 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22586);
                l3 = l2;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = (int)5C.c("X", (Object)c2, (long)l4, (long)l3);
            objectArray3[0] = l5;
            5C.c("H", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22587)), (long)l2);
            c = this;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        5C.c("\u00f8", (Object)c, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22588)), (long)l2);
    }

    private void 6x(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        5C.c("A", (Object)this, (int)5C.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5C.class, 2499)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22589)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22590)), (long)l);
        5C.c("A", (Object)this, (int)5C.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5C.class, 2500)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22591)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22592)), (long)l);
        5C.c("A", (Object)this, (int)5C.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5C.class, 2501)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22593)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22594)), (long)l);
        5C.c("A", (Object)this, (boolean)5C.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5C.class, 2502)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22595)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22596)), (long)l);
        5C.c("A", (Object)this, (boolean)5C.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5C.class, 2503)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22597)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22598)), (long)l);
        5C.c("A", (Object)this, (boolean)5C.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5C.class, 2504)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22599)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22600)), (long)l);
    }

    private static boolean 2(long l, class_1792 class_17922) {
        l = b ^ l;
        return (boolean)5C.c("\u00f8", (Object)class_17922, (Object)5C.c("\u00d1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22601)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22602)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(5C.class, 189);
                5C.b = dev.krypton.d.a(-2127067143416885411L, 7127732159413890644L, MethodHandles.lookup().lookupClass()).a(70082433560051L);
                5C.i = new Object[87];
                5C.j = new String[87];
                5C.b();
                5C.e = new HashMap<K, V>(13);
                var0 = 5C.b ^ 85956601468371L;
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
                var8_3 = new long[17];
                var5_4 = 0;
                var6_5 = "\u001c\u00ae\u00f0\u0099\u00ac\u00d5\u00c2Y?\u0097\u0093L\u00fe\u00d9\u00dc\u00d9\u009c\u00e4\b\u0086\u001an\u0099\u00b8\u0099UV\u00ff\u00cf\u00a9\u00f7b\u008f(\u0016;\u00f93j\u00a3@\f\u008e\u00f7\u008e\u007f\u0084[^\u00e3\u00ea\u000b|x\u00ef\u00baU\u00c5\u00aeJ\u000bz\u0092\u00d6\u00d5\u00dc\u00fa\u00c7Xsfe\u008e\u0090\u008e\u00e6\u001b\u00b7\u00e2Sc\u00f1\u0018g\u00a6\u00cf\u0006\u00c9\u0010\u00bc\u00a8\u00b6\u009f\u0006*\u00e6\u00be\u001c\u00fff\u0005x\u00a6\u0093OtJ\u00a2;\u00c5\u00b5\u008a!\u00ccS?\u00e8\u0002\u00f6\u008a";
                var7_6 = "\u001c\u00ae\u00f0\u0099\u00ac\u00d5\u00c2Y?\u0097\u0093L\u00fe\u00d9\u00dc\u00d9\u009c\u00e4\b\u0086\u001an\u0099\u00b8\u0099UV\u00ff\u00cf\u00a9\u00f7b\u008f(\u0016;\u00f93j\u00a3@\f\u008e\u00f7\u008e\u007f\u0084[^\u00e3\u00ea\u000b|x\u00ef\u00baU\u00c5\u00aeJ\u000bz\u0092\u00d6\u00d5\u00dc\u00fa\u00c7Xsfe\u008e\u0090\u008e\u00e6\u001b\u00b7\u00e2Sc\u00f1\u0018g\u00a6\u00cf\u0006\u00c9\u0010\u00bc\u00a8\u00b6\u009f\u0006*\u00e6\u00be\u001c\u00fff\u0005x\u00a6\u0093OtJ\u00a2;\u00c5\u00b5\u008a!\u00ccS?\u00e8\u0002\u00f6\u008a".length();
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
                    var6_5 = "\u00fa\u00e6\u00ac\u0091;7#\t.\u00f4\u0002\u00e0\u00ac.o8";
                    var7_6 = "\u00fa\u00e6\u00ac\u0091;7#\t.\u00f4\u0002\u00e0\u00ac.o8".length();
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
        5C.c = var8_3;
        5C.d = new Integer[17];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22603))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5C.class, 2505));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13326)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13327)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13328), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5C.class, 2506))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5C.class, 2507))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5C.class, 2508))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5C.class, 2509));
            5C.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5C.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13329)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13330)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13331)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static native int e(long var0, long var2);

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13332);
        objectArray[1] = Integer.TYPE;
        5C.j[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13333);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13334);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13335);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13336);
        objectArray[5] = Void.TYPE;
        5C.j[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13337);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13338);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13339);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13340);
        objectArray[9] = Boolean.TYPE;
        5C.j[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13341);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13342);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13343);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13344);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13345);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13346);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13347);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13348);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13349);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13350);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13351);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13352);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13353);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13354);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13355);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13356);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13357);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13358);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13359);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13360);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13361);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13362);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13363);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13364);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13365);
        objectArray[34] = Long.TYPE;
        5C.j[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13366);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13367);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13368);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13369);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13370);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13371);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13372);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13373);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13374);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13375);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13376);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13377);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13378);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13379);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13380);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13381);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13382);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13383);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13384);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13385);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13386);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13387);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13388);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13389);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13390);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13391);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13392);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13393);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13394);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13395);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13396);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13397);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13398);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13399);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13400);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13401);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13402);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13403);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13404);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13405);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13406);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13407);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13408);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13409);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13410);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13411);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13412);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13413);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13414);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13415);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13416);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13417);
        Object[] objectArray2 = objectArray;
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13418);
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
        Field field = 5C.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5C.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5C.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 5C.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5C.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5C.c(clazz3, string2, clazz2)) != null) {
                    5C.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5C.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5C.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13419))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5C.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22604), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13420)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5C.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5C.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5C.e(l, l2);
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
                clazz3 = 5C.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5C.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5C.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5C.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13421))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5C.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22605), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5C.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5C.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13422))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5C.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5C.class, 22606), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13423)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13424));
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
            if (c == 'X' || c == 'A' || c == '\u00d1' || c == '\u00d4') {
                field = 5C.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'X' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'A' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5C.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f8' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'H' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13425)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13426)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13427)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5C.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13428)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13429)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5C.class, 13430)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5C.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5C.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

