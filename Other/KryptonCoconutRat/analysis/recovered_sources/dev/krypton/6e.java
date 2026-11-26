/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.2H;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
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
public class 6e
extends Record {
    private final String 6;
    private final String 7;
    private final String 4;
    private final byte[] 1;
    public static final int 3;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;
    private static transient /* synthetic */ String xWpnUNKeWl = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6e(String string, String string2, String string3, byte[] byArray) {
        this.6 = string;
        this.7 = string2;
        this.4 = string3;
        this.1 = byArray;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static 6e 4(String string) {
        CallSite callSite;
        CallSite callSite2;
        CallSite callSite3;
        int n;
        long l;
        block23: {
            Object object;
            block21: {
                block22: {
                    block20: {
                        l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38022));
                        n = 2H.1();
                        try {
                            try {
                                object = string;
                                if (n == 0) break block20;
                                if (6e.c("\u00c5", (Object)object, (Object)6e.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4521)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38023)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38024)), (long)l) == false) throw new IllegalArgumentException((String)((Object)6e.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4523)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38027)) ^ l))));
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                throw 6e.a(illegalArgumentException);
                            }
                            object = string;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw 6e.a(illegalArgumentException);
                        }
                    }
                    try {
                        try {
                            if (n == 0) break block21;
                            if (6e.c("\u00c5", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38025)), (long)l) <= 6e.b("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4522)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38026)) ^ l))) break block22;
                            throw new IllegalArgumentException((String)((Object)6e.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4523)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38027)) ^ l))));
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw 6e.a(illegalArgumentException);
                        }
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw 6e.a(illegalArgumentException);
                    }
                }
                object = 6e.c("\u00c5", string, (int)4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38028)), (long)l);
            }
            callSite3 = 6e.c("\u00c5", (Object)6e.c("\u00f1", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38029)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38030)), (long)l);
            CallSite callSite4 = 6e.c("\u00c5", (Object)6e.c("\u00c5", (Object)callSite3, (Object)6e.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4524)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38031)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38032)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38033)), (long)l);
            try {
                if (6e.c("\u00c5", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38034)), (long)l) > 6e.b("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4525)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38035)) ^ l))) {
                    throw new IllegalArgumentException((String)((Object)6e.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4526)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38036)) ^ l))));
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw 6e.a(illegalArgumentException);
            }
            callSite2 = 6e.c("\u00c5", (Object)6e.c("\u00f1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38037)), (long)l), (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38038)), (long)l);
            try {
                try {
                    callSite = callSite2;
                    if (n == 0) break block23;
                    if (((CallSite)callSite).length == 0) throw new IllegalArgumentException((String)((Object)6e.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4528)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38040)) ^ l))));
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw 6e.a(illegalArgumentException);
                }
                callSite = callSite2;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw 6e.a(illegalArgumentException);
            }
        }
        try {
            if (((CallSite)callSite).length > 6e.b("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4527)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38039)) ^ l))) {
                throw new IllegalArgumentException((String)((Object)6e.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4528)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38040)) ^ l))));
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw 6e.a(illegalArgumentException);
        }
        try {
            6e e = new 6e((String)((Object)6e.c("\u00c5", (Object)6e.c("\u00c5", (Object)6e.c("\u00c5", (Object)callSite3, (Object)6e.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4529)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38041)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38042)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38043)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38044)), (long)l)), (String)((Object)6e.c("\u00c5", (Object)6e.c("\u00c5", (Object)6e.c("\u00c5", (Object)callSite3, (Object)6e.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4530)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38045)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38046)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38047)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38048)), (long)l)), (String)((Object)6e.c("\u00c5", (Object)6e.c("\u00c5", (Object)6e.c("\u00c5", (Object)callSite3, (Object)6e.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4531)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38049)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38050)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38051)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38052)), (long)l)), (byte[])callSite2);
            if (0Z.5() != null) return e;
            2H.0(++n);
            return e;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw 6e.a(illegalArgumentException);
        }
    }

    public boolean 9(String string, String string2, String string3) {
        Object object;
        block18: {
            block15: {
                CallSite callSite;
                int n;
                long l;
                block17: {
                    block16: {
                        6e e;
                        block14: {
                            l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38053));
                            n = 2H.5();
                            try {
                                try {
                                    e = this;
                                    if (n != 0) break block14;
                                    if (6e.c("\u00c5", (Object)6e.c("\u00e6", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38054)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38055)), (long)l) != false) break block15;
                                }
                                catch (IllegalArgumentException illegalArgumentException) {
                                    throw 6e.a(illegalArgumentException);
                                }
                                e = this;
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                throw 6e.a(illegalArgumentException);
                            }
                        }
                        try {
                            try {
                                callSite = 6e.c("\u00e6", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38056)), (long)l);
                                if (n != 0) break block16;
                                if (6e.c("\u00c5", (Object)callSite, (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38057)), (long)l) == false) break block15;
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                throw 6e.a(illegalArgumentException);
                            }
                            callSite = 6e.c("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38058)), (long)l);
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw 6e.a(illegalArgumentException);
                        }
                    }
                    try {
                        try {
                            if (n != 0) break block17;
                            if (6e.c("\u00c5", (Object)callSite, (Object)string2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38059)), (long)l) == false) break block15;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw 6e.a(illegalArgumentException);
                        }
                        callSite = 6e.c("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38060)), (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw 6e.a(illegalArgumentException);
                    }
                }
                try {
                    object = 6e.c("\u00c5", (Object)callSite, (Object)string3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38061)), (long)l);
                    if (n != 0) break block18;
                    if (!object) break block15;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw 6e.a(illegalArgumentException);
                }
                object = 1;
                break block18;
            }
            object = false;
        }
        return object;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{6e.class, "6;7;4;1", "6", "7", "4", "1"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{6e.class, "6;7;4;1", "6", "7", "4", "1"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{6e.class, "6;7;4;1", "6", "7", "4", "1"}, this, object);
    }

    public String 2() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38062));
        return 6e.c("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38063)), (long)l);
    }

    public String 0() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38064));
        return 6e.c("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38065)), (long)l);
    }

    public String 1() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38066));
        return 6e.c("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38067)), (long)l);
    }

    public byte[] 3() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38068));
        return 6e.c("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38069)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        a.b804821ee8d998c32.a.init(6e.class, 24);
                        6e.a = dev.krypton.d.a(1158105144800168817L, -4344994348284124714L, MethodHandles.lookup().lookupClass()).a(97666273726536L);
                        6e.h = new Object[28];
                        6e.i = new String[28];
                        6e.a();
                        6e.d = new HashMap<K, V>(13);
                        var11 = 6e.a ^ 121555474039033L;
                        var13_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            v2 = v2;
                            v2[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[8];
                        var18_4 = 0;
                        var17_5 = "m\u00dc\u00a8\u0003\u0091\u00e3\u009a,\u00165\u00d4iA\u009a\"rJT\u00c5\u00ab\u0006\u00f9\u00b4\u00c0\u0089\u00c4\u0016wb\\\u0012\u00bc=Bw_t\u0092\r^Ip\u00c2\u00ff?\u00c0\u00e6\u007f\u0010\u00d5\u00bae\u00efY$\u00e3\u0093\u0093U\u00f0+Q\u00dd\u00bfn\u0010\u00e3\u00d2\u00e1I\u00efm\u00dd=\u0006\u00ed*\u00d6c\u00169L\u0010\u00de\u008b\fn\u0013~V\u0014\u0001cb\u00a8=\u0096\u0094.\u0010\u0014\u0010\u00d1\u0004\u001c\u0089 \u00d7\u0082\u00c8R\u0097\u00f7z\u0016\u00da8\u00a6\u00f8aMF\u00e0N\u0092k\u001f\u00d6\u00d50\u0087\f\u00dc,%gZ\u009a\u008f\u0096\u001e7\u00c7\u008e\u00b8\u00ba\u00a7b\u0089%9\u0014P\u009a\u00aaks4\\(\u0014\u008c\u007f\u0004\u00d3\u00ca\u00042\u00b2\u00f3$\u00ab\u0005";
                        var19_6 = "m\u00dc\u00a8\u0003\u0091\u00e3\u009a,\u00165\u00d4iA\u009a\"rJT\u00c5\u00ab\u0006\u00f9\u00b4\u00c0\u0089\u00c4\u0016wb\\\u0012\u00bc=Bw_t\u0092\r^Ip\u00c2\u00ff?\u00c0\u00e6\u007f\u0010\u00d5\u00bae\u00efY$\u00e3\u0093\u0093U\u00f0+Q\u00dd\u00bfn\u0010\u00e3\u00d2\u00e1I\u00efm\u00dd=\u0006\u00ed*\u00d6c\u00169L\u0010\u00de\u008b\fn\u0013~V\u0014\u0001cb\u00a8=\u0096\u0094.\u0010\u0014\u0010\u00d1\u0004\u001c\u0089 \u00d7\u0082\u00c8R\u0097\u00f7z\u0016\u00da8\u00a6\u00f8aMF\u00e0N\u0092k\u001f\u00d6\u00d50\u0087\f\u00dc,%gZ\u009a\u008f\u0096\u001e7\u00c7\u008e\u00b8\u00ba\u00a7b\u0089%9\u0014P\u009a\u00aaks4\\(\u0014\u008c\u007f\u0004\u00d3\u00ca\u00042\u00b2\u00f3$\u00ab\u0005".length();
                        var16_7 = 48;
                        var15_8 = -1;
lbl24:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = 6e.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "1QXPhC9\u00c9\u00eb\u0001\u00a0\u0096\"g\u00dc\u00a8\u009d\u00d8\u00db\u0013\u00fa\u00b6Kf\u00e4V\u00a3e\u0002\u00f2#Co\u0093Aa\u0080V\u0013\u00e2\u0006\u00db\u0095\u00c6\u00b1\u00ce\u00ca\u00faBi\u00b5\u00f0\u00b7\u0015\u009bT\u0010X\u0090\u00a1\u00d4\u00e2\u00e7\u007f\u00be\u00cf\u00faf\u00bc\u0098\u009a\u00c1\u00bc";
                            var19_6 = "1QXPhC9\u00c9\u00eb\u0001\u00a0\u0096\"g\u00dc\u00a8\u009d\u00d8\u00db\u0013\u00fa\u00b6Kf\u00e4V\u00a3e\u0002\u00f2#Co\u0093Aa\u0080V\u0013\u00e2\u0006\u00db\u0095\u00c6\u00b1\u00ce\u00ca\u00faBi\u00b5\u00f0\u00b7\u0015\u009bT\u0010X\u0090\u00a1\u00d4\u00e2\u00e7\u007f\u00be\u00cf\u00faf\u00bc\u0098\u009a\u00c1\u00bc".length();
                            var16_7 = 56;
                            var15_8 = -1;
lbl38:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = 6e.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13_1.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                6e.b = var20_3;
                6e.c = new String[8];
                6e.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "P\u00b1s\u00ed\u00f7\u00fd\u00104\u00cf\u0087\u0089\u00b0\u00e9Y\u00f3\t";
                var5_15 = "P\u00b1s\u00ed\u00f7\u00fd\u00104\u00cf\u0087\u0089\u00b0\u00e9Y\u00f3\t".length();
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
lbl82:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "_o[\u00d0n\u00cc\u00afe26y\u00a3\u0088\u0081\u0092\u0092";
                    var5_15 = "_o[\u00d0n\u00cc\u00afe26y\u00a3\u0088\u0081\u0092\u0092".length();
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
lbl95:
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
lbl108:
                // 1 sources

                ** continue;
            }
        }
        6e.e = var6_12;
        6e.f = new Integer[4];
        6e.3 = (int)6e.b("f", (int)452, (long)(var11 ^ 7647942029482975255L));
    }

    private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
        return illegalArgumentException;
    }

    private static native String a(byte[] var0);

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38070))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4532));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22691)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22692)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22693), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22694));
            6e.c[n2] = 6e.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static native Object a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22695)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22696)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22697)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38071))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4533));
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22698)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22699)), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22700), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4534))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4535))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4536))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6e.class, 4537));
            6e.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 6e.b(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22701)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22702)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22703)) + methodType.toString(), exception);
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
            case 0 -> 17;
            case 1 -> 24;
            case 2 -> 62;
            case 3 -> 8;
            case 4 -> 40;
            case 5 -> 5;
            case 6 -> 7;
            case 7 -> 27;
            case 8 -> 59;
            case 9 -> 44;
            case 10 -> 46;
            case 11 -> 1;
            case 12 -> 54;
            case 13 -> 50;
            case 14 -> 20;
            case 15 -> 51;
            case 16 -> 18;
            case 17 -> 4;
            case 18 -> 60;
            case 19 -> 31;
            case 20 -> 48;
            case 21 -> 9;
            case 22 -> 34;
            case 23 -> 2;
            case 24 -> 37;
            case 25 -> 58;
            case 26 -> 32;
            case 27 -> 25;
            case 28 -> 3;
            case 29 -> 41;
            case 30 -> 6;
            case 31 -> 36;
            case 32 -> 52;
            case 33 -> 61;
            case 34 -> 35;
            case 35 -> 12;
            case 36 -> 30;
            case 37 -> 19;
            case 38 -> 56;
            case 39 -> 11;
            case 40 -> 23;
            case 41 -> 28;
            case 42 -> 45;
            case 43 -> 39;
            case 44 -> 47;
            case 45 -> 0;
            case 46 -> 15;
            case 47 -> 43;
            case 48 -> 42;
            case 49 -> 14;
            case 50 -> 63;
            case 51 -> 49;
            case 52 -> 55;
            case 53 -> 16;
            case 54 -> 22;
            case 55 -> 29;
            case 56 -> 53;
            case 57 -> 10;
            case 58 -> 33;
            case 59 -> 26;
            case 60 -> 13;
            case 61 -> 21;
            case 62 -> 57;
            default -> 38;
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
        6e.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22704);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22705);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22706);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22707);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22708);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22709);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22710);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22711);
        objectArray[8] = Integer.TYPE;
        6e.i[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22712);
        objectArray[9] = Boolean.TYPE;
        6e.i[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22713);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22714);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22715);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22716);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22717);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22718);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22719);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22720);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22721);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22722);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22723);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22724);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22725);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22726);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22727);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22728);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22729);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22730);
        Object[] objectArray2 = objectArray;
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22731);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 6e.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                6e.h[n] = clazz = Class.forName(i[n]);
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
        Field field = 6e.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 6e.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 6e.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = 6e.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6e.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6e.a(clazz3, string2, clazz2)) != null) {
                    6e.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6e.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6e.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22732))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6e.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38072), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22733)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 6e.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 6e.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 6e.a(l, l2);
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
                clazz3 = 6e.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 6e.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6e.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        6e.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22734))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6e.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38073), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6e.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6e.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22735))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6e.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6e.class, 38074), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22736)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22737));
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
            if (c == '\u00e6' || c == '\u00fd' || c == 'f' || c == '\u00c3') {
                field = 6e.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e6' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fd' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6e.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c5' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00f1' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22738)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22739)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22740)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 6e.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22741)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22742)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6e.class, 22743)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6e.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(6e.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(6e.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

