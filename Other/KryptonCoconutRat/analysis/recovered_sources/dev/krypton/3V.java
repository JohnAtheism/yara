/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.0w;
import dev.krypton.1C;
import dev.krypton.1X;
import dev.krypton.1Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.3M;
import dev.krypton.3h;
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
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_332;
import net.minecraft.class_408;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public abstract class 3V
extends 3M {
    private static final String[] 81;
    private static final int 9j;
    private static final int 9M;
    private static final double[][] 80;
    private static final 2l 9o;
    private static final 2l 9r;
    private static final 2l 0;
    private static final 2l 9U;
    private static final 2l 9V;
    private static final 2l 9A;
    private static final 2l 9w;
    private static final 2l 9G;
    private static final 2l 9Q;
    private final String 9W;
    private final 2l 7;
    private final 2l 8a;
    private final 1X 8;
    private final Runnable[] 85;
    private final int[] 6;
    private final 2l 36;
    private final 2l 8G;
    private final 2l 3n;
    private final 2l 3;
    private final 2l 8d;
    private final 2l 92;
    private final 2l 9;
    private final 2l 9n;
    protected double 9X;
    protected double 9E;
    protected double 9R;
    protected int 4;
    private int 8N;
    private double 9S;
    private String 1;
    private 1C 8J;
    private 1C 3h;
    private 1C 8B;
    private 1C 8r;
    private final 1C[] 2;
    private static final long b;
    private static final String[] h;
    private static final String[] i;
    private static final Map j;
    private static final long[] n;
    private static final Integer[] o;
    private static final Map p;
    private static final long[] t;
    private static final Long[] u;
    private static final Map v;
    private static final Object[] A;
    private static final String[] B;

    protected 3V(String string, 2l l, long l2, double d2, 2l l3) {
        double d3;
        3V v;
        CallSite callSite;
        int n;
        long l4;
        int n2;
        int n3;
        int n4;
        long l5;
        block20: {
            block19: {
                int n5;
                CallSite callSite2;
                block17: {
                    block18: {
                        CallSite callSite3;
                        long l6;
                        block16: {
                            2l l7;
                            long l8;
                            block14: {
                                block15: {
                                    long l9 = l2 = b ^ l2;
                                    long l10 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13870))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13871));
                                    l6 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13872))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13873));
                                    long l11 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13874))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13875));
                                    int n6 = (int)(l11 >>> 48);
                                    int n7 = (int)(l11 << 16 >>> 48);
                                    int n8 = (int)(l11 << 32 >>> 32);
                                    long l12 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13876))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13877));
                                    int n9 = (int)(l12 >>> 32);
                                    int n10 = (int)(l12 << 32 >>> 48);
                                    int n11 = (int)(l12 << 48 >>> 48);
                                    l8 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13878))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13879));
                                    l5 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13880))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13881));
                                    long l13 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13882))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13883));
                                    long l14 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13884))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13885));
                                    n4 = (int)(l14 >>> 48);
                                    n3 = (int)(l14 << 16 >>> 32);
                                    n2 = (int)(l14 << 48 >>> 48);
                                    long l15 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13886))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13887));
                                    long l16 = l15 >>> 16;
                                    int n12 = (int)(l15 << 48 >>> 48);
                                    l4 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13888))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13889));
                                    super(l10, string);
                                    this.85 = new Runnable[]{() -> this.6(n9, (char)n10, (short)n11), () -> this.9(l16, (short)n12), () -> this.7(l13)};
                                    this.6 = new int[3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1621)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13890)) ^ l2))];
                                    n = 1Z.5();
                                    try {
                                        try {
                                            3V v2 = this;
                                            l7 = new 2l((short)n6, (char)n7, n8);
                                            if (n == 0) break block14;
                                            v2.36 = l7;
                                            this.8G = new 2l((short)n6, (char)n7, n8);
                                            this.3n = new 2l((short)n6, (char)n7, n8);
                                            this.3 = new 2l((short)n6, (char)n7, n8);
                                            this.8d = new 2l((short)n6, (char)n7, n8);
                                            this.92 = new 2l((short)n6, (char)n7, n8);
                                            this.9 = new 2l((short)n6, (char)n7, n8);
                                            this.9n = new 2l((short)n6, (char)n7, n8);
                                            3V.i("\u00c7", (Object)this, (int)3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1622)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13891)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13892)), (long)l2);
                                            3V.i("\u00c7", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1361)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13893)), (long)l2);
                                            this.2 = new 1C[3];
                                            this.9W = string;
                                            Object[] objectArray = new Object[1];
                                            objectArray[0] = l8;
                                            this.7 = 3V.i("G", (Object)l, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13894)), (long)l2);
                                            v2 = this;
                                            if (l3 != null) break block15;
                                        }
                                        catch (2Q q) {
                                            throw 3V.a(q);
                                        }
                                        callSite3 = null;
                                        break block16;
                                    }
                                    catch (2Q q) {
                                        throw 3V.a(q);
                                    }
                                }
                                l7 = l3;
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l8;
                            callSite3 = 3V.i("G", (Object)l7, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13895)), (long)l2);
                        }
                        v2.8a = callSite3;
                        Object[] objectArray = new Object[5];
                        objectArray[4] = null;
                        objectArray[3] = l6;
                        objectArray[2] = (int)3V.i("\u00c2", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13898)), (long)l2);
                        objectArray[1] = (int)3V.i("\u00c2", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13897)), (long)l2);
                        objectArray[0] = (int)3V.i("\u00c2", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13896)), (long)l2);
                        callSite = 3V.i("l", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13899)), (long)l2);
                        try {
                            try {
                                v = this;
                                callSite2 = callSite;
                                n5 = n;
                                if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13900))) break block17;
                                if (n5 == 0) break block18;
                                if (!(callSite2[1] > ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3V.class, 173)))) break block19;
                            }
                            catch (2Q q) {
                                throw 3V.a(q);
                            }
                            callSite2 = callSite;
                        }
                        catch (2Q q) {
                            throw 3V.a(q);
                        }
                    }
                    n5 = 0;
                }
                d3 = (double)callSite2[n5] * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1362));
                break block20;
            }
            d3 = d2;
        }
        3V.i("\u00c7", (Object)v, (double)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13901)), (long)l2);
        3V.i("\u00c7", (Object)this, (double)((double)callSite[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13902)), (long)l2);
        3V.i("\u00c7", (Object)this, (double)((double)callSite[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13903)), (long)l2);
        3V.i("\u00c7", (Object)this, (int)3V.i("\u00c2", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13904)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13905)), (long)l2);
        this.8 = new 1X(l5, l, arg_0 -> this.5((char)n4, n3, (short)n2, arg_0));
        block8: for (int i = 0; i < 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1623)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13906)) ^ l2)); ++i) {
            CallSite callSite4 = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13907)), (long)l2);
            int n13 = i;
            float f =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3V.class, 174);
            float f2 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3V.class, 175);
            float f3 = ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3V.class, 176)) - (float)i / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3V.class, 177));
            block9: while (true) {
                Object[] objectArray = new Object[4];
                Object[] objectArray2 = objectArray;
                objectArray[3] = l4;
                block10: while (true) {
                    objectArray2[2] = Float.valueOf(f3);
                    objectArray2[1] = Float.valueOf(f2);
                    objectArray2[0] = Float.valueOf(f);
                    callSite4[n13] = 3V.i("l", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13908)), (long)l2);
                    do {
                        float f4 = (float)((3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1624)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13909)) ^ l2)) + i * 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1625)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13910)) ^ l2))) % 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1626)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13911)) ^ l2))) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3V.class, 178));
                        do {
                            for (int j = 1; j < 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1627)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13912)) ^ l2)); ++j) {
                                CallSite callSite5 = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13913)), (long)l2)[j - 1];
                                callSite4 = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13914)), (long)l2);
                                n13 = j * 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1628)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13915)) ^ l2)) + i;
                                f = f4;
                                f2 = (float)callSite5[0];
                                f3 = (float)callSite5[1];
                                if (n == 0) continue block9;
                                Object[] objectArray3 = new Object[4];
                                objectArray2 = objectArray3;
                                objectArray3[3] = l4;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13916)) < l2) continue block10;
                                objectArray2[2] = Float.valueOf(f3);
                                objectArray2[1] = Float.valueOf(f2);
                                objectArray2[0] = Float.valueOf(f);
                                callSite4[n13] = 3V.i("l", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13917)), (long)l2);
                                if (n != 0) continue;
                            }
                        } while (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13918)));
                        if (n != 0) continue block8;
                    } while (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13919)));
                    break;
                }
                break;
            }
        }
    }

    protected abstract void 3A(Object[] var1);

    protected abstract void 37(Object[] var1);

    protected abstract void 3(int var1, int var2, short var3);

    public void method_25419() {
        long l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13920));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13921))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13922));
        int n = (int)(l2 >>> 32);
        int n2 = (int)(l2 << 32 >>> 48);
        int n3 = (int)(l2 << 48 >>> 48);
        3V.i("G", (Object)this, (int)n, (int)n2, (short)((short)n3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13923)), (long)l);
    }

    @Override
    public void method_25394(class_332 class_3322, int n, int n2, float f) {
        block12: {
            CallSite callSite;
            long l;
            block14: {
                int n3;
                block13: {
                    CallSite callSite2;
                    block11: {
                        l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13924));
                        n3 = 1Z.0();
                        try {
                            try {
                                try {
                                    callSite2 = 3V.i("\u00c2", (Object)3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13925)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13926)), (long)l);
                                    if (n3 != 0) break block11;
                                    if (callSite2 != this) break block12;
                                }
                                catch (2Q q) {
                                    throw 3V.a(q);
                                }
                                callSite = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13927)), (long)l);
                                if (n3 != 0) break block13;
                            }
                            catch (2Q q) {
                                throw 3V.a(q);
                            }
                            callSite2 = 3V.i("\u00c2", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13928)), (long)l);
                        }
                        catch (2Q q) {
                            throw 3V.a(q);
                        }
                    }
                    if (callSite2 == null) break block12;
                    callSite = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13929)), (long)l);
                }
                try {
                    try {
                        if (n3 != 0) break block14;
                        if (3V.i("\u00c2", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13930)), (long)l) instanceof class_408) break block12;
                    }
                    catch (2Q q) {
                        throw 3V.a(q);
                    }
                    callSite = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13931)), (long)l);
                }
                catch (2Q q) {
                    throw 3V.a(q);
                }
            }
            3V.i("G", (Object)3V.i("\u00c2", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13932)), (long)l), (Object)class_3322, (int)0, (int)0, (float)f, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13933)), (long)l);
        }
    }

    @Override
    protected double 6(Object[] objectArray) {
        return  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1363);
    }

    @Override
    protected double 6q(Object[] objectArray) {
        double d2;
        long l = (Long)objectArray[0];
        try {
            d2 = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13934)), (long)l) == null ? ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1364)) : ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1365));
        }
        catch (2Q q) {
            throw 3V.a(q);
        }
        return d2;
    }

    @Override
    protected void 2u(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13935))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13936));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13937))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13938));
        3V.i("\u00c7", (Object)this, (double)((double)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13939)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13940)), (long)l);
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l4;
        objectArray2[2] = Float.valueOf((float)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13943)), (long)l));
        objectArray2[1] = Float.valueOf((float)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13942)), (long)l));
        objectArray2[0] = Float.valueOf((float)(3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13941)), (long)l) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1366))));
        CallSite callSite = 3V.i("l", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13944)), (long)l);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = (int)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13951)), (long)l);
        objectArray3[3] = callSite & 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1633)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13950)) ^ l));
        objectArray3[2] = callSite >> 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1631)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13948)) ^ l)) & 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1632)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13949)) ^ l));
        objectArray3[1] = callSite >> 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1629)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13946)) ^ l)) & 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1630)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13947)) ^ l));
        objectArray3[0] = l3;
        3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13945)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13952)), (long)l);
    }

    @Override
    protected void 8x(Object[] objectArray) {
        int n;
        block30: {
            CallSite callSite;
            Object[] objectArray2;
            3V v;
            CallSite callSite2;
            reference var39_25;
            long l;
            int n2;
            int n3;
            int n4;
            3h h;
            long l2;
            block29: {
                Object[] objectArray3;
                3V v2;
                reference var41_26;
                long l3;
                long l4;
                long l5;
                int n5;
                int n6;
                int n7;
                long l6;
                block28: {
                    long l7;
                    block24: {
                        1C c;
                        block25: {
                            3V v3;
                            long l8;
                            block26: {
                                long l9;
                                block22: {
                                    l2 = (Long)objectArray[0];
                                    h = (3h)objectArray[1];
                                    long l10 = l2;
                                    long l11 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13953))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13954));
                                    n4 = (int)(l11 >>> 48);
                                    n3 = (int)(l11 << 16 >>> 32);
                                    n2 = (int)(l11 << 48 >>> 48);
                                    long l12 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13955))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13956));
                                    long l13 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13957))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13958));
                                    l8 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13959))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13960));
                                    long l14 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13961))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13962));
                                    int n8 = (int)(l14 >>> 32);
                                    int n9 = (int)(l14 << 32 >>> 48);
                                    int n10 = (int)(l14 << 48 >>> 48);
                                    l = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13963))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13964));
                                    l9 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13965))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13966));
                                    l6 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13967))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13968));
                                    long l15 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13969))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13970));
                                    n7 = (int)(l15 >>> 32);
                                    n6 = (int)(l15 << 32 >>> 48);
                                    n5 = (int)(l15 << 48 >>> 48);
                                    l7 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13971))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13972));
                                    l5 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13973))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13974));
                                    long l16 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13975))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13976));
                                    l4 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13977))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13978));
                                    long l17 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13979))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13980));
                                    l3 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13981))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13982));
                                    Object[] objectArray4 = new Object[12];
                                    objectArray4[11] = () -> this.3(n8, n9, (short)n10);
                                    objectArray4[10] = l;
                                    objectArray4[9] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13989)), (long)l2);
                                    objectArray4[8] = false;
                                    objectArray4[7] = false;
                                    objectArray4[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1370);
                                    objectArray4[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1369);
                                    objectArray4[4] = (double)(3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13987)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13988)), (long)l2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1368)));
                                    objectArray4[3] = (double)(3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13985)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13986)), (long)l2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1367)));
                                    objectArray4[2] = 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1635)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13984)) ^ l2));
                                    objectArray4[1] = 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1634)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13983)) ^ l2));
                                    objectArray4[0] = h;
                                    3V.i("G", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13990)), (long)l2);
                                    Object[] objectArray5 = new Object[7];
                                    objectArray5[6] = true;
                                    objectArray5[5] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13998)), (long)l2);
                                    objectArray5[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1375);
                                    objectArray5[3] = new 1C((double)(3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13992)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13993)), (long)l2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1371))), (double)(3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13994)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13995)), (long)l2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1372))), (double)(3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13996)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13997)), (long)l2) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1373))),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1374));
                                    objectArray5[2] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13991)), (long)l2);
                                    objectArray5[1] = l12;
                                    objectArray5[0] = h;
                                    3V.i("G", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 13999)), (long)l2);
                                    Object[] objectArray6 = new Object[12];
                                    objectArray6[11] = () -> this.8(l17);
                                    objectArray6[10] = l;
                                    objectArray6[9] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14006)), (long)l2);
                                    objectArray6[8] = true;
                                    objectArray6[7] = true;
                                    objectArray6[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1379);
                                    objectArray6[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1378);
                                    objectArray6[4] = (double)(3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14004)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14005)), (long)l2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1377)));
                                    objectArray6[3] = (double)(3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14002)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14003)), (long)l2) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1376)));
                                    objectArray6[2] = 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1637)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14001)) ^ l2));
                                    objectArray6[1] = 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1636)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14000)) ^ l2));
                                    objectArray6[0] = h;
                                    3V.i("G", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14007)), (long)l2);
                                    var39_25 = 3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14008)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14009)), (long)l2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1380));
                                    int n11 = 1Z.0();
                                    var41_26 = 3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14010)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14011)), (long)l2) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1381));
                                    callSite2 = 3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14012)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14013)), (long)l2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1382));
                                    Object[] objectArray7 = new Object[9];
                                    objectArray7[8] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1384);
                                    objectArray7[7] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14018)), (long)l2);
                                    objectArray7[6] = (double)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14017)), (long)l2);
                                    objectArray7[5] = l16;
                                    objectArray7[4] = (int)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14016)), (long)l2);
                                    objectArray7[3] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14015)), (long)l2);
                                    objectArray7[2] = new 1C((double)var39_25, (double)callSite2, (double)var41_26,  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1383));
                                    objectArray7[1] = 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1638)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14014)) ^ l2));
                                    objectArray7[0] = h;
                                    3V.i("G", (Object)this, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14019)), (long)l2);
                                    callSite2 += ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1385));
                                    3V.i("\u00c7", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14020)), (long)l2);
                                    3V.i("\u00c7", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14021)), (long)l2);
                                    3V.i("\u00c7", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14022)), (long)l2);
                                    3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14025)), (long)l2)[2] = null;
                                    3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14024)), (long)l2)[1] = null;
                                    3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14023)), (long)l2)[0] = null;
                                    c = new 1C((double)var39_25, (double)callSite2, (double)var41_26,  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1386));
                                    n = n11;
                                    try {
                                        block23: {
                                            try {
                                                try {
                                                    v3 = this;
                                                    if (n != 0) break block22;
                                                    if (3V.i("\u00c2", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14026)), (long)l2) != false) break block23;
                                                }
                                                catch (2Q q) {
                                                    throw 3V.a(q);
                                                }
                                                v2 = this;
                                                if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14027))) break block24;
                                                Object[] objectArray8 = new Object[3];
                                                objectArray8[2] = l13;
                                                objectArray8[1] = c;
                                                objectArray8[0] = h;
                                                3V.i("G", (Object)v2, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14028)), (long)l2);
                                                if (n == 0) break block25;
                                            }
                                            catch (2Q q) {
                                                throw 3V.a(q);
                                            }
                                        }
                                        v3 = this;
                                    }
                                    catch (2Q q) {
                                        throw 3V.a(q);
                                    }
                                }
                                try {
                                    block27: {
                                        try {
                                            try {
                                                if (n != 0) break block26;
                                                if (3V.i("\u00c2", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14029)), (long)l2) != true) break block27;
                                            }
                                            catch (2Q q) {
                                                throw 3V.a(q);
                                            }
                                            v2 = this;
                                            Object[] objectArray9 = new Object[3];
                                            objectArray9[2] = c;
                                            objectArray9[1] = h;
                                            objectArray3 = objectArray9;
                                            objectArray9[0] = l9;
                                            if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14030))) break block28;
                                            3V.i("G", (Object)v2, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14031)), (long)l2);
                                            if (n == 0) break block25;
                                        }
                                        catch (2Q q) {
                                            throw 3V.a(q);
                                        }
                                    }
                                    v3 = this;
                                }
                                catch (2Q q) {
                                    throw 3V.a(q);
                                }
                            }
                            Object[] objectArray10 = new Object[3];
                            objectArray10[2] = c;
                            objectArray10[1] = l8;
                            objectArray10[0] = h;
                            3V.i("G", (Object)v3, (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14032)), (long)l2);
                        }
                        callSite2 = 3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14033)), (long)l2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1387));
                        v2 = this;
                    }
                    Object[] objectArray11 = new Object[5];
                    objectArray11[4] = (double)callSite2;
                    objectArray11[3] = (double)var39_25;
                    objectArray11[2] = 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1639)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14034)) ^ l2));
                    objectArray11[1] = h;
                    objectArray3 = objectArray11;
                    objectArray11[0] = l7;
                }
                callSite2 = 3V.i("G", (Object)v2, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14035)), (long)l2);
                double d2 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1388);
                3V.i("\u00c7", (Object)this, (1C)new 1C((double)var39_25, (double)callSite2, (double)(var41_26 - d2 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1389))),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1390)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14036)), (long)l2);
                Object[] objectArray12 = new Object[5];
                objectArray12[4] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14037)), (long)l2);
                objectArray12[3] = n5;
                objectArray12[2] = h;
                objectArray12[1] = (int)((char)n6);
                objectArray12[0] = n7;
                3V.i("G", (Object)this, (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14038)), (long)l2);
                CallSite callSite3 = 3V.i("G", (Object)3V.i("G", (Object)3V.i("G", (Object)new StringBuilder(), (long)3V.i("l", (double)((double)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14039)), (long)l2) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1391))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14040)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14041)), (long)l2), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8168)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14042)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14043)), (long)l2);
                v = this;
                Object[] objectArray13 = new Object[4];
                objectArray13[3] = l6;
                objectArray13[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1392);
                objectArray13[1] = callSite3;
                objectArray13[0] = h;
                Object[] objectArray14 = new Object[5];
                objectArray14[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1394);
                objectArray14[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1393);
                objectArray14[2] = (double)callSite2;
                objectArray14[1] = h;
                objectArray14[0] = l5;
                Object[] objectArray15 = new Object[7];
                objectArray15[6] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14046)), (long)l2);
                objectArray15[5] = l3;
                objectArray15[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1395);
                objectArray15[3] = (double)3V.i("G", (Object)this, (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14045)), (long)l2);
                objectArray15[2] = (double)(var39_25 + var41_26 - 3V.i("G", (Object)this, (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14044)), (long)l2));
                objectArray15[1] = callSite3;
                objectArray2 = objectArray15;
                objectArray15[0] = h;
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14047)) <= l2) break block29;
                3V.i("G", (Object)v, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14048)), (long)l2);
                callSite = callSite2;
                if (n != 0) break block30;
                callSite2 = callSite + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1396));
                v = this;
                Object[] objectArray16 = new Object[3];
                objectArray16[2] = new 1C((double)var39_25, (double)callSite2, (double)var41_26,  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1397));
                objectArray16[1] = h;
                objectArray2 = objectArray16;
                objectArray16[0] = l4;
            }
            3V.i("G", (Object)v, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14049)), (long)l2);
            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14050)) >= l2) {
                callSite2 += ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1398));
                try {
                    if (3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14051)), (long)l2) != null) {
                        Object[] objectArray17 = new Object[12];
                        objectArray17[11] = () -> this.4((short)n4, n3, (short)n2);
                        objectArray17[10] = l;
                        objectArray17[9] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14054)), (long)l2);
                        objectArray17[8] = false;
                        objectArray17[7] = false;
                        objectArray17[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1401);
                        objectArray17[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1400);
                        objectArray17[4] = (double)callSite2;
                        objectArray17[3] = (double)(var39_25 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1399)));
                        objectArray17[2] = 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1641)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14053)) ^ l2));
                        objectArray17[1] = 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1640)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14052)) ^ l2));
                        objectArray17[0] = h;
                        callSite = 3V.i("G", (Object)this, (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14055)), (long)l2);
                    }
                }
                catch (2Q q) {
                    throw 3V.a(q);
                }
            }
        }
        try {
            if (0Z.5() == null) {
                1Z.8(++n);
            }
        }
        catch (2Q q) {
            throw 3V.a(q);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 7(Object[] var1_1) {
        block74: {
            block76: {
                block61: {
                    block75: {
                        block60: {
                            block57: {
                                var4_2 = (Long)var1_1[2];
                                var2_3 = (1C)var1_1[1];
                                var3_4 = (3h)var1_1[0];
                                v0 = var4_2 = 3V.b ^ var4_2;
                                var6_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14056))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14057));
                                var8_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14058))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14059));
                                var10_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14060))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14061));
                                var12_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14062))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14063));
                                var14_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14064))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14065));
                                var17_10 = 3V.i("G", (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14066)), (long)var4_2) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1402));
                                var19_11 = 3V.i("G", (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14067)), (long)var4_2) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1403));
                                var16_12 = 1Z.0();
                                var21_13 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1404);
                                var23_14 = -1;
                                var24_15 = 0;
                                while (var24_15 < ((CallSite)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14068)), (long)var4_2)).length) {
                                    block55: {
                                        block56: {
                                            block59: {
                                                block58: {
                                                    var25_16 = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14069)), (long)var4_2)[var24_15];
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            v1 = var16_12;
                                                                            if (var4_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14070))) break block55;
                                                                            if (v1 != 0) break block56;
                                                                            v2 = var25_16 >> 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1642)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14071)) ^ var4_2)) & 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1643)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14072)) ^ var4_2));
                                                                            if (var16_12 != 0) break block57;
                                                                        }
                                                                        catch (2Q v3) {
                                                                            throw 3V.a(v3);
                                                                        }
                                                                        if (v2 == 3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14073)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14074)), (long)var4_2)) {
                                                                        }
                                                                        ** GOTO lbl74
                                                                    }
                                                                    catch (2Q v4) {
                                                                        throw 3V.a(v4);
                                                                    }
                                                                    v5 /* !! */  = var25_16;
                                                                    if (var4_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14075)) || var16_12 != 0) break block58;
                                                                }
                                                                catch (2Q v6) {
                                                                    throw 3V.a(v6);
                                                                }
                                                                if ((v5 /* !! */  >> 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1644)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14076)) ^ var4_2)) & 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1645)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14077)) ^ var4_2))) == 3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14078)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14079)), (long)var4_2)) {
                                                                }
                                                                ** GOTO lbl74
                                                            }
                                                            catch (2Q v7) {
                                                                throw 3V.a(v7);
                                                            }
                                                            v8 /* !! */  = (int)var25_16;
                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14080)) > var4_2) {
                                                                if (var16_12 != 0) break block59;
                                                            }
                                                            ** GOTO lbl73
                                                        }
                                                        catch (2Q v9) {
                                                            throw 3V.a(v9);
                                                        }
                                                        v5 /* !! */  = (CallSite)(v8 /* !! */  & 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1646)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14081)) ^ var4_2)));
                                                    }
                                                    catch (2Q v10) {
                                                        throw 3V.a(v10);
                                                    }
                                                }
                                                try {
                                                    if (v5 /* !! */  == 3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14082)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14083)), (long)var4_2)) {
                                                        v11 = var24_15;
                                                    }
                                                    ** GOTO lbl74
                                                }
                                                catch (2Q v12) {
                                                    throw 3V.a(v12);
                                                }
                                            }
                                            var23_14 = v11;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14084)) < var4_2) break block56;
                                            try {
                                                v8 /* !! */  = var16_12;
lbl73:
                                                // 2 sources

                                                if (v8 /* !! */  == 0) break;
lbl74:
                                                // 4 sources

                                                ++var24_15;
                                            }
                                            catch (2Q v13) {
                                                throw 3V.a(v13);
                                            }
                                        }
                                        v1 = var16_12;
                                    }
                                    if (v1 == 0) continue;
                                }
                                if (var4_2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14085))) {
                                    v2 = var24_15 = 0;
                                }
                            }
                            while (var24_15 < 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1647)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14086)) ^ var4_2))) {
                                v14 = 0;
                                if (var4_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14087)) || var16_12 != 0) break block60;
                                for (var25_16 = (reference)(v4374134); var25_16 < 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1648)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14088)) ^ var4_2)); ++var25_16) {
                                    block73: {
                                        block72: {
                                            block71: {
                                                block70: {
                                                    block69: {
                                                        block68: {
                                                            block67: {
                                                                block66: {
                                                                    block65: {
                                                                        block64: {
                                                                            block63: {
                                                                                block62: {
                                                                                    var26_17 = var24_15 * 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1649)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14089)) ^ var4_2)) + var25_16;
                                                                                    var27_19 = 3V.i("G", (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14090)), (long)var4_2) + (double)var25_16 * var17_10;
                                                                                    v15 = 3V.i("G", (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14091)), (long)var4_2);
                                                                                    if (var4_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14092))) {
                                                                                        if (var16_12 != 0) break block61;
                                                                                        v15 = v15 + (double)var24_15 * var19_11;
                                                                                    }
                                                                                    var29_20 = v15;
                                                                                    try {
                                                                                        v16 = var25_16 == 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1650)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14093)) ^ var4_2)) ? 3V.i("G", (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14094)), (long)var4_2) : 3V.i("G", (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14095)), (long)var4_2) + (double)(var25_16 + true) * var17_10 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1405));
                                                                                    }
                                                                                    catch (2Q v17) {
                                                                                        throw 3V.a(v17);
                                                                                    }
                                                                                    var31_21 = v16;
                                                                                    try {
                                                                                        v18 = var24_15 == 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1651)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14096)) ^ var4_2)) ? 3V.i("G", (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14097)), (long)var4_2) : 3V.i("G", (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14098)), (long)var4_2) + (double)(var24_15 + 1) * var19_11 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1406));
                                                                                    }
                                                                                    catch (2Q v19) {
                                                                                        throw 3V.a(v19);
                                                                                    }
                                                                                    var33_22 = v18;
                                                                                    try {
                                                                                        v20 /* !! */  = var24_15;
                                                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14099)) <= var4_2 || var16_12 != 0) break block62;
                                                                                        if (v20 /* !! */  != 0) break block63;
                                                                                    }
                                                                                    catch (2Q v21) {
                                                                                        throw 3V.a(v21);
                                                                                    }
                                                                                    v20 /* !! */  = (int)var25_16;
                                                                                }
                                                                                try {
                                                                                    if (v20 /* !! */  != 0) break block63;
                                                                                    v22 = var21_13;
                                                                                    break block64;
                                                                                }
                                                                                catch (2Q v23) {
                                                                                    throw 3V.a(v23);
                                                                                }
                                                                            }
                                                                            v22 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1407);
                                                                        }
                                                                        var35_23 = v22;
                                                                        try {
                                                                            v24 /* !! */  = var24_15;
                                                                            if (var4_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14100)) || var16_12 != 0) break block65;
                                                                            if (v24 /* !! */  != 0) break block66;
                                                                        }
                                                                        catch (2Q v25) {
                                                                            throw 3V.a(v25);
                                                                        }
                                                                        v24 /* !! */  = (int)var25_16;
                                                                    }
                                                                    try {
                                                                        if (v24 /* !! */  != 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1652)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14101)) ^ var4_2))) break block66;
                                                                        v26 = var21_13;
                                                                        break block67;
                                                                    }
                                                                    catch (2Q v27) {
                                                                        throw 3V.a(v27);
                                                                    }
                                                                }
                                                                v26 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1408);
                                                            }
                                                            var37_24 = v26;
                                                            try {
                                                                try {
                                                                    v28 /* !! */  = var24_15;
                                                                    if (var4_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14102)) || var16_12 != 0) break block68;
                                                                    if (v28 /* !! */  != 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1653)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14103)) ^ var4_2))) break block69;
                                                                }
                                                                catch (2Q v29) {
                                                                    throw 3V.a(v29);
                                                                }
                                                                v28 /* !! */  = (int)var25_16;
                                                            }
                                                            catch (2Q v30) {
                                                                throw 3V.a(v30);
                                                            }
                                                        }
                                                        try {
                                                            if (v28 /* !! */  != 0) break block69;
                                                            v31 = var21_13;
                                                            break block70;
                                                        }
                                                        catch (2Q v32) {
                                                            throw 3V.a(v32);
                                                        }
                                                    }
                                                    v31 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1409);
                                                }
                                                var39_25 = v31;
                                                try {
                                                    try {
                                                        v33 /* !! */  = var24_15;
                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14104)) < var4_2 || var16_12 != 0) break block71;
                                                        if (v33 /* !! */  != 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1654)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14105)) ^ var4_2))) break block72;
                                                    }
                                                    catch (2Q v34) {
                                                        throw 3V.a(v34);
                                                    }
                                                    v33 /* !! */  = (int)var25_16;
                                                }
                                                catch (2Q v35) {
                                                    throw 3V.a(v35);
                                                }
                                            }
                                            try {
                                                if (v33 /* !! */  != 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1655)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14106)) ^ var4_2))) break block72;
                                                v36 = var21_13;
                                                break block73;
                                            }
                                            catch (2Q v37) {
                                                throw 3V.a(v37);
                                            }
                                        }
                                        v36 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1410);
                                    }
                                    var41_26 = v36;
                                    v38 = new Object[2];
                                    v38[1] = var8_6;
                                    v38[0] = (int)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14108)), (long)var4_2)[var26_17];
                                    v39 = new Object[2];
                                    v39[1] = (int)3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1656)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14110)) ^ var4_2));
                                    v39[0] = var10_7;
                                    3V.i("G", (Object)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14107)), (long)var4_2), (Object)v38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14109)), (long)var4_2), (Object)v39, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14111)), (long)var4_2);
                                    v40 = new Object[10];
                                    v40[9] = var41_26;
                                    v40[8] = var39_25;
                                    v40[7] = var37_24;
                                    v40[6] = var12_8;
                                    v40[5] = var35_23;
                                    v40[4] = (double)var33_22;
                                    v40[3] = (double)var31_21;
                                    v40[2] = (double)var29_20;
                                    v40[1] = (double)var27_19;
                                    v40[0] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14112)), (long)var4_2);
                                    3V.i("G", (Object)var3_4, (Object)v40, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14113)), (long)var4_2);
                                    if (var16_12 == 0) continue;
                                }
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14114)) >= var4_2) {
                                    ++var24_15;
                                    if (var16_12 == 0) continue;
                                }
                                break block74;
                            }
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14115)) < var4_2) break block74;
                            v14 = var23_14;
                        }
                        try {
                            if (var16_12 != 0) break block75;
                            if (v14 < 0) break block76;
                        }
                        catch (2Q v41) {
                            throw 3V.a(v41);
                        }
                        var24_15 = var23_14 / 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1657)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14116)) ^ var4_2));
                        v14 = var23_14 % 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1658)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14117)) ^ var4_2));
                    }
                    var25_16 = (reference)v14;
                    v42 = 3V.i("G", (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14118)), (long)var4_2) + (double)var25_16 * var17_10;
                }
                var26_18 = v42;
                var28_27 = 3V.i("G", (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14119)), (long)var4_2) + (double)var24_15 * var19_11;
                v43 = new Object[7];
                v43[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1415);
                v43[5] = (double)(var28_27 + var19_11 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1414)));
                v43[4] = var6_5;
                v43[3] = (double)(var26_18 + var17_10 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1413)));
                v43[2] = (double)(var28_27 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1412)));
                v43[1] = (double)(var26_18 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1411)));
                v43[0] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14120)), (long)var4_2);
                3V.i("G", (Object)var3_4, (Object)v43, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14121)), (long)var4_2);
                v44 = new Object[7];
                v44[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1420);
                v44[5] = (double)(var28_27 + var19_11 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1419)));
                v44[4] = var6_5;
                v44[3] = (double)(var26_18 + var17_10 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1418)));
                v44[2] = (double)(var28_27 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1417)));
                v44[1] = (double)(var26_18 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1416)));
                v44[0] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14122)), (long)var4_2);
                3V.i("G", (Object)var3_4, (Object)v44, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14123)), (long)var4_2);
                v45 = new Object[2];
                v45[1] = var8_6;
                v45[0] = (int)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14125)), (long)var4_2)[var23_14];
                v46 = new Object[2];
                v46[1] = (int)3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1659)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14127)) ^ var4_2));
                v46[0] = var10_7;
                3V.i("G", (Object)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14124)), (long)var4_2), (Object)v45, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14126)), (long)var4_2), (Object)v46, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14128)), (long)var4_2);
                v47 = new Object[7];
                v47[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1425);
                v47[5] = (double)(var28_27 + var19_11 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1424)));
                v47[4] = var6_5;
                v47[3] = (double)(var26_18 + var17_10 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1423)));
                v47[2] = (double)(var28_27 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1422)));
                v47[1] = (double)(var26_18 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1421)));
                v47[0] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14129)), (long)var4_2);
                3V.i("G", (Object)var3_4, (Object)v47, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14130)), (long)var4_2);
            }
            v48 = new Object[9];
            v48[8] = 0;
            v48[7] = null;
            v48[6] = null;
            v48[5] = null;
            v48[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1426);
            v48[3] = var2_3;
            v48[2] = var14_9;
            v48[1] = 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1660)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14131)) ^ var4_2));
            v48[0] = var3_4;
            3V.i("G", (Object)this, (Object)v48, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14132)), (long)var4_2);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 4K(Object[] var1_1) {
        block15: {
            var4_2 = (Long)var1_1[0];
            var2_3 = (1C)var1_1[2];
            var3_4 = (3h)var1_1[1];
            v0 = var4_2 = 3V.b ^ var4_2;
            var6_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14133))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14134));
            var8_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14135))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14136));
            var10_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14137))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14138));
            var12_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14139))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14140));
            var14_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14141))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14142));
            var16_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14143))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14144));
            var18_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14145))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14146));
            var20_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14147))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14148));
            var22_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14149))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14150));
            3V.i("\u00c7", (Object)this, (1C)new 1C((double)3V.i("G", (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14151)), (long)var4_2), (double)3V.i("G", (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14152)), (long)var4_2), (double)3V.i("G", (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14153)), (long)var4_2), (double)(3V.i("G", (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14154)), (long)var4_2) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1427)))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14155)), (long)var4_2);
            v1 = new Object[6];
            v1[5] = (double)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14164)), (long)var4_2);
            v1[4] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14162)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14163)), (long)var4_2);
            v1[3] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14160)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14161)), (long)var4_2);
            v1[2] = var8_6;
            v1[1] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14158)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14159)), (long)var4_2);
            v1[0] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14156)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14157)), (long)var4_2);
            3V.i("G", (Object)var3_4, (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14165)), (long)var4_2);
            v2 = 1Z.0();
            v3 = new Object[6];
            v3[5] = var6_5;
            v3[4] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14174)), (long)var4_2);
            v3[3] = (double)(3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14172)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14173)), (long)var4_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1428)));
            v3[2] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14170)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14171)), (long)var4_2);
            v3[1] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14168)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14169)), (long)var4_2);
            v3[0] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14166)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14167)), (long)var4_2);
            3V.i("G", (Object)var3_4, (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14175)), (long)var4_2);
            v4 = new Object[6];
            v4[5] = var6_5;
            v4[4] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14184)), (long)var4_2);
            v4[3] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14182)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14183)), (long)var4_2);
            v4[2] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14180)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14181)), (long)var4_2);
            v4[1] = (double)(3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14178)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14179)), (long)var4_2) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1429)));
            v4[0] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14176)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14177)), (long)var4_2);
            3V.i("G", (Object)var3_4, (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14185)), (long)var4_2);
            v5 = new Object[6];
            v5[5] = var6_5;
            v5[4] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14194)), (long)var4_2);
            v5[3] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14192)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14193)), (long)var4_2);
            v5[2] = (double)(3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14190)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14191)), (long)var4_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1430)));
            v5[1] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14188)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14189)), (long)var4_2);
            v5[0] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14186)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14187)), (long)var4_2);
            3V.i("G", (Object)var3_4, (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14195)), (long)var4_2);
            v6 = new Object[6];
            v6[5] = var6_5;
            v6[4] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14204)), (long)var4_2);
            v6[3] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14202)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14203)), (long)var4_2);
            v6[2] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14200)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14201)), (long)var4_2);
            v6[1] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14198)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14199)), (long)var4_2);
            v6[0] = (double)(3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14196)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14197)), (long)var4_2) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1431)));
            3V.i("G", (Object)var3_4, (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14205)), (long)var4_2);
            var25_14 = 3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14206)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14207)), (long)var4_2) + 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14208)), (long)var4_2) * 3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14209)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14210)), (long)var4_2);
            var27_15 = 3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14211)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14212)), (long)var4_2) + (( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1432)) - 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14213)), (long)var4_2)) * 3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14214)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14215)), (long)var4_2);
            v7 = new Object[2];
            v7[1] = var10_7;
            v7[0] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14217)), (long)var4_2);
            v8 = new Object[2];
            v8[1] = (int)3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1661)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14219)) ^ var4_2));
            v8[0] = var12_8;
            v9 = new Object[6];
            v9[5] = 3V.i("G", (Object)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14216)), (long)var4_2), (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14218)), (long)var4_2), (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14220)), (long)var4_2);
            v9[4] = var16_10;
            v9[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1433);
            v9[2] = (double)var27_15;
            v9[1] = (double)var25_14;
            v9[0] = var3_4;
            3V.i("G", (Object)this, (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14221)), (long)var4_2);
            v10 = new Object[9];
            v10[8] = 0;
            v10[7] = null;
            v10[6] = null;
            v10[5] = null;
            v10[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1434);
            v10[3] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14223)), (long)var4_2);
            v10[2] = var22_13;
            v10[1] = 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1662)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14222)) ^ var4_2));
            v10[0] = var3_4;
            3V.i("G", (Object)this, (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14224)), (long)var4_2);
            3V.i("\u00c7", (Object)this, (1C)new 1C((double)3V.i("G", (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14225)), (long)var4_2), (double)(3V.i("G", (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14226)), (long)var4_2) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1435))), (double)3V.i("G", (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14227)), (long)var4_2),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1436)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14228)), (long)var4_2);
            var29_16 = 3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14229)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14230)), (long)var4_2);
            var31_17 = 3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14231)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14232)), (long)var4_2) - var29_16;
            var24_18 = v2;
            for (var33_19 = 0; var33_19 < 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1663)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14233)) ^ var4_2)); ++var33_19) {
                block18: {
                    block16: {
                        block17: {
                            try {
                                try {
                                    try {
                                        v11 = this;
                                        v12 = var24_18;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14234)) >= var4_2) {
                                            if (v12 != 0) break block15;
                                            v12 = var24_18;
                                        }
                                        if (v12 != 0) break block16;
                                    }
                                    catch (2Q v13) {
                                        throw 3V.a(v13);
                                    }
                                    v14 = new Object[4];
                                    v14[3] = var20_12;
                                    v14[2] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3V.class, 181));
                                    v14[1] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3V.class, 180));
                                    v14[0] = Float.valueOf((float)var33_19 / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3V.class, 179)));
                                    v15 = new Object[2];
                                    v15[1] = var14_9;
                                    v15[0] = (int)3V.i("l", (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14236)), (long)var4_2);
                                    v16 = new Object[2];
                                    v16[1] = (int)3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1664)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14238)) ^ var4_2));
                                    v16[0] = var12_8;
                                    3V.i("G", (Object)3V.i("G", (Object)3V.i("\u00c2", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14235)), (long)var4_2), (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14237)), (long)var4_2), (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14239)), (long)var4_2);
                                    v17 = new Object[4];
                                    v17[3] = var20_12;
                                    v17[2] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3V.class, 184));
                                    v17[1] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3V.class, 183));
                                    v17[0] = Float.valueOf((float)(var33_19 + 1) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3V.class, 182)));
                                    v18 = new Object[2];
                                    v18[1] = var14_9;
                                    v18[0] = (int)3V.i("l", (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14241)), (long)var4_2);
                                    v19 = new Object[2];
                                    v19[1] = (int)3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1665)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14243)) ^ var4_2));
                                    v19[0] = var12_8;
                                    3V.i("G", (Object)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14240)), (long)var4_2), (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14242)), (long)var4_2), (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14244)), (long)var4_2);
lbl171:
                                    // 2 sources

                                    while (true) {
                                        if (var33_19 != 0) break block17;
                                        break;
                                    }
                                }
                                catch (2Q v20) {
                                    throw 3V.a(v20);
                                }
                                v21 = 3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14245)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14246)), (long)var4_2);
                                break block18;
                            }
                            catch (2Q v22) {
                                throw 3V.a(v22);
                            }
                        }
                        v23 = this;
                    }
                    v21 = 3V.i("G", (Object)3V.i("\u00c2", (Object)v23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14247)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14248)), (long)var4_2) + var29_16 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1437)) + var31_17 * (double)var33_19 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1438));
                }
                var34_21 = v21;
                try {
                    v24 = var33_19 == 5 ? 3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14249)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14250)), (long)var4_2) : 3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14251)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14252)), (long)var4_2) + var29_16 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1439)) + var31_17 * (double)(var33_19 + 1) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1440)) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1441));
                }
                catch (2Q v25) {
                    throw 3V.a(v25);
                }
                var36_22 = v24;
                try {
                    v26 /* !! */  = var33_19 == 0 ? (double)(var29_16 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1442))) : ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1443));
                }
                catch (2Q v27) {
                    throw 3V.a(v27);
                }
                var38_23 = v26 /* !! */ ;
                try {
                    v28 /* !! */  = var33_19 == 5 ? (double)(var29_16 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1444))) : ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1445));
                }
                catch (2Q v29) {
                    throw 3V.a(v29);
                }
                var40_24 = v28 /* !! */ ;
                v30 = new Object[11];
                v30[10] = var40_24;
                v30[9] = var38_23;
                v30[8] = var40_24;
                v30[7] = var38_23;
                v30[6] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14257)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14258)), (long)var4_2);
                v30[5] = (double)var36_22;
                v30[4] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14255)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14256)), (long)var4_2);
                v30[3] = var18_11;
                v30[2] = (double)var34_21;
                v30[1] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14254)), (long)var4_2);
                v30[0] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14253)), (long)var4_2);
                3V.i("G", (Object)var3_4, (Object)v30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14259)), (long)var4_2);
                if (var24_18 == 0) continue;
            }
            ** while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14260)) <= var4_2)
lbl226:
            // 1 sources

            v11 = this;
        }
        var33_20 = 3V.i("G", (Object)3V.i("\u00c2", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14261)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14262)), (long)var4_2) + var29_16 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1446)) + var31_17 * 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14263)), (long)var4_2) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1447));
        v31 = new Object[4];
        v31[3] = var20_12;
        v31[2] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3V.class, 186));
        v31[1] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3V.class, 185));
        v31[0] = Float.valueOf((float)(3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14267)), (long)var4_2) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1451))));
        v32 = new Object[2];
        v32[1] = var14_9;
        v32[0] = (int)3V.i("l", (Object)v31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14268)), (long)var4_2);
        v33 = new Object[2];
        v33[1] = (int)3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1666)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14270)) ^ var4_2));
        v33[0] = var12_8;
        v34 = new Object[6];
        v34[5] = 3V.i("G", (Object)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14266)), (long)var4_2), (Object)v32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14269)), (long)var4_2), (Object)v33, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14271)), (long)var4_2);
        v34[4] = var16_10;
        v34[3] = (double)(var29_16 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1449)) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1450)));
        v34[2] = (double)(3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14264)), (long)var4_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14265)), (long)var4_2) + var29_16 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1448)));
        v34[1] = (double)var33_20;
        v34[0] = var3_4;
        3V.i("G", (Object)this, (Object)v34, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14272)), (long)var4_2);
        v35 = new Object[9];
        v35[8] = 0;
        v35[7] = null;
        v35[6] = null;
        v35[5] = null;
        v35[4] = (double)(var29_16 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1452)));
        v35[3] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14274)), (long)var4_2);
        v35[2] = var22_13;
        v35[1] = 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1667)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14273)) ^ var4_2));
        v35[0] = var3_4;
        3V.i("G", (Object)this, (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14275)), (long)var4_2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 4(Object[] var1_1) {
        block52: {
            block53: {
                block54: {
                    block51: {
                        block49: {
                            block50: {
                                block36: {
                                    var4_2 = (1C)var1_1[2];
                                    var5_3 = (3h)var1_1[0];
                                    var2_4 = (Long)var1_1[1];
                                    v0 = var2_4 = 3V.b ^ var2_4;
                                    var6_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14276))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14277));
                                    var8_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14278))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14279));
                                    var10_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14280))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14281));
                                    var12_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14282))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14283));
                                    var14_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14284))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14285));
                                    var16_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14286))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14287));
                                    var18_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14288))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14289));
                                    var20_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14290))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14291));
                                    var22_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14292))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14293));
                                    var24_14 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14294))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14295));
                                    var26_15 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14296))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14297));
                                    var28_16 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14298))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14299));
                                    var30_17 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14300))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14301));
                                    var32_18 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14302))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14303));
                                    var34_19 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14304))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14305));
                                    var36_20 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14306))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14307));
                                    var38_21 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14308))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14309));
                                    var40_22 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14310))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14311));
                                    var42_23 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14312))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14313));
                                    var49_24 = new String[]{3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1668)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14314)) ^ var2_4)), 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1669)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14315)) ^ var2_4)), 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1670)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14316)) ^ var2_4))};
                                    var50_25 = new int[]{(int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14317)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14318)), (long)var2_4), (int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14319)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14320)), (long)var2_4), (int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14321)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14322)), (long)var2_4)};
                                    var51_26 = 3V.i("G", (Object)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14323)), (long)var2_4);
                                    var48_29 = 1Z.0();
                                    block30: for (var53_27 = 0; var53_27 < 3; ++var53_27) {
                                        v1 = this;
                                        v2 = var5_3;
                                        do {
                                            block47: {
                                                block48: {
                                                    block45: {
                                                        block46: {
                                                            block43: {
                                                                block44: {
                                                                    block41: {
                                                                        block42: {
                                                                            block39: {
                                                                                block40: {
                                                                                    block37: {
                                                                                        block38: {
                                                                                            v3 = new Object[5];
                                                                                            v3[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1455);
                                                                                            v3[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1454);
                                                                                            v3[2] = (double)var51_26;
                                                                                            v3[1] = var5_3;
                                                                                            v3[0] = var36_20;
                                                                                            v4 = new Object[7];
                                                                                            v4[6] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14326)), (long)var2_4);
                                                                                            v4[5] = var40_22;
                                                                                            v4[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1456);
                                                                                            v4[3] = (double)3V.i("G", (Object)this, (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14325)), (long)var2_4);
                                                                                            v4[2] = (double)(3V.i("G", (Object)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14324)), (long)var2_4) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1453)));
                                                                                            v4[1] = var49_24[var53_27];
                                                                                            v4[0] = v2;
                                                                                            3V.i("G", (Object)v1, (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14327)), (long)var2_4);
                                                                                            var54_34 = 3V.i("l", (int)var50_25[var53_27], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14328)), (long)var2_4);
                                                                                            v5 = new Object[4];
                                                                                            v5[3] = var24_14;
                                                                                            v5[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1457);
                                                                                            v5[1] = var54_34;
                                                                                            v5[0] = var5_3;
                                                                                            v6 = new Object[5];
                                                                                            v6[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1459);
                                                                                            v6[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1458);
                                                                                            v6[2] = (double)var51_26;
                                                                                            v6[1] = var5_3;
                                                                                            v6[0] = var36_20;
                                                                                            v7 = new Object[7];
                                                                                            v7[6] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14332)), (long)var2_4);
                                                                                            v7[5] = var40_22;
                                                                                            v7[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1460);
                                                                                            v7[3] = (double)3V.i("G", (Object)this, (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14331)), (long)var2_4);
                                                                                            v7[2] = (double)(3V.i("G", (Object)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14329)), (long)var2_4) - 3V.i("G", (Object)this, (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14330)), (long)var2_4));
                                                                                            v7[1] = var54_34;
                                                                                            v7[0] = var5_3;
                                                                                            3V.i("G", (Object)this, (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14333)), (long)var2_4);
                                                                                            if (var48_29 != 0) break block36;
                                                                                            var55_35 = new 1C((double)3V.i("G", (Object)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14334)), (long)var2_4), (double)(var51_26 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1461))), (double)3V.i("G", (Object)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14335)), (long)var2_4),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1462));
                                                                                            try {
                                                                                                3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14336)), (long)var2_4)[var53_27] = var55_35;
                                                                                                v8 = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14337)), (long)var2_4);
                                                                                                v9 /* !! */  = var53_27;
                                                                                                if (var48_29 != 0) break block37;
                                                                                                if (v9 /* !! */  != 0) break block38;
                                                                                            }
                                                                                            catch (2Q v10) {
                                                                                                throw 3V.a(v10);
                                                                                            }
                                                                                            v9 /* !! */  = 0;
                                                                                            break block37;
                                                                                        }
                                                                                        v9 /* !! */  = (int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14338)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14339)), (long)var2_4);
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            v11 /* !! */  = var53_27;
                                                                                            v12 = var48_29;
                                                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14340)) > var2_4) {
                                                                                                if (v12 != 0) break block39;
                                                                                                v12 = 1;
                                                                                            }
                                                                                            if (v11 /* !! */  != v12) break block40;
                                                                                        }
                                                                                        catch (2Q v13) {
                                                                                            throw 3V.a(v13);
                                                                                        }
                                                                                        v11 /* !! */  = 0;
                                                                                        break block39;
                                                                                    }
                                                                                    catch (2Q v14) {
                                                                                        throw 3V.a(v14);
                                                                                    }
                                                                                }
                                                                                v11 /* !! */  = (int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14341)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14342)), (long)var2_4);
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    v15 /* !! */  = var53_27;
                                                                                    v16 = var48_29;
                                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14343)) > var2_4) {
                                                                                        if (v16 != 0) break block41;
                                                                                        v16 = 2;
                                                                                    }
                                                                                    if (v15 /* !! */  != v16) break block42;
                                                                                }
                                                                                catch (2Q v17) {
                                                                                    throw 3V.a(v17);
                                                                                }
                                                                                v15 /* !! */  = 0;
                                                                                break block41;
                                                                            }
                                                                            catch (2Q v18) {
                                                                                throw 3V.a(v18);
                                                                            }
                                                                        }
                                                                        v15 /* !! */  = (int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14344)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14345)), (long)var2_4);
                                                                    }
                                                                    var44_30 = 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1671)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14346)) ^ var2_4));
                                                                    var45_31 /* !! */  = v15 /* !! */ ;
                                                                    var46_32 /* !! */  = v11 /* !! */ ;
                                                                    var47_33 /* !! */  = v9 /* !! */ ;
                                                                    try {
                                                                        v19 = new Object[5];
                                                                        v19[4] = (int)var44_30;
                                                                        v19[3] = var45_31 /* !! */ ;
                                                                        v19[2] = var46_32 /* !! */ ;
                                                                        v19[1] = var47_33 /* !! */ ;
                                                                        v19[0] = var10_7;
                                                                        3V.i("G", (Object)v8, (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14347)), (long)var2_4);
                                                                        v20 = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14348)), (long)var2_4);
                                                                        v21 /* !! */  = var53_27;
                                                                        if (var48_29 != 0) break block43;
                                                                        if (v21 /* !! */  != 0) break block44;
                                                                    }
                                                                    catch (2Q v22) {
                                                                        throw 3V.a(v22);
                                                                    }
                                                                    v21 /* !! */  = (int)3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1672)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14349)) ^ var2_4));
                                                                    break block43;
                                                                }
                                                                v21 /* !! */  = (int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14350)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14351)), (long)var2_4);
                                                            }
                                                            try {
                                                                try {
                                                                    v23 /* !! */  = var53_27;
                                                                    v24 = var48_29;
                                                                    if (var2_4 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14352))) {
                                                                        if (v24 != 0) break block45;
                                                                        v24 = 1;
                                                                    }
                                                                    if (v23 /* !! */  != v24) break block46;
                                                                }
                                                                catch (2Q v25) {
                                                                    throw 3V.a(v25);
                                                                }
                                                                v23 /* !! */  = (int)3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1673)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14353)) ^ var2_4));
                                                                break block45;
                                                            }
                                                            catch (2Q v26) {
                                                                throw 3V.a(v26);
                                                            }
                                                        }
                                                        v23 /* !! */  = (int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14354)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14355)), (long)var2_4);
                                                    }
                                                    try {
                                                        try {
                                                            v27 /* !! */  = var53_27;
                                                            v28 = var48_29;
                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14356)) >= var2_4) {
                                                                if (v28 != 0) break block47;
                                                                v28 = 2;
                                                            }
                                                            if (v27 /* !! */  != v28) break block48;
                                                        }
                                                        catch (2Q v29) {
                                                            throw 3V.a(v29);
                                                        }
                                                        v27 /* !! */  = (int)3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1674)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14357)) ^ var2_4));
                                                        break block47;
                                                    }
                                                    catch (2Q v30) {
                                                        throw 3V.a(v30);
                                                    }
                                                }
                                                v27 /* !! */  = (int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14358)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14359)), (long)var2_4);
                                            }
                                            var44_30 = 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1675)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14360)) ^ var2_4));
                                            var45_31 /* !! */  = v27 /* !! */ ;
                                            var46_32 /* !! */  = v23 /* !! */ ;
                                            var47_33 /* !! */  = v21 /* !! */ ;
                                            v31 = new Object[5];
                                            v31[4] = (int)var44_30;
                                            v31[3] = var45_31 /* !! */ ;
                                            v31[2] = var46_32 /* !! */ ;
                                            v31[1] = var47_33 /* !! */ ;
                                            v31[0] = var10_7;
                                            3V.i("G", (Object)v20, (Object)v31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14361)), (long)var2_4);
                                            v32 = new Object[5];
                                            v32[4] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14363)), (long)var2_4);
                                            v32[3] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14362)), (long)var2_4);
                                            v32[2] = var55_35;
                                            v32[1] = var26_15;
                                            v32[0] = var5_3;
                                            3V.i("G", (Object)this, (Object)v32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14364)), (long)var2_4);
                                            var56_37 = 3V.i("G", (Object)var55_35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14365)), (long)var2_4) - 3V.i("G", (Object)var55_35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14366)), (long)var2_4);
                                            v33 = new Object[2];
                                            v33[1] = var16_10;
                                            v33[0] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14373)), (long)var2_4);
                                            v34 = new Object[2];
                                            v34[1] = (int)3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1676)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14375)) ^ var2_4));
                                            v34[0] = var18_11;
                                            v35 = new Object[6];
                                            v35[5] = 3V.i("G", (Object)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14372)), (long)var2_4), (Object)v33, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14374)), (long)var2_4), (Object)v34, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14376)), (long)var2_4);
                                            v35[4] = var20_12;
                                            v35[3] = (double)(3V.i("G", (Object)var55_35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14371)), (long)var2_4) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1466)) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1467)));
                                            v35[2] = (double)(3V.i("G", (Object)var55_35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14369)), (long)var2_4) + 3V.i("G", (Object)var55_35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14370)), (long)var2_4) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1465)));
                                            v35[1] = (double)(3V.i("G", (Object)var55_35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14367)), (long)var2_4) + 3V.i("G", (Object)var55_35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14368)), (long)var2_4) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1463)) + var56_37 * (double)var50_25[var53_27] / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1464)));
                                            v35[0] = var5_3;
                                            3V.i("G", (Object)this, (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14377)), (long)var2_4);
                                            v36 = new Object[9];
                                            v36[8] = 0;
                                            v36[7] = null;
                                            v36[6] = null;
                                            v36[5] = null;
                                            v36[4] = (double)(3V.i("G", (Object)var55_35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14382)), (long)var2_4) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1468)));
                                            v36[3] = var55_35;
                                            v36[2] = var42_23;
                                            v36[1] = 3V.i("G", (Object)3V.i("G", (Object)3V.i("G", (Object)new StringBuilder(), (Object)3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1677)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14378)) ^ var2_4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14379)), (long)var2_4), (int)var53_27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14380)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14381)), (long)var2_4);
                                            v36[0] = var5_3;
                                            3V.i("G", (Object)this, (Object)v36, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14383)), (long)var2_4);
                                            var51_26 += ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1469));
                                            if (var48_29 == 0) continue block30;
                                            3V.i("\u00c7", (Object)this, (1C)new 1C((double)3V.i("G", (Object)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14384)), (long)var2_4), (double)(3V.i("G", (Object)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14385)), (long)var2_4) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1470))), (double)3V.i("G", (Object)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14386)), (long)var2_4),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1471)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14387)), (long)var2_4);
                                            v1 = this;
                                            v2 = var5_3;
                                        } while (var2_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14388)));
                                    }
                                    v37 = new Object[5];
                                    v37[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1473);
                                    v37[3] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14394)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14395)), (long)var2_4);
                                    v37[2] = (double)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14392)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14393)), (long)var2_4);
                                    v37[1] = var5_3;
                                    v37[0] = var36_20;
                                    v38 = new Object[7];
                                    v38[6] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14397)), (long)var2_4);
                                    v38[5] = var40_22;
                                    v38[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1474);
                                    v38[3] = (double)3V.i("G", (Object)this, (Object)v37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14396)), (long)var2_4);
                                    v38[2] = (double)(3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14390)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14391)), (long)var2_4) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1472)));
                                    v38[1] = 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1678)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14389)) ^ var2_4));
                                    v38[0] = v2;
                                    3V.i("G", (Object)v1, (Object)v38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14398)), (long)var2_4);
                                }
                                var53_28 = new 1C((double)(3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14399)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14400)), (long)var2_4) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1475))), (double)(3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14401)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14402)), (long)var2_4) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1476))),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1477),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1478));
                                try {
                                    try {
                                        v39 = new Object[7];
                                        v39[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1479);
                                        v39[5] = (double)3V.i("G", (Object)var53_28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14407)), (long)var2_4);
                                        v39[4] = var38_21;
                                        v39[3] = (double)3V.i("G", (Object)var53_28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14406)), (long)var2_4);
                                        v39[2] = (double)3V.i("G", (Object)var53_28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14405)), (long)var2_4);
                                        v39[1] = (double)3V.i("G", (Object)var53_28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14404)), (long)var2_4);
                                        v39[0] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14403)), (long)var2_4);
                                        3V.i("G", (Object)var5_3, (Object)v39, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14408)), (long)var2_4);
                                        v40 = var5_3;
                                        v41 = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14409)), (long)var2_4);
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14410)) < var2_4 || var48_29 != 0) break block49;
                                        v42 = new Object[1];
                                        v42[0] = var22_13;
                                        if (3V.i("G", (Object)v41, (Object)v42, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14411)), (long)var2_4) != false) break block50;
                                    }
                                    catch (2Q v43) {
                                        throw 3V.a(v43);
                                    }
                                    v44 = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14412)), (long)var2_4);
                                    break block51;
                                }
                                catch (2Q v45) {
                                    throw 3V.a(v45);
                                }
                            }
                            v41 = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14413)), (long)var2_4);
                        }
                        try {
                            v46 = new Object[1];
                            v46[0] = var28_16;
                            v44 = 3V.i("G", (Object)v41, (Object)v46, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14414)), (long)var2_4) != false ? 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14415)), (long)var2_4) : 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14416)), (long)var2_4);
                        }
                        catch (2Q v47) {
                            throw 3V.a(v47);
                        }
                    }
                    v48 = new Object[11];
                    v48[10] = var30_17;
                    v48[9] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1484);
                    v48[8] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1483);
                    v48[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1482);
                    v48[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1481);
                    v48[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1480);
                    v48[4] = (double)3V.i("G", (Object)var53_28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14420)), (long)var2_4);
                    v48[3] = (double)3V.i("G", (Object)var53_28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14419)), (long)var2_4);
                    v48[2] = (double)3V.i("G", (Object)var53_28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14418)), (long)var2_4);
                    v48[1] = (double)3V.i("G", (Object)var53_28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14417)), (long)var2_4);
                    v48[0] = v44;
                    3V.i("G", (Object)v40, (Object)v48, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14421)), (long)var2_4);
                    v49 /* !! */  = var48_29;
                    v50 = new Object[1];
                    v50[0] = var34_19;
                    var54_34 = 3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14422)), (long)var2_4), (Object)v50, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14423)), (long)var2_4);
                    var55_36 = 3V.i("G", (Object)var53_28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14424)), (long)var2_4) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1485));
                    v51 = new Object[3];
                    v51[2] = (double)3V.i("G", (Object)var53_28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14426)), (long)var2_4);
                    v51[1] = var6_5;
                    v51[0] = (double)3V.i("G", (Object)var53_28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14425)), (long)var2_4);
                    var57_38 = 3V.i("G", (Object)var5_3, (Object)v51, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14427)), (long)var2_4);
                    if (var2_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14428))) ** GOTO lbl391
                    try {
                        try {
                            if (v49 /* !! */  != 0) break block52;
                            v52 = new Object[5];
                            v52[4] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14429)), (long)var2_4);
                            v52[3] = var8_6;
                            v52[2] = (double)var57_38;
                            v52[1] = (double)var55_36;
                            v52[0] = var54_34;
                            3V.i("G", (Object)var5_3, (Object)v52, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14430)), (long)var2_4);
                            v53 = this;
                            if (var2_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14431))) break block53;
                            v54 = new Object[1];
                            v54[0] = var28_16;
                            v49 /* !! */  = (int)3V.i("G", (Object)3V.i("\u00c2", (Object)v53, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14432)), (long)var2_4), (Object)v54, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14433)), (long)var2_4);
lbl391:
                            // 2 sources

                            if (v49 /* !! */  == 0) break block54;
                        }
                        catch (2Q v55) {
                            throw 3V.a(v55);
                        }
                        if (3V.i("l", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14434)), (long)var2_4) / 3V.f("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1679)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14435)) ^ var2_4)) % 3V.f("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1680)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14436)) ^ var2_4)) != 0L) break block54;
                    }
                    catch (2Q v56) {
                        throw 3V.a(v56);
                    }
                    v57 = new Object[1];
                    v57[0] = var14_9;
                    v58 = new Object[2];
                    v58[1] = 3V.i("G", (Object)var54_34, (int)0, (int)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14437)), (long)var2_4), (Object)v57, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14438)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14439)), (long)var2_4);
                    v58[0] = var12_8;
                    var59_39 = 3V.i("G", (Object)var5_3, (Object)v58, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14440)), (long)var2_4);
                    v59 = new Object[6];
                    v59[5] = var32_18;
                    v59[4] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14443)), (long)var2_4);
                    v59[3] = (double)(3V.i("G", (Object)var53_28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14442)), (long)var2_4) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1488)));
                    v59[2] = (double)(var55_36 + var59_39 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1487)));
                    v59[1] = (double)(3V.i("G", (Object)var53_28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14441)), (long)var2_4) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1486)));
                    v59[0] = (double)(var55_36 + var59_39);
                    3V.i("G", (Object)var5_3, (Object)v59, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14444)), (long)var2_4);
                }
                v53 = this;
            }
            v60 = new Object[9];
            v60[8] = 0;
            v60[7] = null;
            v60[6] = null;
            v60[5] = null;
            v60[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1489);
            v60[3] = var53_28;
            v60[2] = var42_23;
            v60[1] = 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1681)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14445)) ^ var2_4));
            v60[0] = var5_3;
            3V.i("G", (Object)v53, (Object)v60, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14446)), (long)var2_4);
        }
    }

    /*
     * WARNING - void declaration
     */
    private void 8(Object[] objectArray) {
        reference v5;
        reference var26_16;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        3h h;
        1C c;
        block9: {
            CallSite callSite;
            int n = (Integer)objectArray[3];
            int n2 = (Integer)objectArray[0];
            int n3 = (Integer)objectArray[1];
            c = (1C)objectArray[4];
            h = (3h)objectArray[2];
            long l6 = l5 = ((long)n2 << 32 | (long)n3 << 48 >>> 32 | (long)n << 48 >>> 48) ^ b;
            long l7 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14447))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14448));
            l4 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14449))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14450));
            l3 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14451))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14452));
            long l8 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14453))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14454));
            l2 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14455))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14456));
            l = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14457))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14458));
            CallSite callSite2 = 3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14459)), (long)l5);
            reference var24_15 = callSite2 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1490));
            var26_16 = callSite2 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1491));
            Object[] objectArray2 = new Object[7];
            objectArray2[6] = (double)var26_16;
            objectArray2[5] = (double)3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14464)), (long)l5);
            objectArray2[4] = l7;
            objectArray2[3] = (double)3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14463)), (long)l5);
            objectArray2[2] = (double)3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14462)), (long)l5);
            objectArray2[1] = (double)3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14461)), (long)l5);
            objectArray2[0] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14460)), (long)l5);
            3V.i("G", (Object)h, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14465)), (long)l5);
            int n4 = (int)3V.i("l", (double)((3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14466)), (long)l5) - callSite2) / var24_15), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14467)), (long)l5);
            int n5 = 1Z.5();
            boolean n6 = false;
            block2: while (true) {
                void var29_20;
                void v2 = var29_20;
                int n7 = n4;
                block3: while (v2 < n7) {
                    callSite = 3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14468)), (long)l5) + var26_16 + (double)var29_20 * var24_15;
                    do {
                        block11: {
                            CallSite callSite3 = callSite;
                            v5 = 3V.i("l", (double)var24_15, (double)(3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14469)), (long)l5) - var26_16 - callSite3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14470)), (long)l5);
                            if (n5 == 0) break block9;
                            reference var32_22 = v5;
                            int n8 = 0;
                            block5: while (true) {
                                int n10 = n8;
                                n10 = 4;
                                while (n9 < n10) {
                                    v2 = var29_20;
                                    n7 = n8;
                                    if (n5 == 0) continue block3;
                                    try {
                                        int n10 = v2 + n7;
                                        n10 = 1;
                                        if (n < 0) continue;
                                        if ((n9 & n10) == 0) {
                                        }
                                    }
                                    catch (2Q q) {
                                        throw 3V.a(q);
                                    }
                                    Object[] objectArray3 = new Object[7];
                                    objectArray3[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1492);
                                    objectArray3[5] = (double)(3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14473)), (long)l5) + (double)(n8 + 1) * var24_15);
                                    objectArray3[4] = l7;
                                    objectArray3[3] = (double)(callSite3 + var32_22);
                                    objectArray3[2] = (double)(3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14472)), (long)l5) + (double)n8 * var24_15);
                                    objectArray3[1] = (double)callSite3;
                                    objectArray3[0] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14471)), (long)l5);
                                    3V.i("G", (Object)h, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14474)), (long)l5);
                                    ++n8;
                                    if (n5 != 0) continue block5;
                                }
                                break;
                            }
                            ++var29_20;
                            if (n >= 0) {
                                if (n5 != 0) continue block2;
                            }
                            break block11;
                            Object[] objectArray4 = new Object[2];
                            objectArray4[1] = l4;
                            objectArray4[0] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14476)), (long)l5);
                            Object[] objectArray5 = new Object[2];
                            objectArray5[1] = 0;
                            objectArray5[0] = l3;
                            3V.i("G", (Object)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14475)), (long)l5), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14477)), (long)l5), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14478)), (long)l5);
                            Object[] objectArray6 = new Object[2];
                            objectArray6[1] = l4;
                            objectArray6[0] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14480)), (long)l5);
                            Object[] objectArray7 = new Object[2];
                            objectArray7[1] = (int)3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1682)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14482)) ^ l5));
                            objectArray7[0] = l3;
                            3V.i("G", (Object)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14479)), (long)l5), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14481)), (long)l5), (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14483)), (long)l5);
                            Object[] objectArray8 = new Object[11];
                            objectArray8[10] = (double)var26_16;
                            objectArray8[9] = (double)var26_16;
                            objectArray8[8] = (double)var26_16;
                            objectArray8[7] = (double)var26_16;
                            objectArray8[6] = (double)3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14489)), (long)l5);
                            objectArray8[5] = (double)3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14488)), (long)l5);
                            objectArray8[4] = (double)3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14487)), (long)l5);
                            objectArray8[3] = l8;
                            objectArray8[2] = (double)3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14486)), (long)l5);
                            objectArray8[1] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14485)), (long)l5);
                            objectArray8[0] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14484)), (long)l5);
                            3V.i("G", (Object)h, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14490)), (long)l5);
                        }
                        callSite = 3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14491)), (long)l5);
                    } while (n2 < 0);
                }
                break;
            }
            v5 = callSite - callSite2;
        }
        reference var29_21 = v5;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = l4;
        objectArray9[0] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14496)), (long)l5);
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = (int)3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1683)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14498)) ^ l5));
        objectArray10[0] = l3;
        Object[] objectArray11 = new Object[6];
        objectArray11[5] = 3V.i("G", (Object)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14495)), (long)l5), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14497)), (long)l5), (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14499)), (long)l5);
        objectArray11[4] = l2;
        objectArray11[3] = (double)(var26_16 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1494)));
        objectArray11[2] = (double)(3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14494)), (long)l5) + var26_16);
        objectArray11[1] = (double)(3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14492)), (long)l5) + var26_16 + var29_21 * (double)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14493)), (long)l5) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1493)));
        objectArray11[0] = h;
        3V.i("G", (Object)this, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14500)), (long)l5);
        Object[] objectArray12 = new Object[9];
        objectArray12[8] = 0;
        objectArray12[7] = null;
        objectArray12[6] = null;
        objectArray12[5] = null;
        objectArray12[4] = (double)var26_16;
        objectArray12[3] = c;
        objectArray12[2] = l;
        objectArray12[1] = 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1684)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14501)) ^ l5));
        objectArray12[0] = h;
        3V.i("G", (Object)this, (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14502)), (long)l5);
    }

    private void 6(Object[] objectArray) {
        3h h = (3h)objectArray[0];
        1C c = (1C)objectArray[2];
        2l l = (2l)objectArray[3];
        long l2 = (Long)objectArray[1];
        2l l3 = (2l)objectArray[4];
        long l4 = ((l2 = b ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14503))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14504));
        reference var10_8 = 3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14505)), (long)l2) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1495));
        Object[] objectArray2 = new Object[11];
        objectArray2[10] = (double)var10_8;
        objectArray2[9] = (double)var10_8;
        objectArray2[8] = (double)var10_8;
        objectArray2[7] = (double)var10_8;
        objectArray2[6] = (double)3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14509)), (long)l2);
        objectArray2[5] = (double)3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14508)), (long)l2);
        objectArray2[4] = (double)3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14507)), (long)l2);
        objectArray2[3] = l4;
        objectArray2[2] = (double)3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14506)), (long)l2);
        objectArray2[1] = l3;
        objectArray2[0] = l;
        3V.i("G", (Object)h, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14510)), (long)l2);
    }

    private void 9(Object[] objectArray) {
        long l = (Long)objectArray[4];
        2l l2 = (2l)objectArray[5];
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[1];
        3h h = (3h)objectArray[0];
        double d4 = (Double)objectArray[3];
        long l3 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14511))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14512));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = d4 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1497));
        objectArray2[3] = d2 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1496));
        objectArray2[2] = l3;
        objectArray2[1] = d3;
        objectArray2[0] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14513)), (long)l);
        3V.i("G", (Object)h, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14514)), (long)l);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = d4;
        objectArray3[3] = d2;
        objectArray3[2] = l3;
        objectArray3[1] = d3;
        objectArray3[0] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14515)), (long)l);
        3V.i("G", (Object)h, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14516)), (long)l);
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = d4 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1498));
        objectArray4[3] = d2;
        objectArray4[2] = l3;
        objectArray4[1] = d3;
        objectArray4[0] = l2;
        3V.i("G", (Object)h, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14517)), (long)l);
    }

    private void 2(Object[] objectArray) {
        double d2;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        3h h;
        1C c;
        block10: {
            3V v;
            long l8;
            block8: {
                c = (1C)objectArray[2];
                h = (3h)objectArray[1];
                l7 = (Long)objectArray[0];
                long l9 = l7 = b ^ l7;
                l6 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14518))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14519));
                l8 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14520))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14521));
                l5 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14522))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14523));
                long l10 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14524))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14525));
                l4 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14526))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14527));
                l3 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14528))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14529));
                l2 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14530))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14531));
                l = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14532))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14533));
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l10;
                objectArray2[0] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14535)), (long)l7);
                3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14534)), (long)l7), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14536)), (long)l7);
                int n = 1Z.5();
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l10;
                objectArray3[0] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14538)), (long)l7);
                3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14537)), (long)l7), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14539)), (long)l7);
                d2 = (double)3V.i("l", (double)((3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14540)), (long)l7) + 3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14541)), (long)l7) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1499))) * 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14542)), (long)l7)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14543)), (long)l7) / 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14544)), (long)l7);
                int n2 = n;
                try {
                    block9: {
                        try {
                            try {
                                try {
                                    v = this;
                                    if (n2 == 0) break block8;
                                    if (3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)v, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14545)), (long)l7), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14546)), (long)l7) < 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1685)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14547)) ^ l7))) break block9;
                                }
                                catch (2Q q) {
                                    throw 3V.a(q);
                                }
                                v = this;
                                if (n2 == 0) break block8;
                            }
                            catch (2Q q) {
                                throw 3V.a(q);
                            }
                            if (3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)v, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14548)), (long)l7), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14549)), (long)l7) >= 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1686)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14550)) ^ l7))) break block10;
                        }
                        catch (2Q q) {
                            throw 3V.a(q);
                        }
                    }
                    v = this;
                }
                catch (2Q q) {
                    throw 3V.a(q);
                }
            }
            Object[] objectArray4 = new Object[4];
            objectArray4[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1500);
            objectArray4[2] = c;
            objectArray4[1] = l8;
            objectArray4[0] = h;
            3V.i("G", (Object)v, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14551)), (long)l7);
        }
        1C c2 = new 1C((double)3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14552)), (long)l7), (double)3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14553)), (long)l7), d2 - 3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14554)), (long)l7), (double)3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14555)), (long)l7));
        1C c3 = new 1C(d2, (double)3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14556)), (long)l7), (double)(3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14557)), (long)l7) - d2), (double)3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14558)), (long)l7));
        Object[] objectArray5 = new Object[10];
        objectArray5[9] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1504);
        objectArray5[8] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1503);
        objectArray5[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1502);
        objectArray5[6] = l2;
        objectArray5[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1501);
        objectArray5[4] = (double)3V.i("G", (Object)c2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14563)), (long)l7);
        objectArray5[3] = (double)3V.i("G", (Object)c2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14562)), (long)l7);
        objectArray5[2] = (double)3V.i("G", (Object)c2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14561)), (long)l7);
        objectArray5[1] = (double)3V.i("G", (Object)c2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14560)), (long)l7);
        objectArray5[0] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14559)), (long)l7);
        3V.i("G", (Object)h, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14564)), (long)l7);
        Object[] objectArray6 = new Object[10];
        objectArray6[9] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1508);
        objectArray6[8] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1507);
        objectArray6[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1506);
        objectArray6[6] = l2;
        objectArray6[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1505);
        objectArray6[4] = (double)3V.i("G", (Object)c3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14569)), (long)l7);
        objectArray6[3] = (double)3V.i("G", (Object)c3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14568)), (long)l7);
        objectArray6[2] = (double)3V.i("G", (Object)c3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14567)), (long)l7);
        objectArray6[1] = (double)3V.i("G", (Object)c3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14566)), (long)l7);
        objectArray6[0] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14565)), (long)l7);
        3V.i("G", (Object)h, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14570)), (long)l7);
        Object[] objectArray7 = new Object[5];
        objectArray7[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1512);
        objectArray7[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1511);
        objectArray7[2] = (double)(3V.i("G", (Object)c2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14573)), (long)l7) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1510)));
        objectArray7[1] = h;
        objectArray7[0] = l5;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14575)), (long)l7);
        objectArray8[0] = l4;
        Object[] objectArray9 = new Object[7];
        objectArray9[6] = 3V.i("l", (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14576)), (long)l7);
        objectArray9[5] = l3;
        objectArray9[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1513);
        objectArray9[3] = (double)3V.i("G", (Object)this, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14574)), (long)l7);
        objectArray9[2] = (double)(3V.i("G", (Object)c2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14572)), (long)l7) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1509)));
        objectArray9[1] = 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1687)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14571)) ^ l7));
        objectArray9[0] = h;
        3V.i("G", (Object)this, (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14577)), (long)l7);
        Object[] objectArray10 = new Object[5];
        objectArray10[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1517);
        objectArray10[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1516);
        objectArray10[2] = (double)(3V.i("G", (Object)c3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14580)), (long)l7) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1515)));
        objectArray10[1] = h;
        objectArray10[0] = l5;
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14582)), (long)l7);
        objectArray11[0] = l4;
        Object[] objectArray12 = new Object[7];
        objectArray12[6] = 3V.i("l", (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14583)), (long)l7);
        objectArray12[5] = l3;
        objectArray12[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1518);
        objectArray12[3] = (double)3V.i("G", (Object)this, (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14581)), (long)l7);
        objectArray12[2] = (double)(3V.i("G", (Object)c3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14579)), (long)l7) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1514)));
        objectArray12[1] = 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1688)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14578)) ^ l7));
        objectArray12[0] = h;
        3V.i("G", (Object)this, (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14584)), (long)l7);
        Object[] objectArray13 = new Object[9];
        objectArray13[8] = 0;
        objectArray13[7] = null;
        objectArray13[6] = null;
        objectArray13[5] = () -> this.5(l6);
        objectArray13[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1519);
        objectArray13[3] = c2;
        objectArray13[2] = l;
        objectArray13[1] = 3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1689)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14585)) ^ l7));
        objectArray13[0] = h;
        3V.i("G", (Object)this, (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14586)), (long)l7);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 1(Object[] var1_1) {
        var6_2 = (Double)var1_1[3];
        var5_3 = (1C)var1_1[2];
        var2_4 = (3h)var1_1[0];
        var3_5 = (Long)var1_1[1];
        var8_6 = ((var3_5 = 3V.b ^ var3_5) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14587))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14588));
        v0 = new Object[7];
        v0[6] = var6_2;
        v0[5] = (double)3V.i("G", (Object)var5_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14593)), (long)var3_5);
        v0[4] = var8_6;
        v0[3] = (double)3V.i("G", (Object)var5_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14592)), (long)var3_5);
        v0[2] = (double)3V.i("G", (Object)var5_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14591)), (long)var3_5);
        v0[1] = (double)3V.i("G", (Object)var5_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14590)), (long)var3_5);
        v0[0] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14589)), (long)var3_5);
        3V.i("G", (Object)var2_4, (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14594)), (long)var3_5);
        var11_7 = 3V.i("G", (Object)var5_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14595)), (long)var3_5) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1520));
        var10_8 = 1Z.0();
        var13_9 = (int)3V.i("l", (double)(3V.i("G", (Object)var5_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14596)), (long)var3_5) / var11_7), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14597)), (long)var3_5);
        var14_10 = 0;
        block18: while (true) {
            v1 = var14_10;
            block19: while (v1 < var13_9) {
                var15_11 = 3V.i("G", (Object)var5_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14598)), (long)var3_5) + (double)var14_10 * var11_7;
                var17_12 = 3V.i("l", (double)(var15_11 + var11_7), (double)3V.i("G", (Object)var5_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14599)), (long)var3_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14600)), (long)var3_5);
                v2 = var19_13 = 0;
                while (var19_13 < 4) {
                    block25: {
                        block28: {
                            block29: {
                                block26: {
                                    block23: {
                                        block24: {
                                            try {
                                                v3 /* !! */  = var14_10;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14601)) <= var3_5 || var10_8 != 0) break block23;
                                                v1 = v3 /* !! */  + var19_13;
                                                if (var10_8 != 0) continue block19;
                                            }
                                            catch (2Q v4) {
                                                throw 3V.a(v4);
                                            }
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14602)) < var3_5) continue;
                                            try {
                                                if ((v1 & 1) != 0) break block24;
                                                break block25;
                                            }
                                            catch (2Q v5) {
                                                throw 3V.a(v5);
                                            }
                                        }
                                        v3 /* !! */  = var19_13;
                                    }
                                    try {
                                        try {
                                            block27: {
                                                try {
                                                    try {
                                                        try {
                                                            if (var10_8 != 0) break block26;
                                                            if (v3 /* !! */  == 0) break block27;
                                                        }
                                                        catch (2Q v6) {
                                                            throw 3V.a(v6);
                                                        }
                                                        v3 /* !! */  = var19_13;
                                                        if (var3_5 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14603)) || var10_8 != 0) break block26;
                                                    }
                                                    catch (2Q v7) {
                                                        throw 3V.a(v7);
                                                    }
                                                    if (v3 /* !! */  != 3) break block28;
                                                }
                                                catch (2Q v8) {
                                                    throw 3V.a(v8);
                                                }
                                            }
                                            v9 = var15_11;
                                            v10 = 3V.i("G", (Object)var5_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14604)), (long)var3_5);
                                            if (var3_5 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14605)) || var10_8 != 0) break block29;
                                        }
                                        catch (2Q v11) {
                                            throw 3V.a(v11);
                                        }
                                        cfr_temp_0 = v9 - (v10 + var6_2);
                                        v3 /* !! */  = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                                    }
                                    catch (2Q v12) {
                                        throw 3V.a(v12);
                                    }
                                }
                                try {
                                    if (v3 /* !! */  < 0) break block25;
                                    v9 = var17_12;
                                    v10 = 3V.i("G", (Object)var5_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14606)), (long)var3_5) - var6_2;
                                }
                                catch (2Q v13) {
                                    throw 3V.a(v13);
                                }
                            }
                            try {
                                if (v9 > v10) {
                                }
                            }
                            catch (2Q v14) {
                                throw 3V.a(v14);
                            }
                        }
                        v15 = new Object[7];
                        v15[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1521);
                        v15[5] = (double)(3V.i("G", (Object)var5_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14609)), (long)var3_5) + (double)(var19_13 + 1) * var11_7);
                        v15[4] = var8_6;
                        v15[3] = (double)var17_12;
                        v15[2] = (double)(3V.i("G", (Object)var5_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14608)), (long)var3_5) + (double)var19_13 * var11_7);
                        v15[1] = (double)var15_11;
                        v15[0] = 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14607)), (long)var3_5);
                        3V.i("G", (Object)var2_4, (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14610)), (long)var3_5);
                    }
                    ++var19_13;
lbl116:
                    // 2 sources

                    ** while (var10_8 != 0)
lbl117:
                    // 1 sources

                }
lbl118:
                // 2 sources

                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14611)) < var3_5) ** GOTO lbl116
                ++var14_10;
                if (var10_8 == 0) continue block18;
            }
            break;
        }
    }

    private static 2l 6(Object[] objectArray) {
        CallSite callSite;
        long l = (Long)objectArray[0];
        2l l2 = (2l)objectArray[1];
        l = b ^ l;
        double d2 = ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1522)) * (double)3V.i("\u00c2", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14612)), (long)l) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1523)) * (double)3V.i("\u00c2", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14613)), (long)l) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1524)) * (double)3V.i("\u00c2", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14614)), (long)l);
        try {
            callSite = d2 > ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1525)) ? 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14615)), (long)l) : 3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14616)), (long)l);
        }
        catch (2Q q) {
            throw 3V.a(q);
        }
        return callSite;
    }

    private 2l 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14617))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14618));
        return new 2l((int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14619)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14620)), (long)l), (int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14621)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14622)), (long)l), (int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14623)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14624)), (long)l), (int)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14625)), (long)l), l2);
    }

    private void 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14626))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14627));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14628))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14629));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14630))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14631));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14632))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14633));
        long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14634))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14635));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l6;
        objectArray2[2] = Float.valueOf((float)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14638)), (long)l));
        objectArray2[1] = Float.valueOf((float)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14637)), (long)l));
        objectArray2[0] = Float.valueOf((float)(3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14636)), (long)l) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1526))));
        CallSite callSite = 3V.i("l", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14639)), (long)l);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = (int)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14646)), (long)l);
        objectArray3[3] = callSite & 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1694)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14645)) ^ l));
        objectArray3[2] = callSite >> 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1692)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14643)) ^ l)) & 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1693)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14644)) ^ l));
        objectArray3[1] = callSite >> 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1690)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14641)) ^ l)) & 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1691)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14642)) ^ l));
        objectArray3[0] = l3;
        3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14640)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14647)), (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l4;
        CallSite callSite2 = 3V.i("G", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14648)), (long)l);
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = callSite2;
        objectArray5[0] = l7;
        3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14649)), (long)l), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14650)), (long)l);
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = (double)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14651)), (long)l);
        objectArray6[1] = l5;
        objectArray6[0] = callSite2;
        3V.i("G", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14652)), (long)l);
    }

    private void 9c(Object[] objectArray) {
        block4: {
            CallSite callSite;
            long l;
            block5: {
                int n = (Integer)objectArray[3];
                int n2 = (Integer)objectArray[0];
                l = (Long)objectArray[1];
                int n3 = (Integer)objectArray[2];
                long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14653))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14654));
                int n4 = 1Z.0();
                Object[] objectArray2 = new Object[5];
                objectArray2[4] = null;
                objectArray2[3] = l2;
                objectArray2[2] = n;
                objectArray2[1] = n3;
                objectArray2[0] = n2;
                callSite = 3V.i("l", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14655)), (long)l);
                try {
                    try {
                        if (n4 != 0) break block4;
                        if (!(callSite[1] > ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3V.class, 187)))) break block5;
                    }
                    catch (2Q q) {
                        throw 3V.a(q);
                    }
                    3V.i("\u00c7", (Object)this, (double)((double)callSite[0] * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1527))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14656)), (long)l);
                }
                catch (2Q q) {
                    throw 3V.a(q);
                }
            }
            3V.i("\u00c7", (Object)this, (double)((double)callSite[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14657)), (long)l);
            3V.i("\u00c7", (Object)this, (double)((double)callSite[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14658)), (long)l);
        }
    }

    private void 5(char c, int n, short s, 2l l) {
        long l2;
        long l3 = l2 = ((long)c << 48 | (long)n << 32 >>> 16 | (long)s << 48 >>> 48) ^ b;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14659))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14660));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14661))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14662));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14663))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14664));
        long l7 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14665))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14666));
        long l8 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14667))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14668));
        Object[] objectArray = new Object[4];
        objectArray[3] = (int)3V.i("\u00c2", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14671)), (long)l2);
        objectArray[2] = (int)3V.i("\u00c2", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14670)), (long)l2);
        objectArray[1] = l6;
        objectArray[0] = (int)3V.i("\u00c2", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14669)), (long)l2);
        3V.i("G", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14672)), (long)l2);
        3V.i("\u00c7", (Object)this, (int)3V.i("\u00c2", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14673)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14674)), (long)l2);
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l8;
        objectArray2[2] = Float.valueOf((float)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14677)), (long)l2));
        objectArray2[1] = Float.valueOf((float)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14676)), (long)l2));
        objectArray2[0] = Float.valueOf((float)(3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14675)), (long)l2) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1528))));
        CallSite callSite = 3V.i("l", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14678)), (long)l2);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = (int)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14685)), (long)l2);
        objectArray3[3] = callSite & 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1699)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14684)) ^ l2));
        objectArray3[2] = callSite >> 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1697)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14682)) ^ l2)) & 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1698)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14683)) ^ l2));
        objectArray3[1] = callSite >> 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1695)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14680)) ^ l2)) & 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1696)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14681)) ^ l2));
        objectArray3[0] = l4;
        3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14679)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14686)), (long)l2);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l5;
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = (double)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14688)), (long)l2);
        objectArray5[1] = l7;
        objectArray5[0] = 3V.i("G", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14687)), (long)l2);
        3V.i("G", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14689)), (long)l2);
    }

    private void 5(long l) {
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14690))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14691));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14692))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14693));
        Object[] objectArray = new Object[4];
        objectArray[3] = (int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14698)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14699)), (long)l);
        objectArray[2] = (int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14696)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14697)), (long)l);
        objectArray[1] = l3;
        objectArray[0] = (int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14694)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14695)), (long)l);
        3V.i("G", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14700)), (long)l);
        3V.i("\u00c7", (Object)this, (int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14701)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14702)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14703)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        3V.i("G", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14704)), (long)l);
    }

    private void 4(short s, int n, short s2) {
        3V v;
        long l;
        long l2;
        block4: {
            long l3;
            block5: {
                long l4 = l2 = ((long)s << 48 | (long)n << 32 >>> 16 | (long)s2 << 48 >>> 48) ^ b;
                l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14705))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14706));
                l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14707))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14708));
                int n2 = 1Z.0();
                try {
                    try {
                        v = this;
                        if (n2 != 0) break block4;
                        if (3V.i("\u00c2", (Object)v, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14709)), (long)l2) != null) break block5;
                    }
                    catch (2Q q) {
                        throw 3V.a(q);
                    }
                    return;
                }
                catch (2Q q) {
                    throw 3V.a(q);
                }
            }
            Object[] objectArray = new Object[4];
            objectArray[3] = (int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14714)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14715)), (long)l2);
            objectArray[2] = (int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14712)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14713)), (long)l2);
            objectArray[1] = l3;
            objectArray[0] = (int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14710)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14711)), (long)l2);
            3V.i("G", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14716)), (long)l2);
            3V.i("\u00c7", (Object)this, (int)3V.i("\u00c2", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14717)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14718)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14719)), (long)l2);
            v = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        3V.i("G", (Object)v, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14720)), (long)l2);
    }

    private void 8(long l) {
        3V v;
        long l2;
        long l3;
        block4: {
            block5: {
                long l4 = l = b ^ l;
                l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14721))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14722));
                long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14723))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14724));
                l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14725))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14726));
                long l6 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14727))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14728));
                int n = 1Z.5();
                try {
                    try {
                        v = this;
                        if (n == 0) break block4;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l6;
                        if (3V.i("G", (Object)3V.i("\u00c2", (Object)v, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14729)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14730)), (long)l) == false) break block5;
                    }
                    catch (2Q q) {
                        throw 3V.a(q);
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l5;
                    objectArray2[0] = 3V.i("G", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14732)), (long)l);
                    3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14731)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14733)), (long)l);
                }
                catch (2Q q) {
                    throw 3V.a(q);
                }
            }
            v = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l2;
        objectArray3[1] = (double)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14735)), (long)l);
        objectArray3[0] = 3V.i("G", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14734)), (long)l);
        3V.i("G", (Object)v, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14736)), (long)l);
    }

    /*
     * Exception decompiling
     */
    private void 5(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private void 3(Object[] objectArray) {
        double d2 = (Double)objectArray[3];
        long l = (Long)objectArray[2];
        1C c = (1C)objectArray[0];
        double d3 = (Double)objectArray[1];
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14818))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14819));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14820))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14821));
        int n = (int)3V.i("l", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1546)), (double)3V.i("l", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1547)), (double)((d3 - 3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14822)), (long)l)) / (3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14823)), (long)l) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1548)))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14824)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14825)), (long)l);
        int n2 = (int)3V.i("l", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1549)), (double)3V.i("l", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1550)), (double)((d2 - 3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14826)), (long)l)) / (3V.i("G", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14827)), (long)l) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3V.class, 1551)))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14828)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14829)), (long)l);
        CallSite callSite = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14830)), (long)l)[n2 * 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1706)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14831)) ^ l)) + n];
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = callSite & 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1711)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14836)) ^ l));
        objectArray2[2] = callSite >> 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1709)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14834)) ^ l)) & 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1710)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14835)) ^ l));
        objectArray2[1] = l3;
        objectArray2[0] = callSite >> 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1707)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14832)) ^ l)) & 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1708)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14833)) ^ l));
        3V.i("G", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14837)), (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        3V.i("G", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14838)), (long)l);
    }

    @Override
    protected boolean 7(Object[] objectArray) {
        Object object;
        block57: {
            block58: {
                Object object2;
                block55: {
                    CallSite callSite;
                    CallSite callSite2;
                    int n;
                    long l;
                    double d2;
                    double d3;
                    long l2;
                    block54: {
                        Object object3;
                        long l3;
                        0w w;
                        block52: {
                            block53: {
                                0w w2;
                                boolean bl;
                                int n2;
                                int n3;
                                int n4;
                                block50: {
                                    block51: {
                                        block49: {
                                            Object object4;
                                            long l4;
                                            long l5;
                                            block48: {
                                                Object object5;
                                                long l6;
                                                block47: {
                                                    block46: {
                                                        0w w3;
                                                        block45: {
                                                            block42: {
                                                                boolean bl2;
                                                                block44: {
                                                                    block43: {
                                                                        l2 = (Long)objectArray[3];
                                                                        w = (0w)objectArray[0];
                                                                        d3 = (Double)objectArray[4];
                                                                        d2 = (Double)objectArray[5];
                                                                        int n5 = (Integer)objectArray[1];
                                                                        long l7 = l2;
                                                                        long l8 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14839))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14840));
                                                                        n4 = (int)(l8 >>> 48);
                                                                        n3 = (int)(l8 << 16 >>> 32);
                                                                        n2 = (int)(l8 << 48 >>> 48);
                                                                        l5 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14841))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14842));
                                                                        l = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14843))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14844));
                                                                        l4 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14845))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14846));
                                                                        l3 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14847))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14848));
                                                                        l6 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14849))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14850));
                                                                        n = 1Z.0();
                                                                        try {
                                                                            try {
                                                                                if (n5 == 0) break block42;
                                                                                if (w == null) break block43;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 3V.a(q);
                                                                            }
                                                                            bl2 = true;
                                                                            break block44;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 3V.a(q);
                                                                        }
                                                                    }
                                                                    bl2 = false;
                                                                }
                                                                return bl2;
                                                            }
                                                            try {
                                                                w3 = w;
                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14851)) < l2 || n != 0) break block45;
                                                                if (w3 == null) break block46;
                                                            }
                                                            catch (2Q q) {
                                                                throw 3V.a(q);
                                                            }
                                                            w3 = w;
                                                        }
                                                        try {
                                                            object5 = 3V.i("G", (Object)3V.i("G", (Object)w3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14852)), (long)l2), (Object)3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1712)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14853)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14854)), (long)l2);
                                                            if (n != 0) break block47;
                                                            if (!object5) break block46;
                                                        }
                                                        catch (2Q q) {
                                                            throw 3V.a(q);
                                                        }
                                                        object5 = 1;
                                                        break block47;
                                                    }
                                                    object5 = false;
                                                }
                                                bl = object5;
                                                try {
                                                    Object[] objectArray2 = new Object[1];
                                                    objectArray2[0] = l6;
                                                    object4 = 3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14855)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14856)), (long)l2);
                                                    if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14857)) || n != 0) break block48;
                                                    if (object4 == false) break block49;
                                                }
                                                catch (2Q q) {
                                                    throw 3V.a(q);
                                                }
                                                object4 = bl;
                                            }
                                            try {
                                                if (object4 == false) {
                                                    Object[] objectArray3 = new Object[1];
                                                    objectArray3[0] = l5;
                                                    Object[] objectArray4 = new Object[2];
                                                    objectArray4[1] = l4;
                                                    objectArray4[0] = 3V.i("G", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14859)), (long)l2);
                                                    3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14858)), (long)l2), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14860)), (long)l2);
                                                }
                                            }
                                            catch (2Q q) {
                                                throw 3V.a(q);
                                            }
                                        }
                                        try {
                                            try {
                                                w2 = w;
                                                if (n != 0) break block50;
                                                if (w2 != null) break block51;
                                            }
                                            catch (2Q q) {
                                                throw 3V.a(q);
                                            }
                                            return false;
                                        }
                                        catch (2Q q) {
                                            throw 3V.a(q);
                                        }
                                    }
                                    w2 = w;
                                }
                                callSite2 = 3V.i("G", (Object)w2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14861)), (long)l2);
                                try {
                                    try {
                                        object3 = bl;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14862)) <= l2 || n != 0) break block52;
                                        if (!object3) break block53;
                                    }
                                    catch (2Q q) {
                                        throw 3V.a(q);
                                    }
                                    Object[] objectArray5 = new Object[3];
                                    objectArray5[2] = (int)((char)n2);
                                    objectArray5[1] = n3;
                                    objectArray5[0] = (int)((short)n4);
                                    3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14863)), (long)l2), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14864)), (long)l2);
                                    return true;
                                }
                                catch (2Q q) {
                                    throw 3V.a(q);
                                }
                            }
                            try {
                                callSite = callSite2;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14865)) < l2 || n != 0) break block54;
                                object3 = 3V.i("G", (Object)callSite, (Object)3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1713)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14866)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14867)), (long)l2);
                            }
                            catch (2Q q) {
                                throw 3V.a(q);
                            }
                        }
                        try {
                            if (object3) {
                                Object[] objectArray6 = new Object[4];
                                objectArray6[3] = d2;
                                objectArray6[2] = l3;
                                objectArray6[1] = d3;
                                objectArray6[0] = 3V.i("G", (Object)w, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14868)), (long)l2);
                                3V.i("G", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14869)), (long)l2);
                                return true;
                            }
                        }
                        catch (2Q q) {
                            throw 3V.a(q);
                        }
                        callSite = callSite2;
                    }
                    try {
                        block56: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        object2 = 3V.i("G", (Object)callSite, (Object)3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1714)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14870)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14871)), (long)l2);
                                                        if (n != 0) break block55;
                                                        if (object2 != false) break block56;
                                                    }
                                                    catch (2Q q) {
                                                        throw 3V.a(q);
                                                    }
                                                    object2 = 3V.i("G", (Object)callSite2, (Object)3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1715)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14872)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14873)), (long)l2);
                                                    if (n != 0) break block55;
                                                }
                                                catch (2Q q) {
                                                    throw 3V.a(q);
                                                }
                                                if (object2 != false) break block56;
                                            }
                                            catch (2Q q) {
                                                throw 3V.a(q);
                                            }
                                            object2 = 3V.i("G", (Object)callSite2, (Object)3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1716)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14874)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14875)), (long)l2);
                                            if (n != 0) break block55;
                                        }
                                        catch (2Q q) {
                                            throw 3V.a(q);
                                        }
                                        if (object2 != false) break block56;
                                    }
                                    catch (2Q q) {
                                        throw 3V.a(q);
                                    }
                                    object = 3V.i("G", (Object)callSite2, (Object)3V.b("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1717)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14876)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14877)), (long)l2);
                                    if (n != 0) break block57;
                                }
                                catch (2Q q) {
                                    throw 3V.a(q);
                                }
                                if (object == false) break block58;
                            }
                            catch (2Q q) {
                                throw 3V.a(q);
                            }
                        }
                        3V.i("\u00c7", (Object)this, (String)((Object)callSite2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14878)), (long)l2);
                        Object[] objectArray7 = new Object[4];
                        objectArray7[3] = d2;
                        objectArray7[2] = d3;
                        objectArray7[1] = l;
                        objectArray7[0] = callSite2;
                        3V.i("G", (Object)this, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14879)), (long)l2);
                        object2 = true;
                    }
                    catch (2Q q) {
                        throw 3V.a(q);
                    }
                }
                return (boolean)object2;
            }
            object = false;
        }
        return (boolean)object;
    }

    public boolean method_25403(class_11909 class_119092, double d2, double d3) {
        long l;
        long l2;
        block5: {
            3V v;
            block4: {
                l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14880));
                l = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14881))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14882));
                int n = 1Z.0();
                try {
                    try {
                        v = this;
                        if (n != 0) break block4;
                        if (3V.i("\u00c2", (Object)v, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14883)), (long)l2) != null) break block5;
                    }
                    catch (2Q q) {
                        throw 3V.a(q);
                    }
                    v = this;
                }
                catch (2Q q) {
                    throw 3V.a(q);
                }
            }
            return super.method_25403(class_119092, d2, d3);
        }
        double d4 = (double)3V.i("G", (Object)3V.i("G", (Object)3V.i("H", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14884)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14885)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14886)), (long)l2) / 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14887)), (long)l2);
        Object[] objectArray = new Object[4];
        objectArray[3] = (double)(3V.i("G", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14890)), (long)l2) * d4);
        objectArray[2] = (double)(3V.i("G", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14889)), (long)l2) * d4);
        objectArray[1] = l;
        objectArray[0] = 3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14888)), (long)l2);
        3V.i("G", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14891)), (long)l2);
        return true;
    }

    public boolean method_25406(class_11909 class_119092) {
        long l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14892));
        3V.i("\u00c7", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14893)), (long)l);
        return super.method_25406(class_119092);
    }

    @Override
    protected boolean 5(Object[] objectArray) {
        Object object;
        block4: {
            block5: {
                long l = (Long)objectArray[0];
                long l2 = l;
                long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14894))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14895));
                long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14896))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14897));
                long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14898))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14899));
                int n = 1Z.5();
                try {
                    try {
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l5;
                        object = 3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14900)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14901)), (long)l);
                        if (n == 0) break block4;
                        if (object == false) break block5;
                    }
                    catch (2Q q) {
                        throw 3V.a(q);
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l3;
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l4;
                    objectArray4[0] = 3V.i("G", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14903)), (long)l);
                    3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14902)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14904)), (long)l);
                    return true;
                }
                catch (2Q q) {
                    throw 3V.a(q);
                }
            }
            object = false;
        }
        return (boolean)object;
    }

    @Override
    protected boolean 0(Object[] objectArray) {
        Object object;
        block38: {
            block39: {
                3V v;
                long l;
                long l2;
                block40: {
                    int n;
                    block33: {
                        int n2;
                        block34: {
                            int n3;
                            block37: {
                                block35: {
                                    int n4;
                                    long l3;
                                    long l4;
                                    long l5;
                                    long l6;
                                    class_11908 class_119082;
                                    block30: {
                                        block32: {
                                            int n5 = (Integer)objectArray[1];
                                            l2 = (Long)objectArray[2];
                                            class_119082 = (class_11908)objectArray[0];
                                            long l7 = l2;
                                            l6 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14905))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14906));
                                            l5 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14907))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14908));
                                            l4 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14909))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14910));
                                            l = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14911))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14912));
                                            l3 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14913))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14914));
                                            n = 1Z.0();
                                            try {
                                                block31: {
                                                    try {
                                                        try {
                                                            try {
                                                                n4 = n5;
                                                                if (n != 0) break block30;
                                                                if (n4 == 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1718)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14915)) ^ l2))) break block31;
                                                            }
                                                            catch (2Q q) {
                                                                throw 3V.a(q);
                                                            }
                                                            n4 = n5;
                                                            if (n != 0) break block30;
                                                        }
                                                        catch (2Q q) {
                                                            throw 3V.a(q);
                                                        }
                                                        if (n4 != 3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1719)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14916)) ^ l2))) break block32;
                                                    }
                                                    catch (2Q q) {
                                                        throw 3V.a(q);
                                                    }
                                                }
                                                n4 = 1;
                                                break block30;
                                            }
                                            catch (2Q q) {
                                                throw 3V.a(q);
                                            }
                                        }
                                        n4 = 0;
                                    }
                                    n2 = n4;
                                    try {
                                        Object object2;
                                        block36: {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            Object[] objectArray2 = new Object[1];
                                                            objectArray2[0] = l3;
                                                            object = 3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14917)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14918)), (long)l2);
                                                            if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14919)) || n != 0) break block33;
                                                            if (object == false) break block34;
                                                        }
                                                        catch (2Q q) {
                                                            throw 3V.a(q);
                                                        }
                                                        object2 = n2;
                                                        if (n != 0) break block35;
                                                    }
                                                    catch (2Q q) {
                                                        throw 3V.a(q);
                                                    }
                                                    if (object2 == 0) break block36;
                                                }
                                                catch (2Q q) {
                                                    throw 3V.a(q);
                                                }
                                                Object[] objectArray3 = new Object[1];
                                                objectArray3[0] = l6;
                                                Object[] objectArray4 = new Object[2];
                                                objectArray4[1] = l5;
                                                objectArray4[0] = 3V.i("G", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14921)), (long)l2);
                                                3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14920)), (long)l2), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14922)), (long)l2);
                                                n3 = n;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14923)) <= l2) break block37;
                                                if (n3 == 0) break block35;
                                            }
                                            catch (2Q q) {
                                                throw 3V.a(q);
                                            }
                                        }
                                        Object[] objectArray5 = new Object[2];
                                        objectArray5[1] = l4;
                                        objectArray5[0] = class_119082;
                                        object2 = 3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14924)), (long)l2), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14925)), (long)l2);
                                    }
                                    catch (2Q q) {
                                        throw 3V.a(q);
                                    }
                                }
                                n3 = 1;
                            }
                            return n3 != 0;
                        }
                        object = n2;
                    }
                    try {
                        block41: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (n != 0) break block38;
                                                if (object == false) break block39;
                                            }
                                            catch (2Q q) {
                                                throw 3V.a(q);
                                            }
                                            v = this;
                                            if (n != 0) break block40;
                                        }
                                        catch (2Q q) {
                                            throw 3V.a(q);
                                        }
                                        if (3V.i("\u00c2", (Object)v, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14926)), (long)l2) == false) break block41;
                                    }
                                    catch (2Q q) {
                                        throw 3V.a(q);
                                    }
                                    v = this;
                                    if (n != 0) break block40;
                                }
                                catch (2Q q) {
                                    throw 3V.a(q);
                                }
                                if (3V.i("\u00c2", (Object)v, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14927)), (long)l2) != null) break block39;
                            }
                            catch (2Q q) {
                                throw 3V.a(q);
                            }
                        }
                        v = this;
                    }
                    catch (2Q q) {
                        throw 3V.a(q);
                    }
                }
                3V.i("G", (Object)v, (long)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14928)), (long)l2);
                return true;
            }
            object = false;
        }
        return (boolean)object;
    }

    @Override
    protected boolean 8(Object[] objectArray) {
        long l = (Long)objectArray[1];
        class_11905 class_119052 = (class_11905)objectArray[0];
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14929))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14930));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = class_119052;
        return (boolean)3V.i("G", (Object)3V.i("\u00c2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14931)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14932)), (long)l);
    }

    private void 7(long l) {
        l = b ^ l;
        3V.i("\u00c7", (Object)this, (int)3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1720)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14933)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14934)), (long)l);
    }

    private void 9(long l, short s) {
        long l2 = (l << 16 | (long)s << 48 >>> 48) ^ b;
        3V.i("\u00c7", (Object)this, (int)3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1721)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14935)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14936)), (long)l2);
    }

    private void 6(int n, char c, short s) {
        long l = ((long)n << 32 | (long)c << 48 >>> 32 | (long)s << 48 >>> 48) ^ b;
        3V.i("\u00c7", (Object)this, (int)3V.d("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1722)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14937)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14938)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block26: {
            block25: {
                block24: {
                    block23: {
                        block22: {
                            block21: {
                                3V.b = d.a(-4480136795306951951L, -1244184275178291442L, MethodHandles.lookup().lookupClass()).a(237345412080045L);
                                v0 = var31 = 3V.b ^ 33448169790080L;
                                var33_1 = (v0 ^ 698716276614445649L) & -1869682229854603298L;
                                var35_2 = (v0 ^ -9132657115682991402L) & 6535215536584129007L;
                                3V.A = new Object[219];
                                3V.B = new String[219];
                                3V.c();
                                3V.j = new HashMap<K, V>(13);
                                var22_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                v1 = SecretKeyFactory.getInstance("DES");
                                v2 = new byte[8];
                                v3 = v2;
                                v2[0] = (byte)(var31 >>> 56);
                                for (var23_4 = 1; var23_4 < 8; ++var23_4) {
                                    v3 = v3;
                                    v3[var23_4] = (byte)(var31 << var23_4 * 8 >>> 56);
                                }
                                var22_3.init(2, (Key)v1.generateSecret(new DESKeySpec(v3)), new IvParameterSpec(new byte[8]));
                                var29_5 = new String[30];
                                var27_6 = 0;
                                var26_7 = "F\u00ee\u0013\u00e1\u00ce\u00e1\u0010\u00804d\u001a\u00a9J\u00d5\u00c27\u0010P\u00dc\u007f\u0095/\u00bc\u00c8!=\u00eckvn\u00ecW\u00e8\u0010\u00e1\u00c2-N\u0012\u0007\u0082#sl\u0006iv=\\\b j\u0002\u00e2\u00fe]\u00ae\u00b4\u0092,\u00c4\u0012\u00ba7w\u00e9\u0002\u00f7/\u00d0N\u0094)\n\u0095\u00bb\u00ee8\u0004?{\u009e\u001d\u0010t\u00f7\u009a\nK\u00f3\u00b0bv\u0001b\u0087j\u00a1L\u00db\u0018v\u00c8\u00dd\u00f9a\u00c9\u00de\u00b3G\fm\u0002i?\bCi[hj\u00e3\u00ab\u00c5\u00b6(\t;\u00bb4\u0007#w\u00ba\u00cet\u0085\u00fb\rT\u00aa\u00f4R\u00fc\u009cP\u00b2\u008a\u00059\u0016\u0093b\u00d9z0\u00ee\u00f5I\u009e\u0004y0\u00e8Z\u0097\u0010\u00c2+>e\u00ce\u0087\u008d\u00aa\u00a9\u0096\u00cc\u0094/d\u00d3\u000b\u00105\u00a1%\u00c1L\u001d\u00b08\u001d#\n#\u00afT\u0081\u0086\u0010\n_\u001a\u000b\u00e2\u00f1o}\u0094\u00c2\u009f[\u0098\u0083\u0088n\u0010\u0019\u00cd\u00da\u0094\u00d5\u00dd\u00fe\u0006\u00f1\u0098\u0005\\\u00f7\u00fc\u00b8\u00c5\u0010q\u00b6\u0087\u00a9\u0003\\\u0089;-\u009dV\u00fe\u00e5g\b\u00da\u0010\u00b6\u009f\u001c\u00f8\u00d9\u00f4\u009a\u00e3\u00ce\u0097\f\u0017T\u0094\u0097V\u0010\u00c1\u00dcX\u00ab\u0012\u0093\u00ed\u00f9\u00a3Qr\u008b\u00e3\u0098t\u00f7\u0010|1\u00a6\u008a\u00cd\u00da\u00eeTX]\u00d0(\u00da3Xh\u0010\u0099r\u0004<\u0088\u00c1c\u001a*\u009d\u00cf\u00a2\u00b4\u0084\u0088\u00e6\u0010\u0097\u00bf\u00efw\u00b1)\u00b7r\u0086\u00faP\u00e9\u001cz\u00bf@\u00100\u00ba\u00cdLz\u00ac\t\u00a3\u00d3^\u00e6\u00dbH\u00ef\u00a5d\u0010~\u00d5UtV[\u0007hk\u00faX\u0081\u0016\u00ae\u00f1$\u0010~\u00a6\u00cep\u00f1!\u00fa\u00f7\u000f\u007fk\u0003.4J%\u0010\u00b2\u0015\u0010HU\u0003\u00d2\u00f7\u00fe2\u001b\u009d\u0099/\u00ff\u00b8\u0010\u00d1\u00ab\u008d\u00d5hn\u00e0\u0016\u00e1 Zl\u00d9\u008e\u00de8\u0010\t\u00fdb\u009f#\u001e\u00e4\u00a7\u00e5\u0083\u0010Z,}\u00f0]\u0010\u0098\u00fe\u0092\u00bd_^UPC\u00f2\u001a\u00ae\u00a6 (\u00de\u0010\r\u0083?}\u0083t\u0098\u008f\u0087\u00e1\u00b5I\u00a2\u0093\u0010\u00dd\u0010,\u0002\u009e}p\u0095+\u009a\u00f9\t\u00efE\u00b2b \u00ee\u0010g\u0086\u00cfs\"\u009c\u0018\u0018j\u001f\b\u00b9i\u00bd\u0000}\u0018\u0093\u00f2\u00a705\u0095\u00ce[{\u00de|\u00a2\u00bf\u00f6m\u0081\u009d>\u00c3\u00110,\u0013\u008d";
                                var28_8 = "F\u00ee\u0013\u00e1\u00ce\u00e1\u0010\u00804d\u001a\u00a9J\u00d5\u00c27\u0010P\u00dc\u007f\u0095/\u00bc\u00c8!=\u00eckvn\u00ecW\u00e8\u0010\u00e1\u00c2-N\u0012\u0007\u0082#sl\u0006iv=\\\b j\u0002\u00e2\u00fe]\u00ae\u00b4\u0092,\u00c4\u0012\u00ba7w\u00e9\u0002\u00f7/\u00d0N\u0094)\n\u0095\u00bb\u00ee8\u0004?{\u009e\u001d\u0010t\u00f7\u009a\nK\u00f3\u00b0bv\u0001b\u0087j\u00a1L\u00db\u0018v\u00c8\u00dd\u00f9a\u00c9\u00de\u00b3G\fm\u0002i?\bCi[hj\u00e3\u00ab\u00c5\u00b6(\t;\u00bb4\u0007#w\u00ba\u00cet\u0085\u00fb\rT\u00aa\u00f4R\u00fc\u009cP\u00b2\u008a\u00059\u0016\u0093b\u00d9z0\u00ee\u00f5I\u009e\u0004y0\u00e8Z\u0097\u0010\u00c2+>e\u00ce\u0087\u008d\u00aa\u00a9\u0096\u00cc\u0094/d\u00d3\u000b\u00105\u00a1%\u00c1L\u001d\u00b08\u001d#\n#\u00afT\u0081\u0086\u0010\n_\u001a\u000b\u00e2\u00f1o}\u0094\u00c2\u009f[\u0098\u0083\u0088n\u0010\u0019\u00cd\u00da\u0094\u00d5\u00dd\u00fe\u0006\u00f1\u0098\u0005\\\u00f7\u00fc\u00b8\u00c5\u0010q\u00b6\u0087\u00a9\u0003\\\u0089;-\u009dV\u00fe\u00e5g\b\u00da\u0010\u00b6\u009f\u001c\u00f8\u00d9\u00f4\u009a\u00e3\u00ce\u0097\f\u0017T\u0094\u0097V\u0010\u00c1\u00dcX\u00ab\u0012\u0093\u00ed\u00f9\u00a3Qr\u008b\u00e3\u0098t\u00f7\u0010|1\u00a6\u008a\u00cd\u00da\u00eeTX]\u00d0(\u00da3Xh\u0010\u0099r\u0004<\u0088\u00c1c\u001a*\u009d\u00cf\u00a2\u00b4\u0084\u0088\u00e6\u0010\u0097\u00bf\u00efw\u00b1)\u00b7r\u0086\u00faP\u00e9\u001cz\u00bf@\u00100\u00ba\u00cdLz\u00ac\t\u00a3\u00d3^\u00e6\u00dbH\u00ef\u00a5d\u0010~\u00d5UtV[\u0007hk\u00faX\u0081\u0016\u00ae\u00f1$\u0010~\u00a6\u00cep\u00f1!\u00fa\u00f7\u000f\u007fk\u0003.4J%\u0010\u00b2\u0015\u0010HU\u0003\u00d2\u00f7\u00fe2\u001b\u009d\u0099/\u00ff\u00b8\u0010\u00d1\u00ab\u008d\u00d5hn\u00e0\u0016\u00e1 Zl\u00d9\u008e\u00de8\u0010\t\u00fdb\u009f#\u001e\u00e4\u00a7\u00e5\u0083\u0010Z,}\u00f0]\u0010\u0098\u00fe\u0092\u00bd_^UPC\u00f2\u001a\u00ae\u00a6 (\u00de\u0010\r\u0083?}\u0083t\u0098\u008f\u0087\u00e1\u00b5I\u00a2\u0093\u0010\u00dd\u0010,\u0002\u009e}p\u0095+\u009a\u00f9\t\u00efE\u00b2b \u00ee\u0010g\u0086\u00cfs\"\u009c\u0018\u0018j\u001f\b\u00b9i\u00bd\u0000}\u0018\u0093\u00f2\u00a705\u0095\u00ce[{\u00de|\u00a2\u00bf\u00f6m\u0081\u009d>\u00c3\u00110,\u0013\u008d".length();
                                var25_9 = 16;
                                var24_10 = -1;
lbl26:
                                // 2 sources

                                while (true) {
                                    v4 = ++var24_10;
                                    v5 = var26_7.substring(v4, v4 + var25_9);
                                    v6 = -1;
                                    break block21;
                                    break;
                                }
lbl31:
                                // 1 sources

                                while (true) {
                                    var29_5[var27_6++] = 3V.b(var30_11).intern();
                                    if ((var24_10 += var25_9) < var28_8) {
                                        var25_9 = var26_7.charAt(var24_10);
                                        ** continue;
                                    }
                                    var26_7 = "^\u00ad1\u00d2\u001e:68\u00000\u00c0oJ\u001fH\u00a1 \u0080\u00e8r\u00dc\u00c4E\u001f\u00cb\u00ba~\u00a8\r\u00b6\u00d3\u00c2\u0097\u00ab%Me\u0005\u0018\tS\u00f7\u00e3:\u00d9\u0094[\u00a9\u009c";
                                    var28_8 = "^\u00ad1\u00d2\u001e:68\u00000\u00c0oJ\u001fH\u00a1 \u0080\u00e8r\u00dc\u00c4E\u001f\u00cb\u00ba~\u00a8\r\u00b6\u00d3\u00c2\u0097\u00ab%Me\u0005\u0018\tS\u00f7\u00e3:\u00d9\u0094[\u00a9\u009c".length();
                                    var25_9 = 16;
                                    var24_10 = -1;
lbl40:
                                    // 2 sources

                                    while (true) {
                                        v7 = ++var24_10;
                                        v5 = var26_7.substring(v7, v7 + var25_9);
                                        v6 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl45:
                                // 1 sources

                                while (true) {
                                    var29_5[var27_6++] = 3V.b(var30_11).intern();
                                    if ((var24_10 += var25_9) < var28_8) {
                                        var25_9 = var26_7.charAt(var24_10);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var30_11 = var22_3.doFinal(v5.getBytes("ISO-8859-1"));
                            switch (v6) {
                                default: {
                                    ** continue;
                                }
                                ** case 0:
lbl57:
                                // 1 sources

                                ** continue;
                            }
                        }
                        3V.h = var29_5;
                        3V.i = new String[30];
                        3V.p = new HashMap<K, V>(13);
                        var11_12 = Cipher.getInstance("DES/CBC/NoPadding");
                        v8 = SecretKeyFactory.getInstance("DES");
                        v9 = new byte[8];
                        v10 = v9;
                        v9[0] = (byte)(var31 >>> 56);
                        for (var12_13 = 1; var12_13 < 8; ++var12_13) {
                            v10 = v10;
                            v10[var12_13] = (byte)(var31 << var12_13 * 8 >>> 56);
                        }
                        var11_12.init(2, (Key)v8.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                        var17_14 = new long[43];
                        var14_15 = 0;
                        var15_16 = "\u00df\u00d4i\u00dcy\u00d7\u0099,\u00f7\u001a\u00beZ\u00c7\u000bp\u0003\u00d9L7\u00f6M\u001d\u001f,\"\u00b0\u00f1\u00ef\u0080\u00ba\u00d1\u00d2<]8O\u00d1\u00a0\u00ff\u00f77<\u00f9Q\u0099\u00dcp\u00f2S\u0094\u001d\u0010D\r\u00c5-l\u00ab\u00ca\u00f2\u00e420\u00e0\u00ae\u00b2\u00c7\u00be\u0018\u0019w?7\u00daq>O5\r\u0093e\u00f2>\u00bf\u00ba\u001b\"Hg)\u00d0\b\u00a0\u00be,-\u00d6\u00c5\u00e8]\u00f5\rMiPe\u0086U\u00f013\b=P\u00155 \u00a8Xl\u00bc\u00bb\u0011\u009cm\u00b6]\u001b\u00bc6Zb\u00fa\u00c0\u00ac\u00da\u00d7E\u0082\u009f\u0085\u00d0\u00b3<\f\u00d5*\u00e9\u009f\u00a4\u009a-vB=&p\u0016p\u00a3\u00f9\u00d5\u008e\u009d(\u00c0,\u00d3\u0090\\\u0082\u00c4\u00d0\u0093\u0094\u00c8\u00ab\u0017\u0013k@\u00c07\u00b3\u00c1J\u0087\u00a8k\u00c9%\u0017\u00a4\u008b\u00e7\u00a6\u00dct\u00ce\u00a0*)\u00d7$\u0019(\u00b1\u00a2\u009f\rZ><\u0094\u00c2v\u001e\u00c3\u009e\u00c3e\u00ccL\u00e5\u00c5]\u0098\u00b0j/\u0090\u000f)\u008a/\u00ed[t\u00f0\u00aeZ\u0092U\u0006\u0097\u0097\u0091\u0082\u00ba\u00a0\u00f1W\u00e3]\u00f7I\u00d5=\u0085\u00fd8{`o\u001e\u001f Su)i0\u0084\u00c2k>\u00dc\u00bc\u00f4m\r\u0001=\u0092\u00e9,\u00e7'\u00b7\u00a9\u0017\u00c5\u00ee\u001a\u00dcH\u00ccHt\u00e3\u00a9\u00e7\u00bf==bq\u0013\u00b0\u00bb&\u00cb\u00fb^\u00b6dz\u00cb@\u0004z\u001b\u00900\u00a9\u001f\u00a7\u007f";
                        var16_17 = "\u00df\u00d4i\u00dcy\u00d7\u0099,\u00f7\u001a\u00beZ\u00c7\u000bp\u0003\u00d9L7\u00f6M\u001d\u001f,\"\u00b0\u00f1\u00ef\u0080\u00ba\u00d1\u00d2<]8O\u00d1\u00a0\u00ff\u00f77<\u00f9Q\u0099\u00dcp\u00f2S\u0094\u001d\u0010D\r\u00c5-l\u00ab\u00ca\u00f2\u00e420\u00e0\u00ae\u00b2\u00c7\u00be\u0018\u0019w?7\u00daq>O5\r\u0093e\u00f2>\u00bf\u00ba\u001b\"Hg)\u00d0\b\u00a0\u00be,-\u00d6\u00c5\u00e8]\u00f5\rMiPe\u0086U\u00f013\b=P\u00155 \u00a8Xl\u00bc\u00bb\u0011\u009cm\u00b6]\u001b\u00bc6Zb\u00fa\u00c0\u00ac\u00da\u00d7E\u0082\u009f\u0085\u00d0\u00b3<\f\u00d5*\u00e9\u009f\u00a4\u009a-vB=&p\u0016p\u00a3\u00f9\u00d5\u008e\u009d(\u00c0,\u00d3\u0090\\\u0082\u00c4\u00d0\u0093\u0094\u00c8\u00ab\u0017\u0013k@\u00c07\u00b3\u00c1J\u0087\u00a8k\u00c9%\u0017\u00a4\u008b\u00e7\u00a6\u00dct\u00ce\u00a0*)\u00d7$\u0019(\u00b1\u00a2\u009f\rZ><\u0094\u00c2v\u001e\u00c3\u009e\u00c3e\u00ccL\u00e5\u00c5]\u0098\u00b0j/\u0090\u000f)\u008a/\u00ed[t\u00f0\u00aeZ\u0092U\u0006\u0097\u0097\u0091\u0082\u00ba\u00a0\u00f1W\u00e3]\u00f7I\u00d5=\u0085\u00fd8{`o\u001e\u001f Su)i0\u0084\u00c2k>\u00dc\u00bc\u00f4m\r\u0001=\u0092\u00e9,\u00e7'\u00b7\u00a9\u0017\u00c5\u00ee\u001a\u00dcH\u00ccHt\u00e3\u00a9\u00e7\u00bf==bq\u0013\u00b0\u00bb&\u00cb\u00fb^\u00b6dz\u00cb@\u0004z\u001b\u00900\u00a9\u001f\u00a7\u007f".length();
                        var13_18 = 0;
                        while (true) {
                            var18_19 = var15_16.substring(var13_18, var13_18 += 8).getBytes("ISO-8859-1");
                            v11 = var17_14;
                            v12 = var14_15++;
                            v13 = ((long)var18_19[0] & 255L) << 56 | ((long)var18_19[1] & 255L) << 48 | ((long)var18_19[2] & 255L) << 40 | ((long)var18_19[3] & 255L) << 32 | ((long)var18_19[4] & 255L) << 24 | ((long)var18_19[5] & 255L) << 16 | ((long)var18_19[6] & 255L) << 8 | (long)var18_19[7] & 255L;
                            v14 = -1;
                            break block23;
                            break;
                        }
lbl84:
                        // 1 sources

                        while (true) {
                            v11[v12] = v15;
                            if (var13_18 < var16_17) ** continue;
                            var15_16 = "_e\u00b1t\u00bf\u00ab&O\u00eb3\u008cE\u00daY\u00cdX";
                            var16_17 = "_e\u00b1t\u00bf\u00ab&O\u00eb3\u008cE\u00daY\u00cdX".length();
                            var13_18 = 0;
                            while (true) {
                                var18_19 = var15_16.substring(var13_18, var13_18 += 8).getBytes("ISO-8859-1");
                                v11 = var17_14;
                                v12 = var14_15++;
                                v13 = ((long)var18_19[0] & 255L) << 56 | ((long)var18_19[1] & 255L) << 48 | ((long)var18_19[2] & 255L) << 40 | ((long)var18_19[3] & 255L) << 32 | ((long)var18_19[4] & 255L) << 24 | ((long)var18_19[5] & 255L) << 16 | ((long)var18_19[6] & 255L) << 8 | (long)var18_19[7] & 255L;
                                v14 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl97:
                        // 1 sources

                        while (true) {
                            v11[v12] = v15;
                            if (var13_18 < var16_17) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_20 = v13;
                    var21_21 = var11_12.doFinal(new byte[]{(byte)(var19_20 >>> 56), (byte)(var19_20 >>> 48), (byte)(var19_20 >>> 40), (byte)(var19_20 >>> 32), (byte)(var19_20 >>> 24), (byte)(var19_20 >>> 16), (byte)(var19_20 >>> 8), (byte)var19_20});
                    v15 = ((long)var21_21[0] & 255L) << 56 | ((long)var21_21[1] & 255L) << 48 | ((long)var21_21[2] & 255L) << 40 | ((long)var21_21[3] & 255L) << 32 | ((long)var21_21[4] & 255L) << 24 | ((long)var21_21[5] & 255L) << 16 | ((long)var21_21[6] & 255L) << 8 | (long)var21_21[7] & 255L;
                    switch (v14) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl110:
                        // 1 sources

                        ** continue;
                    }
                }
                3V.n = var17_14;
                3V.o = new Integer[43];
                3V.9j = (int)3V.d("q", (int)23131, (long)(var31 ^ 6963136650610272024L));
                3V.9M = (int)3V.d("q", (int)14017, (long)(var31 ^ 1122194674790042510L));
                3V.v = new HashMap<K, V>(13);
                var0_22 = Cipher.getInstance("DES/CBC/NoPadding");
                v16 = SecretKeyFactory.getInstance("DES");
                v17 = new byte[8];
                v18 = v17;
                v17[0] = (byte)(var31 >>> 56);
                for (var1_23 = 1; var1_23 < 8; ++var1_23) {
                    v18 = v18;
                    v18[var1_23] = (byte)(var31 << var1_23 * 8 >>> 56);
                }
                var0_22.init(2, (Key)v16.generateSecret(new DESKeySpec(v18)), new IvParameterSpec(new byte[8]));
                var6_24 = new long[2];
                var3_25 = 0;
                var4_26 = "\u001a\u001b\u0000\u00b2\u00c1Q\u00c6\u009f\u00f1\u00e8T@~eMp";
                var5_27 = "\u001a\u001b\u0000\u00b2\u00c1Q\u00c6\u009f\u00f1\u00e8T@~eMp".length();
                var2_28 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl134:
                // 1 sources

                while (true) {
                    var6_24[v19] = ((long)var10_31[0] & 255L) << 56 | ((long)var10_31[1] & 255L) << 48 | ((long)var10_31[2] & 255L) << 40 | ((long)var10_31[3] & 255L) << 32 | ((long)var10_31[4] & 255L) << 24 | ((long)var10_31[5] & 255L) << 16 | ((long)var10_31[6] & 255L) << 8 | (long)var10_31[7] & 255L;
                    if (var2_28 < var5_27) ** continue;
                    break block26;
                    break;
                }
            }
            var7_29 = var4_26.substring(var2_28, var2_28 += 8).getBytes("ISO-8859-1");
            v19 = var3_25++;
            var8_30 = ((long)var7_29[0] & 255L) << 56 | ((long)var7_29[1] & 255L) << 48 | ((long)var7_29[2] & 255L) << 40 | ((long)var7_29[3] & 255L) << 32 | ((long)var7_29[4] & 255L) << 24 | ((long)var7_29[5] & 255L) << 16 | ((long)var7_29[6] & 255L) << 8 | (long)var7_29[7] & 255L;
            var10_31 = var0_22.doFinal(new byte[]{(byte)(var8_30 >>> 56), (byte)(var8_30 >>> 48), (byte)(var8_30 >>> 40), (byte)(var8_30 >>> 32), (byte)(var8_30 >>> 24), (byte)(var8_30 >>> 16), (byte)(var8_30 >>> 8), (byte)var8_30});
            ** while (true)
        }
        3V.t = var6_24;
        3V.u = new Long[2];
        3V.81 = new String[]{3V.b("z", (int)6823, (long)(4916864915536648748L ^ var31)), 3V.b("z", (int)18256, (long)(6129123034594559955L ^ var31)), 3V.b("z", (int)30858, (long)(3383363408163928088L ^ var31))};
        v20 = new double[3V.d("q", (int)20805, (long)(1457658121764269094L ^ var31))][];
        v20[0] = new double[]{1.0, 0.3};
        v20[1] = new double[]{1.0, 0.45};
        v20[2] = new double[]{1.0, 0.6};
        v20[3] = new double[]{1.0, 0.78};
        v20[4] = new double[]{1.0, 0.95};
        v20[5] = new double[]{0.75, 1.0};
        v20[3V.d("q", (int)7262, (long)(4103177694614987052L ^ var31))] = new double[]{0.55, 1.0};
        v20[3V.d("q", (int)31097, (long)(69612657035166749L ^ var31))] = new double[]{0.35, 1.0};
        v20[3V.d("q", (int)32230, (long)(3262074468821745827L ^ var31))] = new double[]{0.18, 1.0};
        3V.80 = v20;
        3V.9o = new 2l((int)3V.d("q", (int)12004, (long)(8649900294639227780L ^ var31)), (int)3V.d("q", (int)19735, (long)(132181443732992110L ^ var31)), var33_1, (int)3V.d("q", (int)22212, (long)(8073893278872038330L ^ var31)));
        3V.9r = new 2l((int)3V.d("q", (int)5911, (long)(4016755896643037802L ^ var31)), (int)3V.d("q", (int)21283, (long)(1663914654269599304L ^ var31)), var33_1, (int)3V.d("q", (int)1727, (long)(7730582273872214976L ^ var31)));
        3V.0 = new 2l((int)3V.d("q", (int)14149, (long)(2299431300723837502L ^ var31)), (int)3V.d("q", (int)14149, (long)(2299431300723837502L ^ var31)), (int)3V.d("q", (int)14149, (long)(2299431300723837502L ^ var31)), (int)3V.d("q", (int)17365, (long)(5705216995107339922L ^ var31)), var35_2);
        3V.9U = new 2l((int)3V.d("q", (int)14149, (long)(2299431300723837502L ^ var31)), (int)3V.d("q", (int)14149, (long)(2299431300723837502L ^ var31)), var33_1, (int)3V.d("q", (int)14149, (long)(2299431300723837502L ^ var31)));
        3V.9V = new 2l(0, 0, 0, (int)3V.d("q", (int)28878, (long)(8496866391385886142L ^ var31)), var35_2);
        3V.9A = new 2l(0, 0, 0, (int)3V.d("q", (int)30070, (long)(4083388749012584475L ^ var31)), var35_2);
        3V.9w = new 2l((int)3V.d("q", (int)14149, (long)(2299431300723837502L ^ var31)), (int)3V.d("q", (int)14149, (long)(2299431300723837502L ^ var31)), (int)3V.d("q", (int)14149, (long)(2299431300723837502L ^ var31)), (int)3V.d("q", (int)11209, (long)(3602191428711192224L ^ var31)), var35_2);
        3V.9G = new 2l(0, 0, 0, (int)3V.d("q", (int)6244, (long)(1125955796070376744L ^ var31)), var35_2);
        3V.9Q = new 2l((int)3V.d("q", (int)14149, (long)(2299431300723837502L ^ var31)), (int)3V.d("q", (int)14149, (long)(2299431300723837502L ^ var31)), (int)3V.d("q", (int)14149, (long)(2299431300723837502L ^ var31)), (int)3V.d("q", (int)25311, (long)(7286414848360734653L ^ var31)), var35_2);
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1723)) & byArray[i];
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14939))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1724));
        if (i[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])j.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8169)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8170)), new IvParameterSpec(new byte[8])};
                    j.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8171), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = h[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8172));
            3V.i[n2] = 3V.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return i[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 3V.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8173)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8174)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8175)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14940))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1725));
        if (o[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = 3V.n[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])p.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8176)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8177)), new IvParameterSpec(new byte[8])};
                    p.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8178), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1726))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1727))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1728))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1729));
            3V.o[n2] = n3;
        }
        return o[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 3V.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8179)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8180)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8181)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long f(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14941))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3V.class, 1730));
        if (u[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = t[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])v.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8182)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8183)), new IvParameterSpec(new byte[8])};
                    v.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8184), exception);
            }
            long l4 = ((long)byArray[0] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14942))) << 56 | ((long)byArray[1] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14943))) << 48 | ((long)byArray[2] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14944))) << 40 | ((long)byArray[3] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14945))) << 32 | ((long)byArray[4] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14946))) << 24 | ((long)byArray[5] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14947))) << 16 | ((long)byArray[6] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14948))) << 8 | (long)byArray[7] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14949));
            3V.u[n2] = l4;
        }
        return u[n2];
    }

    private static long f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = 3V.f(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8185)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8186)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8187)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (B[n3] != null) {
            return n3;
        }
        Object object = A[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 19;
            case 1 -> 55;
            case 2 -> 54;
            case 3 -> 15;
            case 4 -> 58;
            case 5 -> 53;
            case 6 -> 56;
            case 7 -> 27;
            case 8 -> 46;
            case 9 -> 42;
            case 10 -> 2;
            case 11 -> 31;
            case 12 -> 18;
            case 13 -> 8;
            case 14 -> 45;
            case 15 -> 44;
            case 16 -> 4;
            case 17 -> 38;
            case 18 -> 7;
            case 19 -> 26;
            case 20 -> 48;
            case 21 -> 50;
            case 22 -> 13;
            case 23 -> 21;
            case 24 -> 1;
            case 25 -> 60;
            case 26 -> 36;
            case 27 -> 35;
            case 28 -> 37;
            case 29 -> 62;
            case 30 -> 57;
            case 31 -> 52;
            case 32 -> 3;
            case 33 -> 22;
            case 34 -> 61;
            case 35 -> 10;
            case 36 -> 14;
            case 37 -> 24;
            case 38 -> 30;
            case 39 -> 40;
            case 40 -> 47;
            case 41 -> 33;
            case 42 -> 34;
            case 43 -> 49;
            case 44 -> 28;
            case 45 -> 39;
            case 46 -> 16;
            case 47 -> 11;
            case 48 -> 63;
            case 49 -> 20;
            case 50 -> 5;
            case 51 -> 51;
            case 52 -> 0;
            case 53 -> 12;
            case 54 -> 29;
            case 55 -> 9;
            case 56 -> 6;
            case 57 -> 17;
            case 58 -> 25;
            case 59 -> 43;
            case 60 -> 23;
            case 61 -> 41;
            case 62 -> 59;
            default -> 32;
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
        3V.B[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = A;
        A[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8188);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8189);
        objectArray[2] = Double.TYPE;
        3V.B[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8190);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8191);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8192);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8193);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8194);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8195);
        objectArray[8] = Void.TYPE;
        3V.B[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8196);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8197);
        objectArray[10] = Long.TYPE;
        3V.B[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8198);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8199);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8200);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8201);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8202);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8203);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8204);
        objectArray[17] = Integer.TYPE;
        3V.B[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8205);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8206);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8207);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8208);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8209);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8210);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8211);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8212);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8213);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8214);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8215);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8216);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8217);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8218);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8219);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8220);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8221);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8222);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8223);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8224);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8225);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8226);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8227);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8228);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8229);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8230);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8231);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8232);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8233);
        objectArray[46] = Boolean.TYPE;
        3V.B[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8234);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8235);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8236);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8237);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8238);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8239);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8240);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8241);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8242);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8243);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8244);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8245);
        objectArray[58] = Character.TYPE;
        3V.B[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8246);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8247);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8248);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8249);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8250);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8251);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8252);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8253);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8254);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8255);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8256);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8257);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8258);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8259);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8260);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8261);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8262);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8263);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8264);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8265);
        objectArray[78] = Float.TYPE;
        3V.B[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8266);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8267);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8268);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8269);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8270);
        objectArray[83] = Short.TYPE;
        3V.B[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8271);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8272);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8273);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8274);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8275);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8276);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8277);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8278);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8279);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8280);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8281);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8282);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8283);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8284);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8285);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8286);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8287);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8288);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8289);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8290);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8291);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8292);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8293);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8294);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8295);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8296);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8297);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8298);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8299);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8300);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8301);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8302);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8303);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8304);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8305);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8306);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8307);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8308);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8309);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8310);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8311);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8312);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8313);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8314);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8315);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8316);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8317);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8318);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8319);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8320);
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8321);
        objectArray[134] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8322);
        objectArray[135] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8323);
        objectArray[136] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8324);
        objectArray[137] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8325);
        objectArray[138] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8326);
        objectArray[139] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8327);
        objectArray[140] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8328);
        objectArray[141] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8329);
        objectArray[142] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8330);
        objectArray[143] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8331);
        objectArray[144] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8332);
        objectArray[145] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8333);
        objectArray[146] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8334);
        objectArray[147] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8335);
        objectArray[148] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8336);
        objectArray[149] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8337);
        objectArray[150] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8338);
        objectArray[151] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8339);
        objectArray[152] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8340);
        objectArray[153] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8341);
        objectArray[154] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8342);
        objectArray[155] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8343);
        objectArray[156] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8344);
        objectArray[157] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8345);
        objectArray[158] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8346);
        objectArray[159] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8347);
        objectArray[160] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8348);
        objectArray[161] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8349);
        objectArray[162] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8350);
        objectArray[163] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8351);
        objectArray[164] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8352);
        objectArray[165] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8353);
        objectArray[166] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8354);
        objectArray[167] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8355);
        objectArray[168] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8356);
        objectArray[169] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8357);
        objectArray[170] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8358);
        objectArray[171] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8359);
        objectArray[172] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8360);
        objectArray[173] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8361);
        objectArray[174] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8362);
        objectArray[175] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8363);
        objectArray[176] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8364);
        objectArray[177] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8365);
        objectArray[178] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8366);
        objectArray[179] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8367);
        objectArray[180] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8368);
        objectArray[181] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8369);
        objectArray[182] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8370);
        objectArray[183] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8371);
        objectArray[184] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8372);
        objectArray[185] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8373);
        objectArray[186] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8374);
        objectArray[187] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8375);
        objectArray[188] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8376);
        objectArray[189] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8377);
        objectArray[190] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8378);
        objectArray[191] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8379);
        objectArray[192] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8380);
        objectArray[193] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8381);
        objectArray[194] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8382);
        objectArray[195] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8383);
        objectArray[196] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8384);
        objectArray[197] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8385);
        objectArray[198] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8386);
        objectArray[199] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8387);
        objectArray[200] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8388);
        objectArray[201] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8389);
        objectArray[202] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8390);
        objectArray[203] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8391);
        objectArray[204] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8392);
        objectArray[205] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8393);
        objectArray[206] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8394);
        objectArray[207] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8395);
        objectArray[208] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8396);
        objectArray[209] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8397);
        objectArray[210] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8398);
        objectArray[211] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8399);
        objectArray[212] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8400);
        objectArray[213] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8401);
        objectArray[214] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8402);
        objectArray[215] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8403);
        objectArray[216] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8404);
        objectArray[217] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8405);
        Object[] objectArray2 = objectArray;
        objectArray[218] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8406);
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 3V.i(l, l2);
            object = A[n];
            try {
                if (!(object instanceof String)) break block2;
                3V.A[n] = clazz = Class.forName(B[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = 3V.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 3V.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = 3V.i(l, l2);
        Object object = A[n];
        if (object instanceof String) {
            String string = B[n];
            int n2 = string.indexOf(8);
            Class clazz = 3V.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 3V.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 3V.e(clazz3, string2, clazz2)) != null) {
                    3V.A[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 3V.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        3V.A[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8407))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 3V.j( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14950), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8408)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 3V.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 3V.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = 3V.i(l, l2);
        Object object = A[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = B[n];
                int n3 = string2.indexOf(8);
                clazz3 = 3V.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 3V.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 3V.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        3V.A[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8409))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 3V.j( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14951), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 3V.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        3V.A[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8410))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 3V.j( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3V.class, 14952), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8411)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8412));
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c2' || c == '\u00c7' || c == 'H' || c == '\u00f4') {
                field = 3V.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c2' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c7' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 3V.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'G' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'l' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8413)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8414)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8415)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 3V.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite i(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8416)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8417)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3V.class, 8418)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(3V.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(3V.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(3V.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_3() {
        try {
            return MethodHandles.lookup().findStatic(3V.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

