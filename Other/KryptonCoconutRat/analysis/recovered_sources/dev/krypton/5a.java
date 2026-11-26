/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2n;
import dev.krypton.3T;
import dev.krypton.4C;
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
import net.minecraft.class_1511;
import net.minecraft.class_1621;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_3965;
import net.minecraft.class_3966;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5a
extends 5u {
    private 4C 8;
    private 4j 4;
    private 4j 9;
    private 4j 2;
    private 4X 0;
    private 4X 6;
    public boolean 3;
    private int 5;
    private int 85;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String iYNYjXcdXq = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5a(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29666))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29667));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    private void 9G(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        5a.c("\u00ed", (Object)this, (int)5a.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5a.class, 3403)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29668)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29669)), (long)l);
        5a.c("\u00ed", (Object)this, (int)5a.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5a.class, 3404)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29670)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29671)), (long)l);
    }

    @3T
    public void 8(4a a2) {
        5a a3;
        long l;
        long l2;
        block29: {
            block30: {
                0Z[] zArray;
                block27: {
                    block28: {
                        long l3;
                        block26: {
                            CallSite callSite;
                            block25: {
                                block23: {
                                    long l4;
                                    block24: {
                                        long l5;
                                        long l6;
                                        block21: {
                                            block22: {
                                                long l7 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29672));
                                                l = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29673))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29674));
                                                l3 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29675))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29676));
                                                l4 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29677))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29678));
                                                l6 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29679))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29680));
                                                l5 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29681))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29682));
                                                zArray = 9J.5();
                                                try {
                                                    try {
                                                        a3 = this;
                                                        if (zArray == null) break block21;
                                                        if (5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)a3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29683)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29684)), (long)l2) == null) break block22;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5a.a(q);
                                                    }
                                                    return;
                                                }
                                                catch (2Q q) {
                                                    throw 5a.a(q);
                                                }
                                            }
                                            a3 = this;
                                        }
                                        try {
                                            try {
                                                try {
                                                    if (zArray == null) break block23;
                                                    if (5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)a3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29685)), (long)l2), (long)l6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29686)), (long)l2) == false) break block24;
                                                }
                                                catch (2Q q) {
                                                    throw 5a.a(q);
                                                }
                                                Object[] objectArray = new Object[1];
                                                objectArray[0] = l5;
                                                callSite = 5a.c("j", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29687)), (long)l2);
                                                if (zArray == null) break block25;
                                            }
                                            catch (2Q q) {
                                                throw 5a.a(q);
                                            }
                                            if (callSite == false) break block24;
                                        }
                                        catch (2Q q) {
                                            throw 5a.a(q);
                                        }
                                        return;
                                    }
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l4;
                                    5a.c("\u00cb", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29688)), (long)l2);
                                    a3 = this;
                                }
                                try {
                                    if (zArray == null) break block26;
                                    callSite = 5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)a3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29689)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29690)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29691)), (long)l2);
                                }
                                catch (2Q q) {
                                    throw 5a.a(q);
                                }
                            }
                            if (callSite != false) {
                                return;
                            }
                            a3 = this;
                        }
                        try {
                            try {
                                if (zArray == null) break block27;
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l3;
                                if (5a.c("\u00cb", (Object)a3, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29692)), (long)l2) != false) break block28;
                            }
                            catch (2Q q) {
                                throw 5a.a(q);
                            }
                            return;
                        }
                        catch (2Q q) {
                            throw 5a.a(q);
                        }
                    }
                    a3 = this;
                }
                try {
                    try {
                        if (zArray == null) break block29;
                        if (5a.c("\u00cb", (Object)5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)a3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29693)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29694)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29695)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29696)), (long)l2) == 5a.c("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29697)), (long)l2)) break block30;
                    }
                    catch (2Q q) {
                        throw 5a.a(q);
                    }
                    return;
                }
                catch (2Q q) {
                    throw 5a.a(q);
                }
            }
            a3 = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        5a.c("\u00cb", (Object)a3, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29698)), (long)l2);
    }

    private void 9y(Object[] objectArray) {
        block11: {
            5a a2;
            long l;
            block10: {
                0Z[] zArray;
                block8: {
                    block9: {
                        l = (Long)objectArray[0];
                        l = b ^ l;
                        zArray = 9J.5();
                        try {
                            try {
                                a2 = this;
                                if (zArray == null) break block8;
                                if (5a.c("\u00c2", (Object)a2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29699)), (long)l) <= 0) break block9;
                            }
                            catch (2Q q) {
                                throw 5a.a(q);
                            }
                            5a a3 = this;
                            5a.c("\u00ed", (Object)a3, (int)(5a.c("\u00c2", (Object)a3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29700)), (long)l) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29701)), (long)l);
                        }
                        catch (2Q q) {
                            throw 5a.a(q);
                        }
                    }
                    a2 = this;
                }
                try {
                    try {
                        if (zArray == null) break block10;
                        if (5a.c("\u00c2", (Object)a2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29702)), (long)l) <= 0) break block11;
                    }
                    catch (2Q q) {
                        throw 5a.a(q);
                    }
                    a2 = this;
                }
                catch (2Q q) {
                    throw 5a.a(q);
                }
            }
            5a.c("\u00ed", (Object)a2, (int)(5a.c("\u00c2", (Object)a2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29703)), (long)l) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29704)), (long)l);
        }
    }

    private boolean 8(Object[] objectArray) {
        Object object;
        block8: {
            block9: {
                long l = (Long)objectArray[0];
                long l2 = l = b ^ l;
                long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29705))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29706));
                long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29707))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29708));
                long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29709))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29710));
                0Z[] zArray = 9J.5();
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                CallSite callSite = 5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29711)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29712)), (long)l);
                try {
                    try {
                        try {
                            try {
                                object = callSite;
                                if (zArray == null) break block8;
                                if (object == -1) break block9;
                            }
                            catch (2Q q) {
                                throw 5a.a(q);
                            }
                            object = callSite;
                            if (zArray == null) break block8;
                        }
                        catch (2Q q) {
                            throw 5a.a(q);
                        }
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l4;
                        objectArray3[0] = (int)object;
                        if (5a.c("j", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29713)), (long)l) != false) break block9;
                    }
                    catch (2Q q) {
                        throw 5a.a(q);
                    }
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l3;
                    5a.c("\u00cb", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29714)), (long)l);
                    return false;
                }
                catch (2Q q) {
                    throw 5a.a(q);
                }
            }
            object = true;
        }
        return (boolean)object;
    }

    /*
     * Unable to fully structure code
     */
    private void 9B(Object[] var1_1) {
        block8: {
            block9: {
                block7: {
                    var2_2 = (Long)var1_1[0];
                    v0 = var2_2 = 5a.b ^ var2_2;
                    var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29715))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29716));
                    var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29717))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29718));
                    var8_5 = 9J.5();
                    var11_6 = 5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29719)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29720)), (long)var2_2);
                    try {
                        v1 = var11_6;
                        if (var8_5 == null) break block7;
                        if (v1 instanceof class_3965) {
                        }
                        ** GOTO lbl27
                    }
                    catch (2Q v2) {
                        throw 5a.a(v2);
                    }
                    v3 = var11_6;
                    if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29721))) ** GOTO lbl28
                    var9_7 = (class_3965)v3;
                    try {
                        v4 = new Object[2];
                        v4[1] = var9_7;
                        v4[0] = var6_4;
                        5a.c("\u00cb", (Object)this, (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29722)), (long)var2_2);
                        if (var8_5 != null) break block8;
lbl27:
                        // 2 sources

                        v3 = 5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29723)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29724)), (long)var2_2);
lbl28:
                        // 2 sources

                        if (var8_5 == null) break block9;
                    }
                    catch (2Q v5) {
                        throw 5a.a(v5);
                    }
                    v1 = var11_6 = v3;
                }
                try {
                    if (!(v1 instanceof class_3966)) break block8;
                    v3 = var11_6;
                }
                catch (2Q v6) {
                    throw 5a.a(v6);
                }
            }
            var10_8 = (class_3966)v3;
            v7 = new Object[2];
            v7[1] = var4_3;
            v7[0] = var10_8;
            5a.c("\u00cb", (Object)this, (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29725)), (long)var2_2);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 53(Object[] var1_1) {
        block50: {
            block51: {
                block49: {
                    block48: {
                        block47: {
                            block45: {
                                block46: {
                                    block44: {
                                        block43: {
                                            block42: {
                                                block41: {
                                                    block39: {
                                                        block40: {
                                                            var2_2 = (Long)var1_1[0];
                                                            var4_3 = (class_3965)var1_1[1];
                                                            v0 = var2_2 = 5a.b ^ var2_2;
                                                            var5_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29726))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29727));
                                                            var7_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29728))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29729));
                                                            var9_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29730))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29731));
                                                            var11_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29732))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29733));
                                                            var13_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29734))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29735));
                                                            var15_9 = 9J.5();
                                                            try {
                                                                try {
                                                                    v1 = 5a.c("\u00cb", (Object)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29736)), (long)var2_2);
                                                                    if (var15_9 == null) break block39;
                                                                    if (v1 != 5a.c("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29737)), (long)var2_2)) break block40;
                                                                }
                                                                catch (2Q v2) {
                                                                    throw 5a.a(v2);
                                                                }
                                                                v3 = new Object[1];
                                                                v3[0] = var13_8;
                                                                5a.c("\u00cb", (Object)this, (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29738)), (long)var2_2);
                                                                return;
                                                            }
                                                            catch (2Q v4) {
                                                                throw 5a.a(v4);
                                                            }
                                                        }
                                                        try {
                                                            v5 = var4_3;
                                                            if (var15_9 == null) break block41;
                                                            v1 = 5a.c("\u00cb", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29739)), (long)var2_2);
                                                        }
                                                        catch (2Q v6) {
                                                            throw 5a.a(v6);
                                                        }
                                                    }
                                                    try {
                                                        if (v1 != 5a.c("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29740)), (long)var2_2)) {
                                                            return;
                                                        }
                                                    }
                                                    catch (2Q v7) {
                                                        throw 5a.a(v7);
                                                    }
                                                    v5 = var4_3;
                                                }
                                                var16_10 = 5a.c("\u00cb", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29741)), (long)var2_2);
                                                var17_11 = 5a.c("\u00cb", (Object)5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29742)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29743)), (long)var2_2), (Object)var16_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29744)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29745)), (long)var2_2);
                                                try {
                                                    try {
                                                        v8 = var17_11;
                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29746)) < var2_2 || var15_9 == null) break block42;
                                                        if (v8 != 5a.c("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29747)), (long)var2_2)) {
                                                        }
                                                        ** GOTO lbl62
                                                    }
                                                    catch (2Q v9) {
                                                        throw 5a.a(v9);
                                                    }
                                                    v8 = var17_11;
                                                }
                                                catch (2Q v10) {
                                                    throw 5a.a(v10);
                                                }
                                            }
                                            try {
                                                if (v8 != 5a.c("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29748)), (long)var2_2)) break block43;
lbl62:
                                                // 2 sources

                                                v11 = true;
                                                break block44;
                                            }
                                            catch (2Q v12) {
                                                throw 5a.a(v12);
                                            }
                                        }
                                        v11 = false;
                                    }
                                    var18_12 = v11;
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            v13 = this;
                                                            if (var15_9 == null) break block45;
                                                            if (5a.c("\u00c2", (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29749)), (long)var2_2) != false) break block46;
                                                        }
                                                        catch (2Q v14) {
                                                            throw 5a.a(v14);
                                                        }
                                                        v15 /* !! */  = var18_12;
                                                        if (var15_9 == null) break block47;
                                                    }
                                                    catch (2Q v16) {
                                                        throw 5a.a(v16);
                                                    }
                                                    if (!v15 /* !! */ ) break block46;
                                                }
                                                catch (2Q v17) {
                                                    throw 5a.a(v17);
                                                }
                                                v13 = this;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29750)) <= var2_2 || var15_9 == null) break block45;
                                            }
                                            catch (2Q v18) {
                                                throw 5a.a(v18);
                                            }
                                            v19 = new Object[2];
                                            v19[1] = var16_10;
                                            v19[0] = var7_5;
                                            if (5a.c("\u00cb", (Object)v13, (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29751)), (long)var2_2) == false) break block46;
                                        }
                                        catch (2Q v20) {
                                            throw 5a.a(v20);
                                        }
                                        v21 = new Object[3];
                                        v21[2] = var5_4;
                                        v21[1] = true;
                                        v21[0] = var4_3;
                                        5a.c("j", (Object)v21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29752)), (long)var2_2);
                                        v22 = new Object[1];
                                        v22[0] = var11_7;
                                        5a.c("\u00ed", (Object)this, (int)5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29753)), (long)var2_2), (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29754)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29755)), (long)var2_2);
                                    }
                                    catch (2Q v23) {
                                        throw 5a.a(v23);
                                    }
                                }
                                v13 = this;
                            }
                            try {
                                if (var15_9 == null) break block48;
                                v15 /* !! */  = 5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29756)), (long)var2_2), (long)var9_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29757)), (long)var2_2);
                            }
                            catch (2Q v24) {
                                throw 5a.a(v24);
                            }
                        }
                        if (!v15 /* !! */ ) break block50;
                        v13 = this;
                    }
                    try {
                        v25 /* !! */  = 5a.c("\u00c2", (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29758)), (long)var2_2);
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29759)) <= var2_2 || var15_9 == null) break block49;
                        if (v25 /* !! */  != false) break block50;
                    }
                    catch (2Q v26) {
                        throw 5a.a(v26);
                    }
                    v25 /* !! */  = (CallSite)var18_12;
                }
                try {
                    try {
                        if (var15_9 == null) break block51;
                        if (v25 /* !! */  != false) break block50;
                    }
                    catch (2Q v27) {
                        throw 5a.a(v27);
                    }
                    5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29760)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29761)), (long)var2_2), (Object)var16_10, (Object)5a.c("\u00cb", (Object)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29762)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29763)), (long)var2_2);
                    5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29764)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29765)), (long)var2_2), (Object)5a.c("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29766)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29767)), (long)var2_2);
                    5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29768)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29769)), (long)var2_2), (Object)var16_10, (Object)5a.c("\u00cb", (Object)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29770)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29771)), (long)var2_2);
                    v25 /* !! */  = 5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29772)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29773)), (long)var2_2), (Object)var16_10, (Object)5a.c("\u00cb", (Object)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29774)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29775)), (long)var2_2);
                }
                catch (2Q v28) {
                    throw 5a.a(v28);
                }
            }
            v29 = new Object[1];
            v29[0] = var11_7;
            5a.c("\u00ed", (Object)this, (int)5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29776)), (long)var2_2), (Object)v29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29777)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29778)), (long)var2_2);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void 9W(Object[] objectArray) {
        5a a2;
        long l;
        long l2;
        block9: {
            5a a3;
            long l3;
            block10: {
                block11: {
                    0Z[] zArray;
                    block8: {
                        l2 = (Long)objectArray[0];
                        long l4 = l2 = b ^ l2;
                        long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29779))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29780));
                        l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29781))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29782));
                        zArray = 9J.5();
                        try {
                            try {
                                a2 = this;
                                if (zArray == null) break block8;
                                if (5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)a2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29783)), (long)l2), (long)l5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29784)), (long)l2) == false) return;
                            }
                            catch (2Q q) {
                                throw 5a.a(q);
                            }
                            a2 = this;
                        }
                        catch (2Q q) {
                            throw 5a.a(q);
                        }
                    }
                    try {
                        try {
                            if (zArray == null) break block9;
                            l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29785);
                            if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29786))) break block10;
                            if (5a.c("\u00c2", (Object)a2, (long)l3, (long)l2) <= 0) break block11;
                            return;
                        }
                        catch (2Q q) {
                            throw 5a.a(q);
                        }
                    }
                    catch (2Q q) {
                        throw 5a.a(q);
                    }
                }
                5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29787)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29788)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29789)), (long)l2);
                a3 = this;
                l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29790);
            }
            5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)a3, (long)l3, (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29791)), (long)l2), (Object)5a.c("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29792)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29793)), (long)l2);
            a2 = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        5a.c("\u00ed", (Object)a2, (int)5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29794)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29795)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29796)), (long)l2);
    }

    private void 3q(Object[] objectArray) {
        block31: {
            5a a2;
            long l;
            long l2;
            block28: {
                5a a3;
                block32: {
                    CallSite callSite;
                    block29: {
                        CallSite callSite2;
                        0Z[] zArray;
                        long l3;
                        block30: {
                            Object object;
                            block27: {
                                CallSite callSite3;
                                long l4;
                                block25: {
                                    block26: {
                                        l2 = (Long)objectArray[1];
                                        long l5 = l2 = b ^ l2;
                                        l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29797))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29798));
                                        l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29799))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29800));
                                        l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29801))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29802));
                                        zArray = 9J.5();
                                        try {
                                            if (5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29803)), (long)l2) > 0) {
                                                return;
                                            }
                                        }
                                        catch (2Q q) {
                                            throw 5a.a(q);
                                        }
                                        callSite = 5a.c("\u00cb", (Object)((class_3966)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29804)), (long)l2);
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            callSite3 = 5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29805)), (long)l2);
                                                            if (zArray == null) break block25;
                                                            if (5a.c("\u00cb", (Object)callSite3, (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29806)), (long)l2) != false) break block26;
                                                        }
                                                        catch (2Q q) {
                                                            throw 5a.a(q);
                                                        }
                                                        object = callSite instanceof class_1511;
                                                        if (zArray == null) break block27;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5a.a(q);
                                                    }
                                                    if (object != false) break block26;
                                                }
                                                catch (2Q q) {
                                                    throw 5a.a(q);
                                                }
                                                object = callSite instanceof class_1621;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29807)) <= l2 || zArray == null) break block27;
                                            }
                                            catch (2Q q) {
                                                throw 5a.a(q);
                                            }
                                            if (object != false) break block26;
                                        }
                                        catch (2Q q) {
                                            throw 5a.a(q);
                                        }
                                        return;
                                    }
                                    try {
                                        a2 = this;
                                        if (zArray == null) break block28;
                                        callSite3 = 5a.c("\u00c2", (Object)a2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29808)), (long)l2);
                                    }
                                    catch (2Q q) {
                                        throw 5a.a(q);
                                    }
                                }
                                object = 5a.c("\u00cb", (Object)callSite3, (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29809)), (long)l2);
                            }
                            try {
                                try {
                                    try {
                                        if (object == false) break block29;
                                        callSite2 = callSite;
                                        if (zArray == null) break block30;
                                    }
                                    catch (2Q q) {
                                        throw 5a.a(q);
                                    }
                                    if (!(callSite2 instanceof class_1511)) break block29;
                                }
                                catch (2Q q) {
                                    throw 5a.a(q);
                                }
                                callSite2 = callSite;
                            }
                            catch (2Q q) {
                                throw 5a.a(q);
                            }
                        }
                        class_1511 class_15112 = (class_1511)callSite2;
                        try {
                            try {
                                if (zArray == null) break block31;
                                a3 = this;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29810)) < l2) break block32;
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = class_15112;
                                objectArray2[0] = l3;
                                if (5a.c("\u00cb", (Object)a3, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29811)), (long)l2) != false) break block29;
                            }
                            catch (2Q q) {
                                throw 5a.a(q);
                            }
                            return;
                        }
                        catch (2Q q) {
                            throw 5a.a(q);
                        }
                    }
                    5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29812)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29813)), (long)l2), (Object)5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29814)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29815)), (long)l2), (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29816)), (long)l2);
                    a3 = this;
                }
                5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)a3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29817)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29818)), (long)l2), (Object)5a.c("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29819)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29820)), (long)l2);
                a2 = this;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            5a.c("\u00ed", (Object)a2, (int)5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29821)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29822)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29823)), (long)l2);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private boolean 9(Object[] var1_1) {
        var2_2 = (class_1511)var1_1[1];
        var3_3 = (Long)var1_1[0];
        var5_4 = ((var3_3 = 5a.b ^ var3_3) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29824))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29825));
        v0 = new Object[2];
        v0[1] = var5_4;
        v0[0] = 0L;
        var8_5 = (double)5a.c("\u00cb", (Object)this, (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29826)), (long)var3_3);
        var10_6 = 5a.c("\u00cb", (Object)5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29827)), (long)var3_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29828)), (long)var3_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29829)), (long)var3_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29830)), (long)var3_3);
        var7_7 = 9J.5();
        block14: while (true) {
            v1 = 5a.c("\u00cb", (Object)var10_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29831)), (long)var3_3);
            while (v1 != false) {
                block27: {
                    block26: {
                        block24: {
                            block25: {
                                block22: {
                                    block21: {
                                        block20: {
                                            block19: {
                                                var11_8 = (class_1657)5a.c("\u00cb", (Object)var10_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29832)), (long)var3_3);
                                                try {
                                                    v2 = var11_8;
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29833)) <= var3_3 || var7_7 == null) break block19;
                                                    if (v2 == 5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29834)), (long)var3_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29835)), (long)var3_3)) continue block14;
                                                }
                                                catch (2Q v3) {
                                                    throw 5a.a(v3);
                                                }
                                                v2 = var11_8;
                                            }
                                            try {
                                                v4 = var7_7;
                                                if (var3_3 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29836))) {
                                                    if (v4 == null) break block20;
                                                    v1 = 5a.c("\u00cb", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29837)), (long)var3_3);
                                                    if (var3_3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29838))) continue;
                                                    if (v1 == false) continue block14;
                                                }
                                                ** GOTO lbl42
                                            }
                                            catch (2Q v5) {
                                                throw 5a.a(v5);
                                            }
                                            v2 = var11_8;
                                        }
                                        try {
                                            v4 = var7_7;
lbl42:
                                            // 2 sources

                                            if (var3_3 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29839))) {
                                                if (v4 == null) break block21;
                                                v1 = 5a.c("\u00cb", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29840)), (long)var3_3);
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29841)) < var3_3) continue;
                                                if (v1 != false) continue block14;
                                            }
                                            ** GOTO lbl56
                                        }
                                        catch (2Q v6) {
                                            throw 5a.a(v6);
                                        }
                                        v2 = var11_8;
                                    }
                                    try {
                                        try {
                                            v4 = var7_7;
lbl56:
                                            // 2 sources

                                            if (v4 == null) break block22;
                                            if (5a.c("\u00c2", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29842)), (long)var3_3) > 0) {
                                                continue block14;
                                            }
                                        }
                                        catch (2Q v7) {
                                            throw 5a.a(v7);
                                        }
                                    }
                                    catch (2Q v8) {
                                        throw 5a.a(v8);
                                    }
                                    v2 = var11_8;
                                }
                                try {
                                    cfr_temp_0 = 5a.c("\u00cb", (Object)v2, (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29843)), (long)var3_3) - var8_5;
                                    v9 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29844)) < var3_3 || var7_7 == null) break block24;
                                    if (v9 <= 0) break block25;
                                }
                                catch (2Q v10) {
                                    throw 5a.a(v10);
                                }
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29845)) > var3_3) continue block14;
                            }
                            v9 = (cfr_temp_1 = 5a.c("j", (Object)5a.c("\u00cb", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29846)), (long)var3_3), (Object)var11_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29847)), (long)var3_3) - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5a.class, 399))) == 0 ? 0 : (cfr_temp_1 > 0 ? 1 : -1);
                        }
                        try {
                            if (var7_7 == null) break block26;
                            if (v9 <= 0) break block27;
                        }
                        catch (2Q v11) {
                            throw 5a.a(v11);
                        }
                        v9 = (reference)true;
                    }
                    return (boolean)v9;
                }
                if (var7_7 == null) break block14;
                continue block14;
            }
            break;
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @3T
    public void 4(2n n) {
        Object object;
        long l;
        block28: {
            block30: {
                block29: {
                    class_3965 class_39652;
                    CallSite callSite;
                    0Z[] zArray;
                    long l2;
                    block26: {
                        class_3965 class_39653;
                        block27: {
                            CallSite callSite2;
                            block25: {
                                5a a2;
                                block23: {
                                    block24: {
                                        l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29848));
                                        l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29849))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29850));
                                        zArray = 9J.5();
                                        try {
                                            try {
                                                a2 = this;
                                                if (zArray == null) break block23;
                                                if (5a.c("\u00cb", (Object)5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)a2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29851)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29852)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29853)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29854)), (long)l) == 5a.c("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29855)), (long)l)) break block24;
                                                return;
                                            }
                                            catch (2Q q) {
                                                throw 5a.a(q);
                                            }
                                        }
                                        catch (2Q q) {
                                            throw 5a.a(q);
                                        }
                                    }
                                    a2 = this;
                                }
                                callSite = 5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)a2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29856)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29857)), (long)l);
                                try {
                                    try {
                                        callSite2 = callSite;
                                        if (zArray == null) break block25;
                                        if (!(callSite2 instanceof class_3965)) return;
                                    }
                                    catch (2Q q) {
                                        throw 5a.a(q);
                                    }
                                    callSite2 = callSite;
                                }
                                catch (2Q q) {
                                    throw 5a.a(q);
                                }
                            }
                            class_39653 = (class_3965)callSite2;
                            try {
                                if (zArray == null) {
                                    return;
                                }
                            }
                            catch (2Q q) {
                                throw 5a.a(q);
                            }
                            try {
                                try {
                                    class_39652 = class_39653;
                                    if (zArray == null) break block26;
                                    if (5a.c("\u00cb", (Object)class_39652, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29858)), (long)l) == 5a.c("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29859)), (long)l)) break block27;
                                    return;
                                }
                                catch (2Q q) {
                                    throw 5a.a(q);
                                }
                            }
                            catch (2Q q) {
                                throw 5a.a(q);
                            }
                        }
                        class_39652 = class_39653;
                    }
                    callSite = 5a.c("\u00cb", (Object)class_39652, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29860)), (long)l);
                    try {
                        try {
                            try {
                                Object[] objectArray = new Object[3];
                                objectArray[2] = l2;
                                objectArray[1] = 5a.c("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29861)), (long)l);
                                objectArray[0] = callSite;
                                object = 5a.c("j", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29862)), (long)l);
                                if (zArray == null) break block28;
                                if (object != false) break block29;
                            }
                            catch (2Q q) {
                                throw 5a.a(q);
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = l2;
                            objectArray[1] = 5a.c("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29863)), (long)l);
                            objectArray[0] = callSite;
                            object = 5a.c("j", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29864)), (long)l);
                            if (zArray == null) break block28;
                        }
                        catch (2Q q) {
                            throw 5a.a(q);
                        }
                        if (object == false) break block30;
                    }
                    catch (2Q q) {
                        throw 5a.a(q);
                    }
                }
                object = true;
                break block28;
            }
            object = false;
        }
        Object object2 = object;
        try {
            if (object2 == false) return;
            5a.c("\u00cb", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29865)), (long)l);
            return;
        }
        catch (2Q q) {
            throw 5a.a(q);
        }
    }

    private boolean 7(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        long l;
        block4: {
            block5: {
                l = (Long)objectArray[0];
                l = b ^ l;
                0Z[] zArray = 9J.5();
                callSite2 = 5a.c("\u00cb", (Object)((class_2338)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29866)), (long)l);
                try {
                    try {
                        callSite = 5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29867)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29868)), (long)l), (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29869)), (long)l);
                        if (zArray == null) break block4;
                        if (callSite != false) break block5;
                    }
                    catch (2Q q) {
                        throw 5a.a(q);
                    }
                    return false;
                }
                catch (2Q q) {
                    throw 5a.a(q);
                }
            }
            callSite = 5a.c("\u00cb", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29870)), (long)l);
        }
        double d2 = (double)callSite;
        double d3 = (double)5a.c("\u00cb", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29871)), (long)l);
        double d4 = (double)5a.c("\u00cb", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29872)), (long)l);
        double d5 = d2 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5a.class, 2053));
        double d6 = d3 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5a.class, 2054));
        double d7 = d4 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5a.class, 2055));
        class_238 class_2382 = new class_238(d2, d3, d4, d5, d6, d7);
        CallSite callSite3 = 5a.c("\u00cb", (Object)5a.c("\u00c2", (Object)5a.c("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29873)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29874)), (long)l), null, (Object)class_2382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29875)), (long)l);
        return (boolean)5a.c("\u00cb", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29876)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(5a.class, 184);
                5a.b = dev.krypton.d.a(-6405684511887617121L, -8696172795554665817L, MethodHandles.lookup().lookupClass()).a(146829493364278L);
                5a.i = new Object[133];
                5a.j = new String[133];
                5a.b();
                5a.e = new HashMap<K, V>(13);
                var0 = 5a.b ^ 60072015156457L;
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
                var8_3 = new long[9];
                var5_4 = 0;
                var6_5 = "7\u00d8\u00fc\u00a6W\u00b5\u0081\u00e3\u00f3\u00a9Zr\\\u00bd\u0014JG\u001f2\u00eak*\u009c\u0090\u0081U\r\u00e6\u0088(\u00e0\\\u0094\u00ea`\u00ef_\u00f0\u00c7\u00c6o#\u00b6:!\u00b9+*\u00e1\u00e4X\u0092\u00e8Ik\u00df";
                var7_6 = "7\u00d8\u00fc\u00a6W\u00b5\u0081\u00e3\u00f3\u00a9Zr\\\u00bd\u0014JG\u001f2\u00eak*\u009c\u0090\u0081U\r\u00e6\u0088(\u00e0\\\u0094\u00ea`\u00ef_\u00f0\u00c7\u00c6o#\u00b6:!\u00b9+*\u00e1\u00e4X\u0092\u00e8Ik\u00df".length();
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
                    var6_5 = "O\u0083\u008b\u00b4\u00ab\u0007\u001bn\u00cd\u00fd\u0006\u009d\u00d3D5\u0013";
                    var7_6 = "O\u0083\u008b\u00b4\u00ab\u0007\u001bn\u00cd\u00fd\u0006\u009d\u00d3D5\u0013".length();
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
        5a.c = var8_3;
        5a.d = new Integer[9];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29877))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5a.class, 3405));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16891)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16892)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16893), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5a.class, 3406))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5a.class, 3407))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5a.class, 3408))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5a.class, 3409));
            5a.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5a.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16894)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16895)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16896)) + methodType.toString(), exception);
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
            case 0 -> 7;
            case 1 -> 30;
            case 2 -> 37;
            case 3 -> 23;
            case 4 -> 45;
            case 5 -> 22;
            case 6 -> 47;
            case 7 -> 17;
            case 8 -> 58;
            case 9 -> 28;
            case 10 -> 5;
            case 11 -> 42;
            case 12 -> 29;
            case 13 -> 38;
            case 14 -> 26;
            case 15 -> 62;
            case 16 -> 49;
            case 17 -> 32;
            case 18 -> 24;
            case 19 -> 53;
            case 20 -> 16;
            case 21 -> 9;
            case 22 -> 36;
            case 23 -> 60;
            case 24 -> 0;
            case 25 -> 25;
            case 26 -> 33;
            case 27 -> 52;
            case 28 -> 1;
            case 29 -> 12;
            case 30 -> 54;
            case 31 -> 10;
            case 32 -> 61;
            case 33 -> 20;
            case 34 -> 43;
            case 35 -> 3;
            case 36 -> 35;
            case 37 -> 13;
            case 38 -> 14;
            case 39 -> 4;
            case 40 -> 56;
            case 41 -> 59;
            case 42 -> 31;
            case 43 -> 8;
            case 44 -> 34;
            case 45 -> 55;
            case 46 -> 27;
            case 47 -> 39;
            case 48 -> 57;
            case 49 -> 50;
            case 50 -> 19;
            case 51 -> 48;
            case 52 -> 41;
            case 53 -> 51;
            case 54 -> 2;
            case 55 -> 44;
            case 56 -> 15;
            case 57 -> 6;
            case 58 -> 46;
            case 59 -> 18;
            case 60 -> 21;
            case 61 -> 11;
            case 62 -> 63;
            default -> 40;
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
        5a.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16897);
        objectArray[1] = Integer.TYPE;
        5a.j[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16898);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16899);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16900);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16901);
        objectArray[5] = Void.TYPE;
        5a.j[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16902);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16903);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16904);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16905);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16906);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16907);
        objectArray[11] = Long.TYPE;
        5a.j[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16908);
        objectArray[12] = Boolean.TYPE;
        5a.j[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16909);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16910);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16911);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16912);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16913);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16914);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16915);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16916);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16917);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16918);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16919);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16920);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16921);
        objectArray[25] = Double.TYPE;
        5a.j[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16922);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16923);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16924);
        objectArray[28] = Float.TYPE;
        5a.j[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16925);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16926);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16927);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16928);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16929);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16930);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16931);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16932);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16933);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16934);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16935);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16936);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16937);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16938);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16939);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16940);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16941);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16942);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16943);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16944);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16945);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16946);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16947);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16948);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16949);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16950);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16951);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16952);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16953);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16954);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16955);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16956);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16957);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16958);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16959);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16960);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16961);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16962);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16963);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16964);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16965);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16966);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16967);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16968);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16969);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16970);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16971);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16972);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16973);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16974);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16975);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16976);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16977);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16978);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16979);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16980);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16981);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16982);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16983);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16984);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16985);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16986);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16987);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16988);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16989);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16990);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16991);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16992);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16993);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16994);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16995);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16996);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16997);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16998);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 16999);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17000);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17001);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17002);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17003);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17004);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17005);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17006);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17007);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17008);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17009);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17010);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17011);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17012);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17013);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17014);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17015);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17016);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17017);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17018);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17019);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17020);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17021);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17022);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17023);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17024);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17025);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17026);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17027);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17028);
        Object[] objectArray2 = objectArray;
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17029);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5a.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                5a.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 5a.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5a.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5a.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 5a.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5a.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5a.c(clazz3, string2, clazz2)) != null) {
                    5a.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5a.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5a.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17030))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5a.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29878), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17031)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5a.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5a.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5a.e(l, l2);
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
                clazz3 = 5a.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5a.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5a.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5a.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17032))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5a.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29879), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5a.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5a.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17033))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5a.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5a.class, 29880), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17034)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17035));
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
            if (c == '\u00c2' || c == '\u00ed' || c == '\u00dc' || c == '\u00e4') {
                field = 5a.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c2' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5a.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cb' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'j' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17036)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17037)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17038)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5a.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17039)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17040)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5a.class, 17041)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5a.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5a.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

