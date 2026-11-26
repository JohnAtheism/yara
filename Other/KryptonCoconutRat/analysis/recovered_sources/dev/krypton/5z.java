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
import net.minecraft.class_5321;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5z
extends 5u {
    private 4j 4;
    private 4j 6;
    private 4j 1;
    private 4j 5;
    private 4j 8;
    private 4X 0;
    private boolean 3;
    private int 9;
    private int 85;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String dgnvdApzvf = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5z(char c, int n, short s) {
        long l = ((long)c << 48 | (long)n << 32 >>> 16 | (long)s << 48 >>> 48) ^ b;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33071))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33072));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @3T
    public void 1(4a a2) {
        block23: {
            5z z;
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
                                    long l5 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33073));
                                    l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33074))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33075));
                                    l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33076))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33077));
                                    l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33078))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33079));
                                    zArray = 9J.5();
                                    try {
                                        try {
                                            z = this;
                                            if (zArray == null) break block18;
                                            if (5z.c("O", (Object)5z.c("O", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33080)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33081)), (long)l2) == null) break block19;
                                        }
                                        catch (2Q q) {
                                            throw 5z.a(q);
                                        }
                                        return;
                                    }
                                    catch (2Q q) {
                                        throw 5z.a(q);
                                    }
                                }
                                z = this;
                            }
                            try {
                                try {
                                    if (zArray == null) break block20;
                                    if (5z.c("O", (Object)5z.c("O", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33082)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33083)), (long)l2) != null) break block21;
                                }
                                catch (2Q q) {
                                    throw 5z.a(q);
                                }
                                return;
                            }
                            catch (2Q q) {
                                throw 5z.a(q);
                            }
                        }
                        z = this;
                    }
                    try {
                        try {
                            if (zArray == null) break block22;
                            if (5z.c("O", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33084)), (long)l2) == false) break block23;
                        }
                        catch (2Q q) {
                            throw 5z.a(q);
                        }
                        z = this;
                    }
                    catch (2Q q) {
                        throw 5z.a(q);
                    }
                }
                try {
                    block25: {
                        try {
                            try {
                                if (zArray == null) break block24;
                                if (5z.c("\u00a4", (Object)5z.c("O", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33085)), (long)l2), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33086)), (long)l2) == false) break block25;
                            }
                            catch (2Q q) {
                                throw 5z.a(q);
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l3;
                            5z.c("\u00a4", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33087)), (long)l2);
                            if (zArray != null) break block23;
                        }
                        catch (2Q q) {
                            throw 5z.a(q);
                        }
                    }
                    z = this;
                }
                catch (2Q q) {
                    throw 5z.a(q);
                }
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            5z.c("\u00a4", (Object)z, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33088)), (long)l2);
        }
    }

    @3T
    public void 2(2v v) {
        5z z;
        long l;
        block58: {
            block59: {
                5z z2;
                long l2;
                block62: {
                    CallSite callSite;
                    0Z[] zArray;
                    long l3;
                    long l4;
                    block60: {
                        5z z3;
                        block56: {
                            block54: {
                                block55: {
                                    block52: {
                                        block53: {
                                            long l5;
                                            block50: {
                                                block51: {
                                                    long l6 = l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33089));
                                                    l4 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33090))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33091));
                                                    l3 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33092))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33093));
                                                    l5 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33094))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33095));
                                                    l2 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33096))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33097));
                                                    zArray = 9J.5();
                                                    try {
                                                        try {
                                                            z3 = this;
                                                            if (zArray == null) break block50;
                                                            if (5z.c("O", (Object)5z.c("O", (Object)z3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33098)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33099)), (long)l) != null) break block51;
                                                        }
                                                        catch (2Q q) {
                                                            throw 5z.a(q);
                                                        }
                                                        return;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5z.a(q);
                                                    }
                                                }
                                                z3 = this;
                                            }
                                            try {
                                                try {
                                                    if (zArray == null) break block52;
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l5;
                                                    if (5z.c("\u00a4", (Object)z3, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33100)), (long)l) != false) break block53;
                                                }
                                                catch (2Q q) {
                                                    throw 5z.a(q);
                                                }
                                                return;
                                            }
                                            catch (2Q q) {
                                                throw 5z.a(q);
                                            }
                                        }
                                        z3 = this;
                                    }
                                    try {
                                        try {
                                            if (zArray == null) break block54;
                                            if (5z.c("O", (Object)z3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33101)), (long)l) != -1) break block55;
                                        }
                                        catch (2Q q) {
                                            throw 5z.a(q);
                                        }
                                        5z.c("I", (Object)this, (int)5z.c("\u00a4", (Object)5z.c("\u00a4", (Object)5z.c("O", (Object)5z.c("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33102)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33103)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33104)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33105)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33106)), (long)l);
                                    }
                                    catch (2Q q) {
                                        throw 5z.a(q);
                                    }
                                }
                                z3 = this;
                            }
                            try {
                                block57: {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (zArray == null) break block56;
                                                                    if (5z.c("\u00a4", (Object)5z.c("O", (Object)z3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33107)), (long)l), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33108)), (long)l) == false) break block57;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 5z.a(q);
                                                                }
                                                                z3 = this;
                                                                if (zArray == null) break block56;
                                                            }
                                                            catch (2Q q) {
                                                                throw 5z.a(q);
                                                            }
                                                            if (5z.c("\u00a4", (Object)5z.c("O", (Object)z3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33109)), (long)l), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33110)), (long)l) == false) break block57;
                                                        }
                                                        catch (2Q q) {
                                                            throw 5z.a(q);
                                                        }
                                                        z = this;
                                                        if (zArray == null) break block58;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5z.a(q);
                                                    }
                                                    Object[] objectArray = new Object[2];
                                                    objectArray[1] = l4;
                                                    objectArray[0] = 5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33111)), (long)l);
                                                    if (5z.c("\u00a4", (Object)z, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33112)), (long)l) != false) break block59;
                                                }
                                                catch (2Q q) {
                                                    throw 5z.a(q);
                                                }
                                                z = this;
                                                if (zArray == null) break block58;
                                            }
                                            catch (2Q q) {
                                                throw 5z.a(q);
                                            }
                                            Object[] objectArray = new Object[2];
                                            objectArray[1] = l4;
                                            objectArray[0] = 5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33113)), (long)l);
                                            if (5z.c("\u00a4", (Object)z, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33114)), (long)l) != false) break block59;
                                        }
                                        catch (2Q q) {
                                            throw 5z.a(q);
                                        }
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l2;
                                        5z.c("\u00a4", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33115)), (long)l);
                                        if (zArray != null) break block59;
                                    }
                                    catch (2Q q) {
                                        throw 5z.a(q);
                                    }
                                }
                                z3 = this;
                            }
                            catch (2Q q) {
                                throw 5z.a(q);
                            }
                        }
                        try {
                            try {
                                block61: {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    callSite = 5z.c("O", (Object)z3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33116)), (long)l);
                                                    if (zArray == null) break block60;
                                                    if (5z.c("\u00a4", (Object)callSite, (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33117)), (long)l) == false) break block61;
                                                }
                                                catch (2Q q) {
                                                    throw 5z.a(q);
                                                }
                                                z = this;
                                                if (zArray == null) break block58;
                                            }
                                            catch (2Q q) {
                                                throw 5z.a(q);
                                            }
                                            Object[] objectArray = new Object[2];
                                            objectArray[1] = l4;
                                            objectArray[0] = 5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33118)), (long)l);
                                            if (5z.c("\u00a4", (Object)z, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33119)), (long)l) != false) break block59;
                                        }
                                        catch (2Q q) {
                                            throw 5z.a(q);
                                        }
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l2;
                                        5z.c("\u00a4", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33120)), (long)l);
                                        if (zArray != null) break block59;
                                    }
                                    catch (2Q q) {
                                        throw 5z.a(q);
                                    }
                                }
                                z2 = this;
                                if (zArray == null) break block62;
                            }
                            catch (2Q q) {
                                throw 5z.a(q);
                            }
                            callSite = 5z.c("O", (Object)z2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33121)), (long)l);
                        }
                        catch (2Q q) {
                            throw 5z.a(q);
                        }
                    }
                    try {
                        block63: {
                            try {
                                try {
                                    try {
                                        if (5z.c("\u00a4", (Object)callSite, (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33122)), (long)l) == false) break block63;
                                        z = this;
                                        if (zArray == null) break block58;
                                    }
                                    catch (2Q q) {
                                        throw 5z.a(q);
                                    }
                                    Object[] objectArray = new Object[2];
                                    objectArray[1] = l4;
                                    objectArray[0] = 5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33123)), (long)l);
                                    if (5z.c("\u00a4", (Object)z, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33124)), (long)l) != false) break block59;
                                }
                                catch (2Q q) {
                                    throw 5z.a(q);
                                }
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l2;
                                5z.c("\u00a4", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33125)), (long)l);
                                if (zArray != null) break block59;
                            }
                            catch (2Q q) {
                                throw 5z.a(q);
                            }
                        }
                        z2 = this;
                    }
                    catch (2Q q) {
                        throw 5z.a(q);
                    }
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                5z.c("\u00a4", (Object)z2, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33126)), (long)l);
            }
            z = this;
        }
        5z.c("I", (Object)z, (boolean)5z.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5z.class, 3711)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33127)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33128)), (long)l);
    }

    private boolean 6(Object[] objectArray) {
        long l = (Long)objectArray[1];
        class_5321 class_53212 = (class_5321)objectArray[0];
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33129))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33130));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33131))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33132));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = arg_0 -> this.9(l3, class_53212, arg_0);
        return (boolean)5z.c("y", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33133)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    private void 7t(Object[] var1_1) {
        block38: {
            block39: {
                block40: {
                    block36: {
                        block37: {
                            block34: {
                                block35: {
                                    block32: {
                                        block33: {
                                            block30: {
                                                block31: {
                                                    block28: {
                                                        block29: {
                                                            var2_2 = (Long)var1_1[0];
                                                            var4_3 = ((var2_2 = 5z.b ^ var2_2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33134))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33135));
                                                            var6_4 = 9J.5();
                                                            try {
                                                                try {
                                                                    v0 = 5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33136)), (long)var2_2);
                                                                    if (var6_4 == null) break block28;
                                                                    v1 = new Object[2];
                                                                    v1[1] = var4_3;
                                                                    v1[0] = v0;
                                                                    if (5z.c("y", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33137)), (long)var2_2) == false) break block29;
                                                                }
                                                                catch (2Q v2) {
                                                                    throw 5z.a(v2);
                                                                }
                                                                return;
                                                            }
                                                            catch (2Q v3) {
                                                                throw 5z.a(v3);
                                                            }
                                                        }
                                                        v0 = 5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33138)), (long)var2_2);
                                                    }
                                                    try {
                                                        try {
                                                            v4 = var6_4;
                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33139)) > var2_2) {
                                                                if (v4 == null) break block30;
                                                                v5 = new Object[2];
                                                                v5[1] = var4_3;
                                                                v5[0] = v0;
                                                                if (5z.c("y", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33140)), (long)var2_2) == false) break block31;
                                                            }
                                                            ** GOTO lbl47
                                                        }
                                                        catch (2Q v6) {
                                                            throw 5z.a(v6);
                                                        }
                                                        return;
                                                    }
                                                    catch (2Q v7) {
                                                        throw 5z.a(v7);
                                                    }
                                                }
                                                v0 = 5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33141)), (long)var2_2);
                                            }
                                            try {
                                                try {
                                                    v4 = var6_4;
lbl47:
                                                    // 2 sources

                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33142)) >= var2_2) {
                                                        if (v4 == null) break block32;
                                                        v8 = new Object[2];
                                                        v8[1] = var4_3;
                                                        v8[0] = v0;
                                                        if (5z.c("y", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33143)), (long)var2_2) == false) break block33;
                                                    }
                                                    ** GOTO lbl67
                                                }
                                                catch (2Q v9) {
                                                    throw 5z.a(v9);
                                                }
                                                return;
                                            }
                                            catch (2Q v10) {
                                                throw 5z.a(v10);
                                            }
                                        }
                                        v0 = 5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33144)), (long)var2_2);
                                    }
                                    try {
                                        try {
                                            v4 = var6_4;
lbl67:
                                            // 2 sources

                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33145)) > var2_2) {
                                                if (v4 == null) break block34;
                                                v11 = new Object[2];
                                                v11[1] = var4_3;
                                                v11[0] = v0;
                                                if (5z.c("y", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33146)), (long)var2_2) == false) break block35;
                                            }
                                            ** GOTO lbl87
                                        }
                                        catch (2Q v12) {
                                            throw 5z.a(v12);
                                        }
                                        return;
                                    }
                                    catch (2Q v13) {
                                        throw 5z.a(v13);
                                    }
                                }
                                v0 = 5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33147)), (long)var2_2);
                            }
                            try {
                                try {
                                    v4 = var6_4;
lbl87:
                                    // 2 sources

                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33148)) > var2_2) {
                                        if (v4 == null) break block36;
                                        v14 = new Object[2];
                                        v14[1] = var4_3;
                                        v14[0] = v0;
                                        if (5z.c("y", (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33149)), (long)var2_2) == false) break block37;
                                    }
                                    ** GOTO lbl107
                                }
                                catch (2Q v15) {
                                    throw 5z.a(v15);
                                }
                                return;
                            }
                            catch (2Q v16) {
                                throw 5z.a(v16);
                            }
                        }
                        v0 = 5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33150)), (long)var2_2);
                    }
                    try {
                        try {
                            v4 = var6_4;
lbl107:
                            // 2 sources

                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33151)) < var2_2) break block38;
                            if (v4 == null) break block39;
                            v17 = new Object[2];
                            v17[1] = var4_3;
                            v17[0] = v0;
                            if (5z.c("y", (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33152)), (long)var2_2) == false) break block40;
                        }
                        catch (2Q v18) {
                            throw 5z.a(v18);
                        }
                        return;
                    }
                    catch (2Q v19) {
                        throw 5z.a(v19);
                    }
                }
                v0 = 5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33153)), (long)var2_2);
            }
            v20 = new Object[2];
            v4 = v20;
            v20[1] = var4_3;
        }
        v4[0] = v0;
        5z.c("y", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33154)), (long)var2_2);
    }

    private boolean 7(Object[] objectArray) {
        Object object;
        block26: {
            block28: {
                block27: {
                    long l = (Long)objectArray[0];
                    class_1799 class_17992 = (class_1799)objectArray[1];
                    l = b ^ l;
                    0Z[] zArray = 9J.5();
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        object = 5z.c("\u00a4", (Object)class_17992, (Object)5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33155)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33156)), (long)l);
                                                                        if (zArray == null) break block26;
                                                                        if (object != false) break block27;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 5z.a(q);
                                                                    }
                                                                    object = 5z.c("\u00a4", (Object)class_17992, (Object)5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33157)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33158)), (long)l);
                                                                    if (zArray == null) break block26;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 5z.a(q);
                                                                }
                                                                if (object != false) break block27;
                                                            }
                                                            catch (2Q q) {
                                                                throw 5z.a(q);
                                                            }
                                                            object = 5z.c("\u00a4", (Object)class_17992, (Object)5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33159)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33160)), (long)l);
                                                            if (zArray == null) break block26;
                                                        }
                                                        catch (2Q q) {
                                                            throw 5z.a(q);
                                                        }
                                                        if (object != false) break block27;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5z.a(q);
                                                    }
                                                    object = 5z.c("\u00a4", (Object)class_17992, (Object)5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33161)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33162)), (long)l);
                                                    if (zArray == null) break block26;
                                                }
                                                catch (2Q q) {
                                                    throw 5z.a(q);
                                                }
                                                if (object != false) break block27;
                                            }
                                            catch (2Q q) {
                                                throw 5z.a(q);
                                            }
                                            object = 5z.c("\u00a4", (Object)class_17992, (Object)5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33163)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33164)), (long)l);
                                            if (zArray == null) break block26;
                                        }
                                        catch (2Q q) {
                                            throw 5z.a(q);
                                        }
                                        if (object != false) break block27;
                                    }
                                    catch (2Q q) {
                                        throw 5z.a(q);
                                    }
                                    object = 5z.c("\u00a4", (Object)class_17992, (Object)5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33165)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33166)), (long)l);
                                    if (zArray == null) break block26;
                                }
                                catch (2Q q) {
                                    throw 5z.a(q);
                                }
                                if (object != false) break block27;
                            }
                            catch (2Q q) {
                                throw 5z.a(q);
                            }
                            object = 5z.c("\u00a4", (Object)class_17992, (Object)5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33167)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33168)), (long)l);
                            if (zArray == null) break block26;
                        }
                        catch (2Q q) {
                            throw 5z.a(q);
                        }
                        if (object == false) break block28;
                    }
                    catch (2Q q) {
                        throw 5z.a(q);
                    }
                }
                object = true;
                break block26;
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
        block45: {
            block47: {
                block46: {
                    block44: {
                        block42: {
                            block43: {
                                block38: {
                                    block36: {
                                        block37: {
                                            block39: {
                                                block41: {
                                                    block40: {
                                                        block34: {
                                                            block35: {
                                                                var2_2 = (Long)var1_1[0];
                                                                v0 = var2_2 = 5z.b ^ var2_2;
                                                                var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33169))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33170));
                                                                var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33171))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33172));
                                                                var8_5 = 9J.5();
                                                                var9_6 = 5z.c("\u00a4", (Object)5z.c("O", (Object)5z.c("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33173)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33174)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33175)), (long)var2_2);
                                                                try {
                                                                    try {
                                                                        v1 = this;
                                                                        if (var8_5 == null) break block34;
                                                                        v2 = new Object[2];
                                                                        v2[1] = var9_6;
                                                                        v2[0] = var6_4;
                                                                        if (5z.c("\u00a4", (Object)v1, (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33176)), (long)var2_2) == false) break block35;
                                                                    }
                                                                    catch (2Q v3) {
                                                                        throw 5z.a(v3);
                                                                    }
                                                                    return false;
                                                                }
                                                                catch (2Q v4) {
                                                                    throw 5z.a(v4);
                                                                }
                                                            }
                                                            v1 = this;
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    v5 = var8_5;
                                                                                    if (var2_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33177))) {
                                                                                        if (v5 == null) break block36;
                                                                                        if (5z.c("\u00a4", (Object)5z.c("O", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33178)), (long)var2_2), (long)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33179)), (long)var2_2) == false) break block37;
                                                                                    }
                                                                                    ** GOTO lbl81
                                                                                }
                                                                                catch (2Q v6) {
                                                                                    throw 5z.a(v6);
                                                                                }
                                                                                v7 = 5z.c("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33180)), (long)var2_2);
                                                                                if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33181)) || var8_5 == null) break block38;
                                                                            }
                                                                            catch (2Q v8) {
                                                                                throw 5z.a(v8);
                                                                            }
                                                                            if (5z.c("\u00a4", (Object)v7, (long)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33182)), (long)var2_2) == false) break block37;
                                                                        }
                                                                        catch (2Q v9) {
                                                                            throw 5z.a(v9);
                                                                        }
                                                                        v10 /* !! */  = 5z.c("\u00a4", (Object)var9_6, (Object)5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33183)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33184)), (long)var2_2);
                                                                        if (var8_5 == null) break block39;
                                                                    }
                                                                    catch (2Q v11) {
                                                                        throw 5z.a(v11);
                                                                    }
                                                                    if (v10 /* !! */  != false) break block40;
                                                                }
                                                                catch (2Q v12) {
                                                                    throw 5z.a(v12);
                                                                }
                                                                v10 /* !! */  = 5z.c("\u00a4", (Object)var9_6, (Object)5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33185)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33186)), (long)var2_2);
                                                                if (var8_5 == null) break block39;
                                                            }
                                                            catch (2Q v13) {
                                                                throw 5z.a(v13);
                                                            }
                                                            if (v10 /* !! */  == false) break block41;
                                                        }
                                                        catch (2Q v14) {
                                                            throw 5z.a(v14);
                                                        }
                                                    }
                                                    v10 /* !! */  = (CallSite)true;
                                                    break block39;
                                                }
                                                v10 /* !! */  = (CallSite)false;
                                            }
                                            return (boolean)v10 /* !! */ ;
                                        }
                                        v1 = this;
                                    }
                                    try {
                                        v5 = var8_5;
lbl81:
                                        // 2 sources

                                        if (v5 == null) break block42;
                                        v7 = 5z.c("O", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33187)), (long)var2_2);
                                    }
                                    catch (2Q v15) {
                                        throw 5z.a(v15);
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            v16 /* !! */  = 5z.c("\u00a4", (Object)v7, (long)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33188)), (long)var2_2);
                                            if (var2_2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33189))) {
                                                if (v16 /* !! */  == false) break block43;
                                                v16 /* !! */  = 5z.c("\u00a4", (Object)var9_6, (Object)5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33190)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33191)), (long)var2_2);
                                            }
                                            if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33192)) || var8_5 == null) break block44;
                                        }
                                        catch (2Q v17) {
                                            throw 5z.a(v17);
                                        }
                                        if (v16 /* !! */  != false) break block43;
                                    }
                                    catch (2Q v18) {
                                        throw 5z.a(v18);
                                    }
                                    return false;
                                }
                                catch (2Q v19) {
                                    throw 5z.a(v19);
                                }
                            }
                            v1 = this;
                        }
                        v16 /* !! */  = 5z.c("\u00a4", (Object)5z.c("O", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33193)), (long)var2_2), (long)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33194)), (long)var2_2);
                    }
                    try {
                        try {
                            try {
                                if (var8_5 == null) break block45;
                                if (v16 /* !! */  == false) break block46;
                            }
                            catch (2Q v20) {
                                throw 5z.a(v20);
                            }
                            v16 /* !! */  = 5z.c("\u00a4", (Object)var9_6, (Object)5z.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33195)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33196)), (long)var2_2);
                            if (var8_5 == null) break block45;
                        }
                        catch (2Q v21) {
                            throw 5z.a(v21);
                        }
                        if (v16 /* !! */  == false) break block47;
                    }
                    catch (2Q v22) {
                        throw 5z.a(v22);
                    }
                }
                v16 /* !! */  = (CallSite)true;
                break block45;
            }
            v16 /* !! */  = (CallSite)false;
        }
        return (boolean)v16 /* !! */ ;
    }

    private void 7J(Object[] objectArray) {
        5z z;
        long l;
        long l2;
        block4: {
            5z z2;
            long l3;
            long l4;
            block5: {
                block6: {
                    l2 = (Long)objectArray[0];
                    long l5 = l2 = b ^ l2;
                    l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33197))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33198));
                    l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33199))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33200));
                    long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33201))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33202));
                    0Z[] zArray = 9J.5();
                    try {
                        try {
                            z = this;
                            if (zArray == null) break block4;
                            l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33203);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33204)) < l2) break block5;
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l6;
                            if (5z.c("O", (Object)z, (long)l3, (long)l2) >= 5z.c("\u00a4", (Object)5z.c("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33205)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33206)), (long)l2)) break block6;
                        }
                        catch (2Q q) {
                            throw 5z.a(q);
                        }
                        5z z3 = this;
                        5z.c("I", (Object)z3, (int)(5z.c("O", (Object)z3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33207)), (long)l2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33208)), (long)l2);
                        return;
                    }
                    catch (2Q q) {
                        throw 5z.a(q);
                    }
                }
                z2 = this;
                l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33209);
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = (int)5z.c("O", (Object)z2, (long)l3, (long)l2);
            objectArray3[0] = l4;
            5z.c("y", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33210)), (long)l2);
            z = this;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        5z.c("\u00a4", (Object)z, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33211)), (long)l2);
    }

    private void 7F(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        5z.c("I", (Object)this, (int)5z.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5z.class, 3712)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33212)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33213)), (long)l);
        5z.c("I", (Object)this, (int)5z.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5z.class, 3713)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33214)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33215)), (long)l);
        5z.c("I", (Object)this, (boolean)5z.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5z.class, 3714)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33216)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33217)), (long)l);
    }

    private boolean 9(long l, class_5321 class_53212, class_1799 class_17992) {
        Object object;
        block8: {
            block7: {
                0Z[] zArray;
                block6: {
                    long l2 = l = b ^ l;
                    long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33218))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33219));
                    long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33220))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33221));
                    zArray = 9J.5();
                    try {
                        try {
                            Object[] objectArray = new Object[2];
                            objectArray[1] = class_17992;
                            objectArray[0] = l4;
                            object = 5z.c("\u00a4", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33222)), (long)l);
                            if (zArray == null) break block6;
                            if (object == false) break block7;
                        }
                        catch (2Q q) {
                            throw 5z.a(q);
                        }
                        Object[] objectArray = new Object[3];
                        objectArray[2] = l3;
                        objectArray[1] = class_53212;
                        objectArray[0] = class_17992;
                        object = 5z.c("y", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33223)), (long)l);
                    }
                    catch (2Q q) {
                        throw 5z.a(q);
                    }
                }
                try {
                    if (zArray == null) break block8;
                    if (object == false) break block7;
                }
                catch (2Q q) {
                    throw 5z.a(q);
                }
                object = true;
                break block8;
            }
            object = false;
        }
        return (boolean)object;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(5z.class, 199);
                5z.b = dev.krypton.d.a(-6286158677233949027L, 3150465755041279539L, MethodHandles.lookup().lookupClass()).a(63055997088388L);
                5z.i = new Object[84];
                5z.j = new String[84];
                5z.b();
                5z.e = new HashMap<K, V>(13);
                var0 = 5z.b ^ 83701275811215L;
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
                var6_5 = "\u00ef\u00b1\u00f1m)\u0083v\u0001\u00e6s\u008b&%\u0099W\u00d4\u00bap\u0099+/\u00bf\u001f\u00e4\u008c\u00ae1]W\u001d\u00e9\u00c5\u00dd\u00f3\u00a8|\u00de\u00ec]\b\\\u000fc\u00b5\u00ec\u0012R\u00c9\u00e8\u008d\u00a0G\u00f5:\u00c0\u00de\u0013\u00f0\u00bbz\u0083\u00d9\u00b2R\u00d9\u001f\u00e99\u00a4\u0084i*5\u00a3\u0095\u00cb\u0002\u00fe\u00ab3";
                var7_6 = "\u00ef\u00b1\u00f1m)\u0083v\u0001\u00e6s\u008b&%\u0099W\u00d4\u00bap\u0099+/\u00bf\u001f\u00e4\u008c\u00ae1]W\u001d\u00e9\u00c5\u00dd\u00f3\u00a8|\u00de\u00ec]\b\\\u000fc\u00b5\u00ec\u0012R\u00c9\u00e8\u008d\u00a0G\u00f5:\u00c0\u00de\u0013\u00f0\u00bbz\u0083\u00d9\u00b2R\u00d9\u001f\u00e99\u00a4\u0084i*5\u00a3\u0095\u00cb\u0002\u00fe\u00ab3".length();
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
                    var6_5 = "\u00bd\u00ea\u00aea\u0011v\u00c1\u00a7a{\u00e1\u0004]\u00a9\u00b6}";
                    var7_6 = "\u00bd\u00ea\u00aea\u0011v\u00c1\u00a7a{\u00e1\u0004]\u00a9\u00b6}".length();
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
        5z.c = var8_3;
        5z.d = new Integer[12];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33224))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5z.class, 3715));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19311)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19312)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19313), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5z.class, 3716))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5z.class, 3717))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5z.class, 3718))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5z.class, 3719));
            5z.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5z.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19314)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19315)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19316)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static native int e(long var0, long var2);

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19317);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19318);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19319);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19320);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19321);
        objectArray[5] = Void.TYPE;
        5z.j[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19322);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19323);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19324);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19325);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19326);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19327);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19328);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19329);
        objectArray[13] = Integer.TYPE;
        5z.j[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19330);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19331);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19332);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19333);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19334);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19335);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19336);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19337);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19338);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19339);
        objectArray[23] = Boolean.TYPE;
        5z.j[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19340);
        objectArray[24] = Long.TYPE;
        5z.j[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19341);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19342);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19343);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19344);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19345);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19346);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19347);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19348);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19349);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19350);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19351);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19352);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19353);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19354);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19355);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19356);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19357);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19358);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19359);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19360);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19361);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19362);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19363);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19364);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19365);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19366);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19367);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19368);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19369);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19370);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19371);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19372);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19373);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19374);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19375);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19376);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19377);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19378);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19379);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19380);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19381);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19382);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19383);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19384);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19385);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19386);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19387);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19388);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19389);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19390);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19391);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19392);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19393);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19394);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19395);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19396);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19397);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19398);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19399);
        Object[] objectArray2 = objectArray;
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19400);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5z.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                5z.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 5z.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5z.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5z.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 5z.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5z.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5z.c(clazz3, string2, clazz2)) != null) {
                    5z.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5z.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5z.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19401))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5z.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33225), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19402)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5z.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5z.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5z.e(l, l2);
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
                clazz3 = 5z.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5z.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5z.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5z.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19403))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5z.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33226), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5z.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5z.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19404))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5z.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5z.class, 33227), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19405)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19406));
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
            if (c == 'O' || c == 'I' || c == '\u00f1' || c == 'P') {
                field = 5z.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'I' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5z.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a4' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'y' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19407)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19408)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19409)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5z.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19410)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19411)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5z.class, 19412)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5z.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5z.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

