/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.1F;
import dev.krypton.2J;
import dev.krypton.2Q;
import dev.krypton.6n;
import dev.krypton.9f;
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
import net.minecraft.class_1799;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 3A {
    private static final long a;
    private static final long[] b;
    private static final Long[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String xffqxOXMVl = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 3A() {
    }

    public static void 7(Object[] objectArray) {
        9f f = (9f)((Object)objectArray[0]);
        String string = (String)objectArray[1];
        String string2 = (String)objectArray[2];
        long l = (Long)objectArray[3];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9943))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9944));
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = (long)3A.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3A.class, 1107)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9945)) ^ l));
        objectArray2[4] = null;
        objectArray2[3] = string2;
        objectArray2[2] = string;
        objectArray2[1] = f;
        objectArray2[0] = l2;
        3A.b("U", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9946)), (long)l);
    }

    public static void 4(Object[] objectArray) {
        String string = (String)objectArray[1];
        9f f = (9f)((Object)objectArray[0]);
        class_1799 class_17992 = (class_1799)objectArray[3];
        String string2 = (String)objectArray[2];
        long l = (Long)objectArray[4];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9947))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9948));
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = (long)3A.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3A.class, 1108)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9949)) ^ l));
        objectArray2[4] = class_17992;
        objectArray2[3] = string2;
        objectArray2[2] = string;
        objectArray2[1] = f;
        objectArray2[0] = l2;
        3A.b("U", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9950)), (long)l);
    }

    public static void 6(Object[] objectArray) {
        block33: {
            CallSite callSite;
            1F f;
            long l;
            long l2;
            block34: {
                0Z[] zArray;
                block32: {
                    long l3;
                    long l4;
                    block31: {
                        Object object;
                        Object object2;
                        int n;
                        int n2;
                        int n3;
                        block30: {
                            block29: {
                                String string;
                                long l5;
                                String string2;
                                block28: {
                                    Object object3;
                                    long l6;
                                    long l7;
                                    9f f2;
                                    String string3;
                                    block27: {
                                        block26: {
                                            class_1799 class_17992;
                                            block25: {
                                                string3 = (String)objectArray[2];
                                                string2 = (String)objectArray[3];
                                                l2 = (Long)objectArray[0];
                                                l4 = (Long)objectArray[5];
                                                class_17992 = (class_1799)objectArray[4];
                                                f2 = (9f)((Object)objectArray[1]);
                                                long l8 = l2 = a ^ l2;
                                                l = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9951))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9952));
                                                l5 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9953))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9954));
                                                long l9 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9955))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9956));
                                                n3 = (int)(l9 >>> 32);
                                                n2 = (int)(l9 << 32 >>> 48);
                                                n = (int)(l9 << 48 >>> 48);
                                                l3 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9957))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9958));
                                                l7 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9959))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9960));
                                                l6 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9961))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9962));
                                                zArray = 2J.3();
                                                try {
                                                    object3 = class_17992;
                                                    if (zArray == null) break block25;
                                                    if (object3 == null) break block26;
                                                }
                                                catch (2Q q) {
                                                    throw 3A.a(q);
                                                }
                                                object3 = class_17992;
                                            }
                                            try {
                                                try {
                                                    if (zArray == null) break block27;
                                                    if (3A.b("\u00a3", (Object)object3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9963)), (long)l2) != false) break block26;
                                                }
                                                catch (2Q q) {
                                                    throw 3A.a(q);
                                                }
                                                object3 = class_17992;
                                                break block27;
                                            }
                                            catch (2Q q) {
                                                throw 3A.a(q);
                                            }
                                        }
                                        object3 = 3A.b("\u00a3", (Object)((Object)f2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9964)), (long)l2);
                                    }
                                    object2 = object3;
                                    try {
                                        Object[] objectArray2 = new Object[6];
                                        objectArray2[5] = l6;
                                        objectArray2[4] = l4;
                                        objectArray2[3] = object2;
                                        objectArray2[2] = string2;
                                        objectArray2[1] = string3;
                                        objectArray2[0] = f2;
                                        if (3A.b("U", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9965)), (long)l2) != false) {
                                            return;
                                        }
                                    }
                                    catch (2Q q) {
                                        throw 3A.a(q);
                                    }
                                    f = new 1F(l7, string3);
                                    try {
                                        string = string2;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9966)) < l2 || zArray == null) break block28;
                                        if (string == null) break block29;
                                    }
                                    catch (2Q q) {
                                        throw 3A.a(q);
                                    }
                                    string = string2;
                                }
                                try {
                                    if (3A.b("\u00a3", string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9967)), (long)l2) == false) {
                                        3A.b("\u00a3", (Object)f, (Object)string2, (long)l5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9968)), (long)l2);
                                    }
                                }
                                catch (2Q q) {
                                    throw 3A.a(q);
                                }
                            }
                            try {
                                object = object2;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9969)) < l2 || zArray == null) break block30;
                                if (object == null) break block31;
                            }
                            catch (2Q q) {
                                throw 3A.a(q);
                            }
                            object = object2;
                        }
                        try {
                            if (3A.b("\u00a3", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9970)), (long)l2) == false) {
                                3A.b("\u00a3", (Object)f, (int)n3, (short)((short)n2), (char)((char)n), (Object)3A.b("\u00a3", (Object)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9971)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9972)), (long)l2);
                            }
                        }
                        catch (2Q q) {
                            throw 3A.a(q);
                        }
                    }
                    try {
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l3;
                        objectArray3[0] = l4;
                        3A.b("\u00a3", (Object)f, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9973)), (long)l2);
                        callSite = 3A.b("\u00c0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9974)), (long)l2);
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9975)) < l2 || zArray == null) break block32;
                        if (callSite == null) break block33;
                    }
                    catch (2Q q) {
                        throw 3A.a(q);
                    }
                    callSite = 3A.b("\u00c0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9976)), (long)l2);
                }
                try {
                    try {
                        if (zArray == null) break block34;
                        if (3A.b("\u00a3", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9977)), (long)l2) == null) break block33;
                    }
                    catch (2Q q) {
                        throw 3A.a(q);
                    }
                    callSite = 3A.b("\u00c0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9978)), (long)l2);
                }
                catch (2Q q) {
                    throw 3A.a(q);
                }
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            3A.b("\u00a3", (Object)3A.b("\u00a3", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9979)), (long)l2), (Object)3A.b("\u00a3", (Object)f, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9980)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9981)), (long)l2);
        }
    }

    public static boolean 4(Object[] objectArray) {
        Object object;
        6n n;
        long l;
        9f f;
        String string;
        long l2;
        long l3;
        String string2;
        block26: {
            block25: {
                0Z[] zArray;
                class_1799 class_17992;
                block24: {
                    block23: {
                        Object object2;
                        block22: {
                            block21: {
                                6n n2;
                                long l4;
                                block20: {
                                    block17: {
                                        Object[] objectArray2;
                                        CallSite callSite;
                                        long l5;
                                        block18: {
                                            long l6;
                                            block19: {
                                                block16: {
                                                    string2 = (String)objectArray[2];
                                                    l3 = (Long)objectArray[5];
                                                    l2 = (Long)objectArray[4];
                                                    class_17992 = (class_1799)objectArray[3];
                                                    string = (String)objectArray[1];
                                                    f = (9f)((Object)objectArray[0]);
                                                    long l7 = l3 = a ^ l3;
                                                    l4 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9982))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9983));
                                                    l6 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9984))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9985));
                                                    l5 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9986))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9987));
                                                    l = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9988))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9989));
                                                    zArray = 2J.3();
                                                    n = null;
                                                    try {
                                                        callSite = 3A.b("\u00c0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9990)), (long)l3);
                                                        if (zArray == null) break block16;
                                                        if (callSite == null) break block17;
                                                    }
                                                    catch (2Q q) {
                                                        throw 3A.a(q);
                                                    }
                                                    callSite = 3A.b("\u00c0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9991)), (long)l3);
                                                }
                                                try {
                                                    try {
                                                        objectArray2 = zArray;
                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9992)) <= l3) break block18;
                                                        if (objectArray2 == null) break block19;
                                                        Object[] objectArray3 = new Object[1];
                                                        objectArray3[0] = l6;
                                                        if (3A.b("\u00a3", (Object)callSite, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9993)), (long)l3) == null) break block17;
                                                    }
                                                    catch (2Q q) {
                                                        throw 3A.a(q);
                                                    }
                                                    callSite = 3A.b("\u00c0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9994)), (long)l3);
                                                }
                                                catch (2Q q) {
                                                    throw 3A.a(q);
                                                }
                                            }
                                            Object[] objectArray4 = new Object[1];
                                            objectArray2 = objectArray4;
                                            objectArray4[0] = l6;
                                        }
                                        Object[] objectArray5 = new Object[2];
                                        objectArray5[1] = l5;
                                        objectArray5[0] = 6n.class;
                                        n = (6n)((Object)3A.b("\u00a3", (Object)3A.b("\u00a3", (Object)callSite, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9995)), (long)l3), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9996)), (long)l3));
                                    }
                                    try {
                                        n2 = n;
                                        if (l3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9997)) || zArray == null) break block20;
                                        if (n2 == null) break block21;
                                    }
                                    catch (2Q q) {
                                        throw 3A.a(q);
                                    }
                                    n2 = n;
                                }
                                try {
                                    Object[] objectArray6 = new Object[1];
                                    objectArray6[0] = l4;
                                    object2 = 3A.b("\u00a3", n2, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9998)), (long)l3);
                                    if (zArray == null) break block22;
                                    if (object2) break block23;
                                }
                                catch (2Q q) {
                                    throw 3A.a(q);
                                }
                            }
                            object2 = false;
                        }
                        return object2;
                    }
                    try {
                        object = class_17992;
                        if (l3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 9999)) || zArray == null) break block24;
                        if (object == null) break block25;
                    }
                    catch (2Q q) {
                        throw 3A.a(q);
                    }
                    object = class_17992;
                }
                try {
                    try {
                        if (zArray == null) break block26;
                        if (3A.b("\u00a3", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10000)), (long)l3) != false) break block25;
                    }
                    catch (2Q q) {
                        throw 3A.a(q);
                    }
                    object = class_17992;
                    break block26;
                }
                catch (2Q q) {
                    throw 3A.a(q);
                }
            }
            object = 3A.b("\u00a3", (Object)((Object)f), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10001)), (long)l3);
        }
        class_1799 class_17993 = object;
        Object[] objectArray7 = new Object[6];
        objectArray7[5] = l2;
        objectArray7[4] = class_17993;
        objectArray7[3] = l;
        objectArray7[2] = string2;
        objectArray7[1] = string;
        objectArray7[0] = f;
        3A.b("\u00a3", (Object)n, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10002)), (long)l3);
        return true;
    }

    public static boolean 3(Object[] objectArray) {
        Object object;
        6n n;
        long l;
        String string;
        9f f;
        long l2;
        String string2;
        long l3;
        block21: {
            block20: {
                0Z[] zArray;
                class_1799 class_17992;
                block19: {
                    block16: {
                        Object[] objectArray2;
                        CallSite callSite;
                        long l4;
                        block17: {
                            long l5;
                            block18: {
                                block15: {
                                    l3 = (Long)objectArray[3];
                                    string2 = (String)objectArray[1];
                                    l2 = (Long)objectArray[5];
                                    class_17992 = (class_1799)objectArray[4];
                                    f = (9f)((Object)objectArray[0]);
                                    string = (String)objectArray[2];
                                    long l6 = l3 = a ^ l3;
                                    l5 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10003))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10004));
                                    l = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10005))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10006));
                                    l4 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10007))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10008));
                                    zArray = 2J.3();
                                    n = null;
                                    try {
                                        callSite = 3A.b("\u00c0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10009)), (long)l3);
                                        if (zArray == null) break block15;
                                        if (callSite == null) break block16;
                                    }
                                    catch (2Q q) {
                                        throw 3A.a(q);
                                    }
                                    callSite = 3A.b("\u00c0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10010)), (long)l3);
                                }
                                try {
                                    try {
                                        objectArray2 = zArray;
                                        if (l3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10011))) break block17;
                                        if (objectArray2 == null) break block18;
                                        Object[] objectArray3 = new Object[1];
                                        objectArray3[0] = l5;
                                        if (3A.b("\u00a3", (Object)callSite, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10012)), (long)l3) == null) break block16;
                                    }
                                    catch (2Q q) {
                                        throw 3A.a(q);
                                    }
                                    callSite = 3A.b("\u00c0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10013)), (long)l3);
                                }
                                catch (2Q q) {
                                    throw 3A.a(q);
                                }
                            }
                            Object[] objectArray4 = new Object[1];
                            objectArray2 = objectArray4;
                            objectArray4[0] = l5;
                        }
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = l4;
                        objectArray5[0] = 6n.class;
                        n = (6n)((Object)3A.b("\u00a3", (Object)3A.b("\u00a3", (Object)callSite, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10014)), (long)l3), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10015)), (long)l3));
                    }
                    try {
                        if (n == null) {
                            return false;
                        }
                    }
                    catch (2Q q) {
                        throw 3A.a(q);
                    }
                    try {
                        object = class_17992;
                        if (l3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10016)) || zArray == null) break block19;
                        if (object == null) break block20;
                    }
                    catch (2Q q) {
                        throw 3A.a(q);
                    }
                    object = class_17992;
                }
                try {
                    try {
                        if (zArray == null) break block21;
                        if (3A.b("\u00a3", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10017)), (long)l3) != false) break block20;
                    }
                    catch (2Q q) {
                        throw 3A.a(q);
                    }
                    object = class_17992;
                    break block21;
                }
                catch (2Q q) {
                    throw 3A.a(q);
                }
            }
            object = 3A.b("\u00a3", (Object)((Object)f), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10018)), (long)l3);
        }
        class_1799 class_17993 = object;
        Object[] objectArray6 = new Object[6];
        objectArray6[5] = l;
        objectArray6[4] = l2;
        objectArray6[3] = class_17993;
        objectArray6[2] = string;
        objectArray6[1] = string2;
        objectArray6[0] = f;
        3A.b("\u00a3", (Object)n, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10019)), (long)l3);
        return true;
    }

    public static void 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[2];
        String string2 = (String)objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10020))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10021));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l2;
        objectArray2[2] = string;
        objectArray2[1] = string2;
        objectArray2[0] = 3A.b("\u00c0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10022)), (long)l);
        3A.b("U", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10023)), (long)l);
    }

    public static void 0(Object[] objectArray) {
        String string = (String)objectArray[2];
        long l = (Long)objectArray[0];
        String string2 = (String)objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10024))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10025));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l2;
        objectArray2[2] = string;
        objectArray2[1] = string2;
        objectArray2[0] = 3A.b("\u00c0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10026)), (long)l);
        3A.b("U", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10027)), (long)l);
    }

    public static void 2(Object[] objectArray) {
        String string = (String)objectArray[0];
        String string2 = (String)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10028))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10029));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l2;
        objectArray2[2] = string2;
        objectArray2[1] = string;
        objectArray2[0] = 3A.b("\u00c0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10030)), (long)l);
        3A.b("U", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10031)), (long)l);
    }

    public static void 5(Object[] objectArray) {
        long l = (Long)objectArray[2];
        String string = (String)objectArray[1];
        String string2 = (String)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10032))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10033));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l2;
        objectArray2[2] = string;
        objectArray2[1] = string2;
        objectArray2[0] = 3A.b("\u00c0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10034)), (long)l);
        3A.b("U", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10035)), (long)l);
    }

    public static void 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        String string2 = (String)objectArray[2];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10036))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10037));
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = (long)3A.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3A.class, 1109)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10039)) ^ l));
        objectArray2[4] = null;
        objectArray2[3] = l2;
        objectArray2[2] = string2;
        objectArray2[1] = string;
        objectArray2[0] = 3A.b("\u00c0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10038)), (long)l);
        3A.b("U", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10040)), (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a.b804821ee8d998c32.a.init(3A.class, 96);
        a = dev.krypton.d.a(8019262341654890070L, -8612237867674223779L, MethodHandles.lookup().lookupClass()).a(213183627788419L);
        e = new Object[57];
        f = new String[57];
        3A.a();
        d = new HashMap(13);
        long l = a ^ 0x303A0647C3A0L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "\u00d18\u009fF\"\u0088\u00cd#\u00a8\u00c5W\u00b7g\u00ccN\f";
        int n2 = "\u00d18\u009fF\"\u0088\u00cd#\u00a8\u00c5W\u00b7g\u00ccN\f".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        b = lArray;
        c = new Long[2];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static long a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10041))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3A.class, 1110));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6540)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6541)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6542), exception);
            }
            long l4 = ((long)byArray[0] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10042))) << 56 | ((long)byArray[1] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10043))) << 48 | ((long)byArray[2] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10044))) << 40 | ((long)byArray[3] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10045))) << 32 | ((long)byArray[4] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10046))) << 24 | ((long)byArray[5] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10047))) << 16 | ((long)byArray[6] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10048))) << 8 | (long)byArray[7] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10049));
            3A.c[n2] = l4;
        }
        return c[n2];
    }

    private static long a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = 3A.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6543)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6544)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6545)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 3;
            case 1 -> 60;
            case 2 -> 7;
            case 3 -> 45;
            case 4 -> 39;
            case 5 -> 2;
            case 6 -> 24;
            case 7 -> 44;
            case 8 -> 48;
            case 9 -> 40;
            case 10 -> 33;
            case 11 -> 12;
            case 12 -> 10;
            case 13 -> 63;
            case 14 -> 54;
            case 15 -> 28;
            case 16 -> 51;
            case 17 -> 50;
            case 18 -> 19;
            case 19 -> 25;
            case 20 -> 11;
            case 21 -> 37;
            case 22 -> 0;
            case 23 -> 56;
            case 24 -> 34;
            case 25 -> 55;
            case 26 -> 22;
            case 27 -> 36;
            case 28 -> 49;
            case 29 -> 21;
            case 30 -> 61;
            case 31 -> 13;
            case 32 -> 59;
            case 33 -> 8;
            case 34 -> 20;
            case 35 -> 27;
            case 36 -> 58;
            case 37 -> 47;
            case 38 -> 31;
            case 39 -> 6;
            case 40 -> 29;
            case 41 -> 18;
            case 42 -> 35;
            case 43 -> 41;
            case 44 -> 38;
            case 45 -> 23;
            case 46 -> 53;
            case 47 -> 46;
            case 48 -> 16;
            case 49 -> 30;
            case 50 -> 14;
            case 51 -> 9;
            case 52 -> 62;
            case 53 -> 57;
            case 54 -> 52;
            case 55 -> 43;
            case 56 -> 5;
            case 57 -> 17;
            case 58 -> 1;
            case 59 -> 15;
            case 60 -> 32;
            case 61 -> 4;
            case 62 -> 42;
            default -> 26;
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
        3A.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6546);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6547);
        objectArray[2] = Void.TYPE;
        3A.f[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6548);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6549);
        objectArray[4] = Boolean.TYPE;
        3A.f[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6550);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6551);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6552);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6553);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6554);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6555);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6556);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6557);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6558);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6559);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6560);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6561);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6562);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6563);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6564);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6565);
        objectArray[20] = Long.TYPE;
        3A.f[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6566);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6567);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6568);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6569);
        objectArray[24] = Integer.TYPE;
        3A.f[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6570);
        objectArray[25] = Short.TYPE;
        3A.f[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6571);
        objectArray[26] = Character.TYPE;
        3A.f[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6572);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6573);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6574);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6575);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6576);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6577);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6578);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6579);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6580);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6581);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6582);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6583);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6584);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6585);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6586);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6587);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6588);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6589);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6590);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6591);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6592);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6593);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6594);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6595);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6596);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6597);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6598);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6599);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6600);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6601);
        Object[] objectArray2 = objectArray;
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6602);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 3A.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                3A.e[n] = clazz = Class.forName(f[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static native Field b(Class var0, String var1, Class var2);

    private static Field c(long l, long l2) {
        int n = 3A.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 3A.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 3A.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 3A.a(clazz3, string2, clazz2)) != null) {
                    3A.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 3A.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        3A.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6603))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 3A.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10050), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6604)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 3A.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 3A.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 3A.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = 3A.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 3A.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 3A.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        3A.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6605))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 3A.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10051), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 3A.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        3A.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6606))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 3A.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3A.class, 10052), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6607)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6608));
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cf' || c == '\u00a2' || c == '\u00c0' || c == '\u00f4') {
                field = 3A.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cf' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 3A.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a3' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'U' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6609)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6610)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6611)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static native Object a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6612)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6613)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3A.class, 6614)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(3A.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(3A.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

