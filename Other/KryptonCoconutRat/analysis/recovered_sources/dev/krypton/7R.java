/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0M;
import dev.krypton.0Z;
import dev.krypton.14;
import dev.krypton.2l;
import dev.krypton.4p;
import dev.krypton.7F;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.Key;
import java.util.HashMap;
import java.util.LinkedHashMap;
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
public class 7R
implements 0M {
    private static final int[] 0;
    public final 4p 2;
    private final ByteBuffer 5;
    private final LinkedHashMap 3;
    private final 2l 9;
    private boolean 6;
    private double 1;
    private double 8;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;
    private static final Object[] k;
    private static final String[] l;
    private static transient /* synthetic */ String OmNuBrZfim = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 7R(long l, 4p p) {
        block7: {
            CallSite callSite;
            block8: {
                long l2 = l = a ^ l;
                long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43609))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43610));
                long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43611))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43612));
                long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43613))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43614));
                this.3 = new LinkedHashMap((int)7R.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5163)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43615)) ^ l)),  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7R.class, 809), true);
                this.9 = new 2l(0, 0, 0, 0, l5);
                String string = 14.0();
                7R.d("\u00c5", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2493)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43616)), (long)l);
                7R.d("\u00c5", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2494)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43617)), (long)l);
                this.2 = p;
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l3;
                objectArray2[0] = 7R.d("\u00ef", (Object)p, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43618)), (long)l);
                callSite = 7R.d("G", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43619)), (long)l);
                try {
                    try {
                        if (string != null) break block7;
                        if (((CallSite)callSite).length != 0) break block8;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw 7R.a(illegalArgumentException);
                    }
                    throw new IllegalArgumentException((String)((Object)7R.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5164)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43620)) ^ l))));
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw 7R.a(illegalArgumentException);
                }
            }
            this.5 = 7R.d("\u00ef", (Object)7R.d("\u00ef", (Object)7R.d("G", (int)((CallSite)callSite).length, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43621)), (long)l), (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43622)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43623)), (long)l);
        }
        try {
            if (0Z.5() == null) {
                14.4( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26483));
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw 7R.a(illegalArgumentException);
        }
    }

    /*
     * Unable to fully structure code
     */
    private 7F 1(Object[] var1_1) {
        block14: {
            block15: {
                block11: {
                    var2_2 = (Long)var1_1[0];
                    var4_3 = (Double)var1_1[1];
                    v0 = var2_2 = 7R.a ^ var2_2;
                    var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43624))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43625));
                    var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43626))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43627));
                    v1 = new Object[1];
                    v1[0] = var6_4;
                    var11_6 = 7R.d("G", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2495)), (double)7R.d("G", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2496)), (double)(( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2497)) * var4_3 * 7R.d("G", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43628)), (long)var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43629)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43630)), (long)var2_2);
                    var13_7 = 7R.d("n", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43631)), (long)var2_2)[((CallSite)7R.d("n", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43632)), (long)var2_2)).length - 1];
                    var14_8 = 7R.d("n", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43633)), (long)var2_2);
                    var10_9 = 14.0();
                    var15_10 = ((CallSite)var14_8).length;
                    var16_12 = 0;
                    while (var16_12 < var15_10) {
                        block12: {
                            block13: {
                                v2 = var14_8;
                                if (var10_9 != null) break block11;
                                var17_13 = v2[var16_12];
                                try {
                                    v3 = var10_9;
                                    if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43634))) break block12;
                                    if (v3 != null) break block13;
                                    if (var11_6 <= (double)var17_13) {
                                    }
                                    ** GOTO lbl34
                                }
                                catch (IllegalArgumentException v4) {
                                    throw 7R.a(v4);
                                }
                                var13_7 = var17_13;
                                if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43635))) break block13;
                                try {
                                    if (var10_9 == null) break;
lbl34:
                                    // 2 sources

                                    ++var16_12;
                                }
                                catch (IllegalArgumentException v5) {
                                    throw 7R.a(v5);
                                }
                            }
                            v3 = var10_9;
                        }
                        if (v3 == null) continue;
                    }
                    v2 = this;
                    if (var2_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43636))) {
                        v2 = 7R.d("\u00ef", (Object)7R.d("h", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43637)), (long)var2_2), (Object)7R.d("G", (int)var13_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43638)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43639)), (long)var2_2);
                    }
                }
                var14_8 = (7F)v2;
                try {
                    try {
                        v6 = var14_8;
                        if (var10_9 != null) break block14;
                        if (v6 == null) break block15;
                    }
                    catch (IllegalArgumentException v7) {
                        throw 7R.a(v7);
                    }
                    return var14_8;
                }
                catch (IllegalArgumentException v8) {
                    throw 7R.a(v8);
                }
            }
            v6 = new 7F(var8_5, (ByteBuffer)7R.d("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43640)), (long)var2_2), (int)var13_7);
        }
        var15_11 = v6;
        7R.d("\u00ef", (Object)7R.d("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43641)), (long)var2_2), (Object)7R.d("G", (int)var13_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43642)), (long)var2_2), (Object)var15_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43643)), (long)var2_2);
        return var15_11;
    }

    /*
     * Unable to fully structure code
     */
    public void 4(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var4_3 = ((var2_2 = 7R.a ^ var2_2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43644))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43645));
        var6_4 = 14.0();
        for (var7_5 = 0; var7_5 < ((CallSite)7R.d("n", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43646)), (long)var2_2)).length - 1; ++var7_5) {
            block8: {
                var8_6 = 7R.d("n", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43647)), (long)var2_2)[var7_5];
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43648)) < var2_2) continue;
                v0 = 7R.d("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43649)), (long)var2_2);
                v1 = var8_6;
                if (var6_4 != null) ** GOTO lbl26
                try {
                    if (7R.d("\u00ef", (Object)v0, (Object)7R.d("G", (int)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43650)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43651)), (long)var2_2) != false) {
                        continue;
                    }
                    break block8;
                    catch (RuntimeException v2) {
                        throw 7R.a(v2);
                    }
                }
                catch (RuntimeException v3) {
                    throw 7R.a(v3);
                }
            }
            try {
                v0 = 7R.d("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43652)), (long)var2_2);
                v1 = var8_6;
lbl26:
                // 2 sources

                7R.d("\u00ef", (Object)v0, (Object)7R.d("G", (int)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43653)), (long)var2_2), (Object)new 7F(var4_3, (ByteBuffer)7R.d("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43654)), (long)var2_2), (int)var8_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43655)), (long)var2_2);
                continue;
            }
            catch (RuntimeException var9_7) {
                7R.d("\u00ef", (Object)7R.d("n", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43656)), (long)var2_2), (Object)7R.d("\u00ef", (Object)7R.d("\u00ef", (Object)7R.d("\u00ef", (Object)7R.d("\u00ef", (Object)7R.d("\u00ef", (Object)new StringBuilder(), (Object)7R.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5165)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43657)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43658)), (long)var2_2), (int)var8_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43659)), (long)var2_2), (Object)7R.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5166)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43660)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43661)), (long)var2_2), (Object)7R.d("\u00ef", (Object)var9_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43662)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43663)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43664)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43665)), (long)var2_2);
            }
            if (var6_4 == null) continue;
        }
    }

    @Override
    public void 6(Object[] objectArray) {
        long l = (Long)objectArray[1];
        7R.d("\u00c5", (Object)this, (double)7R.d("G", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2498)), (double)7R.d("G", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2499)), (double)((Double)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43666)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43667)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43668)), (long)l);
    }

    @Override
    public void 0(Object[] objectArray) {
        long l = (Long)objectArray[1];
        String string = 14.0();
        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43669)) >= l) {
            7R r2;
            block5: {
                block6: {
                    try {
                        try {
                            r2 = this;
                            if (string != null) break block5;
                            if (7R.d("h", (Object)r2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43670)), (long)l) == false) break block6;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw 7R.a(illegalArgumentException);
                        }
                        throw new IllegalStateException((String)((Object)7R.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5167)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43671)) ^ l))));
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw 7R.a(illegalArgumentException);
                    }
                }
                7R.d("\u00c5", (Object)this, (double)((Double)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43672)), (long)l);
                r2 = this;
            }
            7R.d("\u00c5", (Object)r2, (boolean)7R.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5168)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43673)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43674)), (long)l);
        }
    }

    @Override
    public double 2(Object[] objectArray) {
        CallSite callSite;
        long l;
        boolean bl;
        long l2;
        String string;
        block9: {
            CallSite callSite2;
            block10: {
                String string2;
                block8: {
                    string = (String)objectArray[0];
                    l2 = (Long)objectArray[3];
                    bl = (Boolean)objectArray[2];
                    l = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43675))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43676));
                    string2 = 14.0();
                    callSite = 7R.d("G", (int)0, (int)7R.d("G", (int)7R.d("\u00ef", string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43677)), (long)l2), (int)((Integer)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43678)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43679)), (long)l2);
                    try {
                        callSite2 = callSite;
                        if (string2 != null) break block8;
                        if (callSite2 <= 0) break block9;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw 7R.a(illegalArgumentException);
                    }
                    callSite2 = callSite;
                }
                try {
                    try {
                        String string3 = string2;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43680)) > l2) {
                            if (string3 != null) break block10;
                            string3 = string;
                        }
                        if (callSite2 >= 7R.d("\u00ef", string3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43681)), (long)l2)) break block9;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw 7R.a(illegalArgumentException);
                    }
                    callSite2 = 7R.d("G", (char)7R.d("\u00ef", string, (int)(callSite - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43682)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43683)), (long)l2);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw 7R.a(illegalArgumentException);
                }
            }
            if (callSite2 != false) {
                --callSite;
            }
        }
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = (double)7R.d("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43685)), (long)l2);
        objectArray2[2] = bl;
        objectArray2[1] = l;
        objectArray2[0] = 7R.d("\u00ef", string, (int)0, (int)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43684)), (long)l2);
        return (double)7R.d("\u00ef", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43686)), (long)l2);
    }

    @Override
    public double 7(Object[] objectArray) {
        Object object;
        reference v9;
        block17: {
            block18: {
                String string;
                long l;
                long l2;
                long l3;
                long l4;
                String string2;
                double d2;
                long l5;
                boolean bl;
                block19: {
                    double d3;
                    block16: {
                        block15: {
                            Object object2;
                            block14: {
                                bl = (Boolean)objectArray[2];
                                l5 = (Long)objectArray[1];
                                d2 = (Double)objectArray[3];
                                string2 = (String)objectArray[0];
                                long l6 = l5;
                                l4 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43687))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43688));
                                l3 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43689))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43690));
                                l2 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43691))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43692));
                                l = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43693))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43694));
                                string = 14.0();
                                try {
                                    try {
                                        try {
                                            object2 = 7R.d("\u00ef", string2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43695)), (long)l5);
                                            if (string != null) break block14;
                                            if (object2 != false) break block15;
                                        }
                                        catch (IllegalArgumentException illegalArgumentException) {
                                            throw 7R.a(illegalArgumentException);
                                        }
                                        d3 = d2;
                                        if (string != null) break block16;
                                    }
                                    catch (IllegalArgumentException illegalArgumentException) {
                                        throw 7R.a(illegalArgumentException);
                                    }
                                    double d4 = d3 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2500));
                                    object2 = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                                }
                                catch (IllegalArgumentException illegalArgumentException) {
                                    throw 7R.a(illegalArgumentException);
                                }
                            }
                            if (object2 > 0) break block19;
                        }
                        d3 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2501);
                    }
                    return d3;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l4;
                objectArray2[0] = string2;
                CallSite callSite = 7R.d("G", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43696)), (long)l5);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = d2;
                objectArray3[0] = l3;
                CallSite callSite2 = 7R.d("\u00ef", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43697)), (long)l5);
                try {
                    try {
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = callSite;
                        objectArray4[0] = l;
                        v9 = 7R.d("\u00ef", (Object)callSite2, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43698)), (long)l5);
                        object =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2502);
                        double d5 = d2;
                        if (l5 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43699))) {
                            object = object * d5;
                            if (string != null) break block17;
                            Object[] objectArray5 = new Object[1];
                            objectArray5[0] = l2;
                            d5 = (double)7R.d("\u00ef", (Object)7R.d("h", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43700)), (long)l5), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43701)), (long)l5);
                        }
                        v9 = v9 * (object / d5);
                        if (!bl) break block18;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw 7R.a(illegalArgumentException);
                    }
                    object = 7R.d("G", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2503)), (double)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43702)), (long)l5);
                    break block17;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw 7R.a(illegalArgumentException);
                }
            }
            object =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2504);
        }
        return (double)(v9 + object);
    }

    @Override
    public double 1(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[2];
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        int n3 = (Integer)objectArray[3];
        long l = (long)n << 48 | (long)n2 << 32 >>> 16 | (long)n3 << 48 >>> 48;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43703))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43704));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = (double)7R.d("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43705)), (long)l);
        objectArray2[0] = bl;
        return (double)7R.d("\u00ef", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43706)), (long)l);
    }

    @Override
    public double 8(Object[] objectArray) {
        double d2 = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43707))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43708));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43709))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43710));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43711))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43712));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = d2;
        objectArray2[0] = l3;
        CallSite callSite = 7R.d("\u00ef", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43713)), (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l5;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l4;
        return (double)(7R.d("\u00ef", (Object)7R.d("h", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43714)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43715)), (long)l) * (( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2505)) * d2 / (double)7R.d("\u00ef", (Object)7R.d("h", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43716)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43717)), (long)l)));
    }

    @Override
    public double 9(Object[] objectArray) {
        String string = (String)objectArray[1];
        double d2 = (Double)objectArray[2];
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43718))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43719));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43720))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43721));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43722))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43723));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43724))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43725));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = d2;
        objectArray2[0] = l4;
        CallSite callSite = 7R.d("\u00ef", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43726)), (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l3;
        objectArray3[0] = string;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l5;
        objectArray4[0] = 7R.d("G", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43728)), (long)l);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l6;
        return (double)(7R.d("\u00ef", (Object)7R.d("h", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43727)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43729)), (long)l) * (( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2506)) * d2 / (double)7R.d("\u00ef", (Object)7R.d("h", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43730)), (long)l), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43731)), (long)l)));
    }

    @Override
    public double 4(Object[] objectArray) {
        Object object;
        double d2;
        block5: {
            block6: {
                boolean bl = (Boolean)objectArray[0];
                long l = (Long)objectArray[2];
                double d3 = (Double)objectArray[1];
                String string = 14.0();
                try {
                    try {
                        d2 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2507);
                        if (l <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43732))) {
                            object = d3;
                            if (string != null) break block5;
                            d2 = d2 * object;
                        }
                        if (!bl) break block6;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw 7R.a(illegalArgumentException);
                    }
                    object = 7R.d("G", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2508)), (double)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43733)), (long)l);
                    break block5;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw 7R.a(illegalArgumentException);
                }
            }
            object =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2509);
        }
        return d2 + object;
    }

    @Override
    public double 4S(Object[] objectArray) {
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        String string = (String)objectArray[0];
        boolean bl = (Boolean)objectArray[5];
        long l = (Long)objectArray[3];
        2l l2 = (2l)objectArray[4];
        long l3 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43734))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43735));
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = (double)7R.d("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43736)), (long)l);
        objectArray2[5] = l3;
        objectArray2[4] = bl;
        objectArray2[3] = l2;
        objectArray2[2] = d3;
        objectArray2[1] = d2;
        objectArray2[0] = string;
        return (double)7R.d("\u00ef", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43737)), (long)l);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    @Override
    public double 9Y(Object[] objectArray) {
        CallSite callSite;
        block41: {
            Object object;
            String string;
            long l;
            long l2;
            long l3;
            long l4;
            long l5;
            long l6;
            long l7;
            long l8;
            boolean bl;
            String string2;
            2l l9;
            double d2;
            double d3;
            long l10;
            double d4;
            block35: {
                Object object2;
                block36: {
                    block33: {
                        block34: {
                            double d5;
                            block32: {
                                block31: {
                                    Object object3;
                                    block30: {
                                        block42: {
                                            d4 = (Double)objectArray[6];
                                            l10 = (Long)objectArray[5];
                                            d3 = (Double)objectArray[2];
                                            d2 = (Double)objectArray[1];
                                            l9 = (2l)objectArray[3];
                                            string2 = (String)objectArray[0];
                                            bl = (Boolean)objectArray[4];
                                            long l11 = l10;
                                            l8 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43738))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43739));
                                            l7 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43740))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43741));
                                            l6 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43742))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43743));
                                            l5 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43744))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43745));
                                            l4 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43746))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43747));
                                            l3 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43748))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43749));
                                            l2 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43750))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43751));
                                            l = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43752))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43753));
                                            string = 14.0();
                                            object3 = 7R.d("\u00ef", string2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43754)), (long)l10);
                                            if (string != null) break block30;
                                            if (object3 != false) break block31;
                                            break block42;
                                            catch (IllegalArgumentException illegalArgumentException) {
                                                throw 7R.a(illegalArgumentException);
                                            }
                                        }
                                        try {
                                            block43: {
                                                d5 = d4;
                                                if (string != null) break block32;
                                                break block43;
                                                catch (IllegalArgumentException illegalArgumentException) {
                                                    throw 7R.a(illegalArgumentException);
                                                }
                                            }
                                            double d6 = d5 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2510));
                                            object3 = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
                                        }
                                        catch (IllegalArgumentException illegalArgumentException) {
                                            throw 7R.a(illegalArgumentException);
                                        }
                                    }
                                    if (object3 <= 0) break block31;
                                    try {
                                        block44: {
                                            object2 = 7R.d("h", (Object)l9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43755)), (long)l10);
                                            if (l10 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43756)) || string != null) break block33;
                                            break block44;
                                            catch (IllegalArgumentException illegalArgumentException) {
                                                throw 7R.a(illegalArgumentException);
                                            }
                                        }
                                        if (object2 > 0) break block34;
                                    }
                                    catch (IllegalArgumentException illegalArgumentException) {
                                        throw 7R.a(illegalArgumentException);
                                    }
                                }
                                d5 = d2;
                            }
                            return d5;
                        }
                        object2 = 7R.d("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43757)), (long)l10);
                    }
                    try {
                        if (string != null) break block35;
                        if (object2 != false) break block36;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw 7R.a(illegalArgumentException);
                    }
                    object2 = true;
                    break block35;
                }
                object2 = object = (Object)false;
            }
            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43758)) >= l10) {
                try {
                    if (object != false) {
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l7;
                        7R.d("\u00ef", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43759)), (long)l10);
                    }
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw 7R.a(illegalArgumentException);
                }
            }
            try {
                Object object4;
                CallSite callSite2;
                block37: {
                    block38: {
                        CallSite callSite3;
                        block39: {
                            block40: {
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = d4;
                                objectArray3[0] = l4;
                                callSite2 = 7R.d("\u00ef", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43760)), (long)l10);
                                object4 = string;
                                if (l10 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43761))) break block37;
                                if (object4 != null) break block38;
                                try {
                                    block45: {
                                        callSite3 = callSite2;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43762)) < l10) break block39;
                                        if (7R.d("h", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43763)), (long)l10) != false) break block40;
                                        break block45;
                                        catch (IllegalArgumentException illegalArgumentException) {
                                            throw 7R.a(illegalArgumentException);
                                        }
                                    }
                                    Object[] objectArray4 = new Object[1];
                                    objectArray4[0] = l3;
                                    7R.d("\u00ef", (Object)7R.d("h", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43764)), (long)l10), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43765)), (long)l10);
                                    7R.d("\u00c5", (Object)callSite2, (boolean)7R.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5169)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43766)) ^ l10)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43767)), (long)l10);
                                }
                                catch (IllegalArgumentException illegalArgumentException) {
                                    throw 7R.a(illegalArgumentException);
                                }
                            }
                            callSite3 = callSite2;
                        }
                        7R.d("\u00c5", (Object)7R.d("h", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43768)), (long)l10), (double)7R.d("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43769)), (long)l10), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43770)), (long)l10);
                    }
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l8;
                    objectArray5[0] = string2;
                    object4 = 7R.d("G", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43771)), (long)l10);
                }
                String string3 = object4;
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l2;
                double d7 = ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2511)) * d4 / (double)7R.d("\u00ef", (Object)7R.d("h", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43772)), (long)l10), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43773)), (long)l10);
                if (bl) {
                    callSite = 7R.d("G", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2512)), (double)d4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43774)), (long)l10);
                    Object[] objectArray7 = new Object[5];
                    objectArray7[4] = (int)((double)7R.d("h", (Object)l9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43778)), (long)l10) * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2513)));
                    objectArray7[3] = 0;
                    objectArray7[2] = 0;
                    objectArray7[1] = 0;
                    objectArray7[0] = l6;
                    Object[] objectArray8 = new Object[7];
                    objectArray8[6] = d7;
                    objectArray8[5] = 7R.d("\u00ef", (Object)7R.d("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43777)), (long)l10), (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43779)), (long)l10);
                    objectArray8[4] = d3 + callSite;
                    objectArray8[3] = d2 + callSite;
                    objectArray8[2] = string3;
                    objectArray8[1] = l5;
                    objectArray8[0] = 7R.d("h", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43776)), (long)l10);
                    7R.d("\u00ef", (Object)7R.d("h", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43775)), (long)l10), (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43780)), (long)l10);
                }
                Object[] objectArray9 = new Object[7];
                objectArray9[6] = d7;
                objectArray9[5] = l9;
                objectArray9[4] = d3;
                objectArray9[3] = d2;
                objectArray9[2] = string3;
                objectArray9[1] = l5;
                objectArray9[0] = 7R.d("h", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43782)), (long)l10);
                callSite = 7R.d("\u00ef", (Object)7R.d("h", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43781)), (long)l10), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43783)), (long)l10);
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43784)) <= l10) break block41;
            }
            catch (Throwable throwable) {
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43786)) > l10) {
                    try {
                        if (object != false) {
                            Object[] objectArray10 = new Object[1];
                            objectArray10[0] = l;
                            7R.d("\u00ef", (Object)this, (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43787)), (long)l10);
                        }
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw 7R.a(illegalArgumentException);
                    }
                }
                throw throwable;
            }
            try {
                if (object != false) {
                    Object[] objectArray11 = new Object[1];
                    objectArray11[0] = l;
                    7R.d("\u00ef", (Object)this, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43785)), (long)l10);
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw 7R.a(illegalArgumentException);
            }
        }
        return (double)callSite;
    }

    @Override
    public boolean 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        return (boolean)7R.d("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43788)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    private void 8(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        v0 = var2_2 = 7R.a ^ var2_2;
        var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43789))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43790));
        var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43791))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43792));
        var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43793))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43794));
        var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43795))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43796));
        var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43797))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43798));
        var14_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43799))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43800));
        var16_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43801))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43802));
        var18_10 = 14.0();
        var19_11 = 7R.d("\u00ef", (Object)7R.d("\u00ef", (Object)7R.d("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43803)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43804)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43805)), (long)var2_2);
        while (7R.d("\u00ef", (Object)var19_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43806)), (long)var2_2) != false) {
            block9: {
                block10: {
                    var20_12 = (7F)7R.d("\u00ef", (Object)var19_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43807)), (long)var2_2);
                    if (var18_10 != null) break block9;
                    try {
                        v1 = var20_12;
                        v2 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43808);
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43809)) > var2_2) {
                            if (7R.d("h", (Object)v1, (long)v2, (long)var2_2) == false) {
                                continue;
                            }
                            break block10;
                        }
                        ** GOTO lbl34
                        catch (IllegalArgumentException v3) {
                            throw 7R.a(v3);
                        }
                    }
                    catch (IllegalArgumentException v4) {
                        throw 7R.a(v4);
                    }
                }
                try {
                    v1 = var20_12;
                    v2 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43810);
lbl34:
                    // 2 sources

                    v5 = new Object[1];
                    v5[0] = var14_8;
                    7R.d("\u00ef", (Object)7R.d("h", (Object)v1, (long)v2, (long)var2_2), (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43811)), (long)var2_2);
                    v6 = new Object[1];
                    v6[0] = var16_9;
                    v7 = new Object[2];
                    v7[1] = 7R.d("\u00ef", (Object)7R.d("G", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43813)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43814)), (long)var2_2);
                    v7[0] = var10_6;
                    v8 = new Object[2];
                    v8[1] = 7R.d("n", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43816)), (long)var2_2);
                    v8[0] = var4_3;
                    v9 = new Object[2];
                    v9[1] = 7R.d("h", (Object)var20_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43818)), (long)var2_2);
                    v9[0] = var12_7;
                    v10 = new Object[4];
                    v10[3] = 7R.d("\u00ef", (Object)7R.d("h", (Object)7R.d("h", (Object)var20_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43824)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43825)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43826)), (long)var2_2);
                    v10[2] = 7R.d("\u00ef", (Object)7R.d("h", (Object)7R.d("h", (Object)var20_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43821)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43822)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43823)), (long)var2_2);
                    v10[1] = 7R.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5170)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43820)) ^ var2_2));
                    v10[0] = var8_5;
                    v11 = new Object[1];
                    v11[0] = var6_4;
                    7R.d("\u00ef", (Object)7R.d("\u00ef", (Object)7R.d("\u00ef", (Object)7R.d("\u00ef", (Object)7R.d("\u00ef", (Object)7R.d("G", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43812)), (long)var2_2), (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43815)), (long)var2_2), (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43817)), (long)var2_2), (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43819)), (long)var2_2), (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43827)), (long)var2_2), (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43828)), (long)var2_2);
                }
                catch (Throwable var21_13) {
                    7R.d("\u00c5", (Object)var20_12, (boolean)7R.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5172)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43831)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43832)), (long)var2_2);
                    throw var21_13;
                }
                7R.d("\u00c5", (Object)var20_12, (boolean)7R.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5171)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43829)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43830)), (long)var2_2);
            }
            if (var18_10 == null) continue;
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void 5(Object[] var1_1) {
        block6: {
            block7: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (var2_2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43833))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43834));
                var6_4 = 14.0();
                v0 = this;
                if (var6_4 != null) break block6;
                try {
                    block8: {
                        v1 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43835);
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43836)) <= var2_2) ** GOTO lbl24
                        if (7R.d("h", (Object)v0, (long)v1, (long)var2_2) != false) break block7;
                        break block8;
                        catch (IllegalArgumentException v2) {
                            throw 7R.a(v2);
                        }
                    }
                    throw new IllegalStateException((String)7R.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5173)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43837)) ^ var2_2)));
                }
                catch (IllegalArgumentException v3) {
                    throw 7R.a(v3);
                }
            }
            try {
                v4 = this;
                v1 = var4_3;
lbl24:
                // 2 sources

                v5 = new Object[1];
                v5[0] = v1;
                7R.d("\u00ef", (Object)v4, (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43838)), (long)var2_2);
            }
            catch (Throwable var7_5) {
                7R.d("\u00c5", (Object)this, (boolean)7R.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5175)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43842)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43843)), (long)var2_2);
                7R.d("\u00c5", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2515)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43844)), (long)var2_2);
                throw var7_5;
            }
            7R.d("\u00c5", (Object)this, (boolean)7R.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5174)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43839)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43840)), (long)var2_2);
            v0 = this;
        }
        7R.d("\u00c5", (Object)v0, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7R.class, 2514)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43841)), (long)var2_2);
    }

    /*
     * Unable to fully structure code
     */
    public void 1(long var1_1) {
        block4: {
            var1_1 = 7R.a ^ var1_1;
            var3_2 = 14.0();
            var4_3 = 7R.d("\u00ef", (Object)7R.d("\u00ef", (Object)7R.d("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43845)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43846)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43847)), (long)var1_1);
            block2: while (7R.d("\u00ef", (Object)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43848)), (long)var1_1) != false) {
                var5_4 = (7F)7R.d("\u00ef", (Object)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43849)), (long)var1_1);
                if (var1_1 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43850))) ** GOTO lbl11
                do {
                    if (var3_2 != null) break block4;
                    7R.d("\u00ef", (Object)7R.d("h", (Object)7R.d("h", (Object)var5_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43851)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43852)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43853)), (long)var1_1);
lbl11:
                    // 2 sources

                    if (var3_2 == null) continue block2;
                } while (var1_1 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43854)));
                break;
                catch (IllegalArgumentException v0) {
                    throw 7R.a(v0);
                }
            }
            7R.d("\u00ef", (Object)7R.d("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43855)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43856)), (long)var1_1);
            7R.d("\u00c5", (Object)this, (boolean)7R.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5176)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43857)) ^ var1_1)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43858)), (long)var1_1);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        7R.a = dev.krypton.d.a(5992304285972320299L, 405379745070843820L, MethodHandles.lookup().lookupClass()).a(147420125012004L);
                        var20 = 7R.a ^ 123050994444775L;
                        7R.k = new Object[137];
                        7R.l = new String[137];
                        7R.b();
                        7R.e = new HashMap<K, V>(13);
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
                        var18_3 = new String[6];
                        var16_4 = 0;
                        var15_5 = "\u00906\u00d1\u00b7\u00fcB<\u001d\u001b\u00a0\u008f\u00a5\u0087\u0096\u00b6\u00d1\u007f:J\u00fa\u00f1\n\u00f5\u00f9\u00e9\u00a9D\u00fcd\u0083\u00a2n\u00ef@\u00c0\u0097\u0099^\u00d3\u00b6\u0018\u0080\u00c0U(B\u00e4*9\u00d0\u00aat\u00b5\u0092\u001b,JZm;\u00cdn\u00e5\u001cn\u0010O(\u00e7\u00b4\u009e\u00be\u00986CG\u008eQ\u00df{m\u00de(\u0093$\u00f5%\u00a7T\u00e5\u00e5c(\u00beh\u00fag\u0000\u00b3p\u0089\u00f6\u00d9\u00c8\u0005\u00e3\u001dA\u00a0\u0088\u00bc\u00d1\u00f1\u000f\u00b9\u00b2P\u00c4\u0091\u00dd\u00da\u009cS";
                        var17_6 = "\u00906\u00d1\u00b7\u00fcB<\u001d\u001b\u00a0\u008f\u00a5\u0087\u0096\u00b6\u00d1\u007f:J\u00fa\u00f1\n\u00f5\u00f9\u00e9\u00a9D\u00fcd\u0083\u00a2n\u00ef@\u00c0\u0097\u0099^\u00d3\u00b6\u0018\u0080\u00c0U(B\u00e4*9\u00d0\u00aat\u00b5\u0092\u001b,JZm;\u00cdn\u00e5\u001cn\u0010O(\u00e7\u00b4\u009e\u00be\u00986CG\u008eQ\u00df{m\u00de(\u0093$\u00f5%\u00a7T\u00e5\u00e5c(\u00beh\u00fag\u0000\u00b3p\u0089\u00f6\u00d9\u00c8\u0005\u00e3\u001dA\u00a0\u0088\u00bc\u00d1\u00f1\u000f\u00b9\u00b2P\u00c4\u0091\u00dd\u00da\u009cS".length();
                        var14_7 = 40;
                        var13_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = 7R.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\n$\u00c5s\u00b3\u009c\u0018\u0019\u0006OK\u00d4H\u0014\u00a1G\u00f29\u0091)\u00be\u0015\u00c15tF9A<\u00d8F\u0089HI\u001a\u00afn\u00d3Z\u00cb\u00eb\u00fckk\by\u00e2\u001d`fa\u001a3u9\u00c3\u009e\u00f4E\u00c5K\u00ea\u0001\u00e6\u00adM\u008d\u000f\u00c5\u0082\u0096\u009d\u00d8qq\u00df@\u00a2\u00c7w`\u00d6\u00da\u00fdMN\u0098}\u008c\u00cc\u00ce/\u00e3\u00ffc$W\u00aa\u00ebp\u001f\u00c8\u00b6\u009as";
                            var17_6 = "\n$\u00c5s\u00b3\u009c\u0018\u0019\u0006OK\u00d4H\u0014\u00a1G\u00f29\u0091)\u00be\u0015\u00c15tF9A<\u00d8F\u0089HI\u001a\u00afn\u00d3Z\u00cb\u00eb\u00fckk\by\u00e2\u001d`fa\u001a3u9\u00c3\u009e\u00f4E\u00c5K\u00ea\u0001\u00e6\u00adM\u008d\u000f\u00c5\u0082\u0096\u009d\u00d8qq\u00df@\u00a2\u00c7w`\u00d6\u00da\u00fdMN\u0098}\u008c\u00cc\u00ce/\u00e3\u00ffc$W\u00aa\u00ebp\u001f\u00c8\u00b6\u009as".length();
                            var14_7 = 32;
                            var13_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = 7R.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                7R.c = var18_3;
                7R.d = new String[6];
                7R.h = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[12];
                var3_13 = 0;
                var4_14 = "\u00ec\u00a9E\u00a2\u00c9\u0011\u008a&\u00a3\u001c\u0004\u0004ud\u00a3}\u000f\u00e0\u00f9\u00e5\u00cf\u00dbs\u00b6E\u009eR\u0017\fQ\u00b8\u00e2\u00f2}YHdN\u00ee5\u00cd\u00ab\u00a8\u0011\u00ad@\u0082\\&\u0099\u001a\u001d\u0080\u00bf.\u008d\u001c\u0086\u00b3\u00a6ms\u00a2X\u000fm!\u00ed\u0011\u0088\u00e39\u00b0\u00fe\u00d4\u00b8\u00e7\u00ef\u00eb\u0096";
                var5_15 = "\u00ec\u00a9E\u00a2\u00c9\u0011\u008a&\u00a3\u001c\u0004\u0004ud\u00a3}\u000f\u00e0\u00f9\u00e5\u00cf\u00dbs\u00b6E\u009eR\u0017\fQ\u00b8\u00e2\u00f2}YHdN\u00ee5\u00cd\u00ab\u00a8\u0011\u00ad@\u0082\\&\u0099\u001a\u001d\u0080\u00bf.\u008d\u001c\u0086\u00b3\u00a6ms\u00a2X\u000fm!\u00ed\u0011\u0088\u00e39\u00b0\u00fe\u00d4\u00b8\u00e7\u00ef\u00eb\u0096".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u0080F\u0081_\u00e8\u009b\u0003\u0087\u0013\u009e'L2\u0094\u00e7\u001d";
                    var5_15 = "\u0080F\u0081_\u00e8\u009b\u0003\u0087\u0013\u009e'L2\u0094\u00e7\u001d".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        7R.f = var6_12;
        7R.g = new Integer[12];
        v15 = new int[7R.b("n", (int)28217, (long)(8343553259376857179L ^ var20))];
        v15[0] = (int)7R.b("n", (int)23825, (long)(7118972583709041526L ^ var20));
        v15[1] = (int)7R.b("n", (int)20441, (long)(3676470221295677880L ^ var20));
        v15[2] = (int)7R.b("n", (int)32335, (long)(5671486248139767852L ^ var20));
        v15[3] = (int)7R.b("n", (int)12713, (long)(2085570586662965188L ^ var20));
        v15[4] = (int)7R.b("n", (int)1853, (long)(6262040954662893915L ^ var20));
        v15[5] = (int)7R.b("n", (int)31421, (long)(6080968405857813715L ^ var20));
        7R.0 = v15;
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5177)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43859))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5178));
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26484)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26485)), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26486), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26487));
            7R.d[n2] = 7R.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 7R.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26488)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26489)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26490)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43860))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5179));
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26491)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26492)), new IvParameterSpec(new byte[8])};
                    h.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26493), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5180))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5181))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5182))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7R.class, 5183));
            7R.g[n2] = n3;
        }
        return g[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 7R.b(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26494)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26495)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26496)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (7R.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 36;
            case 1 -> 45;
            case 2 -> 39;
            case 3 -> 9;
            case 4 -> 34;
            case 5 -> 38;
            case 6 -> 11;
            case 7 -> 44;
            case 8 -> 6;
            case 9 -> 32;
            case 10 -> 8;
            case 11 -> 18;
            case 12 -> 2;
            case 13 -> 17;
            case 14 -> 59;
            case 15 -> 50;
            case 16 -> 3;
            case 17 -> 37;
            case 18 -> 53;
            case 19 -> 31;
            case 20 -> 19;
            case 21 -> 33;
            case 22 -> 13;
            case 23 -> 0;
            case 24 -> 40;
            case 25 -> 60;
            case 26 -> 27;
            case 27 -> 47;
            case 28 -> 61;
            case 29 -> 5;
            case 30 -> 14;
            case 31 -> 48;
            case 32 -> 15;
            case 33 -> 35;
            case 34 -> 51;
            case 35 -> 30;
            case 36 -> 26;
            case 37 -> 57;
            case 38 -> 41;
            case 39 -> 22;
            case 40 -> 42;
            case 41 -> 12;
            case 42 -> 29;
            case 43 -> 46;
            case 44 -> 49;
            case 45 -> 10;
            case 46 -> 16;
            case 47 -> 55;
            case 48 -> 24;
            case 49 -> 7;
            case 50 -> 4;
            case 51 -> 21;
            case 52 -> 23;
            case 53 -> 28;
            case 54 -> 1;
            case 55 -> 43;
            case 56 -> 25;
            case 57 -> 63;
            case 58 -> 56;
            case 59 -> 62;
            case 60 -> 52;
            case 61 -> 58;
            case 62 -> 20;
            default -> 54;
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
        7R.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26497);
        objectArray[1] = Double.TYPE;
        7R.l[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26498);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26499);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26500);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26501);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26502);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26503);
        objectArray[7] = Integer.TYPE;
        7R.l[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26504);
        objectArray[8] = Boolean.TYPE;
        7R.l[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26505);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26506);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26507);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26508);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26509);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26510);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26511);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26512);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26513);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26514);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26515);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26516);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26517);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26518);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26519);
        objectArray[23] = Void.TYPE;
        7R.l[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26520);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26521);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26522);
        objectArray[26] = Character.TYPE;
        7R.l[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26523);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26524);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26525);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26526);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26527);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26528);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26529);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26530);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26531);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26532);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26533);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26534);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26535);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26536);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26537);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26538);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26539);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26540);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26541);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26542);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26543);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26544);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26545);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26546);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26547);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26548);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26549);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26550);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26551);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26552);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26553);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26554);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26555);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26556);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26557);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26558);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26559);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26560);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26561);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26562);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26563);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26564);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26565);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26566);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26567);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26568);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26569);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26570);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26571);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26572);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26573);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26574);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26575);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26576);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26577);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26578);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26579);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26580);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26581);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26582);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26583);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26584);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26585);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26586);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26587);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26588);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26589);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26590);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26591);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26592);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26593);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26594);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26595);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26596);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26597);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26598);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26599);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26600);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26601);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26602);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26603);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26604);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26605);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26606);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26607);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26608);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26609);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26610);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26611);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26612);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26613);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26614);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26615);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26616);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26617);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26618);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26619);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26620);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26621);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26622);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26623);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26624);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26625);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26626);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26627);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26628);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26629);
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26630);
        objectArray[134] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26631);
        objectArray[135] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26632);
        Object[] objectArray2 = objectArray;
        objectArray[136] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26633);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 7R.e(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                7R.k[n] = clazz = Class.forName(7R.l[n]);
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
        Field field = 7R.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 7R.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 7R.e(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = 7R.l[n];
            int n2 = string.indexOf(8);
            Class clazz = 7R.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 7R.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 7R.c(clazz3, string2, clazz2)) != null) {
                    7R.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 7R.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        7R.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26634))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 7R.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43861), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26635)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 7R.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 7R.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 7R.e(l, l2);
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
                String string2 = 7R.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = 7R.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 7R.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 7R.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        7R.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26636))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 7R.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43862), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 7R.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        7R.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26637))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 7R.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7R.class, 43863), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26638)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26639));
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
            if (c == 'h' || c == '\u00c5' || c == 'n' || c == 'f') {
                field = 7R.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'h' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c5' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'n' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 7R.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ef' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'G' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26640)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26641)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26642)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 7R.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26643)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26644)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7R.class, 26645)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(7R.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(7R.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(7R.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

