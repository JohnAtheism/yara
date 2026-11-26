/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0C;
import dev.krypton.15;
import dev.krypton.2Q;
import dev.krypton.39;
import dev.krypton.4R;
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
import net.minecraft.class_1937;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2791;
import net.minecraft.class_2804;
import net.minecraft.class_3556;
import net.minecraft.class_3558;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 6Z {
    public static final int 0;
    private final class_1937 1;
    private class_2791 9;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String qJZXacXfgB = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6Z(class_1937 class_19372) {
        this.1 = class_19372;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public class_2680 2(Object[] var1_1) {
        block33: {
            block34: {
                block31: {
                    block32: {
                        block30: {
                            block29: {
                                block27: {
                                    block28: {
                                        var2_2 = (Integer)var1_1[3];
                                        var5_3 = (Integer)var1_1[1];
                                        var6_4 = (Integer)var1_1[0];
                                        var3_5 = (Long)var1_1[2];
                                        var3_5 = 6Z.a ^ var3_5;
                                        var7_6 = 39.3();
                                        try {
                                            try {
                                                v0 /* !! */  = 6Z.b("$", (Object)6Z.b("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36362)), (long)var3_5), (int)var5_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36363)), (long)var3_5);
                                                if (var7_6 == null) break block27;
                                                if (v0 /* !! */  == false) break block28;
                                            }
                                            catch (2Q v1) {
                                                throw 6Z.a(v1);
                                            }
                                            return 6Z.b("$", (Object)6Z.b("\u00cd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36364)), (long)var3_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36365)), (long)var3_5);
                                        }
                                        catch (2Q v2) {
                                            throw 6Z.a(v2);
                                        }
                                    }
                                    v0 /* !! */  = (CallSite)(var6_4 >> 4);
                                }
                                var8_7 = v0 /* !! */ ;
                                var9_8 = var2_2 >> 4;
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    v3 = this;
                                                    if (var7_6 == null) break block29;
                                                    if (6Z.b("a", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36366)), (long)var3_5) != null) {
                                                    }
                                                    ** GOTO lbl60
                                                }
                                                catch (2Q v4) {
                                                    throw 6Z.a(v4);
                                                }
                                                v3 = this;
                                                if (var7_6 == null) break block29;
                                            }
                                            catch (2Q v5) {
                                                throw 6Z.a(v5);
                                            }
                                            if (6Z.b("a", (Object)6Z.b("$", (Object)6Z.b("a", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36367)), (long)var3_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36368)), (long)var3_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36369)), (long)var3_5) == var8_7) {
                                            }
                                            ** GOTO lbl60
                                        }
                                        catch (2Q v6) {
                                            throw 6Z.a(v6);
                                        }
                                        v3 = this;
                                        if (var7_6 == null) break block29;
                                    }
                                    catch (2Q v7) {
                                        throw 6Z.a(v7);
                                    }
                                    if (6Z.b("a", (Object)6Z.b("$", (Object)6Z.b("a", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36370)), (long)var3_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36371)), (long)var3_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36372)), (long)var3_5) == var9_8) {
                                    }
                                    ** GOTO lbl60
                                }
                                catch (2Q v8) {
                                    throw 6Z.a(v8);
                                }
                                var10_9 = 6Z.b("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36373)), (long)var3_5);
                                if (var3_5 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36374))) break block30;
                                try {
                                    if (var7_6 != null) break block30;
lbl60:
                                    // 4 sources

                                    v3 = this;
                                }
                                catch (2Q v9) {
                                    throw 6Z.a(v9);
                                }
                            }
                            var10_9 = 6Z.b("$", (Object)6Z.b("a", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36375)), (long)var3_5), (int)var8_7, (int)var9_8, (Object)6Z.b("\u00cd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36376)), (long)var3_5), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36377)), (long)var3_5);
                        }
                        try {
                            try {
                                v10 = var10_9;
                                if (var7_6 == null) break block31;
                                if (v10 != null) break block32;
                            }
                            catch (2Q v11) {
                                throw 6Z.a(v11);
                            }
                            return 6Z.b("$", (Object)6Z.b("\u00cd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36378)), (long)var3_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36379)), (long)var3_5);
                        }
                        catch (2Q v12) {
                            throw 6Z.a(v12);
                        }
                    }
                    v10 = var10_9;
                }
                var11_10 = 6Z.b("$", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36380)), (long)var3_5)[6Z.b("$", (Object)var10_9, (int)var5_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36381)), (long)var3_5)];
                try {
                    try {
                        if (var7_6 == null) break block33;
                        if (var11_10 != null) break block34;
                    }
                    catch (2Q v13) {
                        throw 6Z.a(v13);
                    }
                    return 6Z.b("$", (Object)6Z.b("\u00cd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36382)), (long)var3_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36383)), (long)var3_5);
                }
                catch (2Q v14) {
                    throw 6Z.a(v14);
                }
            }
            6Z.b("\u00f6", (Object)this, (class_2791)var10_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36384)), (long)var3_5);
        }
        return 6Z.b("$", (Object)var11_10, (int)(var6_4 & 6Z.a("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6Z.class, 4189)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36385)) ^ var3_5))), (int)(var5_3 & 6Z.a("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6Z.class, 4190)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36386)) ^ var3_5))), (int)(var2_2 & 6Z.a("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6Z.class, 4191)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36387)) ^ var3_5))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36388)), (long)var3_5);
    }

    public class_2680 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        class_2338 class_23382 = (class_2338)objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36389))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36390));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = (int)6Z.b("$", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36393)), (long)l);
        objectArray2[2] = l2;
        objectArray2[1] = (int)6Z.b("$", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36392)), (long)l);
        objectArray2[0] = (int)6Z.b("$", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36391)), (long)l);
        return 6Z.b("$", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36394)), (long)l);
    }

    public int 6(Object[] objectArray) {
        CallSite callSite;
        block14: {
            CallSite callSite2;
            block15: {
                6Z z;
                String[] stringArray;
                long l;
                int n;
                int n2;
                int n3;
                long l2;
                block13: {
                    CallSite callSite3;
                    block11: {
                        block12: {
                            l2 = (Long)objectArray[2];
                            n3 = (Integer)objectArray[0];
                            n2 = (Integer)objectArray[3];
                            n = (Integer)objectArray[1];
                            long l3 = l2 = a ^ l2;
                            long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36395))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36396));
                            l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36397))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36398));
                            stringArray = 39.3();
                            Object[] objectArray2 = new Object[5];
                            objectArray2[4] = n2;
                            objectArray2[3] = n;
                            objectArray2[2] = l4;
                            objectArray2[1] = n3;
                            objectArray2[0] = 6Z.b("\u00cd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36399)), (long)l2);
                            Object[] objectArray3 = new Object[5];
                            objectArray3[4] = n2;
                            objectArray3[3] = n;
                            objectArray3[2] = l4;
                            objectArray3[1] = n3;
                            objectArray3[0] = 6Z.b("\u00cd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36401)), (long)l2);
                            callSite2 = 6Z.b("\u00e8", (int)6Z.b("$", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36400)), (long)l2), (int)6Z.b("$", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36402)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36403)), (long)l2);
                            try {
                                try {
                                    callSite3 = callSite2;
                                    if (stringArray == null) break block11;
                                    if (callSite3 < 6Z.a("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6Z.class, 4192)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36404)) ^ l2))) break block12;
                                }
                                catch (2Q q) {
                                    throw 6Z.a(q);
                                }
                                return (int)callSite2;
                            }
                            catch (2Q q) {
                                throw 6Z.a(q);
                            }
                        }
                        try {
                            z = this;
                            if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36405)) || stringArray == null) break block13;
                            callSite3 = 6Z.b("$", (Object)6Z.b("$", (Object)6Z.b("a", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36406)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36407)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36408)), (long)l2);
                        }
                        catch (2Q q) {
                            throw 6Z.a(q);
                        }
                    }
                    try {
                        if (callSite3 == false) {
                            return (int)callSite2;
                        }
                    }
                    catch (2Q q) {
                        throw 6Z.a(q);
                    }
                    z = this;
                }
                try {
                    Object[] objectArray4 = new Object[4];
                    objectArray4[3] = l;
                    objectArray4[2] = n2;
                    objectArray4[1] = n;
                    objectArray4[0] = n3;
                    callSite = 6Z.b("$", (Object)z, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36409)), (long)l2);
                    if (stringArray == null) break block14;
                    if (callSite == false) break block15;
                }
                catch (2Q q) {
                    throw 6Z.a(q);
                }
                callSite = 6Z.a("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6Z.class, 4193)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36410)) ^ l2));
                break block14;
            }
            callSite = callSite2;
        }
        return (int)callSite;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private int 1(Object[] objectArray) {
        class_2804 class_28042;
        class_2804 class_28043;
        long l;
        int n;
        int n2;
        int n3;
        block12: {
            String[] stringArray;
            block11: {
                n3 = (Integer)objectArray[3];
                n2 = (Integer)objectArray[4];
                n = (Integer)objectArray[1];
                l = (Long)objectArray[2];
                l = a ^ l;
                stringArray = 39.3();
                CallSite callSite = 6Z.b("$", (Object)6Z.b("$", (Object)6Z.b("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36411)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36412)), (long)l), (Object)((class_1944)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36413)), (long)l);
                try {
                    int n4 = callSite instanceof class_3558;
                    if (stringArray == null) return n4;
                    if (n4 == 0) return 0;
                }
                catch (2Q q) {
                    throw 6Z.a(q);
                }
                class_3558 class_35582 = (class_3558)callSite;
                try {
                    if (stringArray == null) {
                        return 0;
                    }
                }
                catch (2Q q) {
                    throw 6Z.a(q);
                }
                callSite = ((0C)class_35582).getLightStorage();
                class_3556 class_35562 = ((15)((Object)callSite)).getStorage();
                class_28043 = (class_2804)6Z.b("$", (Object)((4R)class_35562).getArrays(), (long)6Z.b("\u00e8", (int)(n >> 4), (int)(n3 >> 4), (int)(n2 >> 4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36414)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36415)), (long)l);
                try {
                    class_28042 = class_28043;
                    if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36416)) || stringArray == null) break block11;
                    if (class_28042 == null) return 0;
                }
                catch (2Q q) {
                    throw 6Z.a(q);
                }
                class_28042 = class_28043;
            }
            try {
                try {
                    if (stringArray == null) return (int)6Z.b("$", (Object)class_28042, (int)(n & 6Z.a("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6Z.class, 4194)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36418)) ^ l))), (int)(n3 & 6Z.a("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6Z.class, 4195)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36419)) ^ l))), (int)(n2 & 6Z.a("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6Z.class, 4196)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36420)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36421)), (long)l);
                    if (6Z.b("$", (Object)class_28042, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36417)), (long)l) == false) break block12;
                    return 0;
                }
                catch (2Q q) {
                    throw 6Z.a(q);
                }
            }
            catch (2Q q) {
                throw 6Z.a(q);
            }
        }
        class_28042 = class_28043;
        return (int)6Z.b("$", (Object)class_28042, (int)(n & 6Z.a("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6Z.class, 4194)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36418)) ^ l))), (int)(n3 & 6Z.a("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6Z.class, 4195)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36419)) ^ l))), (int)(n2 & 6Z.a("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6Z.class, 4196)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36420)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36421)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public boolean 3(Object[] var1_1) {
        block12: {
            var4_2 = (Long)var1_1[3];
            var6_3 = (Integer)var1_1[2];
            var2_4 = (Integer)var1_1[1];
            var3_5 = (Integer)var1_1[0];
            v0 = var4_2 = 6Z.a ^ var4_2;
            var7_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36422))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36423));
            var9_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36424))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36425));
            var12_8 = 6Z.b("$", (Object)6Z.b("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36426)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36427)), (long)var4_2);
            var13_9 = var2_4 + 1;
            var11_10 = 39.3();
            while (var13_9 <= var12_8) {
                block15: {
                    block13: {
                        block14: {
                            block11: {
                                try {
                                    try {
                                        v1 = this;
                                        v2 = var3_5;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36428)) <= var4_2 || var11_10 == null) break block11;
                                        v3 = new Object[4];
                                        v3[3] = var6_3;
                                        v3[2] = var7_6;
                                        v3[1] = var13_9;
                                        v3[0] = v2;
                                        v4 /* !! */  = 6Z.b("$", (Object)v1, (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36429)), (long)var4_2);
                                        if (var11_10 == null) break block12;
                                    }
                                    catch (2Q v5) {
                                        throw 6Z.a(v5);
                                    }
                                    if (v4 /* !! */ ) {
                                    }
                                    ** GOTO lbl39
                                }
                                catch (2Q v6) {
                                    throw 6Z.a(v6);
                                }
                                var13_9 |= 6Z.a("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6Z.class, 4197)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36430)) ^ var4_2));
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36431)) < var4_2) break block15;
                                try {
                                    if (var11_10 != null) break block13;
lbl39:
                                    // 2 sources

                                    v1 = this;
                                    v2 = var3_5;
                                }
                                catch (2Q v7) {
                                    throw 6Z.a(v7);
                                }
                            }
                            try {
                                v8 = new Object[4];
                                v8[3] = var6_3;
                                v8[2] = var9_7;
                                v8[1] = var13_9;
                                v8[0] = v2;
                                v9 /* !! */  = 6Z.b("$", (Object)6Z.b("$", (Object)v1, (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36432)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36433)), (long)var4_2);
                                if (var11_10 == null) break block14;
                                if (v9 /* !! */  == false) break block13;
                            }
                            catch (2Q v10) {
                                throw 6Z.a(v10);
                            }
                            v9 /* !! */  = (CallSite)false;
                        }
                        return (boolean)v9 /* !! */ ;
                    }
                    ++var13_9;
                }
lbl64:
                // 2 sources

                ** while (var11_10 == null)
lbl65:
                // 1 sources

            }
lbl66:
            // 2 sources

            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36434)) < var4_2) ** GOTO lbl64
            v4 /* !! */  = true;
        }
        return v4 /* !! */ ;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public boolean 2(Object[] var1_1) {
        block35: {
            block36: {
                block34: {
                    block33: {
                        block31: {
                            block32: {
                                block30: {
                                    block29: {
                                        block27: {
                                            block28: {
                                                var4_2 = (Integer)var1_1[1];
                                                var3_3 = (Integer)var1_1[3];
                                                var5_4 = (Long)var1_1[2];
                                                var2_5 = (Integer)var1_1[0];
                                                var5_4 = 6Z.a ^ var5_4;
                                                var7_6 = 39.3();
                                                try {
                                                    try {
                                                        v0 /* !! */  = 6Z.b("$", (Object)6Z.b("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36435)), (long)var5_4), (int)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36436)), (long)var5_4);
                                                        if (var7_6 == null) break block27;
                                                        if (v0 /* !! */  == false) break block28;
                                                    }
                                                    catch (2Q v1) {
                                                        throw 6Z.a(v1);
                                                    }
                                                    return true;
                                                }
                                                catch (2Q v2) {
                                                    throw 6Z.a(v2);
                                                }
                                            }
                                            v0 /* !! */  = (CallSite)(var2_5 >> 4);
                                        }
                                        var8_7 = v0 /* !! */ ;
                                        var9_8 = var3_3 >> 4;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            v3 = this;
                                                            if (var7_6 == null) break block29;
                                                            if (6Z.b("a", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36437)), (long)var5_4) != null) {
                                                            }
                                                            ** GOTO lbl60
                                                        }
                                                        catch (2Q v4) {
                                                            throw 6Z.a(v4);
                                                        }
                                                        v3 = this;
                                                        if (var7_6 == null) break block29;
                                                    }
                                                    catch (2Q v5) {
                                                        throw 6Z.a(v5);
                                                    }
                                                    if (6Z.b("a", (Object)6Z.b("$", (Object)6Z.b("a", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36438)), (long)var5_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36439)), (long)var5_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36440)), (long)var5_4) == var8_7) {
                                                    }
                                                    ** GOTO lbl60
                                                }
                                                catch (2Q v6) {
                                                    throw 6Z.a(v6);
                                                }
                                                v3 = this;
                                                if (var7_6 == null) break block29;
                                            }
                                            catch (2Q v7) {
                                                throw 6Z.a(v7);
                                            }
                                            if (6Z.b("a", (Object)6Z.b("$", (Object)6Z.b("a", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36441)), (long)var5_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36442)), (long)var5_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36443)), (long)var5_4) == var9_8) {
                                            }
                                            ** GOTO lbl60
                                        }
                                        catch (2Q v8) {
                                            throw 6Z.a(v8);
                                        }
                                        var10_9 = 6Z.b("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36444)), (long)var5_4);
                                        if (var5_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36445))) break block30;
                                        try {
                                            if (var7_6 != null) break block30;
lbl60:
                                            // 4 sources

                                            v3 = this;
                                        }
                                        catch (2Q v9) {
                                            throw 6Z.a(v9);
                                        }
                                    }
                                    var10_9 = 6Z.b("$", (Object)6Z.b("a", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36446)), (long)var5_4), (int)var8_7, (int)var9_8, (Object)6Z.b("\u00cd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36447)), (long)var5_4), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36448)), (long)var5_4);
                                }
                                try {
                                    try {
                                        v10 = var10_9;
                                        if (var7_6 == null) break block31;
                                        if (v10 != null) break block32;
                                    }
                                    catch (2Q v11) {
                                        throw 6Z.a(v11);
                                    }
                                    return true;
                                }
                                catch (2Q v12) {
                                    throw 6Z.a(v12);
                                }
                            }
                            6Z.b("\u00f6", (Object)this, (class_2791)var10_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36449)), (long)var5_4);
                            v10 = var10_9;
                        }
                        var11_10 = 6Z.b("$", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36450)), (long)var5_4)[6Z.b("$", (Object)var10_9, (int)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36451)), (long)var5_4)];
                        try {
                            v13 = var11_10;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36452)) <= var5_4 || var7_6 == null) break block33;
                            if (v13 == null) break block34;
                        }
                        catch (2Q v14) {
                            throw 6Z.a(v14);
                        }
                        v13 = var11_10;
                    }
                    try {
                        v15 /* !! */  = 6Z.b("$", (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36453)), (long)var5_4);
                        if (var7_6 == null) break block35;
                        if (!v15 /* !! */ ) break block36;
                    }
                    catch (2Q v16) {
                        throw 6Z.a(v16);
                    }
                }
                v15 /* !! */  = true;
                break block35;
            }
            v15 /* !! */  = false;
        }
        return v15 /* !! */ ;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a.b804821ee8d998c32.a.init(6Z.class, 84);
        a = dev.krypton.d.a(3263400561584212677L, 5943160853270018483L, MethodHandles.lookup().lookupClass()).a(184809778766321L);
        e = new Object[61];
        f = new String[61];
        6Z.a();
        d = new HashMap(13);
        long l = a ^ 0x4DB189442F8EL;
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
        long[] lArray = new long[3];
        int n = 0;
        String string = ":\u007fK\u0090VX\u0011\u00e1n\f\u0014\u00f7\u00e1\u000f8\u00b5|^\u00ac\u0005\u009a\u007f'\u009c";
        int n2 = ":\u007fK\u0090VX\u0011\u00e1n\f\u0014\u00f7\u00e1\u000f8\u00b5|^\u00ac\u0005\u009a\u007f'\u009c".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        b = lArray;
        c = new Integer[3];
        0 = (int)6Z.a("o", (int)10503, (long)(l ^ 0xCE75673AFEB12EEL));
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36454))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6Z.class, 4198));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21850)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21851)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21852), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6Z.class, 4199))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6Z.class, 4200))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6Z.class, 4201))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6Z.class, 4202));
            6Z.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 6Z.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21853)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21854)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21855)) + methodType.toString(), exception);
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
            case 0 -> 32;
            case 1 -> 21;
            case 2 -> 25;
            case 3 -> 37;
            case 4 -> 7;
            case 5 -> 9;
            case 6 -> 46;
            case 7 -> 54;
            case 8 -> 47;
            case 9 -> 40;
            case 10 -> 14;
            case 11 -> 19;
            case 12 -> 10;
            case 13 -> 41;
            case 14 -> 36;
            case 15 -> 52;
            case 16 -> 3;
            case 17 -> 42;
            case 18 -> 53;
            case 19 -> 0;
            case 20 -> 1;
            case 21 -> 8;
            case 22 -> 27;
            case 23 -> 34;
            case 24 -> 55;
            case 25 -> 18;
            case 26 -> 30;
            case 27 -> 45;
            case 28 -> 29;
            case 29 -> 44;
            case 30 -> 4;
            case 31 -> 59;
            case 32 -> 51;
            case 33 -> 6;
            case 34 -> 38;
            case 35 -> 63;
            case 36 -> 24;
            case 37 -> 13;
            case 38 -> 43;
            case 39 -> 57;
            case 40 -> 11;
            case 41 -> 33;
            case 42 -> 31;
            case 43 -> 12;
            case 44 -> 48;
            case 45 -> 35;
            case 46 -> 20;
            case 47 -> 22;
            case 48 -> 16;
            case 49 -> 26;
            case 50 -> 58;
            case 51 -> 56;
            case 52 -> 5;
            case 53 -> 61;
            case 54 -> 60;
            case 55 -> 28;
            case 56 -> 62;
            case 57 -> 50;
            case 58 -> 23;
            case 59 -> 49;
            case 60 -> 2;
            case 61 -> 15;
            case 62 -> 17;
            default -> 39;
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
        6Z.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21856);
        objectArray[1] = Integer.TYPE;
        6Z.f[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21857);
        objectArray[2] = Long.TYPE;
        6Z.f[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21858);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21859);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21860);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21861);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21862);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21863);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21864);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21865);
        objectArray[10] = Boolean.TYPE;
        6Z.f[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21866);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21867);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21868);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21869);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21870);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21871);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21872);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21873);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21874);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21875);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21876);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21877);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21878);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21879);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21880);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21881);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21882);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21883);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21884);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21885);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21886);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21887);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21888);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21889);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21890);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21891);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21892);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21893);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21894);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21895);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21896);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21897);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21898);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21899);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21900);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21901);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21902);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21903);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21904);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21905);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21906);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21907);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21908);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21909);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21910);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21911);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21912);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21913);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21914);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21915);
        Object[] objectArray2 = objectArray;
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21916);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 6Z.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                6Z.e[n] = clazz = Class.forName(f[n]);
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
        int n = 6Z.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 6Z.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6Z.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6Z.a(clazz3, string2, clazz2)) != null) {
                    6Z.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6Z.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6Z.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21917))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6Z.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36455), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21918)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 6Z.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 6Z.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 6Z.a(l, l2);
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
                clazz3 = 6Z.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 6Z.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6Z.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        6Z.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21919))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6Z.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36456), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6Z.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6Z.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21920))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6Z.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6Z.class, 36457), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21921)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21922));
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
            if (c == 'a' || c == '\u00f6' || c == '\u00cd' || c == 'e') {
                field = 6Z.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'a' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6Z.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '$' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00e8' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21923)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21924)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21925)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 6Z.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21926)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21927)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6Z.class, 21928)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6Z.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(6Z.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

