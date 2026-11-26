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
import net.minecraft.class_1819;
import net.minecraft.class_3965;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 55
extends 5u {
    private 4X 1;
    private 4X 0;
    private 4X 8;
    private 4X 9;
    private int 4;
    private int 85;
    private int 2;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String pJVrYGvuZi = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 55(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21978))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21979));
        super(l2);
        55.c("\u00ed", (Object)this, (int)55.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 55.class, 2440)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21980)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21981)), (long)l);
        55.c("\u00ed", (Object)this, (int)55.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 55.class, 2441)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21982)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21983)), (long)l);
        55.c("\u00ed", (Object)this, (int)55.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 55.class, 2442)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21984)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21985)), (long)l);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @3T
    public void 6(4a a2) {
        CallSite callSite;
        long l;
        long l2;
        block11: {
            long l3;
            block12: {
                55 v1;
                0Z[] zArray;
                long l4;
                block9: {
                    block10: {
                        long l5 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21986));
                        l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21987))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21988));
                        l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21989))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21990));
                        l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21991))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21992));
                        zArray = 9J.5();
                        try {
                            try {
                                v1 = this;
                                if (zArray == null) break block9;
                                if (55.c("\u00f6", (Object)55.c("\u00f6", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21993)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21994)), (long)l2) == null) break block10;
                            }
                            catch (2Q q) {
                                throw 55.a(q);
                            }
                            return;
                        }
                        catch (2Q q) {
                            throw 55.a(q);
                        }
                    }
                    v1 = this;
                }
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    callSite = 55.c("F", (Object)v1, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21995)), (long)l2);
                    if (zArray == null) break block11;
                    if (callSite == false) break block12;
                }
                catch (2Q q) {
                    throw 55.a(q);
                }
                return;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l3;
            objectArray[0] = 1;
            callSite = 55.c("w", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21996)), (long)l2);
        }
        try {
            if (callSite != false) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                55.c("F", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21997)), (long)l2);
            }
        }
        catch (2Q q) {
            throw 55.a(q);
        }
    }

    private boolean 8(Object[] objectArray) {
        Object object;
        block35: {
            block34: {
                0Z[] zArray;
                block32: {
                    CallSite callSite;
                    block33: {
                        Object object2;
                        boolean bl;
                        Object object3;
                        long l;
                        block30: {
                            block31: {
                                boolean bl2;
                                block27: {
                                    block29: {
                                        block28: {
                                            Object object4;
                                            block24: {
                                                block26: {
                                                    block25: {
                                                        l = (Long)objectArray[0];
                                                        l = b ^ l;
                                                        zArray = 9J.5();
                                                        try {
                                                            try {
                                                                try {
                                                                    object4 = 55.c("F", (Object)55.c("F", (Object)55.c("F", (Object)55.c("F", (Object)55.c("\u00f6", (Object)55.c("\u00f6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21998)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 21999)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22000)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22001)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22002)), (long)l), (Object)55.c("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22003)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22004)), (long)l);
                                                                    if (zArray == null) break block24;
                                                                    if (object4 != false) break block25;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 55.a(q);
                                                                }
                                                                object4 = 55.c("F", (Object)55.c("F", (Object)55.c("F", (Object)55.c("F", (Object)55.c("\u00f6", (Object)55.c("\u00f6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22005)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22006)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22007)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22008)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22009)), (long)l), (Object)55.c("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22010)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22011)), (long)l);
                                                                if (zArray == null) break block24;
                                                            }
                                                            catch (2Q q) {
                                                                throw 55.a(q);
                                                            }
                                                            if (object4 == false) break block26;
                                                        }
                                                        catch (2Q q) {
                                                            throw 55.a(q);
                                                        }
                                                    }
                                                    object4 = true;
                                                    break block24;
                                                }
                                                object4 = false;
                                            }
                                            object3 = object4;
                                            try {
                                                try {
                                                    try {
                                                        bl2 = 55.c("F", (Object)55.c("F", (Object)55.c("\u00f6", (Object)55.c("\u00f6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22012)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22013)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22014)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22015)), (long)l) instanceof class_1819;
                                                        if (zArray == null) break block27;
                                                        if (bl2) break block28;
                                                    }
                                                    catch (2Q q) {
                                                        throw 55.a(q);
                                                    }
                                                    bl2 = 55.c("F", (Object)55.c("F", (Object)55.c("\u00f6", (Object)55.c("\u00f6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22016)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22017)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22018)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22019)), (long)l) instanceof class_1819;
                                                    if (zArray == null) break block27;
                                                }
                                                catch (2Q q) {
                                                    throw 55.a(q);
                                                }
                                                if (!bl2) break block29;
                                            }
                                            catch (2Q q) {
                                                throw 55.a(q);
                                            }
                                        }
                                        bl2 = true;
                                        break block27;
                                    }
                                    bl2 = false;
                                }
                                bl = bl2;
                                try {
                                    try {
                                        object2 = 55.c("w", (long)55.c("F", (Object)55.c("F", (Object)55.c("\u00f6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22020)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22021)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22022)), (long)l), (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22023)), (long)l);
                                        if (zArray == null) break block30;
                                        if (object2 != true) break block31;
                                    }
                                    catch (2Q q) {
                                        throw 55.a(q);
                                    }
                                    object2 = true;
                                    break block30;
                                }
                                catch (2Q q) {
                                    throw 55.a(q);
                                }
                            }
                            object2 = false;
                        }
                        callSite = object2;
                        try {
                            try {
                                try {
                                    object = object3;
                                    if (zArray == null) break block32;
                                    if (object != false) break block33;
                                }
                                catch (2Q q) {
                                    throw 55.a(q);
                                }
                                object = bl;
                                if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22024)) || zArray == null) break block32;
                            }
                            catch (2Q q) {
                                throw 55.a(q);
                            }
                            if (object == false) break block34;
                        }
                        catch (2Q q) {
                            throw 55.a(q);
                        }
                    }
                    object = callSite;
                }
                try {
                    if (zArray == null) break block35;
                    if (object == false) break block34;
                }
                catch (2Q q) {
                    throw 55.a(q);
                }
                object = true;
                break block35;
            }
            object = false;
        }
        return (boolean)object;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void 3_(Object[] objectArray) {
        class_3965 class_39652;
        class_3965 class_39653;
        long l;
        long l2;
        long l3;
        block23: {
            0Z[] zArray;
            long l4;
            int n;
            long l5;
            block21: {
                block22: {
                    CallSite callSite;
                    long l6;
                    block20: {
                        l3 = (Long)objectArray[0];
                        long l7 = l3 = b ^ l3;
                        l2 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22025))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22026));
                        l = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22027))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22028));
                        l6 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22029))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22030));
                        long l8 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22031))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22032));
                        l5 = l8 >>> 32;
                        n = (int)(l8 << 32 >>> 32);
                        l4 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22033))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22034));
                        zArray = 9J.5();
                        CallSite callSite2 = 55.c("\u00f6", (Object)55.c("\u00f6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22035)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22036)), (long)l3);
                        try {
                            try {
                                callSite = callSite2;
                                if (zArray == null) break block20;
                                if (!(callSite instanceof class_3965)) return;
                            }
                            catch (2Q q) {
                                throw 55.a(q);
                            }
                            callSite = callSite2;
                        }
                        catch (2Q q) {
                            throw 55.a(q);
                        }
                    }
                    class_39653 = (class_3965)callSite;
                    if (l3 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22037))) {
                        try {
                            if (zArray == null) {
                                return;
                            }
                        }
                        catch (2Q q) {
                            throw 55.a(q);
                        }
                    }
                    try {
                        try {
                            class_39652 = class_39653;
                            if (l3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22038)) || zArray == null) break block21;
                            Object[] objectArray2 = new Object[3];
                            objectArray2[2] = l6;
                            objectArray2[1] = 55.c("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22040)), (long)l3);
                            objectArray2[0] = 55.c("F", (Object)class_39652, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22039)), (long)l3);
                            if (55.c("w", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22041)), (long)l3) != false) break block22;
                            return;
                        }
                        catch (2Q q) {
                            throw 55.a(q);
                        }
                    }
                    catch (2Q q) {
                        throw 55.a(q);
                    }
                }
                55.c("F", (Object)55.c("\u00f6", (Object)55.c("\u00f6", (Object)55.c("\u00f6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22042)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22043)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22044)), (long)l3), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22045)), (long)l3);
                class_39652 = class_39653;
            }
            try {
                block24: {
                    try {
                        try {
                            if (zArray == null) break block23;
                            Object[] objectArray3 = new Object[3];
                            objectArray3[2] = n;
                            objectArray3[1] = l5;
                            objectArray3[0] = 55.c("F", (Object)class_39652, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22046)), (long)l3);
                            if (55.c("w", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22047)), (long)l3) == false) break block24;
                        }
                        catch (2Q q) {
                            throw 55.a(q);
                        }
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = class_39653;
                        objectArray4[0] = l4;
                        55.c("F", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22048)), (long)l3);
                        if (zArray != null) return;
                    }
                    catch (2Q q) {
                        throw 55.a(q);
                    }
                }
                class_39652 = class_39653;
            }
            catch (2Q q) {
                throw 55.a(q);
            }
        }
        try {
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = 55.c("F", (Object)class_39652, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22049)), (long)l3);
            objectArray5[0] = l2;
            if (55.c("w", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22050)), (long)l3) == false) return;
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = class_39653;
            objectArray6[0] = l;
            55.c("F", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22051)), (long)l3);
            return;
        }
        catch (2Q q) {
            throw 55.a(q);
        }
    }

    private void 5D(Object[] objectArray) {
        block21: {
            55 v11;
            long l;
            long l2;
            class_3965 class_39652;
            block22: {
                block23: {
                    0Z[] zArray;
                    long l3;
                    block20: {
                        CallSite callSite;
                        CallSite callSite2;
                        block16: {
                            block17: {
                                55 v4;
                                long l4;
                                block18: {
                                    block19: {
                                        class_39652 = (class_3965)objectArray[1];
                                        l2 = (Long)objectArray[0];
                                        long l5 = l2 = b ^ l2;
                                        l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22052))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22053));
                                        l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22054))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22055));
                                        l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22056))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22057));
                                        zArray = 9J.5();
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        callSite2 = 55.c("F", (Object)55.c("\u00f6", (Object)55.c("\u00f6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22058)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22059)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22060)), (long)l2);
                                                        callSite = 55.c("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22061)), (long)l2);
                                                        if (zArray == null) break block16;
                                                        if (55.c("F", (Object)callSite2, (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22062)), (long)l2) != false) break block17;
                                                    }
                                                    catch (2Q q) {
                                                        throw 55.a(q);
                                                    }
                                                    v4 = this;
                                                    if (zArray == null) break block18;
                                                }
                                                catch (2Q q) {
                                                    throw 55.a(q);
                                                }
                                                Object[] objectArray2 = new Object[1];
                                                objectArray2[0] = l3;
                                                if (55.c("\u00f6", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22063)), (long)l2) >= 55.c("F", (Object)55.c("\u00f6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22064)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22065)), (long)l2)) break block19;
                                            }
                                            catch (2Q q) {
                                                throw 55.a(q);
                                            }
                                            55 v8 = this;
                                            55.c("\u00ed", (Object)v8, (int)(55.c("\u00f6", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22066)), (long)l2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22067)), (long)l2);
                                            return;
                                        }
                                        catch (2Q q) {
                                            throw 55.a(q);
                                        }
                                    }
                                    v4 = this;
                                }
                                55.c("\u00ed", (Object)v4, (int)55.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 55.class, 2443)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22068)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22069)), (long)l2);
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = l4;
                                objectArray3[0] = 55.c("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22070)), (long)l2);
                                55.c("w", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22071)), (long)l2);
                            }
                            try {
                                v11 = this;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22072)) < l2 || zArray == null) break block20;
                                callSite2 = 55.c("F", (Object)55.c("\u00f6", (Object)55.c("\u00f6", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22073)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22074)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22075)), (long)l2);
                                callSite = 55.c("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22076)), (long)l2);
                            }
                            catch (2Q q) {
                                throw 55.a(q);
                            }
                        }
                        try {
                            if (55.c("F", (Object)callSite2, (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22077)), (long)l2) == false) break block21;
                            v11 = this;
                        }
                        catch (2Q q) {
                            throw 55.a(q);
                        }
                    }
                    try {
                        try {
                            if (zArray == null) break block22;
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l3;
                            if (55.c("\u00f6", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22078)), (long)l2) >= 55.c("F", (Object)55.c("\u00f6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22079)), (long)l2), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22080)), (long)l2)) break block23;
                        }
                        catch (2Q q) {
                            throw 55.a(q);
                        }
                        55 v16 = this;
                        55.c("\u00ed", (Object)v16, (int)(55.c("\u00f6", (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22081)), (long)l2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22082)), (long)l2);
                        return;
                    }
                    catch (2Q q) {
                        throw 55.a(q);
                    }
                }
                v11 = this;
            }
            55.c("\u00ed", (Object)v11, (int)55.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 55.class, 2444)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22083)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22084)), (long)l2);
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = l;
            objectArray5[1] = true;
            objectArray5[0] = class_39652;
            55.c("w", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22085)), (long)l2);
        }
    }

    private void 5C(Object[] objectArray) {
        block21: {
            55 v10;
            long l;
            class_3965 class_39652;
            long l2;
            block22: {
                block23: {
                    0Z[] zArray;
                    long l3;
                    block20: {
                        CallSite callSite;
                        reference var10_7;
                        block16: {
                            block17: {
                                55 v4;
                                block18: {
                                    block19: {
                                        l2 = (Long)objectArray[0];
                                        class_39652 = (class_3965)objectArray[1];
                                        long l4 = l2 = b ^ l2;
                                        l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22086))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22087));
                                        l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22088))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22089));
                                        zArray = 9J.5();
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l3;
                                        var10_7 = 55.c("F", (Object)55.c("\u00f6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22090)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22091)), (long)l2) - true;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        callSite = 55.c("F", (Object)55.c("F", (Object)55.c("\u00f6", (Object)55.c("\u00f6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22092)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22093)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22094)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22095)), (long)l2);
                                                        if (zArray == null) break block16;
                                                        if (callSite == var10_7) break block17;
                                                    }
                                                    catch (2Q q) {
                                                        throw 55.a(q);
                                                    }
                                                    v4 = this;
                                                    if (zArray == null) break block18;
                                                }
                                                catch (2Q q) {
                                                    throw 55.a(q);
                                                }
                                                Object[] objectArray3 = new Object[1];
                                                objectArray3[0] = l3;
                                                if (55.c("\u00f6", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22096)), (long)l2) >= 55.c("F", (Object)55.c("\u00f6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22097)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22098)), (long)l2)) break block19;
                                            }
                                            catch (2Q q) {
                                                throw 55.a(q);
                                            }
                                            55 v8 = this;
                                            55.c("\u00ed", (Object)v8, (int)(55.c("\u00f6", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22099)), (long)l2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22100)), (long)l2);
                                            return;
                                        }
                                        catch (2Q q) {
                                            throw 55.a(q);
                                        }
                                    }
                                    55.c("\u00ed", (Object)this, (int)55.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 55.class, 2445)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22101)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22102)), (long)l2);
                                    v4 = this;
                                }
                                55.c("F", (Object)55.c("F", (Object)55.c("\u00f6", (Object)55.c("\u00f6", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22103)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22104)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22105)), (long)l2), (int)var10_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22106)), (long)l2);
                            }
                            try {
                                v10 = this;
                                if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22107)) || zArray == null) break block20;
                                callSite = 55.c("F", (Object)55.c("F", (Object)55.c("\u00f6", (Object)55.c("\u00f6", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22108)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22109)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22110)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22111)), (long)l2);
                            }
                            catch (2Q q) {
                                throw 55.a(q);
                            }
                        }
                        try {
                            if (callSite != var10_7) break block21;
                            v10 = this;
                        }
                        catch (2Q q) {
                            throw 55.a(q);
                        }
                    }
                    try {
                        try {
                            if (zArray == null) break block22;
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l3;
                            if (55.c("\u00f6", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22112)), (long)l2) >= 55.c("F", (Object)55.c("\u00f6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22113)), (long)l2), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22114)), (long)l2)) break block23;
                        }
                        catch (2Q q) {
                            throw 55.a(q);
                        }
                        55 v15 = this;
                        55.c("\u00ed", (Object)v15, (int)(55.c("\u00f6", (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22115)), (long)l2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22116)), (long)l2);
                        return;
                    }
                    catch (2Q q) {
                        throw 55.a(q);
                    }
                }
                v10 = this;
            }
            55.c("\u00ed", (Object)v10, (int)55.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 55.class, 2446)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22117)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22118)), (long)l2);
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = l;
            objectArray5[1] = true;
            objectArray5[0] = class_39652;
            55.c("w", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22119)), (long)l2);
        }
    }

    private void 3O(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        55.c("\u00ed", (Object)this, (int)55.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 55.class, 2447)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22120)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22121)), (long)l);
        55.c("\u00ed", (Object)this, (int)55.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 55.class, 2448)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22122)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22123)), (long)l);
        55.c("\u00ed", (Object)this, (int)55.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 55.class, 2449)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22124)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22125)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(55.class, 200);
                55.b = dev.krypton.d.a(-6517153528661863212L, -6169248028484879521L, MethodHandles.lookup().lookupClass()).a(234219426247839L);
                55.i = new Object[90];
                55.j = new String[90];
                55.b();
                55.e = new HashMap<K, V>(13);
                var0 = 55.b ^ 106781003269166L;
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
                var8_3 = new long[7];
                var5_4 = 0;
                var6_5 = "\u00a8\u007fEx;1*r\u0085Q\u00b2~\u00f7\u0095\u00f7\u00fd\u00d6\u00aa\u00aezj!\u0084]\u009f/M\u0003\u0017\u001b\u00e9\u00b0a\u0092\"\u00af\u00e7\u00a4\u0094\u00e6";
                var7_6 = "\u00a8\u007fEx;1*r\u0085Q\u00b2~\u00f7\u0095\u00f7\u00fd\u00d6\u00aa\u00aezj!\u0084]\u009f/M\u0003\u0017\u001b\u00e9\u00b0a\u0092\"\u00af\u00e7\u00a4\u0094\u00e6".length();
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
                    var6_5 = "\u0002/!\u00bfK-\u00a6\u00b5D\u0007\f\u0001\u00beV\u00e4|";
                    var7_6 = "\u0002/!\u00bfK-\u00a6\u00b5D\u0007\f\u0001\u00beV\u00e4|".length();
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
        55.c = var8_3;
        55.d = new Integer[7];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22126))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 55.class, 2450));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12879)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12880)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12881), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 55.class, 2451))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 55.class, 2452))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 55.class, 2453))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 55.class, 2454));
            55.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 55.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12882)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12883)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12884)) + methodType.toString(), exception);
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
            case 0 -> 42;
            case 1 -> 44;
            case 2 -> 26;
            case 3 -> 55;
            case 4 -> 39;
            case 5 -> 22;
            case 6 -> 47;
            case 7 -> 25;
            case 8 -> 52;
            case 9 -> 14;
            case 10 -> 46;
            case 11 -> 8;
            case 12 -> 5;
            case 13 -> 30;
            case 14 -> 59;
            case 15 -> 50;
            case 16 -> 0;
            case 17 -> 28;
            case 18 -> 20;
            case 19 -> 16;
            case 20 -> 36;
            case 21 -> 60;
            case 22 -> 53;
            case 23 -> 43;
            case 24 -> 41;
            case 25 -> 11;
            case 26 -> 17;
            case 27 -> 19;
            case 28 -> 45;
            case 29 -> 2;
            case 30 -> 6;
            case 31 -> 40;
            case 32 -> 49;
            case 33 -> 48;
            case 34 -> 3;
            case 35 -> 13;
            case 36 -> 24;
            case 37 -> 21;
            case 38 -> 32;
            case 39 -> 54;
            case 40 -> 15;
            case 41 -> 61;
            case 42 -> 27;
            case 43 -> 23;
            case 44 -> 51;
            case 45 -> 58;
            case 46 -> 56;
            case 47 -> 10;
            case 48 -> 34;
            case 49 -> 62;
            case 50 -> 29;
            case 51 -> 57;
            case 52 -> 9;
            case 53 -> 38;
            case 54 -> 31;
            case 55 -> 35;
            case 56 -> 63;
            case 57 -> 18;
            case 58 -> 4;
            case 59 -> 1;
            case 60 -> 7;
            case 61 -> 37;
            case 62 -> 12;
            default -> 33;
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
        55.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12885);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12886);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12887);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12888);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12889);
        objectArray[5] = Void.TYPE;
        55.j[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12890);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12891);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12892);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12893);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12894);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12895);
        objectArray[11] = Boolean.TYPE;
        55.j[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12896);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12897);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12898);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12899);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12900);
        objectArray[16] = Long.TYPE;
        55.j[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12901);
        objectArray[17] = Integer.TYPE;
        55.j[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12902);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12903);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12904);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12905);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12906);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12907);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12908);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12909);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12910);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12911);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12912);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12913);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12914);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12915);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12916);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12917);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12918);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12919);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12920);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12921);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12922);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12923);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12924);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12925);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12926);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12927);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12928);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12929);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12930);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12931);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12932);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12933);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12934);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12935);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12936);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12937);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12938);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12939);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12940);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12941);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12942);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12943);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12944);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12945);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12946);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12947);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12948);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12949);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12950);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12951);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12952);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12953);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12954);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12955);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12956);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12957);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12958);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12959);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12960);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12961);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12962);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12963);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12964);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12965);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12966);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12967);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12968);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12969);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12970);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12971);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12972);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12973);
        Object[] objectArray2 = objectArray;
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12974);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 55.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                55.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 55.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 55.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 55.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 55.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 55.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 55.c(clazz3, string2, clazz2)) != null) {
                    55.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 55.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        55.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12975))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 55.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22127), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12976)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 55.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 55.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 55.e(l, l2);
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
                clazz3 = 55.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 55.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 55.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        55.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12977))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 55.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22128), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 55.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        55.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12978))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 55.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 55.class, 22129), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12979)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12980));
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
            if (c == '\u00f6' || c == '\u00ed' || c == '\u00a3' || c == '\u00fa') {
                field = 55.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f6' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 55.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'F' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'w' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12981)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12982)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12983)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 55.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12984)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12985)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 55.class, 12986)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(55.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(55.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

