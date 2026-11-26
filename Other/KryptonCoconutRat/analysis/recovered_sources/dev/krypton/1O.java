/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.1Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.3_;
import dev.krypton.3h;
import dev.krypton.7;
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
public class 1O {
    private static final int 2;
    private static final 7[] 4;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;
    private static transient /* synthetic */ String NhOQhczmnk = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 1O() {
    }

    static double 9(Object[] objectArray) {
        double d2 = (Double)objectArray[2];
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2773))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2774));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return d2 / 1O.c("\u00c4", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1O.class, 166)), (double)1O.c("\u00f5", (Object)((3h)objectArray[1]), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2775)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2776)), (long)l);
    }

    static double 1(Object[] objectArray) {
        3h h = (3h)objectArray[0];
        long l = (Long)objectArray[3];
        double d2 = (Double)objectArray[2];
        String string = (String)objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2777))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2778));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d2;
        objectArray2[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1O.class, 167);
        objectArray2[2] = l2;
        objectArray2[1] = string;
        objectArray2[0] = h;
        return (double)1O.c("L", (Object)1O.c("\u00c4", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2779)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2780)), (long)l);
    }

    static void 0(Object[] objectArray) {
        double d2 = (Double)objectArray[4];
        double d3 = (Double)objectArray[3];
        3h h = (3h)objectArray[0];
        long l = (Long)objectArray[5];
        2l l2 = (2l)objectArray[6];
        double d4 = (Double)objectArray[2];
        String string = (String)objectArray[1];
        long l3 = l = a ^ l;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2781))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2782));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2783))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2784));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = d2;
        objectArray2[1] = h;
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[6];
        objectArray3[5] = (double)1O.c("\u00c4", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2785)), (long)l);
        objectArray3[4] = l2;
        objectArray3[3] = d3;
        objectArray3[2] = l5;
        objectArray3[1] = d4;
        objectArray3[0] = string;
        1O.c("\u00f5", (Object)h, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2786)), (long)l);
    }

    static void 1(Object[] objectArray) {
        3h h = (3h)objectArray[0];
        double d2 = (Double)objectArray[3];
        long l = (Long)objectArray[6];
        double d3 = (Double)objectArray[2];
        String string = (String)objectArray[1];
        2l l2 = (2l)objectArray[7];
        double d4 = (Double)objectArray[4];
        double d5 = (Double)objectArray[5];
        long l3 = l = a ^ l;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2787))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2788));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2789))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2790));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d5;
        objectArray2[3] = d4;
        objectArray2[2] = l5;
        objectArray2[1] = string;
        objectArray2[0] = h;
        CallSite callSite = 1O.c("L", (Object)1O.c("\u00c4", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2791)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2792)), (long)l);
        Object[] objectArray3 = new Object[7];
        objectArray3[6] = l2;
        objectArray3[5] = l4;
        objectArray3[4] = (double)callSite;
        objectArray3[3] = d2 + (d5 - callSite) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1O.class, 168));
        objectArray3[2] = d3;
        objectArray3[1] = string;
        objectArray3[0] = h;
        1O.c("\u00c4", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2793)), (long)l);
    }

    static void 4(Object[] objectArray) {
        long l = (Long)objectArray[5];
        double d2 = (Double)objectArray[3];
        3_ _ = (3_)objectArray[1];
        3h h = (3h)objectArray[0];
        double d3 = (Double)objectArray[4];
        double d4 = (Double)objectArray[2];
        String string = (String)objectArray[7];
        double d5 = (Double)objectArray[6];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2794))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2795));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2796))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2797));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2798))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2799));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string;
        objectArray2[0] = l5;
        1O.c("\u00f5", (Object)_, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2800)), (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = d3;
        objectArray4[3] = d2 + (d5 - 1O.c("\u00f5", (Object)h, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2801)), (long)l)) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1O.class, 169));
        objectArray4[2] = d4;
        objectArray4[1] = h;
        objectArray4[0] = l4;
        1O.c("\u00f5", (Object)_, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2802)), (long)l);
    }

    static void 2(Object[] objectArray) {
        double d2 = (Double)objectArray[7];
        double d3 = (Double)objectArray[2];
        3h h = (3h)objectArray[0];
        long l = (Long)objectArray[3];
        2l l2 = (2l)objectArray[8];
        double d4 = (Double)objectArray[6];
        double d5 = (Double)objectArray[4];
        double d6 = (Double)objectArray[5];
        String string = (String)objectArray[1];
        long l3 = l = a ^ l;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2803))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2804));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2805))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2806));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d2;
        objectArray2[3] = d6 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1O.class, 170));
        objectArray2[2] = l5;
        objectArray2[1] = string;
        objectArray2[0] = h;
        CallSite callSite = 1O.c("\u00c4", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2807)), (long)l);
        Object[] objectArray3 = new Object[7];
        objectArray3[6] = l2;
        objectArray3[5] = l4;
        objectArray3[4] = d2;
        objectArray3[3] = d5 + (d4 - 1O.c("L", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2810)), (long)l)) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1O.class, 172));
        objectArray3[2] = d3 + (d6 - 1O.c("L", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2809)), (long)l)) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1O.class, 171));
        objectArray3[1] = 1O.c("L", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2808)), (long)l);
        objectArray3[0] = h;
        1O.c("\u00c4", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2811)), (long)l);
    }

    static String 4(Object[] objectArray) {
        double d2 = (Double)objectArray[4];
        double d3 = (Double)objectArray[3];
        3h h = (3h)objectArray[0];
        String string = (String)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2812))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2813));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d2;
        objectArray2[3] = d3;
        objectArray2[2] = l2;
        objectArray2[1] = string;
        objectArray2[0] = h;
        return 1O.c("L", (Object)1O.c("\u00c4", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2814)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2815)), (long)l);
    }

    private static 7 1(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        CallSite callSite3;
        CallSite callSite4;
        CallSite callSite5;
        long l;
        long l2;
        double d2;
        double d3;
        3h h;
        block11: {
            CallSite callSite6;
            long l3;
            block12: {
                int n;
                CallSite callSite7;
                CallSite callSite8;
                CallSite callSite9;
                long l4;
                long l5;
                String string;
                block10: {
                    CallSite callSite10;
                    block9: {
                        h = (3h)objectArray[0];
                        string = (String)objectArray[1];
                        d3 = (Double)objectArray[4];
                        d2 = (Double)objectArray[3];
                        l2 = (Long)objectArray[2];
                        long l6 = l2 = a ^ l2;
                        l5 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2816))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2817));
                        l3 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2818))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2819));
                        l4 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2820))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2821));
                        l = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2822))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2823));
                        long l7 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2824))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2825));
                        long l8 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2826))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2827));
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l8;
                        callSite9 = 1O.c("\u00c4", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2828)), (long)l2);
                        callSite8 = 1O.c("\u00c4", (double)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2829)), (long)l2);
                        callSite7 = 1O.c("\u00c4", (double)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2830)), (long)l2);
                        CallSite callSite11 = 1O.c("\u00f5", string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2831)), (long)l2);
                        n = 1Z.0();
                        reference var28_18 = 1O.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1O.class, 351)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2832)) ^ l2)) * callSite11 + 1O.c("\u00c4", (long)callSite8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2833)), (long)l2);
                        var28_18 = 1O.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1O.class, 352)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2834)) ^ l2)) * var28_18 + 1O.c("\u00c4", (long)callSite7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2835)), (long)l2);
                        var28_18 = 1O.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1O.class, 353)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2836)) ^ l2)) * var28_18 + 1O.c("\u00c4", (long)callSite9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2837)), (long)l2);
                        callSite5 = 1O.c("\u00e4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2838)), (long)l2)[var28_18 & 1O.b("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1O.class, 354)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2839)) ^ l2))];
                        try {
                            try {
                                callSite10 = callSite5;
                                if (n != 0) break block9;
                                Object[] objectArray3 = new Object[5];
                                objectArray3[4] = (long)callSite9;
                                objectArray3[3] = (long)callSite7;
                                objectArray3[2] = (long)callSite8;
                                objectArray3[1] = string;
                                objectArray3[0] = l7;
                                if (1O.c("\u00f5", (Object)callSite10, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2840)), (long)l2) == false) break block10;
                            }
                            catch (2Q q) {
                                throw 1O.a(q);
                            }
                            callSite10 = callSite5;
                        }
                        catch (2Q q) {
                            throw 1O.a(q);
                        }
                    }
                    return callSite10;
                }
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = d3;
                objectArray4[1] = h;
                objectArray4[0] = l5;
                callSite4 = 1O.c("\u00c4", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2841)), (long)l2);
                Object[] objectArray5 = new Object[3];
                objectArray5[2] = (double)callSite4;
                objectArray5[1] = l3;
                objectArray5[0] = string;
                callSite3 = 1O.c("\u00f5", (Object)h, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2842)), (long)l2);
                Object[] objectArray6 = new Object[6];
                objectArray6[5] = (double)callSite3;
                objectArray6[4] = (double)callSite4;
                objectArray6[3] = d2;
                objectArray6[2] = string;
                objectArray6[1] = l4;
                objectArray6[0] = h;
                callSite6 = 1O.c("\u00c4", (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2843)), (long)l2);
                try {
                    try {
                        callSite2 = callSite5;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2844)) >= l2) {
                            1O.c("\u00cd", (Object)callSite2, (String)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2845)), (long)l2);
                            1O.c("\u00cd", (Object)callSite5, (long)callSite8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2846)), (long)l2);
                            1O.c("\u00cd", (Object)callSite5, (long)callSite7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2847)), (long)l2);
                            1O.c("\u00cd", (Object)callSite5, (long)callSite9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2848)), (long)l2);
                            callSite2 = callSite5;
                            callSite = callSite3;
                            if (n != 0) break block11;
                            1O.c("\u00cd", (Object)callSite2, (double)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2849)), (long)l2);
                            1O.c("\u00cd", (Object)callSite5, (String)((Object)callSite6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2850)), (long)l2);
                            callSite2 = callSite5;
                        }
                        if (callSite6 != string) break block12;
                    }
                    catch (2Q q) {
                        throw 1O.a(q);
                    }
                    callSite = callSite3;
                    break block11;
                }
                catch (2Q q) {
                    throw 1O.a(q);
                }
            }
            Object[] objectArray7 = new Object[3];
            objectArray7[2] = (double)callSite4;
            objectArray7[1] = l3;
            objectArray7[0] = callSite6;
            callSite = 1O.c("\u00f5", (Object)h, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2851)), (long)l2);
        }
        1O.c("\u00cd", (Object)callSite2, (double)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2852)), (long)l2);
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = (double)callSite4;
        objectArray8[0] = l;
        1O.c("\u00cd", (Object)callSite5, (double)1O.c("\u00f5", (Object)h, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2853)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2854)), (long)l2);
        1O.c("\u00cd", (Object)callSite5, (double)1O.c("\u00c4", (double)d3, (double)(d3 * d2 / 1O.c("\u00c4", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1O.class, 173)), (double)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2855)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2856)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2857)), (long)l2);
        return callSite5;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static String 3(Object[] var0) {
        block24: {
            block22: {
                block23: {
                    block20: {
                        block21: {
                            block18: {
                                block19: {
                                    var1_1 = (String)var0[2];
                                    var2_2 = (3h)var0[0];
                                    var7_3 = (Double)var0[5];
                                    var5_4 = (Double)var0[4];
                                    var9_5 = (Long)var0[1];
                                    var3_6 = (Double)var0[3];
                                    var11_7 = ((var9_5 = 1O.a ^ var9_5) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2858))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2859));
                                    var13_8 = 1Z.0();
                                    try {
                                        try {
                                            v0 = var3_6;
                                            v1 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1O.class, 174);
                                            if (var13_8 != 0) break block18;
                                            if (!(v0 <= v1)) break block19;
                                        }
                                        catch (2Q v2) {
                                            throw 1O.a(v2);
                                        }
                                        return  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2233);
                                    }
                                    catch (2Q v3) {
                                        throw 1O.a(v3);
                                    }
                                }
                                v0 = var7_3;
                                v1 = var3_6;
                            }
                            try {
                                try {
                                    if (var13_8 != 0) break block20;
                                    if (!(v0 <= v1)) break block21;
                                }
                                catch (2Q v4) {
                                    throw 1O.a(v4);
                                }
                                return var1_1;
                            }
                            catch (2Q v5) {
                                throw 1O.a(v5);
                            }
                        }
                        v6 = new Object[3];
                        v6[2] = var5_4;
                        v6[1] = var11_7;
                        v6[0] = 1O.a("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1O.class, 355)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2860)) ^ var9_5));
                        v0 = (double)1O.c("\u00f5", (Object)var2_2, (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2861)), (long)var9_5);
                        v1 = var3_6;
                    }
                    try {
                        try {
                            cfr_temp_0 = v0 - v1;
                            v7 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                            if (var13_8 != 0) break block22;
                            if (v7 <= 0) break block23;
                        }
                        catch (2Q v8) {
                            throw 1O.a(v8);
                        }
                        return  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2234);
                    }
                    catch (2Q v9) {
                        throw 1O.a(v9);
                    }
                }
                v7 = (double)false;
            }
            var14_9 = v7;
            var15_10 = 1O.c("\u00f5", var1_1, (int)0, (int)1O.c("\u00f5", var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2862)), (long)var9_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2863)), (long)var9_5);
            while (var14_9 < var15_10) {
                block27: {
                    block26: {
                        block25: {
                            v10 /* !! */  = (CallSite)((var14_9 + var15_10 + true) / 2);
                            if (var13_8 != 0) break block24;
                            var16_11 /* !! */  = v10 /* !! */ ;
                            var17_12 = 1O.c("\u00f5", var1_1, (int)0, (int)var16_11 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2864)), (long)var9_5);
                            try {
                                v11 = new Object[3];
                                v11[2] = var5_4;
                                v11[1] = var11_7;
                                v11[0] = 1O.c("\u00f5", (Object)1O.c("\u00f5", (Object)1O.c("\u00f5", (Object)new StringBuilder(), (Object)1O.c("\u00f5", var1_1, (int)0, (int)var17_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2865)), (long)var9_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2866)), (long)var9_5), (Object)1O.a("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1O.class, 356)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2867)) ^ var9_5)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2868)), (long)var9_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2869)), (long)var9_5);
                                cfr_temp_1 = 1O.c("\u00f5", (Object)var2_2, (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2870)), (long)var9_5) - var3_6;
                                v12 = cfr_temp_1 == 0 ? 0 : (cfr_temp_1 < 0 ? -1 : 1);
                                if (var13_8 != 0) break block25;
                                if (v12 <= 0) {
                                }
                                ** GOTO lbl89
                            }
                            catch (2Q v13) {
                                throw 1O.a(v13);
                            }
                            v14 /* !! */  = (int)var16_11 /* !! */ ;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2871)) <= var9_5) break block27;
                            var14_9 = v14 /* !! */ ;
                            try {
                                if (var13_8 == 0) break block26;
lbl89:
                                // 2 sources

                                v12 = var16_11 /* !! */  - true;
                            }
                            catch (2Q v15) {
                                throw 1O.a(v15);
                            }
                        }
                        var15_10 = v12;
                    }
                    v14 /* !! */  = var13_8;
                }
                if (v14 /* !! */  == 0) continue;
            }
            v10 /* !! */  = 1O.c("\u00f5", var1_1, (int)0, (int)var14_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2872)), (long)var9_5);
        }
        var16_11 /* !! */  = v10 /* !! */ ;
        return 1O.c("\u00f5", (Object)1O.c("\u00f5", (Object)1O.c("\u00f5", (Object)new StringBuilder(), (Object)1O.c("\u00f5", var1_1, (int)0, (int)var16_11 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2873)), (long)var9_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2874)), (long)var9_5), (Object)1O.a("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1O.class, 357)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2875)) ^ var9_5)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2876)), (long)var9_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2877)), (long)var9_5);
    }

    static void 9(Object[] objectArray) {
        long l = (Long)objectArray[3];
        int n = (Integer)objectArray[2];
        3h h = (3h)objectArray[0];
        int n2 = (Integer)objectArray[4];
        int n3 = (Integer)objectArray[5];
        int n4 = (Integer)objectArray[1];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2878))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2879));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2880))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2881));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[8];
        objectArray3[7] = true;
        objectArray3[6] = 1O.c("\u00c4", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2882)), (long)l);
        objectArray3[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1O.class, 175);
        objectArray3[4] = (double)(n + n3);
        objectArray3[3] = (double)(n4 + n2);
        objectArray3[2] = (double)n;
        objectArray3[1] = (double)n4;
        objectArray3[0] = l3;
        1O.c("\u00f5", (Object)h, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2883)), (long)l);
    }

    static void 7(Object[] objectArray) {
        double d2 = (Double)objectArray[6];
        double d3 = (Double)objectArray[4];
        double d4 = (Double)objectArray[5];
        3h h = (3h)objectArray[1];
        double d5 = (Double)objectArray[3];
        long l = (Long)objectArray[0];
        double d6 = (Double)objectArray[2];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2884))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2885));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2886))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2887));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        Object[] objectArray3 = new Object[8];
        objectArray3[7] = true;
        objectArray3[6] = 1O.c("\u00c4", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2888)), (long)l);
        objectArray3[5] = d2;
        objectArray3[4] = d5 + d4;
        objectArray3[3] = d6 + d3;
        objectArray3[2] = d5;
        objectArray3[1] = d6;
        objectArray3[0] = l4;
        1O.c("\u00f5", (Object)h, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2889)), (long)l);
    }

    static void 3(Object[] objectArray) {
        2l l = (2l)objectArray[7];
        double d2 = (Double)objectArray[4];
        double d3 = (Double)objectArray[6];
        3h h = (3h)objectArray[1];
        double d4 = (Double)objectArray[3];
        double d5 = (Double)objectArray[5];
        long l2 = (Long)objectArray[0];
        double d6 = (Double)objectArray[2];
        long l3 = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2890))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2891));
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = false;
        objectArray2[6] = l;
        objectArray2[5] = d3;
        objectArray2[4] = d4 + d5;
        objectArray2[3] = d6 + d2;
        objectArray2[2] = d4;
        objectArray2[1] = d6;
        objectArray2[0] = l3;
        1O.c("\u00f5", (Object)h, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2892)), (long)l2);
    }

    static void 5(Object[] objectArray) {
        String string = (String)objectArray[1];
        3h h = (3h)objectArray[0];
        long l = (Long)objectArray[3];
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[4];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2893))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2894));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2895))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2896));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[6];
        objectArray3[5] = 1O.c("\u00c4", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2897)), (long)l);
        objectArray3[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1O.class, 178);
        objectArray3[3] = d3 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1O.class, 177));
        objectArray3[2] = d2 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 1O.class, 176));
        objectArray3[1] = string;
        objectArray3[0] = l3;
        1O.c("\u00f5", (Object)h, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2898)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block17: {
            block16: {
                block15: {
                    1O.a = dev.krypton.d.a(-6329657673111742356L, -3989073622530671179L, MethodHandles.lookup().lookupClass()).a(89174286620573L);
                    var20 = 1O.a ^ 12619701709971L;
                    1O.h = new Object[74];
                    1O.i = new String[74];
                    1O.a();
                    1O.d = new HashMap<K, V>(13);
                    var11_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var20 >>> 56);
                    for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                        v2 = v2;
                        v2[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                    }
                    var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var18_3 = new String[2];
                    var16_4 = 0;
                    var15_5 = "\u0004\u00e64I\u00ddA<9\u0097\u00e7\u0097\u00aafJ\u00d3H\u0010\u00a7\u00d4\u0082\u00c1Fds\u009e2\u00b5>O\u00cb\u009f\u00e7\u00cb";
                    var17_6 = "\u0004\u00e64I\u00ddA<9\u0097\u00e7\u0097\u00aafJ\u00d3H\u0010\u00a7\u00d4\u0082\u00c1Fds\u009e2\u00b5>O\u00cb\u009f\u00e7\u00cb".length();
                    var14_7 = 16;
                    var13_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        continue;
                        break;
                    }
lbl25:
                    // 1 sources

                    while (true) {
                        var18_3[var16_4++] = 1O.a(var19_9).intern();
                        if ((var13_8 += var14_7) < var17_6) {
                            var14_7 = var15_5.charAt(var13_8);
                            ** continue;
                        }
                        break block15;
                        break;
                    }
                    v3 = ++var13_8;
                    var19_9 = var11_1.doFinal(var15_5.substring(v3, v3 + var14_7).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                1O.b = var18_3;
                1O.c = new String[2];
                1O.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v4 = SecretKeyFactory.getInstance("DES");
                v5 = new byte[8];
                v6 = v5;
                v5[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v6 = v6;
                    v6[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v4.generateSecret(new DESKeySpec(v6)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "\u00f3[&\u00dc-\u0005\u00eb\u00dei\u00e7\u009f@;j\r\u00fc\u00b4H\u00a5\u0006\u00be\u00bdOR";
                var5_15 = "\u00f3[&\u00dc-\u0005\u00eb\u00dei\u00e7\u009f@;j\r\u00fc\u00b4H\u00a5\u0006\u00be\u00bdOR".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v7 = var6_12;
                    v8 = var3_13++;
                    v9 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v10 = -1;
                    break block16;
                    break;
                }
lbl61:
                // 1 sources

                while (true) {
                    v7[v8] = v11;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "T\u0097\u00b3\u00d0\u00e9\u008d\r&\u00c8\u0013K=53`\u00fb";
                    var5_15 = "T\u0097\u00b3\u00d0\u00e9\u008d\r&\u00c8\u0013K=53`\u00fb".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v7 = var6_12;
                        v8 = var3_13++;
                        v9 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v10 = 0;
                        break block16;
                        break;
                    }
                    break;
                }
lbl74:
                // 1 sources

                while (true) {
                    v7[v8] = v11;
                    if (var2_16 < var5_15) ** continue;
                    break block17;
                    break;
                }
            }
            var8_18 = v9;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v11 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v10) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl87:
                // 1 sources

                ** continue;
            }
        }
        1O.e = var6_12;
        1O.f = new Integer[5];
        1O.2 = (int)1O.b("r", (int)4670, (long)(var20 ^ 3743220594873274244L));
        1O.4 = new 7[1O.b("r", (int)10514, (long)(6782439228886725803L ^ var20))];
        try {
            for (var22_20 = 0; var22_20 < ((CallSite)1O.c("\u00e4", (long)5638786167094592598L, (long)var20)).length; ++var22_20) {
                1O.c("\u00e4", (long)5638786167094592598L, (long)var20)[var22_20] = new 7();
            }
        }
        catch (2Q v12) {
            throw 1O.a(v12);
        }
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1O.class, 358)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2899))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1O.class, 359));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2235)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2236)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2237), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2238));
            1O.c[n2] = 1O.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 1O.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2239)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2240)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2241)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2900))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1O.class, 360));
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2242)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2243)), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2244), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1O.class, 361))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1O.class, 362))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1O.class, 363))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1O.class, 364));
            1O.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 1O.b(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2245)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2246)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2247)) + methodType.toString(), exception);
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
            case 0 -> 12;
            case 1 -> 25;
            case 2 -> 23;
            case 3 -> 51;
            case 4 -> 13;
            case 5 -> 49;
            case 6 -> 7;
            case 7 -> 11;
            case 8 -> 42;
            case 9 -> 32;
            case 10 -> 50;
            case 11 -> 2;
            case 12 -> 16;
            case 13 -> 43;
            case 14 -> 6;
            case 15 -> 59;
            case 16 -> 29;
            case 17 -> 18;
            case 18 -> 21;
            case 19 -> 41;
            case 20 -> 57;
            case 21 -> 1;
            case 22 -> 19;
            case 23 -> 28;
            case 24 -> 10;
            case 25 -> 27;
            case 26 -> 47;
            case 27 -> 45;
            case 28 -> 8;
            case 29 -> 38;
            case 30 -> 63;
            case 31 -> 24;
            case 32 -> 15;
            case 33 -> 14;
            case 34 -> 61;
            case 35 -> 55;
            case 36 -> 52;
            case 37 -> 31;
            case 38 -> 54;
            case 39 -> 3;
            case 40 -> 22;
            case 41 -> 39;
            case 42 -> 5;
            case 43 -> 40;
            case 44 -> 46;
            case 45 -> 0;
            case 46 -> 4;
            case 47 -> 35;
            case 48 -> 62;
            case 49 -> 37;
            case 50 -> 44;
            case 51 -> 56;
            case 52 -> 48;
            case 53 -> 34;
            case 54 -> 53;
            case 55 -> 17;
            case 56 -> 30;
            case 57 -> 20;
            case 58 -> 9;
            case 59 -> 58;
            case 60 -> 33;
            case 61 -> 26;
            case 62 -> 36;
            default -> 60;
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
        1O.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2248);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2249);
        objectArray[2] = Void.TYPE;
        1O.i[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2250);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2251);
        objectArray[4] = Double.TYPE;
        1O.i[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2252);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2253);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2254);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2255);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2256);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2257);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2258);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2259);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2260);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2261);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2262);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2263);
        objectArray[16] = Integer.TYPE;
        1O.i[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2264);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2265);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2266);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2267);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2268);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2269);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2270);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2271);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2272);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2273);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2274);
        objectArray[27] = Long.TYPE;
        1O.i[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2275);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2276);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2277);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2278);
        objectArray[31] = Boolean.TYPE;
        1O.i[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2279);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2280);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2281);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2282);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2283);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2284);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2285);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2286);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2287);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2288);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2289);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2290);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2291);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2292);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2293);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2294);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2295);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2296);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2297);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2298);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2299);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2300);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2301);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2302);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2303);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2304);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2305);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2306);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2307);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2308);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2309);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2310);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2311);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2312);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2313);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2314);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2315);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2316);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2317);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2318);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2319);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2320);
        Object[] objectArray2 = objectArray;
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2321);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 1O.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                1O.h[n] = clazz = Class.forName(i[n]);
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
        Field field = 1O.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 1O.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 1O.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = 1O.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 1O.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 1O.a(clazz3, string2, clazz2)) != null) {
                    1O.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 1O.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        1O.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2322))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 1O.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2901), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2323)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 1O.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 1O.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 1O.a(l, l2);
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
                clazz3 = 1O.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 1O.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 1O.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        1O.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2324))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 1O.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2902), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 1O.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        1O.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2325))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 1O.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1O.class, 2903), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2326)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2327));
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
            if (c == 'L' || c == '\u00cd' || c == '\u00e4' || c == '\u00f1') {
                field = 1O.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'L' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 1O.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f5' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00c4' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2328)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2329)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2330)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 1O.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2331)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2332)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1O.class, 2333)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(1O.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(1O.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(1O.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

