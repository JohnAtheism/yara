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
import dev.krypton.4e;
import dev.krypton.5_;
import dev.krypton.5u;
import dev.krypton.94;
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
import net.minecraft.class_1792;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5T
extends 5u {
    private 4e 4;
    private 4X 0;
    private int 85;
    private boolean 8;
    private 5_ 5;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String AxJxKBaPQn = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5T(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27003))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27004));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    private static int 1(Object[] objectArray) {
        int n;
        block4: {
            int n2;
            block5: {
                n2 = (Integer)objectArray[1];
                long l = (Long)objectArray[0];
                l = b ^ l;
                0Z[] zArray = 9J.5();
                try {
                    try {
                        n = n2;
                        if (zArray == null) break block4;
                        if (n >= 5T.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5T.class, 2990)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27005)) ^ l))) break block5;
                    }
                    catch (2Q q) {
                        throw 5T.a(q);
                    }
                    return (int)(5T.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5T.class, 2991)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27006)) ^ l)) + n2);
                }
                catch (2Q q) {
                    throw 5T.a(q);
                }
            }
            n = n2;
        }
        return n;
    }

    @Override
    public native void 3();

    @3T
    public void 4(94 var1_1) {
        5T t;
        long l;
        long l2;
        block10: {
            block11: {
                0Z[] zArray;
                block8: {
                    block9: {
                        long l3 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27007));
                        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27008))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27009));
                        l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27010))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27011));
                        zArray = 9J.5();
                        try {
                            try {
                                t = this;
                                if (zArray == null) break block8;
                                Object[] objectArray = new Object[2];
                                objectArray[1] = 5T.c("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27013)), (long)l2);
                                objectArray[0] = l4;
                                if (5T.c("\u00c1", (Object)5T.c("\u00f9", (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27012)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27014)), (long)l2) != false) break block9;
                            }
                            catch (2Q q) {
                                throw 5T.a(q);
                            }
                            return;
                        }
                        catch (2Q q) {
                            throw 5T.a(q);
                        }
                    }
                    t = this;
                }
                try {
                    try {
                        if (zArray == null) break block10;
                        if (5T.c("\u00f9", (Object)5T.c("\u00f9", (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27015)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27016)), (long)l2) != null) break block11;
                    }
                    catch (2Q q) {
                        throw 5T.a(q);
                    }
                    return;
                }
                catch (2Q q) {
                    throw 5T.a(q);
                }
            }
            5T.c("\u00c9", (Object)this, (boolean)5T.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5T.class, 2992)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27017)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27018)), (long)l2);
            t = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        5T.c("\u00c9", (Object)t, (int)5T.c("\u00c1", (Object)5T.c("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27019)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27020)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27021)), (long)l2);
    }

    @3T
    public void 0(4a a2) {
        block56: {
            CallSite callSite;
            long l;
            long l2;
            long l3;
            block57: {
                5T t;
                0Z[] zArray;
                long l4;
                block54: {
                    block55: {
                        block53: {
                            block52: {
                                5T t2;
                                block44: {
                                    block45: {
                                        block50: {
                                            CallSite callSite2;
                                            block51: {
                                                5T t3;
                                                block48: {
                                                    block49: {
                                                        block46: {
                                                            block47: {
                                                                long l5;
                                                                block42: {
                                                                    block43: {
                                                                        long l6;
                                                                        long l7;
                                                                        block40: {
                                                                            block41: {
                                                                                long l8 = l3 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27022));
                                                                                l5 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27023))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27024));
                                                                                l7 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27025))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27026));
                                                                                l6 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27027))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27028));
                                                                                l2 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27029))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27030));
                                                                                l = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27031))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27032));
                                                                                l4 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27033))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27034));
                                                                                zArray = 9J.5();
                                                                                try {
                                                                                    try {
                                                                                        t2 = this;
                                                                                        if (zArray == null) break block40;
                                                                                        if (5T.c("\u00f9", (Object)5T.c("\u00f9", (Object)t2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27035)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27036)), (long)l3) != null) break block41;
                                                                                    }
                                                                                    catch (2Q q) {
                                                                                        throw 5T.a(q);
                                                                                    }
                                                                                    return;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 5T.a(q);
                                                                                }
                                                                            }
                                                                            t2 = this;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if (zArray == null) break block42;
                                                                                        Object[] objectArray = new Object[1];
                                                                                        objectArray[0] = l7;
                                                                                        if (5T.c("\u00c1", (Object)5T.c("\u00f9", (Object)t2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27037)), (long)l3), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27038)), (long)l3) == false) break block43;
                                                                                    }
                                                                                    catch (2Q q) {
                                                                                        throw 5T.a(q);
                                                                                    }
                                                                                    t2 = this;
                                                                                    if (zArray == null) break block42;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 5T.a(q);
                                                                                }
                                                                                Object[] objectArray = new Object[1];
                                                                                objectArray[0] = l6;
                                                                                if (5T.c("\u00c1", (Object)5T.c("\u00f9", (Object)t2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27039)), (long)l3), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27040)), (long)l3) == false) break block43;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 5T.a(q);
                                                                            }
                                                                            return;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 5T.a(q);
                                                                        }
                                                                    }
                                                                    t2 = this;
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (zArray == null) break block44;
                                                                                Object[] objectArray = new Object[2];
                                                                                objectArray[1] = 5T.c("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27042)), (long)l3);
                                                                                objectArray[0] = l5;
                                                                                if (5T.c("\u00c1", (Object)5T.c("\u00f9", (Object)t2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27041)), (long)l3), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27043)), (long)l3) == false) break block45;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 5T.a(q);
                                                                            }
                                                                            t3 = this;
                                                                            if (zArray == null) break block46;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 5T.a(q);
                                                                        }
                                                                        if (5T.c("\u00f9", (Object)t3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27044)), (long)l3) != false) break block47;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 5T.a(q);
                                                                    }
                                                                    return;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 5T.a(q);
                                                                }
                                                            }
                                                            t3 = this;
                                                        }
                                                        try {
                                                            try {
                                                                if (zArray == null) break block48;
                                                                if (5T.c("\u00f9", (Object)t3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27045)), (long)l3) <= 0) break block49;
                                                            }
                                                            catch (2Q q) {
                                                                throw 5T.a(q);
                                                            }
                                                            5T t4 = this;
                                                            5T.c("\u00c9", (Object)t4, (int)(5T.c("\u00f9", (Object)t4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27046)), (long)l3) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27047)), (long)l3);
                                                            return;
                                                        }
                                                        catch (2Q q) {
                                                            throw 5T.a(q);
                                                        }
                                                    }
                                                    5T.c("\u00c9", (Object)this, (boolean)5T.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5T.class, 2993)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27048)) ^ l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27049)), (long)l3);
                                                    t3 = this;
                                                }
                                                Object[] objectArray = new Object[2];
                                                objectArray[1] = l4;
                                                objectArray[0] = 5T.c("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27050)), (long)l3);
                                                callSite2 = 5T.c("\u00c1", (Object)t3, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27051)), (long)l3);
                                                try {
                                                    try {
                                                        if (zArray == null) break block50;
                                                        if (callSite2 != -1) break block51;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5T.a(q);
                                                    }
                                                    return;
                                                }
                                                catch (2Q q) {
                                                    throw 5T.a(q);
                                                }
                                            }
                                            Object[] objectArray = new Object[2];
                                            objectArray[1] = (int)callSite2;
                                            objectArray[0] = l2;
                                            5T.c("\u00c1", (Object)5T.c("\u00f9", (Object)5T.c("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27052)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27053)), (long)l3), (int)5T.c("\u00f9", (Object)5T.c("\u00f9", (Object)5T.c("\u00f9", (Object)5T.c("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27054)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27055)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27056)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27057)), (long)l3), (int)5T.c("I", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27058)), (long)l3), (int)5T.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5T.class, 2994)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27059)) ^ l3)), (Object)5T.c("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27060)), (long)l3), (Object)5T.c("\u00f9", (Object)5T.c("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27061)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27062)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27063)), (long)l3);
                                            5T.c("\u00c1", (Object)5T.c("\u00f9", (Object)5T.c("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27064)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27065)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27066)), (long)l3);
                                        }
                                        return;
                                    }
                                    t2 = this;
                                }
                                CallSite callSite3 = 5T.c("\u00c1", (Object)5T.c("\u00f9", (Object)5T.c("\u00f9", (Object)t2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27067)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27068)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27069)), (long)l3);
                                CallSite callSite4 = 5T.c("\u00c1", (Object)callSite3, (int)5T.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5T.class, 2995)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27070)) ^ l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27071)), (long)l3);
                                try {
                                    try {
                                        if (zArray == null) break block52;
                                        if (5T.c("\u00c1", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27072)), (long)l3) != 5T.c("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27073)), (long)l3)) break block53;
                                    }
                                    catch (2Q q) {
                                        throw 5T.a(q);
                                    }
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l;
                                    5T.c("\u00c9", (Object)this, (int)5T.c("\u00c1", (Object)5T.c("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27074)), (long)l3), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27075)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27076)), (long)l3);
                                }
                                catch (2Q q) {
                                    throw 5T.a(q);
                                }
                            }
                            return;
                        }
                        try {
                            try {
                                t = this;
                                if (zArray == null) break block54;
                                if (5T.c("\u00f9", (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27077)), (long)l3) <= 0) break block55;
                            }
                            catch (2Q q) {
                                throw 5T.a(q);
                            }
                            5T t5 = this;
                            5T.c("\u00c9", (Object)t5, (int)(5T.c("\u00f9", (Object)t5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27078)), (long)l3) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27079)), (long)l3);
                            return;
                        }
                        catch (2Q q) {
                            throw 5T.a(q);
                        }
                    }
                    t = this;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l4;
                objectArray[0] = 5T.c("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27080)), (long)l3);
                callSite = 5T.c("\u00c1", (Object)t, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27081)), (long)l3);
                try {
                    try {
                        if (zArray == null) break block56;
                        if (callSite != -1) break block57;
                    }
                    catch (2Q q) {
                        throw 5T.a(q);
                    }
                    return;
                }
                catch (2Q q) {
                    throw 5T.a(q);
                }
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)callSite;
            objectArray[0] = l2;
            5T.c("\u00c1", (Object)5T.c("\u00f9", (Object)5T.c("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27082)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27083)), (long)l3), (int)5T.c("\u00f9", (Object)5T.c("\u00f9", (Object)5T.c("\u00f9", (Object)5T.c("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27084)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27085)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27086)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27087)), (long)l3), (int)5T.c("I", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27088)), (long)l3), (int)5T.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5T.class, 2996)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27089)) ^ l3)), (Object)5T.c("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27090)), (long)l3), (Object)5T.c("\u00f9", (Object)5T.c("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27091)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27092)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27093)), (long)l3);
            5T.c("\u00c1", (Object)5T.c("\u00f9", (Object)5T.c("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27094)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27095)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27096)), (long)l3);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            5T.c("\u00c9", (Object)this, (int)5T.c("\u00c1", (Object)5T.c("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27097)), (long)l3), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27098)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27099)), (long)l3);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public int 5(Object[] var1_1) {
        block13: {
            block11: {
                block12: {
                    var2_2 = (Long)var1_1[1];
                    var5_3 = ((var2_2 = 5T.b ^ var2_2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27100))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27101));
                    var7_4 = 9J.5();
                    try {
                        try {
                            v0 = 5T.c("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27102)), (long)var2_2);
                            if (var7_4 == null) break block11;
                            if (5T.c("\u00f9", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27103)), (long)var2_2) != null) break block12;
                        }
                        catch (2Q v1) {
                            throw 5T.a(v1);
                        }
                        return -1;
                    }
                    catch (2Q v2) {
                        throw 5T.a(v2);
                    }
                }
                v0 = 5T.c("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27104)), (long)var2_2);
            }
            var8_5 = 5T.c("\u00c1", (Object)5T.c("\u00f9", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27105)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27106)), (long)var2_2);
            v3 = new Object[2];
            v3[1] = var5_3;
            v3[0] = 0L;
            var9_6 = (int)5T.c("\u00c1", (Object)this, (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27107)), (long)var2_2);
            var10_7 = 0;
            while (var10_7 < var9_6) {
                block15: {
                    block14: {
                        try {
                            try {
                                v4 /* !! */  = (int)5T.c("\u00c1", (Object)5T.c("\u00c1", (Object)var8_5, (int)var10_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27108)), (long)var2_2), (Object)((class_1792)var1_1[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27109)), (long)var2_2);
                                v5 = var7_4;
                                if (var2_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27110))) {
                                    if (v5 == null) break block13;
                                    v5 = var7_4;
                                }
                                if (v5 == null) break block14;
                            }
                            catch (2Q v6) {
                                throw 5T.a(v6);
                            }
                            if (v4 /* !! */  == 0) break block15;
                        }
                        catch (2Q v7) {
                            throw 5T.a(v7);
                        }
                        v8 = var10_7;
                    }
                    return v8;
                }
                ++var10_7;
lbl49:
                // 2 sources

                ** while (var7_4 == null)
lbl50:
                // 1 sources

            }
lbl51:
            // 2 sources

            if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27111))) ** GOTO lbl49
            v4 /* !! */  = -1;
        }
        return v4 /* !! */ ;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(5T.class, 153);
                5T.b = dev.krypton.d.a(1214355930720059214L, 1914322877501840506L, MethodHandles.lookup().lookupClass()).a(42860258345007L);
                5T.i = new Object[67];
                5T.j = new String[67];
                5T.b();
                5T.e = new HashMap<K, V>(13);
                var0 = 5T.b ^ 57683308073664L;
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
                var8_3 = new long[10];
                var5_4 = 0;
                var6_5 = "\u008b\u0098\u0015A\u001a\u00bela\u00ea|<\u00c2m\u00f5l\u00b5\u00b5\u009c\u00ae\u00a9&\u00d6\u00b3\u001f\u0094\u00e565\u00b4\u00d0\u0097\u0085\u0015W]\u00b3P>\u00bb}\u00a7\u00a1\u00bf\u00d4\u00d5I\u00a3\u00d4i\u00cf\u0080\u00d7I\u00eb\u00a7m\u00ad\"~\u00e3\u0090HBA";
                var7_6 = "\u008b\u0098\u0015A\u001a\u00bela\u00ea|<\u00c2m\u00f5l\u00b5\u00b5\u009c\u00ae\u00a9&\u00d6\u00b3\u001f\u0094\u00e565\u00b4\u00d0\u0097\u0085\u0015W]\u00b3P>\u00bb}\u00a7\u00a1\u00bf\u00d4\u00d5I\u00a3\u00d4i\u00cf\u0080\u00d7I\u00eb\u00a7m\u00ad\"~\u00e3\u0090HBA".length();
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
                    var6_5 = "x=\fK\u00a0bpU\u00f3\u00ea\u0090\u00d9\u00b2/\u00b8b";
                    var7_6 = "x=\fK\u00a0bpU\u00f3\u00ea\u0090\u00d9\u00b2/\u00b8b".length();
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
        5T.c = var8_3;
        5T.d = new Integer[10];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27112))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5T.class, 2997));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15644)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15645)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15646), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5T.class, 2998))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5T.class, 2999))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5T.class, 3000))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5T.class, 3001));
            5T.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5T.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15647)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15648)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15649)) + methodType.toString(), exception);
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
            case 0 -> 40;
            case 1 -> 45;
            case 2 -> 29;
            case 3 -> 31;
            case 4 -> 37;
            case 5 -> 8;
            case 6 -> 34;
            case 7 -> 55;
            case 8 -> 49;
            case 9 -> 43;
            case 10 -> 56;
            case 11 -> 21;
            case 12 -> 7;
            case 13 -> 0;
            case 14 -> 63;
            case 15 -> 57;
            case 16 -> 36;
            case 17 -> 38;
            case 18 -> 59;
            case 19 -> 3;
            case 20 -> 1;
            case 21 -> 6;
            case 22 -> 24;
            case 23 -> 54;
            case 24 -> 11;
            case 25 -> 22;
            case 26 -> 25;
            case 27 -> 9;
            case 28 -> 42;
            case 29 -> 33;
            case 30 -> 53;
            case 31 -> 5;
            case 32 -> 17;
            case 33 -> 15;
            case 34 -> 52;
            case 35 -> 20;
            case 36 -> 14;
            case 37 -> 35;
            case 38 -> 61;
            case 39 -> 32;
            case 40 -> 4;
            case 41 -> 41;
            case 42 -> 12;
            case 43 -> 51;
            case 44 -> 27;
            case 45 -> 62;
            case 46 -> 23;
            case 47 -> 46;
            case 48 -> 10;
            case 49 -> 16;
            case 50 -> 2;
            case 51 -> 13;
            case 52 -> 47;
            case 53 -> 18;
            case 54 -> 19;
            case 55 -> 58;
            case 56 -> 26;
            case 57 -> 39;
            case 58 -> 28;
            case 59 -> 30;
            case 60 -> 48;
            case 61 -> 44;
            case 62 -> 50;
            default -> 60;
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
        5T.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15650);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15651);
        objectArray[2] = Boolean.TYPE;
        5T.j[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15652);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15653);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15654);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15655);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15656);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15657);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15658);
        objectArray[9] = Integer.TYPE;
        5T.j[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15659);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15660);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15661);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15662);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15663);
        objectArray[14] = Void.TYPE;
        5T.j[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15664);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15665);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15666);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15667);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15668);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15669);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15670);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15671);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15672);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15673);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15674);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15675);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15676);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15677);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15678);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15679);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15680);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15681);
        objectArray[32] = Long.TYPE;
        5T.j[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15682);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15683);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15684);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15685);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15686);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15687);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15688);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15689);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15690);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15691);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15692);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15693);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15694);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15695);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15696);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15697);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15698);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15699);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15700);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15701);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15702);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15703);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15704);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15705);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15706);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15707);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15708);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15709);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15710);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15711);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15712);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15713);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15714);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15715);
        Object[] objectArray2 = objectArray;
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15716);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5T.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                5T.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 5T.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5T.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5T.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 5T.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5T.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5T.c(clazz3, string2, clazz2)) != null) {
                    5T.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5T.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5T.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15717))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5T.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27113), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15718)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5T.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5T.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5T.e(l, l2);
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
                clazz3 = 5T.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5T.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5T.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5T.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15719))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5T.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27114), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5T.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5T.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15720))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5T.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5T.class, 27115), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15721)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15722));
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
            if (c == '\u00f9' || c == '\u00c9' || c == 'y' || c == '\u00f2') {
                field = 5T.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c9' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5T.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c1' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'I' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15723)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15724)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15725)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5T.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15726)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15727)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5T.class, 15728)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5T.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5T.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

