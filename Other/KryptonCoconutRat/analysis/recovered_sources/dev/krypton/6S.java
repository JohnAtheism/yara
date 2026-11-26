/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.1;
import dev.krypton.2Q;
import dev.krypton.2v;
import dev.krypton.3T;
import dev.krypton.4X;
import dev.krypton.4a;
import dev.krypton.4j;
import dev.krypton.5u;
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
import net.minecraft.class_1657;
import net.minecraft.class_3966;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 6S
extends 5u {
    private 4X 6;
    private 4j 4;
    private 4j 0;
    private 1 3;
    private boolean 8;
    private static final long b;
    private static final String c;
    private static final long[] d;
    private static final Integer[] e;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;
    private static transient /* synthetic */ String DEMRPQkBcr = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6S(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35876))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35877));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @Override
    public native void 3();

    private void 8e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35878))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35879));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35880))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35881));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35882))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35883));
        int n = (int)(l5 >>> 48);
        int n2 = (int)(l5 << 16 >>> 48);
        int n3 = (int)(l5 << 32 >>> 32);
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35884))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35885));
        long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35886))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35887));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        6S.c("\u00c2", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35888)), (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l6;
        6S.c("\u00d6", (Object)this, (1)new 1((short)n, (short)n2, n3, (class_1657)6S.c("a", (Object)6S.c("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35889)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35890)), (long)l), (float)6S.c("\u00c2", (Object)6S.c("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35891)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35892)), (long)l), (boolean)6S.c("\u00c2", (Object)6S.c("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35893)), (long)l), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35894)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35895)), (long)l);
        6S.c("\u00c2", (Object)6S.c("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35896)), (long)l), (int)6S.a("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6S.class, 4108)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35897)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35898)), (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l7;
        6S.c("\u00c2", (Object)6S.c("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35899)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35900)), (long)l);
        6S.c("\u00d6", (Object)this, (boolean)6S.a("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6S.class, 4109)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35901)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35902)), (long)l);
    }

    private void 8l(Object[] objectArray) {
        block5: {
            6S s;
            long l;
            block4: {
                l = (Long)objectArray[0];
                long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35903))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35904));
                0Z[] zArray = 1.6();
                try {
                    try {
                        s = this;
                        if (zArray == null) break block4;
                        if (6S.c("a", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35905)), (long)l) == null) break block5;
                    }
                    catch (2Q q) {
                        throw 6S.a(q);
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    6S.c("\u00c2", (Object)6S.c("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35906)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35907)), (long)l);
                    s = this;
                }
                catch (2Q q) {
                    throw 6S.a(q);
                }
            }
            6S.c("\u00d6", (Object)s, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35908)), (long)l);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @3T
    public void 0(2v var1_1) {
        block35: {
            block34: {
                block33: {
                    block32: {
                        block30: {
                            block31: {
                                block29: {
                                    var2_2 = 6S.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35909));
                                    var4_3 = (var2_2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35910))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35911));
                                    var6_4 = 1.6();
                                    try {
                                        try {
                                            v0 = this;
                                            if (var6_4 == null) break block29;
                                            if (6S.c("a", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35912)), (long)var2_2) != null) {
                                            }
                                            ** GOTO lbl26
                                        }
                                        catch (2Q v1) {
                                            throw 6S.a(v1);
                                        }
                                        v0 = this;
                                    }
                                    catch (2Q v2) {
                                        throw 6S.a(v2);
                                    }
                                }
                                try {
                                    try {
                                        if (var6_4 == null) break block30;
                                        if (6S.c("a", (Object)6S.c("a", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35913)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35914)), (long)var2_2) != null) break block31;
                                    }
                                    catch (2Q v3) {
                                        throw 6S.a(v3);
                                    }
lbl26:
                                    // 2 sources

                                    return;
                                }
                                catch (2Q v4) {
                                    throw 6S.a(v4);
                                }
                            }
                            v0 = this;
                        }
                        var8_5 = 6S.c("a", (Object)6S.c("a", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35915)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35916)), (long)var2_2);
                        try {
                            try {
                                v5 = var8_5;
                                if (var6_4 == null) break block32;
                                if (v5 instanceof class_3966) {
                                }
                                ** GOTO lbl50
                            }
                            catch (2Q v6) {
                                throw 6S.a(v6);
                            }
                            v5 = var8_5;
                        }
                        catch (2Q v7) {
                            throw 6S.a(v7);
                        }
                    }
                    var7_7 = (class_3966)v5;
                    try {
                        if (var6_4 != null) break block33;
lbl50:
                        // 2 sources

                        return;
                    }
                    catch (2Q v8) {
                        throw 6S.a(v8);
                    }
                }
                try {
                    if (6S.c("\u00c2", (Object)var7_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35917)), (long)var2_2) != 6S.c("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35918)), (long)var2_2)) {
                        return;
                    }
                }
                catch (2Q v9) {
                    throw 6S.a(v9);
                }
                6S.c("\u00d6", (Object)6S.c("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35919)), (long)var2_2), (int)6S.a("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6S.class, 4110)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35920)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35921)), (long)var2_2);
                6S.c("\u00d6", (Object)6S.c("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35922)), (long)var2_2), (int)6S.a("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6S.class, 4111)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35923)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35924)), (long)var2_2);
                var8_6 = 6S.c("\u00c2", (Object)6S.c("a", (Object)6S.c("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35925)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35926)), (long)var2_2), (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6S.class, 518)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35927)), (long)var2_2) * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6S.class, 519));
                var9_8 = 6S.c("\u00c2", (Object)6S.c("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35928)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35929)), (long)var2_2) - var8_6;
                try {
                    try {
                        if (var6_4 == null) break block34;
                        if (var9_8 <= ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6S.class, 520))) {
                        }
                        ** GOTO lbl82
                    }
                    catch (2Q v10) {
                        throw 6S.a(v10);
                    }
                    v11 = new Object[1];
                    v11[0] = var4_3;
                    6S.c("\u00c2", (Object)6S.c("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35930)), (long)var2_2), (float)6S.c("\u00c2", (Object)6S.c("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35931)), (long)var2_2), (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35932)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35933)), (long)var2_2);
                }
                catch (2Q v12) {
                    throw 6S.a(v12);
                }
            }
            try {
                if (var6_4 != null) break block35;
lbl82:
                // 2 sources

                6S.c("\u00c2", (Object)6S.c("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35934)), (long)var2_2), (float)var9_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35935)), (long)var2_2);
            }
            catch (2Q v13) {
                throw 6S.a(v13);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    @3T
    public void 2(4a var1_1) {
        block31: {
            block29: {
                block32: {
                    block30: {
                        block27: {
                            block28: {
                                block26: {
                                    v0 = var2_2 = 6S.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35936));
                                    var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35937))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35938));
                                    var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35939))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35940));
                                    var8_5 = 1.6();
                                    try {
                                        try {
                                            v1 = this;
                                            if (var8_5 == null) break block26;
                                            if (6S.c("a", (Object)6S.c("a", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35941)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35942)), (long)var2_2) != null) {
                                            }
                                            ** GOTO lbl27
                                        }
                                        catch (2Q v2) {
                                            throw 6S.a(v2);
                                        }
                                        v1 = this;
                                    }
                                    catch (2Q v3) {
                                        throw 6S.a(v3);
                                    }
                                }
                                try {
                                    try {
                                        if (var8_5 == null) break block27;
                                        if (6S.c("a", (Object)6S.c("a", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35943)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35944)), (long)var2_2) != null) break block28;
                                    }
                                    catch (2Q v4) {
                                        throw 6S.a(v4);
                                    }
lbl27:
                                    // 2 sources

                                    return;
                                }
                                catch (2Q v5) {
                                    throw 6S.a(v5);
                                }
                            }
                            v1 = this;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (var8_5 == null) break block29;
                                        if (6S.c("a", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35945)), (long)var2_2) == false) {
                                        }
                                        ** GOTO lbl76
                                    }
                                    catch (2Q v6) {
                                        throw 6S.a(v6);
                                    }
                                    v1 = this;
                                    if (var8_5 == null) break block30;
                                }
                                catch (2Q v7) {
                                    throw 6S.a(v7);
                                }
                                if (6S.c("a", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35946)), (long)var2_2) == null) break block31;
                            }
                            catch (2Q v8) {
                                throw 6S.a(v8);
                            }
                            v1 = this;
                        }
                        catch (2Q v9) {
                            throw 6S.a(v9);
                        }
                    }
                    try {
                        try {
                            if (var8_5 == null) break block32;
                            if (6S.c("\u00c2", (Object)6S.c("a", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35947)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35948)), (long)var2_2) == false) break block31;
                        }
                        catch (2Q v10) {
                            throw 6S.a(v10);
                        }
                        v1 = this;
                    }
                    catch (2Q v11) {
                        throw 6S.a(v11);
                    }
                }
                try {
                    try {
                        if (var8_5 == null) break block29;
                        if (6S.c("\u00c2", (Object)6S.c("a", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35949)), (long)var2_2), (long)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35950)), (long)var2_2) == false) break block31;
                    }
                    catch (2Q v12) {
                        throw 6S.a(v12);
                    }
lbl76:
                    // 2 sources

                    v1 = this;
                }
                catch (2Q v13) {
                    throw 6S.a(v13);
                }
            }
            v14 = new Object[1];
            v14[0] = var6_4;
            6S.c("\u00c2", (Object)v1, (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35951)), (long)var2_2);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                block12: {
                    a.init(6S.class, 170);
                    6S.b = dev.krypton.d.a(5688978852328321621L, 5737923993803380725L, MethodHandles.lookup().lookupClass()).a(77722581018800L);
                    6S.j = new Object[53];
                    6S.k = new String[53];
                    6S.b();
                    var11 = 6S.b ^ 71057755567963L;
                    var13_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var11 >>> 56);
                    for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                        v2 = v2;
                        v2[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                    }
                    break block12;
lbl17:
                    // 1 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var15_3 = var13_1.doFinal("\u001b~>\u00f8'A\u0010IF\u00aa\u001f\u007f\u00e69\u0087\u0013\u00f8~I\u0091R\u00e6\u0006\u00f9tTC\u009aO\u00e3\u008a\r".getBytes("ISO-8859-1"));
                ** while (true)
                6S.c = 6S.a(var15_3).intern();
                6S.i = new HashMap<K, V>(13);
                var0_4 = Cipher.getInstance("DES/CBC/NoPadding");
                v3 = SecretKeyFactory.getInstance("DES");
                v4 = new byte[8];
                v5 = v4;
                v4[0] = (byte)(var11 >>> 56);
                for (var1_5 = 1; var1_5 < 8; ++var1_5) {
                    v5 = v5;
                    v5[var1_5] = (byte)(var11 << var1_5 * 8 >>> 56);
                }
                var0_4.init(2, (Key)v3.generateSecret(new DESKeySpec(v5)), new IvParameterSpec(new byte[8]));
                var6_6 = new long[10];
                var3_7 = 0;
                var4_8 = "\u00cbLqv\u00da\u001fR\u00d2\f`\u0019f\u0018\u00eb\u0005/G.\u00d6\u0011\u00dc&\u00d7\u00ed\u001a\u00b0?1w\u00d4\u0013#;\u00ed0\u00a3]\u00a9\f\u00be\u0080c1\f\u009d\u00f9\u00ae6\u008fN\u0094I\u00e6\b\u00ba\u00c4\u0096\u00d0Z\u00a8\u000e\u00df>\u00c7";
                var5_9 = "\u00cbLqv\u00da\u001fR\u00d2\f`\u0019f\u0018\u00eb\u0005/G.\u00d6\u0011\u00dc&\u00d7\u00ed\u001a\u00b0?1w\u00d4\u0013#;\u00ed0\u00a3]\u00a9\f\u00be\u0080c1\f\u009d\u00f9\u00ae6\u008fN\u0094I\u00e6\b\u00ba\u00c4\u0096\u00d0Z\u00a8\u000e\u00df>\u00c7".length();
                var2_10 = 0;
                while (true) {
                    var7_11 = var4_8.substring(var2_10, var2_10 += 8).getBytes("ISO-8859-1");
                    v6 = var6_6;
                    v7 = var3_7++;
                    v8 = ((long)var7_11[0] & 255L) << 56 | ((long)var7_11[1] & 255L) << 48 | ((long)var7_11[2] & 255L) << 40 | ((long)var7_11[3] & 255L) << 32 | ((long)var7_11[4] & 255L) << 24 | ((long)var7_11[5] & 255L) << 16 | ((long)var7_11[6] & 255L) << 8 | (long)var7_11[7] & 255L;
                    v9 = -1;
                    break block10;
                    break;
                }
lbl48:
                // 1 sources

                while (true) {
                    v6[v7] = v10;
                    if (var2_10 < var5_9) ** continue;
                    var4_8 = "\u00e5\u00c2\u008d\u00cf\u00d9\u008cm\u00cc\u00f9\bO\u00ebr\u0086\u00c7\u00b4";
                    var5_9 = "\u00e5\u00c2\u008d\u00cf\u00d9\u008cm\u00cc\u00f9\bO\u00ebr\u0086\u00c7\u00b4".length();
                    var2_10 = 0;
                    while (true) {
                        var7_11 = var4_8.substring(var2_10, var2_10 += 8).getBytes("ISO-8859-1");
                        v6 = var6_6;
                        v7 = var3_7++;
                        v8 = ((long)var7_11[0] & 255L) << 56 | ((long)var7_11[1] & 255L) << 48 | ((long)var7_11[2] & 255L) << 40 | ((long)var7_11[3] & 255L) << 32 | ((long)var7_11[4] & 255L) << 24 | ((long)var7_11[5] & 255L) << 16 | ((long)var7_11[6] & 255L) << 8 | (long)var7_11[7] & 255L;
                        v9 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl61:
                // 1 sources

                while (true) {
                    v6[v7] = v10;
                    if (var2_10 < var5_9) ** continue;
                    break block11;
                    break;
                }
            }
            var8_12 = v8;
            var10_13 = var0_4.doFinal(new byte[]{(byte)(var8_12 >>> 56), (byte)(var8_12 >>> 48), (byte)(var8_12 >>> 40), (byte)(var8_12 >>> 32), (byte)(var8_12 >>> 24), (byte)(var8_12 >>> 16), (byte)(var8_12 >>> 8), (byte)var8_12});
            v10 = ((long)var10_13[0] & 255L) << 56 | ((long)var10_13[1] & 255L) << 48 | ((long)var10_13[2] & 255L) << 40 | ((long)var10_13[3] & 255L) << 32 | ((long)var10_13[4] & 255L) << 24 | ((long)var10_13[5] & 255L) << 16 | ((long)var10_13[6] & 255L) << 8 | (long)var10_13[7] & 255L;
            switch (v9) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl74:
                // 1 sources

                ** continue;
            }
        }
        6S.d = var6_6;
        6S.e = new Integer[10];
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6S.class, 4112)) & byArray[i];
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

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35952))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6S.class, 4113));
        if (e[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = d[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21410)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21411)), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21412), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6S.class, 4114))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6S.class, 4115))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6S.class, 4116))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6S.class, 4117));
            6S.e[n2] = n3;
        }
        return e[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 6S.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21413)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21414)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21415)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static native int e(long var0, long var2);

    private static void b() {
        Object[] objectArray = j;
        j[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21416);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21417);
        objectArray[2] = Void.TYPE;
        6S.k[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21418);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21419);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21420);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21421);
        objectArray[6] = Boolean.TYPE;
        6S.k[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21422);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21423);
        objectArray[8] = Long.TYPE;
        6S.k[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21424);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21425);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21426);
        objectArray[11] = Float.TYPE;
        6S.k[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21427);
        objectArray[12] = Integer.TYPE;
        6S.k[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21428);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21429);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21430);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21431);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21432);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21433);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21434);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21435);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21436);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21437);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21438);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21439);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21440);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21441);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21442);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21443);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21444);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21445);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21446);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21447);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21448);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21449);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21450);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21451);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21452);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21453);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21454);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21455);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21456);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21457);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21458);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21459);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21460);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21461);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21462);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21463);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21464);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21465);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21466);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21467);
        Object[] objectArray2 = objectArray;
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21468);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 6S.e(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                6S.j[n] = clazz = Class.forName(k[n]);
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
        Field field = 6S.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 6S.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 6S.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = 6S.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6S.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6S.c(clazz3, string2, clazz2)) != null) {
                    6S.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6S.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6S.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21469))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6S.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35953), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21470)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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

    private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method h(long l, long l2) {
        int n = 6S.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = 6S.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 6S.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6S.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        6S.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21471))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6S.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35954), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6S.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6S.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21472))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6S.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6S.class, 35955), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21473)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21474));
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
            if (c == 'a' || c == '\u00d6' || c == 'i' || c == 'n') {
                field = 6S.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'a' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d6' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6S.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c2' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00ce' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21475)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21476)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21477)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 6S.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21478)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21479)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6S.class, 21480)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6S.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(6S.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

