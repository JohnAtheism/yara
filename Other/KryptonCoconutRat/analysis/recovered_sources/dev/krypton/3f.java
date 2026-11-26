/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.4d;
import dev.krypton.6n;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 3f {
    static final String 8;
    static final float 2 = 10.0f;
    static final float 7 = 26.0f;
    static final float 3 = 18.0f;
    static final float 4 = 5.0f;
    static final float 1 = 12.0f;
    static final float 0 = 8.0f;
    static final float 5 = 42.0f;
    static final float 9 = 4.0f;
    static final 2l 5T;
    static final 2l 6;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String tOiMCigPmM = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 3f() {
    }

    static void 5(Object[] objectArray) {
        block5: {
            String string;
            long l;
            2l l2;
            float f;
            long l3;
            float f2;
            float f3;
            block4: {
                f3 = ((Float)objectArray[4]).floatValue();
                f2 = ((Float)objectArray[3]).floatValue();
                l3 = (Long)objectArray[1];
                f = ((Float)objectArray[2]).floatValue();
                String string2 = (String)objectArray[0];
                l2 = (2l)objectArray[5];
                long l4 = l3 = a ^ l3;
                long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15719))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15720));
                l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15721))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15722));
                0Z[] zArray = 7G.1();
                try {
                    try {
                        string = string2;
                        if (zArray != null) break block4;
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l5;
                        objectArray2[0] = string;
                        if (3f.a("\u00dc", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15723)), (long)l3) == false) break block5;
                    }
                    catch (2Q q) {
                        throw 3f.a(q);
                    }
                    string = string2;
                }
                catch (2Q q) {
                    throw 3f.a(q);
                }
            }
            Object[] objectArray3 = new Object[6];
            objectArray3[5] = l;
            objectArray3[4] = l2;
            objectArray3[3] = (double)f3;
            objectArray3[2] = (double)(f2 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 188)));
            objectArray3[1] = (double)f;
            objectArray3[0] = string;
            3f.a("\u00dc", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15724)), (long)l3);
        }
    }

    static float 6(Object[] objectArray) {
        float f = ((Float)objectArray[2]).floatValue();
        float f2 = ((Float)objectArray[3]).floatValue();
        long l = (Long)objectArray[1];
        6n n = (6n)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15725))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15726));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15727))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15728));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[6];
        objectArray3[5] = (int)3f.a("r", (Object)n, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15729)), (long)l);
        objectArray3[4] = (double)((int)(f2 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 191)) - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 192))));
        objectArray3[3] = (double)((int)(f + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 190))));
        objectArray3[2] = (double)((int)(f2 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 189))));
        objectArray3[1] = (double)((int)f);
        objectArray3[0] = l3;
        3f.a("\u00dc", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15730)), (long)l);
        return f + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 193)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 194));
    }

    static float 0(Object[] objectArray) {
        long l = (Long)objectArray[3];
        float f = ((Float)objectArray[2]).floatValue();
        6n n = (6n)objectArray[0];
        float f2 = ((Float)objectArray[1]).floatValue();
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15731))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15732));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15733))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15734));
        float f3 = f2 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 195));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[6];
        objectArray3[5] = (int)3f.a("r", (Object)n, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15735)), (long)l);
        objectArray3[4] = (double)((int)(f + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 198)) - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 199))));
        objectArray3[3] = (double)((int)(f3 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 197))));
        objectArray3[2] = (double)((int)(f + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 196))));
        objectArray3[1] = (double)((int)f3);
        objectArray3[0] = l3;
        3f.a("\u00dc", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15736)), (long)l);
        return f3 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 200)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 201));
    }

    static void 8(Object[] objectArray) {
        block4: {
            reference var47_31;
            CallSite callSite;
            long l;
            long l2;
            long l3;
            long l4;
            long l5;
            String string;
            6n n;
            block5: {
                float f;
                n = (6n)objectArray[0];
                String string2 = (String)objectArray[1];
                float f2 = ((Float)objectArray[3]).floatValue();
                String string3 = (String)objectArray[5];
                string = (String)objectArray[2];
                l5 = (Long)objectArray[6];
                4d d2 = (4d)objectArray[4];
                long l6 = l5 = a ^ l5;
                long l7 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15737))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15738));
                l4 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15739))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15740));
                long l8 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15741))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15742));
                long l9 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15743))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15744));
                long l10 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15745))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15746));
                long l11 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15747))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15748));
                long l12 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15749))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15750));
                l3 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15751))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15752));
                long l13 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15753))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15754));
                long l14 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15755))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15756));
                long l15 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15757))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15758));
                l2 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15759))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15760));
                l = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15761))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15762));
                long l16 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15763))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15764));
                long l17 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15765))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15766));
                0Z[] zArray = 7G.1();
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l15;
                objectArray2[0] = string2;
                CallSite callSite2 = 3f.a("\u00dc", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15767)), (long)l5);
                try {
                    f = callSite2 != false ? ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 202)) : ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 203));
                }
                catch (2Q q) {
                    throw 3f.a(q);
                }
                float f3 = f;
                float f4 = ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 204)) + f3;
                float f5 = f4 + f2;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l12;
                objectArray3[0] = Float.valueOf(f5);
                Object[] objectArray4 = new Object[4];
                objectArray4[3] = l13;
                objectArray4[2] = Float.valueOf(f5);
                objectArray4[1] = Float.valueOf((float)3f.a("r", (Object)n, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15768)), (long)l5));
                objectArray4[0] = d2;
                CallSite callSite3 = 3f.a("r", (Object)n, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15769)), (long)l5);
                Object[] objectArray5 = new Object[4];
                objectArray5[3] = l16;
                objectArray5[2] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 206));
                objectArray5[1] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 205));
                objectArray5[0] = d2;
                CallSite callSite4 = 3f.a("r", (Object)n, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15770)), (long)l5);
                Object[] objectArray6 = new Object[6];
                objectArray6[5] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 207));
                objectArray6[4] = Float.valueOf(f5);
                objectArray6[3] = Float.valueOf((float)callSite4);
                objectArray6[2] = Float.valueOf((float)callSite3);
                objectArray6[1] = string3;
                objectArray6[0] = l8;
                3f.a("r", (Object)n, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15771)), (long)l5);
                Object[] objectArray7 = new Object[10];
                objectArray7[9] = null;
                objectArray7[8] = null;
                objectArray7[7] = string;
                objectArray7[6] = Float.valueOf(f4);
                objectArray7[5] = Float.valueOf(f5);
                objectArray7[4] = Float.valueOf((float)callSite4);
                objectArray7[3] = l7;
                objectArray7[2] = Float.valueOf((float)callSite3);
                objectArray7[1] = d2;
                objectArray7[0] = string3;
                3f.a("r", (Object)n, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15772)), (long)l5);
                Object[] objectArray8 = new Object[1];
                objectArray8[0] = l9;
                Object[] objectArray9 = new Object[7];
                objectArray9[6] = 3f.a("r", (Object)n, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15773)), (long)l5);
                objectArray9[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3f.class, 1612);
                objectArray9[4] = (double)(callSite4 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 208)));
                objectArray9[3] = (double)(callSite3 + f5);
                objectArray9[2] = (double)callSite4;
                objectArray9[1] = (double)callSite3;
                objectArray9[0] = l11;
                3f.a("\u00dc", (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15774)), (long)l5);
                callSite = callSite3 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 209));
                var47_31 = callSite4 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 210));
                try {
                    if (zArray != null) break block4;
                    if (callSite2 == false) break block5;
                }
                catch (2Q q) {
                    throw 3f.a(q);
                }
                Object[] objectArray10 = new Object[1];
                objectArray10[0] = l17;
                Object[] objectArray11 = new Object[6];
                objectArray11[5] = 3f.a("r", (Object)n, (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15775)), (long)l5);
                objectArray11[4] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 212));
                objectArray11[3] = Float.valueOf((float)(var47_31 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 211))));
                objectArray11[2] = Float.valueOf((float)callSite);
                objectArray11[1] = l10;
                objectArray11[0] = string2;
                3f.a("\u00dc", (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15776)), (long)l5);
                Object[] objectArray12 = new Object[4];
                objectArray12[3] = Float.valueOf((float)callSite4);
                objectArray12[2] = Float.valueOf((float)(callSite += ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 213))));
                objectArray12[1] = l14;
                objectArray12[0] = n;
                callSite = 3f.a("\u00dc", (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15777)), (long)l5);
            }
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = l2;
            Object[] objectArray14 = new Object[1];
            objectArray14[0] = l2;
            Object[] objectArray15 = new Object[1];
            objectArray15[0] = l3;
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l4;
            Object[] objectArray17 = new Object[6];
            objectArray17[5] = false;
            objectArray17[4] = 3f.a("r", (Object)n, (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15781)), (long)l5);
            objectArray17[3] = l;
            objectArray17[2] = (double)((int)((double)var47_31 - 3f.a("r", (Object)3f.a("\u00dc", (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15779)), (long)l5), (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15780)), (long)l5) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3f.class, 1613))));
            objectArray17[1] = (double)((int)callSite);
            objectArray17[0] = string;
            3f.a("r", (Object)3f.a("\u00dc", (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15778)), (long)l5), (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15782)), (long)l5);
        }
    }

    static float 9(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        return f * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 214)) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3f.class, 215));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = d.a(-3687607609834271823L, -1530476985069924654L, MethodHandles.lookup().lookupClass()).a(191971125778848L);
        long l = a ^ 0x5571E27021C1L;
        long l2 = (l ^ 0x20001471611E15BL) & 0xB5F9FFDFEE15FF7FL;
        b = new Object[49];
        c = new String[49];
        3f.a();
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        byte[] byArray3 = cipher.doFinal("\u008a*\u00f9\u0002u$qE%\u008b\u00d3\u00f6G\u0002\u00db\u00f0".getBytes("ISO-8859-1"));
        8 = 3f.a(byArray3).intern();
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray5 = byArray5;
            byArray5[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[3];
        int n = 0;
        String string = "\u00b7[\u0099\u00d2\u0016\u008a\u00ff\rT\u00eb\u00feV\u00c1\u0081\u0012\u00db\u00c1\u0011~\u00ad\u0092\u00bbs\n";
        int n2 = "\u00b7[\u0099\u00d2\u0016\u008a\u00ff\rT\u00eb\u00feV\u00c1\u0081\u0012\u00db\u00c1\u0011~\u00ad\u0092\u00bbs\n".length();
        int n3 = 0;
        do {
            byte[] byArray6 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l3 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
            lArray[n4] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n3 < n2);
        5T = new 2l(0, 0, 0, 0, l2);
        6 = new 2l((int)lArray[1], (int)lArray[2], (int)lArray[2], (int)lArray[0], l2);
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3f.class, 1798)) & byArray[i];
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

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 21;
            case 1 -> 9;
            case 2 -> 55;
            case 3 -> 25;
            case 4 -> 52;
            case 5 -> 62;
            case 6 -> 45;
            case 7 -> 19;
            case 8 -> 42;
            case 9 -> 1;
            case 10 -> 61;
            case 11 -> 41;
            case 12 -> 27;
            case 13 -> 29;
            case 14 -> 4;
            case 15 -> 22;
            case 16 -> 11;
            case 17 -> 48;
            case 18 -> 50;
            case 19 -> 33;
            case 20 -> 6;
            case 21 -> 0;
            case 22 -> 26;
            case 23 -> 60;
            case 24 -> 39;
            case 25 -> 13;
            case 26 -> 2;
            case 27 -> 10;
            case 28 -> 35;
            case 29 -> 12;
            case 30 -> 24;
            case 31 -> 43;
            case 32 -> 30;
            case 33 -> 16;
            case 34 -> 63;
            case 35 -> 37;
            case 36 -> 5;
            case 37 -> 36;
            case 38 -> 17;
            case 39 -> 59;
            case 40 -> 3;
            case 41 -> 23;
            case 42 -> 38;
            case 43 -> 32;
            case 44 -> 47;
            case 45 -> 58;
            case 46 -> 31;
            case 47 -> 15;
            case 48 -> 18;
            case 49 -> 20;
            case 50 -> 34;
            case 51 -> 57;
            case 52 -> 51;
            case 53 -> 53;
            case 54 -> 56;
            case 55 -> 40;
            case 56 -> 7;
            case 57 -> 14;
            case 58 -> 44;
            case 59 -> 46;
            case 60 -> 49;
            case 61 -> 28;
            case 62 -> 8;
            default -> 54;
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
        3f.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8812);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8813);
        objectArray[2] = Integer.TYPE;
        3f.c[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8814);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8815);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8816);
        objectArray[5] = Void.TYPE;
        3f.c[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8817);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8818);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8819);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8820);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8821);
        objectArray[10] = Double.TYPE;
        3f.c[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8822);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8823);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8824);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8825);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8826);
        objectArray[15] = Float.TYPE;
        3f.c[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8827);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8828);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8829);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8830);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8831);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8832);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8833);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8834);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8835);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8836);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8837);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8838);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8839);
        objectArray[28] = Boolean.TYPE;
        3f.c[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8840);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8841);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8842);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8843);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8844);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8845);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8846);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8847);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8848);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8849);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8850);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8851);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8852);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8853);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8854);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8855);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8856);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8857);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8858);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8859);
        Object[] objectArray2 = objectArray;
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8860);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 3f.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                3f.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 3f.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 3f.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 3f.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 3f.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 3f.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 3f.a(clazz3, string2, clazz2)) != null) {
                    3f.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 3f.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        3f.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8861))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 3f.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15783), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8862)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 3f.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 3f.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 3f.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = 3f.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 3f.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 3f.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        3f.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8863))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 3f.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15784), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 3f.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        3f.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8864))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 3f.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3f.class, 15785), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8865)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8866));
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
            if (c == '\u00e0' || c == 'd' || c == '\u00ee' || c == 'V') {
                field = 3f.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e0' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 3f.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'r' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00dc' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8867)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8868)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8869)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 3f.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8870)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8871)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3f.class, 8872)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(3f.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

