/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.2H;
import dev.krypton.2Q;
import dev.krypton.4G;
import dev.krypton.6e;
import dev.krypton.Constants;
import dev.krypton.d;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.http.HttpClient;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1011;
import net.minecraft.class_2960;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 3v {
    private static final int 3C;
    private final HttpClient 6;
    private String 0;
    private String 3Q;
    private String 8;
    private class_2960 2;
    private class_2960 9;
    private long 3U;
    private long 7;
    private long 1;
    private long 5;
    private int 4;
    private int 3Y;
    private boolean 3;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final long[] h;
    private static final Long[] i;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;
    private static transient /* synthetic */ String sZfAJESgrF = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 3v(long l) {
        l = a ^ l;
        this.6 = 3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)3v.d("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18433)), (long)l), (Object)3v.d("G", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18434)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18435)), (long)l), (Object)3v.d("\u00fe", (long)3v.c("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2071)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18436)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18437)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18438)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18439)), (long)l);
        3v.d("\u00d1", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9869)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18440)), (long)l);
        3v.d("\u00d1", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9870)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18441)), (long)l);
        3v.d("\u00d1", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9871)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18442)), (long)l);
        3v.d("\u00d1", (Object)this, (long)3v.c("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2072)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18443)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18444)), (long)l);
        3v.d("\u00d1", (Object)this, (long)3v.c("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2073)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18445)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18446)), (long)l);
    }

    public void 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        3v.d("\u00d1", (Object)this, (boolean)3v.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2074)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18447)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18448)), (long)l);
    }

    public void 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18449))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18450));
        3v.d("\u00d1", (Object)this, (boolean)3v.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2075)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18451)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18452)), (long)l);
        3v v = this;
        3v.d("\u00d1", (Object)v, (long)(3v.d("\u00ec", (Object)v, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18453)), (long)l) + 1L), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18454)), (long)l);
        3v.d("\u00d1", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9872)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18455)), (long)l);
        3v.d("\u00d1", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9873)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18456)), (long)l);
        3v.d("\u00d1", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9874)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18457)), (long)l);
        3v.d("\u00d1", (Object)this, (long)3v.c("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2076)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18458)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18459)), (long)l);
        3v.d("\u00d1", (Object)this, (long)3v.c("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2077)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18460)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18461)), (long)l);
        3v.d("\u00d1", (Object)this, (int)3v.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2078)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18462)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18463)), (long)l);
        3v.d("\u00d1", (Object)this, (long)3v.c("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2079)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18464)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18465)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        3v.d("\u00f2", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18466)), (long)l);
    }

    public void 4(Object[] objectArray) {
        long l = (Long)objectArray[3];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18467))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18468));
        3v v = this;
        3v.d("\u00d1", (Object)v, (long)(3v.d("\u00ec", (Object)v, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18469)), (long)l) + 1L), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18470)), (long)l);
        3v.d("\u00d1", (Object)this, (String)((String)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18471)), (long)l);
        3v.d("\u00d1", (Object)this, (String)((String)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18472)), (long)l);
        3v.d("\u00d1", (Object)this, (String)((String)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18473)), (long)l);
        3v.d("\u00d1", (Object)this, (long)3v.c("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2080)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18474)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18475)), (long)l);
        3v.d("\u00d1", (Object)this, (long)3v.c("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2081)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18476)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18477)), (long)l);
        3v.d("\u00d1", (Object)this, (int)3v.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2082)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18478)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18479)), (long)l);
        3v.d("\u00d1", (Object)this, (long)3v.c("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2083)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18480)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18481)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        3v.d("\u00f2", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18482)), (long)l);
    }

    public class_2960 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18483)), (long)l);
    }

    public class_2960 6(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18484)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    public void 1(Object[] var1_1) {
        block33: {
            block32: {
                block31: {
                    block30: {
                        block29: {
                            block28: {
                                var2_2 = (Long)var1_1[0];
                                var4_3 = ((var2_2 = 3v.a ^ var2_2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18485))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18486));
                                var6_4 = 2H.1();
                                var7_5 = 3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18487)), (long)var2_2);
                                try {
                                    try {
                                        v0 = this;
                                        if (var6_4 == 0) break block28;
                                        if (3v.d("\u00ec", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18488)), (long)var2_2) != false) {
                                        }
                                        ** GOTO lbl83
                                    }
                                    catch (2Q v1) {
                                        throw 3v.a(v1);
                                    }
                                    v0 = this;
                                }
                                catch (2Q v2) {
                                    throw 3v.a(v2);
                                }
                            }
                            try {
                                try {
                                    v3 = var6_4;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18489)) <= var2_2) ** GOTO lbl39
                                    if (v3 == 0) break block29;
                                    if (3v.d("\u00ec", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18490)), (long)var2_2) == null) {
                                    }
                                    ** GOTO lbl83
                                }
                                catch (2Q v4) {
                                    throw 3v.a(v4);
                                }
                                v0 = this;
                            }
                            catch (2Q v5) {
                                throw 3v.a(v5);
                            }
                        }
                        try {
                            try {
                                v3 = var6_4;
lbl39:
                                // 2 sources

                                if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18491))) ** GOTO lbl54
                                if (v3 == 0) break block30;
                                if (3v.d("\u00f2", (Object)3v.d("\u00ec", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18492)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18493)), (long)var2_2) == false) {
                                }
                                ** GOTO lbl83
                            }
                            catch (2Q v6) {
                                throw 3v.a(v6);
                            }
                            v0 = this;
                        }
                        catch (2Q v7) {
                            throw 3v.a(v7);
                        }
                    }
                    try {
                        try {
                            v3 = var6_4;
lbl54:
                            // 2 sources

                            if (v3 == 0) break block31;
                            if (3v.d("\u00ec", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18494)), (long)var2_2) < 3) {
                            }
                            ** GOTO lbl83
                        }
                        catch (2Q v8) {
                            throw 3v.a(v8);
                        }
                        v0 = this;
                    }
                    catch (2Q v9) {
                        throw 3v.a(v9);
                    }
                }
                try {
                    try {
                        v10 = 3v.d("\u00ec", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18495)), (long)var2_2);
                        v11 = var7_5;
                        if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18496)) || var6_4 == 0) break block32;
                        if (v10 != v11) {
                        }
                        ** GOTO lbl83
                    }
                    catch (2Q v12) {
                        throw 3v.a(v12);
                    }
                    v10 = 3v.d("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18497)), (long)var2_2);
                    v11 = 3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18498)), (long)var2_2);
                }
                catch (2Q v13) {
                    throw 3v.a(v13);
                }
            }
            try {
                if (v10 >= v11) break block33;
lbl83:
                // 6 sources

                return;
            }
            catch (2Q v14) {
                throw 3v.a(v14);
            }
        }
        3v.d("\u00d1", (Object)this, (long)var7_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18499)), (long)var2_2);
        v15 = this;
        3v.d("\u00d1", (Object)v15, (int)(3v.d("\u00ec", (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18500)), (long)var2_2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18501)), (long)var2_2);
        var9_6 = 3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18502)), (long)var2_2);
        var10_7 = 3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18503)), (long)var2_2);
        var11_8 = 3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18504)), (long)var2_2);
        3v.d("\u00fe", (Object)(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, 9(long java.lang.String java.lang.String java.lang.String long ), ()V)((3v)this, (long)var4_3, (String)var9_6, (String)var10_7, (String)var11_8, (long)var7_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18505)), (long)var2_2);
    }

    public void 9_(Object[] objectArray) {
        long l;
        6e e;
        long l2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    l2 = (Long)objectArray[0];
                    e = (6e)objectArray[1];
                    l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18506))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18507));
                    int n = 2H.5();
                    try {
                        try {
                            callSite = 3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18508)), (long)l2);
                            if (n != 0) break block6;
                            if (callSite == false) break block7;
                        }
                        catch (2Q q) {
                            throw 3v.a(q);
                        }
                        callSite = 3v.d("\u00f2", (Object)e, (Object)3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18509)), (long)l2), (Object)3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18510)), (long)l2), (Object)3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18511)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18512)), (long)l2);
                    }
                    catch (2Q q) {
                        throw 3v.a(q);
                    }
                }
                if (callSite != false) break block8;
            }
            return;
        }
        CallSite callSite = 3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18513)), (long)l2);
        3v.d("\u00fe", () -> this.8(e, l, (long)callSite), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18514)), (long)l2);
    }

    private void 6(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (Long)objectArray[1];
        l2 = a ^ l2;
        try {
            if (l == 3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18515)), (long)l2)) {
                3v.d("\u00d1", (Object)this, (long)3v.c("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2084)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18516)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18517)), (long)l2);
                3v.d("\u00d1", (Object)this, (long)(3v.d("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18518)), (long)l2) + 3v.d("\u00f2", (Object)3v.d("G", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18519)), (long)l2), (long)((long)3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18520)), (long)l2) * 3v.c("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2085)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18521)) ^ l2))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18522)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18523)), (long)l2);
            }
        }
        catch (2Q q) {
            throw 3v.a(q);
        }
    }

    private void 3(Object[] objectArray) {
        String string = (String)objectArray[2];
        String string2 = (String)objectArray[0];
        String string3 = (String)objectArray[1];
        long l = (Long)objectArray[4];
        long l2 = (Long)objectArray[3];
        long l3 = l = a ^ l;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18524))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18525));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18526))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18527));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18528))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18529));
        int n = 2H.1();
        try {
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l5;
            objectArray2[1] = false;
            objectArray2[0] = l2;
            if (3v.d("\u00f2", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18530)), (long)l) == false) {
                return;
            }
        }
        catch (Exception exception) {
            throw 3v.a(exception);
        }
        try {
            CallSite callSite;
            String string4;
            String string5;
            String string6;
            long l7;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = string2;
            objectArray3[0] = l4;
            CallSite callSite2 = 3v.d("\u00fe", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18531)), (long)l);
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = string3;
            objectArray4[0] = l4;
            CallSite callSite3 = 3v.d("\u00fe", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18532)), (long)l);
            CallSite callSite4 = 3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)new StringBuilder(), (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18533)), (long)l), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9875)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18534)), (long)l), (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18535)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18536)), (long)l);
            3v v = this;
            CallSite callSite5 = callSite4;
            String string7 = string2;
            if (n != 0) {
                l7 = l2;
                string6 = string;
                string5 = string3;
                string4 = string7;
                callSite = callSite5;
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18537)) >= l) {
                    Object[] objectArray5 = new Object[6];
                    objectArray5[5] = l7;
                    objectArray5[4] = string6;
                    objectArray5[3] = string5;
                    objectArray5[2] = string4;
                    objectArray5[1] = callSite;
                    objectArray5[0] = l6;
                    if (3v.d("\u00f2", (Object)v, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18538)), (long)l) != false) {
                        return;
                    }
                    v = this;
                }
                callSite5 = callSite2;
                string7 = string2;
            }
            l7 = l2;
            string6 = string;
            string5 = string3;
            string4 = string7;
            callSite = callSite5;
            Object[] objectArray6 = new Object[6];
            objectArray6[5] = l7;
            objectArray6[4] = string6;
            objectArray6[3] = string5;
            objectArray6[2] = string4;
            objectArray6[1] = callSite;
            objectArray6[0] = l6;
            3v.d("\u00f2", (Object)v, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18539)), (long)l);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private boolean 1(Object[] objectArray) throws Exception {
        CallSite callSite;
        boolean bl;
        long l;
        long l2;
        String string;
        long l3;
        long l4;
        String string2;
        String string3;
        block13: {
            CallSite callSite2;
            long l5;
            block14: {
                CallSite callSite3;
                block15: {
                    block12: {
                        Object object;
                        block11: {
                            string3 = (String)objectArray[4];
                            string2 = (String)objectArray[3];
                            l4 = (Long)objectArray[5];
                            l3 = (Long)objectArray[0];
                            string = (String)objectArray[2];
                            long l6 = l3 = a ^ l3;
                            l2 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18540))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18541));
                            l = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18542))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18543));
                            long l7 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18544))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18545));
                            bl = 2H.1();
                            try {
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = l7;
                                objectArray2[1] = false;
                                objectArray2[0] = l4;
                                object = 3v.d("\u00f2", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18546)), (long)l3);
                                if (!bl) break block11;
                                if (object != false) break block12;
                            }
                            catch (Exception exception) {
                                throw 3v.a(exception);
                            }
                            object = true;
                        }
                        return (boolean)object;
                    }
                    CallSite callSite4 = 3v.d("\u00fe", (String)objectArray[1], (Object)3v.d("G", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18547)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18548)), (long)l3);
                    CallSite callSite5 = 3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)3v.d("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18549)), (long)l3), (Object)3v.d("\u00fe", (Object)3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)new StringBuilder(), (Object)3v.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2086)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18550)) ^ l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18551)), (long)l3), (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18552)), (long)l3), (Object)3v.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2087)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18553)) ^ l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18554)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18555)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18556)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18557)), (long)l3), (Object)3v.d("\u00fe", (long)3v.c("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2088)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18558)) ^ l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18559)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18560)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18561)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18562)), (long)l3);
                    callSite3 = 3v.d("\u00f2", (Object)3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18563)), (long)l3), (Object)callSite5, (Object)3v.d("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18564)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18565)), (long)l3);
                    try {
                        try {
                            callSite = callSite3;
                            if (!bl) break block13;
                            l5 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18566);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18567)) < l3) break block14;
                            if (3v.d("\u00f2", (Object)callSite, (long)l5, (long)l3) == 3v.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2089)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18568)) ^ l3))) break block15;
                        }
                        catch (Exception exception) {
                            throw 3v.a(exception);
                        }
                        return true;
                    }
                    catch (Exception exception) {
                        throw 3v.a(exception);
                    }
                }
                callSite2 = callSite3;
                l5 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18569);
            }
            callSite = 3v.d("\u00f2", (Object)callSite2, (long)l5, (long)l3);
        }
        CallSite callSite6 = 3v.d("\u00f2", (Object)3v.d("\u00fe", (String)((Object)callSite), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18570)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18571)), (long)l3);
        boolean bl2 = bl;
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = string3;
        objectArray3[3] = string2;
        objectArray3[2] = string;
        objectArray3[1] = 3v.d("\u00f2", (Object)callSite6, (Object)3v.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2090)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18572)) ^ l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18573)), (long)l3);
        objectArray3[0] = l2;
        CallSite callSite7 = 3v.d("\u00fe", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18574)), (long)l3);
        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18575)) >= l3) {
            block16: {
                block17: {
                    try {
                        try {
                            if (!bl2) break block16;
                            if (callSite7 != null) break block17;
                        }
                        catch (Exception exception) {
                            throw 3v.a(exception);
                        }
                        return false;
                    }
                    catch (Exception exception) {
                        throw 3v.a(exception);
                    }
                }
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = l4;
                objectArray4[1] = 3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)callSite7, (Object)3v.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2091)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18576)) ^ l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18577)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18578)), (long)l3), (Object)3v.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2092)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18579)) ^ l3)), (Object)3v.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2093)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18580)) ^ l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18581)), (long)l3);
                objectArray4[0] = l;
                3v.d("\u00f2", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18582)), (long)l3);
            }
            bl2 = true;
        }
        return bl2;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 7(Object[] var1_1) {
        block21: {
            var5_2 = (Long)var1_1[0];
            var2_3 = (Long)var1_1[2];
            v0 = var5_2 = 3v.a ^ var5_2;
            var7_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18583))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18584));
            var9_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18585))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18586));
            var11_6 = 2H.5();
            try {
                v1 = new Object[3];
                v1[2] = var9_5;
                v1[1] = false;
                v1[0] = var2_3;
                if (3v.d("\u00f2", (Object)this, (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18587)), (long)var5_2) == false) {
                    return;
                }
            }
            catch (Throwable v2) {
                throw 3v.a(v2);
            }
            try {
                block23: {
                    block18: {
                        block20: {
                            block19: {
                                var12_7 = 3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)3v.d("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18588)), (long)var5_2), (Object)3v.d("\u00fe", (String)var1_1[1], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18589)), (long)var5_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18590)), (long)var5_2), (Object)3v.d("\u00fe", (long)3v.c("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2094)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18591)) ^ var5_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18592)), (long)var5_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18593)), (long)var5_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18594)), (long)var5_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18595)), (long)var5_2);
                                v3 /* !! */  = var11_6;
                                var13_9 = 3v.d("\u00f2", (Object)3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18596)), (long)var5_2), (Object)var12_7, (Object)3v.d("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18597)), (long)var5_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18598)), (long)var5_2);
                                var14_10 = (InputStream)3v.d("\u00f2", (Object)var13_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18599)), (long)var5_2);
                                if (var5_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18600))) ** GOTO lbl30
                                if (v3 /* !! */  != 0) break block23;
                                try {
                                    v3 /* !! */  = (int)3v.d("\u00f2", (Object)var13_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18601)), (long)var5_2);
lbl30:
                                    // 2 sources

                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18602)) <= var5_2) ** GOTO lbl69
                                    if (v3 /* !! */  == 3v.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2095)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18603)) ^ var5_2))) break block18;
                                }
                                catch (Throwable var15_11) {
                                    block22: {
                                        try {
                                            if (var11_6 != 0 || var14_10 == null) break block22;
                                        }
                                        catch (Throwable v4) {
                                            throw 3v.a(v4);
                                        }
                                        try {
                                            3v.d("\u00f2", (Object)var14_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18610)), (long)var5_2);
                                        }
                                        catch (Throwable var16_12) {
                                            3v.d("\u00f2", (Object)var15_11, (Object)var16_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18611)), (long)var5_2);
                                        }
                                    }
                                    throw var15_11;
                                }
                                try {
                                    v5 = var14_10;
                                    if (var11_6 != 0) break block19;
                                    if (v5 == null) break block20;
                                }
                                catch (Throwable v6) {
                                    throw 3v.a(v6);
                                }
                                v5 = var14_10;
                            }
                            3v.d("\u00f2", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18604)), (long)var5_2);
                        }
                        return;
                    }
                    v7 = new Object[4];
                    v7[3] = false;
                    v7[2] = var2_3;
                    v7[1] = 3v.d("\u00f2", (Object)var14_10, (int)3v.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2096)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18605)) ^ var5_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18606)), (long)var5_2);
                    v7[0] = var7_4;
                    3v.d("\u00f2", (Object)this, (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18607)), (long)var5_2);
                    v3 /* !! */  = var11_6;
lbl69:
                    // 2 sources

                    if (v3 /* !! */  != 0) break block21;
                }
                try {
                    v8 = var14_10;
                    if (var5_2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18608))) {
                        if (v8 == null) break block21;
                        v8 = var14_10;
                    }
                    3v.d("\u00f2", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18609)), (long)var5_2);
                }
                catch (Throwable v9) {
                    throw 3v.a(v9);
                }
            }
            catch (Exception var12_8) {
                // empty catch block
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 5S(Object[] var1_1) {
        block25: {
            block19: {
                block20: {
                    block18: {
                        var5_2 = (Long)var1_1[2];
                        var7_3 = (byte[])var1_1[1];
                        var2_4 = (Boolean)var1_1[3];
                        var3_5 = (Long)var1_1[0];
                        v0 = var3_5 = 3v.a ^ var3_5;
                        var8_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18612))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18613));
                        var10_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18614))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18615));
                        var12_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18616))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18617));
                        var14_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18618))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18619));
                        var16_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18620))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18621));
                        var18_11 = 2H.5();
                        v1 = var7_3;
                        if (var18_11 != 0) break block18;
                        try {
                            block23: {
                                if (v1.length == 0) break block19;
                                break block23;
                                catch (Exception v2) {
                                    throw 3v.a(v2);
                                }
                            }
                            v1 = var7_3;
                        }
                        catch (Exception v3) {
                            throw 3v.a(v3);
                        }
                    }
                    v4 /* !! */  = v1.length;
                    v5 /* !! */  = var18_11;
                    if (var3_5 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18622))) ** GOTO lbl35
                    if (v5 /* !! */  != 0) break block20;
                    try {
                        block24: {
                            v5 /* !! */  = (int)3v.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2097)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18623)) ^ var3_5));
lbl35:
                            // 2 sources

                            if (v4 /* !! */  > v5 /* !! */ ) break block19;
                            break block24;
                            catch (Exception v6) {
                                throw 3v.a(v6);
                            }
                        }
                        v7 = new Object[3];
                        v7[2] = var16_10;
                        v7[1] = var2_4;
                        v7[0] = var5_2;
                        v4 /* !! */  = (int)3v.d("\u00f2", (Object)this, (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18624)), (long)var3_5);
                    }
                    catch (Exception v8) {
                        throw 3v.a(v8);
                    }
                }
                if (v4 /* !! */  != 0) break block25;
            }
            return;
        }
        try {
            block21: {
                block22: {
                    var19_12 = 3v.d("\u00fe", (Object)new ByteArrayInputStream(var7_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18625)), (long)var3_5);
                    try {
                        v9 = var19_12;
                        if (var18_11 != 0) break block21;
                        if (v9 != null) break block22;
                    }
                    catch (Exception v10) {
                        throw 3v.a(v10);
                    }
                    return;
                }
                v11 = new Object[2];
                v11[1] = var14_9;
                v11[0] = var19_12;
                v9 = 3v.d("\u00fe", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18626)), (long)var3_5);
            }
            var20_14 = v9;
            3v.d("\u00f2", (Object)var19_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18627)), (long)var3_5);
            v12 = new Object[2];
            v12[1] = var20_14;
            v12[0] = var8_6;
            var21_15 = 3v.d("\u00fe", (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18628)), (long)var3_5);
            v13 = new Object[2];
            v13[1] = var10_7;
            v13[0] = var20_14;
            var22_16 = 3v.d("\u00fe", (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18629)), (long)var3_5);
            try {
                v14 = new Object[2];
                v14[1] = var10_7;
                v14[0] = var21_15;
                var23_17 = 3v.d("\u00fe", (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18630)), (long)var3_5);
            }
            catch (Exception var24_18) {
                try {
                    3v.d("\u00f2", (Object)var22_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18633)), (long)var3_5);
                    throw var24_18;
                }
                catch (Throwable var25_19) {
                    3v.d("\u00f2", (Object)var20_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18634)), (long)var3_5);
                    3v.d("\u00f2", (Object)var21_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18635)), (long)var3_5);
                    throw var25_19;
                }
            }
            3v.d("\u00f2", (Object)var20_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18631)), (long)var3_5);
            3v.d("\u00f2", (Object)var21_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18632)), (long)var3_5);
            3v.d("\u00f2", (Object)3v.d("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18636)), (long)var3_5), (Object)(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, 9(net.minecraft.class_1011 long net.minecraft.class_1011 long boolean ), ()V)((3v)this, (class_1011)var22_16, (long)var12_8, (class_1011)var23_17, (long)var5_2, (boolean)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18637)), (long)var3_5);
        }
        catch (Exception var19_13) {
            // empty catch block
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static BufferedImage 9(Object[] objectArray) {
        BufferedImage bufferedImage = (BufferedImage)objectArray[0];
        long l = (Long)objectArray[1];
        l = a ^ l;
        BufferedImage bufferedImage2 = new BufferedImage((int)3v.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2098)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18638)) ^ l)), (int)3v.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2099)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18639)) ^ l)), 2);
        CallSite callSite = 3v.d("\u00f2", (Object)bufferedImage2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18640)), (long)l);
        try {
            3v.d("\u00f2", (Object)callSite, (Object)3v.d("G", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18641)), (long)l), (Object)3v.d("G", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18642)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18643)), (long)l);
            3v.d("\u00f2", (Object)callSite, (Object)3v.d("G", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18644)), (long)l), (Object)3v.d("G", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18645)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18646)), (long)l);
            3v.d("\u00f2", (Object)callSite, (Object)3v.d("G", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18647)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18648)), (long)l);
            3v.d("\u00f2", (Object)callSite, (Object)new RoundRectangle2D.Double( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3v.class, 1854),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3v.class, 1855),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3v.class, 1856),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3v.class, 1857),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3v.class, 1858),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3v.class, 1859)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18649)), (long)l);
            3v.d("\u00f2", (Object)callSite, (Object)3v.d("G", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18650)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18651)), (long)l);
            CallSite callSite2 = 3v.d("\u00fe", (int)3v.d("\u00f2", (Object)bufferedImage, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18652)), (long)l), (int)3v.d("\u00f2", (Object)bufferedImage, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18653)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18654)), (long)l);
            reference var7_6 = (3v.d("\u00f2", (Object)bufferedImage, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18655)), (long)l) - callSite2) / 2;
            reference var8_7 = (3v.d("\u00f2", (Object)bufferedImage, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18656)), (long)l) - callSite2) / 2;
            3v.d("\u00f2", (Object)callSite, (Object)bufferedImage, (int)0, (int)0, (int)3v.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2100)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18657)) ^ l)), (int)3v.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2101)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18658)) ^ l)), (int)var7_6, (int)var8_7, (int)(var7_6 + callSite2), (int)(var8_7 + callSite2), null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18659)), (long)l);
        }
        catch (Throwable throwable) {
            3v.d("\u00f2", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18661)), (long)l);
            throw throwable;
        }
        3v.d("\u00f2", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18660)), (long)l);
        return bufferedImage2;
    }

    private static BufferedImage 4(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        BufferedImage bufferedImage = new BufferedImage((int)3v.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2102)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18662)) ^ l)), (int)3v.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2103)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18663)) ^ l)), 2);
        CallSite callSite = 3v.d("\u00f2", (Object)bufferedImage, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18664)), (long)l);
        try {
            3v.d("\u00f2", (Object)callSite, (Object)3v.d("G", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18665)), (long)l), (Object)3v.d("G", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18666)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18667)), (long)l);
            3v.d("\u00f2", (Object)callSite, (Object)3v.d("G", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18668)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18669)), (long)l);
            3v.d("\u00f2", (Object)callSite, (Object)new Ellipse2D.Double( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3v.class, 1860),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3v.class, 1861),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3v.class, 1862),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3v.class, 1863)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18670)), (long)l);
            3v.d("\u00f2", (Object)callSite, (Object)3v.d("G", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18671)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18672)), (long)l);
            3v.d("\u00f2", (Object)callSite, (Object)((BufferedImage)objectArray[1]), (int)0, (int)0, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18673)), (long)l);
        }
        catch (Throwable throwable) {
            3v.d("\u00f2", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18675)), (long)l);
            throw throwable;
        }
        3v.d("\u00f2", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18674)), (long)l);
        return bufferedImage;
    }

    private static class_1011 9(Object[] objectArray) throws Exception {
        long l = (Long)objectArray[1];
        l = a ^ l;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        3v.d("\u00fe", (Object)((BufferedImage)objectArray[0]), (Object)3v.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2104)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18676)) ^ l)), (Object)byteArrayOutputStream, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18677)), (long)l);
        return 3v.d("\u00fe", (Object)new ByteArrayInputStream((byte[])3v.d("\u00f2", (Object)byteArrayOutputStream, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18678)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18679)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 0(Object[] var1_1) {
        block40: {
            block41: {
                block42: {
                    var2_2 = (Boolean)var1_1[4];
                    var7_3 = (Long)var1_1[3];
                    var5_4 = (Long)var1_1[2];
                    var4_5 = (class_1011)var1_1[0];
                    var3_6 = (class_1011)var1_1[1];
                    v0 = var7_3 = 3v.a ^ var7_3;
                    var9_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18680))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18681));
                    var11_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18682))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18683));
                    var13_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18684))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18685));
                    var15_10 = 2H.5();
                    try {
                        v1 = new Object[3];
                        v1[2] = var13_9;
                        v1[1] = var2_2;
                        v1[0] = var5_4;
                        if (3v.d("\u00f2", (Object)this, (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18686)), (long)var7_3) == false) {
                            3v.d("\u00f2", (Object)var4_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18687)), (long)var7_3);
                            3v.d("\u00f2", (Object)var3_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18688)), (long)var7_3);
                            return;
                        }
                    }
                    catch (Exception v2) {
                        throw 3v.a(v2);
                    }
                    var16_11 = 3v.d("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18689)), (long)var7_3);
                    v3 = 3v.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2105)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18690)) ^ var7_3));
                    v4 = 3v.d("\u00f2", (Object)new StringBuilder(), (Object)3v.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2106)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18691)) ^ var7_3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18692)), (long)var7_3);
                    v5 = this;
                    v6 = 3v.d("\u00ec", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18693)), (long)var7_3) + true;
                    3v.d("\u00d1", (Object)v5, (int)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18694)), (long)var7_3);
                    var17_12 = 3v.d("\u00fe", (Object)v3, (Object)3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)v4, (int)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18695)), (long)var7_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18696)), (long)var7_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18697)), (long)var7_3);
                    var18_13 = 3v.d("\u00fe", (Object)3v.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2107)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18698)) ^ var7_3)), (Object)3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)new StringBuilder(), (Object)3v.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2108)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18699)) ^ var7_3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18700)), (long)var7_3), (int)3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18701)), (long)var7_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18702)), (long)var7_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18703)), (long)var7_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18704)), (long)var7_3);
                    var19_14 = null;
                    var20_15 = null;
                    var21_16 = false;
                    var22_17 = 0;
                    try {
                        var19_14 = new 4G(var11_8, var4_5);
                        3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)var16_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18705)), (long)var7_3), (Object)var17_12, (Object)var19_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18706)), (long)var7_3);
                        var21_16 = true;
                        var20_15 = new 4G(var11_8, var3_6);
                        3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)var16_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18707)), (long)var7_3), (Object)var18_13, (Object)var20_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18708)), (long)var7_3);
                        var22_17 = 1;
                    }
                    catch (Exception var23_18) {
                        block38: {
                            block39: {
                                block35: {
                                    block36: {
                                        block34: {
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18709)) <= var7_3) break block34;
                                            try {
                                                try {
                                                    if (var15_10 != 0) break block34;
                                                    if (var21_16) {
                                                    }
                                                    ** GOTO lbl68
                                                }
                                                catch (Exception v7) {
                                                    throw 3v.a(v7);
                                                }
                                                3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)var16_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18710)), (long)var7_3), (Object)var17_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18711)), (long)var7_3);
                                            }
                                            catch (Exception v8) {
                                                throw 3v.a(v8);
                                            }
                                        }
                                        try {
                                            try {
                                                v9 = var15_10;
                                                if (var7_3 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18712))) {
                                                    if (v9 == 0) break block35;
                                                }
                                                ** GOTO lbl92
lbl68:
                                                // 2 sources

                                                v10 = var19_14;
                                                if (var7_3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18713)) || var15_10 != 0) break block36;
                                            }
                                            catch (Exception v11) {
                                                throw 3v.a(v11);
                                            }
                                            if (v10 != null) {
                                            }
                                            ** GOTO lbl83
                                        }
                                        catch (Exception v12) {
                                            throw 3v.a(v12);
                                        }
                                        v10 = var19_14;
                                    }
                                    try {
                                        3v.d("\u00f2", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18714)), (long)var7_3);
                                        if (var7_3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18715)) || var15_10 == 0) break block35;
lbl83:
                                        // 2 sources

                                        3v.d("\u00f2", (Object)var4_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18716)), (long)var7_3);
                                    }
                                    catch (Exception v13) {
                                        throw 3v.a(v13);
                                    }
                                }
                                try {
                                    try {
                                        block37: {
                                            try {
                                                v9 = var22_17;
lbl92:
                                                // 2 sources

                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18717)) > var7_3) {
                                                    if (v9 == 0) break block37;
                                                    3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)var16_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18718)), (long)var7_3), (Object)var18_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18719)), (long)var7_3);
                                                    v9 = var15_10;
                                                }
                                                if (v9 == 0) break block38;
                                            }
                                            catch (Exception v14) {
                                                throw 3v.a(v14);
                                            }
                                        }
                                        v15 = var20_15;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18720)) < var7_3 || var15_10 != 0) break block39;
                                    }
                                    catch (Exception v16) {
                                        throw 3v.a(v16);
                                    }
                                    if (v15 != null) {
                                    }
                                    ** GOTO lbl116
                                }
                                catch (Exception v17) {
                                    throw 3v.a(v17);
                                }
                                v15 = var20_15;
                            }
                            try {
                                3v.d("\u00f2", (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18721)), (long)var7_3);
                                if (var7_3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18722)) || var15_10 == 0) break block38;
lbl116:
                                // 2 sources

                                3v.d("\u00f2", (Object)var3_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18723)), (long)var7_3);
                            }
                            catch (Exception v18) {
                                throw 3v.a(v18);
                            }
                        }
                        return;
                    }
                    var23_19 = 3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18724)), (long)var7_3);
                    v19 = var15_10;
                    var24_20 = 3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18725)), (long)var7_3);
                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18726)) <= var7_3) ** GOTO lbl133
                    try {
                        try {
                            3v.d("\u00d1", (Object)this, (class_2960)var17_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18727)), (long)var7_3);
                            if (v19 != 0) break block40;
                            3v.d("\u00d1", (Object)this, (class_2960)var18_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18728)), (long)var7_3);
                            if (var7_3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18729))) break block41;
                            v19 = (int)var2_2;
lbl133:
                            // 2 sources

                            if (v19 == 0) break block42;
                        }
                        catch (Exception v20) {
                            throw 3v.a(v20);
                        }
                        3v.d("\u00d1", (Object)this, (long)var5_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18730)), (long)var7_3);
                    }
                    catch (Exception v21) {
                        throw 3v.a(v21);
                    }
                }
                v22 = new Object[2];
                v22[1] = var23_19;
                v22[0] = var9_7;
                3v.d("\u00fe", (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18731)), (long)var7_3);
            }
            v23 = new Object[2];
            v23[1] = var24_20;
            v23[0] = var9_7;
            3v.d("\u00fe", (Object)v23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18732)), (long)var7_3);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private boolean 8(Object[] var1_1) {
        block16: {
            block14: {
                block17: {
                    block15: {
                        block13: {
                            var2_2 = (Boolean)var1_1[1];
                            var3_3 = (Long)var1_1[0];
                            var5_4 = (Long)var1_1[2];
                            var5_4 = 3v.a ^ var5_4;
                            var7_5 = 2H.5();
                            try {
                                try {
                                    v0 = 3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18733)), (long)var5_4);
                                    if (var7_5 != 0) break block13;
                                    if (v0 == false) break block14;
                                }
                                catch (2Q v1) {
                                    throw 3v.a(v1);
                                }
                                cfr_temp_0 = var3_3 - 3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18734)), (long)var5_4);
                                v0 = (reference)(cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1));
                            }
                            catch (2Q v2) {
                                throw 3v.a(v2);
                            }
                        }
                        try {
                            v3 = var7_5;
                            if (var5_4 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18735))) {
                                if (v3 != 0) break block15;
                                if (v0 != false) break block14;
                            }
                            ** GOTO lbl36
                        }
                        catch (2Q v4) {
                            throw 3v.a(v4);
                        }
                        v0 = (reference)var2_2;
                    }
                    try {
                        try {
                            try {
                                v3 = var7_5;
lbl36:
                                // 2 sources

                                if (v3 != 0) break block16;
                                if (v0 != false) break block17;
                            }
                            catch (2Q v5) {
                                throw 3v.a(v5);
                            }
                            cfr_temp_1 = 3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18736)), (long)var5_4) - var3_3;
                            v0 = cfr_temp_1 == 0 ? 0 : (cfr_temp_1 < 0 ? -1 : 1);
                            if (var7_5 != 0) break block16;
                        }
                        catch (2Q v6) {
                            throw 3v.a(v6);
                        }
                        if (v0 == false) break block14;
                    }
                    catch (2Q v7) {
                        throw 3v.a(v7);
                    }
                }
                v0 = (reference)true;
                break block16;
            }
            v0 = (reference)false;
        }
        return (boolean)v0;
    }

    private void 2(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18737))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18738));
        CallSite callSite = 3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18739)), (long)l);
        CallSite callSite2 = 3v.d("\u00ec", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18740)), (long)l);
        3v.d("\u00d1", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18741)), (long)l);
        3v.d("\u00d1", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18742)), (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = callSite;
        objectArray2[0] = l2;
        3v.d("\u00fe", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18743)), (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = callSite2;
        objectArray3[0] = l2;
        3v.d("\u00fe", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18744)), (long)l);
    }

    private static void 8(Object[] objectArray) {
        class_2960 class_29602 = (class_2960)objectArray[1];
        long l = (Long)objectArray[0];
        l = a ^ l;
        try {
            if (class_29602 != null) {
                3v.d("\u00f2", (Object)3v.d("\u00f2", (Object)3v.d("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18745)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18746)), (long)l), (Object)class_29602, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18747)), (long)l);
            }
        }
        catch (2Q q) {
            throw 3v.a(q);
        }
    }

    private void 9(class_1011 class_10112, long l, class_1011 class_10113, long l2, boolean bl) {
        long l3 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18748))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18749));
        Object[] objectArray = new Object[5];
        objectArray[4] = bl;
        objectArray[3] = l3;
        objectArray[2] = l2;
        objectArray[1] = class_10113;
        objectArray[0] = class_10112;
        3v.d("\u00f2", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18750)), (long)l);
    }

    private void 8(6e e, long l, long l2) {
        long l3 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18751))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18752));
        Object[] objectArray = new Object[4];
        objectArray[3] = true;
        objectArray[2] = l2;
        objectArray[1] = 3v.d("\u00f2", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18753)), (long)l);
        objectArray[0] = l3;
        3v.d("\u00f2", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18754)), (long)l);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void 9(long l, String string, String string2, String string3, long l2) {
        long l3 = l = a ^ l;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18755))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18756));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18757))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18758));
        try {
            Object[] objectArray = new Object[5];
            objectArray[4] = l4;
            objectArray[3] = l2;
            objectArray[2] = string3;
            objectArray[1] = string2;
            objectArray[0] = string;
            3v.d("\u00f2", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18759)), (long)l);
        }
        catch (Throwable throwable) {
            3v.d("\u00f2", (Object)3v.d("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18762)), (long)l), () -> this.7(l5, l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18763)), (long)l);
            throw throwable;
        }
        3v.d("\u00f2", (Object)3v.d("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18760)), (long)l), () -> this.7(l5, l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18761)), (long)l);
    }

    private void 7(long l, long l2) {
        long l3 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18764))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18765));
        Object[] objectArray = new Object[2];
        objectArray[1] = l3;
        objectArray[0] = l2;
        3v.d("\u00f2", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18766)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block31: {
            block30: {
                block29: {
                    block28: {
                        block27: {
                            block26: {
                                a.b804821ee8d998c32.a.init(3v.class, 36);
                                3v.a = dev.krypton.d.a(5859279148411566359L, -7902803817540750937L, MethodHandles.lookup().lookupClass()).a(25028775304945L);
                                3v.k = new Object[167];
                                3v.l = new String[167];
                                3v.a();
                                3v.d = new HashMap<K, V>(13);
                                var22 = 3v.a ^ 109445620594478L;
                                var24_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                v0 = SecretKeyFactory.getInstance("DES");
                                v1 = new byte[8];
                                v2 = v1;
                                v1[0] = (byte)(var22 >>> 56);
                                for (var25_2 = 1; var25_2 < 8; ++var25_2) {
                                    v2 = v2;
                                    v2[var25_2] = (byte)(var22 << var25_2 * 8 >>> 56);
                                }
                                var24_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                                var31_3 = new String[11];
                                var29_4 = 0;
                                var28_5 = "\u00cb.\u00ab!_\u0083\u0010\u00a79M\u00ad\u0087\u00df4pR\bn\u000e\u00bb\u00cfQw\u0014\u0001\u00d84\u00dc\u00f4N\u00e5\u00fb\u00ec>x\u009eS\u00b5\u00b0\u0080\u0010\u00a6qc\u0014[\u00a1\u00a2\u00193\u00d7`\u00e8\u00e4\u001a8\u00c0\u0010<\u00f0\u0096\u00da\u0088\u000f\u00e5\u00d0'd\u00f9\u00ff\b=\u008b\u0095\u0010\u0086i8\u00b5\u00a2\u00c6\u00ea\u00aaG!\u0005Eo\u008f\u0097\u00c7(\u00c6\u00c0\u00e0\u00c2\u001ep\u00b0\u00efo#\u00c6\u00c8\u00b5\u00ce\u00e2\u0010{\u00db\u00fc\u0003\u0006\u00fe1&vi\u00ed\u001b0\u0089\u00e6\u00ff$`w\u00b2\u008a\u00deD\u0006\u0018\u00a8\u00baA\u00fe\u00a0\u0006/\u00b3r\u00b3\u0098\u00d9\u0000@\u000f\u00ce\u00e6\u00e9\u009fiG\u00d0\u00a1L\u0010\u00f6B\u00d6\u00d9\u008dUB\u0004c\u0015\u00d1\u00f3\u0011\u0093\u00d9F\u0010 T\u00f0\u00b9\u008a\u00d3\u0093\u0001\u00e8\u00cb\u0006g/q\r\u00a7\u0018\u00aa\u0004F\r\u00e6\u0082y\u00029!&\u001a\u008b-\u0016\u00b9\u00e8\u0099V\u00e6`\u00d0\u000f)";
                                var30_6 = "\u00cb.\u00ab!_\u0083\u0010\u00a79M\u00ad\u0087\u00df4pR\bn\u000e\u00bb\u00cfQw\u0014\u0001\u00d84\u00dc\u00f4N\u00e5\u00fb\u00ec>x\u009eS\u00b5\u00b0\u0080\u0010\u00a6qc\u0014[\u00a1\u00a2\u00193\u00d7`\u00e8\u00e4\u001a8\u00c0\u0010<\u00f0\u0096\u00da\u0088\u000f\u00e5\u00d0'd\u00f9\u00ff\b=\u008b\u0095\u0010\u0086i8\u00b5\u00a2\u00c6\u00ea\u00aaG!\u0005Eo\u008f\u0097\u00c7(\u00c6\u00c0\u00e0\u00c2\u001ep\u00b0\u00efo#\u00c6\u00c8\u00b5\u00ce\u00e2\u0010{\u00db\u00fc\u0003\u0006\u00fe1&vi\u00ed\u001b0\u0089\u00e6\u00ff$`w\u00b2\u008a\u00deD\u0006\u0018\u00a8\u00baA\u00fe\u00a0\u0006/\u00b3r\u00b3\u0098\u00d9\u0000@\u000f\u00ce\u00e6\u00e9\u009fiG\u00d0\u00a1L\u0010\u00f6B\u00d6\u00d9\u008dUB\u0004c\u0015\u00d1\u00f3\u0011\u0093\u00d9F\u0010 T\u00f0\u00b9\u008a\u00d3\u0093\u0001\u00e8\u00cb\u0006g/q\r\u00a7\u0018\u00aa\u0004F\r\u00e6\u0082y\u00029!&\u001a\u008b-\u0016\u00b9\u00e8\u0099V\u00e6`\u00d0\u000f)".length();
                                var27_7 = 40;
                                var26_8 = -1;
lbl24:
                                // 2 sources

                                while (true) {
                                    v3 = ++var26_8;
                                    v4 = var28_5.substring(v3, v3 + var27_7);
                                    v5 = -1;
                                    break block26;
                                    break;
                                }
lbl29:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = 3v.a(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    var28_5 = "3@\u0087\u00e9YWh\u008d\u00b0L\u00cb,\u0011\u00cd\u00f7$\u00a66\u008e\u00caST\u001a\u001dE\u00d8\u00ebL\u0089\u00f7\b\u00a1\u00a9'\u0087\u00b6\u008e\u00d1\n\u00efI\u001aYm\u0098\u00fbx\u0088\u008aLRb>(\u0000C\u00a9![\u0092\u0019WsV\u0010SD\u00d2\u0088\u00a5(\u00ee\rM\u0080\u0017IM\u001c\u00dcJ";
                                    var30_6 = "3@\u0087\u00e9YWh\u008d\u00b0L\u00cb,\u0011\u00cd\u00f7$\u00a66\u008e\u00caST\u001a\u001dE\u00d8\u00ebL\u0089\u00f7\b\u00a1\u00a9'\u0087\u00b6\u008e\u00d1\n\u00efI\u001aYm\u0098\u00fbx\u0088\u008aLRb>(\u0000C\u00a9![\u0092\u0019WsV\u0010SD\u00d2\u0088\u00a5(\u00ee\rM\u0080\u0017IM\u001c\u00dcJ".length();
                                    var27_7 = 64;
                                    var26_8 = -1;
lbl38:
                                    // 2 sources

                                    while (true) {
                                        v6 = ++var26_8;
                                        v4 = var28_5.substring(v6, v6 + var27_7);
                                        v5 = 0;
                                        break block26;
                                        break;
                                    }
                                    break;
                                }
lbl43:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = 3v.a(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    break block27;
                                    break;
                                }
                            }
                            var32_9 = var24_1.doFinal(v4.getBytes("ISO-8859-1"));
                            switch (v5) {
                                default: {
                                    ** continue;
                                }
                                ** case 0:
lbl55:
                                // 1 sources

                                ** continue;
                            }
                        }
                        3v.b = var31_3;
                        3v.c = new String[11];
                        3v.g = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                        v7 = SecretKeyFactory.getInstance("DES");
                        v8 = new byte[8];
                        v9 = v8;
                        v8[0] = (byte)(var22 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            v9 = v9;
                            v9[var12_11] = (byte)(var22 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                        var17_12 = new long[10];
                        var14_13 = 0;
                        var15_14 = "@\u00fd\u0091\u001e\u00b6\u00bf\u00c0`\u009cl\u00ae\u00a1\u0011W\u0017\u00ba\u0085Se\u00d3\"T\u00baZ\u00a1~\u00b0\u00efsQuf\u00b5S\u00c9V2\u00a7\u0087c\u00c2\u00aeD\u0088\u001bP\u008a\u0011Q\u00cf3\u0084\u00e8\u00e0\u00b0R\n\u00e1\u00ec\u00ed\u00dd\u00adL\u00c2";
                        var16_15 = "@\u00fd\u0091\u001e\u00b6\u00bf\u00c0`\u009cl\u00ae\u00a1\u0011W\u0017\u00ba\u0085Se\u00d3\"T\u00baZ\u00a1~\u00b0\u00efsQuf\u00b5S\u00c9V2\u00a7\u0087c\u00c2\u00aeD\u0088\u001bP\u008a\u0011Q\u00cf3\u0084\u00e8\u00e0\u00b0R\n\u00e1\u00ec\u00ed\u00dd\u00adL\u00c2".length();
                        var13_16 = 0;
                        while (true) {
                            var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                            v10 = var17_12;
                            v11 = var14_13++;
                            v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[2] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                            v13 = -1;
                            break block28;
                            break;
                        }
lbl82:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            var15_14 = "\u0080\u00bc\u0006\u007f\u0088\u00de\u00b5\u0098\u0007\u00da&\u00ba\u0095C5\u008c";
                            var16_15 = "\u0080\u00bc\u0006\u007f\u0088\u00de\u00b5\u0098\u0007\u00da&\u00ba\u0095C5\u008c".length();
                            var13_16 = 0;
                            while (true) {
                                var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                                v10 = var17_12;
                                v11 = var14_13++;
                                v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[2] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                                v13 = 0;
                                break block28;
                                break;
                            }
                            break;
                        }
lbl95:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            break block29;
                            break;
                        }
                    }
                    var19_18 = v12;
                    var21_19 = var11_10.doFinal(new byte[]{(byte)(var19_18 >>> 56), (byte)(var19_18 >>> 48), (byte)(var19_18 >>> 40), (byte)(var19_18 >>> 32), (byte)(var19_18 >>> 24), (byte)(var19_18 >>> 16), (byte)(var19_18 >>> 8), (byte)var19_18});
                    v14 = ((long)var21_19[0] & 255L) << 56 | ((long)var21_19[1] & 255L) << 48 | ((long)var21_19[2] & 255L) << 40 | ((long)var21_19[3] & 255L) << 32 | ((long)var21_19[4] & 255L) << 24 | ((long)var21_19[5] & 255L) << 16 | ((long)var21_19[6] & 255L) << 8 | (long)var21_19[7] & 255L;
                    switch (v13) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl108:
                        // 1 sources

                        ** continue;
                    }
                }
                3v.e = var17_12;
                3v.f = new Integer[10];
                3v.3C = (int)3v.b("u", (int)1926, (long)(var22 ^ 8072154532847034149L));
                3v.j = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v15 = SecretKeyFactory.getInstance("DES");
                v16 = new byte[8];
                v17 = v16;
                v16[0] = (byte)(var22 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v17 = v17;
                    v17[var1_21] = (byte)(var22 << var1_21 * 8 >>> 56);
                }
                var0_20.init(2, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[8];
                var3_23 = 0;
                var4_24 = "\u00e1\u00f5\u0090V\u00cc\u00ea\u00b2Tc\u001a\u007fj\u00ff$\u00ea\u001f\u0014c\u00b8\u00fe\u00e9\u009dO^0\u00d5qs$\u0095b\u0017\n\u0005\u00c0\u00e3[\u0016\u00c7\u008b~\u00a8Z\u00b0\u000e\u00afkk";
                var5_25 = "\u00e1\u00f5\u0090V\u00cc\u00ea\u00b2Tc\u001a\u007fj\u00ff$\u00ea\u001f\u0014c\u00b8\u00fe\u00e9\u009dO^0\u00d5qs$\u0095b\u0017\n\u0005\u00c0\u00e3[\u0016\u00c7\u008b~\u00a8Z\u00b0\u000e\u00afkk".length();
                var2_26 = 0;
                while (true) {
                    var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
                    v18 = var6_22;
                    v19 = var3_23++;
                    v20 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[2] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
                    v21 = -1;
                    break block30;
                    break;
                }
lbl136:
                // 1 sources

                while (true) {
                    v18[v19] = v22;
                    if (var2_26 < var5_25) ** continue;
                    var4_24 = "\u007f\u00cdM\u00e6\u00c2&k\u008c\u001e\u00ed\u009f\u00f4>\u009c\u0084\u00ee";
                    var5_25 = "\u007f\u00cdM\u00e6\u00c2&k\u008c\u001e\u00ed\u009f\u00f4>\u009c\u0084\u00ee".length();
                    var2_26 = 0;
                    while (true) {
                        var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
                        v18 = var6_22;
                        v19 = var3_23++;
                        v20 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[2] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
                        v21 = 0;
                        break block30;
                        break;
                    }
                    break;
                }
lbl149:
                // 1 sources

                while (true) {
                    v18[v19] = v22;
                    if (var2_26 < var5_25) ** continue;
                    break block31;
                    break;
                }
            }
            var8_28 = v20;
            var10_29 = var0_20.doFinal(new byte[]{(byte)(var8_28 >>> 56), (byte)(var8_28 >>> 48), (byte)(var8_28 >>> 40), (byte)(var8_28 >>> 32), (byte)(var8_28 >>> 24), (byte)(var8_28 >>> 16), (byte)(var8_28 >>> 8), (byte)var8_28});
            v22 = ((long)var10_29[0] & 255L) << 56 | ((long)var10_29[1] & 255L) << 48 | ((long)var10_29[2] & 255L) << 40 | ((long)var10_29[3] & 255L) << 32 | ((long)var10_29[4] & 255L) << 24 | ((long)var10_29[5] & 255L) << 16 | ((long)var10_29[6] & 255L) << 8 | (long)var10_29[7] & 255L;
            switch (v21) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl162:
                // 1 sources

                ** continue;
            }
        }
        3v.h = var6_22;
        3v.i = new Long[8];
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2109)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18767))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2110));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9876)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9877)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9878), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9879));
            3v.c[n2] = 3v.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static native Object a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9880)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9881)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9882)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18768))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2111));
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9883)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9884)), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9885), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2112))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2113))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2114))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2115));
            3v.f[n2] = n3;
        }
        return f[n2];
    }

    private static native int b(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9886)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9887)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9888)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18769))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3v.class, 2116));
        if (i[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = h[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9889)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9890)), new IvParameterSpec(new byte[8])};
                    j.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9891), exception);
            }
            long l4 = ((long)byArray[0] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18770))) << 56 | ((long)byArray[1] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18771))) << 48 | ((long)byArray[2] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18772))) << 40 | ((long)byArray[3] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18773))) << 32 | ((long)byArray[4] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18774))) << 24 | ((long)byArray[5] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18775))) << 16 | ((long)byArray[6] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18776))) << 8 | (long)byArray[7] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18777));
            3v.i[n2] = l4;
        }
        return i[n2];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = 3v.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9892)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9893)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9894)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (3v.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 21;
            case 1 -> 27;
            case 2 -> 61;
            case 3 -> 57;
            case 4 -> 51;
            case 5 -> 59;
            case 6 -> 49;
            case 7 -> 31;
            case 8 -> 53;
            case 9 -> 36;
            case 10 -> 4;
            case 11 -> 7;
            case 12 -> 29;
            case 13 -> 3;
            case 14 -> 22;
            case 15 -> 60;
            case 16 -> 43;
            case 17 -> 24;
            case 18 -> 37;
            case 19 -> 48;
            case 20 -> 35;
            case 21 -> 46;
            case 22 -> 55;
            case 23 -> 18;
            case 24 -> 8;
            case 25 -> 12;
            case 26 -> 34;
            case 27 -> 50;
            case 28 -> 1;
            case 29 -> 28;
            case 30 -> 25;
            case 31 -> 47;
            case 32 -> 44;
            case 33 -> 41;
            case 34 -> 52;
            case 35 -> 14;
            case 36 -> 33;
            case 37 -> 26;
            case 38 -> 10;
            case 39 -> 2;
            case 40 -> 11;
            case 41 -> 16;
            case 42 -> 13;
            case 43 -> 15;
            case 44 -> 19;
            case 45 -> 63;
            case 46 -> 38;
            case 47 -> 30;
            case 48 -> 54;
            case 49 -> 9;
            case 50 -> 6;
            case 51 -> 0;
            case 52 -> 40;
            case 53 -> 58;
            case 54 -> 17;
            case 55 -> 56;
            case 56 -> 20;
            case 57 -> 42;
            case 58 -> 62;
            case 59 -> 5;
            case 60 -> 23;
            case 61 -> 45;
            case 62 -> 39;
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
        3v.l[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = k;
        k[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9895);
        objectArray[1] = Integer.TYPE;
        3v.l[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9896);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9897);
        objectArray[3] = Boolean.TYPE;
        3v.l[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9898);
        objectArray[4] = Long.TYPE;
        3v.l[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9899);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9900);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9901);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9902);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9903);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9904);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9905);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9906);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9907);
        objectArray[13] = Void.TYPE;
        3v.l[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9908);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9909);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9910);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9911);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9912);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9913);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9914);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9915);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9916);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9917);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9918);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9919);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9920);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9921);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9922);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9923);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9924);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9925);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9926);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9927);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9928);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9929);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9930);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9931);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9932);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9933);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9934);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9935);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9936);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9937);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9938);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9939);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9940);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9941);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9942);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9943);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9944);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9945);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9946);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9947);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9948);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9949);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9950);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9951);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9952);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9953);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9954);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9955);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9956);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9957);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9958);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9959);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9960);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9961);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9962);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9963);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9964);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9965);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9966);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9967);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9968);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9969);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9970);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9971);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9972);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9973);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9974);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9975);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9976);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9977);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9978);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9979);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9980);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9981);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9982);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9983);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9984);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9985);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9986);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9987);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9988);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9989);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9990);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9991);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9992);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9993);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9994);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9995);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9996);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9997);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9998);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 9999);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10000);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10001);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10002);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10003);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10004);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10005);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10006);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10007);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10008);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10009);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10010);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10011);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10012);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10013);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10014);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10015);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10016);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10017);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10018);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10019);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10020);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10021);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10022);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10023);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10024);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10025);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10026);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10027);
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10028);
        objectArray[134] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10029);
        objectArray[135] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10030);
        objectArray[136] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10031);
        objectArray[137] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10032);
        objectArray[138] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10033);
        objectArray[139] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10034);
        objectArray[140] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10035);
        objectArray[141] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10036);
        objectArray[142] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10037);
        objectArray[143] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10038);
        objectArray[144] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10039);
        objectArray[145] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10040);
        objectArray[146] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10041);
        objectArray[147] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10042);
        objectArray[148] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10043);
        objectArray[149] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10044);
        objectArray[150] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10045);
        objectArray[151] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10046);
        objectArray[152] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10047);
        objectArray[153] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10048);
        objectArray[154] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10049);
        objectArray[155] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10050);
        objectArray[156] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10051);
        objectArray[157] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10052);
        objectArray[158] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10053);
        objectArray[159] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10054);
        objectArray[160] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10055);
        objectArray[161] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10056);
        objectArray[162] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10057);
        objectArray[163] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10058);
        objectArray[164] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10059);
        objectArray[165] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10060);
        Object[] objectArray2 = objectArray;
        objectArray[166] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10061);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 3v.a(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                3v.k[n] = clazz = Class.forName(3v.l[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static native Field a(Class var0, String var1, Class var2);

    private static native Field b(Class var0, String var1, Class var2);

    private static Field c(long l, long l2) {
        int n = 3v.a(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = 3v.l[n];
            int n2 = string.indexOf(8);
            Class clazz = 3v.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 3v.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 3v.a(clazz3, string2, clazz2)) != null) {
                    3v.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 3v.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        3v.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10062))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 3v.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18778), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10063)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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

    private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method d(long l, long l2) {
        int n = 3v.a(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = 3v.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = 3v.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 3v.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 3v.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        3v.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10064))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 3v.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18779), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 3v.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        3v.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10065))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 3v.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3v.class, 18780), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10066)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10067));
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
            if (c == '\u00ec' || c == '\u00d1' || c == 'G' || c == 'D') {
                field = 3v.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ec' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d1' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'G' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 3v.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f2' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00fe' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10068)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10069)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10070)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 3v.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10071)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10072)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3v.class, 10073)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(3v.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(3v.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(3v.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_3() {
        try {
            return MethodHandles.lookup().findStatic(3v.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

