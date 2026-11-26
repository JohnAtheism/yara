/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0X;
import dev.krypton.1E;
import dev.krypton.2K;
import dev.krypton.2l;
import dev.krypton.3T;
import dev.krypton.4X;
import dev.krypton.4a;
import dev.krypton.4j;
import dev.krypton.5u;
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
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1501;
import net.minecraft.class_1604;
import net.minecraft.class_1641;
import net.minecraft.class_1646;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2393;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_3989;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5k
extends 5u {
    private 4j 9;
    private 4j 1T;
    private 4j 1x;
    private 4j 5;
    private 4j 1i;
    private 4j 12;
    private 4j 1;
    private 4j 1v;
    private 4j 4;
    private 4X 10;
    private 4j 1Q;
    private 4X 8;
    private 4X 2;
    private 4X 1t;
    private final Map 1q;
    private final Set 1N;
    private final Set 0;
    private final Set 3;
    private final ExecutorService 6;
    private int 85;
    private static final long b;
    private static final String c;
    private static final long[] d;
    private static final Integer[] e;
    private static final Map i;
    private static final long j;
    private static final Object[] k;
    private static final String[] o;
    private static transient /* synthetic */ String CCuuPZmVTg = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5k(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30468))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30469));
        super(l2);
        this.1q = new ConcurrentHashMap();
        this.1N = 5k.c("\u00d6", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30470)), (long)l);
        this.0 = 5k.c("\u00d6", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30471)), (long)l);
        this.3 = 5k.c("\u00d6", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30472)), (long)l);
        this.6 = 5k.c("\u00d6", (int)2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30473)), (long)l);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @Override
    public native void 3();

    @3T
    public void 7(1E e) {
        long l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30474));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30475))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30476));
        try {
            if (5k.c("G", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30477)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30478)), (long)l) == null) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw 5k.a(matchException);
        }
        CallSite callSite = 5k.c("\u00e8", (Object)5k.c("G", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30479)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30480)), (long)l);
        CallSite callSite2 = 5k.c("\u00e8", (Object)5k.c("G", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30481)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30482)), (long)l);
        5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30483)), (long)l), (Object)new class_1923((int)callSite, (int)callSite2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30484)), (long)l);
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = 5k.c("\u00e8", (Object)5k.c("G", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30485)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30486)), (long)l), (int)callSite, (int)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30487)), (long)l);
        5k.c("\u00e8", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30488)), (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @3T
    public void 7(4a a2) {
        Object object;
        5k k;
        String[] stringArray;
        long l;
        long l2;
        long l3;
        long l4;
        block16: {
            block17: {
                5k k2;
                block14: {
                    block15: {
                        block13: {
                            long l5 = l4 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30489));
                            l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30490))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30491));
                            l2 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30492))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30493));
                            l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30494))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30495));
                            stringArray = 7e.3();
                            try {
                                try {
                                    k2 = this;
                                    if (stringArray != null) break block13;
                                    if (5k.c("G", (Object)5k.c("G", (Object)k2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30496)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30497)), (long)l4) == null) return;
                                }
                                catch (MatchException matchException) {
                                    throw 5k.a(matchException);
                                }
                                k2 = this;
                            }
                            catch (MatchException matchException) {
                                throw 5k.a(matchException);
                            }
                        }
                        try {
                            try {
                                if (stringArray != null) break block14;
                                if (5k.c("G", (Object)5k.c("G", (Object)k2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30498)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30499)), (long)l4) != null) break block15;
                                return;
                            }
                            catch (MatchException matchException) {
                                throw 5k.a(matchException);
                            }
                        }
                        catch (MatchException matchException) {
                            throw 5k.a(matchException);
                        }
                    }
                    k2 = this;
                }
                try {
                    try {
                        k = k2;
                        object = 5k.c("G", (Object)k2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30500)), (long)l4);
                        if (stringArray != null) break block16;
                        reference v8 = object + true;
                        5k.c("$", (Object)k, (int)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30501)), (long)l4);
                        if (v8 >= 5k.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5k.class, 3465)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30502)) ^ l4))) break block17;
                        return;
                    }
                    catch (MatchException matchException) {
                        throw 5k.a(matchException);
                    }
                }
                catch (MatchException matchException) {
                    throw 5k.a(matchException);
                }
            }
            k = this;
            object = false;
        }
        5k.c("$", (Object)k, (int)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30503)), (long)l4);
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        5k.c("\u00e8", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30504)), (long)l4);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        CallSite callSite = 5k.c("\u00e8", (Object)5k.c("\u00d6", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30505)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30506)), (long)l4);
        while (5k.c("\u00e8", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30507)), (long)l4) != false) {
            class_2818 class_28182 = (class_2818)5k.c("\u00e8", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30508)), (long)l4);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = class_28182;
            5k.c("\u00e8", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30509)), (long)l4);
            if (stringArray == null) continue;
        }
    }

    private void 3p(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30510))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30511));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30512))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30513));
        5k.c("\u00e8", (Object)5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30514)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30515)), (long)l), arg_0 -> this.9(l4, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30516)), (long)l);
        5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30517)), (long)l), arg_0 -> this.9(l3, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30518)), (long)l);
        5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30519)), (long)l), arg_0 -> this.9(l3, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30520)), (long)l);
    }

    private void 5G(Object[] objectArray) {
        5k k;
        int n;
        int n2;
        int n3;
        class_2818 class_28182;
        long l;
        block14: {
            block15: {
                CallSite callSite;
                String[] stringArray;
                block12: {
                    block13: {
                        class_2818 class_28183;
                        long l2;
                        block10: {
                            block11: {
                                l = (Long)objectArray[1];
                                class_28182 = (class_2818)objectArray[0];
                                long l3 = l = b ^ l;
                                l2 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30521))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30522));
                                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30523))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30524));
                                n3 = (int)(l4 >>> 32);
                                n2 = (int)(l4 << 32 >>> 48);
                                n = (int)(l4 << 48 >>> 48);
                                stringArray = 7e.3();
                                try {
                                    class_28183 = class_28182;
                                    if (stringArray != null) break block10;
                                    if (class_28183 != null) break block11;
                                }
                                catch (MatchException matchException) {
                                    throw 5k.a(matchException);
                                }
                                return;
                            }
                            class_28183 = class_28182;
                        }
                        callSite = 5k.c("\u00e8", (Object)class_28183, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30525)), (long)l);
                        try {
                            try {
                                k = this;
                                if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30526)) || stringArray != null) break block12;
                                Object[] objectArray2 = new Object[4];
                                objectArray2[3] = (int)5k.c("G", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30529)), (long)l);
                                objectArray2[2] = (int)5k.c("G", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30528)), (long)l);
                                objectArray2[1] = l2;
                                objectArray2[0] = 5k.c("G", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30527)), (long)l);
                                if (5k.c("\u00d6", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30530)), (long)l) != false) break block13;
                            }
                            catch (MatchException matchException) {
                                throw 5k.a(matchException);
                            }
                            return;
                        }
                        catch (MatchException matchException) {
                            throw 5k.a(matchException);
                        }
                    }
                    k = this;
                }
                try {
                    try {
                        if (stringArray != null) break block14;
                        if (5k.c("\u00e8", (Object)5k.c("G", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30531)), (long)l), (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30532)), (long)l) != false) break block15;
                    }
                    catch (MatchException matchException) {
                        throw 5k.a(matchException);
                    }
                    return;
                }
                catch (MatchException matchException) {
                    throw 5k.a(matchException);
                }
            }
            k = this;
        }
        5k.c("\u00e8", (Object)5k.c("G", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30533)), (long)l), () -> this.5L(n3, class_28182, n2, (short)n), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30534)), (long)l);
    }

    @3T
    public void 5(2K k) {
        block51: {
            Object object;
            CallSite callSite;
            long l;
            block52: {
                CallSite callSite2;
                String[] stringArray;
                long l2;
                long l3;
                block49: {
                    block50: {
                        CallSite callSite3;
                        CallSite callSite4;
                        long l4;
                        block48: {
                            CallSite callSite5;
                            block46: {
                                block47: {
                                    5k k2;
                                    long l5;
                                    block43: {
                                        block44: {
                                            block45: {
                                                long l6 = l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30535));
                                                long l7 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30536))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30537));
                                                l3 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30538))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30539));
                                                l2 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30540))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30541));
                                                l5 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30542))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30543));
                                                l4 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30544))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30545));
                                                stringArray = 7e.3();
                                                try {
                                                    if (5k.c("G", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30546)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30547)), (long)l) == null) {
                                                        return;
                                                    }
                                                }
                                                catch (MatchException matchException) {
                                                    throw 5k.a(matchException);
                                                }
                                                callSite = 5k.c("\u00e8", (Object)5k.c("G", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30548)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30549)), (long)l);
                                                try {
                                                    Object[] objectArray = new Object[3];
                                                    objectArray[2] = callSite;
                                                    objectArray[1] = 5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30550)), (long)l);
                                                    objectArray[0] = l7;
                                                    if (5k.c("\u00d6", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30551)), (long)l) == false) {
                                                        return;
                                                    }
                                                }
                                                catch (MatchException matchException) {
                                                    throw 5k.a(matchException);
                                                }
                                                callSite4 = 5k.c("G", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30552)), (long)l);
                                                callSite2 = 5k.c("\u00e8", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30553)), (long)l);
                                                try {
                                                    CallSite callSite6;
                                                    try {
                                                        try {
                                                            try {
                                                                k2 = this;
                                                                if (stringArray != null) break block43;
                                                                if (5k.c("\u00e8", (Object)5k.c("G", (Object)k2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30554)), (long)l), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30555)), (long)l) == false) break block44;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw 5k.a(matchException);
                                                            }
                                                            callSite6 = callSite2;
                                                            if (stringArray != null) break block45;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw 5k.a(matchException);
                                                        }
                                                        if (callSite6 != 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30556)), (long)l)) break block44;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw 5k.a(matchException);
                                                    }
                                                    callSite6 = 5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30557)), (long)l), (Object)callSite, (Object)5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30558)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30559)), (long)l);
                                                }
                                                catch (MatchException matchException) {
                                                    throw 5k.a(matchException);
                                                }
                                            }
                                            return;
                                        }
                                        k2 = this;
                                    }
                                    try {
                                        try {
                                            try {
                                                callSite5 = 5k.c("G", (Object)k2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30560)), (long)l);
                                                if (stringArray != null) break block46;
                                                if (5k.c("\u00e8", (Object)callSite5, (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30561)), (long)l) == false) break block47;
                                            }
                                            catch (MatchException matchException) {
                                                throw 5k.a(matchException);
                                            }
                                            if (callSite2 != 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30562)), (long)l)) break block47;
                                        }
                                        catch (MatchException matchException) {
                                            throw 5k.a(matchException);
                                        }
                                        callSite3 = 5k.c("\u00e8", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30563)), (long)l);
                                        if (stringArray != null) break block48;
                                    }
                                    catch (MatchException matchException) {
                                        throw 5k.a(matchException);
                                    }
                                    CallSite callSite7 = callSite3;
                                    try {
                                        try {
                                            try {
                                                Object[] objectArray = new Object[1];
                                                objectArray[0] = l5;
                                                if (callSite7 < 5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30564)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30565)), (long)l)) break block47;
                                                callSite3 = callSite7;
                                                if (stringArray != null) break block48;
                                            }
                                            catch (MatchException matchException) {
                                                throw 5k.a(matchException);
                                            }
                                            Object[] objectArray = new Object[1];
                                            objectArray[0] = l5;
                                            if (callSite3 > 5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30566)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30567)), (long)l)) break block47;
                                        }
                                        catch (MatchException matchException) {
                                            throw 5k.a(matchException);
                                        }
                                        5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30568)), (long)l), (Object)callSite, (Object)5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30569)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30570)), (long)l);
                                        return;
                                    }
                                    catch (MatchException matchException) {
                                        throw 5k.a(matchException);
                                    }
                                }
                                try {
                                    object = this;
                                    if (stringArray != null) break block49;
                                    callSite5 = 5k.c("G", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30571)), (long)l);
                                }
                                catch (MatchException matchException) {
                                    throw 5k.a(matchException);
                                }
                            }
                            callSite3 = 5k.c("\u00e8", (Object)callSite5, (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30572)), (long)l);
                        }
                        try {
                            try {
                                try {
                                    if (callSite3 == false) break block50;
                                    object = this;
                                    if (stringArray == null) {
                                    }
                                    break block49;
                                }
                                catch (MatchException matchException) {
                                    throw 5k.a(matchException);
                                }
                                Object[] objectArray = new Object[3];
                                objectArray[2] = (int)5k.c("\u00e8", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30573)), (long)l);
                                objectArray[1] = l4;
                                objectArray[0] = callSite4;
                                if (5k.c("\u00e8", (Object)object, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30574)), (long)l) == false) break block50;
                            }
                            catch (MatchException matchException) {
                                throw 5k.a(matchException);
                            }
                            5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30575)), (long)l), (Object)callSite, (Object)5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30576)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30577)), (long)l);
                            return;
                        }
                        catch (MatchException matchException) {
                            throw 5k.a(matchException);
                        }
                    }
                    object = this;
                }
                try {
                    try {
                        try {
                            try {
                                if (stringArray != null) break block51;
                                if (5k.c("\u00e8", (Object)5k.c("G", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30578)), (long)l), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30579)), (long)l) == false) break block52;
                            }
                            catch (MatchException matchException) {
                                throw 5k.a(matchException);
                            }
                            object = this;
                            if (stringArray != null) break block51;
                        }
                        catch (MatchException matchException) {
                            throw 5k.a(matchException);
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l2;
                        objectArray[0] = callSite2;
                        if (5k.c("\u00e8", (Object)object, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30580)), (long)l) == false) break block52;
                    }
                    catch (MatchException matchException) {
                        throw 5k.a(matchException);
                    }
                    5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30581)), (long)l), (Object)callSite, (Object)5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30582)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30583)), (long)l);
                    return;
                }
                catch (MatchException matchException) {
                    throw 5k.a(matchException);
                }
            }
            object = 5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30584)), (long)l), (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30585)), (long)l);
        }
    }

    @3T
    public void 3(71 var1_1) {
        long l;
        long l2 = l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30586));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30587))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30588));
        int n = (int)(l3 >>> 48);
        int n2 = (int)(l3 << 16 >>> 32);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30589))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30590));
        Object[] objectArray = new Object[2];
        objectArray[1] = var1_1;
        objectArray[0] = l4;
        5k.c("\u00e8", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30591)), (long)l);
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = (int)((short)n3);
        objectArray2[2] = n2;
        objectArray2[1] = var1_1;
        objectArray2[0] = (int)((short)n);
        5k.c("\u00e8", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30592)), (long)l);
    }

    private void 5s(Object[] objectArray) {
        long l = (Long)objectArray[2];
        int n = (Integer)objectArray[0];
        class_2818 class_28182 = (class_2818)objectArray[1];
        long l2 = ((long)n << 48 | l << 16 >>> 16) ^ b;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30593))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30594));
        String[] stringArray = 7e.3();
        try {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l3;
            objectArray2[0] = class_28182;
            5k.c("\u00e8", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30595)), (long)l2);
        }
        catch (Throwable throwable) {
            CallSite callSite;
            CallSite callSite2;
            CallSite callSite3;
            block10: {
                block9: {
                    class_2818 class_28183;
                    block8: {
                        try {
                            callSite3 = 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30596)), (long)l2);
                            callSite2 = 5k.c("\u00e8", (Object)new StringBuilder(), (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30597)), (long)l2);
                            class_28183 = class_28182;
                            if (stringArray != null) break block8;
                            if (class_28183 == null) break block9;
                        }
                        catch (Throwable throwable2) {
                            throw 5k.a(throwable2);
                        }
                        class_28183 = class_28182;
                    }
                    callSite = 5k.c("\u00e8", (Object)class_28183, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30598)), (long)l2);
                    break block10;
                }
                callSite = null;
            }
            try {
                5k.c("\u00e8", (Object)callSite3, (Object)5k.c("\u00e8", (Object)5k.c("\u00e8", (Object)callSite2, (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30599)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30600)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30601)), (long)l2);
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30602)) > l) {
                    5k.c("\u00e8", (Object)throwable, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30603)), (long)l2);
                    if (class_28182 != null) {
                        5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30604)), (long)l2), (Object)5k.c("\u00e8", (Object)class_28182, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30605)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30606)), (long)l2);
                    }
                }
            }
            catch (Throwable throwable3) {
                throw 5k.a(throwable3);
            }
        }
    }

    private void 5r(Object[] objectArray) {
        block115: {
            Object object;
            5k k;
            CallSite callSite;
            long l;
            block113: {
                int n;
                String[] stringArray;
                long l2;
                long l3;
                block92: {
                    HashMap hashMap;
                    block112: {
                        long l4;
                        long l5;
                        long l6;
                        long l7;
                        class_2818 class_28182;
                        block91: {
                            5k k2;
                            block90: {
                                long l8;
                                block89: {
                                    l = (Long)objectArray[1];
                                    class_28182 = (class_2818)objectArray[0];
                                    long l9 = l = b ^ l;
                                    l7 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30607))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30608));
                                    l8 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30609))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30610));
                                    l3 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30611))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30612));
                                    l2 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30613))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30614));
                                    l6 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30615))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30616));
                                    l5 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30617))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30618));
                                    l4 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30619))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30620));
                                    stringArray = 7e.3();
                                    try {
                                        try {
                                            if (5k.c("G", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30621)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30622)), (long)l) != null && class_28182 != null) break block89;
                                        }
                                        catch (MatchException matchException) {
                                            throw 5k.a(matchException);
                                        }
                                        return;
                                    }
                                    catch (MatchException matchException) {
                                        throw 5k.a(matchException);
                                    }
                                }
                                try {
                                    try {
                                        k2 = this;
                                        if (stringArray != null) break block90;
                                        Object[] objectArray2 = new Object[4];
                                        objectArray2[3] = (int)5k.c("G", (Object)5k.c("\u00e8", (Object)class_28182, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30626)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30627)), (long)l);
                                        objectArray2[2] = (int)5k.c("G", (Object)5k.c("\u00e8", (Object)class_28182, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30624)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30625)), (long)l);
                                        objectArray2[1] = l8;
                                        objectArray2[0] = 5k.c("G", (Object)k2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30623)), (long)l);
                                        if (5k.c("\u00d6", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30628)), (long)l) != false) break block91;
                                    }
                                    catch (MatchException matchException) {
                                        throw 5k.a(matchException);
                                    }
                                    k2 = this;
                                }
                                catch (MatchException matchException) {
                                    throw 5k.a(matchException);
                                }
                            }
                            5k.c("\u00e8", (Object)5k.c("G", (Object)k2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30629)), (long)l), (Object)5k.c("\u00e8", (Object)class_28182, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30630)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30631)), (long)l);
                            return;
                        }
                        CallSite callSite2 = 5k.c("\u00e8", (Object)class_28182, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30632)), (long)l);
                        CallSite callSite3 = 5k.c("\u00e8", (Object)class_28182, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30633)), (long)l);
                        CallSite callSite4 = 5k.c("\u00e8", (Object)5k.c("\u00e8", (Object)class_28182, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30634)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30635)), (long)l);
                        CallSite callSite5 = 5k.c("\u00e8", (Object)5k.c("\u00e8", (Object)class_28182, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30636)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30637)), (long)l);
                        callSite = 5k.c("\u00e8", (Object)class_28182, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30638)), (long)l);
                        hashMap = new HashMap();
                        n = 0;
                        int n2 = 0;
                        block72: while (true) {
                            int n3 = n2;
                            block73: while (n3 < ((CallSite)callSite2).length) {
                                String[] stringArray2;
                                block93: {
                                    block111: {
                                        block94: {
                                            reference v11;
                                            CallSite callSite6;
                                            block95: {
                                                block96: {
                                                    callSite6 = callSite2[n2];
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    stringArray2 = stringArray;
                                                                    if (l < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30639))) {
                                                                        if (stringArray2 != null) break block92;
                                                                        stringArray2 = stringArray;
                                                                    }
                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30640)) < l) continue block72;
                                                                    if (stringArray2 != null) break block93;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw 5k.a(matchException);
                                                                }
                                                                if (callSite6 == null) break block94;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw 5k.a(matchException);
                                                            }
                                                            v11 = 5k.c("\u00e8", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30641)), (long)l);
                                                            if (stringArray != null) break block95;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw 5k.a(matchException);
                                                        }
                                                        if (v11 == false) break block96;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw 5k.a(matchException);
                                                    }
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30642)) >= l) break block94;
                                                }
                                                v11 = callSite3 + n2 << 4;
                                            }
                                            reference var29_22 = v11;
                                            int n4 = 0;
                                            block74: while (true) {
                                                int n5 = n4;
                                                block75: while (n5 < 5k.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5k.class, 3466)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30643)) ^ l))) {
                                                    n3 = 0;
                                                    if (stringArray != null) continue block73;
                                                    int n6 = n3;
                                                    while (n6 < 5k.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5k.class, 3467)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30644)) ^ l))) {
                                                        String[] stringArray3;
                                                        block97: {
                                                            block98: {
                                                                n5 = 0;
                                                                if (stringArray != null) continue block75;
                                                                for (int i = v922283; i < 5k.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5k.class, 3468)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30645)) ^ l)); ++i) {
                                                                    Object object2;
                                                                    block110: {
                                                                        CallSite callSite7;
                                                                        block109: {
                                                                            CallSite callSite8;
                                                                            CallSite callSite9;
                                                                            block106: {
                                                                                5k k3;
                                                                                block108: {
                                                                                    block107: {
                                                                                        5k k4;
                                                                                        class_2338 class_23382;
                                                                                        block104: {
                                                                                            block105: {
                                                                                                CallSite callSite10;
                                                                                                block103: {
                                                                                                    CallSite callSite11;
                                                                                                    block101: {
                                                                                                        block102: {
                                                                                                            block99: {
                                                                                                                block100: {
                                                                                                                    callSite7 = 5k.c("\u00e8", (Object)callSite6, (int)n4, (int)i, (int)n6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30646)), (long)l);
                                                                                                                    stringArray3 = stringArray;
                                                                                                                    if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30647))) break block97;
                                                                                                                    if (stringArray3 != null) break block98;
                                                                                                                    callSite9 = 5k.c("\u00e8", (Object)callSite7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30648)), (long)l);
                                                                                                                    class_23382 = new class_2338((int)(callSite4 + n4), (int)(var29_22 + i), (int)(callSite5 + n6));
                                                                                                                    try {
                                                                                                                        CallSite callSite12;
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    callSite11 = 5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30649)), (long)l);
                                                                                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30650)) <= l || stringArray != null) break block99;
                                                                                                                                    if (5k.c("\u00e8", (Object)callSite11, (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30651)), (long)l) == false) break block100;
                                                                                                                                }
                                                                                                                                catch (MatchException matchException) {
                                                                                                                                    throw 5k.a(matchException);
                                                                                                                                }
                                                                                                                                callSite12 = callSite9;
                                                                                                                                if (stringArray != null) break block100;
                                                                                                                            }
                                                                                                                            catch (MatchException matchException) {
                                                                                                                                throw 5k.a(matchException);
                                                                                                                            }
                                                                                                                            if (callSite12 != 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30652)), (long)l)) break block100;
                                                                                                                        }
                                                                                                                        catch (MatchException matchException) {
                                                                                                                            throw 5k.a(matchException);
                                                                                                                        }
                                                                                                                        callSite12 = 5k.c("\u00e8", hashMap, (Object)class_23382, (Object)5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30653)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30654)), (long)l);
                                                                                                                    }
                                                                                                                    catch (MatchException matchException) {
                                                                                                                        throw 5k.a(matchException);
                                                                                                                    }
                                                                                                                }
                                                                                                                callSite11 = 5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30655)), (long)l);
                                                                                                            }
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        if (stringArray != null) break block101;
                                                                                                                        if (5k.c("\u00e8", (Object)callSite11, (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30656)), (long)l) == false) break block102;
                                                                                                                    }
                                                                                                                    catch (MatchException matchException) {
                                                                                                                        throw 5k.a(matchException);
                                                                                                                    }
                                                                                                                    if (callSite9 != 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30657)), (long)l)) break block102;
                                                                                                                }
                                                                                                                catch (MatchException matchException) {
                                                                                                                    throw 5k.a(matchException);
                                                                                                                }
                                                                                                                callSite10 = 5k.c("\u00e8", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30658)), (long)l);
                                                                                                                if (stringArray != null) break block103;
                                                                                                            }
                                                                                                            catch (MatchException matchException) {
                                                                                                                throw 5k.a(matchException);
                                                                                                            }
                                                                                                            CallSite callSite13 = callSite10;
                                                                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30659)) >= l) {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            Object[] objectArray3 = new Object[1];
                                                                                                                            objectArray3[0] = l5;
                                                                                                                            if (callSite13 < 5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30660)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30661)), (long)l)) break block102;
                                                                                                                            callSite10 = callSite13;
                                                                                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30662)) <= l || stringArray != null) break block103;
                                                                                                                        }
                                                                                                                        catch (MatchException matchException) {
                                                                                                                            throw 5k.a(matchException);
                                                                                                                        }
                                                                                                                        Object[] objectArray4 = new Object[1];
                                                                                                                        objectArray4[0] = l5;
                                                                                                                        if (callSite10 > 5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30663)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30664)), (long)l)) break block102;
                                                                                                                    }
                                                                                                                    catch (MatchException matchException) {
                                                                                                                        throw 5k.a(matchException);
                                                                                                                    }
                                                                                                                    5k.c("\u00e8", hashMap, (Object)class_23382, (Object)5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30665)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30666)), (long)l);
                                                                                                                }
                                                                                                                catch (MatchException matchException) {
                                                                                                                    throw 5k.a(matchException);
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        try {
                                                                                                            k4 = this;
                                                                                                            if (stringArray != null) break block104;
                                                                                                            callSite11 = 5k.c("G", (Object)k4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30667)), (long)l);
                                                                                                        }
                                                                                                        catch (MatchException matchException) {
                                                                                                            throw 5k.a(matchException);
                                                                                                        }
                                                                                                    }
                                                                                                    callSite10 = 5k.c("\u00e8", (Object)callSite11, (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30668)), (long)l);
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            if (callSite10 == false) break block105;
                                                                                                            k4 = this;
                                                                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30669)) >= l && stringArray == null) {
                                                                                                            }
                                                                                                            break block104;
                                                                                                        }
                                                                                                        catch (MatchException matchException) {
                                                                                                            throw 5k.a(matchException);
                                                                                                        }
                                                                                                        Object[] objectArray5 = new Object[3];
                                                                                                        objectArray5[2] = (int)5k.c("\u00e8", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30670)), (long)l);
                                                                                                        objectArray5[1] = l4;
                                                                                                        objectArray5[0] = callSite7;
                                                                                                        if (5k.c("\u00e8", (Object)k4, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30671)), (long)l) == false) break block105;
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw 5k.a(matchException);
                                                                                                    }
                                                                                                    5k.c("\u00e8", hashMap, (Object)class_23382, (Object)5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30672)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30673)), (long)l);
                                                                                                }
                                                                                                catch (MatchException matchException) {
                                                                                                    throw 5k.a(matchException);
                                                                                                }
                                                                                            }
                                                                                            k4 = this;
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        callSite8 = 5k.c("G", (Object)k4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30674)), (long)l);
                                                                                                        if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30675)) || stringArray != null) break block106;
                                                                                                        if (5k.c("\u00e8", (Object)callSite8, (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30676)), (long)l) == false) break block107;
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw 5k.a(matchException);
                                                                                                    }
                                                                                                    k3 = this;
                                                                                                    if (stringArray != null) break block108;
                                                                                                }
                                                                                                catch (MatchException matchException) {
                                                                                                    throw 5k.a(matchException);
                                                                                                }
                                                                                                Object[] objectArray6 = new Object[2];
                                                                                                objectArray6[1] = l6;
                                                                                                objectArray6[0] = callSite9;
                                                                                                if (5k.c("\u00e8", (Object)k3, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30677)), (long)l) == false) break block107;
                                                                                            }
                                                                                            catch (MatchException matchException) {
                                                                                                throw 5k.a(matchException);
                                                                                            }
                                                                                            5k.c("\u00e8", hashMap, (Object)class_23382, (Object)5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30678)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30679)), (long)l);
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw 5k.a(matchException);
                                                                                        }
                                                                                    }
                                                                                    k3 = this;
                                                                                }
                                                                                callSite8 = 5k.c("G", (Object)k3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30680)), (long)l);
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    object2 = 5k.c("\u00e8", (Object)callSite8, (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30681)), (long)l);
                                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30682)) < l || stringArray != null) break block109;
                                                                                    if (object2 == false) continue;
                                                                                }
                                                                                catch (MatchException matchException) {
                                                                                    throw 5k.a(matchException);
                                                                                }
                                                                                object2 = callSite9 instanceof class_2393;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw 5k.a(matchException);
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (stringArray != null) break block110;
                                                                                if (object2 == false) continue;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw 5k.a(matchException);
                                                                            }
                                                                            object2 = 5k.c("\u00e8", (Object)((Integer)((Object)5k.c("\u00e8", (Object)callSite7, (Object)5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30683)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30684)), (long)l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30685)), (long)l);
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw 5k.a(matchException);
                                                                        }
                                                                    }
                                                                    try {
                                                                        if (object2 != 5k.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5k.class, 3469)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30686)) ^ l))) continue;
                                                                        ++n;
                                                                        continue;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw 5k.a(matchException);
                                                                    }
                                                                }
                                                                if (l <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30687))) {
                                                                    ++n6;
                                                                }
                                                            }
                                                            stringArray3 = stringArray;
                                                        }
                                                        if (stringArray3 == null) continue;
                                                    }
                                                    ++n4;
                                                    if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30688))) break block111;
                                                    if (stringArray == null) continue block74;
                                                }
                                                break;
                                            }
                                        }
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30689)) <= l) break block112;
                                    }
                                    ++n2;
                                }
                                stringArray2 = stringArray;
                                if (stringArray2 == null) continue block72;
                            }
                            break;
                        }
                        if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30690))) break block92;
                        5k.c("\u00e8", (Object)5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30691)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30692)), (long)l), arg_0 -> 5k.7((class_1923)callSite, l7, hashMap, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30693)), (long)l);
                    }
                    5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30694)), (long)l), hashMap, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30695)), (long)l);
                }
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = l3;
                objectArray7[0] = j;
                CallSite callSite14 = 5k.c("\u00e8", (Object)this, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30696)), (long)l);
                try {
                    block114: {
                        try {
                            try {
                                try {
                                    try {
                                        k = this;
                                        if (stringArray != null) break block113;
                                        if (5k.c("\u00e8", (Object)5k.c("G", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30697)), (long)l), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30698)), (long)l) == false) break block114;
                                    }
                                    catch (MatchException matchException) {
                                        throw 5k.a(matchException);
                                    }
                                    object = n;
                                    if (stringArray != null) break block115;
                                }
                                catch (MatchException matchException) {
                                    throw 5k.a(matchException);
                                }
                                if ((long)object < callSite14) break block114;
                            }
                            catch (MatchException matchException) {
                                throw 5k.a(matchException);
                            }
                            5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30699)), (long)l), (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30700)), (long)l);
                            if (stringArray == null) break block115;
                        }
                        catch (MatchException matchException) {
                            throw 5k.a(matchException);
                        }
                    }
                    k = this;
                }
                catch (MatchException matchException) {
                    throw 5k.a(matchException);
                }
            }
            object = 5k.c("\u00e8", (Object)5k.c("G", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30701)), (long)l), (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30702)), (long)l);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private boolean 8(Object[] var1_1) {
        block48: {
            block47: {
                block46: {
                    block45: {
                        block44: {
                            block43: {
                                block42: {
                                    block40: {
                                        block41: {
                                            block38: {
                                                var4_2 = (Long)var1_1[1];
                                                var3_3 = (class_2680)var1_1[0];
                                                var2_4 = ((Integer)var1_1[2]).intValue();
                                                var6_5 = ((var4_2 = 5k.b ^ var4_2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30703))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30704));
                                                var8_6 = 7e.3();
                                                try {
                                                    block39: {
                                                        try {
                                                            try {
                                                                try {
                                                                    v0 = var2_4;
                                                                    if (var8_6 != null) break block38;
                                                                    v1 = new Object[1];
                                                                    v1[0] = var6_5;
                                                                    if (v0 < 5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30705)), (long)var4_2), (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30706)), (long)var4_2)) break block39;
                                                                }
                                                                catch (MatchException v2) {
                                                                    throw 5k.a(v2);
                                                                }
                                                                v3 /* !! */  = var2_4;
                                                                if (var4_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30707)) || var8_6 != null) break block40;
                                                            }
                                                            catch (MatchException v4) {
                                                                throw 5k.a(v4);
                                                            }
                                                            v5 = new Object[1];
                                                            v5[0] = var6_5;
                                                            if (v3 /* !! */  <= 5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30708)), (long)var4_2), (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30709)), (long)var4_2)) break block41;
                                                        }
                                                        catch (MatchException v6) {
                                                            throw 5k.a(v6);
                                                        }
                                                    }
                                                    v0 = false;
                                                }
                                                catch (MatchException v7) {
                                                    throw 5k.a(v7);
                                                }
                                            }
                                            return v0;
                                        }
                                        try {
                                            v8 = var3_3;
                                            if (var8_6 != null) break block42;
                                            v3 /* !! */  = 5k.c("\u00e8", (Object)v8, (Object)5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30710)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30711)), (long)var4_2);
                                        }
                                        catch (MatchException v9) {
                                            throw 5k.a(v9);
                                        }
                                    }
                                    try {
                                        if (!v3 /* !! */ ) {
                                            return false;
                                        }
                                    }
                                    catch (MatchException v10) {
                                        throw 5k.a(v10);
                                    }
                                    v8 = var3_3;
                                }
                                var9_7 = (class_2350.class_2351)5k.c("\u00e8", (Object)v8, (Object)5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30712)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30713)), (long)var4_2);
                                try {
                                    if (var9_7 == 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30714)), (long)var4_2)) {
                                        return false;
                                    }
                                }
                                catch (MatchException v11) {
                                    throw 5k.a(v11);
                                }
                                var10_8 = 5k.c("\u00e8", (Object)var3_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30715)), (long)var4_2);
                                try {
                                    try {
                                        v12 = var10_8;
                                        if (var4_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30716)) || var8_6 != null) break block43;
                                        if (v12 != 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30717)), (long)var4_2)) {
                                        }
                                        ** GOTO lbl125
                                    }
                                    catch (MatchException v13) {
                                        throw 5k.a(v13);
                                    }
                                    v12 = var10_8;
                                }
                                catch (MatchException v14) {
                                    throw 5k.a(v14);
                                }
                            }
                            try {
                                try {
                                    v15 = var8_6;
                                    if (var4_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30718))) ** GOTO lbl97
                                    if (v15 != null) break block44;
                                    if (v12 != 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30719)), (long)var4_2)) {
                                    }
                                    ** GOTO lbl125
                                }
                                catch (MatchException v16) {
                                    throw 5k.a(v16);
                                }
                                v12 = var10_8;
                            }
                            catch (MatchException v17) {
                                throw 5k.a(v17);
                            }
                        }
                        try {
                            try {
                                v15 = var8_6;
lbl97:
                                // 2 sources

                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30720)) <= var4_2) ** GOTO lbl112
                                if (v15 != null) break block45;
                                if (v12 != 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30721)), (long)var4_2)) {
                                }
                                ** GOTO lbl125
                            }
                            catch (MatchException v18) {
                                throw 5k.a(v18);
                            }
                            v12 = var10_8;
                        }
                        catch (MatchException v19) {
                            throw 5k.a(v19);
                        }
                    }
                    try {
                        try {
                            v15 = var8_6;
lbl112:
                            // 2 sources

                            if (v15 != null) break block46;
                            if (v12 != 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30722)), (long)var4_2)) {
                            }
                            ** GOTO lbl125
                        }
                        catch (MatchException v20) {
                            throw 5k.a(v20);
                        }
                        v12 = var10_8;
                    }
                    catch (MatchException v21) {
                        throw 5k.a(v21);
                    }
                }
                try {
                    if (v12 != 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30723)), (long)var4_2)) break block47;
lbl125:
                    // 5 sources

                    v22 = true;
                    break block48;
                }
                catch (MatchException v23) {
                    throw 5k.a(v23);
                }
            }
            v22 = false;
        }
        return v22;
    }

    private native boolean 9(Object[] var1);

    /*
     * Exception decompiling
     */
    private 2l 5(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    private 2l 6(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 34(Object[] var1_1) {
        block40: {
            block38: {
                block39: {
                    block36: {
                        block37: {
                            block35: {
                                var2_2 = (Long)var1_1[0];
                                var4_3 = (71)var1_1[1];
                                v0 = var2_2 = 5k.b ^ var2_2;
                                var5_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30743))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30744));
                                var7_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30745))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30746));
                                var9_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30747))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30748));
                                var11_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30749))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30750));
                                var13_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30751))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30752));
                                var15_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30753))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30754));
                                var23_10 = 7e.3();
                                try {
                                    try {
                                        v1 = this;
                                        if (var23_10 != null) break block35;
                                        if (5k.c("G", (Object)5k.c("G", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30755)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30756)), (long)var2_2) != null) {
                                        }
                                        ** GOTO lbl37
                                    }
                                    catch (MatchException v2) {
                                        throw 5k.a(v2);
                                    }
                                    v1 = this;
                                }
                                catch (MatchException v3) {
                                    throw 5k.a(v3);
                                }
                            }
                            try {
                                try {
                                    v4 = var23_10;
                                    if (var2_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30757))) {
                                        if (v4 != null) break block36;
                                        if (5k.c("G", (Object)5k.c("G", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30758)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30759)), (long)var2_2) != null) break block37;
                                    }
                                    ** GOTO lbl48
                                }
                                catch (MatchException v5) {
                                    throw 5k.a(v5);
                                }
lbl37:
                                // 2 sources

                                return;
                            }
                            catch (MatchException v6) {
                                throw 5k.a(v6);
                            }
                        }
                        v1 = this;
                    }
                    try {
                        try {
                            try {
                                try {
                                    v4 = var23_10;
lbl48:
                                    // 2 sources

                                    if (v4 != null) break block38;
                                    if (5k.c("\u00e8", (Object)5k.c("G", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30760)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30761)), (long)var2_2) == false) break block39;
                                }
                                catch (MatchException v7) {
                                    throw 5k.a(v7);
                                }
                                v1 = this;
                                if (var23_10 != null) break block38;
                            }
                            catch (MatchException v8) {
                                throw 5k.a(v8);
                            }
                            if (5k.c("\u00e8", (Object)5k.c("G", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30762)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30763)), (long)var2_2) == false) break block39;
                        }
                        catch (MatchException v9) {
                            throw 5k.a(v9);
                        }
                        return;
                    }
                    catch (MatchException v10) {
                        throw 5k.a(v10);
                    }
                }
                v1 = this;
            }
            var24_11 = 5k.c("\u00e8", (Object)5k.c("G", (Object)5k.c("G", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30764)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30765)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30766)), (long)var2_2) >> 4;
            var25_12 = 5k.c("\u00e8", (Object)5k.c("G", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30767)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30768)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30769)), (long)var2_2) >> 4;
            v11 = new Object[1];
            v11[0] = var13_8;
            var26_13 = 5k.c("\u00d6", (int)5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30770)), (long)var2_2), (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30771)), (long)var2_2), (int)5k.c("\u00e8", (Object)5k.c("G", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30772)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30773)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30774)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30775)), (long)var2_2);
            var27_14 = 5k.c("\u00e8", (Object)5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30776)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30777)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30778)), (long)var2_2);
            while (5k.c("\u00e8", (Object)var27_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30779)), (long)var2_2) != false) {
                block43: {
                    block42: {
                        block41: {
                            var28_19 = (Map.Entry)5k.c("\u00e8", (Object)var27_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30780)), (long)var2_2);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30781)) < var2_2) break block40;
                            v12 /* !! */  = var23_10;
                            if (var2_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30782))) {
                                if (v12 /* !! */  != null) break block40;
                                v12 /* !! */  = 5k.c("\u00e8", (Object)var28_19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30783)), (long)var2_2);
                            }
                            var29_20 = (class_2338)v12 /* !! */ ;
                            var30_21 = 5k.c("\u00e8", (Object)var29_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30784)), (long)var2_2) >> 4;
                            var31_22 = 5k.c("\u00e8", (Object)var29_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30785)), (long)var2_2) >> 4;
                            try {
                                v13 = var30_21 - var24_11;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30786)) < var2_2) break block41;
                                v13 = 5k.c("\u00d6", (int)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30787)), (long)var2_2);
                                if (var23_10 != null) break block41;
                                if (v13 > var26_13) continue;
                            }
                            catch (MatchException v14) {
                                throw 5k.a(v14);
                            }
                            v13 = 5k.c("\u00d6", (int)(var31_22 - var25_12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30788)), (long)var2_2);
                        }
                        try {
                            if (v13 > var26_13) {
                                continue;
                            }
                        }
                        catch (MatchException v15) {
                            throw 5k.a(v15);
                        }
                        var32_23 = (0X)5k.c("\u00e8", (Object)var28_19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30789)), (long)var2_2);
                        v16 = new Object[1];
                        v16[0] = var13_8;
                        v17 = new Object[3];
                        v17[2] = var7_5;
                        v17[1] = (int)5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30790)), (long)var2_2), (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30791)), (long)var2_2);
                        v17[0] = var32_23;
                        var33_24 = 5k.c("\u00e8", (Object)this, (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30792)), (long)var2_2);
                        if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30793))) ** GOTO lbl143
                        try {
                            try {
                                v18 = 5k.c("G", (Object)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30794)), (long)var2_2);
                                v19 /* !! */  = (float)5k.c("\u00e8", (Object)var29_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30795)), (long)var2_2);
                                v20 /* !! */  = (float)5k.c("\u00e8", (Object)var29_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30796)), (long)var2_2);
                                v21 /* !! */  = (float)5k.c("\u00e8", (Object)var29_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30797)), (long)var2_2);
                                v22 = (float)5k.c("\u00e8", (Object)var29_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30798)), (long)var2_2) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5k.class, 400));
                                v23 = (float)5k.c("\u00e8", (Object)var29_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30799)), (long)var2_2) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5k.class, 401));
                                v24 = var29_20;
                                if (var23_10 != null) break block42;
                                v25 = new Object[11];
                                v25[10] = var11_7;
                                v25[9] = 0;
                                v25[8] = 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30801)), (long)var2_2);
                                v25[7] = var33_24;
                                v25[6] = var33_24;
                                v25[5] = (double)((float)5k.c("\u00e8", (Object)v24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30800)), (long)var2_2) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5k.class, 402)));
                                v25[4] = v23;
                                v25[3] = v22;
                                v25[2] = v21 /* !! */ ;
                                v25[1] = v20 /* !! */ ;
                                v25[0] = v19 /* !! */ ;
                                5k.c("\u00e8", (Object)v18, (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30802)), (long)var2_2);
lbl143:
                                // 2 sources

                                if (5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30803)), (long)var2_2), (long)var9_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30804)), (long)var2_2) == false) break block43;
                            }
                            catch (MatchException v26) {
                                throw 5k.a(v26);
                            }
                            v18 = 5k.c("G", (Object)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30805)), (long)var2_2);
                            v19 /* !! */  = (double)5k.c("G", (Object)5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30806)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30807)), (long)var2_2);
                            v20 /* !! */  = (double)5k.c("G", (Object)5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30808)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30809)), (long)var2_2);
                            v21 /* !! */  = (double)5k.c("G", (Object)5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30810)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30811)), (long)var2_2);
                            v22 = (float)((double)5k.c("\u00e8", (Object)var29_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30812)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5k.class, 2056)));
                            v23 = (float)((double)5k.c("\u00e8", (Object)var29_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30813)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5k.class, 2057)));
                            v24 = var29_20;
                        }
                        catch (MatchException v27) {
                            throw 5k.a(v27);
                        }
                    }
                    v28 = new Object[3];
                    v28[2] = var7_5;
                    v28[1] = (int)5k.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5k.class, 3483)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30815)) ^ var2_2));
                    v28[0] = var32_23;
                    v29 = new Object[3];
                    v29[2] = var7_5;
                    v29[1] = (int)5k.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5k.class, 3484)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30817)) ^ var2_2));
                    v29[0] = var32_23;
                    var17_15 = 5k.c("\u00e8", (Object)this, (Object)v29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30818)), (long)var2_2);
                    var18_16 = 5k.c("\u00e8", (Object)this, (Object)v28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30816)), (long)var2_2);
                    var19_17 = (float)((double)5k.c("\u00e8", (Object)v24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30814)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5k.class, 2058)));
                    var21_18 = v23;
                    v30 = new Object[9];
                    v30[8] = var17_15;
                    v30[7] = var18_16;
                    v30[6] = var19_17;
                    v30[5] = var21_18;
                    v30[4] = var5_4;
                    v30[3] = v22;
                    v30[2] = v21 /* !! */ ;
                    v30[1] = v20 /* !! */ ;
                    v30[0] = v19 /* !! */ ;
                    5k.c("\u00e8", (Object)v18, (Object)v30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30819)), (long)var2_2);
                }
                if (var23_10 == null) continue;
            }
            if (5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30820)), (long)var2_2), (long)var9_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30821)), (long)var2_2) != false) {
                v31 = new Object[1];
                v31[0] = var13_8;
                var27_14 = new 2l(0, (int)5k.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5k.class, 3485)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30822)) ^ var2_2)), (int)5k.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5k.class, 3486)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30823)) ^ var2_2)), (int)5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30824)), (long)var2_2), (Object)v31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30825)), (long)var2_2), var15_9);
                var28_19 = 5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30826)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30827)), (long)var2_2);
                block27: while (true) {
                    v32 = 5k.c("\u00e8", (Object)var28_19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30828)), (long)var2_2);
                    while (v32 != false) {
                        block44: {
                            var29_20 = (class_1923)5k.c("\u00e8", (Object)var28_19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30829)), (long)var2_2);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30830)) <= var2_2) break block27;
                            try {
                                v33 = 5k.c("G", (Object)var29_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30831)), (long)var2_2);
                                if (var2_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30832))) {
                                    v34 = var24_11;
                                    if (var23_10 != null) break block44;
                                    v32 = v33 - v34;
                                    if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30833))) continue;
                                    v33 = 5k.c("\u00d6", (int)v32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30834)), (long)var2_2);
                                }
                                if (v33 > var26_13) continue block27;
                            }
                            catch (MatchException v35) {
                                throw 5k.a(v35);
                            }
                            v36 = 5k.c("\u00d6", (int)(5k.c("G", (Object)var29_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30835)), (long)var2_2) - var25_12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30836)), (long)var2_2);
                            v34 = var26_13;
                        }
                        if (v36 > v34) continue block27;
                        v37 = new Object[11];
                        v37[10] = var11_7;
                        v37[9] = 0;
                        v37[8] = 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30844)), (long)var2_2);
                        v37[7] = var27_14;
                        v37[6] = var27_14;
                        v37[5] = (double)(5k.c("\u00e8", (Object)var29_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30842)), (long)var2_2) + 5k.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5k.class, 3488)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30843)) ^ var2_2)));
                        v37[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5k.class, 2060);
                        v37[3] = (double)(5k.c("\u00e8", (Object)var29_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30840)), (long)var2_2) + 5k.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5k.class, 3487)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30841)) ^ var2_2)));
                        v37[2] = (double)5k.c("\u00e8", (Object)var29_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30839)), (long)var2_2);
                        v37[1] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5k.class, 2059);
                        v37[0] = (double)5k.c("\u00e8", (Object)var29_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30838)), (long)var2_2);
                        5k.c("\u00e8", (Object)5k.c("G", (Object)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30837)), (long)var2_2), (Object)v37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30845)), (long)var2_2);
                        if (var23_10 != null) break block27;
                        continue block27;
                    }
                    break;
                }
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 3u(Object[] var1_1) {
        block48: {
            block49: {
                block50: {
                    block47: {
                        var5_2 = (Integer)var1_1[3];
                        var2_3 = (Integer)var1_1[0];
                        var3_4 = (71)var1_1[1];
                        var4_5 = (Integer)var1_1[2];
                        v0 = var6_6 = ((long)var2_3 << 48 | (long)var4_5 << 32 >>> 16 | (long)var5_2 << 48 >>> 48) ^ 5k.b;
                        var8_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30846))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30847));
                        var10_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30848))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30849));
                        var12_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30850))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30851));
                        var14_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30852))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30853));
                        var16_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30854))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30855));
                        var18_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30856))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30857));
                        var20_13 = 7e.3();
                        try {
                            try {
                                v1 = this;
                                if (var20_13 != null) break block47;
                                if (5k.c("G", (Object)5k.c("G", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30858)), (long)var6_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30859)), (long)var6_6) != null) {
                                }
                                ** GOTO lbl38
                            }
                            catch (MatchException v2) {
                                throw 5k.a(v2);
                            }
                            v1 = this;
                        }
                        catch (MatchException v3) {
                            throw 5k.a(v3);
                        }
                    }
                    try {
                        try {
                            if (var20_13 != null) break block48;
                            v4 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30860);
                            if (var5_2 < 0) break block49;
                            if (5k.c("G", (Object)5k.c("G", (Object)v1, (long)v4, (long)var6_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30861)), (long)var6_6) != null) break block50;
                        }
                        catch (MatchException v5) {
                            throw 5k.a(v5);
                        }
lbl38:
                        // 2 sources

                        return;
                    }
                    catch (MatchException v6) {
                        throw 5k.a(v6);
                    }
                }
                v7 = this;
                v4 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30862);
            }
            5k.c("\u00e8", (Object)5k.c("G", (Object)v7, (long)v4, (long)var6_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30863)), (long)var6_6);
            v1 = this;
        }
        var21_14 = 5k.c("\u00e8", (Object)5k.c("\u00e8", (Object)5k.c("G", (Object)5k.c("G", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30864)), (long)var6_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30865)), (long)var6_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30866)), (long)var6_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30867)), (long)var6_6);
        while (5k.c("\u00e8", (Object)var21_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30868)), (long)var6_6) != false) {
            block65: {
                block64: {
                    block63: {
                        block62: {
                            block60: {
                                block61: {
                                    block59: {
                                        block57: {
                                            block58: {
                                                block56: {
                                                    block54: {
                                                        block55: {
                                                            block53: {
                                                                block51: {
                                                                    block52: {
                                                                        var22_15 = (class_1297)5k.c("\u00e8", (Object)var21_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30869)), (long)var6_6);
                                                                        var23_16 = null;
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    v8 = 5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30870)), (long)var6_6);
                                                                                    if (var2_3 < 0 || var20_13 != null) break block51;
                                                                                    if (5k.c("\u00e8", (Object)v8, (long)var10_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30871)), (long)var6_6) == false) break block52;
                                                                                }
                                                                                catch (MatchException v9) {
                                                                                    throw 5k.a(v9);
                                                                                }
                                                                                v10 /* !! */  = (CallSite)(var22_15 instanceof class_3989);
                                                                                if (var2_3 < 0 || var20_13 != null) break block53;
                                                                            }
                                                                            catch (MatchException v11) {
                                                                                throw 5k.a(v11);
                                                                            }
                                                                            if (v10 /* !! */  == false) break block52;
                                                                        }
                                                                        catch (MatchException v12) {
                                                                            throw 5k.a(v12);
                                                                        }
                                                                        var23_16 = 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30872)), (long)var6_6);
                                                                        break block64;
                                                                    }
                                                                    v8 = 5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30873)), (long)var6_6);
                                                                }
                                                                try {
                                                                    v13 = var20_13;
                                                                    if (var5_2 > 0) {
                                                                        if (v13 != null) break block54;
                                                                        v10 /* !! */  = 5k.c("\u00e8", (Object)v8, (long)var10_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30874)), (long)var6_6);
                                                                    }
                                                                    ** GOTO lbl104
                                                                }
                                                                catch (MatchException v14) {
                                                                    throw 5k.a(v14);
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    if (v10 /* !! */  == false) break block55;
                                                                    v15 /* !! */  = (CallSite)(var22_15 instanceof class_1646);
                                                                    if (var4_5 <= 0 || var20_13 != null) break block56;
                                                                }
                                                                catch (MatchException v16) {
                                                                    throw 5k.a(v16);
                                                                }
                                                                if (v15 /* !! */  == false) break block55;
                                                            }
                                                            catch (MatchException v17) {
                                                                throw 5k.a(v17);
                                                            }
                                                            var23_16 = 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30875)), (long)var6_6);
                                                            break block64;
                                                        }
                                                        v8 = 5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30876)), (long)var6_6);
                                                    }
                                                    try {
                                                        v13 = var20_13;
lbl104:
                                                        // 2 sources

                                                        if (var5_2 >= 0) {
                                                            if (v13 != null) break block57;
                                                            v15 /* !! */  = 5k.c("\u00e8", (Object)v8, (long)var10_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30877)), (long)var6_6);
                                                        }
                                                        ** GOTO lbl131
                                                    }
                                                    catch (MatchException v18) {
                                                        throw 5k.a(v18);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (v15 /* !! */  == false) break block58;
                                                        v19 /* !! */  = (CallSite)(var22_15 instanceof class_1641);
                                                        if (var2_3 < 0 || var20_13 != null) break block59;
                                                    }
                                                    catch (MatchException v20) {
                                                        throw 5k.a(v20);
                                                    }
                                                    if (v19 /* !! */  == false) break block58;
                                                }
                                                catch (MatchException v21) {
                                                    throw 5k.a(v21);
                                                }
                                                var23_16 = 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30878)), (long)var6_6);
                                                break block64;
                                            }
                                            v8 = 5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30879)), (long)var6_6);
                                        }
                                        try {
                                            v13 = var20_13;
lbl131:
                                            // 2 sources

                                            if (v13 != null) break block60;
                                            v19 /* !! */  = 5k.c("\u00e8", (Object)v8, (long)var10_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30880)), (long)var6_6);
                                        }
                                        catch (MatchException v22) {
                                            throw 5k.a(v22);
                                        }
                                    }
                                    try {
                                        try {
                                            if (v19 /* !! */  == false) break block61;
                                            v23 /* !! */  = (CallSite)(var22_15 instanceof class_1501);
                                            if (var2_3 < 0 || var20_13 != null) break block62;
                                        }
                                        catch (MatchException v24) {
                                            throw 5k.a(v24);
                                        }
                                        if (v23 /* !! */  == false) break block61;
                                    }
                                    catch (MatchException v25) {
                                        throw 5k.a(v25);
                                    }
                                    var23_16 = 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30881)), (long)var6_6);
                                    break block64;
                                }
                                v8 = 5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30882)), (long)var6_6);
                            }
                            v23 /* !! */  = 5k.c("\u00e8", (Object)v8, (long)var10_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30883)), (long)var6_6);
                        }
                        try {
                            try {
                                if (var20_13 != null) break block63;
                                if (v23 /* !! */  == false) break block64;
                            }
                            catch (MatchException v26) {
                                throw 5k.a(v26);
                            }
                            v23 /* !! */  = (CallSite)(var22_15 instanceof class_1604);
                        }
                        catch (MatchException v27) {
                            throw 5k.a(v27);
                        }
                    }
                    if (v23 /* !! */  != false) {
                        var23_16 = 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30884)), (long)var6_6);
                    }
                }
                try {
                    try {
                        if (var23_16 == null) break block65;
                        5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30885)), (long)var6_6), (Object)5k.c("\u00d6", (int)5k.c("\u00e8", (Object)var22_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30886)), (long)var6_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30887)), (long)var6_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30888)), (long)var6_6);
                        v28 = new Object[4];
                        v28[3] = var12_9;
                        v28[2] = (double)5k.c("\u00e8", (Object)var22_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30891)), (long)var6_6);
                        v28[1] = (double)5k.c("\u00e8", (Object)var22_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30890)), (long)var6_6);
                        v28[0] = 5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30889)), (long)var6_6);
                        if (5k.c("\u00d6", (Object)v28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30892)), (long)var6_6) == false) {
                            continue;
                        }
                    }
                    catch (MatchException v29) {
                        throw 5k.a(v29);
                    }
                }
                catch (MatchException v30) {
                    throw 5k.a(v30);
                }
                var24_17 = 5k.c("\u00e8", (Object)var22_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30893)), (long)var6_6);
                v31 = new Object[1];
                v31[0] = var16_11;
                v32 = new Object[3];
                v32[2] = (int)5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30894)), (long)var6_6), (Object)v31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30895)), (long)var6_6);
                v32[1] = var18_12;
                v32[0] = var23_16;
                var25_18 = 5k.c("\u00e8", (Object)this, (Object)v32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30896)), (long)var6_6);
                v33 = new Object[11];
                v33[10] = var14_10;
                v33[9] = 0;
                v33[8] = 5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30904)), (long)var6_6);
                v33[7] = var25_18;
                v33[6] = var25_18;
                v33[5] = (double)5k.c("G", (Object)var24_17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30903)), (long)var6_6);
                v33[4] = (double)5k.c("G", (Object)var24_17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30902)), (long)var6_6);
                v33[3] = (double)5k.c("G", (Object)var24_17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30901)), (long)var6_6);
                v33[2] = (double)5k.c("G", (Object)var24_17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30900)), (long)var6_6);
                v33[1] = (double)5k.c("G", (Object)var24_17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30899)), (long)var6_6);
                v33[0] = (double)5k.c("G", (Object)var24_17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30898)), (long)var6_6);
                5k.c("\u00e8", (Object)5k.c("G", (Object)var3_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30897)), (long)var6_6), (Object)v33, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30905)), (long)var6_6);
                if (5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30906)), (long)var6_6), (long)var10_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30907)), (long)var6_6) != false) {
                    var26_19 = 5k.c("\u00e8", (Object)5k.c("\u00e8", (Object)var22_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30908)), (long)var6_6), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5k.class, 2061)), (double)((double)(5k.c("\u00e8", (Object)var22_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30909)), (long)var6_6) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5k.class, 403)))), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5k.class, 2062)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30910)), (long)var6_6);
                    v34 = new Object[3];
                    v34[2] = (int)5k.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5k.class, 3489)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30921)) ^ var6_6));
                    v34[1] = var18_12;
                    v34[0] = var23_16;
                    v35 = new Object[8];
                    v35[7] = 5k.c("\u00e8", (Object)this, (Object)v34, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30922)), (long)var6_6);
                    v35[6] = (double)5k.c("G", (Object)var26_19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30920)), (long)var6_6);
                    v35[5] = (double)5k.c("G", (Object)var26_19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30919)), (long)var6_6);
                    v35[4] = (double)5k.c("G", (Object)var26_19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30918)), (long)var6_6);
                    v35[3] = (double)5k.c("G", (Object)5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30916)), (long)var6_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30917)), (long)var6_6);
                    v35[2] = (double)5k.c("G", (Object)5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30914)), (long)var6_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30915)), (long)var6_6);
                    v35[1] = var8_7;
                    v35[0] = (double)5k.c("G", (Object)5k.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30912)), (long)var6_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30913)), (long)var6_6);
                    5k.c("\u00e8", (Object)5k.c("G", (Object)var3_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30911)), (long)var6_6), (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30923)), (long)var6_6);
                }
            }
            if (var20_13 == null) continue;
        }
    }

    private static boolean 7(class_1923 class_19232, long l, Map map, Map.Entry entry) {
        Object object;
        block6: {
            block5: {
                l = b ^ l;
                String[] stringArray = 7e.3();
                object = 5k.c("\u00e8", (Object)new class_1923((class_2338)5k.c("\u00e8", (Object)entry, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30924)), (long)l)), (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30925)), (long)l);
                if (stringArray == null) {
                    try {
                        if (object == false) break block5;
                        object = 5k.c("\u00e8", (Object)map, (Object)5k.c("\u00e8", (Object)entry, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30926)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30927)), (long)l);
                    }
                    catch (MatchException matchException) {
                        throw 5k.a(matchException);
                    }
                }
                try {
                    if (stringArray != null) break block6;
                    if (object != false) break block5;
                }
                catch (MatchException matchException) {
                    throw 5k.a(matchException);
                }
                object = true;
                break block6;
            }
            object = false;
        }
        return (boolean)object;
    }

    private void 5L(int n, class_2818 class_28182, int n2, short s) {
        long l = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)s << 48 >>> 48) ^ b;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30928))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30929));
        int n3 = (int)(l2 >>> 48);
        long l3 = l2 << 16 >>> 16;
        Object[] objectArray = new Object[3];
        objectArray[2] = l3;
        objectArray[1] = class_28182;
        objectArray[0] = (int)((char)n3);
        5k.c("\u00e8", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30930)), (long)l);
    }

    private boolean 9(long l, class_1923 class_19232) {
        Object object;
        block2: {
            block3: {
                long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30931))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30932));
                String[] stringArray = 7e.3();
                try {
                    Object[] objectArray = new Object[4];
                    objectArray[3] = (int)5k.c("G", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30935)), (long)l);
                    objectArray[2] = (int)5k.c("G", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30934)), (long)l);
                    objectArray[1] = l2;
                    objectArray[0] = 5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30933)), (long)l);
                    object = 5k.c("\u00d6", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30936)), (long)l);
                    if (stringArray != null) break block2;
                    if (object != false) break block3;
                }
                catch (MatchException matchException) {
                    throw 5k.a(matchException);
                }
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    private boolean 9(long l, class_2338 class_23382) {
        Object object;
        block2: {
            block3: {
                long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30937))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30938));
                String[] stringArray = 7e.3();
                try {
                    Object[] objectArray = new Object[3];
                    objectArray[2] = class_23382;
                    objectArray[1] = 5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30939)), (long)l);
                    objectArray[0] = l2;
                    object = 5k.c("\u00d6", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30940)), (long)l);
                    if (stringArray != null) break block2;
                    if (object != false) break block3;
                }
                catch (MatchException matchException) {
                    throw 5k.a(matchException);
                }
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    private Boolean 1(long l) {
        Object object;
        block6: {
            block8: {
                block7: {
                    long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30941))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30942));
                    String[] stringArray = 7e.3();
                    try {
                        try {
                            try {
                                object = 5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30943)), (long)l), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30944)), (long)l);
                                if (stringArray != null) break block6;
                                if (object != false) break block7;
                            }
                            catch (MatchException matchException) {
                                throw 5k.a(matchException);
                            }
                            object = 5k.c("\u00e8", (Object)5k.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30945)), (long)l), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30946)), (long)l);
                            if (stringArray != null) break block6;
                        }
                        catch (MatchException matchException) {
                            throw 5k.a(matchException);
                        }
                        if (object == false) break block8;
                    }
                    catch (MatchException matchException) {
                        throw 5k.a(matchException);
                    }
                }
                object = true;
                break block6;
            }
            object = false;
        }
        return 5k.c("\u00d6", (boolean)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30947)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block15: {
            block13: {
                block12: {
                    block14: {
                        a.init(5k.class, 32);
                        5k.b = dev.krypton.d.a(-3617630283482304570L, 5425589431073114015L, MethodHandles.lookup().lookupClass()).a(137883754259637L);
                        5k.k = new Object[237];
                        5k.o = new String[237];
                        5k.b();
                        var16 = 5k.b ^ 5594128858445L;
                        var18_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var16 >>> 56);
                        for (var19_2 = 1; var19_2 < 8; ++var19_2) {
                            v2 = v2;
                            v2[var19_2] = (byte)(var16 << var19_2 * 8 >>> 56);
                        }
                        break block14;
lbl17:
                        // 1 sources

                        while (true) {
                            continue;
                            break;
                        }
                    }
                    var18_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var20_3 = var18_1.doFinal("6;f\u00bb\u00fe\u00c1\u00d4\u00a8\u009d\u00d4\"(Z,\u00ad\u00b2\u00e1\u00f7%-\u0081.@\u001a\u00f3\u009b\u00e0\u0088d\u00b7\u00f5\u0002_\u00cf\u008c\u00ed\"\u00f1\u00bf|".getBytes("ISO-8859-1"));
                    ** while (true)
                    5k.c = 5k.a(var20_3).intern();
                    5k.i = new HashMap<K, V>(13);
                    var5_4 = Cipher.getInstance("DES/CBC/NoPadding");
                    v3 = SecretKeyFactory.getInstance("DES");
                    v4 = new byte[8];
                    v5 = v4;
                    v4[0] = (byte)(var16 >>> 56);
                    for (var6_5 = 1; var6_5 < 8; ++var6_5) {
                        v5 = v5;
                        v5[var6_5] = (byte)(var16 << var6_5 * 8 >>> 56);
                    }
                    var5_4.init(2, (Key)v3.generateSecret(new DESKeySpec(v5)), new IvParameterSpec(new byte[8]));
                    var11_6 = new long[31];
                    var8_7 = 0;
                    var9_8 = "\u0091\u0084T\u00d3\u00c2G\u00fc:\u00fa\u00c3\u0099[\u0011\u00d9,\u008amB{J\u007fQ-\u0006\u00fc\u00f20V\u00ae\u00d6<\u00d6\u00b7\u00d0\u00ba\u00d6\u00b0\u00a2\u00f1;d\u00b0M\u0080\u0004?]x\u000b_\u0002\u00a5\u00cb>\u00a3*i\u001b\u00e2\u00f6e\n\u00a5v\u0098\u0006\u001f!\u00ee\u00a1\u009d\u009cc\u0002 \u0006\u00dc?\u00a0\u0001uy\u00aa\u0095\u00ebq\u001c\u0013\u00cc\u00ef \u0016:}\u00f6\u00f6\u00c3\u00f1\f\u00e3\u00e9\u00a7\u00f4\u00f2\u00df\u0018!\u00b8\u0086\u00c3m\u0002\u001e$\u00a5\u00cb\u00ca\u00f8\u0011\u008d\u00ef\u009e\u00d6v\u007f\u00fa\u00c90\u0002\u00b0\u00e0\u00d0\u00c1$ B\u0007u\u00d7o\u00f99\u00cd\u00d7\u0000\u0097E\u0082Z\u008d\u00b1\u008eR>\rF\u00cf\u00ff\u0095\u00f0v\u0089\u0017\u00c7\u00c2+ 5/\u008beYT\u00bc\u00aaz\u0001f\u00d8\u00bf\u00f1?\u00d5\u00c2\u00b4\u00fc\u00dc!k\u00bd\u00c8\u0000\u00de\u00f3d>u\u00aeW\u0018/iY\u00db\u0006\u0094\u008a'\u00f0\u00f5\u00cd\u0017\u00b3Aj\u00f3\u00ccS\u00f5\u00ba\u00dbl\u00a9\u00fam\u00be\u00a2Iy\u00c8\u00d6Y";
                    var10_9 = "\u0091\u0084T\u00d3\u00c2G\u00fc:\u00fa\u00c3\u0099[\u0011\u00d9,\u008amB{J\u007fQ-\u0006\u00fc\u00f20V\u00ae\u00d6<\u00d6\u00b7\u00d0\u00ba\u00d6\u00b0\u00a2\u00f1;d\u00b0M\u0080\u0004?]x\u000b_\u0002\u00a5\u00cb>\u00a3*i\u001b\u00e2\u00f6e\n\u00a5v\u0098\u0006\u001f!\u00ee\u00a1\u009d\u009cc\u0002 \u0006\u00dc?\u00a0\u0001uy\u00aa\u0095\u00ebq\u001c\u0013\u00cc\u00ef \u0016:}\u00f6\u00f6\u00c3\u00f1\f\u00e3\u00e9\u00a7\u00f4\u00f2\u00df\u0018!\u00b8\u0086\u00c3m\u0002\u001e$\u00a5\u00cb\u00ca\u00f8\u0011\u008d\u00ef\u009e\u00d6v\u007f\u00fa\u00c90\u0002\u00b0\u00e0\u00d0\u00c1$ B\u0007u\u00d7o\u00f99\u00cd\u00d7\u0000\u0097E\u0082Z\u008d\u00b1\u008eR>\rF\u00cf\u00ff\u0095\u00f0v\u0089\u0017\u00c7\u00c2+ 5/\u008beYT\u00bc\u00aaz\u0001f\u00d8\u00bf\u00f1?\u00d5\u00c2\u00b4\u00fc\u00dc!k\u00bd\u00c8\u0000\u00de\u00f3d>u\u00aeW\u0018/iY\u00db\u0006\u0094\u008a'\u00f0\u00f5\u00cd\u0017\u00b3Aj\u00f3\u00ccS\u00f5\u00ba\u00dbl\u00a9\u00fam\u00be\u00a2Iy\u00c8\u00d6Y".length();
                    var7_10 = 0;
                    while (true) {
                        var12_11 = var9_8.substring(var7_10, var7_10 += 8).getBytes("ISO-8859-1");
                        v6 = var11_6;
                        v7 = var8_7++;
                        v8 = ((long)var12_11[0] & 255L) << 56 | ((long)var12_11[1] & 255L) << 48 | ((long)var12_11[2] & 255L) << 40 | ((long)var12_11[3] & 255L) << 32 | ((long)var12_11[4] & 255L) << 24 | ((long)var12_11[5] & 255L) << 16 | ((long)var12_11[6] & 255L) << 8 | (long)var12_11[7] & 255L;
                        v9 = -1;
                        break block12;
                        break;
                    }
lbl48:
                    // 1 sources

                    while (true) {
                        v6[v7] = v10;
                        if (var7_10 < var10_9) ** continue;
                        var9_8 = "\u00e3\u00ae\u0010b\u0087\u00d5\u00bd\u0098\u00f5\u00bb \u00b2(\u00d4aa";
                        var10_9 = "\u00e3\u00ae\u0010b\u0087\u00d5\u00bd\u0098\u00f5\u00bb \u00b2(\u00d4aa".length();
                        var7_10 = 0;
                        while (true) {
                            var12_11 = var9_8.substring(var7_10, var7_10 += 8).getBytes("ISO-8859-1");
                            v6 = var11_6;
                            v7 = var8_7++;
                            v8 = ((long)var12_11[0] & 255L) << 56 | ((long)var12_11[1] & 255L) << 48 | ((long)var12_11[2] & 255L) << 40 | ((long)var12_11[3] & 255L) << 32 | ((long)var12_11[4] & 255L) << 24 | ((long)var12_11[5] & 255L) << 16 | ((long)var12_11[6] & 255L) << 8 | (long)var12_11[7] & 255L;
                            v9 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl61:
                    // 1 sources

                    while (true) {
                        v6[v7] = v10;
                        if (var7_10 < var10_9) ** continue;
                        break block13;
                        break;
                    }
                }
                var13_12 = v8;
                var15_13 = var5_4.doFinal(new byte[]{(byte)(var13_12 >>> 56), (byte)(var13_12 >>> 48), (byte)(var13_12 >>> 40), (byte)(var13_12 >>> 32), (byte)(var13_12 >>> 24), (byte)(var13_12 >>> 16), (byte)(var13_12 >>> 8), (byte)var13_12});
                v10 = ((long)var15_13[0] & 255L) << 56 | ((long)var15_13[1] & 255L) << 48 | ((long)var15_13[2] & 255L) << 40 | ((long)var15_13[3] & 255L) << 32 | ((long)var15_13[4] & 255L) << 24 | ((long)var15_13[5] & 255L) << 16 | ((long)var15_13[6] & 255L) << 8 | (long)var15_13[7] & 255L;
                switch (v9) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl74:
                    // 1 sources

                    ** continue;
                }
            }
            5k.d = var11_6;
            5k.e = new Integer[31];
            var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
            v11 = SecretKeyFactory.getInstance("DES");
            v12 = new byte[8];
            v13 = v12;
            v12[0] = (byte)(var16 >>> 56);
            for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                v13 = v13;
                v13[var1_15] = (byte)(var16 << var1_15 * 8 >>> 56);
            }
            break block15;
lbl88:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_14.init(2, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
        var2_16 = -6479320042737128006L;
        var4_17 = var0_14.doFinal(new byte[]{(byte)(var2_16 >>> 56), (byte)(var2_16 >>> 48), (byte)(var2_16 >>> 40), (byte)(var2_16 >>> 32), (byte)(var2_16 >>> 24), (byte)(var2_16 >>> 16), (byte)(var2_16 >>> 8), (byte)var2_16});
        ** while (true)
        5k.j = ((long)var4_17[0] & 255L) << 56 | ((long)var4_17[1] & 255L) << 48 | ((long)var4_17[2] & 255L) << 40 | ((long)var4_17[3] & 255L) << 32 | ((long)var4_17[4] & 255L) << 24 | ((long)var4_17[5] & 255L) << 16 | ((long)var4_17[6] & 255L) << 8 | (long)var4_17[7] & 255L;
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5k.class, 3490)) & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30948))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5k.class, 3491));
        if (e[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = d[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17594)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17595)), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17596), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5k.class, 3492))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5k.class, 3493))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5k.class, 3494))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5k.class, 3495));
            5k.e[n2] = n3;
        }
        return e[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5k.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17597)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17598)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17599)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (o[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 14;
            case 1 -> 33;
            case 2 -> 30;
            case 3 -> 53;
            case 4 -> 19;
            case 5 -> 37;
            case 6 -> 12;
            case 7 -> 62;
            case 8 -> 56;
            case 9 -> 2;
            case 10 -> 1;
            case 11 -> 60;
            case 12 -> 29;
            case 13 -> 35;
            case 14 -> 4;
            case 15 -> 22;
            case 16 -> 63;
            case 17 -> 58;
            case 18 -> 32;
            case 19 -> 50;
            case 20 -> 18;
            case 21 -> 28;
            case 22 -> 46;
            case 23 -> 57;
            case 24 -> 44;
            case 25 -> 51;
            case 26 -> 16;
            case 27 -> 7;
            case 28 -> 42;
            case 29 -> 34;
            case 30 -> 39;
            case 31 -> 45;
            case 32 -> 25;
            case 33 -> 43;
            case 34 -> 38;
            case 35 -> 61;
            case 36 -> 49;
            case 37 -> 59;
            case 38 -> 11;
            case 39 -> 26;
            case 40 -> 55;
            case 41 -> 47;
            case 42 -> 13;
            case 43 -> 15;
            case 44 -> 0;
            case 45 -> 9;
            case 46 -> 5;
            case 47 -> 40;
            case 48 -> 24;
            case 49 -> 20;
            case 50 -> 36;
            case 51 -> 6;
            case 52 -> 21;
            case 53 -> 3;
            case 54 -> 8;
            case 55 -> 31;
            case 56 -> 52;
            case 57 -> 48;
            case 58 -> 54;
            case 59 -> 23;
            case 60 -> 27;
            case 61 -> 17;
            case 62 -> 10;
            default -> 41;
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
        5k.o[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17600);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17601);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17602);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17603);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17604);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17605);
        objectArray[6] = Void.TYPE;
        5k.o[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17606);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17607);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17608);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17609);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17610);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17611);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17612);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17613);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17614);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17615);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17616);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17617);
        objectArray[18] = Boolean.TYPE;
        5k.o[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17618);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17619);
        objectArray[20] = Integer.TYPE;
        5k.o[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17620);
        objectArray[21] = Long.TYPE;
        5k.o[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17621);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17622);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17623);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17624);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17625);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17626);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17627);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17628);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17629);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17630);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17631);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17632);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17633);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17634);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17635);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17636);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17637);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17638);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17639);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17640);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17641);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17642);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17643);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17644);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17645);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17646);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17647);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17648);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17649);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17650);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17651);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17652);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17653);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17654);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17655);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17656);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17657);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17658);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17659);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17660);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17661);
        objectArray[62] = Double.TYPE;
        5k.o[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17662);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17663);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17664);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17665);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17666);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17667);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17668);
        objectArray[69] = Float.TYPE;
        5k.o[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17669);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17670);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17671);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17672);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17673);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17674);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17675);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17676);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17677);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17678);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17679);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17680);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17681);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17682);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17683);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17684);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17685);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17686);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17687);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17688);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17689);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17690);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17691);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17692);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17693);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17694);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17695);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17696);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17697);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17698);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17699);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17700);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17701);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17702);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17703);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17704);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17705);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17706);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17707);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17708);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17709);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17710);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17711);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17712);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17713);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17714);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17715);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17716);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17717);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17718);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17719);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17720);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17721);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17722);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17723);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17724);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17725);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17726);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17727);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17728);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17729);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17730);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17731);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17732);
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17733);
        objectArray[134] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17734);
        objectArray[135] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17735);
        objectArray[136] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17736);
        objectArray[137] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17737);
        objectArray[138] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17738);
        objectArray[139] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17739);
        objectArray[140] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17740);
        objectArray[141] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17741);
        objectArray[142] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17742);
        objectArray[143] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17743);
        objectArray[144] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17744);
        objectArray[145] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17745);
        objectArray[146] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17746);
        objectArray[147] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17747);
        objectArray[148] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17748);
        objectArray[149] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17749);
        objectArray[150] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17750);
        objectArray[151] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17751);
        objectArray[152] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17752);
        objectArray[153] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17753);
        objectArray[154] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17754);
        objectArray[155] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17755);
        objectArray[156] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17756);
        objectArray[157] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17757);
        objectArray[158] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17758);
        objectArray[159] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17759);
        objectArray[160] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17760);
        objectArray[161] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17761);
        objectArray[162] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17762);
        objectArray[163] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17763);
        objectArray[164] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17764);
        objectArray[165] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17765);
        objectArray[166] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17766);
        objectArray[167] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17767);
        objectArray[168] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17768);
        objectArray[169] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17769);
        objectArray[170] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17770);
        objectArray[171] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17771);
        objectArray[172] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17772);
        objectArray[173] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17773);
        objectArray[174] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17774);
        objectArray[175] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17775);
        objectArray[176] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17776);
        objectArray[177] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17777);
        objectArray[178] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17778);
        objectArray[179] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17779);
        objectArray[180] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17780);
        objectArray[181] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17781);
        objectArray[182] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17782);
        objectArray[183] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17783);
        objectArray[184] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17784);
        objectArray[185] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17785);
        objectArray[186] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17786);
        objectArray[187] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17787);
        objectArray[188] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17788);
        objectArray[189] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17789);
        objectArray[190] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17790);
        objectArray[191] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17791);
        objectArray[192] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17792);
        objectArray[193] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17793);
        objectArray[194] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17794);
        objectArray[195] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17795);
        objectArray[196] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17796);
        objectArray[197] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17797);
        objectArray[198] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17798);
        objectArray[199] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17799);
        objectArray[200] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17800);
        objectArray[201] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17801);
        objectArray[202] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17802);
        objectArray[203] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17803);
        objectArray[204] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17804);
        objectArray[205] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17805);
        objectArray[206] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17806);
        objectArray[207] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17807);
        objectArray[208] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17808);
        objectArray[209] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17809);
        objectArray[210] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17810);
        objectArray[211] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17811);
        objectArray[212] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17812);
        objectArray[213] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17813);
        objectArray[214] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17814);
        objectArray[215] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17815);
        objectArray[216] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17816);
        objectArray[217] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17817);
        objectArray[218] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17818);
        objectArray[219] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17819);
        objectArray[220] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17820);
        objectArray[221] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17821);
        objectArray[222] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17822);
        objectArray[223] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17823);
        objectArray[224] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17824);
        objectArray[225] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17825);
        objectArray[226] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17826);
        objectArray[227] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17827);
        objectArray[228] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17828);
        objectArray[229] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17829);
        objectArray[230] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17830);
        objectArray[231] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17831);
        objectArray[232] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17832);
        objectArray[233] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17833);
        objectArray[234] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17834);
        objectArray[235] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17835);
        Object[] objectArray2 = objectArray;
        objectArray[236] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17836);
    }

    private static native Class f(long var0, long var2);

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static native Field d(Class var0, String var1, Class var2);

    private static Field g(long l, long l2) {
        int n = 5k.e(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = o[n];
            int n2 = string.indexOf(8);
            Class clazz = 5k.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5k.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5k.c(clazz3, string2, clazz2)) != null) {
                    5k.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5k.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5k.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17837))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5k.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30949), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17838)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method h(long l, long l2) {
        int n = 5k.e(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = o[n];
                int n3 = string2.indexOf(8);
                clazz3 = 5k.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5k.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5k.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5k.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17839))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5k.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30950), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5k.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5k.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17840))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5k.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5k.class, 30951), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17841)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17842));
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
            if (c == 'G' || c == '$' || c == 'J' || c == '\u00d3') {
                field = 5k.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'G' ? lookup.findGetter(clazz, string2, clazz2) : (c == '$' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'J' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5k.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e8' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00d6' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17843)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17844)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17845)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5k.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17846)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17847)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5k.class, 17848)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5k.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5k.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

