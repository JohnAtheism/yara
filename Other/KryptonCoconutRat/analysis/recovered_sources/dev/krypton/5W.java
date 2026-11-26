/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.01;
import dev.krypton.0Y;
import dev.krypton.1E;
import dev.krypton.1t;
import dev.krypton.2K;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.3T;
import dev.krypton.4T;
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
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_5321;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5W
extends 5u {
    private static final int 6R;
    private static final int 6Q;
    private static final int 5;
    private static final int 0;
    private static final double 8 = 63.0;
    private static final int 6r;
    private static final int 6e;
    private static final int 6W;
    private static final int 6G;
    private 4X 65;
    private 4T 6y;
    private 4X 6p;
    private 4j 6d;
    private 4X 6c;
    private 4j 9;
    private 4X 6V;
    private 4j 1;
    private 4X 6x;
    private final ConcurrentHashMap 6h;
    private final ConcurrentHashMap 6D;
    private final ConcurrentHashMap 6f;
    private final Set 3;
    private final Set 6w;
    private final Set 6;
    private final Set 6A;
    private final Object 6Z;
    private volatile Set 6P;
    private volatile Set 6I;
    private final 2l 6z;
    private final 2l 2;
    private final 2l 6F;
    private ExecutorService 6O;
    private class_5321 4;
    private volatile int 85;
    private volatile boolean 69;
    private int 60;
    private static final long b;
    private static final String c;
    private static final long[] d;
    private static final Integer[] e;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;
    private static transient /* synthetic */ String RxkzrTSIsR = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5W(char c, long l) {
        long l2;
        long l3 = l2 = ((long)c << 48 | l << 16 >>> 16) ^ b;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27189))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27190));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27191))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27192));
        super(l4);
        this.6h = new ConcurrentHashMap();
        this.6D = new ConcurrentHashMap();
        this.6f = new ConcurrentHashMap();
        this.3 = 5W.c("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27193)), (long)l2);
        this.6w = 5W.c("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27194)), (long)l2);
        this.6 = 5W.c("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27195)), (long)l2);
        this.6A = 5W.c("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27196)), (long)l2);
        this.6Z = new Object();
        5W.c("\u00f1", (Object)this, (Set)((Object)5W.c("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27197)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27198)), (long)l2);
        5W.c("\u00f1", (Object)this, (Set)((Object)5W.c("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27199)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27200)), (long)l2);
        this.6z = new 2l(0, 0, 0, 0, l5);
        this.2 = new 2l(0, 0, 0, 0, l5);
        this.6F = new 2l(0, 0, 0, 0, l5);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @Override
    public native void 3();

    @3T
    public void 8(1t t) {
        long l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27201));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27202))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27203));
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        5W.c("Z", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27204)), (long)l);
        5W.c("\u00f1", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27205)), (long)l);
    }

    @3T
    public void 5(1E e) {
        long l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27206));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27207))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27208));
        Object[] objectArray = new Object[2];
        objectArray[1] = new class_1923((int)5W.c("Z", (Object)5W.c("\u00aa", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27209)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27210)), (long)l), (int)5W.c("Z", (Object)5W.c("\u00aa", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27211)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27212)), (long)l));
        objectArray[0] = l2;
        5W.c("Z", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27213)), (long)l);
    }

    @3T
    public void 8(2K k) {
        block30: {
            class_1923 class_19232;
            long l;
            long l2;
            block31: {
                CallSite callSite;
                CallSite callSite2;
                String[] stringArray;
                block28: {
                    block29: {
                        block26: {
                            CallSite callSite3;
                            block27: {
                                block24: {
                                    block25: {
                                        CallSite callSite4;
                                        block22: {
                                            block23: {
                                                block20: {
                                                    long l3;
                                                    block21: {
                                                        long l4 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27214));
                                                        l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27215))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27216));
                                                        l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27217))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27218));
                                                        stringArray = 7e.3();
                                                        try {
                                                            if (5W.c("\u00aa", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27219)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27220)), (long)l2) == null) {
                                                                return;
                                                            }
                                                        }
                                                        catch (2Q q) {
                                                            throw 5W.a(q);
                                                        }
                                                        try {
                                                            callSite4 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27221)), (long)l2), (Object)5W.c("\u00c8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27222)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27223)), (long)l2);
                                                            if (stringArray != null) break block20;
                                                            if (callSite4 != false) break block21;
                                                        }
                                                        catch (2Q q) {
                                                            throw 5W.a(q);
                                                        }
                                                        return;
                                                    }
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l3;
                                                    callSite4 = 5W.c("Z", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27224)), (long)l2);
                                                }
                                                try {
                                                    if (stringArray != null) break block22;
                                                    if (callSite4 != false) break block23;
                                                }
                                                catch (2Q q) {
                                                    throw 5W.a(q);
                                                }
                                                return;
                                            }
                                            callSite4 = 5W.c("Z", (Object)((Integer)((Object)5W.c("Z", (Object)5W.c("\u00aa", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27225)), (long)l2), (Object)5W.c("\u00c8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27226)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27227)), (long)l2))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27228)), (long)l2);
                                        }
                                        callSite3 = callSite4;
                                        callSite2 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27229)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27230)), (long)l2);
                                        try {
                                            callSite = 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27231)), (long)l2), (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27232)), (long)l2);
                                            if (stringArray != null) break block24;
                                            if (callSite != false) break block25;
                                        }
                                        catch (2Q q) {
                                            throw 5W.a(q);
                                        }
                                        return;
                                    }
                                    callSite = callSite3;
                                }
                                try {
                                    if (stringArray != null) break block26;
                                    if (callSite != false) break block27;
                                }
                                catch (2Q q) {
                                    throw 5W.a(q);
                                }
                                return;
                            }
                            callSite = callSite3;
                        }
                        try {
                            try {
                                if (stringArray != null) break block28;
                                if (callSite < 5W.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3012)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27233)) ^ l2))) break block29;
                            }
                            catch (2Q q) {
                                throw 5W.a(q);
                            }
                            return;
                        }
                        catch (2Q q) {
                            throw 5W.a(q);
                        }
                    }
                    callSite = 5W.c("Z", (Object)5W.c("Z", (Object)5W.c("\u00aa", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27234)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27235)), (long)l2), (Object)5W.c("Z", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27236)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27237)), (long)l2), (Object)5W.c("\u00c8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27238)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27239)), (long)l2);
                }
                if (callSite == false) {
                    return;
                }
                class_19232 = new class_1923((class_2338)callSite2);
                try {
                    try {
                        if (stringArray != null) break block30;
                        if (5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27240)), (long)l2), (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27241)), (long)l2) != false) break block31;
                    }
                    catch (2Q q) {
                        throw 5W.a(q);
                    }
                    return;
                }
                catch (2Q q) {
                    throw 5W.a(q);
                }
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = class_19232;
            objectArray[0] = l;
            5W.c("Z", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27242)), (long)l2);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @3T
    public void 0(4a a2) {
        5W w;
        long l;
        long l2;
        block28: {
            5W w2;
            block26: {
                String[] stringArray;
                long l3;
                block27: {
                    long l4;
                    block25: {
                        CallSite callSite;
                        block24: {
                            5W w3;
                            long l5;
                            block22: {
                                block23: {
                                    block21: {
                                        long l6 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27243));
                                        l5 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27244))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27245));
                                        l = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27246))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27247));
                                        l3 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27248))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27249));
                                        l4 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27250))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27251));
                                        stringArray = 7e.3();
                                        try {
                                            try {
                                                w3 = this;
                                                if (stringArray != null) break block21;
                                                if (5W.c("\u00aa", (Object)5W.c("\u00aa", (Object)w3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27252)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27253)), (long)l2) == null) return;
                                            }
                                            catch (2Q q) {
                                                throw 5W.a(q);
                                            }
                                            w3 = this;
                                        }
                                        catch (2Q q) {
                                            throw 5W.a(q);
                                        }
                                    }
                                    try {
                                        try {
                                            if (stringArray != null) break block22;
                                            if (5W.c("\u00aa", (Object)5W.c("\u00aa", (Object)w3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27254)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27255)), (long)l2) != null) break block23;
                                            return;
                                        }
                                        catch (2Q q) {
                                            throw 5W.a(q);
                                        }
                                    }
                                    catch (2Q q) {
                                        throw 5W.a(q);
                                    }
                                }
                                w3 = this;
                            }
                            callSite = 5W.c("Z", (Object)5W.c("\u00aa", (Object)5W.c("\u00aa", (Object)w3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27256)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27257)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27258)), (long)l2);
                            try {
                                try {
                                    if (stringArray != null) break block24;
                                    if (callSite == 5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27259)), (long)l2)) break block25;
                                }
                                catch (2Q q) {
                                    throw 5W.a(q);
                                }
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l5;
                                5W.c("Z", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27260)), (long)l2);
                            }
                            catch (2Q q) {
                                throw 5W.a(q);
                            }
                        }
                        5W.c("\u00f1", (Object)this, (class_5321)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27261)), (long)l2);
                    }
                    try {
                        try {
                            w2 = this;
                            if (stringArray != null) break block26;
                            if (5W.c("\u00aa", (Object)w2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27262)), (long)l2) == false) break block27;
                        }
                        catch (2Q q) {
                            throw 5W.a(q);
                        }
                        5W.c("\u00f1", (Object)this, (boolean)5W.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3013)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27263)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27264)), (long)l2);
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        5W.c("Z", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27265)), (long)l2);
                    }
                    catch (2Q q) {
                        throw 5W.a(q);
                    }
                }
                try {
                    w = this;
                    if (stringArray != null) break block28;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    5W.c("Z", (Object)w, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27266)), (long)l2);
                    w2 = this;
                }
                catch (2Q q) {
                    throw 5W.a(q);
                }
            }
            try {
                reference v16 = 5W.c("\u00aa", (Object)w2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27267)), (long)l2) + true;
                5W.c("\u00f1", (Object)w2, (int)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27268)), (long)l2);
                if (v16 < 5W.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3014)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27269)) ^ l2))) {
                    return;
                }
            }
            catch (2Q q) {
                throw 5W.a(q);
            }
            5W.c("\u00f1", (Object)this, (int)5W.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3015)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27270)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27271)), (long)l2);
            w = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        5W.c("Z", (Object)w, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27272)), (long)l2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void 8w(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        CallSite callSite = 5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27273)), (long)l);
        synchronized (callSite) {
            5W w = this;
            5W.c("\u00f1", (Object)w, (int)(5W.c("\u00aa", (Object)w, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27274)), (long)l) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27275)), (long)l);
            5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27276)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27277)), (long)l);
            5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27278)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27279)), (long)l);
            5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27280)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27281)), (long)l);
            5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27282)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27283)), (long)l);
            5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27284)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27285)), (long)l);
            5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27286)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27287)), (long)l);
            5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27288)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27289)), (long)l);
        }
        5W.c("\u00f1", (Object)this, (Set)((Object)5W.c("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27290)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27291)), (long)l);
        5W.c("\u00f1", (Object)this, (Set)((Object)5W.c("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27292)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27293)), (long)l);
        5W.c("\u00f1", (Object)this, (int)5W.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3016)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27294)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27295)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    private void 8E(Object[] var1_1) {
        block17: {
            block18: {
                block19: {
                    block16: {
                        block15: {
                            var2_2 = (Long)var1_1[0];
                            v0 = var2_2 = 5W.b ^ var2_2;
                            var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27296))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27297));
                            var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27298))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27299));
                            var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27300))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27301));
                            var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27302))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27303));
                            var12_7 = 7e.3();
                            try {
                                try {
                                    v1 = this;
                                    if (var12_7 != null) break block15;
                                    v2 = new Object[1];
                                    v2[0] = var4_3;
                                    if (5W.c("Z", (Object)v1, (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27304)), (long)var2_2) != false) {
                                    }
                                    ** GOTO lbl51
                                }
                                catch (2Q v3) {
                                    throw 5W.a(v3);
                                }
                                v1 = this;
                            }
                            catch (2Q v4) {
                                throw 5W.a(v4);
                            }
                        }
                        try {
                            try {
                                v5 = var12_7;
                                if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27305))) ** GOTO lbl45
                                if (v5 != null) break block16;
                                if (5W.c("\u00aa", (Object)5W.c("\u00aa", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27306)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27307)), (long)var2_2) != null) {
                                }
                                ** GOTO lbl51
                            }
                            catch (2Q v6) {
                                throw 5W.a(v6);
                            }
                            v1 = this;
                        }
                        catch (2Q v7) {
                            throw 5W.a(v7);
                        }
                    }
                    try {
                        try {
                            v5 = var12_7;
lbl45:
                            // 2 sources

                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27308)) < var2_2) break block17;
                            if (v5 != null) break block18;
                            if (5W.c("\u00aa", (Object)5W.c("\u00aa", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27309)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27310)), (long)var2_2) != null) break block19;
                        }
                        catch (2Q v8) {
                            throw 5W.a(v8);
                        }
lbl51:
                        // 3 sources

                        return;
                    }
                    catch (2Q v9) {
                        throw 5W.a(v9);
                    }
                }
                v1 = this;
            }
            v10 = new Object[1];
            v5 = v10;
            v10[0] = var6_4;
        }
        5W.c("Z", (Object)v1, (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27311)), (long)var2_2);
        v11 = new Object[1];
        v11[0] = var8_5;
        var13_8 = 5W.c("Z", (Object)5W.c("\u00a5", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27312)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27313)), (long)var2_2);
        while (5W.c("Z", (Object)var13_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27314)), (long)var2_2) != false) {
            var14_9 = (class_2818)5W.c("Z", (Object)var13_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27315)), (long)var2_2);
            v12 = new Object[2];
            v12[1] = 5W.c("Z", (Object)var14_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27316)), (long)var2_2);
            v12[0] = var10_6;
            5W.c("Z", (Object)this, (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27317)), (long)var2_2);
            if (var12_7 == null) continue;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 8V(Object[] var1_1) {
        block12: {
            var2_2 = (Long)var1_1[0];
            v0 = var2_2 = 5W.b ^ var2_2;
            var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27318))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27319));
            var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27320))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27321));
            v1 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27322))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27323));
            var8_5 = (int)(v1 >>> 48);
            var9_6 = (int)(v1 << 16 >>> 48);
            var10_7 = (int)(v1 << 32 >>> 32);
            var11_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27324))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27325));
            v2 = new Object[1];
            v2[0] = var11_8;
            var14_9 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27326)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27327)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27328)), (long)var2_2) + 2 * 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27329)), (long)var2_2), (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27330)), (long)var2_2) + 2;
            var15_10 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27331)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27332)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27333)), (long)var2_2) >> 4;
            var16_11 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27334)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27335)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27336)), (long)var2_2) >> 4;
            var13_12 = 7e.3();
            var17_13 = 5W.c("Z", (Object)5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27337)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27338)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27339)), (long)var2_2);
            while (5W.c("Z", (Object)var17_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27340)), (long)var2_2) != false) {
                block14: {
                    block13: {
                        var18_14 = (class_1923)5W.c("Z", (Object)var17_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27341)), (long)var2_2);
                        try {
                            try {
                                try {
                                    if (var13_12 != null) break block12;
                                    v3 = 5W.c("\u00aa", (Object)var18_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27342)), (long)var2_2);
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27343)) <= var2_2) break block13;
                                    v3 = 5W.c("\u00a5", (int)(v3 - var15_10), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27344)), (long)var2_2);
                                    if (var13_12 != null) break block13;
                                }
                                catch (2Q v4) {
                                    throw 5W.a(v4);
                                }
                                if (v3 <= var14_9) {
                                }
                                ** GOTO lbl46
                            }
                            catch (2Q v5) {
                                throw 5W.a(v5);
                            }
                            v3 = 5W.c("\u00a5", (int)(5W.c("\u00aa", (Object)var18_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27345)), (long)var2_2) - var16_11), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27346)), (long)var2_2);
                        }
                        catch (2Q v6) {
                            throw 5W.a(v6);
                        }
                    }
                    try {
                        if (v3 <= var14_9) break block14;
lbl46:
                        // 2 sources

                        v7 = new Object[2];
                        v7[1] = var18_14;
                        v7[0] = var6_4;
                        5W.c("Z", (Object)this, (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27347)), (long)var2_2);
                    }
                    catch (2Q v8) {
                        throw 5W.a(v8);
                    }
                }
                if (var13_12 == null) continue;
            }
            5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27348)), (long)var2_2), (Predicate<class_1923>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, 7(char int int int char int net.minecraft.class_1923 ), (Lnet/minecraft/class_1923;)Z)((char)((char)var8_5), (int)var15_10, (int)var14_9, (int)var16_11, (char)((char)var9_6), (int)var10_7), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27349)), (long)var2_2);
            if (var2_2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27350))) {
                5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27351)), (long)var2_2), (Predicate<class_2338>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, 3(long int int int net.minecraft.class_2338 ), (Lnet/minecraft/class_2338;)Z)((long)var4_3, (int)var15_10, (int)var14_9, (int)var16_11), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27352)), (long)var2_2);
            }
        }
    }

    private void 7H(Object[] objectArray) {
        5W w;
        CallSite callSite;
        int n;
        int n2;
        int n3;
        long l;
        class_1923 class_19232;
        block11: {
            CallSite callSite2;
            block9: {
                String[] stringArray;
                block10: {
                    block8: {
                        CallSite callSite3;
                        block7: {
                            class_19232 = (class_1923)objectArray[1];
                            l = (Long)objectArray[0];
                            long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27353))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27354));
                            n3 = (int)(l2 >>> 32);
                            n2 = (int)(l2 << 32 >>> 48);
                            n = (int)(l2 << 48 >>> 48);
                            stringArray = 7e.3();
                            callSite = 5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27355)), (long)l);
                            try {
                                callSite3 = callSite;
                                if (stringArray != null) break block7;
                                if (callSite3 == null) break block8;
                            }
                            catch (2Q q) {
                                throw 5W.a(q);
                            }
                            callSite3 = callSite;
                        }
                        try {
                            callSite2 = 5W.c("Z", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27356)), (long)l);
                            if (stringArray != null) break block9;
                            if (callSite2 == false) break block10;
                        }
                        catch (2Q q) {
                            throw 5W.a(q);
                        }
                    }
                    return;
                }
                try {
                    w = this;
                    if (stringArray != null) break block11;
                    callSite2 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)w, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27357)), (long)l), (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27358)), (long)l);
                }
                catch (2Q q) {
                    throw 5W.a(q);
                }
            }
            if (callSite2 == false) {
                return;
            }
            w = this;
        }
        CallSite callSite4 = 5W.c("\u00aa", (Object)w, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27359)), (long)l);
        5W.c("Z", (Object)callSite, () -> this.4(n3, (short)n2, class_19232, (short)n, (int)callSite4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27360)), (long)l);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 1_(Object[] var1_1) {
        block44: {
            block36: {
                block35: {
                    block31: {
                        block34: {
                            block32: {
                                block33: {
                                    block42: {
                                        block27: {
                                            block30: {
                                                block28: {
                                                    block29: {
                                                        block40: {
                                                            var5_2 = (Integer)var1_1[3];
                                                            var2_3 = (class_1923)var1_1[1];
                                                            var3_4 = (Long)var1_1[0];
                                                            var6_5 = (class_2818)var1_1[2];
                                                            v0 = var3_4 = 5W.b ^ var3_4;
                                                            var7_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27361))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27362));
                                                            var9_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27363))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27364));
                                                            var11_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27365))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27366));
                                                            var13_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27367))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27368));
                                                            v1 = new Object[2];
                                                            v1[1] = var2_3;
                                                            v1[0] = var11_8;
                                                            var16_10 = 5W.c("Z", (Object)this, (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27369)), (long)var3_4);
                                                            v2 = new Object[3];
                                                            v2[2] = var9_7;
                                                            v2[1] = var6_5;
                                                            v2[0] = var2_3;
                                                            var17_11 = 5W.c("Z", (Object)this, (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27370)), (long)var3_4);
                                                            var15_12 = 7e.3();
                                                            v3 /* !! */  = 5W.c("Z", (Object)var17_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27371)), (long)var3_4);
                                                            if (var15_12 != null) break block27;
                                                            if (v3 /* !! */  != false) break block28;
                                                            break block40;
                                                            catch (2Q v4) {
                                                                throw 5W.a(v4);
                                                            }
                                                        }
                                                        try {
                                                            block41: {
                                                                v5 = var16_10;
                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27372)) < var3_4 || var15_12 != null) break block29;
                                                                break block41;
                                                                catch (2Q v6) {
                                                                    throw 5W.a(v6);
                                                                }
                                                            }
                                                            if (v5 == null) break block30;
                                                        }
                                                        catch (2Q v7) {
                                                            throw 5W.a(v7);
                                                        }
                                                        v5 = var16_10;
                                                    }
                                                    try {
                                                        v3 /* !! */  = 5W.c("Z", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27373)), (long)var3_4);
                                                        if (var15_12 != null) break block27;
                                                        if (v3 /* !! */  == false) break block30;
                                                    }
                                                    catch (2Q v8) {
                                                        throw 5W.a(v8);
                                                    }
                                                }
                                                v3 /* !! */  = (CallSite)true;
                                                break block27;
                                            }
                                            v3 /* !! */  = (CallSite)false;
                                        }
                                        var18_13 = v3 /* !! */ ;
                                        v9 /* !! */  = 5W.c("Z", (Object)var17_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27374)), (long)var3_4);
                                        if (var15_12 != null) break block31;
                                        if (v9 /* !! */  != false) break block32;
                                        break block42;
                                        catch (2Q v10) {
                                            throw 5W.a(v10);
                                        }
                                    }
                                    try {
                                        block43: {
                                            v11 = var16_10;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27375)) <= var3_4 || var15_12 != null) break block33;
                                            break block43;
                                            catch (2Q v12) {
                                                throw 5W.a(v12);
                                            }
                                        }
                                        if (v11 == null) break block34;
                                    }
                                    catch (2Q v13) {
                                        throw 5W.a(v13);
                                    }
                                    v11 = var16_10;
                                }
                                try {
                                    v9 /* !! */  = 5W.c("Z", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27376)), (long)var3_4);
                                    if (var15_12 != null) break block31;
                                    if (v9 /* !! */  == false) break block34;
                                }
                                catch (2Q v14) {
                                    throw 5W.a(v14);
                                }
                            }
                            v9 /* !! */  = (CallSite)true;
                            break block31;
                        }
                        v9 /* !! */  = (CallSite)false;
                    }
                    var19_14 = v9 /* !! */ ;
                    try {
                        v15 = 5W.c("Z", (Object)var17_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27377)), (long)var3_4);
                        v16 = var16_10;
                        if (var15_12 != null) break block35;
                        if (v16 == null) break block36;
                    }
                    catch (2Q v17) {
                        throw 5W.a(v17);
                    }
                    v16 = var16_10;
                }
                v18 = 5W.c("Z", (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27378)), (long)var3_4);
                break block44;
            }
            v18 = false;
        }
        var20_15 = 5W.c("\u00a5", (int)v15, (int)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27379)), (long)var3_4);
        var21_16 = 5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27380)), (long)var3_4);
        synchronized (var21_16) {
            block37: {
                block38: {
                    block39: {
                        v19 /* !! */  = var5_2;
                        if (var15_12 == null) {
                            if (v19 /* !! */  != 5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27381)), (long)var3_4)) {
                                return;
                            }
                            v20 = new Object[1];
                            v20[0] = var13_9;
                            v19 /* !! */  = (int)5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27382)), (long)var3_4), (Object)v20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27383)), (long)var3_4);
                        }
                        var22_17 = v19 /* !! */ ;
                        v21 /* !! */  = var15_12;
                        if (var3_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27384))) ** GOTO lbl134
                        5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27385)), (long)var3_4), (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27386)), (long)var3_4);
                        if (v21 /* !! */  != null) break block37;
                        try {
                            block45: {
                                v22 = this;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27387)) <= var3_4) break block38;
                                v21 /* !! */  = 5W.c("Z", (Object)5W.c("\u00aa", (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27388)), (long)var3_4), (Object)var2_3, (Object)new 01((boolean)var18_13, var22_17, (boolean)var19_14, (int)var20_15), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27389)), (long)var3_4);
lbl134:
                                // 2 sources

                                if (var18_13 == false) break block39;
                                break block45;
                                catch (2Q v23) {
                                    throw 5W.a(v23);
                                }
                            }
                            v24 = new Object[4];
                            v24[3] = var7_6;
                            v24[2] = (int)var20_15;
                            v24[1] = var22_17;
                            v24[0] = var2_3;
                            5W.c("Z", (Object)this, (Object)v24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27390)), (long)var3_4);
                        }
                        catch (2Q v25) {
                            throw 5W.a(v25);
                        }
                    }
                    v22 = var21_16;
                }
                // ** MonitorExit[v22] (shouldn't be in output)
            }
            return;
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void 2N(Object[] objectArray) {
        CallSite callSite;
        Object object;
        String[] stringArray;
        long l;
        class_1923 class_19232;
        block12: {
            CallSite callSite2;
            void var8_7;
            int n = (Integer)objectArray[1];
            class_19232 = (class_1923)objectArray[0];
            l = (Long)objectArray[3];
            l = b ^ l;
            stringArray = 7e.3();
            int n2 = -n;
            block4: while (var8_7 <= n) {
                int n3 = n;
                do {
                    String[] stringArray2;
                    block13: {
                        block14: {
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27391)) >= l) {
                                if (stringArray != null) break block12;
                                n3 = object = -n3;
                            }
                            block6: while (object <= n) {
                                try {
                                    5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27392)), (long)l), (Object)new class_1923((int)(5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27393)), (long)l) + var8_7), (int)(5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27394)), (long)l) + object)), (Object)5W.c("\u00a5", (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27395)), (long)l), Integer::sum, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27396)), (long)l);
                                }
                                catch (2Q q) {
                                    throw 5W.a(q);
                                }
                                do {
                                    stringArray2 = stringArray;
                                    if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27397))) break block13;
                                    if (stringArray2 != null) break block14;
                                    ++object;
                                    if (stringArray == null) continue block6;
                                } while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27398)) <= l);
                            }
                            ++var8_7;
                        }
                        stringArray2 = stringArray;
                    }
                    if (stringArray2 == null) continue block4;
                    callSite2 = 5W.c("\u00a5", (Object)new Object[]{n}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27399)), (long)l);
                } while (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27400)));
            }
            callSite = callSite2;
            object = -callSite;
            Object object2 = object;
        }
        while (object <= callSite) {
            String[] stringArray3;
            block15: {
                block16: {
                    block9: for (void var10_10 = -callSite; var10_10 <= callSite; ++var10_10) {
                        try {
                            5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27401)), (long)l), (Object)new class_1923((int)(5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27402)), (long)l) + object), (int)(5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27403)), (long)l) + var10_10)), (Object)5W.c("\u00a5", (int)((Integer)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27404)), (long)l), Integer::sum, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27405)), (long)l);
                        }
                        catch (2Q q) {
                            throw 5W.a(q);
                        }
                        do {
                            stringArray3 = stringArray;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27406)) < l) break block15;
                            if (stringArray3 != null) break block16;
                            if (stringArray == null) continue block9;
                        } while (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27407)));
                    }
                    ++object;
                }
                stringArray3 = stringArray;
            }
            if (stringArray3 == null) continue;
        }
    }

    private static int 6(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        return 2 * n + 2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private 01 5(Object[] objectArray) {
        class_1923 class_19232 = (class_1923)objectArray[1];
        long l = (Long)objectArray[0];
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27408))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27409));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27410))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27411));
        String[] stringArray = 7e.3();
        CallSite callSite = 5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27412)), (long)l);
        synchronized (callSite) {
            01 v3;
            block21: {
                CallSite callSite2;
                01 var11_8;
                block19: {
                    block20: {
                        var11_8 = (01)((Object)5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27413)), (long)l), (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27414)), (long)l));
                        try {
                            callSite2 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27415)), (long)l), (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27416)), (long)l);
                            if (stringArray != null) break block19;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27417)) <= l || var11_8 != null) break block20;
                        }
                        catch (2Q q) {
                            throw 5W.a(q);
                        }
                        return null;
                    }
                    try {
                        v3 = var11_8;
                        if (stringArray != null) break block21;
                        callSite2 = 5W.c("Z", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27418)), (long)l);
                    }
                    catch (2Q q) {
                        throw 5W.a(q);
                    }
                }
                if (callSite2 != false) {
                    void var15_16;
                    CallSite callSite3;
                    CallSite callSite4;
                    block22: {
                        CallSite callSite5;
                        void var13_11;
                        reference var12_9 = 5W.c("Z", (Object)var11_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27419)), (long)l);
                        reference var13_10 = -var12_9;
                        block10: while (var13_11 <= var12_9) {
                            reference v5 = var12_9;
                            do {
                                String[] stringArray2;
                                block23: {
                                    block24: {
                                        reference var14_13;
                                        if (l < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27420))) {
                                            if (stringArray != null) break block22;
                                            v5 = var14_13 = -v5;
                                        }
                                        block12: while (var14_13 <= var12_9) {
                                            try {
                                                5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27421)), (long)l), (Object)new class_1923((int)(5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27422)), (long)l) + var13_11), (int)(5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27423)), (long)l) + var14_13)), (arg_0, arg_1) -> 5W.6(l3, arg_0, arg_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27424)), (long)l);
                                            }
                                            catch (2Q q) {
                                                throw 5W.a(q);
                                            }
                                            do {
                                                stringArray2 = stringArray;
                                                if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27425))) break block23;
                                                if (stringArray2 != null) break block24;
                                                ++var14_13;
                                                if (stringArray == null) continue block12;
                                            } while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27426)) < l);
                                        }
                                        ++var13_11;
                                    }
                                    stringArray2 = stringArray;
                                }
                                if (stringArray2 == null) continue block10;
                                callSite5 = 5W.c("\u00a5", (Object)new Object[]{(int)var12_9}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27427)), (long)l);
                            } while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27428)) < l);
                        }
                        callSite4 = callSite5;
                        callSite3 = 5W.c("Z", (Object)var11_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27429)), (long)l);
                    }
                    void var14_14 = callSite3;
                    void var15_15 = -callSite4;
                    while (var15_16 <= callSite4) {
                        String[] stringArray3;
                        block25: {
                            block26: {
                                block15: for (void var16_17 = -callSite4; var16_17 <= callSite4; ++var16_17) {
                                    try {
                                        5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27430)), (long)l), (Object)new class_1923((int)(5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27431)), (long)l) + var15_16), (int)(5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27432)), (long)l) + var16_17)), (arg_0, arg_1) -> 5W.5((int)var14_14, l4, arg_0, arg_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27433)), (long)l);
                                    }
                                    catch (2Q q) {
                                        throw 5W.a(q);
                                    }
                                    do {
                                        stringArray3 = stringArray;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27434)) <= l) break block25;
                                        if (stringArray3 != null) break block26;
                                        if (stringArray == null) continue block15;
                                    } while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27435)) < l);
                                }
                                ++var15_16;
                            }
                            stringArray3 = stringArray;
                        }
                        if (stringArray3 == null) continue;
                    }
                }
                v3 = var11_8;
            }
            return v3;
        }
    }

    private void 8K(Object[] objectArray) {
        block34: {
            HashSet hashSet;
            long l;
            block33: {
                l = (Long)objectArray[0];
                long l2 = l = b ^ l;
                long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27436))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27437));
                long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27438))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27439));
                long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27440))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27441));
                long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27442))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27443));
                HashSet hashSet2 = new HashSet();
                hashSet = new HashSet();
                CallSite callSite = 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27444)), (long)l), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27445)), (long)l);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l6;
                CallSite callSite2 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27446)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27447)), (long)l);
                CallSite callSite3 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27448)), (long)l), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27449)), (long)l);
                CallSite callSite4 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27450)), (long)l), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27451)), (long)l);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l6;
                CallSite callSite5 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27452)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27453)), (long)l);
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l6;
                CallSite callSite6 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27454)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27455)), (long)l);
                String[] stringArray = 7e.3();
                CallSite callSite7 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27456)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27457)), (long)l);
                while (5W.c("Z", (Object)callSite7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27458)), (long)l) != false) {
                    block41: {
                        CallSite callSite8;
                        class_1923 class_19232;
                        block42: {
                            block43: {
                                block39: {
                                    block40: {
                                        block37: {
                                            block38: {
                                                5W w;
                                                block35: {
                                                    class_19232 = (class_1923)5W.c("Z", (Object)callSite7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27459)), (long)l);
                                                    if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27460))) break block33;
                                                    try {
                                                        try {
                                                            try {
                                                                if (stringArray != null) break block34;
                                                                w = this;
                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27461)) < l || stringArray != null) break block35;
                                                            }
                                                            catch (2Q q) {
                                                                throw 5W.a(q);
                                                            }
                                                            if (5W.c("Z", (Object)5W.c("\u00aa", (Object)5W.c("\u00aa", (Object)w, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27462)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27463)), (long)l), (int)5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27464)), (long)l), (int)5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27465)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27466)), (long)l) == false) {
                                                                continue;
                                                            }
                                                        }
                                                        catch (2Q q) {
                                                            throw 5W.a(q);
                                                        }
                                                    }
                                                    catch (2Q q) {
                                                        throw 5W.a(q);
                                                    }
                                                    w = this;
                                                }
                                                try {
                                                    callSite8 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)w, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27467)), (long)l), (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27468)), (long)l);
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27469)) <= l || stringArray != null) break block37;
                                                    if (callSite8 == false) break block38;
                                                }
                                                catch (2Q q) {
                                                    throw 5W.a(q);
                                                }
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27470)) > l) continue;
                                            }
                                            callSite8 = callSite;
                                        }
                                        try {
                                            try {
                                                try {
                                                    if (stringArray != null) break block39;
                                                    if (callSite8 == false) break block40;
                                                }
                                                catch (2Q q) {
                                                    throw 5W.a(q);
                                                }
                                                Object[] objectArray5 = new Object[3];
                                                objectArray5[2] = l5;
                                                objectArray5[1] = (int)callSite2;
                                                objectArray5[0] = class_19232;
                                                callSite8 = 5W.c("Z", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27471)), (long)l);
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27472)) < l || stringArray != null) break block39;
                                            }
                                            catch (2Q q) {
                                                throw 5W.a(q);
                                            }
                                            if (callSite8 == false) break block40;
                                        }
                                        catch (2Q q) {
                                            throw 5W.a(q);
                                        }
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27473)) > l) continue;
                                    }
                                    callSite8 = callSite3;
                                }
                                try {
                                    CallSite callSite9;
                                    block44: {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (stringArray != null) break block41;
                                                                    if (callSite8 == false) break block42;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 5W.a(q);
                                                                }
                                                                callSite9 = 5W.c("Z", (Object)((Integer)((Object)5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27474)), (long)l), (Object)class_19232, (Object)5W.c("\u00a5", (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27475)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27476)), (long)l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27477)), (long)l);
                                                                if (stringArray != null) break block43;
                                                            }
                                                            catch (2Q q) {
                                                                throw 5W.a(q);
                                                            }
                                                            if (callSite9 < callSite5) break block44;
                                                        }
                                                        catch (2Q q) {
                                                            throw 5W.a(q);
                                                        }
                                                        callSite8 = callSite4;
                                                        if (stringArray != null) break block41;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5W.a(q);
                                                    }
                                                    if (callSite8 == false) break block42;
                                                }
                                                catch (2Q q) {
                                                    throw 5W.a(q);
                                                }
                                                Object[] objectArray6 = new Object[3];
                                                objectArray6[2] = (int)callSite6;
                                                objectArray6[1] = class_19232;
                                                objectArray6[0] = l3;
                                                callSite8 = 5W.c("Z", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27478)), (long)l);
                                                if (stringArray != null) break block41;
                                            }
                                            catch (2Q q) {
                                                throw 5W.a(q);
                                            }
                                            if (callSite8 != false) break block42;
                                        }
                                        catch (2Q q) {
                                            throw 5W.a(q);
                                        }
                                    }
                                    callSite9 = 5W.c("Z", hashSet, (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27479)), (long)l);
                                }
                                catch (2Q q) {
                                    throw 5W.a(q);
                                }
                            }
                            if (stringArray == null) continue;
                        }
                        callSite8 = 5W.c("Z", hashSet2, (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27480)), (long)l);
                    }
                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27481)) >= l) {
                        if (stringArray == null) continue;
                    }
                    break block33;
                }
                5W.c("\u00f1", (Object)this, hashSet2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27482)), (long)l);
            }
            5W.c("\u00f1", (Object)this, hashSet, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27483)), (long)l);
        }
    }

    private boolean 7(Object[] objectArray) {
        boolean bl;
        block12: {
            long l = (Long)objectArray[2];
            class_1923 class_19232 = (class_1923)objectArray[0];
            int n = (Integer)objectArray[1];
            l = b ^ l;
            String[] stringArray = 7e.3();
            int n2 = -n;
            while (n2 <= n) {
                String[] stringArray2;
                block13: {
                    block14: {
                        int n3;
                        int n4 = n;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27484)) >= l) {
                            if (stringArray != null) break block12;
                            n4 = n3 = -n4;
                        }
                        while (n3 <= n) {
                            String[] stringArray3;
                            block15: {
                                block16: {
                                    block17: {
                                        Object object;
                                        block18: {
                                            01 var9_8 = (01)((Object)5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27485)), (long)l), (Object)new class_1923((int)(5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27486)), (long)l) + n2), (int)(5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27487)), (long)l) + n3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27488)), (long)l));
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            stringArray2 = stringArray;
                                                            if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27489))) break block13;
                                                            if (stringArray2 != null) break block14;
                                                            stringArray3 = stringArray;
                                                            if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27490))) break block15;
                                                            if (stringArray3 != null) break block16;
                                                        }
                                                        catch (2Q q) {
                                                            throw 5W.a(q);
                                                        }
                                                        if (var9_8 == null) break block17;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5W.a(q);
                                                    }
                                                    object = 5W.c("Z", (Object)var9_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27491)), (long)l);
                                                    if (stringArray != null) break block18;
                                                }
                                                catch (2Q q) {
                                                    throw 5W.a(q);
                                                }
                                                if (object == false) break block17;
                                            }
                                            catch (2Q q) {
                                                throw 5W.a(q);
                                            }
                                            object = true;
                                        }
                                        return (boolean)object;
                                    }
                                    ++n3;
                                }
                                stringArray3 = stringArray;
                            }
                            if (stringArray3 == null) continue;
                        }
                        if (l < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27492))) {
                            ++n2;
                        }
                    }
                    stringArray2 = stringArray;
                }
                if (stringArray2 == null) continue;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private boolean 9j(Object[] var1_1) {
        block27: {
            block28: {
                block25: {
                    block26: {
                        block23: {
                            block24: {
                                block22: {
                                    block20: {
                                        block21: {
                                            var2_2 = (Integer)var1_1[2];
                                            var5_3 = (class_1923)var1_1[1];
                                            var3_4 = (Long)var1_1[0];
                                            var6_5 = ((var3_4 = 5W.b ^ var3_4) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27493))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27494));
                                            var9_6 = 5W.c("\u00a5", (Object)new Object[]{var2_2}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27495)), (long)var3_4);
                                            var10_7 = 0;
                                            var8_8 = 7e.3();
                                            try {
                                                try {
                                                    v0 = this;
                                                    v1 = var5_3;
                                                    v2 = 1;
                                                    v3 = 0;
                                                    v4 = var9_6;
                                                    if (var8_8 != null) break block20;
                                                    v5 = new Object[5];
                                                    v5[4] = var6_5;
                                                    v5[3] = (int)v4;
                                                    v5[2] = v3;
                                                    v5[1] = v2;
                                                    v5[0] = v1;
                                                    if (5W.c("Z", (Object)v0, (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27496)), (long)var3_4) == false) break block21;
                                                }
                                                catch (2Q v6) {
                                                    throw 5W.a(v6);
                                                }
                                                ++var10_7;
                                            }
                                            catch (2Q v7) {
                                                throw 5W.a(v7);
                                            }
                                        }
                                        try {
                                            v0 = this;
                                            v1 = var5_3;
                                            if (var3_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27497)) || var8_8 != null) break block22;
                                            v2 = -1;
                                            v3 = 0;
                                            v4 = var9_6;
                                        }
                                        catch (2Q v8) {
                                            throw 5W.a(v8);
                                        }
                                    }
                                    try {
                                        v9 = new Object[5];
                                        v9[4] = var6_5;
                                        v9[3] = (int)v4;
                                        v9[2] = v3;
                                        v9[1] = v2;
                                        v9[0] = v1;
                                        if (5W.c("Z", (Object)v0, (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27498)), (long)var3_4) != false) {
                                            ++var10_7;
                                        }
                                    }
                                    catch (2Q v10) {
                                        throw 5W.a(v10);
                                    }
                                    v0 = this;
                                    v1 = var5_3;
                                }
                                try {
                                    try {
                                        v11 = var8_8;
                                        if (var3_4 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27499))) {
                                            if (v11 != null) break block23;
                                            v12 = new Object[5];
                                            v12[4] = var6_5;
                                            v12[3] = (int)var9_6;
                                            v12[2] = 1;
                                            v12[1] = 0;
                                            v12[0] = v1;
                                            if (5W.c("Z", (Object)v0, (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27500)), (long)var3_4) == false) break block24;
                                        }
                                        ** GOTO lbl94
                                    }
                                    catch (2Q v13) {
                                        throw 5W.a(v13);
                                    }
                                    ++var10_7;
                                }
                                catch (2Q v14) {
                                    throw 5W.a(v14);
                                }
                            }
                            v0 = this;
                            v1 = var5_3;
                        }
                        try {
                            v15 = new Object[5];
                            v15[4] = var6_5;
                            v15[3] = (int)var9_6;
                            v15[2] = -1;
                            v11 = v15;
                            v15[1] = 0;
lbl94:
                            // 2 sources

                            v11[0] = v1;
                            v16 /* !! */  = 5W.c("Z", (Object)v0, (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27501)), (long)var3_4);
                            if (var3_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27502)) || var8_8 != null) break block25;
                            if (v16 /* !! */  == false) break block26;
                        }
                        catch (2Q v17) {
                            throw 5W.a(v17);
                        }
                        ++var10_7;
                    }
                    v16 /* !! */  = (CallSite)var10_7;
                }
                try {
                    try {
                        if (var8_8 != null) break block27;
                        if (v16 /* !! */  < 3) break block28;
                    }
                    catch (2Q v18) {
                        throw 5W.a(v18);
                    }
                    v16 /* !! */  = (CallSite)true;
                    break block27;
                }
                catch (2Q v19) {
                    throw 5W.a(v19);
                }
            }
            v16 /* !! */  = (CallSite)false;
        }
        return (boolean)v16 /* !! */ ;
    }

    private boolean 8(Object[] objectArray) {
        boolean bl;
        block9: {
            long l = (Long)objectArray[4];
            int n = (Integer)objectArray[3];
            int n2 = (Integer)objectArray[1];
            int n3 = (Integer)objectArray[2];
            class_1923 class_19232 = (class_1923)objectArray[0];
            l = b ^ l;
            String[] stringArray = 7e.3();
            int n4 = 1;
            block4: while (true) {
                Object object = n4;
                int n5 = n;
                block5: while (object <= n5) {
                    String[] stringArray2;
                    int n6;
                    int n7 = n;
                    if (l < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27503))) {
                        if (stringArray != null) break block9;
                        n7 = n6 = -n7;
                    }
                    while (n6 <= n) {
                        String[] stringArray3;
                        object = 5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27504)), (long)l);
                        n5 = n2 * n4;
                        if (stringArray != null) continue block5;
                        int n8 = object + n5 + n3 * n6;
                        stringArray2 = stringArray;
                        reference var12_11 = 5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27505)), (long)l) + n3 * n4 + n2 * n6;
                        if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27506))) continue block4;
                        if (l < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27507))) {
                            block10: {
                                block11: {
                                    try {
                                        try {
                                            if (stringArray2 != null) break block10;
                                            if (5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27508)), (long)l), (Object)new class_1923(n8, (int)var12_11), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27509)), (long)l) == false) break block11;
                                        }
                                        catch (2Q q) {
                                            throw 5W.a(q);
                                        }
                                        return true;
                                    }
                                    catch (2Q q) {
                                        throw 5W.a(q);
                                    }
                                }
                                ++n6;
                            }
                            stringArray3 = stringArray;
                        }
                        if (stringArray3 == null) continue;
                    }
                    if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27510))) break block4;
                    ++n4;
                    stringArray2 = stringArray;
                    if (stringArray2 == null) continue block4;
                }
                break;
            }
            bl = false;
        }
        return bl;
    }

    private 0Y 1(Object[] objectArray) {
        boolean bl;
        0Y y;
        0Y y2;
        Object object;
        Object object2;
        block19: {
            block18: {
                String[] stringArray;
                block17: {
                    Object object3;
                    int n;
                    CallSite callSite;
                    6Z z;
                    long l;
                    long l2;
                    long l3;
                    long l4;
                    class_2818 class_28182;
                    class_1923 class_19232;
                    long l5;
                    block16: {
                        block15: {
                            block14: {
                                l5 = (Long)objectArray[2];
                                class_19232 = (class_1923)objectArray[0];
                                class_28182 = (class_2818)objectArray[1];
                                long l6 = l5 = b ^ l5;
                                l4 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27511))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27512));
                                long l7 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27513))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27514));
                                long l8 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27515))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27516));
                                l3 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27517))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27518));
                                l2 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27519))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27520));
                                l = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27521))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27522));
                                z = new 6Z((class_1937)5W.c("\u00aa", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27523)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27524)), (long)l5));
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l8;
                                callSite = 5W.c("Z", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27525)), (long)l5);
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = l7;
                                objectArray3[0] = 0L;
                                n = (int)5W.c("Z", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27526)), (long)l5);
                                stringArray = 7e.3();
                                try {
                                    try {
                                        object3 = callSite;
                                        if (stringArray != null) break block14;
                                        if (object3 == false) break block15;
                                    }
                                    catch (2Q q) {
                                        throw 5W.a(q);
                                    }
                                    object3 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27527)), (long)l5), (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27528)), (long)l5);
                                }
                                catch (2Q q) {
                                    throw 5W.a(q);
                                }
                            }
                            try {
                                if (stringArray != null) break block16;
                                if (object3 == false) break block15;
                            }
                            catch (2Q q) {
                                throw 5W.a(q);
                            }
                            object3 = true;
                            break block16;
                        }
                        object3 = false;
                    }
                    object2 = object3;
                    Object[] objectArray4 = new Object[7];
                    objectArray4[6] = l;
                    objectArray4[5] = n;
                    objectArray4[4] = (int)object2;
                    objectArray4[3] = (boolean)callSite;
                    objectArray4[2] = class_19232;
                    objectArray4[1] = z;
                    objectArray4[0] = class_28182;
                    object = 5W.c("Z", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27529)), (long)l5);
                    if (l5 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27530))) {
                        object2 = object;
                        Object[] objectArray5 = new Object[7];
                        objectArray5[6] = n;
                        objectArray5[5] = (int)object2;
                        objectArray5[4] = (boolean)callSite;
                        objectArray5[3] = l2;
                        objectArray5[2] = class_19232;
                        objectArray5[1] = z;
                        objectArray5[0] = class_28182;
                        object = 5W.c("Z", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27531)), (long)l5);
                        if (stringArray == null) {
                            object2 = object;
                            try {
                                object = 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27532)), (long)l5), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27533)), (long)l5);
                                if (l5 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27534))) break block17;
                                if (object == false) break block18;
                                Object[] objectArray6 = new Object[3];
                                objectArray6[2] = 2;
                                objectArray6[1] = l4;
                                objectArray6[0] = class_19232;
                                object = 5W.c("\u00a5", (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27535)), (long)l5);
                            }
                            catch (2Q q) {
                                throw 5W.a(q);
                            }
                        }
                    }
                }
                try {
                    if (stringArray != null) break block19;
                    if (object == false) break block18;
                }
                catch (2Q q) {
                    throw 5W.a(q);
                }
                object = true;
                break block19;
            }
            object = false;
        }
        Object object4 = object;
        try {
            0Y y3;
            y2 = y3;
            y = y3;
            bl = object2 > 0;
        }
        catch (2Q q) {
            throw 5W.a(q);
        }
        y2(bl, (boolean)object4, (int)object2);
        return y;
    }

    /*
     * Exception decompiling
     */
    private int 8(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

    private int 3(Object[] objectArray) {
        int n;
        block37: {
            class_2818 class_28182;
            String[] stringArray;
            long l;
            long l2;
            int n2;
            int n3;
            long l3;
            class_1923 class_19232;
            long l4;
            6Z z;
            int n4;
            int n5;
            boolean bl;
            block35: {
                class_2818 class_28183;
                block36: {
                    int n6;
                    block33: {
                        bl = (Boolean)objectArray[4];
                        n5 = (Integer)objectArray[5];
                        n4 = (Integer)objectArray[6];
                        z = (6Z)objectArray[1];
                        l4 = (Long)objectArray[3];
                        class_19232 = (class_1923)objectArray[2];
                        class_28183 = (class_2818)objectArray[0];
                        long l5 = l4 = b ^ l4;
                        l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27567))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27568));
                        long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27569))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27570));
                        n3 = (int)(l6 >>> 32);
                        n2 = (int)(l6 << 32 >>> 32);
                        l2 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27571))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27572));
                        l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27573))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27574));
                        stringArray = 7e.3();
                        try {
                            block34: {
                                try {
                                    try {
                                        try {
                                            n6 = n5;
                                            if (stringArray != null) break block33;
                                            if (n6 >= n4) break block34;
                                        }
                                        catch (2Q q) {
                                            throw 5W.a(q);
                                        }
                                        class_28182 = class_28183;
                                        if (stringArray != null) break block35;
                                    }
                                    catch (2Q q) {
                                        throw 5W.a(q);
                                    }
                                    if (5W.c("Z", (Object)class_28182, (Object)5W.c("\u00c8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27575)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27576)), (long)l4) != false) break block36;
                                }
                                catch (2Q q) {
                                    throw 5W.a(q);
                                }
                            }
                            n6 = n5;
                        }
                        catch (2Q q) {
                            throw 5W.a(q);
                        }
                    }
                    return n6;
                }
                class_28182 = class_28183;
            }
            CallSite callSite = 5W.c("Z", (Object)class_28182, (Object)5W.c("\u00c8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27577)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27578)), (long)l4);
            CallSite callSite2 = 5W.c("Z", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27579)), (long)l4);
            CallSite callSite3 = 5W.c("Z", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27580)), (long)l4);
            CallSite callSite4 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27581)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27582)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27583)), (long)l4);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = true;
            objectArray2[0] = l;
            CallSite callSite5 = 5W.c("\u00a5", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27584)), (long)l4);
            int n7 = 0;
            block28: while (true) {
                Object object = n7;
                block29: while (object < 5W.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3020)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27585)) ^ l4))) {
                    n = 0;
                    if (stringArray != null) break block37;
                    int n8 = n;
                    while (n8 < 5W.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3021)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27586)) ^ l4))) {
                        String[] stringArray2;
                        block46: {
                            block47: {
                                block45: {
                                    Object object2;
                                    block44: {
                                        block42: {
                                            boolean bl2;
                                            CallSite callSite6;
                                            int n9;
                                            reference var26_22;
                                            block41: {
                                                Object object3;
                                                block40: {
                                                    block38: {
                                                        var26_22 = callSite2 + n8;
                                                        object = callSite3;
                                                        if (stringArray != null) continue block29;
                                                        n9 = object + n7;
                                                        callSite6 = 5W.c("Z", (Object)callSite, (int)n8, (int)n7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27587)), (long)l4);
                                                        try {
                                                            block39: {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (l4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27588))) continue;
                                                                            object3 = bl;
                                                                            if (stringArray != null) break block38;
                                                                            if (!object3) break block39;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 5W.a(q);
                                                                        }
                                                                        Object[] objectArray3 = new Object[5];
                                                                        objectArray3[4] = n9;
                                                                        objectArray3[3] = l3;
                                                                        objectArray3[2] = (int)callSite6;
                                                                        objectArray3[1] = (int)var26_22;
                                                                        objectArray3[0] = z;
                                                                        object3 = 5W.c("\u00a5", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27589)), (long)l4);
                                                                        if (l4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27590)) || stringArray != null) break block38;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 5W.a(q);
                                                                    }
                                                                    if (object3) break block40;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 5W.a(q);
                                                                }
                                                            }
                                                            Object[] objectArray4 = new Object[9];
                                                            objectArray4[8] = n2;
                                                            objectArray4[7] = n3;
                                                            objectArray4[6] = (int)callSite5;
                                                            objectArray4[5] = (int)callSite4;
                                                            objectArray4[4] = n9;
                                                            objectArray4[3] = (int)callSite6;
                                                            objectArray4[2] = (int)var26_22;
                                                            objectArray4[1] = z;
                                                            objectArray4[0] = 5W.c("\u00aa", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27591)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27592)), (long)l4);
                                                            object3 = 5W.c("\u00a5", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27593)), (long)l4);
                                                        }
                                                        catch (2Q q) {
                                                            throw 5W.a(q);
                                                        }
                                                    }
                                                    try {
                                                        if (stringArray != null) break block41;
                                                        if (!object3) break block40;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5W.a(q);
                                                    }
                                                    object3 = true;
                                                    break block41;
                                                }
                                                object3 = bl2 = false;
                                            }
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27594)) > l4) {
                                                block43: {
                                                    try {
                                                        try {
                                                            try {
                                                                if (stringArray != null) break block42;
                                                                if (bl2) break block43;
                                                            }
                                                            catch (2Q q) {
                                                                throw 5W.a(q);
                                                            }
                                                            Object[] objectArray5 = new Object[8];
                                                            objectArray5[7] = (int)callSite5;
                                                            objectArray5[6] = (int)callSite4;
                                                            objectArray5[5] = n9;
                                                            objectArray5[4] = (int)callSite6;
                                                            objectArray5[3] = (int)var26_22;
                                                            objectArray5[2] = l2;
                                                            objectArray5[1] = z;
                                                            objectArray5[0] = 5W.c("\u00aa", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27595)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27596)), (long)l4);
                                                            object2 = 5W.c("\u00a5", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27597)), (long)l4);
                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27598)) <= l4 || stringArray != null) break block44;
                                                        }
                                                        catch (2Q q) {
                                                            throw 5W.a(q);
                                                        }
                                                        if (object2 == 0) break block45;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5W.a(q);
                                                    }
                                                }
                                                ++n5;
                                            }
                                        }
                                        try {
                                            stringArray2 = stringArray;
                                            if (l4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27599))) break block46;
                                            if (stringArray2 != null) break block47;
                                            object2 = n5;
                                        }
                                        catch (2Q q) {
                                            throw 5W.a(q);
                                        }
                                    }
                                    try {
                                        if (object2 >= n4) {
                                            return n5;
                                        }
                                    }
                                    catch (2Q q) {
                                        throw 5W.a(q);
                                    }
                                }
                                ++n8;
                            }
                            stringArray2 = stringArray;
                        }
                        if (stringArray2 == null) continue;
                    }
                    if (l4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27600))) break block28;
                    ++n7;
                    if (stringArray == null) continue block28;
                }
                break;
            }
            n = n5;
        }
        return n;
    }

    private static int 9(Object[] objectArray) {
        Object object;
        block8: {
            block9: {
                String[] stringArray;
                long l;
                long l2;
                class_2680 class_26802;
                block7: {
                    CallSite callSite;
                    block6: {
                        class_26802 = (class_2680)objectArray[0];
                        l2 = (Long)objectArray[1];
                        long l3 = l2 = b ^ l2;
                        l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27601))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27602));
                        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27603))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27604));
                        stringArray = 7e.3();
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = class_26802;
                        objectArray2[0] = l4;
                        CallSite callSite2 = 5W.c("\u00a5", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27605)), (long)l2);
                        try {
                            callSite = callSite2;
                            if (stringArray != null) break block6;
                            if (callSite == null) break block7;
                        }
                        catch (2Q q) {
                            throw 5W.a(q);
                        }
                        callSite = callSite2;
                    }
                    return (int)5W.c("Z", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27606)), (long)l2);
                }
                try {
                    try {
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l;
                        objectArray3[0] = class_26802;
                        object = 5W.c("\u00a5", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27607)), (long)l2);
                        if (stringArray != null) break block8;
                        if (object == false) break block9;
                    }
                    catch (2Q q) {
                        throw 5W.a(q);
                    }
                    return (int)5W.c("\u00c8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27608)), (long)l2);
                }
                catch (2Q q) {
                    throw 5W.a(q);
                }
            }
            object = -1;
        }
        return (int)object;
    }

    private static boolean 0(int n, byte by, int n2, class_2680 class_26802) {
        Object object;
        block2: {
            block3: {
                long l = ((long)n << 32 | (long)by << 56 >>> 32 | (long)n2 << 40 >>> 40) ^ b;
                long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27609))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27610));
                String[] stringArray = 7e.3();
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l2;
                    objectArray[0] = class_26802;
                    object = 5W.c("\u00a5", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27611)), (long)l);
                    if (stringArray != null) break block2;
                    if (object < 0) break block3;
                }
                catch (2Q q) {
                    throw 5W.a(q);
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
     * Could not resolve type clashes
     */
    private boolean 9(Object[] var1_1) {
        block23: {
            block24: {
                block27: {
                    block28: {
                        block25: {
                            block26: {
                                block21: {
                                    block22: {
                                        var2_2 = (Integer)var1_1[1];
                                        var10_3 = (class_2680)var1_1[5];
                                        var8_4 = (Integer)var1_1[3];
                                        var6_5 = (6Z)var1_1[0];
                                        var3_6 = ((Integer)var1_1[6]).intValue();
                                        var7_7 = (Integer)var1_1[2];
                                        var4_8 = (Long)var1_1[4];
                                        var9_9 = (Boolean)var1_1[7];
                                        v0 = var4_8 = 5W.b ^ var4_8;
                                        var11_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27612))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27613));
                                        var13_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27614))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27615));
                                        var15_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27616))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27617));
                                        var17_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27618))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27619));
                                        var19_14 = 7e.3();
                                        try {
                                            try {
                                                v1 /* !! */  = var3_6;
                                                if (var19_14 != null) break block21;
                                                if (v1 /* !! */  != 5W.c("\u00c8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27620)), (long)var4_8)) break block22;
                                            }
                                            catch (2Q v2) {
                                                throw 5W.a(v2);
                                            }
                                            v3 = new Object[6];
                                            v3[5] = var10_3;
                                            v3[4] = var8_4;
                                            v3[3] = var7_7;
                                            v3[2] = var11_10;
                                            v3[1] = var2_2;
                                            v3[0] = var6_5;
                                            return (boolean)5W.c("\u00a5", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27621)), (long)var4_8);
                                        }
                                        catch (2Q v4) {
                                            throw 5W.a(v4);
                                        }
                                    }
                                    v1 /* !! */  = var9_9;
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (var19_14 != null) break block23;
                                                if (!v1 /* !! */ ) break block24;
                                            }
                                            catch (2Q v5) {
                                                throw 5W.a(v5);
                                            }
                                            v1 /* !! */  = var3_6;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27622)) < var4_8 || var19_14 != null) break block25;
                                        }
                                        catch (2Q v6) {
                                            throw 5W.a(v6);
                                        }
                                        if (v1 /* !! */  != 5W.c("\u00c8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27623)), (long)var4_8)) break block26;
                                    }
                                    catch (2Q v7) {
                                        throw 5W.a(v7);
                                    }
                                    v8 = new Object[6];
                                    v8[5] = 3;
                                    v8[4] = var8_4;
                                    v8[3] = var7_7;
                                    v8[2] = var13_11;
                                    v8[1] = var2_2;
                                    v8[0] = var6_5;
                                    return (boolean)5W.c("\u00a5", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27624)), (long)var4_8);
                                }
                                catch (2Q v9) {
                                    throw 5W.a(v9);
                                }
                            }
                            v1 /* !! */  = var3_6;
                        }
                        try {
                            try {
                                v10 = var19_14;
                                if (var4_8 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27625))) {
                                    if (v10 != null) break block27;
                                    if (v1 /* !! */  != 5W.c("\u00c8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27626)), (long)var4_8)) break block28;
                                }
                                ** GOTO lbl94
                            }
                            catch (2Q v11) {
                                throw 5W.a(v11);
                            }
                            v12 = new Object[2];
                            v12[1] = var10_3;
                            v12[0] = var15_12;
                            return (boolean)5W.c("\u00a5", (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27627)), (long)var4_8);
                        }
                        catch (2Q v13) {
                            throw 5W.a(v13);
                        }
                    }
                    v1 /* !! */  = var3_6;
                }
                try {
                    try {
                        v10 = var19_14;
lbl94:
                        // 2 sources

                        if (v10 != null) break block23;
                        if (v1 /* !! */  != 5W.c("\u00c8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27628)), (long)var4_8)) break block24;
                    }
                    catch (2Q v14) {
                        throw 5W.a(v14);
                    }
                    return false;
                }
                catch (2Q v15) {
                    throw 5W.a(v15);
                }
            }
            v16 = new Object[6];
            v16[5] = var10_3;
            v16[4] = var8_4;
            v16[3] = var7_7;
            v16[2] = var2_2;
            v16[1] = var6_5;
            v16[0] = var17_13;
            v1 /* !! */  = 5W.c("\u00a5", (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27629)), (long)var4_8);
        }
        return v1 /* !! */ ;
    }

    private boolean 6(Object[] objectArray) {
        Object object;
        block12: {
            block11: {
                CallSite callSite;
                String[] stringArray;
                long l;
                block10: {
                    5W w;
                    block8: {
                        block9: {
                            l = (Long)objectArray[0];
                            l = b ^ l;
                            stringArray = 7e.3();
                            try {
                                try {
                                    w = this;
                                    if (stringArray != null) break block8;
                                    if (5W.c("Z", (Object)5W.c("\u00aa", (Object)w, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27630)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27631)), (long)l) != null) break block9;
                                }
                                catch (2Q q) {
                                    throw 5W.a(q);
                                }
                                return false;
                            }
                            catch (2Q q) {
                                throw 5W.a(q);
                            }
                        }
                        w = this;
                    }
                    CallSite callSite2 = 5W.c("Z", (Object)5W.c("Z", (Object)5W.c("\u00aa", (Object)w, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27632)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27633)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27634)), (long)l);
                    try {
                        callSite = callSite2;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27635)) < l || stringArray != null) break block10;
                        if (callSite == null) break block11;
                    }
                    catch (2Q q) {
                        throw 5W.a(q);
                    }
                    callSite = callSite2;
                }
                try {
                    object = 5W.c("Z", (Object)callSite, (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27636)), (long)l);
                    if (stringArray != null) break block12;
                    if (!object) break block11;
                }
                catch (2Q q) {
                    throw 5W.a(q);
                }
                object = 1;
                break block12;
            }
            object = false;
        }
        return object;
    }

    @3T
    public void 4(71 var1_1) {
        CallSite callSite;
        Object object;
        String[] stringArray;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        block14: {
            block13: {
                CallSite callSite2;
                block12: {
                    5W w;
                    long l6;
                    long l7;
                    block10: {
                        block11: {
                            long l8 = l5 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27637));
                            l7 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27638))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27639));
                            l4 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27640))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27641));
                            l3 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27642))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27643));
                            l6 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27644))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27645));
                            l2 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27646))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27647));
                            l = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27648))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27649));
                            stringArray = 7e.3();
                            try {
                                try {
                                    w = this;
                                    if (stringArray != null) break block10;
                                    if (5W.c("\u00aa", (Object)5W.c("\u00aa", (Object)w, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27650)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27651)), (long)l5) != null) break block11;
                                }
                                catch (2Q q) {
                                    throw 5W.a(q);
                                }
                                return;
                            }
                            catch (2Q q) {
                                throw 5W.a(q);
                            }
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l;
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l4;
                        objectArray2[0] = 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27653)), (long)l5), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27654)), (long)l5);
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l6;
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = (int)5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27656)), (long)l5), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27657)), (long)l5);
                        objectArray4[0] = l3;
                        5W.c("Z", (Object)5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27652)), (long)l5), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27655)), (long)l5), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27658)), (long)l5);
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l;
                        Object[] objectArray6 = new Object[2];
                        objectArray6[1] = l4;
                        objectArray6[0] = 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27660)), (long)l5), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27661)), (long)l5);
                        Object[] objectArray7 = new Object[2];
                        objectArray7[1] = (int)5W.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3022)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27663)) ^ l5));
                        objectArray7[0] = l3;
                        5W.c("Z", (Object)5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27659)), (long)l5), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27662)), (long)l5), (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27664)), (long)l5);
                        w = this;
                    }
                    CallSite callSite3 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)w, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27665)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27666)), (long)l5);
                    while (5W.c("Z", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27667)), (long)l5) != false) {
                        object = (class_1923)5W.c("Z", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27668)), (long)l5);
                        Object[] objectArray = new Object[5];
                        objectArray[4] = 5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27670)), (long)l5);
                        objectArray[3] = 5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27669)), (long)l5);
                        objectArray[2] = object;
                        objectArray[1] = l2;
                        objectArray[0] = var1_1;
                        5W.c("\u00a5", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27671)), (long)l5);
                        if (stringArray == null) continue;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l6;
                    callSite = 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27672)), (long)l5), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27673)), (long)l5);
                    try {
                        callSite2 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27674)), (long)l5), (long)l7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27675)), (long)l5);
                        if (stringArray != null) break block12;
                        if (callSite2 == false) break block13;
                    }
                    catch (2Q q) {
                        throw 5W.a(q);
                    }
                    callSite2 = callSite;
                }
                if (callSite2 != false) break block14;
            }
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = l4;
        objectArray8[0] = 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27677)), (long)l5), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27678)), (long)l5);
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = (int)callSite;
        objectArray9[0] = l3;
        5W.c("Z", (Object)5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27676)), (long)l5), (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27679)), (long)l5), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27680)), (long)l5);
        object = 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27681)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27682)), (long)l5);
        while (5W.c("Z", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27683)), (long)l5) != false) {
            class_1923 class_19232 = (class_1923)5W.c("Z", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27684)), (long)l5);
            Object[] objectArray10 = new Object[5];
            objectArray10[4] = 5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27686)), (long)l5);
            objectArray10[3] = 5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27685)), (long)l5);
            objectArray10[2] = class_19232;
            objectArray10[1] = l2;
            objectArray10[0] = var1_1;
            5W.c("\u00a5", (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27687)), (long)l5);
            if (stringArray == null) continue;
        }
    }

    private static void 7o(Object[] objectArray) {
        2l l = (2l)objectArray[4];
        long l2 = (Long)objectArray[1];
        class_1923 class_19232 = (class_1923)objectArray[2];
        71 var6_4 = (71)objectArray[0];
        2l l3 = (2l)objectArray[3];
        long l4 = ((l2 = b ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27688))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27689));
        Object[] objectArray2 = new Object[11];
        objectArray2[10] = l4;
        objectArray2[9] = 0;
        objectArray2[8] = 5W.c("\u00c8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27697)), (long)l2);
        objectArray2[7] = l;
        objectArray2[6] = l3;
        objectArray2[5] = (double)(5W.c("Z", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27695)), (long)l2) + 5W.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3024)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27696)) ^ l2)));
        objectArray2[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5W.class, 1991);
        objectArray2[3] = (double)(5W.c("Z", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27693)), (long)l2) + 5W.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3023)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27694)) ^ l2)));
        objectArray2[2] = (double)5W.c("Z", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27692)), (long)l2);
        objectArray2[1] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5W.class, 1990);
        objectArray2[0] = (double)5W.c("Z", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27691)), (long)l2);
        5W.c("Z", (Object)5W.c("\u00aa", (Object)var6_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27690)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27698)), (long)l2);
    }

    private static Integer 5(int n, long l, class_1923 class_19232, Integer n2) {
        CallSite callSite;
        block6: {
            Integer n3;
            block4: {
                block5: {
                    l = b ^ l;
                    String[] stringArray = 7e.3();
                    try {
                        try {
                            n3 = n2;
                            if (stringArray != null) break block4;
                            if (5W.c("Z", (Object)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27699)), (long)l) > n) break block5;
                        }
                        catch (2Q q) {
                            throw 5W.a(q);
                        }
                        callSite = null;
                        break block6;
                    }
                    catch (2Q q) {
                        throw 5W.a(q);
                    }
                }
                n3 = n2;
            }
            callSite = 5W.c("\u00a5", (int)(5W.c("Z", (Object)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27700)), (long)l) - n), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27701)), (long)l);
        }
        return callSite;
    }

    private static Integer 6(long l, class_1923 class_19232, Integer n) {
        CallSite callSite;
        block7: {
            CallSite callSite2;
            block4: {
                CallSite callSite3;
                boolean bl;
                block5: {
                    block6: {
                        l = b ^ l;
                        String[] stringArray = 7e.3();
                        try {
                            try {
                                callSite2 = 5W.c("Z", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27702)), (long)l);
                                if (stringArray != null) break block4;
                                bl = true;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27703)) < l) break block5;
                                if (callSite2 > bl) break block6;
                            }
                            catch (2Q q) {
                                throw 5W.a(q);
                            }
                            callSite = null;
                            break block7;
                        }
                        catch (2Q q) {
                            throw 5W.a(q);
                        }
                    }
                    callSite3 = 5W.c("Z", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27704)), (long)l);
                    bl = true;
                }
                callSite2 = callSite3 - bl;
            }
            callSite = 5W.c("\u00a5", (int)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27705)), (long)l);
        }
        return callSite;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void 4(int n, short s, class_1923 class_19232, short s2, int n2) {
        CallSite callSite;
        long l;
        long l2;
        block24: {
            CallSite callSite2;
            CallSite callSite3;
            String[] stringArray;
            block22: {
                block23: {
                    CallSite callSite4;
                    block20: {
                        block21: {
                            5W w;
                            block19: {
                                CallSite callSite5;
                                block18: {
                                    long l3 = l2 = ((long)n << 32 | (long)s << 48 >>> 32 | (long)s2 << 48 >>> 48) ^ b;
                                    l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27706))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27707));
                                    long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27708))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27709));
                                    stringArray = 7e.3();
                                    try {
                                        try {
                                            try {
                                                callSite5 = 5W.c("Z", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27710)), (long)l2), (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27711)), (long)l2);
                                                if (stringArray != null) break block18;
                                                if (n2 != 5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27712)), (long)l2)) return;
                                            }
                                            catch (2Q q) {
                                                throw 5W.a(q);
                                            }
                                            w = this;
                                            if (s > 0 || stringArray != null) break block19;
                                        }
                                        catch (2Q q) {
                                            throw 5W.a(q);
                                        }
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l4;
                                        callSite5 = 5W.c("Z", (Object)w, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27713)), (long)l2);
                                    }
                                    catch (2Q q) {
                                        throw 5W.a(q);
                                    }
                                }
                                if (callSite5 == false) return;
                                w = this;
                            }
                            try {
                                try {
                                    callSite4 = 5W.c("\u00aa", (Object)w, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27714)), (long)l2);
                                    if (s2 < 0 || stringArray != null) break block20;
                                    if (5W.c("\u00aa", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27715)), (long)l2) != null) break block21;
                                    return;
                                }
                                catch (2Q q) {
                                    throw 5W.a(q);
                                }
                            }
                            catch (2Q q) {
                                throw 5W.a(q);
                            }
                        }
                        callSite4 = 5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27716)), (long)l2);
                    }
                    try {
                        try {
                            callSite3 = 5W.c("\u00aa", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27717)), (long)l2);
                            callSite2 = 5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27718)), (long)l2);
                            if (stringArray != null) break block22;
                            if (5W.c("Z", (Object)callSite3, (int)callSite2, (int)5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27719)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27720)), (long)l2) != false) break block23;
                            return;
                        }
                        catch (2Q q) {
                            throw 5W.a(q);
                        }
                    }
                    catch (2Q q) {
                        throw 5W.a(q);
                    }
                }
                callSite3 = 5W.c("\u00aa", (Object)5W.c("\u00aa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27721)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27722)), (long)l2);
                callSite2 = 5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27723)), (long)l2);
            }
            callSite = 5W.c("Z", (Object)callSite3, (int)callSite2, (int)5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27724)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27725)), (long)l2);
            try {
                try {
                    if (stringArray != null) return;
                    if (callSite != null) break block24;
                    return;
                }
                catch (2Q q) {
                    throw 5W.a(q);
                }
            }
            catch (2Q q) {
                throw 5W.a(q);
            }
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = n2;
        objectArray[2] = callSite;
        objectArray[1] = class_19232;
        objectArray[0] = l;
        5W.c("Z", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27726)), (long)l2);
    }

    private static boolean 3(long l, int n, int n2, int n3, class_2338 class_23382) {
        Object object;
        block8: {
            block10: {
                l = b ^ l;
                String[] stringArray = 7e.3();
                try {
                    block9: {
                        try {
                            try {
                                try {
                                    object = 5W.c("Z", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27727)), (long)l);
                                    if (stringArray != null) break block8;
                                    object = object >> 4;
                                    if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27728))) break block8;
                                    if (5W.c("\u00a5", (int)(object - n), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27729)), (long)l) > n2) break block9;
                                }
                                catch (2Q q) {
                                    throw 5W.a(q);
                                }
                                object = 5W.c("Z", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27730)), (long)l) >> 4;
                                if (stringArray != null) break block8;
                            }
                            catch (2Q q) {
                                throw 5W.a(q);
                            }
                            if (5W.c("\u00a5", (int)(object - n3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27731)), (long)l) <= n2) break block10;
                        }
                        catch (2Q q) {
                            throw 5W.a(q);
                        }
                    }
                    object = true;
                    break block8;
                }
                catch (2Q q) {
                    throw 5W.a(q);
                }
            }
            object = false;
        }
        return (boolean)object;
    }

    private static boolean 7(char c, int n, int n2, int n3, char c2, int n4, class_1923 class_19232) {
        Object object;
        block8: {
            block10: {
                long l = ((long)c << 48 | (long)c2 << 48 >>> 16 | (long)n4 << 32 >>> 32) ^ b;
                String[] stringArray = 7e.3();
                try {
                    block9: {
                        try {
                            try {
                                try {
                                    object = 5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27732)), (long)l) - n;
                                    if (stringArray != null) break block8;
                                    object = 5W.c("\u00a5", (int)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27733)), (long)l);
                                    if (c < '\u0000') break block8;
                                    if (object > n2) break block9;
                                }
                                catch (2Q q) {
                                    throw 5W.a(q);
                                }
                                object = 5W.c("\u00aa", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27734)), (long)l) - n3;
                                if (stringArray != null) break block8;
                            }
                            catch (2Q q) {
                                throw 5W.a(q);
                            }
                            if (5W.c("\u00a5", (int)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27735)), (long)l) <= n2) break block10;
                        }
                        catch (2Q q) {
                            throw 5W.a(q);
                        }
                    }
                    object = true;
                    break block8;
                }
                catch (2Q q) {
                    throw 5W.a(q);
                }
            }
            object = false;
        }
        return (boolean)object;
    }

    private void 8r(long l) {
        l = b ^ l;
        5W.c("\u00f1", (Object)this, (boolean)5W.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3025)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27736)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27737)), (long)l);
    }

    private void 88(long l) {
        block5: {
            5W w;
            block4: {
                long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27738))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27739));
                String[] stringArray = 7e.3();
                try {
                    try {
                        w = this;
                        if (stringArray != null) break block4;
                        if (5W.c("Z", (Object)5W.c("\u00aa", (Object)w, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27740)), (long)l), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27741)), (long)l) == false) break block5;
                    }
                    catch (2Q q) {
                        throw 5W.a(q);
                    }
                    w = this;
                }
                catch (2Q q) {
                    throw 5W.a(q);
                }
            }
            5W.c("\u00f1", (Object)w, (boolean)5W.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3026)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27742)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27743)), (long)l);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                block12: {
                    a.init(5W.class, 79);
                    5W.b = dev.krypton.d.a(-1999637417342786706L, -3109219438212067818L, MethodHandles.lookup().lookupClass()).a(45925814301049L);
                    var14 = 5W.b ^ 34536499138293L;
                    5W.j = new Object[267];
                    5W.k = new String[267];
                    5W.b();
                    var11_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var14 >>> 56);
                    for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                        v2 = v2;
                        v2[var12_2] = (byte)(var14 << var12_2 * 8 >>> 56);
                    }
                    break block12;
lbl17:
                    // 1 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var13_3 = var11_1.doFinal("\u00fd\rN\u00de\u0000\u009e\u00d2@\u00f9\u00f5\u00c9\u00fe\u009e\u00c6\u0080m".getBytes("ISO-8859-1"));
                ** while (true)
                5W.c = 5W.a(var13_3).intern();
                5W.i = new HashMap<K, V>(13);
                var0_4 = Cipher.getInstance("DES/CBC/NoPadding");
                v3 = SecretKeyFactory.getInstance("DES");
                v4 = new byte[8];
                v5 = v4;
                v4[0] = (byte)(var14 >>> 56);
                for (var1_5 = 1; var1_5 < 8; ++var1_5) {
                    v5 = v5;
                    v5[var1_5] = (byte)(var14 << var1_5 * 8 >>> 56);
                }
                var0_4.init(2, (Key)v3.generateSecret(new DESKeySpec(v5)), new IvParameterSpec(new byte[8]));
                var6_6 = new long[27];
                var3_7 = 0;
                var4_8 = "\u00a9}\u00da\u000b\u00ba\u00bfbA\u00b5\u00a5n\u008cN\u00a3\u00af\u001d`\u00f0a@\u009fl\u00aa\u00ab\u00ecy\u0010@\u000b9\u00c4\u00e0\u00bb\u00f4\u00aaxs\u0005[E\u00b9;\u0096x\u000f\u0017'\u0003*\u0097[\u00b6\u0096\u00b7\u000b\r\u008d\u00f7\u00b5+\u009e\u00f3\u00fa\u00b0.\u0091\u00bac3\u00aem\u00ef\u00defZ\u00e8\u00a3w%\u00d6\u00a1`\u0004\u0097\u0003\u00ad\u00b3\u0095\u00d4\u00e45\u00aa\u000f\u0010n\u008e\u00e7S\u00e6j\u00a1\u009b7)\u00ed\u008f$\u0012\u00de\u00cc\u00f4\u00f4\u00cc\u00ed\u00b0\u0090\u0083\u00f0\u0001\ns\u00d2\f\u00ac\u00ff\u00bb\u0088\u00ba\u00d9s\u00f2\u00d7\u00a1\u00ca-\u00e3\u0000\u0080\u00bd\u009f\u00b1%\u00aeC\u001f\u00c4#\u0095\u0007\u0004\u00de\u000e&\u001f\u0093\u008f\u00f8\u0097\u00ac2\u00e0\u00aen_{\u00dd\u001a\u0011u\th\u00ee\u00dc\u00b5\u00b4F\u00bfs\u0092RoZ\u00a7\u009a\u00023\t#\u00b3\u00c4\u0092\u00e1\u00e7\u001f\u0001\u00a5\u00a4\u0002\u0093\u00f5";
                var5_9 = "\u00a9}\u00da\u000b\u00ba\u00bfbA\u00b5\u00a5n\u008cN\u00a3\u00af\u001d`\u00f0a@\u009fl\u00aa\u00ab\u00ecy\u0010@\u000b9\u00c4\u00e0\u00bb\u00f4\u00aaxs\u0005[E\u00b9;\u0096x\u000f\u0017'\u0003*\u0097[\u00b6\u0096\u00b7\u000b\r\u008d\u00f7\u00b5+\u009e\u00f3\u00fa\u00b0.\u0091\u00bac3\u00aem\u00ef\u00defZ\u00e8\u00a3w%\u00d6\u00a1`\u0004\u0097\u0003\u00ad\u00b3\u0095\u00d4\u00e45\u00aa\u000f\u0010n\u008e\u00e7S\u00e6j\u00a1\u009b7)\u00ed\u008f$\u0012\u00de\u00cc\u00f4\u00f4\u00cc\u00ed\u00b0\u0090\u0083\u00f0\u0001\ns\u00d2\f\u00ac\u00ff\u00bb\u0088\u00ba\u00d9s\u00f2\u00d7\u00a1\u00ca-\u00e3\u0000\u0080\u00bd\u009f\u00b1%\u00aeC\u001f\u00c4#\u0095\u0007\u0004\u00de\u000e&\u001f\u0093\u008f\u00f8\u0097\u00ac2\u00e0\u00aen_{\u00dd\u001a\u0011u\th\u00ee\u00dc\u00b5\u00b4F\u00bfs\u0092RoZ\u00a7\u009a\u00023\t#\u00b3\u00c4\u0092\u00e1\u00e7\u001f\u0001\u00a5\u00a4\u0002\u0093\u00f5".length();
                var2_10 = 0;
                while (true) {
                    var7_11 = var4_8.substring(var2_10, var2_10 += 8).getBytes("ISO-8859-1");
                    v6 = var6_6;
                    v7 = var3_7++;
                    v8 = ((long)var7_11[0] & 255L) << 56 | ((long)var7_11[1] & 255L) << 48 | ((long)var7_11[2] & 255L) << 40 | ((long)var7_11[3] & 255L) << 32 | ((long)var7_11[4] & 255L) << 24 | ((long)var7_11[5] & 255L) << 16 | ((long)var7_11[6] & 255L) << 8 | (long)var7_11[7] & 255L;
                    v9 = -1;
                    break block10;
                    break;
                }
lbl48:
                // 1 sources

                while (true) {
                    v6[v7] = v10;
                    if (var2_10 < var5_9) ** continue;
                    var4_8 = "\u0017n\u00eb\u00f5\u00d6\u00e3\u00dd\u0096\f\u00e7\u00e2\u0002[\u00d8\u00eaO";
                    var5_9 = "\u0017n\u00eb\u00f5\u00d6\u00e3\u00dd\u0096\f\u00e7\u00e2\u0002[\u00d8\u00eaO".length();
                    var2_10 = 0;
                    while (true) {
                        var7_11 = var4_8.substring(var2_10, var2_10 += 8).getBytes("ISO-8859-1");
                        v6 = var6_6;
                        v7 = var3_7++;
                        v8 = ((long)var7_11[0] & 255L) << 56 | ((long)var7_11[1] & 255L) << 48 | ((long)var7_11[2] & 255L) << 40 | ((long)var7_11[3] & 255L) << 32 | ((long)var7_11[4] & 255L) << 24 | ((long)var7_11[5] & 255L) << 16 | ((long)var7_11[6] & 255L) << 8 | (long)var7_11[7] & 255L;
                        v9 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl61:
                // 1 sources

                while (true) {
                    v6[v7] = v10;
                    if (var2_10 < var5_9) ** continue;
                    break block11;
                    break;
                }
            }
            var8_12 = v8;
            var10_13 = var0_4.doFinal(new byte[]{(byte)(var8_12 >>> 56), (byte)(var8_12 >>> 48), (byte)(var8_12 >>> 40), (byte)(var8_12 >>> 32), (byte)(var8_12 >>> 24), (byte)(var8_12 >>> 16), (byte)(var8_12 >>> 8), (byte)var8_12});
            v10 = ((long)var10_13[0] & 255L) << 56 | ((long)var10_13[1] & 255L) << 48 | ((long)var10_13[2] & 255L) << 40 | ((long)var10_13[3] & 255L) << 32 | ((long)var10_13[4] & 255L) << 24 | ((long)var10_13[5] & 255L) << 16 | ((long)var10_13[6] & 255L) << 8 | (long)var10_13[7] & 255L;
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
        5W.d = var6_6;
        5W.e = new Integer[27];
        5W.6e = (int)5W.a("z", (int)15377, (long)(var14 ^ 6245609035349402121L));
        5W.6r = (int)5W.a("z", (int)26847, (long)(var14 ^ 7934835653615908555L));
        5W.6G = (int)5W.a("z", (int)15292, (long)(var14 ^ 9066531505715979680L));
        5W.6W = (int)5W.a("z", (int)15292, (long)(var14 ^ 9066531505715979680L));
        5W.6R = ((CallSite)5W.c("\u00c8", (long)-2371129036971273818L, (long)var14)).length;
        5W.6Q = (int)5W.c("Z", (Object)5W.c("\u00c8", (long)-2368469304803738551L, (long)var14), (long)-2368315358521944593L, (long)var14);
        5W.5 = (int)5W.c("Z", (Object)5W.c("\u00c8", (long)-2361398295797019423L, (long)var14), (long)-2368315358521944593L, (long)var14);
        5W.0 = (int)5W.c("Z", (Object)5W.c("\u00c8", (long)-2369789705353141940L, (long)var14), (long)-2368315358521944593L, (long)var14);
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static native String a(byte[] var0);

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27744))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3027));
        if (e[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = d[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15813)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15814)), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15815), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3028))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3029))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3030))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3031));
            5W.e[n2] = n3;
        }
        return e[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5W.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15816)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15817)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15818)) + methodType.toString(), exception);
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
            case 0 -> 3;
            case 1 -> 51;
            case 2 -> 31;
            case 3 -> 17;
            case 4 -> 58;
            case 5 -> 19;
            case 6 -> 35;
            case 7 -> 38;
            case 8 -> 4;
            case 9 -> 49;
            case 10 -> 20;
            case 11 -> 6;
            case 12 -> 55;
            case 13 -> 28;
            case 14 -> 8;
            case 15 -> 53;
            case 16 -> 5;
            case 17 -> 57;
            case 18 -> 30;
            case 19 -> 21;
            case 20 -> 56;
            case 21 -> 13;
            case 22 -> 12;
            case 23 -> 11;
            case 24 -> 40;
            case 25 -> 14;
            case 26 -> 1;
            case 27 -> 63;
            case 28 -> 43;
            case 29 -> 44;
            case 30 -> 45;
            case 31 -> 59;
            case 32 -> 29;
            case 33 -> 54;
            case 34 -> 41;
            case 35 -> 48;
            case 36 -> 9;
            case 37 -> 15;
            case 38 -> 46;
            case 39 -> 7;
            case 40 -> 52;
            case 41 -> 32;
            case 42 -> 10;
            case 43 -> 2;
            case 44 -> 27;
            case 45 -> 25;
            case 46 -> 61;
            case 47 -> 47;
            case 48 -> 24;
            case 49 -> 60;
            case 50 -> 0;
            case 51 -> 36;
            case 52 -> 23;
            case 53 -> 50;
            case 54 -> 42;
            case 55 -> 18;
            case 56 -> 39;
            case 57 -> 34;
            case 58 -> 62;
            case 59 -> 37;
            case 60 -> 22;
            case 61 -> 26;
            case 62 -> 33;
            default -> 16;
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
        5W.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15819);
        objectArray[1] = Long.TYPE;
        5W.k[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15820);
        objectArray[2] = Boolean.TYPE;
        5W.k[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15821);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15822);
        objectArray[4] = Integer.TYPE;
        5W.k[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15823);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15824);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15825);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15826);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15827);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15828);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15829);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15830);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15831);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15832);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15833);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15834);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15835);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15836);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15837);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15838);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15839);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15840);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15841);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15842);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15843);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15844);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15845);
        objectArray[27] = Void.TYPE;
        5W.k[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15846);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15847);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15848);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15849);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15850);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15851);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15852);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15853);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15854);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15855);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15856);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15857);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15858);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15859);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15860);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15861);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15862);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15863);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15864);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15865);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15866);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15867);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15868);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15869);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15870);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15871);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15872);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15873);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15874);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15875);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15876);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15877);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15878);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15879);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15880);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15881);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15882);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15883);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15884);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15885);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15886);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15887);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15888);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15889);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15890);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15891);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15892);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15893);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15894);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15895);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15896);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15897);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15898);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15899);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15900);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15901);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15902);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15903);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15904);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15905);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15906);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15907);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15908);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15909);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15910);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15911);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15912);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15913);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15914);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15915);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15916);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15917);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15918);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15919);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15920);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15921);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15922);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15923);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15924);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15925);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15926);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15927);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15928);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15929);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15930);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15931);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15932);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15933);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15934);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15935);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15936);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15937);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15938);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15939);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15940);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15941);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15942);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15943);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15944);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15945);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15946);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15947);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15948);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15949);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15950);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15951);
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15952);
        objectArray[134] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15953);
        objectArray[135] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15954);
        objectArray[136] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15955);
        objectArray[137] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15956);
        objectArray[138] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15957);
        objectArray[139] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15958);
        objectArray[140] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15959);
        objectArray[141] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15960);
        objectArray[142] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15961);
        objectArray[143] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15962);
        objectArray[144] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15963);
        objectArray[145] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15964);
        objectArray[146] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15965);
        objectArray[147] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15966);
        objectArray[148] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15967);
        objectArray[149] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15968);
        objectArray[150] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15969);
        objectArray[151] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15970);
        objectArray[152] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15971);
        objectArray[153] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15972);
        objectArray[154] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15973);
        objectArray[155] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15974);
        objectArray[156] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15975);
        objectArray[157] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15976);
        objectArray[158] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15977);
        objectArray[159] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15978);
        objectArray[160] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15979);
        objectArray[161] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15980);
        objectArray[162] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15981);
        objectArray[163] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15982);
        objectArray[164] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15983);
        objectArray[165] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15984);
        objectArray[166] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15985);
        objectArray[167] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15986);
        objectArray[168] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15987);
        objectArray[169] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15988);
        objectArray[170] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15989);
        objectArray[171] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15990);
        objectArray[172] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15991);
        objectArray[173] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15992);
        objectArray[174] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15993);
        objectArray[175] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15994);
        objectArray[176] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15995);
        objectArray[177] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15996);
        objectArray[178] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15997);
        objectArray[179] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15998);
        objectArray[180] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 15999);
        objectArray[181] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16000);
        objectArray[182] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16001);
        objectArray[183] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16002);
        objectArray[184] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16003);
        objectArray[185] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16004);
        objectArray[186] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16005);
        objectArray[187] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16006);
        objectArray[188] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16007);
        objectArray[189] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16008);
        objectArray[190] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16009);
        objectArray[191] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16010);
        objectArray[192] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16011);
        objectArray[193] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16012);
        objectArray[194] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16013);
        objectArray[195] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16014);
        objectArray[196] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16015);
        objectArray[197] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16016);
        objectArray[198] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16017);
        objectArray[199] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16018);
        objectArray[200] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16019);
        objectArray[201] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16020);
        objectArray[202] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16021);
        objectArray[203] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16022);
        objectArray[204] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16023);
        objectArray[205] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16024);
        objectArray[206] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16025);
        objectArray[207] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16026);
        objectArray[208] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16027);
        objectArray[209] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16028);
        objectArray[210] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16029);
        objectArray[211] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16030);
        objectArray[212] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16031);
        objectArray[213] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16032);
        objectArray[214] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16033);
        objectArray[215] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16034);
        objectArray[216] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16035);
        objectArray[217] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16036);
        objectArray[218] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16037);
        objectArray[219] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16038);
        objectArray[220] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16039);
        objectArray[221] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16040);
        objectArray[222] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16041);
        objectArray[223] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16042);
        objectArray[224] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16043);
        objectArray[225] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16044);
        objectArray[226] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16045);
        objectArray[227] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16046);
        objectArray[228] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16047);
        objectArray[229] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16048);
        objectArray[230] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16049);
        objectArray[231] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16050);
        objectArray[232] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16051);
        objectArray[233] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16052);
        objectArray[234] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16053);
        objectArray[235] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16054);
        objectArray[236] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16055);
        objectArray[237] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16056);
        objectArray[238] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16057);
        objectArray[239] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16058);
        objectArray[240] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16059);
        objectArray[241] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16060);
        objectArray[242] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16061);
        objectArray[243] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16062);
        objectArray[244] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16063);
        objectArray[245] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16064);
        objectArray[246] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16065);
        objectArray[247] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16066);
        objectArray[248] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16067);
        objectArray[249] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16068);
        objectArray[250] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16069);
        objectArray[251] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16070);
        objectArray[252] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16071);
        objectArray[253] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16072);
        objectArray[254] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16073);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3032)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16074);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3033)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16075);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3034)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16076);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3035)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16077);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3036)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16078);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3037)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16079);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3038)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16080);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3039)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16081);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3040)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16082);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3041)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16083);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3042)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16084);
        Object[] objectArray2 = objectArray;
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5W.class, 3043)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16085);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5W.e(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                5W.j[n] = clazz = Class.forName(k[n]);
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
        int n = 5W.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = 5W.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5W.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5W.c(clazz3, string2, clazz2)) != null) {
                    5W.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5W.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5W.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16086))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5W.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27745), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16087)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5W.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5W.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5W.e(l, l2);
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
                clazz3 = 5W.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5W.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5W.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5W.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16088))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5W.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27746), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5W.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5W.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16089))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5W.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5W.class, 27747), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16090)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16091));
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
            if (c == '\u00aa' || c == '\u00f1' || c == '\u00c8' || c == '\u00e1') {
                field = 5W.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00aa' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f1' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5W.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Z' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00a5' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16092)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16093)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16094)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5W.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16095)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16096)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5W.class, 16097)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5W.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5W.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

