/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.3_;
import dev.krypton.3h;
import dev.krypton.56;
import dev.krypton.5M;
import dev.krypton.5S;
import dev.krypton.5u;
import dev.krypton.7z;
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
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 7Z
extends 7z {
    private static final int 0;
    private final 3_ 9;
    private float 6k;
    private static final long b;
    private static final String[] f;
    private static final String[] g;
    private static final Map h;
    private static final long[] l;
    private static final Integer[] m;
    private static final Map n;
    private static final Object[] q;
    private static final String[] r;
    private static transient /* synthetic */ String DRTreKzHSp = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 7Z(int n, int n2, long l, int n3, 56 var6_5) {
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 43987))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 43988));
        int n4 = (int)(l3 >>> 32);
        int n5 = (int)(l3 << 32 >>> 48);
        int n6 = (int)(l3 << 48 >>> 48);
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 43989))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 43990));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 43991))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 43992));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 43993))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 43994));
        int n7 = (int)(l6 >>> 48);
        int n8 = (int)(l6 << 16 >>> 48);
        int n9 = (int)(l6 << 32 >>> 32);
        long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 43995))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 43996));
        super(n, n2, n3, l5, var6_5);
        this.9 = new 3_( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26822), (short)n7, (char)n8, (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5203)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 43997)) ^ l)), n9);
        7Z.f("\u00de", (Object)this, (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7Z.class, 810)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 43998)), (long)l);
        Object[] objectArray = new Object[2];
        objectArray[1] = l7;
        objectArray[0] = () -> this.7(n4, (char)n5, (short)n6);
        7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 43999)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44000)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        7Z.f("\u00f2", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44001)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    protected void 3(Object[] var1_1) {
        block9: {
            var2_2 = (Long)var1_1[0];
            v0 = var2_2;
            var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44002))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44003));
            var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44004))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44005));
            var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44006))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44007));
            var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44008))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44009));
            var13_7 = 7Z.f("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44010)), (long)var2_2)[0] + 7Z.f("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44011)), (long)var2_2)[1];
            v1 = new Object[1];
            v1[0] = var4_3;
            v2 = new Object[1];
            v2[0] = var8_5;
            var14_8 = 7Z.f("\u00f2", (Object)7Z.f("\u00f2", (Object)7Z.f("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44012)), (long)var2_2), (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44013)), (long)var2_2), (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44014)), (long)var2_2);
            var12_9 = 5S.5();
            var15_10 = 7Z.f("\u00f2", (Object)var14_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44015)), (long)var2_2);
            while (7Z.f("\u00f2", (Object)var15_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44016)), (long)var2_2) != false) {
                block8: {
                    var16_11 = (5u)7Z.f("\u00f2", (Object)var15_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44017)), (long)var2_2);
                    var17_12 = new 5M(var10_6, this, (5u)var16_11, (int)var13_7);
                    v3 = 7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44018)), (long)var2_2), (Object)var17_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44019)), (long)var2_2);
                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44020)) < var2_2) break block8;
                    v4 = var13_7;
                    if (var12_9 != null) ** GOTO lbl34
                    v3 = var13_7 = v4 + 7Z.f("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44021)), (long)var2_2)[0];
                }
                if (var12_9 == null) continue;
            }
            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44022)) < var2_2) break block9;
            var15_10 = 7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44023)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44024)), (long)var2_2);
            do {
                v4 = 7Z.f("\u00f2", (Object)var15_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44025)), (long)var2_2);
lbl34:
                // 2 sources

                if (v4 == false) break;
                var16_11 = (5M)7Z.f("\u00f2", (Object)var15_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44026)), (long)var2_2);
                v5 = new Object[2];
                v5[1] = false;
                v5[0] = var6_4;
                7Z.f("\u00f2", (Object)var16_11, (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44027)), (long)var2_2);
            } while (var12_9 == null);
        }
    }

    @Override
    protected void 6F(Object[] objectArray) {
        3h h = (3h)objectArray[0];
        long l = (Long)objectArray[3];
        long l2 = l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44028))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44029));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44030))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44031));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = 1;
        objectArray2[1] = l3;
        objectArray2[0] = (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5206)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44034)) ^ l));
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = 7Z.f("\u00e7", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44035)), (long)l);
        objectArray3[3] = 7Z.b("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5205)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44033)) ^ l));
        objectArray3[2] = 7Z.b("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5204)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44032)) ^ l));
        objectArray3[1] = l4;
        objectArray3[0] = h;
        7Z.f("\u00f2", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44036)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void 6(Object[] var1_1) {
        block2: {
            block3: {
                var6_2 = (3h)var1_1[1];
                var5_3 = (Integer)var1_1[2];
                var3_4 = (Long)var1_1[0];
                var7_5 = (Integer)var1_1[3];
                var2_6 = ((Float)var1_1[4]).floatValue();
                v0 = var3_4;
                var8_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44037))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44038));
                var10_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44039))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44040));
                var16_9 = 5S.5();
                v1 = this;
                v2 = var6_2;
                v3 = var5_3;
                if (var16_9 != null) break block3;
                var12_10 = var2_6;
                var13_11 = var7_5;
                var14_12 = v3;
                var15_13 = v2;
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44041)) < var3_4) ** GOTO lbl32
                try {
                    v4 = new Object[5];
                    v4[4] = Float.valueOf(var12_10);
                    v4[3] = var13_11;
                    v4[2] = var14_12;
                    v4[1] = var15_13;
                    v4[0] = var10_8;
                    super.6(v4);
                    if (7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44042)), (long)var3_4) == false) break block2;
                    v1 = this;
lbl32:
                    // 2 sources

                    v2 = var6_2;
                    v3 = var5_3;
                }
                catch (2Q v5) {
                    throw 7Z.b(v5);
                }
            }
            var12_10 = var2_6;
            var13_11 = var7_5;
            var14_12 = v3;
            var15_13 = v2;
            v6 = new Object[5];
            v6[4] = Float.valueOf(var12_10);
            v6[3] = var13_11;
            v6[2] = var14_12;
            v6[1] = var15_13;
            v6[0] = var8_7;
            7Z.f("\u00f2", (Object)v1, (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44043)), (long)var3_4);
        }
    }

    private void 6o(Object[] objectArray) {
        block45: {
            2l l;
            int n;
            reference var81_47;
            reference var80_46;
            CallSite callSite;
            long l2;
            long l3;
            long l4;
            3h h;
            long l5;
            block51: {
                int n2;
                block52: {
                    int n3;
                    0Z[] zArray;
                    long l6;
                    block50: {
                        block47: {
                            block49: {
                                reference v47;
                                int n4;
                                block48: {
                                    block46: {
                                        CallSite callSite2;
                                        reference var69_35;
                                        reference var68_34;
                                        reference var67_33;
                                        int n5;
                                        block44: {
                                            Object object;
                                            CallSite callSite3;
                                            reference var78_44;
                                            reference var77_43;
                                            CallSite callSite4;
                                            long l7;
                                            long l8;
                                            block43: {
                                                Object object2;
                                                block41: {
                                                    block42: {
                                                        2l l9;
                                                        reference var75_41;
                                                        reference var74_40;
                                                        CallSite callSite5;
                                                        CallSite callSite6;
                                                        long l10;
                                                        long l11;
                                                        block40: {
                                                            block39: {
                                                                2l l12;
                                                                2l l13;
                                                                2l l14;
                                                                CallSite callSite7;
                                                                CallSite callSite8;
                                                                long l15;
                                                                long l16;
                                                                long l17;
                                                                int n6;
                                                                long l18;
                                                                int n7;
                                                                int n8;
                                                                int n9;
                                                                block38: {
                                                                    block37: {
                                                                        2l l19;
                                                                        block36: {
                                                                            block35: {
                                                                                2l l20;
                                                                                float f;
                                                                                l5 = (Long)objectArray[0];
                                                                                n5 = (Integer)objectArray[2];
                                                                                n4 = (Integer)objectArray[3];
                                                                                h = (3h)objectArray[1];
                                                                                long l22 = l5 = b ^ l5;
                                                                                l22 = (l22 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44044))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44045));
                                                                                n9 = (int)(l22 >>> 56);
                                                                                n8 = (int)(l22 << 8 >>> 32);
                                                                                n7 = (int)(l22 << 40 >>> 40);
                                                                                l6 = (l21 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44046))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44047));
                                                                                l11 = (l21 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44048))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44049));
                                                                                l18 = (l21 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44050))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44051));
                                                                                long l23 = (l21 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44052))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44053));
                                                                                l10 = (l21 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44054))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44055));
                                                                                l4 = (l21 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44056))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44057));
                                                                                long l24 = (l21 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44058))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44059));
                                                                                long l25 = (l21 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44060))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44061));
                                                                                long l26 = (l21 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44062))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44063));
                                                                                n6 = (int)(l26 >>> 48);
                                                                                l17 = l26 << 16 >>> 16;
                                                                                l16 = (l21 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44064))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44065));
                                                                                l8 = (l21 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44066))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44067));
                                                                                l15 = (l21 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44068))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44069));
                                                                                long l27 = (l21 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44070))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44071));
                                                                                l3 = (l21 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44072))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44073));
                                                                                l2 = (l21 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44074))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44075));
                                                                                l7 = (l21 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44076))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44077));
                                                                                reference var61_26 = 7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44078)), (long)l5) + 7Z.f("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44079)), (long)l5)[0];
                                                                                Object[] objectArray2 = new Object[1];
                                                                                objectArray2[0] = l25;
                                                                                callSite6 = 7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44080)), (long)l5), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44081)), (long)l5);
                                                                                zArray = 5S.5();
                                                                                Object[] objectArray3 = new Object[1];
                                                                                objectArray3[0] = l23;
                                                                                callSite4 = 7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44082)), (long)l5), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44083)), (long)l5);
                                                                                try {
                                                                                    f = callSite6 != false ? ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7Z.class, 811)) : ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7Z.class, 812));
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 7Z.b(q);
                                                                                }
                                                                                float f2 = f;
                                                                                int n10 =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5207);
                                                                                Object[] objectArray4 = new Object[4];
                                                                                objectArray4[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2516);
                                                                                objectArray4[2] = l27;
                                                                                objectArray4[1] = (double)f2;
                                                                                objectArray4[0] = (double)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44084)), (long)l5);
                                                                                7Z.f("\u00de", (Object)this, (float)((float)7Z.f("\u00e7", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44085)), (long)l5)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44086)), (long)l5);
                                                                                Object[] objectArray5 = new Object[3];
                                                                                objectArray5[2] = 1;
                                                                                objectArray5[1] = l24;
                                                                                objectArray5[0] = (int)7Z.d("m", (int)n10, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44087)) ^ l5));
                                                                                callSite8 = 7Z.f("\u00e7", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44088)), (long)l5);
                                                                                callSite7 = 7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44089)), (long)l5);
                                                                                var67_33 = var61_26 + 4;
                                                                                var68_34 = 7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44090)), (long)l5) + 7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44091)), (long)l5);
                                                                                var69_35 = var61_26 + 7Z.f("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44092)), (long)l5)[1] - 4;
                                                                                try {
                                                                                    l20 = callSite6 != false ? new 2l((int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5208)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44093)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5209)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44094)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5210)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44095)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5211)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44096)) ^ l5)), l2) : new 2l((int)7Z.d("m", (int)14, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44097)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5212)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44098)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5213)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44099)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5214)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44100)) ^ l5)), l2);
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 7Z.b(q);
                                                                                }
                                                                                l14 = l20;
                                                                                try {
                                                                                    if (callSite6 == false) break block35;
                                                                                    Object[] objectArray6 = new Object[2];
                                                                                    objectArray6[1] = l17;
                                                                                    objectArray6[0] = (int)((short)n6);
                                                                                    Object[] objectArray7 = new Object[3];
                                                                                    objectArray7[2] = n7;
                                                                                    objectArray7[1] = n8;
                                                                                    objectArray7[0] = (int)((byte)n9);
                                                                                    Object[] objectArray8 = new Object[1];
                                                                                    objectArray8[0] = l18;
                                                                                    l19 = new 2l((int)7Z.f("\u00f2", (Object)callSite8, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44101)), (long)l5), (int)7Z.f("\u00f2", (Object)callSite8, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44102)), (long)l5), (int)7Z.f("\u00f2", (Object)callSite8, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44103)), (long)l5), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5215)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44104)) ^ l5)), l2);
                                                                                    break block36;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 7Z.b(q);
                                                                                }
                                                                            }
                                                                            l19 = new 2l((int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5216)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44105)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5217)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44106)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5218)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44107)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5219)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44108)) ^ l5)), l2);
                                                                        }
                                                                        l13 = l19;
                                                                        try {
                                                                            if (callSite6 == false) break block37;
                                                                            Object[] objectArray9 = new Object[2];
                                                                            objectArray9[1] = l17;
                                                                            objectArray9[0] = (int)((short)n6);
                                                                            Object[] objectArray10 = new Object[3];
                                                                            objectArray10[2] = n7;
                                                                            objectArray10[1] = n8;
                                                                            objectArray10[0] = (int)((byte)n9);
                                                                            Object[] objectArray11 = new Object[1];
                                                                            objectArray11[0] = l18;
                                                                            l12 = new 2l((int)7Z.f("\u00f2", (Object)callSite8, (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44109)), (long)l5), (int)7Z.f("\u00f2", (Object)callSite8, (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44110)), (long)l5), (int)7Z.f("\u00f2", (Object)callSite8, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44111)), (long)l5), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5220)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44112)) ^ l5)), l2);
                                                                            break block38;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 7Z.b(q);
                                                                        }
                                                                    }
                                                                    l12 = new 2l((int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5221)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44113)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5222)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44114)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5223)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44115)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5224)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44116)) ^ l5)), l2);
                                                                }
                                                                2l l28 = l12;
                                                                int n11 =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5225);
                                                                Object[] objectArray12 = new Object[7];
                                                                objectArray12[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2517);
                                                                objectArray12[5] = (double)var69_35;
                                                                objectArray12[4] = (double)(var68_34 - 4);
                                                                objectArray12[3] = (double)var67_33;
                                                                objectArray12[2] = l16;
                                                                objectArray12[1] = (double)(callSite7 + 4);
                                                                objectArray12[0] = l14;
                                                                7Z.f("\u00f2", (Object)h, (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44117)), (long)l5);
                                                                long l27 = ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44118)) ^ l5;
                                                                Object[] objectArray13 = new Object[11];
                                                                objectArray13[10] = l15;
                                                                objectArray13[9] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2522);
                                                                objectArray13[8] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2521);
                                                                objectArray13[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2520);
                                                                objectArray13[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2519);
                                                                objectArray13[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2518);
                                                                objectArray13[4] = (double)var69_35;
                                                                objectArray13[3] = (double)(var68_34 - 4);
                                                                objectArray13[2] = (double)var67_33;
                                                                objectArray13[1] = (double)(callSite7 + 4);
                                                                objectArray13[0] = l13;
                                                                7Z.f("\u00f2", (Object)h, (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44119)), (long)l5);
                                                                callSite5 = 7Z.d("m", (int)n11, (long)l27);
                                                                var74_40 = callSite7 + 7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5226)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44120)) ^ l5));
                                                                var75_41 = var67_33 + (var69_35 - var67_33) / 2 - callSite5 / 2;
                                                                try {
                                                                    if (callSite6 == false) break block39;
                                                                    Object[] objectArray14 = new Object[2];
                                                                    objectArray14[1] = l17;
                                                                    objectArray14[0] = (int)((short)n6);
                                                                    Object[] objectArray15 = new Object[3];
                                                                    objectArray15[2] = n7;
                                                                    objectArray15[1] = n8;
                                                                    objectArray15[0] = (int)((byte)n9);
                                                                    Object[] objectArray16 = new Object[1];
                                                                    objectArray16[0] = l18;
                                                                    l9 = new 2l((int)7Z.f("\u00f2", (Object)callSite8, (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44121)), (long)l5), (int)7Z.f("\u00f2", (Object)callSite8, (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44122)), (long)l5), (int)7Z.f("\u00f2", (Object)callSite8, (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44123)), (long)l5), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5227)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44124)) ^ l5)), l2);
                                                                    break block40;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 7Z.b(q);
                                                                }
                                                            }
                                                            l9 = new 2l((int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5228)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44125)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5229)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44126)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5230)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44127)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5231)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44128)) ^ l5)), l2);
                                                        }
                                                        2l l30 = l9;
                                                        Object[] objectArray17 = new Object[6];
                                                        objectArray17[5] = l30;
                                                        objectArray17[4] = (double)callSite5;
                                                        objectArray17[3] = (double)var75_41;
                                                        objectArray17[2] = (double)var74_40;
                                                        objectArray17[1] = 7Z.b("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5232)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44129)) ^ l5));
                                                        objectArray17[0] = l10;
                                                        7Z.f("\u00f2", (Object)h, (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44130)), (long)l5);
                                                        var77_43 = var74_40 + callSite5 + 7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5233)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44131)) ^ l5));
                                                        Object[] objectArray18 = new Object[1];
                                                        objectArray18[0] = l11;
                                                        var78_44 = var67_33 + (var69_35 - var67_33) / 2 - (int)(7Z.f("\u00f2", (Object)h, (Object)objectArray18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44132)), (long)l5) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2523)));
                                                        try {
                                                            callSite3 = 7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44133)), (long)l5);
                                                            object2 = callSite6;
                                                            if (l5 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44134))) break block41;
                                                            if (object2 == false) break block42;
                                                            object =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26823);
                                                            break block43;
                                                        }
                                                        catch (2Q q) {
                                                            throw 7Z.b(q);
                                                        }
                                                    }
                                                    object2 =  /* dynamic constant */ (Object)(Object)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5234);
                                                }
                                                object = 7Z.b("q", (int)object2, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44135)) ^ l5));
                                            }
                                            try {
                                                Object[] objectArray19 = new Object[2];
                                                objectArray19[1] = object;
                                                objectArray19[0] = l7;
                                                7Z.f("\u00f2", (Object)callSite3, (Object)objectArray19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44136)), (long)l5);
                                                Object[] objectArray20 = new Object[5];
                                                objectArray20[4] = (double)(var68_34 - var77_43 - 7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5235)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44138)) ^ l5)));
                                                objectArray20[3] = (double)var78_44;
                                                objectArray20[2] = (double)var77_43;
                                                objectArray20[1] = h;
                                                objectArray20[0] = l8;
                                                7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44137)), (long)l5), (Object)objectArray20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44139)), (long)l5);
                                                callSite2 = 7Z.f("\u00f2", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44140)), (long)l5);
                                                if (zArray != null) break block44;
                                                if (callSite2 != false) break block45;
                                            }
                                            catch (2Q q) {
                                                throw 7Z.b(q);
                                            }
                                            callSite2 = 7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5236)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44141)) ^ l5));
                                        }
                                        callSite = callSite2;
                                        var80_46 = var68_34 - callSite - 7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5237)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44142)) ^ l5));
                                        var81_47 = var67_33 + (var69_35 - var67_33) / 2 - callSite / 2;
                                        try {
                                            try {
                                                n3 = n5;
                                                if (l5 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44143)) || zArray != null) break block46;
                                                if (n3 < var80_46) break block47;
                                            }
                                            catch (2Q q) {
                                                throw 7Z.b(q);
                                            }
                                            n3 = n5;
                                        }
                                        catch (2Q q) {
                                            throw 7Z.b(q);
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                reference v44 = var80_46;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44144)) > l5) {
                                                    if (zArray != null) break block48;
                                                    v44 = v44 + callSite;
                                                }
                                                if (n3 > v44) break block47;
                                            }
                                            catch (2Q q) {
                                                throw 7Z.b(q);
                                            }
                                            n3 = n4;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44145)) <= l5 || zArray != null) break block49;
                                        }
                                        catch (2Q q) {
                                            throw 7Z.b(q);
                                        }
                                        v47 = var81_47;
                                    }
                                    catch (2Q q) {
                                        throw 7Z.b(q);
                                    }
                                }
                                if (n3 < v47) break block47;
                                n3 = n4;
                            }
                            try {
                                try {
                                    if (zArray != null) break block50;
                                    if (n3 > var81_47 + callSite) break block47;
                                }
                                catch (2Q q) {
                                    throw 7Z.b(q);
                                }
                                n3 = 1;
                                break block50;
                            }
                            catch (2Q q) {
                                throw 7Z.b(q);
                            }
                        }
                        n3 = 0;
                    }
                    n2 = n3;
                    try {
                        n = n2;
                        if (l5 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44146)) || zArray != null) break block51;
                        if (n == 0) break block52;
                    }
                    catch (2Q q) {
                        throw 7Z.b(q);
                    }
                    double d2 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2527);
                    double d3 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2526);
                    double d4 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2525);
                    double d5 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2524);
                    double d6 = (double)(var81_47 + callSite + 2);
                    double d7 = (double)(var80_46 + callSite + 2);
                    double d8 = (double)(var81_47 - 2);
                    double d9 = (double)(var80_46 - 2);
                    2l l31 = new 2l((int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5238)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44147)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5239)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44148)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5240)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44149)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5241)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44150)) ^ l5)), l2);
                    Object[] objectArray21 = new Object[10];
                    objectArray21[9] = d2;
                    objectArray21[8] = d3;
                    objectArray21[7] = d4;
                    objectArray21[6] = d5;
                    objectArray21[5] = d6;
                    objectArray21[4] = d7;
                    objectArray21[3] = d8;
                    objectArray21[2] = d9;
                    objectArray21[1] = l31;
                    objectArray21[0] = l6;
                    7Z.f("\u00f2", (Object)h, (Object)objectArray21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44151)), (long)l5);
                }
                n = n2;
            }
            try {
                l = n != 0 ? new 2l((int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5242)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44152)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5243)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44153)) ^ l5)), l3, (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5244)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44154)) ^ l5))) : new 2l((int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5245)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44155)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5246)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44156)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5247)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44157)) ^ l5)), (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5248)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44158)) ^ l5)), l2);
            }
            catch (2Q q) {
                throw 7Z.b(q);
            }
            2l l32 = l;
            double d10 = (double)var80_46 + (double)callSite / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2528));
            double d11 = (double)var81_47 + (double)callSite / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2529));
            Object[] objectArray22 = new Object[6];
            objectArray22[5] = l32;
            objectArray22[4] = l4;
            objectArray22[3] = d11 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2533));
            objectArray22[2] = d10 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2532));
            objectArray22[1] = d11 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2531));
            objectArray22[0] = d10 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2530));
            7Z.f("\u00f2", (Object)h, (Object)objectArray22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44159)), (long)l5);
            Object[] objectArray23 = new Object[6];
            objectArray23[5] = l32;
            objectArray23[4] = l4;
            objectArray23[3] = d11 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2537));
            objectArray23[2] = d10 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2536));
            objectArray23[1] = d11 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2535));
            objectArray23[0] = d10 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7Z.class, 2534));
            7Z.f("\u00f2", (Object)h, (Object)objectArray23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44160)), (long)l5);
        }
    }

    @Override
    public 2l 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44161))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44162));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = n;
        objectArray2[1] = l2;
        objectArray2[0] = (int)7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5249)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44163)) ^ l));
        return 7Z.f("\u00e7", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44164)), (long)l);
    }

    @Override
    public int 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        return (int)7Z.f("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44165)), (long)l)[0];
    }

    @Override
    protected int 8(Object[] objectArray) {
        long l = (Long)objectArray[0];
        return (int)(7Z.f("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44166)), (long)l)[0] + 7Z.f("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44167)), (long)l)[1]);
    }

    /*
     * WARNING - void declaration
     */
    private void 7(int n, char c, short s) {
        Object object;
        CallSite callSite;
        0Z[] zArray;
        long l;
        long l2;
        long l3;
        block13: {
            block14: {
                long l4 = l3 = ((long)n << 32 | (long)c << 48 >>> 32 | (long)s << 48 >>> 48) ^ b;
                l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44168))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44169));
                l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44170))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44171));
                long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44172))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44173));
                zArray = 5S.5();
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                callSite = 7Z.f("\u00f2", (Object)7Z.f("\u00f2", (Object)7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44174)), (long)l3), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44175)), (long)l3), (Object)7Z.f("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44176)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44177)), (long)l3), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26824)), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26825)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44178)), (long)l3);
                try {
                    object = 7Z.f("\u00f2", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44179)), (long)l3);
                    if (zArray != null) break block13;
                    if (object == false) break block14;
                }
                catch (2Q q) {
                    throw 7Z.b(q);
                }
                CallSite callSite2 = 7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44180)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44181)), (long)l3);
                while (7Z.f("\u00f2", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44182)), (long)l3) != false) {
                    5M callSite3 = (5M)((Object)7Z.f("\u00f2", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44183)), (long)l3));
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = false;
                    objectArray2[0] = l2;
                    7Z.f("\u00f2", (Object)callSite3, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44184)), (long)l3);
                    if (zArray == null) continue;
                }
                return;
            }
            object = false;
        }
        CallSite callSite2 = object;
        CallSite callSite3 = 7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44185)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44186)), (long)l3);
        while (true) {
            if (7Z.f("\u00f2", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44187)), (long)l3) != false) {
                void var14_12;
                5M m;
                block17: {
                    0Z[] zArray2;
                    block15: {
                        block16: {
                            m = (5M)((Object)7Z.f("\u00f2", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44188)), (long)l3));
                            try {
                                try {
                                    zArray2 = zArray;
                                    if (s <= 0) break block15;
                                    if (zArray2 != null) break block16;
                                    if (var14_12 < 7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5250)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44189)) ^ l3))) break block17;
                                }
                                catch (2Q q) {
                                    throw 7Z.b(q);
                                }
                                Object[] objectArray = new Object[2];
                                objectArray[1] = false;
                                objectArray[0] = l2;
                                7Z.f("\u00f2", (Object)m, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44190)), (long)l3);
                            }
                            catch (2Q q) {
                                throw 7Z.b(q);
                            }
                        }
                        zArray2 = zArray;
                    }
                    if (zArray2 == null) continue;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                CallSite callSite4 = 7Z.f("\u00f2", (Object)7Z.f("\u00f2", (Object)7Z.f("\u00f2", (Object)m, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44191)), (long)l3), (Object)7Z.f("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44192)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44193)), (long)l3), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26826)), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26827)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44194)), (long)l3);
                CallSite callSite5 = 7Z.f("\u00f2", (Object)callSite4, (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44195)), (long)l3);
                if (c > '\u0000') {
                    try {
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = (boolean)callSite5;
                        objectArray3[0] = l2;
                        7Z.f("\u00f2", (Object)m, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44196)), (long)l3);
                        if (callSite5 != false) {
                            ++var14_12;
                        }
                    }
                    catch (2Q q) {
                        throw 7Z.b(q);
                    }
                }
                if (zArray == null) continue;
            }
            if (n > 0) break;
        }
    }

    public boolean 9(Object[] objectArray) {
        Object object;
        block14: {
            long l;
            class_11908 class_119082;
            long l2;
            block15: {
                Object object2;
                block12: {
                    l2 = (Long)objectArray[1];
                    class_119082 = (class_11908)objectArray[0];
                    long l3 = l2 = b ^ l2;
                    long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44197))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44198));
                    l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44199))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44200));
                    0Z[] zArray = 5S.5();
                    try {
                        block13: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                object2 = 7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44201)), (long)l2);
                                                if (zArray != null) break block12;
                                                if (object2 == false) break block13;
                                            }
                                            catch (2Q q) {
                                                throw 7Z.b(q);
                                            }
                                            Object[] objectArray2 = new Object[1];
                                            objectArray2[0] = l4;
                                            object2 = 7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44202)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44203)), (long)l2);
                                            if (zArray != null) break block12;
                                        }
                                        catch (2Q q) {
                                            throw 7Z.b(q);
                                        }
                                        if (object2 == false) break block13;
                                    }
                                    catch (2Q q) {
                                        throw 7Z.b(q);
                                    }
                                    object = 7Z.f("\u00f2", (Object)class_119082, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44204)), (long)l2);
                                    if (zArray != null) break block14;
                                }
                                catch (2Q q) {
                                    throw 7Z.b(q);
                                }
                                if (object != 7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5251)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44205)) ^ l2))) break block15;
                            }
                            catch (2Q q) {
                                throw 7Z.b(q);
                            }
                        }
                        object2 = false;
                    }
                    catch (2Q q) {
                        throw 7Z.b(q);
                    }
                }
                return (boolean)object2;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = class_119082;
            objectArray3[0] = l;
            7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44206)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44207)), (long)l2);
            object = true;
        }
        return (boolean)object;
    }

    @Override
    public void 6e(Object[] objectArray) {
        long l = (Long)objectArray[1];
        class_11908 class_119082 = (class_11908)objectArray[0];
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44208))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44209));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = class_119082;
        super.6e(objectArray2);
    }

    public void 9q(Object[] objectArray) {
        block26: {
            CallSite callSite;
            0Z[] zArray;
            int n;
            int n2;
            class_11905 class_119052;
            long l;
            block27: {
                7Z z;
                long l2;
                block25: {
                    l = (Long)objectArray[1];
                    class_119052 = (class_11905)objectArray[0];
                    long l3 = l = b ^ l;
                    l2 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44210))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44211));
                    long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44212))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44213));
                    n2 = (int)(l4 >>> 32);
                    n = (int)(l4 << 32 >>> 32);
                    zArray = 5S.5();
                    try {
                        try {
                            z = this;
                            if (zArray != null) break block25;
                            if (7Z.f("\u00cf", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44214)), (long)l) == false) break block26;
                        }
                        catch (2Q q) {
                            throw 7Z.b(q);
                        }
                        z = this;
                    }
                    catch (2Q q) {
                        throw 7Z.b(q);
                    }
                }
                try {
                    try {
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l2;
                        callSite = 7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44215)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44216)), (long)l);
                        if (zArray != null) break block27;
                        if (callSite == false) break block26;
                    }
                    catch (2Q q) {
                        throw 7Z.b(q);
                    }
                    callSite = 7Z.f("\u00f2", (Object)class_119052, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44217)), (long)l);
                }
                catch (2Q q) {
                    throw 7Z.b(q);
                }
            }
            CallSite callSite2 = callSite;
            try {
                CallSite callSite3;
                block28: {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                callSite3 = callSite2;
                                                if (l <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44218))) {
                                                    if (zArray != null) break block26;
                                                    callSite3 = 7Z.f("\u00e7", (int)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44219)), (long)l);
                                                }
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44220)) <= l) break block26;
                                                if (callSite3 != false) break block28;
                                            }
                                            catch (2Q q) {
                                                throw 7Z.b(q);
                                            }
                                            callSite3 = callSite2;
                                            if (zArray != null) break block26;
                                        }
                                        catch (2Q q) {
                                            throw 7Z.b(q);
                                        }
                                        if (callSite3 == 7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5252)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44221)) ^ l))) break block28;
                                    }
                                    catch (2Q q) {
                                        throw 7Z.b(q);
                                    }
                                    callSite3 = callSite2;
                                    if (zArray != null) break block26;
                                }
                                catch (2Q q) {
                                    throw 7Z.b(q);
                                }
                                if (callSite3 == 7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5253)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44222)) ^ l))) break block28;
                            }
                            catch (2Q q) {
                                throw 7Z.b(q);
                            }
                            callSite3 = callSite2;
                            if (zArray != null) break block26;
                        }
                        catch (2Q q) {
                            throw 7Z.b(q);
                        }
                        if (callSite3 != 7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5254)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44223)) ^ l))) break block26;
                    }
                    catch (2Q q) {
                        throw 7Z.b(q);
                    }
                }
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = n;
                objectArray3[1] = n2;
                objectArray3[0] = class_119052;
                callSite3 = 7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44224)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44225)), (long)l);
            }
            catch (2Q q) {
                throw 7Z.b(q);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void 5(Object[] var1_1) {
        block36: {
            block37: {
                block38: {
                    block35: {
                        block40: {
                            block42: {
                                block41: {
                                    block39: {
                                        block33: {
                                            block34: {
                                                var5_2 = (Boolean)var1_1[1];
                                                var3_3 = (Long)var1_1[2];
                                                var2_4 = (class_11909)var1_1[0];
                                                v0 = var3_3;
                                                var6_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44226))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44227));
                                                var8_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44228))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44229));
                                                var10_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44230))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44231));
                                                var12_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44232))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44233));
                                                var14_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44234))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44235));
                                                var16_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44236))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44237));
                                                var18_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44238))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44239));
                                                var20_12 = 5S.5();
                                                try {
                                                    try {
                                                        v1 = this;
                                                        if (var20_12 != null) break block33;
                                                        v2 = new Object[3];
                                                        v2[2] = (double)7Z.f("\u00f2", (Object)var2_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44241)), (long)var3_3);
                                                        v2[1] = (double)7Z.f("\u00f2", (Object)var2_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44240)), (long)var3_3);
                                                        v2[0] = var16_10;
                                                        if (7Z.f("\u00f2", (Object)v1, (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44242)), (long)var3_3) != false) break block34;
                                                    }
                                                    catch (2Q v3) {
                                                        throw 7Z.b(v3);
                                                    }
                                                    v4 = new Object[2];
                                                    v4[1] = var10_7;
                                                    v4[0] = false;
                                                    7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44243)), (long)var3_3), (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44244)), (long)var3_3);
                                                    return;
                                                }
                                                catch (2Q v5) {
                                                    throw 7Z.b(v5);
                                                }
                                            }
                                            v1 = this;
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (var20_12 != null) break block35;
                                                            if (7Z.f("\u00cf", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44245)), (long)var3_3) != false) {
                                                            }
                                                            ** GOTO lbl164
                                                        }
                                                        catch (2Q v6) {
                                                            throw 7Z.b(v6);
                                                        }
                                                        v1 = this;
                                                        if (var20_12 != null) break block35;
                                                    }
                                                    catch (2Q v7) {
                                                        throw 7Z.b(v7);
                                                    }
                                                    v8 = new Object[3];
                                                    v8[2] = var6_5;
                                                    v8[1] = (double)7Z.f("\u00f2", (Object)var2_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44247)), (long)var3_3);
                                                    v8[0] = (double)7Z.f("\u00f2", (Object)var2_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44246)), (long)var3_3);
                                                    if (7Z.f("\u00f2", (Object)v1, (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44248)), (long)var3_3) != false) {
                                                    }
                                                    ** GOTO lbl164
                                                }
                                                catch (2Q v9) {
                                                    throw 7Z.b(v9);
                                                }
                                                v10 = this;
                                                v11 = var20_12;
                                                if (var3_3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44249))) break block36;
                                                if (v11 != null) break block37;
                                            }
                                            catch (2Q v12) {
                                                throw 7Z.b(v12);
                                            }
                                            v13 = new Object[2];
                                            v13[1] = var10_7;
                                            v13[0] = true;
                                            7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44250)), (long)var3_3), (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44251)), (long)var3_3);
                                            v14 = new Object[3];
                                            v14[2] = var8_6;
                                            v14[1] = (double)7Z.f("\u00f2", (Object)var2_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44254)), (long)var3_3);
                                            v14[0] = (double)7Z.f("\u00f2", (Object)var2_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44253)), (long)var3_3);
                                            7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44252)), (long)var3_3), (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44255)), (long)var3_3);
                                            v15 = new Object[2];
                                            v15[1] = var10_7;
                                            v15[0] = true;
                                            7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44256)), (long)var3_3), (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44257)), (long)var3_3);
                                            v16 = new Object[1];
                                            v16[0] = var12_8;
                                            if (7Z.f("\u00f2", (Object)7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44258)), (long)var3_3), (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44259)), (long)var3_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44260)), (long)var3_3) != false) break block38;
                                        }
                                        catch (2Q v17) {
                                            throw 7Z.b(v17);
                                        }
                                        var21_13 = 7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44261)), (long)var3_3) + 7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44262)), (long)var3_3);
                                        var22_14 = 7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44263)), (long)var3_3) + 7Z.f("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44264)), (long)var3_3)[0] + 4;
                                        var23_15 = 7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44266)), (long)var3_3) + 7Z.f("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44267)), (long)var3_3)[0] + 7Z.f("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44268)), (long)var3_3)[1] - 4;
                                        var24_16 = 7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5255)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44265)) ^ var3_3));
                                        var25_17 = var21_13 - var24_16 - 7Z.d("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5256)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44269)) ^ var3_3));
                                        var26_18 = var22_14 + (var23_15 - var22_14) / 2 - var24_16 / 2;
                                        try {
                                            try {
                                                try {
                                                    v18 = 7Z.f("\u00f2", (Object)var2_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44270)), (long)var3_3);
                                                    v19 = (double)var25_17;
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44271)) <= var3_3 || var20_12 != null) break block39;
                                                    if (!(v18 >= v19)) break block40;
                                                }
                                                catch (2Q v20) {
                                                    throw 7Z.b(v20);
                                                }
                                                v18 = 7Z.f("\u00f2", (Object)var2_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44272)), (long)var3_3);
                                                v21 = var25_17;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44273)) <= var3_3 || var20_12 != null) break block41;
                                            }
                                            catch (2Q v22) {
                                                throw 7Z.b(v22);
                                            }
                                            v19 = (double)(v21 + var24_16);
                                        }
                                        catch (2Q v23) {
                                            throw 7Z.b(v23);
                                        }
                                    }
                                    try {
                                        try {
                                            if (!(v18 <= v19)) break block40;
                                            v24 = var2_4;
                                            if (var3_3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44274)) || var20_12 != null) break block42;
                                        }
                                        catch (2Q v25) {
                                            throw 7Z.b(v25);
                                        }
                                        v18 = 7Z.f("\u00f2", (Object)v24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44275)), (long)var3_3);
                                        v21 = var26_18;
                                    }
                                    catch (2Q v26) {
                                        throw 7Z.b(v26);
                                    }
                                }
                                try {
                                    if (!(v18 >= (double)v21)) break block40;
                                    v24 = var2_4;
                                }
                                catch (2Q v27) {
                                    throw 7Z.b(v27);
                                }
                            }
                            try {
                                if (7Z.f("\u00f2", (Object)v24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44276)), (long)var3_3) <= (double)(var26_18 + var24_16)) {
                                    v28 = new Object[1];
                                    v28[0] = var18_11;
                                    7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44277)), (long)var3_3), (Object)v28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44278)), (long)var3_3);
                                    return;
                                }
                            }
                            catch (2Q v29) {
                                throw 7Z.b(v29);
                            }
                        }
                        try {
                            if (var20_12 == null) break block38;
lbl164:
                            // 3 sources

                            v1 = this;
                        }
                        catch (2Q v30) {
                            throw 7Z.b(v30);
                        }
                    }
                    v31 = new Object[2];
                    v31[1] = var10_7;
                    v31[0] = false;
                    7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44279)), (long)var3_3), (Object)v31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44280)), (long)var3_3);
                }
                v10 = this;
            }
            v32 = new Object[3];
            v32[2] = var14_9;
            v32[1] = var5_2;
            v11 = v32;
            v32[0] = var2_4;
        }
        super.5(v11);
    }

    @Override
    public void 2(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44281))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44282));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44283))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44284));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        super.2(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l3;
        objectArray3[0] = true;
        7Z.f("\u00f2", (Object)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44285)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44286)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private boolean 8(Object[] var1_1) {
        block19: {
            block16: {
                block18: {
                    block17: {
                        block15: {
                            var4_2 = (Double)var1_1[1];
                            var6_3 = (Long)var1_1[2];
                            var2_4 = (Double)var1_1[0];
                            var6_3 = 7Z.b ^ var6_3;
                            var8_5 = 5S.5();
                            var9_6 = 7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44287)), (long)var6_3) + 7Z.f("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44288)), (long)var6_3)[0];
                            try {
                                try {
                                    v0 = var2_4;
                                    v1 = (double)7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44289)), (long)var6_3);
                                    if (var8_5 != null) break block15;
                                    if (!(v0 > v1)) break block16;
                                }
                                catch (2Q v2) {
                                    throw 7Z.b(v2);
                                }
                                v0 = var2_4;
                                v1 = (double)(7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44290)), (long)var6_3) + 7Z.f("\u00cf", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44291)), (long)var6_3));
                            }
                            catch (2Q v3) {
                                throw 7Z.b(v3);
                            }
                        }
                        try {
                            try {
                                v4 = var8_5;
                                if (var6_3 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44292))) {
                                    if (v4 != null) break block17;
                                    if (!(v0 < v1)) break block16;
                                }
                                ** GOTO lbl42
                            }
                            catch (2Q v5) {
                                throw 7Z.b(v5);
                            }
                            v0 = var4_2;
                            v1 = (double)var9_6;
                        }
                        catch (2Q v6) {
                            throw 7Z.b(v6);
                        }
                    }
                    try {
                        try {
                            v4 = var8_5;
lbl42:
                            // 2 sources

                            if (v4 != null) break block18;
                            if (!(v0 > v1)) break block16;
                        }
                        catch (2Q v7) {
                            throw 7Z.b(v7);
                        }
                        v0 = var4_2;
                        v1 = (double)(var9_6 + 7Z.f("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44293)), (long)var6_3)[1]);
                    }
                    catch (2Q v8) {
                        throw 7Z.b(v8);
                    }
                }
                try {
                    cfr_temp_0 = v0 - v1;
                    v9 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    if (var8_5 != null) break block19;
                    if (v9 >= 0) break block16;
                }
                catch (2Q v10) {
                    throw 7Z.b(v10);
                }
                v9 = 1;
                break block19;
            }
            v9 = 0;
        }
        return (boolean)v9;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        7Z.b = d.a(-2096939950794246123L, -7232286609290670560L, MethodHandles.lookup().lookupClass()).a(132019111158700L);
                        7Z.q = new Object[110];
                        7Z.r = new String[110];
                        7Z.b();
                        7Z.h = new HashMap<K, V>(13);
                        var11 = 7Z.b ^ 19643050158865L;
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
                        var20_3 = new String[4];
                        var18_4 = 0;
                        var17_5 = "M\u0097u\u00c4\u00f8is\u0005\u00a9\u00e1\u00b5Kx!\u00b0\u00df\u0010O\u00e9\u00ebE\u00b9||\u00d7z\u00cd\u00ea\u00df\u0003\u0003\u00e3\u00f3";
                        var19_6 = "M\u0097u\u00c4\u00f8is\u0005\u00a9\u00e1\u00b5Kx!\u00b0\u00df\u0010O\u00e9\u00ebE\u00b9||\u00d7z\u00cd\u00ea\u00df\u0003\u0003\u00e3\u00f3".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = 7Z.b(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00e5p\u00d7l\u00df2B\u0010\u00acq$\u0095Y\u00fd.\u001b\u001fFR|\u00ef\u0087<\u001eE\u008dk\u00a6M\u0090\u00af&\u00a6\u00cc\u00ce#\u007fpEM0\u00c4\u00f9\u00b4\u0011L\u00f1\u0097\u001e\u00fb \u008b%/D\u0097\u00f7\u00dfJ\u008e\u0083}\u00ce\u00a1\u009d\u00a0:\u000e&#\u00a1\u00c0C=\u0091\u00d8ryi\u001a\u009a\u001b\u00c7\u0082b\u00f9\u00ecY\t";
                            var19_6 = "\u00e5p\u00d7l\u00df2B\u0010\u00acq$\u0095Y\u00fd.\u001b\u001fFR|\u00ef\u0087<\u001eE\u008dk\u00a6M\u0090\u00af&\u00a6\u00cc\u00ce#\u007fpEM0\u00c4\u00f9\u00b4\u0011L\u00f1\u0097\u001e\u00fb \u008b%/D\u0097\u00f7\u00dfJ\u008e\u0083}\u00ce\u00a1\u009d\u00a0:\u000e&#\u00a1\u00c0C=\u0091\u00d8ryi\u001a\u009a\u001b\u00c7\u0082b\u00f9\u00ecY\t".length();
                            var16_7 = 40;
                            var15_8 = -1;
lbl37:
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
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = 7Z.b(var21_9).intern();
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
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                7Z.f = var20_3;
                7Z.g = new String[4];
                7Z.n = new HashMap<K, V>(13);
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
                var6_12 = new long[37];
                var3_13 = 0;
                var4_14 = "\u00e7\u00bd\u0007\u00a4\u00b7=;\u00ea\u00a7\u00cd\u00f8\u0001\u0080\u00c2a\u00b9\u00d7\u0090\u00e1\u0084W\u00bf\u00c2p\u00d7l\u00e0\u00d0\u0084\u00aa\u00bd\u00f3\u00b6\u00ea\u001cy\u00eew\u0011\u00a6Z\u0006\u009c\u00c4\u00ea\u00b4\u00a7Dq\u00e2g\u00ef\u00e0\u00bb\u00156\u00d6\f\u00a2wl\u008bVy\t|\u00b5\u0016\u00cc-\u00d3\u0081\u00d7\u00ba\u00c8\u00b2\u008e\u00fd\u0094\u00b940\u00d6\u00c0\u00ccX\u00f9\u008d\u00fa\f\u00d99\u00b2\f\u007f\u008a\u000f\u008clH\u0017\u00ac\u00f7J\u0019\u00c7\u00a4B;?z\u00ca#\"\u001b\u00cf\u00f13e\u0080\u0014\u00b3\u0096o|5\u00bd\u00d79\u00c7\u0091>Z\u0001\u00e6\u00fb\u00f01\u00f4\u0016\u00f8\u0087\u00e6\u00aa\u00b6\u00eb\u00b2\u00d6g\u0010\u0093=\u00ec\u00d6\u00f0\u00cc\u0014\u000f\u0096h\u009b\r\u0015\u00a3\u001eR\u00f3\u0000\u00a6\u00ccc\u0014kC\u0006\u00eeN\u0086\u00dc\u008f\u0014gg\u00cf'W\u001eT\u007f\u008c\n\u0098\u00c1\u00fe\u00f0\u00c0\u001c_r\u00cb\u00c9\u00b5Ir\u00a67K\u00bb\u001a\u0005\u00e5\u00f6\u00f5y)\u0087\u0010\u009c_\u00f86\u0014\u00f9\f)\u0089\u00fc\u000f!*\u00c2G\u00b1m\u00c6\u009d)\u00f4\u00066\u0007\u0004\u00b5:\u00a2\u00a5\u00e0!\u00fe?\u0092Ml\u000fn\u00c7\u00ccs~\u00dd\u00d4PQ\u00e1\u00dc\u0082\u00ad\u00dd8\u000b+\u00beK\u00ae\u00b05\u008e\u00ec\u0086\u008d";
                var5_15 = "\u00e7\u00bd\u0007\u00a4\u00b7=;\u00ea\u00a7\u00cd\u00f8\u0001\u0080\u00c2a\u00b9\u00d7\u0090\u00e1\u0084W\u00bf\u00c2p\u00d7l\u00e0\u00d0\u0084\u00aa\u00bd\u00f3\u00b6\u00ea\u001cy\u00eew\u0011\u00a6Z\u0006\u009c\u00c4\u00ea\u00b4\u00a7Dq\u00e2g\u00ef\u00e0\u00bb\u00156\u00d6\f\u00a2wl\u008bVy\t|\u00b5\u0016\u00cc-\u00d3\u0081\u00d7\u00ba\u00c8\u00b2\u008e\u00fd\u0094\u00b940\u00d6\u00c0\u00ccX\u00f9\u008d\u00fa\f\u00d99\u00b2\f\u007f\u008a\u000f\u008clH\u0017\u00ac\u00f7J\u0019\u00c7\u00a4B;?z\u00ca#\"\u001b\u00cf\u00f13e\u0080\u0014\u00b3\u0096o|5\u00bd\u00d79\u00c7\u0091>Z\u0001\u00e6\u00fb\u00f01\u00f4\u0016\u00f8\u0087\u00e6\u00aa\u00b6\u00eb\u00b2\u00d6g\u0010\u0093=\u00ec\u00d6\u00f0\u00cc\u0014\u000f\u0096h\u009b\r\u0015\u00a3\u001eR\u00f3\u0000\u00a6\u00ccc\u0014kC\u0006\u00eeN\u0086\u00dc\u008f\u0014gg\u00cf'W\u001eT\u007f\u008c\n\u0098\u00c1\u00fe\u00f0\u00c0\u001c_r\u00cb\u00c9\u00b5Ir\u00a67K\u00bb\u001a\u0005\u00e5\u00f6\u00f5y)\u0087\u0010\u009c_\u00f86\u0014\u00f9\f)\u0089\u00fc\u000f!*\u00c2G\u00b1m\u00c6\u009d)\u00f4\u00066\u0007\u0004\u00b5:\u00a2\u00a5\u00e0!\u00fe?\u0092Ml\u000fn\u00c7\u00ccs~\u00dd\u00d4PQ\u00e1\u00dc\u0082\u00ad\u00dd8\u000b+\u00beK\u00ae\u00b05\u008e\u00ec\u0086\u008d".length();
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
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00eeI\u00b1\u00aa\u00b9\u00ff\u0092@\u0096\u00a9\u00ff}\u0097\u00d3\u00a7\u00ca";
                    var5_15 = "\u00eeI\u00b1\u00aa\u00b9\u00ff\u0092@\u0096\u00a9\u00ff}\u0097\u00d3\u00a7\u00ca".length();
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
lbl94:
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
lbl107:
                // 1 sources

                ** continue;
            }
        }
        7Z.l = var6_12;
        7Z.m = new Integer[37];
        7Z.0 = (int)7Z.d("m", (int)229, (long)(var11 ^ 3335569030953424603L));
    }

    private static 2Q b(2Q q) {
        return q;
    }

    private static String b(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5257)) & byArray[i];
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44294))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5258));
        if (g[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])h.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26828)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26829)), new IvParameterSpec(new byte[8])};
                    h.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26830), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = f[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26831));
            7Z.g[n2] = 7Z.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 7Z.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26832)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26833)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26834)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44295))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5259));
        if (m[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = 7Z.l[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])7Z.n.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26835)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26836)), new IvParameterSpec(new byte[8])};
                    7Z.n.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26837), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5260))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5261))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5262))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7Z.class, 5263));
            7Z.m[n2] = n3;
        }
        return m[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 7Z.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26838)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26839)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26840)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (r[n3] != null) {
            return n3;
        }
        Object object = q[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 58;
            case 1 -> 7;
            case 2 -> 50;
            case 3 -> 47;
            case 4 -> 6;
            case 5 -> 3;
            case 6 -> 1;
            case 7 -> 33;
            case 8 -> 53;
            case 9 -> 16;
            case 10 -> 15;
            case 11 -> 8;
            case 12 -> 42;
            case 13 -> 63;
            case 14 -> 21;
            case 15 -> 10;
            case 16 -> 55;
            case 17 -> 29;
            case 18 -> 17;
            case 19 -> 30;
            case 20 -> 14;
            case 21 -> 45;
            case 22 -> 13;
            case 23 -> 38;
            case 24 -> 12;
            case 25 -> 11;
            case 26 -> 56;
            case 27 -> 31;
            case 28 -> 62;
            case 29 -> 44;
            case 30 -> 20;
            case 31 -> 0;
            case 32 -> 48;
            case 33 -> 59;
            case 34 -> 18;
            case 35 -> 35;
            case 36 -> 26;
            case 37 -> 41;
            case 38 -> 40;
            case 39 -> 19;
            case 40 -> 23;
            case 41 -> 2;
            case 42 -> 43;
            case 43 -> 4;
            case 44 -> 57;
            case 45 -> 46;
            case 46 -> 54;
            case 47 -> 51;
            case 48 -> 32;
            case 49 -> 36;
            case 50 -> 34;
            case 51 -> 52;
            case 52 -> 61;
            case 53 -> 25;
            case 54 -> 27;
            case 55 -> 5;
            case 56 -> 49;
            case 57 -> 60;
            case 58 -> 24;
            case 59 -> 9;
            case 60 -> 22;
            case 61 -> 39;
            case 62 -> 28;
            default -> 37;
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
        7Z.r[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = q;
        q[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26841);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26842);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26843);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26844);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26845);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26846);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26847);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26848);
        objectArray[8] = Boolean.TYPE;
        7Z.r[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26849);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26850);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26851);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26852);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26853);
        objectArray[13] = Void.TYPE;
        7Z.r[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26854);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26855);
        objectArray[15] = Float.TYPE;
        7Z.r[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26856);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26857);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26858);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26859);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26860);
        objectArray[20] = Integer.TYPE;
        7Z.r[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26861);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26862);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26863);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26864);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26865);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26866);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26867);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26868);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26869);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26870);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26871);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26872);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26873);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26874);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26875);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26876);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26877);
        objectArray[37] = Double.TYPE;
        7Z.r[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26878);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26879);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26880);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26881);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26882);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26883);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26884);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26885);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26886);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26887);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26888);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26889);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26890);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26891);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26892);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26893);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26894);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26895);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26896);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26897);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26898);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26899);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26900);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26901);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26902);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26903);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26904);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26905);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26906);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26907);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26908);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26909);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26910);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26911);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26912);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26913);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26914);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26915);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26916);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26917);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26918);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26919);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26920);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26921);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26922);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26923);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26924);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26925);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26926);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26927);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26928);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26929);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26930);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26931);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26932);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26933);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26934);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26935);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26936);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26937);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26938);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26939);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26940);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26941);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26942);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26943);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26944);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26945);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26946);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26947);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26948);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26949);
        Object[] objectArray2 = objectArray;
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26950);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 7Z.e(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                7Z.q[n] = clazz = Class.forName(r[n]);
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
        Field field = 7Z.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 7Z.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 7Z.e(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = r[n];
            int n2 = string.indexOf(8);
            Class clazz = 7Z.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 7Z.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 7Z.c(clazz3, string2, clazz2)) != null) {
                    7Z.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 7Z.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        7Z.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26951))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 7Z.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44296), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26952)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 7Z.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 7Z.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 7Z.e(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = r[n];
                int n3 = string2.indexOf(8);
                clazz3 = 7Z.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 7Z.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 7Z.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        7Z.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26953))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 7Z.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44297), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 7Z.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        7Z.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26954))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 7Z.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7Z.class, 44298), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26955)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26956));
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
            if (c == '\u00cf' || c == '\u00de' || c == '\u00f3' || c == '\u00f6') {
                field = 7Z.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cf' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 7Z.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f2' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00e7' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26957)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26958)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26959)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 7Z.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26960)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26961)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7Z.class, 26962)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(7Z.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(7Z.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(7Z.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

