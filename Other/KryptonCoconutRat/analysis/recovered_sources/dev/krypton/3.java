/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.7H;
import dev.krypton.9s;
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
public class 3 {
    public static final 2l 6;
    public static final 2l 8;
    public static final 2l 4;
    public static int 1;
    public static float 2;
    private static 9s 7;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;
    private static transient /* synthetic */ String mZjroEKMFZ = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 3() {
    }

    public static void 6(Object[] objectArray) {
        double d2 = (Double)objectArray[0];
        double d3 = (Double)objectArray[4];
        double d4 = (Double)objectArray[3];
        long l = (Long)objectArray[1];
        double d5 = (Double)objectArray[5];
        double d6 = (Double)objectArray[2];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7302))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7303));
        Object[] objectArray2 = new Object[14];
        objectArray2[13] = true;
        objectArray2[12] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 382);
        objectArray2[11] = 3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7306)), (long)l);
        objectArray2[10] = 3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7305)), (long)l);
        objectArray2[9] = 3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7304)), (long)l);
        objectArray2[8] = d5;
        objectArray2[7] = d5;
        objectArray2[6] = l2;
        objectArray2[5] = d5;
        objectArray2[4] = d5;
        objectArray2[3] = d3;
        objectArray2[2] = d4;
        objectArray2[1] = d6;
        objectArray2[0] = d2;
        3.c("\u00d3", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7307)), (long)l);
    }

    public static void 7(Object[] objectArray) {
        double d2 = (Double)objectArray[1];
        long l = (Long)objectArray[4];
        double d3 = (Double)objectArray[3];
        double d4 = (Double)objectArray[2];
        2l l2 = (2l)objectArray[6];
        double d5 = (Double)objectArray[5];
        double d6 = (Double)objectArray[0];
        long l3 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7308))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7309));
        Object[] objectArray2 = new Object[14];
        objectArray2[13] = true;
        objectArray2[12] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 383);
        objectArray2[11] = 3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7311)), (long)l);
        objectArray2[10] = 3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7310)), (long)l);
        objectArray2[9] = l2;
        objectArray2[8] = d5;
        objectArray2[7] = d5;
        objectArray2[6] = l3;
        objectArray2[5] = d5;
        objectArray2[4] = d5;
        objectArray2[3] = d3;
        objectArray2[2] = d4;
        objectArray2[1] = d2;
        objectArray2[0] = d6;
        3.c("\u00d3", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7312)), (long)l);
    }

    public static void 8(Object[] objectArray) {
        2l l = (2l)objectArray[9];
        double d2 = (Double)objectArray[12];
        long l2 = (Long)objectArray[6];
        double d3 = (Double)objectArray[3];
        2l l3 = (2l)objectArray[10];
        double d4 = (Double)objectArray[1];
        double d5 = (Double)objectArray[5];
        double d6 = (Double)objectArray[2];
        2l l4 = (2l)objectArray[11];
        double d7 = (Double)objectArray[8];
        double d8 = (Double)objectArray[0];
        boolean bl = (Boolean)objectArray[13];
        double d9 = (Double)objectArray[4];
        double d10 = (Double)objectArray[7];
        long l5 = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7313))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7314));
        Object[] objectArray2 = new Object[16];
        objectArray2[15] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 384);
        objectArray2[14] = false;
        objectArray2[13] = bl;
        objectArray2[12] = d2;
        objectArray2[11] = l4;
        objectArray2[10] = l3;
        objectArray2[9] = l;
        objectArray2[8] = l5;
        objectArray2[7] = d7;
        objectArray2[6] = d10;
        objectArray2[5] = d5;
        objectArray2[4] = d9;
        objectArray2[3] = d3;
        objectArray2[2] = d6;
        objectArray2[1] = d4;
        objectArray2[0] = d8;
        3.c("\u00d3", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7315)), (long)l2);
    }

    public static void 2(Object[] objectArray) {
        2l l = (2l)objectArray[10];
        2l l2 = (2l)objectArray[9];
        double d2 = (Double)objectArray[0];
        double d3 = (Double)objectArray[6];
        2l l3 = (2l)objectArray[11];
        double d4 = (Double)objectArray[12];
        double d5 = (Double)objectArray[3];
        double d6 = (Double)objectArray[1];
        double d7 = (Double)objectArray[2];
        long l4 = (Long)objectArray[5];
        double d8 = (Double)objectArray[4];
        double d9 = (Double)objectArray[7];
        double d10 = (Double)objectArray[8];
        long l5 = ((l4 = a ^ l4) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7316))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7317));
        Object[] objectArray2 = new Object[16];
        objectArray2[15] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 385);
        objectArray2[14] = true;
        objectArray2[13] = true;
        objectArray2[12] = d4;
        objectArray2[11] = l3;
        objectArray2[10] = l;
        objectArray2[9] = l2;
        objectArray2[8] = l5;
        objectArray2[7] = d10;
        objectArray2[6] = d9;
        objectArray2[5] = d3;
        objectArray2[4] = d8;
        objectArray2[3] = d5;
        objectArray2[2] = d7;
        objectArray2[1] = d6;
        objectArray2[0] = d2;
        3.c("\u00d3", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7318)), (long)l4);
    }

    public static void 9(Object[] objectArray) {
        double d2 = (Double)objectArray[1];
        2l l = (2l)objectArray[6];
        long l2 = (Long)objectArray[2];
        double d3 = (Double)objectArray[4];
        double d4 = (Double)objectArray[0];
        double d5 = (Double)objectArray[7];
        double d6 = (Double)objectArray[5];
        double d7 = (Double)objectArray[3];
        long l3 = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7319))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7320));
        Object[] objectArray2 = new Object[16];
        objectArray2[15] = d5;
        objectArray2[14] = true;
        objectArray2[13] = true;
        objectArray2[12] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 386);
        objectArray2[11] = 3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7322)), (long)l2);
        objectArray2[10] = 3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7321)), (long)l2);
        objectArray2[9] = l;
        objectArray2[8] = l3;
        objectArray2[7] = d6;
        objectArray2[6] = d6;
        objectArray2[5] = d6;
        objectArray2[4] = d6;
        objectArray2[3] = d3;
        objectArray2[2] = d7;
        objectArray2[1] = d2;
        objectArray2[0] = d4;
        3.c("\u00d3", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7323)), (long)l2);
    }

    public static void 5(Object[] objectArray) {
        double d2 = (Double)objectArray[6];
        int n = (Integer)objectArray[2];
        double d3 = (Double)objectArray[1];
        double d4 = (Double)objectArray[9];
        int n2 = (Integer)objectArray[4];
        int n3 = (Integer)objectArray[10];
        double d5 = (Double)objectArray[0];
        boolean bl = (Boolean)objectArray[8];
        2l l = (2l)objectArray[7];
        double d6 = (Double)objectArray[3];
        double d7 = (Double)objectArray[5];
        long l2 = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ a;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7324))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7325));
        Object[] objectArray2 = new Object[10];
        objectArray2[9] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 387);
        objectArray2[8] = d4;
        objectArray2[7] = bl;
        objectArray2[6] = l3;
        objectArray2[5] = l;
        objectArray2[4] = d2;
        objectArray2[3] = d7;
        objectArray2[2] = d6;
        objectArray2[1] = d3;
        objectArray2[0] = d5;
        3.c("\u00d3", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7326)), (long)l2);
    }

    public static void 1(Object[] objectArray) {
        double d2 = (Double)objectArray[0];
        double d3 = (Double)objectArray[1];
        boolean bl = (Boolean)objectArray[7];
        long l = (Long)objectArray[6];
        double d4 = (Double)objectArray[4];
        2l l2 = (2l)objectArray[5];
        double d5 = (Double)objectArray[8];
        double d6 = (Double)objectArray[9];
        double d7 = (Double)objectArray[2];
        double d8 = (Double)objectArray[3];
        long l3 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7327))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7328));
        Object[] objectArray2 = new Object[17];
        objectArray2[16] = d5;
        objectArray2[15] = d6;
        objectArray2[14] = true;
        objectArray2[13] = bl;
        objectArray2[12] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 388);
        objectArray2[11] = l3;
        objectArray2[10] = l2;
        objectArray2[9] = l2;
        objectArray2[8] = l2;
        objectArray2[7] = d4;
        objectArray2[6] = d4;
        objectArray2[5] = d4;
        objectArray2[4] = d4;
        objectArray2[3] = d8;
        objectArray2[2] = d7;
        objectArray2[1] = d3;
        objectArray2[0] = d2;
        3.c("\u00d3", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7329)), (long)l);
    }

    public static void 0(Object[] objectArray) {
        double d2 = (Double)objectArray[8];
        double d3 = (Double)objectArray[12];
        double d4 = (Double)objectArray[4];
        double d5 = (Double)objectArray[0];
        long l = (Long)objectArray[2];
        double d6 = (Double)objectArray[3];
        2l l2 = (2l)objectArray[9];
        double d7 = (Double)objectArray[6];
        double d8 = (Double)objectArray[1];
        double d9 = (Double)objectArray[5];
        boolean bl = (Boolean)objectArray[10];
        double d10 = (Double)objectArray[11];
        double d11 = (Double)objectArray[7];
        long l3 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7330))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7331));
        Object[] objectArray2 = new Object[17];
        objectArray2[16] = d10;
        objectArray2[15] = d3;
        objectArray2[14] = true;
        objectArray2[13] = bl;
        objectArray2[12] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 389);
        objectArray2[11] = l3;
        objectArray2[10] = l2;
        objectArray2[9] = l2;
        objectArray2[8] = l2;
        objectArray2[7] = d2;
        objectArray2[6] = d11;
        objectArray2[5] = d7;
        objectArray2[4] = d9;
        objectArray2[3] = d4;
        objectArray2[2] = d6;
        objectArray2[1] = d8;
        objectArray2[0] = d5;
        3.c("\u00d3", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7332)), (long)l);
    }

    private static void 4(Object[] objectArray) {
        double d2 = (Double)objectArray[6];
        boolean bl = (Boolean)objectArray[14];
        double d3 = (Double)objectArray[3];
        long l = (Long)objectArray[8];
        double d4 = (Double)objectArray[4];
        2l l2 = (2l)objectArray[9];
        double d5 = (Double)objectArray[1];
        double d6 = (Double)objectArray[0];
        2l l3 = (2l)objectArray[10];
        boolean bl2 = (Boolean)objectArray[13];
        2l l4 = (2l)objectArray[11];
        double d7 = (Double)objectArray[15];
        double d8 = (Double)objectArray[7];
        double d9 = (Double)objectArray[12];
        double d10 = (Double)objectArray[5];
        double d11 = (Double)objectArray[2];
        long l5 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7333))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7334));
        Object[] objectArray2 = new Object[17];
        objectArray2[16] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 390);
        objectArray2[15] = d7;
        objectArray2[14] = bl;
        objectArray2[13] = bl2;
        objectArray2[12] = d9;
        objectArray2[11] = l5;
        objectArray2[10] = l4;
        objectArray2[9] = l3;
        objectArray2[8] = l2;
        objectArray2[7] = d8;
        objectArray2[6] = d2;
        objectArray2[5] = d10;
        objectArray2[4] = d4;
        objectArray2[3] = d3;
        objectArray2[2] = d11;
        objectArray2[1] = d5;
        objectArray2[0] = d6;
        3.c("\u00d3", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7335)), (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void 3(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        long l8;
        long l9;
        block130: {
            double d2;
            block131: {
                boolean bl;
                double d3;
                block129: {
                    CallSite callSite3;
                    boolean bl2;
                    reference var86_47;
                    float f;
                    float f2;
                    double d4;
                    boolean bl3;
                    long l10;
                    long l11;
                    long l12;
                    long l13;
                    long l14;
                    long l15;
                    double d5;
                    boolean bl4;
                    2l l16;
                    Object object;
                    Object object2;
                    double d6;
                    double d7;
                    double d8;
                    2l l17;
                    double d9;
                    Object object3;
                    2l l18;
                    Object object4;
                    double d10;
                    block127: {
                        long l19;
                        block128: {
                            long l20;
                            block126: {
                                CallSite callSite4;
                                block125: {
                                    boolean bl5;
                                    CallSite callSite5;
                                    long l21;
                                    long l22;
                                    long l23;
                                    block124: {
                                        block123: {
                                            Object object5;
                                            long l24;
                                            long l25;
                                            block122: {
                                                long l26;
                                                block119: {
                                                    double d11;
                                                    double d12;
                                                    double d13;
                                                    block121: {
                                                        block120: {
                                                            long l27;
                                                            block117: {
                                                                block118: {
                                                                    double d14;
                                                                    double d15;
                                                                    block116: {
                                                                        block115: {
                                                                            Object object6;
                                                                            double d16;
                                                                            block114: {
                                                                                float f3;
                                                                                long l28;
                                                                                block113: {
                                                                                    Object object7;
                                                                                    block112: {
                                                                                        double d17;
                                                                                        double d18;
                                                                                        double d19;
                                                                                        block111: {
                                                                                            double d20;
                                                                                            block110: {
                                                                                                double d21;
                                                                                                block108: {
                                                                                                    block109: {
                                                                                                        block106: {
                                                                                                            block107: {
                                                                                                                block105: {
                                                                                                                    block104: {
                                                                                                                        Object object8;
                                                                                                                        block102: {
                                                                                                                            block103: {
                                                                                                                                d10 = (Double)objectArray[2];
                                                                                                                                d3 = (Double)objectArray[16];
                                                                                                                                object4 = (Double)objectArray[4];
                                                                                                                                l18 = (2l)objectArray[10];
                                                                                                                                object3 = (Double)objectArray[5];
                                                                                                                                d9 = (Double)objectArray[0];
                                                                                                                                l17 = (2l)objectArray[8];
                                                                                                                                d8 = (Double)objectArray[12];
                                                                                                                                d7 = (Double)objectArray[3];
                                                                                                                                d6 = (Double)objectArray[15];
                                                                                                                                object2 = (Double)objectArray[6];
                                                                                                                                l9 = (Long)objectArray[11];
                                                                                                                                object = (Double)objectArray[7];
                                                                                                                                l16 = (2l)objectArray[9];
                                                                                                                                bl4 = (Boolean)objectArray[13];
                                                                                                                                d5 = (Double)objectArray[1];
                                                                                                                                long l29 = l9 = a ^ l9;
                                                                                                                                l23 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7336))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7337));
                                                                                                                                l15 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7338))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7339));
                                                                                                                                l14 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7340))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7341));
                                                                                                                                l27 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7342))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7343));
                                                                                                                                l13 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7344))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7345));
                                                                                                                                l25 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7346))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7347));
                                                                                                                                l20 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7348))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7349));
                                                                                                                                l12 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7350))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7351));
                                                                                                                                l8 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7352))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7353));
                                                                                                                                l22 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7354))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7355));
                                                                                                                                l7 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7356))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7357));
                                                                                                                                l11 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7358))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7359));
                                                                                                                                l6 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7360))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7361));
                                                                                                                                l5 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7362))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7363));
                                                                                                                                l19 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7364))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7365));
                                                                                                                                l10 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7366))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7367));
                                                                                                                                l4 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7368))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7369));
                                                                                                                                l3 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7370))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7371));
                                                                                                                                l26 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7372))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7373));
                                                                                                                                l24 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7374))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7375));
                                                                                                                                l21 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7376))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7377));
                                                                                                                                l2 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7378))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7379));
                                                                                                                                l28 = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7380))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7381));
                                                                                                                                l = (l29 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7382))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7383));
                                                                                                                                bl3 = 7H.6();
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        object8 = d3;
                                                                                                                                        if (!bl3) break block102;
                                                                                                                                        if (3.c("\u00d3", (double)object8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7384)), (long)l9) == false) break block103;
                                                                                                                                    }
                                                                                                                                    catch (2Q q) {
                                                                                                                                        throw 3.a(q);
                                                                                                                                    }
                                                                                                                                    object8 = 3.c("\u00d3", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 391)), (double)3.c("\u00d3", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 392)), (double)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7385)), (long)l9), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7386)), (long)l9);
                                                                                                                                    break block102;
                                                                                                                                }
                                                                                                                                catch (2Q q) {
                                                                                                                                    throw 3.a(q);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            object8 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 393);
                                                                                                                        }
                                                                                                                        d3 = object8;
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                d20 = d9;
                                                                                                                                if (l9 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7387)) || !bl3) break block104;
                                                                                                                                if (3.c("\u00d3", (double)(d20 + d5 + d10 + d7), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7388)), (long)l9) == false) return;
                                                                                                                            }
                                                                                                                            catch (2Q q) {
                                                                                                                                throw 3.a(q);
                                                                                                                            }
                                                                                                                            d20 = d6;
                                                                                                                        }
                                                                                                                        catch (2Q q) {
                                                                                                                            throw 3.a(q);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            if (!bl3) break block105;
                                                                                                                            if (3.c("\u00d3", (double)d20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7389)), (long)l9) == false) return;
                                                                                                                        }
                                                                                                                        catch (2Q q) {
                                                                                                                            throw 3.a(q);
                                                                                                                        }
                                                                                                                        d20 = d6;
                                                                                                                    }
                                                                                                                    catch (2Q q) {
                                                                                                                        throw 3.a(q);
                                                                                                                    }
                                                                                                                }
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        d21 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 394);
                                                                                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7390)) < l9 || !bl3) break block106;
                                                                                                                        if (!(d20 <= d21)) break block107;
                                                                                                                        return;
                                                                                                                    }
                                                                                                                    catch (2Q q) {
                                                                                                                        throw 3.a(q);
                                                                                                                    }
                                                                                                                }
                                                                                                                catch (2Q q) {
                                                                                                                    throw 3.a(q);
                                                                                                                }
                                                                                                            }
                                                                                                            double d21 = d10;
                                                                                                            d21 = d9;
                                                                                                        }
                                                                                                        try {
                                                                                                            if (!bl3) break block108;
                                                                                                            if (!(d20 < d21)) break block109;
                                                                                                        }
                                                                                                        catch (2Q q) {
                                                                                                            throw 3.a(q);
                                                                                                        }
                                                                                                        d19 = d9;
                                                                                                        d9 = d10;
                                                                                                        d10 = d19;
                                                                                                        d18 = object4;
                                                                                                        object4 = object3;
                                                                                                        object3 = d18;
                                                                                                        d18 = object2;
                                                                                                        object2 = object;
                                                                                                        object = d18;
                                                                                                    }
                                                                                                    try {
                                                                                                        d20 = d7;
                                                                                                        if (!bl3) break block110;
                                                                                                        d21 = d5;
                                                                                                    }
                                                                                                    catch (2Q q) {
                                                                                                        throw 3.a(q);
                                                                                                    }
                                                                                                }
                                                                                                if (d20 < d21) {
                                                                                                    d19 = d5;
                                                                                                    d5 = d7;
                                                                                                    d7 = d19;
                                                                                                    d18 = object4;
                                                                                                    object4 = object2;
                                                                                                    object2 = d18;
                                                                                                    d18 = object3;
                                                                                                    object3 = object;
                                                                                                    object = d18;
                                                                                                }
                                                                                                d20 = d10 - d9;
                                                                                            }
                                                                                            d19 = d20;
                                                                                            d18 = d7 - d5;
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        object7 = d19;
                                                                                                        d17 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 395);
                                                                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7391)) < l9 || !bl3) break block111;
                                                                                                        if (object7 <= d17) return;
                                                                                                    }
                                                                                                    catch (2Q q) {
                                                                                                        throw 3.a(q);
                                                                                                    }
                                                                                                    object7 = d18;
                                                                                                    if (!bl3) break block112;
                                                                                                }
                                                                                                catch (2Q q) {
                                                                                                    throw 3.a(q);
                                                                                                }
                                                                                                d17 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 396);
                                                                                            }
                                                                                            catch (2Q q) {
                                                                                                throw 3.a(q);
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            if (object7 <= d17) {
                                                                                                return;
                                                                                            }
                                                                                        }
                                                                                        catch (2Q q) {
                                                                                            throw 3.a(q);
                                                                                        }
                                                                                        object7 = 3.c("\u00d3", (double)d19, (double)d18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7392)), (long)l9) * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 397));
                                                                                    }
                                                                                    d4 = object7;
                                                                                    Object[] objectArray2 = new Object[3];
                                                                                    objectArray2[2] = l14;
                                                                                    objectArray2[1] = d4;
                                                                                    objectArray2[0] = object4;
                                                                                    object4 = 3.c("\u00d3", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7393)), (long)l9);
                                                                                    Object[] objectArray3 = new Object[3];
                                                                                    objectArray3[2] = l14;
                                                                                    objectArray3[1] = d4;
                                                                                    objectArray3[0] = object3;
                                                                                    object3 = 3.c("\u00d3", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7394)), (long)l9);
                                                                                    Object[] objectArray4 = new Object[3];
                                                                                    objectArray4[2] = l14;
                                                                                    objectArray4[1] = d4;
                                                                                    objectArray4[0] = object2;
                                                                                    object2 = 3.c("\u00d3", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7395)), (long)l9);
                                                                                    Object[] objectArray5 = new Object[3];
                                                                                    objectArray5[2] = l14;
                                                                                    objectArray5[1] = d4;
                                                                                    objectArray5[0] = object;
                                                                                    object = 3.c("\u00d3", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7396)), (long)l9);
                                                                                    Object[] objectArray6 = new Object[1];
                                                                                    objectArray6[0] = l28;
                                                                                    f2 = (float)((double)3.c("\u00f5", (Object)3.c("H", (Object)3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7397)), (long)l9), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7398)), (long)l9), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7399)), (long)l9) / 3.c("\u00d3", (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7400)), (long)l9));
                                                                                    Object[] objectArray7 = new Object[1];
                                                                                    objectArray7[0] = l28;
                                                                                    f = (float)((double)3.c("\u00f5", (Object)3.c("H", (Object)3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7401)), (long)l9), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7402)), (long)l9), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7403)), (long)l9) / 3.c("\u00d3", (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7404)), (long)l9));
                                                                                    try {
                                                                                        try {
                                                                                            f3 = f2;
                                                                                            if (l9 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7405)) || !bl3) break block113;
                                                                                            if (f3 <= ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3.class, 164))) return;
                                                                                        }
                                                                                        catch (2Q q) {
                                                                                            throw 3.a(q);
                                                                                        }
                                                                                        f3 = f;
                                                                                    }
                                                                                    catch (2Q q) {
                                                                                        throw 3.a(q);
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    if (f3 <= ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 3.class, 165))) {
                                                                                        return;
                                                                                    }
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 3.a(q);
                                                                                }
                                                                                Object[] objectArray8 = new Object[1];
                                                                                objectArray8[0] = l28;
                                                                                var86_47 = 3.c("\u00d3", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 398)), (double)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7406)), (long)l9) / 3.c("\u00d3", (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7407)), (long)l9);
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            d16 = d10;
                                                                                            object6 = var86_47;
                                                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7408)) < l9) break block114;
                                                                                            d16 = d16 + object6;
                                                                                            object6 =  /* dynamic constant */ (Object)(Object)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 399);
                                                                                            if (!bl3) break block114;
                                                                                            if (d16 <= object6) return;
                                                                                        }
                                                                                        catch (2Q q) {
                                                                                            throw 3.a(q);
                                                                                        }
                                                                                        double d14 = d7;
                                                                                        d14 = (double)var86_47;
                                                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7409)) <= l9 || !bl3) break block115;
                                                                                    }
                                                                                    catch (2Q q) {
                                                                                        throw 3.a(q);
                                                                                    }
                                                                                    d16 = d15 + d14;
                                                                                    object6 =  /* dynamic constant */ (Object)(Object)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 400);
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 3.a(q);
                                                                                }
                                                                            }
                                                                            try {
                                                                                if (d16 <= object6) return;
                                                                                double d14 = d9 - var86_47;
                                                                                d14 = f2;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 3.a(q);
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (!bl3) break block116;
                                                                                if (d15 >= d14) return;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 3.a(q);
                                                                            }
                                                                            double d14 = d5 - var86_47;
                                                                            d14 = f;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 3.a(q);
                                                                        }
                                                                    }
                                                                    try {
                                                                        double d22 = d15 - d14;
                                                                        object5 = d22 == 0.0 ? 0 : (d22 > 0.0 ? 1 : -1);
                                                                        if (l9 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7410)) || !bl3) break block117;
                                                                        if (object5 < 0) break block118;
                                                                        return;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 3.a(q);
                                                                    }
                                                                }
                                                                object5 = bl4;
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            if (!bl3) break block119;
                                                                                            if (object5 != false) break block120;
                                                                                        }
                                                                                        catch (2Q q) {
                                                                                            throw 3.a(q);
                                                                                        }
                                                                                        double d12 = d8;
                                                                                        d12 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 401);
                                                                                        if (!bl3) break block121;
                                                                                    }
                                                                                    catch (2Q q) {
                                                                                        throw 3.a(q);
                                                                                    }
                                                                                    if (d13 != d12) break block120;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 3.a(q);
                                                                                }
                                                                                double d12 = d3;
                                                                                d12 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 402);
                                                                                if (!bl3) break block121;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 3.a(q);
                                                                            }
                                                                            if (d13 != d12) break block120;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 3.a(q);
                                                                        }
                                                                        Object[] objectArray9 = new Object[1];
                                                                        objectArray9[0] = l26;
                                                                        object5 = 3.c("H", (Object)3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7411)), (long)l9), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7412)), (long)l9);
                                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7413)) < l9 || !bl3) break block119;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 3.a(q);
                                                                    }
                                                                    if (object5 == false) break block120;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 3.a(q);
                                                                }
                                                                Object[] objectArray10 = new Object[12];
                                                                objectArray10[11] = Float.valueOf((float)3.c("\u00d3", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 403)), (double)d6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7414)), (long)l9));
                                                                objectArray10[10] = l17;
                                                                objectArray10[9] = (double)var86_47;
                                                                objectArray10[8] = object;
                                                                objectArray10[7] = object2;
                                                                objectArray10[6] = object3;
                                                                objectArray10[5] = object4;
                                                                objectArray10[4] = d7;
                                                                objectArray10[3] = d10;
                                                                objectArray10[2] = d5;
                                                                objectArray10[1] = d9;
                                                                objectArray10[0] = l27;
                                                                3.c("\u00d3", (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7415)), (long)l9);
                                                                return;
                                                            }
                                                            catch (2Q q) {
                                                                throw 3.a(q);
                                                            }
                                                        }
                                                        double d12 = d8;
                                                        d12 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 404);
                                                    }
                                                    object5 = (d11 = d13 - d12) == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            if (!bl3) break block122;
                                                            if (object5 != false) break block123;
                                                        }
                                                        catch (2Q q) {
                                                            throw 3.a(q);
                                                        }
                                                        callSite5 = 3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7416)), (long)l9);
                                                        if (!bl3) break block124;
                                                    }
                                                    catch (2Q q) {
                                                        throw 3.a(q);
                                                    }
                                                    Object[] objectArray11 = new Object[1];
                                                    objectArray11[0] = l26;
                                                    object5 = 3.c("H", (Object)callSite5, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7417)), (long)l9);
                                                }
                                                catch (2Q q) {
                                                    throw 3.a(q);
                                                }
                                            }
                                            try {
                                                if (object5 != false) {
                                                    Object[] objectArray12 = new Object[5];
                                                    objectArray12[4] = d7 + var86_47;
                                                    objectArray12[3] = d10 + var86_47;
                                                    objectArray12[2] = d5 - var86_47;
                                                    objectArray12[1] = d9 - var86_47;
                                                    objectArray12[0] = l25;
                                                    3.c("H", (Object)3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7418)), (long)l9), (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7419)), (long)l9);
                                                    Object[] objectArray13 = new Object[14];
                                                    objectArray13[13] = Float.valueOf((float)3.c("\u00d3", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 405)), (double)d6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7420)), (long)l9));
                                                    objectArray13[12] = d3;
                                                    objectArray13[11] = bl4;
                                                    objectArray13[10] = l17;
                                                    objectArray13[9] = (double)var86_47;
                                                    objectArray13[8] = object;
                                                    objectArray13[7] = object2;
                                                    objectArray13[6] = l24;
                                                    objectArray13[5] = object3;
                                                    objectArray13[4] = object4;
                                                    objectArray13[3] = d7;
                                                    objectArray13[2] = d10;
                                                    objectArray13[1] = d5;
                                                    objectArray13[0] = d9;
                                                    3.c("\u00d3", (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7421)), (long)l9);
                                                    return;
                                                }
                                            }
                                            catch (2Q q) {
                                                throw 3.a(q);
                                            }
                                        }
                                        callSite5 = 3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7422)), (long)l9);
                                    }
                                    Object[] objectArray14 = new Object[5];
                                    objectArray14[4] = d7 + var86_47;
                                    objectArray14[3] = d10 + var86_47;
                                    objectArray14[2] = d5 - var86_47;
                                    objectArray14[1] = d9 - var86_47;
                                    objectArray14[0] = l22;
                                    3.c("H", (Object)callSite5, (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7423)), (long)l9);
                                    callSite2 = null;
                                    if (bl4) {
                                        Object[] objectArray15 = new Object[1];
                                        objectArray15[0] = l23;
                                        callSite2 = 3.c("\u00d3", (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7424)), (long)l9);
                                    }
                                    try {
                                        bl5 = callSite2 != null;
                                    }
                                    catch (2Q q) {
                                        throw 3.a(q);
                                    }
                                    bl2 = bl5;
                                    try {
                                        try {
                                            callSite4 = callSite2;
                                            if (!bl3) break block125;
                                            if (callSite4 != null) break block126;
                                        }
                                        catch (2Q q) {
                                            throw 3.a(q);
                                        }
                                        Object[] objectArray16 = new Object[1];
                                        objectArray16[0] = l21;
                                        callSite4 = 3.c("\u00d3", (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7425)), (long)l9);
                                    }
                                    catch (2Q q) {
                                        throw 3.a(q);
                                    }
                                }
                                callSite2 = callSite4;
                            }
                            try {
                                try {
                                    callSite3 = 3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7426)), (long)l9);
                                    if (!bl3) break block127;
                                    if (callSite3 != null) break block128;
                                }
                                catch (2Q q) {
                                    throw 3.a(q);
                                }
                                3.c("G", (9s)new 9s(l20, (VertexFormat)3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7427)), (long)l9), (VertexFormat.class_5596)3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7428)), (long)l9), 4, (int)3.b("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3.class, 883)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7429)) ^ l9))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7430)), (long)l9);
                            }
                            catch (2Q q) {
                                throw 3.a(q);
                            }
                        }
                        Object[] objectArray17 = new Object[1];
                        objectArray17[0] = l19;
                        3.c("H", (Object)3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7431)), (long)l9), (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7432)), (long)l9);
                        Object[] objectArray18 = new Object[3];
                        objectArray18[2] = l11;
                        objectArray18[1] = d5 - var86_47;
                        objectArray18[0] = d9 - var86_47;
                        callSite3 = 3.c("H", (Object)3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7433)), (long)l9), (Object)objectArray18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7434)), (long)l9);
                    }
                    Object[] objectArray19 = new Object[1];
                    objectArray19[0] = l15;
                    CallSite callSite6 = 3.c("H", (Object)callSite3, (Object)objectArray19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7435)), (long)l9);
                    Object[] objectArray20 = new Object[3];
                    objectArray20[2] = l11;
                    objectArray20[1] = d7 + var86_47;
                    objectArray20[0] = d9 - var86_47;
                    Object[] objectArray21 = new Object[1];
                    objectArray21[0] = l15;
                    CallSite callSite7 = 3.c("H", (Object)3.c("H", (Object)3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7436)), (long)l9), (Object)objectArray20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7437)), (long)l9), (Object)objectArray21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7438)), (long)l9);
                    Object[] objectArray22 = new Object[3];
                    objectArray22[2] = l11;
                    objectArray22[1] = d7 + var86_47;
                    objectArray22[0] = d10 + var86_47;
                    Object[] objectArray23 = new Object[1];
                    objectArray23[0] = l15;
                    CallSite callSite8 = 3.c("H", (Object)3.c("H", (Object)3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7439)), (long)l9), (Object)objectArray22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7440)), (long)l9), (Object)objectArray23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7441)), (long)l9);
                    Object[] objectArray24 = new Object[3];
                    objectArray24[2] = l11;
                    objectArray24[1] = d5 - var86_47;
                    objectArray24[0] = d10 + var86_47;
                    Object[] objectArray25 = new Object[1];
                    objectArray25[0] = l15;
                    CallSite callSite9 = 3.c("H", (Object)3.c("H", (Object)3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7442)), (long)l9), (Object)objectArray24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7443)), (long)l9), (Object)objectArray25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7444)), (long)l9);
                    Object[] objectArray26 = new Object[5];
                    objectArray26[4] = (int)callSite9;
                    objectArray26[3] = l10;
                    objectArray26[2] = (int)callSite8;
                    objectArray26[1] = (int)callSite7;
                    objectArray26[0] = (int)callSite6;
                    3.c("H", (Object)3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7445)), (long)l9), (Object)objectArray26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7446)), (long)l9);
                    Object[] objectArray27 = new Object[1];
                    objectArray27[0] = l12;
                    3.c("H", (Object)3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7447)), (long)l9), (Object)objectArray27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7448)), (long)l9);
                    Object[] objectArray28 = new Object[3];
                    objectArray28[2] = l14;
                    objectArray28[1] = d4;
                    objectArray28[0] = d8;
                    Object[] objectArray29 = new Object[18];
                    objectArray29[17] = Float.valueOf((float)d3);
                    objectArray29[16] = Float.valueOf((float)3.c("\u00d3", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 406)), (double)d6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7450)), (long)l9));
                    objectArray29[15] = bl2;
                    objectArray29[14] = Float.valueOf(f);
                    objectArray29[13] = l13;
                    objectArray29[12] = Float.valueOf(f2);
                    objectArray29[11] = Float.valueOf((float)3.c("\u00d3", (Object)objectArray28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7449)), (long)l9));
                    objectArray29[10] = l18;
                    objectArray29[9] = l16;
                    objectArray29[8] = l17;
                    objectArray29[7] = Float.valueOf((float)object);
                    objectArray29[6] = Float.valueOf((float)object2);
                    objectArray29[5] = Float.valueOf((float)object3);
                    objectArray29[4] = Float.valueOf((float)object4);
                    objectArray29[3] = Float.valueOf((float)d7);
                    objectArray29[2] = Float.valueOf((float)d10);
                    objectArray29[1] = Float.valueOf((float)d5);
                    objectArray29[0] = Float.valueOf((float)d9);
                    callSite = 3.c("\u00d3", (Object)objectArray29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7451)), (long)l9);
                    try {
                        try {
                            try {
                                bl = bl4;
                                if (!bl3) break block129;
                                if (bl) break block130;
                            }
                            catch (2Q q) {
                                throw 3.a(q);
                            }
                            d2 = d8;
                            if (l9 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7452)) || !bl3) break block131;
                        }
                        catch (2Q q) {
                            throw 3.a(q);
                        }
                        double d23 = d2 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 407));
                        bl = d23 == 0.0 ? 0 : (d23 > 0.0 ? 1 : -1);
                    }
                    catch (2Q q) {
                        throw 3.a(q);
                    }
                }
                if (bl) break block130;
                d2 = d3;
            }
            try {
                if (d2 == ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 408))) {
                    Object[] objectArray30 = new Object[1];
                    objectArray30[0] = l8;
                    Object[] objectArray31 = new Object[2];
                    objectArray31[1] = 3.c("H", (Object)3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7454)), (long)l9), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7455)), (long)l9);
                    objectArray31[0] = l4;
                    Object[] objectArray32 = new Object[2];
                    objectArray32[1] = 3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7457)), (long)l9);
                    objectArray32[0] = l7;
                    Object[] objectArray33 = new Object[2];
                    objectArray33[1] = 3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7459)), (long)l9);
                    objectArray33[0] = l2;
                    Object[] objectArray34 = new Object[3];
                    objectArray34[2] = callSite;
                    objectArray34[1] = 3.a("e", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3.class, 884)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7461)) ^ l9));
                    objectArray34[0] = l3;
                    Object[] objectArray35 = new Object[1];
                    objectArray35[0] = l6;
                    3.c("H", (Object)3.c("H", (Object)3.c("H", (Object)3.c("H", (Object)3.c("H", (Object)3.c("\u00d3", (Object)objectArray30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7453)), (long)l9), (Object)objectArray31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7456)), (long)l9), (Object)objectArray32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7458)), (long)l9), (Object)objectArray33, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7460)), (long)l9), (Object)objectArray34, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7462)), (long)l9), (Object)objectArray35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7463)), (long)l9);
                    return;
                }
            }
            catch (2Q q) {
                throw 3.a(q);
            }
        }
        try {
            if (callSite2 == null) {
                return;
            }
        }
        catch (2Q q) {
            throw 3.a(q);
        }
        Object[] objectArray36 = new Object[1];
        objectArray36[0] = l8;
        Object[] objectArray37 = new Object[2];
        objectArray37[1] = 3.c("H", (Object)3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7465)), (long)l9), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7466)), (long)l9);
        objectArray37[0] = l4;
        Object[] objectArray38 = new Object[2];
        objectArray38[1] = 3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7468)), (long)l9);
        objectArray38[0] = l7;
        Object[] objectArray39 = new Object[2];
        objectArray39[1] = 3.c("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7470)), (long)l9);
        objectArray39[0] = l2;
        Object[] objectArray40 = new Object[3];
        objectArray40[2] = callSite;
        objectArray40[1] = 3.a("e", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3.class, 885)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7472)) ^ l9));
        objectArray40[0] = l3;
        Object[] objectArray41 = new Object[1];
        objectArray41[0] = l;
        Object[] objectArray42 = new Object[4];
        objectArray42[3] = 3.c("\u00d3", (Object)objectArray41, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7475)), (long)l9);
        objectArray42[2] = callSite2;
        objectArray42[1] = 3.a("e", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3.class, 886)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7474)) ^ l9));
        objectArray42[0] = l5;
        Object[] objectArray43 = new Object[1];
        objectArray43[0] = l6;
        3.c("H", (Object)3.c("H", (Object)3.c("H", (Object)3.c("H", (Object)3.c("H", (Object)3.c("H", (Object)3.c("\u00d3", (Object)objectArray36, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7464)), (long)l9), (Object)objectArray37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7467)), (long)l9), (Object)objectArray38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7469)), (long)l9), (Object)objectArray39, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7471)), (long)l9), (Object)objectArray40, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7473)), (long)l9), (Object)objectArray42, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7476)), (long)l9), (Object)objectArray43, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7477)), (long)l9);
    }

    private static double 8(Object[] objectArray) {
        Object object;
        block4: {
            block5: {
                double d2 = (Double)objectArray[0];
                long l = (Long)objectArray[2];
                l = a ^ l;
                boolean bl = 7H.6();
                try {
                    try {
                        object = d2;
                        if (!bl) break block4;
                        if (3.c("\u00d3", (double)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7478)), (long)l) == false) break block5;
                    }
                    catch (2Q q) {
                        throw 3.a(q);
                    }
                    object = 3.c("\u00d3", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 409)), (double)3.c("\u00d3", (double)((Double)objectArray[1]), (double)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7479)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7480)), (long)l);
                    break block4;
                }
                catch (2Q q) {
                    throw 3.a(q);
                }
            }
            object =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3.class, 410);
        }
        return object;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    a.b804821ee8d998c32.a.init(3.class, 51);
                    3.a = dev.krypton.d.a(-6860472383668019751L, 4554071738166121662L, MethodHandles.lookup().lookupClass()).a(249570867495931L);
                    var20 = 3.a ^ 132440926554211L;
                    var22_1 = (var20 ^ 378322271672799670L) & -418419872347457041L;
                    3.h = new Object[104];
                    3.i = new String[104];
                    3.a();
                    3.d = new HashMap<K, V>(13);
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
                    var18_4 = new String[3];
                    var16_5 = 0;
                    var15_6 = "\u0087\u00a7(\u00f7\u00b0![\u0090\u00f8\u00a7\u001e\u008a5\u00a2 \u0010\u008e\u0002\u008d(p\bAz\u00eb\u00ca\u0092\u0012\u0002\u00d5\"\u000b \u00a0Q^\u00e0\u0014\u00cd\u0094\u00ecu\u00b8\u001d\u00d9\u00b3]\u00d4\u00b3\u00d1\u00c3Hk\u00a9W\u0094\u00c4\u0093\u00fd\u00deP\u00d8h\u00f5\u0081 \tg\u00d3k\u00c97\u00d47\u0083]\u00a46\u00dd\u00ba\u00fb\u0007VTZ5\u00bf\u00a7\u00ab\u000f\u0083S`\u0088\u00e9H\u00ab\u00dd";
                    var17_7 = "\u0087\u00a7(\u00f7\u00b0![\u0090\u00f8\u00a7\u001e\u008a5\u00a2 \u0010\u008e\u0002\u008d(p\bAz\u00eb\u00ca\u0092\u0012\u0002\u00d5\"\u000b \u00a0Q^\u00e0\u0014\u00cd\u0094\u00ecu\u00b8\u001d\u00d9\u00b3]\u00d4\u00b3\u00d1\u00c3Hk\u00a9W\u0094\u00c4\u0093\u00fd\u00deP\u00d8h\u00f5\u0081 \tg\u00d3k\u00c97\u00d47\u0083]\u00a46\u00dd\u00ba\u00fb\u0007VTZ5\u00bf\u00a7\u00ab\u000f\u0083S`\u0088\u00e9H\u00ab\u00dd".length();
                    var14_8 = 32;
                    var13_9 = -1;
lbl26:
                    // 2 sources

                    while (true) {
                        continue;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var18_4[var16_5++] = 3.a(var19_10).intern();
                        if ((var13_9 += var14_8) < var17_7) {
                            var14_8 = var15_6.charAt(var13_9);
                            ** continue;
                        }
                        break block12;
                        break;
                    }
                    v3 = ++var13_9;
                    var19_10 = var11_2.doFinal(var15_6.substring(v3, v3 + var14_8).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                3.b = var18_4;
                3.c = new String[3];
                3.g = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                v4 = SecretKeyFactory.getInstance("DES");
                v5 = new byte[8];
                v6 = v5;
                v5[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    v6 = v6;
                    v6[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(2, (Key)v4.generateSecret(new DESKeySpec(v6)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[10];
                var3_14 = 0;
                var4_15 = "\u00b1\f\u00e0\u0096\u00d3\u009f\u0095S\u00b6\u00e3\u00d1\u00d3\u0014\u009eZ\"\u00c3'\u00a2\u00a7f\u00a4\r\u00f2\u00b1\u00eb\u00d4\u008e0\u00ef\u008dP@\u0081\u00aeA\u00f5%\u00aa\u00a28\u00bc\u008cL7\u0097\u00de\u0006\u001c\u0019\u0015\u00c6\u00b0\u00df|\u00a9/\u00e9\u00a8\u0013z\u00db2\u001f";
                var5_16 = "\u00b1\f\u00e0\u0096\u00d3\u009f\u0095S\u00b6\u00e3\u00d1\u00d3\u0014\u009eZ\"\u00c3'\u00a2\u00a7f\u00a4\r\u00f2\u00b1\u00eb\u00d4\u008e0\u00ef\u008dP@\u0081\u00aeA\u00f5%\u00aa\u00a28\u00bc\u008cL7\u0097\u00de\u0006\u001c\u0019\u0015\u00c6\u00b0\u00df|\u00a9/\u00e9\u00a8\u0013z\u00db2\u001f".length();
                var2_17 = 0;
                while (true) {
                    var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                    v7 = var6_13;
                    v8 = var3_14++;
                    v9 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[2] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v10 = -1;
                    break block13;
                    break;
                }
lbl64:
                // 1 sources

                while (true) {
                    v7[v8] = v11;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "\u0098\u00bcZm\u00bfO\u00f1\u009f\u00bd`\u00af\u0092A\u00b6\u00b9$";
                    var5_16 = "\u0098\u00bcZm\u00bfO\u00f1\u009f\u00bd`\u00af\u0092A\u00b6\u00b9$".length();
                    var2_17 = 0;
                    while (true) {
                        var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                        v7 = var6_13;
                        v8 = var3_14++;
                        v9 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[2] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v10 = 0;
                        break block13;
                        break;
                    }
                    break;
                }
lbl77:
                // 1 sources

                while (true) {
                    v7[v8] = v11;
                    if (var2_17 < var5_16) ** continue;
                    break block14;
                    break;
                }
            }
            var8_19 = v9;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            v11 = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[2] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
            switch (v10) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl90:
                // 1 sources

                ** continue;
            }
        }
        3.e = var6_13;
        3.f = new Integer[10];
        3.6 = new 2l((int)3.b("b", (int)17169, (long)(2762396214782357848L ^ var20)), (int)3.b("b", (int)12933, (long)(9183899942840172750L ^ var20)), (int)3.b("b", (int)16697, (long)(5030860138707612542L ^ var20)), (int)3.b("b", (int)10865, (long)(3829730968182528062L ^ var20)), var22_1);
        3.8 = new 2l((int)3.b("b", (int)1019, (long)(756017029698433461L ^ var20)), (int)3.b("b", (int)32119, (long)(3886231794034986811L ^ var20)), (int)3.b("b", (int)32119, (long)(3886231794034986811L ^ var20)), (int)3.b("b", (int)4564, (long)(704003154969469854L ^ var20)), var22_1);
        3.4 = new 2l((int)3.b("b", (int)32119, (long)(3886231794034986811L ^ var20)), (int)3.b("b", (int)32119, (long)(3886231794034986811L ^ var20)), (int)3.b("b", (int)32119, (long)(3886231794034986811L ^ var20)), (int)3.b("b", (int)19897, (long)(2958838972553297905L ^ var20)), var22_1);
        3.c("G", (int)3.b("b", (int)6704, (long)(1572897407007631485L ^ var20)), (long)-1528666121482813498L, (long)var20);
        3.c("G", (float)4.0f, (long)-1528013593995828491L, (long)var20);
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static native String a(byte[] var0);

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7481))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3.class, 887));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5448)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5449)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5450), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5451));
            3.c[n2] = 3.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 3.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5452)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5453)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5454)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7482))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3.class, 888));
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5455)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5456)), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5457), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3.class, 889))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3.class, 890))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3.class, 891))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3.class, 892));
            3.f[n2] = n3;
        }
        return f[n2];
    }

    private static native int b(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5458)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5459)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5460)) + methodType.toString(), exception);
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
            case 0 -> 30;
            case 1 -> 19;
            case 2 -> 16;
            case 3 -> 45;
            case 4 -> 12;
            case 5 -> 63;
            case 6 -> 11;
            case 7 -> 46;
            case 8 -> 27;
            case 9 -> 1;
            case 10 -> 62;
            case 11 -> 40;
            case 12 -> 6;
            case 13 -> 49;
            case 14 -> 14;
            case 15 -> 13;
            case 16 -> 52;
            case 17 -> 3;
            case 18 -> 8;
            case 19 -> 23;
            case 20 -> 0;
            case 21 -> 21;
            case 22 -> 20;
            case 23 -> 36;
            case 24 -> 48;
            case 25 -> 22;
            case 26 -> 42;
            case 27 -> 50;
            case 28 -> 53;
            case 29 -> 35;
            case 30 -> 2;
            case 31 -> 34;
            case 32 -> 26;
            case 33 -> 25;
            case 34 -> 41;
            case 35 -> 17;
            case 36 -> 60;
            case 37 -> 58;
            case 38 -> 59;
            case 39 -> 15;
            case 40 -> 54;
            case 41 -> 32;
            case 42 -> 47;
            case 43 -> 38;
            case 44 -> 29;
            case 45 -> 43;
            case 46 -> 55;
            case 47 -> 7;
            case 48 -> 24;
            case 49 -> 51;
            case 50 -> 44;
            case 51 -> 33;
            case 52 -> 56;
            case 53 -> 10;
            case 54 -> 5;
            case 55 -> 4;
            case 56 -> 9;
            case 57 -> 31;
            case 58 -> 28;
            case 59 -> 39;
            case 60 -> 61;
            case 61 -> 37;
            case 62 -> 18;
            default -> 57;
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
        3.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5461);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5462);
        objectArray[2] = Void.TYPE;
        3.i[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5463);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5464);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5465);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5466);
        objectArray[6] = Float.TYPE;
        3.i[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5467);
        objectArray[7] = Integer.TYPE;
        3.i[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5468);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5469);
        objectArray[9] = Double.TYPE;
        3.i[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5470);
        objectArray[10] = Boolean.TYPE;
        3.i[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5471);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5472);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5473);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5474);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5475);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5476);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5477);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5478);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5479);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5480);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5481);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5482);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5483);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5484);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5485);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5486);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5487);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5488);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5489);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5490);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5491);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5492);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5493);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5494);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5495);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5496);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5497);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5498);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5499);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5500);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5501);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5502);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5503);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5504);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5505);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5506);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5507);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5508);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5509);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5510);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5511);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5512);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5513);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5514);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5515);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5516);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5517);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5518);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5519);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5520);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5521);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5522);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5523);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5524);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5525);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5526);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5527);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5528);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5529);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5530);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5531);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5532);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5533);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5534);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5535);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5536);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5537);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5538);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5539);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5540);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5541);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5542);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5543);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5544);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5545);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5546);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5547);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5548);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5549);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5550);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5551);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5552);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5553);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5554);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5555);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5556);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5557);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5558);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5559);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5560);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5561);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5562);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5563);
        Object[] objectArray2 = objectArray;
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5564);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 3.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                3.h[n] = clazz = Class.forName(i[n]);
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
        Field field = 3.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 3.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 3.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = 3.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 3.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 3.a(clazz3, string2, clazz2)) != null) {
                    3.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 3.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        3.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5565))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 3.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7483), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5566)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 3.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 3.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 3.a(l, l2);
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
                clazz3 = 3.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 3.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 3.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        3.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5567))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 3.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7484), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 3.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        3.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5568))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 3.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3.class, 7485), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5569)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5570));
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
            if (c == '\u00f5' || c == 'f' || c == '\u00ef' || c == 'G') {
                field = 3.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ef' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 3.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'H' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00d3' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5571)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5572)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5573)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 3.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5574)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5575)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3.class, 5576)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(3.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(3.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(3.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

