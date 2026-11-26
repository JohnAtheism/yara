/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.24;
import dev.krypton.25;
import dev.krypton.2Q;
import dev.krypton.3T;
import dev.krypton.4A;
import dev.krypton.4I;
import dev.krypton.4b;
import dev.krypton.4j;
import dev.krypton.56;
import dev.krypton.5u;
import dev.krypton.6X;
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
import net.minecraft.class_408;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 52
extends 5u {
    public 4A 2;
    public 4j 4;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String SycqWjzBBp = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 52(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21816))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21817));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    /*
     * Unable to fully structure code
     */
    @3T
    public void 2(24 var1_1) {
        block44: {
            block45: {
                block43: {
                    block41: {
                        block42: {
                            block39: {
                                block40: {
                                    block37: {
                                        block38: {
                                            v0 = var2_2 = 52.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21818));
                                            var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21819))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21820));
                                            var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21821))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21822));
                                            var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21823))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21824));
                                            var10_6 = 4b.1();
                                            try {
                                                try {
                                                    v1 = this;
                                                    if (var10_6) break block37;
                                                    if (52.c("u", (Object)52.c("u", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21825)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21826)), (long)var2_2) != null) break block38;
                                                }
                                                catch (2Q v2) {
                                                    throw 52.a(v2);
                                                }
                                                return;
                                            }
                                            catch (2Q v3) {
                                                throw 52.a(v3);
                                            }
                                        }
                                        v1 = this;
                                    }
                                    try {
                                        try {
                                            if (var10_6) break block39;
                                            if (!(52.c("u", (Object)52.c("u", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21827)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21828)), (long)var2_2) instanceof class_408)) break block40;
                                        }
                                        catch (2Q v4) {
                                            throw 52.a(v4);
                                        }
                                        return;
                                    }
                                    catch (2Q v5) {
                                        throw 52.a(v5);
                                    }
                                }
                                v1 = this;
                            }
                            try {
                                try {
                                    v6 = 52.c("u", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21829)), (long)var2_2);
                                    if (var10_6) break block41;
                                    if (!(52.c("u", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21830)), (long)var2_2) instanceof 6X)) break block42;
                                }
                                catch (2Q v7) {
                                    throw 52.a(v7);
                                }
                                return;
                            }
                            catch (2Q v8) {
                                throw 52.a(v8);
                            }
                        }
                        try {
                            v9 = this;
                            if (var10_6) break block43;
                            v6 = 52.c("u", (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21831)), (long)var2_2);
                        }
                        catch (2Q v10) {
                            throw 52.a(v10);
                        }
                    }
                    try {
                        if (52.c("u", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21832)), (long)var2_2) instanceof 56) {
                            return;
                        }
                    }
                    catch (2Q v11) {
                        throw 52.a(v11);
                    }
                    v9 = this;
                }
                try {
                    try {
                        try {
                            v12 = 52.c("x", (Object)52.c("u", (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21833)), (long)var2_2), (long)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21834)), (long)var2_2);
                            if (var10_6) break block44;
                            if (v12 != false) break block45;
                        }
                        catch (2Q v13) {
                            throw 52.a(v13);
                        }
                        if (52.c("u", (Object)52.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21835)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21836)), (long)var2_2) == null) break block45;
                    }
                    catch (2Q v14) {
                        throw 52.a(v14);
                    }
                    return;
                }
                catch (2Q v15) {
                    throw 52.a(v15);
                }
            }
            v12 = 52.c("u", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21837)), (long)var2_2);
        }
        try {
            if (v12 != true) {
                return;
            }
        }
        catch (2Q v16) {
            throw 52.a(v16);
        }
        v17 = new Object[1];
        v17[0] = var6_4;
        var11_7 = 52.c("x", (Object)52.c("x", (Object)52.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21838)), (long)var2_2), (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21839)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21840)), (long)var2_2);
        while (52.c("x", (Object)var11_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21841)), (long)var2_2) != false) {
            block46: {
                var12_8 = (4I)52.c("x", (Object)var11_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21842)), (long)var2_2);
                try {
                    try {
                        v18 = var12_8;
                        if (var10_6) break block46;
                        if (52.c("u", (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21843)), (long)var2_2) == 52.c("x", (Object)52.c("u", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21844)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21845)), (long)var2_2)) {
                        }
                        ** GOTO lbl119
                    }
                    catch (2Q v19) {
                        throw 52.a(v19);
                    }
                    v18 = var12_8;
                }
                catch (2Q v20) {
                    throw 52.a(v20);
                }
            }
            try {
                try {
                    if (52.c("u", (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21846)), (long)var2_2) != -1) {
                        v21 = new Object[2];
                        v21[1] = var8_5;
                        v21[0] = 52.c("u", (Object)var12_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21847)), (long)var2_2);
                        52.c("x", (Object)this, (Object)v21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21848)), (long)var2_2);
                        if (!var10_6) break;
                    }
                }
                catch (2Q v22) {
                    throw 52.a(v22);
                }
lbl119:
                // 2 sources

                if (!var10_6) continue;
                break;
            }
            catch (2Q v23) {
                throw 52.a(v23);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    @3T
    public void 9(25 var1_1) {
        block44: {
            block45: {
                block43: {
                    block41: {
                        block42: {
                            block39: {
                                block40: {
                                    block37: {
                                        block38: {
                                            v0 = var2_2 = 52.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21849));
                                            var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21850))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21851));
                                            var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21852))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21853));
                                            var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21854))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21855));
                                            var10_6 = 4b.1();
                                            try {
                                                try {
                                                    v1 = this;
                                                    if (var10_6) break block37;
                                                    if (52.c("u", (Object)52.c("u", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21856)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21857)), (long)var2_2) != null) break block38;
                                                }
                                                catch (2Q v2) {
                                                    throw 52.a(v2);
                                                }
                                                return;
                                            }
                                            catch (2Q v3) {
                                                throw 52.a(v3);
                                            }
                                        }
                                        v1 = this;
                                    }
                                    try {
                                        try {
                                            v4 = 52.c("u", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21858)), (long)var2_2);
                                            if (var10_6) break block39;
                                            if (!(52.c("u", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21859)), (long)var2_2) instanceof class_408)) break block40;
                                        }
                                        catch (2Q v5) {
                                            throw 52.a(v5);
                                        }
                                        return;
                                    }
                                    catch (2Q v6) {
                                        throw 52.a(v6);
                                    }
                                }
                                v4 = 52.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21860)), (long)var2_2);
                            }
                            try {
                                try {
                                    v7 = 52.c("u", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21861)), (long)var2_2);
                                    if (var10_6) break block41;
                                    if (!(v7 instanceof 6X)) break block42;
                                }
                                catch (2Q v8) {
                                    throw 52.a(v8);
                                }
                                return;
                            }
                            catch (2Q v9) {
                                throw 52.a(v9);
                            }
                        }
                        try {
                            v10 = this;
                            if (var10_6) break block43;
                            v7 = 52.c("u", (Object)52.c("u", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21862)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21863)), (long)var2_2);
                        }
                        catch (2Q v11) {
                            throw 52.a(v11);
                        }
                    }
                    try {
                        if (v7 instanceof 56) {
                            return;
                        }
                    }
                    catch (2Q v12) {
                        throw 52.a(v12);
                    }
                    v10 = this;
                }
                try {
                    try {
                        try {
                            v13 = 52.c("x", (Object)52.c("u", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21864)), (long)var2_2), (long)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21865)), (long)var2_2);
                            if (var10_6) break block44;
                            if (v13 != false) break block45;
                        }
                        catch (2Q v14) {
                            throw 52.a(v14);
                        }
                        if (52.c("u", (Object)52.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21866)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21867)), (long)var2_2) == null) break block45;
                    }
                    catch (2Q v15) {
                        throw 52.a(v15);
                    }
                    return;
                }
                catch (2Q v16) {
                    throw 52.a(v16);
                }
            }
            v13 = 52.c("u", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21868)), (long)var2_2);
        }
        try {
            if (v13 != true) {
                return;
            }
        }
        catch (2Q v17) {
            throw 52.a(v17);
        }
        v18 = new Object[1];
        v18[0] = var6_4;
        var11_7 = 52.c("x", (Object)52.c("x", (Object)52.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21869)), (long)var2_2), (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21870)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21871)), (long)var2_2);
        while (52.c("x", (Object)var11_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21872)), (long)var2_2) != false) {
            block46: {
                var12_8 = (4I)52.c("x", (Object)var11_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21873)), (long)var2_2);
                try {
                    try {
                        v19 = var12_8;
                        if (var10_6) break block46;
                        if (52.c("u", (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21874)), (long)var2_2) == 52.c("x", (Object)52.c("u", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21875)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21876)), (long)var2_2)) {
                        }
                        ** GOTO lbl120
                    }
                    catch (2Q v20) {
                        throw 52.a(v20);
                    }
                    v19 = var12_8;
                }
                catch (2Q v21) {
                    throw 52.a(v21);
                }
            }
            try {
                try {
                    if (52.c("u", (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21877)), (long)var2_2) != -1) {
                        v22 = new Object[2];
                        v22[1] = var8_5;
                        v22[0] = 52.c("u", (Object)var12_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21878)), (long)var2_2);
                        52.c("x", (Object)this, (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21879)), (long)var2_2);
                        if (!var10_6) break;
                    }
                }
                catch (2Q v23) {
                    throw 52.a(v23);
                }
lbl120:
                // 2 sources

                if (!var10_6) continue;
                break;
            }
            catch (2Q v24) {
                throw 52.a(v24);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void 1t(Object[] objectArray) {
        String string;
        boolean bl;
        long l;
        String string2;
        block13: {
            block14: {
                block12: {
                    string2 = (String)objectArray[0];
                    l = (Long)objectArray[1];
                    l = b ^ l;
                    bl = 4b.4();
                    try {
                        string = string2;
                        if (!bl) break block12;
                        if (string == null) return;
                    }
                    catch (2Q q) {
                        throw 52.a(q);
                    }
                    string = string2;
                }
                try {
                    try {
                        if (!bl) break block13;
                        if (52.c("x", string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21880)), (long)l) == false) break block14;
                        return;
                    }
                    catch (2Q q) {
                        throw 52.a(q);
                    }
                }
                catch (2Q q) {
                    throw 52.a(q);
                }
            }
            string = string2;
        }
        try {
            block15: {
                try {
                    Object object = 52.c("x", string, (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12680)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21881)), (long)l);
                    if (l <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21882))) {
                        if (object == false) break block15;
                        52.c("x", (Object)52.c("x", (Object)52.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21883)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21884)), (long)l), (Object)52.c("x", string2, (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21885)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21886)), (long)l);
                        object = bl;
                    }
                    if (object != false) return;
                }
                catch (2Q q) {
                    throw 52.a(q);
                }
            }
            52.c("x", (Object)52.c("x", (Object)52.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21887)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21888)), (long)l), (Object)string2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21889)), (long)l);
            return;
        }
        catch (2Q q) {
            throw 52.a(q);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a.init(52.class, 54);
        b = dev.krypton.d.a(7833342884424645006L, -816885575061016450L, MethodHandles.lookup().lookupClass()).a(93124364032861L);
        i = new Object[56];
        j = new String[56];
        52.b();
        e = new HashMap(13);
        long l = b ^ 0x6206057B37E6L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[3];
        int n = 0;
        String string = "j3\u00c1\u00cc)\u00c8\u00baw\u0010\u0019P\u0097\u0007\u00ba\u00a1\u00a5B+^\u00f2\n#A\u00f8";
        int n2 = "j3\u00c1\u00cc)\u00c8\u00baw\u0010\u0019P\u0097\u0007\u00ba\u00a1\u00a5B+^\u00f2\n#A\u00f8".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        c = lArray;
        d = new Integer[3];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21890))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 52.class, 2428));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12681)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12682)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12683), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 52.class, 2429))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 52.class, 2430))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 52.class, 2431))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 52.class, 2432));
            52.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 52.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12684)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12685)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12686)) + methodType.toString(), exception);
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
            case 0 -> 60;
            case 1 -> 59;
            case 2 -> 49;
            case 3 -> 24;
            case 4 -> 37;
            case 5 -> 35;
            case 6 -> 1;
            case 7 -> 16;
            case 8 -> 39;
            case 9 -> 57;
            case 10 -> 54;
            case 11 -> 20;
            case 12 -> 63;
            case 13 -> 6;
            case 14 -> 32;
            case 15 -> 9;
            case 16 -> 61;
            case 17 -> 0;
            case 18 -> 53;
            case 19 -> 40;
            case 20 -> 41;
            case 21 -> 46;
            case 22 -> 23;
            case 23 -> 34;
            case 24 -> 36;
            case 25 -> 33;
            case 26 -> 58;
            case 27 -> 13;
            case 28 -> 27;
            case 29 -> 10;
            case 30 -> 8;
            case 31 -> 2;
            case 32 -> 7;
            case 33 -> 43;
            case 34 -> 62;
            case 35 -> 31;
            case 36 -> 14;
            case 37 -> 4;
            case 38 -> 12;
            case 39 -> 18;
            case 40 -> 55;
            case 41 -> 3;
            case 42 -> 30;
            case 43 -> 17;
            case 44 -> 5;
            case 45 -> 15;
            case 46 -> 19;
            case 47 -> 21;
            case 48 -> 26;
            case 49 -> 38;
            case 50 -> 51;
            case 51 -> 47;
            case 52 -> 28;
            case 53 -> 22;
            case 54 -> 42;
            case 55 -> 29;
            case 56 -> 48;
            case 57 -> 52;
            case 58 -> 56;
            case 59 -> 50;
            case 60 -> 44;
            case 61 -> 45;
            case 62 -> 25;
            default -> 11;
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
        52.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12687);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12688);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12689);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12690);
        objectArray[4] = Boolean.TYPE;
        52.j[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12691);
        objectArray[5] = Void.TYPE;
        52.j[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12692);
        objectArray[6] = Integer.TYPE;
        52.j[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12693);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12694);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12695);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12696);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12697);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12698);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12699);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12700);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12701);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12702);
        objectArray[16] = Long.TYPE;
        52.j[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12703);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12704);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12705);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12706);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12707);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12708);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12709);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12710);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12711);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12712);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12713);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12714);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12715);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12716);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12717);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12718);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12719);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12720);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12721);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12722);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12723);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12724);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12725);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12726);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12727);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12728);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12729);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12730);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12731);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12732);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12733);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12734);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12735);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12736);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12737);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12738);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12739);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12740);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12741);
        Object[] objectArray2 = objectArray;
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12742);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 52.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                52.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 52.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 52.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 52.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 52.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 52.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 52.c(clazz3, string2, clazz2)) != null) {
                    52.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 52.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        52.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12743))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 52.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21891), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12744)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 52.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 52.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 52.e(l, l2);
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
                clazz3 = 52.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 52.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 52.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        52.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12745))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 52.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21892), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 52.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        52.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12746))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 52.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 52.class, 21893), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12747)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12748));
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
            if (c == 'u' || c == 'h' || c == 'c' || c == '\u00e9') {
                field = 52.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'u' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 52.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'x' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00cf' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12749)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12750)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12751)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 52.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12752)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12753)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 52.class, 12754)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(52.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(52.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

