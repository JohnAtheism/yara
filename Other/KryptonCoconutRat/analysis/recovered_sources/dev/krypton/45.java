/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0M;
import dev.krypton.14;
import dev.krypton.2l;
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
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_9799;
import org.joml.Matrix4f;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 45
implements 0M {
    public static final 45 3;
    private final class_9799 0;
    private final class_4597.class_4598 2;
    private final class_4587 7;
    private final Matrix4f 4;
    public double 5;
    public boolean 6;
    private boolean 9;
    private double 1;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;
    private static final Object[] k;
    private static final String[] l;
    private static transient /* synthetic */ String CbSMIGGEZp = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 45(long l) {
        l = a ^ l;
        this.0 = new class_9799((int)45.b("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2165)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19429)) ^ l)));
        this.2 = 45.d("b", (Object)45.d("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19430)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19431)), (long)l);
        this.7 = new class_4587();
        this.4 = new Matrix4f();
        45.d("\u00fc", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 45.class, 1874)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19432)), (long)l);
        45.d("\u00fc", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 45.class, 1875)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19433)), (long)l);
    }

    @Override
    public void 6(Object[] objectArray) {
        long l = (Long)objectArray[1];
        45.d("\u00fc", (Object)this, (double)((Double)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19434)), (long)l);
    }

    @Override
    public double 2(Object[] objectArray) {
        boolean bl;
        Object object;
        long l;
        block13: {
            block14: {
                String string;
                boolean bl2;
                block11: {
                    Object object2;
                    block12: {
                        int n;
                        block9: {
                            block10: {
                                l = (Long)objectArray[3];
                                object2 = (String)objectArray[0];
                                n = (Integer)objectArray[1];
                                bl2 = (Boolean)objectArray[2];
                                string = 14.0();
                                try {
                                    try {
                                        object = 45.d("\u00c4", (Object)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19435)), (long)l);
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19436)) < l || string != null) break block9;
                                        if (object == false) break block10;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw 45.a(runtimeException);
                                    }
                                    return  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 45.class, 1876);
                                }
                                catch (RuntimeException runtimeException) {
                                    throw 45.a(runtimeException);
                                }
                            }
                            object = n;
                        }
                        try {
                            String string2 = string;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19437)) > l) {
                                if (string2 != null) break block11;
                                string2 = object2;
                            }
                            if (object == 45.d("\u00c4", string2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19438)), (long)l)) break block12;
                        }
                        catch (RuntimeException runtimeException) {
                            throw 45.a(runtimeException);
                        }
                        object2 = 45.d("\u00c4", (Object)object2, (int)0, (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19439)), (long)l);
                    }
                    object = 45.d("\u00c4", (Object)45.d("\u00ed", (Object)45.d("\u00aa", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19440)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19441)), (long)l), (Object)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19442)), (long)l);
                }
                try {
                    bl = bl2;
                    if (string != null) break block13;
                    if (!bl) break block14;
                }
                catch (RuntimeException runtimeException) {
                    throw 45.a(runtimeException);
                }
                bl = true;
                break block13;
            }
            bl = false;
        }
        return (double)(object + bl) * 45.d("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19443)), (long)l);
    }

    @Override
    public double 1(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block2: {
            block3: {
                int n = (Integer)objectArray[3];
                int n2 = (Integer)objectArray[0];
                boolean bl2 = (Boolean)objectArray[2];
                int n3 = (Integer)objectArray[1];
                l = (long)n2 << 48 | (long)n3 << 32 >>> 16 | (long)n << 48 >>> 48;
                String string = 14.0();
                try {
                    45.d("b", (Object)45.d("\u00ed", (Object)45.d("\u00aa", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19444)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19445)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19446)), (long)l);
                    callSite = 45.b("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2166)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19447)) ^ l));
                    bl = bl2;
                    if (string != null) break block2;
                    if (!bl) break block3;
                }
                catch (RuntimeException runtimeException) {
                    throw 45.a(runtimeException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        return (double)(callSite + bl) * 45.d("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19448)), (long)l);
    }

    @Override
    public void 0(Object[] objectArray) {
        double d2 = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        String string = 14.0();
        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19449)) > l) {
            45 v0;
            block5: {
                block6: {
                    try {
                        try {
                            v0 = this;
                            if (string != null) break block5;
                            if (45.d("\u00ed", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19450)), (long)l) == false) break block6;
                        }
                        catch (RuntimeException runtimeException) {
                            throw 45.a(runtimeException);
                        }
                        throw new RuntimeException((String)((Object)45.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2167)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19451)) ^ l))));
                    }
                    catch (RuntimeException runtimeException) {
                        throw 45.a(runtimeException);
                    }
                }
                45.d("\u00fc", (Object)this, (double)(d2 * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 45.class, 1877))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19452)), (long)l);
                v0 = this;
            }
            45.d("\u00fc", (Object)v0, (boolean)45.b("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2168)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19453)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19454)), (long)l);
        }
    }

    @Override
    public double 7(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        double d2;
        block2: {
            block3: {
                d2 = (Double)objectArray[3];
                boolean bl2 = (Boolean)objectArray[2];
                long l = (Long)objectArray[1];
                String string = 14.0();
                try {
                    callSite = 45.d("\u00c4", (Object)45.d("\u00ed", (Object)45.d("\u00aa", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19455)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19456)), (long)l), (Object)((String)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19457)), (long)l);
                    bl = bl2;
                    if (string != null) break block2;
                    if (!bl) break block3;
                }
                catch (RuntimeException runtimeException) {
                    throw 45.a(runtimeException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        return (double)((callSite + bl) * 2) * d2;
    }

    @Override
    public double 4(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        double d2;
        block2: {
            block3: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[2];
                d2 = (Double)objectArray[1];
                String string = 14.0();
                try {
                    45.d("b", (Object)45.d("\u00ed", (Object)45.d("\u00aa", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19458)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19459)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19460)), (long)l);
                    callSite = 45.b("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2169)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19461)) ^ l));
                    bl = bl2;
                    if (string != null) break block2;
                    if (!bl) break block3;
                }
                catch (RuntimeException runtimeException) {
                    throw 45.a(runtimeException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        return (double)((callSite + bl) * 2) * d2;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public double 9(Object[] var1_1) {
        block16: {
            var2_2 = (Long)var1_1[0];
            var6_3 = (String)var1_1[1];
            var4_4 = (Double)var1_1[2];
            var8_5 = 2;
            var9_6 = 45.b("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2170)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19462)) ^ var2_2));
            var7_7 = 14.0();
            block10: for (var10_8 = 0; var10_8 < 45.d("\u00c4", var6_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19463)), (long)var2_2); ++var10_8) {
                v0 /* !! */  = (int)45.d("\u00c4", var6_3, (int)var10_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19464)), (long)var2_2);
                do {
                    block20: {
                        block19: {
                            block17: {
                                var11_9 /* !! */  = v0 /* !! */ ;
                                try {
                                    try {
                                        try {
                                            v1 = var11_9 /* !! */ ;
                                            v2 = var7_7;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19465)) >= var2_2) {
                                                if (v2 != null) break block16;
                                                v2 = var7_7;
                                            }
                                            if (v2 != null) break block17;
                                        }
                                        catch (RuntimeException v3) {
                                            throw 45.a(v3);
                                        }
                                        if (v1 == 45.b("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2171)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19466)) ^ var2_2))) {
                                            continue block10;
                                        }
                                    }
                                    catch (RuntimeException v4) {
                                        throw 45.a(v4);
                                    }
                                }
                                catch (RuntimeException v5) {
                                    throw 45.a(v5);
                                }
                                try {
                                    v6 /* !! */  =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2172);
                                    if (var2_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19467))) {
                                        v7 = 45.a("a", (int)v6 /* !! */ , (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19468)) ^ var2_2));
                                        if (var7_7 != null) break block19;
                                        v8 = 45.d("\u00c4", (Object)v7, (int)var11_9 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19469)), (long)var2_2);
                                    }
                                    ** GOTO lbl49
                                }
                                catch (RuntimeException v9) {
                                    throw 45.a(v9);
                                }
                            }
                            if (v8 >= 0) {
                                var9_6 = 45.b("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2173)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19470)) ^ var2_2));
                            }
                            v7 = 45.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2174)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19471)) ^ var2_2));
                        }
                        try {
                            v6 /* !! */  = (int)45.d("\u00c4", (Object)v7, (int)var11_9 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19472)), (long)var2_2);
lbl49:
                            // 2 sources

                            if (var7_7 != null) break block20;
                            if (v6 /* !! */  >= 0) continue block10;
                        }
                        catch (RuntimeException v10) {
                            throw 45.a(v10);
                        }
                        v6 /* !! */  = 0;
                    }
                    var8_5 = v6 /* !! */ ;
                    if (var7_7 == null) continue block10;
                    v0 /* !! */  = var8_5;
                } while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19473)) < var2_2);
            }
            v1 = v0 /* !! */  + var9_6;
        }
        return (double)v1 * var4_4;
    }

    @Override
    public double 4S(Object[] objectArray) {
        String string = (String)objectArray[0];
        double d2 = (Double)objectArray[1];
        long l = (Long)objectArray[3];
        double d3 = (Double)objectArray[2];
        boolean bl = (Boolean)objectArray[5];
        2l l2 = (2l)objectArray[4];
        long l3 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19474))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19475));
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = (double)(45.d("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19476)), (long)l) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 45.class, 1878)));
        objectArray2[5] = l3;
        objectArray2[4] = bl;
        objectArray2[3] = l2;
        objectArray2[2] = d3;
        objectArray2[1] = d2;
        objectArray2[0] = string;
        return (double)45.d("\u00c4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19477)), (long)l);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public double 9Y(Object[] var1_1) {
        block28: {
            block27: {
                block25: {
                    block26: {
                        block23: {
                            block24: {
                                block22: {
                                    block31: {
                                        block32: {
                                            var2_2 = (String)var1_1[0];
                                            var10_3 = (Double)var1_1[2];
                                            var4_4 = (Long)var1_1[5];
                                            var8_5 = (Double)var1_1[1];
                                            var6_6 = (Double)var1_1[6];
                                            var3_7 = (2l)var1_1[3];
                                            var12_8 = (Boolean)var1_1[4];
                                            v0 = var4_4;
                                            var13_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19478))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19479));
                                            var15_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19480))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19481));
                                            var17_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19482))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19483));
                                            var19_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19484))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19485));
                                            var21_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19486))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19487));
                                            var23_14 = 14.0();
                                            v1 = var6_6;
                                            if (var23_14 != null) break block22;
                                            if (v1 <= ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 45.class, 1879))) break block31;
                                            break block32;
                                            catch (RuntimeException v2) {
                                                throw 45.a(v2);
                                            }
                                        }
                                        try {
                                            block33: {
                                                v3 /* !! */  = 45.d("\u00ed", (Object)var3_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19488)), (long)var4_4);
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19489)) <= var4_4 || var23_14 != null) break block23;
                                                break block33;
                                                catch (RuntimeException v4) {
                                                    throw 45.a(v4);
                                                }
                                            }
                                            if (v3 /* !! */  > 0) break block24;
                                        }
                                        catch (RuntimeException v5) {
                                            throw 45.a(v5);
                                        }
                                    }
                                    v1 = var8_5;
                                }
                                return v1;
                            }
                            v3 /* !! */  = 45.d("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19490)), (long)var4_4);
                        }
                        try {
                            if (var23_14 != null) break block25;
                            if (v3 /* !! */  != false) break block26;
                        }
                        catch (RuntimeException v6) {
                            throw 45.a(v6);
                        }
                        v3 /* !! */  = (CallSite)true;
                        break block25;
                    }
                    v3 /* !! */  = var24_15 /* !! */  = (CallSite)false;
                }
                if (var4_4 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19491))) {
                    try {
                        if (var24_15 /* !! */  != false) {
                            v7 = new Object[1];
                            v7[0] = var13_9;
                            45.d("\u00c4", (Object)this, (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19492)), (long)var4_4);
                        }
                    }
                    catch (RuntimeException v8) {
                        throw 45.a(v8);
                    }
                }
                var25_16 = ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 45.class, 1880)) * var6_6;
                45.d("\u00c4", (Object)45.d("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19493)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19494)), (long)var4_4);
                try {
                    45.d("\u00c4", (Object)45.d("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19495)), (long)var4_4), (float)((float)var25_16), (float)((float)var25_16), (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 45.class, 240)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19496)), (long)var4_4);
                    v9 = new Object[1];
                    v9[0] = var19_12;
                    var27_17 = 45.d("\u00c4", (Object)var3_7, (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19497)), (long)var4_4) & 45.b("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2175)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19498)) ^ var4_4)) | (int)((double)45.d("\u00ed", (Object)var3_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19499)), (long)var4_4) * 45.d("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19500)), (long)var4_4)) << 45.b("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2176)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19501)) ^ var4_4));
                    v10 = new Object[1];
                    v10[0] = var21_13;
                    var28_18 = 45.d("b", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19503)), (long)var4_4);
                    cfr_temp_0 = var4_4 - ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19502));
                    v11 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                    45.d("\u00c4", (Object)45.d("\u00ed", (Object)45.d("\u00aa", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19504)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19505)), (long)var4_4), (Object)var2_2, (float)((float)((double)45.d("b", (double)(var8_5 * var28_18), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19506)), (long)var4_4) / var28_18 / var25_16)), (float)((float)((double)45.d("b", (double)(var10_3 * var28_18), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19507)), (long)var4_4) / var28_18 / var25_16)), (int)var27_17, (boolean)var12_8, (Object)45.d("\u00c4", (Object)45.d("\u00c4", (Object)45.d("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19508)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19509)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19510)), (long)var4_4), (Object)45.d("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19511)), (long)var4_4), (Object)45.d("\u00aa", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19512)), (long)var4_4), (int)0, (int)45.b("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2177)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19513)) ^ var4_4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19514)), (long)var4_4);
                    v12 = new Object[4];
                    v12[3] = var6_6;
                    v12[2] = var12_8;
                    v12[1] = var17_11;
                    v12[0] = var2_2;
                    var30_19 = var8_5 + 45.d("\u00c4", (Object)this, (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19515)), (long)var4_4);
                    if (v11 >= 0) ** GOTO lbl116
                }
                catch (Throwable var32_20) {
                    block30: {
                        block29: {
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19519)) < var4_4) ** GOTO lbl96
                            try {
                                try {
                                    v13 = this;
                                    if (var23_14 != null) break block29;
                                    45.d("\u00c4", (Object)45.d("\u00ed", (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19520)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19521)), (long)var4_4);
lbl96:
                                    // 2 sources

                                    if (var24_15 /* !! */  == false) break block30;
                                }
                                catch (RuntimeException v14) {
                                    throw 45.a(v14);
                                }
                                v13 = this;
                            }
                            catch (RuntimeException v15) {
                                throw 45.a(v15);
                            }
                        }
                        v16 = new Object[1];
                        v16[0] = var15_10;
                        45.d("\u00c4", (Object)v13, (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19522)), (long)var4_4);
                    }
                    throw var32_20;
                }
                v17 = this;
                if (var23_14 != null) break block27;
                try {
                    block34: {
                        45.d("\u00c4", (Object)45.d("\u00ed", (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19516)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19517)), (long)var4_4);
lbl116:
                        // 2 sources

                        if (var24_15 /* !! */  == false) break block28;
                        break block34;
                        catch (RuntimeException v18) {
                            throw 45.a(v18);
                        }
                    }
                    v17 = this;
                }
                catch (RuntimeException v19) {
                    throw 45.a(v19);
                }
            }
            v20 = new Object[1];
            v20[0] = var15_10;
            45.d("\u00c4", (Object)v17, (Object)v20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19518)), (long)var4_4);
        }
        return var30_19;
    }

    @Override
    public boolean 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        return (boolean)45.d("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19523)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void 5(Object[] var1_1) {
        block8: {
            block6: {
                block7: {
                    var2_2 = (Long)var1_1[0];
                    var4_3 = 14.0();
                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19524)) < var2_2) break block8;
                    v0 = this;
                    if (var4_3 != null) break block6;
                    try {
                        block9: {
                            v1 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19525);
                            if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19526))) ** GOTO lbl23
                            if (45.d("\u00ed", (Object)v0, (long)v1, (long)var2_2) != false) break block7;
                            break block9;
                            catch (RuntimeException v2) {
                                throw 45.a(v2);
                            }
                        }
                        throw new IllegalStateException((String)45.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2178)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19527)) ^ var2_2)));
                    }
                    catch (RuntimeException v3) {
                        throw 45.a(v3);
                    }
                }
                try {
                    v4 = this;
                    v1 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19528);
lbl23:
                    // 2 sources

                    45.d("\u00c4", (Object)45.d("\u00ed", (Object)v4, (long)v1, (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19529)), (long)var2_2);
                }
                catch (Throwable var5_4) {
                    45.d("\u00fc", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 45.class, 1882)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19533)), (long)var2_2);
                    45.d("\u00fc", (Object)this, (boolean)45.b("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2180)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19534)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19535)), (long)var2_2);
                    throw var5_4;
                }
                45.d("\u00fc", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 45.class, 1881)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19530)), (long)var2_2);
                v0 = this;
            }
            45.d("\u00fc", (Object)v0, (boolean)45.b("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2179)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19531)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19532)), (long)var2_2);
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
                        45.a = dev.krypton.d.a(-5059546513001020920L, -5073243864399095783L, MethodHandles.lookup().lookupClass()).a(189365192903056L);
                        var20 = 45.a ^ 30326976083168L;
                        var22_1 = (var20 ^ -5619268810760831603L) & 5238794380138233854L;
                        45.k = new Object[63];
                        45.l = new String[63];
                        45.b();
                        45.e = new HashMap<K, V>(13);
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
                        var18_4 = new String[4];
                        var16_5 = 0;
                        var15_6 = "h \u00e4\u007f\u0091K\u00f0\u0091\u0012$b\u009f\u009b\u009c\u0017\u0092\u00ecu\u00b0\u00e4\u00e2\u00c72\u000eah\u00dcY\u00e7q\u0084\\\u009e0\u00a3\u00c7\u00df\u00cfm\u00bfP\u00cd\u00efTP\u00b9c1\u0011v;\u00ffO-\u00c1R\u00c7\u009c\u00c6X\u008eM\u00bb\u009c\u00ab\u00bc\u0084\u00a2\u00a1\u00cd\u0016\r\u0019\u00d4\u00ac\n\u00b0*\u0014\u00f3\u00f9\u0016Ie\u00da\u0098\u0019\\\u00b6k\u00c9%\u0083\u00a3\u009e\u00a7\u00ce\u00c9\u001cw\u00b4\u00c0\u0083\u00f2S\u0082\u001c\u0093kO\u00c2\u0003\u00d7\u0016,\u00fe\u00e0V\u0004\u00b8(";
                        var17_7 = "h \u00e4\u007f\u0091K\u00f0\u0091\u0012$b\u009f\u009b\u009c\u0017\u0092\u00ecu\u00b0\u00e4\u00e2\u00c72\u000eah\u00dcY\u00e7q\u0084\\\u009e0\u00a3\u00c7\u00df\u00cfm\u00bfP\u00cd\u00efTP\u00b9c1\u0011v;\u00ffO-\u00c1R\u00c7\u009c\u00c6X\u008eM\u00bb\u009c\u00ab\u00bc\u0084\u00a2\u00a1\u00cd\u0016\r\u0019\u00d4\u00ac\n\u00b0*\u0014\u00f3\u00f9\u0016Ie\u00da\u0098\u0019\\\u00b6k\u00c9%\u0083\u00a3\u009e\u00a7\u00ce\u00c9\u001cw\u00b4\u00c0\u0083\u00f2S\u0082\u001c\u0093kO\u00c2\u0003\u00d7\u0016,\u00fe\u00e0V\u0004\u00b8(".length();
                        var14_8 = 40;
                        var13_9 = -1;
lbl25:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_9;
                            v4 = var15_6.substring(v3, v3 + var14_8);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl30:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = 45.a(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "\u0086\u00b99]\u009e\u008e\u00a4\u00e6\u00c8\u00f9+\u00de<\u00e9\u001cR\u00c8=\u008b\u00c9Y\u00ce\u00cf:2[B\u00a8>\u001evU\u00dfL\u00b9\u00b2Jp\u00e2\u00e1 \r5/\u00a3\u0018zf\u00e0y\u008c\u00e9g\u00f5(\u00ef=\u00a8\u00c3]\u000b\u0087\u00e2\u00d1\u00e1IZ.\u0097\u00b5\u00c1t\u001e";
                            var17_7 = "\u0086\u00b99]\u009e\u008e\u00a4\u00e6\u00c8\u00f9+\u00de<\u00e9\u001cR\u00c8=\u008b\u00c9Y\u00ce\u00cf:2[B\u00a8>\u001evU\u00dfL\u00b9\u00b2Jp\u00e2\u00e1 \r5/\u00a3\u0018zf\u00e0y\u008c\u00e9g\u00f5(\u00ef=\u00a8\u00c3]\u000b\u0087\u00e2\u00d1\u00e1IZ.\u0097\u00b5\u00c1t\u001e".length();
                            var14_8 = 40;
                            var13_9 = -1;
lbl39:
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
lbl44:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = 45.a(var19_10).intern();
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
lbl56:
                        // 1 sources

                        ** continue;
                    }
                }
                45.c = var18_4;
                45.d = new String[4];
                45.h = new HashMap<K, V>(13);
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
                var6_13 = new long[12];
                var3_14 = 0;
                var4_15 = "^\u0091p\u00b6\u0090k_\f\u00e8\u0097TWk\"\n\u0016\u00ee[u\u00ad\u00db\u008d\f\u00b5\u00f2\u00d8\u00aa\u0089\u00ef\u00f2\u00f3Fh\u00a7>\u00e3X\u0095\u00f2\u008c\u009b\u00d1\u00c3\u0090%\u00a5\u00ca\u00a1\u00f1p=\u00d9@\faQ\u00b6\u00b4T`\u0094\u0096w,QY\u00d0P\u0002\u00e8P\f.\u00d9\u00a7\u00e2M6mS";
                var5_16 = "^\u0091p\u00b6\u0090k_\f\u00e8\u0097TWk\"\n\u0016\u00ee[u\u00ad\u00db\u008d\f\u00b5\u00f2\u00d8\u00aa\u0089\u00ef\u00f2\u00f3Fh\u00a7>\u00e3X\u0095\u00f2\u008c\u009b\u00d1\u00c3\u0090%\u00a5\u00ca\u00a1\u00f1p=\u00d9@\faQ\u00b6\u00b4T`\u0094\u0096w,QY\u00d0P\u0002\u00e8P\f.\u00d9\u00a7\u00e2M6mS".length();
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
lbl83:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "\u0019\u00aft\f\u00fd\u00ffu\u00fb@~\u00b9|\u00df\u0018\u00ad'";
                    var5_16 = "\u0019\u00aft\f\u00fd\u00ffu\u00fb@~\u00b9|\u00df\u0018\u00ad'".length();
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
lbl96:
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
lbl109:
                // 1 sources

                ** continue;
            }
        }
        45.f = var6_13;
        45.g = new Integer[12];
        45.3 = new 45(var22_1);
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2181)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19536))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2182));
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10558)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10559)), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10560), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10561));
            45.d[n2] = 45.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 45.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10562)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10563)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10564)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19537))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2183));
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10565)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10566)), new IvParameterSpec(new byte[8])};
                    h.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10567), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2184))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2185))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2186))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 45.class, 2187));
            45.g[n2] = n3;
        }
        return g[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 45.b(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10568)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10569)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10570)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (45.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 52;
            case 1 -> 50;
            case 2 -> 36;
            case 3 -> 63;
            case 4 -> 13;
            case 5 -> 12;
            case 6 -> 51;
            case 7 -> 0;
            case 8 -> 62;
            case 9 -> 20;
            case 10 -> 56;
            case 11 -> 41;
            case 12 -> 43;
            case 13 -> 1;
            case 14 -> 29;
            case 15 -> 17;
            case 16 -> 9;
            case 17 -> 46;
            case 18 -> 44;
            case 19 -> 25;
            case 20 -> 28;
            case 21 -> 7;
            case 22 -> 57;
            case 23 -> 23;
            case 24 -> 38;
            case 25 -> 48;
            case 26 -> 24;
            case 27 -> 49;
            case 28 -> 42;
            case 29 -> 53;
            case 30 -> 31;
            case 31 -> 37;
            case 32 -> 5;
            case 33 -> 32;
            case 34 -> 39;
            case 35 -> 10;
            case 36 -> 60;
            case 37 -> 34;
            case 38 -> 30;
            case 39 -> 6;
            case 40 -> 21;
            case 41 -> 2;
            case 42 -> 40;
            case 43 -> 19;
            case 44 -> 54;
            case 45 -> 14;
            case 46 -> 26;
            case 47 -> 8;
            case 48 -> 45;
            case 49 -> 11;
            case 50 -> 47;
            case 51 -> 15;
            case 52 -> 33;
            case 53 -> 18;
            case 54 -> 61;
            case 55 -> 55;
            case 56 -> 3;
            case 57 -> 22;
            case 58 -> 16;
            case 59 -> 27;
            case 60 -> 59;
            case 61 -> 4;
            case 62 -> 35;
            default -> 58;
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
        45.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10571);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10572);
        objectArray[2] = Boolean.TYPE;
        45.l[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10573);
        objectArray[3] = Void.TYPE;
        45.l[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10574);
        objectArray[4] = Double.TYPE;
        45.l[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10575);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10576);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10577);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10578);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10579);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10580);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10581);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10582);
        objectArray[12] = Integer.TYPE;
        45.l[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10583);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10584);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10585);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10586);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10587);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10588);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10589);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10590);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10591);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10592);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10593);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10594);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10595);
        objectArray[25] = Float.TYPE;
        45.l[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10596);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10597);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10598);
        objectArray[28] = Long.TYPE;
        45.l[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10599);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10600);
        objectArray[30] = Character.TYPE;
        45.l[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10601);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10602);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10603);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10604);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10605);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10606);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10607);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10608);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10609);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10610);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10611);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10612);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10613);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10614);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10615);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10616);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10617);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10618);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10619);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10620);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10621);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10622);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10623);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10624);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10625);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10626);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10627);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10628);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10629);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10630);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10631);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10632);
        Object[] objectArray2 = objectArray;
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10633);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 45.e(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                45.k[n] = clazz = Class.forName(45.l[n]);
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
        Field field = 45.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 45.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 45.e(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = 45.l[n];
            int n2 = string.indexOf(8);
            Class clazz = 45.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 45.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 45.c(clazz3, string2, clazz2)) != null) {
                    45.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 45.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        45.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10634))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 45.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19538), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10635)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 45.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 45.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 45.e(l, l2);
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
                String string2 = 45.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = 45.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 45.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 45.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        45.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10636))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 45.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19539), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 45.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        45.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10637))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 45.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 45.class, 19540), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10638)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10639));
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
            if (c == '\u00ed' || c == '\u00fc' || c == '\u00aa' || c == 'H') {
                field = 45.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ed' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fc' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00aa' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 45.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c4' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'b' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10640)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10641)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10642)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 45.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10643)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10644)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 45.class, 10645)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(45.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(45.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(45.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

