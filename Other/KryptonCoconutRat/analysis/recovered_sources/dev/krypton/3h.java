/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0M;
import dev.krypton.0Z;
import dev.krypton.1k;
import dev.krypton.2l;
import dev.krypton.4c;
import dev.krypton.5s;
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
import net.minecraft.class_1799;
import net.minecraft.class_332;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 3h {
    public static final 3h 5;
    private static final int 9O;
    private static final int 9u;
    private static final int 9W;
    private static final int 9l;
    private final 1k[] 91;
    private final double[] 9s;
    private final 5s[] 7;
    private final 2l[] 90;
    private int 2;
    private int 9I;
    private int 9U;
    private int 6;
    private class_332 1;
    private double 9N;
    private boolean 9w;
    private boolean 8;
    private 0M 9h;
    private int 3;
    private double 98;
    private double 4;
    private double 95;
    private double 9Z;
    private static final int 0;
    private final double[] 9;
    private boolean 9D;
    private static 0Z[] 9S;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;
    private static transient /* synthetic */ String TIeQRKliUD = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 3h(long l) {
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15876))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15877));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15878))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15879));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15880))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15881));
        Object[] objectArray = new Object[1];
        objectArray[0] = l5;
        this.91 = 3h.c("A", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15882)), (long)l);
        this.9s = new double[3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1813)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15883)) ^ l))];
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        this.7 = 3h.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15884)), (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        this.90 = 3h.c("A", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15885)), (long)l);
        3h.c("Z", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1623)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15886)), (long)l);
        this.9 = new double[3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1814)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15887)) ^ l))];
    }

    public static void 9s(Object[] objectArray) {
        int n = (Integer)objectArray[5];
        class_332 class_3322 = (class_332)objectArray[0];
        class_1799 class_17992 = (class_1799)objectArray[1];
        long l = (Long)objectArray[4];
        int n2 = (Integer)objectArray[3];
        int n3 = (Integer)objectArray[2];
        long l2 = ((long)n2 << 48 | l << 16 >>> 16) ^ a;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15888))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15889));
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = true;
        objectArray2[5] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3h.class, 216));
        objectArray2[4] = n;
        objectArray2[3] = l3;
        objectArray2[2] = n3;
        objectArray2[1] = class_17992;
        objectArray2[0] = class_3322;
        3h.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15890)), (long)l2);
    }

    /*
     * Unable to fully structure code
     */
    public static void 2i(Object[] var0) {
        block12: {
            block13: {
                block11: {
                    block10: {
                        var2_1 = (Integer)var0[4];
                        var6_2 = ((Float)var0[5]).floatValue();
                        var1_3 = (class_332)var0[0];
                        var5_4 = (class_1799)var0[1];
                        var3_5 = (Long)var0[3];
                        var7_6 = (Integer)var0[2];
                        var8_7 = (Boolean)var0[6];
                        var9_8 = ((var3_5 = 3h.a ^ var3_5) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15891))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15892));
                        var11_9 = 3h.1();
                        try {
                            v0 = var5_4;
                            if (var11_9 != null) break block10;
                            if (v0 != null) {
                            }
                            ** GOTO lbl24
                        }
                        catch (IllegalStateException v1) {
                            throw 3h.a(v1);
                        }
                        v0 = var5_4;
                    }
                    try {
                        if (3h.c("\u00e4", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15893)), (long)var3_5) == false) break block11;
lbl24:
                        // 2 sources

                        return;
                    }
                    catch (IllegalStateException v2) {
                        throw 3h.a(v2);
                    }
                }
                var12_10 = 3h.c("\u00e4", (Object)var1_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15894)), (long)var3_5);
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15895)) < var3_5) ** GOTO lbl37
                try {
                    try {
                        if (var11_9 != null) break block12;
                        v3 = var12_10;
                        if (var3_5 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15896))) break block12;
                        3h.c("\u00e4", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15897)), (long)var3_5);
lbl37:
                        // 2 sources

                        if (!var8_7) break block13;
                    }
                    catch (IllegalStateException v4) {
                        throw 3h.a(v4);
                    }
                    v5 = new Object[1];
                    v5[0] = var9_8;
                    3h.c("\u00e4", (Object)var12_10, (float)((float)3h.c("A", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15898)), (long)var3_5) / (float)3h.c("\u00e4", (Object)3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15899)), (long)var3_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15900)), (long)var3_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15901)), (long)var3_5)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15902)), (long)var3_5);
                }
                catch (IllegalStateException v6) {
                    throw 3h.a(v6);
                }
            }
            v3 = 3h.c("\u00e4", (Object)var12_10, (float)var6_2, (float)var6_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15903)), (long)var3_5);
        }
        var13_11 = (int)((float)var7_6 / var6_2);
        var14_12 = (int)((float)var2_1 / var6_2);
        3h.c("\u00e4", (Object)var1_3, (Object)var5_4, (int)var13_11, (int)var14_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15904)), (long)var3_5);
        3h.c("\u00e4", (Object)var12_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15905)), (long)var3_5);
    }

    public static void 33(Object[] objectArray) {
        int n;
        long l;
        int n2;
        long l2;
        int n3;
        class_332 class_3322;
        float f;
        int n4;
        class_1799 class_17992;
        block6: {
            block7: {
                block5: {
                    class_1799 class_17993;
                    0Z[] zArray;
                    block4: {
                        class_17992 = (class_1799)objectArray[2];
                        n4 = (Integer)objectArray[5];
                        f = ((Float)objectArray[6]).floatValue();
                        class_3322 = (class_332)objectArray[0];
                        n3 = (Integer)objectArray[3];
                        l2 = (Long)objectArray[1];
                        n2 = (Integer)objectArray[4];
                        l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15906))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15907));
                        zArray = 3h.1();
                        try {
                            class_17993 = class_17992;
                            if (zArray != null) break block4;
                            if (class_17993 == null) break block5;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                        class_17993 = class_17992;
                    }
                    try {
                        n = 3h.c("\u00e4", (Object)class_17993, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15908)), (long)l2);
                        if (zArray != null) break block6;
                        if (n == false) break block7;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                }
                return;
            }
            n = (int)(( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3h.class, 217)) * f);
        }
        CallSite callSite = n;
        int n5 = (n4 - callSite) / 2;
        int n6 = (n4 - callSite) / 2;
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = true;
        objectArray2[5] = Float.valueOf(f);
        objectArray2[4] = n2 + n6;
        objectArray2[3] = l;
        objectArray2[2] = n3 + n5;
        objectArray2[1] = class_17992;
        objectArray2[0] = class_3322;
        3h.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15909)), (long)l2);
    }

    public void 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        class_332 class_3322 = (class_332)objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15910))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15911));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1624);
        objectArray2[1] = l2;
        objectArray2[0] = class_3322;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15912)), (long)l);
    }

    public void 1n(Object[] objectArray) {
        class_332 class_3322 = (class_332)objectArray[0];
        long l = (Long)objectArray[1];
        double d2 = (Double)objectArray[2];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15913))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15914));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = null;
        objectArray2[2] = d2;
        objectArray2[1] = l2;
        objectArray2[0] = class_3322;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15915)), (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void 6(Object[] objectArray) {
        double d2;
        long l;
        int n;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        long l8;
        block13: {
            double d3;
            block14: {
                0Z[] zArray;
                block12: {
                    CallSite callSite;
                    block10: {
                        block11: {
                            l8 = (Long)objectArray[1];
                            d3 = (Double)objectArray[2];
                            long l9 = l8 = a ^ l8;
                            l7 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15916))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15917));
                            l6 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15918))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15919));
                            l5 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15920))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15921));
                            l4 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15922))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15923));
                            l3 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15924))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15925));
                            long l10 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15926))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15927));
                            l2 = l10 >>> 32;
                            n = (int)(l10 << 32 >>> 32);
                            l = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15928))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15929));
                            zArray = 3h.1();
                            try {
                                try {
                                    callSite = 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15930)), (long)l8);
                                    if (zArray != null) break block10;
                                    if (callSite == false) break block11;
                                    throw new IllegalStateException((String)((Object)3h.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1815)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15931)) ^ l8))));
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw 3h.a(illegalStateException);
                                }
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw 3h.a(illegalStateException);
                            }
                        }
                        try {
                            d2 = d3;
                            if (l8 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15932)) || zArray != null) break block12;
                            callSite = 3h.c("A", (double)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15933)), (long)l8);
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                    }
                    if (callSite == false) throw new IllegalArgumentException((String)((Object)3h.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1816)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15934)) ^ l8))));
                    d2 = d3;
                }
                try {
                    try {
                        if (zArray != null) break block13;
                        if (!(d2 <= ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1625)))) break block14;
                        throw new IllegalArgumentException((String)((Object)3h.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1816)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15934)) ^ l8))));
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                }
                catch (IllegalStateException illegalStateException) {
                    throw 3h.a(illegalStateException);
                }
            }
            3h.c("Z", (Object)this, (class_332)((class_332)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15935)), (long)l8);
            3h.c("Z", (Object)this, (boolean)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1817)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15936)) ^ l8)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15937)), (long)l8);
            3h.c("Z", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1626)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15938)), (long)l8);
            3h.c("Z", (Object)this, (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1818)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15939)) ^ l8)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15940)), (long)l8);
            3h.c("Z", (Object)this, (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1819)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15941)) ^ l8)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15942)), (long)l8);
            3h.c("Z", (Object)this, (boolean)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1820)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15943)) ^ l8)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15944)), (long)l8);
            3h.c("Z", (Object)this, (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1821)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15945)) ^ l8)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15946)), (long)l8);
            3h.c("Z", (Object)this, (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1822)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15947)) ^ l8)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15948)), (long)l8);
            3h.c("Z", (Object)this, (boolean)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1823)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15949)) ^ l8)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15950)), (long)l8);
            3h.c("Z", (Object)this, (0M)((0M)objectArray[3]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15951)), (long)l8);
            d2 = d3;
        }
        double d4 = d2;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = d4;
        objectArray2[1] = n;
        objectArray2[0] = l2;
        3h.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15952)), (long)l8);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        3h.c("A", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15953)), (long)l8);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l5;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l3;
        objectArray5[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1627);
        3h.c("\u00e4", (Object)3h.c("\u00e4", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15954)), (long)l8), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15955)), (long)l8);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l7;
        objectArray6[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1628);
        3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15956)), (long)l8), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15957)), (long)l8);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l5;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l6;
        3h.c("\u00e4", (Object)3h.c("\u00e4", (Object)this, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15958)), (long)l8), (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15959)), (long)l8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l4;
        3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15960)), (long)l8), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15961)), (long)l8);
    }

    private 0M 4(Object[] objectArray) {
        CallSite callSite;
        block6: {
            3h h;
            long l;
            block4: {
                block5: {
                    l = (Long)objectArray[0];
                    long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15962))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15963));
                    0Z[] zArray = 3h.1();
                    try {
                        try {
                            h = this;
                            if (zArray != null) break block4;
                            if (3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15964)), (long)l) != null) break block5;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l2;
                        callSite = 3h.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15965)), (long)l);
                        break block6;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                }
                h = this;
            }
            callSite = 3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15966)), (long)l);
        }
        return callSite;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    public void 89(Object[] var1_1) {
        block32: {
            block26: {
                block27: {
                    block24: {
                        block25: {
                            block21: {
                                var2_2 = (Long)var1_1[0];
                                v0 = var2_2 = 3h.a ^ var2_2;
                                var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15967))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15968));
                                var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15969))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15970));
                                var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15971))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15972));
                                var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15973))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15974));
                                var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15975))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15976));
                                var14_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15977))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15978));
                                var16_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15979))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15980));
                                v1 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15981))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15982));
                                var18_10 = (int)(v1 >>> 32);
                                var19_11 = (int)(v1 << 32 >>> 48);
                                var20_12 = (int)(v1 << 48 >>> 48);
                                var21_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15983))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15984));
                                var23_14 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15985))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15986));
                                var25_15 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15987))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15988));
                                var27_16 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15989))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15990));
                                var29_17 = 3h.1();
                                v2 = this;
                                if (var29_17 != null) ** GOTO lbl39
                                try {
                                    block30: {
                                        if (3h.c("\u00a4", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15991)), (long)var2_2) != false) break block21;
                                        break block30;
                                        catch (IllegalStateException v3) {
                                            throw 3h.a(v3);
                                        }
                                    }
                                    throw new IllegalStateException((String)3h.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1824)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15992)) ^ var2_2)));
                                }
                                catch (IllegalStateException v4) {
                                    throw 3h.a(v4);
                                }
                            }
                            try {
                                block23: {
                                    block31: {
                                        block22: {
                                            while (true) {
                                                v2 = this;
lbl39:
                                                // 3 sources

                                                v5 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15993);
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15994)) <= var2_2) ** GOTO lbl45
                                                if (3h.c("\u00a4", (Object)v2, (long)v5, (long)var2_2) <= 0) break block22;
                                                v2 = this;
                                                v5 = var27_16;
lbl45:
                                                // 2 sources

                                                v6 = new Object[1];
                                                v6[0] = v5;
                                                3h.c("\u00e4", (Object)v2, (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15995)), (long)var2_2);
                                                if (var29_17 == null) {
                                                    continue;
                                                }
                                                break block23;
                                                catch (IllegalStateException v7) {
                                                    throw 3h.a(v7);
                                                }
                                                if (var29_17 == null) continue;
                                                break;
                                            }
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15996)) < var2_2) break block31;
                                            break block22;
                                            {
                                                catch (IllegalStateException v8) {
                                                    throw 3h.a(v8);
                                                }
                                            }
                                        }
                                        v9 = new Object[1];
                                        v9[0] = var25_15;
                                        3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15997)), (long)var2_2), (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15998)), (long)var2_2);
                                    }
                                    v10 = new Object[1];
                                    v10[0] = var14_8;
                                    3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 15999)), (long)var2_2), (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16000)), (long)var2_2);
                                }
                                block17: for (var30_18 = 0; var30_18 < 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16001)), (long)var2_2); ++var30_18) {
                                    try {
                                        v11 = this;
                                        v12 = var29_17;
                                        if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16002))) break block24;
                                        if (v12 != null) break block25;
                                        v13 = new Object[1];
                                        v13[0] = var16_9;
                                        3h.c("\u00e4", (Object)3h.c("\u00a4", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16003)), (long)var2_2)[var30_18], (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16004)), (long)var2_2);
                                        while (true) lbl-1000:
                                        // 2 sources

                                        {
                                            if (var29_17 == null) continue block17;
                                            break;
                                        }
                                    }
                                    catch (IllegalStateException v14) {
                                        throw 3h.a(v14);
                                    }
                                    {
                                        ** while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16005)) <= var2_2)
                                    }
lbl85:
                                    // 1 sources

                                    break;
                                }
                                v11 = this;
                            }
                            catch (Throwable var32_21) {
                                v15 = new Object[1];
                                v15[0] = var10_6;
                                var33_22 = 3h.c("\u00e4", (Object)this, (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16044)), (long)var2_2);
                                if (var29_17 == null) {
                                    block28: {
                                        block29: {
                                            try {
                                                v16 = var33_22;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16045)) < var2_2) break block28;
                                                v17 = new Object[1];
                                                v17[0] = var4_3;
                                                if (3h.c("\u00e4", (Object)v16, (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16046)), (long)var2_2) == false) break block29;
                                                v18 = new Object[1];
                                                v18[0] = var12_7;
                                                3h.c("\u00e4", (Object)var33_22, (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16047)), (long)var2_2);
                                            }
                                            catch (Throwable var34_23) {
                                                v19 = new Object[1];
                                                v19[0] = var8_5;
                                                3h.c("\u00e4", (Object)this, (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16065)), (long)var2_2);
                                                3h.c("Z", (Object)this, (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1837)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16066)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16067)), (long)var2_2);
                                                3h.c("Z", (Object)this, (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1838)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16068)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16069)), (long)var2_2);
                                                3h.c("Z", (Object)this, (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1839)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16070)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16071)), (long)var2_2);
                                                v20 = new Object[2];
                                                v20[1] = var6_4;
                                                v20[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1638);
                                                3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16072)), (long)var2_2), (Object)v20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16073)), (long)var2_2);
                                                v21 = new Object[2];
                                                v21[1] = var23_14;
                                                v21[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1639);
                                                3h.c("\u00e4", (Object)var33_22, (Object)v21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16074)), (long)var2_2);
                                                v22 = new Object[3];
                                                v22[2] = (int)((char)var20_12);
                                                v22[1] = var19_11;
                                                v22[0] = var18_10;
                                                3h.c("A", (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16075)), (long)var2_2);
                                                v23 = new Object[1];
                                                v23[0] = var21_13;
                                                3h.c("A", (Object)v23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16076)), (long)var2_2);
                                                3h.c("Z", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16077)), (long)var2_2);
                                                3h.c("Z", (Object)this, (boolean)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1840)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16078)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16079)), (long)var2_2);
                                                3h.c("Z", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16080)), (long)var2_2);
                                                3h.c("Z", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1640)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16081)), (long)var2_2);
                                                throw var34_23;
                                            }
                                        }
                                        v24 = new Object[1];
                                        v24[0] = var8_5;
                                        3h.c("\u00e4", (Object)this, (Object)v24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16048)), (long)var2_2);
                                        3h.c("Z", (Object)this, (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1833)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16049)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16050)), (long)var2_2);
                                        3h.c("Z", (Object)this, (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1834)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16051)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16052)), (long)var2_2);
                                        3h.c("Z", (Object)this, (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1835)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16053)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16054)), (long)var2_2);
                                        v25 = new Object[2];
                                        v25[1] = var6_4;
                                        v25[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1635);
                                        3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16055)), (long)var2_2), (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16056)), (long)var2_2);
                                        v16 = var33_22;
                                    }
                                    v26 = new Object[2];
                                    v26[1] = var23_14;
                                    v26[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1636);
                                    3h.c("\u00e4", (Object)v16, (Object)v26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16057)), (long)var2_2);
                                    v27 = new Object[3];
                                    v27[2] = (int)((char)var20_12);
                                    v27[1] = var19_11;
                                    v27[0] = var18_10;
                                    3h.c("A", (Object)v27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16058)), (long)var2_2);
                                    v28 = new Object[1];
                                    v28[0] = var21_13;
                                    3h.c("A", (Object)v28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16059)), (long)var2_2);
                                    3h.c("Z", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16060)), (long)var2_2);
                                    3h.c("Z", (Object)this, (boolean)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1836)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16061)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16062)), (long)var2_2);
                                    3h.c("Z", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16063)), (long)var2_2);
                                    3h.c("Z", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1637)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16064)), (long)var2_2);
                                }
                                throw var32_21;
                            }
                        }
                        v29 = new Object[1];
                        v12 = v29;
                        v29[0] = var10_6;
                    }
                    var30_19 = 3h.c("\u00e4", (Object)v11, (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16006)), (long)var2_2);
                    if (var29_17 != null) break block32;
                    try {
                        v30 = var30_19;
                        v31 = new Object[1];
                        v32 = v31;
                        v31[0] = var4_3;
                        v33 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16007);
                        v34 = var2_2;
                        if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16008))) break block26;
                        if (3h.c("\u00e4", (Object)v30, (Object)v32, (long)v33, (long)v34) == false) break block27;
                        v35 = new Object[1];
                        v35[0] = var12_7;
                        3h.c("\u00e4", (Object)var30_19, (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16009)), (long)var2_2);
                    }
                    catch (Throwable var31_20) {
                        v36 = new Object[1];
                        v36[0] = var8_5;
                        3h.c("\u00e4", (Object)this, (Object)v36, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16027)), (long)var2_2);
                        3h.c("Z", (Object)this, (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1829)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16028)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16029)), (long)var2_2);
                        3h.c("Z", (Object)this, (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1830)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16030)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16031)), (long)var2_2);
                        3h.c("Z", (Object)this, (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1831)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16032)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16033)), (long)var2_2);
                        v37 = new Object[2];
                        v37[1] = var6_4;
                        v37[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1632);
                        3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16034)), (long)var2_2), (Object)v37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16035)), (long)var2_2);
                        v38 = new Object[2];
                        v38[1] = var23_14;
                        v38[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1633);
                        3h.c("\u00e4", (Object)var30_19, (Object)v38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16036)), (long)var2_2);
                        v39 = new Object[3];
                        v39[2] = (int)((char)var20_12);
                        v39[1] = var19_11;
                        v39[0] = var18_10;
                        3h.c("A", (Object)v39, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16037)), (long)var2_2);
                        v40 = new Object[1];
                        v40[0] = var21_13;
                        3h.c("A", (Object)v40, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16038)), (long)var2_2);
                        3h.c("Z", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16039)), (long)var2_2);
                        3h.c("Z", (Object)this, (boolean)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1832)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16040)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16041)), (long)var2_2);
                        3h.c("Z", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16042)), (long)var2_2);
                        3h.c("Z", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1634)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16043)), (long)var2_2);
                        throw var31_20;
                    }
                }
                v41 = new Object[1];
                v41[0] = var8_5;
                3h.c("\u00e4", (Object)this, (Object)v41, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16010)), (long)var2_2);
                3h.c("Z", (Object)this, (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1825)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16011)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16012)), (long)var2_2);
                3h.c("Z", (Object)this, (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1826)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16013)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16014)), (long)var2_2);
                3h.c("Z", (Object)this, (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1827)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16015)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16016)), (long)var2_2);
                v42 = new Object[2];
                v42[1] = var6_4;
                v42[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1629);
                3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16017)), (long)var2_2), (Object)v42, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16018)), (long)var2_2);
                v30 = var30_19;
                v43 = new Object[2];
                v43[1] = var23_14;
                v32 = v43;
                v43[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1630);
                v33 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16019);
                v34 = var2_2;
            }
            3h.c("\u00e4", (Object)v30, (Object)v32, (long)v33, (long)v34);
            v44 = new Object[3];
            v44[2] = (int)((char)var20_12);
            v44[1] = var19_11;
            v44[0] = var18_10;
            3h.c("A", (Object)v44, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16020)), (long)var2_2);
            v45 = new Object[1];
            v45[0] = var21_13;
            3h.c("A", (Object)v45, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16021)), (long)var2_2);
            3h.c("Z", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16022)), (long)var2_2);
            3h.c("Z", (Object)this, (boolean)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1828)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16023)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16024)), (long)var2_2);
            3h.c("Z", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16025)), (long)var2_2);
            3h.c("Z", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1631)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16026)), (long)var2_2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    public void 0K(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        long l3;
        long l4;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        long l5;
        double d7;
        2l l6;
        block8: {
            3h h;
            block6: {
                block7: {
                    l6 = (2l)objectArray[6];
                    d7 = (Double)objectArray[7];
                    l5 = (Long)objectArray[5];
                    d6 = (Double)objectArray[1];
                    d5 = (Double)objectArray[2];
                    d4 = (Double)objectArray[4];
                    d3 = (Double)objectArray[0];
                    d2 = (Double)objectArray[3];
                    long l7 = l5 = a ^ l5;
                    l4 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16082))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16083));
                    long l8 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16084))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16085));
                    l3 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16086))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16087));
                    l2 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16088))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16089));
                    l = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16090))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16091));
                    0Z[] zArray = 3h.1();
                    h = this;
                    if (zArray != null) break block6;
                    try {
                        block9: {
                            if (3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16092)), (long)l5) != null) break block7;
                            break block9;
                            catch (IllegalStateException illegalStateException) {
                                throw 3h.a(illegalStateException);
                            }
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l8;
                        callSite = 3h.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16093)), (long)l5);
                        break block8;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                }
                h = this;
            }
            callSite = 3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16094)), (long)l5);
        }
        CallSite callSite2 = callSite;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16095)), (long)l5), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16096)), (long)l5);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l2;
        objectArray4[0] = callSite2;
        3h.c("\u00e4", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16097)), (long)l5);
        try {
            Object[] objectArray5 = new Object[8];
            objectArray5[7] = d7 * 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16098)), (long)l5);
            objectArray5[6] = l6;
            objectArray5[5] = d4;
            objectArray5[4] = d2;
            objectArray5[3] = d5;
            objectArray5[2] = l;
            objectArray5[1] = d6;
            objectArray5[0] = d3;
            3h.c("A", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16099)), (long)l5);
        }
        catch (Throwable throwable) {
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l4;
            3h.c("\u00e4", (Object)callSite2, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16101)), (long)l5);
            throw throwable;
        }
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l4;
        3h.c("\u00e4", (Object)callSite2, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16100)), (long)l5);
    }

    public void 1(Object[] objectArray) {
        long l;
        2l l2;
        long l3;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        block9: {
            Object[] objectArray2;
            3h h;
            long l4;
            long l5;
            block10: {
                long l6;
                block11: {
                    0Z[] zArray;
                    long l7;
                    block8: {
                        d6 = (Double)objectArray[2];
                        d5 = (Double)objectArray[5];
                        d4 = (Double)objectArray[3];
                        d3 = (Double)objectArray[0];
                        d2 = (Double)objectArray[1];
                        l3 = (Long)objectArray[4];
                        l2 = (2l)objectArray[6];
                        long l8 = l3 = a ^ l3;
                        l5 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16102))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16103));
                        l6 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16104))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16105));
                        l7 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16106))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16107));
                        l = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16108))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16109));
                        l4 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16110))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16111));
                        zArray = 3h.1();
                        try {
                            try {
                                h = this;
                                if (zArray != null) break block8;
                                if (3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16112)), (long)l3) <= 0) break block9;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw 3h.a(illegalStateException);
                            }
                            h = this;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                    }
                    try {
                        try {
                            objectArray2 = zArray;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16113)) < l3) break block10;
                            if (objectArray2 != null) break block11;
                            Object[] objectArray3 = new Object[5];
                            objectArray3[4] = d4 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1644));
                            objectArray3[3] = d6 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1643));
                            objectArray3[2] = l7;
                            objectArray3[1] = d2 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1642));
                            objectArray3[0] = d3 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1641));
                            if (3h.c("\u00e4", (Object)h, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16114)), (long)l3) == false) break block9;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                        h = this;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                }
                Object[] objectArray4 = new Object[1];
                objectArray2 = objectArray4;
                objectArray4[0] = l6;
            }
            CallSite callSite = 3h.c("\u00e4", (Object)h, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16115)), (long)l3);
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l4;
            objectArray5[0] = callSite;
            3h.c("\u00e4", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16116)), (long)l3);
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l5;
            3h.c("\u00e4", (Object)callSite, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16117)), (long)l3);
        }
        Object[] objectArray7 = new Object[8];
        objectArray7[7] = (double)3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16118)), (long)l3);
        objectArray7[6] = l2;
        objectArray7[5] = d5;
        objectArray7[4] = d4;
        objectArray7[3] = d6;
        objectArray7[2] = d2;
        objectArray7[1] = d3;
        objectArray7[0] = l;
        3h.c("A", (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16119)), (long)l3);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    public void 3X(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        boolean bl;
        double d2;
        double d3;
        double d4;
        2l l6;
        double d5;
        double d6;
        block8: {
            3h h;
            block6: {
                block7: {
                    d6 = (Double)objectArray[5];
                    d5 = (Double)objectArray[2];
                    l6 = (2l)objectArray[6];
                    d4 = (Double)objectArray[1];
                    d3 = (Double)objectArray[3];
                    d2 = (Double)objectArray[4];
                    bl = (Boolean)objectArray[7];
                    l5 = (Long)objectArray[0];
                    long l7 = l5 = a ^ l5;
                    l4 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16120))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16121));
                    long l8 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16122))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16123));
                    l3 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16124))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16125));
                    l2 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16126))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16127));
                    l = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16128))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16129));
                    0Z[] zArray = 3h.1();
                    h = this;
                    if (zArray != null) break block6;
                    try {
                        block9: {
                            if (3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16130)), (long)l5) != null) break block7;
                            break block9;
                            catch (IllegalStateException illegalStateException) {
                                throw 3h.a(illegalStateException);
                            }
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l8;
                        callSite = 3h.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16131)), (long)l5);
                        break block8;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                }
                h = this;
            }
            callSite = 3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16132)), (long)l5);
        }
        CallSite callSite2 = callSite;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l2;
        3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16133)), (long)l5), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16134)), (long)l5);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = callSite2;
        3h.c("\u00e4", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16135)), (long)l5);
        try {
            Object[] objectArray5 = new Object[10];
            objectArray5[9] = (double)3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16136)), (long)l5);
            objectArray5[8] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1645);
            objectArray5[7] = bl;
            objectArray5[6] = l3;
            objectArray5[5] = l6;
            objectArray5[4] = d6;
            objectArray5[3] = d2;
            objectArray5[2] = d3;
            objectArray5[1] = d5;
            objectArray5[0] = d4;
            3h.c("A", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16137)), (long)l5);
        }
        catch (Throwable throwable) {
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l4;
            3h.c("\u00e4", (Object)callSite2, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16139)), (long)l5);
            throw throwable;
        }
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l4;
        3h.c("\u00e4", (Object)callSite2, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16138)), (long)l5);
    }

    public void 3K(Object[] objectArray) {
        double d2 = (Double)objectArray[3];
        double d3 = (Double)objectArray[5];
        long l = (Long)objectArray[4];
        double d4 = (Double)objectArray[1];
        2l l2 = (2l)objectArray[0];
        double d5 = (Double)objectArray[6];
        double d6 = (Double)objectArray[2];
        long l3 = l = a ^ l;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16140))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16141));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16142))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16143));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d3;
        objectArray2[3] = d2;
        objectArray2[2] = d6;
        objectArray2[1] = d4;
        objectArray2[0] = l4;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16144)), (long)l);
        Object[] objectArray3 = new Object[10];
        objectArray3[9] = (double)3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16145)), (long)l);
        objectArray3[8] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1646);
        objectArray3[7] = false;
        objectArray3[6] = l5;
        objectArray3[5] = l2;
        objectArray3[4] = d5;
        objectArray3[3] = d3;
        objectArray3[2] = d2;
        objectArray3[1] = d6;
        objectArray3[0] = d4;
        3h.c("A", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16146)), (long)l);
    }

    public void 4o(Object[] objectArray) {
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[7];
        double d4 = (Double)objectArray[1];
        double d5 = (Double)objectArray[5];
        double d6 = (Double)objectArray[9];
        2l l = (2l)objectArray[0];
        long l2 = (Long)objectArray[6];
        double d7 = (Double)objectArray[8];
        double d8 = (Double)objectArray[3];
        double d9 = (Double)objectArray[4];
        long l3 = l2 = a ^ l2;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16147))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16148));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16149))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16150));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d9;
        objectArray2[3] = d8;
        objectArray2[2] = d2;
        objectArray2[1] = d4;
        objectArray2[0] = l4;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16151)), (long)l2);
        Object[] objectArray3 = new Object[13];
        objectArray3[12] = (double)3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16152)), (long)l2);
        objectArray3[11] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1647);
        objectArray3[10] = false;
        objectArray3[9] = l;
        objectArray3[8] = d6;
        objectArray3[7] = d7;
        objectArray3[6] = d3;
        objectArray3[5] = d5;
        objectArray3[4] = d9;
        objectArray3[3] = d8;
        objectArray3[2] = l5;
        objectArray3[1] = d2;
        objectArray3[0] = d4;
        3h.c("A", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16153)), (long)l2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void 52(Object[] var1_1) {
        block19: {
            block20: {
                block21: {
                    block18: {
                        block17: {
                            block15: {
                                block16: {
                                    var16_2 = (Double)var1_1[9];
                                    var2_3 = (Double)var1_1[2];
                                    var8_4 = (Double)var1_1[5];
                                    var18_5 = (Double)var1_1[10];
                                    var20_6 = (2l)var1_1[0];
                                    var14_7 = (Double)var1_1[8];
                                    var12_8 = (Double)var1_1[7];
                                    var10_9 = (Double)var1_1[6];
                                    var4_10 = (Long)var1_1[3];
                                    var21_11 = (2l)var1_1[1];
                                    var6_12 = (Double)var1_1[4];
                                    v0 = var4_10 = 3h.a ^ var4_10;
                                    var22_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16154))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16155));
                                    var24_14 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16156))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16157));
                                    var26_15 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16158))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16159));
                                    var28_16 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16160))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16161));
                                    var30_17 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16162))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16163));
                                    var32_18 = 3h.1();
                                    try {
                                        try {
                                            v1 = new Object[1];
                                            v1[0] = var26_15;
                                            v2 /* !! */  = 3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16164)), (long)var4_10), (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16165)), (long)var4_10);
                                            if (var32_18 != null) break block15;
                                            if (v2 /* !! */  != false) break block16;
                                        }
                                        catch (IllegalStateException v3) {
                                            throw 3h.a(v3);
                                        }
                                        v4 = new Object[10];
                                        v4[9] = var18_5;
                                        v4[8] = var16_2;
                                        v4[7] = var14_7;
                                        v4[6] = var30_17;
                                        v4[5] = var12_8;
                                        v4[4] = var10_9;
                                        v4[3] = var8_4;
                                        v4[2] = var6_12;
                                        v4[1] = var2_3;
                                        v4[0] = var20_6;
                                        3h.c("\u00e4", (Object)this, (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16166)), (long)var4_10);
                                        return;
                                    }
                                    catch (IllegalStateException v5) {
                                        throw 3h.a(v5);
                                    }
                                }
                                try {
                                    v6 = var8_4;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16167)) <= var4_10 || var32_18 != null) break block17;
                                    cfr_temp_0 = v6 - var2_3;
                                    v2 /* !! */  = (CallSite)(cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1));
                                }
                                catch (IllegalStateException v7) {
                                    throw 3h.a(v7);
                                }
                            }
                            if (v2 /* !! */  <= 0) ** GOTO lbl94
                            v6 = var10_9;
                        }
                        try {
                            try {
                                v8 = var32_18;
                                if (var4_10 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16168))) ** GOTO lbl87
                                if (v8 != null) break block18;
                                if (!(v6 <= var6_12)) {
                                }
                                ** GOTO lbl94
                            }
                            catch (IllegalStateException v9) {
                                throw 3h.a(v9);
                            }
                            v6 = (double)3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16169)), (long)var4_10);
                        }
                        catch (IllegalStateException v10) {
                            throw 3h.a(v10);
                        }
                    }
                    try {
                        try {
                            v8 = var32_18;
lbl87:
                            // 2 sources

                            if (v8 != null) break block19;
                            v11 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1648);
                            if (var4_10 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16170))) break block20;
                            if (!(v6 <= v11)) break block21;
                        }
                        catch (IllegalStateException v12) {
                            throw 3h.a(v12);
                        }
lbl94:
                        // 3 sources

                        return;
                    }
                    catch (IllegalStateException v13) {
                        throw 3h.a(v13);
                    }
                }
                v14 = 3h.c("A", (double)(var8_4 - var2_3), (double)(var10_9 - var6_12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16171)), (long)var4_10);
                v11 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1649);
            }
            v6 = v14 / v11;
        }
        var33_19 = v6;
        v15 = new Object[5];
        v15[4] = var10_9;
        v15[3] = var8_4;
        v15[2] = var6_12;
        v15[1] = var2_3;
        v15[0] = var22_13;
        3h.c("\u00e4", (Object)this, (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16172)), (long)var4_10);
        v16 = new Object[1];
        v16[0] = var28_16;
        v17 = new Object[13];
        v17[12] = Float.valueOf((float)3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16178)), (long)var4_10));
        v17[11] = var21_11;
        v17[10] = var20_6;
        v17[9] = ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1650)) / 3h.c("A", (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16177)), (long)var4_10);
        v17[8] = (double)3h.c("A", (double)var18_5, (double)var33_19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16176)), (long)var4_10);
        v17[7] = (double)3h.c("A", (double)var16_2, (double)var33_19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16175)), (long)var4_10);
        v17[6] = (double)3h.c("A", (double)var14_7, (double)var33_19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16174)), (long)var4_10);
        v17[5] = (double)3h.c("A", (double)var12_8, (double)var33_19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16173)), (long)var4_10);
        v17[4] = var10_9;
        v17[3] = var8_4;
        v17[2] = var24_14;
        v17[1] = var6_12;
        v17[0] = var2_3;
        3h.c("A", (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16179)), (long)var4_10);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void 4G(Object[] objectArray) {
        double d2;
        long l;
        long l2;
        long l3;
        double d3;
        double d4;
        double d5;
        long l4;
        double d6;
        2l l5;
        double d7;
        block26: {
            double d8;
            double d9;
            block25: {
                0Z[] zArray;
                block24: {
                    double d10;
                    block23: {
                        Object object;
                        block21: {
                            block22: {
                                d7 = (Double)objectArray[7];
                                l5 = (2l)objectArray[0];
                                d6 = (Double)objectArray[1];
                                l4 = (Long)objectArray[3];
                                d9 = (Double)objectArray[6];
                                d5 = (Double)objectArray[4];
                                d4 = (Double)objectArray[2];
                                d3 = (Double)objectArray[5];
                                long l6 = l4 = a ^ l4;
                                l3 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16180))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16181));
                                long l7 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16182))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16183));
                                long l8 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16184))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16185));
                                l2 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16186))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16187));
                                l = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16188))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16189));
                                zArray = 3h.1();
                                try {
                                    try {
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l8;
                                        object = 3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16190)), (long)l4), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16191)), (long)l4);
                                        if (zArray != null) break block21;
                                        if (object != false) break block22;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        throw 3h.a(illegalStateException);
                                    }
                                    Object[] objectArray3 = new Object[11];
                                    objectArray3[10] = l7;
                                    objectArray3[9] = d7;
                                    objectArray3[8] = d9;
                                    objectArray3[7] = d9;
                                    objectArray3[6] = d9;
                                    objectArray3[5] = d9;
                                    objectArray3[4] = d3;
                                    objectArray3[3] = d5;
                                    objectArray3[2] = d4;
                                    objectArray3[1] = d6;
                                    objectArray3[0] = l5;
                                    3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16192)), (long)l4);
                                    return;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw 3h.a(illegalStateException);
                                }
                            }
                            try {
                                double d10 = d5;
                                d10 = d6;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16193)) < l4 || zArray != null) break block23;
                                double d11 = d2 - d10;
                                object = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw 3h.a(illegalStateException);
                            }
                        }
                        try {
                            try {
                                if (object <= 0) return;
                                d2 = d3;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16194)) < l4 || zArray != null) break block24;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw 3h.a(illegalStateException);
                            }
                            d10 = d4;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                    }
                    try {
                        if (d2 <= d10) return;
                        d2 = d7;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                }
                try {
                    try {
                        try {
                            d8 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1651);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16195)) < l4 || zArray != null) break block25;
                            if (d2 <= d8) return;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                        d2 = (double)3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16196)), (long)l4);
                        if (zArray != null) break block26;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                    d8 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1652);
                }
                catch (IllegalStateException illegalStateException) {
                    throw 3h.a(illegalStateException);
                }
            }
            try {
                if (d2 <= d8) {
                    return;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw 3h.a(illegalStateException);
            }
            d2 = (double)3h.c("A", (double)d9, (double)(3h.c("A", (double)(d5 - d6), (double)(d3 - d4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16197)), (long)l4) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1653))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16198)), (long)l4);
        }
        Object object = d2;
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = d3;
        objectArray4[3] = d5;
        objectArray4[2] = d4;
        objectArray4[1] = d6;
        objectArray4[0] = l3;
        3h.c("\u00e4", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16199)), (long)l4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l;
        Object[] objectArray6 = new Object[13];
        objectArray6[12] = d7;
        objectArray6[11] = Float.valueOf((float)3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16201)), (long)l4));
        objectArray6[10] = l5;
        objectArray6[9] = ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1654)) / 3h.c("A", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16200)), (long)l4);
        objectArray6[8] = object;
        objectArray6[7] = object;
        objectArray6[6] = object;
        objectArray6[5] = l2;
        objectArray6[4] = object;
        objectArray6[3] = d3;
        objectArray6[2] = d5;
        objectArray6[1] = d4;
        objectArray6[0] = d6;
        3h.c("A", (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16202)), (long)l4);
    }

    /*
     * Unable to fully structure code
     */
    private void 9H(Object[] var1_1) {
        block16: {
            block12: {
                block15: {
                    block13: {
                        block14: {
                            var10_2 = (Double)var1_1[4];
                            var8_3 = (Double)var1_1[3];
                            var6_4 = (Double)var1_1[2];
                            var2_5 = (Long)var1_1[0];
                            var4_6 = (Double)var1_1[1];
                            v0 = var2_5 = 3h.a ^ var2_5;
                            var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16203))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16204));
                            var14_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16205))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16206));
                            var16_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16207))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16208));
                            var18_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16209))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16210));
                            var20_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16211))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16212));
                            var22_12 = 3h.1();
                            if (3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16213)), (long)var2_5) <= 0) break block16;
                            v1 = new Object[1];
                            v1[0] = var18_10;
                            var23_13 = ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1655)) / 3h.c("A", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16214)), (long)var2_5);
                            try {
                                try {
                                    try {
                                        try {
                                            v2 = this;
                                            v3 = var22_12;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16215)) > var2_5) {
                                                if (v3 != null) break block12;
                                                v4 = new Object[5];
                                                v4[4] = var10_2 + var23_13;
                                                v4[3] = var8_3 + var23_13;
                                                v4[2] = var16_9;
                                                v4[1] = var6_4 - var23_13;
                                                v3 = v4;
                                                v4[0] = var4_6 - var23_13;
                                            }
                                            if (3h.c("\u00e4", (Object)v2, (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16216)), (long)var2_5) != false) {
                                            }
                                            ** GOTO lbl79
                                        }
                                        catch (IllegalStateException v5) {
                                            throw 3h.a(v5);
                                        }
                                        v6 = this;
                                        if (var22_12 != null) break block13;
                                    }
                                    catch (IllegalStateException v7) {
                                        throw 3h.a(v7);
                                    }
                                    if (3h.c("\u00a4", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16217)), (long)var2_5) != null) break block14;
                                }
                                catch (IllegalStateException v8) {
                                    throw 3h.a(v8);
                                }
                                v9 = new Object[1];
                                v9[0] = var14_8;
                                v10 = 3h.c("A", (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16218)), (long)var2_5);
                                break block15;
                            }
                            catch (IllegalStateException v11) {
                                throw 3h.a(v11);
                            }
                        }
                        v6 = this;
                    }
                    v10 = 3h.c("\u00a4", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16219)), (long)var2_5);
                }
                var25_14 = v10;
                try {
                    v12 = new Object[2];
                    v12[1] = var20_11;
                    v12[0] = var25_14;
                    3h.c("\u00e4", (Object)this, (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16220)), (long)var2_5);
                    v13 = new Object[1];
                    v13[0] = var12_7;
                    3h.c("\u00e4", (Object)var25_14, (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16221)), (long)var2_5);
                    if (var22_12 == null) break block16;
lbl79:
                    // 2 sources

                    v2 = this;
                }
                catch (IllegalStateException v14) {
                    throw 3h.a(v14);
                }
            }
            3h.c("Z", (Object)v2, (boolean)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1841)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16222)) ^ var2_5)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16223)), (long)var2_5);
        }
    }

    private void 4c(Object[] objectArray) {
        long l = (Long)objectArray[1];
        0M m = (0M)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16224))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16225));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16226))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16227));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16228)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16229)), (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        3h.c("\u00e4", (Object)m, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16230)), (long)l);
        3h.c("Z", (Object)this, (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1842)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16231)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16232)), (long)l);
        3h.c("Z", (Object)this, (boolean)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1843)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16233)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16234)), (long)l);
    }

    private void 9Q(Object[] objectArray) {
        CallSite callSite;
        double d2;
        double d3;
        long l;
        block29: {
            block30: {
                3h h;
                0Z[] zArray;
                double d4;
                block27: {
                    block28: {
                        double d5;
                        block26: {
                            Object object;
                            double d6;
                            block24: {
                                block25: {
                                    3h h2;
                                    block22: {
                                        block23: {
                                            d5 = (Double)objectArray[1];
                                            l = (Long)objectArray[4];
                                            d3 = (Double)objectArray[3];
                                            d4 = (Double)objectArray[2];
                                            d6 = (Double)objectArray[0];
                                            l = a ^ l;
                                            zArray = 3h.1();
                                            try {
                                                h2 = this;
                                                if (zArray != null) break block22;
                                                if (3h.c("\u00a4", (Object)h2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16235)), (long)l) >= 3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1844)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16236)) ^ l))) break block23;
                                            }
                                            catch (IllegalStateException illegalStateException) {
                                                throw 3h.a(illegalStateException);
                                            }
                                            reference var13_8 = 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16237)), (long)l) * 4;
                                            3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16238)), (long)l)[var13_8] = (CallSite)d6;
                                            3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16239)), (long)l)[var13_8 + true] = (CallSite)d5;
                                            3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16240)), (long)l)[var13_8 + 2] = (CallSite)d4;
                                            3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16241)), (long)l)[var13_8 + 3] = (CallSite)d3;
                                        }
                                        h2 = this;
                                    }
                                    try {
                                        try {
                                            CallSite callSite2 = 3h.c("\u00a4", (Object)h2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16242)), (long)l);
                                            object = callSite2;
                                            3h.c("Z", (Object)h2, (int)(callSite2 + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16243)), (long)l);
                                            if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16244)) || zArray != null) break block24;
                                            if (object != false) break block25;
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            throw 3h.a(illegalStateException);
                                        }
                                        3h.c("Z", (Object)this, (double)d6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16245)), (long)l);
                                        3h.c("Z", (Object)this, (double)d5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16246)), (long)l);
                                        3h.c("Z", (Object)this, (double)d4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16247)), (long)l);
                                        3h.c("Z", (Object)this, (double)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16248)), (long)l);
                                        return;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        throw 3h.a(illegalStateException);
                                    }
                                }
                                try {
                                    d2 = d6;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16249)) <= l || zArray != null) break block26;
                                    double d7 = d2 - 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16250)), (long)l);
                                    object = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw 3h.a(illegalStateException);
                                }
                            }
                            try {
                                if (object < 0) {
                                    3h.c("Z", (Object)this, (double)d6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16251)), (long)l);
                                }
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw 3h.a(illegalStateException);
                            }
                            d2 = d5;
                        }
                        try {
                            try {
                                h = this;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16252)) <= l || zArray != null) break block27;
                                if (!(d2 < 3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16253)), (long)l))) break block28;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw 3h.a(illegalStateException);
                            }
                            3h.c("Z", (Object)this, (double)d5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16254)), (long)l);
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                    }
                    d2 = d4;
                    h = this;
                }
                try {
                    try {
                        callSite = 3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16255)), (long)l);
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16256)) <= l || zArray != null) break block29;
                        if (!(d2 > callSite)) break block30;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                    3h.c("Z", (Object)this, (double)d4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16257)), (long)l);
                }
                catch (IllegalStateException illegalStateException) {
                    throw 3h.a(illegalStateException);
                }
            }
            d2 = d3;
            callSite = 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16258)), (long)l);
        }
        try {
            if (d2 > callSite) {
                3h.c("Z", (Object)this, (double)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16259)), (long)l);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw 3h.a(illegalStateException);
        }
    }

    /*
     * Unable to fully structure code
     */
    private boolean 9(Object[] var1_1) {
        block53: {
            block50: {
                block51: {
                    block48: {
                        block49: {
                            block46: {
                                block47: {
                                    block44: {
                                        block45: {
                                            block42: {
                                                block43: {
                                                    var6_2 = (Long)var1_1[2];
                                                    var4_3 = (Double)var1_1[1];
                                                    var2_4 = (Double)var1_1[0];
                                                    var10_5 = (Double)var1_1[4];
                                                    var8_6 = (Double)var1_1[3];
                                                    var6_2 = 3h.a ^ var6_2;
                                                    var12_7 = 3h.1();
                                                    try {
                                                        v0 = var8_6;
                                                        if (var12_7 != null) break block42;
                                                        if (!(v0 < var2_4)) break block43;
                                                    }
                                                    catch (IllegalStateException v1) {
                                                        throw 3h.a(v1);
                                                    }
                                                    var13_8 = var2_4;
                                                    var2_4 = var8_6;
                                                    var8_6 = var13_8;
                                                }
                                                v0 = var10_5;
                                            }
                                            try {
                                                cfr_temp_0 = v0 - var4_3;
                                                v2 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                if (var6_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16260)) || var12_7 != null) break block44;
                                                if (v2 >= 0) break block45;
                                            }
                                            catch (IllegalStateException v3) {
                                                throw 3h.a(v3);
                                            }
                                            var13_8 = var4_3;
                                            var4_3 = var10_5;
                                            var10_5 = var13_8;
                                        }
                                        v2 = (double)3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16261)), (long)var6_2);
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (var12_7 != null) break block46;
                                                                        if (v2 == false) break block47;
                                                                    }
                                                                    catch (IllegalStateException v4) {
                                                                        throw 3h.a(v4);
                                                                    }
                                                                    cfr_temp_1 = var8_6 - 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16262)), (long)var6_2);
                                                                    v2 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                                                    if (var12_7 != null) break block46;
                                                                }
                                                                catch (IllegalStateException v5) {
                                                                    throw 3h.a(v5);
                                                                }
                                                                if (v2 < 0) break block47;
                                                            }
                                                            catch (IllegalStateException v6) {
                                                                throw 3h.a(v6);
                                                            }
                                                            cfr_temp_2 = var2_4 - 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16263)), (long)var6_2);
                                                            v2 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                            if (var12_7 != null) break block46;
                                                        }
                                                        catch (IllegalStateException v7) {
                                                            throw 3h.a(v7);
                                                        }
                                                        if (v2 > 0) break block47;
                                                    }
                                                    catch (IllegalStateException v8) {
                                                        throw 3h.a(v8);
                                                    }
                                                    cfr_temp_3 = var10_5 - 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16264)), (long)var6_2);
                                                    v2 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                                    if (var12_7 != null) break block46;
                                                }
                                                catch (IllegalStateException v9) {
                                                    throw 3h.a(v9);
                                                }
                                                if (v2 < 0) break block47;
                                            }
                                            catch (IllegalStateException v10) {
                                                throw 3h.a(v10);
                                            }
                                            cfr_temp_4 = var4_3 - 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16265)), (long)var6_2);
                                            v11 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16266)) <= var6_2 || var12_7 != null) break block48;
                                        }
                                        catch (IllegalStateException v12) {
                                            throw 3h.a(v12);
                                        }
                                        if (v11 <= 0) break block49;
                                    }
                                    catch (IllegalStateException v13) {
                                        throw 3h.a(v13);
                                    }
                                }
                                v2 = (double)false;
                            }
                            return (boolean)v2;
                        }
                        v11 = (double)3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16267)), (long)var6_2);
                    }
                    try {
                        try {
                            if (var12_7 != null) break block50;
                            if (v11 <= 3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1845)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16268)) ^ var6_2))) break block51;
                        }
                        catch (IllegalStateException v14) {
                            throw 3h.a(v14);
                        }
                        return true;
                    }
                    catch (IllegalStateException v15) {
                        throw 3h.a(v15);
                    }
                }
                v11 = var13_9 = (double)false;
            }
            while (var13_9 < 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16269)), (long)var6_2) * 4) {
                block54: {
                    block57: {
                        block56: {
                            block55: {
                                block52: {
                                    try {
                                        try {
                                            v16 = var8_6;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16270)) < var6_2 || var12_7 != null) break block52;
                                            cfr_temp_5 = v16 - 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16271)), (long)var6_2)[var13_9];
                                            v17 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                                            if (var12_7 != null) break block53;
                                        }
                                        catch (IllegalStateException v18) {
                                            throw 3h.a(v18);
                                        }
                                        if (v17 < 0) break block54;
                                    }
                                    catch (IllegalStateException v19) {
                                        throw 3h.a(v19);
                                    }
                                    v16 = var2_4;
                                }
                                try {
                                    try {
                                        try {
                                            v20 = 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16272)), (long)var6_2)[var13_9 + 2];
                                            if (var6_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16273)) || var12_7 != null) break block55;
                                            if (v16 > v20) break block54;
                                        }
                                        catch (IllegalStateException v21) {
                                            throw 3h.a(v21);
                                        }
                                        v16 = var10_5;
                                        v22 = 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16274)), (long)var6_2);
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16275)) < var6_2 || var12_7 != null) break block56;
                                    }
                                    catch (IllegalStateException v23) {
                                        throw 3h.a(v23);
                                    }
                                    v20 = v22[var13_9 + true];
                                }
                                catch (IllegalStateException v24) {
                                    throw 3h.a(v24);
                                }
                            }
                            try {
                                if (v16 < v20) break block54;
                                v16 = var4_3;
                                v22 = 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16276)), (long)var6_2);
                            }
                            catch (IllegalStateException v25) {
                                throw 3h.a(v25);
                            }
                        }
                        try {
                            cfr_temp_6 = v16 - v22[var13_9 + 3];
                            v26 = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 > 0.0 ? 1 : -1);
                            if (var12_7 != null) break block57;
                            if (v26 > 0) break block54;
                        }
                        catch (IllegalStateException v27) {
                            throw 3h.a(v27);
                        }
                        v26 = (double)true;
                    }
                    return (boolean)v26;
                }
                var13_9 += 4;
lbl168:
                // 2 sources

                ** while (var12_7 != null)
lbl169:
                // 1 sources

            }
lbl170:
            // 2 sources

            if (var6_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16277))) ** GOTO lbl168
            v17 = 0;
        }
        return (boolean)v17;
    }

    /*
     * Unable to fully structure code
     */
    private void 9F(Object[] var1_1) {
        block14: {
            block18: {
                block16: {
                    block17: {
                        block15: {
                            block13: {
                                var2_2 = (Long)var1_1[0];
                                var6_3 = (Double)var1_1[2];
                                var10_4 = (Double)var1_1[4];
                                var8_5 = (Double)var1_1[3];
                                var4_6 = (Double)var1_1[1];
                                v0 = var2_2 = 3h.a ^ var2_2;
                                var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16278))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16279));
                                var14_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16280))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16281));
                                var16_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16282))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16283));
                                var18_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16284))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16285));
                                var20_11 = 3h.1();
                                try {
                                    try {
                                        v1 = this;
                                        if (var20_11 != null) break block13;
                                        if (3h.c("\u00a4", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16286)), (long)var2_2) == false) break block14;
                                    }
                                    catch (IllegalStateException v2) {
                                        throw 3h.a(v2);
                                    }
                                    v1 = this;
                                }
                                catch (IllegalStateException v3) {
                                    throw 3h.a(v3);
                                }
                            }
                            try {
                                try {
                                    v4 = var20_11;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16287)) > var2_2) {
                                        if (v4 != null) break block15;
                                        v5 = new Object[5];
                                        v5[4] = var10_4;
                                        v5[3] = var8_5;
                                        v5[2] = var16_9;
                                        v5[1] = var6_3;
                                        v5[0] = var4_6;
                                        if (3h.c("\u00e4", (Object)v1, (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16288)), (long)var2_2) == false) break block14;
                                    }
                                    ** GOTO lbl56
                                }
                                catch (IllegalStateException v6) {
                                    throw 3h.a(v6);
                                }
                                v1 = this;
                            }
                            catch (IllegalStateException v7) {
                                throw 3h.a(v7);
                            }
                        }
                        try {
                            try {
                                v4 = var20_11;
lbl56:
                                // 2 sources

                                if (v4 != null) break block16;
                                if (3h.c("\u00a4", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16289)), (long)var2_2) != null) break block17;
                            }
                            catch (IllegalStateException v8) {
                                throw 3h.a(v8);
                            }
                            v9 = new Object[1];
                            v9[0] = var14_8;
                            v10 = 3h.c("A", (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16290)), (long)var2_2);
                            break block18;
                        }
                        catch (IllegalStateException v11) {
                            throw 3h.a(v11);
                        }
                    }
                    v1 = this;
                }
                v10 = 3h.c("\u00a4", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16291)), (long)var2_2);
            }
            var21_12 = v10;
            v12 = new Object[2];
            v12[1] = var18_10;
            v12[0] = var21_12;
            3h.c("\u00e4", (Object)this, (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16292)), (long)var2_2);
            v13 = new Object[1];
            v13[0] = var12_7;
            3h.c("\u00e4", (Object)var21_12, (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16293)), (long)var2_2);
        }
    }

    public void 5j(Object[] objectArray) {
        double d2 = (Double)objectArray[3];
        double d3 = (Double)objectArray[1];
        2l l = (2l)objectArray[0];
        long l2 = (Long)objectArray[2];
        double d4 = (Double)objectArray[4];
        long l3 = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16294))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16295));
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = d4;
        objectArray2[5] = d2 + d4;
        objectArray2[4] = l3;
        objectArray2[3] = d3 + d4;
        objectArray2[2] = d2 - d4;
        objectArray2[1] = d3 - d4;
        objectArray2[0] = l;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16296)), (long)l2);
    }

    public double 9(Object[] objectArray) {
        CallSite callSite;
        long l;
        double d2;
        double d3;
        double d4;
        long l2;
        block6: {
            3h h;
            block4: {
                block5: {
                    l2 = (Long)objectArray[1];
                    d4 = (Double)objectArray[3];
                    d3 = (Double)objectArray[0];
                    d2 = (Double)objectArray[2];
                    long l3 = l2 = a ^ l2;
                    l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16297))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16298));
                    long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16299))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16300));
                    0Z[] zArray = 3h.1();
                    try {
                        try {
                            h = this;
                            if (zArray != null) break block4;
                            if (3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16301)), (long)l2) != null) break block5;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l4;
                        callSite = 3h.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16302)), (long)l2);
                        break block6;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                }
                h = this;
            }
            callSite = 3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16303)), (long)l2);
        }
        CallSite callSite2 = callSite;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = d4;
        return d3 + d2 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1656)) - 3h.c("\u00e4", (Object)callSite2, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16304)), (long)l2);
    }

    public double 5(Object[] objectArray) {
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16305))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16306));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1657);
        objectArray2[2] = d2;
        objectArray2[1] = l2;
        objectArray2[0] = d3;
        return (double)3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16307)), (long)l);
    }

    public double 3(Object[] objectArray) {
        2l l = (2l)objectArray[4];
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[5];
        long l2 = (Long)objectArray[2];
        double d4 = (Double)objectArray[3];
        String string = (String)objectArray[0];
        long l3 = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16308))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16309));
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = d3;
        objectArray2[5] = false;
        objectArray2[4] = l;
        objectArray2[3] = d4;
        objectArray2[2] = l3;
        objectArray2[1] = d2;
        objectArray2[0] = string;
        return (double)3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16310)), (long)l2);
    }

    public double 1(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        long l3;
        long l4;
        double d2;
        double d3;
        boolean bl;
        String string;
        2l l5;
        double d4;
        long l6;
        block6: {
            3h h;
            block4: {
                block5: {
                    l6 = (Long)objectArray[2];
                    d4 = (Double)objectArray[1];
                    l5 = (2l)objectArray[4];
                    string = (String)objectArray[0];
                    bl = (Boolean)objectArray[5];
                    d3 = (Double)objectArray[6];
                    d2 = (Double)objectArray[3];
                    long l7 = l6 = a ^ l6;
                    long l8 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16311))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16312));
                    l4 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16313))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16314));
                    l3 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16315))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16316));
                    l2 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16317))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16318));
                    l = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16319))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16320));
                    0Z[] zArray = 3h.1();
                    try {
                        try {
                            h = this;
                            if (zArray != null) break block4;
                            if (3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16321)), (long)l6) != null) break block5;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l8;
                        callSite = 3h.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16322)), (long)l6);
                        break block6;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                }
                h = this;
            }
            callSite = 3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16323)), (long)l6);
        }
        CallSite callSite2 = callSite;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l5;
        objectArray3[0] = l4;
        Object[] objectArray4 = new Object[7];
        objectArray4[6] = d3;
        objectArray4[5] = l3;
        objectArray4[4] = bl;
        objectArray4[3] = 3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16324)), (long)l6);
        objectArray4[2] = d2;
        objectArray4[1] = d4;
        objectArray4[0] = string;
        CallSite callSite3 = 3h.c("\u00e4", (Object)callSite2, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16325)), (long)l6);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = l;
        objectArray5[1] = d3;
        objectArray5[0] = bl;
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = l2;
        objectArray6[3] = d2 + 3h.c("\u00e4", (Object)callSite2, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16326)), (long)l6);
        objectArray6[2] = (double)callSite3;
        objectArray6[1] = d2;
        objectArray6[0] = d4;
        3h.c("\u00e4", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16327)), (long)l6);
        return (double)callSite3;
    }

    public double 5I(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        double d2;
        String string;
        block6: {
            3h h;
            block4: {
                block5: {
                    string = (String)objectArray[0];
                    d2 = (Double)objectArray[2];
                    l2 = (Long)objectArray[1];
                    long l3 = l2 = a ^ l2;
                    long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16328))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16329));
                    l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16330))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16331));
                    0Z[] zArray = 3h.1();
                    try {
                        try {
                            h = this;
                            if (zArray != null) break block4;
                            if (3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16332)), (long)l2) != null) break block5;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l4;
                        callSite = 3h.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16333)), (long)l2);
                        break block6;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                }
                h = this;
            }
            callSite = 3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16334)), (long)l2);
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = d2;
        objectArray3[2] = false;
        objectArray3[1] = l;
        objectArray3[0] = string;
        return (double)3h.c("\u00e4", (Object)callSite, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16335)), (long)l2);
    }

    public void 7(Object[] objectArray) {
        double d2 = (Double)objectArray[5];
        double d3 = (Double)objectArray[0];
        double d4 = (Double)objectArray[1];
        double d5 = (Double)objectArray[3];
        double d6 = (Double)objectArray[4];
        long l = (Long)objectArray[2];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16336))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16337));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16338))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16339));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16340))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16341));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16342))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16343));
        long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16344))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16345));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d4 + d6;
        objectArray2[3] = d3 + d5;
        objectArray2[2] = d4;
        objectArray2[1] = d3;
        objectArray2[0] = l4;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16346)), (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l6;
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = 3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16347)), (long)l);
        objectArray4[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1659);
        objectArray4[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1658);
        objectArray4[1] = l5;
        objectArray4[0] = d2;
        CallSite callSite = 3h.c("A", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16348)), (long)l);
        Object[] objectArray5 = new Object[9];
        objectArray5[8] = 3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16350)), (long)l);
        objectArray5[7] = callSite;
        objectArray5[6] = callSite;
        objectArray5[5] = 3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16349)), (long)l);
        objectArray5[4] = d6;
        objectArray5[3] = d5;
        objectArray5[2] = d4;
        objectArray5[1] = l7;
        objectArray5[0] = d3;
        3h.c("\u00e4", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16351)), (long)l);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l6;
        Object[] objectArray7 = new Object[5];
        objectArray7[4] = 0;
        objectArray7[3] = 0;
        objectArray7[2] = 0;
        objectArray7[1] = 0;
        objectArray7[0] = l3;
        CallSite callSite2 = 3h.c("\u00e4", (Object)3h.c("\u00e4", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16352)), (long)l), (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16353)), (long)l);
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l6;
        Object[] objectArray9 = new Object[5];
        objectArray9[4] = (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1846)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16355)) ^ l));
        objectArray9[3] = 0;
        objectArray9[2] = 0;
        objectArray9[1] = 0;
        objectArray9[0] = l3;
        CallSite callSite3 = 3h.c("\u00e4", (Object)3h.c("\u00e4", (Object)this, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16354)), (long)l), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16356)), (long)l);
        Object[] objectArray10 = new Object[9];
        objectArray10[8] = callSite3;
        objectArray10[7] = callSite3;
        objectArray10[6] = callSite2;
        objectArray10[5] = callSite2;
        objectArray10[4] = d6;
        objectArray10[3] = d5;
        objectArray10[2] = d4;
        objectArray10[1] = l7;
        objectArray10[0] = d3;
        3h.c("\u00e4", (Object)this, (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16357)), (long)l);
    }

    public void 2(Object[] objectArray) {
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[4];
        double d4 = (Double)objectArray[1];
        long l = (Long)objectArray[3];
        double d5 = (Double)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16358))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16359));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16360))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16361));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16362))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16363));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16364))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16365));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d4 + d3;
        objectArray2[3] = d5 + d2;
        objectArray2[2] = d4;
        objectArray2[1] = d5;
        objectArray2[0] = l3;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16366)), (long)l);
        0Z[] zArray = 3h.1();
        for (int i = 0; i < 3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1847)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16367)) ^ l)); ++i) {
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l5;
            Object[] objectArray4 = new Object[5];
            objectArray4[4] = 3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16369)), (long)l);
            objectArray4[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1661);
            objectArray4[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1660);
            objectArray4[1] = l4;
            objectArray4[0] = (double)(i * 3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1848)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16368)) ^ l)));
            CallSite callSite = 3h.c("A", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16370)), (long)l);
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l5;
            Object[] objectArray6 = new Object[5];
            objectArray6[4] = 3h.c("\u00e4", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16372)), (long)l);
            objectArray6[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1663);
            objectArray6[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1662);
            objectArray6[1] = l4;
            objectArray6[0] = (double)((i + 1) * 3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1849)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16371)) ^ l)));
            CallSite callSite2 = 3h.c("A", (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16373)), (long)l);
            Object[] objectArray7 = new Object[9];
            objectArray7[8] = callSite2;
            objectArray7[7] = callSite2;
            objectArray7[6] = callSite;
            objectArray7[5] = callSite;
            objectArray7[4] = d3 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1665));
            objectArray7[3] = d2;
            objectArray7[2] = d4 + d3 * (double)i / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1664));
            objectArray7[1] = l6;
            objectArray7[0] = d5;
            3h.c("\u00e4", (Object)this, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16374)), (long)l);
            if (zArray == null) continue;
        }
    }

    public class_332 7(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16375)), (long)l);
    }

    public void 3s(Object[] objectArray) {
        3h h;
        long l;
        long l2;
        double d2;
        block4: {
            3h h2;
            long l3;
            block5: {
                block6: {
                    d2 = (Double)objectArray[0];
                    l2 = (Long)objectArray[1];
                    l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16376))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16377));
                    0Z[] zArray = 3h.1();
                    try {
                        try {
                            h = this;
                            if (zArray != null) break block4;
                            l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16378);
                            if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16379))) break block5;
                            if (3h.c("\u00a4", (Object)h, (long)l3, (long)l2) < ((CallSite)3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16380)), (long)l2)).length) break block6;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                        throw new IllegalStateException((String)((Object)3h.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1850)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16381)) ^ l2))));
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                }
                h2 = this;
                l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16382);
            }
            CallSite callSite = 3h.c("\u00a4", (Object)h2, (long)l3, (long)l2);
            3h h3 = this;
            CallSite callSite2 = 3h.c("\u00a4", (Object)h3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16383)), (long)l2);
            3h.c("Z", (Object)h3, (int)(callSite2 + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16384)), (long)l2);
            callSite[callSite2] = 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16385)), (long)l2);
            h = this;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = (double)(3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16386)), (long)l2) * d2);
        objectArray2[0] = l;
        3h.c("\u00e4", (Object)h, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16387)), (long)l2);
    }

    public void 8B(Object[] objectArray) {
        3h h;
        long l;
        long l2;
        block4: {
            block5: {
                l2 = (Long)objectArray[0];
                l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16388))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16389));
                0Z[] zArray = 3h.1();
                try {
                    try {
                        h = this;
                        if (zArray != null) break block4;
                        if (3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16390)), (long)l2) != false) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1666);
                    objectArray2[0] = l;
                    3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16391)), (long)l2);
                    return;
                }
                catch (IllegalStateException illegalStateException) {
                    throw 3h.a(illegalStateException);
                }
            }
            h = this;
        }
        CallSite callSite = 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16392)), (long)l2);
        3h h2 = this;
        reference v6 = 3h.c("\u00a4", (Object)h2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16393)), (long)l2) - true;
        3h.c("Z", (Object)h2, (int)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16394)), (long)l2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = (double)callSite[v6];
        objectArray3[0] = l;
        3h.c("\u00e4", (Object)h, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16395)), (long)l2);
    }

    public double 6(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (double)3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16396)), (long)l);
    }

    public void 3q(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16397))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16398));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16399))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16400));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16401))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16402));
        3h.c("Z", (Object)this, (double)3h.c("A", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1667)), (double)3h.c("A", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1668)), (double)((Double)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16403)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16404)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16405)), (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1669);
        3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16406)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16407)), (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l5;
        objectArray4[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1670);
        3h.c("\u00e4", (Object)3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16408)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16409)), (long)l);
    }

    public void 9B(Object[] objectArray) {
        3h h;
        CallSite callSite;
        Object object;
        Object object2;
        Object object3;
        Object object4;
        int n;
        int n2;
        int n3;
        long l;
        long l2;
        long l3;
        block16: {
            block17: {
                CallSite callSite2;
                0Z[] zArray;
                long l4;
                long l5;
                block15: {
                    3h h2;
                    block13: {
                        block14: {
                            long l6;
                            block11: {
                                block12: {
                                    double d2 = (Double)objectArray[2];
                                    double d3 = (Double)objectArray[4];
                                    l3 = (Long)objectArray[3];
                                    double d4 = (Double)objectArray[0];
                                    double d5 = (Double)objectArray[1];
                                    long l7 = l3 = a ^ l3;
                                    l2 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16410))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16411));
                                    l6 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16412))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16413));
                                    l = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16414))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16415));
                                    l5 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16416))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16417));
                                    l4 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16418))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16419));
                                    long l8 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16420))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16421));
                                    n3 = (int)(l8 >>> 32);
                                    n2 = (int)(l8 << 32 >>> 48);
                                    n = (int)(l8 << 48 >>> 48);
                                    object4 = d4;
                                    object3 = d5;
                                    zArray = 3h.1();
                                    object2 = d2;
                                    object = d3;
                                    try {
                                        h2 = this;
                                        if (zArray != null) break block11;
                                        if (3h.c("\u00a4", (Object)h2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16422)), (long)l3) <= 0) break block12;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        throw 3h.a(illegalStateException);
                                    }
                                    callSite = 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16423)), (long)l3)[3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16424)), (long)l3) - true];
                                    reference var35_21 = 3h.c("\u00a4", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16425)), (long)l3) + 3h.c("\u00a4", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16426)), (long)l3);
                                    reference var37_23 = 3h.c("\u00a4", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16427)), (long)l3) + 3h.c("\u00a4", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16428)), (long)l3);
                                    Object object5 = object4 + object2;
                                    Object object6 = object3 + object;
                                    object4 = 3h.c("A", (double)object4, (double)3h.c("\u00a4", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16429)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16430)), (long)l3);
                                    object3 = 3h.c("A", (double)object3, (double)3h.c("\u00a4", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16431)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16432)), (long)l3);
                                    object5 = 3h.c("A", (double)object5, (double)var35_21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16433)), (long)l3);
                                    object6 = 3h.c("A", (double)object6, (double)var37_23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16434)), (long)l3);
                                    object2 = 3h.c("A", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1671)), (double)(object5 - object4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16435)), (long)l3);
                                    object = 3h.c("A", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1672)), (double)(object6 - object3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16436)), (long)l3);
                                }
                                h2 = this;
                            }
                            try {
                                try {
                                    if (zArray != null) break block13;
                                    if (3h.c("\u00a4", (Object)h2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16437)), (long)l3) != null) break block14;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw 3h.a(illegalStateException);
                                }
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l6;
                                callSite2 = 3h.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16438)), (long)l3);
                                break block15;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw 3h.a(illegalStateException);
                            }
                        }
                        h2 = this;
                    }
                    callSite2 = 3h.c("\u00a4", (Object)h2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16439)), (long)l3);
                }
                callSite = callSite2;
                try {
                    try {
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l5;
                        3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16440)), (long)l3), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16441)), (long)l3);
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16442)) >= l3) {
                            h = this;
                            if (zArray != null) break block16;
                            Object[] objectArray4 = new Object[2];
                            objectArray4[1] = l4;
                            objectArray4[0] = callSite;
                            3h.c("\u00e4", (Object)h, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16443)), (long)l3);
                        }
                        if (3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16444)), (long)l3) < ((CallSite)3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16445)), (long)l3)).length) break block17;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                    throw new IllegalStateException((String)((Object)3h.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1851)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16446)) ^ l3))));
                }
                catch (IllegalStateException illegalStateException) {
                    throw 3h.a(illegalStateException);
                }
            }
            h = this;
        }
        CallSite callSite3 = 3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16447)), (long)l3);
        3h h3 = this;
        CallSite callSite4 = 3h.c("\u00a4", (Object)h3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16448)), (long)l3);
        3h.c("Z", (Object)h3, (int)(callSite4 + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16449)), (long)l3);
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = object;
        objectArray5[3] = object2;
        objectArray5[2] = object3;
        objectArray5[1] = object4;
        objectArray5[0] = l;
        CallSite callSite5 = 3h.c("\u00e4", (Object)callSite3[callSite4], (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16450)), (long)l3);
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = n;
        objectArray6[2] = (int)((char)n2);
        objectArray6[1] = callSite5;
        objectArray6[0] = n3;
        3h.c("\u00e4", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16451)), (long)l3);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l2;
        3h.c("\u00e4", (Object)callSite, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16452)), (long)l3);
    }

    public void 8X(Object[] objectArray) {
        block22: {
            CallSite callSite;
            long l;
            long l2;
            block23: {
                Object[] objectArray2;
                3h h;
                block19: {
                    int n;
                    int n2;
                    int n3;
                    block20: {
                        CallSite callSite2;
                        0Z[] zArray;
                        long l3;
                        long l4;
                        long l5;
                        block18: {
                            3h h2;
                            block16: {
                                block17: {
                                    long l6;
                                    block14: {
                                        block15: {
                                            l2 = (Long)objectArray[0];
                                            long l7 = l2 = a ^ l2;
                                            l = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16453))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16454));
                                            l6 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16455))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16456));
                                            l5 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16457))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16458));
                                            l4 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16459))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16460));
                                            l3 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16461))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16462));
                                            long l8 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16463))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16464));
                                            n3 = (int)(l8 >>> 32);
                                            n2 = (int)(l8 << 32 >>> 48);
                                            n = (int)(l8 << 48 >>> 48);
                                            zArray = 3h.1();
                                            try {
                                                try {
                                                    h2 = this;
                                                    if (zArray != null) break block14;
                                                    if (3h.c("\u00a4", (Object)h2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16465)), (long)l2) != false) break block15;
                                                }
                                                catch (IllegalStateException illegalStateException) {
                                                    throw 3h.a(illegalStateException);
                                                }
                                                return;
                                            }
                                            catch (IllegalStateException illegalStateException) {
                                                throw 3h.a(illegalStateException);
                                            }
                                        }
                                        h2 = this;
                                    }
                                    try {
                                        try {
                                            if (zArray != null) break block16;
                                            if (3h.c("\u00a4", (Object)h2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16466)), (long)l2) != null) break block17;
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            throw 3h.a(illegalStateException);
                                        }
                                        Object[] objectArray3 = new Object[1];
                                        objectArray3[0] = l6;
                                        callSite2 = 3h.c("A", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16467)), (long)l2);
                                        break block18;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        throw 3h.a(illegalStateException);
                                    }
                                }
                                h2 = this;
                            }
                            callSite2 = 3h.c("\u00a4", (Object)h2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16468)), (long)l2);
                        }
                        callSite = callSite2;
                        try {
                            block21: {
                                try {
                                    try {
                                        Object[] objectArray4 = new Object[1];
                                        objectArray4[0] = l4;
                                        3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16469)), (long)l2), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16470)), (long)l2);
                                        h = this;
                                        objectArray2 = zArray;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16471)) < l2) break block19;
                                        if (objectArray2 != null) break block20;
                                        Object[] objectArray5 = new Object[2];
                                        objectArray5[1] = l3;
                                        objectArray5[0] = callSite;
                                        3h.c("\u00e4", (Object)h, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16472)), (long)l2);
                                        h = this;
                                        if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16473))) break block20;
                                        3h.c("Z", (Object)h, (int)(3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16474)), (long)l2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16475)), (long)l2);
                                        if (3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16476)), (long)l2) != false) break block21;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        throw 3h.a(illegalStateException);
                                    }
                                    Object[] objectArray6 = new Object[1];
                                    objectArray6[0] = l5;
                                    3h.c("\u00e4", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16477)), (long)l2);
                                    if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16478))) break block22;
                                    if (zArray == null) break block23;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw 3h.a(illegalStateException);
                                }
                            }
                            h = this;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                    }
                    Object[] objectArray7 = new Object[4];
                    objectArray7[3] = n;
                    objectArray7[2] = (int)((char)n2);
                    objectArray7[1] = 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16479)), (long)l2)[3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16480)), (long)l2) - true];
                    objectArray2 = objectArray7;
                    objectArray7[0] = n3;
                }
                3h.c("\u00e4", (Object)h, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16481)), (long)l2);
            }
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l;
            3h.c("\u00e4", (Object)callSite, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16482)), (long)l2);
        }
    }

    private void 0j(Object[] objectArray) {
        block4: {
            3h h;
            long l;
            block5: {
                4c c;
                CallSite callSite;
                CallSite callSite2;
                reference var15_11;
                int n;
                block6: {
                    int n2 = (Integer)objectArray[3];
                    1k k = (1k)objectArray[1];
                    int n3 = (Integer)objectArray[0];
                    int n4 = (Integer)objectArray[2];
                    l = ((long)n3 << 32 | (long)n4 << 48 >>> 32 | (long)n2 << 48 >>> 48) ^ a;
                    long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16483))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16484));
                    CallSite callSite3 = 3h.c("\u00e4", (Object)3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16485)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16486)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16487)), (long)l);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    CallSite callSite4 = 3h.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16488)), (long)l);
                    n = (int)3h.c("A", (double)(3h.c("\u00a4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16489)), (long)l) * callSite4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16490)), (long)l);
                    var15_11 = callSite3 - (int)3h.c("A", (double)((3h.c("\u00a4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16491)), (long)l) + 3h.c("\u00a4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16492)), (long)l)) * callSite4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16493)), (long)l);
                    callSite2 = 3h.c("A", (int)0, (int)((int)3h.c("A", (double)((3h.c("\u00a4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16494)), (long)l) + 3h.c("\u00a4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16495)), (long)l)) * callSite4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16496)), (long)l) - n), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16497)), (long)l);
                    callSite = 3h.c("A", (int)0, (int)((int)3h.c("A", (double)((3h.c("\u00a4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16498)), (long)l) + 3h.c("\u00a4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16499)), (long)l)) * callSite4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16500)), (long)l) - (int)3h.c("A", (double)(3h.c("\u00a4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16501)), (long)l) * callSite4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16502)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16503)), (long)l);
                    0Z[] zArray = 3h.1();
                    c = (4c)((Object)3h.c("A", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16504)), (long)l));
                    try {
                        try {
                            if (zArray != null) break block4;
                            h = this;
                            if (n3 <= 0) break block5;
                            if (3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16505)), (long)l) == false) break block6;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                        3h.c("\u00e4", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16506)), (long)l);
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                }
                3h.c("\u00e4", (Object)c, (int)n, (int)var15_11, (int)callSite2, (int)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16507)), (long)l);
                h = this;
            }
            3h.c("Z", (Object)h, (boolean)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1852)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16508)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16509)), (long)l);
        }
    }

    private void 8g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        if (3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16510)), (long)(l = a ^ l)) != false) {
            4c c = (4c)((Object)3h.c("A", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16511)), (long)l));
            3h.c("\u00e4", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16512)), (long)l);
            3h.c("Z", (Object)this, (boolean)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1853)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16513)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16514)), (long)l);
        }
    }

    public void 95(Object[] objectArray) {
        block4: {
            CallSite callSite;
            long l;
            long l2;
            double d2;
            long l3;
            double d3;
            double d4;
            double d5;
            block5: {
                d5 = (Double)objectArray[0];
                d4 = (Double)objectArray[1];
                d3 = (Double)objectArray[2];
                l3 = (Long)objectArray[3];
                d2 = (Double)objectArray[4];
                2l l4 = (2l)objectArray[5];
                long l5 = l3 = a ^ l3;
                l2 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16515))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16516));
                l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16517))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16518));
                long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16519))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16520));
                0Z[] zArray = 3h.1();
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l4;
                objectArray2[0] = l6;
                callSite = 3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16521)), (long)l3);
                try {
                    try {
                        if (zArray != null) break block4;
                        if (3h.c("\u00a4", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16522)), (long)l3) != false) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                    return;
                }
                catch (IllegalStateException illegalStateException) {
                    throw 3h.a(illegalStateException);
                }
            }
            Object[] objectArray3 = new Object[5];
            objectArray3[4] = d4 + d2;
            objectArray3[3] = d5 + d3;
            objectArray3[2] = d4;
            objectArray3[1] = d5;
            objectArray3[0] = l;
            3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16523)), (long)l3);
            Object[] objectArray4 = new Object[6];
            objectArray4[5] = callSite;
            objectArray4[4] = l2;
            objectArray4[3] = d2;
            objectArray4[2] = d3;
            objectArray4[1] = d4;
            objectArray4[0] = d5;
            3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16524)), (long)l3), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16525)), (long)l3);
        }
    }

    public void 3(Object[] objectArray) {
        2l l = (2l)objectArray[7];
        2l l2 = (2l)objectArray[8];
        double d2 = (Double)objectArray[0];
        2l l3 = (2l)objectArray[5];
        double d3 = (Double)objectArray[4];
        double d4 = (Double)objectArray[3];
        long l4 = (Long)objectArray[1];
        double d5 = (Double)objectArray[2];
        2l l5 = (2l)objectArray[6];
        long l6 = l4 = a ^ l4;
        long l7 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16526))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16527));
        long l8 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16528))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16529));
        long l9 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16530))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16531));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d5 + d3;
        objectArray2[3] = d2 + d4;
        objectArray2[2] = d5;
        objectArray2[1] = d2;
        objectArray2[0] = l7;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16532)), (long)l4);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l3;
        objectArray3[0] = l9;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l5;
        objectArray4[0] = l9;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l;
        objectArray5[0] = l9;
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l2;
        objectArray6[0] = l9;
        Object[] objectArray7 = new Object[9];
        objectArray7[8] = 3h.c("\u00e4", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16537)), (long)l4);
        objectArray7[7] = 3h.c("\u00e4", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16536)), (long)l4);
        objectArray7[6] = 3h.c("\u00e4", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16535)), (long)l4);
        objectArray7[5] = 3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16534)), (long)l4);
        objectArray7[4] = d3;
        objectArray7[3] = d4;
        objectArray7[2] = d5;
        objectArray7[1] = l8;
        objectArray7[0] = d2;
        3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16533)), (long)l4), (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16538)), (long)l4);
    }

    public void 3l(Object[] objectArray) {
        2l l = (2l)objectArray[0];
        double d2 = (Double)objectArray[4];
        double d3 = (Double)objectArray[5];
        double d4 = (Double)objectArray[3];
        double d5 = (Double)objectArray[6];
        long l2 = (Long)objectArray[2];
        double d6 = (Double)objectArray[1];
        long l3 = l2 = a ^ l2;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16539))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16540));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16541))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16542));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16543))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16544));
        long l7 = l6 >>> 16;
        int n = (int)(l6 << 48 >>> 48);
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d3;
        objectArray2[3] = d2;
        objectArray2[2] = d4;
        objectArray2[1] = d6;
        objectArray2[0] = l4;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16545)), (long)l2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = l5;
        Object[] objectArray4 = new Object[8];
        objectArray4[7] = d5;
        objectArray4[6] = d3;
        objectArray4[5] = (int)((short)n);
        objectArray4[4] = d2;
        objectArray4[3] = d4;
        objectArray4[2] = l7;
        objectArray4[1] = d6;
        objectArray4[0] = 3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16546)), (long)l2);
        3h.c("A", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16547)), (long)l2);
    }

    public void 4(Object[] objectArray) {
        double d2 = (Double)objectArray[8];
        2l l = (2l)objectArray[1];
        double d3 = (Double)objectArray[3];
        double d4 = (Double)objectArray[5];
        double d5 = (Double)objectArray[6];
        long l2 = (Long)objectArray[0];
        double d6 = (Double)objectArray[4];
        double d7 = (Double)objectArray[9];
        double d8 = (Double)objectArray[7];
        double d9 = (Double)objectArray[2];
        long l3 = l2 = a ^ l2;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16548))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16549));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16550))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16551));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16552))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16553));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d4;
        objectArray2[3] = d6;
        objectArray2[2] = d3;
        objectArray2[1] = d9;
        objectArray2[0] = l4;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16554)), (long)l2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = l6;
        Object[] objectArray4 = new Object[10];
        objectArray4[9] = d7;
        objectArray4[8] = d2;
        objectArray4[7] = d8;
        objectArray4[6] = d5;
        objectArray4[5] = d4;
        objectArray4[4] = d6;
        objectArray4[3] = d3;
        objectArray4[2] = d9;
        objectArray4[1] = l5;
        objectArray4[0] = 3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16555)), (long)l2);
        3h.c("A", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16556)), (long)l2);
    }

    public void 9n(Object[] objectArray) {
        long l;
        int n = (Integer)objectArray[0];
        double d2 = (Double)objectArray[6];
        double d3 = (Double)objectArray[1];
        double d4 = (Double)objectArray[4];
        long l2 = (Long)objectArray[5];
        double d5 = (Double)objectArray[3];
        double d6 = (Double)objectArray[2];
        int n2 = (Integer)objectArray[7];
        long l3 = l = (l2 << 8 | (long)n2 << 56 >>> 56) ^ a;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16557))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16558));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16559))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16560));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16561))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16562));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d4;
        objectArray2[3] = d5;
        objectArray2[2] = d6;
        objectArray2[1] = d3;
        objectArray2[0] = l4;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16563)), (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = n;
        objectArray3[0] = l6;
        Object[] objectArray4 = new Object[10];
        objectArray4[9] = d2;
        objectArray4[8] = d2;
        objectArray4[7] = d2;
        objectArray4[6] = d2;
        objectArray4[5] = d4;
        objectArray4[4] = d5;
        objectArray4[3] = d6;
        objectArray4[2] = d3;
        objectArray4[1] = l5;
        objectArray4[0] = (int)3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16564)), (long)l);
        3h.c("A", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16565)), (long)l);
    }

    public void 12(Object[] objectArray) {
        double d2 = (Double)objectArray[6];
        double d3 = (Double)objectArray[7];
        int n = (Integer)objectArray[0];
        double d4 = (Double)objectArray[5];
        double d5 = (Double)objectArray[8];
        double d6 = (Double)objectArray[9];
        double d7 = (Double)objectArray[3];
        double d8 = (Double)objectArray[4];
        double d9 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16566))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16567));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16568))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16569));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16570))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16571));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d4;
        objectArray2[3] = d8;
        objectArray2[2] = d7;
        objectArray2[1] = d9;
        objectArray2[0] = l3;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16572)), (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = n;
        objectArray3[0] = l5;
        Object[] objectArray4 = new Object[10];
        objectArray4[9] = d6;
        objectArray4[8] = d5;
        objectArray4[7] = d3;
        objectArray4[6] = d2;
        objectArray4[5] = d4;
        objectArray4[4] = d8;
        objectArray4[3] = d7;
        objectArray4[2] = d9;
        objectArray4[1] = l4;
        objectArray4[0] = (int)3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16573)), (long)l);
        3h.c("A", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16574)), (long)l);
    }

    public void 8(Object[] objectArray) {
        double d2 = (Double)objectArray[1];
        long l = (Long)objectArray[10];
        double d3 = (Double)objectArray[3];
        double d4 = (Double)objectArray[6];
        double d5 = (Double)objectArray[5];
        2l l2 = (2l)objectArray[0];
        double d6 = (Double)objectArray[7];
        double d7 = (Double)objectArray[2];
        double d8 = (Double)objectArray[9];
        double d9 = (Double)objectArray[8];
        double d10 = (Double)objectArray[4];
        long l3 = l = a ^ l;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16575))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16576));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16577))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16578));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16579))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16580));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d10;
        objectArray2[3] = d3;
        objectArray2[2] = d7;
        objectArray2[1] = d2;
        objectArray2[0] = l4;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16581)), (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l2;
        objectArray3[0] = l6;
        Object[] objectArray4 = new Object[11];
        objectArray4[10] = d8;
        objectArray4[9] = l5;
        objectArray4[8] = d9;
        objectArray4[7] = d6;
        objectArray4[6] = d4;
        objectArray4[5] = d5;
        objectArray4[4] = d10;
        objectArray4[3] = d3;
        objectArray4[2] = d7;
        objectArray4[1] = d2;
        objectArray4[0] = 3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16582)), (long)l);
        3h.c("A", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16583)), (long)l);
    }

    public void 5T(Object[] objectArray) {
        double d2 = (Double)objectArray[3];
        double d3 = (Double)objectArray[1];
        long l = (Long)objectArray[4];
        2l l2 = (2l)objectArray[0];
        double d4 = (Double)objectArray[2];
        long l3 = l = a ^ l;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16584))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16585));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16586))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16587));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16588))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16589));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d4 + d2;
        objectArray2[3] = d3 + d2;
        objectArray2[2] = d4 - d2;
        objectArray2[1] = d3 - d2;
        objectArray2[0] = l4;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16590)), (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l2;
        objectArray3[0] = l5;
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = d2;
        objectArray4[3] = d4;
        objectArray4[2] = l6;
        objectArray4[1] = d3;
        objectArray4[0] = 3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16591)), (long)l);
        3h.c("A", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16592)), (long)l);
    }

    public void 0e(Object[] objectArray) {
        double d2 = (Double)objectArray[4];
        double d3 = (Double)objectArray[3];
        int n = (Integer)objectArray[1];
        double d4 = (Double)objectArray[2];
        long l = (Long)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16593))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16594));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16595))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16596));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16597))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16598));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d3 + d2;
        objectArray2[3] = d4 + d2;
        objectArray2[2] = d3 - d2;
        objectArray2[1] = d4 - d2;
        objectArray2[0] = l3;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16599)), (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = n;
        objectArray3[0] = l5;
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = d2;
        objectArray4[3] = d3;
        objectArray4[2] = d4;
        objectArray4[1] = l4;
        objectArray4[0] = (int)3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16600)), (long)l);
        3h.c("A", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16601)), (long)l);
    }

    public void 9J(Object[] objectArray) {
        double d2 = (Double)objectArray[3];
        double d3 = (Double)objectArray[2];
        double d4 = (Double)objectArray[1];
        2l l = (2l)objectArray[4];
        double d5 = (Double)objectArray[0];
        long l2 = (Long)objectArray[5];
        long l3 = l2 = a ^ l2;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16602))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16603));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16604))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16605));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16606))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16607));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d2;
        objectArray2[3] = d3;
        objectArray2[2] = d4;
        objectArray2[1] = d5;
        objectArray2[0] = l4;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16608)), (long)l2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = l5;
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = 3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16609)), (long)l2);
        objectArray4[4] = d2;
        objectArray4[3] = d3;
        objectArray4[2] = l6;
        objectArray4[1] = d4;
        objectArray4[0] = d5;
        3h.c("A", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16610)), (long)l2);
    }

    public void 9m(Object[] objectArray) {
        long l;
        int n = (Integer)objectArray[7];
        double d2 = (Double)objectArray[1];
        int n2 = (Integer)objectArray[6];
        double d3 = (Double)objectArray[0];
        int n3 = (Integer)objectArray[3];
        int n4 = (Integer)objectArray[5];
        double d4 = (Double)objectArray[2];
        double d5 = (Double)objectArray[4];
        long l2 = l = ((long)n3 << 32 | (long)n4 << 48 >>> 32 | (long)n2 << 48 >>> 48) ^ a;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16611))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16612));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16613))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16614));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16615))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16616));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d5;
        objectArray2[3] = d4;
        objectArray2[2] = d2;
        objectArray2[1] = d3;
        objectArray2[0] = l3;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16617)), (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = n;
        objectArray3[0] = l5;
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = (int)3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16618)), (long)l);
        objectArray4[4] = d5;
        objectArray4[3] = d4;
        objectArray4[2] = d2;
        objectArray4[1] = d3;
        objectArray4[0] = l4;
        3h.c("A", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16619)), (long)l);
    }

    public void 9(Object[] objectArray) {
        double d2 = (Double)objectArray[0];
        double d3 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        double d4 = (Double)objectArray[1];
        double d5 = (Double)objectArray[2];
        2l l2 = (2l)objectArray[5];
        long l3 = l = a ^ l;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16620))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16621));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16622))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16623));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16624))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16625));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d3;
        objectArray2[3] = d5;
        objectArray2[2] = d4;
        objectArray2[1] = d2;
        objectArray2[0] = l5;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16626)), (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l2;
        objectArray3[0] = l6;
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = 3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16628)), (long)l);
        objectArray4[4] = l4;
        objectArray4[3] = d3;
        objectArray4[2] = d5;
        objectArray4[1] = d4;
        objectArray4[0] = d2;
        3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16627)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16629)), (long)l);
    }

    public void 92(Object[] objectArray) {
        double d2 = (Double)objectArray[3];
        double d3 = (Double)objectArray[0];
        double d4 = (Double)objectArray[4];
        double d5 = (Double)objectArray[1];
        2l l = (2l)objectArray[5];
        long l2 = (Long)objectArray[2];
        long l3 = l2 = a ^ l2;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16630))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16631));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16632))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16633));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16634))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16635));
        int n = (int)(l6 >>> 48);
        int n2 = (int)(l6 << 16 >>> 48);
        int n3 = (int)(l6 << 32 >>> 32);
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d5 + d4;
        objectArray2[3] = d3 + d2;
        objectArray2[2] = d5;
        objectArray2[1] = d3;
        objectArray2[0] = l4;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16636)), (long)l2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = l5;
        Object[] objectArray4 = new Object[8];
        objectArray4[7] = n3;
        objectArray4[6] = 3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16638)), (long)l2);
        objectArray4[5] = (int)((char)n2);
        objectArray4[4] = d4;
        objectArray4[3] = d2;
        objectArray4[2] = (int)((short)n);
        objectArray4[1] = d5;
        objectArray4[0] = d3;
        3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16637)), (long)l2), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16639)), (long)l2);
    }

    public void 2j(Object[] objectArray) {
        double d2 = (Double)objectArray[3];
        double d3 = (Double)objectArray[0];
        double d4 = (Double)objectArray[1];
        double d5 = (Double)objectArray[4];
        double d6 = (Double)objectArray[5];
        2l l = (2l)objectArray[6];
        double d7 = (Double)objectArray[2];
        long l2 = (Long)objectArray[7];
        long l3 = l2 = a ^ l2;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16640))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16641));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16642))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16643));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16644))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16645));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = (double)3h.c("A", (double)d4, (double)3h.c("A", (double)d2, (double)d6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16652)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16653)), (long)l2);
        objectArray2[3] = (double)3h.c("A", (double)d3, (double)3h.c("A", (double)d7, (double)d5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16650)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16651)), (long)l2);
        objectArray2[2] = (double)3h.c("A", (double)d4, (double)3h.c("A", (double)d2, (double)d6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16648)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16649)), (long)l2);
        objectArray2[1] = (double)3h.c("A", (double)d3, (double)3h.c("A", (double)d7, (double)d5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16646)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16647)), (long)l2);
        objectArray2[0] = l4;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16654)), (long)l2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = l5;
        Object[] objectArray4 = new Object[8];
        objectArray4[7] = 3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16656)), (long)l2);
        objectArray4[6] = d6;
        objectArray4[5] = d5;
        objectArray4[4] = d2;
        objectArray4[3] = d7;
        objectArray4[2] = d4;
        objectArray4[1] = l6;
        objectArray4[0] = d3;
        3h.c("\u00e4", (Object)3h.c("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16655)), (long)l2), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16657)), (long)l2);
    }

    public double 8(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        int n;
        int n2;
        int n3;
        long l3;
        double d2;
        2l l4;
        long l5;
        double d3;
        String string;
        boolean bl;
        block6: {
            long l6;
            block5: {
                3h h;
                block4: {
                    bl = (Boolean)objectArray[5];
                    string = (String)objectArray[1];
                    d3 = (Double)objectArray[3];
                    l5 = (Long)objectArray[0];
                    l4 = (2l)objectArray[4];
                    d2 = (Double)objectArray[2];
                    long l7 = l5 = a ^ l5;
                    l6 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16658))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16659));
                    l3 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16660))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16661));
                    long l8 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16662))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16663));
                    n3 = (int)(l8 >>> 48);
                    n2 = (int)(l8 << 16 >>> 32);
                    n = (int)(l8 << 48 >>> 48);
                    l2 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16664))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16665));
                    l = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16666))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16667));
                    0Z[] zArray = 3h.1();
                    try {
                        try {
                            h = this;
                            if (zArray != null) break block4;
                            if (3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16668)), (long)l5) == null) break block5;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                        h = this;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                }
                callSite = 3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16669)), (long)l5);
                break block6;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l6;
            callSite = 3h.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16670)), (long)l5);
        }
        CallSite callSite2 = callSite;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l4;
        objectArray3[0] = l2;
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = bl;
        objectArray4[4] = 3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16671)), (long)l5);
        objectArray4[3] = l3;
        objectArray4[2] = d3;
        objectArray4[1] = d2;
        objectArray4[0] = string;
        CallSite callSite3 = 3h.c("\u00e4", (Object)callSite2, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16672)), (long)l5);
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = (int)((char)n);
        objectArray5[2] = bl;
        objectArray5[1] = n2;
        objectArray5[0] = (int)((char)n3);
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = l;
        objectArray6[3] = d3 + 3h.c("\u00e4", (Object)callSite2, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16673)), (long)l5);
        objectArray6[2] = (double)callSite3;
        objectArray6[1] = d3;
        objectArray6[0] = d2;
        3h.c("\u00e4", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16674)), (long)l5);
        return (double)callSite3;
    }

    public double 4(Object[] objectArray) {
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[1];
        2l l = (2l)objectArray[4];
        String string = (String)objectArray[0];
        long l2 = (Long)objectArray[3];
        long l3 = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16675))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16676));
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = false;
        objectArray2[4] = l;
        objectArray2[3] = d2;
        objectArray2[2] = d3;
        objectArray2[1] = string;
        objectArray2[0] = l3;
        return (double)3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16677)), (long)l2);
    }

    public double 7(Object[] objectArray) {
        CallSite callSite;
        long l;
        String string;
        long l2;
        block6: {
            long l3;
            block5: {
                3h h;
                block4: {
                    l2 = (Long)objectArray[0];
                    string = (String)objectArray[1];
                    long l4 = l2 = a ^ l2;
                    l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16678))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16679));
                    l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16680))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16681));
                    0Z[] zArray = 3h.1();
                    try {
                        try {
                            h = this;
                            if (zArray != null) break block4;
                            if (3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16682)), (long)l2) == null) break block5;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                        h = this;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                }
                callSite = 3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16683)), (long)l2);
                break block6;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            callSite = 3h.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16684)), (long)l2);
        }
        CallSite callSite2 = callSite;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = string;
        objectArray3[0] = l;
        return (double)3h.c("\u00e4", (Object)callSite2, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16685)), (long)l2);
    }

    public double 2(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        block6: {
            long l3;
            block5: {
                3h h;
                block4: {
                    l2 = (Long)objectArray[0];
                    long l4 = l2 = a ^ l2;
                    l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16686))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16687));
                    l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16688))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16689));
                    0Z[] zArray = 3h.1();
                    try {
                        try {
                            h = this;
                            if (zArray != null) break block4;
                            if (3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16690)), (long)l2) == null) break block5;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                        h = this;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                }
                callSite = 3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16691)), (long)l2);
                break block6;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            callSite = 3h.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16692)), (long)l2);
        }
        CallSite callSite2 = callSite;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        return (double)3h.c("\u00e4", (Object)callSite2, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16693)), (long)l2);
    }

    public double 0(Object[] objectArray) {
        CallSite callSite;
        long l;
        double d2;
        long l2;
        block6: {
            long l3;
            block5: {
                3h h;
                block4: {
                    l2 = (Long)objectArray[0];
                    d2 = (Double)objectArray[1];
                    long l4 = l2 = a ^ l2;
                    l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16694))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16695));
                    l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16696))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16697));
                    0Z[] zArray = 3h.1();
                    try {
                        try {
                            h = this;
                            if (zArray != null) break block4;
                            if (3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16698)), (long)l2) == null) break block5;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                        h = this;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                }
                callSite = 3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16699)), (long)l2);
                break block6;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            callSite = 3h.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16700)), (long)l2);
        }
        CallSite callSite2 = callSite;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l;
        objectArray3[1] = d2;
        objectArray3[0] = false;
        return (double)3h.c("\u00e4", (Object)callSite2, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16701)), (long)l2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public String 5(Object[] var1_1) {
        block28: {
            block29: {
                block27: {
                    block25: {
                        block26: {
                            block23: {
                                var6_2 = (String)var1_1[1];
                                var2_3 = (Long)var1_1[0];
                                var4_4 = (Double)var1_1[2];
                                var7_5 = ((var2_3 = 3h.a ^ var2_3) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16702))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16703));
                                var9_6 = 3h.1();
                                try {
                                    block24: {
                                        try {
                                            try {
                                                try {
                                                    v0 = var6_2;
                                                    if (var9_6 != null) break block23;
                                                    if (v0 == null) break block24;
                                                }
                                                catch (IllegalStateException v1) {
                                                    throw 3h.a(v1);
                                                }
                                                v2 /* !! */  = var4_4;
                                                v3 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1673);
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16704)) < var2_3 || var9_6 != null) break block25;
                                            }
                                            catch (IllegalStateException v4) {
                                                throw 3h.a(v4);
                                            }
                                            if (!(v2 /* !! */  <= v3)) break block26;
                                        }
                                        catch (IllegalStateException v5) {
                                            throw 3h.a(v5);
                                        }
                                    }
                                    v0 =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8940);
                                }
                                catch (IllegalStateException v6) {
                                    throw 3h.a(v6);
                                }
                            }
                            return v0;
                        }
                        try {
                            v7 = this;
                            v8 = var6_2;
                            if (var9_6 != null) break block27;
                            v9 = new Object[2];
                            v9[1] = v8;
                            v9[0] = var7_5;
                            v2 /* !! */  = (double)3h.c("\u00e4", (Object)v7, (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16705)), (long)var2_3);
                            v3 = var4_4;
                        }
                        catch (IllegalStateException v10) {
                            throw 3h.a(v10);
                        }
                    }
                    try {
                        if (v2 /* !! */  <= v3) {
                            return var6_2;
                        }
                    }
                    catch (IllegalStateException v11) {
                        throw 3h.a(v11);
                    }
                    v7 = this;
                    v8 = 3h.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1854)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16706)) ^ var2_3));
                }
                v12 = new Object[2];
                v12[1] = v8;
                v12[0] = var7_5;
                var10_7 = 3h.c("\u00e4", (Object)v7, (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16707)), (long)var2_3);
                try {
                    try {
                        v13 = var10_7 == var4_4 ? 0 : (var10_7 > var4_4 ? 1 : -1);
                        if (var9_6 != null) break block28;
                        if (v13 <= 0) break block29;
                    }
                    catch (IllegalStateException v14) {
                        throw 3h.a(v14);
                    }
                    return  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8941);
                }
                catch (IllegalStateException v15) {
                    throw 3h.a(v15);
                }
            }
            v13 = var12_8 = 3h.c("\u00e4", var6_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16708)), (long)var2_3);
        }
        while (var12_8 > 0) {
            block30: {
                try {
                    try {
                        v16 = new Object[2];
                        v16[1] = 3h.c("\u00e4", var6_2, (int)0, (int)var12_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16709)), (long)var2_3);
                        v16[0] = var7_5;
                        cfr_temp_0 = 3h.c("\u00e4", (Object)this, (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16710)), (long)var2_3) + var10_7 - var4_4;
                        v17 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                        if (var9_6 != null) break block30;
                        if (v17 <= 0) break;
                    }
                    catch (IllegalStateException v18) {
                        throw 3h.a(v18);
                    }
                    v17 = 3h.c("\u00e4", var6_2, (int)var12_8, (int)-1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16711)), (long)var2_3);
                }
                catch (IllegalStateException v19) {
                    throw 3h.a(v19);
                }
            }
            var12_8 = v17;
lbl101:
            // 2 sources

            ** while (var9_6 != null)
lbl102:
            // 1 sources

        }
lbl103:
        // 3 sources

        if (var2_3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16712))) ** GOTO lbl101
        return 3h.c("\u00e4", (Object)3h.c("\u00e4", (Object)3h.c("\u00e4", (Object)new StringBuilder(), (Object)3h.c("\u00e4", var6_2, (int)0, (int)var12_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16713)), (long)var2_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16714)), (long)var2_3), (Object)3h.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1855)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16715)) ^ var2_3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16716)), (long)var2_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16717)), (long)var2_3);
    }

    public void 0(Object[] objectArray) {
        block7: {
            CallSite callSite;
            double d2;
            double d3;
            long l;
            long l2;
            long l3;
            double d4;
            2l l4;
            String string;
            block8: {
                double d5 = (Double)objectArray[3];
                string = (String)objectArray[1];
                l4 = (2l)objectArray[5];
                d4 = (Double)objectArray[4];
                double d6 = (Double)objectArray[2];
                l3 = (Long)objectArray[0];
                long l5 = l3 = a ^ l3;
                long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16718))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16719));
                l2 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16720))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16721));
                l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16722))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16723));
                long l7 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16724))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16725));
                long l8 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16726))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16727));
                d3 = (double)3h.c("A", (double)d6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16728)), (long)l3);
                d2 = (double)3h.c("A", (double)d5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16729)), (long)l3);
                0Z[] zArray = 3h.1();
                try {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l6;
                    objectArray2[0] = string;
                    if (3h.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16730)), (long)l3) == false) {
                        return;
                    }
                }
                catch (IllegalStateException illegalStateException) {
                    throw 3h.a(illegalStateException);
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l7;
                callSite = 3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16731)), (long)l3);
                try {
                    try {
                        if (zArray != null) break block7;
                        Object[] objectArray4 = new Object[6];
                        objectArray4[5] = d4;
                        objectArray4[4] = d4;
                        objectArray4[3] = d2;
                        objectArray4[2] = d3;
                        objectArray4[1] = l8;
                        objectArray4[0] = callSite;
                        if (3h.c("\u00e4", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16732)), (long)l3) != false) break block8;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                    return;
                }
                catch (IllegalStateException illegalStateException) {
                    throw 3h.a(illegalStateException);
                }
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l4;
            objectArray5[0] = l;
            Object[] objectArray6 = new Object[6];
            objectArray6[5] = 3h.c("\u00e4", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16733)), (long)l3);
            objectArray6[4] = d4;
            objectArray6[3] = d2;
            objectArray6[2] = l2;
            objectArray6[1] = d3;
            objectArray6[0] = string;
            3h.c("\u00e4", (Object)callSite, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16734)), (long)l3);
        }
    }

    public void 1a(Object[] objectArray) {
        int n = (Integer)objectArray[3];
        class_1799 class_17992 = (class_1799)objectArray[1];
        int n2 = (Integer)objectArray[0];
        int n3 = (Integer)objectArray[2];
        int n4 = (Integer)objectArray[4];
        int n5 = (Integer)objectArray[5];
        long l = ((long)n2 << 32 | (long)n4 << 48 >>> 32 | (long)n5 << 48 >>> 48) ^ a;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16735))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16736));
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = true;
        objectArray2[4] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3h.class, 218));
        objectArray2[3] = n;
        objectArray2[2] = n3;
        objectArray2[1] = class_17992;
        objectArray2[0] = l2;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16737)), (long)l);
    }

    public void 2Q(Object[] objectArray) {
        float f = ((Float)objectArray[4]).floatValue();
        long l = (Long)objectArray[0];
        class_1799 class_17992 = (class_1799)objectArray[1];
        boolean bl = (Boolean)objectArray[5];
        int n = (Integer)objectArray[2];
        int n2 = (Integer)objectArray[3];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16738))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16739));
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = false;
        objectArray2[6] = bl;
        objectArray2[5] = Float.valueOf(f);
        objectArray2[4] = (double)(( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3h.class, 219)) * f);
        objectArray2[3] = n2;
        objectArray2[2] = n;
        objectArray2[1] = class_17992;
        objectArray2[0] = l2;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16740)), (long)l);
    }

    public void 8s(Object[] objectArray) {
        class_1799 class_17992 = (class_1799)objectArray[0];
        int n = (Integer)objectArray[2];
        int n2 = (Integer)objectArray[3];
        int n3 = (Integer)objectArray[1];
        float f = ((Float)objectArray[4]).floatValue();
        long l = (Long)objectArray[5];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16741))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16742));
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = true;
        objectArray2[6] = true;
        objectArray2[5] = Float.valueOf(f);
        objectArray2[4] = (double)n2;
        objectArray2[3] = n;
        objectArray2[2] = n3;
        objectArray2[1] = class_17992;
        objectArray2[0] = l2;
        3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16743)), (long)l);
    }

    private void 2Y(Object[] objectArray) {
        block4: {
            CallSite callSite;
            long l;
            double d2;
            int n;
            boolean bl;
            long l2;
            boolean bl2;
            int n2;
            float f;
            class_1799 class_17992;
            block5: {
                class_17992 = (class_1799)objectArray[1];
                f = ((Float)objectArray[5]).floatValue();
                n2 = (Integer)objectArray[2];
                bl2 = (Boolean)objectArray[7];
                l2 = (Long)objectArray[0];
                bl = (Boolean)objectArray[6];
                n = (Integer)objectArray[3];
                d2 = (Double)objectArray[4];
                long l3 = l2 = a ^ l2;
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16744))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16745));
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16746))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16747));
                long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16748))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16749));
                0Z[] zArray = 3h.1();
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                callSite = 3h.c("\u00e4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16750)), (long)l2);
                try {
                    try {
                        if (zArray != null) break block4;
                        Object[] objectArray3 = new Object[6];
                        objectArray3[5] = d2;
                        objectArray3[4] = d2;
                        objectArray3[3] = (double)n;
                        objectArray3[2] = (double)n2;
                        objectArray3[1] = l5;
                        objectArray3[0] = callSite;
                        if (3h.c("\u00e4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16751)), (long)l2) != false) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                    return;
                }
                catch (IllegalStateException illegalStateException) {
                    throw 3h.a(illegalStateException);
                }
            }
            Object[] objectArray4 = new Object[9];
            objectArray4[8] = bl2;
            objectArray4[7] = bl;
            objectArray4[6] = Float.valueOf(f);
            objectArray4[5] = (int)d2;
            objectArray4[4] = n;
            objectArray4[3] = n2;
            objectArray4[2] = class_17992;
            objectArray4[1] = l;
            objectArray4[0] = 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16752)), (long)l2);
            3h.c("\u00e4", (Object)callSite, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16753)), (long)l2);
        }
    }

    private boolean 4(Object[] objectArray) {
        double d2;
        block43: {
            CallSite callSite;
            long l;
            long l2;
            long l3;
            long l4;
            long l5;
            5s s;
            long l6;
            block44: {
                double d3;
                0Z[] zArray;
                double d4;
                double d5;
                double d6;
                double d7;
                block41: {
                    block42: {
                        int n;
                        block40: {
                            block38: {
                                3h h;
                                block36: {
                                    block37: {
                                        d7 = (Double)objectArray[4];
                                        d6 = (Double)objectArray[3];
                                        d5 = (Double)objectArray[2];
                                        d4 = (Double)objectArray[5];
                                        l6 = (Long)objectArray[1];
                                        s = (5s)objectArray[0];
                                        long l7 = l6 = a ^ l6;
                                        l5 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16754))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16755));
                                        l4 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16756))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16757));
                                        l3 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16758))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16759));
                                        l2 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16760))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16761));
                                        l = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16762))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16763));
                                        zArray = 3h.1();
                                        try {
                                            try {
                                                h = this;
                                                if (zArray != null) break block36;
                                                if (3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16764)), (long)l6) != false) break block37;
                                            }
                                            catch (IllegalStateException illegalStateException) {
                                                throw 3h.a(illegalStateException);
                                            }
                                            Object[] objectArray2 = new Object[6];
                                            objectArray2[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1677);
                                            objectArray2[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1676);
                                            objectArray2[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1675);
                                            objectArray2[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1674);
                                            objectArray2[1] = l2;
                                            objectArray2[0] = false;
                                            3h.c("\u00e4", (Object)s, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16765)), (long)l6);
                                            return true;
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            throw 3h.a(illegalStateException);
                                        }
                                    }
                                    h = this;
                                }
                                callSite = 3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16766)), (long)l6)[3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16767)), (long)l6) - true];
                                try {
                                    block39: {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (zArray != null) break block38;
                                                                    Object[] objectArray3 = new Object[1];
                                                                    objectArray3[0] = l3;
                                                                    if (d5 + d7 <= 3h.c("\u00e4", (Object)callSite, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16768)), (long)l6)) break block39;
                                                                }
                                                                catch (IllegalStateException illegalStateException) {
                                                                    throw 3h.a(illegalStateException);
                                                                }
                                                                Object[] objectArray4 = new Object[1];
                                                                objectArray4[0] = l3;
                                                                Object[] objectArray5 = new Object[1];
                                                                objectArray5[0] = l5;
                                                                double d8 = d5 - (3h.c("\u00e4", (Object)callSite, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16769)), (long)l6) + 3h.c("\u00e4", (Object)callSite, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16770)), (long)l6));
                                                                n = d8 == 0.0 ? 0 : (d8 > 0.0 ? 1 : -1);
                                                                if (zArray != null) break block40;
                                                            }
                                                            catch (IllegalStateException illegalStateException) {
                                                                throw 3h.a(illegalStateException);
                                                            }
                                                            if (n >= 0) break block39;
                                                        }
                                                        catch (IllegalStateException illegalStateException) {
                                                            throw 3h.a(illegalStateException);
                                                        }
                                                        Object[] objectArray6 = new Object[1];
                                                        objectArray6[0] = l;
                                                        double d9 = d6 + d4 - 3h.c("\u00e4", (Object)callSite, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16771)), (long)l6);
                                                        n = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                                                        if (zArray != null) break block40;
                                                    }
                                                    catch (IllegalStateException illegalStateException) {
                                                        throw 3h.a(illegalStateException);
                                                    }
                                                    if (n <= 0) break block39;
                                                }
                                                catch (IllegalStateException illegalStateException) {
                                                    throw 3h.a(illegalStateException);
                                                }
                                                d3 = d6;
                                                if (l6 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16772)) || zArray != null) break block41;
                                            }
                                            catch (IllegalStateException illegalStateException) {
                                                throw 3h.a(illegalStateException);
                                            }
                                            Object[] objectArray7 = new Object[1];
                                            objectArray7[0] = l;
                                            Object[] objectArray8 = new Object[1];
                                            objectArray8[0] = l4;
                                            if (!(d3 >= 3h.c("\u00e4", (Object)callSite, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16773)), (long)l6) + 3h.c("\u00e4", (Object)callSite, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16774)), (long)l6))) break block42;
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            throw 3h.a(illegalStateException);
                                        }
                                    }
                                    3h h2 = this;
                                    3h.c("Z", (Object)h2, (int)(3h.c("\u00a4", (Object)h2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16775)), (long)l6) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16776)), (long)l6);
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw 3h.a(illegalStateException);
                                }
                            }
                            n = 0;
                        }
                        return n != 0;
                    }
                    d3 = d5;
                }
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                Object[] objectArray9 = new Object[1];
                                                objectArray9[0] = l3;
                                                double d10 = d3 - 3h.c("\u00e4", (Object)callSite, (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16777)), (long)l6);
                                                d2 = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                                                if (zArray != null) break block43;
                                                if (d2 < 0) break block44;
                                            }
                                            catch (IllegalStateException illegalStateException) {
                                                throw 3h.a(illegalStateException);
                                            }
                                            Object[] objectArray10 = new Object[1];
                                            objectArray10[0] = l;
                                            double d11 = d6 - 3h.c("\u00e4", (Object)callSite, (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16778)), (long)l6);
                                            d2 = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                                            if (zArray != null) break block43;
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            throw 3h.a(illegalStateException);
                                        }
                                        if (d2 < 0) break block44;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        throw 3h.a(illegalStateException);
                                    }
                                    Object[] objectArray11 = new Object[1];
                                    objectArray11[0] = l3;
                                    Object[] objectArray12 = new Object[1];
                                    objectArray12[0] = l5;
                                    double d12 = d5 + d7 - (3h.c("\u00e4", (Object)callSite, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16779)), (long)l6) + 3h.c("\u00e4", (Object)callSite, (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16780)), (long)l6));
                                    d2 = d12 == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
                                    if (zArray != null) break block43;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw 3h.a(illegalStateException);
                                }
                                if (d2 > 0) break block44;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw 3h.a(illegalStateException);
                            }
                            Object[] objectArray13 = new Object[1];
                            objectArray13[0] = l;
                            Object[] objectArray14 = new Object[1];
                            objectArray14[0] = l4;
                            double d13 = d6 + d4 - (3h.c("\u00e4", (Object)callSite, (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16781)), (long)l6) + 3h.c("\u00e4", (Object)callSite, (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16782)), (long)l6));
                            d2 = d13 == 0.0 ? 0 : (d13 < 0.0 ? -1 : 1);
                            if (zArray != null) break block43;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                        if (d2 > 0) break block44;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                    Object[] objectArray15 = new Object[6];
                    objectArray15[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1681);
                    objectArray15[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1680);
                    objectArray15[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1679);
                    objectArray15[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1678);
                    objectArray15[1] = l2;
                    objectArray15[0] = false;
                    3h.c("\u00e4", (Object)s, (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16783)), (long)l6);
                    return true;
                }
                catch (IllegalStateException illegalStateException) {
                    throw 3h.a(illegalStateException);
                }
            }
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l3;
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l;
            Object[] objectArray18 = new Object[1];
            objectArray18[0] = l5;
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l4;
            Object[] objectArray20 = new Object[6];
            objectArray20[5] = (double)3h.c("\u00e4", (Object)callSite, (Object)objectArray19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16787)), (long)l6);
            objectArray20[4] = (double)3h.c("\u00e4", (Object)callSite, (Object)objectArray18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16786)), (long)l6);
            objectArray20[3] = (double)3h.c("\u00e4", (Object)callSite, (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16785)), (long)l6);
            objectArray20[2] = (double)3h.c("\u00e4", (Object)callSite, (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16784)), (long)l6);
            objectArray20[1] = l2;
            objectArray20[0] = true;
            3h.c("\u00e4", (Object)s, (Object)objectArray20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16788)), (long)l6);
            d2 = 1.0;
        }
        return (boolean)d2;
    }

    private 2l 5(Object[] objectArray) {
        3h h;
        long l;
        long l2;
        long l3;
        2l l4;
        block4: {
            block5: {
                l4 = (2l)objectArray[1];
                l3 = (Long)objectArray[0];
                long l5 = l3 = a ^ l3;
                l2 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16789))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16790));
                l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16791))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16792));
                0Z[] zArray = 3h.1();
                try {
                    try {
                        h = this;
                        if (zArray != null) break block4;
                        if (!(3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16793)), (long)l3) >= ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1682)))) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                    return l4;
                }
                catch (IllegalStateException illegalStateException) {
                    throw 3h.a(illegalStateException);
                }
            }
            h = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = (int)((double)3h.c("\u00a4", (Object)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16798)), (long)l3) * 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16799)), (long)l3));
        objectArray3[3] = (int)3h.c("\u00a4", (Object)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16797)), (long)l3);
        objectArray3[2] = (int)3h.c("\u00a4", (Object)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16796)), (long)l3);
        objectArray3[1] = (int)3h.c("\u00a4", (Object)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16795)), (long)l3);
        objectArray3[0] = l2;
        return 3h.c("\u00e4", (Object)3h.c("\u00e4", (Object)h, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16794)), (long)l3), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16800)), (long)l3);
    }

    private int 5(Object[] objectArray) {
        CallSite callSite;
        int n;
        long l;
        block4: {
            double d2;
            Object object;
            block5: {
                block6: {
                    l = (Long)objectArray[0];
                    n = (Integer)objectArray[1];
                    l = a ^ l;
                    0Z[] zArray = 3h.1();
                    try {
                        try {
                            callSite = 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16801)), (long)l);
                            if (zArray != null) break block4;
                            object =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1683);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16802)) < l) break block5;
                            if (!(callSite >= object)) break block6;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 3h.a(illegalStateException);
                        }
                        return n;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                }
                d2 = n >>> 3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1856)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16803)) ^ l)) & 3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1857)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16804)) ^ l));
                object = 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16805)), (long)l);
            }
            callSite = d2 * object;
        }
        int n2 = (int)callSite;
        return n & 3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1858)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16806)) ^ l)) | n2 << 3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1859)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16807)) ^ l));
    }

    private 2l 4(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        CallSite callSite = 3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16808)), (long)l)[3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16809)), (long)l)];
        3h.c("Z", (Object)this, (int)(3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16810)), (long)l) + true & 3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1860)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16811)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16812)), (long)l);
        return callSite;
    }

    private 5s 5(Object[] objectArray) {
        3h h;
        long l;
        block4: {
            block5: {
                l = (Long)objectArray[0];
                l = a ^ l;
                0Z[] zArray = 3h.1();
                try {
                    try {
                        h = this;
                        if (zArray != null) break block4;
                        if (3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16813)), (long)l) < ((CallSite)3h.c("\u00a4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16814)), (long)l)).length) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 3h.a(illegalStateException);
                    }
                    throw new IllegalStateException((String)((Object)3h.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1861)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16815)) ^ l))));
                }
                catch (IllegalStateException illegalStateException) {
                    throw 3h.a(illegalStateException);
                }
            }
            h = this;
        }
        CallSite callSite = 3h.c("\u00a4", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16816)), (long)l);
        3h h2 = this;
        CallSite callSite2 = 3h.c("\u00a4", (Object)h2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16817)), (long)l);
        3h.c("Z", (Object)h2, (int)(callSite2 + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16818)), (long)l);
        return callSite[callSite2];
    }

    private static 2l 2(Object[] objectArray) {
        long l = (Long)objectArray[1];
        double d2 = (Double)objectArray[0];
        double d3 = (Double)objectArray[2];
        double d4 = (Double)objectArray[3];
        2l l2 = (2l)objectArray[4];
        long l3 = l = a ^ l;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16819))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16820));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16821))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16822));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l5;
        objectArray2[2] = Float.valueOf((float)d4);
        objectArray2[1] = Float.valueOf((float)d3);
        objectArray2[0] = Float.valueOf((float)(d2 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3h.class, 1684))));
        CallSite callSite = 3h.c("A", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16823)), (long)l);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = (int)3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1867)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16829)) ^ l));
        objectArray3[3] = callSite & 3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1866)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16828)) ^ l));
        objectArray3[2] = callSite >> 3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1864)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16826)) ^ l)) & 3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1865)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16827)) ^ l));
        objectArray3[1] = callSite >> 3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1862)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16824)) ^ l)) & 3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1863)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16825)) ^ l));
        objectArray3[0] = l4;
        return 3h.c("\u00e4", (Object)l2, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16830)), (long)l);
    }

    private static 1k[] 1(Object[] objectArray) {
        1k[] kArray;
        block4: {
            long l = (Long)objectArray[0];
            l = a ^ l;
            1k[] kArray2 = new 1k[3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1868)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16831)) ^ l))];
            try {
                for (int i = 0; i < kArray2.length; ++i) {
                    kArray = kArray2;
                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16832)) > l) {
                        kArray[i] = new 1k();
                        continue;
                    }
                    break block4;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw 3h.a(illegalStateException);
            }
            kArray = kArray2;
        }
        return kArray;
    }

    private static 5s[] 7(Object[] objectArray) {
        5s[] sArray;
        block4: {
            long l = (Long)objectArray[0];
            long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16833))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16834));
            5s[] sArray2 = new 5s[3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1869)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16835)) ^ l))];
            try {
                for (int i = 0; i < sArray2.length; ++i) {
                    sArray = sArray2;
                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16836)) > l) {
                        sArray[i] = new 5s(l2);
                        continue;
                    }
                    break block4;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw 3h.a(illegalStateException);
            }
            sArray = sArray2;
        }
        return sArray;
    }

    private static 2l[] 0(Object[] objectArray) {
        2l[] lArray;
        block4: {
            long l = (Long)objectArray[0];
            long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16837))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16838));
            int n = (int)(l2 >>> 48);
            int n2 = (int)(l2 << 16 >>> 48);
            int n3 = (int)(l2 << 32 >>> 32);
            2l[] lArray2 = new 2l[3h.b("o", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1870)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16839)) ^ l))];
            try {
                for (int i = 0; i < lArray2.length; ++i) {
                    lArray = lArray2;
                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16840)) > l) {
                        lArray[i] = new 2l((short)n, (char)n2, n3);
                        continue;
                    }
                    break block4;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw 3h.a(illegalStateException);
            }
            lArray = lArray2;
        }
        return lArray;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        3h.a = dev.krypton.d.a(-4606633925439418000L, 6694753462039367388L, MethodHandles.lookup().lookupClass()).a(256824488747205L);
                        var20 = 3h.a ^ 96727419786506L;
                        var22_1 = (var20 ^ 2381538008717081428L) & -3413032258270958465L;
                        3h.h = new Object[269];
                        3h.i = new String[269];
                        3h.a();
                        3h.d = new HashMap<K, V>(13);
                        3h.8(null);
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
                        var18_4 = new String[8];
                        var16_5 = 0;
                        var15_6 = "+{\u00933\u00a7V\u000e\u00b3\u00b8W\u00cb\u00062\u00f1\u00b3\u00a4LJ\u0090\u00c5 \u00eeFn\u0012\u00c3\u00cc'\u00bd\u00b5J\u000b\u000f\u00a8\u00b7\u00c5\u00a5\u00e1\u00834\u009eVd\u00c1*\u000e\u00ee9 \u001d\u00bdf#\u00ea\u00bc\u001a\u0011\u008dT\u00f4\u00bc\u0098\u00a6\u0083\u0010\u00fas$\u00b7\u00d5Cxy\u00f2\u00fc\u0010\u00a3`\u00ca\u00ab78V6[#\u0099\u00c8\u001b\u00ef\"H\u00f1\u00c3.i)?P \u00db\u00d5\f\u00be\u00d8\u00a9\u00a1l\u00c0\u00d5\u00af\u0013\u00f1\u00a8H\u00e0\u001b3f\u0007,\u00a9\u00c9\u00f3o7Eq\u00a7C\u00f6r\u00a0\u00ce\u00e96\u00cen(\u00a3\u00ad\u009d\u00c6d\u0083\u0001\u00d3L\u00f1Z\u00d2Q\u009b\u00a7o\u007fu\u00e8\u0080\u00f0\u00f5\u008b]1\u00fd\u00b0\u008b\u008fd\u00c5\u00fd\u00cd_0,\u00c7\u00a5]\u0011H\u00c8\u00f1h\u00d8\u00af\u00c9\u00da\u00b5\u00c60\u00a2'\u00be!\u0019oQf6\u00cf\u0093Jl\u0086\u00dc2m\r0\u0016\u009a6\u0086\n\u0010\u00fa\u0013\u008bs\u00ab\u00e2\u00bc\u009csS \u00fd\u00b5\u008e%\u00b8\u00a5H<\u00b2\u00e7\u00f7X\u00bb\u0015\u00d4G\u0080\u00cc|\u00c6\u00de\u0085\u00ff\u00f8WW\u0010\u00ca\u00b5\u00adL\u00ea\u00a0\u00eaQ\u0093-\u00f6l\u009c\u00ea\u00eeA";
                        var17_7 = "+{\u00933\u00a7V\u000e\u00b3\u00b8W\u00cb\u00062\u00f1\u00b3\u00a4LJ\u0090\u00c5 \u00eeFn\u0012\u00c3\u00cc'\u00bd\u00b5J\u000b\u000f\u00a8\u00b7\u00c5\u00a5\u00e1\u00834\u009eVd\u00c1*\u000e\u00ee9 \u001d\u00bdf#\u00ea\u00bc\u001a\u0011\u008dT\u00f4\u00bc\u0098\u00a6\u0083\u0010\u00fas$\u00b7\u00d5Cxy\u00f2\u00fc\u0010\u00a3`\u00ca\u00ab78V6[#\u0099\u00c8\u001b\u00ef\"H\u00f1\u00c3.i)?P \u00db\u00d5\f\u00be\u00d8\u00a9\u00a1l\u00c0\u00d5\u00af\u0013\u00f1\u00a8H\u00e0\u001b3f\u0007,\u00a9\u00c9\u00f3o7Eq\u00a7C\u00f6r\u00a0\u00ce\u00e96\u00cen(\u00a3\u00ad\u009d\u00c6d\u0083\u0001\u00d3L\u00f1Z\u00d2Q\u009b\u00a7o\u007fu\u00e8\u0080\u00f0\u00f5\u008b]1\u00fd\u00b0\u008b\u008fd\u00c5\u00fd\u00cd_0,\u00c7\u00a5]\u0011H\u00c8\u00f1h\u00d8\u00af\u00c9\u00da\u00b5\u00c60\u00a2'\u00be!\u0019oQf6\u00cf\u0093Jl\u0086\u00dc2m\r0\u0016\u009a6\u0086\n\u0010\u00fa\u0013\u008bs\u00ab\u00e2\u00bc\u009csS \u00fd\u00b5\u008e%\u00b8\u00a5H<\u00b2\u00e7\u00f7X\u00bb\u0015\u00d4G\u0080\u00cc|\u00c6\u00de\u0085\u00ff\u00f8WW\u0010\u00ca\u00b5\u00adL\u00ea\u00a0\u00eaQ\u0093-\u00f6l\u009c\u00ea\u00eeA".length();
                        var14_8 = 64;
                        var13_9 = -1;
lbl26:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_9;
                            v4 = var15_6.substring(v3, v3 + var14_8);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl31:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = 3h.a(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "l\u008b_\u0097\\5\u00d9\u001e\u0012'\u00f0\u0098\u000eSkL\u00bcV\u00c3z\u00b5:\u0006\u00876Z!\u0082b\u00f7\u0084\u0090\u00fd\u0001mT!F\u00bbp\u0018s\u00a8[\u00be\u008a\u00d7Q\u00f0\u00ee`O\u0016;/\u00d4Px1\u00c1\u00f2\u00e0\u00c8_\u00d9\u00ae\u008f\u00fe\u00e4\u0080\u00f37&\u00e5\u00c06\u00ba\u00fcb\u00c6\u00dbQo\u009c\u0081\u001fZ\u00cd\u00d8~\u00fb\"\u00b7{\u000f,\u00d7\u009e\u00d5\u00c8\u00ea\u00a7\u0081\u00a2-\t\u0099\u00e7\u00a9\u00fcLl\u00be\u00e8\u00e1'\u00ef:>\n\u00c9g5c\u00b0\u00f9;G\u00dd,\u00b3!\u00ca\u00c1\u0094R\u009f";
                            var17_7 = "l\u008b_\u0097\\5\u00d9\u001e\u0012'\u00f0\u0098\u000eSkL\u00bcV\u00c3z\u00b5:\u0006\u00876Z!\u0082b\u00f7\u0084\u0090\u00fd\u0001mT!F\u00bbp\u0018s\u00a8[\u00be\u008a\u00d7Q\u00f0\u00ee`O\u0016;/\u00d4Px1\u00c1\u00f2\u00e0\u00c8_\u00d9\u00ae\u008f\u00fe\u00e4\u0080\u00f37&\u00e5\u00c06\u00ba\u00fcb\u00c6\u00dbQo\u009c\u0081\u001fZ\u00cd\u00d8~\u00fb\"\u00b7{\u000f,\u00d7\u009e\u00d5\u00c8\u00ea\u00a7\u0081\u00a2-\t\u0099\u00e7\u00a9\u00fcLl\u00be\u00e8\u00e1'\u00ef:>\n\u00c9g5c\u00b0\u00f9;G\u00dd,\u00b3!\u00ca\u00c1\u0094R\u009f".length();
                            var14_8 = 56;
                            var13_9 = -1;
lbl40:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_9;
                                v4 = var15_6.substring(v6, v6 + var14_8);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl45:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = 3h.a(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_10 = var11_2.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl57:
                        // 1 sources

                        ** continue;
                    }
                }
                3h.b = var18_4;
                3h.c = new String[8];
                3h.g = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    v9 = v9;
                    v9[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[23];
                var3_14 = 0;
                var4_15 = "\u00f3q\u0007+j/\u00dc\u00fd\u0012s\u00f3\u0097e'\u0086\u0095\u00f7yn\u00ed\u00c4+\u00f5\u009bC\u008c\u001f\u008a\u0089Kyq\u0003\u00ea\u00dcCD\u00a7.3\u00d24v`\u00e9\u00b7bk\u00c9y\u00aa<D!I\u0006>\u0010(\u00e3\u00bcoJ\u00abG.Fr\r\u00d3\u00b16\u00b7\u0090\u00f2\u0015\u00adF\u00d6\u00e0\u00ad$\u00bc\u008a\t\u00c7\u00da\u0013\u0006\u00ec\u00bf\u0080\u00f0r4\u0087n\u008eIq\u008f\u0017\u0013o\u0096\u00e5\u001e\u0013\u00ef\u0080o\u0015\u001d\u00f4\u008b\u00c0\u0015\u00c3\u00d0\u00df\u009f\u00cd\u00e2\\ \u00ff#qGS\b\u00e1GS\u00cd\u00a4\u00b1\u00e0k!\u00ebd1%2T\u0003\u0082a\u00e9\u00187\u00cf\u00e3\u0001\u00f6\u00d9.\u00d1\u0017t\u00d1\u001e_\u0013\u0012\u009a\u00bd";
                var5_16 = "\u00f3q\u0007+j/\u00dc\u00fd\u0012s\u00f3\u0097e'\u0086\u0095\u00f7yn\u00ed\u00c4+\u00f5\u009bC\u008c\u001f\u008a\u0089Kyq\u0003\u00ea\u00dcCD\u00a7.3\u00d24v`\u00e9\u00b7bk\u00c9y\u00aa<D!I\u0006>\u0010(\u00e3\u00bcoJ\u00abG.Fr\r\u00d3\u00b16\u00b7\u0090\u00f2\u0015\u00adF\u00d6\u00e0\u00ad$\u00bc\u008a\t\u00c7\u00da\u0013\u0006\u00ec\u00bf\u0080\u00f0r4\u0087n\u008eIq\u008f\u0017\u0013o\u0096\u00e5\u001e\u0013\u00ef\u0080o\u0015\u001d\u00f4\u008b\u00c0\u0015\u00c3\u00d0\u00df\u009f\u00cd\u00e2\\ \u00ff#qGS\b\u00e1GS\u00cd\u00a4\u00b1\u00e0k!\u00ebd1%2T\u0003\u0082a\u00e9\u00187\u00cf\u00e3\u0001\u00f6\u00d9.\u00d1\u0017t\u00d1\u001e_\u0013\u0012\u009a\u00bd".length();
                var2_17 = 0;
                while (true) {
                    var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                    v10 = var6_13;
                    v11 = var3_14++;
                    v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[2] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl84:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "\u0083\u0087\u00ad\u00cd@\u0087\u008aX\u00b0}\u00a8\u00db\u0016\bp\u001d";
                    var5_16 = "\u0083\u0087\u00ad\u00cd@\u0087\u008aX\u00b0}\u00a8\u00db\u0016\bp\u001d".length();
                    var2_17 = 0;
                    while (true) {
                        var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                        v10 = var6_13;
                        v11 = var3_14++;
                        v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[2] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl97:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    break block21;
                    break;
                }
            }
            var8_19 = v12;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            v14 = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[2] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl110:
                // 1 sources

                ** continue;
            }
        }
        3h.e = var6_13;
        3h.f = new Integer[23];
        3h.9l = (int)3h.b("o", (int)3703, (long)(var20 ^ 6383608654860747603L));
        3h.9O = (int)3h.b("o", (int)3703, (long)(var20 ^ 6383608654860747603L));
        3h.9W = (int)3h.b("o", (int)27813, (long)(var20 ^ 4301969209913794944L));
        3h.9u = (int)3h.b("o", (int)3703, (long)(var20 ^ 6383608654860747603L));
        3h.0 = (int)3h.b("o", (int)13519, (long)(var20 ^ 4907420538300250597L));
        3h.5 = new 3h(var22_1);
    }

    public static void 8(0Z[] zArray) {
        9S = zArray;
    }

    public static 0Z[] 1() {
        return 9S;
    }

    private static IllegalStateException a(IllegalStateException illegalStateException) {
        return illegalStateException;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1871)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16841))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1872));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8942)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8943)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8944), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8945));
            3h.c[n2] = 3h.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 3h.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8946)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8947)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8948)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16842))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1873));
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8949)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8950)), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8951), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1874))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1875))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1876))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1877));
            3h.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 3h.b(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8952)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8953)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8954)) + methodType.toString(), exception);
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
            case 0 -> 45;
            case 1 -> 26;
            case 2 -> 53;
            case 3 -> 8;
            case 4 -> 17;
            case 5 -> 61;
            case 6 -> 19;
            case 7 -> 44;
            case 8 -> 57;
            case 9 -> 2;
            case 10 -> 42;
            case 11 -> 39;
            case 12 -> 29;
            case 13 -> 15;
            case 14 -> 55;
            case 15 -> 6;
            case 16 -> 18;
            case 17 -> 56;
            case 18 -> 4;
            case 19 -> 1;
            case 20 -> 54;
            case 21 -> 11;
            case 22 -> 38;
            case 23 -> 59;
            case 24 -> 46;
            case 25 -> 60;
            case 26 -> 35;
            case 27 -> 51;
            case 28 -> 3;
            case 29 -> 12;
            case 30 -> 30;
            case 31 -> 25;
            case 32 -> 33;
            case 33 -> 31;
            case 34 -> 41;
            case 35 -> 13;
            case 36 -> 47;
            case 37 -> 48;
            case 38 -> 34;
            case 39 -> 58;
            case 40 -> 9;
            case 41 -> 5;
            case 42 -> 27;
            case 43 -> 10;
            case 44 -> 40;
            case 45 -> 36;
            case 46 -> 7;
            case 47 -> 32;
            case 48 -> 52;
            case 49 -> 50;
            case 50 -> 43;
            case 51 -> 21;
            case 52 -> 63;
            case 53 -> 22;
            case 54 -> 62;
            case 55 -> 16;
            case 56 -> 0;
            case 57 -> 37;
            case 58 -> 14;
            case 59 -> 24;
            case 60 -> 49;
            case 61 -> 23;
            case 62 -> 20;
            default -> 28;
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
        3h.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8955);
        objectArray[1] = Double.TYPE;
        3h.i[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8956);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8957);
        objectArray[3] = Void.TYPE;
        3h.i[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8958);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8959);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8960);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8961);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8962);
        objectArray[8] = Integer.TYPE;
        3h.i[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8963);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8964);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8965);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8966);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8967);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8968);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8969);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8970);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8971);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8972);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8973);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8974);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8975);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8976);
        objectArray[22] = Boolean.TYPE;
        3h.i[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8977);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8978);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8979);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8980);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8981);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8982);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8983);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8984);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8985);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8986);
        objectArray[32] = Long.TYPE;
        3h.i[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8987);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8988);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8989);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8990);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8991);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8992);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8993);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8994);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8995);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8996);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8997);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8998);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 8999);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9000);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9001);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9002);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9003);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9004);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9005);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9006);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9007);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9008);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9009);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9010);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9011);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9012);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9013);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9014);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9015);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9016);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9017);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9018);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9019);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9020);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9021);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9022);
        objectArray[68] = Float.TYPE;
        3h.i[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9023);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9024);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9025);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9026);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9027);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9028);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9029);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9030);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9031);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9032);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9033);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9034);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9035);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9036);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9037);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9038);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9039);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9040);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9041);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9042);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9043);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9044);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9045);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9046);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9047);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9048);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9049);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9050);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9051);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9052);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9053);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9054);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9055);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9056);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9057);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9058);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9059);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9060);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9061);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9062);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9063);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9064);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9065);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9066);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9067);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9068);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9069);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9070);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9071);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9072);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9073);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9074);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9075);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9076);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9077);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9078);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9079);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9080);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9081);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9082);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9083);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9084);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9085);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9086);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9087);
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9088);
        objectArray[134] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9089);
        objectArray[135] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9090);
        objectArray[136] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9091);
        objectArray[137] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9092);
        objectArray[138] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9093);
        objectArray[139] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9094);
        objectArray[140] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9095);
        objectArray[141] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9096);
        objectArray[142] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9097);
        objectArray[143] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9098);
        objectArray[144] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9099);
        objectArray[145] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9100);
        objectArray[146] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9101);
        objectArray[147] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9102);
        objectArray[148] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9103);
        objectArray[149] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9104);
        objectArray[150] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9105);
        objectArray[151] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9106);
        objectArray[152] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9107);
        objectArray[153] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9108);
        objectArray[154] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9109);
        objectArray[155] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9110);
        objectArray[156] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9111);
        objectArray[157] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9112);
        objectArray[158] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9113);
        objectArray[159] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9114);
        objectArray[160] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9115);
        objectArray[161] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9116);
        objectArray[162] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9117);
        objectArray[163] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9118);
        objectArray[164] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9119);
        objectArray[165] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9120);
        objectArray[166] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9121);
        objectArray[167] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9122);
        objectArray[168] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9123);
        objectArray[169] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9124);
        objectArray[170] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9125);
        objectArray[171] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9126);
        objectArray[172] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9127);
        objectArray[173] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9128);
        objectArray[174] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9129);
        objectArray[175] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9130);
        objectArray[176] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9131);
        objectArray[177] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9132);
        objectArray[178] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9133);
        objectArray[179] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9134);
        objectArray[180] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9135);
        objectArray[181] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9136);
        objectArray[182] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9137);
        objectArray[183] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9138);
        objectArray[184] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9139);
        objectArray[185] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9140);
        objectArray[186] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9141);
        objectArray[187] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9142);
        objectArray[188] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9143);
        objectArray[189] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9144);
        objectArray[190] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9145);
        objectArray[191] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9146);
        objectArray[192] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9147);
        objectArray[193] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9148);
        objectArray[194] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9149);
        objectArray[195] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9150);
        objectArray[196] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9151);
        objectArray[197] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9152);
        objectArray[198] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9153);
        objectArray[199] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9154);
        objectArray[200] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9155);
        objectArray[201] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9156);
        objectArray[202] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9157);
        objectArray[203] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9158);
        objectArray[204] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9159);
        objectArray[205] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9160);
        objectArray[206] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9161);
        objectArray[207] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9162);
        objectArray[208] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9163);
        objectArray[209] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9164);
        objectArray[210] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9165);
        objectArray[211] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9166);
        objectArray[212] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9167);
        objectArray[213] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9168);
        objectArray[214] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9169);
        objectArray[215] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9170);
        objectArray[216] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9171);
        objectArray[217] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9172);
        objectArray[218] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9173);
        objectArray[219] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9174);
        objectArray[220] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9175);
        objectArray[221] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9176);
        objectArray[222] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9177);
        objectArray[223] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9178);
        objectArray[224] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9179);
        objectArray[225] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9180);
        objectArray[226] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9181);
        objectArray[227] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9182);
        objectArray[228] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9183);
        objectArray[229] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9184);
        objectArray[230] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9185);
        objectArray[231] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9186);
        objectArray[232] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9187);
        objectArray[233] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9188);
        objectArray[234] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9189);
        objectArray[235] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9190);
        objectArray[236] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9191);
        objectArray[237] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9192);
        objectArray[238] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9193);
        objectArray[239] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9194);
        objectArray[240] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9195);
        objectArray[241] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9196);
        objectArray[242] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9197);
        objectArray[243] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9198);
        objectArray[244] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9199);
        objectArray[245] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9200);
        objectArray[246] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9201);
        objectArray[247] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9202);
        objectArray[248] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9203);
        objectArray[249] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9204);
        objectArray[250] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9205);
        objectArray[251] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9206);
        objectArray[252] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9207);
        objectArray[253] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9208);
        objectArray[254] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9209);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1878)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9210);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1879)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9211);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1880)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9212);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1881)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9213);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1882)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9214);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1883)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9215);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1884)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9216);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1885)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9217);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1886)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9218);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1887)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9219);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1888)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9220);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1889)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9221);
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1890)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9222);
        Object[] objectArray2 = objectArray;
        objectArray[ /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3h.class, 1891)] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9223);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 3h.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                3h.h[n] = clazz = Class.forName(i[n]);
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
        Field field = 3h.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 3h.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 3h.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = 3h.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 3h.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 3h.a(clazz3, string2, clazz2)) != null) {
                    3h.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 3h.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        3h.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9224))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 3h.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16843), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9225)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 3h.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 3h.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 3h.a(l, l2);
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
                clazz3 = 3h.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 3h.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 3h.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        3h.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9226))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 3h.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16844), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 3h.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        3h.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9227))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 3h.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3h.class, 16845), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9228)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9229));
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
            if (c == '\u00a4' || c == 'Z' || c == 's' || c == 'h') {
                field = 3h.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'Z' ? lookup.findSetter(clazz, string2, clazz2) : (c == 's' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 3h.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e4' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'A' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9230)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9231)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9232)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 3h.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9233)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9234)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3h.class, 9235)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(3h.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(3h.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(3h.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

