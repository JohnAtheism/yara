/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2v;
import dev.krypton.3T;
import dev.krypton.4X;
import dev.krypton.4a;
import dev.krypton.4j;
import dev.krypton.5u;
import dev.krypton.9J;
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
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1799;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5P
extends 5u {
    private 4j 2;
    private 4j 5;
    private 4j 9;
    private 4j 3;
    private 4j 0;
    private 4X 6;
    private boolean 8;
    private int 4;
    private int 85;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String IsxHJNNLaX = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5P(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26531))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26532));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @3T
    public void 2(4a a2) {
        block23: {
            5P p;
            long l;
            long l2;
            block24: {
                0Z[] zArray;
                long l3;
                long l4;
                block22: {
                    block20: {
                        block21: {
                            block18: {
                                block19: {
                                    long l5 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26533));
                                    l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26534))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26535));
                                    l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26536))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26537));
                                    l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26538))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26539));
                                    zArray = 9J.5();
                                    try {
                                        try {
                                            p = this;
                                            if (zArray == null) break block18;
                                            if (5P.c("\u00e4", (Object)5P.c("\u00e4", (Object)p, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26540)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26541)), (long)l2) == null) break block19;
                                        }
                                        catch (2Q q) {
                                            throw 5P.a(q);
                                        }
                                        return;
                                    }
                                    catch (2Q q) {
                                        throw 5P.a(q);
                                    }
                                }
                                p = this;
                            }
                            try {
                                try {
                                    if (zArray == null) break block20;
                                    if (5P.c("\u00e4", (Object)5P.c("\u00e4", (Object)p, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26542)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26543)), (long)l2) != null) break block21;
                                }
                                catch (2Q q) {
                                    throw 5P.a(q);
                                }
                                return;
                            }
                            catch (2Q q) {
                                throw 5P.a(q);
                            }
                        }
                        p = this;
                    }
                    try {
                        try {
                            if (zArray == null) break block22;
                            if (5P.c("\u00e4", (Object)p, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26544)), (long)l2) == false) break block23;
                        }
                        catch (2Q q) {
                            throw 5P.a(q);
                        }
                        p = this;
                    }
                    catch (2Q q) {
                        throw 5P.a(q);
                    }
                }
                try {
                    block25: {
                        try {
                            try {
                                if (zArray == null) break block24;
                                if (5P.c("\u00cd", (Object)5P.c("\u00e4", (Object)p, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26545)), (long)l2), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26546)), (long)l2) == false) break block25;
                            }
                            catch (2Q q) {
                                throw 5P.a(q);
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l3;
                            5P.c("\u00cd", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26547)), (long)l2);
                            if (zArray != null) break block23;
                        }
                        catch (2Q q) {
                            throw 5P.a(q);
                        }
                    }
                    p = this;
                }
                catch (2Q q) {
                    throw 5P.a(q);
                }
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            5P.c("\u00cd", (Object)p, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26548)), (long)l2);
        }
    }

    /*
     * Unable to fully structure code
     */
    @3T
    public void 7(2v var1_1) {
        block53: {
            block50: {
                block51: {
                    block52: {
                        block49: {
                            block48: {
                                block46: {
                                    block47: {
                                        block44: {
                                            block45: {
                                                block42: {
                                                    block43: {
                                                        block40: {
                                                            block41: {
                                                                v0 = var2_2 = 5P.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26549));
                                                                var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26550))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26551));
                                                                var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26552))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26553));
                                                                var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26554))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26555));
                                                                var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26556))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26557));
                                                                var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26558))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26559));
                                                                var14_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26560))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26561));
                                                                var16_9 = 9J.5();
                                                                try {
                                                                    try {
                                                                        v1 = this;
                                                                        if (var16_9 == null) break block40;
                                                                        if (5P.c("\u00e4", (Object)5P.c("\u00e4", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26562)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26563)), (long)var2_2) != null) break block41;
                                                                    }
                                                                    catch (2Q v2) {
                                                                        throw 5P.a(v2);
                                                                    }
                                                                    return;
                                                                }
                                                                catch (2Q v3) {
                                                                    throw 5P.a(v3);
                                                                }
                                                            }
                                                            v1 = this;
                                                        }
                                                        try {
                                                            try {
                                                                if (var16_9 == null) break block42;
                                                                v4 = new Object[1];
                                                                v4[0] = var14_8;
                                                                if (5P.c("\u00cd", (Object)v1, (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26564)), (long)var2_2) != false) break block43;
                                                            }
                                                            catch (2Q v5) {
                                                                throw 5P.a(v5);
                                                            }
                                                            return;
                                                        }
                                                        catch (2Q v6) {
                                                            throw 5P.a(v6);
                                                        }
                                                    }
                                                    v1 = this;
                                                }
                                                try {
                                                    try {
                                                        if (var16_9 == null) break block44;
                                                        if (5P.c("\u00e4", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26565)), (long)var2_2) != -1) break block45;
                                                    }
                                                    catch (2Q v7) {
                                                        throw 5P.a(v7);
                                                    }
                                                    5P.c("\u00d3", (Object)this, (int)5P.c("\u00cd", (Object)5P.c("\u00cd", (Object)5P.c("\u00e4", (Object)5P.c("\u00e4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26566)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26567)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26568)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26569)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26570)), (long)var2_2);
                                                }
                                                catch (2Q v8) {
                                                    throw 5P.a(v8);
                                                }
                                            }
                                            v1 = this;
                                        }
                                        try {
                                            try {
                                                try {
                                                    if (var16_9 == null) break block46;
                                                    if (5P.c("\u00cd", (Object)5P.c("\u00e4", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26571)), (long)var2_2), (long)var8_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26572)), (long)var2_2) == false) break block47;
                                                }
                                                catch (2Q v9) {
                                                    throw 5P.a(v9);
                                                }
                                                v10 = 5P.c("\u00cd", (Object)5P.c("\u00e4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26573)), (long)var2_2), (long)var8_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26574)), (long)var2_2);
                                                if (var16_9 == null) break block48;
                                            }
                                            catch (2Q v11) {
                                                throw 5P.a(v11);
                                            }
                                            if (v10 == false) {
                                            }
                                            ** GOTO lbl96
                                        }
                                        catch (2Q v12) {
                                            throw 5P.a(v12);
                                        }
                                    }
                                    v1 = this;
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                v13 = 5P.c("\u00e4", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26575)), (long)var2_2);
                                                if (var16_9 == null) break block49;
                                                if (5P.c("\u00cd", (Object)v13, (long)var8_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26576)), (long)var2_2) == false) {
                                                }
                                                ** GOTO lbl107
                                            }
                                            catch (2Q v14) {
                                                throw 5P.a(v14);
                                            }
                                            v13 = 5P.c("\u00e4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26577)), (long)var2_2);
                                            if (var16_9 == null) break block49;
                                        }
                                        catch (2Q v15) {
                                            throw 5P.a(v15);
                                        }
                                        if (5P.c("\u00cd", (Object)v13, (long)var8_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26578)), (long)var2_2) == false) {
                                        }
                                        ** GOTO lbl107
                                    }
                                    catch (2Q v16) {
                                        throw 5P.a(v16);
                                    }
lbl96:
                                    // 2 sources

                                    v17 = new Object[2];
                                    v17[1] = var10_6;
                                    v17[0] = 5P.c("h", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26579)), (long)var2_2);
                                    v10 = 5P.c("\u00b5", (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26580)), (long)var2_2);
                                }
                                catch (2Q v18) {
                                    throw 5P.a(v18);
                                }
                            }
                            try {
                                if (var16_9 != null) break block50;
lbl107:
                                // 3 sources

                                v13 = 5P.c("\u00e4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26581)), (long)var2_2);
                            }
                            catch (2Q v19) {
                                throw 5P.a(v19);
                            }
                        }
                        try {
                            try {
                                if (var16_9 == null) break block51;
                                if (5P.c("\u00cd", (Object)v13, (long)var8_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26582)), (long)var2_2) == false) break block52;
                            }
                            catch (2Q v20) {
                                throw 5P.a(v20);
                            }
                            v21 = new Object[2];
                            v21[1] = var12_7;
                            v21[0] = (Predicate<class_1799>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, 5(long net.minecraft.class_1799 ), (Lnet/minecraft/class_1799;)Z)((long)var6_4);
                            5P.c("\u00b5", (Object)v21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26583)), (long)var2_2);
                        }
                        catch (2Q v22) {
                            throw 5P.a(v22);
                        }
                    }
                    try {
                        v23 = this;
                        if (var16_9 == null) break block53;
                        v13 = 5P.c("\u00e4", (Object)v23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26584)), (long)var2_2);
                    }
                    catch (2Q v24) {
                        throw 5P.a(v24);
                    }
                }
                try {
                    if (5P.c("\u00cd", (Object)v13, (long)var8_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26585)), (long)var2_2) != false) {
                        v25 = new Object[2];
                        v25[1] = var12_7;
                        v25[0] = (Predicate<class_1799>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, 2(long net.minecraft.class_1799 ), (Lnet/minecraft/class_1799;)Z)((long)var4_3);
                        5P.c("\u00b5", (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26586)), (long)var2_2);
                    }
                }
                catch (2Q v26) {
                    throw 5P.a(v26);
                }
            }
            v23 = this;
        }
        5P.c("\u00d3", (Object)v23, (boolean)5P.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5P.class, 2939)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26587)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26588)), (long)var2_2);
    }

    private boolean 9(Object[] objectArray) {
        Object object;
        block37: {
            block39: {
                block38: {
                    CallSite callSite;
                    0Z[] zArray;
                    long l;
                    block36: {
                        CallSite callSite2;
                        long l2;
                        block34: {
                            block35: {
                                block30: {
                                    5P p;
                                    block28: {
                                        block29: {
                                            Object object2;
                                            block31: {
                                                block33: {
                                                    block32: {
                                                        l = (Long)objectArray[0];
                                                        l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26589))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26590));
                                                        zArray = 9J.5();
                                                        callSite = 5P.c("\u00cd", (Object)5P.c("\u00e4", (Object)5P.c("\u00e4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26591)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26592)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26593)), (long)l);
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    p = this;
                                                                                    if (zArray == null) break block28;
                                                                                    if (5P.c("\u00cd", (Object)5P.c("\u00e4", (Object)p, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26594)), (long)l), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26595)), (long)l) == false) break block29;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 5P.a(q);
                                                                                }
                                                                                callSite2 = 5P.c("\u00e4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26596)), (long)l);
                                                                                if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26597)) || zArray == null) break block30;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 5P.a(q);
                                                                            }
                                                                            if (5P.c("\u00cd", (Object)callSite2, (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26598)), (long)l) == false) break block29;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 5P.a(q);
                                                                        }
                                                                        object2 = 5P.c("\u00cd", (Object)callSite, (Object)5P.c("h", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26599)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26600)), (long)l);
                                                                        if (zArray == null) break block31;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 5P.a(q);
                                                                    }
                                                                    if (object2 != false) break block32;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 5P.a(q);
                                                                }
                                                                object2 = 5P.c("\u00cd", (Object)callSite, (Object)5P.c("h", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26601)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26602)), (long)l);
                                                                if (zArray == null) break block31;
                                                            }
                                                            catch (2Q q) {
                                                                throw 5P.a(q);
                                                            }
                                                            if (object2 == false) break block33;
                                                        }
                                                        catch (2Q q) {
                                                            throw 5P.a(q);
                                                        }
                                                    }
                                                    object2 = true;
                                                    break block31;
                                                }
                                                object2 = false;
                                            }
                                            return (boolean)object2;
                                        }
                                        p = this;
                                    }
                                    callSite2 = 5P.c("\u00e4", (Object)p, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26603)), (long)l);
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (zArray == null) break block34;
                                                if (5P.c("\u00cd", (Object)callSite2, (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26604)), (long)l) == false) break block35;
                                            }
                                            catch (2Q q) {
                                                throw 5P.a(q);
                                            }
                                            object = 5P.c("\u00cd", (Object)callSite, (Object)5P.c("h", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26605)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26606)), (long)l);
                                            if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26607)) || zArray == null) break block36;
                                        }
                                        catch (2Q q) {
                                            throw 5P.a(q);
                                        }
                                        if (object != false) break block35;
                                    }
                                    catch (2Q q) {
                                        throw 5P.a(q);
                                    }
                                    return false;
                                }
                                catch (2Q q) {
                                    throw 5P.a(q);
                                }
                            }
                            callSite2 = 5P.c("\u00e4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26608)), (long)l);
                        }
                        object = 5P.c("\u00cd", (Object)callSite2, (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26609)), (long)l);
                    }
                    try {
                        try {
                            try {
                                if (zArray == null) break block37;
                                if (object == false) break block38;
                            }
                            catch (2Q q) {
                                throw 5P.a(q);
                            }
                            object = 5P.c("\u00cd", (Object)callSite, (Object)5P.c("h", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26610)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26611)), (long)l);
                            if (zArray == null) break block37;
                        }
                        catch (2Q q) {
                            throw 5P.a(q);
                        }
                        if (object == false) break block39;
                    }
                    catch (2Q q) {
                        throw 5P.a(q);
                    }
                }
                object = true;
                break block37;
            }
            object = false;
        }
        return (boolean)object;
    }

    private void 1_(Object[] objectArray) {
        5P p;
        long l;
        long l2;
        block4: {
            5P p2;
            long l3;
            long l4;
            block5: {
                block6: {
                    l2 = (Long)objectArray[0];
                    long l5 = l2 = b ^ l2;
                    l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26612))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26613));
                    l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26614))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26615));
                    long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26616))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26617));
                    0Z[] zArray = 9J.5();
                    try {
                        try {
                            p = this;
                            if (zArray == null) break block4;
                            l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26618);
                            if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26619))) break block5;
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l6;
                            if (5P.c("\u00e4", (Object)p, (long)l3, (long)l2) >= 5P.c("\u00cd", (Object)5P.c("\u00e4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26620)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26621)), (long)l2)) break block6;
                        }
                        catch (2Q q) {
                            throw 5P.a(q);
                        }
                        5P p3 = this;
                        5P.c("\u00d3", (Object)p3, (int)(5P.c("\u00e4", (Object)p3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26622)), (long)l2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26623)), (long)l2);
                        return;
                    }
                    catch (2Q q) {
                        throw 5P.a(q);
                    }
                }
                p2 = this;
                l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26624);
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = (int)5P.c("\u00e4", (Object)p2, (long)l3, (long)l2);
            objectArray3[0] = l4;
            5P.c("\u00b5", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26625)), (long)l2);
            p = this;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        5P.c("\u00cd", (Object)p, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26626)), (long)l2);
    }

    private void 1u(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        5P.c("\u00d3", (Object)this, (int)5P.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5P.class, 2940)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26627)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26628)), (long)l);
        5P.c("\u00d3", (Object)this, (int)5P.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5P.class, 2941)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26629)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26630)), (long)l);
        5P.c("\u00d3", (Object)this, (boolean)5P.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5P.class, 2942)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26631)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26632)), (long)l);
    }

    private static boolean 2(long l, class_1799 class_17992) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26633))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26634));
        Object[] objectArray = new Object[3];
        objectArray[2] = l2;
        objectArray[1] = 5P.c("h", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26635)), (long)l);
        objectArray[0] = class_17992;
        return (boolean)5P.c("\u00b5", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26636)), (long)l);
    }

    private static boolean 5(long l, class_1799 class_17992) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26637))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26638));
        Object[] objectArray = new Object[3];
        objectArray[2] = l2;
        objectArray[1] = 5P.c("h", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26639)), (long)l);
        objectArray[0] = class_17992;
        return (boolean)5P.c("\u00b5", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26640)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(5P.class, 138);
                5P.b = dev.krypton.d.a(9182851363381230647L, 1157986097600243207L, MethodHandles.lookup().lookupClass()).a(117913284887410L);
                5P.i = new Object[71];
                5P.j = new String[71];
                5P.b();
                5P.e = new HashMap<K, V>(13);
                var0 = 5P.b ^ 132342612896558L;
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
                var6_5 = "%\u00bb\u0002\u00ecXO\u00ca8hy\u00e1\u00009\f\u00fd\u0010Lo\u0090\u0007\u00a3\u00a7Q\u00f6\u0012\u0097\u000bnk\u00e1\u00d2\u00e1p\u00a4\u0080\u0096\u00e7\u008b7\u00f4\u00067P\u00f7\u00db\u00a6\u00bdT}y\u0093\u00cad\u001b\u00f9\u0095W\u00c4>a\u00faa\u00de\u00c0\u009d\u0085f\u00c5I\u00cb\u008a\u00ea\u00ab|\u00b4er\u00ec:>";
                var7_6 = "%\u00bb\u0002\u00ecXO\u00ca8hy\u00e1\u00009\f\u00fd\u0010Lo\u0090\u0007\u00a3\u00a7Q\u00f6\u0012\u0097\u000bnk\u00e1\u00d2\u00e1p\u00a4\u0080\u0096\u00e7\u008b7\u00f4\u00067P\u00f7\u00db\u00a6\u00bdT}y\u0093\u00cad\u001b\u00f9\u0095W\u00c4>a\u00faa\u00de\u00c0\u009d\u0085f\u00c5I\u00cb\u008a\u00ea\u00ab|\u00b4er\u00ec:>".length();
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
                    var6_5 = "\u00e7\u00a8\u00c8l_\u00ea\u0019\u00ba\u001e\u00f0OV\u0088\u00a4-*";
                    var7_6 = "\u00e7\u00a8\u00c8l_\u00ea\u0019\u00ba\u001e\u00f0OV\u0088\u00a4-*".length();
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
        5P.c = var8_3;
        5P.d = new Integer[12];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26641))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5P.class, 2943));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15285)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15286)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15287), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5P.class, 2944))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5P.class, 2945))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5P.class, 2946))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5P.class, 2947));
            5P.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5P.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15288)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15289)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15290)) + methodType.toString(), exception);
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
            case 0 -> 30;
            case 1 -> 60;
            case 2 -> 52;
            case 3 -> 11;
            case 4 -> 15;
            case 5 -> 24;
            case 6 -> 58;
            case 7 -> 48;
            case 8 -> 21;
            case 9 -> 3;
            case 10 -> 14;
            case 11 -> 46;
            case 12 -> 26;
            case 13 -> 20;
            case 14 -> 39;
            case 15 -> 29;
            case 16 -> 32;
            case 17 -> 10;
            case 18 -> 41;
            case 19 -> 1;
            case 20 -> 53;
            case 21 -> 37;
            case 22 -> 6;
            case 23 -> 62;
            case 24 -> 17;
            case 25 -> 57;
            case 26 -> 54;
            case 27 -> 63;
            case 28 -> 0;
            case 29 -> 12;
            case 30 -> 56;
            case 31 -> 38;
            case 32 -> 28;
            case 33 -> 5;
            case 34 -> 51;
            case 35 -> 7;
            case 36 -> 4;
            case 37 -> 47;
            case 38 -> 25;
            case 39 -> 50;
            case 40 -> 40;
            case 41 -> 45;
            case 42 -> 16;
            case 43 -> 2;
            case 44 -> 19;
            case 45 -> 43;
            case 46 -> 31;
            case 47 -> 13;
            case 48 -> 23;
            case 49 -> 22;
            case 50 -> 42;
            case 51 -> 18;
            case 52 -> 33;
            case 53 -> 8;
            case 54 -> 36;
            case 55 -> 34;
            case 56 -> 61;
            case 57 -> 35;
            case 58 -> 49;
            case 59 -> 59;
            case 60 -> 55;
            case 61 -> 44;
            case 62 -> 9;
            default -> 27;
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
        5P.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15291);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15292);
        objectArray[2] = Void.TYPE;
        5P.j[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15293);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15294);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15295);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15296);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15297);
        objectArray[7] = Long.TYPE;
        5P.j[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15298);
        objectArray[8] = Boolean.TYPE;
        5P.j[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15299);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15300);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15301);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15302);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15303);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15304);
        objectArray[14] = Integer.TYPE;
        5P.j[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15305);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15306);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15307);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15308);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15309);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15310);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15311);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15312);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15313);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15314);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15315);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15316);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15317);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15318);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15319);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15320);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15321);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15322);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15323);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15324);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15325);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15326);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15327);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15328);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15329);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15330);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15331);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15332);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15333);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15334);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15335);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15336);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15337);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15338);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15339);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15340);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15341);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15342);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15343);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15344);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15345);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15346);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15347);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15348);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15349);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15350);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15351);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15352);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15353);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15354);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15355);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15356);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15357);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15358);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15359);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15360);
        Object[] objectArray2 = objectArray;
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15361);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5P.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                5P.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 5P.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5P.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5P.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 5P.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5P.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5P.c(clazz3, string2, clazz2)) != null) {
                    5P.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5P.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5P.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15362))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5P.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26642), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15363)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5P.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5P.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5P.e(l, l2);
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
                clazz3 = 5P.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5P.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5P.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5P.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15364))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5P.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26643), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5P.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5P.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15365))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5P.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5P.class, 26644), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15366)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15367));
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
            if (c == '\u00e4' || c == '\u00d3' || c == 'h' || c == '\u00ec') {
                field = 5P.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5P.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cd' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00b5' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15368)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15369)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15370)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5P.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15371)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15372)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5P.class, 15373)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5P.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5P.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

