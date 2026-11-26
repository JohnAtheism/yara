/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0V;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.4T;
import dev.krypton.4X;
import dev.krypton.4d;
import dev.krypton.4j;
import dev.krypton.4r;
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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_332;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 9d
implements 4r {
    private static final 2l 4b;
    private static final 2l 4v;
    private static final 2l 2;
    private static final 2l 4G;
    private final 4j 4T;
    private final 4X 7;
    private final 4X 4W;
    private final 4X 4;
    private final 4j 4o;
    private final 4T 9;
    private final 4d 4s;
    private final Map 1;
    private int 4R;
    private final 2l 4Y;
    private final 2l 4F;
    private final 2l 48;
    private final 2l 4X;
    private final 2l 0;
    private long 5;
    private float 8;
    private float 3;
    private float 6;
    private float 4V;
    private static final long a;
    private static final String b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] h;
    private static transient /* synthetic */ String frYvfLLBBx = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    9d(4j j, 4X x, 4X x2, long l, 4X x3, 4j j2, 4T t, 4d d2) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47604))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47605));
        this.1 = new HashMap();
        this.4Y = new 2l(0, 0, 0, 0, l2);
        this.4F = new 2l(0, 0, 0, 0, l2);
        this.48 = new 2l(0, 0, 0, 0, l2);
        this.4X = new 2l(0, 0, 0, 0, l2);
        this.0 = new 2l(0, 0, 0, 0, l2);
        9d.b("F", (Object)this, (long)f, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47606)), (long)l);
        this.4T = j;
        this.7 = x;
        this.4W = x2;
        this.4 = x3;
        this.4o = j2;
        this.9 = t;
        this.4s = d2;
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void 4(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        reference var43_27;
        reference var42_26;
        long l;
        long l2;
        long l3;
        long l4;
        block30: {
            9d d2;
            long l5;
            block28: {
                block29: {
                    long l6;
                    long l7;
                    block27: {
                        CallSite callSite3;
                        CallSite callSite4;
                        CallSite callSite5;
                        0Z[] zArray;
                        long l8;
                        long l9;
                        long l10;
                        long l11;
                        long l12;
                        long l13;
                        class_332 class_3322;
                        block26: {
                            9d d3;
                            block24: {
                                block25: {
                                    CallSite callSite6;
                                    long l14;
                                    long l15;
                                    long l16;
                                    6n n;
                                    block23: {
                                        n = (6n)objectArray[0];
                                        l4 = (Long)objectArray[4];
                                        class_3322 = (class_332)objectArray[1];
                                        long l17 = l4;
                                        l13 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47607))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47608));
                                        l16 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47609))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47610));
                                        l12 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47611))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47612));
                                        l11 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47613))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47614));
                                        l7 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47615))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47616));
                                        l3 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47617))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47618));
                                        l2 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47619))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47620));
                                        l6 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47621))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47622));
                                        l5 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47623))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47624));
                                        l10 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47625))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47626));
                                        l15 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47627))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47628));
                                        l14 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47629))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47630));
                                        l9 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47631))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47632));
                                        l8 = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47633))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47634));
                                        l = (l17 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47635))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47636));
                                        zArray = 7G.1();
                                        callSite5 = 9d.b("\u00c4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47637)), (long)l4);
                                        try {
                                            try {
                                                try {
                                                    if (9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47638)), (long)l4), (long)l7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47639)), (long)l4) == false) return;
                                                    callSite6 = callSite5;
                                                    if (l4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47640)) || zArray != null) break block23;
                                                }
                                                catch (2Q q) {
                                                    throw 9d.a(q);
                                                }
                                                if (9d.b("\u00e7", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47641)), (long)l4) == null) return;
                                            }
                                            catch (2Q q) {
                                                throw 9d.a(q);
                                            }
                                            callSite6 = callSite5;
                                        }
                                        catch (2Q q) {
                                            throw 9d.a(q);
                                        }
                                    }
                                    try {
                                        if (9d.b("\u00e7", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47642)), (long)l4) == null) {
                                            return;
                                        }
                                    }
                                    catch (2Q q) {
                                        throw 9d.a(q);
                                    }
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l8;
                                    callSite4 = 9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47643)), (long)l4), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47644)), (long)l4);
                                    reference var39_23 = callSite4 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 920));
                                    Object[] objectArray3 = new Object[4];
                                    objectArray3[3] = l15;
                                    objectArray3[2] = Float.valueOf((float)var39_23);
                                    objectArray3[1] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 921));
                                    objectArray3[0] = 9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47645)), (long)l4);
                                    CallSite callSite7 = 9d.b("\u00f2", (Object)n, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47646)), (long)l4);
                                    Object[] objectArray4 = new Object[4];
                                    objectArray4[3] = l14;
                                    objectArray4[2] = Float.valueOf((float)var39_23);
                                    objectArray4[1] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 922));
                                    objectArray4[0] = 9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47647)), (long)l4);
                                    CallSite callSite8 = 9d.b("\u00f2", (Object)n, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47648)), (long)l4);
                                    var42_26 = callSite7 + callSite4;
                                    var43_27 = callSite8 + callSite4;
                                    try {
                                        try {
                                            Object[] objectArray5 = new Object[6];
                                            objectArray5[5] = Float.valueOf((float)var39_23);
                                            objectArray5[4] = Float.valueOf((float)var39_23);
                                            objectArray5[3] = Float.valueOf((float)callSite8);
                                            objectArray5[2] = Float.valueOf((float)callSite7);
                                            objectArray5[1] = b;
                                            objectArray5[0] = l16;
                                            9d.b("\u00f2", (Object)n, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47649)), (long)l4);
                                            d3 = this;
                                            if (zArray != null) break block24;
                                            if (9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47650)), (long)l4), (long)l7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47651)), (long)l4) == false) break block25;
                                        }
                                        catch (2Q q) {
                                            throw 9d.a(q);
                                        }
                                        Object[] objectArray6 = new Object[3];
                                        objectArray6[2] = (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5601)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47652)) ^ l4));
                                        objectArray6[1] = l6;
                                        objectArray6[0] = 2;
                                        callSite3 = 9d.b("\u00c4", (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47653)), (long)l4);
                                        break block26;
                                    }
                                    catch (2Q q) {
                                        throw 9d.a(q);
                                    }
                                }
                                d3 = this;
                            }
                            Object[] objectArray7 = new Object[1];
                            objectArray7[0] = l5;
                            callSite3 = 9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47654)), (long)l4), (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47655)), (long)l4);
                        }
                        CallSite callSite9 = callSite3;
                        callSite2 = 9d.b("x", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47656)), (long)l4);
                        Object[] objectArray8 = new Object[2];
                        objectArray8[1] = l3;
                        objectArray8[0] = callSite9;
                        Object[] objectArray9 = new Object[2];
                        objectArray9[1] = (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5602)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47659)) ^ l4));
                        objectArray9[0] = l2;
                        Object[] objectArray10 = new Object[14];
                        objectArray10[13] = false;
                        objectArray10[12] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2678);
                        objectArray10[11] = callSite2;
                        objectArray10[10] = callSite2;
                        objectArray10[9] = 9d.b("\u00f2", (Object)9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47657)), (long)l4), (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47658)), (long)l4), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47660)), (long)l4);
                        objectArray10[8] = (double)(callSite4 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 930)));
                        objectArray10[7] = (double)(callSite4 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 929)));
                        objectArray10[6] = l;
                        objectArray10[5] = (double)(callSite4 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 928)));
                        objectArray10[4] = (double)(callSite4 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 927)));
                        objectArray10[3] = (double)(var43_27 + callSite4 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 926)));
                        objectArray10[2] = (double)(var42_26 + callSite4 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 925)));
                        objectArray10[1] = (double)(var43_27 - callSite4 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 924)));
                        objectArray10[0] = (double)(var42_26 - callSite4 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 923)));
                        9d.b("\u00c4", (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47661)), (long)l4);
                        Object[] objectArray11 = new Object[1];
                        objectArray11[0] = l8;
                        Object[] objectArray12 = new Object[5];
                        objectArray12[4] = (int)(9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47666)), (long)l4), (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47667)), (long)l4) * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 931)));
                        objectArray12[3] = (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5605)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47665)) ^ l4));
                        objectArray12[2] = (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5604)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47664)) ^ l4));
                        objectArray12[1] = (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5603)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47663)) ^ l4));
                        objectArray12[0] = l13;
                        Object[] objectArray13 = new Object[14];
                        objectArray13[13] = true;
                        objectArray13[12] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2679);
                        objectArray13[11] = callSite2;
                        objectArray13[10] = callSite2;
                        objectArray13[9] = 9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47662)), (long)l4), (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47668)), (long)l4);
                        objectArray13[8] = (double)callSite4;
                        objectArray13[7] = (double)callSite4;
                        objectArray13[6] = l;
                        objectArray13[5] = (double)callSite4;
                        objectArray13[4] = (double)callSite4;
                        objectArray13[3] = (double)(var43_27 + callSite4);
                        objectArray13[2] = (double)(var42_26 + callSite4);
                        objectArray13[1] = (double)(var43_27 - callSite4);
                        objectArray13[0] = (double)(var42_26 - callSite4);
                        9d.b("\u00c4", (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47669)), (long)l4);
                        reference var46_30 = callSite4 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 932));
                        Object[] objectArray14 = new Object[1];
                        objectArray14[0] = l12;
                        Object[] objectArray15 = new Object[6];
                        objectArray15[5] = (int)9d.b("\u00f2", (Object)9d.b("x", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47670)), (long)l4), (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47671)), (long)l4);
                        objectArray15[4] = (double)((int)var43_27 + 1);
                        objectArray15[3] = (double)((int)(var42_26 + var46_30));
                        objectArray15[2] = (double)((int)var43_27);
                        objectArray15[1] = (double)((int)(var42_26 - var46_30));
                        objectArray15[0] = l9;
                        9d.b("\u00c4", (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47672)), (long)l4);
                        Object[] objectArray16 = new Object[1];
                        objectArray16[0] = l12;
                        Object[] objectArray17 = new Object[6];
                        objectArray17[5] = (int)9d.b("\u00f2", (Object)9d.b("x", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47673)), (long)l4), (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47674)), (long)l4);
                        objectArray17[4] = (double)((int)(var43_27 + var46_30));
                        objectArray17[3] = (double)((int)var42_26 + 1);
                        objectArray17[2] = (double)((int)(var43_27 - var46_30));
                        objectArray17[1] = (double)((int)var42_26);
                        objectArray17[0] = l9;
                        9d.b("\u00c4", (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47675)), (long)l4);
                        block18: for (int i = 1; i <= 2; ++i) {
                            reference var48_33 = (callSite4 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 933))) * (float)i / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 934));
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47676)) <= l4) break block27;
                            do {
                                Object[] objectArray18 = new Object[14];
                                objectArray18[13] = false;
                                objectArray18[12] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2680);
                                objectArray18[11] = callSite2;
                                objectArray18[10] = callSite2;
                                objectArray18[9] = 9d.b("x", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47677)), (long)l4);
                                objectArray18[8] = (double)var48_33;
                                objectArray18[7] = (double)var48_33;
                                objectArray18[6] = l;
                                objectArray18[5] = (double)var48_33;
                                objectArray18[4] = (double)var48_33;
                                objectArray18[3] = (double)(var43_27 + var48_33);
                                objectArray18[2] = (double)(var42_26 + var48_33);
                                objectArray18[1] = (double)(var43_27 - var48_33);
                                objectArray18[0] = (double)(var42_26 - var48_33);
                                9d.b("\u00c4", (Object)objectArray18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47678)), (long)l4);
                                if (zArray != null) break block27;
                                if (zArray == null) continue block18;
                            } while (l4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47679)));
                            break;
                            catch (2Q q) {
                                throw 9d.a(q);
                            }
                        }
                        try {
                            9d d4 = this;
                            if (l4 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47680))) {
                                if (zArray != null) break block28;
                                Object[] objectArray19 = new Object[6];
                                objectArray19[5] = l11;
                                objectArray19[4] = callSite9;
                                objectArray19[3] = Float.valueOf((float)callSite4);
                                objectArray19[2] = Float.valueOf((float)var43_27);
                                objectArray19[1] = Float.valueOf((float)var42_26);
                                objectArray19[0] = callSite5;
                                9d.b("\u00f2", (Object)d4, (Object)objectArray19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47681)), (long)l4);
                                d4 = this;
                            }
                            Object[] objectArray20 = new Object[7];
                            objectArray20[6] = callSite9;
                            objectArray20[5] = Float.valueOf((float)callSite4);
                            objectArray20[4] = Float.valueOf((float)var43_27);
                            objectArray20[3] = l10;
                            objectArray20[2] = Float.valueOf((float)var42_26);
                            objectArray20[1] = callSite5;
                            objectArray20[0] = class_3322;
                            9d.b("\u00f2", (Object)d4, (Object)objectArray20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47682)), (long)l4);
                        }
                        catch (2Q q) {
                            throw 9d.a(q);
                        }
                    }
                    try {
                        Object object = 9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47683)), (long)l4), (long)l7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47684)), (long)l4);
                        if (l4 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47685))) {
                            if (object == false) break block29;
                            object = 2;
                        }
                        Object[] objectArray21 = new Object[3];
                        objectArray21[2] = (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5606)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47686)) ^ l4));
                        objectArray21[1] = l6;
                        objectArray21[0] = (int)object;
                        callSite = 9d.b("\u00c4", (Object)objectArray21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47687)), (long)l4);
                        break block30;
                    }
                    catch (2Q q) {
                        throw 9d.a(q);
                    }
                }
                d2 = this;
            }
            Object[] objectArray22 = new Object[1];
            objectArray22[0] = l5;
            callSite = 9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47688)), (long)l4), (Object)objectArray22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47689)), (long)l4);
        }
        CallSite callSite10 = callSite;
        Object[] objectArray23 = new Object[2];
        objectArray23[1] = l3;
        objectArray23[0] = callSite10;
        Object[] objectArray24 = new Object[2];
        objectArray24[1] = (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5607)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47692)) ^ l4));
        objectArray24[0] = l2;
        Object[] objectArray25 = new Object[14];
        objectArray25[13] = false;
        objectArray25[12] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2685);
        objectArray25[11] = callSite2;
        objectArray25[10] = callSite2;
        objectArray25[9] = 9d.b("\u00f2", (Object)9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47690)), (long)l4), (Object)objectArray23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47691)), (long)l4), (Object)objectArray24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47693)), (long)l4);
        objectArray25[8] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2684);
        objectArray25[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2683);
        objectArray25[6] = l;
        objectArray25[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2682);
        objectArray25[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2681);
        objectArray25[3] = (double)(var43_27 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 938)));
        objectArray25[2] = (double)(var42_26 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 937)));
        objectArray25[1] = (double)(var43_27 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 936)));
        objectArray25[0] = (double)(var42_26 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 935)));
        9d.b("\u00c4", (Object)objectArray25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47694)), (long)l4);
        Object[] objectArray26 = new Object[14];
        objectArray26[13] = false;
        objectArray26[12] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2690);
        objectArray26[11] = callSite2;
        objectArray26[10] = callSite2;
        objectArray26[9] = callSite10;
        objectArray26[8] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2689);
        objectArray26[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2688);
        objectArray26[6] = l;
        objectArray26[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2687);
        objectArray26[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2686);
        objectArray26[3] = (double)(var43_27 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 942)));
        objectArray26[2] = (double)(var42_26 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 941)));
        objectArray26[1] = (double)(var43_27 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 940)));
        objectArray26[0] = (double)(var42_26 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 939)));
        9d.b("\u00c4", (Object)objectArray26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47695)), (long)l4);
    }

    private void 7(Object[] objectArray) {
        float f = ((Float)objectArray[3]).floatValue();
        2l l = (2l)objectArray[4];
        class_310 class_3102 = (class_310)objectArray[0];
        float f2 = ((Float)objectArray[2]).floatValue();
        long l2 = (Long)objectArray[5];
        float f3 = ((Float)objectArray[1]).floatValue();
        long l3 = l2 = a ^ l2;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47696))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47697));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47698))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47699));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47700))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47701));
        long l7 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47702))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47703));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l5;
        objectArray2[0] = l;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5608)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47706)) ^ l2));
        objectArray3[0] = l6;
        CallSite callSite = 9d.b("\u00f2", (Object)9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47704)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47705)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47707)), (long)l2);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l7;
        9d.b("\u00f2", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47708)), (long)l2);
        float f4 = f - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 943));
        CallSite callSite2 = 9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)class_3102, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47709)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47710)), (long)l2);
        float f5 = (float)9d.b("\u00c4", (double)((double)callSite2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47711)), (long)l2);
        Object[] objectArray5 = new Object[8];
        objectArray5[7] = callSite;
        objectArray5[6] = Float.valueOf(f4);
        objectArray5[5] = Float.valueOf(f2);
        objectArray5[4] = Float.valueOf(f3);
        objectArray5[3] = l4;
        objectArray5[2] = Float.valueOf(f5);
        objectArray5[1] = Float.valueOf((float)9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47712)), (long)l2));
        objectArray5[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29456);
        9d.b("\u00c4", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47713)), (long)l2);
        Object[] objectArray6 = new Object[8];
        objectArray6[7] = 9d.b("x", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47715)), (long)l2);
        objectArray6[6] = Float.valueOf(f4);
        objectArray6[5] = Float.valueOf(f2);
        objectArray6[4] = Float.valueOf(f3);
        objectArray6[3] = l4;
        objectArray6[2] = Float.valueOf(f5 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 944)));
        objectArray6[1] = Float.valueOf((float)9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47714)), (long)l2));
        objectArray6[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29457);
        9d.b("\u00c4", (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47716)), (long)l2);
        Object[] objectArray7 = new Object[8];
        objectArray7[7] = 9d.b("x", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47718)), (long)l2);
        objectArray7[6] = Float.valueOf(f4);
        objectArray7[5] = Float.valueOf(f2);
        objectArray7[4] = Float.valueOf(f3);
        objectArray7[3] = l4;
        objectArray7[2] = Float.valueOf(f5 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 945)));
        objectArray7[1] = Float.valueOf((float)9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47717)), (long)l2));
        objectArray7[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29458);
        9d.b("\u00c4", (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47719)), (long)l2);
        Object[] objectArray8 = new Object[8];
        objectArray8[7] = 9d.b("x", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47721)), (long)l2);
        objectArray8[6] = Float.valueOf(f4);
        objectArray8[5] = Float.valueOf(f2);
        objectArray8[4] = Float.valueOf(f3);
        objectArray8[3] = l4;
        objectArray8[2] = Float.valueOf(f5 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 946)));
        objectArray8[1] = Float.valueOf((float)9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47720)), (long)l2));
        objectArray8[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29459);
        9d.b("\u00c4", (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47722)), (long)l2);
    }

    private static void 5(Object[] objectArray) {
        float f = ((Float)objectArray[5]).floatValue();
        long l = (Long)objectArray[3];
        2l l2 = (2l)objectArray[7];
        String string = (String)objectArray[0];
        float f2 = ((Float)objectArray[2]).floatValue();
        float f3 = ((Float)objectArray[4]).floatValue();
        float f4 = ((Float)objectArray[6]).floatValue();
        float f5 = ((Float)objectArray[1]).floatValue();
        long l3 = l = a ^ l;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47723))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47724));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47725))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47726));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47727))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47728));
        float f6 = f3 + (float)(9d.b("\u00c4", (double)f2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47729)), (long)l) * (double)f4);
        float f7 = f + (float)(9d.b("\u00c4", (double)f2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47730)), (long)l) * (double)f4);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l6;
        Object[] objectArray5 = new Object[6];
        objectArray5[5] = false;
        objectArray5[4] = l2;
        objectArray5[3] = l5;
        objectArray5[2] = (double)((int)((double)f7 - 9d.b("\u00f2", (Object)9d.b("\u00c4", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47732)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47733)), (long)l) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2691))));
        objectArray5[1] = (double)((int)(f6 - f5 / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 947))));
        objectArray5[0] = string;
        9d.b("\u00f2", (Object)9d.b("\u00c4", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47731)), (long)l), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47734)), (long)l);
    }

    private void 9(Object[] objectArray) {
        block4: {
            long l;
            9d d2;
            long l2;
            long l3;
            block5: {
                CallSite callSite;
                long l4;
                block6: {
                    l3 = (Long)objectArray[0];
                    long l5 = l3 = a ^ l3;
                    l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47735))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47736));
                    long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47737))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47738));
                    l2 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47739))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47740));
                    0Z[] zArray = 7G.1();
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l6;
                    callSite = 9d.b("\u00c4", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47741)), (long)l3);
                    try {
                        try {
                            if (zArray != null) break block4;
                            d2 = this;
                            l =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47742);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47743)) <= l3) break block5;
                            if (9d.b("\u00e7", (Object)d2, (long)l, (long)l3) != callSite) break block6;
                        }
                        catch (2Q q) {
                            throw 9d.a(q);
                        }
                        return;
                    }
                    catch (2Q q) {
                        throw 9d.a(q);
                    }
                }
                9d.b("F", (Object)this, (long)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47744)), (long)l3);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29460);
                objectArray4[0] = l2;
                9d.b("F", (Object)this, (float)((int)9d.b("\u00f2", (Object)9d.b("\u00c4", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47745)), (long)l3), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47746)), (long)l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47747)), (long)l3);
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l4;
                Object[] objectArray6 = new Object[2];
                objectArray6[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29461);
                objectArray6[0] = l2;
                9d.b("F", (Object)this, (float)((int)9d.b("\u00f2", (Object)9d.b("\u00c4", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47748)), (long)l3), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47749)), (long)l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47750)), (long)l3);
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l4;
                Object[] objectArray8 = new Object[2];
                objectArray8[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29462);
                objectArray8[0] = l2;
                9d.b("F", (Object)this, (float)((int)9d.b("\u00f2", (Object)9d.b("\u00c4", (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47751)), (long)l3), (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47752)), (long)l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47753)), (long)l3);
                d2 = this;
                l = l4;
            }
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l;
            Object[] objectArray10 = new Object[2];
            objectArray10[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29463);
            objectArray10[0] = l2;
            9d.b("F", (Object)d2, (float)((int)9d.b("\u00f2", (Object)9d.b("\u00c4", (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47754)), (long)l3), (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47755)), (long)l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47756)), (long)l3);
        }
    }

    private void 2(Object[] objectArray) {
        block22: {
            Object[] objectArray2;
            9d d2;
            long l;
            block30: {
                long l2;
                block31: {
                    float f = ((Float)objectArray[5]).floatValue();
                    class_310 class_3102 = (class_310)objectArray[1];
                    l = (Long)objectArray[3];
                    class_332 class_3322 = (class_332)objectArray[0];
                    2l l3 = (2l)objectArray[6];
                    float f2 = ((Float)objectArray[2]).floatValue();
                    float f3 = ((Float)objectArray[4]).floatValue();
                    long l4 = l = a ^ l;
                    long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47757))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47758));
                    l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47759))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47760));
                    long l6 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47761))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47762));
                    long l7 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47763))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47764));
                    9d d3 = this;
                    9d.b("F", (Object)d3, (int)(9d.b("\u00e7", (Object)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47765)), (long)l) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47766)), (long)l);
                    CallSite callSite = 9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)class_3102, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47767)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47768)), (long)l);
                    CallSite callSite2 = 9d.b("\u00c4", (double)((double)9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)class_3102, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47769)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47770)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47771)), (long)l);
                    CallSite callSite3 = 9d.b("\u00c4", (double)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47772)), (long)l);
                    CallSite callSite4 = 9d.b("\u00c4", (double)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47773)), (long)l);
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l6;
                    CallSite callSite5 = 9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47774)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47775)), (long)l);
                    double d4 = (double)callSite5 * (double)callSite5;
                    double d5 = (f - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 948))) / callSite5;
                    double d6 = f - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 949));
                    double d7 = d6 * d6;
                    int n = 0;
                    CallSite callSite6 = 9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)class_3102, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47776)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47777)), (long)l);
                    int n2 = 0;
                    0Z[] zArray = 7G.1();
                    while (n2 < 9d.b("\u00f2", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47778)), (long)l)) {
                        0Z[] zArray2;
                        block28: {
                            block29: {
                                block25: {
                                    reference v8;
                                    reference var44_30;
                                    reference var40_28;
                                    class_1657 class_16572;
                                    block26: {
                                        block27: {
                                            class_1657 class_16573;
                                            block23: {
                                                block24: {
                                                    class_16572 = (class_1657)9d.b("\u00f2", (Object)callSite6, (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47779)), (long)l);
                                                    try {
                                                        try {
                                                            try {
                                                                if (zArray != null) break block22;
                                                                class_16573 = class_16572;
                                                                if (zArray != null) break block23;
                                                            }
                                                            catch (2Q q) {
                                                                throw 9d.a(q);
                                                            }
                                                            if (class_16573 != 9d.b("\u00e7", (Object)class_3102, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47780)), (long)l)) break block24;
                                                            break block25;
                                                        }
                                                        catch (2Q q) {
                                                            throw 9d.a(q);
                                                        }
                                                    }
                                                    catch (2Q q) {
                                                        throw 9d.a(q);
                                                    }
                                                }
                                                class_16573 = class_16572;
                                            }
                                            CallSite callSite7 = 9d.b("\u00f2", (Object)class_16573, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47781)), (long)l);
                                            var40_28 = 9d.b("\u00e7", (Object)callSite7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47782)), (long)l) - 9d.b("\u00e7", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47783)), (long)l);
                                            reference var42_29 = 9d.b("\u00e7", (Object)callSite7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47784)), (long)l) - 9d.b("\u00e7", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47785)), (long)l);
                                            var44_30 = 9d.b("\u00e7", (Object)callSite7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47786)), (long)l) - 9d.b("\u00e7", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47787)), (long)l);
                                            try {
                                                try {
                                                    reference v7 = var40_28 * var40_28;
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47788)) >= l) {
                                                        v8 = v7 + var42_29 * var42_29;
                                                        if (zArray != null) break block26;
                                                        v7 = v8 + var44_30 * var44_30;
                                                    }
                                                    if (!(v7 > d4)) break block27;
                                                    break block25;
                                                }
                                                catch (2Q q) {
                                                    throw 9d.a(q);
                                                }
                                            }
                                            catch (2Q q) {
                                                throw 9d.a(q);
                                            }
                                        }
                                        try {
                                            ++n;
                                            zArray2 = zArray;
                                            if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47789))) break block28;
                                            if (zArray2 != null) break block29;
                                            v8 = var40_28 * callSite3 + var44_30 * callSite4;
                                        }
                                        catch (2Q q) {
                                            throw 9d.a(q);
                                        }
                                    }
                                    reference var46_31 = v8;
                                    reference var48_32 = var44_30 * callSite3 - var40_28 * callSite4;
                                    Object[] objectArray4 = new Object[4];
                                    objectArray4[3] = l7;
                                    objectArray4[2] = Float.valueOf((float)((double)f3 - var48_32 * d5));
                                    objectArray4[1] = Float.valueOf((float)((double)f2 - var46_31 * d5));
                                    objectArray4[0] = class_16572;
                                    CallSite callSite8 = 9d.b("\u00f2", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47791)), (long)l);
                                    double d8 = (double)(9d.b("\u00e7", (Object)callSite8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47792)), (long)l) - f2);
                                    double d9 = (double)(9d.b("\u00e7", (Object)callSite8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47793)), (long)l) - f3);
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47790)) >= l) {
                                        try {
                                            if (d8 * d8 + d9 * d9 <= d7) {
                                                Object[] objectArray5 = new Object[7];
                                                objectArray5[6] = l3;
                                                objectArray5[5] = l5;
                                                objectArray5[4] = Float.valueOf((float)9d.b("\u00e7", (Object)callSite8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47795)), (long)l));
                                                objectArray5[3] = Float.valueOf((float)9d.b("\u00e7", (Object)callSite8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47794)), (long)l));
                                                objectArray5[2] = class_16572;
                                                objectArray5[1] = class_3102;
                                                objectArray5[0] = class_3322;
                                                9d.b("\u00f2", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47796)), (long)l);
                                            }
                                        }
                                        catch (2Q q) {
                                            throw 9d.a(q);
                                        }
                                    }
                                }
                                ++n2;
                            }
                            zArray2 = zArray;
                        }
                        if (zArray2 == null) continue;
                    }
                    try {
                        try {
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47797)) <= l) break block22;
                            d2 = this;
                            objectArray2 = zArray;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47798)) < l) break block30;
                            if (objectArray2 != null) break block31;
                            if (9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47799)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47800)), (long)l) <= n) break block22;
                        }
                        catch (2Q q) {
                            throw 9d.a(q);
                        }
                        d2 = this;
                    }
                    catch (2Q q) {
                        throw 9d.a(q);
                    }
                }
                Object[] objectArray2 = new Object[1];
                objectArray2 = objectArray2;
                objectArray6[0] = l2;
            }
            9d.b("\u00f2", (Object)d2, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47801)), (long)l);
        }
    }

    /*
     * Unable to fully structure code
     */
    private 0V 0(Object[] var1_1) {
        block7: {
            block6: {
                block5: {
                    var6_2 = ((Float)var1_1[1]).floatValue();
                    var3_3 = ((Float)var1_1[2]).floatValue();
                    var4_4 = (Long)var1_1[3];
                    var4_4 = 9d.a ^ var4_4;
                    var7_5 = 7G.1();
                    var8_6 = 9d.b("\u00f2", (Object)((class_1657)var1_1[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47802)), (long)var4_4);
                    var9_7 = (0V)9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47803)), (long)var4_4), (Object)var8_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47804)), (long)var4_4);
                    try {
                        if (var7_5 != null) break block5;
                        v0 = var9_7;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47805)) < var4_4) ** GOTO lbl28
                        if (v0 == null) {
                        }
                        ** GOTO lbl27
                    }
                    catch (2Q v1) {
                        throw 9d.a(v1);
                    }
                    v2 = new 0V();
                    if (var4_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47806))) break block7;
                    var9_7 = v2;
                    try {
                        9d.b("F", (Object)var9_7, (float)var6_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47807)), (long)var4_4);
                        9d.b("F", (Object)var9_7, (float)var3_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47808)), (long)var4_4);
                        9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47809)), (long)var4_4), (Object)var8_6, (Object)var9_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47810)), (long)var4_4);
                        if (var7_5 == null) break block6;
lbl27:
                        // 2 sources

                        v0 = var9_7;
lbl28:
                        // 2 sources

                        v3 = new Object[3];
                        v3[2] = (double)var6_2;
                        v3[1] = (double)9d.b("\u00e7", (Object)var9_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47811)), (long)var4_4);
                        v3[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2692);
                        9d.b("F", (Object)v0, (float)((float)9d.b("\u00c4", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47812)), (long)var4_4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47813)), (long)var4_4);
                    }
                    catch (2Q v4) {
                        throw 9d.a(v4);
                    }
                }
                v5 = new Object[3];
                v5[2] = (double)var3_3;
                v5[1] = (double)9d.b("\u00e7", (Object)var9_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47814)), (long)var4_4);
                v5[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2693);
                9d.b("F", (Object)var9_7, (float)((float)9d.b("\u00c4", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47815)), (long)var4_4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47816)), (long)var4_4);
            }
            9d.b("F", (Object)var9_7, (int)9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47817)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47818)), (long)var4_4);
            v2 = var9_7;
        }
        return v2;
    }

    /*
     * Exception decompiling
     */
    private void 0(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[UNCONDITIONALDOLOOP]], but top level block is 3[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    private void 1(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        CallSite callSite3;
        class_310 class_3102;
        long l;
        class_332 class_3322;
        block11: {
            class_1657 class_16572;
            block10: {
                CallSite callSite4;
                block9: {
                    CallSite callSite5;
                    0Z[] zArray;
                    block8: {
                        class_310 class_3103;
                        block6: {
                            block7: {
                                class_3322 = (class_332)objectArray[0];
                                class_16572 = (class_1657)objectArray[2];
                                l = (Long)objectArray[5];
                                2l l2 = (2l)objectArray[6];
                                float f = ((Float)objectArray[3]).floatValue();
                                class_3102 = (class_310)objectArray[1];
                                float f2 = ((Float)objectArray[4]).floatValue();
                                long l3 = l = a ^ l;
                                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47830))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47831));
                                long l5 = l4 >>> 16;
                                int n = (int)(l4 << 48 >>> 48);
                                long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47832))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47833));
                                long l7 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47834))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47835));
                                callSite3 = 9d.b("\u00c4", (float)(f - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 950))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47836)), (long)l);
                                callSite2 = 9d.b("\u00c4", (float)(f2 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 951))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47837)), (long)l);
                                zArray = 7G.1();
                                try {
                                    try {
                                        Object[] objectArray2 = new Object[2];
                                        objectArray2[1] = l6;
                                        objectArray2[0] = l2;
                                        Object[] objectArray3 = new Object[2];
                                        objectArray3[1] = (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5609)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47840)) ^ l));
                                        objectArray3[0] = l7;
                                        Object[] objectArray4 = new Object[8];
                                        objectArray4[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2694);
                                        objectArray4[6] = (double)(callSite2 + 9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5611)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47843)) ^ l)));
                                        objectArray4[5] = (int)((short)n);
                                        objectArray4[4] = (double)(callSite3 + 9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5610)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47842)) ^ l)));
                                        objectArray4[3] = (double)(callSite2 - 2);
                                        objectArray4[2] = l5;
                                        objectArray4[1] = (double)(callSite3 - 2);
                                        objectArray4[0] = 9d.b("\u00f2", (Object)9d.b("\u00f2", (Object)9d.b("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47838)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47839)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47841)), (long)l);
                                        9d.b("\u00c4", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47844)), (long)l);
                                        Object[] objectArray5 = new Object[8];
                                        objectArray5[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2695);
                                        objectArray5[6] = (double)(callSite2 + 9d.a("m", (int)246, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47847)) ^ l)));
                                        objectArray5[5] = (int)((short)n);
                                        objectArray5[4] = (double)(callSite3 + 9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5612)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47846)) ^ l)));
                                        objectArray5[3] = (double)(callSite2 - true);
                                        objectArray5[2] = l5;
                                        objectArray5[1] = (double)(callSite3 - true);
                                        objectArray5[0] = 9d.b("x", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47845)), (long)l);
                                        9d.b("\u00c4", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47848)), (long)l);
                                        class_3103 = class_3102;
                                        if (zArray != null) break block6;
                                        if (9d.b("\u00f2", (Object)class_3103, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47849)), (long)l) != null) break block7;
                                    }
                                    catch (2Q q) {
                                        throw 9d.a(q);
                                    }
                                    callSite5 = null;
                                    break block8;
                                }
                                catch (2Q q) {
                                    throw 9d.a(q);
                                }
                            }
                            class_3103 = class_3102;
                        }
                        callSite5 = 9d.b("\u00f2", (Object)9d.b("\u00f2", (Object)class_3103, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47850)), (long)l), (Object)9d.b("\u00f2", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47851)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47852)), (long)l);
                    }
                    CallSite callSite6 = callSite5;
                    try {
                        callSite4 = callSite6;
                        if (zArray != null) break block9;
                        if (callSite4 == null) break block10;
                    }
                    catch (2Q q) {
                        throw 9d.a(q);
                    }
                    callSite4 = callSite6;
                }
                callSite = 9d.b("\u00f2", (Object)9d.b("\u00f2", (Object)9d.b("\u00f2", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47853)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47854)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47855)), (long)l);
                break block11;
            }
            callSite = 9d.b("\u00f2", (Object)9d.b("\u00f2", (Object)9d.b("\u00c4", (Object)9d.b("\u00f2", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47856)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47857)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47858)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47859)), (long)l);
        }
        CallSite callSite7 = callSite;
        double d2 = (double)9d.b("\u00f2", (Object)9d.b("\u00f2", (Object)class_3102, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47860)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47861)), (long)l);
        9d.b("\u00f2", (Object)9d.b("\u00f2", (Object)class_3322, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47862)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47863)), (long)l);
        9d.b("\u00f2", (Object)9d.b("\u00f2", (Object)class_3322, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47864)), (long)l), (float)((float)((double)callSite3 / d2)), (float)((float)((double)callSite2 / d2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47865)), (long)l);
        9d.b("\u00f2", (Object)9d.b("\u00f2", (Object)class_3322, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47866)), (long)l), (float)((float)(( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2696)) / d2)), (float)((float)(( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9d.class, 2697)) / d2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47867)), (long)l);
        9d.b("\u00f2", (Object)class_3322, (Object)9d.b("x", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47868)), (long)l), (Object)callSite7, (int)0, (int)0, (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 952)), (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 953)), (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5613)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47869)) ^ l)), (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5614)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47870)) ^ l)), (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5615)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47871)) ^ l)), (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5616)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47872)) ^ l)), (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5617)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47873)) ^ l)), (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5618)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47874)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47875)), (long)l);
        9d.b("\u00f2", (Object)class_3322, (Object)9d.b("x", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47876)), (long)l), (Object)callSite7, (int)0, (int)0, (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 954)), (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 9d.class, 955)), (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5619)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47877)) ^ l)), (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5620)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47878)) ^ l)), (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5621)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47879)) ^ l)), (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5622)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47880)) ^ l)), (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5623)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47881)) ^ l)), (int)9d.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5624)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47882)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47883)), (long)l);
        9d.b("\u00f2", (Object)9d.b("\u00f2", (Object)class_3322, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47884)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47885)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block15: {
            block13: {
                block12: {
                    block14: {
                        9d.a = dev.krypton.d.a(6337005620214021387L, -2681032458740351377L, MethodHandles.lookup().lookupClass()).a(201338110777235L);
                        var19 = 9d.a ^ 82149780387572L;
                        var21_1 = (var19 ^ -7059356659711809181L) & 7000064795133344621L;
                        9d.g = new Object[165];
                        9d.h = new String[165];
                        9d.a();
                        var16_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var19 >>> 56);
                        for (var17_3 = 1; var17_3 < 8; ++var17_3) {
                            v2 = v2;
                            v2[var17_3] = (byte)(var19 << var17_3 * 8 >>> 56);
                        }
                        break block14;
lbl18:
                        // 1 sources

                        while (true) {
                            continue;
                            break;
                        }
                    }
                    var16_2.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var18_4 = var16_2.doFinal("\u00ce\u00e6x\u00a2\u00dc\u001c\u00c7\u008b".getBytes("ISO-8859-1"));
                    ** while (true)
                    9d.b = 9d.a(var18_4).intern();
                    9d.e = new HashMap<K, V>(13);
                    var5_5 = Cipher.getInstance("DES/CBC/NoPadding");
                    v3 = SecretKeyFactory.getInstance("DES");
                    v4 = new byte[8];
                    v5 = v4;
                    v4[0] = (byte)(var19 >>> 56);
                    for (var6_6 = 1; var6_6 < 8; ++var6_6) {
                        v5 = v5;
                        v5[var6_6] = (byte)(var19 << var6_6 * 8 >>> 56);
                    }
                    var5_5.init(2, (Key)v3.generateSecret(new DESKeySpec(v5)), new IvParameterSpec(new byte[8]));
                    var11_7 = new long[25];
                    var8_8 = 0;
                    var9_9 = "\u00ea6\u00de\b)\u00a0\u00b1nga\u0084\u00a3\f:6\u00aa\u00a5\u00f2\u000e\u00e9~R\u0085\u000b\u007f\u001e\u00a9\u0004\u00d8\u0007\u00bc\u000b\u00a6,\u00c5\u00c9\u00e7\u00fd\u00f4\u00bf\u0007\u00a7.\u00ed\u00d9\u000eQ\u00ab\u0080K\u0082\u00ea8\u00ba\u00f6\"n\u0016\u0013|\u00cfz\u00b6U/]*B\u001cN\u00a5\u00c2\u00fc\u00e8\u00f0\u0007\u00ed\u00c0\u000f\u00d2\u0081S\u00be?\u00c5\u00a3\u00be-F\f\u0016<fn\u00ae\u009fZe\u00e6H\u00d4\u00f5\r^\u00b2\u0096\u00e3\u00f3\u001f\u00c6s\u0090\u009awa)B\u00a8\u0090\u00fd\u00bb\u00ebC\u00e5_}\u00e1\u00a5KXdk\u001a\\\u00a9_\u00b6\u00c9`\f\u00f7\u00d5\u00daw\u00dd\u0005\u001cT\u0006L#\u008b\u00fd\u00d9\u00e4\u00c0\u0086\"U\u00f2P~\u00fe!\u0019\u00a5#u\u00a6\u00c4#0\u00d3\u00f4\u00d8p\u00b4\u00bc\u00f0\u00b9\u0091\u00eco\u00ea";
                    var10_10 = "\u00ea6\u00de\b)\u00a0\u00b1nga\u0084\u00a3\f:6\u00aa\u00a5\u00f2\u000e\u00e9~R\u0085\u000b\u007f\u001e\u00a9\u0004\u00d8\u0007\u00bc\u000b\u00a6,\u00c5\u00c9\u00e7\u00fd\u00f4\u00bf\u0007\u00a7.\u00ed\u00d9\u000eQ\u00ab\u0080K\u0082\u00ea8\u00ba\u00f6\"n\u0016\u0013|\u00cfz\u00b6U/]*B\u001cN\u00a5\u00c2\u00fc\u00e8\u00f0\u0007\u00ed\u00c0\u000f\u00d2\u0081S\u00be?\u00c5\u00a3\u00be-F\f\u0016<fn\u00ae\u009fZe\u00e6H\u00d4\u00f5\r^\u00b2\u0096\u00e3\u00f3\u001f\u00c6s\u0090\u009awa)B\u00a8\u0090\u00fd\u00bb\u00ebC\u00e5_}\u00e1\u00a5KXdk\u001a\\\u00a9_\u00b6\u00c9`\f\u00f7\u00d5\u00daw\u00dd\u0005\u001cT\u0006L#\u008b\u00fd\u00d9\u00e4\u00c0\u0086\"U\u00f2P~\u00fe!\u0019\u00a5#u\u00a6\u00c4#0\u00d3\u00f4\u00d8p\u00b4\u00bc\u00f0\u00b9\u0091\u00eco\u00ea".length();
                    var7_11 = 0;
                    while (true) {
                        var12_12 = var9_9.substring(var7_11, var7_11 += 8).getBytes("ISO-8859-1");
                        v6 = var11_7;
                        v7 = var8_8++;
                        v8 = ((long)var12_12[0] & 255L) << 56 | ((long)var12_12[1] & 255L) << 48 | ((long)var12_12[2] & 255L) << 40 | ((long)var12_12[3] & 255L) << 32 | ((long)var12_12[4] & 255L) << 24 | ((long)var12_12[5] & 255L) << 16 | ((long)var12_12[6] & 255L) << 8 | (long)var12_12[7] & 255L;
                        v9 = -1;
                        break block12;
                        break;
                    }
lbl49:
                    // 1 sources

                    while (true) {
                        v6[v7] = v10;
                        if (var7_11 < var10_10) ** continue;
                        var9_9 = "\u00f2\u00f5\u00de\u001a\u00e1\u00cf\u00e3b|\u00f9\u000f\u0080\u0007\u0000\u00b5\u008f";
                        var10_10 = "\u00f2\u00f5\u00de\u001a\u00e1\u00cf\u00e3b|\u00f9\u000f\u0080\u0007\u0000\u00b5\u008f".length();
                        var7_11 = 0;
                        while (true) {
                            var12_12 = var9_9.substring(var7_11, var7_11 += 8).getBytes("ISO-8859-1");
                            v6 = var11_7;
                            v7 = var8_8++;
                            v8 = ((long)var12_12[0] & 255L) << 56 | ((long)var12_12[1] & 255L) << 48 | ((long)var12_12[2] & 255L) << 40 | ((long)var12_12[3] & 255L) << 32 | ((long)var12_12[4] & 255L) << 24 | ((long)var12_12[5] & 255L) << 16 | ((long)var12_12[6] & 255L) << 8 | (long)var12_12[7] & 255L;
                            v9 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl62:
                    // 1 sources

                    while (true) {
                        v6[v7] = v10;
                        if (var7_11 < var10_10) ** continue;
                        break block13;
                        break;
                    }
                }
                var13_13 = v8;
                var15_14 = var5_5.doFinal(new byte[]{(byte)(var13_13 >>> 56), (byte)(var13_13 >>> 48), (byte)(var13_13 >>> 40), (byte)(var13_13 >>> 32), (byte)(var13_13 >>> 24), (byte)(var13_13 >>> 16), (byte)(var13_13 >>> 8), (byte)var13_13});
                v10 = ((long)var15_14[0] & 255L) << 56 | ((long)var15_14[1] & 255L) << 48 | ((long)var15_14[2] & 255L) << 40 | ((long)var15_14[3] & 255L) << 32 | ((long)var15_14[4] & 255L) << 24 | ((long)var15_14[5] & 255L) << 16 | ((long)var15_14[6] & 255L) << 8 | (long)var15_14[7] & 255L;
                switch (v9) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl75:
                    // 1 sources

                    ** continue;
                }
            }
            9d.c = var11_7;
            9d.d = new Integer[25];
            var0_15 = Cipher.getInstance("DES/CBC/NoPadding");
            v11 = SecretKeyFactory.getInstance("DES");
            v12 = new byte[8];
            v13 = v12;
            v12[0] = (byte)(var19 >>> 56);
            for (var1_16 = 1; var1_16 < 8; ++var1_16) {
                v13 = v13;
                v13[var1_16] = (byte)(var19 << var1_16 * 8 >>> 56);
            }
            break block15;
lbl89:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_15.init(2, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
        var2_17 = -366698433699168845L;
        var4_18 = var0_15.doFinal(new byte[]{(byte)(var2_17 >>> 56), (byte)(var2_17 >>> 48), (byte)(var2_17 >>> 40), (byte)(var2_17 >>> 32), (byte)(var2_17 >>> 24), (byte)(var2_17 >>> 16), (byte)(var2_17 >>> 8), (byte)var2_17});
        ** while (true)
        9d.f = ((long)var4_18[0] & 255L) << 56 | ((long)var4_18[1] & 255L) << 48 | ((long)var4_18[2] & 255L) << 40 | ((long)var4_18[3] & 255L) << 32 | ((long)var4_18[4] & 255L) << 24 | ((long)var4_18[5] & 255L) << 16 | ((long)var4_18[6] & 255L) << 8 | (long)var4_18[7] & 255L;
        9d.4b = new 2l((int)9d.a("m", (int)27910, (long)(5862776745600287358L ^ var19)), (int)9d.a("m", (int)14106, (long)(4530222666134345824L ^ var19)), (int)9d.a("m", (int)14106, (long)(4530222666134345824L ^ var19)), (int)9d.a("m", (int)13279, (long)(4211416468371102880L ^ var19)), var21_1);
        9d.4v = new 2l((int)9d.a("m", (int)14106, (long)(4530222666134345824L ^ var19)), (int)9d.a("m", (int)14106, (long)(4530222666134345824L ^ var19)), (int)9d.a("m", (int)14106, (long)(4530222666134345824L ^ var19)), (int)9d.a("m", (int)7084, (long)(9221135438502294724L ^ var19)), var21_1);
        9d.2 = new 2l((int)9d.a("m", (int)14106, (long)(4530222666134345824L ^ var19)), (int)9d.a("m", (int)14106, (long)(4530222666134345824L ^ var19)), (int)9d.a("m", (int)14106, (long)(4530222666134345824L ^ var19)), (int)9d.a("m", (int)32399, (long)(1385494731867034099L ^ var19)), var21_1);
        9d.4G = new 2l((int)9d.a("m", (int)16030, (long)(5099224255458857454L ^ var19)), (int)9d.a("m", (int)6506, (long)(2848422292003845636L ^ var19)), (int)9d.a("m", (int)1475, (long)(7984541955062000308L ^ var19)), (int)9d.a("m", (int)10032, (long)(8835737337803458629L ^ var19)), var21_1);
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5625)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47886))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5626));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29464)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29465)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29466), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5627))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5628))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5629))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9d.class, 5630));
            9d.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 9d.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29467)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29468)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29469)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (h[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 20;
            case 1 -> 62;
            case 2 -> 45;
            case 3 -> 0;
            case 4 -> 10;
            case 5 -> 32;
            case 6 -> 7;
            case 7 -> 61;
            case 8 -> 12;
            case 9 -> 2;
            case 10 -> 56;
            case 11 -> 17;
            case 12 -> 49;
            case 13 -> 37;
            case 14 -> 15;
            case 15 -> 58;
            case 16 -> 35;
            case 17 -> 63;
            case 18 -> 46;
            case 19 -> 31;
            case 20 -> 13;
            case 21 -> 50;
            case 22 -> 51;
            case 23 -> 57;
            case 24 -> 27;
            case 25 -> 29;
            case 26 -> 25;
            case 27 -> 54;
            case 28 -> 39;
            case 29 -> 16;
            case 30 -> 4;
            case 31 -> 24;
            case 32 -> 1;
            case 33 -> 53;
            case 34 -> 36;
            case 35 -> 23;
            case 36 -> 34;
            case 37 -> 48;
            case 38 -> 33;
            case 39 -> 14;
            case 40 -> 47;
            case 41 -> 22;
            case 42 -> 55;
            case 43 -> 19;
            case 44 -> 40;
            case 45 -> 41;
            case 46 -> 11;
            case 47 -> 60;
            case 48 -> 28;
            case 49 -> 38;
            case 50 -> 52;
            case 51 -> 18;
            case 52 -> 8;
            case 53 -> 3;
            case 54 -> 21;
            case 55 -> 44;
            case 56 -> 43;
            case 57 -> 6;
            case 58 -> 26;
            case 59 -> 9;
            case 60 -> 5;
            case 61 -> 42;
            case 62 -> 59;
            default -> 30;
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
        9d.h[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = g;
        g[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29470);
        objectArray[1] = Float.TYPE;
        9d.h[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29471);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29472);
        objectArray[3] = Void.TYPE;
        9d.h[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29473);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29474);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29475);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29476);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29477);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29478);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29479);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29480);
        objectArray[11] = Double.TYPE;
        9d.h[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29481);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29482);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29483);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29484);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29485);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29486);
        objectArray[17] = Integer.TYPE;
        9d.h[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29487);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29488);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29489);
        objectArray[20] = Long.TYPE;
        9d.h[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29490);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29491);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29492);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29493);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29494);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29495);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29496);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29497);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29498);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29499);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29500);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29501);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29502);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29503);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29504);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29505);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29506);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29507);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29508);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29509);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29510);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29511);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29512);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29513);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29514);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29515);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29516);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29517);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29518);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29519);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29520);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29521);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29522);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29523);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29524);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29525);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29526);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29527);
        objectArray[58] = Boolean.TYPE;
        9d.h[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29528);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29529);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29530);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29531);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29532);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29533);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29534);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29535);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29536);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29537);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29538);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29539);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29540);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29541);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29542);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29543);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29544);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29545);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29546);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29547);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29548);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29549);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29550);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29551);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29552);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29553);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29554);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29555);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29556);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29557);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29558);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29559);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29560);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29561);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29562);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29563);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29564);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29565);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29566);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29567);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29568);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29569);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29570);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29571);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29572);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29573);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29574);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29575);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29576);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29577);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29578);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29579);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29580);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29581);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29582);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29583);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29584);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29585);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29586);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29587);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29588);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29589);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29590);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29591);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29592);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29593);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29594);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29595);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29596);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29597);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29598);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29599);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29600);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29601);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29602);
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29603);
        objectArray[134] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29604);
        objectArray[135] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29605);
        objectArray[136] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29606);
        objectArray[137] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29607);
        objectArray[138] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29608);
        objectArray[139] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29609);
        objectArray[140] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29610);
        objectArray[141] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29611);
        objectArray[142] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29612);
        objectArray[143] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29613);
        objectArray[144] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29614);
        objectArray[145] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29615);
        objectArray[146] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29616);
        objectArray[147] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29617);
        objectArray[148] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29618);
        objectArray[149] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29619);
        objectArray[150] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29620);
        objectArray[151] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29621);
        objectArray[152] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29622);
        objectArray[153] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29623);
        objectArray[154] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29624);
        objectArray[155] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29625);
        objectArray[156] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29626);
        objectArray[157] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29627);
        objectArray[158] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29628);
        objectArray[159] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29629);
        objectArray[160] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29630);
        objectArray[161] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29631);
        objectArray[162] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29632);
        objectArray[163] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29633);
        Object[] objectArray2 = objectArray;
        objectArray[164] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29634);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 9d.a(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                9d.g[n] = clazz = Class.forName(h[n]);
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
        Field field = 9d.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 9d.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 9d.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = 9d.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 9d.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 9d.a(clazz3, string2, clazz2)) != null) {
                    9d.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 9d.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        9d.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29635))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 9d.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47887), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29636)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 9d.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 9d.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 9d.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = h[n];
                int n3 = string2.indexOf(8);
                clazz3 = 9d.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 9d.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 9d.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        9d.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29637))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 9d.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47888), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 9d.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        9d.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29638))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 9d.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9d.class, 47889), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29639)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29640));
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
            if (c == '\u00e7' || c == 'F' || c == 'x' || c == '\u00e3') {
                field = 9d.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e7' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'F' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'x' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 9d.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f2' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00c4' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29641)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29642)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29643)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 9d.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29644)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29645)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9d.class, 29646)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(9d.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(9d.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

