/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.3T;
import dev.krypton.4U;
import dev.krypton.4X;
import dev.krypton.4j;
import dev.krypton.5u;
import dev.krypton.71;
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
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1299;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 60
extends 5u {
    private 4X 1;
    private 4j 9;
    private 4U 8;
    private final Map 6;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String NggLryEgfA = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 60(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33228))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33229));
        super(l2);
        this.6 = new HashMap();
    }

    @Override
    public native void 0(Object[] var1);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @3T
    public void 4(71 var1_1) {
        60 v1;
        0Z[] zArray;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        long l8;
        block27: {
            block28: {
                block26: {
                    long l9 = l8 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33230));
                    l7 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33231))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33232));
                    l6 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33233))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33234));
                    l5 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33235))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33236));
                    l4 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33237))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33238));
                    l3 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33239))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33240));
                    l2 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33241))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33242));
                    l = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33243))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33244));
                    zArray = 7G.1();
                    try {
                        try {
                            v1 = this;
                            if (zArray != null) break block26;
                            if (60.c("\u00fd", (Object)60.c("\u00fd", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33245)), (long)l8), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33246)), (long)l8) == null) return;
                        }
                        catch (2Q q) {
                            throw 60.a(q);
                        }
                        v1 = this;
                    }
                    catch (2Q q) {
                        throw 60.a(q);
                    }
                }
                try {
                    try {
                        if (zArray != null) break block27;
                        if (60.c("\u00fd", (Object)60.c("\u00fd", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33247)), (long)l8), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33248)), (long)l8) != null) break block28;
                        return;
                    }
                    catch (2Q q) {
                        throw 60.a(q);
                    }
                }
                catch (2Q q) {
                    throw 60.a(q);
                }
            }
            v1 = this;
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (60.c("\u00c6", (Object)60.c("\u00c6", (Object)60.c("\u00fd", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33249)), (long)l8), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33250)), (long)l8), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33251)), (long)l8) != false) {
                return;
            }
        }
        catch (2Q q) {
            throw 60.a(q);
        }
        CallSite callSite = 60.c("\u00fd", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33252)), (long)l8);
        CallSite callSite2 = 60.c("\u00c6", (Object)60.c("\u00c6", (Object)60.c("\u00fd", (Object)60.c("\u00fd", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33253)), (long)l8), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33254)), (long)l8), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33255)), (long)l8), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33256)), (long)l8);
        while (60.c("\u00c6", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33257)), (long)l8) != false) {
            block34: {
                CallSite callSite3;
                Object object;
                CallSite callSite4;
                CallSite callSite5;
                CallSite callSite6;
                CallSite callSite7;
                CallSite callSite8;
                class_1297 class_12972;
                block33: {
                    60 v11;
                    block31: {
                        class_1297 class_12973;
                        block29: {
                            class_12972 = (class_1297)60.c("\u00c6", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33258)), (long)l8);
                            try {
                                try {
                                    class_12973 = class_12972;
                                    if (zArray != null) break block29;
                                    if (class_12973 == 60.c("\u00fd", (Object)60.c("\u00fd", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33259)), (long)l8), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33260)), (long)l8)) {
                                        continue;
                                    }
                                }
                                catch (2Q q) {
                                    throw 60.a(q);
                                }
                            }
                            catch (2Q q) {
                                throw 60.a(q);
                            }
                            class_12973 = class_12972;
                        }
                        callSite8 = 60.c("\u00c6", (Object)class_12973, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33261)), (long)l8);
                        try {
                            try {
                                v11 = this;
                                if (zArray != null) break block31;
                                Object[] objectArray = new Object[2];
                                objectArray[1] = callSite8;
                                objectArray[0] = l6;
                                if (60.c("\u00c6", (Object)60.c("\u00fd", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33262)), (long)l8), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33263)), (long)l8) == false) {
                                    continue;
                                }
                            }
                            catch (2Q q) {
                                throw 60.a(q);
                            }
                        }
                        catch (2Q q) {
                            throw 60.a(q);
                        }
                        v11 = this;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l;
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l4;
                    objectArray2[1] = (int)60.c("\u00c6", (Object)60.c("\u00fd", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33264)), (long)l8), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33265)), (long)l8);
                    objectArray2[0] = callSite8;
                    CallSite callSite9 = 60.c("\u00c6", (Object)v11, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33266)), (long)l8);
                    callSite7 = 60.c("f", (double)((double)callSite), (double)60.c("\u00fd", (Object)class_12972, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33267)), (long)l8), (double)60.c("\u00c6", (Object)class_12972, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33268)), (long)l8), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33269)), (long)l8);
                    callSite6 = 60.c("f", (double)((double)callSite), (double)60.c("\u00fd", (Object)class_12972, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33270)), (long)l8), (double)60.c("\u00c6", (Object)class_12972, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33271)), (long)l8), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33272)), (long)l8);
                    callSite5 = 60.c("f", (double)((double)callSite), (double)60.c("\u00fd", (Object)class_12972, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33273)), (long)l8), (double)60.c("\u00c6", (Object)class_12972, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33274)), (long)l8), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33275)), (long)l8);
                    reference var41_25 = 60.c("\u00c6", (Object)class_12972, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33276)), (long)l8) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 60.class, 410));
                    try {
                        try {
                            callSite4 = 60.c("\u00fd", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33277)), (long)l8);
                            object = (float)callSite7 - var41_25;
                            callSite3 = callSite6;
                            if (zArray != null) break block33;
                            Object[] objectArray3 = new Object[11];
                            objectArray3[10] = l3;
                            objectArray3[9] = 0;
                            objectArray3[8] = 60.c("L", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33279)), (long)l8);
                            objectArray3[7] = callSite9;
                            objectArray3[6] = callSite9;
                            objectArray3[5] = (double)((float)callSite5 + var41_25);
                            objectArray3[4] = (double)((float)callSite6 + 60.c("\u00c6", (Object)class_12972, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33278)), (long)l8));
                            objectArray3[3] = (double)((float)callSite7 + var41_25);
                            objectArray3[2] = (double)((float)callSite5 - var41_25);
                            objectArray3[1] = (double)((float)callSite3);
                            objectArray3[0] = object;
                            60.c("\u00c6", (Object)callSite4, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33280)), (long)l8);
                            if (60.c("\u00c6", (Object)60.c("\u00fd", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33281)), (long)l8), (long)l5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33282)), (long)l8) == false) break block34;
                        }
                        catch (2Q q) {
                            throw 60.a(q);
                        }
                        callSite4 = 60.c("\u00fd", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33283)), (long)l8);
                        object = 60.c("\u00fd", (Object)60.c("L", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33284)), (long)l8), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33285)), (long)l8);
                        callSite3 = 60.c("\u00fd", (Object)60.c("L", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33286)), (long)l8), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33287)), (long)l8);
                    }
                    catch (2Q q) {
                        throw 60.a(q);
                    }
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l4;
                objectArray[1] = (int)60.a("e", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 60.class, 3720)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33291)) ^ l8));
                objectArray[0] = callSite8;
                CallSite callSite10 = 60.c("\u00c6", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33292)), (long)l8);
                CallSite callSite11 = callSite5;
                reference var21_15 = callSite6 + (double)(60.c("\u00c6", (Object)class_12972, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33290)), (long)l8) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 60.class, 411)));
                CallSite callSite12 = callSite7;
                CallSite callSite13 = 60.c("\u00fd", (Object)60.c("L", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33288)), (long)l8), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33289)), (long)l8);
                CallSite callSite14 = callSite3;
                Object[] objectArray4 = new Object[8];
                objectArray4[7] = callSite10;
                objectArray4[6] = (double)callSite11;
                objectArray4[5] = (double)var21_15;
                objectArray4[4] = (double)callSite12;
                objectArray4[3] = (double)callSite13;
                objectArray4[2] = (double)callSite14;
                objectArray4[1] = l7;
                objectArray4[0] = object;
                60.c("\u00c6", (Object)callSite4, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33293)), (long)l8);
            }
            if (zArray == null) continue;
        }
    }

    private 2l 0(Object[] objectArray) {
        int[] nArray;
        CallSite callSite;
        long l;
        class_1299 class_12992;
        long l2;
        int n;
        block5: {
            block6: {
                n = (Integer)objectArray[1];
                l2 = (Long)objectArray[2];
                class_12992 = (class_1299)objectArray[0];
                long l3 = l2 = b ^ l2;
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33294))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33295));
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33296))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33297));
                0Z[] zArray = 7G.1();
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = class_12992;
                objectArray2[0] = l4;
                CallSite callSite2 = 60.c("\u00c6", (Object)60.c("\u00fd", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33298)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33299)), (long)l2);
                try {
                    try {
                        callSite = callSite2;
                        if (zArray != null) break block5;
                        if (callSite == null) break block6;
                    }
                    catch (2Q q) {
                        throw 60.a(q);
                    }
                    return new 2l((int)60.c("\u00fd", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33300)), (long)l2), (int)60.c("\u00fd", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33301)), (long)l2), (int)60.c("\u00fd", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33302)), (long)l2), n, l);
                }
                catch (2Q q) {
                    throw 60.a(q);
                }
            }
            callSite = 60.c("\u00c6", (Object)60.c("\u00fd", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33303)), (long)l2), (Object)class_12992, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33304)), (long)l2);
        }
        if ((nArray = (int[])callSite) == null) {
            Random random = new Random((long)60.c("\u00c6", (Object)60.c("\u00c6", (Object)60.c("L", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33305)), (long)l2), (Object)class_12992, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33306)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33307)), (long)l2));
            nArray = new int[]{(int)(60.a("e", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 60.class, 3721)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33308)) ^ l2)) + 60.c("\u00c6", (Object)random, (int)60.a("e", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 60.class, 3722)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33309)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33310)), (long)l2)), (int)(60.a("e", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 60.class, 3723)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33311)) ^ l2)) + 60.c("\u00c6", (Object)random, (int)60.a("e", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 60.class, 3724)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33312)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33313)), (long)l2)), (int)(60.a("e", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 60.class, 3725)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33314)) ^ l2)) + 60.c("\u00c6", (Object)random, (int)60.a("e", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 60.class, 3726)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33315)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33316)), (long)l2))};
            60.c("\u00c6", (Object)60.c("\u00fd", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33317)), (long)l2), (Object)class_12992, (Object)nArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33318)), (long)l2);
        }
        return new 2l(nArray[0], nArray[1], nArray[2], n, l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(60.class, 35);
                60.b = dev.krypton.d.a(-2443843966361924798L, 8300746171326167809L, MethodHandles.lookup().lookupClass()).a(247658060020894L);
                60.i = new Object[91];
                60.j = new String[91];
                60.b();
                60.e = new HashMap<K, V>(13);
                var0 = 60.b ^ 132541805441318L;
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
                var8_3 = new long[9];
                var5_4 = 0;
                var6_5 = "#\u0088BL(\u00ff\u0001\u0080\u0014'p\u00df\u008dVH\u00a4-\u0080l\u0084\n\u00f4!\u00d9\u00cc0\u009e\u00b6\u001cbF\u00de\u00df\u0014#\u0088\u00c5T\u008c\u0083`3\u00e0\u001f\u00ca\u00e5&\u00de\u00e7\u00ea\u008a/K\u0000\u00d8B";
                var7_6 = "#\u0088BL(\u00ff\u0001\u0080\u0014'p\u00df\u008dVH\u00a4-\u0080l\u0084\n\u00f4!\u00d9\u00cc0\u009e\u00b6\u001cbF\u00de\u00df\u0014#\u0088\u00c5T\u008c\u0083`3\u00e0\u001f\u00ca\u00e5&\u00de\u00e7\u00ea\u008a/K\u0000\u00d8B".length();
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
lbl30:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = "#\u009f\u00e9\u007fGT\u0089\u00bf]\u0006\u0001\u0006J\u00a0E\u00aa";
                    var7_6 = "#\u009f\u00e9\u007fGT\u0089\u00bf]\u0006\u0001\u0006J\u00a0E\u00aa".length();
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
lbl43:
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
lbl56:
                // 1 sources

                ** continue;
            }
        }
        60.c = var8_3;
        60.d = new Integer[9];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33319))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 60.class, 3727));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19413)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19414)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19415), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 60.class, 3728))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 60.class, 3729))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 60.class, 3730))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 60.class, 3731));
            60.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 60.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19416)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19417)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19418)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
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
            case 0 -> 55;
            case 1 -> 29;
            case 2 -> 19;
            case 3 -> 38;
            case 4 -> 56;
            case 5 -> 17;
            case 6 -> 39;
            case 7 -> 4;
            case 8 -> 3;
            case 9 -> 42;
            case 10 -> 31;
            case 11 -> 30;
            case 12 -> 60;
            case 13 -> 7;
            case 14 -> 22;
            case 15 -> 41;
            case 16 -> 54;
            case 17 -> 20;
            case 18 -> 15;
            case 19 -> 44;
            case 20 -> 21;
            case 21 -> 49;
            case 22 -> 12;
            case 23 -> 36;
            case 24 -> 35;
            case 25 -> 8;
            case 26 -> 24;
            case 27 -> 34;
            case 28 -> 50;
            case 29 -> 53;
            case 30 -> 10;
            case 31 -> 47;
            case 32 -> 43;
            case 33 -> 32;
            case 34 -> 57;
            case 35 -> 51;
            case 36 -> 5;
            case 37 -> 23;
            case 38 -> 18;
            case 39 -> 13;
            case 40 -> 6;
            case 41 -> 46;
            case 42 -> 63;
            case 43 -> 33;
            case 44 -> 1;
            case 45 -> 45;
            case 46 -> 61;
            case 47 -> 14;
            case 48 -> 40;
            case 49 -> 16;
            case 50 -> 27;
            case 51 -> 52;
            case 52 -> 26;
            case 53 -> 37;
            case 54 -> 62;
            case 55 -> 2;
            case 56 -> 0;
            case 57 -> 28;
            case 58 -> 25;
            case 59 -> 48;
            case 60 -> 9;
            case 61 -> 58;
            case 62 -> 11;
            default -> 59;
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
        60.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19419);
        objectArray[1] = Integer.TYPE;
        60.j[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19420);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19421);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19422);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19423);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19424);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19425);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19426);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19427);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19428);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19429);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19430);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19431);
        objectArray[13] = Double.TYPE;
        60.j[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19432);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19433);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19434);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19435);
        objectArray[17] = Float.TYPE;
        60.j[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19436);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19437);
        objectArray[19] = Boolean.TYPE;
        60.j[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19438);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19439);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19440);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19441);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19442);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19443);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19444);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19445);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19446);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19447);
        objectArray[29] = Void.TYPE;
        60.j[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19448);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19449);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19450);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19451);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19452);
        objectArray[34] = Long.TYPE;
        60.j[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19453);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19454);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19455);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19456);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19457);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19458);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19459);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19460);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19461);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19462);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19463);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19464);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19465);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19466);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19467);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19468);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19469);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19470);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19471);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19472);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19473);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19474);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19475);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19476);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19477);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19478);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19479);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19480);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19481);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19482);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19483);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19484);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19485);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19486);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19487);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19488);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19489);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19490);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19491);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19492);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19493);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19494);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19495);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19496);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19497);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19498);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19499);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19500);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19501);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19502);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19503);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19504);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19505);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19506);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19507);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19508);
        Object[] objectArray2 = objectArray;
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19509);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 60.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                60.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 60.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 60.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 60.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 60.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 60.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 60.c(clazz3, string2, clazz2)) != null) {
                    60.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 60.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        60.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19510))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 60.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33320), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19511)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 60.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 60.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 60.e(l, l2);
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
                clazz3 = 60.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 60.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 60.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        60.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19512))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 60.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33321), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 60.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        60.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19513))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 60.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 60.class, 33322), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19514)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19515));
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
            if (c == '\u00fd' || c == '\u00e9' || c == 'L' || c == 'b') {
                field = 60.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e9' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 60.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'f' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19516)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19517)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19518)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 60.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19519)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19520)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 60.class, 19521)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(60.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(60.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

