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
import dev.krypton.Ik;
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
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 2L
implements 4r {
    private final 4j 5;
    private final 4j 8;
    private final 4d 6;
    private long 0;
    private float 7;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;
    private static final Object[] f;
    private static final String[] g;
    private static transient /* synthetic */ String dFsHrfQkfH = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    2L(4j j, 4j j2, 4d d2, long l) {
        l = a ^ l;
        2L.b("v", (Object)this, (long)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5613)), (long)l);
        this.5 = j;
        this.8 = j2;
        this.6 = d2;
    }

    @Override
    public void 4(Object[] objectArray) {
        CallSite callSite;
        reference var53_36;
        reference var52_35;
        long l;
        long l2;
        long l3;
        long l4;
        6n n;
        long l5;
        block46: {
            Object object;
            block47: {
                CallSite callSite2;
                float f;
                float f2;
                CallSite callSite3;
                CallSite callSite4;
                CallSite callSite5;
                CallSite callSite6;
                6n n2;
                CallSite callSite7;
                CallSite callSite8;
                float f3;
                float f4;
                CallSite callSite9;
                0Z[] zArray;
                long l6;
                long l7;
                long l8;
                long l9;
                block45: {
                    block44: {
                        int n3;
                        float f5;
                        long l10;
                        long l11;
                        long l12;
                        long l13;
                        block42: {
                            block43: {
                                Object object2;
                                float f6;
                                float f7;
                                float f8;
                                block41: {
                                    block40: {
                                        CallSite callSite10;
                                        block39: {
                                            float f9;
                                            float f10;
                                            block38: {
                                                long l14;
                                                block37: {
                                                    Object object3;
                                                    long l15;
                                                    block34: {
                                                        block36: {
                                                            block35: {
                                                                CallSite callSite11;
                                                                long l16;
                                                                block32: {
                                                                    long l17;
                                                                    block33: {
                                                                        l5 = (Long)objectArray[4];
                                                                        n = (6n)objectArray[0];
                                                                        long l18 = l5;
                                                                        l13 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5614))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5615));
                                                                        l9 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5616))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5617));
                                                                        l12 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5618))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5619));
                                                                        l16 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5620))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5621));
                                                                        l8 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5622))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5623));
                                                                        l7 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5624))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5625));
                                                                        l6 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5626))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5627));
                                                                        l14 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5628))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5629));
                                                                        l4 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5630))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5631));
                                                                        l11 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5632))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5633));
                                                                        l17 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5634))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5635));
                                                                        l3 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5636))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5637));
                                                                        l2 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5638))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5639));
                                                                        l10 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5640))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5641));
                                                                        l15 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5642))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5643));
                                                                        l = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5644))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5645));
                                                                        zArray = 7G.1();
                                                                        try {
                                                                            callSite11 = 2L.b("\u00a4", (Object)2L.b("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5646)), (long)l5), (long)l16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5647)), (long)l5);
                                                                            if (zArray != null) break block32;
                                                                            if (callSite11 != false) break block33;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 2L.a(q);
                                                                        }
                                                                        return;
                                                                    }
                                                                    Object[] objectArray2 = new Object[2];
                                                                    objectArray2[1] = l17;
                                                                    objectArray2[0] = 2L.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2L.class, 768)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5648)) ^ l5));
                                                                    callSite11 = 2L.b("\u00f4", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5649)), (long)l5);
                                                                }
                                                                callSite9 = callSite11;
                                                                try {
                                                                    try {
                                                                        try {
                                                                            object3 = 2L.b("\u00a4", (Object)2L.b("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5650)), (long)l5), (long)l16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5651)), (long)l5);
                                                                            if (zArray != null) break block34;
                                                                            if (object3 != false) break block35;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 2L.a(q);
                                                                        }
                                                                        object3 = callSite9;
                                                                        if (zArray != null) break block34;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 2L.a(q);
                                                                    }
                                                                    if (object3 != false) break block36;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 2L.a(q);
                                                                }
                                                            }
                                                            object3 = true;
                                                            break block34;
                                                        }
                                                        object3 = false;
                                                    }
                                                    object = object3;
                                                    float f11 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2L.class, 80);
                                                    f4 = f11 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2L.class, 81));
                                                    try {
                                                        try {
                                                            if (zArray != null) break block37;
                                                            Object[] objectArray3 = new Object[1];
                                                            objectArray3[0] = l15;
                                                            if (2L.b("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5652)), (long)l5) == 2L.b("\u00f4", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5653)), (long)l5)) break block38;
                                                        }
                                                        catch (2Q q) {
                                                            throw 2L.a(q);
                                                        }
                                                        Object[] objectArray4 = new Object[1];
                                                        objectArray4[0] = l15;
                                                        2L.b("v", (Object)this, (long)2L.b("\u00f4", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5654)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5655)), (long)l5);
                                                    }
                                                    catch (2Q q) {
                                                        throw 2L.a(q);
                                                    }
                                                }
                                                Object[] objectArray5 = new Object[1];
                                                objectArray5[0] = l3;
                                                Object[] objectArray6 = new Object[2];
                                                objectArray6[1] = 2L.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2L.class, 769)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5657)) ^ l5));
                                                objectArray6[0] = l14;
                                                2L.b("v", (Object)this, (float)((float)2L.b("\u00a4", (Object)2L.b("\u00f4", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5656)), (long)l5), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5658)), (long)l5)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5659)), (long)l5);
                                            }
                                            try {
                                                f10 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2L.class, 82);
                                                f9 = callSite9 != false ? f4 : ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2L.class, 83));
                                            }
                                            catch (2Q q) {
                                                throw 2L.a(q);
                                            }
                                            try {
                                                f8 = f10 + f9;
                                                callSite10 = callSite9;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5660)) <= l5 || zArray != null) break block39;
                                                if (callSite10 == false) break block40;
                                            }
                                            catch (2Q q) {
                                                throw 2L.a(q);
                                            }
                                            callSite10 = object;
                                        }
                                        try {
                                            if (callSite10 == false) break block40;
                                            f7 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2L.class, 84);
                                            break block41;
                                        }
                                        catch (2Q q) {
                                            throw 2L.a(q);
                                        }
                                    }
                                    f7 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2L.class, 85);
                                }
                                try {
                                    f6 = f8 + f7;
                                    object2 = object != false ? (Object)2L.b("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5661)), (long)l5) : ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2L.class, 86));
                                }
                                catch (2Q q) {
                                    throw 2L.a(q);
                                }
                                f3 = f6 + object2;
                                try {
                                    try {
                                        f5 = f3;
                                        n3 = object;
                                        if (zArray != null) break block42;
                                        if (n3 == false) break block43;
                                    }
                                    catch (2Q q) {
                                        throw 2L.a(q);
                                    }
                                    n3 = (int)2L.b("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5662)), (long)l5);
                                    break block42;
                                }
                                catch (2Q q) {
                                    throw 2L.a(q);
                                }
                            }
                            n3 = 0;
                        }
                        float f12 = f5 - (float)n3;
                        Object[] objectArray7 = new Object[2];
                        objectArray7[1] = Float.valueOf(f3);
                        objectArray7[0] = l13;
                        Object[] objectArray8 = new Object[4];
                        objectArray8[3] = l11;
                        objectArray8[2] = Float.valueOf(f3);
                        objectArray8[1] = Float.valueOf((float)2L.b("\u00a4", (Object)n, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5664)), (long)l5));
                        objectArray8[0] = 2L.b("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5663)), (long)l5);
                        callSite8 = 2L.b("\u00a4", (Object)n, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5665)), (long)l5);
                        Object[] objectArray9 = new Object[4];
                        objectArray9[3] = l10;
                        objectArray9[2] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2L.class, 88));
                        objectArray9[1] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2L.class, 87));
                        objectArray9[0] = 2L.b("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5666)), (long)l5);
                        callSite7 = 2L.b("\u00a4", (Object)n, (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5667)), (long)l5);
                        try {
                            Object[] objectArray10 = new Object[6];
                            objectArray10[5] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2L.class, 89));
                            objectArray10[4] = Float.valueOf(f3);
                            objectArray10[3] = Float.valueOf((float)callSite7);
                            objectArray10[2] = Float.valueOf((float)callSite8);
                            objectArray10[1] = 2L.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2L.class, 770)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5668)) ^ l5));
                            objectArray10[0] = l12;
                            2L.b("\u00a4", (Object)n, (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5669)), (long)l5);
                            n2 = n;
                            callSite6 = 2L.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2L.class, 771)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5670)) ^ l5));
                            callSite5 = 2L.b("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5671)), (long)l5);
                            callSite4 = callSite8;
                            callSite3 = callSite7;
                            f2 = f3;
                            f = f12;
                            Object object4 = object;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5672)) > l5) {
                                if (object4 == false) break block44;
                                object4 =  /* dynamic constant */ (Object)(Object)Constants.ci("c", MethodHandles.lookup(), "ci", 2L.class, 772);
                            }
                            callSite2 = 2L.a("a", (int)object4, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5673)) ^ l5));
                            break block45;
                        }
                        catch (2Q q) {
                            throw 2L.a(q);
                        }
                    }
                    callSite2 = null;
                }
                Object var37_29 = null;
                Object var38_30 = null;
                CallSite callSite12 = callSite2;
                float f13 = f;
                float f14 = f2;
                CallSite callSite13 = callSite3;
                Object[] objectArray11 = new Object[10];
                objectArray11[9] = var37_29;
                objectArray11[8] = var38_30;
                objectArray11[7] = callSite12;
                objectArray11[6] = Float.valueOf(f13);
                objectArray11[5] = Float.valueOf(f14);
                objectArray11[4] = Float.valueOf((float)callSite13);
                objectArray11[3] = l9;
                objectArray11[2] = Float.valueOf((float)callSite4);
                objectArray11[1] = callSite5;
                objectArray11[0] = callSite6;
                2L.b("\u00a4", (Object)n2, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5674)), (long)l5);
                Object[] objectArray12 = new Object[1];
                objectArray12[0] = l8;
                Object[] objectArray13 = new Object[7];
                objectArray13[6] = 2L.b("\u00a4", (Object)n, (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5675)), (long)l5);
                objectArray13[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2L.class, 228);
                objectArray13[4] = (double)(callSite7 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2L.class, 90)));
                objectArray13[3] = (double)(callSite8 + f3);
                objectArray13[2] = (double)callSite7;
                objectArray13[1] = (double)callSite8;
                objectArray13[0] = l6;
                2L.b("\u00f4", (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5676)), (long)l5);
                var52_35 = callSite8 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2L.class, 91));
                var53_36 = callSite7 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2L.class, 92));
                try {
                    callSite = callSite9;
                    if (l5 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5677)) || zArray != null) break block46;
                    if (callSite == false) break block47;
                }
                catch (2Q q) {
                    throw 2L.a(q);
                }
                CallSite callSite14 = 2L.b("\u00f4", (Object)new Object[]{Float.valueOf(f4)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5678)), (long)l5);
                Object[] objectArray14 = new Object[1];
                objectArray14[0] = l;
                Object[] objectArray15 = new Object[6];
                objectArray15[5] = 2L.b("\u00a4", (Object)n, (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5680)), (long)l5);
                objectArray15[4] = Float.valueOf((float)callSite14);
                objectArray15[3] = Float.valueOf((float)(var53_36 - callSite14 / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2L.class, 94))));
                objectArray15[2] = Float.valueOf((float)(var52_35 - (callSite14 - f4) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2L.class, 93))));
                objectArray15[1] = l7;
                objectArray15[0] = 2L.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2L.class, 773)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5679)) ^ l5));
                2L.b("\u00f4", (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5681)), (long)l5);
                var52_35 += f4 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2L.class, 95));
            }
            callSite = object;
        }
        try {
            if (callSite != false) {
                Object[] objectArray16 = new Object[1];
                objectArray16[0] = l3;
                Object[] objectArray17 = new Object[1];
                objectArray17[0] = l3;
                Object[] objectArray18 = new Object[1];
                objectArray18[0] = l4;
                Object[] objectArray19 = new Object[1];
                objectArray19[0] = l;
                Object[] objectArray20 = new Object[6];
                objectArray20[5] = false;
                objectArray20[4] = 2L.b("\u00a4", (Object)n, (Object)objectArray19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5686)), (long)l5);
                objectArray20[3] = l2;
                objectArray20[2] = (double)var53_36 - 2L.b("\u00a4", (Object)2L.b("\u00f4", (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5684)), (long)l5), (Object)objectArray18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5685)), (long)l5) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2L.class, 229));
                objectArray20[1] = (double)var52_35;
                objectArray20[0] = 2L.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2L.class, 774)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5683)) ^ l5));
                2L.b("\u00a4", (Object)2L.b("\u00f4", (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5682)), (long)l5), (Object)objectArray20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5687)), (long)l5);
            }
        }
        catch (2Q q) {
            throw 2L.a(q);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    2L.a = dev.krypton.d.a(-409223363121183225L, 730635568690947612L, MethodHandles.lookup().lookupClass()).a(133528220846479L);
                    2L.f = new Object[54];
                    2L.g = new String[54];
                    2L.a();
                    2L.d = new HashMap<K, V>(13);
                    var5 = 2L.a ^ 33337476184095L;
                    var7_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        v2 = v2;
                        v2[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[6];
                    var12_4 = 0;
                    var11_5 = ",g\u000b)v\u00fb~I\u0005\u0096\u0088\u00c1\u008de\u00f9F\u00fb\u0004\u00dfS\u00c0N\u0091\u00dbr\u008c\u00ff\u00b4\u00dcZ>\u00b4 \u00db\u00d6\u00ce\u00b9\u008fw\u00ed\u0087)\u00f0\u0013\u0005\u00ad\u009d\u00acZh,!n\u00a9\u00ae\u0097\u0005J\f.\u00a4q\u0092\u00ed< \u00b9\u00a5\u00cd^h\u0093\u00f6\u00cb1Zm\f\u001e\u00c1\u00b8S\u00c9\n\u0098\u00e74^\u00c3\u0093\u009b\u00f7\u009b\u00a8/v\u00a2@\u0010uQ{ \u001b<\u0000XQ\u00fb(0\u00b1\u00f4\u00eb\u00a3";
                    var13_6 = ",g\u000b)v\u00fb~I\u0005\u0096\u0088\u00c1\u008de\u00f9F\u00fb\u0004\u00dfS\u00c0N\u0091\u00dbr\u008c\u00ff\u00b4\u00dcZ>\u00b4 \u00db\u00d6\u00ce\u00b9\u008fw\u00ed\u0087)\u00f0\u0013\u0005\u00ad\u009d\u00acZh,!n\u00a9\u00ae\u0097\u0005J\f.\u00a4q\u0092\u00ed< \u00b9\u00a5\u00cd^h\u0093\u00f6\u00cb1Zm\f\u001e\u00c1\u00b8S\u00c9\n\u0098\u00e74^\u00c3\u0093\u009b\u00f7\u009b\u00a8/v\u00a2@\u0010uQ{ \u001b<\u0000XQ\u00fb(0\u00b1\u00f4\u00eb\u00a3".length();
                    var10_7 = 32;
                    var9_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v3 = ++var9_8;
                        v4 = var11_5.substring(v3, v3 + var10_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = 2L.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u00b0\u00b9\u0086Y\u00d1\u0006\n\u0014rw\u00cd=VO\u00f5\u0013 \u0086`n]\u00eb8\u008e\u008ff\u00d2QU5Mr0\u00eb\u009a\u0090+\u00be\u00f6\u00cf]C^\u00a8\u00fb{\u0084\u00fe\u00a3";
                        var13_6 = "\u00b0\u00b9\u0086Y\u00d1\u0006\n\u0014rw\u00cd=VO\u00f5\u0013 \u0086`n]\u00eb8\u008e\u008ff\u00d2QU5Mr0\u00eb\u009a\u0090+\u00be\u00f6\u00cf]C^\u00a8\u00fb{\u0084\u00fe\u00a3".length();
                        var10_7 = 16;
                        var9_8 = -1;
lbl37:
                        // 2 sources

                        while (true) {
                            v6 = ++var9_8;
                            v4 = var11_5.substring(v6, v6 + var10_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = 2L.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            2L.b = var14_3;
            2L.c = new String[6];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl68:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = -6158308246711076320L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        2L.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2L.class, 775)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5688))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2L.class, 776));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4504)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4505)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4506), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4507));
            2L.c[n2] = 2L.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return Ik.watermark(c[n2]);
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 2L.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4508)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4509)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4510)) + methodType.toString(), exception);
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
            case 0 -> 17;
            case 1 -> 0;
            case 2 -> 58;
            case 3 -> 12;
            case 4 -> 27;
            case 5 -> 29;
            case 6 -> 38;
            case 7 -> 11;
            case 8 -> 16;
            case 9 -> 10;
            case 10 -> 31;
            case 11 -> 18;
            case 12 -> 25;
            case 13 -> 42;
            case 14 -> 56;
            case 15 -> 47;
            case 16 -> 14;
            case 17 -> 43;
            case 18 -> 23;
            case 19 -> 41;
            case 20 -> 50;
            case 21 -> 21;
            case 22 -> 4;
            case 23 -> 44;
            case 24 -> 7;
            case 25 -> 3;
            case 26 -> 6;
            case 27 -> 13;
            case 28 -> 2;
            case 29 -> 61;
            case 30 -> 26;
            case 31 -> 60;
            case 32 -> 39;
            case 33 -> 45;
            case 34 -> 28;
            case 35 -> 51;
            case 36 -> 9;
            case 37 -> 37;
            case 38 -> 34;
            case 39 -> 48;
            case 40 -> 59;
            case 41 -> 22;
            case 42 -> 40;
            case 43 -> 63;
            case 44 -> 62;
            case 45 -> 52;
            case 46 -> 46;
            case 47 -> 5;
            case 48 -> 15;
            case 49 -> 35;
            case 50 -> 36;
            case 51 -> 30;
            case 52 -> 55;
            case 53 -> 57;
            case 54 -> 33;
            case 55 -> 53;
            case 56 -> 49;
            case 57 -> 1;
            case 58 -> 32;
            case 59 -> 24;
            case 60 -> 54;
            case 61 -> 8;
            case 62 -> 19;
            default -> 20;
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
        2L.g[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = f;
        f[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4511);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4512);
        objectArray[2] = Float.TYPE;
        2L.g[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4513);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4514);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4515);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4516);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4517);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4518);
        objectArray[8] = Double.TYPE;
        2L.g[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4519);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4520);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4521);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4522);
        objectArray[12] = Void.TYPE;
        2L.g[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4523);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4524);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4525);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4526);
        objectArray[16] = Long.TYPE;
        2L.g[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4527);
        objectArray[17] = Boolean.TYPE;
        2L.g[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4528);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4529);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4530);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4531);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4532);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4533);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4534);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4535);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4536);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4537);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4538);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4539);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4540);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4541);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4542);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4543);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4544);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4545);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4546);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4547);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4548);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4549);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4550);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4551);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4552);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4553);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4554);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4555);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4556);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4557);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4558);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4559);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4560);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4561);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4562);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4563);
        Object[] objectArray2 = objectArray;
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4564);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 2L.a(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                2L.f[n] = clazz = Class.forName(g[n]);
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
        Field field = 2L.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 2L.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 2L.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = 2L.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 2L.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 2L.a(clazz3, string2, clazz2)) != null) {
                    2L.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 2L.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        2L.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4565))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 2L.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5689), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4566)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 2L.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 2L.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 2L.a(l, l2);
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
                clazz3 = 2L.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 2L.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 2L.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        2L.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4567))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 2L.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5690), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 2L.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        2L.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4568))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 2L.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2L.class, 5691), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4569)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4570));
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
            if (c == 'K' || c == 'v' || c == '\u00ec' || c == '\u00e6') {
                field = 2L.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'K' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'v' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ec' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 2L.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a4' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00f4' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4571)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4572)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4573)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 2L.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4574)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4575)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2L.class, 4576)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(2L.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(2L.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

