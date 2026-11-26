/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.2J;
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
import net.minecraft.class_243;
import org.joml.Vector3d;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 09 {
    private static String 1;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String kUiyKpqxVR = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public static double 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        l = a ^ l;
        return d3 * (double)09.b("\u00cc", (double)(d2 / d3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 36)), (long)l);
    }

    public static String 6(Object[] objectArray) {
        double d2;
        long l;
        block30: {
            double d3;
            block31: {
                0Z[] zArray;
                block28: {
                    double d4;
                    block29: {
                        double d5;
                        block26: {
                            block27: {
                                block24: {
                                    block25: {
                                        block22: {
                                            block23: {
                                                d4 = (Double)objectArray[1];
                                                d3 = (Double)objectArray[0];
                                                l = (Long)objectArray[2];
                                                l = a ^ l;
                                                zArray = 2J.3();
                                                try {
                                                    try {
                                                        d2 = d4;
                                                        if (zArray == null) break block22;
                                                        if (!(d2 >= ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 0)))) break block23;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw 09.a(numberFormatException);
                                                    }
                                                    return 09.b("\u00cc", (Object)09.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 09.class, 1)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 37)) ^ l)), (Object)new Object[]{09.b("\u00cc", (double)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 38)), (long)l)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 39)), (long)l);
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw 09.a(numberFormatException);
                                                }
                                            }
                                            d2 = d4;
                                        }
                                        try {
                                            try {
                                                if (zArray == null) break block24;
                                                if (!(d2 >= ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 1)))) break block25;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw 09.a(numberFormatException);
                                            }
                                            return 09.b("\u00cc", (Object)09.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 09.class, 2)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 40)) ^ l)), (Object)new Object[]{09.b("\u00cc", (double)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 41)), (long)l)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 42)), (long)l);
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw 09.a(numberFormatException);
                                        }
                                    }
                                    d2 = d4;
                                }
                                try {
                                    try {
                                        d5 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 2);
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 43)) <= l || zArray == null) break block26;
                                        if (!(d2 >= d5)) break block27;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw 09.a(numberFormatException);
                                    }
                                    return 09.b("\u00cc", (Object)09.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 09.class, 3)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 44)) ^ l)), (Object)new Object[]{09.b("\u00cc", (double)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 45)), (long)l)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 46)), (long)l);
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw 09.a(numberFormatException);
                                }
                            }
                            try {
                                d2 = d4;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 47)) <= l || zArray == null) break block28;
                                d5 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 3);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw 09.a(numberFormatException);
                            }
                        }
                        try {
                            double d6 = d2 - d5;
                            double d7 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 48)) > l) {
                                if (d7 < 0) break block29;
                                d7 =  /* dynamic constant */ (double)(double)Constants.ci("c", MethodHandles.lookup(), "ci", 09.class, 4);
                            }
                            return 09.b("\u00cc", (Object)09.a("x", (int)d7, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 49)) ^ l)), (Object)new Object[]{09.b("\u00cc", (double)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 50)), (long)l)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 51)), (long)l);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw 09.a(numberFormatException);
                        }
                    }
                    d2 = d4;
                }
                try {
                    try {
                        if (zArray == null) break block30;
                        if (!(d2 >= ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 4)))) break block31;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw 09.a(numberFormatException);
                    }
                    return 09.b("\u00cc", (Object)09.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 09.class, 5)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 52)) ^ l)), (Object)new Object[]{09.b("\u00cc", (double)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 53)), (long)l)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 54)), (long)l);
                }
                catch (NumberFormatException numberFormatException) {
                    throw 09.a(numberFormatException);
                }
            }
            d2 = d3;
        }
        return 09.b("\u00cc", (double)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 55)), (long)l);
    }

    public static double 7(Object[] objectArray) {
        Object object;
        block4: {
            double d2;
            double d3;
            long l;
            block5: {
                int n;
                double d4;
                double d5;
                block6: {
                    d5 = (Double)objectArray[2];
                    l = (Long)objectArray[3];
                    float f = ((Float)objectArray[0]).floatValue();
                    d4 = (Double)objectArray[1];
                    l = a ^ l;
                    0Z[] zArray = 2J.3();
                    n = (int)09.b("\u00cc", (double)(09.b("\u00cc", (double)(d5 - d4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 56)), (long)l) * (double)f), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 57)), (long)l);
                    try {
                        try {
                            object = d4;
                            if (zArray == null) break block4;
                            d3 = d5;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 58)) <= l) break block5;
                            if (!(object < d3)) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw 09.a(numberFormatException);
                        }
                        return (double)09.b("\u00cc", (double)(d4 + (double)n), (double)d5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 59)), (long)l);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw 09.a(numberFormatException);
                    }
                }
                d2 = d4 - (double)n;
                d3 = d5;
            }
            object = 09.b("\u00cc", (double)d2, (double)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 60)), (long)l);
        }
        return object;
    }

    public static double 4(Object[] objectArray) {
        double d2 = (Double)objectArray[0];
        double d3 = (Double)objectArray[1];
        double d4 = (Double)objectArray[2];
        return d3 + (d4 - d3) * d2;
    }

    public static double 3(Object[] objectArray) {
        long l = (Long)objectArray[2];
        double d2 = (Double)objectArray[3];
        double d3 = (Double)objectArray[1];
        double d4 = (Double)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 61))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 62));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 6);
        objectArray2[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 5);
        objectArray2[1] = l2;
        objectArray2[0] = d4;
        reference var11_6 = 09.b("\u00cc", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 63)), (long)l);
        var11_6 = var11_6 * var11_6 * (( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 7)) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 8)) * var11_6);
        return d3 + (d2 - d3) * var11_6;
    }

    public static double 6(Object[] objectArray) {
        double d2 = (Double)objectArray[0];
        double d3 = (Double)objectArray[3];
        long l = (Long)objectArray[2];
        double d4 = (Double)objectArray[1];
        l = a ^ l;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = d4;
        objectArray2[1] = d2;
        objectArray2[0] = (double)(( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 09.class, 0)) - (float)09.b("\u00cc", (double)d3, (double)((Double)objectArray[4]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 64)), (long)l));
        return (double)09.b("\u00cc", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 65)), (long)l);
    }

    public static double 0(Object[] objectArray) {
        long l = (Long)objectArray[1];
        double d2 = (Double)objectArray[2];
        l = a ^ l;
        return (double)09.b("\u00cc", (double)d2, (double)09.b("\u00cc", (double)((Double)objectArray[0]), (double)((Double)objectArray[3]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 66)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 67)), (long)l);
    }

    public static int 9(Object[] objectArray) {
        long l = (Long)objectArray[3];
        l = a ^ l;
        return (int)09.b("\u00cc", (int)((Integer)objectArray[1]), (int)09.b("\u00cc", (int)((Integer)objectArray[0]), (int)((Integer)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 68)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 69)), (long)l);
    }

    public static float 3(Object[] objectArray) {
        float f;
        float f2 = ((Float)objectArray[2]).floatValue();
        float f3 = ((Float)objectArray[1]).floatValue();
        float f4 = ((Float)objectArray[0]).floatValue();
        long l = (Long)objectArray[3];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 70))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 71));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 72))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 73));
        0Z[] zArray = 2J.3();
        try {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            Object[] objectArray3 = new Object[4];
            objectArray3[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 11);
            objectArray3[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 10);
            objectArray3[1] = l4;
            objectArray3[0] = (double)((float)(09.b("\u00cc", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 74)), (long)l) * (double)f2));
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l3;
            Object[] objectArray5 = new Object[4];
            objectArray5[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 13);
            objectArray5[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 12);
            objectArray5[1] = l4;
            objectArray5[0] = (double)((float)(09.b("\u00cc", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 76)), (long)l) * (double)f2));
            f = (float)((( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 9)) - 09.b("\u00cc", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 75)), (long)l)) * (double)f4 + 09.b("\u00cc", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 77)), (long)l) * (double)f3);
            if (0Z.5() == null) {
                2J.6(new 0Z[1]);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw 09.a(numberFormatException);
        }
        return f;
    }

    public static double 8(Object[] objectArray) {
        double d2;
        long l = (Long)objectArray[0];
        l = a ^ l;
        try {
            d2 = 09.b("V", (Object)09.b("\u00ce", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 78)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 79)), (long)l) > 0 ? ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 14)) / (double)09.b("V", (Object)09.b("\u00ce", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 80)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 81)), (long)l) : ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 15));
        }
        catch (NumberFormatException numberFormatException) {
            throw 09.a(numberFormatException);
        }
        return d2;
    }

    /*
     * Unable to fully structure code
     */
    public static double 1(Object[] var0) {
        block29: {
            block31: {
                block30: {
                    block34: {
                        block28: {
                            block25: {
                                block26: {
                                    block27: {
                                        block24: {
                                            var1_1 = (String)var0[0];
                                            var2_2 = (Long)var0[1];
                                            var2_2 = 09.a ^ var2_2;
                                            var4_3 = 2J.3();
                                            try {
                                                v0 = var1_1;
                                                if (var4_3 == null) break block24;
                                                if (v0 != null) {
                                                }
                                                ** GOTO lbl25
                                            }
                                            catch (NumberFormatException v1) {
                                                throw 09.a(v1);
                                            }
                                            v0 = var1_1;
                                        }
                                        if (var4_3 == null) break block25;
                                        try {
                                            block32: {
                                                v2 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 82);
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 83)) < var2_2) break block26;
                                                if (09.b("V", (Object)v0, (long)v2, (long)var2_2) == false) break block27;
                                                break block32;
                                                catch (NumberFormatException v3) {
                                                    throw 09.a(v3);
                                                }
                                            }
                                            return  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 16);
                                        }
                                        catch (NumberFormatException v4) {
                                            throw 09.a(v4);
                                        }
                                    }
                                    v5 = 09.b("V", (Object)09.b("V", var1_1, (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 64)), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 65)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 84)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 85)), (long)var2_2);
                                    v2 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 86);
                                }
                                v0 = 09.b("V", (Object)v5, (long)v2, (long)var2_2);
                            }
                            var5_4 = v0;
                            var6_5 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 17);
                            try {
                                v6 = var5_4;
                                v7 =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 66);
                                if (var4_3 == null) break block28;
                                if (09.b("V", v6, (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 87)), (long)var2_2) != false) {
                                }
                                ** GOTO lbl51
                            }
                            catch (NumberFormatException v8) {
                                throw 09.a(v8);
                            }
                            var6_5 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 18);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 88)) <= var2_2) ** GOTO lbl51
                            var5_4 = 09.b("V", (Object)var5_4, (int)0, (int)(09.b("V", (Object)var5_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 89)), (long)var2_2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 90)), (long)var2_2);
                            if (var4_3 != null) break block29;
lbl51:
                            // 3 sources

                            try {
                                block33: {
                                    v6 = var5_4;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 91)) <= var2_2 || var4_3 == null) break block30;
                                    break block33;
                                    catch (NumberFormatException v9) {
                                        throw 09.a(v9);
                                    }
                                }
                                v7 =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 67);
                            }
                            catch (NumberFormatException v10) {
                                throw 09.a(v10);
                            }
                        }
                        if (09.b("V", v6, (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 92)), (long)var2_2) == false) break block34;
                        var6_5 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 19);
                        var5_4 = 09.b("V", (Object)var5_4, (int)0, (int)(09.b("V", (Object)var5_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 93)), (long)var2_2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 94)), (long)var2_2);
                        if (var4_3 != null) break block29;
                    }
                    v6 = var5_4;
                }
                try {
                    v11 =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 68);
                    if (var4_3 == null) break block31;
                    if (09.b("V", v6, (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 95)), (long)var2_2) != false) {
                    }
                    ** GOTO lbl83
                }
                catch (NumberFormatException v12) {
                    throw 09.a(v12);
                }
                var6_5 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 20);
                if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 96))) ** GOTO lbl83
                var5_4 = 09.b("V", (Object)var5_4, (int)0, (int)(09.b("V", (Object)var5_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 97)), (long)var2_2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 98)), (long)var2_2);
                if (var4_3 != null) break block29;
lbl83:
                // 3 sources

                try {
                    block35: {
                        v6 = var5_4;
                        if (var4_3 == null) ** GOTO lbl101
                        break block35;
                        catch (NumberFormatException v13) {
                            throw 09.a(v13);
                        }
                    }
                    v11 =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 69);
                }
                catch (NumberFormatException v14) {
                    throw 09.a(v14);
                }
            }
            if (09.b("V", v6, (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 99)), (long)var2_2) != false) {
                var6_5 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 21);
                var5_4 = 09.b("V", (Object)var5_4, (int)0, (int)(09.b("V", (Object)var5_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 100)), (long)var2_2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 101)), (long)var2_2);
            }
        }
        try {
            v6 = var5_4;
lbl101:
            // 2 sources

            return (double)(09.b("\u00cc", v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 102)), (long)var2_2) * var6_5);
        }
        catch (NumberFormatException var8_6) {
            return  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 09.class, 22);
        }
    }

    public static Vector3d 9(Object[] objectArray) {
        long l = (Long)objectArray[2];
        class_243 class_2432 = (class_243)objectArray[1];
        Vector3d vector3d = (Vector3d)objectArray[0];
        l = a ^ l;
        09.b("t", (Object)vector3d, (double)09.b("d", (Object)class_2432, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 103)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 104)), (long)l);
        09.b("t", (Object)vector3d, (double)09.b("d", (Object)class_2432, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 105)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 106)), (long)l);
        09.b("t", (Object)vector3d, (double)09.b("d", (Object)class_2432, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 107)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 108)), (long)l);
        return vector3d;
    }

    public static void 7(String string) {
        1 = string;
    }

    public static String 4() {
        return 1;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                a.b804821ee8d998c32.a.init(09.class, 148);
                09.a = dev.krypton.d.a(4774867288373319620L, 6985300258066501600L, MethodHandles.lookup().lookupClass()).a(8304045649303L);
                09.e = new Object[48];
                09.f = new String[48];
                09.a();
                09.d = new HashMap<K, V>(13);
                09.7("lVAxsc");
                var0 = 09.a ^ 135471094268990L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[5];
                var7_4 = 0;
                var6_5 = "\u00db>\u0090\u00b2\u00cdwU\u0095\u00e2\u00a3\u00ce\u008c?\u0091\u00132\u0010\u008c%\u009453\u00ed\u0097Pl\u00c9\u000b\u00a8\u0013\u00cf\u009f\r\u0010\u00abjJ\u00f5\u0096\u0087|&\u008f\u00cf\u0003NZ\u00ebm\u00f5";
                var8_6 = "\u00db>\u0090\u00b2\u00cdwU\u0095\u00e2\u00a3\u00ce\u008c?\u0091\u00132\u0010\u008c%\u009453\u00ed\u0097Pl\u00c9\u000b\u00a8\u0013\u00cf\u009f\r\u0010\u00abjJ\u00f5\u0096\u0087|&\u008f\u00cf\u0003NZ\u00ebm\u00f5".length();
                var5_7 = 16;
                var4_8 = -1;
lbl25:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl30:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = 09.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00d9>\u001bX\u00c0 JMrb\u008e\u0084Z@\u00ab\u00a9\u0010%\u0003\u00e6\u00a2\u0099&\u00d1O\u0089\u00abM?r\u00da\u0095\u00a1";
                    var8_6 = "\u00d9>\u001bX\u00c0 JMrb\u008e\u0084Z@\u00ab\u00a9\u0010%\u0003\u00e6\u00a2\u0099&\u00d1O\u0089\u00abM?r\u00da\u0095\u00a1".length();
                    var5_7 = 16;
                    var4_8 = -1;
lbl39:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl44:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = 09.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl56:
                // 1 sources

                ** continue;
            }
        }
        09.b = var9_3;
        09.c = new String[5];
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 09.class, 6)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 109))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 09.class, 7));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 70)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 71)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 72), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 73));
            09.c[n2] = 09.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 09.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 74)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 75)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 76)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 51;
            case 1 -> 35;
            case 2 -> 62;
            case 3 -> 12;
            case 4 -> 16;
            case 5 -> 9;
            case 6 -> 0;
            case 7 -> 11;
            case 8 -> 57;
            case 9 -> 39;
            case 10 -> 31;
            case 11 -> 56;
            case 12 -> 36;
            case 13 -> 30;
            case 14 -> 1;
            case 15 -> 37;
            case 16 -> 6;
            case 17 -> 41;
            case 18 -> 13;
            case 19 -> 54;
            case 20 -> 42;
            case 21 -> 44;
            case 22 -> 46;
            case 23 -> 7;
            case 24 -> 38;
            case 25 -> 4;
            case 26 -> 40;
            case 27 -> 29;
            case 28 -> 63;
            case 29 -> 8;
            case 30 -> 23;
            case 31 -> 50;
            case 32 -> 18;
            case 33 -> 24;
            case 34 -> 61;
            case 35 -> 55;
            case 36 -> 25;
            case 37 -> 3;
            case 38 -> 43;
            case 39 -> 49;
            case 40 -> 48;
            case 41 -> 47;
            case 42 -> 22;
            case 43 -> 28;
            case 44 -> 17;
            case 45 -> 53;
            case 46 -> 32;
            case 47 -> 10;
            case 48 -> 52;
            case 49 -> 5;
            case 50 -> 33;
            case 51 -> 14;
            case 52 -> 59;
            case 53 -> 20;
            case 54 -> 34;
            case 55 -> 58;
            case 56 -> 45;
            case 57 -> 15;
            case 58 -> 19;
            case 59 -> 2;
            case 60 -> 26;
            case 61 -> 21;
            case 62 -> 60;
            default -> 27;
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
        09.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 77);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 78);
        objectArray[2] = Double.TYPE;
        09.f[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 79);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 80);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 81);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 82);
        objectArray[6] = Integer.TYPE;
        09.f[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 83);
        objectArray[7] = Long.TYPE;
        09.f[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 84);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 85);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 86);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 87);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 88);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 89);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 90);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 91);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 92);
        objectArray[16] = Boolean.TYPE;
        09.f[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 93);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 94);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 95);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 96);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 97);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 98);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 99);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 100);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 101);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 102);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 103);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 104);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 105);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 106);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 107);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 108);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 109);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 110);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 111);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 112);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 113);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 114);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 115);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 116);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 117);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 118);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 119);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 120);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 121);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 122);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 123);
        Object[] objectArray2 = objectArray;
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 124);
    }

    private static native Class b(long var0, long var2);

    private static native Field a(Class var0, String var1, Class var2);

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = 09.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 09.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 09.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 09.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 09.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 09.a(clazz3, string2, clazz2)) != null) {
                    09.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 09.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        09.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 125))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 09.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 110), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 126)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 09.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 09.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 09.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = 09.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 09.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 09.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        09.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 127))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 09.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 111), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 09.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        09.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 128))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 09.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 09.class, 112), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 129)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 130));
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
            if (c == 'd' || c == 't' || c == '\u00ce' || c == '\u00a5') {
                field = 09.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'd' ? lookup.findGetter(clazz, string2, clazz2) : (c == 't' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 09.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00cc' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 131)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 132)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 133)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 09.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 134)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 135)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 09.class, 136)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(09.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(09.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

