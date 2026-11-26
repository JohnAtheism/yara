/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2T;
import dev.krypton.3x;
import dev.krypton.7f;
import dev.krypton.Constants;
import dev.krypton.d;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URL;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.net.ssl.HttpsURLConnection;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 4Q {
    private final String 6;
    private final List 4 = new ArrayList();
    private String 3;
    private String 7;
    private String 9;
    private boolean 5;
    private static boolean 2;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;
    private static transient /* synthetic */ String qdXxAQkJIM = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 4Q(String string) {
        this.6 = string;
    }

    public void 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        4Q.c("\u00ef", (Object)this, (String)((String)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19906)), (long)l);
    }

    public void 3(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = a ^ l;
        4Q.c("\u00ef", (Object)this, (String)((String)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19907)), (long)l);
    }

    public void 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        4Q.c("\u00ef", (Object)this, (String)((String)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19908)), (long)l);
    }

    public void 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        4Q.c("\u00ef", (Object)this, (boolean)((Boolean)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19909)), (long)l);
    }

    public void 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        4Q.c("\u00d3", (Object)4Q.c("C", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19910)), (long)l), (Object)objectArray[1], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19911)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void 7(Object[] var1_1) throws IOException {
        block30: {
            block24: {
                block25: {
                    block23: {
                        block22: {
                            var2_2 = (Long)var1_1[0];
                            v0 = var2_2 = 4Q.a ^ var2_2;
                            var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19912))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19913));
                            var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19914))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19915));
                            var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19916))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19917));
                            var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19918))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19919));
                            var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19920))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19921));
                            var14_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19922))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19923));
                            var16_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19924))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19925));
                            var18_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19926))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19927));
                            var20_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19928))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19929));
                            var22_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19930))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19931));
                            var24_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19932))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19933));
                            var26_14 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19934))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19935));
                            var28_15 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19936))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19937));
                            var30_16 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19938))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19939));
                            var32_17 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19940))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19941));
                            var34_18 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19942))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19943));
                            v1 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19944))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19945));
                            var36_19 = v1 >>> 32;
                            var38_20 = (int)(v1 << 32 >>> 32);
                            var39_21 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19946))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19947));
                            var41_22 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19948))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19949));
                            var43_23 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19950))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19951));
                            var45_24 = 4Q.7();
                            try {
                                try {
                                    v2 = this;
                                    if (!var45_24) break block22;
                                    if (4Q.c("C", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19952)), (long)var2_2) != null) break block23;
                                }
                                catch (IOException v3) {
                                    throw 4Q.a(v3);
                                }
                                v2 = this;
                            }
                            catch (IOException v4) {
                                throw 4Q.a(v4);
                            }
                        }
                        try {
                            if (4Q.c("\u00d3", (Object)4Q.c("C", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19953)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19954)), (long)var2_2) != false) {
                                throw new IllegalArgumentException((String)4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2205)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19955)) ^ var2_2)));
                            }
                        }
                        catch (IOException v5) {
                            throw 4Q.a(v5);
                        }
                    }
                    var46_25 = new 3x(this);
                    v6 = new Object[3];
                    v6[2] = 4Q.c("C", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19957)), (long)var2_2);
                    v6[1] = var14_8;
                    v6[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2206)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19956)) ^ var2_2));
                    4Q.c("\u00d3", (Object)var46_25, (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19958)), (long)var2_2);
                    v7 = new Object[3];
                    v7[2] = 4Q.c("C", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19960)), (long)var2_2);
                    v7[1] = var14_8;
                    v7[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2207)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19959)) ^ var2_2));
                    4Q.c("\u00d3", (Object)var46_25, (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19961)), (long)var2_2);
                    v8 = new Object[3];
                    v8[2] = 4Q.c("C", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19963)), (long)var2_2);
                    v8[1] = var14_8;
                    v8[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2208)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19962)) ^ var2_2));
                    4Q.c("\u00d3", (Object)var46_25, (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19964)), (long)var2_2);
                    v9 = new Object[3];
                    v9[2] = 4Q.c("\u00e4", (boolean)4Q.c("C", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19966)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19967)), (long)var2_2);
                    v9[1] = var14_8;
                    v9[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2209)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19965)) ^ var2_2));
                    4Q.c("\u00d3", (Object)var46_25, (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19968)), (long)var2_2);
                    if (4Q.c("\u00d3", (Object)4Q.c("C", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19969)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19970)), (long)var2_2) != false) break block30;
                    var47_26 /* !! */  = new ArrayList<E>();
                    var48_27 = 4Q.c("\u00d3", (Object)4Q.c("C", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19971)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19972)), (long)var2_2);
                    while (4Q.c("\u00d3", (Object)var48_27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19973)), (long)var2_2) != false) {
                        block28: {
                            block29: {
                                block26: {
                                    block27: {
                                        var49_28 = (7f)4Q.c("\u00d3", (Object)var48_27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19974)), (long)var2_2);
                                        v10 = new 3x(this);
                                        v11 = (int)var45_24;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19975)) < var2_2) break block24;
                                        if (v11 == 0) break block25;
                                        var50_29 = v10;
                                        try {
                                            v12 = new Object[1];
                                            v12[0] = var39_21;
                                            v13 = new Object[3];
                                            v13[2] = 4Q.c("\u00d3", (Object)var49_28, (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19977)), (long)var2_2);
                                            v13[1] = var14_8;
                                            v13[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2210)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19976)) ^ var2_2));
                                            4Q.c("\u00d3", (Object)var50_29, (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19978)), (long)var2_2);
                                            v14 = new Object[1];
                                            v14[0] = var10_6;
                                            v15 = new Object[3];
                                            v15[2] = 4Q.c("\u00d3", (Object)var49_28, (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19980)), (long)var2_2);
                                            v15[1] = var14_8;
                                            v15[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2211)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19979)) ^ var2_2));
                                            4Q.c("\u00d3", (Object)var50_29, (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19981)), (long)var2_2);
                                            v16 = new Object[1];
                                            v16[0] = var26_14;
                                            v17 = new Object[3];
                                            v17[2] = 4Q.c("\u00d3", (Object)var49_28, (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19983)), (long)var2_2);
                                            v17[1] = var14_8;
                                            v17[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2212)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19982)) ^ var2_2));
                                            4Q.c("\u00d3", (Object)var50_29, (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19984)), (long)var2_2);
                                            v18 = var49_28;
                                            if (!var45_24) break block26;
                                            v19 = new Object[1];
                                            v19[0] = var16_9;
                                            if (4Q.c("\u00d3", (Object)v18, (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19985)), (long)var2_2) == null) break block27;
                                        }
                                        catch (IOException v20) {
                                            throw 4Q.a(v20);
                                        }
                                        v21 = new Object[1];
                                        v21[0] = var16_9;
                                        var51_30 = 4Q.c("\u00d3", (Object)var49_28, (Object)v21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19986)), (long)var2_2);
                                        var52_32 = 4Q.c("C", (Object)var51_30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19987)), (long)var2_2);
                                        var52_32 = (var52_32 << 4Q.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2213)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19988)) ^ var2_2))) + 4Q.c("C", (Object)var51_30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19989)), (long)var2_2);
                                        var52_32 = (var52_32 << 4Q.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2214)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19990)) ^ var2_2))) + 4Q.c("C", (Object)var51_30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19991)), (long)var2_2);
                                        v22 = new Object[3];
                                        v22[2] = 4Q.c("\u00e4", (int)var52_32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19993)), (long)var2_2);
                                        v22[1] = var14_8;
                                        v22[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2215)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19992)) ^ var2_2));
                                        4Q.c("\u00d3", (Object)var50_29, (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19994)), (long)var2_2);
                                    }
                                    v18 = var49_28;
                                }
                                v23 = new Object[2];
                                v23[1] = var38_20;
                                v23[0] = var36_19;
                                var51_30 = 4Q.c("\u00d3", (Object)v18, (Object)v23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19995)), (long)var2_2);
                                v24 = new Object[1];
                                v24[0] = var18_10;
                                var52_31 = 4Q.c("\u00d3", (Object)var49_28, (Object)v24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19996)), (long)var2_2);
                                v25 = new Object[1];
                                v25[0] = var28_15;
                                var53_33 = 4Q.c("\u00d3", (Object)var49_28, (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19997)), (long)var2_2);
                                v26 = new Object[1];
                                v26[0] = var34_18;
                                var54_34 = 4Q.c("\u00d3", (Object)var49_28, (Object)v26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19998)), (long)var2_2);
                                v27 = new Object[1];
                                v27[0] = var41_22;
                                var55_35 = 4Q.c("\u00d3", (Object)var49_28, (Object)v27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 19999)), (long)var2_2);
                                if (var51_30 != null) {
                                    var56_36 = new 3x(this);
                                    v28 = new Object[1];
                                    v28[0] = var20_11;
                                    v29 = new Object[3];
                                    v29[2] = 4Q.c("\u00d3", (Object)var51_30, (Object)v28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20001)), (long)var2_2);
                                    v29[1] = var14_8;
                                    v29[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2216)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20000)) ^ var2_2));
                                    4Q.c("\u00d3", (Object)var56_36, (Object)v29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20002)), (long)var2_2);
                                    v30 = new Object[1];
                                    v30[0] = var4_3;
                                    v31 = new Object[3];
                                    v31[2] = 4Q.c("\u00d3", (Object)var51_30, (Object)v30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20004)), (long)var2_2);
                                    v31[1] = var14_8;
                                    v31[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2217)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20003)) ^ var2_2));
                                    4Q.c("\u00d3", (Object)var56_36, (Object)v31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20005)), (long)var2_2);
                                    v32 = new Object[3];
                                    v32[2] = var56_36;
                                    v32[1] = var14_8;
                                    v32[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2218)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20006)) ^ var2_2));
                                    4Q.c("\u00d3", (Object)var50_29, (Object)v32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20007)), (long)var2_2);
                                }
                                if (var52_31 != null) {
                                    var56_36 = new 3x(this);
                                    v33 = new Object[1];
                                    v33[0] = var32_17;
                                    v34 = new Object[3];
                                    v34[2] = 4Q.c("\u00d3", (Object)var52_31, (Object)v33, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20009)), (long)var2_2);
                                    v34[1] = var14_8;
                                    v34[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2219)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20008)) ^ var2_2));
                                    4Q.c("\u00d3", (Object)var56_36, (Object)v34, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20010)), (long)var2_2);
                                    v35 = new Object[3];
                                    v35[2] = var56_36;
                                    v35[1] = var14_8;
                                    v35[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2220)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20011)) ^ var2_2));
                                    4Q.c("\u00d3", (Object)var50_29, (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20012)), (long)var2_2);
                                }
                                if (var53_33 != null) {
                                    var56_36 = new 3x(this);
                                    v36 = new Object[1];
                                    v36[0] = var22_12;
                                    v37 = new Object[3];
                                    v37[2] = 4Q.c("\u00d3", (Object)var53_33, (Object)v36, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20014)), (long)var2_2);
                                    v37[1] = var14_8;
                                    v37[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2221)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20013)) ^ var2_2));
                                    4Q.c("\u00d3", (Object)var56_36, (Object)v37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20015)), (long)var2_2);
                                    v38 = new Object[3];
                                    v38[2] = var56_36;
                                    v38[1] = var14_8;
                                    v38[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2222)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20016)) ^ var2_2));
                                    4Q.c("\u00d3", (Object)var50_29, (Object)v38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20017)), (long)var2_2);
                                }
                                if (var54_34 != null) {
                                    var56_36 = new 3x(this);
                                    v39 = new Object[1];
                                    v39[0] = var6_4;
                                    v40 = new Object[3];
                                    v40[2] = 4Q.c("\u00d3", (Object)var54_34, (Object)v39, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20019)), (long)var2_2);
                                    v40[1] = var14_8;
                                    v40[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2223)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20018)) ^ var2_2));
                                    4Q.c("\u00d3", (Object)var56_36, (Object)v40, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20020)), (long)var2_2);
                                    v41 = new Object[1];
                                    v41[0] = var43_23;
                                    v42 = new Object[3];
                                    v42[2] = 4Q.c("\u00d3", (Object)var54_34, (Object)v41, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20022)), (long)var2_2);
                                    v42[1] = var14_8;
                                    v42[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2224)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20021)) ^ var2_2));
                                    4Q.c("\u00d3", (Object)var56_36, (Object)v42, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20023)), (long)var2_2);
                                    v43 = new Object[1];
                                    v43[0] = var30_16;
                                    v44 = new Object[3];
                                    v44[2] = 4Q.c("\u00d3", (Object)var54_34, (Object)v43, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20025)), (long)var2_2);
                                    v44[1] = var14_8;
                                    v44[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2225)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20024)) ^ var2_2));
                                    4Q.c("\u00d3", (Object)var56_36, (Object)v44, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20026)), (long)var2_2);
                                    v45 = new Object[3];
                                    v45[2] = var56_36;
                                    v45[1] = var14_8;
                                    v45[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2226)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20027)) ^ var2_2));
                                    4Q.c("\u00d3", (Object)var50_29, (Object)v45, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20028)), (long)var2_2);
                                }
                                var56_36 = new ArrayList<E>();
                                var57_37 = 4Q.c("\u00d3", (Object)var55_35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20029)), (long)var2_2);
                                block11: while (4Q.c("\u00d3", (Object)var57_37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20030)), (long)var2_2) != false) {
                                    var58_38 = (2T)4Q.c("\u00d3", (Object)var57_37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20031)), (long)var2_2);
                                    var59_39 = new 3x(this);
                                    try {
                                        v46 = var59_39;
                                        v47 = 4Q.a("i", (int)66, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20032)) ^ var2_2));
                                        v48 = new Object[1];
                                        v48[0] = var12_7;
                                        v49 = new Object[3];
                                        v49[2] = 4Q.c("\u00d3", (Object)var58_38, (Object)v48, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20033)), (long)var2_2);
                                        v50 = v49;
                                        v51 = v49;
                                        v52 = var14_8;
                                        v53 = 1;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20034)) <= var2_2) break block28;
                                        v51[v53] = v52;
                                        v50[0] = v47;
                                        4Q.c("\u00d3", (Object)v46, (Object)v50, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20035)), (long)var2_2);
                                        while (true) lbl-1000:
                                        // 2 sources

                                        {
                                            v46 = var59_39;
                                            v47 = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2227)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20036)) ^ var2_2));
                                            if (!var45_24) break block29;
                                            v54 = new Object[1];
                                            v54[0] = var8_5;
                                            v55 = new Object[3];
                                            v55[2] = 4Q.c("\u00d3", (Object)var58_38, (Object)v54, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20037)), (long)var2_2);
                                            v55[1] = var14_8;
                                            v55[0] = v47;
                                            4Q.c("\u00d3", (Object)v46, (Object)v55, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20038)), (long)var2_2);
                                            v56 = new Object[1];
                                            v56[0] = var24_13;
                                            v57 = new Object[3];
                                            v57[2] = 4Q.c("\u00e4", (boolean)4Q.c("\u00d3", (Object)var58_38, (Object)v56, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20040)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20041)), (long)var2_2);
                                            v57[1] = var14_8;
                                            v57[0] = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2228)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20039)) ^ var2_2));
                                            4Q.c("\u00d3", (Object)var59_39, (Object)v57, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20042)), (long)var2_2);
                                            4Q.c("\u00d3", (Object)var56_36, (Object)var59_39, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20043)), (long)var2_2);
                                            if (var45_24) continue block11;
                                            break;
                                        }
                                    }
                                    catch (IOException v58) {
                                        throw 4Q.a(v58);
                                    }
                                    {
                                        ** while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20044)) < var2_2)
                                    }
lbl322:
                                    // 1 sources

                                    0Z.7(new String[5]);
                                    break;
                                }
                                v46 = var50_29;
                                v47 = 4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2229)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20045)) ^ var2_2));
                            }
                            v59 = new Object[3];
                            v59[2] = 4Q.c("\u00d3", (Object)var56_36, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20046)), (long)var2_2);
                            v50 = v59;
                            v51 = v59;
                            v52 = var14_8;
                            v53 = 1;
                        }
                        v51[v53] = v52;
                        v50[0] = v47;
                        4Q.c("\u00d3", (Object)v46, (Object)v50, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20047)), (long)var2_2);
                        4Q.c("\u00d3", var47_26 /* !! */ , (Object)var50_29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20048)), (long)var2_2);
                        if (var45_24) continue;
                    }
                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20049)) < var2_2) break block30;
                    v10 = var46_25;
                }
                v11 =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2230);
            }
            v60 = new Object[3];
            v60[2] = 4Q.c("\u00d3", var47_26 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20051)), (long)var2_2);
            v60[1] = var14_8;
            v60[0] = 4Q.a("i", (int)v11, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20050)) ^ var2_2));
            4Q.c("\u00d3", (Object)v10, (Object)v60, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20052)), (long)var2_2);
        }
        var47_26 /* !! */  = new URL((String)4Q.c("C", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20053)), (long)var2_2));
        var48_27 = (HttpsURLConnection)4Q.c("\u00d3", var47_26 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20054)), (long)var2_2);
        4Q.c("\u00d3", (Object)var48_27, (Object)4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2231)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20055)) ^ var2_2)), (Object)4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2232)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20056)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20057)), (long)var2_2);
        4Q.c("\u00d3", (Object)var48_27, (Object)4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2233)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20058)) ^ var2_2)), (Object)4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2234)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20059)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20060)), (long)var2_2);
        4Q.c("\u00d3", (Object)var48_27, (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20061)), (long)var2_2);
        4Q.c("\u00d3", (Object)var48_27, (Object)4Q.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2235)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20062)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20063)), (long)var2_2);
        var49_28 = 4Q.c("\u00d3", (Object)var48_27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20064)), (long)var2_2);
        4Q.c("\u00d3", (Object)var49_28, (Object)4Q.c("\u00d3", (Object)4Q.c("\u00d3", (Object)var46_25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20065)), (long)var2_2), (Object)4Q.c("J", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20066)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20067)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20068)), (long)var2_2);
        4Q.c("\u00d3", (Object)var49_28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20069)), (long)var2_2);
        4Q.c("\u00d3", (Object)var49_28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20070)), (long)var2_2);
        4Q.c("\u00d3", (Object)4Q.c("\u00d3", (Object)var48_27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20071)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20072)), (long)var2_2);
        4Q.c("\u00d3", (Object)var48_27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20073)), (long)var2_2);
    }

    public static void 7(boolean bl) {
        2 = bl;
    }

    public static boolean 3() {
        return 2;
    }

    public static boolean 7() {
        boolean bl = 4Q.3();
        return !bl;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        4Q.a = dev.krypton.d.a(966865919473465634L, -67311470397893121L, MethodHandles.lookup().lookupClass()).a(166613469361737L);
                        4Q.h = new Object[99];
                        4Q.i = new String[99];
                        4Q.a();
                        4Q.d = new HashMap<K, V>(13);
                        var11 = 4Q.a ^ 87037734369680L;
                        4Q.7(false);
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
                        var20_3 = new String[28];
                        var18_4 = 0;
                        var17_5 = "\u008a\u001c\r#\u007f\u00e6\u0005\u00d6`\u00e3\u00e0\u00df:\u0091m\u0091\u0010p\u00e1\u00a7x\u00d3\u00ac.\u00f3_\u00c9j&`\u009e\u00bf\u00b4 `\u00a6\u0002\u00bbPA\u009a_\u00b9\u00c6\u00ab\u0017\n!g7r\u00ebj\u00b4\u009a\u00dd\u0013\u0088*\u00adk\u00aa\u001f\b\u00ec\t\u0010\u001b\u00a9\u00e6,?\u00063\u00ebI\t\u00bfb\u00ce\u008fK}\u0010\u001c\\\u00c4\u000f\u00daNm\u0094b\u00cb\u00e5F\u00e4\u0084\u00d2\u0017\u0010|\u0003o4\\\u0006\u00e3X\"\u0097\u00d8\u009e\u008c\u00fb\u00b9\u001c\u0018jQ\u00e3\t\u0093\u00ed&\u00a1\u00b0\u00a5\u0092\u00de\u009c\u0007\u00f2\u008f\u0089\u00da#\\5\u0085\u0012m 0\u0007W\u001e\u00ac\u00a5\u00a4@\u00bc\u008d})\u009fC\u00a2\u00cfu\u00e3\u0082\u009f\u00e55\u00f4\u00c4\u0006*)\u00f1\u0092\u008d\u00f2\u00eb\u00107\u0089\u00f2@\u00ca\u00c6p\u0085\"_Mp\u00dd;:,\u0010\u00bc\u0087\u00ee3)\u00fb\u008e\u00ed\u0082\u00e4@\u00a04\u00d5\u007fq\u0018\u008e\u00f9\u008c3[\u00f7l\u00c3\n\u00eeW\u0002\u0089\u00cc\u00d9\u0002\u007f\u008d\u00ad!\f\u008e\u00b6\u00d4 \u00b7\u00f8<~\u0010_\u0004\u00b1\u00e3i\u0004\n\u0088X'z8\u00a6\u00e9\u00e0\u0015\u00d4\u00a32\u00fb]m\u0005\u00ac)\u001c\u00ee\u0018\u00ac\u00ca\u00d00P\u008a2b\u00d42\u0097\u000e:\u008e\u009a\u00ff\u00f6}c\u00ec\u00d7cZ#\u0010a\u0010XRo\u00f1\u00da\u00c7r\u00cd\u00ec\u001d\u00da\u00f8\u0019B\u0010\u0090yV\u0086\u001f\u000f\u00b6?n\u00dd\u009e\u0091\u00b4!\u0094N\u0010#\u00a4#\u00b6\u0092\u0018\u00b4\u008c~YwU\u00fb\u0006\u0010M\u0010Yl\u0095\u0092\u00d0T\u00be\u00e9\u001bh\u00c1,\u009b\u00ac\u00ae\u00aa\u0010,\u0099{g@\u00af2\u00c5\u00c3n\u001a\u00e5\u001b6\u00f6\u00c7\u0010\u00d7\u009d\u00ae\u00a0\u00a9\u00bd(\u00b7;\u00cb<\u000e\u0081\u00b6\"\u00f7\u0010bp\u00bf@v\u00fd{\u00c7\u00c0\u009cQ$r\u00e6\u00d4vP\u001b\bk\u00a3\u009d\u00cf\u00cd\u009dY\u0091\u00c8\u0094\u0004\u0010%\u0090M\u00d3\u0011\u00b7\u00b2\u00e2\u001d\u008ckz\u000f#\u00db\u00dbC\u001e\u00ff!@\u0085\u008f\u009d\u009aH:\u00e5\u00c8~\u00c2\u0080+\u00fc\u0099,\u00c9\u00e9\u009b:N\u000b]$\u001c2\u00df\u00c6\u0011\u00e6\u00cc\u0012d\u00df\u0081\u00c65\u00fd\u0086\u008f\u00d4'\u00ea\u00a5`j(\u00f0\u00f8\u00e5\u00fc\u0003#\u009fA\u00fa\u00aa#\u0003\u0082\tw<\u00ac\u0094\u00e6\u00a9\u00ea0\u000f\u0087D\u00e8u\u00be\u0087({k\u0018\u0085Kf2s\u001e\u0016\u0010a\u00c3\u00c1\u00aeL\u00a7\u00d3\u00cap\u00b9\u0015q\u00a2\u0006\u009e\u00f2(\u00d2\u0004J\u00e3\u00a0\u00bd@\u00c9\u00ef\u00c0J\u00fe\u00b1n\u0007\u0083\u0098\u00d8\u00ec\u009b\u0015\u00bf\u00c1\u00faGJ1*9\u008eY\u001d\u00dc\u00e8\u0097\u008dU\u00c8\u00f0\u00d2\u0018\u00f9OXY\u000fe\u00aage21\u00eeU\u00cb\u008d\u0087'\u00c4\u008dR\u0083\u00cb\u0094_\u0010\u00c5{);\u00df\u00c3\u008e(\u0016pP\u0019\u00a6\u00af{\u00b5";
                        var19_6 = "\u008a\u001c\r#\u007f\u00e6\u0005\u00d6`\u00e3\u00e0\u00df:\u0091m\u0091\u0010p\u00e1\u00a7x\u00d3\u00ac.\u00f3_\u00c9j&`\u009e\u00bf\u00b4 `\u00a6\u0002\u00bbPA\u009a_\u00b9\u00c6\u00ab\u0017\n!g7r\u00ebj\u00b4\u009a\u00dd\u0013\u0088*\u00adk\u00aa\u001f\b\u00ec\t\u0010\u001b\u00a9\u00e6,?\u00063\u00ebI\t\u00bfb\u00ce\u008fK}\u0010\u001c\\\u00c4\u000f\u00daNm\u0094b\u00cb\u00e5F\u00e4\u0084\u00d2\u0017\u0010|\u0003o4\\\u0006\u00e3X\"\u0097\u00d8\u009e\u008c\u00fb\u00b9\u001c\u0018jQ\u00e3\t\u0093\u00ed&\u00a1\u00b0\u00a5\u0092\u00de\u009c\u0007\u00f2\u008f\u0089\u00da#\\5\u0085\u0012m 0\u0007W\u001e\u00ac\u00a5\u00a4@\u00bc\u008d})\u009fC\u00a2\u00cfu\u00e3\u0082\u009f\u00e55\u00f4\u00c4\u0006*)\u00f1\u0092\u008d\u00f2\u00eb\u00107\u0089\u00f2@\u00ca\u00c6p\u0085\"_Mp\u00dd;:,\u0010\u00bc\u0087\u00ee3)\u00fb\u008e\u00ed\u0082\u00e4@\u00a04\u00d5\u007fq\u0018\u008e\u00f9\u008c3[\u00f7l\u00c3\n\u00eeW\u0002\u0089\u00cc\u00d9\u0002\u007f\u008d\u00ad!\f\u008e\u00b6\u00d4 \u00b7\u00f8<~\u0010_\u0004\u00b1\u00e3i\u0004\n\u0088X'z8\u00a6\u00e9\u00e0\u0015\u00d4\u00a32\u00fb]m\u0005\u00ac)\u001c\u00ee\u0018\u00ac\u00ca\u00d00P\u008a2b\u00d42\u0097\u000e:\u008e\u009a\u00ff\u00f6}c\u00ec\u00d7cZ#\u0010a\u0010XRo\u00f1\u00da\u00c7r\u00cd\u00ec\u001d\u00da\u00f8\u0019B\u0010\u0090yV\u0086\u001f\u000f\u00b6?n\u00dd\u009e\u0091\u00b4!\u0094N\u0010#\u00a4#\u00b6\u0092\u0018\u00b4\u008c~YwU\u00fb\u0006\u0010M\u0010Yl\u0095\u0092\u00d0T\u00be\u00e9\u001bh\u00c1,\u009b\u00ac\u00ae\u00aa\u0010,\u0099{g@\u00af2\u00c5\u00c3n\u001a\u00e5\u001b6\u00f6\u00c7\u0010\u00d7\u009d\u00ae\u00a0\u00a9\u00bd(\u00b7;\u00cb<\u000e\u0081\u00b6\"\u00f7\u0010bp\u00bf@v\u00fd{\u00c7\u00c0\u009cQ$r\u00e6\u00d4vP\u001b\bk\u00a3\u009d\u00cf\u00cd\u009dY\u0091\u00c8\u0094\u0004\u0010%\u0090M\u00d3\u0011\u00b7\u00b2\u00e2\u001d\u008ckz\u000f#\u00db\u00dbC\u001e\u00ff!@\u0085\u008f\u009d\u009aH:\u00e5\u00c8~\u00c2\u0080+\u00fc\u0099,\u00c9\u00e9\u009b:N\u000b]$\u001c2\u00df\u00c6\u0011\u00e6\u00cc\u0012d\u00df\u0081\u00c65\u00fd\u0086\u008f\u00d4'\u00ea\u00a5`j(\u00f0\u00f8\u00e5\u00fc\u0003#\u009fA\u00fa\u00aa#\u0003\u0082\tw<\u00ac\u0094\u00e6\u00a9\u00ea0\u000f\u0087D\u00e8u\u00be\u0087({k\u0018\u0085Kf2s\u001e\u0016\u0010a\u00c3\u00c1\u00aeL\u00a7\u00d3\u00cap\u00b9\u0015q\u00a2\u0006\u009e\u00f2(\u00d2\u0004J\u00e3\u00a0\u00bd@\u00c9\u00ef\u00c0J\u00fe\u00b1n\u0007\u0083\u0098\u00d8\u00ec\u009b\u0015\u00bf\u00c1\u00faGJ1*9\u008eY\u001d\u00dc\u00e8\u0097\u008dU\u00c8\u00f0\u00d2\u0018\u00f9OXY\u000fe\u00aage21\u00eeU\u00cb\u008d\u0087'\u00c4\u008dR\u0083\u00cb\u0094_\u0010\u00c5{);\u00df\u00c3\u008e(\u0016pP\u0019\u00a6\u00af{\u00b5".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl24:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = 4Q.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00e4\u00cf\u0012gC\u00d5D\u0090HL\u0080%P!bZ\u0018\u0098\u00d9\u00e3\u00f7\u00ae\u00d0\u00f0\u00c1\u00e5\u00f5J\u00ab9\u00a0\u0088\u00a3\u00b70f\u009b\u00f7\u00ea\u00dc\u00a4";
                            var19_6 = "\u00e4\u00cf\u0012gC\u00d5D\u0090HL\u0080%P!bZ\u0018\u0098\u00d9\u00e3\u00f7\u00ae\u00d0\u00f0\u00c1\u00e5\u00f5J\u00ab9\u00a0\u0088\u00a3\u00b70f\u009b\u00f7\u00ea\u00dc\u00a4".length();
                            var16_7 = 16;
                            var15_8 = -1;
lbl38:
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
lbl43:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = 4Q.a(var21_9).intern();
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
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                4Q.b = var20_3;
                4Q.c = new String[28];
                4Q.g = new HashMap<K, V>(13);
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
                var4_14 = "}\\\"\u00d9z\u0002X\u00e7\r\u0016\u00bc\u001b2Z\u0091n";
                var5_15 = "}\\\"\u00d9z\u0002X\u00e7\r\u0016\u00bc\u001b2Z\u0091n".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl77:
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
        4Q.e = var6_12;
        4Q.f = new Integer[2];
    }

    private static IOException a(IOException iOException) {
        return iOException;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2236)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20074))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2237));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11172)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11173)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11174), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11175));
            4Q.c[n2] = 4Q.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 4Q.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11176)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11177)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11178)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20075))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2238));
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11179)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11180)), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11181), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2239))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2240))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2241))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4Q.class, 2242));
            4Q.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 4Q.b(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11182)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11183)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11184)) + methodType.toString(), exception);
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
            case 0 -> 42;
            case 1 -> 34;
            case 2 -> 52;
            case 3 -> 8;
            case 4 -> 37;
            case 5 -> 39;
            case 6 -> 30;
            case 7 -> 38;
            case 8 -> 35;
            case 9 -> 14;
            case 10 -> 46;
            case 11 -> 54;
            case 12 -> 32;
            case 13 -> 36;
            case 14 -> 10;
            case 15 -> 28;
            case 16 -> 29;
            case 17 -> 41;
            case 18 -> 18;
            case 19 -> 20;
            case 20 -> 44;
            case 21 -> 11;
            case 22 -> 43;
            case 23 -> 12;
            case 24 -> 40;
            case 25 -> 22;
            case 26 -> 16;
            case 27 -> 47;
            case 28 -> 4;
            case 29 -> 5;
            case 30 -> 56;
            case 31 -> 51;
            case 32 -> 24;
            case 33 -> 61;
            case 34 -> 23;
            case 35 -> 0;
            case 36 -> 58;
            case 37 -> 45;
            case 38 -> 27;
            case 39 -> 33;
            case 40 -> 13;
            case 41 -> 7;
            case 42 -> 25;
            case 43 -> 48;
            case 44 -> 26;
            case 45 -> 9;
            case 46 -> 15;
            case 47 -> 60;
            case 48 -> 3;
            case 49 -> 55;
            case 50 -> 57;
            case 51 -> 53;
            case 52 -> 1;
            case 53 -> 50;
            case 54 -> 59;
            case 55 -> 31;
            case 56 -> 62;
            case 57 -> 63;
            case 58 -> 19;
            case 59 -> 2;
            case 60 -> 21;
            case 61 -> 49;
            case 62 -> 6;
            default -> 17;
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
        4Q.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11185);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11186);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11187);
        objectArray[3] = Boolean.TYPE;
        4Q.i[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11188);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11189);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11190);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11191);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11192);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11193);
        objectArray[9] = Void.TYPE;
        4Q.i[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11194);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11195);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11196);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11197);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11198);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11199);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11200);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11201);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11202);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11203);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11204);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11205);
        objectArray[21] = Integer.TYPE;
        4Q.i[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11206);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11207);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11208);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11209);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11210);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11211);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11212);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11213);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11214);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11215);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11216);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11217);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11218);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11219);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11220);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11221);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11222);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11223);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11224);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11225);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11226);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11227);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11228);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11229);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11230);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11231);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11232);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11233);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11234);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11235);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11236);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11237);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11238);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11239);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11240);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11241);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11242);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11243);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11244);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11245);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11246);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11247);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11248);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11249);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11250);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11251);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11252);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11253);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11254);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11255);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11256);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11257);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11258);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11259);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11260);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11261);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11262);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11263);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11264);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11265);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11266);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11267);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11268);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11269);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11270);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11271);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11272);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11273);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11274);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11275);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11276);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11277);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11278);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11279);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11280);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11281);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11282);
        Object[] objectArray2 = objectArray;
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11283);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 4Q.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                4Q.h[n] = clazz = Class.forName(i[n]);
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
        Field field = 4Q.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 4Q.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 4Q.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = 4Q.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 4Q.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 4Q.a(clazz3, string2, clazz2)) != null) {
                    4Q.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 4Q.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        4Q.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11284))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 4Q.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20076), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11285)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 4Q.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 4Q.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 4Q.a(l, l2);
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
                clazz3 = 4Q.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 4Q.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 4Q.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        4Q.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11286))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 4Q.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20077), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 4Q.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        4Q.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11287))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 4Q.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4Q.class, 20078), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11288)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11289));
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
            if (c == 'C' || c == '\u00ef' || c == 'J' || c == '\u00c8') {
                field = 4Q.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'C' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ef' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'J' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 4Q.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d3' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00e4' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11290)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11291)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11292)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 4Q.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11293)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11294)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4Q.class, 11295)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(4Q.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(4Q.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(4Q.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

