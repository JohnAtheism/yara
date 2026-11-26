/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0L;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.38;
import dev.krypton.3h;
import dev.krypton.4C;
import dev.krypton.4q;
import dev.krypton.5M;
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
import net.minecraft.class_11908;
import net.minecraft.class_11909;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 8Q
extends 0L {
    private static final 2l 5;
    private static final 2l 3;
    private static final 2l 4;
    private static final 2l 0d;
    private static final float 0_ = 5.0f;
    private static final float 2 = 10.0f;
    private static final float 7 = 60.0f;
    private final 4C 1;
    private float 9;
    private int 0;
    private String 0O;
    private static final long a;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] j;
    private static final Integer[] k;
    private static final Map l;
    private static final Object[] m;
    private static final String[] p;
    private static transient /* synthetic */ String CBnqbErvnM = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 8Q(5M m, byte by, long l, 4q q, int n) {
        long l2 = ((long)by << 56 | l << 8 >>> 8) ^ a;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46089))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46090));
        super(m, q, l3, n);
        8Q.e("\u00e7", (Object)this, (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 862)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46091)), (long)l2);
        8Q.e("\u00e7", (Object)this, (int)8Q.c("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8Q.class, 5426)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46092)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46093)), (long)l2);
        8Q.e("\u00e7", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28224)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46094)), (long)l2);
        this.1 = (4C)q;
    }

    private String 0(Object[] objectArray) {
        long l;
        block5: {
            CallSite callSite;
            long l2;
            block4: {
                l = (Long)objectArray[0];
                long l3 = l = a ^ l;
                l2 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46095))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46096));
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46097))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46098));
                String[] stringArray = 38.9();
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                callSite = 8Q.e("\u00b5", (Object)8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46099)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46100)), (long)l);
                try {
                    try {
                        if (stringArray == null) break block4;
                        if (callSite == 8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46101)), (long)l)) break block5;
                    }
                    catch (2Q q) {
                        throw 8Q.a(q);
                    }
                    8Q.e("\u00e7", (Object)this, (int)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46102)), (long)l);
                }
                catch (2Q q) {
                    throw 8Q.a(q);
                }
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l2;
            objectArray3[0] = (int)callSite;
            8Q.e("\u00e7", (Object)this, (String)((Object)8Q.e("W", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46103)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46104)), (long)l);
        }
        return 8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46105)), (long)l);
    }

    @Override
    protected void 7(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        double d2;
        CallSite callSite3;
        3h h;
        Object[] objectArray2;
        3h h2;
        CallSite callSite4;
        float f;
        CallSite callSite5;
        CallSite callSite6;
        long l;
        long l2;
        long l3;
        long l4;
        3h h3;
        block23: {
            float f2;
            float f3;
            long l5;
            block24: {
                block25: {
                    CallSite callSite7;
                    String[] stringArray;
                    long l6;
                    long l7;
                    long l8;
                    int n;
                    long l9;
                    int n2;
                    int n3;
                    int n4;
                    block22: {
                        CallSite callSite8;
                        block20: {
                            CallSite callSite9;
                            block21: {
                                CallSite callSite10;
                                float f4;
                                reference var53_32;
                                long l10;
                                long l11;
                                long l12;
                                long l13;
                                long l14;
                                long l15;
                                long l16;
                                int n5;
                                int n6;
                                block19: {
                                    Object[] objectArray3;
                                    8Q q;
                                    block16: {
                                        long l17;
                                        block17: {
                                            block18: {
                                                float f5;
                                                h3 = (3h)objectArray[0];
                                                n6 = (Integer)objectArray[2];
                                                l4 = (Long)objectArray[3];
                                                n5 = (Integer)objectArray[1];
                                                long l18 = l4;
                                                l5 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46106))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46107));
                                                long l19 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46108))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46109));
                                                n4 = (int)(l19 >>> 56);
                                                n3 = (int)(l19 << 8 >>> 32);
                                                n2 = (int)(l19 << 40 >>> 40);
                                                long l20 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46110))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46111));
                                                l3 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46112))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46113));
                                                l16 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46114))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46115));
                                                l2 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46116))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46117));
                                                l15 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46118))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46119));
                                                l9 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46120))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46121));
                                                l14 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46122))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46123));
                                                l = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46124))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46125));
                                                long l21 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46126))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46127));
                                                l13 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46128))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46129));
                                                l12 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46130))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46131));
                                                long l22 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46132))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46133));
                                                n = (int)(l22 >>> 48);
                                                l8 = l22 << 16 >>> 16;
                                                l11 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46134))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46135));
                                                long l23 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46136))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46137));
                                                l7 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46138))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46139));
                                                long l24 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46140))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46141));
                                                l17 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46142))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46143));
                                                l10 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46144))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46145));
                                                l6 = (l18 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46146))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46147));
                                                stringArray = 38.9();
                                                try {
                                                    Object[] objectArray4 = new Object[1];
                                                    objectArray4[0] = l11;
                                                    f5 = 8Q.e("\u00b5", (Object)8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46148)), (long)l4), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46149)), (long)l4) != false ? ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 863)) : ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 864));
                                                }
                                                catch (2Q q2) {
                                                    throw 8Q.a(q2);
                                                }
                                                float f6 = f5;
                                                Object[] objectArray5 = new Object[4];
                                                objectArray5[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8Q.class, 2619);
                                                objectArray5[2] = l23;
                                                objectArray5[1] = (double)f6;
                                                objectArray5[0] = (double)8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46150)), (long)l4);
                                                8Q.e("\u00e7", (Object)this, (float)((float)8Q.e("W", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46151)), (long)l4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46152)), (long)l4);
                                                Object[] objectArray6 = new Object[1];
                                                objectArray6[0] = l21;
                                                Object[] objectArray7 = new Object[1];
                                                objectArray7[0] = l24;
                                                var53_32 = 8Q.e("\u00b5", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46153)), (long)l4) + 8Q.e("\u00b5", (Object)this, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46154)), (long)l4) + 8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46155)), (long)l4);
                                                Object[] objectArray8 = new Object[1];
                                                objectArray8[0] = l20;
                                                f4 = (float)8Q.e("\u00b5", (Object)h3, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46156)), (long)l4);
                                                try {
                                                    try {
                                                        q = this;
                                                        objectArray3 = stringArray;
                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46157)) < l4) break block16;
                                                        if (objectArray3 == null) break block17;
                                                        Object[] objectArray9 = new Object[1];
                                                        objectArray9[0] = l11;
                                                        if (8Q.e("\u00b5", (Object)8Q.e("f", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46158)), (long)l4), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46159)), (long)l4) == false) break block18;
                                                    }
                                                    catch (2Q q3) {
                                                        throw 8Q.a(q3);
                                                    }
                                                    callSite10 = 8Q.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8Q.class, 5427)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46160)) ^ l4));
                                                    break block19;
                                                }
                                                catch (2Q q4) {
                                                    throw 8Q.a(q4);
                                                }
                                            }
                                            q = this;
                                        }
                                        Object[] objectArray10 = new Object[1];
                                        objectArray3 = objectArray10;
                                        objectArray10[0] = l17;
                                    }
                                    callSite10 = 8Q.e("\u00b5", (Object)q, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46161)), (long)l4);
                                }
                                callSite6 = callSite10;
                                Object[] objectArray11 = new Object[3];
                                objectArray11[2] = callSite6;
                                objectArray11[1] = l13;
                                objectArray11[0] = h3;
                                callSite5 = 8Q.e("\u00b5", (Object)this, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46162)), (long)l4);
                                f3 = f4 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 865));
                                Object[] objectArray12 = new Object[1];
                                objectArray12[0] = l14;
                                Object[] objectArray13 = new Object[1];
                                objectArray13[0] = l12;
                                f = (float)(8Q.e("\u00b5", (Object)this, (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46163)), (long)l4) + 8Q.e("\u00b5", (Object)this, (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46164)), (long)l4)) - callSite5 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 866));
                                Object[] objectArray14 = new Object[1];
                                objectArray14[0] = l10;
                                f2 = (float)var53_32 + ((float)8Q.e("\u00b5", (Object)this, (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46165)), (long)l4) - f3) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 867));
                                Object[] objectArray15 = new Object[1];
                                objectArray15[0] = l14;
                                float f7 = f - (float)8Q.e("\u00b5", (Object)this, (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46166)), (long)l4) - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 868));
                                Object[] objectArray16 = new Object[1];
                                objectArray16[0] = l15;
                                Object[] objectArray17 = new Object[3];
                                objectArray17[2] = (double)f7;
                                objectArray17[1] = 8Q.e("\u00b5", (Object)this, (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46167)), (long)l4);
                                objectArray17[0] = l;
                                CallSite callSite11 = 8Q.e("\u00b5", (Object)h3, (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46168)), (long)l4);
                                Object[] objectArray18 = new Object[1];
                                objectArray18[0] = l14;
                                Object[] objectArray19 = new Object[1];
                                objectArray19[0] = l10;
                                Object[] objectArray20 = new Object[3];
                                objectArray20[2] = (double)8Q.e("\u00b5", (Object)this, (Object)objectArray19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46171)), (long)l4);
                                objectArray20[1] = l5;
                                objectArray20[0] = (double)var53_32;
                                Object[] objectArray21 = new Object[5];
                                objectArray21[4] = 8Q.e("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46173)), (long)l4);
                                objectArray21[3] = l3;
                                objectArray21[2] = (double)8Q.e("\u00b5", (Object)h3, (Object)objectArray20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46172)), (long)l4);
                                objectArray21[1] = (double)(8Q.e("\u00b5", (Object)this, (Object)objectArray18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46169)), (long)l4) + 8Q.c("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8Q.class, 5428)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46170)) ^ l4)));
                                objectArray21[0] = callSite11;
                                8Q.e("\u00b5", (Object)h3, (Object)objectArray21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46174)), (long)l4);
                                Object[] objectArray22 = new Object[7];
                                objectArray22[6] = Float.valueOf(f3);
                                objectArray22[5] = Float.valueOf((float)callSite5);
                                objectArray22[4] = l16;
                                objectArray22[3] = Float.valueOf(f2);
                                objectArray22[2] = Float.valueOf(f);
                                objectArray22[1] = (double)n6;
                                objectArray22[0] = (double)n5;
                                callSite9 = 8Q.e("\u00b5", (Object)this, (Object)objectArray22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46175)), (long)l4);
                                Object[] objectArray23 = new Object[1];
                                objectArray23[0] = l11;
                                callSite4 = 8Q.e("\u00b5", (Object)8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46176)), (long)l4), (Object)objectArray23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46177)), (long)l4);
                                try {
                                    try {
                                        callSite8 = callSite4;
                                        if (l4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46178)) || stringArray == null) break block20;
                                        if (callSite8 == false) break block21;
                                    }
                                    catch (2Q q) {
                                        throw 8Q.a(q);
                                    }
                                    callSite7 = 8Q.e("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46179)), (long)l4);
                                    break block22;
                                }
                                catch (2Q q) {
                                    throw 8Q.a(q);
                                }
                            }
                            callSite8 = callSite9;
                        }
                        try {
                            callSite7 = callSite8 != false ? 8Q.e("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46180)), (long)l4) : 8Q.e("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46181)), (long)l4);
                        }
                        catch (2Q q) {
                            throw 8Q.a(q);
                        }
                    }
                    CallSite callSite12 = callSite7;
                    try {
                        h2 = h3;
                        objectArray2 = stringArray;
                        if (l4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46182))) break block23;
                        if (objectArray2 == null) break block24;
                        Object[] objectArray24 = new Object[7];
                        objectArray24[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8Q.class, 2620);
                        objectArray24[5] = (double)(f2 + f3);
                        objectArray24[4] = l7;
                        objectArray24[3] = (double)(f + callSite5);
                        objectArray24[2] = (double)f2;
                        objectArray24[1] = (double)f;
                        objectArray24[0] = 8Q.e("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46183)), (long)l4);
                        8Q.e("\u00b5", (Object)h2, (Object)objectArray24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46184)), (long)l4);
                        Object[] objectArray25 = new Object[7];
                        objectArray25[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8Q.class, 2621);
                        objectArray25[5] = (double)(f2 + f3 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 872)));
                        objectArray25[4] = l7;
                        objectArray25[3] = (double)(f + callSite5 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 871)));
                        objectArray25[2] = (double)(f2 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 870)));
                        objectArray25[1] = (double)(f + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 869)));
                        objectArray25[0] = callSite12;
                        8Q.e("\u00b5", (Object)h3, (Object)objectArray25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46185)), (long)l4);
                        if (!(8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46186)), (long)l4) > ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 873)))) break block25;
                    }
                    catch (2Q q) {
                        throw 8Q.a(q);
                    }
                    float f8 = (float)8Q.e("W", (double)8Q.e("W", (double)((double)8Q.e("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46187)), (long)l4) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8Q.class, 2622))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46188)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46189)), (long)l4) * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 874)) * 8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46190)), (long)l4);
                    Object[] objectArray26 = new Object[2];
                    objectArray26[1] = l8;
                    objectArray26[0] = (int)((short)n);
                    Object[] objectArray27 = new Object[3];
                    objectArray27[2] = n2;
                    objectArray27[1] = n3;
                    objectArray27[0] = (int)((byte)n4);
                    Object[] objectArray28 = new Object[1];
                    objectArray28[0] = l9;
                    2l l25 = new 2l((int)8Q.e("\u00b5", (Object)8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46191)), (long)l4), (Object)objectArray26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46192)), (long)l4), (int)8Q.e("\u00b5", (Object)8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46193)), (long)l4), (Object)objectArray27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46194)), (long)l4), (int)8Q.e("\u00b5", (Object)8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46195)), (long)l4), (Object)objectArray28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46196)), (long)l4), (int)(( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 875)) * f8), l6);
                    Object[] objectArray29 = new Object[7];
                    objectArray29[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8Q.class, 2623);
                    objectArray29[5] = (double)(f2 + f3);
                    objectArray29[4] = l7;
                    objectArray29[3] = (double)(f + callSite5);
                    objectArray29[2] = (double)f2;
                    objectArray29[1] = (double)f;
                    objectArray29[0] = l25;
                    8Q.e("\u00b5", (Object)h3, (Object)objectArray29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46197)), (long)l4);
                }
                h2 = h3;
            }
            Object[] objectArray30 = new Object[3];
            objectArray30[2] = (double)f3;
            objectArray30[1] = l5;
            objectArray2 = objectArray30;
            objectArray30[0] = (double)f2;
        }
        CallSite callSite13 = 8Q.e("\u00b5", (Object)h2, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46198)), (long)l4);
        Object[] objectArray31 = new Object[3];
        objectArray31[2] = (double)(callSite5 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 876)));
        objectArray31[1] = callSite6;
        objectArray31[0] = l;
        CallSite callSite14 = 8Q.e("\u00b5", (Object)h3, (Object)objectArray31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46199)), (long)l4);
        Object[] objectArray32 = new Object[2];
        objectArray32[1] = callSite14;
        objectArray32[0] = l2;
        double d3 = (double)f + ((double)callSite5 - 8Q.e("\u00b5", (Object)h3, (Object)objectArray32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46200)), (long)l4)) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8Q.class, 2624));
        try {
            h = h3;
            callSite3 = callSite14;
            d2 = d3;
            callSite2 = callSite13;
            callSite = callSite4 != false ? 8Q.e("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46201)), (long)l4) : 8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46202)), (long)l4);
        }
        catch (2Q q) {
            throw 8Q.a(q);
        }
        Object[] objectArray33 = new Object[5];
        objectArray33[4] = callSite;
        objectArray33[3] = l3;
        objectArray33[2] = (double)callSite2;
        objectArray33[1] = d2;
        objectArray33[0] = callSite3;
        8Q.e("\u00b5", (Object)h, (Object)objectArray33, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46203)), (long)l4);
    }

    private float 5(Object[] objectArray) {
        3h h = (3h)objectArray[0];
        long l = (Long)objectArray[1];
        String string = (String)objectArray[2];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46204))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46205));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46206))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46207));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = string;
        objectArray3[0] = l4;
        return (float)8Q.e("W", (float)((float)8Q.e("\u00b5", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46208)), (long)l) * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 877))), (float)8Q.e("W", (float)((float)8Q.e("W", (double)8Q.e("\u00b5", (Object)h, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46209)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46210)), (long)l) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 878))), (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 879)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46211)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46212)), (long)l);
    }

    private boolean 4(Object[] objectArray) {
        int n;
        block18: {
            block15: {
                double d2;
                double d3;
                String[] stringArray;
                block17: {
                    long l;
                    float f;
                    float f2;
                    double d4;
                    block16: {
                        float f3;
                        float f4;
                        block14: {
                            d4 = (Double)objectArray[1];
                            f2 = ((Float)objectArray[3]).floatValue();
                            f = ((Float)objectArray[6]).floatValue();
                            l = (Long)objectArray[4];
                            f4 = ((Float)objectArray[5]).floatValue();
                            double d5 = (Double)objectArray[0];
                            f3 = ((Float)objectArray[2]).floatValue();
                            l = a ^ l;
                            stringArray = 38.9();
                            try {
                                try {
                                    d3 = d5;
                                    if (stringArray == null) break block14;
                                    if (!(d3 >= (double)f3)) break block15;
                                }
                                catch (2Q q) {
                                    throw 8Q.a(q);
                                }
                                d3 = d5;
                            }
                            catch (2Q q) {
                                throw 8Q.a(q);
                            }
                        }
                        try {
                            try {
                                if (stringArray == null) break block16;
                                if (!(d3 <= (double)(f3 + f4))) break block15;
                            }
                            catch (2Q q) {
                                throw 8Q.a(q);
                            }
                            d3 = d4;
                        }
                        catch (2Q q) {
                            throw 8Q.a(q);
                        }
                    }
                    try {
                        try {
                            d2 = f2;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46213)) <= l || stringArray == null) break block17;
                            if (!(d3 >= d2)) break block15;
                        }
                        catch (2Q q) {
                            throw 8Q.a(q);
                        }
                        d3 = d4;
                        d2 = f2 + f;
                    }
                    catch (2Q q) {
                        throw 8Q.a(q);
                    }
                }
                try {
                    double d6 = d3 - d2;
                    n = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
                    if (stringArray == null) break block18;
                    if (n > 0) break block15;
                }
                catch (2Q q) {
                    throw 8Q.a(q);
                }
                n = 1;
                break block18;
            }
            n = 0;
        }
        return n != 0;
    }

    public boolean 2(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        block4: {
            CallSite callSite2;
            Object[] objectArray2;
            block5: {
                long l3;
                int n;
                block6: {
                    n = (Integer)objectArray[0];
                    l2 = (Long)objectArray[1];
                    long l4 = l2 = a ^ l2;
                    l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46214))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46215));
                    long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46216))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46217));
                    l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46218))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46219));
                    String[] stringArray = 38.9();
                    try {
                        try {
                            callSite = 8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46220)), (long)l2);
                            if (stringArray == null) break block4;
                            Object[] objectArray3 = new Object[1];
                            objectArray2 = objectArray3;
                            objectArray3[0] = l5;
                            if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46221))) break block5;
                            if (8Q.e("\u00b5", (Object)callSite, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46222)), (long)l2) != false) break block6;
                        }
                        catch (2Q q) {
                            throw 8Q.a(q);
                        }
                        return false;
                    }
                    catch (2Q q) {
                        throw 8Q.a(q);
                    }
                }
                callSite2 = 8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46223)), (long)l2);
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l3;
                objectArray2 = objectArray4;
                objectArray4[0] = n;
            }
            8Q.e("\u00b5", (Object)callSite2, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46224)), (long)l2);
            callSite = 8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46225)), (long)l2);
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = false;
        objectArray5[0] = l;
        8Q.e("\u00b5", (Object)callSite, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46226)), (long)l2);
        return true;
    }

    public boolean 5(Object[] objectArray) {
        block18: {
            class_11908 class_119082;
            String[] stringArray;
            long l;
            long l2;
            long l3;
            class_11908 class_119083;
            block16: {
                CallSite callSite;
                block14: {
                    block15: {
                        class_119083 = (class_11908)objectArray[0];
                        l3 = (Long)objectArray[1];
                        long l4 = l3 = a ^ l3;
                        l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46227))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46228));
                        long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46229))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46230));
                        l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46231))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46232));
                        stringArray = 38.9();
                        try {
                            try {
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l5;
                                callSite = 8Q.e("\u00b5", (Object)8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46233)), (long)l3), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46234)), (long)l3);
                                if (stringArray == null) break block14;
                                if (callSite != false) break block15;
                            }
                            catch (2Q q) {
                                throw 8Q.a(q);
                            }
                            return false;
                        }
                        catch (2Q q) {
                            throw 8Q.a(q);
                        }
                    }
                    try {
                        class_119082 = class_119083;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46235)) <= l3 || stringArray == null) break block16;
                        callSite = 8Q.e("\u00b5", (Object)class_119082, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46236)), (long)l3);
                    }
                    catch (2Q q) {
                        throw 8Q.a(q);
                    }
                }
                try {
                    block17: {
                        try {
                            if (callSite != 8Q.c("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8Q.class, 5429)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46237)) ^ l3))) break block17;
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = false;
                            objectArray3[0] = l;
                            8Q.e("\u00b5", (Object)8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46238)), (long)l3), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46239)), (long)l3);
                            if (stringArray != null) break block18;
                        }
                        catch (2Q q) {
                            throw 8Q.a(q);
                        }
                    }
                    class_119082 = class_119083;
                }
                catch (2Q q) {
                    throw 8Q.a(q);
                }
            }
            try {
                block19: {
                    try {
                        if (8Q.e("\u00b5", (Object)class_119082, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46240)), (long)l3) != 8Q.c("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8Q.class, 5430)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46241)) ^ l3))) break block19;
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = l2;
                        objectArray4[0] = -1;
                        8Q.e("\u00b5", (Object)8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46242)), (long)l3), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46243)), (long)l3);
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = false;
                        objectArray5[0] = l;
                        8Q.e("\u00b5", (Object)8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46244)), (long)l3), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46245)), (long)l3);
                        if (stringArray != null) break block18;
                    }
                    catch (2Q q) {
                        throw 8Q.a(q);
                    }
                }
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = l2;
                objectArray6[0] = (int)8Q.e("\u00b5", (Object)class_119083, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46247)), (long)l3);
                8Q.e("\u00b5", (Object)8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46246)), (long)l3), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46248)), (long)l3);
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = false;
                objectArray7[0] = l;
                8Q.e("\u00b5", (Object)8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46249)), (long)l3), (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46250)), (long)l3);
            }
            catch (2Q q) {
                throw 8Q.a(q);
            }
        }
        return true;
    }

    @Override
    public void 2(Object[] objectArray) {
        block24: {
            Object[] objectArray2;
            8Q q;
            block26: {
                long l;
                class_11909 class_119092;
                boolean bl;
                block27: {
                    block25: {
                        CallSite callSite;
                        float f;
                        reference var35_20;
                        Object[] objectArray3;
                        long l2;
                        long l3;
                        long l4;
                        long l5;
                        long l6;
                        long l7;
                        long l8;
                        long l9;
                        block23: {
                            Object[] objectArray4;
                            8Q q2;
                            block20: {
                                long l10;
                                block21: {
                                    block22: {
                                        8Q q3;
                                        long l11;
                                        long l12;
                                        long l13;
                                        long l14;
                                        block18: {
                                            block19: {
                                                bl = (Boolean)objectArray[2];
                                                class_119092 = (class_11909)objectArray[1];
                                                l9 = (Long)objectArray[0];
                                                long l15 = l9;
                                                l14 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46251))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46252));
                                                l8 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46253))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46254));
                                                l7 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46255))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46256));
                                                l6 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46257))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46258));
                                                l13 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46259))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46260));
                                                l5 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46261))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46262));
                                                l4 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46263))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46264));
                                                l12 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46265))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46266));
                                                l = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46267))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46268));
                                                l11 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46269))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46270));
                                                l3 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46271))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46272));
                                                l10 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46273))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46274));
                                                l2 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46275))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46276));
                                                long l16 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46277))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46278));
                                                objectArray3 = 38.9();
                                                try {
                                                    try {
                                                        q3 = this;
                                                        if (objectArray3 == null) break block18;
                                                        Object[] objectArray5 = new Object[2];
                                                        objectArray5[1] = l16;
                                                        objectArray5[0] = (int)8Q.e("\u00b5", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46279)), (long)l9);
                                                        if (8Q.e("\u00b5", (Object)q3, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46280)), (long)l9) == false) break block19;
                                                    }
                                                    catch (2Q q4) {
                                                        throw 8Q.a(q4);
                                                    }
                                                    Object[] objectArray6 = new Object[3];
                                                    objectArray6[2] = bl;
                                                    objectArray6[1] = class_119092;
                                                    objectArray6[0] = l;
                                                    super.2(objectArray6);
                                                    return;
                                                }
                                                catch (2Q q5) {
                                                    throw 8Q.a(q5);
                                                }
                                            }
                                            q3 = this;
                                        }
                                        Object[] objectArray7 = new Object[1];
                                        objectArray7[0] = l13;
                                        Object[] objectArray8 = new Object[1];
                                        objectArray8[0] = l11;
                                        var35_20 = 8Q.e("\u00b5", (Object)q3, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46281)), (long)l9) + 8Q.e("\u00b5", (Object)this, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46282)), (long)l9) + 8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46283)), (long)l9);
                                        Object[] objectArray9 = new Object[1];
                                        objectArray9[0] = l14;
                                        f = (float)8Q.e("\u00b5", (Object)8Q.e("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46284)), (long)l9), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46285)), (long)l9);
                                        try {
                                            try {
                                                q2 = this;
                                                objectArray4 = objectArray3;
                                                if (l9 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46286))) break block20;
                                                if (objectArray4 == null) break block21;
                                                Object[] objectArray10 = new Object[1];
                                                objectArray10[0] = l12;
                                                if (8Q.e("\u00b5", (Object)8Q.e("f", (Object)q2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46287)), (long)l9), (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46288)), (long)l9) == false) break block22;
                                            }
                                            catch (2Q q6) {
                                                throw 8Q.a(q6);
                                            }
                                            callSite = 8Q.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8Q.class, 5431)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46289)) ^ l9));
                                            break block23;
                                        }
                                        catch (2Q q7) {
                                            throw 8Q.a(q7);
                                        }
                                    }
                                    q2 = this;
                                }
                                Object[] objectArray11 = new Object[1];
                                objectArray4 = objectArray11;
                                objectArray11[0] = l10;
                            }
                            callSite = 8Q.e("\u00b5", (Object)q2, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46290)), (long)l9);
                        }
                        CallSite callSite2 = callSite;
                        Object[] objectArray12 = new Object[3];
                        objectArray12[2] = callSite2;
                        objectArray12[1] = l5;
                        objectArray12[0] = 8Q.e("\u00dc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46291)), (long)l9);
                        CallSite callSite3 = 8Q.e("\u00b5", (Object)this, (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46292)), (long)l9);
                        float f2 = f + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 880));
                        Object[] objectArray13 = new Object[1];
                        objectArray13[0] = l6;
                        Object[] objectArray14 = new Object[1];
                        objectArray14[0] = l4;
                        float f3 = (float)(8Q.e("\u00b5", (Object)this, (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46293)), (long)l9) + 8Q.e("\u00b5", (Object)this, (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46294)), (long)l9)) - callSite3 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 881));
                        Object[] objectArray15 = new Object[1];
                        objectArray15[0] = l2;
                        float f4 = (float)var35_20 + ((float)8Q.e("\u00b5", (Object)this, (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46295)), (long)l9) - f2) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 882));
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            if (objectArray3 == null) break block24;
                                            Object[] objectArray16 = new Object[3];
                                            objectArray16[2] = (double)8Q.e("\u00b5", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46297)), (long)l9);
                                            objectArray16[1] = (double)8Q.e("\u00b5", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46296)), (long)l9);
                                            objectArray16[0] = l8;
                                            if (8Q.e("\u00b5", (Object)this, (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46298)), (long)l9) == false) break block25;
                                        }
                                        catch (2Q q8) {
                                            throw 8Q.a(q8);
                                        }
                                        q = this;
                                        objectArray2 = objectArray3;
                                        if (l9 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46299))) break block26;
                                        if (objectArray2 == null) break block27;
                                    }
                                    catch (2Q q9) {
                                        throw 8Q.a(q9);
                                    }
                                    Object[] objectArray17 = new Object[7];
                                    objectArray17[6] = Float.valueOf(f2);
                                    objectArray17[5] = Float.valueOf((float)callSite3);
                                    objectArray17[4] = l7;
                                    objectArray17[3] = Float.valueOf(f4);
                                    objectArray17[2] = Float.valueOf(f3);
                                    objectArray17[1] = (double)8Q.e("\u00b5", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46301)), (long)l9);
                                    objectArray17[0] = (double)8Q.e("\u00b5", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46300)), (long)l9);
                                    if (8Q.e("\u00b5", (Object)q, (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46302)), (long)l9) == false) break block25;
                                }
                                catch (2Q q10) {
                                    throw 8Q.a(q10);
                                }
                                if (8Q.e("\u00b5", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46303)), (long)l9) != false) break block25;
                            }
                            catch (2Q q11) {
                                throw 8Q.a(q11);
                            }
                            Object[] objectArray18 = new Object[2];
                            objectArray18[1] = true;
                            objectArray18[0] = l3;
                            8Q.e("\u00b5", (Object)8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46304)), (long)l9), (Object)objectArray18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46305)), (long)l9);
                        }
                        catch (2Q q12) {
                            throw 8Q.a(q12);
                        }
                    }
                    q = this;
                }
                Object[] objectArray19 = new Object[3];
                objectArray19[2] = bl;
                objectArray19[1] = class_119092;
                objectArray2 = objectArray19;
                objectArray19[0] = l;
            }
            super.2(objectArray2);
        }
    }

    @Override
    public void 6L(Object[] objectArray) {
        8Q q;
        long l;
        class_11908 class_119082;
        block4: {
            block5: {
                class_119082 = (class_11908)objectArray[1];
                long l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46306))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46307));
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46308))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46309));
                String[] stringArray = 38.9();
                try {
                    try {
                        q = this;
                        if (stringArray == null) break block4;
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l4;
                        objectArray2[0] = class_119082;
                        if (8Q.e("\u00b5", (Object)q, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46310)), (long)l2) == false) break block5;
                    }
                    catch (2Q q2) {
                        throw 8Q.a(q2);
                    }
                    return;
                }
                catch (2Q q3) {
                    throw 8Q.a(q3);
                }
            }
            q = this;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = class_119082;
        objectArray3[0] = l;
        super.6L(objectArray3);
    }

    @Override
    public void 8(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46311))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46312));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46313))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46314));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        super.8(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = false;
        objectArray3[0] = l3;
        8Q.e("\u00b5", (Object)8Q.e("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46315)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46316)), (long)l);
        8Q.e("\u00e7", (Object)this, (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8Q.class, 883)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46317)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    8Q.a = dev.krypton.d.a(1067289553500548060L, -6655216261371255660L, MethodHandles.lookup().lookupClass()).a(91699616956501L);
                    var20 = 8Q.a ^ 78898862072372L;
                    var22_1 = (var20 ^ 5769286814895439846L) & 571739449050790255L;
                    8Q.m = new Object[96];
                    8Q.p = new String[96];
                    8Q.b();
                    8Q.f = new HashMap<K, V>(13);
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
                    var18_4 = new String[2];
                    var16_5 = 0;
                    var15_6 = "\u00f1\u0010\u00f4\u00f9L\u00dc\u0003QI\"\u0004\u00b0\u00bc.\u00ae\tX\u00f4aB=h\u008b\u00abn\u0018\u00c6\u00cfl\u00cb\u00a6\u00cd \b\u00b4\u00d2h\u0096\u00d3L>\u00f3\u00835|K\u00c7\u001b\u00b7Y\u00ac\u00d3N\u007f\u00f9\u000e\u0019A\u00f9\u00fc\u009atI\u00c2\u00d5";
                    var17_7 = "\u00f1\u0010\u00f4\u00f9L\u00dc\u0003QI\"\u0004\u00b0\u00bc.\u00ae\tX\u00f4aB=h\u008b\u00abn\u0018\u00c6\u00cfl\u00cb\u00a6\u00cd \b\u00b4\u00d2h\u0096\u00d3L>\u00f3\u00835|K\u00c7\u001b\u00b7Y\u00ac\u00d3N\u007f\u00f9\u000e\u0019A\u00f9\u00fc\u009atI\u00c2\u00d5".length();
                    var14_8 = 32;
                    var13_9 = -1;
lbl25:
                    // 2 sources

                    while (true) {
                        continue;
                        break;
                    }
lbl27:
                    // 1 sources

                    while (true) {
                        var18_4[var16_5++] = 8Q.b(var19_10).intern();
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
                8Q.d = var18_4;
                8Q.e = new String[2];
                8Q.l = new HashMap<K, V>(13);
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
                var6_13 = new long[17];
                var3_14 = 0;
                var4_15 = "\u0094c\r\u008e\u00c4\u0097\u00d0|\u00c3B\u0087\u0081aZ6/8\u000f\u008cc\u00b6\u00e9)e\u00ef\u00f5\\q+7\u00c2XED\u009e\u00da\u0019\u00e1\u00fa\u0002Z6\u0017\u0097\u00e5\u0019\u00a3N\u00da\u0086'\u0004S\u00ef\u00b4\u001c\u00a3\u009e5\u00f9\u0011\u00849@\u008f\u00ad\u008f\u00d4\u00f8\u001e\u00dc\u0013$$mv\u009b\u00fa\u00f9}\u00c2\u000bU\u00ea\u00d7js\u0087\u00fd\u001d\u0001\u0085\u00d7f\u00ff\u00d2F\u00da\u00a7\u0015\u00cb\u0095r\u00b8\u0081^e\u00890H\u0001\u00f1\u00d5\u0001\u0091sA\u0082\u0017\u00ca";
                var5_16 = "\u0094c\r\u008e\u00c4\u0097\u00d0|\u00c3B\u0087\u0081aZ6/8\u000f\u008cc\u00b6\u00e9)e\u00ef\u00f5\\q+7\u00c2XED\u009e\u00da\u0019\u00e1\u00fa\u0002Z6\u0017\u0097\u00e5\u0019\u00a3N\u00da\u0086'\u0004S\u00ef\u00b4\u001c\u00a3\u009e5\u00f9\u0011\u00849@\u008f\u00ad\u008f\u00d4\u00f8\u001e\u00dc\u0013$$mv\u009b\u00fa\u00f9}\u00c2\u000bU\u00ea\u00d7js\u0087\u00fd\u001d\u0001\u0085\u00d7f\u00ff\u00d2F\u00da\u00a7\u0015\u00cb\u0095r\u00b8\u0081^e\u00890H\u0001\u00f1\u00d5\u0001\u0091sA\u0082\u0017\u00ca".length();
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
lbl63:
                // 1 sources

                while (true) {
                    v7[v8] = v11;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "\u000e\u009a `\u001a)\u0015\u009c\u001e\u001b\u00d2O\u00a0\u00c0UO";
                    var5_16 = "\u000e\u009a `\u001a)\u0015\u009c\u001e\u001b\u00d2O\u00a0\u00c0UO".length();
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
lbl76:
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
lbl89:
                // 1 sources

                ** continue;
            }
        }
        8Q.j = var6_13;
        8Q.k = new Integer[17];
        8Q.5 = new 2l((int)8Q.c("s", (int)5493, (long)(6214899786906803967L ^ var20)), (int)8Q.c("s", (int)14122, (long)(8260506625160264879L ^ var20)), (int)8Q.c("s", (int)476, (long)(1980054068337904210L ^ var20)), (int)8Q.c("s", (int)6317, (long)(3024803716252308268L ^ var20)), var22_1);
        8Q.3 = new 2l((int)8Q.c("s", (int)3076, (long)(6772873849385060228L ^ var20)), (int)8Q.c("s", (int)29110, (long)(2683995941282871866L ^ var20)), (int)8Q.c("s", (int)29081, (long)(4474959510625974814L ^ var20)), (int)8Q.c("s", (int)1101, (long)(2433572642330775488L ^ var20)), var22_1);
        8Q.4 = new 2l((int)8Q.c("s", (int)19797, (long)(6438807676737079002L ^ var20)), (int)8Q.c("s", (int)29110, (long)(2683995941282871866L ^ var20)), (int)8Q.c("s", (int)18366, (long)(4584831696191147066L ^ var20)), (int)8Q.c("s", (int)12501, (long)(5065540767527615308L ^ var20)), var22_1);
        8Q.0d = new 2l((int)8Q.c("s", (int)6792, (long)(9012171889658335488L ^ var20)), (int)8Q.c("s", (int)22221, (long)(6130704325659974980L ^ var20)), (int)8Q.c("s", (int)22221, (long)(6130704325659974980L ^ var20)), (int)8Q.c("s", (int)14122, (long)(8260506625160264879L ^ var20)), var22_1);
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static String b(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8Q.class, 5432)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46318))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8Q.class, 5433));
        if (e[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28225)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28226)), new IvParameterSpec(new byte[8])};
                    f.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28227), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = d[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28228));
            8Q.e[n2] = 8Q.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 8Q.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28229)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28230)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28231)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46319))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8Q.class, 5434));
        if (k[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = j[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])8Q.l.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28232)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28233)), new IvParameterSpec(new byte[8])};
                    8Q.l.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28234), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8Q.class, 5435))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8Q.class, 5436))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8Q.class, 5437))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8Q.class, 5438));
            8Q.k[n2] = n3;
        }
        return k[n2];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 8Q.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28235)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28236)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28237)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (p[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 22;
            case 1 -> 37;
            case 2 -> 56;
            case 3 -> 32;
            case 4 -> 7;
            case 5 -> 16;
            case 6 -> 29;
            case 7 -> 36;
            case 8 -> 38;
            case 9 -> 0;
            case 10 -> 42;
            case 11 -> 13;
            case 12 -> 25;
            case 13 -> 50;
            case 14 -> 48;
            case 15 -> 3;
            case 16 -> 45;
            case 17 -> 62;
            case 18 -> 26;
            case 19 -> 10;
            case 20 -> 23;
            case 21 -> 15;
            case 22 -> 39;
            case 23 -> 17;
            case 24 -> 20;
            case 25 -> 54;
            case 26 -> 28;
            case 27 -> 4;
            case 28 -> 9;
            case 29 -> 30;
            case 30 -> 27;
            case 31 -> 59;
            case 32 -> 2;
            case 33 -> 6;
            case 34 -> 8;
            case 35 -> 40;
            case 36 -> 63;
            case 37 -> 1;
            case 38 -> 46;
            case 39 -> 18;
            case 40 -> 43;
            case 41 -> 34;
            case 42 -> 61;
            case 43 -> 35;
            case 44 -> 31;
            case 45 -> 53;
            case 46 -> 49;
            case 47 -> 57;
            case 48 -> 11;
            case 49 -> 21;
            case 50 -> 33;
            case 51 -> 19;
            case 52 -> 60;
            case 53 -> 47;
            case 54 -> 44;
            case 55 -> 12;
            case 56 -> 14;
            case 57 -> 24;
            case 58 -> 51;
            case 59 -> 55;
            case 60 -> 52;
            case 61 -> 5;
            case 62 -> 58;
            default -> 41;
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
        8Q.p[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = m;
        m[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28238);
        objectArray[1] = Integer.TYPE;
        8Q.p[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28239);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28240);
        objectArray[3] = Float.TYPE;
        8Q.p[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28241);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28242);
        objectArray[5] = Double.TYPE;
        8Q.p[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28243);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28244);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28245);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28246);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28247);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28248);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28249);
        objectArray[12] = Boolean.TYPE;
        8Q.p[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28250);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28251);
        objectArray[14] = Void.TYPE;
        8Q.p[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28252);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28253);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28254);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28255);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28256);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28257);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28258);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28259);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28260);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28261);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28262);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28263);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28264);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28265);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28266);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28267);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28268);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28269);
        objectArray[32] = Long.TYPE;
        8Q.p[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28270);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28271);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28272);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28273);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28274);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28275);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28276);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28277);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28278);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28279);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28280);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28281);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28282);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28283);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28284);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28285);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28286);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28287);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28288);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28289);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28290);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28291);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28292);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28293);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28294);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28295);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28296);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28297);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28298);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28299);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28300);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28301);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28302);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28303);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28304);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28305);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28306);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28307);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28308);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28309);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28310);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28311);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28312);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28313);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28314);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28315);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28316);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28317);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28318);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28319);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28320);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28321);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28322);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28323);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28324);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28325);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28326);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28327);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28328);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28329);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28330);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28331);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28332);
        Object[] objectArray2 = objectArray;
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28333);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 8Q.e(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                8Q.m[n] = clazz = Class.forName(p[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = 8Q.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 8Q.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 8Q.e(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = p[n];
            int n2 = string.indexOf(8);
            Class clazz = 8Q.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 8Q.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 8Q.c(clazz3, string2, clazz2)) != null) {
                    8Q.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 8Q.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        8Q.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28334))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 8Q.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46320), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28335)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 8Q.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 8Q.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 8Q.e(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = p[n];
                int n3 = string2.indexOf(8);
                clazz3 = 8Q.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 8Q.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 8Q.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        8Q.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28336))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 8Q.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46321), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 8Q.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        8Q.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28337))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 8Q.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8Q.class, 46322), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28338)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28339));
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
            if (c == 'f' || c == '\u00e7' || c == '\u00dc' || c == 'a') {
                field = 8Q.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'f' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e7' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 8Q.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00b5' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'W' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28340)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28341)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28342)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 8Q.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28343)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28344)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8Q.class, 28345)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(8Q.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(8Q.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(8Q.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

