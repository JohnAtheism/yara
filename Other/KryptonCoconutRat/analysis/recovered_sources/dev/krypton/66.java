/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.1;
import dev.krypton.2Q;
import dev.krypton.2n;
import dev.krypton.3T;
import dev.krypton.4a;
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

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 66
extends 5u {
    private boolean 3;
    private boolean 8;
    private boolean 9;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String hRAnJJpsoK = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 66(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34503))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34504));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    @3T
    public void 5(4a a2) {
        block31: {
            66 v0;
            long l;
            block36: {
                0Z[] zArray;
                block32: {
                    block33: {
                        66 v8;
                        block34: {
                            CallSite callSite;
                            block35: {
                                long l2;
                                block30: {
                                    block28: {
                                        block29: {
                                            block26: {
                                                block27: {
                                                    l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34505));
                                                    l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34506))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34507));
                                                    zArray = 1.6();
                                                    try {
                                                        try {
                                                            v0 = this;
                                                            if (zArray == null) break block26;
                                                            if (66.c("E", (Object)66.c("E", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34508)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34509)), (long)l) == null) break block27;
                                                        }
                                                        catch (2Q q) {
                                                            throw 66.a(q);
                                                        }
                                                        return;
                                                    }
                                                    catch (2Q q) {
                                                        throw 66.a(q);
                                                    }
                                                }
                                                v0 = this;
                                            }
                                            try {
                                                try {
                                                    if (zArray == null) break block28;
                                                    if (66.c("E", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34510)), (long)l) == false) break block29;
                                                }
                                                catch (2Q q) {
                                                    throw 66.a(q);
                                                }
                                                66.c("P", (Object)this, (boolean)66.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 66.class, 3831)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34511)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34512)), (long)l);
                                                66.c("Q", (Object)66.c("F", (Object)66.c("E", (Object)66.c("E", (Object)66.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34513)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34514)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34515)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34516)), (long)l), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34517)), (long)l);
                                                return;
                                            }
                                            catch (2Q q) {
                                                throw 66.a(q);
                                            }
                                        }
                                        v0 = this;
                                    }
                                    try {
                                        try {
                                            if (zArray == null) break block30;
                                            if (66.c("E", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34518)), (long)l) == false) break block31;
                                        }
                                        catch (2Q q) {
                                            throw 66.a(q);
                                        }
                                        v0 = this;
                                    }
                                    catch (2Q q) {
                                        throw 66.a(q);
                                    }
                                }
                                try {
                                    if (zArray == null) break block32;
                                    if (66.c("E", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34519)), (long)l) == false) break block33;
                                }
                                catch (2Q q) {
                                    throw 66.a(q);
                                }
                                callSite = 66.c("F", (Object)66.c("F", (Object)66.c("E", (Object)66.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34520)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34521)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34522)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34523)), (long)l);
                                try {
                                    try {
                                        try {
                                            v8 = this;
                                            if (zArray == null) break block34;
                                            if (66.c("F", (Object)66.c("F", (Object)66.c("E", (Object)66.c("E", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34524)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34525)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34526)), (long)l), (Object)66.c("\u00d3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34527)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34528)), (long)l) != false) break block35;
                                        }
                                        catch (2Q q) {
                                            throw 66.a(q);
                                        }
                                        Object[] objectArray = new Object[2];
                                        objectArray[1] = l2;
                                        objectArray[0] = 66.c("\u00d3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34529)), (long)l);
                                        if (66.c("Q", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34530)), (long)l) != false) break block35;
                                    }
                                    catch (2Q q) {
                                        throw 66.a(q);
                                    }
                                    return;
                                }
                                catch (2Q q) {
                                    throw 66.a(q);
                                }
                            }
                            66.c("F", (Object)66.c("E", (Object)66.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34531)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34532)), (long)l), (Object)66.c("E", (Object)66.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34533)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34534)), (long)l), (Object)66.c("F", (Object)66.c("E", (Object)66.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34535)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34536)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34537)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34538)), (long)l);
                            66.c("F", (Object)66.c("F", (Object)66.c("E", (Object)66.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34539)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34540)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34541)), (long)l), (int)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34542)), (long)l);
                            66.c("P", (Object)this, (boolean)66.a("x", (int)195, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34543)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34544)), (long)l);
                            v8 = this;
                        }
                        66.c("P", (Object)v8, (boolean)66.a("x", (int)195, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34545)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34546)), (long)l);
                        return;
                    }
                    v0 = this;
                }
                try {
                    block37: {
                        try {
                            try {
                                if (zArray == null) break block36;
                                if (66.c("F", (Object)66.c("E", (Object)66.c("E", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34547)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34548)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34549)), (long)l) == false) break block37;
                            }
                            catch (2Q q) {
                                throw 66.a(q);
                            }
                            66.c("Q", (Object)66.c("F", (Object)66.c("E", (Object)66.c("E", (Object)66.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34550)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34551)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34552)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34553)), (long)l), (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34554)), (long)l);
                            66.c("P", (Object)this, (boolean)66.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 66.class, 3832)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34555)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34556)), (long)l);
                            if (zArray != null) break block31;
                        }
                        catch (2Q q) {
                            throw 66.a(q);
                        }
                    }
                    66.c("Q", (Object)66.c("F", (Object)66.c("E", (Object)66.c("E", (Object)66.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34557)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34558)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34559)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34560)), (long)l), (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34561)), (long)l);
                    66.c("P", (Object)this, (boolean)66.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 66.class, 3833)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34562)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34563)), (long)l);
                    v0 = this;
                }
                catch (2Q q) {
                    throw 66.a(q);
                }
            }
            66.c("P", (Object)v0, (boolean)66.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 66.class, 3834)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34564)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34565)), (long)l);
        }
    }

    @3T
    public void 9(2n n) {
        block13: {
            66 v5;
            long l;
            block15: {
                CallSite callSite;
                block14: {
                    CallSite callSite2;
                    0Z[] zArray;
                    block12: {
                        l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34566));
                        zArray = 1.6();
                        CallSite callSite3 = 66.c("F", (Object)66.c("E", (Object)66.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34567)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34568)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34569)), (long)l);
                        try {
                            try {
                                try {
                                    callSite2 = callSite3;
                                    if (zArray == null) break block12;
                                    if (66.c("F", (Object)66.c("F", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34570)), (long)l), (Object)66.c("\u00d3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34571)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34572)), (long)l) == false) break block13;
                                }
                                catch (2Q q) {
                                    throw 66.a(q);
                                }
                                callSite = 66.c("E", (Object)66.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34573)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34574)), (long)l);
                                if (zArray == null) break block14;
                            }
                            catch (2Q q) {
                                throw 66.a(q);
                            }
                            callSite2 = 66.c("F", (Object)callSite, (Object)66.c("\u00d3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34575)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34576)), (long)l);
                        }
                        catch (2Q q) {
                            throw 66.a(q);
                        }
                    }
                    try {
                        try {
                            if (66.c("F", (Object)callSite2, (Object)66.c("\u00d3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34577)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34578)), (long)l) == false) break block13;
                            v5 = this;
                            if (zArray == null) break block15;
                        }
                        catch (2Q q) {
                            throw 66.a(q);
                        }
                        callSite = 66.c("E", (Object)66.c("E", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34579)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34580)), (long)l);
                    }
                    catch (2Q q) {
                        throw 66.a(q);
                    }
                }
                try {
                    if (66.c("F", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34581)), (long)l) != false) break block13;
                    v5 = this;
                }
                catch (2Q q) {
                    throw 66.a(q);
                }
            }
            66.c("P", (Object)v5, (boolean)66.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 66.class, 3835)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34582)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34583)), (long)l);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(66.class, 28);
                66.b = dev.krypton.d.a(344192102496209807L, -6340873577959548567L, MethodHandles.lookup().lookupClass()).a(179002044493802L);
                66.i = new Object[54];
                66.j = new String[54];
                66.b();
                66.e = new HashMap<K, V>(13);
                var0 = 66.b ^ 1731956150355L;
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
                var8_3 = new long[5];
                var5_4 = 0;
                var6_5 = "\u00f7#$\u0005\u001c\u0091\u000f?]\u00a8ud>(\u00f4\u00f66\"\u0099t\u00f3\u00ffa\u0097";
                var7_6 = "\u00f7#$\u0005\u001c\u0091\u000f?]\u00a8ud>(\u00f4\u00f66\"\u0099t\u00f3\u00ffa\u0097".length();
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
                    var6_5 = "<\u00ef\u00f7\u008d\u00d3l1\u00cc;q\u00e0U\u00ecr\u0096\u00a7";
                    var7_6 = "<\u00ef\u00f7\u008d\u00d3l1\u00cc;q\u00e0U\u00ecr\u0096\u00a7".length();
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
        66.c = var8_3;
        66.d = new Integer[5];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34584))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 66.class, 3836));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20377)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20378)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20379), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 66.class, 3837))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 66.class, 3838))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 66.class, 3839))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 66.class, 3840));
            66.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 66.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20380)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20381)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20382)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static native int e(long var0, long var2);

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20383);
        objectArray[1] = Integer.TYPE;
        66.j[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20384);
        objectArray[2] = Void.TYPE;
        66.j[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20385);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20386);
        objectArray[4] = Boolean.TYPE;
        66.j[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20387);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20388);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20389);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20390);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20391);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20392);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20393);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20394);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20395);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20396);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20397);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20398);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20399);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20400);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20401);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20402);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20403);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20404);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20405);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20406);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20407);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20408);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20409);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20410);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20411);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20412);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20413);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20414);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20415);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20416);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20417);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20418);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20419);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20420);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20421);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20422);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20423);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20424);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20425);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20426);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20427);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20428);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20429);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20430);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20431);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20432);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20433);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20434);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20435);
        Object[] objectArray2 = objectArray;
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20436);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 66.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                66.i[n] = clazz = Class.forName(j[n]);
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

    private static native Field d(Class var0, String var1, Class var2);

    private static Field g(long l, long l2) {
        int n = 66.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 66.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 66.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 66.c(clazz3, string2, clazz2)) != null) {
                    66.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 66.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        66.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20437))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 66.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34585), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20438)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 66.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 66.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 66.e(l, l2);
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
                clazz3 = 66.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 66.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 66.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        66.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20439))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 66.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34586), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 66.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        66.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20440))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 66.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 66.class, 34587), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20441)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20442));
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
            if (c == 'E' || c == 'P' || c == '\u00d3' || c == 'C') {
                field = 66.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'E' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 66.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'F' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'Q' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20443)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20444)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20445)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 66.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20446)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20447)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 66.class, 20448)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(66.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(66.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

