/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0L;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.37;
import dev.krypton.38;
import dev.krypton.3h;
import dev.krypton.4T;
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

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 8V
extends 0L {
    private final 4T 9;
    private static final 2l 0d;
    private static final int 1;
    private static final int 7;
    private final 2l 8;
    private static final long a;
    private static final long[] d;
    private static final Integer[] e;
    private static final Map f;
    private static final Object[] j;
    private static final String[] k;
    private static transient /* synthetic */ String tQWYhTgAhG = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 8V(long l, 5M m, 4q q, int n) {
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46400))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46401));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46402))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46403));
        int n2 = (int)(l4 >>> 48);
        int n3 = (int)(l4 << 16 >>> 48);
        int n4 = (int)(l4 << 32 >>> 32);
        super(m, q, l3, n);
        this.8 = new 2l((short)n2, (char)n3, n4);
        this.9 = (4T)q;
    }

    @Override
    protected void 7(Object[] objectArray) {
        3h h = (3h)objectArray[0];
        long l = (Long)objectArray[3];
        long l2 = l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46404))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46405));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46406))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46407));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46408))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46409));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46410))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46411));
        long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46412))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46413));
        long l8 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46414))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46415));
        long l9 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46416))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46417));
        long l10 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46418))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46419));
        long l11 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46420))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46421));
        long l12 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46422))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46423));
        long l13 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46424))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46425));
        long l14 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46426))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46427));
        long l15 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46428))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46429));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l14;
        reference var31_17 = 8V.c("\u00ca", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46430)), (long)l) + 8V.c("\u00ca", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46431)), (long)l) + 8V.c("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46432)), (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l15;
        reference var32_18 = var31_17 + 8V.c("\u00ca", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46433)), (long)l) / 2;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l5;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l12;
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = (double)(8V.c("\u00ca", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46435)), (long)l) - 8V.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8V.class, 5456)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46436)) ^ l)));
        objectArray7[1] = 8V.c("\u00ca", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46434)), (long)l);
        objectArray7[0] = l9;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l6;
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l15;
        Object[] objectArray10 = new Object[3];
        objectArray10[2] = (double)8V.c("\u00ca", (Object)this, (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46440)), (long)l);
        objectArray10[1] = l3;
        objectArray10[0] = (double)var31_17;
        Object[] objectArray11 = new Object[5];
        objectArray11[4] = 8V.c("\u00ba", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46442)), (long)l);
        objectArray11[3] = l4;
        objectArray11[2] = (double)8V.c("\u00ca", (Object)h, (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46441)), (long)l);
        objectArray11[1] = (double)(8V.c("\u00ca", (Object)this, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46438)), (long)l) + 8V.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8V.class, 5457)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46439)) ^ l)));
        objectArray11[0] = 8V.c("\u00ca", (Object)h, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46437)), (long)l);
        8V.c("\u00ca", (Object)h, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46443)), (long)l);
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l10;
        CallSite callSite = 8V.c("\u00ca", (Object)8V.c("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46444)), (long)l), (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46445)), (long)l);
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l6;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l12;
        reference var34_20 = 8V.c("\u00ca", (Object)this, (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46446)), (long)l) + 8V.c("\u00ca", (Object)this, (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46447)), (long)l) - 8V.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8V.class, 5458)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46448)) ^ l)) - 8V.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8V.class, 5459)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46449)) ^ l));
        reference var35_21 = var32_18 - 8V.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8V.class, 5460)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46450)) ^ l));
        Object[] objectArray15 = new Object[7];
        objectArray15[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8V.class, 2625);
        objectArray15[5] = (double)(var35_21 + 8V.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8V.class, 5462)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46453)) ^ l)));
        objectArray15[4] = l13;
        objectArray15[3] = (double)(var34_20 + 8V.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8V.class, 5461)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46452)) ^ l)));
        objectArray15[2] = (double)var35_21;
        objectArray15[1] = (double)var34_20;
        objectArray15[0] = 8V.c("\u00ba", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46451)), (long)l);
        8V.c("\u00ca", (Object)h, (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46454)), (long)l);
        Object[] objectArray16 = new Object[2];
        objectArray16[1] = l7;
        objectArray16[0] = callSite;
        Object[] objectArray17 = new Object[2];
        objectArray17[1] = (int)8V.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8V.class, 5463)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46457)) ^ l));
        objectArray17[0] = l8;
        Object[] objectArray18 = new Object[7];
        objectArray18[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8V.class, 2626);
        objectArray18[5] = (double)(var35_21 + 8V.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8V.class, 5465)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46460)) ^ l)) - 2);
        objectArray18[4] = l13;
        objectArray18[3] = (double)(var34_20 + 8V.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8V.class, 5464)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46459)) ^ l)) - 2);
        objectArray18[2] = (double)(var35_21 + 2);
        objectArray18[1] = (double)(var34_20 + 2);
        objectArray18[0] = 8V.c("\u00ca", (Object)8V.c("\u00ca", (Object)8V.c("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46455)), (long)l), (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46456)), (long)l), (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46458)), (long)l);
        8V.c("\u00ca", (Object)h, (Object)objectArray18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46461)), (long)l);
    }

    @Override
    public void 2(Object[] objectArray) {
        8V v;
        long l;
        boolean bl;
        class_11909 class_119092;
        block7: {
            block8: {
                class_119092 = (class_11909)objectArray[1];
                long l2 = (Long)objectArray[0];
                bl = (Boolean)objectArray[2];
                long l3 = l2;
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46462))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46463));
                long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46464))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46465));
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46466))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46467));
                String[] stringArray = 38.9();
                try {
                    try {
                        try {
                            v = this;
                            if (stringArray == null) break block7;
                            Object[] objectArray2 = new Object[3];
                            objectArray2[2] = (double)8V.c("\u00ca", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46469)), (long)l2);
                            objectArray2[1] = (double)8V.c("\u00ca", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46468)), (long)l2);
                            objectArray2[0] = l4;
                            if (8V.c("\u00ca", (Object)v, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46470)), (long)l2) == false) break block8;
                        }
                        catch (2Q q) {
                            throw 8V.a(q);
                        }
                        if (8V.c("\u00ca", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46471)), (long)l2) == false) {
                        }
                        break block8;
                    }
                    catch (2Q q) {
                        throw 8V.a(q);
                    }
                    8V.c("\u00ca", (Object)8V.c("\u00ba", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46472)), (long)l2), (Object)new 37(l5, (4T)((Object)8V.c("a", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46473)), (long)l2))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46474)), (long)l2);
                }
                catch (2Q q) {
                    throw 8V.a(q);
                }
            }
            v = this;
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = bl;
        objectArray3[1] = class_119092;
        objectArray3[0] = l;
        super.2(objectArray3);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                8V.a = dev.krypton.d.a(-5400584548912797162L, 727460264638269197L, MethodHandles.lookup().lookupClass()).a(191635340439809L);
                var11 = 8V.a ^ 57298230976667L;
                var13_1 = (var11 ^ 147620475200803239L) & 1004647894518331775L;
                8V.j = new Object[53];
                8V.k = new String[53];
                8V.b();
                8V.f = new HashMap<K, V>(13);
                var0_2 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var11 >>> 56);
                for (var1_3 = 1; var1_3 < 8; ++var1_3) {
                    v2 = v2;
                    v2[var1_3] = (byte)(var11 << var1_3 * 8 >>> 56);
                }
                var0_2.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var6_4 = new long[12];
                var3_5 = 0;
                var4_6 = "Z\u001fbo\u00ce\u00bc\u009e9\u00c7/;\n\u00a1\u001f\u00e7)\u009c\u0019\u00d0e[Qs\u00f8IJ\r\u009a\u00dbZJ\u00da\r\u00f6\u00a0f\u0001\u00dd\u00a8!z\u00feU\u008b\u009b\u0085\u00b3\u00fe\"K\n\u0006\u0015\u00a2\u007f\u0090k%U\"x<\u009e\u00e7\u00c9\u0001\u0004[\u00f3\u0005'@\u0092`\u00bc{2A~\u00bf";
                var5_7 = "Z\u001fbo\u00ce\u00bc\u009e9\u00c7/;\n\u00a1\u001f\u00e7)\u009c\u0019\u00d0e[Qs\u00f8IJ\r\u009a\u00dbZJ\u00da\r\u00f6\u00a0f\u0001\u00dd\u00a8!z\u00feU\u008b\u009b\u0085\u00b3\u00fe\"K\n\u0006\u0015\u00a2\u007f\u0090k%U\"x<\u009e\u00e7\u00c9\u0001\u0004[\u00f3\u0005'@\u0092`\u00bc{2A~\u00bf".length();
                var2_8 = 0;
                while (true) {
                    var7_9 = var4_6.substring(var2_8, var2_8 += 8).getBytes("ISO-8859-1");
                    v3 = var6_4;
                    v4 = var3_5++;
                    v5 = ((long)var7_9[0] & 255L) << 56 | ((long)var7_9[1] & 255L) << 48 | ((long)var7_9[2] & 255L) << 40 | ((long)var7_9[3] & 255L) << 32 | ((long)var7_9[4] & 255L) << 24 | ((long)var7_9[5] & 255L) << 16 | ((long)var7_9[6] & 255L) << 8 | (long)var7_9[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl31:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_8 < var5_7) ** continue;
                    var4_6 = "9hSoCM\u00e6z\u00ad\u00e4\u00bd\u008b4\u000f\u0010>";
                    var5_7 = "9hSoCM\u00e6z\u00ad\u00e4\u00bd\u008b4\u000f\u0010>".length();
                    var2_8 = 0;
                    while (true) {
                        var7_9 = var4_6.substring(var2_8, var2_8 += 8).getBytes("ISO-8859-1");
                        v3 = var6_4;
                        v4 = var3_5++;
                        v5 = ((long)var7_9[0] & 255L) << 56 | ((long)var7_9[1] & 255L) << 48 | ((long)var7_9[2] & 255L) << 40 | ((long)var7_9[3] & 255L) << 32 | ((long)var7_9[4] & 255L) << 24 | ((long)var7_9[5] & 255L) << 16 | ((long)var7_9[6] & 255L) << 8 | (long)var7_9[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl44:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_8 < var5_7) ** continue;
                    break block9;
                    break;
                }
            }
            var8_10 = v5;
            var10_11 = var0_2.doFinal(new byte[]{(byte)(var8_10 >>> 56), (byte)(var8_10 >>> 48), (byte)(var8_10 >>> 40), (byte)(var8_10 >>> 32), (byte)(var8_10 >>> 24), (byte)(var8_10 >>> 16), (byte)(var8_10 >>> 8), (byte)var8_10});
            v7 = ((long)var10_11[0] & 255L) << 56 | ((long)var10_11[1] & 255L) << 48 | ((long)var10_11[2] & 255L) << 40 | ((long)var10_11[3] & 255L) << 32 | ((long)var10_11[4] & 255L) << 24 | ((long)var10_11[5] & 255L) << 16 | ((long)var10_11[6] & 255L) << 8 | (long)var10_11[7] & 255L;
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
        8V.d = var6_4;
        8V.e = new Integer[12];
        8V.1 = (int)8V.a("r", (int)18337, (long)(var11 ^ 4767039214542349490L));
        8V.7 = (int)8V.a("r", (int)13765, (long)(var11 ^ 3513659043179632346L));
        8V.0d = new 2l((int)8V.a("r", (int)8662, (long)(3967983451802862283L ^ var11)), (int)8V.a("r", (int)2931, (long)(6809410812650236013L ^ var11)), (int)8V.a("r", (int)3987, (long)(6739748733818580101L ^ var11)), (int)8V.a("r", (int)13536, (long)(7819774996555831285L ^ var11)), var13_1);
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46475))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8V.class, 5466));
        if (e[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = d[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])f.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28417)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28418)), new IvParameterSpec(new byte[8])};
                    f.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28419), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8V.class, 5467))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8V.class, 5468))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8V.class, 5469))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8V.class, 5470));
            8V.e[n2] = n3;
        }
        return e[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 8V.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28420)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28421)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28422)) + methodType.toString(), exception);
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
            case 0 -> 1;
            case 1 -> 5;
            case 2 -> 6;
            case 3 -> 18;
            case 4 -> 56;
            case 5 -> 46;
            case 6 -> 25;
            case 7 -> 55;
            case 8 -> 33;
            case 9 -> 16;
            case 10 -> 37;
            case 11 -> 22;
            case 12 -> 4;
            case 13 -> 3;
            case 14 -> 39;
            case 15 -> 48;
            case 16 -> 52;
            case 17 -> 30;
            case 18 -> 51;
            case 19 -> 43;
            case 20 -> 42;
            case 21 -> 59;
            case 22 -> 49;
            case 23 -> 9;
            case 24 -> 31;
            case 25 -> 34;
            case 26 -> 28;
            case 27 -> 0;
            case 28 -> 10;
            case 29 -> 27;
            case 30 -> 26;
            case 31 -> 41;
            case 32 -> 47;
            case 33 -> 40;
            case 34 -> 12;
            case 35 -> 61;
            case 36 -> 35;
            case 37 -> 53;
            case 38 -> 32;
            case 39 -> 57;
            case 40 -> 23;
            case 41 -> 24;
            case 42 -> 8;
            case 43 -> 62;
            case 44 -> 13;
            case 45 -> 7;
            case 46 -> 29;
            case 47 -> 17;
            case 48 -> 20;
            case 49 -> 2;
            case 50 -> 21;
            case 51 -> 63;
            case 52 -> 15;
            case 53 -> 60;
            case 54 -> 45;
            case 55 -> 44;
            case 56 -> 11;
            case 57 -> 38;
            case 58 -> 54;
            case 59 -> 19;
            case 60 -> 36;
            case 61 -> 58;
            case 62 -> 14;
            default -> 50;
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
        8V.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28423);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28424);
        objectArray[2] = Integer.TYPE;
        8V.k[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28425);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28426);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28427);
        objectArray[5] = Void.TYPE;
        8V.k[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28428);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28429);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28430);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28431);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28432);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28433);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28434);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28435);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28436);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28437);
        objectArray[15] = Double.TYPE;
        8V.k[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28438);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28439);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28440);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28441);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28442);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28443);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28444);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28445);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28446);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28447);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28448);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28449);
        objectArray[27] = Boolean.TYPE;
        8V.k[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28450);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28451);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28452);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28453);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28454);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28455);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28456);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28457);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28458);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28459);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28460);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28461);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28462);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28463);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28464);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28465);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28466);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28467);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28468);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28469);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28470);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28471);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28472);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28473);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28474);
        Object[] objectArray2 = objectArray;
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28475);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 8V.e(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                8V.j[n] = clazz = Class.forName(k[n]);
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
        Field field = 8V.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 8V.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 8V.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = 8V.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 8V.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 8V.c(clazz3, string2, clazz2)) != null) {
                    8V.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 8V.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        8V.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28476))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 8V.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46476), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28477)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 8V.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 8V.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 8V.e(l, l2);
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
                clazz3 = 8V.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 8V.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 8V.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        8V.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28478))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 8V.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46477), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 8V.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        8V.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28479))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 8V.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8V.class, 46478), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28480)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28481));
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
            if (c == 'a' || c == 'w' || c == '\u00ba' || c == 't') {
                field = 8V.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'a' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'w' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ba' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 8V.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ca' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'i' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28482)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28483)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28484)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 8V.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28485)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28486)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8V.class, 28487)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(8V.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(8V.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

