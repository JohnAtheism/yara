/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.1s;
import dev.krypton.2Q;
import dev.krypton.4X;
import dev.krypton.4e;
import dev.krypton.4j;
import dev.krypton.5u;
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
public class 6_
extends 5u {
    private static 6_ 3;
    private 4e 0;
    private 4e 9;
    private 4X 4;
    private 4X 5;
    private 4j 6;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String QBvYKUOCRr = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6_(long l, short s) {
        long l2 = (l << 16 | (long)s << 48 >>> 48) ^ b;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36458))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36459));
        super(l3);
    }

    @Override
    public native void 0(Object[] var1);

    public static 6_ 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        return 6_.c("w", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36460)), (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public float 8(Object[] objectArray) {
        6_ _;
        long l;
        long l2;
        block23: {
            block24: {
                6_ _2;
                long l3;
                block27: {
                    CallSite callSite;
                    block26: {
                        6_ _3;
                        0Z[] zArray;
                        block25: {
                            long l4;
                            block21: {
                                block22: {
                                    l2 = (Long)objectArray[0];
                                    long l5 = l2 = b ^ l2;
                                    l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36461))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36462));
                                    long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36463))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36464));
                                    l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36465))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36466));
                                    l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36467))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36468));
                                    zArray = 7G.1();
                                    try {
                                        try {
                                            _ = this;
                                            if (zArray != null) break block21;
                                            Object[] objectArray2 = new Object[1];
                                            objectArray2[0] = l6;
                                            if (6_.c("\u00d1", (Object)_, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36469)), (long)l2) != false) break block22;
                                            return  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6_.class, 528);
                                        }
                                        catch (2Q q) {
                                            throw 6_.a(q);
                                        }
                                    }
                                    catch (2Q q) {
                                        throw 6_.a(q);
                                    }
                                }
                                _ = this;
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            if (zArray != null) break block23;
                                            Object[] objectArray3 = new Object[2];
                                            objectArray3[1] = 6_.c("w", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36471)), (long)l2);
                                            objectArray3[0] = l4;
                                            if (6_.c("\u00d1", (Object)6_.c("j", (Object)_, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36470)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36472)), (long)l2) == false) break block24;
                                        }
                                        catch (2Q q) {
                                            throw 6_.a(q);
                                        }
                                        _3 = this;
                                        if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36473)) || zArray != null) break block25;
                                    }
                                    catch (2Q q) {
                                        throw 6_.a(q);
                                    }
                                    if (6_.c("j", (Object)_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36474)), (long)l2) == null) return  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6_.class, 529);
                                }
                                catch (2Q q) {
                                    throw 6_.a(q);
                                }
                                _3 = this;
                            }
                            catch (2Q q) {
                                throw 6_.a(q);
                            }
                        }
                        try {
                            try {
                                try {
                                    callSite = 6_.c("j", (Object)_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36475)), (long)l2);
                                    if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36476)) || zArray != null) break block26;
                                    if (6_.c("\u00d1", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36477)), (long)l2) == null) return  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6_.class, 529);
                                }
                                catch (2Q q) {
                                    throw 6_.a(q);
                                }
                                _2 = this;
                                if (zArray != null) break block27;
                            }
                            catch (2Q q) {
                                throw 6_.a(q);
                            }
                            callSite = 6_.c("j", (Object)_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36478)), (long)l2);
                        }
                        catch (2Q q) {
                            throw 6_.a(q);
                        }
                    }
                    try {
                        if (6_.c("\u00d1", (Object)6_.c("\u00d1", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36479)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36480)), (long)l2) == false) {
                            return  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6_.class, 529);
                        }
                    }
                    catch (2Q q) {
                        throw 6_.a(q);
                    }
                    _2 = this;
                }
                float f = (float)6_.c("\u00d1", (Object)6_.c("\u00d1", (Object)6_.c("j", (Object)_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36481)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36482)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36483)), (long)l2) / (float)6_.c("\u00d1", (Object)6_.c("\u00d1", (Object)6_.c("j", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36484)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36485)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36486)), (long)l2);
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l3;
                return (float)6_.c("L", (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6_.class, 530)), (float)6_.c("L", (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6_.class, 531)), (float)(f / 6_.c("j", (Object)((Object)((1s)((Object)6_.c("\u00d1", (Object)6_.c("j", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36487)), (long)l2), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36488)), (long)l2)))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36489)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36490)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36491)), (long)l2);
            }
            _ = this;
        }
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l;
        return (float)6_.c("\u00d1", (Object)6_.c("j", (Object)_, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36492)), (long)l2), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36493)), (long)l2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public float 9(Object[] objectArray) {
        6_ _;
        long l;
        long l2;
        block9: {
            block10: {
                0Z[] zArray;
                long l3;
                block8: {
                    l2 = (Long)objectArray[0];
                    long l4 = l2 = b ^ l2;
                    l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36494))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36495));
                    long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36496))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36497));
                    l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36498))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36499));
                    zArray = 7G.1();
                    try {
                        try {
                            _ = this;
                            if (zArray != null) break block8;
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l5;
                            if (6_.c("\u00d1", (Object)_, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36500)), (long)l2) == false) return  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6_.class, 532);
                        }
                        catch (2Q q) {
                            throw 6_.a(q);
                        }
                        _ = this;
                    }
                    catch (2Q q) {
                        throw 6_.a(q);
                    }
                }
                try {
                    try {
                        if (zArray != null) break block9;
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = 6_.c("w", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36502)), (long)l2);
                        objectArray3[0] = l3;
                        if (6_.c("\u00d1", (Object)6_.c("j", (Object)_, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36501)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36503)), (long)l2) == false) break block10;
                        return  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6_.class, 532);
                    }
                    catch (2Q q) {
                        throw 6_.a(q);
                    }
                }
                catch (2Q q) {
                    throw 6_.a(q);
                }
            }
            _ = this;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        return (float)6_.c("\u00d1", (Object)6_.c("j", (Object)_, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36504)), (long)l2), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36505)), (long)l2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public boolean 8(Object[] var1_1) {
        block18: {
            block16: {
                block19: {
                    block17: {
                        block15: {
                            var2_2 = (Long)var1_1[0];
                            v0 = var2_2 = 6_.b ^ var2_2;
                            var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36506))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36507));
                            var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36508))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36509));
                            var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36510))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36511));
                            var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36512))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36513));
                            var12_7 = 7G.1();
                            try {
                                try {
                                    v1 = this;
                                    if (var12_7 != null) break block15;
                                    v2 = new Object[1];
                                    v2[0] = var4_3;
                                    if (6_.c("\u00d1", (Object)v1, (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36514)), (long)var2_2) == false) break block16;
                                }
                                catch (2Q v3) {
                                    throw 6_.a(v3);
                                }
                                v1 = this;
                            }
                            catch (2Q v4) {
                                throw 6_.a(v4);
                            }
                        }
                        try {
                            try {
                                v5 = var12_7;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36515)) > var2_2) {
                                    if (v5 != null) break block17;
                                    if (6_.c("\u00d1", (Object)6_.c("j", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36516)), (long)var2_2), (long)var6_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36517)), (long)var2_2) == false) break block16;
                                }
                                ** GOTO lbl48
                            }
                            catch (2Q v6) {
                                throw 6_.a(v6);
                            }
                            v1 = this;
                        }
                        catch (2Q v7) {
                            throw 6_.a(v7);
                        }
                    }
                    try {
                        try {
                            try {
                                v8 = new Object[1];
                                v5 = v8;
                                v8[0] = var10_6;
lbl48:
                                // 2 sources

                                v9 = (cfr_temp_0 = 6_.c("\u00d1", (Object)v1, (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36518)), (long)var2_2) - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6_.class, 533))) == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                                if (var12_7 != null) break block18;
                                if (v9 != false) break block19;
                            }
                            catch (2Q v10) {
                                throw 6_.a(v10);
                            }
                            v11 = new Object[1];
                            v11[0] = var8_5;
                            cfr_temp_1 = 6_.c("\u00d1", (Object)this, (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36519)), (long)var2_2) - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6_.class, 534));
                            v9 = cfr_temp_1 == 0 ? 0 : (cfr_temp_1 > 0 ? 1 : -1);
                            if (var12_7 != null) break block18;
                        }
                        catch (2Q v12) {
                            throw 6_.a(v12);
                        }
                        if (v9 == false) break block16;
                    }
                    catch (2Q v13) {
                        throw 6_.a(v13);
                    }
                }
                v9 = (reference)true;
                break block18;
            }
            v9 = (reference)false;
        }
        return (boolean)v9;
    }

    public static float 0(Object[] objectArray) {
        float f = ((Float)objectArray[1]).floatValue();
        long l = (Long)objectArray[2];
        float f2 = ((Float)objectArray[0]).floatValue();
        l = b ^ l;
        return (float)6_.c("L", (double)(( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6_.class, 2159)) * 6_.c("L", (double)(6_.c("L", (double)(6_.c("L", (double)f2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36520)), (long)l) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6_.class, 2160))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36521)), (long)l) / (double)f), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36522)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36523)), (long)l);
    }

    private Boolean 7(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36524))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36525));
        Object[] objectArray = new Object[2];
        objectArray[1] = 6_.c("w", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36527)), (long)l);
        objectArray[0] = l2;
        return 6_.c("L", (boolean)6_.c("\u00d1", (Object)6_.c("j", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36526)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36528)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36529)), (long)l);
    }

    private Boolean 9(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36530))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36531));
        Object[] objectArray = new Object[2];
        objectArray[1] = 6_.c("w", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36533)), (long)l);
        objectArray[0] = l2;
        return 6_.c("L", (boolean)6_.c("\u00d1", (Object)6_.c("j", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36532)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36534)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36535)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(6_.class, 33);
                6_.b = dev.krypton.d.a(5910546502742094343L, -4273341903295264259L, MethodHandles.lookup().lookupClass()).a(144408908101130L);
                6_.i = new Object[62];
                6_.j = new String[62];
                6_.b();
                6_.e = new HashMap<K, V>(13);
                var0 = 6_.b ^ 108784705036527L;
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
                var8_3 = new long[6];
                var5_4 = 0;
                var6_5 = "\u0004\u00d2\u00c3\u00f8\u0096\u0082)\u00b5\u0081\t\u00ad\u00ed\u0090\"\u00857\u00d3\u00ea?T\u00b2\"\u00a5\u00e9\u008c)|2vN\u00c5+";
                var7_6 = "\u0004\u00d2\u00c3\u00f8\u0096\u0082)\u00b5\u0081\t\u00ad\u00ed\u0090\"\u00857\u00d3\u00ea?T\u00b2\"\u00a5\u00e9\u008c)|2vN\u00c5+".length();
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
                    var6_5 = "\u00eb\u00b2gA\u0002\u00c0\u00e2\u00c2\u000epE(\u00a6\u0010\u0095\u00ea";
                    var7_6 = "\u00eb\u00b2gA\u0002\u00c0\u00e2\u00c2\u000epE(\u00a6\u0010\u0095\u00ea".length();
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
        6_.c = var8_3;
        6_.d = new Integer[6];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36536))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6_.class, 4203));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21929)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21930)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21931), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6_.class, 4204))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6_.class, 4205))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6_.class, 4206))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6_.class, 4207));
            6_.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 6_.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21932)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21933)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21934)) + methodType.toString(), exception);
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
            case 0 -> 23;
            case 1 -> 13;
            case 2 -> 56;
            case 3 -> 40;
            case 4 -> 49;
            case 5 -> 37;
            case 6 -> 42;
            case 7 -> 36;
            case 8 -> 11;
            case 9 -> 27;
            case 10 -> 31;
            case 11 -> 47;
            case 12 -> 58;
            case 13 -> 5;
            case 14 -> 12;
            case 15 -> 8;
            case 16 -> 32;
            case 17 -> 9;
            case 18 -> 1;
            case 19 -> 51;
            case 20 -> 34;
            case 21 -> 18;
            case 22 -> 4;
            case 23 -> 60;
            case 24 -> 6;
            case 25 -> 19;
            case 26 -> 62;
            case 27 -> 26;
            case 28 -> 45;
            case 29 -> 29;
            case 30 -> 30;
            case 31 -> 15;
            case 32 -> 54;
            case 33 -> 46;
            case 34 -> 10;
            case 35 -> 24;
            case 36 -> 20;
            case 37 -> 22;
            case 38 -> 52;
            case 39 -> 2;
            case 40 -> 53;
            case 41 -> 63;
            case 42 -> 16;
            case 43 -> 50;
            case 44 -> 41;
            case 45 -> 0;
            case 46 -> 57;
            case 47 -> 44;
            case 48 -> 38;
            case 49 -> 35;
            case 50 -> 28;
            case 51 -> 39;
            case 52 -> 25;
            case 53 -> 7;
            case 54 -> 17;
            case 55 -> 59;
            case 56 -> 55;
            case 57 -> 3;
            case 58 -> 61;
            case 59 -> 43;
            case 60 -> 33;
            case 61 -> 48;
            case 62 -> 14;
            default -> 21;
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
        6_.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21935);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21936);
        objectArray[2] = Boolean.TYPE;
        6_.j[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21937);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21938);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21939);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21940);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21941);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21942);
        objectArray[8] = Float.TYPE;
        6_.j[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21943);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21944);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21945);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21946);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21947);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21948);
        objectArray[14] = Integer.TYPE;
        6_.j[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21949);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21950);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21951);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21952);
        objectArray[18] = Double.TYPE;
        6_.j[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21953);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21954);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21955);
        objectArray[21] = Long.TYPE;
        6_.j[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21956);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21957);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21958);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21959);
        objectArray[25] = Void.TYPE;
        6_.j[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21960);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21961);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21962);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21963);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21964);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21965);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21966);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21967);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21968);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21969);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21970);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21971);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21972);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21973);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21974);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21975);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21976);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21977);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21978);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21979);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21980);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21981);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21982);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21983);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21984);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21985);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21986);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21987);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21988);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21989);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21990);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21991);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21992);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21993);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21994);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21995);
        Object[] objectArray2 = objectArray;
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21996);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 6_.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                6_.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 6_.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 6_.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 6_.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 6_.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6_.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6_.c(clazz3, string2, clazz2)) != null) {
                    6_.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6_.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6_.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21997))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6_.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36537), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21998)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 6_.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 6_.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 6_.e(l, l2);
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
                clazz3 = 6_.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 6_.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6_.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        6_.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 21999))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6_.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36538), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6_.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6_.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 22000))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6_.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6_.class, 36539), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 22001)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 22002));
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
            if (c == 'j' || c == '\u00f2' || c == 'w' || c == 'B') {
                field = 6_.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'j' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'w' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6_.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d1' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'L' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 22003)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 22004)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 22005)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 6_.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 22006)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 22007)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6_.class, 22008)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6_.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(6_.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

