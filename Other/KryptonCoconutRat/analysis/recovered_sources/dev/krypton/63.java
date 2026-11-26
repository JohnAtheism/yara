/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.1;
import dev.krypton.20;
import dev.krypton.24;
import dev.krypton.25;
import dev.krypton.2Q;
import dev.krypton.2a;
import dev.krypton.3T;
import dev.krypton.4X;
import dev.krypton.4a;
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
import net.minecraft.class_1297;
import net.minecraft.class_310;
import net.minecraft.class_4076;
import net.minecraft.class_5498;
import org.joml.Vector3d;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 63
extends 5u {
    private static 63 84;
    public final Vector3d 6;
    public final Vector3d 8;
    private 4X 8m;
    private 4j 8p;
    public float 82;
    public float 8Q;
    public float 8A;
    public float 8D;
    private class_5498 8W;
    private double 8b;
    private boolean 8j;
    private boolean 8T;
    private boolean 8y;
    private boolean 3;
    private boolean 0;
    private boolean 2;
    private boolean 5;
    private boolean 86;
    private boolean 8u;
    private boolean 1;
    private boolean 4;
    private boolean 9;
    private static final long b;
    private static final String c;
    private static final long[] d;
    private static final Integer[] e;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;
    private static transient /* synthetic */ String GTanAasrgz = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 63(int n, short s, short s2) {
        long l = ((long)n << 32 | (long)s << 48 >>> 32 | (long)s2 << 48 >>> 48) ^ b;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33705))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33706));
        super(l2);
        this.6 = new Vector3d();
        this.8 = new Vector3d();
    }

    public static 63 8(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        return 63.c("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33707)), (long)l);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @Override
    public native void 3();

    private void 6z(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33708))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33709));
        63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33710)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33711)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33712)), (long)l), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33713)), (long)l);
        63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33714)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33715)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33716)), (long)l), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33717)), (long)l);
        63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33718)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33719)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33720)), (long)l), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33721)), (long)l);
        63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33722)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33723)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33724)), (long)l), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33725)), (long)l);
        63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33726)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33727)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33728)), (long)l), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33729)), (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = false;
        63.c("H", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33730)), (long)l);
    }

    @3T
    public void 4(2a a2) {
        long l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33731));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33732))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33733));
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        63.c("\u00d8", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33734)), (long)l);
        63.c("\u00d8", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33735)), (long)l), (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33736)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33737)), (long)l);
        63.c("\u00ce", (Object)this, (float)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33738)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33739)), (long)l);
        63.c("\u00ce", (Object)this, (float)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33740)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33741)), (long)l);
    }

    @3T
    public void 7(4a a2) {
        63 v32;
        double d2;
        double d3;
        double d4;
        0Z[] zArray;
        long l;
        block90: {
            block91: {
                double d5;
                block89: {
                    CallSite callSite;
                    block87: {
                        block88: {
                            Object object;
                            block85: {
                                Object object2;
                                block86: {
                                    63 v25;
                                    CallSite callSite2;
                                    block83: {
                                        block84: {
                                            Object object3;
                                            block81: {
                                                block82: {
                                                    63 v21;
                                                    CallSite callSite3;
                                                    block79: {
                                                        block80: {
                                                            Object object4;
                                                            block77: {
                                                                block78: {
                                                                    block65: {
                                                                        63 v0;
                                                                        block76: {
                                                                            block74: {
                                                                                block75: {
                                                                                    block72: {
                                                                                        block73: {
                                                                                            block70: {
                                                                                                block71: {
                                                                                                    block68: {
                                                                                                        block69: {
                                                                                                            block66: {
                                                                                                                block67: {
                                                                                                                    block64: {
                                                                                                                        long l2;
                                                                                                                        block62: {
                                                                                                                            block63: {
                                                                                                                                block60: {
                                                                                                                                    block61: {
                                                                                                                                        l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33742));
                                                                                                                                        l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33743))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33744));
                                                                                                                                        zArray = dev.krypton.1.6();
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                v0 = this;
                                                                                                                                                if (zArray == null) break block60;
                                                                                                                                                if (63.c("\u00d8", (Object)63.c("\u00d8", (Object)63.c("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33745)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33746)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33747)), (long)l) == false) break block61;
                                                                                                                                            }
                                                                                                                                            catch (2Q q) {
                                                                                                                                                throw 63.a(q);
                                                                                                                                            }
                                                                                                                                            63.c("\u00ce", (Object)63.c("\u00d8", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33748)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33749)), (long)l), (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33750)), (long)l);
                                                                                                                                        }
                                                                                                                                        catch (2Q q) {
                                                                                                                                            throw 63.a(q);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    v0 = this;
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        if (zArray == null) break block62;
                                                                                                                                        if (63.c("\u00d8", (Object)63.c("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33751)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33752)), (long)l) != false) break block63;
                                                                                                                                    }
                                                                                                                                    catch (2Q q) {
                                                                                                                                        throw 63.a(q);
                                                                                                                                    }
                                                                                                                                    63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33753)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33754)), (long)l), (Object)63.c("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33755)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33756)), (long)l);
                                                                                                                                }
                                                                                                                                catch (2Q q) {
                                                                                                                                    throw 63.a(q);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            v0 = this;
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                if (zArray == null) break block64;
                                                                                                                                if (63.c("\u00d8", (Object)63.c("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33757)), (long)l), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33758)), (long)l) == false) break block65;
                                                                                                                            }
                                                                                                                            catch (2Q q) {
                                                                                                                                throw 63.a(q);
                                                                                                                            }
                                                                                                                            v0 = this;
                                                                                                                        }
                                                                                                                        catch (2Q q) {
                                                                                                                            throw 63.a(q);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            if (zArray == null) break block66;
                                                                                                                            if (63.c("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33759)), (long)l) == false) break block67;
                                                                                                                        }
                                                                                                                        catch (2Q q) {
                                                                                                                            throw 63.a(q);
                                                                                                                        }
                                                                                                                        63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33760)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33761)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33762)), (long)l), (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33763)), (long)l);
                                                                                                                    }
                                                                                                                    catch (2Q q) {
                                                                                                                        throw 63.a(q);
                                                                                                                    }
                                                                                                                }
                                                                                                                v0 = this;
                                                                                                            }
                                                                                                            try {
                                                                                                                try {
                                                                                                                    if (zArray == null) break block68;
                                                                                                                    if (63.c("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33764)), (long)l) == false) break block69;
                                                                                                                }
                                                                                                                catch (2Q q) {
                                                                                                                    throw 63.a(q);
                                                                                                                }
                                                                                                                63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33765)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33766)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33767)), (long)l), (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33768)), (long)l);
                                                                                                            }
                                                                                                            catch (2Q q) {
                                                                                                                throw 63.a(q);
                                                                                                            }
                                                                                                        }
                                                                                                        v0 = this;
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            if (zArray == null) break block70;
                                                                                                            if (63.c("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33769)), (long)l) == false) break block71;
                                                                                                        }
                                                                                                        catch (2Q q) {
                                                                                                            throw 63.a(q);
                                                                                                        }
                                                                                                        63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33770)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33771)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33772)), (long)l), (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33773)), (long)l);
                                                                                                    }
                                                                                                    catch (2Q q) {
                                                                                                        throw 63.a(q);
                                                                                                    }
                                                                                                }
                                                                                                v0 = this;
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    if (zArray == null) break block72;
                                                                                                    if (63.c("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33774)), (long)l) == false) break block73;
                                                                                                }
                                                                                                catch (2Q q) {
                                                                                                    throw 63.a(q);
                                                                                                }
                                                                                                63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33775)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33776)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33777)), (long)l), (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33778)), (long)l);
                                                                                            }
                                                                                            catch (2Q q) {
                                                                                                throw 63.a(q);
                                                                                            }
                                                                                        }
                                                                                        v0 = this;
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            if (zArray == null) break block74;
                                                                                            if (63.c("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33779)), (long)l) == false) break block75;
                                                                                        }
                                                                                        catch (2Q q) {
                                                                                            throw 63.a(q);
                                                                                        }
                                                                                        63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33780)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33781)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33782)), (long)l), (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33783)), (long)l);
                                                                                    }
                                                                                    catch (2Q q) {
                                                                                        throw 63.a(q);
                                                                                    }
                                                                                }
                                                                                v0 = this;
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    if (zArray == null) break block76;
                                                                                    if (63.c("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33784)), (long)l) == false) break block65;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 63.a(q);
                                                                                }
                                                                                v0 = this;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 63.a(q);
                                                                            }
                                                                        }
                                                                        63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33785)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33786)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33787)), (long)l), (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33788)), (long)l);
                                                                    }
                                                                    callSite3 = 63.c("H", (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 63.class, 426)), (float)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33789)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33790)), (long)l);
                                                                    callSite2 = 63.c("H", (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 63.class, 427)), (float)(63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33791)), (long)l) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 63.class, 428))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33792)), (long)l);
                                                                    d4 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 63.class, 2105);
                                                                    d3 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 63.class, 2106);
                                                                    d2 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 63.class, 2107);
                                                                    d5 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 63.class, 2108);
                                                                    try {
                                                                        object4 = 63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33793)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33794)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33795)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33796)), (long)l);
                                                                        if (zArray == null) break block77;
                                                                        if (object4 == false) break block78;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 63.a(q);
                                                                    }
                                                                    d5 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 63.class, 2109);
                                                                }
                                                                object4 = false;
                                                            }
                                                            object2 = object4;
                                                            try {
                                                                v21 = this;
                                                                if (zArray == null) break block79;
                                                                if (63.c("t", (Object)v21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33797)), (long)l) == false) break block80;
                                                            }
                                                            catch (2Q q) {
                                                                throw 63.a(q);
                                                            }
                                                            d4 += 63.c("t", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33798)), (long)l) * d5 * 63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33799)), (long)l);
                                                            d2 += 63.c("t", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33800)), (long)l) * d5 * 63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33801)), (long)l);
                                                            object2 = true;
                                                        }
                                                        v21 = this;
                                                    }
                                                    try {
                                                        object3 = 63.c("t", (Object)v21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33802)), (long)l);
                                                        if (zArray == null) break block81;
                                                        if (object3 == false) break block82;
                                                    }
                                                    catch (2Q q) {
                                                        throw 63.a(q);
                                                    }
                                                    d4 -= 63.c("t", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33803)), (long)l) * d5 * 63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33804)), (long)l);
                                                    d2 -= 63.c("t", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33805)), (long)l) * d5 * 63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33806)), (long)l);
                                                    object2 = true;
                                                }
                                                object3 = false;
                                            }
                                            object = object3;
                                            try {
                                                v25 = this;
                                                if (zArray == null) break block83;
                                                if (63.c("t", (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33807)), (long)l) == false) break block84;
                                            }
                                            catch (2Q q) {
                                                throw 63.a(q);
                                            }
                                            d4 += 63.c("t", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33808)), (long)l) * d5 * 63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33809)), (long)l);
                                            d2 += 63.c("t", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33810)), (long)l) * d5 * 63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33811)), (long)l);
                                            object = true;
                                        }
                                        v25 = this;
                                    }
                                    try {
                                        callSite = 63.c("t", (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33812)), (long)l);
                                        if (zArray == null) break block85;
                                        if (callSite == false) break block86;
                                    }
                                    catch (2Q q) {
                                        throw 63.a(q);
                                    }
                                    d4 -= 63.c("t", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33813)), (long)l) * d5 * 63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33814)), (long)l);
                                    d2 -= 63.c("t", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33815)), (long)l) * d5 * 63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33816)), (long)l);
                                    object = true;
                                }
                                callSite = object2;
                            }
                            try {
                                try {
                                    try {
                                        if (zArray == null) break block87;
                                        if (callSite == false) break block88;
                                    }
                                    catch (2Q q) {
                                        throw 63.a(q);
                                    }
                                    callSite = object;
                                    if (zArray == null) break block87;
                                }
                                catch (2Q q) {
                                    throw 63.a(q);
                                }
                                if (callSite == false) break block88;
                            }
                            catch (2Q q) {
                                throw 63.a(q);
                            }
                            double d6 = ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 63.class, 2110)) / 63.c("H", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 63.class, 2111)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33817)), (long)l);
                            d4 *= d6;
                            d2 *= d6;
                        }
                        try {
                            v32 = this;
                            if (zArray == null) break block89;
                            callSite = 63.c("t", (Object)v32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33818)), (long)l);
                        }
                        catch (2Q q) {
                            throw 63.a(q);
                        }
                    }
                    if (callSite != false) {
                        d3 += d5 * 63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33819)), (long)l);
                    }
                    v32 = this;
                }
                try {
                    if (zArray == null) break block90;
                    if (63.c("t", (Object)v32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33820)), (long)l) == false) break block91;
                }
                catch (2Q q) {
                    throw 63.a(q);
                }
                d3 -= d5 * 63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33821)), (long)l);
            }
            63.c("\u00d8", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33822)), (long)l), (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33823)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33824)), (long)l);
            v32 = this;
        }
        try {
            63.c("\u00d8", (Object)63.c("t", (Object)v32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33825)), (long)l), (double)(63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33826)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33827)), (long)l) + d4), (double)(63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33828)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33829)), (long)l) + d3), (double)(63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33830)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33831)), (long)l) + d2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33832)), (long)l);
            if (zArray == null) {
                0Z.7(new String[3]);
            }
        }
        catch (2Q q) {
            throw 63.a(q);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @3T
    public void 3(24 var1_1) {
        block66: {
            block79: {
                block80: {
                    block81: {
                        block76: {
                            block77: {
                                block78: {
                                    block73: {
                                        block74: {
                                            block75: {
                                                block70: {
                                                    block71: {
                                                        block72: {
                                                            block67: {
                                                                block68: {
                                                                    block69: {
                                                                        block63: {
                                                                            block64: {
                                                                                block65: {
                                                                                    block61: {
                                                                                        block62: {
                                                                                            v0 = var2_2 = 63.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33833));
                                                                                            var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33834))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33835));
                                                                                            var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33836))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33837));
                                                                                            var8_5 = dev.krypton.1.6();
                                                                                            try {
                                                                                                try {
                                                                                                    v1 /* !! */  = 63.a("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 63.class, 3796)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33838)) ^ var2_2));
                                                                                                    if (var8_5 == null) break block61;
                                                                                                    v2 = new Object[2];
                                                                                                    v2[1] = var4_3;
                                                                                                    v2[0] = (int)v1 /* !! */ ;
                                                                                                    if (63.c("H", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33839)), (long)var2_2) == false) break block62;
                                                                                                }
                                                                                                catch (2Q v3) {
                                                                                                    throw 63.a(v3);
                                                                                                }
                                                                                                return;
                                                                                            }
                                                                                            catch (2Q v4) {
                                                                                                throw 63.a(v4);
                                                                                            }
                                                                                        }
                                                                                        v1 /* !! */  = (CallSite)true;
                                                                                    }
                                                                                    var9_6 = v1 /* !! */ ;
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                v5 = 63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33840)), (long)var2_2);
                                                                                                if (var8_5 == null) break block63;
                                                                                                if (63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33841)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33842)), (long)var2_2), (Object)63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33843)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33844)), (long)var2_2) != false) {
                                                                                                }
                                                                                                ** GOTO lbl54
                                                                                            }
                                                                                            catch (2Q v6) {
                                                                                                throw 63.a(v6);
                                                                                            }
                                                                                            v7 = this;
                                                                                            v8 /* !! */  = 63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33845)), (long)var2_2);
                                                                                            if (var8_5 == null) break block64;
                                                                                        }
                                                                                        catch (2Q v9) {
                                                                                            throw 63.a(v9);
                                                                                        }
                                                                                        if (v8 /* !! */  == false) break block65;
                                                                                    }
                                                                                    catch (2Q v10) {
                                                                                        throw 63.a(v10);
                                                                                    }
                                                                                    v8 /* !! */  = (CallSite)true;
                                                                                    break block64;
                                                                                }
                                                                                v8 /* !! */  = (CallSite)false;
                                                                            }
                                                                            try {
                                                                                63.c("\u00ce", (Object)v7, (boolean)v8 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33846)), (long)var2_2);
                                                                                63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33847)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33848)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33849)), (long)var2_2), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33850)), (long)var2_2);
                                                                                if (var8_5 != null) break block66;
lbl54:
                                                                                // 2 sources

                                                                                v5 = 63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33851)), (long)var2_2);
                                                                            }
                                                                            catch (2Q v11) {
                                                                                throw 63.a(v11);
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    v12 = 63.c("t", (Object)63.c("t", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33852)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33853)), (long)var2_2);
                                                                                    v13 = 63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33854)), (long)var2_2);
                                                                                    if (var8_5 == null) break block67;
                                                                                    if (63.c("\u00d8", (Object)v12, (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33855)), (long)var2_2) != false) {
                                                                                    }
                                                                                    ** GOTO lbl89
                                                                                }
                                                                                catch (2Q v14) {
                                                                                    throw 63.a(v14);
                                                                                }
                                                                                v15 = this;
                                                                                v16 /* !! */  = 63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33856)), (long)var2_2);
                                                                                if (var8_5 == null) break block68;
                                                                            }
                                                                            catch (2Q v17) {
                                                                                throw 63.a(v17);
                                                                            }
                                                                            if (v16 /* !! */  == false) break block69;
                                                                        }
                                                                        catch (2Q v18) {
                                                                            throw 63.a(v18);
                                                                        }
                                                                        v16 /* !! */  = (CallSite)true;
                                                                        break block68;
                                                                    }
                                                                    v16 /* !! */  = (CallSite)false;
                                                                }
                                                                try {
                                                                    63.c("\u00ce", (Object)v15, (boolean)v16 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33857)), (long)var2_2);
                                                                    63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33858)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33859)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33860)), (long)var2_2), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33861)), (long)var2_2);
                                                                    if (var8_5 != null) break block66;
lbl89:
                                                                    // 2 sources

                                                                    v12 = 63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33862)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33863)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33864)), (long)var2_2);
                                                                    v13 = 63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33865)), (long)var2_2);
                                                                }
                                                                catch (2Q v19) {
                                                                    throw 63.a(v19);
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (var8_5 == null) break block70;
                                                                        if (63.c("\u00d8", (Object)v12, (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33866)), (long)var2_2) != false) {
                                                                        }
                                                                        ** GOTO lbl124
                                                                    }
                                                                    catch (2Q v20) {
                                                                        throw 63.a(v20);
                                                                    }
                                                                    v21 = this;
                                                                    v22 /* !! */  = 63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33867)), (long)var2_2);
                                                                    if (var8_5 == null) break block71;
                                                                }
                                                                catch (2Q v23) {
                                                                    throw 63.a(v23);
                                                                }
                                                                if (v22 /* !! */  == false) break block72;
                                                            }
                                                            catch (2Q v24) {
                                                                throw 63.a(v24);
                                                            }
                                                            v22 /* !! */  = (CallSite)true;
                                                            break block71;
                                                        }
                                                        v22 /* !! */  = (CallSite)false;
                                                    }
                                                    try {
                                                        try {
                                                            63.c("\u00ce", (Object)v21, (boolean)v22 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33868)), (long)var2_2);
                                                            63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33869)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33870)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33871)), (long)var2_2), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33872)), (long)var2_2);
                                                            if (var8_5 != null) break block66;
lbl124:
                                                            // 2 sources

                                                            v25 = 63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33873)), (long)var2_2);
                                                            if (var8_5 == null) break block73;
                                                        }
                                                        catch (2Q v26) {
                                                            throw 63.a(v26);
                                                        }
                                                        v12 = 63.c("t", (Object)63.c("t", (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33874)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33875)), (long)var2_2);
                                                        v13 = 63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33876)), (long)var2_2);
                                                    }
                                                    catch (2Q v27) {
                                                        throw 63.a(v27);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (63.c("\u00d8", (Object)v12, (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33877)), (long)var2_2) != false) {
                                                            v28 = this;
                                                            v29 /* !! */  = 63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33878)), (long)var2_2);
                                                            if (var8_5 == null) break block74;
                                                        }
                                                        ** GOTO lbl158
                                                    }
                                                    catch (2Q v30) {
                                                        throw 63.a(v30);
                                                    }
                                                    if (v29 /* !! */  == false) break block75;
                                                }
                                                catch (2Q v31) {
                                                    throw 63.a(v31);
                                                }
                                                v29 /* !! */  = (CallSite)true;
                                                break block74;
                                            }
                                            v29 /* !! */  = (CallSite)false;
                                        }
                                        try {
                                            63.c("\u00ce", (Object)v28, (boolean)v29 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33879)), (long)var2_2);
                                            63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33880)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33881)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33882)), (long)var2_2), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33883)), (long)var2_2);
                                            if (var8_5 != null) break block66;
lbl158:
                                            // 2 sources

                                            v25 = 63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33884)), (long)var2_2);
                                        }
                                        catch (2Q v32) {
                                            throw 63.a(v32);
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                if (var8_5 == null) break block76;
                                                if (63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33885)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33886)), (long)var2_2), (Object)63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33887)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33888)), (long)var2_2) != false) {
                                                }
                                                ** GOTO lbl191
                                            }
                                            catch (2Q v33) {
                                                throw 63.a(v33);
                                            }
                                            v34 = this;
                                            v35 /* !! */  = 63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33889)), (long)var2_2);
                                            if (var8_5 == null) break block77;
                                        }
                                        catch (2Q v36) {
                                            throw 63.a(v36);
                                        }
                                        if (v35 /* !! */  == false) break block78;
                                    }
                                    catch (2Q v37) {
                                        throw 63.a(v37);
                                    }
                                    v35 /* !! */  = (CallSite)true;
                                    break block77;
                                }
                                v35 /* !! */  = (CallSite)false;
                            }
                            try {
                                63.c("\u00ce", (Object)v34, (boolean)v35 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33890)), (long)var2_2);
                                63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33891)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33892)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33893)), (long)var2_2), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33894)), (long)var2_2);
                                if (var8_5 != null) break block66;
lbl191:
                                // 2 sources

                                v25 = 63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33895)), (long)var2_2);
                            }
                            catch (2Q v38) {
                                throw 63.a(v38);
                            }
                        }
                        try {
                            try {
                                try {
                                    v39 /* !! */  = 63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33896)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33897)), (long)var2_2), (Object)63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33898)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33899)), (long)var2_2);
                                    if (var8_5 == null) break block79;
                                    if (v39 /* !! */  != false) {
                                    }
                                    ** GOTO lbl229
                                }
                                catch (2Q v40) {
                                    throw 63.a(v40);
                                }
                                v41 = this;
                                v42 /* !! */  = 63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33900)), (long)var2_2);
                                if (var8_5 == null) break block80;
                            }
                            catch (2Q v43) {
                                throw 63.a(v43);
                            }
                            if (v42 /* !! */  == false) break block81;
                        }
                        catch (2Q v44) {
                            throw 63.a(v44);
                        }
                        v42 /* !! */  = (CallSite)true;
                        break block80;
                    }
                    v42 /* !! */  = (CallSite)false;
                }
                try {
                    63.c("\u00ce", (Object)v41, (boolean)v42 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33901)), (long)var2_2);
                    v45 = new Object[2];
                    v45[1] = var6_4;
                    v45[0] = false;
                    63.c("H", (Object)v45, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33902)), (long)var2_2);
                    if (var8_5 != null) break block66;
lbl229:
                    // 2 sources

                    v39 /* !! */  = (CallSite)false;
                }
                catch (2Q v46) {
                    throw 63.a(v46);
                }
            }
            var9_6 = v39 /* !! */ ;
        }
        try {
            if (var9_6 != false) {
                63.c("\u00d8", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33903)), (long)var2_2);
            }
        }
        catch (2Q v47) {
            throw 63.a(v47);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @3T
    public void 3(25 var1_1) {
        block60: {
            block73: {
                block74: {
                    block75: {
                        block70: {
                            block71: {
                                block72: {
                                    block67: {
                                        block68: {
                                            block69: {
                                                block64: {
                                                    block65: {
                                                        block66: {
                                                            block61: {
                                                                block62: {
                                                                    block63: {
                                                                        block57: {
                                                                            block58: {
                                                                                block59: {
                                                                                    var2_2 = 63.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33904));
                                                                                    var4_3 = (var2_2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33905))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33906));
                                                                                    var6_4 = dev.krypton.1.6();
                                                                                    var7_5 /* !! */  = true;
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                v0 = 63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33907)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33908)), (long)var2_2);
                                                                                                if (var6_4 == null) break block57;
                                                                                                if (63.c("\u00d8", (Object)63.c("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33909)), (long)var2_2), (Object)63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33910)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33911)), (long)var2_2) != false) {
                                                                                                }
                                                                                                ** GOTO lbl35
                                                                                            }
                                                                                            catch (2Q v1) {
                                                                                                throw 63.a(v1);
                                                                                            }
                                                                                            v2 = this;
                                                                                            v3 /* !! */  = 63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33912)), (long)var2_2);
                                                                                            if (var6_4 == null) break block58;
                                                                                        }
                                                                                        catch (2Q v4) {
                                                                                            throw 63.a(v4);
                                                                                        }
                                                                                        if (v3 /* !! */  == false) break block59;
                                                                                    }
                                                                                    catch (2Q v5) {
                                                                                        throw 63.a(v5);
                                                                                    }
                                                                                    v3 /* !! */  = (CallSite)true;
                                                                                    break block58;
                                                                                }
                                                                                v3 /* !! */  = (CallSite)false;
                                                                            }
                                                                            try {
                                                                                63.c("\u00ce", (Object)v2, (boolean)v3 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33913)), (long)var2_2);
                                                                                63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33914)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33915)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33916)), (long)var2_2), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33917)), (long)var2_2);
                                                                                if (var6_4 != null) break block60;
lbl35:
                                                                                // 2 sources

                                                                                v0 = 63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33918)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33919)), (long)var2_2);
                                                                            }
                                                                            catch (2Q v6) {
                                                                                throw 63.a(v6);
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    v7 = 63.c("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33920)), (long)var2_2);
                                                                                    if (var6_4 == null) break block61;
                                                                                    if (63.c("\u00d8", (Object)v7, (Object)63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33921)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33922)), (long)var2_2) != false) {
                                                                                    }
                                                                                    ** GOTO lbl69
                                                                                }
                                                                                catch (2Q v8) {
                                                                                    throw 63.a(v8);
                                                                                }
                                                                                v9 = this;
                                                                                v10 /* !! */  = 63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33923)), (long)var2_2);
                                                                                if (var6_4 == null) break block62;
                                                                            }
                                                                            catch (2Q v11) {
                                                                                throw 63.a(v11);
                                                                            }
                                                                            if (v10 /* !! */  == false) break block63;
                                                                        }
                                                                        catch (2Q v12) {
                                                                            throw 63.a(v12);
                                                                        }
                                                                        v10 /* !! */  = (CallSite)true;
                                                                        break block62;
                                                                    }
                                                                    v10 /* !! */  = (CallSite)false;
                                                                }
                                                                try {
                                                                    63.c("\u00ce", (Object)v9, (boolean)v10 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33924)), (long)var2_2);
                                                                    63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33925)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33926)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33927)), (long)var2_2), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33928)), (long)var2_2);
                                                                    if (var6_4 != null) break block60;
lbl69:
                                                                    // 2 sources

                                                                    v7 = 63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33929)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33930)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33931)), (long)var2_2);
                                                                }
                                                                catch (2Q v13) {
                                                                    throw 63.a(v13);
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        v14 = 63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33932)), (long)var2_2);
                                                                        if (var6_4 == null) break block64;
                                                                        if (63.c("\u00d8", (Object)v7, (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33933)), (long)var2_2) != false) {
                                                                        }
                                                                        ** GOTO lbl104
                                                                    }
                                                                    catch (2Q v15) {
                                                                        throw 63.a(v15);
                                                                    }
                                                                    v16 = this;
                                                                    v17 /* !! */  = 63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33934)), (long)var2_2);
                                                                    if (var6_4 == null) break block65;
                                                                }
                                                                catch (2Q v18) {
                                                                    throw 63.a(v18);
                                                                }
                                                                if (v17 /* !! */  == false) break block66;
                                                            }
                                                            catch (2Q v19) {
                                                                throw 63.a(v19);
                                                            }
                                                            v17 /* !! */  = (CallSite)true;
                                                            break block65;
                                                        }
                                                        v17 /* !! */  = (CallSite)false;
                                                    }
                                                    try {
                                                        try {
                                                            63.c("\u00ce", (Object)v16, (boolean)v17 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33935)), (long)var2_2);
                                                            63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33936)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33937)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33938)), (long)var2_2), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33939)), (long)var2_2);
                                                            if (var6_4 != null) break block60;
lbl104:
                                                            // 2 sources

                                                            v20 = 63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33940)), (long)var2_2);
                                                            if (var6_4 == null) break block67;
                                                        }
                                                        catch (2Q v21) {
                                                            throw 63.a(v21);
                                                        }
                                                        v7 = 63.c("t", (Object)63.c("t", (Object)v20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33941)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33942)), (long)var2_2);
                                                        v14 = 63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33943)), (long)var2_2);
                                                    }
                                                    catch (2Q v22) {
                                                        throw 63.a(v22);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (63.c("\u00d8", (Object)v7, (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33944)), (long)var2_2) != false) {
                                                            v23 = this;
                                                            v24 /* !! */  = 63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33945)), (long)var2_2);
                                                            if (var6_4 == null) break block68;
                                                        }
                                                        ** GOTO lbl138
                                                    }
                                                    catch (2Q v25) {
                                                        throw 63.a(v25);
                                                    }
                                                    if (v24 /* !! */  == false) break block69;
                                                }
                                                catch (2Q v26) {
                                                    throw 63.a(v26);
                                                }
                                                v24 /* !! */  = (CallSite)true;
                                                break block68;
                                            }
                                            v24 /* !! */  = (CallSite)false;
                                        }
                                        try {
                                            63.c("\u00ce", (Object)v23, (boolean)v24 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33946)), (long)var2_2);
                                            63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33947)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33948)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33949)), (long)var2_2), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33950)), (long)var2_2);
                                            if (var6_4 != null) break block60;
lbl138:
                                            // 2 sources

                                            v20 = 63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33951)), (long)var2_2);
                                        }
                                        catch (2Q v27) {
                                            throw 63.a(v27);
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                v28 = 63.c("t", (Object)v20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33952)), (long)var2_2);
                                                if (var6_4 == null) break block70;
                                                if (63.c("\u00d8", (Object)63.c("t", (Object)v28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33953)), (long)var2_2), (Object)63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33954)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33955)), (long)var2_2) != false) {
                                                }
                                                ** GOTO lbl172
                                            }
                                            catch (2Q v29) {
                                                throw 63.a(v29);
                                            }
                                            v30 = this;
                                            v31 /* !! */  = 63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33956)), (long)var2_2);
                                            if (var6_4 == null) break block71;
                                        }
                                        catch (2Q v32) {
                                            throw 63.a(v32);
                                        }
                                        if (v31 /* !! */  == false) break block72;
                                    }
                                    catch (2Q v33) {
                                        throw 63.a(v33);
                                    }
                                    v31 /* !! */  = (CallSite)true;
                                    break block71;
                                }
                                v31 /* !! */  = (CallSite)false;
                            }
                            try {
                                63.c("\u00ce", (Object)v30, (boolean)v31 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33957)), (long)var2_2);
                                63.c("\u00d8", (Object)63.c("t", (Object)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33958)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33959)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33960)), (long)var2_2), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33961)), (long)var2_2);
                                if (var6_4 != null) break block60;
lbl172:
                                // 2 sources

                                v28 = 63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33962)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33963)), (long)var2_2);
                            }
                            catch (2Q v34) {
                                throw 63.a(v34);
                            }
                        }
                        try {
                            try {
                                try {
                                    v35 /* !! */  = 63.c("\u00d8", (Object)63.c("t", (Object)v28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33964)), (long)var2_2), (Object)63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33965)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33966)), (long)var2_2);
                                    if (var6_4 == null) break block73;
                                    if (v35 /* !! */  != false) {
                                    }
                                    ** GOTO lbl210
                                }
                                catch (2Q v36) {
                                    throw 63.a(v36);
                                }
                                v37 = this;
                                v38 /* !! */  = 63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33967)), (long)var2_2);
                                if (var6_4 == null) break block74;
                            }
                            catch (2Q v39) {
                                throw 63.a(v39);
                            }
                            if (v38 /* !! */  == false) break block75;
                        }
                        catch (2Q v40) {
                            throw 63.a(v40);
                        }
                        v38 /* !! */  = (CallSite)true;
                        break block74;
                    }
                    v38 /* !! */  = (CallSite)false;
                }
                try {
                    63.c("\u00ce", (Object)v37, (boolean)v38 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33968)), (long)var2_2);
                    v41 = new Object[2];
                    v41[1] = var4_3;
                    v41[0] = false;
                    63.c("H", (Object)v41, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33969)), (long)var2_2);
                    if (var6_4 != null) break block60;
lbl210:
                    // 2 sources

                    v35 /* !! */  = (CallSite)false;
                }
                catch (2Q v42) {
                    throw 63.a(v42);
                }
            }
            var7_5 /* !! */  = v35 /* !! */ ;
        }
        try {
            if (var7_5 /* !! */ ) {
                63.c("\u00d8", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33970)), (long)var2_2);
            }
        }
        catch (2Q v43) {
            throw 63.a(v43);
        }
    }

    @3T
    public void 2(20 var1_1) {
        block9: {
            long l;
            block11: {
                63 v2;
                block10: {
                    63 v0;
                    block8: {
                        l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33971));
                        0Z[] zArray = dev.krypton.1.6();
                        try {
                            try {
                                try {
                                    v0 = this;
                                    if (zArray == null) break block8;
                                    if (63.c("t", (Object)63.c("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33972)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33973)), (long)l) != null) break block9;
                                }
                                catch (2Q q) {
                                    throw 63.a(q);
                                }
                                v2 = this;
                                if (zArray == null) break block10;
                            }
                            catch (2Q q) {
                                throw 63.a(q);
                            }
                            63.c("\u00ce", (Object)v2, (double)(63.c("t", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33974)), (long)l) + 63.c("t", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33975)), (long)l) * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 63.class, 2112)) * 63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33976)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33977)), (long)l);
                            v0 = this;
                        }
                        catch (2Q q) {
                            throw 63.a(q);
                        }
                    }
                    try {
                        if (!(63.c("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33978)), (long)l) < ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 63.class, 2113)))) break block11;
                        v2 = this;
                    }
                    catch (2Q q) {
                        throw 63.a(q);
                    }
                }
                63.c("\u00ce", (Object)v2, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 63.class, 2114)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33979)), (long)l);
            }
            63.c("\u00d8", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33980)), (long)l);
        }
    }

    public void 10(Object[] objectArray) {
        double d2 = (Double)objectArray[2];
        long l = (Long)objectArray[1];
        double d3 = (Double)objectArray[0];
        l = b ^ l;
        63.c("\u00ce", (Object)this, (float)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33981)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33982)), (long)l);
        63.c("\u00ce", (Object)this, (float)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33983)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33984)), (long)l);
        63 v0 = this;
        63.c("\u00ce", (Object)v0, (float)((float)((double)63.c("t", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33985)), (long)l) + d3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33986)), (long)l);
        63 v1 = this;
        63.c("\u00ce", (Object)v1, (float)((float)((double)63.c("t", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33987)), (long)l) + d2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33988)), (long)l);
        63.c("\u00ce", (Object)this, (float)63.c("H", (float)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33989)), (long)l), (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 63.class, 429)), (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 63.class, 430)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33990)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33991)), (long)l);
    }

    public double 7(Object[] objectArray) {
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        l = b ^ l;
        return (double)63.c("H", (double)f, (double)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33992)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33993)), (long)l), (double)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33994)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33995)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33996)), (long)l);
    }

    public double 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        l = b ^ l;
        return (double)63.c("H", (double)f, (double)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33997)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33998)), (long)l), (double)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 33999)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34000)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34001)), (long)l);
    }

    public double 2(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        long l = (Long)objectArray[1];
        l = b ^ l;
        return (double)63.c("H", (double)f, (double)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34002)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34003)), (long)l), (double)63.c("t", (Object)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34004)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34005)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34006)), (long)l);
    }

    public double 9(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = b ^ l;
        return (double)63.c("H", (float)((Float)objectArray[0]).floatValue(), (float)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34007)), (long)l), (float)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34008)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34009)), (long)l);
    }

    public double 4(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = b ^ l;
        return (double)63.c("H", (float)((Float)objectArray[0]).floatValue(), (float)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34010)), (long)l), (float)63.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34011)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34012)), (long)l);
    }

    public static void 4(class_1297 class_12972, double d2, double d3, CallbackInfo callbackInfo) {
        block9: {
            long l;
            block8: {
                long l2 = l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34013));
                long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34014))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34015));
                long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34016))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34017));
                long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34018))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34019));
                0Z[] zArray = dev.krypton.1.6();
                try {
                    if (class_12972 != 63.c("t", (Object)63.c("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34020)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34021)), (long)l)) {
                        return;
                    }
                }
                catch (2Q q) {
                    throw 63.a(q);
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                CallSite callSite = 63.c("H", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34022)), (long)l);
                try {
                    try {
                        if (zArray == null) break block8;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l4;
                        if (63.c("\u00d8", (Object)callSite, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34023)), (long)l) != false) {
                        }
                        break block9;
                    }
                    catch (2Q q) {
                        throw 63.a(q);
                    }
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = d3 * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 63.class, 2116));
                    objectArray3[1] = l5;
                    objectArray3[0] = d2 * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 63.class, 2115));
                    63.c("\u00d8", (Object)callSite, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34024)), (long)l);
                }
                catch (2Q q) {
                    throw 63.a(q);
                }
            }
            63.c("\u00d8", (Object)callbackInfo, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34025)), (long)l);
        }
    }

    public static void 8(Args args, float f) {
        block5: {
            CallSite callSite;
            long l;
            long l2;
            block4: {
                long l3 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34026));
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34027))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34028));
                long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34029))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34030));
                long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34031))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34032));
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34033))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34034));
                long l7 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34035))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34036));
                0Z[] zArray = dev.krypton.1.6();
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                callSite = 63.c("H", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34037)), (long)l2);
                try {
                    try {
                        if (zArray == null) break block4;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l5;
                        if (63.c("\u00d8", (Object)callSite, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34038)), (long)l2) == false) break block5;
                    }
                    catch (2Q q) {
                        throw 63.a(q);
                    }
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = Float.valueOf(f);
                    objectArray3[0] = l6;
                    63.c("\u00d8", (Object)args, (int)0, (Object)63.c("H", (double)63.c("\u00d8", (Object)callSite, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34039)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34040)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34041)), (long)l2);
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = Float.valueOf(f);
                    objectArray4[0] = l7;
                    63.c("\u00d8", (Object)args, (int)1, (Object)63.c("H", (double)63.c("\u00d8", (Object)callSite, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34042)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34043)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34044)), (long)l2);
                }
                catch (2Q q) {
                    throw 63.a(q);
                }
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = Float.valueOf(f);
            63.c("\u00d8", (Object)args, (int)2, (Object)63.c("H", (double)63.c("\u00d8", (Object)callSite, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34045)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34046)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34047)), (long)l2);
        }
    }

    public static void 1(Args args, float f) {
        block5: {
            CallSite callSite;
            long l;
            long l2;
            block4: {
                long l3 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34048));
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34049))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34050));
                long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34051))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34052));
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34053))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34054));
                long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34055))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34056));
                0Z[] zArray = dev.krypton.1.6();
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                callSite = 63.c("H", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34057)), (long)l2);
                try {
                    try {
                        if (zArray == null) break block4;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l5;
                        if (63.c("\u00d8", (Object)callSite, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34058)), (long)l2) == false) break block5;
                    }
                    catch (2Q q) {
                        throw 63.a(q);
                    }
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l6;
                    objectArray3[0] = Float.valueOf(f);
                    63.c("\u00d8", (Object)args, (int)0, (Object)63.c("H", (float)((float)63.c("\u00d8", (Object)callSite, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34059)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34060)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34061)), (long)l2);
                }
                catch (2Q q) {
                    throw 63.a(q);
                }
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = Float.valueOf(f);
            63.c("\u00d8", (Object)args, (int)1, (Object)63.c("H", (float)((float)63.c("\u00d8", (Object)callSite, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34062)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34063)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34064)), (long)l2);
        }
    }

    public static boolean 0(CallbackInfoReturnable callbackInfoReturnable) {
        Object object;
        block4: {
            block5: {
                long l;
                long l2 = l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34065));
                long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34066))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34067));
                long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34068))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34069));
                0Z[] zArray = dev.krypton.1.6();
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                CallSite callSite = 63.c("H", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34070)), (long)l);
                try {
                    try {
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l4;
                        object = 63.c("\u00d8", (Object)callSite, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34071)), (long)l);
                        if (zArray == null) break block4;
                        if (object == false) break block5;
                    }
                    catch (2Q q) {
                        throw 63.a(q);
                    }
                    63.c("\u00d8", (Object)callbackInfoReturnable, (Object)63.c("H", (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 63.class, 431)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34072)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34073)), (long)l);
                    return true;
                }
                catch (2Q q) {
                    throw 63.a(q);
                }
            }
            object = false;
        }
        return (boolean)object;
    }

    public static boolean 2(boolean bl) {
        Object object;
        block6: {
            block8: {
                block7: {
                    long l;
                    long l2 = l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34074));
                    long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34075))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34076));
                    long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34077))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34078));
                    0Z[] zArray = dev.krypton.1.6();
                    try {
                        try {
                            try {
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l3;
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l4;
                                object = 63.c("\u00d8", (Object)63.c("H", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34079)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34080)), (long)l);
                                if (zArray == null) break block6;
                                if (object != false) break block7;
                            }
                            catch (2Q q) {
                                throw 63.a(q);
                            }
                            object = bl;
                            if (zArray == null) break block6;
                        }
                        catch (2Q q) {
                            throw 63.a(q);
                        }
                        if (object == false) break block8;
                    }
                    catch (2Q q) {
                        throw 63.a(q);
                    }
                }
                object = true;
                break block6;
            }
            object = false;
        }
        return (boolean)object;
    }

    public static class_4076 0(class_4076 class_40762, class_310 class_3102) {
        long l;
        long l2 = l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34081));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34082))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34083));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34084))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34085));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34086))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34087));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34088))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34089));
        long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34090))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34091));
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        CallSite callSite = 63.c("H", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34092)), (long)l);
        try {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l4;
            if (63.c("\u00d8", (Object)callSite, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34093)), (long)l) == false) {
                return class_40762;
            }
        }
        catch (2Q q) {
            throw 63.a(q);
        }
        CallSite callSite2 = 63.c("\u00d8", (Object)63.c("\u00d8", (Object)class_3102, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34094)), (long)l), (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34095)), (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = Float.valueOf((float)callSite2);
        objectArray3[0] = l5;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = Float.valueOf((float)callSite2);
        objectArray4[0] = l7;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l6;
        objectArray5[0] = Float.valueOf((float)callSite2);
        return 63.c("H", (int)63.c("H", (int)63.c("H", (double)63.c("\u00d8", (Object)callSite, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34096)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34097)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34098)), (long)l), (int)63.c("H", (int)63.c("H", (double)63.c("\u00d8", (Object)callSite, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34099)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34100)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34101)), (long)l), (int)63.c("H", (int)63.c("H", (double)63.c("\u00d8", (Object)callSite, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34102)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34103)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34104)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34105)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                block12: {
                    a.init(63.class, 88);
                    63.b = dev.krypton.d.a(-3172297988055260240L, 5578573891042892254L, MethodHandles.lookup().lookupClass()).a(185644321250192L);
                    63.j = new Object[174];
                    63.k = new String[174];
                    63.b();
                    var11 = 63.b ^ 115440286189703L;
                    var13_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var11 >>> 56);
                    for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                        v2 = v2;
                        v2[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                    }
                    break block12;
lbl17:
                    // 1 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var15_3 = var13_1.doFinal("Tzmr\u00a5L:H\u00aag\u00d5\u00d4D\u00b0\u00bc\u0090e\u00d6k\u0014\u00d8\u0010TqF\u00f3\u00af\u000fA\u00fc\u0000)".getBytes("ISO-8859-1"));
                ** while (true)
                63.c = 63.a(var15_3).intern();
                63.i = new HashMap<K, V>(13);
                var0_4 = Cipher.getInstance("DES/CBC/NoPadding");
                v3 = SecretKeyFactory.getInstance("DES");
                v4 = new byte[8];
                v5 = v4;
                v4[0] = (byte)(var11 >>> 56);
                for (var1_5 = 1; var1_5 < 8; ++var1_5) {
                    v5 = v5;
                    v5[var1_5] = (byte)(var11 << var1_5 * 8 >>> 56);
                }
                var0_4.init(2, (Key)v3.generateSecret(new DESKeySpec(v5)), new IvParameterSpec(new byte[8]));
                var6_6 = new long[4];
                var3_7 = 0;
                var4_8 = "\u00f6e\u0003\u0080#\u001a\u00ea\u00e2\u00c3Y\u0012U\"\u00dc*w";
                var5_9 = "\u00f6e\u0003\u0080#\u001a\u00ea\u00e2\u00c3Y\u0012U\"\u00dc*w".length();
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
                    var4_8 = "\u009fQK\u0086\u00db\u00d7X\u001d\u0095\u00a4\u00efm\u001a\u0010{\u00e5";
                    var5_9 = "\u009fQK\u0086\u00db\u00d7X\u001d\u0095\u00a4\u00efm\u001a\u0010{\u00e5".length();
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
        63.d = var6_6;
        63.e = new Integer[4];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 63.class, 3797)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34106))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 63.class, 3798));
        if (e[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = d[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19845)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19846)), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19847), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 63.class, 3799))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 63.class, 3800))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 63.class, 3801))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 63.class, 3802));
            63.e[n2] = n3;
        }
        return e[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 63.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19848)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19849)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19850)) + methodType.toString(), exception);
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
            case 0 -> 56;
            case 1 -> 4;
            case 2 -> 20;
            case 3 -> 16;
            case 4 -> 54;
            case 5 -> 26;
            case 6 -> 43;
            case 7 -> 47;
            case 8 -> 6;
            case 9 -> 30;
            case 10 -> 62;
            case 11 -> 34;
            case 12 -> 41;
            case 13 -> 3;
            case 14 -> 36;
            case 15 -> 40;
            case 16 -> 7;
            case 17 -> 50;
            case 18 -> 0;
            case 19 -> 11;
            case 20 -> 27;
            case 21 -> 28;
            case 22 -> 21;
            case 23 -> 19;
            case 24 -> 14;
            case 25 -> 29;
            case 26 -> 10;
            case 27 -> 2;
            case 28 -> 33;
            case 29 -> 1;
            case 30 -> 9;
            case 31 -> 22;
            case 32 -> 60;
            case 33 -> 59;
            case 34 -> 13;
            case 35 -> 42;
            case 36 -> 31;
            case 37 -> 18;
            case 38 -> 51;
            case 39 -> 39;
            case 40 -> 44;
            case 41 -> 45;
            case 42 -> 37;
            case 43 -> 17;
            case 44 -> 32;
            case 45 -> 57;
            case 46 -> 5;
            case 47 -> 58;
            case 48 -> 48;
            case 49 -> 52;
            case 50 -> 24;
            case 51 -> 25;
            case 52 -> 38;
            case 53 -> 55;
            case 54 -> 49;
            case 55 -> 63;
            case 56 -> 35;
            case 57 -> 46;
            case 58 -> 53;
            case 59 -> 23;
            case 60 -> 15;
            case 61 -> 8;
            case 62 -> 12;
            default -> 61;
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
        63.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19851);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19852);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19853);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19854);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19855);
        objectArray[5] = Boolean.TYPE;
        63.k[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19856);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19857);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19858);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19859);
        objectArray[9] = Void.TYPE;
        63.k[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19860);
        objectArray[10] = Integer.TYPE;
        63.k[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19861);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19862);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19863);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19864);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19865);
        objectArray[15] = Double.TYPE;
        63.k[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19866);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19867);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19868);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19869);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19870);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19871);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19872);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19873);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19874);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19875);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19876);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19877);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19878);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19879);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19880);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19881);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19882);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19883);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19884);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19885);
        objectArray[35] = Float.TYPE;
        63.k[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19886);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19887);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19888);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19889);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19890);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19891);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19892);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19893);
        objectArray[43] = Long.TYPE;
        63.k[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19894);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19895);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19896);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19897);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19898);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19899);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19900);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19901);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19902);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19903);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19904);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19905);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19906);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19907);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19908);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19909);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19910);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19911);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19912);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19913);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19914);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19915);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19916);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19917);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19918);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19919);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19920);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19921);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19922);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19923);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19924);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19925);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19926);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19927);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19928);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19929);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19930);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19931);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19932);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19933);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19934);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19935);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19936);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19937);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19938);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19939);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19940);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19941);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19942);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19943);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19944);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19945);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19946);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19947);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19948);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19949);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19950);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19951);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19952);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19953);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19954);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19955);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19956);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19957);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19958);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19959);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19960);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19961);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19962);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19963);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19964);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19965);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19966);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19967);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19968);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19969);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19970);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19971);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19972);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19973);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19974);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19975);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19976);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19977);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19978);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19979);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19980);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19981);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19982);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19983);
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19984);
        objectArray[134] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19985);
        objectArray[135] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19986);
        objectArray[136] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19987);
        objectArray[137] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19988);
        objectArray[138] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19989);
        objectArray[139] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19990);
        objectArray[140] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19991);
        objectArray[141] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19992);
        objectArray[142] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19993);
        objectArray[143] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19994);
        objectArray[144] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19995);
        objectArray[145] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19996);
        objectArray[146] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19997);
        objectArray[147] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19998);
        objectArray[148] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 19999);
        objectArray[149] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20000);
        objectArray[150] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20001);
        objectArray[151] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20002);
        objectArray[152] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20003);
        objectArray[153] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20004);
        objectArray[154] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20005);
        objectArray[155] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20006);
        objectArray[156] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20007);
        objectArray[157] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20008);
        objectArray[158] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20009);
        objectArray[159] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20010);
        objectArray[160] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20011);
        objectArray[161] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20012);
        objectArray[162] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20013);
        objectArray[163] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20014);
        objectArray[164] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20015);
        objectArray[165] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20016);
        objectArray[166] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20017);
        objectArray[167] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20018);
        objectArray[168] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20019);
        objectArray[169] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20020);
        objectArray[170] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20021);
        objectArray[171] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20022);
        objectArray[172] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20023);
        Object[] objectArray2 = objectArray;
        objectArray[173] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20024);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 63.e(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                63.j[n] = clazz = Class.forName(k[n]);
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
        Field field = 63.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 63.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 63.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = 63.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 63.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 63.c(clazz3, string2, clazz2)) != null) {
                    63.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 63.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        63.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20025))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 63.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34107), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20026)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 63.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 63.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 63.e(l, l2);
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
                clazz3 = 63.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 63.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 63.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        63.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20027))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 63.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34108), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 63.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        63.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20028))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 63.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 63.class, 34109), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20029)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20030));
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
            if (c == 't' || c == '\u00ce' || c == '\u00f9' || c == '\u00d6') {
                field = 63.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 63.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'H' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20031)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20032)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20033)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static native Object b(MethodHandles.Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20034)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20035)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 63.class, 20036)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(63.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(63.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

