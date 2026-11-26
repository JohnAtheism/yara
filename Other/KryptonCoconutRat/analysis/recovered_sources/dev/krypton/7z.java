/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.3h;
import dev.krypton.56;
import dev.krypton.5M;
import dev.krypton.5S;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11908;
import net.minecraft.class_11909;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public abstract class 7z {
    protected static final int 0;
    public List 7;
    public int 2;
    public int 6y;
    public 2l 1;
    public boolean 6X;
    public boolean 6a;
    public 56 6P;
    protected int 6I;
    private double 5;
    protected int 6b;
    protected int 8;
    protected int 9;
    protected int 67;
    protected float 6k;
    private double 6N;
    private final 2l 6;
    private int 4;
    private boolean 3;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] i;
    private static final Integer[] j;
    private static final Map k;
    private static final Object[] o;
    private static final String[] p;

    public 7z(int n, int n2, int n3, long l, 56 var6_5) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44940))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44941));
        7z.e("\u00ff", (Object)this, new ArrayList(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44942)), (long)l);
        7z.e("\u00ff", (Object)this, (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7z.class, 854)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44943)), (long)l);
        this.6 = new 2l(0, 0, 0, 0, l2);
        7z.e("\u00ff", (Object)this, (int)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5326)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44944)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44945)), (long)l);
        7z.e("\u00ff", (Object)this, (boolean)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5327)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44946)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44947)), (long)l);
        7z.e("\u00ff", (Object)this, (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44948)), (long)l);
        7z.e("\u00ff", (Object)this, (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44949)), (long)l);
        7z.e("\u00ff", (Object)this, (int)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44950)), (long)l);
        7z.e("\u00ff", (Object)this, (boolean)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5328)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44951)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44952)), (long)l);
        7z.e("\u00ff", (Object)this, (boolean)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5329)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44953)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44954)), (long)l);
        7z.e("\u00ff", (Object)this, (56)var6_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44955)), (long)l);
        7z.e("\u00ff", (Object)this, (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44956)), (long)l);
        7z.e("\u00ff", (Object)this, (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44957)), (long)l);
    }

    protected void 2w(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44958))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44959));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        7z.e("\u00f9", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44960)), (long)l);
    }

    protected abstract void 3(Object[] var1);

    protected abstract void 6F(Object[] var1);

    protected void 0(Object[] objectArray) {
        CallSite callSite;
        3h h;
        3h h2 = (3h)objectArray[0];
        long l = (Long)objectArray[1];
        String string = (String)objectArray[3];
        2l l2 = (2l)objectArray[4];
        String string2 = (String)objectArray[2];
        long l3 = l = a ^ l;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44961))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44962));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44963))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44964));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44965))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44966));
        long l7 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44967))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44968));
        long l8 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44969))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44970));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        double d2 = (double)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44971)), (long)l) + (double)7z.e("\u00f9", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44972)), (long)l) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7z.class, 2551));
        0Z[] zArray = 5S.5();
        Object[] objectArray3 = new Object[6];
        objectArray3[5] = l2;
        objectArray3[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7z.class, 2553);
        objectArray3[3] = d2 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7z.class, 2552));
        objectArray3[2] = (double)(7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44973)), (long)l) + 7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5330)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44974)) ^ l)));
        objectArray3[1] = string2;
        objectArray3[0] = l7;
        7z.e("\u00f9", (Object)h2, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44975)), (long)l);
        0Z[] zArray2 = zArray;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = (double)(7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44976)), (long)l) - 7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5331)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44977)) ^ l)));
        objectArray4[1] = string;
        objectArray4[0] = l8;
        CallSite callSite2 = 7z.e("\u00f9", (Object)h2, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44978)), (long)l);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l4;
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = (double)7z.e("\u00f9", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44982)), (long)l);
        objectArray6[1] = l5;
        objectArray6[0] = (double)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44981)), (long)l);
        Object[] objectArray7 = new Object[5];
        objectArray7[4] = 7z.e("Q", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44984)), (long)l);
        objectArray7[3] = l6;
        objectArray7[2] = (double)7z.e("\u00f9", (Object)h2, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44983)), (long)l);
        objectArray7[1] = (double)(7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44979)), (long)l) + 7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5332)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44980)) ^ l)));
        objectArray7[0] = callSite2;
        7z.e("\u00f9", (Object)h2, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44985)), (long)l);
        double d3 = (double)(7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44986)), (long)l) + 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44987)), (long)l) - 7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5333)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44988)) ^ l)));
        CallSite callSite3 = 7z.e("Q", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44989)), (long)l);
        try {
            h = h2;
            callSite = 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44990)), (long)l) != false ? 7z.a("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5334)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44991)) ^ l)) : 7z.a("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5335)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44992)) ^ l));
        }
        catch (2Q q) {
            throw 7z.a(q);
        }
        CallSite callSite4 = callSite3;
        double d4 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7z.class, 2556);
        double d5 = d2 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7z.class, 2555));
        double d6 = d3 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7z.class, 2554));
        CallSite callSite5 = callSite;
        try {
            Object[] objectArray8 = new Object[6];
            objectArray8[5] = callSite4;
            objectArray8[4] = d4;
            objectArray8[3] = d5;
            objectArray8[2] = d6;
            objectArray8[1] = callSite5;
            objectArray8[0] = l7;
            7z.e("\u00f9", (Object)h, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44993)), (long)l);
            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44994)) >= l && 0Z.5() == null) {
                5S.1(new 0Z[5]);
            }
        }
        catch (2Q q) {
            throw 7z.a(q);
        }
    }

    public abstract 2l 9(Object[] var1);

    public abstract int 9(Object[] var1);

    protected abstract int 8(Object[] var1);

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void 6(Object[] var1_1) {
        block88: {
            block87: {
                block85: {
                    block86: {
                        block84: {
                            block81: {
                                block83: {
                                    block82: {
                                        block80: {
                                            block78: {
                                                block79: {
                                                    block74: {
                                                        block75: {
                                                            block76: {
                                                                block71: {
                                                                    block72: {
                                                                        block73: {
                                                                            block70: {
                                                                                block69: {
                                                                                    block68: {
                                                                                        block67: {
                                                                                            block63: {
                                                                                                block66: {
                                                                                                    block64: {
                                                                                                        block65: {
                                                                                                            block61: {
                                                                                                                block62: {
                                                                                                                    var2_2 = (Long)var1_1[0];
                                                                                                                    var4_3 = (Integer)var1_1[2];
                                                                                                                    var7_4 = (Integer)var1_1[3];
                                                                                                                    var5_5 = (3h)var1_1[1];
                                                                                                                    var6_6 = ((Float)var1_1[4]).floatValue();
                                                                                                                    v0 = var2_2;
                                                                                                                    var8_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44995))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44996));
                                                                                                                    var10_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44997))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44998));
                                                                                                                    var12_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 44999))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45000));
                                                                                                                    var14_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45001))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45002));
                                                                                                                    var16_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45003))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45004));
                                                                                                                    var18_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45005))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45006));
                                                                                                                    var20_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45007))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45008));
                                                                                                                    var22_14 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45009))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45010));
                                                                                                                    var24_15 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45011))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45012));
                                                                                                                    var26_16 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45013))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45014));
                                                                                                                    var28_17 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45015))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45016));
                                                                                                                    var30_18 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45017))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45018));
                                                                                                                    var32_19 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45019))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45020));
                                                                                                                    var34_20 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45021))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45022));
                                                                                                                    var36_21 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45023))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45024));
                                                                                                                    var38_22 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45025))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45026));
                                                                                                                    var40_23 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45027))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45028));
                                                                                                                    var42_24 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45029))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45030));
                                                                                                                    var44_25 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45031))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45032));
                                                                                                                    var46_26 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45033))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45034));
                                                                                                                    var52_27 = 5S.5();
                                                                                                                    v1 = new Object[1];
                                                                                                                    v1[0] = var42_24;
                                                                                                                    var53_28 = 7z.e("\u00f9", (Object)7z.e("Q", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45035)), (long)var2_2), (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45036)), (long)var2_2);
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            v2 = var53_28;
                                                                                                                            if (var52_27 != null) break block61;
                                                                                                                            if (v2 == 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45037)), (long)var2_2)) break block62;
                                                                                                                        }
                                                                                                                        catch (2Q v3) {
                                                                                                                            throw 7z.a(v3);
                                                                                                                        }
                                                                                                                        7z.e("\u00ff", (Object)this, (boolean)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5336)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45038)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45039)), (long)var2_2);
                                                                                                                        7z.e("\u00ff", (Object)this, (int)var53_28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45040)), (long)var2_2);
                                                                                                                    }
                                                                                                                    catch (2Q v4) {
                                                                                                                        throw 7z.a(v4);
                                                                                                                    }
                                                                                                                }
                                                                                                                try {
                                                                                                                    v5 = this;
                                                                                                                    if (var52_27 != null) break block63;
                                                                                                                    v2 = 7z.e("y", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45041)), (long)var2_2);
                                                                                                                }
                                                                                                                catch (2Q v6) {
                                                                                                                    throw 7z.a(v6);
                                                                                                                }
                                                                                                            }
                                                                                                            if (v2 == false) break block66;
                                                                                                            var54_29 = new 2l((int)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5337)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45042)) ^ var2_2)), (int)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5338)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45043)) ^ var2_2)), (int)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5339)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45044)) ^ var2_2)), (int)var53_28, var46_26);
                                                                                                            if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45045))) break block64;
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        if (var52_27 != null) break block64;
                                                                                                                        v5 = this;
                                                                                                                        if (var2_2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45046))) {
                                                                                                                            if (7z.e("y", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45047)), (long)var2_2) != null) break block65;
                                                                                                                        }
                                                                                                                        ** GOTO lbl83
                                                                                                                    }
                                                                                                                    catch (2Q v7) {
                                                                                                                        throw 7z.a(v7);
                                                                                                                    }
                                                                                                                    7z.e("\u00ff", (Object)this, (2l)new 2l((int)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5340)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45048)) ^ var2_2)), (int)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5341)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45049)) ^ var2_2)), (int)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5342)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45050)) ^ var2_2)), (int)var53_28, var46_26), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45051)), (long)var2_2);
                                                                                                                    7z.e("\u00ff", (Object)this, (double)((double)var53_28), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45052)), (long)var2_2);
                                                                                                                    if (var52_27 == null) break block66;
                                                                                                                }
                                                                                                                catch (2Q v8) {
                                                                                                                    throw 7z.a(v8);
                                                                                                                }
                                                                                                                0Z.7(new String[5]);
                                                                                                            }
                                                                                                            catch (2Q v9) {
                                                                                                                throw 7z.a(v9);
                                                                                                            }
                                                                                                        }
                                                                                                        try {
                                                                                                            v5 = this;
lbl83:
                                                                                                            // 2 sources

                                                                                                            v10 /* !! */  = (double)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45053)), (long)var2_2);
                                                                                                            if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45054))) break block67;
                                                                                                            v11 = new Object[4];
                                                                                                            v11[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7z.class, 2557);
                                                                                                            v11[2] = var36_21;
                                                                                                            v11[1] = (double)var53_28;
                                                                                                            v11[0] = v10 /* !! */ ;
                                                                                                            v10 /* !! */  = (double)7z.e("w", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45055)), (long)var2_2);
                                                                                                            if (var52_27 != null) break block67;
                                                                                                            7z.e("\u00ff", (Object)v5, (double)v10 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45056)), (long)var2_2);
                                                                                                            v12 = new Object[2];
                                                                                                            v12[1] = (int)7z.e("w", (double)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45058)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45059)), (long)var2_2);
                                                                                                            v12[0] = var18_12;
                                                                                                            7z.e("\u00f9", (Object)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45057)), (long)var2_2), (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45060)), (long)var2_2);
                                                                                                        }
                                                                                                        catch (2Q v13) {
                                                                                                            throw 7z.a(v13);
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        v14 = this;
                                                                                                        if (var2_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45061))) {
                                                                                                            v15 = new Object[1];
                                                                                                            v15[0] = var14_10;
                                                                                                            if (7z.e("w", (int)(7z.e("\u00f9", (Object)7z.e("y", (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45062)), (long)var2_2), (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45063)), (long)var2_2) - var53_28), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45064)), (long)var2_2) >= 2) break block66;
                                                                                                            7z.e("\u00ff", (Object)this, (2l)var54_29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45065)), (long)var2_2);
                                                                                                            v14 = this;
                                                                                                        }
                                                                                                        7z.e("\u00ff", (Object)v14, (boolean)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5343)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45066)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45067)), (long)var2_2);
                                                                                                    }
                                                                                                    catch (2Q v16) {
                                                                                                        throw 7z.a(v16);
                                                                                                    }
                                                                                                }
                                                                                                v5 = this;
                                                                                            }
                                                                                            v10 /* !! */  = (double)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45068)), (long)var2_2);
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                v17 = this;
                                                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45069)) <= var2_2 || var52_27 != null) break block68;
                                                                                                v18 = new Object[3];
                                                                                                v18[2] = (double)var7_4;
                                                                                                v18[1] = var8_7;
                                                                                                v18[0] = (double)var4_3;
                                                                                                if (7z.e("\u00f9", (Object)v17, (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45070)), (long)var2_2) == false) break block69;
                                                                                            }
                                                                                            catch (2Q v19) {
                                                                                                throw 7z.a(v19);
                                                                                            }
                                                                                            v17 = this;
                                                                                        }
                                                                                        catch (2Q v20) {
                                                                                            throw 7z.a(v20);
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        if (7z.e("y", (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45071)), (long)var2_2) != false) break block69;
                                                                                        v21 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7z.class, 2558);
                                                                                        break block70;
                                                                                    }
                                                                                    catch (2Q v22) {
                                                                                        throw 7z.a(v22);
                                                                                    }
                                                                                }
                                                                                v21 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7z.class, 2559);
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    v23 = new Object[4];
                                                                                    v23[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7z.class, 2560);
                                                                                    v23[2] = var36_21;
                                                                                    v23[1] = v21;
                                                                                    v24 = v23;
                                                                                    v23[0] = v10 /* !! */ ;
                                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45072)) <= var2_2) break block71;
                                                                                    7z.e("\u00ff", (Object)v5, (float)((float)7z.e("w", (Object)v24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45073)), (long)var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45074)), (long)var2_2);
                                                                                    v5 = this;
                                                                                    if (var52_27 != null) break block72;
                                                                                    if (7z.e("y", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45075)), (long)var2_2) == false) break block73;
                                                                                }
                                                                                catch (2Q v25) {
                                                                                    throw 7z.a(v25);
                                                                                }
                                                                                v26 = new Object[2];
                                                                                v26[1] = Float.valueOf(var6_6);
                                                                                v26[0] = var26_16;
                                                                                7z.e("\u00f9", (Object)this, (Object)v26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45076)), (long)var2_2);
                                                                            }
                                                                            catch (2Q v27) {
                                                                                throw 7z.a(v27);
                                                                            }
                                                                        }
                                                                        v5 = this;
                                                                    }
                                                                    v28 = new Object[1];
                                                                    v24 = v28;
                                                                    v28[0] = var28_17;
                                                                }
                                                                var54_30 = (double)7z.e("\u00f9", (Object)v5, (Object)v24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45077)), (long)var2_2);
                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45078)) < var2_2) break block74;
                                                                try {
                                                                    if (var52_27 != null) break block74;
                                                                    v29 = this;
                                                                    if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45079))) break block75;
                                                                    if (7z.e("y", (Object)v29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45080)), (long)var2_2) == false) break block76;
                                                                }
                                                                catch (2Q v30) {
                                                                    throw 7z.a(v30);
                                                                }
                                                                v31 = new Object[1];
                                                                v31[0] = var44_25;
                                                                var54_30 = (double)7z.e("\u00f9", (Object)this, (Object)v31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45081)), (long)var2_2);
                                                                var56_31 = 7z.e("\u00f9", (Object)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45082)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45083)), (long)var2_2);
                                                                while (7z.e("\u00f9", (Object)var56_31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45084)), (long)var2_2) != false) {
                                                                    block77: {
                                                                        var57_32 = (5M)7z.e("\u00f9", (Object)var56_31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45085)), (long)var2_2);
                                                                        try {
                                                                            if (var52_27 != null) break block74;
                                                                            v32 = new Object[1];
                                                                            v32[0] = var22_14;
                                                                            if (7z.e("\u00f9", (Object)var57_32, (Object)v32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45086)), (long)var2_2) == false) break block77;
                                                                        }
                                                                        catch (2Q v33) {
                                                                            throw 7z.a(v33);
                                                                        }
                                                                        var54_30 += 7z.e("y", (Object)var57_32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45087)), (long)var2_2);
                                                                    }
                                                                    if (var52_27 == null) continue;
                                                                }
                                                            }
                                                            if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45088))) break block74;
                                                            v34 = new Object[1];
                                                            v34[0] = var28_17;
                                                            v35 = new Object[1];
                                                            v35[0] = var38_22;
                                                            var54_30 = (double)7z.e("w", (double)var54_30, (double)((double)7z.e("w", (int)7z.e("\u00f9", (Object)this, (Object)v34, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45089)), (long)var2_2), (int)(7z.e("w", (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45090)), (long)var2_2) - 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45091)), (long)var2_2) - 7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5344)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45092)) ^ var2_2))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45093)), (long)var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45094)), (long)var2_2);
                                                            v29 = this;
                                                        }
                                                        7z.e("\u00ff", (Object)v29, (double)var54_30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45095)), (long)var2_2);
                                                    }
                                                    try {
                                                        v36 = var5_5;
                                                        v37 = (double)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45096)), (long)var2_2);
                                                        v38 = (double)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45097)), (long)var2_2);
                                                        v39 = (double)(7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45098)), (long)var2_2) + 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45099)), (long)var2_2));
                                                        v40 = (double)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45100)), (long)var2_2) + var54_30;
                                                        v41 = new Object[1];
                                                        v41[0] = var10_8;
                                                        v42 = 7z.e("\u00f9", (Object)7z.e("Q", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45101)), (long)var2_2), (Object)v41, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45102)), (long)var2_2);
                                                        v43 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45103);
                                                        if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45104))) break block78;
                                                        if (7z.e("\u00f9", (Object)7z.e("Q", (long)v43, (long)var2_2), (long)var16_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45105)), (long)var2_2) == false) break block79;
                                                        v44 = new Object[1];
                                                        v44[0] = var14_10;
                                                        v45 = new Object[3];
                                                        v45[2] = (int)7z.e("\u00f9", (Object)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45107)), (long)var2_2), (Object)v44, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45108)), (long)var2_2);
                                                        v45[1] = 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45106)), (long)var2_2);
                                                        v45[0] = var40_23;
                                                        v46 = 7z.e("w", (Object)v45, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45109)), (long)var2_2);
                                                        break block80;
                                                    }
                                                    catch (2Q v47) {
                                                        throw 7z.a(v47);
                                                    }
                                                }
                                                v43 = var20_13;
                                            }
                                            v48 = new Object[1];
                                            v48[0] = v43;
                                            v46 = 7z.e("w", (Object)v48, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45110)), (long)var2_2);
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        v49 = 7z.e("\u00f9", (Object)7z.e("Q", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45111)), (long)var2_2), (long)var16_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45112)), (long)var2_2);
                                                        if (var52_27 != null) break block81;
                                                        if (v49 == false) break block82;
                                                    }
                                                    catch (2Q v50) {
                                                        throw 7z.a(v50);
                                                    }
                                                    v51 = this;
                                                    if (var52_27 != null) break block83;
                                                }
                                                catch (2Q v52) {
                                                    throw 7z.a(v52);
                                                }
                                                v53 = new Object[1];
                                                v53[0] = var14_10;
                                                if (7z.e("\u00f9", (Object)7z.e("y", (Object)v51, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45113)), (long)var2_2), (Object)v53, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45114)), (long)var2_2) <= 0) break block82;
                                            }
                                            catch (2Q v54) {
                                                throw 7z.a(v54);
                                            }
                                            v55 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7z.class, 2561);
                                            break block84;
                                        }
                                        catch (2Q v56) {
                                            throw 7z.a(v56);
                                        }
                                    }
                                    v51 = this;
                                }
                                v57 = new Object[1];
                                v57[0] = var14_10;
                                v49 = 7z.e("\u00f9", (Object)7z.e("y", (Object)v51, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45115)), (long)var2_2), (Object)v57, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45116)), (long)var2_2);
                            }
                            v55 = (double)v49 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7z.class, 2562));
                        }
                        var48_33 = v55;
                        var50_35 = v46;
                        try {
                            try {
                                v58 = new Object[8];
                                v58[7] = var48_33;
                                v58[6] = var50_35;
                                v58[5] = var34_20;
                                v58[4] = (double)v42;
                                v58[3] = v40;
                                v58[2] = v39;
                                v58[1] = v38;
                                v58[0] = v37;
                                7z.e("\u00f9", (Object)v36, (Object)v58, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45117)), (long)var2_2);
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45118)) <= var2_2 || var52_27 != null) break block85;
                                v59 = this;
                                if (var2_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45119))) {
                                    if ((double)7z.e("y", (Object)v59, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45120)), (long)var2_2) > ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7z.class, 2563))) {
                                    }
                                    break block86;
                                }
                                ** GOTO lbl378
                            }
                            catch (2Q v60) {
                                throw 7z.a(v60);
                            }
                            v61 = new Object[1];
                            v61[0] = var28_17;
                            v62 = new Object[7];
                            v62[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7z.class, 2564);
                            v62[5] = (double)(7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45129)), (long)var2_2) + 7z.e("\u00f9", (Object)this, (Object)v61, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45130)), (long)var2_2));
                            v62[4] = (double)(7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45127)), (long)var2_2) + 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45128)), (long)var2_2) - true);
                            v62[3] = (double)(7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45126)), (long)var2_2) + true);
                            v62[2] = var30_18;
                            v62[1] = (double)(7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45125)), (long)var2_2) + true);
                            v62[0] = new 2l((int)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5345)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45121)) ^ var2_2)), (int)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5346)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45122)) ^ var2_2)), (int)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5347)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45123)) ^ var2_2)), (int)(( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7z.class, 855)) * 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45124)), (long)var2_2)), var46_26);
                            7z.e("\u00f9", (Object)var5_5, (Object)v62, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45131)), (long)var2_2);
                        }
                        catch (2Q v63) {
                            throw 7z.a(v63);
                        }
                    }
                    try {
                        v64 = new Object[1];
                        v64[0] = var28_17;
                        v65 = new Object[1];
                        v65[0] = var28_17;
                        v66 = new Object[6];
                        v66[5] = var32_19;
                        v66[4] = 7z.e("Q", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45141)), (long)var2_2);
                        v66[3] = (double)(7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45139)), (long)var2_2) + 7z.e("\u00f9", (Object)this, (Object)v65, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45140)), (long)var2_2));
                        v66[2] = (double)(7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45136)), (long)var2_2) + 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45137)), (long)var2_2) - 7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5349)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45138)) ^ var2_2)));
                        v66[1] = (double)(7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45134)), (long)var2_2) + 7z.e("\u00f9", (Object)this, (Object)v64, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45135)), (long)var2_2) - true);
                        v66[0] = (double)(7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45132)), (long)var2_2) + 7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5348)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45133)) ^ var2_2)));
                        7z.e("\u00f9", (Object)var5_5, (Object)v66, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45142)), (long)var2_2);
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45143)) < var2_2) break block85;
                        v59 = this;
lbl378:
                        // 2 sources

                        v67 = var5_5;
                        v68 = var4_3;
                        v69 = var7_4;
                        v70 = var6_6;
                        if (var52_27 != null) break block87;
                        v71 = new Object[5];
                        v71[4] = Float.valueOf(v70);
                        v71[3] = var24_15;
                        v71[2] = v69;
                        v71[1] = v68;
                        v71[0] = v67;
                        7z.e("\u00f9", (Object)v59, (Object)v71, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45144)), (long)var2_2);
                    }
                    catch (2Q v72) {
                        throw 7z.a(v72);
                    }
                }
                try {
                    v59 = this;
                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45145)) >= var2_2) {
                        if (7z.e("y", (Object)v59, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45146)), (long)var2_2) == false) break block88;
                        v59 = this;
                    }
                    v67 = var5_5;
                    v68 = var4_3;
                    v69 = var7_4;
                    v70 = var6_6;
                }
                catch (2Q v73) {
                    throw 7z.a(v73);
                }
            }
            var48_34 = v70;
            var49_37 = v69;
            var50_36 = v68;
            var51_38 = v67;
            v74 = new Object[5];
            v74[4] = Float.valueOf(var48_34);
            v74[3] = var49_37;
            v74[2] = var50_36;
            v74[1] = var51_38;
            v74[0] = var12_9;
            7z.e("\u00f9", (Object)v59, (Object)v74, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45147)), (long)var2_2);
        }
    }

    protected void 6B(Object[] objectArray) {
        block21: {
            int n;
            0Z[] zArray;
            CallSite callSite;
            long l;
            long l2;
            long l3;
            3h h;
            int n2;
            long l4;
            int n3;
            float f;
            block19: {
                CallSite callSite2;
                CallSite callSite3;
                long l5;
                block20: {
                    f = ((Float)objectArray[4]).floatValue();
                    n3 = (Integer)objectArray[2];
                    l4 = (Long)objectArray[0];
                    n2 = (Integer)objectArray[3];
                    h = (3h)objectArray[1];
                    long l6 = l4 = a ^ l4;
                    long l7 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45148))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45149));
                    l3 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45150))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45151));
                    long l8 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45152))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45153));
                    l2 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45154))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45155));
                    l5 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45156))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45157));
                    l = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45158))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45159));
                    callSite3 = 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45160)), (long)l4);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l7;
                    callSite = 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45161)), (long)l4) + 7z.e("\u00f9", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45162)), (long)l4);
                    callSite2 = 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45163)), (long)l4);
                    zArray = 5S.5();
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l7;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l8;
                    n = (int)7z.e("w", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7z.class, 2565)), (double)7z.e("w", (double)(7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45164)), (long)l4) - (double)7z.e("\u00f9", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45165)), (long)l4)), (double)((double)(7z.e("w", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45166)), (long)l4) - callSite)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45167)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45168)), (long)l4);
                    try {
                        try {
                            if (zArray != null) break block19;
                            if (n > 0) break block20;
                        }
                        catch (2Q q) {
                            throw 7z.a(q);
                        }
                        return;
                    }
                    catch (2Q q) {
                        throw 7z.a(q);
                    }
                }
                Object[] objectArray5 = new Object[5];
                objectArray5[4] = (double)n;
                objectArray5[3] = l5;
                objectArray5[2] = (double)callSite2;
                objectArray5[1] = (double)callSite;
                objectArray5[0] = (double)callSite3;
                7z.e("\u00f9", (Object)h, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45169)), (long)l4);
            }
            CallSite callSite4 = 7z.e("\u00f9", (Object)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45170)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45171)), (long)l4);
            while (7z.e("\u00f9", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45172)), (long)l4) != false) {
                block23: {
                    CallSite callSite5;
                    CallSite callSite6;
                    5M m;
                    block24: {
                        block22: {
                            m = (5M)((Object)7z.e("\u00f9", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45173)), (long)l4));
                            try {
                                try {
                                    try {
                                        if (zArray != null) break block21;
                                        Object[] objectArray6 = new Object[1];
                                        objectArray6[0] = l2;
                                        callSite6 = 7z.e("\u00f9", (Object)m, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45174)), (long)l4);
                                        if (l4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45175)) || zArray != null) break block22;
                                    }
                                    catch (2Q q) {
                                        throw 7z.a(q);
                                    }
                                    if (callSite6 == false) break block23;
                                }
                                catch (2Q q) {
                                    throw 7z.a(q);
                                }
                                callSite6 = 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45176)), (long)l4) + 7z.e("y", (Object)m, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45177)), (long)l4);
                            }
                            catch (2Q q) {
                                throw 7z.a(q);
                            }
                        }
                        try {
                            try {
                                callSite5 = callSite;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45178)) <= l4 || zArray != null) break block24;
                                if (callSite6 >= callSite5 + n) break block23;
                            }
                            catch (2Q q) {
                                throw 7z.a(q);
                            }
                            callSite6 = 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45179)), (long)l4);
                            callSite5 = 7z.e("y", (Object)m, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45180)), (long)l4);
                        }
                        catch (2Q q) {
                            throw 7z.a(q);
                        }
                    }
                    try {
                        if ((double)(callSite6 + callSite5) + 7z.e("y", (Object)m, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45181)), (long)l4) > (double)callSite) {
                            Object[] objectArray7 = new Object[5];
                            objectArray7[4] = Float.valueOf(f);
                            objectArray7[3] = l3;
                            objectArray7[2] = n2;
                            objectArray7[1] = n3;
                            objectArray7[0] = h;
                            7z.e("\u00f9", (Object)m, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45182)), (long)l4);
                        }
                    }
                    catch (2Q q) {
                        throw 7z.a(q);
                    }
                }
                if (zArray == null) continue;
            }
            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45183)) > l4) {
                Object[] objectArray8 = new Object[1];
                objectArray8[0] = l;
                7z.e("\u00f9", (Object)h, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45184)), (long)l4);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void 8(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        v0 = var2_2 = 7z.a ^ var2_2;
        var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45185))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45186));
        var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45187))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45188));
        var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45189))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45190));
        var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45191))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45192));
        var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45193))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45194));
        var14_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45195))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45196));
        v1 = new Object[1];
        v1[0] = var14_8;
        var17_9 = 7z.e("\u00f9", (Object)this, (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45197)), (long)var2_2);
        var18_10 = 7z.e("\u00f9", (Object)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45198)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45199)), (long)var2_2);
        var16_11 = 5S.5();
        while (7z.e("\u00f9", (Object)var18_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45200)), (long)var2_2) != false) {
            block19: {
                block24: {
                    block23: {
                        block22: {
                            block20: {
                                block21: {
                                    block18: {
                                        var19_12 = (5M)7z.e("\u00f9", (Object)var18_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45201)), (long)var2_2);
                                        if (var2_2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45202))) {
                                            try {
                                                try {
                                                    if (var16_11 != null) break block18;
                                                    v2 = new Object[1];
                                                    v2[0] = var12_7;
                                                    if (7z.e("\u00f9", (Object)var19_12, (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45203)), (long)var2_2) == false) break block19;
                                                }
                                                catch (2Q v3) {
                                                    throw 7z.a(v3);
                                                }
                                                v4 = new Object[1];
                                                v4[0] = var8_5;
                                                7z.e("\u00f9", (Object)var19_12, (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45204)), (long)var2_2);
                                            }
                                            catch (2Q v5) {
                                                throw 7z.a(v5);
                                            }
                                        }
                                    }
                                    try {
                                        try {
                                            v6 = 7z.e("y", (Object)var19_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45205)), (long)var2_2);
                                            if (var16_11 != null) break block20;
                                            if (v6 == false) break block21;
                                        }
                                        catch (2Q v7) {
                                            throw 7z.a(v7);
                                        }
                                        v8 = (double)7z.e("y", (Object)var19_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45206)), (long)var2_2);
                                        break block22;
                                    }
                                    catch (2Q v9) {
                                        throw 7z.a(v9);
                                    }
                                }
                                v10 = new Object[1];
                                v10[0] = var4_3;
                                v6 = 7z.e("\u00f9", (Object)this, (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45207)), (long)var2_2);
                            }
                            v8 = var20_13 = (double)v6;
                        }
                        if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45208))) break block23;
                        try {
                            try {
                                if (var16_11 != null) break block23;
                                v11 = new Object[2];
                                v11[1] = 7z.e("Q", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45210)), (long)var2_2);
                                v11[0] = var6_4;
                                if (7z.e("\u00f9", (Object)7z.e("Q", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45209)), (long)var2_2), (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45211)), (long)var2_2) != false) {
                                }
                                ** GOTO lbl78
                            }
                            catch (2Q v12) {
                                throw 7z.a(v12);
                            }
                            7z.e("\u00ff", (Object)var19_12, (double)var20_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45212)), (long)var2_2);
                        }
                        catch (2Q v13) {
                            throw 7z.a(v13);
                        }
                    }
                    try {
                        if (var16_11 == null) break block24;
lbl78:
                        // 2 sources

                        v14 = new Object[4];
                        v14[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7z.class, 2566);
                        v14[2] = var10_6;
                        v14[1] = var20_13;
                        v14[0] = (double)7z.e("y", (Object)var19_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45213)), (long)var2_2);
                        7z.e("\u00ff", (Object)var19_12, (double)7z.e("w", (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45214)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45215)), (long)var2_2);
                    }
                    catch (2Q v15) {
                        throw 7z.a(v15);
                    }
                }
                var22_14 = 7z.e("y", (Object)var19_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45216)), (long)var2_2);
                7z.e("\u00ff", (Object)var19_12, (int)var17_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45217)), (long)var2_2);
                var17_9 += (int)var22_14;
            }
            if (var16_11 == null) continue;
        }
    }

    public void 6e(Object[] objectArray) {
        7z z;
        0Z[] zArray;
        long l;
        long l2;
        long l3;
        class_11908 class_119082;
        block9: {
            block10: {
                class_119082 = (class_11908)objectArray[0];
                l3 = (Long)objectArray[1];
                long l4 = l3;
                l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45218))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45219));
                l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45220))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45221));
                zArray = 5S.5();
                try {
                    try {
                        z = this;
                        if (zArray != null) break block9;
                        if (7z.e("y", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45222)), (long)l3) != false) break block10;
                    }
                    catch (2Q q) {
                        throw 7z.a(q);
                    }
                    return;
                }
                catch (2Q q) {
                    throw 7z.a(q);
                }
            }
            z = this;
        }
        CallSite callSite = 7z.e("\u00f9", (Object)7z.e("y", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45223)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45224)), (long)l3);
        while (7z.e("\u00f9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45225)), (long)l3) != false) {
            block13: {
                Object[] objectArray2;
                5M m;
                block11: {
                    block12: {
                        5M m2 = (5M)((Object)7z.e("\u00f9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45226)), (long)l3));
                        try {
                            try {
                                m = m2;
                                objectArray2 = zArray;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45227)) <= l3) break block11;
                                if (objectArray2 != null) break block12;
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l;
                                if (7z.e("\u00f9", (Object)m, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45228)), (long)l3) == false) break block13;
                            }
                            catch (2Q q) {
                                throw 7z.a(q);
                            }
                            m = m2;
                        }
                        catch (2Q q) {
                            throw 7z.a(q);
                        }
                    }
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l2;
                    objectArray2 = objectArray4;
                    objectArray4[0] = class_119082;
                }
                7z.e("\u00f9", (Object)m, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45229)), (long)l3);
            }
            if (zArray == null) continue;
        }
    }

    /*
     * Unable to fully structure code
     */
    public void 2(Object[] var1_1) {
        block4: {
            var2_2 = (Long)var1_1[0];
            var4_3 = (var2_2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45230))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45231));
            7z.e("\u00ff", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45232)), (long)var2_2);
            7z.e("\u00ff", (Object)this, (boolean)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5350)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45233)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45234)), (long)var2_2);
            v0 = 5S.5();
            7z.e("\u00ff", (Object)this, (int)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5351)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45235)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45236)), (long)var2_2);
            var6_4 = v0;
            var7_5 = 7z.e("\u00f9", (Object)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45237)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45238)), (long)var2_2);
            block2: while (7z.e("\u00f9", (Object)var7_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45239)), (long)var2_2) != false) {
                var8_6 = (5M)7z.e("\u00f9", (Object)var7_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45240)), (long)var2_2);
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45241)) <= var2_2) ** GOTO lbl21
                do {
                    if (var6_4 != null) break block4;
                    v1 = new Object[1];
                    v1[0] = var4_3;
                    7z.e("\u00f9", (Object)var8_6, (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45242)), (long)var2_2);
lbl21:
                    // 2 sources

                    if (var6_4 == null) continue block2;
                } while (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45243)));
                break;
                catch (2Q v2) {
                    throw 7z.a(v2);
                }
            }
            7z.e("\u00ff", (Object)this, (boolean)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5352)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45244)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45245)), (long)var2_2);
        }
    }

    /*
     * Exception decompiling
     */
    public void 5(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [11[TRYBLOCK]], but top level block is 23[SWITCH]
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

    public void 4(Object[] objectArray) {
        7z z;
        0Z[] zArray;
        long l;
        long l2;
        double d2;
        double d3;
        long l3;
        class_11909 class_119092;
        block9: {
            block10: {
                class_119092 = (class_11909)objectArray[1];
                l3 = (Long)objectArray[0];
                d3 = (Double)objectArray[2];
                d2 = (Double)objectArray[3];
                long l4 = l3 = a ^ l3;
                l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45299))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45300));
                l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45301))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45302));
                zArray = 5S.5();
                try {
                    try {
                        z = this;
                        if (zArray != null) break block9;
                        if (7z.e("y", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45303)), (long)l3) != false) break block10;
                    }
                    catch (2Q q) {
                        throw 7z.a(q);
                    }
                    return;
                }
                catch (2Q q) {
                    throw 7z.a(q);
                }
            }
            z = this;
        }
        CallSite callSite = 7z.e("\u00f9", (Object)7z.e("y", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45304)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45305)), (long)l3);
        while (7z.e("\u00f9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45306)), (long)l3) != false) {
            block13: {
                Object[] objectArray2;
                5M m;
                block11: {
                    block12: {
                        5M m2 = (5M)((Object)7z.e("\u00f9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45307)), (long)l3));
                        try {
                            try {
                                m = m2;
                                objectArray2 = zArray;
                                if (l3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45308))) break block11;
                                if (objectArray2 != null) break block12;
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l;
                                if (7z.e("\u00f9", (Object)m, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45309)), (long)l3) == false) break block13;
                            }
                            catch (2Q q) {
                                throw 7z.a(q);
                            }
                            m = m2;
                        }
                        catch (2Q q) {
                            throw 7z.a(q);
                        }
                    }
                    Object[] objectArray4 = new Object[4];
                    objectArray4[3] = d2;
                    objectArray4[2] = d3;
                    objectArray4[1] = class_119092;
                    objectArray2 = objectArray4;
                    objectArray4[0] = l2;
                }
                7z.e("\u00f9", (Object)m, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45310)), (long)l3);
            }
            if (zArray == null) continue;
        }
    }

    public void 1(Object[] objectArray) {
        7z z;
        0Z[] zArray;
        long l;
        long l2;
        class_11909 class_119092;
        long l3;
        block16: {
            block15: {
                CallSite callSite;
                block14: {
                    l3 = (Long)objectArray[0];
                    class_119092 = (class_11909)objectArray[1];
                    long l4 = l3 = a ^ l3;
                    l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45311))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45312));
                    l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45313))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45314));
                    zArray = 5S.5();
                    try {
                        try {
                            try {
                                callSite = 7z.e("\u00f9", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45315)), (long)l3);
                                if (zArray != null) break block14;
                                if (callSite != false) break block15;
                            }
                            catch (2Q q) {
                                throw 7z.a(q);
                            }
                            z = this;
                            if (zArray != null) break block16;
                        }
                        catch (2Q q) {
                            throw 7z.a(q);
                        }
                        callSite = 7z.e("y", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45316)), (long)l3);
                    }
                    catch (2Q q) {
                        throw 7z.a(q);
                    }
                }
                try {
                    if (callSite != false) {
                        7z.e("\u00ff", (Object)this, (boolean)7z.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5356)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45317)) ^ l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45318)), (long)l3);
                    }
                }
                catch (2Q q) {
                    throw 7z.a(q);
                }
            }
            z = this;
        }
        CallSite callSite = 7z.e("\u00f9", (Object)7z.e("y", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45319)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45320)), (long)l3);
        while (7z.e("\u00f9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45321)), (long)l3) != false) {
            block19: {
                Object[] objectArray2;
                5M m;
                block17: {
                    block18: {
                        5M m2 = (5M)((Object)7z.e("\u00f9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45322)), (long)l3));
                        try {
                            try {
                                m = m2;
                                objectArray2 = zArray;
                                if (l3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45323))) break block17;
                                if (objectArray2 != null) break block18;
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l;
                                if (7z.e("\u00f9", (Object)m, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45324)), (long)l3) == false) break block19;
                            }
                            catch (2Q q) {
                                throw 7z.a(q);
                            }
                            m = m2;
                        }
                        catch (2Q q) {
                            throw 7z.a(q);
                        }
                    }
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l2;
                    objectArray2 = objectArray4;
                    objectArray4[0] = class_119092;
                }
                7z.e("\u00f9", (Object)m, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45325)), (long)l3);
            }
            if (zArray == null) continue;
        }
    }

    public void 9(Object[] objectArray) {
        long l = (Long)objectArray[1];
        double d2 = (Double)objectArray[4];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45326))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45327));
        long l3 = l2 >>> 8;
        int n = (int)(l2 << 56 >>> 56);
        7z.e("\u00ff", (Object)this, (int)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45328)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45329)), (long)l);
        7z.e("\u00ff", (Object)this, (int)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45330)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45331)), (long)l);
        7z.e("\u00ff", (Object)this, (int)((int)((double)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45332)), (long)l) + d2 * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7z.class, 2567)))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45333)), (long)l);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (int)((double)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45334)), (long)l) + d2 * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7z.class, 2568)));
        objectArray2[1] = (int)((byte)n);
        objectArray2[0] = l3;
        7z.e("\u00f9", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45335)), (long)l);
    }

    public void 7(Object[] objectArray) {
        7z z;
        long l;
        block4: {
            block5: {
                double d2 = (Double)objectArray[0];
                double d3 = (Double)objectArray[2];
                l = (Long)objectArray[1];
                l = a ^ l;
                0Z[] zArray = 5S.5();
                try {
                    try {
                        z = this;
                        if (zArray != null) break block4;
                        if (7z.e("y", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45336)), (long)l) == false) break block5;
                    }
                    catch (2Q q) {
                        throw 7z.a(q);
                    }
                    7z.e("\u00ff", (Object)this, (int)((int)7z.e("w", (double)(d2 - (double)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45337)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45338)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45339)), (long)l);
                    7z.e("\u00ff", (Object)this, (int)((int)7z.e("w", (double)(d3 - (double)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45340)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45341)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45342)), (long)l);
                }
                catch (2Q q) {
                    throw 7z.a(q);
                }
            }
            7z.e("\u00ff", (Object)this, (int)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45343)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45344)), (long)l);
            z = this;
        }
        7z.e("\u00ff", (Object)z, (int)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45345)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45346)), (long)l);
    }

    public boolean 7(Object[] objectArray) {
        int n;
        block18: {
            block15: {
                int n2;
                double d2;
                0Z[] zArray;
                long l;
                long l2;
                block17: {
                    CallSite callSite;
                    long l3;
                    double d3;
                    block16: {
                        7z z;
                        block14: {
                            d3 = (Double)objectArray[2];
                            l2 = (Long)objectArray[0];
                            double d4 = (Double)objectArray[1];
                            long l4 = l2 = a ^ l2;
                            l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45347))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45348));
                            l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45349))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45350));
                            zArray = 5S.5();
                            try {
                                try {
                                    d2 = d4;
                                    z = this;
                                    if (zArray != null) break block14;
                                    if (!(d2 >= (double)7z.e("y", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45351)), (long)l2))) break block15;
                                }
                                catch (2Q q) {
                                    throw 7z.a(q);
                                }
                                d2 = d4;
                                z = this;
                            }
                            catch (2Q q) {
                                throw 7z.a(q);
                            }
                        }
                        try {
                            try {
                                try {
                                    callSite = 7z.e("y", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45352)), (long)l2);
                                    if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45353)) || zArray != null) break block16;
                                    if (!(d2 < (double)(callSite + 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45354)), (long)l2)))) break block15;
                                }
                                catch (2Q q) {
                                    throw 7z.a(q);
                                }
                                d2 = d3;
                                n2 = false;
                                if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45355)) || zArray != null) break block17;
                            }
                            catch (2Q q) {
                                throw 7z.a(q);
                            }
                            callSite = 7z.e("w", (int)n2, (int)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45356)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45357)), (long)l2);
                        }
                        catch (2Q q) {
                            throw 7z.a(q);
                        }
                    }
                    try {
                        if (!(d2 >= (double)callSite)) break block15;
                        d2 = d3;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l3;
                        n2 = 7z.e("w", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45358)), (long)l2);
                    }
                    catch (2Q q) {
                        throw 7z.a(q);
                    }
                }
                try {
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l;
                    double d3 = d2 - 7z.e("w", (double)n2, (double)((double)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45359)), (long)l2) + 7z.e("w", (double)((double)7z.e("\u00f9", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45360)), (long)l2)), (double)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45361)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45362)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45363)), (long)l2);
                    n = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                    if (zArray != null) break block18;
                    if (n >= 0) break block15;
                }
                catch (2Q q) {
                    throw 7z.a(q);
                }
                n = 1;
                break block18;
            }
            n = 0;
        }
        return n != 0;
    }

    public int 4(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45364)), (long)l);
    }

    public void 7B(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        7z.e("\u00ff", (Object)this, (int)((Integer)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45365)), (long)l);
    }

    public int 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45366)), (long)l);
    }

    public void 71(Object[] objectArray) {
        int n = (Integer)objectArray[1];
        long l = (Long)objectArray[0];
        long l2 = (l << 8 | (long)n << 56 >>> 56) ^ a;
        7z.e("\u00ff", (Object)this, (int)((Integer)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45367)), (long)l2);
    }

    public int 6(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45368)), (long)l);
    }

    public int 2(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45369))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45370));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return (int)7z.e("\u00f9", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45371)), (long)l);
    }

    public boolean 3(Object[] objectArray) {
        int n;
        block18: {
            block15: {
                double d2;
                double d3;
                0Z[] zArray;
                block17: {
                    long l;
                    long l2;
                    double d4;
                    block16: {
                        7z z;
                        block14: {
                            double d5 = (Double)objectArray[0];
                            d4 = (Double)objectArray[2];
                            l2 = (Long)objectArray[1];
                            l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45372))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45373));
                            zArray = 5S.5();
                            try {
                                try {
                                    try {
                                        d3 = d5;
                                        z = this;
                                        if (zArray != null) break block14;
                                        if (!(d3 > (double)7z.e("y", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45374)), (long)l2))) break block15;
                                    }
                                    catch (2Q q) {
                                        throw 7z.a(q);
                                    }
                                    d3 = d5;
                                    if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45375)) || zArray != null) break block16;
                                }
                                catch (2Q q) {
                                    throw 7z.a(q);
                                }
                                z = this;
                            }
                            catch (2Q q) {
                                throw 7z.a(q);
                            }
                        }
                        try {
                            if (!(d3 < (double)(7z.e("y", (Object)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45376)), (long)l2) + 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45377)), (long)l2)))) break block15;
                            d3 = d4;
                        }
                        catch (2Q q) {
                            throw 7z.a(q);
                        }
                    }
                    try {
                        try {
                            d2 = (double)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45378)), (long)l2);
                            if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45379)) || zArray != null) break block17;
                            if (!(d3 > d2)) break block15;
                        }
                        catch (2Q q) {
                            throw 7z.a(q);
                        }
                        d3 = d4;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l;
                        d2 = (double)(7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45380)), (long)l2) + 7z.e("\u00f9", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45381)), (long)l2));
                    }
                    catch (2Q q) {
                        throw 7z.a(q);
                    }
                }
                try {
                    double d6 = d3 - d2;
                    n = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
                    if (zArray != null) break block18;
                    if (n >= 0) break block15;
                }
                catch (2Q q) {
                    throw 7z.a(q);
                }
                n = 1;
                break block18;
            }
            n = 0;
        }
        return n != 0;
    }

    public boolean 4(Object[] objectArray) {
        int n;
        block18: {
            block15: {
                double d2;
                double d3;
                0Z[] zArray;
                block17: {
                    CallSite callSite;
                    long l;
                    long l2;
                    double d4;
                    block16: {
                        block14: {
                            d4 = (Double)objectArray[2];
                            double d5 = (Double)objectArray[1];
                            l2 = (Long)objectArray[0];
                            l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45382))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45383));
                            zArray = 5S.5();
                            try {
                                try {
                                    d3 = d5;
                                    if (zArray != null) break block14;
                                    if (!(d3 > (double)7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45384)), (long)l2))) break block15;
                                }
                                catch (2Q q) {
                                    throw 7z.a(q);
                                }
                                d3 = d5;
                            }
                            catch (2Q q) {
                                throw 7z.a(q);
                            }
                        }
                        try {
                            try {
                                callSite = 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45385)), (long)l2);
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45386)) < l2) break block16;
                                callSite = callSite + 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45387)), (long)l2);
                                if (zArray != null) break block16;
                                if (!(d3 < (double)callSite)) break block15;
                            }
                            catch (2Q q) {
                                throw 7z.a(q);
                            }
                            d3 = d4;
                            callSite = 7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45388)), (long)l2);
                        }
                        catch (2Q q) {
                            throw 7z.a(q);
                        }
                    }
                    try {
                        try {
                            d2 = (double)callSite;
                            if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45389)) || zArray != null) break block17;
                            if (!(d3 > d2)) break block15;
                        }
                        catch (2Q q) {
                            throw 7z.a(q);
                        }
                        d3 = d4;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l;
                        d2 = (double)(7z.e("y", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45390)), (long)l2) + 7z.e("\u00f9", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45391)), (long)l2));
                    }
                    catch (2Q q) {
                        throw 7z.a(q);
                    }
                }
                try {
                    double d6 = d3 - d2;
                    n = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
                    if (zArray != null) break block18;
                    if (n >= 0) break block15;
                }
                catch (2Q q) {
                    throw 7z.a(q);
                }
                n = 1;
                break block18;
            }
            n = 0;
        }
        return n != 0;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    7z.a = dev.krypton.d.a(2094180078900429724L, -2476725136752988654L, MethodHandles.lookup().lookupClass()).a(160186784754449L);
                    7z.o = new Object[137];
                    7z.p = new String[137];
                    7z.a();
                    7z.e = new HashMap<K, V>(13);
                    var11 = 7z.a ^ 24918387844052L;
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
                    var20_3 = new String[2];
                    var18_4 = 0;
                    var17_5 = "\u008f\u00b8\u0090/\u00ca{\u00b3{\u0015H\u009dkvz\u0015\u00db\u0010\u000b\u0007/5\u00bc!\u0090\u00ac{b\u0095\u00816\u0098Z\u00a8";
                    var19_6 = "\u008f\u00b8\u0090/\u00ca{\u00b3{\u0015H\u009dkvz\u0015\u00db\u0010\u000b\u0007/5\u00bc!\u0090\u00ac{b\u0095\u00816\u0098Z\u00a8".length();
                    var16_7 = 16;
                    var15_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        continue;
                        break;
                    }
lbl25:
                    // 1 sources

                    while (true) {
                        var20_3[var18_4++] = 7z.a(var21_9).intern();
                        if ((var15_8 += var16_7) < var19_6) {
                            var16_7 = var17_5.charAt(var15_8);
                            ** continue;
                        }
                        break block12;
                        break;
                    }
                    v3 = ++var15_8;
                    var21_9 = var13_1.doFinal(var17_5.substring(v3, v3 + var16_7).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                7z.c = var20_3;
                7z.d = new String[2];
                7z.k = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v4 = SecretKeyFactory.getInstance("DES");
                v5 = new byte[8];
                v6 = v5;
                v5[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v6 = v6;
                    v6[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v4.generateSecret(new DESKeySpec(v6)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[21];
                var3_13 = 0;
                var4_14 = "w,mm\u0019jj\u00dcm\u00b4\u0096pz\u001c\u00ac\u009b\u00a6\u0082\\\u0094\u00ff\u0088\u0018wt\u0088_\u0002\u0003v\u00ddG\u00b3\u009dBsR\u00d5\u0081c\n,\u00fe\u00c9\u008c\u0014\u008e\u008b|9\u00d3e\u00e4\u00ba%s\u00e1@\u008a)\u00a1\u00eb\u00e7?\u00a4\u00da\u001an\u00fe\u0092 \u00f6\u009d\u00ce\u00d6\u00fb\u0093y\u00e0\u009b\u0083\u00a9\u00f9\u009b-\u001f\u00dd\u00d91\u00a5\u00ae\u00ba2\u000f*\u00ab\u00dd\u00fb\u0098\u00c1\u00eb\u0006\u001b\u0092\u00e9\u00d1!\u00fc\u00f2\u00e8g\u00dc\u0089c\u00e25f4\u00dd\u001e8\u00ec\r\u00ef]\rB<\u00e5\u0080\u00d9v\u0004\u00af\u00a3\u00cbA\u008c\u00de#\u00bd&\u0089\u00ea\u00a7\u00c2\u00d1\u00aci\u00e8H\u00ea";
                var5_15 = "w,mm\u0019jj\u00dcm\u00b4\u0096pz\u001c\u00ac\u009b\u00a6\u0082\\\u0094\u00ff\u0088\u0018wt\u0088_\u0002\u0003v\u00ddG\u00b3\u009dBsR\u00d5\u0081c\n,\u00fe\u00c9\u008c\u0014\u008e\u008b|9\u00d3e\u00e4\u00ba%s\u00e1@\u008a)\u00a1\u00eb\u00e7?\u00a4\u00da\u001an\u00fe\u0092 \u00f6\u009d\u00ce\u00d6\u00fb\u0093y\u00e0\u009b\u0083\u00a9\u00f9\u009b-\u001f\u00dd\u00d91\u00a5\u00ae\u00ba2\u000f*\u00ab\u00dd\u00fb\u0098\u00c1\u00eb\u0006\u001b\u0092\u00e9\u00d1!\u00fc\u00f2\u00e8g\u00dc\u0089c\u00e25f4\u00dd\u001e8\u00ec\r\u00ef]\rB<\u00e5\u0080\u00d9v\u0004\u00af\u00a3\u00cbA\u008c\u00de#\u00bd&\u0089\u00ea\u00a7\u00c2\u00d1\u00aci\u00e8H\u00ea".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v7 = var6_12;
                    v8 = var3_13++;
                    v9 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v10 = -1;
                    break block13;
                    break;
                }
lbl61:
                // 1 sources

                while (true) {
                    v7[v8] = v11;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00006<\u00fdL^\u0017\u00b2\u0011\u00d3\u009a\u00f0\u0016\u0083\u00cfu";
                    var5_15 = "\u00006<\u00fdL^\u0017\u00b2\u0011\u00d3\u009a\u00f0\u0016\u0083\u00cfu".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v7 = var6_12;
                        v8 = var3_13++;
                        v9 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v10 = 0;
                        break block13;
                        break;
                    }
                    break;
                }
lbl74:
                // 1 sources

                while (true) {
                    v7[v8] = v11;
                    if (var2_16 < var5_15) ** continue;
                    break block14;
                    break;
                }
            }
            var8_18 = v9;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v11 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v10) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl87:
                // 1 sources

                ** continue;
            }
        }
        7z.i = var6_12;
        7z.j = new Integer[21];
        7z.0 = (int)7z.c("n", (int)18750, (long)(var11 ^ 1392957809327341254L));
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5357)) & byArray[i];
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45392))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5358));
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27566)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27567)), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27568), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27569));
            7z.d[n2] = 7z.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 7z.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27570)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27571)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27572)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45393))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5359));
        if (j[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = i[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27573)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27574)), new IvParameterSpec(new byte[8])};
                    k.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27575), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5360))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5361))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5362))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5363));
            7z.j[n2] = n3;
        }
        return j[n2];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 7z.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27576)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27577)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27578)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (p[n3] != null) {
            return n3;
        }
        Object object = o[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 24;
            case 1 -> 15;
            case 2 -> 16;
            case 3 -> 28;
            case 4 -> 3;
            case 5 -> 6;
            case 6 -> 40;
            case 7 -> 49;
            case 8 -> 57;
            case 9 -> 30;
            case 10 -> 55;
            case 11 -> 25;
            case 12 -> 45;
            case 13 -> 10;
            case 14 -> 7;
            case 15 -> 23;
            case 16 -> 59;
            case 17 -> 52;
            case 18 -> 44;
            case 19 -> 50;
            case 20 -> 12;
            case 21 -> 27;
            case 22 -> 9;
            case 23 -> 13;
            case 24 -> 58;
            case 25 -> 1;
            case 26 -> 42;
            case 27 -> 46;
            case 28 -> 41;
            case 29 -> 19;
            case 30 -> 36;
            case 31 -> 2;
            case 32 -> 18;
            case 33 -> 20;
            case 34 -> 62;
            case 35 -> 48;
            case 36 -> 35;
            case 37 -> 14;
            case 38 -> 54;
            case 39 -> 8;
            case 40 -> 29;
            case 41 -> 17;
            case 42 -> 47;
            case 43 -> 31;
            case 44 -> 56;
            case 45 -> 34;
            case 46 -> 39;
            case 47 -> 61;
            case 48 -> 4;
            case 49 -> 33;
            case 50 -> 37;
            case 51 -> 63;
            case 52 -> 51;
            case 53 -> 0;
            case 54 -> 22;
            case 55 -> 53;
            case 56 -> 32;
            case 57 -> 5;
            case 58 -> 11;
            case 59 -> 21;
            case 60 -> 26;
            case 61 -> 43;
            case 62 -> 38;
            default -> 60;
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
        7z.p[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = o;
        o[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27579);
        objectArray[1] = Double.TYPE;
        7z.p[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27580);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27581);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27582);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27583);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27584);
        objectArray[6] = Void.TYPE;
        7z.p[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27585);
        objectArray[7] = Integer.TYPE;
        7z.p[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27586);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27587);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27588);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27589);
        objectArray[11] = Boolean.TYPE;
        7z.p[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27590);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27591);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27592);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27593);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27594);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27595);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27596);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27597);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27598);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27599);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27600);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27601);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27602);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27603);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27604);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27605);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27606);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27607);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27608);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27609);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27610);
        objectArray[32] = Long.TYPE;
        7z.p[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27611);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27612);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27613);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27614);
        objectArray[36] = Float.TYPE;
        7z.p[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27615);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27616);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27617);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27618);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27619);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27620);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27621);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27622);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27623);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27624);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27625);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27626);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27627);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27628);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27629);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27630);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27631);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27632);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27633);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27634);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27635);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27636);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27637);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27638);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27639);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27640);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27641);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27642);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27643);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27644);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27645);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27646);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27647);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27648);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27649);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27650);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27651);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27652);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27653);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27654);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27655);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27656);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27657);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27658);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27659);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27660);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27661);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27662);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27663);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27664);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27665);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27666);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27667);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27668);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27669);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27670);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27671);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27672);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27673);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27674);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27675);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27676);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27677);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27678);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27679);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27680);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27681);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27682);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27683);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27684);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27685);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27686);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27687);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27688);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27689);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27690);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27691);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27692);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27693);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27694);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27695);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27696);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27697);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27698);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27699);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27700);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27701);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27702);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27703);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27704);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27705);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27706);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27707);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27708);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27709);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27710);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27711);
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27712);
        objectArray[134] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27713);
        objectArray[135] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27714);
        Object[] objectArray2 = objectArray;
        objectArray[136] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27715);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 7z.a(l, l2);
            object = o[n];
            try {
                if (!(object instanceof String)) break block2;
                7z.o[n] = clazz = Class.forName(p[n]);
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
        Field field = 7z.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 7z.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 7z.a(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            String string = p[n];
            int n2 = string.indexOf(8);
            Class clazz = 7z.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 7z.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 7z.a(clazz3, string2, clazz2)) != null) {
                    7z.o[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 7z.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        7z.o[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27716))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 7z.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45394), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27717)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 7z.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 7z.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 7z.a(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = p[n];
                int n3 = string2.indexOf(8);
                clazz3 = 7z.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 7z.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 7z.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        7z.o[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27718))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 7z.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45395), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 7z.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        7z.o[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27719))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 7z.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7z.class, 45396), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27720)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27721));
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
            if (c == 'y' || c == ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5364)) || c == 'Q' || c == '\u00a3') {
                field = 7z.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'y' ? lookup.findGetter(clazz, string2, clazz2) : (c == ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7z.class, 5365)) ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Q' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 7z.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f9' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'w' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27722)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27723)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27724)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 7z.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27725)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27726)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7z.class, 27727)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(7z.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(7z.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(7z.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

