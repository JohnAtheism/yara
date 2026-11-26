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
import net.minecraft.class_1844;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5A
extends 5u {
    private 4e 8;
    private 4X 2;
    private 4X 4;
    private int 85;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String HsOgpEAVwv = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5A(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22362))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22363));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    /*
     * Unable to fully structure code
     */
    @3T
    public void 7(4a var1_1) {
        block80: {
            block81: {
                block79: {
                    block78: {
                        block75: {
                            block77: {
                                block76: {
                                    block73: {
                                        block74: {
                                            block71: {
                                                block72: {
                                                    block69: {
                                                        block70: {
                                                            block68: {
                                                                block67: {
                                                                    block65: {
                                                                        block66: {
                                                                            block64: {
                                                                                block63: {
                                                                                    v0 = var2_2 = 5A.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22364));
                                                                                    var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22365))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22366));
                                                                                    var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22367))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22368));
                                                                                    var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22369))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22370));
                                                                                    var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22371))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22372));
                                                                                    var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22373))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22374));
                                                                                    var14_8 = 9J.5();
                                                                                    try {
                                                                                        try {
                                                                                            v1 = this;
                                                                                            if (var14_8 == null) break block63;
                                                                                            if (5A.c("\u00fa", (Object)5A.c("\u00fa", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22375)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22376)), (long)var2_2) != null) {
                                                                                            }
                                                                                            ** GOTO lbl43
                                                                                        }
                                                                                        catch (2Q v2) {
                                                                                            throw 5A.a(v2);
                                                                                        }
                                                                                        v1 = this;
                                                                                    }
                                                                                    catch (2Q v3) {
                                                                                        throw 5A.a(v3);
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        if (var14_8 == null) break block64;
                                                                                        if (5A.c("\u00fa", (Object)5A.c("\u00fa", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22377)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22378)), (long)var2_2) != null) {
                                                                                        }
                                                                                        ** GOTO lbl43
                                                                                    }
                                                                                    catch (2Q v4) {
                                                                                        throw 5A.a(v4);
                                                                                    }
                                                                                    v1 = this;
                                                                                }
                                                                                catch (2Q v5) {
                                                                                    throw 5A.a(v5);
                                                                                }
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    if (var14_8 == null) break block65;
                                                                                    if (5A.c("\u00fa", (Object)5A.c("\u00fa", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22379)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22380)), (long)var2_2) == null) break block66;
                                                                                }
                                                                                catch (2Q v6) {
                                                                                    throw 5A.a(v6);
                                                                                }
lbl43:
                                                                                // 3 sources

                                                                                return;
                                                                            }
                                                                            catch (2Q v7) {
                                                                                throw 5A.a(v7);
                                                                            }
                                                                        }
                                                                        v1 = this;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            if (var14_8 == null) break block67;
                                                                            if (5A.c("\u00df", (Object)5A.c("\u00fa", (Object)5A.c("\u00fa", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22381)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22382)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22383)), (long)var2_2) != false) {
                                                                            }
                                                                            ** GOTO lbl84
                                                                        }
                                                                        catch (2Q v8) {
                                                                            throw 5A.a(v8);
                                                                        }
                                                                        v1 = this;
                                                                    }
                                                                    catch (2Q v9) {
                                                                        throw 5A.a(v9);
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            v10 = 5A.c("\u00fa", (Object)5A.c("\u00fa", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22384)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22385)), (long)var2_2);
                                                                            if (var14_8 == null) break block68;
                                                                            if (5A.c("\u00df", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22386)), (long)var2_2) == false) {
                                                                            }
                                                                            ** GOTO lbl84
                                                                        }
                                                                        catch (2Q v11) {
                                                                            throw 5A.a(v11);
                                                                        }
                                                                        v12 = this;
                                                                        if (var14_8 == null) break block69;
                                                                    }
                                                                    catch (2Q v13) {
                                                                        throw 5A.a(v13);
                                                                    }
                                                                    v10 = 5A.c("\u00fa", (Object)5A.c("\u00fa", (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22387)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22388)), (long)var2_2);
                                                                }
                                                                catch (2Q v14) {
                                                                    throw 5A.a(v14);
                                                                }
                                                            }
                                                            try {
                                                                if (5A.c("\u00df", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22389)), (long)var2_2) == false) break block70;
lbl84:
                                                                // 3 sources

                                                                return;
                                                            }
                                                            catch (2Q v15) {
                                                                throw 5A.a(v15);
                                                            }
                                                        }
                                                        v12 = this;
                                                    }
                                                    try {
                                                        try {
                                                            if (var14_8 == null) break block71;
                                                            v16 = new Object[1];
                                                            v16[0] = var10_6;
                                                            if (!(5A.c("\u00df", (Object)5A.c("\u00fa", (Object)5A.c("\u00fa", (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22390)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22391)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22392)), (long)var2_2) > 5A.c("\u00df", (Object)5A.c("\u00fa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22393)), (long)var2_2), (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22394)), (long)var2_2))) break block72;
                                                        }
                                                        catch (2Q v17) {
                                                            throw 5A.a(v17);
                                                        }
                                                        return;
                                                    }
                                                    catch (2Q v18) {
                                                        throw 5A.a(v18);
                                                    }
                                                }
                                                v12 = this;
                                            }
                                            try {
                                                try {
                                                    if (var14_8 == null) break block73;
                                                    if (5A.c("\u00fa", (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22395)), (long)var2_2) <= 0) break block74;
                                                }
                                                catch (2Q v19) {
                                                    throw 5A.a(v19);
                                                }
                                                v20 = this;
                                                5A.c("\u00c5", (Object)v20, (int)(5A.c("\u00fa", (Object)v20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22396)), (long)var2_2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22397)), (long)var2_2);
                                                return;
                                            }
                                            catch (2Q v21) {
                                                throw 5A.a(v21);
                                            }
                                        }
                                        v12 = this;
                                    }
                                    var16_10 = var15_9 = 5A.c("\u00df", (Object)5A.c("\u00df", (Object)5A.c("\u00fa", (Object)5A.c("\u00fa", (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22398)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22399)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22400)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22401)), (long)var2_2);
                                    try {
                                        try {
                                            v22 = this;
                                            if (var14_8 == null) break block75;
                                            v23 = new Object[2];
                                            v23[1] = 5A.c("F", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22403)), (long)var2_2);
                                            v23[0] = var4_3;
                                            if (5A.c("\u00df", (Object)5A.c("\u00fa", (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22402)), (long)var2_2), (Object)v23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22404)), (long)var2_2) != false) {
                                            }
                                            ** GOTO lbl172
                                        }
                                        catch (2Q v24) {
                                            throw 5A.a(v24);
                                        }
                                        v25 = new Object[1];
                                        v25[0] = var6_4;
                                        v26 = 5A.c("\u00df", (Object)this, (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22405)), (long)var2_2);
                                        if (var14_8 == null) break block76;
                                    }
                                    catch (2Q v27) {
                                        throw 5A.a(v27);
                                    }
                                    var16_10 = v26;
                                    try {
                                        if (var16_10 == -1) {
                                            return;
                                        }
                                    }
                                    catch (2Q v28) {
                                        throw 5A.a(v28);
                                    }
                                    v26 = var16_10;
                                }
                                try {
                                    try {
                                        if (var14_8 == null) break block77;
                                        if (v26 == var15_9) break block78;
                                    }
                                    catch (2Q v29) {
                                        throw 5A.a(v29);
                                    }
                                    v26 = var16_10;
                                }
                                catch (2Q v30) {
                                    throw 5A.a(v30);
                                }
                            }
                            try {
                                v31 = new Object[2];
                                v31[1] = (int)v26;
                                v31[0] = var8_5;
                                5A.c("\u00d2", (Object)v31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22406)), (long)var2_2);
                                if (var14_8 != null) break block78;
lbl172:
                                // 2 sources

                                v22 = this;
                            }
                            catch (2Q v32) {
                                throw 5A.a(v32);
                            }
                        }
                        try {
                            try {
                                if (var14_8 == null) break block79;
                                v33 = new Object[2];
                                v33[1] = var12_7;
                                v33[0] = 5A.c("\u00df", (Object)5A.c("\u00fa", (Object)5A.c("\u00fa", (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22407)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22408)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22409)), (long)var2_2);
                                if (5A.c("\u00d2", (Object)v33, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22410)), (long)var2_2) != false) break block78;
                            }
                            catch (2Q v34) {
                                throw 5A.a(v34);
                            }
                            return;
                        }
                        catch (2Q v35) {
                            throw 5A.a(v35);
                        }
                    }
                    v22 = this;
                }
                var17_11 = 5A.c("\u00df", (Object)5A.c("\u00fa", (Object)5A.c("\u00fa", (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22411)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22412)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22413)), (long)var2_2);
                v36 = new Object[1];
                v36[0] = var10_6;
                5A.c("\u00df", (Object)5A.c("\u00fa", (Object)5A.c("\u00fa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22414)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22415)), (long)var2_2), (float)5A.c("\u00df", (Object)5A.c("\u00fa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22416)), (long)var2_2), (Object)v36, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22417)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22418)), (long)var2_2);
                var18_12 = 5A.c("\u00df", (Object)5A.c("\u00fa", (Object)5A.c("\u00fa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22419)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22420)), (long)var2_2), (Object)5A.c("\u00fa", (Object)5A.c("\u00fa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22421)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22422)), (long)var2_2), (Object)5A.c("F", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22423)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22424)), (long)var2_2);
                try {
                    try {
                        5A.c("\u00df", (Object)5A.c("\u00fa", (Object)5A.c("\u00fa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22425)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22426)), (long)var2_2), (float)var17_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22427)), (long)var2_2);
                        v37 = var16_10;
                        if (var14_8 == null) break block80;
                        if (v37 == var15_9) break block81;
                    }
                    catch (2Q v38) {
                        throw 5A.a(v38);
                    }
                    v39 = new Object[2];
                    v39[1] = (int)var15_9;
                    v39[0] = var8_5;
                    5A.c("\u00d2", (Object)v39, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22428)), (long)var2_2);
                }
                catch (2Q v40) {
                    throw 5A.a(v40);
                }
            }
            v37 = 5A.c("\u00df", (Object)var18_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22429)), (long)var2_2);
        }
        try {
            if (v37 != false) {
                5A.c("\u00df", (Object)5A.c("\u00fa", (Object)5A.c("\u00fa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22430)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22431)), (long)var2_2), (Object)5A.c("F", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22432)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22433)), (long)var2_2);
                5A.c("\u00c5", (Object)this, (int)5A.a("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5A.class, 2486)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22434)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22435)), (long)var2_2);
            }
        }
        catch (2Q v41) {
            throw 5A.a(v41);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private int 2(Object[] var1_1) {
        block7: {
            var2_2 = (Long)var1_1[0];
            v0 = var2_2 = 5A.b ^ var2_2;
            var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22436))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22437));
            var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22438))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22439));
            v1 = new Object[2];
            v1[1] = var4_3;
            v1[0] = 0L;
            var9_5 = (int)5A.c("\u00df", (Object)this, (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22440)), (long)var2_2);
            var10_6 = 0;
            var8_7 = 9J.5();
            while (var10_6 < var9_5) {
                block9: {
                    block8: {
                        try {
                            try {
                                v2 = new Object[2];
                                v2[1] = var6_4;
                                v2[0] = 5A.c("\u00df", (Object)5A.c("\u00df", (Object)5A.c("\u00fa", (Object)5A.c("\u00fa", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22441)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22442)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22443)), (long)var2_2), (int)var10_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22444)), (long)var2_2);
                                v3 /* !! */  = (int)5A.c("\u00d2", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22445)), (long)var2_2);
                                v4 = var8_7;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22446)) >= var2_2) {
                                    if (v4 == null) break block7;
                                    v4 = var8_7;
                                }
                                if (v4 == null) break block8;
                            }
                            catch (2Q v5) {
                                throw 5A.a(v5);
                            }
                            if (v3 /* !! */  == 0) break block9;
                        }
                        catch (2Q v6) {
                            throw 5A.a(v6);
                        }
                        v7 = var10_6;
                    }
                    return v7;
                }
                ++var10_6;
lbl40:
                // 2 sources

                ** while (var8_7 == null)
lbl41:
                // 1 sources

            }
lbl42:
            // 2 sources

            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22447)) < var2_2) ** GOTO lbl40
            v3 /* !! */  = -1;
        }
        return v3 /* !! */ ;
    }

    static boolean 6(Object[] objectArray) {
        Object object;
        block17: {
            block16: {
                block18: {
                    class_1844 class_18442;
                    class_1844 class_18443;
                    0Z[] zArray;
                    long l;
                    block15: {
                        Object object2;
                        block12: {
                            class_1799 class_17992;
                            long l2;
                            block13: {
                                class_1799 class_17993;
                                block14: {
                                    l = (Long)objectArray[1];
                                    class_17993 = (class_1799)objectArray[0];
                                    l = b ^ l;
                                    zArray = 9J.5();
                                    try {
                                        try {
                                            object2 = class_17993;
                                            if (zArray == null) break block12;
                                            l2 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22448);
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22449)) < l) break block13;
                                            if (5A.c("\u00df", (Object)object2, (Object)5A.c("F", (long)l2, (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22450)), (long)l) != false) break block14;
                                        }
                                        catch (2Q q) {
                                            throw 5A.a(q);
                                        }
                                        return false;
                                    }
                                    catch (2Q q) {
                                        throw 5A.a(q);
                                    }
                                }
                                class_17992 = class_17993;
                                l2 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22451);
                            }
                            object2 = 5A.c("\u00df", (Object)class_17992, (Object)5A.c("F", (long)l2, (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22452)), (long)l);
                        }
                        class_18443 = (class_1844)object2;
                        try {
                            class_18442 = class_18443;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22453)) <= l || zArray == null) break block15;
                            if (class_18442 == null) break block16;
                        }
                        catch (2Q q) {
                            throw 5A.a(q);
                        }
                        class_18442 = class_18443;
                    }
                    try {
                        try {
                            try {
                                object = 5A.c("\u00df", (Object)class_18442, (Object)5A.c("F", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22454)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22455)), (long)l);
                                if (zArray == null) break block17;
                                if (object) break block18;
                            }
                            catch (2Q q) {
                                throw 5A.a(q);
                            }
                            object = 5A.c("\u00df", (Object)class_18443, (Object)5A.c("F", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22456)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22457)), (long)l);
                            if (zArray == null) break block17;
                        }
                        catch (2Q q) {
                            throw 5A.a(q);
                        }
                        if (!object) break block16;
                    }
                    catch (2Q q) {
                        throw 5A.a(q);
                    }
                }
                object = true;
                break block17;
            }
            object = false;
        }
        return object;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(5A.class, 207);
                5A.b = dev.krypton.d.a(2459478232555167629L, 1081676575667642964L, MethodHandles.lookup().lookupClass()).a(194405008272179L);
                5A.i = new Object[76];
                5A.j = new String[76];
                5A.b();
                5A.e = new HashMap<K, V>(13);
                var0 = 5A.b ^ 77868935082813L;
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
                var8_3 = new long[6];
                var5_4 = 0;
                var6_5 = "\u00b3\u00d3\"\u00e4\u0019\\\u000b\u0096\"\u008a\u00a7\u00e3\u00e7\u00a7\u008eP\u00f1\u00c7\u00fd\u00e9\u00d5\u0085\u00c7\\\u00d6\u00d8\u00dec\u0003Z\u0000u";
                var7_6 = "\u00b3\u00d3\"\u00e4\u0019\\\u000b\u0096\"\u008a\u00a7\u00e3\u00e7\u00a7\u008eP\u00f1\u00c7\u00fd\u00e9\u00d5\u0085\u00c7\\\u00d6\u00d8\u00dec\u0003Z\u0000u".length();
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
                    var6_5 = "\u00ff\u00f4\u009a\u000b\u00df\u00c8\u009d$lI\u00fe\u00d8,=\u00bb\u009b";
                    var7_6 = "\u00ff\u00f4\u009a\u000b\u00df\u00c8\u009d$lI\u00fe\u00d8,=\u00bb\u009b".length();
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
        5A.c = var8_3;
        5A.d = new Integer[6];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22458))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5A.class, 2487));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13207)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13208)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13209), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5A.class, 2488))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5A.class, 2489))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5A.class, 2490))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5A.class, 2491));
            5A.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5A.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13210)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13211)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13212)) + methodType.toString(), exception);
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
            case 0 -> 1;
            case 1 -> 47;
            case 2 -> 15;
            case 3 -> 32;
            case 4 -> 34;
            case 5 -> 17;
            case 6 -> 19;
            case 7 -> 40;
            case 8 -> 36;
            case 9 -> 26;
            case 10 -> 48;
            case 11 -> 14;
            case 12 -> 37;
            case 13 -> 43;
            case 14 -> 11;
            case 15 -> 52;
            case 16 -> 30;
            case 17 -> 39;
            case 18 -> 13;
            case 19 -> 12;
            case 20 -> 35;
            case 21 -> 0;
            case 22 -> 44;
            case 23 -> 45;
            case 24 -> 46;
            case 25 -> 63;
            case 26 -> 5;
            case 27 -> 27;
            case 28 -> 41;
            case 29 -> 59;
            case 30 -> 6;
            case 31 -> 49;
            case 32 -> 10;
            case 33 -> 54;
            case 34 -> 62;
            case 35 -> 31;
            case 36 -> 51;
            case 37 -> 24;
            case 38 -> 25;
            case 39 -> 9;
            case 40 -> 4;
            case 41 -> 33;
            case 42 -> 60;
            case 43 -> 50;
            case 44 -> 38;
            case 45 -> 23;
            case 46 -> 7;
            case 47 -> 18;
            case 48 -> 55;
            case 49 -> 58;
            case 50 -> 3;
            case 51 -> 22;
            case 52 -> 8;
            case 53 -> 16;
            case 54 -> 2;
            case 55 -> 21;
            case 56 -> 56;
            case 57 -> 53;
            case 58 -> 20;
            case 59 -> 29;
            case 60 -> 57;
            case 61 -> 61;
            case 62 -> 28;
            default -> 42;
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
        5A.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13213);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13214);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13215);
        objectArray[3] = Boolean.TYPE;
        5A.j[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13216);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13217);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13218);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13219);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13220);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13221);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13222);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13223);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13224);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13225);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13226);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13227);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13228);
        objectArray[16] = Integer.TYPE;
        5A.j[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13229);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13230);
        objectArray[18] = Long.TYPE;
        5A.j[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13231);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13232);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13233);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13234);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13235);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13236);
        objectArray[24] = Void.TYPE;
        5A.j[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13237);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13238);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13239);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13240);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13241);
        objectArray[29] = Float.TYPE;
        5A.j[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13242);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13243);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13244);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13245);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13246);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13247);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13248);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13249);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13250);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13251);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13252);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13253);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13254);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13255);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13256);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13257);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13258);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13259);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13260);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13261);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13262);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13263);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13264);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13265);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13266);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13267);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13268);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13269);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13270);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13271);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13272);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13273);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13274);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13275);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13276);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13277);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13278);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13279);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13280);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13281);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13282);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13283);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13284);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13285);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13286);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13287);
        Object[] objectArray2 = objectArray;
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13288);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5A.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                5A.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 5A.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5A.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5A.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 5A.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5A.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5A.c(clazz3, string2, clazz2)) != null) {
                    5A.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5A.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5A.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13289))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5A.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22459), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13290)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5A.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5A.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5A.e(l, l2);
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
                clazz3 = 5A.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5A.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5A.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5A.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13291))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5A.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22460), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5A.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5A.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13292))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5A.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5A.class, 22461), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13293)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13294));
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
            if (c == '\u00fa' || c == '\u00c5' || c == 'F' || c == 'M') {
                field = 5A.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c5' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'F' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5A.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00df' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00d2' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13295)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13296)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13297)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5A.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13298)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13299)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5A.class, 13300)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5A.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5A.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

