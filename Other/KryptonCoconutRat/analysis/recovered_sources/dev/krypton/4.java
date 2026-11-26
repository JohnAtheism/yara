/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.krypton.1S;
import dev.krypton.2l;
import dev.krypton.3e;
import dev.krypton.9s;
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
import java.nio.charset.Charset;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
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
public class 4 {
    private static final String 1;
    private static final 3e 6;
    private static final Map 9;
    private static final Set 0;
    private static 9s 8;
    private static volatile boolean 3;
    private static final ExecutorService 2;
    private static String 5;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;
    private static transient /* synthetic */ String XcrdXfISZN = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 4() {
    }

    public static void 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String[] stringArray = (String[])objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18884))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18885));
        String[] stringArray2 = stringArray;
        int n = stringArray2.length;
        String string = 4.4();
        for (int i = 0; i < n; ++i) {
            String string2 = stringArray2[i];
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = 4.c("t", string2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18886)), (long)l);
            objectArray2[0] = l2;
            4.c("W", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18887)), (long)l);
            if (string == null) continue;
        }
    }

    /*
     * Unable to fully structure code
     */
    private static void 9(Object[] var0) {
        block21: {
            block18: {
                block20: {
                    block19: {
                        block17: {
                            var2_1 = (Long)var0[0];
                            var1_2 = (String)var0[1];
                            v0 = ((var2_1 = 4.a ^ var2_1) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18888))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18889));
                            var4_3 = v0 >>> 32;
                            var6_4 = (int)(v0 << 32 >>> 32);
                            var7_5 = 4.4();
                            try {
                                try {
                                    v1 = 4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18890)), (long)var2_1);
                                    if (var7_5 != null) break block17;
                                    if (v1 != false) break block18;
                                }
                                catch (RuntimeException v2) {
                                    throw 4.a(v2);
                                }
                                v1 = 4.c("t", var1_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18891)), (long)var2_1);
                            }
                            catch (RuntimeException v3) {
                                throw 4.a(v3);
                            }
                        }
                        try {
                            try {
                                v4 = var7_5;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18892)) >= var2_1) {
                                    if (v4 != null) break block19;
                                    if (v1 != false) break block18;
                                }
                                ** GOTO lbl41
                            }
                            catch (RuntimeException v5) {
                                throw 4.a(v5);
                            }
                            v1 = 4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18893)), (long)var2_1), (Object)var1_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18894)), (long)var2_1);
                        }
                        catch (RuntimeException v6) {
                            throw 4.a(v6);
                        }
                    }
                    try {
                        try {
                            v4 = var7_5;
lbl41:
                            // 2 sources

                            if (v4 != null) break block20;
                            if (v1 != false) break block18;
                        }
                        catch (RuntimeException v7) {
                            throw 4.a(v7);
                        }
                        v1 = 4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18895)), (long)var2_1), (Object)var1_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18896)), (long)var2_1);
                    }
                    catch (RuntimeException v8) {
                        throw 4.a(v8);
                    }
                }
                if (v1 != false) break block21;
            }
            return;
        }
        4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18897)), (long)var2_1), (Object)(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, 5(long java.lang.String int ), ()V)((long)var4_3, (String)var1_2, (int)var6_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18898)), (long)var2_1);
    }

    public static boolean 8(Object[] objectArray) {
        boolean bl;
        3e e;
        long l;
        block6: {
            3e e2;
            block7: {
                l = (Long)objectArray[1];
                String string = (String)objectArray[0];
                long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18899))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18900));
                String string2 = 4.4();
                e2 = (3e)((Object)4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18901)), (long)l), (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18902)), (long)l));
                try {
                    try {
                        e = e2;
                        if (string2 != null) break block6;
                        if (e != null) break block7;
                    }
                    catch (RuntimeException runtimeException) {
                        throw 4.a(runtimeException);
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = string;
                    objectArray2[0] = l2;
                    4.c("W", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18903)), (long)l);
                    return false;
                }
                catch (RuntimeException runtimeException) {
                    throw 4.a(runtimeException);
                }
            }
            e = e2;
        }
        try {
            bl = e != 4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18904)), (long)l);
        }
        catch (RuntimeException runtimeException) {
            throw 4.a(runtimeException);
        }
        return bl;
    }

    public static void 7(Object[] objectArray) {
        long l;
        3e e;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        long l8;
        long l9;
        long l10;
        long l11;
        long l12;
        double d2;
        2l l13;
        double d3;
        double d4;
        long l14;
        block25: {
            block26: {
                long l15;
                long l16;
                long l17;
                block27: {
                    block28: {
                        String string;
                        long l18;
                        long l19;
                        block29: {
                            block22: {
                                Object object;
                                block24: {
                                    block23: {
                                        3e e2;
                                        block20: {
                                            block21: {
                                                l14 = (Long)objectArray[5];
                                                String string2 = (String)objectArray[0];
                                                d4 = (Double)objectArray[2];
                                                d3 = (Double)objectArray[3];
                                                l13 = (2l)objectArray[4];
                                                d2 = (Double)objectArray[1];
                                                long l20 = l14 = a ^ l14;
                                                l12 = (l20 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18905))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18906));
                                                l19 = (l20 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18907))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18908));
                                                l11 = (l20 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18909))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18910));
                                                l10 = (l20 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18911))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18912));
                                                l18 = (l20 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18913))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18914));
                                                l9 = (l20 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18915))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18916));
                                                l8 = (l20 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18917))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18918));
                                                l7 = (l20 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18919))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18920));
                                                l6 = (l20 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18921))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18922));
                                                l17 = (l20 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18923))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18924));
                                                l5 = (l20 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18925))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18926));
                                                l4 = (l20 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18927))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18928));
                                                l3 = (l20 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18929))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18930));
                                                l2 = (l20 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18931))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18932));
                                                long l21 = (l20 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18933))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18934));
                                                string = 4.4();
                                                e = (3e)((Object)4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18935)), (long)l14), (Object)string2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18936)), (long)l14));
                                                try {
                                                    try {
                                                        e2 = e;
                                                        if (string != null) break block20;
                                                        if (e2 != null) break block21;
                                                    }
                                                    catch (RuntimeException runtimeException) {
                                                        throw 4.a(runtimeException);
                                                    }
                                                    Object[] objectArray2 = new Object[2];
                                                    objectArray2[1] = string2;
                                                    objectArray2[0] = l21;
                                                    4.c("W", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18937)), (long)l14);
                                                    return;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw 4.a(runtimeException);
                                                }
                                            }
                                            e2 = e;
                                        }
                                        try {
                                            try {
                                                try {
                                                    if (e2 == 4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18938)), (long)l14)) break block22;
                                                    double d5 = d3 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4.class, 1864));
                                                    object = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18939)) < l14 || string != null) break block23;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw 4.a(runtimeException);
                                                }
                                                if (object <= 0) break block22;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw 4.a(runtimeException);
                                            }
                                            object = 4.c("\u00d6", (Object)l13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18940)), (long)l14);
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw 4.a(runtimeException);
                                        }
                                    }
                                    try {
                                        try {
                                            if (string != null) break block24;
                                            if (object <= 0) break block22;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw 4.a(runtimeException);
                                        }
                                        object = 4.c("W", (double)(d2 + d4 + d3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18941)), (long)l14);
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw 4.a(runtimeException);
                                    }
                                }
                                if (object != false) break block29;
                            }
                            return;
                        }
                        try {
                            try {
                                l =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18942);
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18943)) < l14) break block25;
                                Object[] objectArray3 = new Object[5];
                                objectArray3[4] = d4 + d3;
                                objectArray3[3] = d2 + d3;
                                objectArray3[2] = d4;
                                objectArray3[1] = d2;
                                objectArray3[0] = l18;
                                4.c("t", (Object)4.c("N", (long)l, (long)l14), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18944)), (long)l14);
                                if (string != null) break block26;
                                l16 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18945);
                                l15 = l14;
                                if (l14 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18946))) break block27;
                                if (4.c("N", (long)l16, (long)l15) != null) break block28;
                            }
                            catch (RuntimeException runtimeException) {
                                throw 4.a(runtimeException);
                            }
                            4.c("\u00d4", (9s)new 9s(l19, (VertexFormat)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18947)), (long)l14), (VertexFormat.class_5596)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18948)), (long)l14), 4, (int)4.b("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4.class, 2118)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18949)) ^ l14))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18950)), (long)l14);
                        }
                        catch (RuntimeException runtimeException) {
                            throw 4.a(runtimeException);
                        }
                    }
                    l16 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18951);
                    l15 = l14;
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l17;
                4.c("t", (Object)4.c("N", (long)l16, (long)l15), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18952)), (long)l14);
            }
            l =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18953);
        }
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = l8;
        objectArray5[1] = d4;
        objectArray5[0] = d2;
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l8;
        objectArray6[1] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4.class, 1866);
        objectArray6[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4.class, 1865);
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l5;
        objectArray7[0] = l13;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l12;
        CallSite callSite = 4.c("t", (Object)4.c("t", (Object)4.c("t", (Object)4.c("t", (Object)4.c("N", (long)l, (long)l14), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18954)), (long)l14), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18955)), (long)l14), (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18956)), (long)l14), (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18957)), (long)l14);
        Object[] objectArray9 = new Object[3];
        objectArray9[2] = l8;
        objectArray9[1] = d4 + d3;
        objectArray9[0] = d2;
        Object[] objectArray10 = new Object[3];
        objectArray10[2] = l8;
        objectArray10[1] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4.class, 1868);
        objectArray10[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4.class, 1867);
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = l5;
        objectArray11[0] = l13;
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l12;
        CallSite callSite2 = 4.c("t", (Object)4.c("t", (Object)4.c("t", (Object)4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18958)), (long)l14), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18959)), (long)l14), (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18960)), (long)l14), (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18961)), (long)l14), (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18962)), (long)l14);
        Object[] objectArray13 = new Object[3];
        objectArray13[2] = l8;
        objectArray13[1] = d4 + d3;
        objectArray13[0] = d2 + d3;
        Object[] objectArray14 = new Object[3];
        objectArray14[2] = l8;
        objectArray14[1] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4.class, 1870);
        objectArray14[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4.class, 1869);
        Object[] objectArray15 = new Object[2];
        objectArray15[1] = l5;
        objectArray15[0] = l13;
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l12;
        CallSite callSite3 = 4.c("t", (Object)4.c("t", (Object)4.c("t", (Object)4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18963)), (long)l14), (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18964)), (long)l14), (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18965)), (long)l14), (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18966)), (long)l14), (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18967)), (long)l14);
        Object[] objectArray17 = new Object[3];
        objectArray17[2] = l8;
        objectArray17[1] = d4;
        objectArray17[0] = d2 + d3;
        Object[] objectArray18 = new Object[3];
        objectArray18[2] = l8;
        objectArray18[1] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4.class, 1872);
        objectArray18[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4.class, 1871);
        Object[] objectArray19 = new Object[2];
        objectArray19[1] = l5;
        objectArray19[0] = l13;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l12;
        CallSite callSite4 = 4.c("t", (Object)4.c("t", (Object)4.c("t", (Object)4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18968)), (long)l14), (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18969)), (long)l14), (Object)objectArray18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18970)), (long)l14), (Object)objectArray19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18971)), (long)l14), (Object)objectArray20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18972)), (long)l14);
        Object[] objectArray21 = new Object[5];
        objectArray21[4] = (int)callSite4;
        objectArray21[3] = l4;
        objectArray21[2] = (int)callSite3;
        objectArray21[1] = (int)callSite2;
        objectArray21[0] = (int)callSite;
        4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18973)), (long)l14), (Object)objectArray21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18974)), (long)l14);
        Object[] objectArray22 = new Object[1];
        objectArray22[0] = l11;
        4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18975)), (long)l14), (Object)objectArray22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18976)), (long)l14);
        Object[] objectArray23 = new Object[1];
        objectArray23[0] = l10;
        Object[] objectArray24 = new Object[2];
        objectArray24[1] = 4.c("t", (Object)4.c("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18978)), (long)l14), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18979)), (long)l14);
        objectArray24[0] = l3;
        Object[] objectArray25 = new Object[2];
        objectArray25[1] = 4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18981)), (long)l14);
        objectArray25[0] = l9;
        Object[] objectArray26 = new Object[2];
        objectArray26[1] = 4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18983)), (long)l14);
        objectArray26[0] = l2;
        Object[] objectArray27 = new Object[4];
        objectArray27[3] = 4.c("t", (Object)4.c("\u00d6", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18988)), (long)l14), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18989)), (long)l14);
        objectArray27[2] = 4.c("t", (Object)4.c("\u00d6", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18986)), (long)l14), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18987)), (long)l14);
        objectArray27[1] = 4.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4.class, 2119)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18985)) ^ l14));
        objectArray27[0] = l6;
        Object[] objectArray28 = new Object[1];
        objectArray28[0] = l7;
        4.c("t", (Object)4.c("t", (Object)4.c("t", (Object)4.c("t", (Object)4.c("t", (Object)4.c("W", (Object)objectArray23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18977)), (long)l14), (Object)objectArray24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18980)), (long)l14), (Object)objectArray25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18982)), (long)l14), (Object)objectArray26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18984)), (long)l14), (Object)objectArray27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18990)), (long)l14), (Object)objectArray28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18991)), (long)l14);
    }

    public static void 8(Object[] objectArray) {
        block8: {
            long l = (Long)objectArray[0];
            l = a ^ l;
            4.c("\u00d4", (boolean)4.b("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4.class, 2120)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18992)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18993)), (long)l);
            4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18994)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18995)), (long)l);
            CallSite callSite = 4.c("t", (Object)4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18996)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18997)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18998)), (long)l);
            String string = 4.4();
            while (4.c("t", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 18999)), (long)l) != false) {
                block10: {
                    3e e;
                    block9: {
                        3e e2 = (3e)((Object)4.c("t", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19000)), (long)l));
                        try {
                            try {
                                try {
                                    if (string != null) break block8;
                                    e = e2;
                                    if (string != null) break block9;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw 4.a(runtimeException);
                                }
                                if (4.c("\u00d6", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19001)), (long)l) == null) break block10;
                            }
                            catch (RuntimeException runtimeException) {
                                throw 4.a(runtimeException);
                            }
                            e = e2;
                        }
                        catch (RuntimeException runtimeException) {
                            throw 4.a(runtimeException);
                        }
                    }
                    4.c("t", (Object)4.c("\u00d6", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19002)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19003)), (long)l);
                }
                if (string == null) continue;
            }
            if (l < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19004))) {
                4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19005)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19006)), (long)l);
                4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19007)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19008)), (long)l);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void 5(long l, String string, int n) {
        long l2;
        long l3 = l2 = (l << 32 | (long)n << 32 >>> 32) ^ a;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19009))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19010));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19011))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19012));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19013))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19014));
        long l7 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19015))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19016));
        String string2 = 4.4();
        Object[] objectArray = new Object[3];
        objectArray[2] = string;
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10199);
        objectArray[0] = l4;
        CallSite callSite = 4.c("W", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19017)), (long)l2);
        if (string2 != null) return;
        try {
            block5: {
                block4: {
                    CallSite callSite2 = callSite;
                    if (n < 0) break block4;
                    if (callSite2 != null) break block5;
                    callSite2 = 4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19018)), (long)l2), (Object)string, (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19019)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19020)), (long)l2);
                }
                4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19021)), (long)l2), (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19022)), (long)l2);
                return;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = new String((byte[])callSite, (Charset)((Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19023)), (long)l2)));
            objectArray2[0] = l5;
            CallSite callSite3 = 4.c("W", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19024)), (long)l2);
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = (int)4.b("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4.class, 2121)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19026)) ^ l2));
            objectArray3[2] = (int)4.b("d", (int)111, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19025)) ^ l2));
            objectArray3[1] = callSite3;
            objectArray3[0] = l7;
            CallSite callSite4 = 4.c("W", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19027)), (long)l2);
            4.c("t", (Object)4.c("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19028)), (long)l2), () -> 4.6(string, l6, (byte[])callSite4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19029)), (long)l2);
            return;
        }
        catch (Exception exception) {
            4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19030)), (long)l2), (Object)string, (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19031)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19032)), (long)l2);
            4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19033)), (long)l2), (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19034)), (long)l2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    private static void 6(String string, long l, byte[] byArray) {
        block26: {
            1S s;
            String string2;
            block27: {
                long l2;
                long l3;
                block23: {
                    block25: {
                        1S s2;
                        block24: {
                            block22: {
                                CallSite callSite;
                                block21: {
                                    long l4 = l = a ^ l;
                                    l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19035))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19036));
                                    l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19037))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19038));
                                    string2 = 4.4();
                                    s = null;
                                    callSite = 4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19039)), (long)l);
                                    if (string2 != null) break block21;
                                    try {
                                        block31: {
                                            if (callSite != false) break block22;
                                            break block31;
                                            catch (RuntimeException runtimeException) {
                                                throw 4.a(runtimeException);
                                            }
                                        }
                                        callSite = 4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19040)), (long)l), (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19041)), (long)l);
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw 4.a(runtimeException);
                                    }
                                }
                                if (callSite == false) break block23;
                            }
                            try {
                                s2 = s;
                                if (string2 != null) break block24;
                                if (s2 == null) break block25;
                            }
                            catch (RuntimeException runtimeException) {
                                throw 4.a(runtimeException);
                            }
                            s2 = s;
                        }
                        4.c("t", s2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19042)), (long)l);
                    }
                    4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19043)), (long)l), (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19044)), (long)l);
                    return;
                }
                s = new 1S((int)4.b("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4.class, 2122)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19045)) ^ l)), (int)4.b("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4.class, 2123)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19046)) ^ l)), (TextureFormat)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19047)), (long)l), l2, (FilterMode)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19048)), (long)l), (FilterMode)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19049)), (long)l));
                Object[] objectArray = new Object[2];
                objectArray[1] = l3;
                objectArray[0] = byArray;
                4.c("t", (Object)((Object)s), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19050)), (long)l);
                4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19051)), (long)l), (Object)string, (Object)new 3e(s), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19052)), (long)l);
                s = null;
                if (string2 != null) break block26;
                try {
                    1S s3 = s;
                    if (l <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19053))) {
                        if (s3 == null) break block27;
                        s3 = s;
                    }
                    4.c("t", (Object)((Object)s3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19054)), (long)l);
                }
                catch (RuntimeException runtimeException) {
                    throw 4.a(runtimeException);
                }
            }
            4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19055)), (long)l), (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19056)), (long)l);
            break block26;
            catch (RuntimeException runtimeException) {
                long l5;
                block28: {
                    block29: {
                        try {
                            if (l < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19057))) {
                                if (string2 != null) break block26;
                                l5 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19058);
                                if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19059))) break block28;
                                4.c("t", (Object)4.c("N", (long)l5, (long)l), (Object)string, (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19060)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19061)), (long)l);
                            }
                            if (s == null) break block29;
                        }
                        catch (Throwable throwable) {
                            if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19065)) || string2 == null) {
                                block30: {
                                    try {
                                        1S s4 = s;
                                        if (l <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19066))) {
                                            if (s4 == null) break block30;
                                            s4 = s;
                                        }
                                        4.c("t", s4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19067)), (long)l);
                                    }
                                    catch (RuntimeException runtimeException2) {
                                        throw 4.a(runtimeException2);
                                    }
                                }
                                4.c("t", (Object)4.c("N", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19068)), (long)l), (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19069)), (long)l);
                            }
                            throw throwable;
                        }
                        4.c("t", s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19062)), (long)l);
                    }
                    l5 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19063);
                }
                4.c("t", (Object)4.c("N", (long)l5, (long)l), (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19064)), (long)l);
            }
        }
    }

    private static Thread 0(long l, Runnable runnable) {
        l = a ^ l;
        Thread thread = new Thread(runnable, (String)((Object)4.a("w", (int)240, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19070)) ^ l))));
        4.c("t", (Object)thread, (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19071)), (long)l);
        return thread;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    4.a = dev.krypton.d.a(-5829725040498500415L, 7104663587865956425L, MethodHandles.lookup().lookupClass()).a(68022576844942L);
                    var20 = 4.a ^ 7896446006942L;
                    var22_1 = (var20 ^ 4615564538597976592L) & -5214465299539179555L;
                    4.h = new Object[121];
                    4.i = new String[121];
                    4.a();
                    4.d = new HashMap<K, V>(13);
                    4.4(null);
                    var11_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var20 >>> 56);
                    for (var12_3 = 1; var12_3 < 8; ++var12_3) {
                        v2 = v2;
                        v2[var12_3] = (byte)(var20 << var12_3 * 8 >>> 56);
                    }
                    var11_2.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var18_4 = new String[3];
                    var16_5 = 0;
                    var15_6 = "\u00fe\u009e\u009c\u008c\u0013\u0007n\u0005{J\u001dl\u00e5(]\u00e9\u00c7\u00b8\u0091\u0098X\u001a7\u0001\u00ce\u0088>\u00a0/\u00a3\u00d2\u00b6\u0087n\u008c\u0019_x\u00a7\r(Q:j\u00ab\u00c3\u00a5\u00e8\u000f\u00df\f:G\u00dbh\u0014\u00a8\u00c9#<\u00e0j\u0016\u00aa\u00da0\u0006m\u00aa\u0019\u0088-\u0007\\\u00c2\u00b5\u00b1\r,8\u00f9\u0018)\u00ae\u00c3\u007fR\u0094>\u0010\u00c7\u00f6\u00e3\u00acgb\u0097\u0013\u00fe\u00a1\u00edC%\u00f1\n\u0011";
                    var17_7 = "\u00fe\u009e\u009c\u008c\u0013\u0007n\u0005{J\u001dl\u00e5(]\u00e9\u00c7\u00b8\u0091\u0098X\u001a7\u0001\u00ce\u0088>\u00a0/\u00a3\u00d2\u00b6\u0087n\u008c\u0019_x\u00a7\r(Q:j\u00ab\u00c3\u00a5\u00e8\u000f\u00df\f:G\u00dbh\u0014\u00a8\u00c9#<\u00e0j\u0016\u00aa\u00da0\u0006m\u00aa\u0019\u0088-\u0007\\\u00c2\u00b5\u00b1\r,8\u00f9\u0018)\u00ae\u00c3\u007fR\u0094>\u0010\u00c7\u00f6\u00e3\u00acgb\u0097\u0013\u00fe\u00a1\u00edC%\u00f1\n\u0011".length();
                    var14_8 = 40;
                    var13_9 = -1;
lbl26:
                    // 2 sources

                    while (true) {
                        continue;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var18_4[var16_5++] = 4.a(var19_10).intern();
                        if ((var13_9 += var14_8) < var17_7) {
                            var14_8 = var15_6.charAt(var13_9);
                            ** continue;
                        }
                        break block12;
                        break;
                    }
                    v3 = ++var13_9;
                    var19_10 = var11_2.doFinal(var15_6.substring(v3, v3 + var14_8).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                4.b = var18_4;
                4.c = new String[3];
                4.1 = 4.a("w", (int)10770, (long)(8601606317806047782L ^ var20));
                4.g = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                v4 = SecretKeyFactory.getInstance("DES");
                v5 = new byte[8];
                v6 = v5;
                v5[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    v6 = v6;
                    v6[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(2, (Key)v4.generateSecret(new DESKeySpec(v6)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[5];
                var3_14 = 0;
                var4_15 = "\u00c7|\u00ab*XEi\u00ab\u00b7\u00eb\u0013\u0089\u0087p\u0010!9lc\u00c7\u00f4~\u00cd\u0089";
                var5_16 = "\u00c7|\u00ab*XEi\u00ab\u00b7\u00eb\u0013\u0089\u0087p\u0010!9lc\u00c7\u00f4~\u00cd\u0089".length();
                var2_17 = 0;
                while (true) {
                    var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                    v7 = var6_13;
                    v8 = var3_14++;
                    v9 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[2] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v10 = -1;
                    break block13;
                    break;
                }
lbl65:
                // 1 sources

                while (true) {
                    v7[v8] = v11;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = ".~<0m\u0099\b\u00b4-\u0019Qj\u00d0G\u0018\b";
                    var5_16 = ".~<0m\u0099\b\u00b4-\u0019Qj\u00d0G\u0018\b".length();
                    var2_17 = 0;
                    while (true) {
                        var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                        v7 = var6_13;
                        v8 = var3_14++;
                        v9 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[2] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v10 = 0;
                        break block13;
                        break;
                    }
                    break;
                }
lbl78:
                // 1 sources

                while (true) {
                    v7[v8] = v11;
                    if (var2_17 < var5_16) ** continue;
                    break block14;
                    break;
                }
            }
            var8_19 = v9;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            v11 = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[2] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
            switch (v10) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl91:
                // 1 sources

                ** continue;
            }
        }
        4.e = var6_13;
        4.f = new Integer[5];
        4.6 = new 3e(null);
        4.9 = new ConcurrentHashMap<K, V>();
        4.0 = 4.c("W", (long)-2480274058992343625L, (long)var20);
        4.2 = 4.c("W", (Object)(ThreadFactory)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Runnable;)Ljava/lang/Thread;, 0(long java.lang.Runnable ), (Ljava/lang/Runnable;)Ljava/lang/Thread;)((long)var22_1), (long)-2477477520282260781L, (long)var20);
    }

    public static void 4(String string) {
        5 = string;
    }

    public static String 4() {
        return 5;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4.class, 2124)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19072))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4.class, 2125));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10200)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10201)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10202), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10203));
            4.c[n2] = 4.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 4.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10204)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10205)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10206)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19073))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4.class, 2126));
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10207)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10208)), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10209), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4.class, 2127))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4.class, 2128))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4.class, 2129))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4.class, 2130));
            4.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 4.b(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10210)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10211)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10212)) + methodType.toString(), exception);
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
            case 0 -> 33;
            case 1 -> 8;
            case 2 -> 21;
            case 3 -> 49;
            case 4 -> 47;
            case 5 -> 10;
            case 6 -> 12;
            case 7 -> 61;
            case 8 -> 22;
            case 9 -> 2;
            case 10 -> 51;
            case 11 -> 4;
            case 12 -> 11;
            case 13 -> 35;
            case 14 -> 55;
            case 15 -> 3;
            case 16 -> 34;
            case 17 -> 0;
            case 18 -> 36;
            case 19 -> 54;
            case 20 -> 5;
            case 21 -> 60;
            case 22 -> 14;
            case 23 -> 13;
            case 24 -> 59;
            case 25 -> 50;
            case 26 -> 30;
            case 27 -> 46;
            case 28 -> 28;
            case 29 -> 6;
            case 30 -> 18;
            case 31 -> 38;
            case 32 -> 31;
            case 33 -> 48;
            case 34 -> 63;
            case 35 -> 58;
            case 36 -> 45;
            case 37 -> 1;
            case 38 -> 9;
            case 39 -> 17;
            case 40 -> 40;
            case 41 -> 44;
            case 42 -> 56;
            case 43 -> 26;
            case 44 -> 25;
            case 45 -> 62;
            case 46 -> 7;
            case 47 -> 19;
            case 48 -> 53;
            case 49 -> 41;
            case 50 -> 37;
            case 51 -> 39;
            case 52 -> 27;
            case 53 -> 43;
            case 54 -> 24;
            case 55 -> 57;
            case 56 -> 16;
            case 57 -> 42;
            case 58 -> 20;
            case 59 -> 52;
            case 60 -> 23;
            case 61 -> 15;
            case 62 -> 29;
            default -> 32;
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
        4.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10213);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10214);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10215);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10216);
        objectArray[4] = Boolean.TYPE;
        4.i[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10217);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10218);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10219);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10220);
        objectArray[8] = Void.TYPE;
        4.i[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10221);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10222);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10223);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10224);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10225);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10226);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10227);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10228);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10229);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10230);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10231);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10232);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10233);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10234);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10235);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10236);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10237);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10238);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10239);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10240);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10241);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10242);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10243);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10244);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10245);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10246);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10247);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10248);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10249);
        objectArray[37] = Integer.TYPE;
        4.i[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10250);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10251);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10252);
        objectArray[40] = Double.TYPE;
        4.i[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10253);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10254);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10255);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10256);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10257);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10258);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10259);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10260);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10261);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10262);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10263);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10264);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10265);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10266);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10267);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10268);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10269);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10270);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10271);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10272);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10273);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10274);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10275);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10276);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10277);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10278);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10279);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10280);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10281);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10282);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10283);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10284);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10285);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10286);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10287);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10288);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10289);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10290);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10291);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10292);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10293);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10294);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10295);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10296);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10297);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10298);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10299);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10300);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10301);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10302);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10303);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10304);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10305);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10306);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10307);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10308);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10309);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10310);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10311);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10312);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10313);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10314);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10315);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10316);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10317);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10318);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10319);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10320);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10321);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10322);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10323);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10324);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10325);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10326);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10327);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10328);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10329);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10330);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10331);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10332);
        Object[] objectArray2 = objectArray;
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10333);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 4.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                4.h[n] = clazz = Class.forName(i[n]);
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
        Field field = 4.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 4.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 4.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = 4.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 4.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 4.a(clazz3, string2, clazz2)) != null) {
                    4.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 4.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        4.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10334))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 4.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19074), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10335)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 4.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 4.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 4.a(l, l2);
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
                clazz3 = 4.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 4.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 4.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        4.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10336))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 4.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19075), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 4.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        4.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10337))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 4.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4.class, 19076), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10338)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10339));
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
            if (c == '\u00d6' || c == 'D' || c == 'N' || c == '\u00d4') {
                field = 4.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d6' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'D' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'N' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 4.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 't' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'W' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10340)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10341)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10342)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 4.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10343)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10344)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4.class, 10345)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(4.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(4.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(4.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

