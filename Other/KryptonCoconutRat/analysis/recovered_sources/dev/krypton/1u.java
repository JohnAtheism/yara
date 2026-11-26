/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.9S;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1707;
import net.minecraft.class_1723;
import net.minecraft.class_1792;
import net.minecraft.class_490;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 1u {
    private static 0Z[] 0;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String ZijWeJWmPG = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void 1(Object[] objectArray) {
        int n;
        int n2;
        long l;
        block5: {
            l = (Long)objectArray[0];
            n2 = (Integer)objectArray[1];
            l = a ^ l;
            0Z[] zArray = 1u.5();
            try {
                n = n2;
                if (zArray != null) break block5;
                if (n < 0) return;
            }
            catch (2Q q) {
                throw 1u.a(q);
            }
            n = n2;
        }
        try {
            if (n > 1u.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1u.class, 502)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4123)) ^ l))) {
                return;
            }
        }
        catch (2Q q) {
            throw 1u.a(q);
        }
        1u.b("\u00ce", (Object)1u.b("\u00ce", (Object)1u.b("E", (Object)1u.b("\u00c3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4124)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4125)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4126)), (long)l), (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4127)), (long)l);
        ((9S)((Object)1u.b("E", (Object)1u.b("\u00c3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4128)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4129)), (long)l))).syncSlot();
    }

    public static boolean 2(Object[] objectArray) {
        Object object;
        block7: {
            long l = (Long)objectArray[1];
            l = a ^ l;
            CallSite callSite = 1u.b("\u00ce", (Object)1u.b("E", (Object)1u.b("\u00c3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4130)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4131)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4132)), (long)l);
            0Z[] zArray = 1u.5();
            for (int i = 0; i < 1u.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1u.class, 503)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4133)) ^ l)); ++i) {
                block6: {
                    block8: {
                        CallSite callSite2 = 1u.b("\u00ce", (Object)callSite, (int)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4134)), (long)l);
                        try {
                            try {
                                Object object2 = zArray;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4135)) > l) {
                                    if (object2 != null) break block6;
                                    object2 = objectArray[0];
                                }
                                object = 1u.b("\u00ce", (Object)((Predicate)object2), (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4136)), (long)l);
                                if (zArray != null) break block7;
                            }
                            catch (2Q q) {
                                throw 1u.a(q);
                            }
                            if (object) break block8;
                        }
                        catch (2Q q) {
                            throw 1u.a(q);
                        }
                        if (l <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4137))) continue;
                    }
                    1u.b("\u00ce", (Object)callSite, (int)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4138)), (long)l);
                }
                return true;
            }
            object = false;
        }
        return object;
    }

    public static boolean 3(Object[] objectArray) {
        Object object;
        block7: {
            long l = (Long)objectArray[1];
            l = a ^ l;
            CallSite callSite = 1u.b("\u00ce", (Object)1u.b("E", (Object)1u.b("\u00c3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4139)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4140)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4141)), (long)l);
            0Z[] zArray = 1u.5();
            for (int i = 0; i < 1u.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1u.class, 504)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4142)) ^ l)); ++i) {
                block6: {
                    block8: {
                        CallSite callSite2 = 1u.b("\u00ce", (Object)callSite, (int)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4143)), (long)l);
                        try {
                            try {
                                Object object2 = zArray;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4144)) >= l) {
                                    if (object2 != null) break block6;
                                    object2 = objectArray[0];
                                }
                                object = 1u.b("\u00ce", (Object)((Predicate)object2), (Object)1u.b("\u00ce", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4145)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4146)), (long)l);
                                if (zArray != null) break block7;
                            }
                            catch (2Q q) {
                                throw 1u.a(q);
                            }
                            if (object) break block8;
                        }
                        catch (2Q q) {
                            throw 1u.a(q);
                        }
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4147)) > l) continue;
                    }
                    1u.b("\u00ce", (Object)callSite, (int)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4148)), (long)l);
                }
                return true;
            }
            object = false;
        }
        return object;
    }

    public static boolean 4(Object[] objectArray) {
        long l = (Long)objectArray[1];
        class_1792 class_17922 = (class_1792)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4149))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4150));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4151))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4152));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = arg_0 -> 1u.2(l3, class_17922, arg_0);
        return (boolean)1u.b("\u00fb", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4153)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static int 6(Object[] var0) {
        block11: {
            block10: {
                block9: {
                    var1_1 = (Long)var0[1];
                    var1_1 = 1u.a ^ var1_1;
                    var4_2 = 1u.5();
                    var5_3 = 1u.b("E", (Object)1u.b("E", (Object)1u.b("\u00c3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4154)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4155)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4156)), (long)var1_1);
                    try {
                        v0 = var5_3 instanceof class_1707;
                        if (var4_2 != null) break block9;
                        if (v0 != 0) {
                        }
                        ** GOTO lbl17
                    }
                    catch (2Q v1) {
                        throw 1u.a(v1);
                    }
                    var6_4 = (class_1707)var5_3;
                    try {
                        if (var4_2 == null) break block10;
lbl17:
                        // 2 sources

                        v0 = 0;
                    }
                    catch (2Q v2) {
                        throw 1u.a(v2);
                    }
                }
                return v0;
            }
            var7_5 = 0;
            var8_6 = 1u.b("\u00ce", (Object)var6_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4157)), (long)var1_1) * 1u.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1u.class, 505)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4158)) ^ var1_1));
            var9_7 = 0;
            while (var9_7 < var8_6) {
                block12: {
                    try {
                        v3 /* !! */  = (int)1u.b("\u00ce", (Object)1u.b("\u00ce", (Object)1u.b("\u00ce", (Object)1u.b("\u00ce", (Object)var5_3, (int)var9_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4159)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4160)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4161)), (long)var1_1), (Object)var0[0], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4162)), (long)var1_1);
                        if (var4_2 != null) break block11;
                        if (v3 /* !! */  == 0) break block12;
                    }
                    catch (2Q v4) {
                        throw 1u.a(v4);
                    }
                    ++var7_5;
                }
                ++var9_7;
lbl38:
                // 2 sources

                ** while (var4_2 != null)
lbl39:
                // 1 sources

            }
lbl40:
            // 2 sources

            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4163)) <= var1_1) ** GOTO lbl38
            v3 /* !! */  = var7_5;
        }
        return v3 /* !! */ ;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ArrayList 8(Object[] objectArray) {
        int n;
        ArrayList arrayList;
        0Z[] zArray;
        long l;
        class_1792 class_17922;
        block7: {
            Object object;
            block8: {
                class_17922 = (class_1792)objectArray[1];
                int n2 = ((Boolean)objectArray[2]).booleanValue();
                l = (Long)objectArray[0];
                l = a ^ l;
                zArray = 1u.5();
                arrayList = new ArrayList();
                try {
                    object = n2;
                    if (zArray != null) break block7;
                    if (object == 0) break block8;
                }
                catch (2Q q) {
                    throw 1u.a(q);
                }
                object = 0;
                break block7;
            }
            object = n = 1u.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1u.class, 506)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4164)) ^ l));
        }
        block4: while (n < 1u.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1u.class, 507)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4165)) ^ l))) {
            int n3;
            try {
                if (1u.b("\u00ce", (Object)1u.b("\u00ce", (Object)1u.b("\u00ce", (Object)1u.b("E", (Object)1u.b("\u00c3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4166)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4167)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4168)), (long)l), (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4169)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4170)), (long)l) == class_17922) {
                    n3 = 1u.b("\u00ce", arrayList, (Object)1u.b("\u00fb", (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4171)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4172)), (long)l);
                }
            }
            catch (2Q q) {
                throw 1u.a(q);
            }
            do {
                ++n;
                if (zArray == null) continue block4;
                n3 = true;
            } while (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4173)));
            0Z.7(new String[n3]);
            return arrayList;
        }
        return arrayList;
    }

    public static void 2(Object[] objectArray) {
        block11: {
            reference v10;
            CallSite callSite;
            CallSite callSite2;
            long l;
            block15: {
                CallSite callSite3;
                block12: {
                    CallSite callSite4;
                    int n;
                    block13: {
                        CallSite callSite5;
                        block14: {
                            CallSite callSite6;
                            0Z[] zArray;
                            int n2;
                            block10: {
                                class_1792 class_17922 = (class_1792)objectArray[0];
                                n2 = (Integer)objectArray[3];
                                l = (Long)objectArray[1];
                                long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4174))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4175));
                                zArray = 1u.5();
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = true;
                                objectArray2[1] = class_17922;
                                objectArray2[0] = l2;
                                callSite5 = 1u.b("\u00fb", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4176)), (long)l);
                                try {
                                    try {
                                        callSite6 = callSite5;
                                        if (zArray != null) break block10;
                                        if (1u.b("\u00ce", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4177)), (long)l) != false) break block11;
                                    }
                                    catch (2Q q) {
                                        throw 1u.a(q);
                                    }
                                    callSite6 = callSite5;
                                }
                                catch (2Q q) {
                                    throw 1u.a(q);
                                }
                            }
                            try {
                                try {
                                    try {
                                        if (1u.b("\u00ce", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4178)), (long)l) <= n2) break block11;
                                        CallSite callSite3 = 1u.b("E", (Object)1u.b("\u00c3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4179)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4180)), (long)l);
                                        callSite3 = 1u.b("E", (Object)((class_1723)1u.b("\u00ce", (Object)((class_490)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4181)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4182)), (long)l);
                                        callSite3 = callSite5;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4183)) <= l) break block12;
                                        n = 0;
                                        if (zArray != null) break block13;
                                    }
                                    catch (2Q q) {
                                        throw 1u.a(q);
                                    }
                                    if (1u.b("\u00ce", (Object)((Integer)((Object)1u.b("\u00ce", (Object)callSite3, (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4184)), (long)l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4185)), (long)l) >= 1u.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1u.class, 508)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4186)) ^ l))) break block14;
                                }
                                catch (2Q q) {
                                    throw 1u.a(q);
                                }
                                v10 = 1u.b("\u00ce", (Object)((Integer)((Object)1u.b("\u00ce", (Object)callSite5, (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4187)), (long)l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4188)), (long)l) + 1u.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1u.class, 509)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4189)) ^ l));
                                break block15;
                            }
                            catch (2Q q) {
                                throw 1u.a(q);
                            }
                        }
                        callSite4 = callSite5;
                        n = 0;
                    }
                    callSite3 = 1u.b("\u00ce", (Object)callSite4, (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4190)), (long)l);
                }
                v10 = 1u.b("\u00ce", (Object)((Integer)((Object)callSite3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4191)), (long)l);
            }
            1u.b("\u00ce", (Object)callSite2, (int)callSite, (int)v10, (int)1, (Object)1u.b("\u00c3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4192)), (long)l), (Object)1u.b("E", (Object)1u.b("\u00c3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4193)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4194)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4195)), (long)l);
        }
    }

    private static native boolean 2(long var0, class_1792 var2, class_1792 var3);

    public static void 4(0Z[] zArray) {
        0 = zArray;
    }

    public static 0Z[] 5() {
        return 0;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.b804821ee8d998c32.a.init(1u.class, 10);
                1u.a = dev.krypton.d.a(-6565511453850189200L, -853200821664173368L, MethodHandles.lookup().lookupClass()).a(193200801141325L);
                1u.e = new Object[50];
                1u.f = new String[50];
                1u.a();
                1u.d = new HashMap<K, V>(13);
                1u.4(null);
                var0 = 1u.a ^ 23608336725370L;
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
                var8_3 = new long[5];
                var5_4 = 0;
                var6_5 = "\u0019]v}\u00e0en\u00c79\u0088\u00d2\u008b\u0080\u00bcl\u00bdcwX\b\u00c9\u0003\u00fdB";
                var7_6 = "\u0019]v}\u00e0en\u00c79\u0088\u00d2\u008b\u0080\u00bcl\u00bdcwX\b\u00c9\u0003\u00fdB".length();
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
lbl31:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = "\u00abn\u00b4\u001fa\u00db\u00d3\u00c2<\u0018\t6\u00a2\u00aba\u00ea";
                    var7_6 = "\u00abn\u00b4\u001fa\u00db\u00d3\u00c2<\u0018\t6\u00a2\u00aba\u00ea".length();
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
lbl44:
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
lbl57:
                // 1 sources

                ** continue;
            }
        }
        1u.b = var8_3;
        1u.c = new Integer[5];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4196))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1u.class, 510));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3404)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3405)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3406), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1u.class, 511))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1u.class, 512))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1u.class, 513))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1u.class, 514));
            1u.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 1u.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3407)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3408)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3409)) + methodType.toString(), exception);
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
            case 0 -> 51;
            case 1 -> 24;
            case 2 -> 54;
            case 3 -> 20;
            case 4 -> 4;
            case 5 -> 12;
            case 6 -> 53;
            case 7 -> 34;
            case 8 -> 32;
            case 9 -> 28;
            case 10 -> 2;
            case 11 -> 37;
            case 12 -> 16;
            case 13 -> 13;
            case 14 -> 25;
            case 15 -> 63;
            case 16 -> 26;
            case 17 -> 33;
            case 18 -> 11;
            case 19 -> 17;
            case 20 -> 48;
            case 21 -> 41;
            case 22 -> 56;
            case 23 -> 1;
            case 24 -> 57;
            case 25 -> 7;
            case 26 -> 8;
            case 27 -> 55;
            case 28 -> 60;
            case 29 -> 35;
            case 30 -> 45;
            case 31 -> 50;
            case 32 -> 38;
            case 33 -> 6;
            case 34 -> 29;
            case 35 -> 31;
            case 36 -> 46;
            case 37 -> 52;
            case 38 -> 21;
            case 39 -> 23;
            case 40 -> 0;
            case 41 -> 58;
            case 42 -> 27;
            case 43 -> 10;
            case 44 -> 15;
            case 45 -> 5;
            case 46 -> 9;
            case 47 -> 14;
            case 48 -> 61;
            case 49 -> 39;
            case 50 -> 30;
            case 51 -> 62;
            case 52 -> 47;
            case 53 -> 18;
            case 54 -> 49;
            case 55 -> 42;
            case 56 -> 43;
            case 57 -> 44;
            case 58 -> 3;
            case 59 -> 36;
            case 60 -> 22;
            case 61 -> 40;
            case 62 -> 59;
            default -> 19;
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
        1u.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3410);
        objectArray[1] = Integer.TYPE;
        1u.f[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3411);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3412);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3413);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3414);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3415);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3416);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3417);
        objectArray[8] = Boolean.TYPE;
        1u.f[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3418);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3419);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3420);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3421);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3422);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3423);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3424);
        objectArray[15] = Void.TYPE;
        1u.f[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3425);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3426);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3427);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3428);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3429);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3430);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3431);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3432);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3433);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3434);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3435);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3436);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3437);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3438);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3439);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3440);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3441);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3442);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3443);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3444);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3445);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3446);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3447);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3448);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3449);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3450);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3451);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3452);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3453);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3454);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3455);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3456);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3457);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3458);
        Object[] objectArray2 = objectArray;
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3459);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 1u.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                1u.e[n] = clazz = Class.forName(f[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static native Field a(Class var0, String var1, Class var2);

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = 1u.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 1u.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 1u.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 1u.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 1u.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 1u.a(clazz3, string2, clazz2)) != null) {
                    1u.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 1u.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        1u.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3460))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 1u.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4197), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3461)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 1u.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 1u.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 1u.a(l, l2);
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
                clazz3 = 1u.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 1u.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 1u.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        1u.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3462))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 1u.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4198), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 1u.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        1u.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3463))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 1u.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1u.class, 4199), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3464)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3465));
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
            if (c == 'E' || c == '\u00e2' || c == '\u00c3' || c == '\u00cc') {
                field = 1u.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'E' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 1u.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ce' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00fb' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3466)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3467)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3468)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 1u.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3469)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3470)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1u.class, 3471)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(1u.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(1u.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

