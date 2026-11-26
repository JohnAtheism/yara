/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.1;
import dev.krypton.2Q;
import dev.krypton.3T;
import dev.krypton.4X;
import dev.krypton.4a;
import dev.krypton.5u;
import dev.krypton.9F;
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
import net.minecraft.class_4174;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5r
extends 5u {
    private static final int 0;
    private static final int 5;
    private 4X 9;
    private 4X 4;
    public boolean 8;
    private int 3;
    private int 85;
    private int 2;
    private int 6;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String xOLDfLcChN = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5r(char c, int n, char c2) {
        long l = ((long)c << 48 | (long)n << 32 >>> 16 | (long)c2 << 48 >>> 48) ^ b;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32093))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32094));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 3();

    /*
     * Unable to fully structure code
     */
    @3T
    public void 0(4a var1_1) {
        block46: {
            block48: {
                block47: {
                    block38: {
                        block41: {
                            block42: {
                                block43: {
                                    block45: {
                                        block44: {
                                            block39: {
                                                block40: {
                                                    block36: {
                                                        block37: {
                                                            v0 = var2_2 = 5r.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32095));
                                                            var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32096))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32097));
                                                            var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32098))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32099));
                                                            var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32100))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32101));
                                                            var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32102))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32103));
                                                            var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32104))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32105));
                                                            var14_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32106))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32107));
                                                            var16_9 = 1.6();
                                                            try {
                                                                try {
                                                                    v1 = this;
                                                                    if (var16_9 == null) break block36;
                                                                    if (5r.c("G", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32108)), (long)var2_2) <= 0) break block37;
                                                                }
                                                                catch (2Q v2) {
                                                                    throw 5r.a(v2);
                                                                }
                                                                v3 = this;
                                                                5r.c("y", (Object)v3, (int)(5r.c("G", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32109)), (long)var2_2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32110)), (long)var2_2);
                                                                return;
                                                            }
                                                            catch (2Q v4) {
                                                                throw 5r.a(v4);
                                                            }
                                                        }
                                                        v1 = this;
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (var16_9 == null) break block38;
                                                                    if (5r.c("G", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32111)), (long)var2_2) != false) {
                                                                    }
                                                                    ** GOTO lbl125
                                                                }
                                                                catch (2Q v5) {
                                                                    throw 5r.a(v5);
                                                                }
                                                                v6 = this;
                                                                5r.c("y", (Object)v6, (int)(5r.c("G", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32112)), (long)var2_2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32113)), (long)var2_2);
                                                                v7 = this;
                                                                if (var16_9 == null) break block39;
                                                            }
                                                            catch (2Q v8) {
                                                                throw 5r.a(v8);
                                                            }
                                                            if (5r.c("G", (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32114)), (long)var2_2) < 5r.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5r.class, 3622)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32115)) ^ var2_2))) break block40;
                                                        }
                                                        catch (2Q v9) {
                                                            throw 5r.a(v9);
                                                        }
                                                        v10 = new Object[1];
                                                        v10[0] = var8_5;
                                                        5r.c("\u00ee", (Object)this, (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32116)), (long)var2_2);
                                                        5r.c("y", (Object)this, (int)5r.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5r.class, 3623)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32117)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32118)), (long)var2_2);
                                                        return;
                                                    }
                                                    catch (2Q v11) {
                                                        throw 5r.a(v11);
                                                    }
                                                }
                                                v7 = this;
                                            }
                                            try {
                                                try {
                                                    try {
                                                        if (var16_9 == null) break block41;
                                                        v12 = new Object[1];
                                                        v12[0] = var4_3;
                                                        if (5r.c("\u00ee", (Object)v7, (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32119)), (long)var2_2) != false) {
                                                        }
                                                        ** GOTO lbl114
                                                    }
                                                    catch (2Q v13) {
                                                        throw 5r.a(v13);
                                                    }
                                                    v14 = this;
                                                    if (var16_9 == null) break block42;
                                                }
                                                catch (2Q v15) {
                                                    throw 5r.a(v15);
                                                }
                                                if (5r.c("\u00ee", (Object)5r.c("\u00ee", (Object)5r.c("\u00ee", (Object)5r.c("G", (Object)5r.c("G", (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32120)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32121)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32122)), (long)var2_2), (int)5r.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32123)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32124)), (long)var2_2), (Object)5r.c("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32125)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32126)), (long)var2_2) == null) break block43;
                                            }
                                            catch (2Q v16) {
                                                throw 5r.a(v16);
                                            }
                                            v17 = new Object[1];
                                            v17[0] = var14_8;
                                            var17_10 = 5r.c("\u00ee", (Object)this, (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32127)), (long)var2_2);
                                            try {
                                                try {
                                                    if (var16_9 == null) break block44;
                                                    if (var17_10 != -1) break block45;
                                                }
                                                catch (2Q v18) {
                                                    throw 5r.a(v18);
                                                }
                                                v19 = new Object[1];
                                                v19[0] = var8_5;
                                                5r.c("\u00ee", (Object)this, (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32128)), (long)var2_2);
                                            }
                                            catch (2Q v20) {
                                                throw 5r.a(v20);
                                            }
                                        }
                                        return;
                                    }
                                    v21 = new Object[2];
                                    v21[1] = (int)var17_10;
                                    v21[0] = var12_7;
                                    5r.c("\u00ee", (Object)this, (Object)v21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32129)), (long)var2_2);
                                }
                                v14 = this;
                            }
                            try {
                                v22 = new Object[1];
                                v22[0] = var6_4;
                                5r.c("\u00ee", (Object)v14, (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32130)), (long)var2_2);
                                if (var16_9 != null) break block46;
lbl114:
                                // 2 sources

                                v7 = this;
                            }
                            catch (2Q v23) {
                                throw 5r.a(v23);
                            }
                        }
                        try {
                            v24 = new Object[1];
                            v24[0] = var8_5;
                            5r.c("\u00ee", (Object)v7, (Object)v24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32131)), (long)var2_2);
                            if (var16_9 != null) break block46;
lbl125:
                            // 2 sources

                            v1 = this;
                        }
                        catch (2Q v25) {
                            throw 5r.a(v25);
                        }
                    }
                    try {
                        try {
                            try {
                                if (var16_9 == null) break block47;
                                v26 = new Object[1];
                                v26[0] = var4_3;
                                if (5r.c("\u00ee", (Object)v1, (Object)v26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32132)), (long)var2_2) == false) break block46;
                            }
                            catch (2Q v27) {
                                throw 5r.a(v27);
                            }
                            v28 = this;
                            if (var16_9 == null) break block48;
                        }
                        catch (2Q v29) {
                            throw 5r.a(v29);
                        }
                        v30 = new Object[1];
                        v30[0] = var14_8;
                        5r.c("y", (Object)v28, (int)5r.c("\u00ee", (Object)this, (Object)v30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32133)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32134)), (long)var2_2);
                        v1 = this;
                    }
                    catch (2Q v31) {
                        throw 5r.a(v31);
                    }
                }
                try {
                    if (5r.c("G", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32135)), (long)var2_2) == -1) break block46;
                    v28 = this;
                }
                catch (2Q v32) {
                    throw 5r.a(v32);
                }
            }
            v33 = new Object[1];
            v33[0] = var10_6;
            5r.c("\u00ee", (Object)v28, (Object)v33, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32136)), (long)var2_2);
        }
    }

    public boolean 6(Object[] objectArray) {
        CallSite callSite;
        block22: {
            block21: {
                block23: {
                    CallSite callSite2;
                    0Z[] zArray;
                    block20: {
                        Object object;
                        Object object2;
                        long l;
                        long l2;
                        block18: {
                            block19: {
                                Object object3;
                                long l3;
                                block16: {
                                    block17: {
                                        l2 = (Long)objectArray[0];
                                        long l4 = l2 = b ^ l2;
                                        l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32137))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32138));
                                        l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32139))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32140));
                                        zArray = 1.6();
                                        try {
                                            Object[] objectArray2 = new Object[1];
                                            objectArray2[0] = l3;
                                            reference cfr_temp_0 = 5r.c("\u00ee", (Object)5r.c("G", (Object)5r.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32141)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32142)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32143)), (long)l2) - (float)5r.c("\u00ee", (Object)5r.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32144)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32145)), (long)l2);
                                            object3 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                                            if (zArray == null) break block16;
                                            if (object3 > 0) break block17;
                                        }
                                        catch (2Q q) {
                                            throw 5r.a(q);
                                        }
                                        object3 = true;
                                        break block16;
                                    }
                                    object3 = false;
                                }
                                object2 = object3;
                                try {
                                    try {
                                        object = 5r.c("\u00ee", (Object)5r.c("\u00ee", (Object)5r.c("G", (Object)5r.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32146)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32147)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32148)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32149)), (long)l2);
                                        if (zArray == null) break block18;
                                        Object[] objectArray3 = new Object[1];
                                        objectArray3[0] = l3;
                                        if (object > 5r.c("\u00ee", (Object)5r.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32150)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32151)), (long)l2)) break block19;
                                    }
                                    catch (2Q q) {
                                        throw 5r.a(q);
                                    }
                                    object = true;
                                    break block18;
                                }
                                catch (2Q q) {
                                    throw 5r.a(q);
                                }
                            }
                            object = false;
                        }
                        callSite2 = object;
                        try {
                            try {
                                Object[] objectArray4 = new Object[1];
                                objectArray4[0] = l;
                                callSite = 5r.c("\u00ee", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32152)), (long)l2);
                                if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32153)) || zArray == null) break block20;
                                if (callSite == -1) break block21;
                            }
                            catch (2Q q) {
                                throw 5r.a(q);
                            }
                            callSite = object2;
                        }
                        catch (2Q q) {
                            throw 5r.a(q);
                        }
                    }
                    try {
                        try {
                            try {
                                if (zArray == null) break block22;
                                if (callSite != false) break block23;
                            }
                            catch (2Q q) {
                                throw 5r.a(q);
                            }
                            callSite = callSite2;
                            if (zArray == null) break block22;
                        }
                        catch (2Q q) {
                            throw 5r.a(q);
                        }
                        if (callSite == false) break block21;
                    }
                    catch (2Q q) {
                        throw 5r.a(q);
                    }
                }
                callSite = (CallSite)true;
                break block22;
            }
            callSite = (CallSite)false;
        }
        return (boolean)callSite;
    }

    private int 2(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        int n = -1;
        Object object = -1;
        0Z[] zArray = 1.6();
        int n2 = 0;
        while (n2 < 5r.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5r.class, 3624)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32154)) ^ l))) {
            0Z[] zArray2;
            block8: {
                block9: {
                    block10: {
                        class_4174 class_41742;
                        block6: {
                            class_4174 class_41743;
                            block7: {
                                CallSite callSite = 5r.c("\u00ee", (Object)5r.c("\u00ee", (Object)5r.c("\u00ee", (Object)5r.c("G", (Object)5r.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32155)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32156)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32157)), (long)l), (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32158)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32159)), (long)l);
                                class_41743 = (class_4174)5r.c("\u00ee", (Object)5r.c("\u00ee", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32160)), (long)l), (Object)5r.c("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32161)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32162)), (long)l);
                                try {
                                    class_41742 = class_41743;
                                    if (zArray == null) break block6;
                                    if (class_41742 != null) break block7;
                                }
                                catch (2Q q) {
                                    throw 5r.a(q);
                                }
                                if (l < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32163))) break block10;
                            }
                            class_41742 = class_41743;
                        }
                        CallSite callSite = 5r.c("\u00ee", (Object)class_41742, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32164)), (long)l);
                        try {
                            zArray2 = zArray;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32165)) <= l) break block8;
                            if (zArray2 == null) break block9;
                            if (callSite <= object) break block10;
                        }
                        catch (2Q q) {
                            throw 5r.a(q);
                        }
                        n = n2;
                        object = callSite;
                    }
                    ++n2;
                }
                zArray2 = zArray;
            }
            if (zArray2 != null) continue;
        }
        return n;
    }

    private void 3n(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32166))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32167));
        5r.c("y", (Object)this, (int)5r.c("\u00ee", (Object)5r.c("\u00ee", (Object)5r.c("G", (Object)5r.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32168)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32169)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32170)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32171)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32172)), (long)l);
        5r.c("y", (Object)this, (int)5r.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5r.class, 3625)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32173)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32174)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        5r.c("\u00ee", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32175)), (long)l);
    }

    private void 3E(Object[] objectArray) {
        5r r2;
        long l;
        block4: {
            block5: {
                l = (Long)objectArray[0];
                long l2 = l = b ^ l;
                long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32176))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32177));
                long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32178))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32179));
                0Z[] zArray = 1.6();
                try {
                    try {
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = (int)5r.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32180)), (long)l);
                        objectArray2[0] = l3;
                        5r.c("\u00ee", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32181)), (long)l);
                        r2 = this;
                        if (zArray == null) break block4;
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = true;
                        objectArray3[0] = l4;
                        5r.c("\u00ee", (Object)r2, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32182)), (long)l);
                        if (5r.c("\u00ee", (Object)5r.c("G", (Object)5r.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32183)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32184)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32185)), (long)l) != false) break block5;
                    }
                    catch (2Q q) {
                        throw 5r.a(q);
                    }
                    ((9F)((Object)5r.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32186)), (long)l))).invokeDoItemUse();
                }
                catch (2Q q) {
                    throw 5r.a(q);
                }
            }
            r2 = this;
        }
        5r.c("y", (Object)r2, (boolean)5r.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5r.class, 3626)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32187)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32188)), (long)l);
    }

    private void 3K(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32189))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32190));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32191))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32192));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = (int)5r.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32193)), (long)l);
        objectArray2[0] = l3;
        5r.c("\u00ee", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32194)), (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = false;
        objectArray3[0] = l4;
        5r.c("\u00ee", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32195)), (long)l);
        5r.c("y", (Object)this, (boolean)5r.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5r.class, 3627)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32196)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32197)), (long)l);
        5r.c("y", (Object)this, (int)5r.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5r.class, 3628)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32198)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32199)), (long)l);
    }

    private void 34(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        5r.c("\u00ee", (Object)5r.c("G", (Object)5r.c("G", (Object)5r.c("G", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32200)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32201)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32202)), (long)l), (boolean)((Boolean)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32203)), (long)l);
    }

    private void 3y(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32204))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32205));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = n;
        objectArray2[0] = l2;
        5r.c("B", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32206)), (long)l);
        5r.c("y", (Object)this, (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32207)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(5r.class, 149);
                5r.b = dev.krypton.d.a(5302669394305690910L, 3709770186191361036L, MethodHandles.lookup().lookupClass()).a(263172228446238L);
                5r.i = new Object[70];
                5r.j = new String[70];
                5r.b();
                5r.e = new HashMap<K, V>(13);
                var0 = 5r.b ^ 55213179105937L;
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
                var8_3 = new long[11];
                var5_4 = 0;
                var6_5 = "\u00d2Lu\u0004\u009b7\u0019\u001dV\u0001q\u00b4\u00fb\u008e\u008dj\u00da:\u0090\u0095\u0083\u0014\u00e3\u00ad\u00df\t\n\u00b5\\\u00bc\u0080je\u00ebM\u0004\u00c4-\u0007?\u0018\u009f\u00d9 \u0003\u00e6D\u00d3\u00a4d$\u0081\u00d1\u008f\u00e1u7\u00e1\u00f6!\u00eb`\u00besa\u00e5\u00eabMQeI";
                var7_6 = "\u00d2Lu\u0004\u009b7\u0019\u001dV\u0001q\u00b4\u00fb\u008e\u008dj\u00da:\u0090\u0095\u0083\u0014\u00e3\u00ad\u00df\t\n\u00b5\\\u00bc\u0080je\u00ebM\u0004\u00c4-\u0007?\u0018\u009f\u00d9 \u0003\u00e6D\u00d3\u00a4d$\u0081\u00d1\u008f\u00e1u7\u00e1\u00f6!\u00eb`\u00besa\u00e5\u00eabMQeI".length();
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
                    var6_5 = "\u009fBK\u008b\u001c\u0015p\u001c\u00c5\u00fa\u000fz<5(\u00aa";
                    var7_6 = "\u009fBK\u008b\u001c\u0015p\u001c\u00c5\u00fa\u000fz<5(\u00aa".length();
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
        5r.c = var8_3;
        5r.d = new Integer[11];
        5r.0 = (int)5r.a("u", (int)23744, (long)(var0 ^ 6843152565596832790L));
        5r.5 = (int)5r.a("u", (int)28295, (long)(var0 ^ 1572902376479159895L));
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32208))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5r.class, 3629));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18524)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18525)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18526), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5r.class, 3630))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5r.class, 3631))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5r.class, 3632))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5r.class, 3633));
            5r.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5r.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18527)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18528)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18529)) + methodType.toString(), exception);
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
            case 0 -> 59;
            case 1 -> 1;
            case 2 -> 37;
            case 3 -> 9;
            case 4 -> 24;
            case 5 -> 33;
            case 6 -> 43;
            case 7 -> 45;
            case 8 -> 51;
            case 9 -> 55;
            case 10 -> 17;
            case 11 -> 49;
            case 12 -> 22;
            case 13 -> 10;
            case 14 -> 54;
            case 15 -> 38;
            case 16 -> 21;
            case 17 -> 58;
            case 18 -> 63;
            case 19 -> 0;
            case 20 -> 62;
            case 21 -> 11;
            case 22 -> 25;
            case 23 -> 27;
            case 24 -> 53;
            case 25 -> 6;
            case 26 -> 2;
            case 27 -> 32;
            case 28 -> 57;
            case 29 -> 19;
            case 30 -> 30;
            case 31 -> 31;
            case 32 -> 48;
            case 33 -> 26;
            case 34 -> 40;
            case 35 -> 3;
            case 36 -> 7;
            case 37 -> 14;
            case 38 -> 4;
            case 39 -> 36;
            case 40 -> 44;
            case 41 -> 42;
            case 42 -> 13;
            case 43 -> 41;
            case 44 -> 61;
            case 45 -> 5;
            case 46 -> 34;
            case 47 -> 29;
            case 48 -> 15;
            case 49 -> 28;
            case 50 -> 18;
            case 51 -> 47;
            case 52 -> 56;
            case 53 -> 20;
            case 54 -> 35;
            case 55 -> 39;
            case 56 -> 52;
            case 57 -> 23;
            case 58 -> 12;
            case 59 -> 46;
            case 60 -> 60;
            case 61 -> 50;
            case 62 -> 16;
            default -> 8;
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
        5r.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18530);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18531);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18532);
        objectArray[3] = Integer.TYPE;
        5r.j[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18533);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18534);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18535);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18536);
        objectArray[7] = Void.TYPE;
        5r.j[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18537);
        objectArray[8] = Boolean.TYPE;
        5r.j[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18538);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18539);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18540);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18541);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18542);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18543);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18544);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18545);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18546);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18547);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18548);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18549);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18550);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18551);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18552);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18553);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18554);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18555);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18556);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18557);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18558);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18559);
        objectArray[30] = Float.TYPE;
        5r.j[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18560);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18561);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18562);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18563);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18564);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18565);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18566);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18567);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18568);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18569);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18570);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18571);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18572);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18573);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18574);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18575);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18576);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18577);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18578);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18579);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18580);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18581);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18582);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18583);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18584);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18585);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18586);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18587);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18588);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18589);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18590);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18591);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18592);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18593);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18594);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18595);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18596);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18597);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18598);
        Object[] objectArray2 = objectArray;
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18599);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5r.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                5r.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 5r.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5r.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5r.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 5r.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5r.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5r.c(clazz3, string2, clazz2)) != null) {
                    5r.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5r.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5r.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18600))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5r.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32209), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18601)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5r.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5r.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5r.e(l, l2);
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
                clazz3 = 5r.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5r.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5r.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5r.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18602))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5r.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32210), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5r.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5r.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18603))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5r.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5r.class, 32211), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18604)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18605));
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
            if (c == 'G' || c == 'y' || c == '\u00a5' || c == 'z') {
                field = 5r.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'G' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5r.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ee' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'B' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18606)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18607)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18608)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5r.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18609)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18610)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5r.class, 18611)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5r.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5r.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

