/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.4;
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

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 9l {
    private final String 1;
    private int 9;
    private static final long a;
    private static final String b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;
    private static transient /* synthetic */ String AqCvvUlbjC = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    9l(String string, long l) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47948))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47949));
        this.1 = string;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        9l.b("\u00da", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47950)), (long)l);
    }

    boolean 6(Object[] objectArray) {
        Object object;
        block4: {
            block5: {
                long l = (Long)objectArray[0];
                long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47951))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47952));
                String string = 4.4();
                try {
                    try {
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l2;
                        9l.b("\u00da", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47953)), (long)l);
                        object = 9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47954)), (long)l);
                        if (string != null) break block4;
                        if (object >= 9l.b("\u00da", (Object)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47955)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47956)), (long)l)) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 9l.a(illegalStateException);
                    }
                    object = true;
                    break block4;
                }
                catch (IllegalStateException illegalStateException) {
                    throw 9l.a(illegalStateException);
                }
            }
            object = false;
        }
        return (boolean)object;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    boolean 4(Object[] var1_1) {
        block26: {
            block28: {
                block27: {
                    block24: {
                        block22: {
                            block23: {
                                var2_2 = (Long)var1_1[0];
                                var2_2 = 9l.a ^ var2_2;
                                var4_3 = 4.4();
                                try {
                                    try {
                                        v0 = this;
                                        if (var4_3 != null) break block22;
                                        if (9l.b("\u00f9", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47957)), (long)var2_2) < 9l.b("\u00da", (Object)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47958)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47959)), (long)var2_2)) break block23;
                                    }
                                    catch (IllegalStateException v1) {
                                        throw 9l.a(v1);
                                    }
                                    return false;
                                }
                                catch (IllegalStateException v2) {
                                    throw 9l.a(v2);
                                }
                            }
                            v0 = this;
                        }
                        var5_4 = 9l.b("\u00da", (Object)9l.b("\u00f9", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47960)), (long)var2_2), (int)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47961)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47962)), (long)var2_2);
                        try {
                            block25: {
                                try {
                                    try {
                                        try {
                                            v3 /* !! */  = var5_4;
                                            if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47963)) || var4_3 != null) break block24;
                                            if (v3 /* !! */  < 9l.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5633)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47964)) ^ var2_2))) break block25;
                                        }
                                        catch (IllegalStateException v4) {
                                            throw 9l.a(v4);
                                        }
                                        v3 /* !! */  = var5_4;
                                        if (var4_3 != null) break block26;
                                    }
                                    catch (IllegalStateException v5) {
                                        throw 9l.a(v5);
                                    }
                                    if (v3 /* !! */  > 9l.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5634)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47965)) ^ var2_2))) {
                                    }
                                    ** GOTO lbl69
                                }
                                catch (IllegalStateException v6) {
                                    throw 9l.a(v6);
                                }
                            }
                            v3 /* !! */  = var5_4;
                        }
                        catch (IllegalStateException v7) {
                            throw 9l.a(v7);
                        }
                    }
                    try {
                        try {
                            v8 = var4_3;
                            if (var2_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47966))) {
                                if (v8 != null) break block27;
                                if (v3 /* !! */  < 9l.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5635)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47967)) ^ var2_2))) break block28;
                            }
                            ** GOTO lbl64
                        }
                        catch (IllegalStateException v9) {
                            throw 9l.a(v9);
                        }
                        v3 /* !! */  = var5_4;
                    }
                    catch (IllegalStateException v10) {
                        throw 9l.a(v10);
                    }
                }
                try {
                    try {
                        v8 = var4_3;
lbl64:
                        // 2 sources

                        if (v8 != null) break block26;
                        if (v3 /* !! */  > 9l.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5636)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47968)) ^ var2_2))) break block28;
                    }
                    catch (IllegalStateException v11) {
                        throw 9l.a(v11);
                    }
lbl69:
                    // 2 sources

                    v3 /* !! */  = (CallSite)true;
                    break block26;
                }
                catch (IllegalStateException v12) {
                    throw 9l.a(v12);
                }
            }
            v3 /* !! */  = (CallSite)false;
        }
        return (boolean)v3 /* !! */ ;
    }

    char 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47969))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47970));
        CallSite callSite = 9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47971)), (long)l);
        9l l3 = this;
        CallSite callSite2 = 9l.b("\u00f9", (Object)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47972)), (long)l);
        9l.b("\u00dd", (Object)l3, (int)(callSite2 + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47973)), (long)l);
        CallSite callSite3 = 9l.b("\u00da", (Object)callSite, (int)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47974)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        9l.b("\u00da", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47975)), (long)l);
        return (char)callSite3;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    double 7(Object[] var1_1) {
        block79: {
            block80: {
                block83: {
                    block84: {
                        block81: {
                            block75: {
                                block71: {
                                    block72: {
                                        block73: {
                                            var2_2 = (Long)var1_1[0];
                                            var4_3 = ((var2_2 = 9l.a ^ var2_2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47976))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47977));
                                            v0 = new Object[1];
                                            v0[0] = var4_3;
                                            9l.b("\u00da", (Object)this, (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47978)), (long)var2_2);
                                            var7_4 = 9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47979)), (long)var2_2);
                                            var8_5 = 9l.b("\u00da", (Object)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47980)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47981)), (long)var2_2);
                                            var6_6 = 4.4();
                                            try {
                                                block74: {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        v1 /* !! */  = 9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47982)), (long)var2_2);
                                                                        if (var6_6 != null) break block71;
                                                                        if (v1 /* !! */  >= var8_5) break block72;
                                                                    }
                                                                    catch (IllegalStateException v2) {
                                                                        throw 9l.a(v2);
                                                                    }
                                                                    v3 = this;
                                                                    if (var6_6 != null) break block73;
                                                                }
                                                                catch (IllegalStateException v4) {
                                                                    throw 9l.a(v4);
                                                                }
                                                                if (9l.b("\u00da", (Object)9l.b("\u00f9", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47983)), (long)var2_2), (int)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47984)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47985)), (long)var2_2) == 9l.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5637)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47986)) ^ var2_2))) break block74;
                                                            }
                                                            catch (IllegalStateException v5) {
                                                                throw 9l.a(v5);
                                                            }
                                                            v1 /* !! */  = 9l.b("\u00da", (Object)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47987)), (long)var2_2), (int)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47988)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47989)), (long)var2_2);
                                                            if (var6_6 != null) break block71;
                                                        }
                                                        catch (IllegalStateException v6) {
                                                            throw 9l.a(v6);
                                                        }
                                                        if (v1 /* !! */  != 9l.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5638)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47990)) ^ var2_2))) break block72;
                                                    }
                                                    catch (IllegalStateException v7) {
                                                        throw 9l.a(v7);
                                                    }
                                                }
                                                v3 = this;
                                            }
                                            catch (IllegalStateException v8) {
                                                throw 9l.a(v8);
                                            }
                                        }
                                        9l.b("\u00dd", (Object)v3, (int)(9l.b("\u00f9", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47991)), (long)var2_2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47992)), (long)var2_2);
                                    }
                                    v1 /* !! */  = (CallSite)false;
                                }
                                var9_7 /* !! */  = v1 /* !! */ ;
                                block60: while (true) lbl-1000:
                                // 3 sources

                                {
                                    v9 = this;
                                    block61: while (9l.b("\u00f9", (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47993)), (long)var2_2) < var8_5) {
                                        v10 = this;
                                        do {
                                            block78: {
                                                block76: {
                                                    block77: {
                                                        var10_8 = 9l.b("\u00da", (Object)9l.b("\u00f9", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47994)), (long)var2_2), (int)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47995)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47996)), (long)var2_2);
                                                        try {
                                                            try {
                                                                try {
                                                                    v11 = var10_8;
                                                                    v12 = var6_6;
                                                                    if (var2_2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47997))) {
                                                                        if (v12 != null) break block75;
                                                                        v12 = var6_6;
                                                                    }
                                                                    if (var2_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47998))) {
                                                                        if (v12 != null) break block76;
                                                                    }
                                                                    ** GOTO lbl91
                                                                }
                                                                catch (IllegalStateException v13) {
                                                                    throw 9l.a(v13);
                                                                }
                                                                if (9l.b("\u00df", (char)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 47999)), (long)var2_2) == false) break block77;
                                                            }
                                                            catch (IllegalStateException v14) {
                                                                throw 9l.a(v14);
                                                            }
                                                            v9 = this;
                                                            if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48000))) continue block61;
                                                            9l.b("\u00dd", (Object)v9, (int)(9l.b("\u00f9", (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48001)), (long)var2_2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48002)), (long)var2_2);
                                                            if (var6_6 == null) ** GOTO lbl-1000
                                                        }
                                                        catch (IllegalStateException v15) {
                                                            throw 9l.a(v15);
                                                        }
                                                    }
                                                    v11 = var10_8;
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            v12 = var6_6;
lbl91:
                                                            // 2 sources

                                                            if (v12 != null) break block75;
                                                            if (v11 != 9l.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5639)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48003)) ^ var2_2))) break block78;
                                                        }
                                                        catch (IllegalStateException v16) {
                                                            throw 9l.a(v16);
                                                        }
                                                        v11 = var9_7 /* !! */ ;
                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48004)) < var2_2 || var6_6 != null) break block75;
                                                    }
                                                    catch (IllegalStateException v17) {
                                                        throw 9l.a(v17);
                                                    }
                                                    if (v11 != false) break block78;
                                                }
                                                catch (IllegalStateException v18) {
                                                    throw 9l.a(v18);
                                                }
                                                var9_7 /* !! */  = (CallSite)true;
                                                v19 = this;
                                                9l.b("\u00dd", (Object)v19, (int)(9l.b("\u00f9", (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48005)), (long)var2_2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48006)), (long)var2_2);
                                                if (var6_6 == null) continue block60;
                                            }
                                            v10 = this;
                                        } while (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48007)));
                                    }
                                    break;
                                }
                                v11 = 9l.b("\u00f9", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48008)), (long)var2_2);
                            }
                            try {
                                try {
                                    block82: {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (var6_6 != null) break block79;
                                                            if (v11 >= var8_5) break block80;
                                                        }
                                                        catch (IllegalStateException v20) {
                                                            throw 9l.a(v20);
                                                        }
                                                        v21 = 9l.b("\u00da", (Object)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48009)), (long)var2_2), (int)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48010)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48011)), (long)var2_2);
                                                        if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48012)) || var6_6 != null) break block81;
                                                    }
                                                    catch (IllegalStateException v22) {
                                                        throw 9l.a(v22);
                                                    }
                                                    if (v21 == 9l.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5640)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48013)) ^ var2_2))) break block82;
                                                }
                                                catch (IllegalStateException v23) {
                                                    throw 9l.a(v23);
                                                }
                                                v11 = 9l.b("\u00da", (Object)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48014)), (long)var2_2), (int)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48015)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48016)), (long)var2_2);
                                                if (var6_6 != null) break block79;
                                            }
                                            catch (IllegalStateException v24) {
                                                throw 9l.a(v24);
                                            }
                                            if (v11 != 9l.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5641)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48017)) ^ var2_2))) break block80;
                                        }
                                        catch (IllegalStateException v25) {
                                            throw 9l.a(v25);
                                        }
                                    }
                                    v26 = this;
                                    if (var6_6 == null) {
                                    }
                                    ** GOTO lbl192
                                }
                                catch (IllegalStateException v27) {
                                    throw 9l.a(v27);
                                }
                                9l.b("\u00dd", (Object)v26, (int)(9l.b("\u00f9", (Object)v26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48018)), (long)var2_2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48019)), (long)var2_2);
                                v21 = 9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48020)), (long)var2_2);
                            }
                            catch (IllegalStateException v28) {
                                throw 9l.a(v28);
                            }
                        }
                        try {
                            block85: {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (v21 >= var8_5) break block83;
                                                v29 = this;
                                                if (var6_6 != null) break block84;
                                            }
                                            catch (IllegalStateException v30) {
                                                throw 9l.a(v30);
                                            }
                                            if (9l.b("\u00da", (Object)9l.b("\u00f9", (Object)v29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48021)), (long)var2_2), (int)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48022)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48023)), (long)var2_2) == 9l.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5642)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48024)) ^ var2_2))) break block85;
                                        }
                                        catch (IllegalStateException v31) {
                                            throw 9l.a(v31);
                                        }
                                        v32 = 9l.b("\u00da", (Object)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48025)), (long)var2_2), (int)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48026)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48027)), (long)var2_2);
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48028)) >= var2_2 && var6_6 == null) {
                                        }
                                        ** GOTO lbl194
                                    }
                                    catch (IllegalStateException v33) {
                                        throw 9l.a(v33);
                                    }
                                    if (v32 != 9l.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5643)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48029)) ^ var2_2))) break block83;
                                }
                                catch (IllegalStateException v34) {
                                    throw 9l.a(v34);
                                }
                            }
                            v29 = this;
                        }
                        catch (IllegalStateException v35) {
                            throw 9l.a(v35);
                        }
                    }
                    9l.b("\u00dd", (Object)v29, (int)(9l.b("\u00f9", (Object)v29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48030)), (long)var2_2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48031)), (long)var2_2);
                }
                while (true) {
                    v26 = this;
lbl192:
                    // 2 sources

                    v32 = 9l.b("\u00f9", (Object)v26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48032)), (long)var2_2);
lbl194:
                    // 3 sources

                    try {
                        try {
                            try {
                                if (v32 >= var8_5) break block80;
                                v11 = 9l.b("\u00da", (Object)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48033)), (long)var2_2), (int)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48034)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48035)), (long)var2_2);
                                if (var6_6 != null) break block79;
                            }
                            catch (IllegalStateException v36) {
                                throw 9l.a(v36);
                            }
                            if (var6_6 != null) break block79;
                        }
                        catch (IllegalStateException v37) {
                            throw 9l.a(v37);
                        }
                        if (9l.b("\u00df", (char)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48036)), (long)var2_2) == false) break block80;
                    }
                    catch (IllegalStateException v38) {
                        throw 9l.a(v38);
                    }
                    v39 = this;
                    9l.b("\u00dd", (Object)v39, (int)(9l.b("\u00f9", (Object)v39, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48037)), (long)var2_2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48038)), (long)var2_2);
                    if (var6_6 == null) continue;
                    break;
                }
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48039)) >= var2_2) {
                    // empty if block
                }
                break block80;
                catch (IllegalStateException v40) {
                    throw 9l.a(v40);
                }
            }
            v11 = var7_4;
        }
        try {
            if (v11 == 9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48040)), (long)var2_2)) {
                throw new IllegalStateException((String)9l.b("\u00da", (Object)9l.b("\u00da", (Object)9l.b("\u00da", (Object)new StringBuilder(), (Object)9l.b, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48041)), (long)var2_2), (int)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48042)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48043)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48044)), (long)var2_2));
            }
        }
        catch (IllegalStateException v41) {
            throw 9l.a(v41);
        }
        var10_9 = 9l.b("\u00df", (Object)9l.b("\u00da", (Object)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48045)), (long)var2_2), (int)var7_4, (int)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48046)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48047)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48048)), (long)var2_2);
        try {
            v42 = new Object[1];
            v42[0] = var4_3;
            9l.b("\u00da", (Object)this, (Object)v42, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48049)), (long)var2_2);
            v43 = var10_9;
            if (var2_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48050)) && 0Z.5() == null) {
                4.4( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29762));
            }
        }
        catch (IllegalStateException v44) {
            throw 9l.a(v44);
        }
        return (double)v43;
    }

    /*
     * Unable to fully structure code
     */
    private void 6(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var2_2 = 9l.a ^ var2_2;
        var4_3 = 4.4();
        var5_4 = 9l.b("\u00da", (Object)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48051)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48052)), (long)var2_2);
        while (9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48053)), (long)var2_2) < var5_4) {
            block23: {
                block24: {
                    block27: {
                        block26: {
                            block25: {
                                var6_5 = 9l.b("\u00da", (Object)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48054)), (long)var2_2), (int)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48055)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48056)), (long)var2_2);
                                try {
                                    try {
                                        try {
                                            try {
                                                v0 = var4_3;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48057)) < var2_2) break block23;
                                                if (v0 != null) break block24;
                                                if (var6_5 != 9l.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5644)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48058)) ^ var2_2))) {
                                                }
                                                ** GOTO lbl66
                                            }
                                            catch (IllegalStateException v1) {
                                                throw 9l.a(v1);
                                            }
                                            v2 = var6_5;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48059)) <= var2_2 || var4_3 != null) break block25;
                                        }
                                        catch (IllegalStateException v3) {
                                            throw 9l.a(v3);
                                        }
                                        if (v2 != 9l.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5645)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48060)) ^ var2_2))) {
                                        }
                                        ** GOTO lbl66
                                    }
                                    catch (IllegalStateException v4) {
                                        throw 9l.a(v4);
                                    }
                                    v2 = var6_5;
                                }
                                catch (IllegalStateException v5) {
                                    throw 9l.a(v5);
                                }
                            }
                            try {
                                try {
                                    v6 = var4_3;
                                    if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48061))) ** GOTO lbl53
                                    if (v6 != null) break block26;
                                    if (v2 != 9l.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5646)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48062)) ^ var2_2))) {
                                    }
                                    ** GOTO lbl66
                                }
                                catch (IllegalStateException v7) {
                                    throw 9l.a(v7);
                                }
                                v2 = var6_5;
                            }
                            catch (IllegalStateException v8) {
                                throw 9l.a(v8);
                            }
                        }
                        try {
                            try {
                                v6 = var4_3;
lbl53:
                                // 2 sources

                                if (v6 != null) break block27;
                                if (v2 != 9l.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5647)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48063)) ^ var2_2))) {
                                }
                                ** GOTO lbl66
                            }
                            catch (IllegalStateException v9) {
                                throw 9l.a(v9);
                            }
                            v2 = var6_5;
                        }
                        catch (IllegalStateException v10) {
                            throw 9l.a(v10);
                        }
                    }
                    try {
                        if (v2 != 9l.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5648)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48064)) ^ var2_2))) break;
lbl66:
                        // 5 sources

                        v11 = this;
                        9l.b("\u00dd", (Object)v11, (int)(9l.b("\u00f9", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48065)), (long)var2_2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48066)), (long)var2_2);
                    }
                    catch (IllegalStateException v12) {
                        throw 9l.a(v12);
                    }
                }
                v0 = var4_3;
            }
            if (v0 == null) continue;
        }
    }

    /*
     * Unable to fully structure code
     */
    private void 2(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var2_2 = 9l.a ^ var2_2;
        var4_3 = 4.4();
        var5_4 = 9l.b("\u00da", (Object)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48067)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48068)), (long)var2_2);
        while (9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48069)), (long)var2_2) < var5_4) {
            block6: {
                try {
                    try {
                        v0 = this;
                        if (var4_3 != null) break block6;
                        if (9l.b("\u00df", (char)9l.b("\u00da", (Object)9l.b("\u00f9", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48070)), (long)var2_2), (int)9l.b("\u00f9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48071)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48072)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48073)), (long)var2_2) == false) break;
                    }
                    catch (IllegalStateException v1) {
                        throw 9l.a(v1);
                    }
                    v0 = this;
                }
                catch (IllegalStateException v2) {
                    throw 9l.a(v2);
                }
            }
            9l.b("\u00dd", (Object)v0, (int)(9l.b("\u00f9", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48074)), (long)var2_2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48075)), (long)var2_2);
lbl21:
            // 2 sources

            ** while (var4_3 != null)
lbl22:
            // 1 sources

        }
lbl23:
        // 3 sources

        if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48076))) ** GOTO lbl21
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                block12: {
                    9l.a = dev.krypton.d.a(-954198340981222148L, 8765026875910484860L, MethodHandles.lookup().lookupClass()).a(146929093127638L);
                    9l.f = new Object[26];
                    9l.g = new String[26];
                    9l.a();
                    var11 = 9l.a ^ 4551714158798L;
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
lbl16:
                    // 1 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var15_3 = var13_1.doFinal("j&B\u00e0\u00ab>\u00e7g\u0000}\u0013\u00fc\u0015M\u000e\u001a\u00dbB\u00f5\u0081\u00b0\u00b9qU\u0080!\u00dd[\u0090Sgd\u00a4\u00d5\u00d3\u0005*^\u009a(".getBytes("ISO-8859-1"));
                ** while (true)
                9l.b = 9l.a(var15_3).intern();
                9l.e = new HashMap<K, V>(13);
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
                var6_6 = new long[16];
                var3_7 = 0;
                var4_8 = "\u00b2\u00a5\u00e3*\u00db&#\u00ad\u00f6\u00f5\u00b6V\u00db\u009aC\u00fd\u00e3JA~Z\u001c{\u00d9\u00f9\u00f7\u00f9\u0000>\u00c2Wb\u00c6\u00e9\u00d7\u00cf\u0014\u001c\u0082;\u00b0R\u00df\u00dd\u00af\u00c2W\u00d5\u0011\u0098\u000ee\u00be\u00cfU\u0005\u008cz\u008a\u0005qfm}ZB\u00f0\u00d2?\u00ed\u00bf'\u000e\u0084Z\u009fw\"\"\u0017=\u00a2\u00ff/\u00ba;\u00e7\u00859\u00fc\u00dd1L(bF\u00bc\u00185\u00f8b\u0090\u00ce\u00b5\u009du\u0091\u001f\u00bb\u00e8\u00c8N";
                var5_9 = "\u00b2\u00a5\u00e3*\u00db&#\u00ad\u00f6\u00f5\u00b6V\u00db\u009aC\u00fd\u00e3JA~Z\u001c{\u00d9\u00f9\u00f7\u00f9\u0000>\u00c2Wb\u00c6\u00e9\u00d7\u00cf\u0014\u001c\u0082;\u00b0R\u00df\u00dd\u00af\u00c2W\u00d5\u0011\u0098\u000ee\u00be\u00cfU\u0005\u008cz\u008a\u0005qfm}ZB\u00f0\u00d2?\u00ed\u00bf'\u000e\u0084Z\u009fw\"\"\u0017=\u00a2\u00ff/\u00ba;\u00e7\u00859\u00fc\u00dd1L(bF\u00bc\u00185\u00f8b\u0090\u00ce\u00b5\u009du\u0091\u001f\u00bb\u00e8\u00c8N".length();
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
lbl47:
                // 1 sources

                while (true) {
                    v6[v7] = v10;
                    if (var2_10 < var5_9) ** continue;
                    var4_8 = "z\u0095l\u00f0\u00c5FF=\u00b0\u00f7\u00e4\u00b8\u00d8\u0090`\u0004";
                    var5_9 = "z\u0095l\u00f0\u00c5FF=\u00b0\u00f7\u00e4\u00b8\u00d8\u0090`\u0004".length();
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
lbl60:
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
lbl73:
                // 1 sources

                ** continue;
            }
        }
        9l.c = var6_6;
        9l.d = new Integer[16];
    }

    private static IllegalStateException a(IllegalStateException illegalStateException) {
        return illegalStateException;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5649)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48077))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5650));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29763)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29764)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29765), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5651))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5652))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5653))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9l.class, 5654));
            9l.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 9l.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29766)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29767)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29768)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 59;
            case 1 -> 4;
            case 2 -> 1;
            case 3 -> 33;
            case 4 -> 31;
            case 5 -> 35;
            case 6 -> 29;
            case 7 -> 6;
            case 8 -> 10;
            case 9 -> 2;
            case 10 -> 11;
            case 11 -> 43;
            case 12 -> 28;
            case 13 -> 34;
            case 14 -> 15;
            case 15 -> 3;
            case 16 -> 51;
            case 17 -> 16;
            case 18 -> 44;
            case 19 -> 54;
            case 20 -> 37;
            case 21 -> 58;
            case 22 -> 13;
            case 23 -> 30;
            case 24 -> 26;
            case 25 -> 27;
            case 26 -> 9;
            case 27 -> 22;
            case 28 -> 7;
            case 29 -> 42;
            case 30 -> 63;
            case 31 -> 39;
            case 32 -> 57;
            case 33 -> 41;
            case 34 -> 24;
            case 35 -> 50;
            case 36 -> 8;
            case 37 -> 53;
            case 38 -> 19;
            case 39 -> 38;
            case 40 -> 20;
            case 41 -> 18;
            case 42 -> 52;
            case 43 -> 62;
            case 44 -> 0;
            case 45 -> 25;
            case 46 -> 32;
            case 47 -> 60;
            case 48 -> 17;
            case 49 -> 56;
            case 50 -> 48;
            case 51 -> 36;
            case 52 -> 45;
            case 53 -> 47;
            case 54 -> 49;
            case 55 -> 61;
            case 56 -> 55;
            case 57 -> 5;
            case 58 -> 12;
            case 59 -> 23;
            case 60 -> 46;
            case 61 -> 14;
            case 62 -> 40;
            default -> 21;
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
        9l.g[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = f;
        f[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29769);
        objectArray[1] = Integer.TYPE;
        9l.g[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29770);
        objectArray[2] = Character.TYPE;
        9l.g[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29771);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29772);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29773);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29774);
        objectArray[6] = Void.TYPE;
        9l.g[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29775);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29776);
        objectArray[8] = Boolean.TYPE;
        9l.g[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29777);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29778);
        objectArray[10] = Double.TYPE;
        9l.g[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29779);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29780);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29781);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29782);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29783);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29784);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29785);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29786);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29787);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29788);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29789);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29790);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29791);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29792);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29793);
        Object[] objectArray2 = objectArray;
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29794);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 9l.a(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                9l.f[n] = clazz = Class.forName(g[n]);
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

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = 9l.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 9l.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 9l.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = 9l.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 9l.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 9l.a(clazz3, string2, clazz2)) != null) {
                    9l.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 9l.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        9l.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29795))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 9l.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48078), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29796)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 9l.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 9l.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 9l.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = 9l.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 9l.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 9l.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        9l.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29797))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 9l.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48079), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 9l.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        9l.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29798))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 9l.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9l.class, 48080), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29799)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29800));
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
            if (c == '\u00f9' || c == '\u00dd' || c == 'm' || c == 'v') {
                field = 9l.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'm' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 9l.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00df' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29801)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29802)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29803)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 9l.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29804)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29805)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9l.class, 29806)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(9l.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(9l.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

