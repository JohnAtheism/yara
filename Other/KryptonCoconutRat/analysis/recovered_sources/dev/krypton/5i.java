/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2n;
import dev.krypton.2v;
import dev.krypton.3T;
import dev.krypton.4C;
import dev.krypton.4X;
import dev.krypton.4a;
import dev.krypton.4j;
import dev.krypton.5a;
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
import net.minecraft.class_3965;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5i
extends 5u {
    private 4C 5;
    private 4j 6S;
    private 4X 0;
    private 4X 8;
    private 4j 4;
    private 4j 1;
    private 4j 69;
    private int 85;
    private int 6C;
    private boolean 3;
    private boolean 9;
    private boolean 2;
    private 5a 6;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String ORNGkPoHhB = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5i(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30226))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30227));
        super(l2);
        5i.c("T", (Object)this, (int)5i.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5i.class, 3452)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30228)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30229)), (long)l);
        5i.c("T", (Object)this, (int)5i.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5i.class, 3453)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30230)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30231)), (long)l);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @3T
    public void 4(4a var1_1) {
        block172: {
            block131: {
                block165: {
                    block171: {
                        block170: {
                            block166: {
                                block167: {
                                    block168: {
                                        block169: {
                                            block164: {
                                                block151: {
                                                    block152: {
                                                        block162: {
                                                            block163: {
                                                                block158: {
                                                                    block159: {
                                                                        block160: {
                                                                            block161: {
                                                                                block156: {
                                                                                    block157: {
                                                                                        block155: {
                                                                                            block153: {
                                                                                                block154: {
                                                                                                    block147: {
                                                                                                        block145: {
                                                                                                            block146: {
                                                                                                                block150: {
                                                                                                                    block149: {
                                                                                                                        block148: {
                                                                                                                            block144: {
                                                                                                                                block137: {
                                                                                                                                    block143: {
                                                                                                                                        block141: {
                                                                                                                                            block142: {
                                                                                                                                                block140: {
                                                                                                                                                    block138: {
                                                                                                                                                        block139: {
                                                                                                                                                            block136: {
                                                                                                                                                                block134: {
                                                                                                                                                                    block133: {
                                                                                                                                                                        block135: {
                                                                                                                                                                            block132: {
                                                                                                                                                                                block129: {
                                                                                                                                                                                    block130: {
                                                                                                                                                                                        v0 = var2_2 = 5i.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30232));
                                                                                                                                                                                        var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30233))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30234));
                                                                                                                                                                                        var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30235))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30236));
                                                                                                                                                                                        var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30237))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30238));
                                                                                                                                                                                        var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30239))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30240));
                                                                                                                                                                                        var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30241))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30242));
                                                                                                                                                                                        var14_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30243))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30244));
                                                                                                                                                                                        var16_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30245))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30246));
                                                                                                                                                                                        var18_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30247))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30248));
                                                                                                                                                                                        var20_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30249))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30250));
                                                                                                                                                                                        var22_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30251))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30252));
                                                                                                                                                                                        var24_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30253))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30254));
                                                                                                                                                                                        var26_14 = 9J.5();
                                                                                                                                                                                        try {
                                                                                                                                                                                            try {
                                                                                                                                                                                                v1 = this;
                                                                                                                                                                                                if (var26_14 == null) break block129;
                                                                                                                                                                                                if (5i.c("p", (Object)5i.c("p", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30255)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30256)), (long)var2_2) == null) break block130;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (2Q v2) {
                                                                                                                                                                                                throw 5i.a(v2);
                                                                                                                                                                                            }
                                                                                                                                                                                            return;
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (2Q v3) {
                                                                                                                                                                                            throw 5i.a(v3);
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    v1 = this;
                                                                                                                                                                                }
                                                                                                                                                                                try {
                                                                                                                                                                                    if (var26_14 == null) break block131;
                                                                                                                                                                                    v4 = new Object[1];
                                                                                                                                                                                    v4[0] = var20_11;
                                                                                                                                                                                    v5 = new Object[2];
                                                                                                                                                                                    v5[1] = var10_6;
                                                                                                                                                                                    v5[0] = (int)5i.c("Z", (Object)5i.c("p", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30257)), (long)var2_2), (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30258)), (long)var2_2);
                                                                                                                                                                                    if (5i.c("\u00aa", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30259)), (long)var2_2) != false) {
                                                                                                                                                                                    }
                                                                                                                                                                                    ** GOTO lbl507
                                                                                                                                                                                }
                                                                                                                                                                                catch (2Q v6) {
                                                                                                                                                                                    throw 5i.a(v6);
                                                                                                                                                                                }
                                                                                                                                                                                var28_15 = 5i.c("p", (Object)5i.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30260)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30261)), (long)var2_2);
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        v7 = var28_15;
                                                                                                                                                                                        if (var26_14 == null) break block132;
                                                                                                                                                                                        if (!(v7 instanceof class_3965)) break block133;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (2Q v8) {
                                                                                                                                                                                        throw 5i.a(v8);
                                                                                                                                                                                    }
                                                                                                                                                                                    v7 = var28_15;
                                                                                                                                                                                }
                                                                                                                                                                                catch (2Q v9) {
                                                                                                                                                                                    throw 5i.a(v9);
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            var27_16 /* !! */  = (class_3965)v7;
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        try {
                                                                                                                                                                                            try {
                                                                                                                                                                                                try {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        v10 = this;
                                                                                                                                                                                                        if (var26_14 == null) break block134;
                                                                                                                                                                                                        if (5i.c("Z", (Object)5i.c("p", (Object)5i.c("p", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30262)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30263)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30264)), (long)var2_2) != 5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30265)), (long)var2_2)) break block133;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (2Q v11) {
                                                                                                                                                                                                        throw 5i.a(v11);
                                                                                                                                                                                                    }
                                                                                                                                                                                                    v10 = this;
                                                                                                                                                                                                    if (var26_14 == null) break block134;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (2Q v12) {
                                                                                                                                                                                                    throw 5i.a(v12);
                                                                                                                                                                                                }
                                                                                                                                                                                                if (5i.c("p", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30266)), (long)var2_2) != false) break block133;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (2Q v13) {
                                                                                                                                                                                                throw 5i.a(v13);
                                                                                                                                                                                            }
                                                                                                                                                                                            v14 = new Object[2];
                                                                                                                                                                                            v14[1] = var22_12;
                                                                                                                                                                                            v14[0] = 5i.c("Z", (Object)var27_16 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30267)), (long)var2_2);
                                                                                                                                                                                            v15 = 5i.c("\u00aa", (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30268)), (long)var2_2);
                                                                                                                                                                                            if (var26_14 == null) break block135;
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (2Q v16) {
                                                                                                                                                                                            throw 5i.a(v16);
                                                                                                                                                                                        }
                                                                                                                                                                                        if (v15 != false) break block133;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (2Q v17) {
                                                                                                                                                                                        throw 5i.a(v17);
                                                                                                                                                                                    }
                                                                                                                                                                                    v10 = this;
                                                                                                                                                                                    if (var26_14 == null) break block134;
                                                                                                                                                                                }
                                                                                                                                                                                catch (2Q v18) {
                                                                                                                                                                                    throw 5i.a(v18);
                                                                                                                                                                                }
                                                                                                                                                                                v15 = 5i.c("Z", (Object)5i.c("p", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30269)), (long)var2_2), (long)var14_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30270)), (long)var2_2);
                                                                                                                                                                            }
                                                                                                                                                                            catch (2Q v19) {
                                                                                                                                                                                throw 5i.a(v19);
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        if (v15 != false) {
                                                                                                                                                                            return;
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    v10 = this;
                                                                                                                                                                }
                                                                                                                                                                var27_16 /* !! */  = 5i.c("Z", (Object)5i.c("p", (Object)5i.c("p", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30271)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30272)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30273)), (long)var2_2);
                                                                                                                                                                try {
                                                                                                                                                                    try {
                                                                                                                                                                        try {
                                                                                                                                                                            v20 = 5i.c("Z", (Object)var27_16 /* !! */ , (Object)5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30274)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30275)), (long)var2_2);
                                                                                                                                                                            if (var26_14 == null) break block136;
                                                                                                                                                                            if (v20 != false) break block137;
                                                                                                                                                                        }
                                                                                                                                                                        catch (2Q v21) {
                                                                                                                                                                            throw 5i.a(v21);
                                                                                                                                                                        }
                                                                                                                                                                        v22 = this;
                                                                                                                                                                        if (var26_14 == null) break block138;
                                                                                                                                                                    }
                                                                                                                                                                    catch (2Q v23) {
                                                                                                                                                                        throw 5i.a(v23);
                                                                                                                                                                    }
                                                                                                                                                                    v20 = 5i.c("Z", (Object)5i.c("p", (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30276)), (long)var2_2), (long)var14_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30277)), (long)var2_2);
                                                                                                                                                                }
                                                                                                                                                                catch (2Q v24) {
                                                                                                                                                                    throw 5i.a(v24);
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    if (v20 == false) break block139;
                                                                                                                                                                    v25 = 5i.c("Z", (Object)var27_16 /* !! */ , (Object)5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30278)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30279)), (long)var2_2);
                                                                                                                                                                    if (var26_14 == null) break block140;
                                                                                                                                                                }
                                                                                                                                                                catch (2Q v26) {
                                                                                                                                                                    throw 5i.a(v26);
                                                                                                                                                                }
                                                                                                                                                                if (v25 != false) break block137;
                                                                                                                                                            }
                                                                                                                                                            catch (2Q v27) {
                                                                                                                                                                throw 5i.a(v27);
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        v22 = this;
                                                                                                                                                    }
                                                                                                                                                    try {
                                                                                                                                                        if (var26_14 == null) break block141;
                                                                                                                                                        v25 = 5i.c("Z", (Object)5i.c("p", (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30280)), (long)var2_2), (long)var14_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30281)), (long)var2_2);
                                                                                                                                                    }
                                                                                                                                                    catch (2Q v28) {
                                                                                                                                                        throw 5i.a(v28);
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        if (v25 == false) break block142;
                                                                                                                                                        v29 = 5i.c("Z", (Object)var27_16 /* !! */ , (Object)5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30282)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30283)), (long)var2_2);
                                                                                                                                                        if (var26_14 == null) break block143;
                                                                                                                                                    }
                                                                                                                                                    catch (2Q v30) {
                                                                                                                                                        throw 5i.a(v30);
                                                                                                                                                    }
                                                                                                                                                    if (v29 != false) break block137;
                                                                                                                                                }
                                                                                                                                                catch (2Q v31) {
                                                                                                                                                    throw 5i.a(v31);
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            v22 = this;
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            if (var26_14 == null) break block144;
                                                                                                                                            v29 = 5i.c("p", (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30284)), (long)var2_2);
                                                                                                                                        }
                                                                                                                                        catch (2Q v32) {
                                                                                                                                            throw 5i.a(v32);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    if (v29 == false) {
                                                                                                                                        return;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                v22 = this;
                                                                                                                            }
                                                                                                                            var29_17 = 5i.c("p", (Object)5i.c("p", (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30285)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30286)), (long)var2_2);
                                                                                                                            try {
                                                                                                                                if (var26_14 == null) break block145;
                                                                                                                                if (!(var29_17 instanceof class_3965)) break block146;
                                                                                                                            }
                                                                                                                            catch (2Q v33) {
                                                                                                                                throw 5i.a(v33);
                                                                                                                            }
                                                                                                                            var28_15 = (class_3965)var29_17;
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                if (var26_14 == null) break block145;
                                                                                                                                                if (5i.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30287)), (long)var2_2) != false) break block146;
                                                                                                                                            }
                                                                                                                                            catch (2Q v34) {
                                                                                                                                                throw 5i.a(v34);
                                                                                                                                            }
                                                                                                                                            v35 = this;
                                                                                                                                            if (var26_14 == null) break block147;
                                                                                                                                        }
                                                                                                                                        catch (2Q v36) {
                                                                                                                                            throw 5i.a(v36);
                                                                                                                                        }
                                                                                                                                        if (5i.c("Z", (Object)5i.c("p", (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30288)), (long)var2_2), (long)var14_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30289)), (long)var2_2) == false) break block146;
                                                                                                                                    }
                                                                                                                                    catch (2Q v37) {
                                                                                                                                        throw 5i.a(v37);
                                                                                                                                    }
                                                                                                                                    v35 = this;
                                                                                                                                    if (var26_14 == null) break block147;
                                                                                                                                }
                                                                                                                                catch (2Q v38) {
                                                                                                                                    throw 5i.a(v38);
                                                                                                                                }
                                                                                                                                if (5i.c("Z", (Object)5i.c("p", (Object)5i.c("p", (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30290)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30291)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30292)), (long)var2_2) != 5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30293)), (long)var2_2)) break block146;
                                                                                                                            }
                                                                                                                            catch (2Q v39) {
                                                                                                                                throw 5i.a(v39);
                                                                                                                            }
                                                                                                                            var29_17 = 5i.c("Z", (Object)5i.c("Z", (Object)5i.c("p", (Object)5i.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30294)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30295)), (long)var2_2), (Object)5i.c("Z", (Object)var28_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30296)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30297)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30298)), (long)var2_2);
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    v40 = this;
                                                                                                                                    v41 = var29_17;
                                                                                                                                    if (var26_14 == null) break block148;
                                                                                                                                    if (v41 != 5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30299)), (long)var2_2)) {
                                                                                                                                    }
                                                                                                                                    ** GOTO lbl231
                                                                                                                                }
                                                                                                                                catch (2Q v42) {
                                                                                                                                    throw 5i.a(v42);
                                                                                                                                }
                                                                                                                                v41 = var29_17;
                                                                                                                            }
                                                                                                                            catch (2Q v43) {
                                                                                                                                throw 5i.a(v43);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            if (v41 != 5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30300)), (long)var2_2)) break block149;
lbl231:
                                                                                                                            // 2 sources

                                                                                                                            v44 = true;
                                                                                                                            break block150;
                                                                                                                        }
                                                                                                                        catch (2Q v45) {
                                                                                                                            throw 5i.a(v45);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    v44 = false;
                                                                                                                }
                                                                                                                5i.c("T", (Object)v40, (boolean)v44, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30301)), (long)var2_2);
                                                                                                            }
                                                                                                            5i.c("T", (Object)this, (boolean)5i.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5i.class, 3454)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30302)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30303)), (long)var2_2);
                                                                                                        }
                                                                                                        v35 = this;
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            if (var26_14 == null) break block151;
                                                                                                            if (5i.c("p", (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30304)), (long)var2_2) != false) break block152;
                                                                                                        }
                                                                                                        catch (2Q v46) {
                                                                                                            throw 5i.a(v46);
                                                                                                        }
                                                                                                        v35 = this;
                                                                                                        if (var26_14 == null) break block151;
                                                                                                    }
                                                                                                    catch (2Q v47) {
                                                                                                        throw 5i.a(v47);
                                                                                                    }
                                                                                                    var29_17 = 5i.c("p", (Object)5i.c("p", (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30305)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30306)), (long)var2_2);
                                                                                                    if (!(var29_17 instanceof class_3965)) break block152;
                                                                                                    var28_15 = (class_3965)var29_17;
                                                                                                    try {
                                                                                                        try {
                                                                                                            v48 = var28_15;
                                                                                                            if (var26_14 == null) break block153;
                                                                                                            if (5i.c("Z", (Object)v48, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30307)), (long)var2_2) != 5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30308)), (long)var2_2)) break block154;
                                                                                                        }
                                                                                                        catch (2Q v49) {
                                                                                                            throw 5i.a(v49);
                                                                                                        }
                                                                                                        return;
                                                                                                    }
                                                                                                    catch (2Q v50) {
                                                                                                        throw 5i.a(v50);
                                                                                                    }
                                                                                                }
                                                                                                v48 = var28_15;
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    v51 = 5i.c("Z", (Object)v48, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30309)), (long)var2_2);
                                                                                                    v52 = 5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30310)), (long)var2_2);
                                                                                                    if (var26_14 == null) break block155;
                                                                                                    v53 = new Object[3];
                                                                                                    v53[2] = var12_7;
                                                                                                    v53[1] = v52;
                                                                                                    v53[0] = v51;
                                                                                                    if (5i.c("\u00aa", (Object)v53, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30311)), (long)var2_2) == false) {
                                                                                                    }
                                                                                                    ** GOTO lbl407
                                                                                                }
                                                                                                catch (2Q v54) {
                                                                                                    throw 5i.a(v54);
                                                                                                }
                                                                                                v51 = 5i.c("Z", (Object)var28_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30312)), (long)var2_2);
                                                                                                v52 = 5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30313)), (long)var2_2);
                                                                                            }
                                                                                            catch (2Q v55) {
                                                                                                throw 5i.a(v55);
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    v56 = new Object[3];
                                                                                                    v56[2] = var12_7;
                                                                                                    v56[1] = v52;
                                                                                                    v56[0] = v51;
                                                                                                    v57 = 5i.c("\u00aa", (Object)v56, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30314)), (long)var2_2);
                                                                                                    if (var26_14 == null) break block156;
                                                                                                    if (v57 != false) {
                                                                                                    }
                                                                                                    break block157;
                                                                                                }
                                                                                                catch (2Q v58) {
                                                                                                    throw 5i.a(v58);
                                                                                                }
                                                                                                v59 = new Object[2];
                                                                                                v59[1] = 5i.c("Z", (Object)var28_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30315)), (long)var2_2);
                                                                                                v59[0] = var4_3;
                                                                                                v57 = 5i.c("\u00aa", (Object)v59, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30316)), (long)var2_2);
                                                                                                if (var26_14 == null) break block156;
                                                                                            }
                                                                                            catch (2Q v60) {
                                                                                                throw 5i.a(v60);
                                                                                            }
                                                                                            if (v57 == false) break block157;
                                                                                        }
                                                                                        catch (2Q v61) {
                                                                                            throw 5i.a(v61);
                                                                                        }
                                                                                        return;
                                                                                    }
                                                                                    try {
                                                                                        v62 = 5i.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30317)), (long)var2_2);
                                                                                        if (var26_14 == null) break block158;
                                                                                        v57 = 5i.c("Z", (Object)5i.c("p", (Object)v62, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30318)), (long)var2_2), (Object)5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30319)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30320)), (long)var2_2);
                                                                                    }
                                                                                    catch (2Q v63) {
                                                                                        throw 5i.a(v63);
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            if (v57 != false) break block159;
                                                                                            v64 = this;
                                                                                            if (var26_14 == null) break block160;
                                                                                        }
                                                                                        catch (2Q v65) {
                                                                                            throw 5i.a(v65);
                                                                                        }
                                                                                        if (5i.c("p", (Object)v64, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30321)), (long)var2_2) <= 0) break block161;
                                                                                    }
                                                                                    catch (2Q v66) {
                                                                                        throw 5i.a(v66);
                                                                                    }
                                                                                    v67 = this;
                                                                                    5i.c("T", (Object)v67, (int)(5i.c("p", (Object)v67, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30322)), (long)var2_2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30323)), (long)var2_2);
                                                                                    return;
                                                                                }
                                                                                catch (2Q v68) {
                                                                                    throw 5i.a(v68);
                                                                                }
                                                                            }
                                                                            v64 = this;
                                                                        }
                                                                        v69 = new Object[1];
                                                                        v69[0] = var18_10;
                                                                        5i.c("T", (Object)v64, (int)5i.c("Z", (Object)5i.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30324)), (long)var2_2), (Object)v69, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30325)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30326)), (long)var2_2);
                                                                        v70 = new Object[2];
                                                                        v70[1] = var16_9;
                                                                        v70[0] = 5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30327)), (long)var2_2);
                                                                        5i.c("\u00aa", (Object)v70, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30328)), (long)var2_2);
                                                                        return;
                                                                    }
                                                                    try {
                                                                        v35 = this;
                                                                        if (var26_14 == null) break block151;
                                                                        v62 = 5i.c("p", (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30329)), (long)var2_2);
                                                                    }
                                                                    catch (2Q v71) {
                                                                        throw 5i.a(v71);
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (5i.c("Z", (Object)5i.c("p", (Object)v62, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30330)), (long)var2_2), (Object)5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30331)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30332)), (long)var2_2) == false) break block152;
                                                                            v72 = this;
                                                                            if (var26_14 == null) break block162;
                                                                        }
                                                                        catch (2Q v73) {
                                                                            throw 5i.a(v73);
                                                                        }
                                                                        if (5i.c("p", (Object)v72, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30333)), (long)var2_2) <= 0) break block163;
                                                                    }
                                                                    catch (2Q v74) {
                                                                        throw 5i.a(v74);
                                                                    }
                                                                    v75 = this;
                                                                    5i.c("T", (Object)v75, (int)(5i.c("p", (Object)v75, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30334)), (long)var2_2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30335)), (long)var2_2);
                                                                    return;
                                                                }
                                                                catch (2Q v76) {
                                                                    throw 5i.a(v76);
                                                                }
                                                            }
                                                            v77 = new Object[3];
                                                            v77[2] = var6_4;
                                                            v77[1] = true;
                                                            v77[0] = var28_15;
                                                            5i.c("\u00aa", (Object)v77, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30336)), (long)var2_2);
                                                            v78 = new Object[1];
                                                            v78[0] = var18_10;
                                                            5i.c("T", (Object)this, (int)5i.c("Z", (Object)5i.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30337)), (long)var2_2), (Object)v78, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30338)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30339)), (long)var2_2);
                                                            v72 = this;
                                                        }
                                                        try {
                                                            5i.c("T", (Object)v72, (boolean)5i.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5i.class, 3455)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30340)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30341)), (long)var2_2);
                                                            if (var26_14 != null) break block152;
lbl407:
                                                            // 2 sources

                                                            5i.c("T", (Object)this, (boolean)5i.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5i.class, 3456)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30342)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30343)), (long)var2_2);
                                                        }
                                                        catch (2Q v79) {
                                                            throw 5i.a(v79);
                                                        }
                                                    }
                                                    v35 = this;
                                                }
                                                try {
                                                    try {
                                                        if (var26_14 == null) break block164;
                                                        if (5i.c("p", (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30344)), (long)var2_2) == false) break block165;
                                                    }
                                                    catch (2Q v80) {
                                                        throw 5i.a(v80);
                                                    }
                                                    v35 = this;
                                                }
                                                catch (2Q v81) {
                                                    throw 5i.a(v81);
                                                }
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (var26_14 == null) break block166;
                                                                    if (5i.c("Z", (Object)5i.c("p", (Object)5i.c("p", (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30345)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30346)), (long)var2_2), (Object)5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30347)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30348)), (long)var2_2) != false) break block167;
                                                                }
                                                                catch (2Q v82) {
                                                                    throw 5i.a(v82);
                                                                }
                                                                v35 = this;
                                                                if (var26_14 == null) break block166;
                                                            }
                                                            catch (2Q v83) {
                                                                throw 5i.a(v83);
                                                            }
                                                            if (5i.c("p", (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30349)), (long)var2_2) != false) break block167;
                                                        }
                                                        catch (2Q v84) {
                                                            throw 5i.a(v84);
                                                        }
                                                        v85 = this;
                                                        if (var26_14 == null) break block168;
                                                    }
                                                    catch (2Q v86) {
                                                        throw 5i.a(v86);
                                                    }
                                                    if (5i.c("p", (Object)v85, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30350)), (long)var2_2) <= 0) break block169;
                                                }
                                                catch (2Q v87) {
                                                    throw 5i.a(v87);
                                                }
                                                v88 = this;
                                                5i.c("T", (Object)v88, (int)(5i.c("p", (Object)v88, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30351)), (long)var2_2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30352)), (long)var2_2);
                                                return;
                                            }
                                            catch (2Q v89) {
                                                throw 5i.a(v89);
                                            }
                                        }
                                        v90 = new Object[2];
                                        v90[1] = var16_9;
                                        v90[0] = 5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30353)), (long)var2_2);
                                        5i.c("T", (Object)this, (boolean)5i.c("\u00aa", (Object)v90, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30354)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30355)), (long)var2_2);
                                        v85 = this;
                                    }
                                    v91 = new Object[1];
                                    v91[0] = var18_10;
                                    5i.c("T", (Object)v85, (int)5i.c("Z", (Object)5i.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30356)), (long)var2_2), (Object)v91, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30357)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30358)), (long)var2_2);
                                    return;
                                }
                                v35 = this;
                            }
                            try {
                                try {
                                    if (var26_14 == null) break block170;
                                    if (5i.c("Z", (Object)5i.c("p", (Object)5i.c("p", (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30359)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30360)), (long)var2_2), (Object)5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30361)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30362)), (long)var2_2) == false) break block165;
                                }
                                catch (2Q v92) {
                                    throw 5i.a(v92);
                                }
                                v35 = this;
                            }
                            catch (2Q v93) {
                                throw 5i.a(v93);
                            }
                        }
                        try {
                            try {
                                if (var26_14 == null) break block171;
                                v94 = new Object[1];
                                v94[0] = var8_5;
                                if (5i.c("Z", (Object)5i.c("p", (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30363)), (long)var2_2), (Object)v94, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30364)), (long)var2_2) != false) break block165;
                            }
                            catch (2Q v95) {
                                throw 5i.a(v95);
                            }
                            v35 = this;
                        }
                        catch (2Q v96) {
                            throw 5i.a(v96);
                        }
                    }
                    5i.c("Z", (Object)5i.c("p", (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30365)), (long)var2_2), null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30366)), (long)var2_2);
                }
                try {
                    if (var26_14 != null) break block172;
lbl507:
                    // 2 sources

                    v1 = this;
                }
                catch (2Q v97) {
                    throw 5i.a(v97);
                }
            }
            v98 = new Object[1];
            v98[0] = var24_13;
            5i.c("Z", (Object)v1, (Object)v98, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30367)), (long)var2_2);
        }
    }

    @3T
    public void 4(2n n) {
        block19: {
            CallSite callSite;
            long l;
            block17: {
                5i i;
                0Z[] zArray;
                long l2;
                long l3;
                block15: {
                    block16: {
                        long l4 = l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30368));
                        l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30369))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30370));
                        l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30371))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30372));
                        zArray = 9J.5();
                        try {
                            try {
                                i = this;
                                if (zArray == null) break block15;
                                if (5i.c("p", (Object)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30373)), (long)l) != false) break block16;
                            }
                            catch (2Q q) {
                                throw 5i.a(q);
                            }
                            return;
                        }
                        catch (2Q q) {
                            throw 5i.a(q);
                        }
                    }
                    i = this;
                }
                CallSite callSite2 = 5i.c("Z", (Object)5i.c("p", (Object)5i.c("p", (Object)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30374)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30375)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30376)), (long)l);
                try {
                    block18: {
                        try {
                            try {
                                try {
                                    callSite = 5i.c("Z", (Object)callSite2, (Object)5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30377)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30378)), (long)l);
                                    if (zArray == null) break block17;
                                    if (callSite != false) break block18;
                                }
                                catch (2Q q) {
                                    throw 5i.a(q);
                                }
                                callSite = 5i.c("Z", (Object)callSite2, (Object)5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30379)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30380)), (long)l);
                                if (zArray == null) break block17;
                            }
                            catch (2Q q) {
                                throw 5i.a(q);
                            }
                            if (callSite == false) break block19;
                        }
                        catch (2Q q) {
                            throw 5i.a(q);
                        }
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l3;
                    objectArray2[0] = (int)5i.c("Z", (Object)5i.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30381)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30382)), (long)l);
                    callSite = 5i.c("\u00aa", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30383)), (long)l);
                }
                catch (2Q q) {
                    throw 5i.a(q);
                }
            }
            try {
                if (callSite == false) {
                    5i.c("Z", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30384)), (long)l);
                }
            }
            catch (2Q q) {
                throw 5i.a(q);
            }
        }
    }

    public void 77(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30385))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30386));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        5i.c("T", (Object)this, (int)5i.c("Z", (Object)5i.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30387)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30388)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30389)), (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l2;
        5i.c("T", (Object)this, (int)5i.c("Z", (Object)5i.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30390)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30391)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30392)), (long)l);
        5i.c("T", (Object)this, (boolean)5i.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5i.class, 3457)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30393)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30394)), (long)l);
        5i.c("T", (Object)this, (boolean)5i.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5i.class, 3458)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30395)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30396)), (long)l);
        5i.c("T", (Object)this, (boolean)5i.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5i.class, 3459)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30397)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30398)), (long)l);
    }

    @3T
    public void 1(2v v) {
        block14: {
            5i i;
            long l;
            long l2;
            long l3;
            block13: {
                0Z[] zArray;
                block11: {
                    block12: {
                        long l4 = l3 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30399));
                        l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30400))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30401));
                        l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30402))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30403));
                        zArray = 9J.5();
                        try {
                            try {
                                i = this;
                                if (zArray == null) break block11;
                                if (5i.c("p", (Object)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30404)), (long)l3) != false) break block12;
                            }
                            catch (2Q q) {
                                throw 5i.a(q);
                            }
                            return;
                        }
                        catch (2Q q) {
                            throw 5i.a(q);
                        }
                    }
                    i = this;
                }
                try {
                    try {
                        if (zArray == null) break block13;
                        if (5i.c("Z", (Object)5i.c("Z", (Object)5i.c("p", (Object)5i.c("p", (Object)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30405)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30406)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30407)), (long)l3), (Object)5i.c("\u00a4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30408)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30409)), (long)l3) == false) break block14;
                    }
                    catch (2Q q) {
                        throw 5i.a(q);
                    }
                    i = this;
                }
                catch (2Q q) {
                    throw 5i.a(q);
                }
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = (int)5i.c("Z", (Object)5i.c("p", (Object)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30410)), (long)l3), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30411)), (long)l3);
                if (5i.c("\u00aa", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30412)), (long)l3) == false) {
                    5i.c("Z", (Object)v, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30413)), (long)l3);
                }
            }
            catch (2Q q) {
                throw 5i.a(q);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(5i.class, 133);
                5i.b = dev.krypton.d.a(-3405334627317702242L, 2213671170573090841L, MethodHandles.lookup().lookupClass()).a(68853506955428L);
                5i.i = new Object[103];
                5i.j = new String[103];
                5i.b();
                5i.e = new HashMap<K, V>(13);
                var0 = 5i.b ^ 63149483625623L;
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
                var8_3 = new long[14];
                var5_4 = 0;
                var6_5 = "\u00d6\u0095\u00a7\u00c4\u00fc\u0097?\u00d0-\u00ab\u00e0I\u008e\u0096\u00c0\u00a7\u008e\u00c2\u00b9\u00fcn1tH&\u0018\u00f3\u0019\u00f69\u00b4;&\u0010\u0098{\u0001\u0088\u0092\u0016\u0083\u00ad\u00bfL\u00fe\u00d6\u00cb7\u00fd\u0097gIb\u00828\u0096\u00dd\u0010\u00d4\u00bab1C\u00f2@\u00f5\u008d\u00bdW\u001c\u00ea/{g\u00ba\u00ea\u00e7u\u00be3\u00e8\u00d9\u0002\u00b7!\u00f1\u00efl\u00f1i\u00a4\u001a\u00c8\u00c2\u00e5\u008d";
                var7_6 = "\u00d6\u0095\u00a7\u00c4\u00fc\u0097?\u00d0-\u00ab\u00e0I\u008e\u0096\u00c0\u00a7\u008e\u00c2\u00b9\u00fcn1tH&\u0018\u00f3\u0019\u00f69\u00b4;&\u0010\u0098{\u0001\u0088\u0092\u0016\u0083\u00ad\u00bfL\u00fe\u00d6\u00cb7\u00fd\u0097gIb\u00828\u0096\u00dd\u0010\u00d4\u00bab1C\u00f2@\u00f5\u008d\u00bdW\u001c\u00ea/{g\u00ba\u00ea\u00e7u\u00be3\u00e8\u00d9\u0002\u00b7!\u00f1\u00efl\u00f1i\u00a4\u001a\u00c8\u00c2\u00e5\u008d".length();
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
                    var6_5 = "X\u0011\u00b0\u00ff\u00dd\u0096U\u001d\u00bd\u009d\u00ca\u009c\\\u0017w\u00bc";
                    var7_6 = "X\u0011\u00b0\u00ff\u00dd\u0096U\u001d\u00bd\u009d\u00ca\u009c\\\u0017w\u00bc".length();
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
        5i.c = var8_3;
        5i.d = new Integer[14];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30414))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5i.class, 3460));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17433)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17434)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17435), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5i.class, 3461))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5i.class, 3462))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5i.class, 3463))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5i.class, 3464));
            5i.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5i.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17436)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17437)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17438)) + methodType.toString(), exception);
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
            case 0 -> 10;
            case 1 -> 33;
            case 2 -> 35;
            case 3 -> 21;
            case 4 -> 59;
            case 5 -> 47;
            case 6 -> 6;
            case 7 -> 46;
            case 8 -> 19;
            case 9 -> 61;
            case 10 -> 41;
            case 11 -> 20;
            case 12 -> 54;
            case 13 -> 2;
            case 14 -> 50;
            case 15 -> 25;
            case 16 -> 63;
            case 17 -> 14;
            case 18 -> 60;
            case 19 -> 4;
            case 20 -> 28;
            case 21 -> 42;
            case 22 -> 44;
            case 23 -> 9;
            case 24 -> 15;
            case 25 -> 3;
            case 26 -> 55;
            case 27 -> 8;
            case 28 -> 23;
            case 29 -> 12;
            case 30 -> 27;
            case 31 -> 16;
            case 32 -> 51;
            case 33 -> 11;
            case 34 -> 13;
            case 35 -> 17;
            case 36 -> 37;
            case 37 -> 39;
            case 38 -> 24;
            case 39 -> 38;
            case 40 -> 62;
            case 41 -> 53;
            case 42 -> 29;
            case 43 -> 5;
            case 44 -> 56;
            case 45 -> 26;
            case 46 -> 22;
            case 47 -> 48;
            case 48 -> 30;
            case 49 -> 45;
            case 50 -> 0;
            case 51 -> 58;
            case 52 -> 18;
            case 53 -> 40;
            case 54 -> 49;
            case 55 -> 34;
            case 56 -> 1;
            case 57 -> 7;
            case 58 -> 32;
            case 59 -> 52;
            case 60 -> 36;
            case 61 -> 43;
            case 62 -> 57;
            default -> 31;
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
        5i.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17439);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17440);
        objectArray[2] = Boolean.TYPE;
        5i.j[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17441);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17442);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17443);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17444);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17445);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17446);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17447);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17448);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17449);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17450);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17451);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17452);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17453);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17454);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17455);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17456);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17457);
        objectArray[19] = Integer.TYPE;
        5i.j[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17458);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17459);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17460);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17461);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17462);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17463);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17464);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17465);
        objectArray[27] = Void.TYPE;
        5i.j[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17466);
        objectArray[28] = Long.TYPE;
        5i.j[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17467);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17468);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17469);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17470);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17471);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17472);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17473);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17474);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17475);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17476);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17477);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17478);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17479);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17480);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17481);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17482);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17483);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17484);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17485);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17486);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17487);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17488);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17489);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17490);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17491);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17492);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17493);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17494);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17495);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17496);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17497);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17498);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17499);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17500);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17501);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17502);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17503);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17504);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17505);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17506);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17507);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17508);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17509);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17510);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17511);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17512);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17513);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17514);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17515);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17516);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17517);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17518);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17519);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17520);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17521);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17522);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17523);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17524);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17525);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17526);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17527);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17528);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17529);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17530);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17531);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17532);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17533);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17534);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17535);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17536);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17537);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17538);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17539);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17540);
        Object[] objectArray2 = objectArray;
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17541);
    }

    private static native Class f(long var0, long var2);

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = 5i.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5i.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5i.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 5i.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5i.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5i.c(clazz3, string2, clazz2)) != null) {
                    5i.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5i.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5i.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17542))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5i.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30415), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17543)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5i.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5i.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5i.e(l, l2);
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
                clazz3 = 5i.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5i.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5i.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5i.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17544))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5i.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30416), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5i.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5i.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17545))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5i.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5i.class, 30417), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17546)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17547));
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
            if (c == 'p' || c == 'T' || c == '\u00a4' || c == 'X') {
                field = 5i.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'p' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5i.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Z' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00aa' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17548)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17549)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17550)).append(exception.toString());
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17551)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17552)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5i.class, 17553)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5i.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5i.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

