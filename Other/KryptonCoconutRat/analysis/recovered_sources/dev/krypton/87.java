/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0L;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.38;
import dev.krypton.3h;
import dev.krypton.4h;
import dev.krypton.4q;
import dev.krypton.5M;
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
import net.minecraft.class_11909;
import net.minecraft.class_1799;
import net.minecraft.class_1935;
import net.minecraft.class_437;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 87
extends 0L {
    private static final 2l 0d;
    private static final 2l 2;
    private static final float 0_ = 4.0f;
    private final 4h 0;
    private static final long a;
    private static final long[] d;
    private static final Integer[] e;
    private static final Map f;
    private static final Object[] j;
    private static final String[] k;
    private static transient /* synthetic */ String vjBYenXwMi = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 87(long l, 5M m, 4q q, int n) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45484))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45485));
        super(m, q, l2, n);
        this.0 = (4h)q;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    protected void 7(Object[] var1_1) {
        block7: {
            block6: {
                var4_2 = (3h)var1_1[0];
                var2_3 = (Long)var1_1[3];
                v0 = var2_3;
                var5_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45486))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45487));
                var7_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45488))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45489));
                var9_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45490))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45491));
                var11_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45492))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45493));
                var13_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45494))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45495));
                var15_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45496))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45497));
                v1 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45498))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45499));
                var17_10 = (int)(v1 >>> 32);
                var18_11 = (int)(v1 << 32 >>> 48);
                var19_12 = (int)(v1 << 48 >>> 48);
                var20_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45500))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45501));
                var22_14 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45502))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45503));
                var24_15 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45504))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45505));
                var26_16 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45506))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45507));
                var28_17 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45508))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45509));
                var30_18 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45510))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45511));
                v2 = new Object[1];
                v2[0] = var20_13;
                var36_19 = 87.c("B", (Object)this, (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45512)), (long)var2_3) + 87.a("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 87.class, 5378)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45513)) ^ var2_3));
                v3 = new Object[1];
                v3[0] = var24_15;
                v4 = new Object[1];
                v4[0] = var28_17;
                v5 = new Object[1];
                v5[0] = var30_18;
                var37_20 = 87.c("B", (Object)this, (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45514)), (long)var2_3) + 87.c("B", (Object)this, (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45515)), (long)var2_3) + 87.c("\u00dc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45516)), (long)var2_3) + 87.c("B", (Object)this, (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45517)), (long)var2_3) / 2;
                v6 = 38.9();
                v7 = new Object[1];
                v7[0] = var13_8;
                v8 = new Object[1];
                v8[0] = var26_16;
                v9 = new Object[3];
                v9[2] = (double)(87.c("B", (Object)this, (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45519)), (long)var2_3) - 87.a("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 87.class, 5379)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45520)) ^ var2_3)));
                v9[1] = 87.c("B", (Object)this, (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45518)), (long)var2_3);
                v9[0] = var22_14;
                v10 = new Object[1];
                v10[0] = var30_18;
                v11 = new Object[1];
                v11[0] = var30_18;
                v12 = new Object[3];
                v12[2] = (double)87.c("B", (Object)this, (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45523)), (long)var2_3);
                v12[1] = var5_4;
                v12[0] = (double)var37_20 - (double)87.c("B", (Object)this, (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45522)), (long)var2_3) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 87.class, 2569));
                v13 = new Object[5];
                v13[4] = 87.c("\u00ff", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45525)), (long)var2_3);
                v13[3] = var9_6;
                v13[2] = (double)87.c("B", (Object)var4_2, (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45524)), (long)var2_3);
                v13[1] = (double)var36_19;
                v13[0] = 87.c("B", (Object)var4_2, (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45521)), (long)var2_3);
                87.c("B", (Object)var4_2, (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45526)), (long)var2_3);
                v14 = new Object[1];
                v14[0] = var20_13;
                v15 = new Object[1];
                v15[0] = var26_16;
                var38_21 = (double)(87.c("B", (Object)this, (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45527)), (long)var2_3) + 87.c("B", (Object)this, (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45528)), (long)var2_3) - 87.a("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 87.class, 5380)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45529)) ^ var2_3)));
                var40_22 = 87.a("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 87.class, 5381)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45530)) ^ var2_3));
                var41_23 = var37_20 - var40_22 / 2;
                v16 = new Object[10];
                v16[9] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 87.class, 2573);
                v16[8] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 87.class, 2572);
                v16[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 87.class, 2571);
                v16[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 87.class, 2570);
                v16[5] = (double)(var41_23 + var40_22);
                v16[4] = var38_21 + (double)var40_22;
                v16[3] = (double)var41_23;
                v16[2] = var38_21;
                v16[1] = 87.c("\u00ff", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45531)), (long)var2_3);
                v16[0] = var7_5;
                87.c("B", (Object)var4_2, (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45532)), (long)var2_3);
                var35_24 = v6;
                v17 = new Object[1];
                v17[0] = var15_9;
                var42_25 = 87.c("B", (Object)87.c("\u00dc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45533)), (long)var2_3), (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45534)), (long)var2_3);
                try {
                    v18 = var42_25;
                    if (var35_24 == null) break block6;
                    if (v18 != null) {
                    }
                    ** GOTO lbl137
                }
                catch (2Q v19) {
                    throw 87.a(v19);
                }
                v18 = var42_25;
            }
            if (v18 == 87.c("\u00ff", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45535)), (long)var2_3)) ** GOTO lbl137
            v20 = var4_2;
            if (var2_3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45536))) ** GOTO lbl138
            var32_26 = var41_23 + 3;
            var33_27 = (int)(var38_21 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 87.class, 2574)));
            var34_28 = new class_1799((class_1935)var42_25);
            try {
                v21 = new Object[6];
                v21[5] = var19_12;
                v21[4] = var18_11;
                v21[3] = (int)var32_26;
                v21[2] = var33_27;
                v21[1] = var34_28;
                v21[0] = var17_10;
                87.c("B", (Object)v20, (Object)v21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45537)), (long)var2_3);
                if (var35_24 != null) break block7;
lbl137:
                // 3 sources

                v20 = var4_2;
lbl138:
                // 2 sources

                v22 = new Object[2];
                v22[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27862);
                v22[0] = var11_7;
                v23 = new Object[3];
                v23[2] = (double)var40_22;
                v23[1] = var5_4;
                v23[0] = (double)var41_23;
                v24 = new Object[5];
                v24[4] = 87.c("\u00ff", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45540)), (long)var2_3);
                v24[3] = var9_6;
                v24[2] = (double)87.c("B", (Object)var4_2, (Object)v23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45539)), (long)var2_3);
                v24[1] = var38_21 + (double)(var40_22 / 2) - 87.c("B", (Object)var4_2, (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45538)), (long)var2_3) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 87.class, 2575));
                v24[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27861);
                87.c("B", (Object)v20, (Object)v24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45541)), (long)var2_3);
            }
            catch (2Q v25) {
                throw 87.a(v25);
            }
        }
    }

    @Override
    public void 2(Object[] objectArray) {
        87 v1;
        long l;
        class_11909 class_119092;
        boolean bl;
        block6: {
            block7: {
                bl = (Boolean)objectArray[2];
                long l2 = (Long)objectArray[0];
                class_119092 = (class_11909)objectArray[1];
                long l3 = l2;
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45542))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45543));
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45544))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45545));
                long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45546))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45547));
                String[] stringArray = 38.9();
                try {
                    try {
                        try {
                            v1 = this;
                            if (stringArray == null) break block6;
                            Object[] objectArray2 = new Object[3];
                            objectArray2[2] = (double)87.c("B", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45549)), (long)l2);
                            objectArray2[1] = (double)87.c("B", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45548)), (long)l2);
                            objectArray2[0] = l4;
                            if (87.c("B", (Object)v1, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45550)), (long)l2) == false) break block7;
                        }
                        catch (2Q q) {
                            throw 87.a(q);
                        }
                        if (87.c("B", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45551)), (long)l2) != false) break block7;
                    }
                    catch (2Q q) {
                        throw 87.a(q);
                    }
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l5;
                    objectArray3[0] = 87.c("\u00dc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45553)), (long)l2);
                    87.c("B", (Object)87.c("\u00ff", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45552)), (long)l2), (Object)87.c("E", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45554)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45555)), (long)l2);
                }
                catch (2Q q) {
                    throw 87.a(q);
                }
            }
            v1 = this;
        }
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = bl;
        objectArray4[1] = class_119092;
        objectArray4[0] = l;
        super.2(objectArray4);
    }

    public static class_437 5(Object[] objectArray) {
        long l = (Long)objectArray[1];
        4h h = (4h)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45556))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45557));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45558))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45559));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45560))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45561));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45562))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45563));
        long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45564))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45565));
        long l8 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45566))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45567));
        long l9 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45568))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45569));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        CallSite callSite = 87.c("B", (Object)h, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45570)), (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = 87.c("B", (Object)h, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45571)), (long)l);
        objectArray4[0] = l7;
        CallSite callSite2 = 87.c("E", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45572)), (long)l);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l5;
        CallSite callSite3 = 87.c("B", (Object)h, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45573)), (long)l);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l8;
        CallSite callSite4 = 87.c("B", (Object)h, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45574)), (long)l);
        4h h2 = h;
        87.c("E", (Object)h2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45575)), (long)l);
        Object[] objectArray7 = new Object[6];
        objectArray7[5] = arg_0 -> h2.2(l6, arg_0);
        objectArray7[4] = l9;
        objectArray7[3] = callSite4;
        objectArray7[2] = callSite3;
        objectArray7[1] = callSite2;
        objectArray7[0] = callSite;
        return 87.c("E", (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45576)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                87.a = dev.krypton.d.a(5567262031939804983L, 1497927067055174364L, MethodHandles.lookup().lookupClass()).a(264185461931509L);
                v0 = var11 = 87.a ^ 111588219347849L;
                var13_1 = (v0 ^ 4632014486089009804L) & -5435677972908084226L;
                var15_2 = (v0 ^ 2312930865488734267L) & -2376078265824314371L;
                87.j = new Object[75];
                87.k = new String[75];
                87.b();
                87.f = new HashMap<K, V>(13);
                var0_3 = Cipher.getInstance("DES/CBC/NoPadding");
                v1 = SecretKeyFactory.getInstance("DES");
                v2 = new byte[8];
                v3 = v2;
                v2[0] = (byte)(var11 >>> 56);
                for (var1_4 = 1; var1_4 < 8; ++var1_4) {
                    v3 = v3;
                    v3[var1_4] = (byte)(var11 << var1_4 * 8 >>> 56);
                }
                var0_3.init(2, (Key)v1.generateSecret(new DESKeySpec(v3)), new IvParameterSpec(new byte[8]));
                var6_5 = new long[10];
                var3_6 = 0;
                var4_7 = "n\u0089\u00b5\u00f3R^\u000f\u00d1\u00c0\u009f\u00b3\n\u00ba_\u00d0\u000b\u001f|\u00efx\u00a7!\u0092\u00b7\u00afF\u008bMO\u0010\u008a\u00de\u0014\u001d\u00b8\u00b2\u00eb><\u00c9\u00bc\u00fd$\u00bf\u00bd\u00c1\u00e5\u00d0\u0005\u00ccj\u001e\u001b1.\u00a2<\u0093_FQ\u00c6\u008e=";
                var5_8 = "n\u0089\u00b5\u00f3R^\u000f\u00d1\u00c0\u009f\u00b3\n\u00ba_\u00d0\u000b\u001f|\u00efx\u00a7!\u0092\u00b7\u00afF\u008bMO\u0010\u008a\u00de\u0014\u001d\u00b8\u00b2\u00eb><\u00c9\u00bc\u00fd$\u00bf\u00bd\u00c1\u00e5\u00d0\u0005\u00ccj\u001e\u001b1.\u00a2<\u0093_FQ\u00c6\u008e=".length();
                var2_9 = 0;
                while (true) {
                    var7_10 = var4_7.substring(var2_9, var2_9 += 8).getBytes("ISO-8859-1");
                    v4 = var6_5;
                    v5 = var3_6++;
                    v6 = ((long)var7_10[0] & 255L) << 56 | ((long)var7_10[1] & 255L) << 48 | ((long)var7_10[2] & 255L) << 40 | ((long)var7_10[3] & 255L) << 32 | ((long)var7_10[4] & 255L) << 24 | ((long)var7_10[5] & 255L) << 16 | ((long)var7_10[6] & 255L) << 8 | (long)var7_10[7] & 255L;
                    v7 = -1;
                    break block8;
                    break;
                }
lbl32:
                // 1 sources

                while (true) {
                    v4[v5] = v8;
                    if (var2_9 < var5_8) ** continue;
                    var4_7 = "u\u00cb\u0006\u001d\u0099\u0088\u001e\u00cf \u0081\"f\u00e6\u0088\u00c1\u00ab";
                    var5_8 = "u\u00cb\u0006\u001d\u0099\u0088\u001e\u00cf \u0081\"f\u00e6\u0088\u00c1\u00ab".length();
                    var2_9 = 0;
                    while (true) {
                        var7_10 = var4_7.substring(var2_9, var2_9 += 8).getBytes("ISO-8859-1");
                        v4 = var6_5;
                        v5 = var3_6++;
                        v6 = ((long)var7_10[0] & 255L) << 56 | ((long)var7_10[1] & 255L) << 48 | ((long)var7_10[2] & 255L) << 40 | ((long)var7_10[3] & 255L) << 32 | ((long)var7_10[4] & 255L) << 24 | ((long)var7_10[5] & 255L) << 16 | ((long)var7_10[6] & 255L) << 8 | (long)var7_10[7] & 255L;
                        v7 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl45:
                // 1 sources

                while (true) {
                    v4[v5] = v8;
                    if (var2_9 < var5_8) ** continue;
                    break block9;
                    break;
                }
            }
            var8_11 = v6;
            var10_12 = var0_3.doFinal(new byte[]{(byte)(var8_11 >>> 56), (byte)(var8_11 >>> 48), (byte)(var8_11 >>> 40), (byte)(var8_11 >>> 32), (byte)(var8_11 >>> 24), (byte)(var8_11 >>> 16), (byte)(var8_11 >>> 8), (byte)var8_11});
            v8 = ((long)var10_12[0] & 255L) << 56 | ((long)var10_12[1] & 255L) << 48 | ((long)var10_12[2] & 255L) << 40 | ((long)var10_12[3] & 255L) << 32 | ((long)var10_12[4] & 255L) << 24 | ((long)var10_12[5] & 255L) << 16 | ((long)var10_12[6] & 255L) << 8 | (long)var10_12[7] & 255L;
            switch (v7) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl58:
                // 1 sources

                ** continue;
            }
        }
        87.d = var6_5;
        87.e = new Integer[10];
        87.0d = new 2l((int)87.a("s", (int)6575, (long)(1042527070699980303L ^ var11)), (int)87.a("s", (int)17422, (long)(15990305119132585L ^ var11)), var13_1, (int)87.a("s", (int)13042, (long)(3412615447069568337L ^ var11)));
        87.2 = new 2l((int)87.a("s", (int)30860, (long)(8221668941198223149L ^ var11)), (int)87.a("s", (int)6709, (long)(2853273772307350938L ^ var11)), (int)87.a("s", (int)6709, (long)(2853273772307350938L ^ var11)), (int)87.a("s", (int)8185, (long)(5107838619544617047L ^ var11)), var15_2);
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45577))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 87.class, 5382));
        if (e[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = d[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])f.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27863)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27864)), new IvParameterSpec(new byte[8])};
                    f.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27865), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 87.class, 5383))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 87.class, 5384))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 87.class, 5385))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 87.class, 5386));
            87.e[n2] = n3;
        }
        return e[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 87.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27866)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27867)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27868)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 55;
            case 1 -> 4;
            case 2 -> 16;
            case 3 -> 49;
            case 4 -> 43;
            case 5 -> 9;
            case 6 -> 41;
            case 7 -> 35;
            case 8 -> 15;
            case 9 -> 53;
            case 10 -> 12;
            case 11 -> 37;
            case 12 -> 24;
            case 13 -> 5;
            case 14 -> 3;
            case 15 -> 26;
            case 16 -> 60;
            case 17 -> 45;
            case 18 -> 22;
            case 19 -> 62;
            case 20 -> 2;
            case 21 -> 21;
            case 22 -> 33;
            case 23 -> 58;
            case 24 -> 6;
            case 25 -> 46;
            case 26 -> 19;
            case 27 -> 40;
            case 28 -> 38;
            case 29 -> 34;
            case 30 -> 10;
            case 31 -> 50;
            case 32 -> 57;
            case 33 -> 54;
            case 34 -> 36;
            case 35 -> 7;
            case 36 -> 20;
            case 37 -> 17;
            case 38 -> 11;
            case 39 -> 8;
            case 40 -> 13;
            case 41 -> 32;
            case 42 -> 25;
            case 43 -> 47;
            case 44 -> 30;
            case 45 -> 28;
            case 46 -> 42;
            case 47 -> 1;
            case 48 -> 56;
            case 49 -> 18;
            case 50 -> 29;
            case 51 -> 31;
            case 52 -> 23;
            case 53 -> 14;
            case 54 -> 0;
            case 55 -> 59;
            case 56 -> 52;
            case 57 -> 44;
            case 58 -> 63;
            case 59 -> 61;
            case 60 -> 48;
            case 61 -> 39;
            case 62 -> 27;
            default -> 51;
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
        87.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27869);
        objectArray[1] = Integer.TYPE;
        87.k[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27870);
        objectArray[2] = Double.TYPE;
        87.k[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27871);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27872);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27873);
        objectArray[5] = Void.TYPE;
        87.k[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27874);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27875);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27876);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27877);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27878);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27879);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27880);
        objectArray[12] = Boolean.TYPE;
        87.k[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27881);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27882);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27883);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27884);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27885);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27886);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27887);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27888);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27889);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27890);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27891);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27892);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27893);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27894);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27895);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27896);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27897);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27898);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27899);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27900);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27901);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27902);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27903);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27904);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27905);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27906);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27907);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27908);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27909);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27910);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27911);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27912);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27913);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27914);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27915);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27916);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27917);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27918);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27919);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27920);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27921);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27922);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27923);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27924);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27925);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27926);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27927);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27928);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27929);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27930);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27931);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27932);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27933);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27934);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27935);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27936);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27937);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27938);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27939);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27940);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27941);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27942);
        Object[] objectArray2 = objectArray;
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27943);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 87.e(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                87.j[n] = clazz = Class.forName(k[n]);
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
        Field field = 87.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 87.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 87.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = 87.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 87.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 87.c(clazz3, string2, clazz2)) != null) {
                    87.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 87.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        87.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27944))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 87.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45578), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27945)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 87.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 87.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 87.e(l, l2);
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
                clazz3 = 87.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 87.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 87.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        87.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27946))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 87.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45579), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 87.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        87.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27947))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 87.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 87.class, 45580), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27948)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27949));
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
            if (c == '\u00dc' || c == '\u00c2' || c == ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 87.class, 5387)) || c == '\u00f6') {
                field = 87.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dc' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findSetter(clazz, string2, clazz2) : (c == ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 87.class, 5388)) ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 87.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'B' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'E' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27950)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27951)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27952)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 87.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27953)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27954)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 87.class, 27955)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(87.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(87.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

