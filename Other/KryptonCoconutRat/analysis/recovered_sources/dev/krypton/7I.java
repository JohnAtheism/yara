/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0F;
import dev.krypton.14;
import dev.krypton.2A;
import dev.krypton.2O;
import dev.krypton.2Q;
import dev.krypton.4g;
import dev.krypton.4p;
import dev.krypton.Constants;
import dev.krypton.d;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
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
public class 7I {
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;
    private static transient /* synthetic */ String dmNPShQRNc = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public static byte[] 3(Object[] objectArray) {
        CallSite callSite;
        block12: {
            InputStream inputStream;
            long l;
            block11: {
                l = (Long)objectArray[1];
                InputStream inputStream2 = (InputStream)objectArray[0];
                l = a ^ l;
                String string = 14.0();
                InputStream inputStream3 = inputStream2;
                try {
                    callSite = 7I.c("\u00b5", (Object)inputStream2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43230)), (long)l);
                }
                catch (Throwable throwable) {
                    try {
                        block13: {
                            try {
                                if (string != null || inputStream3 == null) break block13;
                            }
                            catch (Throwable throwable2) {
                                throw 7I.a(throwable2);
                            }
                            try {
                                7I.c("\u00b5", (Object)inputStream3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43232)), (long)l);
                            }
                            catch (Throwable throwable3) {
                                7I.c("\u00b5", (Object)throwable, (Object)throwable3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43233)), (long)l);
                            }
                        }
                        throw throwable;
                    }
                    catch (Exception exception) {
                        7I.c("\u00b5", (Object)7I.c("M", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43234)), (long)l), (Object)7I.c("\u00b5", (Object)7I.c("\u00b5", (Object)7I.c("\u00b5", (Object)new StringBuilder(), (Object)7I.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7I.class, 5129)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43235)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43236)), (long)l), (Object)7I.c("\u00b5", (Object)exception, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43237)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43238)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43239)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43240)), (long)l);
                        return new byte[0];
                    }
                }
                try {
                    inputStream = inputStream3;
                    if (string != null) break block11;
                    if (inputStream == null) break block12;
                }
                catch (Throwable throwable) {
                    throw 7I.a(throwable);
                }
                inputStream = inputStream3;
            }
            7I.c("\u00b5", (Object)inputStream, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43231)), (long)l);
        }
        return callSite;
    }

    public static 2O 3(Object[] objectArray) {
        File file = (File)objectArray[1];
        long l = (Long)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43241))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43242));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43243))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43244));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = file;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = 7I.c("q", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43245)), (long)l);
        objectArray3[0] = l3;
        return 7I.c("q", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43246)), (long)l);
    }

    public static 2O 2(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43247))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43248));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43249))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43250));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string;
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = 7I.c("q", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43251)), (long)l);
        objectArray3[0] = l3;
        return 7I.c("q", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43252)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    public static 2O 8(Object[] var0) {
        block55: {
            block54: {
                block52: {
                    block53: {
                        block50: {
                            block51: {
                                block49: {
                                    block48: {
                                        block47: {
                                            block46: {
                                                block44: {
                                                    block45: {
                                                        block42: {
                                                            block43: {
                                                                var1_1 = (InputStream)var0[1];
                                                                var2_2 = (Long)var0[0];
                                                                var4_3 = ((var2_2 = 7I.a ^ var2_2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43253))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43254));
                                                                var6_4 = 14.0();
                                                                try {
                                                                    try {
                                                                        v0 = var1_1;
                                                                        if (var6_4 != null) break block42;
                                                                        if (v0 != null) break block43;
                                                                    }
                                                                    catch (2Q v1) {
                                                                        throw 7I.a(v1);
                                                                    }
                                                                    return null;
                                                                }
                                                                catch (2Q v2) {
                                                                    throw 7I.a(v2);
                                                                }
                                                            }
                                                            v0 = var1_1;
                                                        }
                                                        v3 = new Object[2];
                                                        v3[1] = var4_3;
                                                        v3[0] = v0;
                                                        var7_5 = 7I.c("q", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43255)), (long)var2_2);
                                                        try {
                                                            try {
                                                                v4 = var7_5;
                                                                if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43256)) || var6_4 != null) break block44;
                                                                if (((CallSite)v4).length >= 5) break block45;
                                                            }
                                                            catch (2Q v5) {
                                                                throw 7I.a(v5);
                                                            }
                                                            return null;
                                                        }
                                                        catch (2Q v6) {
                                                            throw 7I.a(v6);
                                                        }
                                                    }
                                                    v4 = var7_5;
                                                }
                                                try {
                                                    try {
                                                        v7 = var6_4;
                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43257)) < var2_2) ** GOTO lbl58
                                                        if (v7 != null) break block46;
                                                        if (v4[0] == false) {
                                                        }
                                                        ** GOTO lbl104
                                                    }
                                                    catch (2Q v8) {
                                                        throw 7I.a(v8);
                                                    }
                                                    v4 = var7_5;
                                                }
                                                catch (2Q v9) {
                                                    throw 7I.a(v9);
                                                }
                                            }
                                            try {
                                                try {
                                                    v7 = var6_4;
lbl58:
                                                    // 2 sources

                                                    if (v7 != null) break block47;
                                                    if (v4[1] == true) {
                                                    }
                                                    ** GOTO lbl104
                                                }
                                                catch (2Q v10) {
                                                    throw 7I.a(v10);
                                                }
                                                v4 = var7_5;
                                            }
                                            catch (2Q v11) {
                                                throw 7I.a(v11);
                                            }
                                        }
                                        try {
                                            try {
                                                try {
                                                    v12 = 2;
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43258)) <= var2_2 || var6_4 != null) break block48;
                                                    if (v4[v12] == false) {
                                                    }
                                                    ** GOTO lbl104
                                                }
                                                catch (2Q v13) {
                                                    throw 7I.a(v13);
                                                }
                                                v4 = var7_5;
                                                if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43259)) || var6_4 != null) break block49;
                                            }
                                            catch (2Q v14) {
                                                throw 7I.a(v14);
                                            }
                                            v12 = 3;
                                        }
                                        catch (2Q v15) {
                                            throw 7I.a(v15);
                                        }
                                    }
                                    try {
                                        if (v4[v12] == false) {
                                            v4 = var7_5;
                                        }
                                        ** GOTO lbl104
                                    }
                                    catch (2Q v16) {
                                        throw 7I.a(v16);
                                    }
                                }
                                try {
                                    try {
                                        if (var6_4 != null) break block50;
                                        if (v4[4] == false) break block51;
                                    }
                                    catch (2Q v17) {
                                        throw 7I.a(v17);
                                    }
lbl104:
                                    // 5 sources

                                    return null;
                                }
                                catch (2Q v18) {
                                    throw 7I.a(v18);
                                }
                            }
                            v4 = var7_5;
                        }
                        var8_6 = 7I.c("\u00b5", (Object)7I.c("\u00b5", (Object)7I.c("q", (int)((CallSite)v4).length, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43260)), (long)var2_2), (Object)var7_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43261)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43262)), (long)var2_2);
                        var9_7 = 7I.c("q", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43263)), (long)var2_2);
                        try {
                            try {
                                v19 = var9_7;
                                if (var6_4 != null) break block52;
                                if (7I.c("q", (Object)v19, (Object)var8_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43264)), (long)var2_2) != false) break block53;
                            }
                            catch (2Q v20) {
                                throw 7I.a(v20);
                            }
                            return null;
                        }
                        catch (2Q v21) {
                            throw 7I.a(v21);
                        }
                    }
                    v19 = var9_7;
                }
                var10_8 = 7I.c("q", (Object)v19, (int)3, (int)1, (int)7I.b("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7I.class, 5130)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43265)) ^ var2_2)), (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43266)), (long)var2_2);
                var11_9 = 7I.c("q", (Object)var9_7, (int)3, (int)1, (int)7I.b("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7I.class, 5131)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43267)) ^ var2_2)), (int)2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43268)), (long)var2_2);
                try {
                    v22 = var11_9;
                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43269)) < var2_2 || var6_4 != null) break block54;
                    if (v22 != null) {
                    }
                    ** GOTO lbl140
                }
                catch (2Q v23) {
                    throw 7I.a(v23);
                }
                v22 = var10_8;
            }
            try {
                if (v22 != null) break block55;
lbl140:
                // 2 sources

                return null;
            }
            catch (2Q v24) {
                throw 7I.a(v24);
            }
        }
        return new 2O((String)7I.c("\u00b5", (Object)7I.c("\u00b5", (Object)7I.c("M", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43270)), (long)var2_2), (Object)var10_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43271)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43272)), (long)var2_2), (0F)7I.c("q", (Object)7I.c("\u00b5", (Object)7I.c("\u00b5", (Object)7I.c("M", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43273)), (long)var2_2), (Object)var11_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43274)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43275)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43276)), (long)var2_2));
    }

    /*
     * Unable to fully structure code
     */
    public static Set 9(Object[] var0) {
        block15: {
            var1_1 = (Long)var0[0];
            v0 = var1_1 = 7I.a ^ var1_1;
            var3_2 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43277))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43278));
            var5_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43279))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43280));
            var8_4 = new HashSet<E>();
            v1 = 14.0();
            7I.c("\u00b5", var8_4, (Object)7I.c("\u00b5", (Object)7I.c("\u00b5", (Object)7I.c("\u00b5", (Object)new StringBuilder(), (Object)7I.c("q", (Object)7I.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7I.class, 5132)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43281)) ^ var1_1)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43282)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43283)), (long)var1_1), (Object)7I.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7I.class, 5133)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43284)) ^ var1_1)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43285)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43286)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43287)), (long)var1_1);
            v2 = new Object[1];
            v2[0] = var5_3;
            var9_5 = 7I.c("\u00b5", (Object)7I.c("q", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43288)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43289)), (long)var1_1);
            var7_6 = v1;
            block10: while (7I.c("\u00b5", (Object)var9_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43290)), (long)var1_1) != false) {
                v3 = var9_5;
                v4 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43291);
                if (var1_1 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43292))) {
                    v5 = 7I.c("\u00b5", (Object)v3, (long)v4, (long)var1_1);
                    while (true) lbl-1000:
                    // 2 sources

                    {
                        block16: {
                            var10_7 = (File)v5;
                            try {
                                try {
                                    try {
                                        if (var7_6 != null) break block15;
                                        v6 = 7I.c("\u00b5", (Object)var10_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43293)), (long)var1_1);
                                        if (var7_6 != null) break block16;
                                    }
                                    catch (2Q v7) {
                                        throw 7I.a(v7);
                                    }
                                    if (v6 == false) break block16;
                                }
                                catch (2Q v8) {
                                    throw 7I.a(v8);
                                }
                                v6 = 7I.c("\u00b5", var8_4, (Object)7I.c("\u00b5", (Object)var10_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43294)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43295)), (long)var1_1);
                            }
                            catch (2Q v9) {
                                throw 7I.a(v9);
                            }
                        }
                        if (var7_6 == null) continue block10;
                        break;
                    }
                }
                ** GOTO lbl53
                {
                    v10 = new Object[1];
                    v10[0] = var3_2;
                    v5 = 7I.c("q", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43296)), (long)var1_1);
                    ** while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43297)) <= var1_1)
                }
            }
lbl48:
            // 1 sources

            var9_5 = 7I.c("\u00b5", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43298)), (long)var1_1);
        }
        block12: while (true) {
            block18: {
                v3 = var9_5;
                v4 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43299);
lbl53:
                // 2 sources

                if (var1_1 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43300))) break block18;
                if (7I.c("\u00b5", (Object)v3, (long)v4, (long)var1_1) == false) ** GOTO lbl74
                v3 = var9_5;
                v4 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43301);
            }
            v11 = 7I.c("\u00b5", (Object)v3, (long)v4, (long)var1_1);
            do {
                block17: {
                    var10_7 = (File)v11;
                    try {
                        try {
                            v12 = 7I.c("\u00b5", (Object)var10_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43302)), (long)var1_1);
                            if (var7_6 != null || v12 == false) break block17;
                        }
                        catch (2Q v13) {
                            throw 7I.a(v13);
                        }
                        v12 = 7I.c("\u00b5", var8_4, (Object)7I.c("\u00b5", (Object)var10_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43303)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43304)), (long)var1_1);
                    }
                    catch (2Q v14) {
                        throw 7I.a(v14);
                    }
                }
                if (var7_6 == null) continue block12;
lbl74:
                // 2 sources

                v11 = var8_4;
            } while (var1_1 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43305)));
            break;
        }
        return v11;
    }

    /*
     * Exception decompiling
     */
    public static List 6(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    public static List 4(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static void 7(Object[] objectArray) {
        long l;
        List list = (List)objectArray[1];
        int n = (Integer)objectArray[4];
        int n2 = (Integer)objectArray[0];
        String string = (String)objectArray[3];
        int n3 = (Integer)objectArray[2];
        long l2 = l = ((long)n2 << 32 | (long)n3 << 48 >>> 32 | (long)n << 48 >>> 48) ^ a;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43350))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43351));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43352))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43353));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = string;
        CallSite callSite = 7I.c("q", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43354)), (long)l);
        try {
            if (callSite == null) {
                return;
            }
        }
        catch (2Q q) {
            throw 7I.a(q);
        }
        4g g = new 4g((2O)((Object)callSite), string);
        if (n2 >= 0) {
            try {
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = g;
                objectArray3[1] = list;
                objectArray3[0] = l4;
                if (7I.c("q", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43355)), (long)l) == false) {
                    7I.c("\u00b5", (Object)7I.c("M", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43356)), (long)l), (Object)7I.c("\u00b5", (Object)7I.c("\u00b5", (Object)7I.c("\u00b5", (Object)new StringBuilder(), (Object)7I.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7I.class, 5146)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43357)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43358)), (long)l), (Object)g, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43359)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43360)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43361)), (long)l);
                }
            }
            catch (2Q q) {
                throw 7I.a(q);
            }
        }
    }

    /*
     * Exception decompiling
     */
    public static void 8(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [30[DOLOOP], 29[DOLOOP]], but top level block is 11[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static boolean 5(Object[] objectArray) {
        Object object;
        long l;
        long l2;
        4p p;
        block14: {
            Object object2;
            block15: {
                CallSite callSite;
                String string;
                long l3;
                block12: {
                    block13: {
                        4p p2;
                        long l4;
                        List list;
                        block10: {
                            block11: {
                                p = (4p)objectArray[2];
                                l2 = (Long)objectArray[0];
                                list = (List)objectArray[1];
                                long l5 = l2 = a ^ l2;
                                l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43391))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43392));
                                l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43393))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43394));
                                l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43395))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43396));
                                string = 14.0();
                                try {
                                    try {
                                        p2 = p;
                                        if (string != null) break block10;
                                        if (p2 != null) break block11;
                                    }
                                    catch (2Q q) {
                                        throw 7I.a(q);
                                    }
                                    return false;
                                }
                                catch (2Q q) {
                                    throw 7I.a(q);
                                }
                            }
                            p2 = p;
                        }
                        callSite = 7I.c("S", (Object)p2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43397)), (long)l2);
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = l4;
                        objectArray2[1] = 7I.c("\u00b5", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43398)), (long)l2);
                        objectArray2[0] = list;
                        object2 = 7I.c("q", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43399)), (long)l2);
                        try {
                            object = object2;
                            if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43400)) || string != null) break block12;
                            if (object != null) break block13;
                        }
                        catch (2Q q) {
                            throw 7I.a(q);
                        }
                        object2 = new 2A((String)((Object)7I.c("\u00b5", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43401)), (long)l2)));
                        7I.c("\u00b5", (Object)list, (Object)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43402)), (long)l2);
                    }
                    object = object2;
                }
                try {
                    try {
                        if (string != null) break block14;
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = 7I.c("\u00b5", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43403)), (long)l2);
                        objectArray3[0] = l3;
                        if (7I.c("\u00b5", (Object)object, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43404)), (long)l2) == false) break block15;
                    }
                    catch (2Q q) {
                        throw 7I.a(q);
                    }
                    return false;
                }
                catch (2Q q) {
                    throw 7I.a(q);
                }
            }
            object = object2;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = p;
        objectArray4[0] = l;
        return (boolean)7I.c("\u00b5", (Object)object, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43405)), (long)l2);
    }

    public static 2A 0(Object[] objectArray) {
        long l = (Long)objectArray[2];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43406))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43407));
        String string = 14.0();
        CallSite callSite = 7I.c("\u00b5", (Object)((List)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43408)), (long)l);
        while (7I.c("\u00b5", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43409)), (long)l) != false) {
            Object object;
            block6: {
                block7: {
                    2A a2;
                    block5: {
                        2A a3 = (2A)((Object)7I.c("\u00b5", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43410)), (long)l));
                        try {
                            try {
                                a2 = a3;
                                if (string != null) break block5;
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l2;
                                object = 7I.c("\u00b5", (Object)a2, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43411)), (long)l);
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43412)) <= l) break block6;
                                if (7I.c("\u00b5", (Object)object, (Object)((String)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43413)), (long)l) == false) break block7;
                            }
                            catch (2Q q) {
                                throw 7I.a(q);
                            }
                            a2 = a3;
                        }
                        catch (2Q q) {
                            throw 7I.a(q);
                        }
                    }
                    return a2;
                }
                object = string;
            }
            if (object == null) continue;
        }
        return null;
    }

    public static InputStream 2(Object[] objectArray) {
        ByteArrayInputStream byteArrayInputStream;
        String string = (String)objectArray[1];
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43414))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43415));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = string;
        objectArray2[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26237);
        objectArray2[0] = l2;
        CallSite callSite = 7I.c("q", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43416)), (long)l);
        try {
            byteArrayInputStream = callSite == null ? null : new ByteArrayInputStream((byte[])callSite);
        }
        catch (2Q q) {
            throw 7I.a(q);
        }
        return byteArrayInputStream;
    }

    public static InputStream 8(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = a ^ l;
        try {
            return new FileInputStream((File)objectArray[0]);
        }
        catch (FileNotFoundException fileNotFoundException) {
            7I.c("\u00b5", (Object)fileNotFoundException, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43417)), (long)l);
            return null;
        }
    }

    private static boolean 1(long l, File file) {
        Object object;
        block10: {
            block12: {
                block11: {
                    File file2;
                    String string;
                    block8: {
                        block9: {
                            l = a ^ l;
                            string = 14.0();
                            try {
                                try {
                                    try {
                                        file2 = file;
                                        if (string != null) break block8;
                                        if (7I.c("\u00b5", (Object)file2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43418)), (long)l) == false) break block9;
                                    }
                                    catch (2Q q) {
                                        throw 7I.a(q);
                                    }
                                    object = 7I.c("\u00b5", (Object)7I.c("\u00b5", (Object)file, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43419)), (long)l), (Object)7I.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7I.class, 5148)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43420)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43421)), (long)l);
                                    if (string != null) break block10;
                                }
                                catch (2Q q) {
                                    throw 7I.a(q);
                                }
                                if (object != false) break block11;
                            }
                            catch (2Q q) {
                                throw 7I.a(q);
                            }
                        }
                        file2 = file;
                    }
                    try {
                        object = 7I.c("\u00b5", (Object)file2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43422)), (long)l);
                        if (string != null) break block10;
                        if (object == false) break block12;
                    }
                    catch (2Q q) {
                        throw 7I.a(q);
                    }
                }
                object = true;
                break block10;
            }
            object = false;
        }
        return (boolean)object;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        7I.a = dev.krypton.d.a(-3387982713621719447L, 1674055698591464947L, MethodHandles.lookup().lookupClass()).a(93690047215965L);
                        7I.h = new Object[115];
                        7I.i = new String[115];
                        7I.a();
                        7I.d = new HashMap<K, V>(13);
                        var11 = 7I.a ^ 56000232267818L;
                        var13_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            v2 = v2;
                            v2[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[16];
                        var18_4 = 0;
                        var17_5 = "\u00c8.\u0088\u00ec\u000e\u001ao\u000f\u00ab_\u0006\u00dc\u0082\u00e4\u00ba\u00ef0G\u00df\u009e\u00bb\u00d4\u00aay\u00a5k\u00d0\u00eaY\u00e0>\u009d\u000e\u0015\u00eew|\u0084y\u009a\u00ae\u008a\u00b9M\u00d6h6\u00be*\u00da\u00c3\f\u00fe\ro\u00a4\u00dcX\u00fb\u00e5\u0001*p`\u00e3 2\u008d\u000f\u0099=>J!;&Y\u00da!\u00b4\u0094p\u00fc\u00c13]\u0015\u00a6\u0090t\u0004OW\u00b7u\u0097\u00fb\u0080\u0010\u0000#\u00c1\"\u008d\u00a0\u00af\u00e4\u00d85\u00fci\u00c6\u0018\u00bc\t \u00e8\u00ba\u00ae5k\u00f7\u00f0\u00b3\u0084\u0018\u0094\u008e\u00cd4\u0088\u00ddAkTR\u0096\u00af\u00cb\u00e8\u00a3ei\u00a8q,g7\u0018L5\u00cb\u00f3c\u00b1\u0098pg\u0080\u00f9\u00bb\u00fcSSV\bEIL\u00ca\u0090\u00cbK(\u008e0)g\u0007\u0006,=hj;\u0095\bZ\u00fb XBUJ\u00ab\u00071\u0094\u00ba\f\u00d8\u0019b\u00cc2\u00a6\u00fc1\u00ef12?\u00f4\u001a\u0010\u00d0'\u00ffP]\u009c\u00e7\u0084\u00ee?\u00d0\u00cf\u00d5T\u00f1\u009a@2rP\u00b6iY\u00a6\u00ed\u00c4,\u008a\u0017\u0006\u0019\u0084\u001b\u00d9\u00c7\u00cd\u0081Q\u0091\u00d0\u00d6\u00d39\u00b8k\u00a4\u0082\u00bb\u00f0r\u001c\u00f3\u00fb\u00a8\u0007^\u00b2c\u00d8\u00b6\u000f\u001fz\ta\u00db\u008f\u0094\u00f4\r\u00f2[J\u00a0\u0015\u0092\u0094 \u00de\u0082\u00858\u00be\u0088I\u0013g\u00bco\u0015\u0082\u0000\u00d7y9|\tP\u00aer\u00c6\u00dc\u0006\u00eb\u00e8H^\u00a5\u00f6\u00c4@Uq\u00e7\u00d4\u00af\u00c2\u0080\u00b4\u000f\u0091\u00d4\u00ceC\u00aa\f\u0007+\u00de*\u00ae\u00b6'L\u00ba*Y\u00ba \u00e9\u00bd\u007f\u00a2\u00a5\u0002\u001c\u0015\u0010\u00fe\u0015\u0090\u00e8\u00a9\u001d\u00b6u\u0000S\u0011N\u00c7\u0019\u00e9\u00f3JX\u0002\u00ce\u0086\u0012t \u00aeU!\u00c8\u00fb\u00f1\u00b2\u00e0g0\u0080\u00e3\u0010\u0098Qe\u00a3\u00dc\u0006\u00df\u00cd\u0012n}q\u00a0\u00a3\u00f0\u0082\u00a0\u0082T \u001a\u00b8>\u00b8\u0098\u001d)\rF\u00f0!\u00da;\u00da\u00f3\u00137\u008f\u00c7s\u008c\u00f0\u00cb\u00ed\u00cbg)\u00c0.\u00c6{O(V\u00ea\u00da$\u00e3\u009b\u00eb4\u001e\fYuf\u00e3\u00cb\u00ea\u009d\u00f8w\u00ff\u00a0/M\u00acE\u0011\u0000\u00d0\u00aezE\u00c2\u00cc\u0096\u00f9\u0005`+\u00b0i";
                        var19_6 = "\u00c8.\u0088\u00ec\u000e\u001ao\u000f\u00ab_\u0006\u00dc\u0082\u00e4\u00ba\u00ef0G\u00df\u009e\u00bb\u00d4\u00aay\u00a5k\u00d0\u00eaY\u00e0>\u009d\u000e\u0015\u00eew|\u0084y\u009a\u00ae\u008a\u00b9M\u00d6h6\u00be*\u00da\u00c3\f\u00fe\ro\u00a4\u00dcX\u00fb\u00e5\u0001*p`\u00e3 2\u008d\u000f\u0099=>J!;&Y\u00da!\u00b4\u0094p\u00fc\u00c13]\u0015\u00a6\u0090t\u0004OW\u00b7u\u0097\u00fb\u0080\u0010\u0000#\u00c1\"\u008d\u00a0\u00af\u00e4\u00d85\u00fci\u00c6\u0018\u00bc\t \u00e8\u00ba\u00ae5k\u00f7\u00f0\u00b3\u0084\u0018\u0094\u008e\u00cd4\u0088\u00ddAkTR\u0096\u00af\u00cb\u00e8\u00a3ei\u00a8q,g7\u0018L5\u00cb\u00f3c\u00b1\u0098pg\u0080\u00f9\u00bb\u00fcSSV\bEIL\u00ca\u0090\u00cbK(\u008e0)g\u0007\u0006,=hj;\u0095\bZ\u00fb XBUJ\u00ab\u00071\u0094\u00ba\f\u00d8\u0019b\u00cc2\u00a6\u00fc1\u00ef12?\u00f4\u001a\u0010\u00d0'\u00ffP]\u009c\u00e7\u0084\u00ee?\u00d0\u00cf\u00d5T\u00f1\u009a@2rP\u00b6iY\u00a6\u00ed\u00c4,\u008a\u0017\u0006\u0019\u0084\u001b\u00d9\u00c7\u00cd\u0081Q\u0091\u00d0\u00d6\u00d39\u00b8k\u00a4\u0082\u00bb\u00f0r\u001c\u00f3\u00fb\u00a8\u0007^\u00b2c\u00d8\u00b6\u000f\u001fz\ta\u00db\u008f\u0094\u00f4\r\u00f2[J\u00a0\u0015\u0092\u0094 \u00de\u0082\u00858\u00be\u0088I\u0013g\u00bco\u0015\u0082\u0000\u00d7y9|\tP\u00aer\u00c6\u00dc\u0006\u00eb\u00e8H^\u00a5\u00f6\u00c4@Uq\u00e7\u00d4\u00af\u00c2\u0080\u00b4\u000f\u0091\u00d4\u00ceC\u00aa\f\u0007+\u00de*\u00ae\u00b6'L\u00ba*Y\u00ba \u00e9\u00bd\u007f\u00a2\u00a5\u0002\u001c\u0015\u0010\u00fe\u0015\u0090\u00e8\u00a9\u001d\u00b6u\u0000S\u0011N\u00c7\u0019\u00e9\u00f3JX\u0002\u00ce\u0086\u0012t \u00aeU!\u00c8\u00fb\u00f1\u00b2\u00e0g0\u0080\u00e3\u0010\u0098Qe\u00a3\u00dc\u0006\u00df\u00cd\u0012n}q\u00a0\u00a3\u00f0\u0082\u00a0\u0082T \u001a\u00b8>\u00b8\u0098\u001d)\rF\u00f0!\u00da;\u00da\u00f3\u00137\u008f\u00c7s\u008c\u00f0\u00cb\u00ed\u00cbg)\u00c0.\u00c6{O(V\u00ea\u00da$\u00e3\u009b\u00eb4\u001e\fYuf\u00e3\u00cb\u00ea\u009d\u00f8w\u00ff\u00a0/M\u00acE\u0011\u0000\u00d0\u00aezE\u00c2\u00cc\u0096\u00f9\u0005`+\u00b0i".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = 7I.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00ddE\u00fc\u0003\u0002\u00c1|\u00f8}\u001b\u00b7\u008f\u00fdk\raL\u0002\u00ea\u00ac\u0098\u0094\u00ce\u00dav\u00a1|\u00c4\u0005\u0013\u00c9|\u00d3\u00e1\n\u000e\u00de\u00ac\u001a\n83cq\u00bfM)m\u00faJ0\u0083\u0013\u00e3\u00fe\u00a5\u00e2\u00ea\u00e5\u00a0|\r\u00f7\u00a5\u0086Yf\u00e8s\u0011\u008e\u00e0\"X\u00a4+\n\u00e0\u0003\u00e8\u009a\u001a\u00cf\u00e9\u0089N4Xr\u001a\u00c1\u00e2~-\u0004E\f";
                            var19_6 = "\u00ddE\u00fc\u0003\u0002\u00c1|\u00f8}\u001b\u00b7\u008f\u00fdk\raL\u0002\u00ea\u00ac\u0098\u0094\u00ce\u00dav\u00a1|\u00c4\u0005\u0013\u00c9|\u00d3\u00e1\n\u000e\u00de\u00ac\u001a\n83cq\u00bfM)m\u00faJ0\u0083\u0013\u00e3\u00fe\u00a5\u00e2\u00ea\u00e5\u00a0|\r\u00f7\u00a5\u0086Yf\u00e8s\u0011\u008e\u00e0\"X\u00a4+\n\u00e0\u0003\u00e8\u009a\u001a\u00cf\u00e9\u0089N4Xr\u001a\u00c1\u00e2~-\u0004E\f".length();
                            var16_7 = 40;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = 7I.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var21_9 = var13_1.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                7I.b = var20_3;
                7I.c = new String[16];
                7I.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[2];
                var3_13 = 0;
                var4_14 = "\u00c0/\u00a4\u0013\u00cc\f\u00d9a c\u0019\u00d3\u00ads\u00de:";
                var5_15 = "\u00c0/\u00a4\u0013\u00cc\f\u00d9a c\u0019\u00d3\u00ads\u00de:".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        7I.e = var6_12;
        7I.f = new Integer[2];
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7I.class, 5149)) & byArray[i];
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43423))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7I.class, 5150));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26238)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26239)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26240), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26241));
            7I.c[n2] = 7I.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 7I.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26242)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26243)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26244)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43424))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7I.class, 5151));
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26245)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26246)), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26247), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7I.class, 5152))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7I.class, 5153))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7I.class, 5154))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7I.class, 5155));
            7I.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 7I.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26248)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26249)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26250)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 62;
            case 1 -> 46;
            case 2 -> 44;
            case 3 -> 40;
            case 4 -> 48;
            case 5 -> 53;
            case 6 -> 28;
            case 7 -> 34;
            case 8 -> 60;
            case 9 -> 59;
            case 10 -> 21;
            case 11 -> 45;
            case 12 -> 17;
            case 13 -> 14;
            case 14 -> 1;
            case 15 -> 23;
            case 16 -> 29;
            case 17 -> 12;
            case 18 -> 24;
            case 19 -> 4;
            case 20 -> 18;
            case 21 -> 43;
            case 22 -> 7;
            case 23 -> 52;
            case 24 -> 57;
            case 25 -> 51;
            case 26 -> 37;
            case 27 -> 6;
            case 28 -> 13;
            case 29 -> 49;
            case 30 -> 27;
            case 31 -> 42;
            case 32 -> 15;
            case 33 -> 36;
            case 34 -> 35;
            case 35 -> 61;
            case 36 -> 30;
            case 37 -> 47;
            case 38 -> 16;
            case 39 -> 56;
            case 40 -> 20;
            case 41 -> 11;
            case 42 -> 19;
            case 43 -> 8;
            case 44 -> 22;
            case 45 -> 5;
            case 46 -> 63;
            case 47 -> 39;
            case 48 -> 58;
            case 49 -> 54;
            case 50 -> 25;
            case 51 -> 50;
            case 52 -> 3;
            case 53 -> 41;
            case 54 -> 0;
            case 55 -> 26;
            case 56 -> 55;
            case 57 -> 9;
            case 58 -> 2;
            case 59 -> 38;
            case 60 -> 32;
            case 61 -> 31;
            case 62 -> 33;
            default -> 10;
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
        7I.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26251);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26252);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26253);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26254);
        objectArray[4] = Boolean.TYPE;
        7I.i[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26255);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26256);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26257);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26258);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26259);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26260);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26261);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26262);
        objectArray[12] = Void.TYPE;
        7I.i[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26263);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26264);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26265);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26266);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26267);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26268);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26269);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26270);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26271);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26272);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26273);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26274);
        objectArray[24] = Integer.TYPE;
        7I.i[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26275);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26276);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26277);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26278);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26279);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26280);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26281);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26282);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26283);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26284);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26285);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26286);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26287);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26288);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26289);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26290);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26291);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26292);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26293);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26294);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26295);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26296);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26297);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26298);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26299);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26300);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26301);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26302);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26303);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26304);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26305);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26306);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26307);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26308);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26309);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26310);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26311);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26312);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26313);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26314);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26315);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26316);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26317);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26318);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26319);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26320);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26321);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26322);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26323);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26324);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26325);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26326);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26327);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26328);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26329);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26330);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26331);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26332);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26333);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26334);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26335);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26336);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26337);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26338);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26339);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26340);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26341);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26342);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26343);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26344);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26345);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26346);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26347);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26348);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26349);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26350);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26351);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26352);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26353);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26354);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26355);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26356);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26357);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26358);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26359);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26360);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26361);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26362);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26363);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26364);
        Object[] objectArray2 = objectArray;
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26365);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 7I.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                7I.h[n] = clazz = Class.forName(i[n]);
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
        Field field = 7I.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 7I.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 7I.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = 7I.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 7I.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 7I.a(clazz3, string2, clazz2)) != null) {
                    7I.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 7I.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        7I.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26366))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 7I.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43425), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26367)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 7I.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 7I.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 7I.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = 7I.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 7I.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 7I.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        7I.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26368))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 7I.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43426), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 7I.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        7I.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26369))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 7I.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7I.class, 43427), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26370)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26371));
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
            if (c == 'S' || c == 'B' || c == 'M' || c == '\u00eb') {
                field = 7I.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'S' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'B' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 7I.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00b5' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'q' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26372)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26373)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26374)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 7I.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26375)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26376)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7I.class, 26377)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(7I.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(7I.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(7I.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

