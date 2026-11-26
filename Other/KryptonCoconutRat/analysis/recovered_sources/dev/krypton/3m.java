/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.4d;
import dev.krypton.4j;
import dev.krypton.4r;
import dev.krypton.6n;
import dev.krypton.7G;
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
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2561;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 3m
implements 4r {
    private static final SimpleDateFormat 9;
    private final 4j 7;
    private final 4j 6;
    private final 4j 74;
    private final 4j 2;
    private final 4d 78;
    private long 8;
    private String 7d;
    private int 4;
    private String 7U;
    private String 1;
    private String 3;
    private String 73;
    private float 7Y;
    private float 7F;
    private float 7C;
    private long 5;
    private class_2561 71;
    private String 0;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;
    private static final long[] f;
    private static final Long[] g;
    private static final Map h;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String odhcpYeGAD = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    3m(4j j, 4j j2, 4j j3, int n, int n2, byte by, 4j j4, 4d d2) {
        long l = ((long)n << 32 | (long)n2 << 40 >>> 32 | (long)by << 56 >>> 56) ^ a;
        3m.c("N", (Object)this, (long)3m.b("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3m.class, 1908)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16909)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16910)), (long)l);
        3m.c("N", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9340)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16911)), (long)l);
        3m.c("N", (Object)this, (int)((int)e), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16912)), (long)l);
        3m.c("N", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9341)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16913)), (long)l);
        3m.c("N", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9342)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16914)), (long)l);
        3m.c("N", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9343)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16915)), (long)l);
        3m.c("N", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9344)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16916)), (long)l);
        3m.c("N", (Object)this, (long)3m.b("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3m.class, 1909)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16917)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16918)), (long)l);
        3m.c("N", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9345)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16919)), (long)l);
        this.7 = j;
        this.6 = j2;
        this.74 = j3;
        this.2 = j4;
        this.78 = d2;
    }

    @Override
    public void 4(Object[] objectArray) {
        Object object;
        reference v28;
        Object object2;
        reference v25;
        Object object3;
        CallSite callSite;
        CallSite callSite2;
        CallSite callSite3;
        CallSite callSite4;
        CallSite callSite5;
        CallSite callSite6;
        boolean bl;
        long l;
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
        6n n;
        block39: {
            block38: {
                CallSite callSite7;
                long l12;
                block37: {
                    block36: {
                        CallSite callSite8;
                        CallSite callSite9;
                        long l13;
                        block35: {
                            block34: {
                                Object object4;
                                long l14;
                                block32: {
                                    block33: {
                                        block31: {
                                            0Z[] zArray;
                                            block30: {
                                                boolean bl2;
                                                long l15;
                                                block29: {
                                                    block28: {
                                                        n = (6n)objectArray[0];
                                                        l11 = (Long)objectArray[4];
                                                        long l16 = l11;
                                                        l10 = (l16 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16920))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16921));
                                                        l9 = (l16 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16922))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16923));
                                                        l8 = (l16 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16924))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16925));
                                                        l7 = (l16 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16926))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16927));
                                                        l15 = (l16 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16928))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16929));
                                                        l6 = (l16 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16930))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16931));
                                                        l5 = (l16 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16932))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16933));
                                                        l4 = (l16 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16934))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16935));
                                                        l3 = (l16 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16936))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16937));
                                                        l12 = (l16 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16938))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16939));
                                                        l13 = (l16 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16940))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16941));
                                                        l2 = (l16 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16942))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16943));
                                                        l14 = (l16 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16944))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16945));
                                                        l = (l16 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16946))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16947));
                                                        zArray = 7G.1();
                                                        callSite9 = 3m.c("E", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16948)), (long)l11);
                                                        try {
                                                            try {
                                                                if (3m.c("j", (Object)3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16949)), (long)l11), (long)l15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16950)), (long)l11) == false || 3m.c("\u00c8", (Object)callSite9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16951)), (long)l11) == null) break block28;
                                                            }
                                                            catch (2Q q) {
                                                                throw 3m.a(q);
                                                            }
                                                            bl2 = true;
                                                            break block29;
                                                        }
                                                        catch (2Q q) {
                                                            throw 3m.a(q);
                                                        }
                                                    }
                                                    bl2 = false;
                                                }
                                                bl = bl2;
                                                callSite6 = 3m.c("j", (Object)3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16952)), (long)l11), (long)l15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16953)), (long)l11);
                                                callSite5 = 3m.c("j", (Object)3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16954)), (long)l11), (long)l15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16955)), (long)l11);
                                                try {
                                                    object4 = 3m.c("j", (Object)3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16956)), (long)l11), (long)l15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16957)), (long)l11);
                                                    if (l11 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16958)) || zArray != null) break block30;
                                                    if (object4 == false) break block31;
                                                }
                                                catch (2Q q) {
                                                    throw 3m.a(q);
                                                }
                                                object4 = bl;
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (zArray != null) break block32;
                                                                if (object4 != false) break block33;
                                                            }
                                                            catch (2Q q) {
                                                                throw 3m.a(q);
                                                            }
                                                            object4 = callSite6;
                                                            if (zArray != null) break block32;
                                                        }
                                                        catch (2Q q) {
                                                            throw 3m.a(q);
                                                        }
                                                        if (object4 != false) break block33;
                                                    }
                                                    catch (2Q q) {
                                                        throw 3m.a(q);
                                                    }
                                                    object4 = callSite5;
                                                    if (l11 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16959)) || zArray != null) break block32;
                                                }
                                                catch (2Q q) {
                                                    throw 3m.a(q);
                                                }
                                                if (object4 != false) break block33;
                                            }
                                            catch (2Q q) {
                                                throw 3m.a(q);
                                            }
                                        }
                                        return;
                                    }
                                    object4 = bl;
                                }
                                try {
                                    if (object4 == false) break block34;
                                    Object[] objectArray2 = new Object[2];
                                    objectArray2[1] = 3m.c("j", (Object)3m.c("\u00c8", (Object)callSite9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16960)), (long)l11), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16961)), (long)l11);
                                    objectArray2[0] = l14;
                                    callSite8 = 3m.c("j", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16962)), (long)l11);
                                    break block35;
                                }
                                catch (2Q q) {
                                    throw 3m.a(q);
                                }
                            }
                            callSite8 = null;
                        }
                        callSite4 = callSite8;
                        try {
                            if (callSite6 == false) break block36;
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = l13;
                            objectArray3[0] = (int)3m.c("j", (Object)callSite9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16963)), (long)l11);
                            callSite7 = 3m.c("j", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16964)), (long)l11);
                            break block37;
                        }
                        catch (2Q q) {
                            throw 3m.a(q);
                        }
                    }
                    callSite7 = null;
                }
                callSite3 = callSite7;
                try {
                    if (callSite5 == false) break block38;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l12;
                    callSite2 = 3m.c("j", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16965)), (long)l11);
                    break block39;
                }
                catch (2Q q) {
                    throw 3m.a(q);
                }
            }
            callSite2 = null;
        }
        CallSite callSite10 = callSite2;
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = callSite10;
        objectArray5[2] = l8;
        objectArray5[1] = callSite3;
        objectArray5[0] = callSite4;
        3m.c("j", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16966)), (long)l11);
        Object[] objectArray6 = new Object[7];
        objectArray6[6] = Float.valueOf((float)3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16969)), (long)l11));
        objectArray6[5] = Float.valueOf((float)3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16968)), (long)l11));
        objectArray6[4] = Float.valueOf((float)3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16967)), (long)l11));
        objectArray6[3] = (boolean)callSite5;
        objectArray6[2] = (boolean)callSite6;
        objectArray6[1] = l;
        objectArray6[0] = bl;
        CallSite callSite11 = 3m.c("E", (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16970)), (long)l11);
        try {
            callSite = callSite11;
            object3 = bl ? (Object)3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16971)), (long)l11) : ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 220));
        }
        catch (2Q q) {
            throw 3m.a(q);
        }
        try {
            v25 = callSite - object3;
            object2 = callSite6 != false ? (Object)3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16972)), (long)l11) : ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 221));
        }
        catch (2Q q) {
            throw 3m.a(q);
        }
        try {
            v28 = v25 - object2;
            object = callSite5 != false ? (Object)3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16973)), (long)l11) : ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 222));
        }
        catch (2Q q) {
            throw 3m.a(q);
        }
        reference var42_27 = v28 - object;
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = Float.valueOf((float)callSite11);
        objectArray7[0] = l10;
        Object[] objectArray8 = new Object[4];
        objectArray8[3] = l3;
        objectArray8[2] = Float.valueOf((float)callSite11);
        objectArray8[1] = Float.valueOf((float)3m.c("j", (Object)n, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16975)), (long)l11));
        objectArray8[0] = 3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16974)), (long)l11);
        CallSite callSite12 = 3m.c("j", (Object)n, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16976)), (long)l11);
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = l2;
        objectArray9[2] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 224));
        objectArray9[1] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 223));
        objectArray9[0] = 3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16977)), (long)l11);
        CallSite callSite13 = 3m.c("j", (Object)n, (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16978)), (long)l11);
        Object[] objectArray10 = new Object[6];
        objectArray10[5] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 225));
        objectArray10[4] = Float.valueOf((float)callSite11);
        objectArray10[3] = Float.valueOf((float)callSite13);
        objectArray10[2] = Float.valueOf((float)callSite12);
        objectArray10[1] = 3m.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3m.class, 1910)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16979)) ^ l11));
        objectArray10[0] = l7;
        3m.c("j", (Object)n, (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16980)), (long)l11);
        Object[] objectArray11 = new Object[10];
        objectArray11[9] = callSite10;
        objectArray11[8] = callSite3;
        objectArray11[7] = callSite4;
        objectArray11[6] = Float.valueOf((float)var42_27);
        objectArray11[5] = Float.valueOf((float)callSite11);
        objectArray11[4] = Float.valueOf((float)callSite13);
        objectArray11[3] = l9;
        objectArray11[2] = Float.valueOf((float)callSite12);
        objectArray11[1] = 3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16982)), (long)l11);
        objectArray11[0] = 3m.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3m.class, 1911)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16981)) ^ l11));
        3m.c("j", (Object)n, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16983)), (long)l11);
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l6;
        Object[] objectArray13 = new Object[7];
        objectArray13[6] = 3m.c("j", (Object)n, (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16984)), (long)l11);
        objectArray13[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3m.class, 1685);
        objectArray13[4] = (double)(callSite13 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 226)));
        objectArray13[3] = (double)(callSite12 + callSite11);
        objectArray13[2] = (double)callSite13;
        objectArray13[1] = (double)callSite12;
        objectArray13[0] = l5;
        3m.c("E", (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16985)), (long)l11);
        Object[] objectArray14 = new Object[13];
        objectArray14[12] = Float.valueOf((float)3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16988)), (long)l11));
        objectArray14[11] = Float.valueOf((float)3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16987)), (long)l11));
        objectArray14[10] = l4;
        objectArray14[9] = Float.valueOf((float)3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16986)), (long)l11));
        objectArray14[8] = callSite10;
        objectArray14[7] = callSite3;
        objectArray14[6] = callSite4;
        objectArray14[5] = (boolean)callSite5;
        objectArray14[4] = (boolean)callSite6;
        objectArray14[3] = bl;
        objectArray14[2] = Float.valueOf((float)callSite13);
        objectArray14[1] = Float.valueOf((float)callSite12);
        objectArray14[0] = n;
        3m.c("E", (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16989)), (long)l11);
    }

    private static float 8(Object[] objectArray) {
        float f;
        block18: {
            float f2;
            float f3;
            long l;
            long l2;
            float f4;
            block20: {
                block19: {
                    boolean bl;
                    boolean bl2;
                    block14: {
                        boolean bl3;
                        block15: {
                            float f5;
                            float f6;
                            float f7;
                            block17: {
                                block16: {
                                    0Z[] zArray;
                                    block12: {
                                        boolean bl4;
                                        block13: {
                                            bl4 = (Boolean)objectArray[2];
                                            float f8 = ((Float)objectArray[4]).floatValue();
                                            f4 = ((Float)objectArray[6]).floatValue();
                                            boolean bl5 = (Boolean)objectArray[0];
                                            l2 = (Long)objectArray[1];
                                            f7 = ((Float)objectArray[5]).floatValue();
                                            bl3 = (Boolean)objectArray[3];
                                            l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16990))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16991));
                                            f =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 227);
                                            bl2 = true;
                                            zArray = 7G.1();
                                            try {
                                                bl = bl5;
                                                if (zArray != null) break block12;
                                                if (!bl) break block13;
                                            }
                                            catch (2Q q) {
                                                throw 3m.a(q);
                                            }
                                            Object[] objectArray2 = new Object[3];
                                            objectArray2[2] = l;
                                            objectArray2[1] = Float.valueOf(f8);
                                            objectArray2[0] = 3m.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3m.class, 1912)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16992)) ^ l2));
                                            f += 3m.c("E", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16993)), (long)l2);
                                            bl2 = false;
                                        }
                                        bl = bl4;
                                    }
                                    try {
                                        try {
                                            try {
                                                if (zArray != null) break block14;
                                                if (!bl) break block15;
                                            }
                                            catch (2Q q) {
                                                throw 3m.a(q);
                                            }
                                            f6 = f;
                                            if (!bl2) break block16;
                                        }
                                        catch (2Q q) {
                                            throw 3m.a(q);
                                        }
                                        f5 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 228);
                                        break block17;
                                    }
                                    catch (2Q q) {
                                        throw 3m.a(q);
                                    }
                                }
                                f5 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 229);
                            }
                            Object[] objectArray3 = new Object[3];
                            objectArray3[2] = l;
                            objectArray3[1] = Float.valueOf(f7);
                            objectArray3[0] = 3m.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3m.class, 1913)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16994)) ^ l2));
                            f = f6 + (f5 + 3m.c("E", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16995)), (long)l2));
                            bl2 = false;
                        }
                        bl = bl3;
                    }
                    try {
                        try {
                            if (!bl) break block18;
                            f3 = f;
                            if (!bl2) break block19;
                        }
                        catch (2Q q) {
                            throw 3m.a(q);
                        }
                        f2 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 230);
                        break block20;
                    }
                    catch (2Q q) {
                        throw 3m.a(q);
                    }
                }
                f2 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 231);
            }
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l;
            objectArray4[1] = Float.valueOf(f4);
            objectArray4[0] = 3m.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3m.class, 1914)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16996)) ^ l2));
            f = f3 + (f2 + 3m.c("E", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16997)), (long)l2));
        }
        return f + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 232));
    }

    private static float 7(Object[] objectArray) {
        float f;
        long l = (Long)objectArray[2];
        float f2 = ((Float)objectArray[1]).floatValue();
        String string = (String)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16998))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 16999));
        try {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = string;
            f = 3m.c("E", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17000)), (long)l) != false ? ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 233)) : ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 234));
        }
        catch (2Q q) {
            throw 3m.a(q);
        }
        float f3 = f;
        return f3 + f2;
    }

    private static void 3(Object[] objectArray) {
        boolean bl;
        boolean bl2;
        float f;
        Object object;
        long l;
        6n n;
        String string;
        long l2;
        float f2;
        float f3;
        block9: {
            boolean bl3;
            block10: {
                0Z[] zArray;
                float f4;
                String string2;
                block7: {
                    boolean bl4;
                    block8: {
                        f3 = ((Float)objectArray[2]).floatValue();
                        f2 = ((Float)objectArray[12]).floatValue();
                        float f5 = ((Float)objectArray[9]).floatValue();
                        bl3 = (Boolean)objectArray[5];
                        string2 = (String)objectArray[7];
                        bl4 = (Boolean)objectArray[4];
                        l2 = (Long)objectArray[10];
                        float f6 = ((Float)objectArray[1]).floatValue();
                        boolean bl5 = (Boolean)objectArray[3];
                        string = (String)objectArray[8];
                        f4 = ((Float)objectArray[11]).floatValue();
                        String string3 = (String)objectArray[6];
                        n = (6n)objectArray[0];
                        l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17001))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17002));
                        object = f6 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 235));
                        f = f3 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 236));
                        zArray = 7G.1();
                        bl2 = true;
                        try {
                            bl = bl5;
                            if (zArray != null) break block7;
                            if (!bl) break block8;
                        }
                        catch (2Q q) {
                            throw 3m.a(q);
                        }
                        Object[] objectArray2 = new Object[9];
                        objectArray2[8] = bl2;
                        objectArray2[7] = l;
                        objectArray2[6] = Float.valueOf(f3);
                        objectArray2[5] = Float.valueOf(f);
                        objectArray2[4] = Float.valueOf(object);
                        objectArray2[3] = Float.valueOf(f5);
                        objectArray2[2] = string3;
                        objectArray2[1] = 3m.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3m.class, 1915)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17003)) ^ l2));
                        objectArray2[0] = n;
                        object = 3m.c("E", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17004)), (long)l2);
                        bl2 = false;
                    }
                    bl = bl4;
                }
                try {
                    if (zArray != null) break block9;
                    if (!bl) break block10;
                }
                catch (2Q q) {
                    throw 3m.a(q);
                }
                Object[] objectArray3 = new Object[9];
                objectArray3[8] = bl2;
                objectArray3[7] = l;
                objectArray3[6] = Float.valueOf(f3);
                objectArray3[5] = Float.valueOf(f);
                objectArray3[4] = Float.valueOf(object);
                objectArray3[3] = Float.valueOf(f4);
                objectArray3[2] = string2;
                objectArray3[1] = 3m.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3m.class, 1916)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17005)) ^ l2));
                objectArray3[0] = n;
                object = 3m.c("E", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17006)), (long)l2);
                bl2 = false;
            }
            bl = bl3;
        }
        try {
            if (bl) {
                Object[] objectArray4 = new Object[9];
                objectArray4[8] = bl2;
                objectArray4[7] = l;
                objectArray4[6] = Float.valueOf(f3);
                objectArray4[5] = Float.valueOf(f);
                objectArray4[4] = Float.valueOf(object);
                objectArray4[3] = Float.valueOf(f2);
                objectArray4[2] = string;
                objectArray4[1] = 3m.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3m.class, 1917)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17007)) ^ l2));
                objectArray4[0] = n;
                3m.c("E", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17008)), (long)l2);
            }
        }
        catch (2Q q) {
            throw 3m.a(q);
        }
    }

    private static float 2(Object[] objectArray) {
        Object object;
        float f;
        block7: {
            Object[] objectArray2;
            long l;
            long l2;
            long l3;
            long l4;
            6n n;
            String string;
            float f2;
            long l5;
            block8: {
                block9: {
                    Object object2;
                    0Z[] zArray;
                    long l6;
                    long l7;
                    long l8;
                    long l9;
                    float f3;
                    String string2;
                    block6: {
                        long l10;
                        float f4;
                        block5: {
                            boolean bl = (Boolean)objectArray[8];
                            f4 = ((Float)objectArray[4]).floatValue();
                            l5 = (Long)objectArray[7];
                            string2 = (String)objectArray[1];
                            f3 = ((Float)objectArray[6]).floatValue();
                            f2 = ((Float)objectArray[5]).floatValue();
                            string = (String)objectArray[2];
                            n = (6n)objectArray[0];
                            f = ((Float)objectArray[3]).floatValue();
                            long l11 = l5 = a ^ l5;
                            l9 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17009))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17010));
                            l4 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17011))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17012));
                            l3 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17013))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17014));
                            l2 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17015))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17016));
                            l10 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17017))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17018));
                            l8 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17019))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17020));
                            l7 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17021))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17022));
                            l = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17023))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17024));
                            l6 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17025))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17026));
                            zArray = 7G.1();
                            try {
                                if (!bl) break block5;
                                object2 = f4;
                                break block6;
                            }
                            catch (2Q q) {
                                throw 3m.a(q);
                            }
                        }
                        Object[] objectArray3 = new Object[4];
                        objectArray3[3] = l10;
                        objectArray3[2] = Float.valueOf(f3);
                        objectArray3[1] = Float.valueOf(f4);
                        objectArray3[0] = n;
                        object2 = 3m.c("E", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17027)), (long)l5);
                    }
                    object = object2;
                    try {
                        objectArray2 = zArray;
                        if (l5 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17028))) {
                            if (objectArray2 != null) break block7;
                            Object[] objectArray4 = new Object[2];
                            objectArray4[1] = l9;
                            objectArray2 = objectArray4;
                            objectArray4[0] = string2;
                        }
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17029)) < l5) break block8;
                        if (3m.c("E", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17030)), (long)l5) == false) break block9;
                    }
                    catch (2Q q) {
                        throw 3m.a(q);
                    }
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l7;
                    Object[] objectArray6 = new Object[6];
                    objectArray6[5] = 3m.c("j", (Object)n, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17031)), (long)l5);
                    objectArray6[4] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 238));
                    objectArray6[3] = Float.valueOf(f2 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 237)));
                    objectArray6[2] = Float.valueOf(object);
                    objectArray6[1] = l8;
                    objectArray6[0] = string2;
                    3m.c("E", (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17032)), (long)l5);
                    Object[] objectArray7 = new Object[4];
                    objectArray7[3] = Float.valueOf(f3);
                    objectArray7[2] = Float.valueOf(object += ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3m.class, 239)));
                    objectArray7[1] = l6;
                    objectArray7[0] = n;
                    object = 3m.c("E", (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17033)), (long)l5);
                }
                Object[] objectArray8 = new Object[1];
                objectArray2 = objectArray8;
                objectArray8[0] = l3;
            }
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l3;
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l;
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l4;
            Object[] objectArray12 = new Object[6];
            objectArray12[5] = false;
            objectArray12[4] = 3m.c("j", (Object)n, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17037)), (long)l5);
            objectArray12[3] = l2;
            objectArray12[2] = (double)((int)((double)f2 - 3m.c("j", (Object)3m.c("E", (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17035)), (long)l5), (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17036)), (long)l5) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3m.class, 1686))));
            objectArray12[1] = (double)((int)object);
            objectArray12[0] = string;
            3m.c("j", (Object)3m.c("E", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17034)), (long)l5), (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17038)), (long)l5);
        }
        return object + f;
    }

    private String 1(Object[] objectArray) {
        3m m;
        long l;
        block4: {
            block5: {
                int n = (Integer)objectArray[0];
                l = (Long)objectArray[1];
                l = a ^ l;
                0Z[] zArray = 7G.1();
                try {
                    try {
                        m = this;
                        if (zArray != null) break block4;
                        if (3m.c("\u00c8", (Object)m, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17039)), (long)l) == n) break block5;
                    }
                    catch (2Q q) {
                        throw 3m.a(q);
                    }
                    3m.c("N", (Object)this, (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17040)), (long)l);
                    3m.c("N", (Object)this, (String)((Object)3m.c("j", (Object)3m.c("j", (Object)3m.c("j", (Object)new StringBuilder(), (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17041)), (long)l), (Object)3m.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3m.class, 1918)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17042)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17043)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17044)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17045)), (long)l);
                }
                catch (2Q q) {
                    throw 3m.a(q);
                }
            }
            m = this;
        }
        return 3m.c("\u00c8", (Object)m, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17046)), (long)l);
    }

    private String 6(Object[] objectArray) {
        3m m;
        long l;
        block4: {
            block5: {
                l = (Long)objectArray[0];
                l = a ^ l;
                0Z[] zArray = 7G.1();
                reference var5_4 = 3m.c("E", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17047)), (long)l) / 3m.b("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3m.class, 1919)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17048)) ^ l));
                try {
                    try {
                        m = this;
                        if (zArray != null) break block4;
                        if (3m.c("\u00c8", (Object)m, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17049)), (long)l) == var5_4) break block5;
                    }
                    catch (2Q q) {
                        throw 3m.a(q);
                    }
                    3m.c("N", (Object)this, (long)var5_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17050)), (long)l);
                    3m.c("N", (Object)this, (String)((Object)3m.c("j", (Object)3m.c("\u00f6", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17051)), (long)l), (Object)new Date(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17052)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17053)), (long)l);
                }
                catch (2Q q) {
                    throw 3m.a(q);
                }
            }
            m = this;
        }
        return 3m.c("\u00c8", (Object)m, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17054)), (long)l);
    }

    private String 8(Object[] objectArray) {
        3m m;
        long l;
        block4: {
            block5: {
                l = (Long)objectArray[0];
                class_2561 class_25612 = (class_2561)objectArray[1];
                l = a ^ l;
                0Z[] zArray = 7G.1();
                try {
                    try {
                        m = this;
                        if (zArray != null) break block4;
                        if (3m.c("\u00c8", (Object)m, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17055)), (long)l) == class_25612) break block5;
                    }
                    catch (2Q q) {
                        throw 3m.a(q);
                    }
                    3m.c("N", (Object)this, (class_2561)class_25612, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17056)), (long)l);
                    3m.c("N", (Object)this, (String)((Object)3m.c("j", (Object)class_25612, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17057)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17058)), (long)l);
                }
                catch (2Q q) {
                    throw 3m.a(q);
                }
            }
            m = this;
        }
        return 3m.c("\u00c8", (Object)m, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17059)), (long)l);
    }

    private void 2(Object[] objectArray) {
        block32: {
            String string;
            long l;
            long l2;
            String string2;
            long l3;
            block31: {
                0Z[] zArray;
                block29: {
                    block30: {
                        String string3;
                        block27: {
                            block28: {
                                String string4;
                                block26: {
                                    block25: {
                                        l3 = (Long)objectArray[2];
                                        string2 = (String)objectArray[3];
                                        string3 = (String)objectArray[1];
                                        string4 = (String)objectArray[0];
                                        long l4 = l3 = a ^ l3;
                                        l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17060))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17061));
                                        long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17062))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17063));
                                        l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17064))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17065));
                                        zArray = 7G.1();
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l5;
                                        CallSite callSite = 3m.c("E", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17066)), (long)l3);
                                        try {
                                            try {
                                                if (zArray != null) break block25;
                                                if (3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17067)), (long)l3) == callSite) break block26;
                                            }
                                            catch (2Q q) {
                                                throw 3m.a(q);
                                            }
                                            3m.c("N", (Object)this, (long)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17068)), (long)l3);
                                            3m.c("N", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9346)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17069)), (long)l3);
                                            3m.c("N", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9347)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17070)), (long)l3);
                                        }
                                        catch (2Q q) {
                                            throw 3m.a(q);
                                        }
                                    }
                                    3m.c("N", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9348)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17071)), (long)l3);
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                string = string4;
                                                if (zArray != null) break block27;
                                                if (string == null) break block28;
                                            }
                                            catch (2Q q) {
                                                throw 3m.a(q);
                                            }
                                            string = string4;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17072)) < l3 || zArray != null) break block27;
                                        }
                                        catch (2Q q) {
                                            throw 3m.a(q);
                                        }
                                        if (3m.c("j", string, (Object)3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17073)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17074)), (long)l3) != false) break block28;
                                    }
                                    catch (2Q q) {
                                        throw 3m.a(q);
                                    }
                                    3m.c("N", (Object)this, (String)string4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17075)), (long)l3);
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = l2;
                                    Object[] objectArray4 = new Object[2];
                                    objectArray4[1] = string4;
                                    objectArray4[0] = l;
                                    3m.c("N", (Object)this, (float)((int)3m.c("j", (Object)3m.c("E", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17076)), (long)l3), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17077)), (long)l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17078)), (long)l3);
                                }
                                catch (2Q q) {
                                    throw 3m.a(q);
                                }
                            }
                            string = string3;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (zArray != null) break block29;
                                        if (string == null) break block30;
                                    }
                                    catch (2Q q) {
                                        throw 3m.a(q);
                                    }
                                    string = string3;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17079)) <= l3 || zArray != null) break block29;
                                }
                                catch (2Q q) {
                                    throw 3m.a(q);
                                }
                                if (3m.c("j", string, (Object)3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17080)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17081)), (long)l3) != false) break block30;
                            }
                            catch (2Q q) {
                                throw 3m.a(q);
                            }
                            3m.c("N", (Object)this, (String)string3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17082)), (long)l3);
                            Object[] objectArray5 = new Object[1];
                            objectArray5[0] = l2;
                            Object[] objectArray6 = new Object[2];
                            objectArray6[1] = string3;
                            objectArray6[0] = l;
                            3m.c("N", (Object)this, (float)((int)3m.c("j", (Object)3m.c("E", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17083)), (long)l3), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17084)), (long)l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17085)), (long)l3);
                        }
                        catch (2Q q) {
                            throw 3m.a(q);
                        }
                    }
                    string = string2;
                }
                try {
                    if (zArray != null) break block31;
                    if (string == null) break block32;
                }
                catch (2Q q) {
                    throw 3m.a(q);
                }
                string = string2;
            }
            try {
                if (3m.c("j", string, (Object)3m.c("\u00c8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17086)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17087)), (long)l3) == false) {
                    3m.c("N", (Object)this, (String)string2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17088)), (long)l3);
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l2;
                    Object[] objectArray8 = new Object[2];
                    objectArray8[1] = string2;
                    objectArray8[0] = l;
                    3m.c("N", (Object)this, (float)((int)3m.c("j", (Object)3m.c("E", (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17089)), (long)l3), (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17090)), (long)l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17091)), (long)l3);
                }
            }
            catch (2Q q) {
                throw 3m.a(q);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block18: {
            block17: {
                block19: {
                    block16: {
                        block15: {
                            3m.a = dev.krypton.d.a(-6035983929968339063L, 214495410627681782L, MethodHandles.lookup().lookupClass()).a(187094931448731L);
                            var25 = 3m.a ^ 102673279957207L;
                            3m.i = new Object[108];
                            3m.j = new String[108];
                            3m.a();
                            3m.d = new HashMap<K, V>(13);
                            var16_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            v0 = SecretKeyFactory.getInstance("DES");
                            v1 = new byte[8];
                            v2 = v1;
                            v1[0] = (byte)(var25 >>> 56);
                            for (var17_2 = 1; var17_2 < 8; ++var17_2) {
                                v2 = v2;
                                v2[var17_2] = (byte)(var25 << var17_2 * 8 >>> 56);
                            }
                            var16_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                            var23_3 = new String[10];
                            var21_4 = 0;
                            var20_5 = "n\u00b1'\u00d0\u00a6\u00b7h\u00d2\u0088WG\u0001wo\u00b2!\u0018\u001d,L\u0084-l=\u0098\u00b1+\u008e\u008a\u008e\u00bdGb\u0092\u00d6\u0088_\u00e7\u00dc\n\u00a0\u0010\u00c9\u009e\u0095\u0097\u00f3,\u00eb\u00ef\u00cepF\u00ee\u00a975\u00f0\u0010i\u0088#96\u00a0?\u00ed\u00ba\u00f3\u0010S;\u00dd\u0005\u00d6\u0010fe\u0001\u0006\u0000\u00b4\u00b0\u0086\u00d6\u00c9PlO\u00d5\u00b4\u007f L\u0000\u0081\u00ef;\u00d4e\u00b2\u0084\u00a5\u00d6Y\u00b6jK\u00ea}\u00c8\u00d5\u0087\u00c2\u00fcC\u00be\u00cd\u0019\u0000\u00fa\u00eeZr\u001e\u0010*\u00181\u0003\u00ff:\u00fe\u00ae\u00a8\u00ccS\u0017\u008ax\u00db\u00ba\u0010%\u001b\u00ecIE'1\" >w\u00c89\u0018c\u00e4";
                            var22_6 = "n\u00b1'\u00d0\u00a6\u00b7h\u00d2\u0088WG\u0001wo\u00b2!\u0018\u001d,L\u0084-l=\u0098\u00b1+\u008e\u008a\u008e\u00bdGb\u0092\u00d6\u0088_\u00e7\u00dc\n\u00a0\u0010\u00c9\u009e\u0095\u0097\u00f3,\u00eb\u00ef\u00cepF\u00ee\u00a975\u00f0\u0010i\u0088#96\u00a0?\u00ed\u00ba\u00f3\u0010S;\u00dd\u0005\u00d6\u0010fe\u0001\u0006\u0000\u00b4\u00b0\u0086\u00d6\u00c9PlO\u00d5\u00b4\u007f L\u0000\u0081\u00ef;\u00d4e\u00b2\u0084\u00a5\u00d6Y\u00b6jK\u00ea}\u00c8\u00d5\u0087\u00c2\u00fcC\u00be\u00cd\u0019\u0000\u00fa\u00eeZr\u001e\u0010*\u00181\u0003\u00ff:\u00fe\u00ae\u00a8\u00ccS\u0017\u008ax\u00db\u00ba\u0010%\u001b\u00ecIE'1\" >w\u00c89\u0018c\u00e4".length();
                            var19_7 = 16;
                            var18_8 = -1;
lbl23:
                            // 2 sources

                            while (true) {
                                v3 = ++var18_8;
                                v4 = var20_5.substring(v3, v3 + var19_7);
                                v5 = -1;
                                break block15;
                                break;
                            }
lbl28:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = 3m.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                var20_5 = ",\u00ff\u00a6N\u0090\u00a27\u00a8\u00bc$(\u009e\u00c5\f\u00e9\u0086\u0010\u009bim\u0088DK\u00ca\u008d\u00f0\u00c5\u00e3\u00a7\u001e\u0097t\u00ee";
                                var22_6 = ",\u00ff\u00a6N\u0090\u00a27\u00a8\u00bc$(\u009e\u00c5\f\u00e9\u0086\u0010\u009bim\u0088DK\u00ca\u008d\u00f0\u00c5\u00e3\u00a7\u001e\u0097t\u00ee".length();
                                var19_7 = 16;
                                var18_8 = -1;
lbl37:
                                // 2 sources

                                while (true) {
                                    v6 = ++var18_8;
                                    v4 = var20_5.substring(v6, v6 + var19_7);
                                    v5 = 0;
                                    break block15;
                                    break;
                                }
                                break;
                            }
lbl42:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = 3m.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                break block16;
                                break;
                            }
                        }
                        var24_9 = var16_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                    3m.b = var23_3;
                    3m.c = new String[10];
                    var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    v7 = SecretKeyFactory.getInstance("DES");
                    v8 = new byte[8];
                    v9 = v8;
                    v8[0] = (byte)(var25 >>> 56);
                    for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                        v9 = v9;
                        v9[var12_11] = (byte)(var25 << var12_11 * 8 >>> 56);
                    }
                    break block19;
lbl68:
                    // 1 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var11_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var13_12 = -9029984732462255091L;
                var15_13 = var11_10.doFinal(new byte[]{(byte)(var13_12 >>> 56), (byte)(var13_12 >>> 48), (byte)(var13_12 >>> 40), (byte)(var13_12 >>> 32), (byte)(var13_12 >>> 24), (byte)(var13_12 >>> 16), (byte)(var13_12 >>> 8), (byte)var13_12});
                ** while (true)
                3m.e = ((long)var15_13[0] & 255L) << 56 | ((long)var15_13[1] & 255L) << 48 | ((long)var15_13[2] & 255L) << 40 | ((long)var15_13[3] & 255L) << 32 | ((long)var15_13[4] & 255L) << 24 | ((long)var15_13[5] & 255L) << 16 | ((long)var15_13[6] & 255L) << 8 | (long)var15_13[7] & 255L;
                3m.h = new HashMap<K, V>(13);
                var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
                v10 = SecretKeyFactory.getInstance("DES");
                v11 = new byte[8];
                v12 = v11;
                v11[0] = (byte)(var25 >>> 56);
                for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                    v12 = v12;
                    v12[var1_15] = (byte)(var25 << var1_15 * 8 >>> 56);
                }
                var0_14.init(2, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                var6_16 = new long[3];
                var3_17 = 0;
                var4_18 = "\u0082\u0085\u00db\u00ca\u00e5n\u00bc\u009eP\u00ebi\u0007=\u00e6\t\u00e5\u000f\u001c\u00ac\u00ee\u0016u\u00ce\u0001";
                var5_19 = "\u0082\u0085\u00db\u00ca\u00e5n\u00bc\u009eP\u00ebi\u0007=\u00e6\t\u00e5\u000f\u001c\u00ac\u00ee\u0016u\u00ce\u0001".length();
                var2_20 = 0;
                while (true) {
                    break block17;
                    break;
                }
lbl97:
                // 1 sources

                while (true) {
                    var6_16[v13] = ((long)var10_23[0] & 255L) << 56 | ((long)var10_23[1] & 255L) << 48 | ((long)var10_23[2] & 255L) << 40 | ((long)var10_23[3] & 255L) << 32 | ((long)var10_23[4] & 255L) << 24 | ((long)var10_23[5] & 255L) << 16 | ((long)var10_23[6] & 255L) << 8 | (long)var10_23[7] & 255L;
                    if (var2_20 < var5_19) ** continue;
                    break block18;
                    break;
                }
            }
            var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
            v13 = var3_17++;
            var8_22 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[2] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
            var10_23 = var0_14.doFinal(new byte[]{(byte)(var8_22 >>> 56), (byte)(var8_22 >>> 48), (byte)(var8_22 >>> 40), (byte)(var8_22 >>> 32), (byte)(var8_22 >>> 24), (byte)(var8_22 >>> 16), (byte)(var8_22 >>> 8), (byte)var8_22});
            ** while (true)
        }
        3m.f = var6_16;
        3m.g = new Long[3];
        3m.9 = new SimpleDateFormat((String)3m.a("j", (int)31221, (long)(6879976925977367183L ^ var25)));
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3m.class, 1920)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17092))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3m.class, 1921));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9349)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9350)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9351), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9352));
            3m.c[n2] = 3m.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 3m.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9353)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9354)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9355)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17093))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3m.class, 1922));
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9356)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9357)), new IvParameterSpec(new byte[8])};
                    h.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9358), exception);
            }
            long l4 = ((long)byArray[0] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17094))) << 56 | ((long)byArray[1] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17095))) << 48 | ((long)byArray[2] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17096))) << 40 | ((long)byArray[3] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17097))) << 32 | ((long)byArray[4] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17098))) << 24 | ((long)byArray[5] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17099))) << 16 | ((long)byArray[6] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17100))) << 8 | (long)byArray[7] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17101));
            3m.g[n2] = l4;
        }
        return g[n2];
    }

    private static long b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = 3m.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9359)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9360)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9361)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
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
            case 0 -> 19;
            case 1 -> 6;
            case 2 -> 17;
            case 3 -> 15;
            case 4 -> 30;
            case 5 -> 39;
            case 6 -> 36;
            case 7 -> 59;
            case 8 -> 13;
            case 9 -> 56;
            case 10 -> 14;
            case 11 -> 57;
            case 12 -> 9;
            case 13 -> 41;
            case 14 -> 0;
            case 15 -> 62;
            case 16 -> 49;
            case 17 -> 33;
            case 18 -> 29;
            case 19 -> 37;
            case 20 -> 7;
            case 21 -> 38;
            case 22 -> 60;
            case 23 -> 18;
            case 24 -> 11;
            case 25 -> 46;
            case 26 -> 43;
            case 27 -> 12;
            case 28 -> 51;
            case 29 -> 63;
            case 30 -> 45;
            case 31 -> 27;
            case 32 -> 26;
            case 33 -> 2;
            case 34 -> 5;
            case 35 -> 28;
            case 36 -> 16;
            case 37 -> 48;
            case 38 -> 58;
            case 39 -> 4;
            case 40 -> 44;
            case 41 -> 54;
            case 42 -> 22;
            case 43 -> 34;
            case 44 -> 61;
            case 45 -> 8;
            case 46 -> 52;
            case 47 -> 21;
            case 48 -> 53;
            case 49 -> 50;
            case 50 -> 1;
            case 51 -> 55;
            case 52 -> 20;
            case 53 -> 32;
            case 54 -> 31;
            case 55 -> 40;
            case 56 -> 24;
            case 57 -> 35;
            case 58 -> 25;
            case 59 -> 23;
            case 60 -> 42;
            case 61 -> 47;
            case 62 -> 10;
            default -> 3;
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
        3m.j[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9362);
        objectArray[1] = Integer.TYPE;
        3m.j[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9363);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9364);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9365);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9366);
        objectArray[5] = Float.TYPE;
        3m.j[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9367);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9368);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9369);
        objectArray[8] = Double.TYPE;
        3m.j[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9370);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9371);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9372);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9373);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9374);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9375);
        objectArray[14] = Void.TYPE;
        3m.j[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9376);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9377);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9378);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9379);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9380);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9381);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9382);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9383);
        objectArray[22] = Boolean.TYPE;
        3m.j[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9384);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9385);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9386);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9387);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9388);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9389);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9390);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9391);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9392);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9393);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9394);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9395);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9396);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9397);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9398);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9399);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9400);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9401);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9402);
        objectArray[41] = Long.TYPE;
        3m.j[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9403);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9404);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9405);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9406);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9407);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9408);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9409);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9410);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9411);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9412);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9413);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9414);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9415);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9416);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9417);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9418);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9419);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9420);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9421);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9422);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9423);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9424);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9425);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9426);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9427);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9428);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9429);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9430);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9431);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9432);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9433);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9434);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9435);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9436);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9437);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9438);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9439);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9440);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9441);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9442);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9443);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9444);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9445);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9446);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9447);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9448);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9449);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9450);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9451);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9452);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9453);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9454);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9455);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9456);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9457);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9458);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9459);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9460);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9461);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9462);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9463);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9464);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9465);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9466);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9467);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9468);
        Object[] objectArray2 = objectArray;
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9469);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 3m.a(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                3m.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 3m.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 3m.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 3m.a(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 3m.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 3m.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 3m.a(clazz3, string2, clazz2)) != null) {
                    3m.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 3m.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        3m.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9470))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 3m.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17102), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9471)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 3m.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 3m.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 3m.a(l, l2);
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
                clazz3 = 3m.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 3m.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 3m.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        3m.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9472))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 3m.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17103), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 3m.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        3m.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9473))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 3m.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3m.class, 17104), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9474)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9475));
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
            if (c == '\u00c8' || c == 'N' || c == '\u00f6' || c == '\u00d4') {
                field = 3m.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c8' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'N' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 3m.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'j' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'E' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9476)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9477)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9478)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 3m.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9479)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9480)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3m.class, 9481)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(3m.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(3m.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(3m.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

