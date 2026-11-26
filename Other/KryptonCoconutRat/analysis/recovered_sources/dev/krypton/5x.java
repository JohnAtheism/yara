/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.3T;
import dev.krypton.4C;
import dev.krypton.4X;
import dev.krypton.4a;
import dev.krypton.4e;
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
import net.minecraft.class_1657;
import net.minecraft.class_1743;
import net.minecraft.class_1792;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5x
extends 5u {
    private 4e 9;
    private 4C 3;
    private 4j 2;
    private 4X 5;
    private int 4;
    private int 85;
    private boolean 8;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String QXptPZeLwo = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5x(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32701))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32702));
        super(l2);
        5x.c("\u00ce", (Object)this, (int)5x.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5x.class, 3687)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32703)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32704)), (long)l);
        5x.c("\u00ce", (Object)this, (boolean)5x.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5x.class, 3688)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32705)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32706)), (long)l);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @Override
    public native void 3();

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @3T
    public void 3(4a var1_1) {
        block76: {
            block78: {
                block77: {
                    block75: {
                        block73: {
                            block74: {
                                block71: {
                                    block72: {
                                        block70: {
                                            block69: {
                                                block68: {
                                                    block67: {
                                                        block66: {
                                                            block64: {
                                                                block65: {
                                                                    block63: {
                                                                        block61: {
                                                                            block62: {
                                                                                v0 = var2_2 = 5x.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32707));
                                                                                var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32708))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32709));
                                                                                var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32710))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32711));
                                                                                var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32712))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32713));
                                                                                var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32714))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32715));
                                                                                var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32716))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32717));
                                                                                var14_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32718))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32719));
                                                                                var16_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32720))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32721));
                                                                                var18_10 = 9J.5();
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                v1 /* !! */  = 5x.c("o", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32722)), (long)var2_2);
                                                                                                if (var18_10 == null) break block61;
                                                                                                if (v1 /* !! */  == false) break block62;
                                                                                            }
                                                                                            catch (2Q v2) {
                                                                                                throw 5x.a(v2);
                                                                                            }
                                                                                            v1 /* !! */  = 5x.c("\u00f4", (Object)5x.c("o", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32723)), (long)var2_2), (long)var10_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32724)), (long)var2_2);
                                                                                            if (var18_10 == null) break block61;
                                                                                        }
                                                                                        catch (2Q v3) {
                                                                                            throw 5x.a(v3);
                                                                                        }
                                                                                        if (v1 /* !! */  == false) break block62;
                                                                                    }
                                                                                    catch (2Q v4) {
                                                                                        throw 5x.a(v4);
                                                                                    }
                                                                                    v5 = new Object[1];
                                                                                    v5[0] = var12_7;
                                                                                    5x.c("\u00f4", (Object)this, (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32725)), (long)var2_2);
                                                                                    return;
                                                                                }
                                                                                catch (2Q v6) {
                                                                                    throw 5x.a(v6);
                                                                                }
                                                                            }
                                                                            v1 /* !! */  = (CallSite)false;
                                                                        }
                                                                        var19_11 /* !! */  = v1 /* !! */ ;
                                                                        try {
                                                                            v7 = 5x.c("o", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32726)), (long)var2_2);
                                                                            if (var18_10 == null) break block63;
                                                                            v8 = new Object[1];
                                                                            v8[0] = var14_8;
                                                                            if (5x.c("\u00f4", (Object)v7, (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32727)), (long)var2_2) == 5x.c("z", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32728)), (long)var2_2)) {
                                                                            }
                                                                            ** GOTO lbl56
                                                                        }
                                                                        catch (2Q v9) {
                                                                            throw 5x.a(v9);
                                                                        }
                                                                        var19_11 /* !! */  = (CallSite)true;
                                                                        try {
                                                                            try {
                                                                                if (var18_10 != null) break block64;
lbl56:
                                                                                // 2 sources

                                                                                v10 = this;
                                                                                if (var18_10 == null) break block65;
                                                                            }
                                                                            catch (2Q v11) {
                                                                                throw 5x.a(v11);
                                                                            }
                                                                            v7 = 5x.c("o", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32729)), (long)var2_2);
                                                                        }
                                                                        catch (2Q v12) {
                                                                            throw 5x.a(v12);
                                                                        }
                                                                    }
                                                                    try {
                                                                        v13 = new Object[1];
                                                                        v13[0] = var14_8;
                                                                        if (5x.c("\u00f4", (Object)v7, (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32730)), (long)var2_2) != 5x.c("z", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32731)), (long)var2_2)) break block64;
                                                                        v10 = this;
                                                                    }
                                                                    catch (2Q v14) {
                                                                        throw 5x.a(v14);
                                                                    }
                                                                }
                                                                v15 = new Object[1];
                                                                v15[0] = var16_9;
                                                                v16 = new Object[2];
                                                                v16[1] = var8_5;
                                                                v16[0] = (int)5x.c("\u00f4", (Object)5x.c("o", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32732)), (long)var2_2), (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32733)), (long)var2_2);
                                                                var19_11 /* !! */  = 5x.c("h", (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32734)), (long)var2_2);
                                                            }
                                                            try {
                                                                if (var19_11 /* !! */  == false) {
                                                                    return;
                                                                }
                                                            }
                                                            catch (2Q v17) {
                                                                throw 5x.a(v17);
                                                            }
                                                            try {
                                                                try {
                                                                    v18 = this;
                                                                    if (var18_10 == null) break block66;
                                                                    if (5x.c("o", (Object)5x.c("o", (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32735)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32736)), (long)var2_2) != null) {
                                                                    }
                                                                    ** GOTO lbl123
                                                                }
                                                                catch (2Q v19) {
                                                                    throw 5x.a(v19);
                                                                }
                                                                v18 = this;
                                                            }
                                                            catch (2Q v20) {
                                                                throw 5x.a(v20);
                                                            }
                                                        }
                                                        var21_12 = 5x.c("o", (Object)5x.c("o", (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32737)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32738)), (long)var2_2);
                                                        try {
                                                            try {
                                                                v21 = var21_12;
                                                                if (var18_10 == null) break block67;
                                                                if (v21 instanceof class_1657) {
                                                                }
                                                                ** GOTO lbl123
                                                            }
                                                            catch (2Q v22) {
                                                                throw 5x.a(v22);
                                                            }
                                                            v21 = var21_12;
                                                        }
                                                        catch (2Q v23) {
                                                            throw 5x.a(v23);
                                                        }
                                                    }
                                                    var20_13 = (class_1657)v21;
                                                    try {
                                                        if (var18_10 != null) break block68;
lbl123:
                                                        // 3 sources

                                                        return;
                                                    }
                                                    catch (2Q v24) {
                                                        throw 5x.a(v24);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        v25 = var20_13;
                                                        if (var18_10 == null) break block69;
                                                        if (5x.c("\u00f4", (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32739)), (long)var2_2) == false) break block70;
                                                    }
                                                    catch (2Q v26) {
                                                        throw 5x.a(v26);
                                                    }
                                                    v25 = var20_13;
                                                }
                                                catch (2Q v27) {
                                                    throw 5x.a(v27);
                                                }
                                            }
                                            try {
                                                v28 = new Object[2];
                                                v28[1] = v25;
                                                v28[0] = var4_3;
                                                v29 = 5x.c("h", (Object)v28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32740)), (long)var2_2);
                                                if (var18_10 == null) break block71;
                                                if (v29 == false) break block72;
                                            }
                                            catch (2Q v30) {
                                                throw 5x.a(v30);
                                            }
                                        }
                                        return;
                                    }
                                    v29 = 5x.c("\u00f4", (Object)5x.c("o", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32741)), (long)var2_2), (long)var10_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32742)), (long)var2_2);
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (var18_10 == null) break block73;
                                                if (v29 == false) break block74;
                                            }
                                            catch (2Q v31) {
                                                throw 5x.a(v31);
                                            }
                                            v29 = 5x.c("o", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32743)), (long)var2_2);
                                            if (var18_10 == null) break block73;
                                        }
                                        catch (2Q v32) {
                                            throw 5x.a(v32);
                                        }
                                        if (v29 != -1) break block74;
                                    }
                                    catch (2Q v33) {
                                        throw 5x.a(v33);
                                    }
                                    5x.c("\u00ce", (Object)this, (int)5x.c("\u00f4", (Object)5x.c("\u00f4", (Object)5x.c("o", (Object)5x.c("o", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32744)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32745)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32746)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32747)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32748)), (long)var2_2);
                                }
                                catch (2Q v34) {
                                    throw 5x.a(v34);
                                }
                            }
                            v35 = new Object[2];
                            v35[1] = var6_4;
                            v35[0] = (Predicate<class_1792>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, 0(net.minecraft.class_1792 ), (Lnet/minecraft/class_1792;)Z)();
                            v29 = 5x.c("h", (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32749)), (long)var2_2);
                        }
                        try {
                            try {
                                try {
                                    if (var18_10 == null) break block75;
                                    if (v29 == false) break block76;
                                }
                                catch (2Q v36) {
                                    throw 5x.a(v36);
                                }
                                v37 = this;
                                if (var18_10 == null) break block77;
                            }
                            catch (2Q v38) {
                                throw 5x.a(v38);
                            }
                            5x.c("\u00f4", (Object)5x.c("o", (Object)5x.c("o", (Object)v37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32750)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32751)), (long)var2_2), (Object)5x.c("o", (Object)5x.c("o", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32752)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32753)), (long)var2_2), (Object)5x.c("o", (Object)5x.c("o", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32754)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32755)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32756)), (long)var2_2);
                            5x.c("\u00f4", (Object)5x.c("o", (Object)5x.c("o", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32757)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32758)), (long)var2_2), (Object)5x.c("z", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32759)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32760)), (long)var2_2);
                            v29 = 5x.c("\u00f4", (Object)5x.c("o", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32761)), (long)var2_2), (long)var10_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32762)), (long)var2_2);
                        }
                        catch (2Q v39) {
                            throw 5x.a(v39);
                        }
                    }
                    if (v29 == false) break block76;
                    v37 = this;
                }
                try {
                    try {
                        if (var18_10 == null) break block78;
                        if (5x.c("o", (Object)v37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32763)), (long)var2_2) == -1) break block76;
                    }
                    catch (2Q v40) {
                        throw 5x.a(v40);
                    }
                    5x.c("\u00ce", (Object)this, (boolean)5x.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5x.class, 3689)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32764)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32765)), (long)var2_2);
                    v37 = this;
                }
                catch (2Q v41) {
                    throw 5x.a(v41);
                }
            }
            5x.c("\u00ce", (Object)v37, (int)5x.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5x.class, 3690)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32766)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32767)), (long)var2_2);
        }
    }

    private void 7T(Object[] objectArray) {
        Object[] objectArray2;
        5x x;
        long l;
        block11: {
            long l2;
            block12: {
                CallSite callSite;
                long l3;
                block9: {
                    0Z[] zArray;
                    block10: {
                        l = (Long)objectArray[0];
                        long l4 = l = b ^ l;
                        l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32768))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32769));
                        l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32770))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32771));
                        long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32772))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32773));
                        zArray = 9J.5();
                        try {
                            try {
                                callSite = 5x.c("o", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32774)), (long)l);
                                if (zArray == null) break block9;
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l5;
                                if (callSite >= 5x.c("\u00f4", (Object)5x.c("o", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32775)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32776)), (long)l)) break block10;
                            }
                            catch (2Q q) {
                                throw 5x.a(q);
                            }
                            5x x2 = this;
                            5x.c("\u00ce", (Object)x2, (int)(5x.c("o", (Object)x2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32777)), (long)l) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32778)), (long)l);
                            return;
                        }
                        catch (2Q q) {
                            throw 5x.a(q);
                        }
                    }
                    try {
                        x = this;
                        objectArray2 = zArray;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32779)) < l) break block11;
                        if (objectArray2 == null) break block12;
                        callSite = 5x.c("o", (Object)x, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32780)), (long)l);
                    }
                    catch (2Q q) {
                        throw 5x.a(q);
                    }
                }
                try {
                    if (callSite != -1) {
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = (int)5x.c("o", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32781)), (long)l);
                        objectArray4[0] = l3;
                        5x.c("h", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32782)), (long)l);
                    }
                }
                catch (2Q q) {
                    throw 5x.a(q);
                }
                x = this;
            }
            Object[] objectArray5 = new Object[1];
            objectArray2 = objectArray5;
            objectArray5[0] = l2;
        }
        5x.c("\u00f4", (Object)x, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32783)), (long)l);
    }

    private void 7B(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        5x.c("\u00ce", (Object)this, (int)5x.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5x.class, 3691)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32784)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32785)), (long)l);
        5x.c("\u00ce", (Object)this, (int)5x.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5x.class, 3692)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32786)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32787)), (long)l);
        5x.c("\u00ce", (Object)this, (boolean)5x.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5x.class, 3693)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32788)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32789)), (long)l);
    }

    private static boolean 0(class_1792 class_17922) {
        return class_17922 instanceof class_1743;
    }

    private Boolean 5(char c, long l) {
        long l2 = ((long)c << 48 | l << 16 >>> 16) ^ b;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32790))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32791));
        Object[] objectArray = new Object[2];
        objectArray[1] = 5x.c("z", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32793)), (long)l2);
        objectArray[0] = l3;
        return 5x.c("h", (boolean)5x.c("\u00f4", (Object)5x.c("o", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32792)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32794)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32795)), (long)l2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(5x.class, 212);
                5x.b = dev.krypton.d.a(1902517906781297008L, 34040327641725668L, MethodHandles.lookup().lookupClass()).a(144131674081926L);
                5x.i = new Object[76];
                5x.j = new String[76];
                5x.b();
                5x.e = new HashMap<K, V>(13);
                var0 = 5x.b ^ 25289984539180L;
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
                var6_5 = "\u0013\u00c5\f\u00db\u00fem \u00d5\u00b2\u00f2nQ\u00b0\u00ee\u0082\f\u00d6\u00e8x\u00fe\u001b\u00b4\u00f4\u00e5;\u00164\u00d1\u0014\u0098\u00c0\u00abh\u00eb\u00e3\u00cd\u00be\u0006^\u0080'\u009c\u008f;\u00054\u0019\u00b2\u00b6\u0013\"\u00ca\u00aet\u0098\u00d2\u00ee\u00a0\u00f4[\u00e5;\u00a3+";
                var7_6 = "\u0013\u00c5\f\u00db\u00fem \u00d5\u00b2\u00f2nQ\u00b0\u00ee\u0082\f\u00d6\u00e8x\u00fe\u001b\u00b4\u00f4\u00e5;\u00164\u00d1\u0014\u0098\u00c0\u00abh\u00eb\u00e3\u00cd\u00be\u0006^\u0080'\u009c\u008f;\u00054\u0019\u00b2\u00b6\u0013\"\u00ca\u00aet\u0098\u00d2\u00ee\u00a0\u00f4[\u00e5;\u00a3+".length();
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
                    var6_5 = "\u008e\u009c@\u00c8\u0005\u00c1\u00ba]\u00f7\"\u00f3\u008e\u00fcl\u00d9\u009f";
                    var7_6 = "\u008e\u009c@\u00c8\u0005\u00c1\u00ba]\u00f7\"\u00f3\u008e\u00fcl\u00d9\u009f".length();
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
        5x.c = var8_3;
        5x.d = new Integer[10];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32796))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5x.class, 3694));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19066)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19067)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19068), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5x.class, 3695))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5x.class, 3696))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5x.class, 3697))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5x.class, 3698));
            5x.d[n2] = n3;
        }
        return d[n2];
    }

    private static native int a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19069)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19070)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19071)) + methodType.toString(), exception);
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
            case 0 -> 3;
            case 1 -> 53;
            case 2 -> 47;
            case 3 -> 29;
            case 4 -> 16;
            case 5 -> 7;
            case 6 -> 24;
            case 7 -> 60;
            case 8 -> 18;
            case 9 -> 50;
            case 10 -> 62;
            case 11 -> 20;
            case 12 -> 38;
            case 13 -> 36;
            case 14 -> 23;
            case 15 -> 5;
            case 16 -> 11;
            case 17 -> 35;
            case 18 -> 63;
            case 19 -> 37;
            case 20 -> 2;
            case 21 -> 32;
            case 22 -> 54;
            case 23 -> 41;
            case 24 -> 45;
            case 25 -> 56;
            case 26 -> 28;
            case 27 -> 49;
            case 28 -> 61;
            case 29 -> 22;
            case 30 -> 31;
            case 31 -> 1;
            case 32 -> 40;
            case 33 -> 4;
            case 34 -> 13;
            case 35 -> 39;
            case 36 -> 48;
            case 37 -> 52;
            case 38 -> 6;
            case 39 -> 46;
            case 40 -> 51;
            case 41 -> 33;
            case 42 -> 34;
            case 43 -> 19;
            case 44 -> 43;
            case 45 -> 26;
            case 46 -> 21;
            case 47 -> 14;
            case 48 -> 44;
            case 49 -> 8;
            case 50 -> 57;
            case 51 -> 58;
            case 52 -> 12;
            case 53 -> 0;
            case 54 -> 55;
            case 55 -> 27;
            case 56 -> 17;
            case 57 -> 15;
            case 58 -> 10;
            case 59 -> 59;
            case 60 -> 9;
            case 61 -> 42;
            case 62 -> 30;
            default -> 25;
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
        5x.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19072);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19073);
        objectArray[2] = Void.TYPE;
        5x.j[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19074);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19075);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19076);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19077);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19078);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19079);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19080);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19081);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19082);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19083);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19084);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19085);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19086);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19087);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19088);
        objectArray[17] = Boolean.TYPE;
        5x.j[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19089);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19090);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19091);
        objectArray[20] = Integer.TYPE;
        5x.j[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19092);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19093);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19094);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19095);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19096);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19097);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19098);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19099);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19100);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19101);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19102);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19103);
        objectArray[32] = Long.TYPE;
        5x.j[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19104);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19105);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19106);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19107);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19108);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19109);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19110);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19111);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19112);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19113);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19114);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19115);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19116);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19117);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19118);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19119);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19120);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19121);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19122);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19123);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19124);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19125);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19126);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19127);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19128);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19129);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19130);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19131);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19132);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19133);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19134);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19135);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19136);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19137);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19138);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19139);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19140);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19141);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19142);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19143);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19144);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19145);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19146);
        Object[] objectArray2 = objectArray;
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19147);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5x.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                5x.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 5x.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5x.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5x.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 5x.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5x.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5x.c(clazz3, string2, clazz2)) != null) {
                    5x.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5x.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5x.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19148))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5x.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32797), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19149)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5x.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5x.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5x.e(l, l2);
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
                clazz3 = 5x.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5x.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5x.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5x.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19150))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5x.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32798), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5x.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5x.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19151))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5x.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5x.class, 32799), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19152)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19153));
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
            if (c == 'o' || c == '\u00ce' || c == 'z' || c == 'F') {
                field = 5x.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'o' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'z' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5x.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f4' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'h' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19154)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19155)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19156)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5x.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19157)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19158)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5x.class, 19159)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5x.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5x.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

