/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.1C;
import dev.krypton.1Z;
import dev.krypton.2Q;
import dev.krypton.3M;
import dev.krypton.3_;
import dev.krypton.3h;
import dev.krypton.49;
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
import net.minecraft.class_332;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 3b
extends 3M {
    private final 49 7;
    private final 3_ 9h;
    private int 4;
    private static final long a;
    private static final String[] b;
    private static final String[] h;
    private static final Map i;
    private static final long[] j;
    private static final Integer[] n;
    private static final Map o;
    private static final Object[] p;
    private static final String[] t;
    private static transient /* synthetic */ String hZTQqqsLYw = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 3b(49 var1_1, long l) {
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15531))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15532));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15533))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15534));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15535))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15536));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15537))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15538));
        long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15539))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15540));
        long l8 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15541))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15542));
        long l9 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15543))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15544));
        int n = (int)(l9 >>> 48);
        int n2 = (int)(l9 << 16 >>> 48);
        int n3 = (int)(l9 << 32 >>> 32);
        Object[] objectArray = new Object[1];
        objectArray[0] = l5;
        super(l3, var1_1.0(objectArray));
        this.7 = var1_1;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l7;
        this.9h = new 3_((String)((Object)3b.f("\u00ba", (Object)var1_1, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15545)), (long)l)), (short)n, (char)n2, (int)3b.d("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1774)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15546)) ^ l)), n3);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l4;
        objectArray3[1] = 3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15548)), (long)l);
        objectArray3[0] = 3b.b("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1775)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15547)) ^ l));
        3b.f("\u00ba", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15549)), (long)l);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = 3b.b("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1776)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15550)) ^ l));
        objectArray4[0] = l8;
        3b.f("\u00ba", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15551)), (long)l);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l6;
        3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15552)), (long)l), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15553)), (long)l);
    }

    @Override
    public void method_25394(class_332 class_3322, int n, int n2, float f) {
        block9: {
            CallSite callSite;
            long l;
            block10: {
                CallSite callSite2;
                block8: {
                    l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15554));
                    int n3 = 1Z.5();
                    try {
                        try {
                            try {
                                callSite2 = 3b.f("\u00a3", (Object)3b.f("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15555)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15556)), (long)l);
                                if (n3 == 0) break block8;
                                if (callSite2 != this) break block9;
                            }
                            catch (2Q q) {
                                throw 3b.a(q);
                            }
                            callSite = 3b.f("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15557)), (long)l);
                            if (n3 == 0) break block10;
                        }
                        catch (2Q q) {
                            throw 3b.a(q);
                        }
                        callSite2 = 3b.f("\u00a3", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15558)), (long)l);
                    }
                    catch (2Q q) {
                        throw 3b.a(q);
                    }
                }
                if (callSite2 == null) break block9;
                callSite = 3b.f("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15559)), (long)l);
            }
            3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15560)), (long)l), (Object)class_3322, (int)0, (int)0, (float)f, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15561)), (long)l);
        }
    }

    public void method_25419() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15562));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15563))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15564));
        3b.f("\u00ba", (Object)this, (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15565)), (long)l);
    }

    @Override
    protected double 6(Object[] objectArray) {
        return  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1584);
    }

    @Override
    protected double 6q(Object[] objectArray) {
        Object object;
        reference v0;
        block4: {
            block5: {
                long l = (Long)objectArray[0];
                long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15566))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15567));
                int n = 1Z.5();
                try {
                    try {
                        v0 = 3b.d("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1777)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15568)) ^ l));
                        object = 3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15569)), (long)l);
                        if (n == 0) break block4;
                        v0 = v0 + object * 3b.d("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1778)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15570)) ^ l));
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l2;
                        if (3b.f("\u00ba", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15571)), (long)l) == false) break block5;
                    }
                    catch (2Q q) {
                        throw 3b.a(q);
                    }
                    object = 3b.d("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1779)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15572)) ^ l));
                    break block4;
                }
                catch (2Q q) {
                    throw 3b.a(q);
                }
            }
            object = false;
        }
        return (double)(v0 + object);
    }

    @Override
    protected void 8x(Object[] objectArray) {
        block24: {
            Runnable runnable;
            CallSite callSite;
            boolean bl;
            boolean bl2;
            double d2;
            double d3;
            reference v32;
            reference v31;
            CallSite callSite2;
            CallSite callSite3;
            3h h;
            3b b;
            Object object;
            CallSite callSite4;
            reference var35_19;
            int n;
            long l;
            long l2;
            long l3;
            3h h2;
            block25: {
                block26: {
                    3b b2;
                    int n2;
                    long l4;
                    long l5;
                    block23: {
                        long l6;
                        block21: {
                            block22: {
                                Object object2;
                                3b b3;
                                CallSite callSite5;
                                reference var37_20;
                                long l7;
                                block19: {
                                    long l8;
                                    block20: {
                                        block18: {
                                            CallSite callSite6;
                                            block17: {
                                                h2 = (3h)objectArray[1];
                                                l3 = (Long)objectArray[0];
                                                long l9 = l3;
                                                long l10 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15573))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15574));
                                                long l11 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15575))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15576));
                                                long l12 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15577))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15578));
                                                l5 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15579))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15580));
                                                long l13 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15581))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15582));
                                                l2 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15583))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15584));
                                                long l14 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15585))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15586));
                                                long l15 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15587))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15588));
                                                l = l15 >>> 8;
                                                n = (int)(l15 << 56 >>> 56);
                                                l4 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15589))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15590));
                                                long l16 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15591))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15592));
                                                l8 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15593))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15594));
                                                long l17 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15595))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15596));
                                                l7 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15597))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15598));
                                                l6 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15599))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15600));
                                                Object[] objectArray2 = new Object[12];
                                                objectArray2[11] = () -> this.9(l12);
                                                objectArray2[10] = l2;
                                                objectArray2[9] = 3b.f("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15607)), (long)l3);
                                                objectArray2[8] = false;
                                                objectArray2[7] = false;
                                                objectArray2[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1588);
                                                objectArray2[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1587);
                                                objectArray2[4] = (double)(3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15605)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15606)), (long)l3) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1586)));
                                                objectArray2[3] = (double)(3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15603)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15604)), (long)l3) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1585)));
                                                objectArray2[2] = 3b.b("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1781)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15602)) ^ l3));
                                                objectArray2[1] = 3b.b("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1780)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15601)) ^ l3));
                                                objectArray2[0] = h2;
                                                3b.f("\u00ba", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15608)), (long)l3);
                                                Object[] objectArray3 = new Object[1];
                                                objectArray3[0] = l11;
                                                Object[] objectArray4 = new Object[7];
                                                objectArray4[6] = true;
                                                objectArray4[5] = 3b.f("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15617)), (long)l3);
                                                objectArray4[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1593);
                                                objectArray4[3] = new 1C((double)(3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15611)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15612)), (long)l3) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1589))), (double)(3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15613)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15614)), (long)l3) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1590))), (double)(3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15615)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15616)), (long)l3) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1591))),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1592));
                                                objectArray4[2] = 3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15609)), (long)l3), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15610)), (long)l3);
                                                objectArray4[1] = l10;
                                                objectArray4[0] = h2;
                                                3b.f("\u00ba", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15618)), (long)l3);
                                                int n3 = 1Z.0();
                                                Object[] objectArray5 = new Object[12];
                                                objectArray5[11] = () -> this.8(l14);
                                                objectArray5[10] = l2;
                                                objectArray5[9] = 3b.f("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15625)), (long)l3);
                                                objectArray5[8] = true;
                                                objectArray5[7] = true;
                                                objectArray5[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1597);
                                                objectArray5[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1596);
                                                objectArray5[4] = (double)(3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15623)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15624)), (long)l3) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1595)));
                                                objectArray5[3] = (double)(3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15621)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15622)), (long)l3) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1594)));
                                                objectArray5[2] = 3b.b("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1783)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15620)) ^ l3));
                                                objectArray5[1] = 3b.b("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1782)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15619)) ^ l3));
                                                objectArray5[0] = h2;
                                                3b.f("\u00ba", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15626)), (long)l3);
                                                var35_19 = 3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15627)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15628)), (long)l3) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1598));
                                                var37_20 = 3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15629)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15630)), (long)l3) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1599));
                                                1C c = new 1C((double)var35_19, (double)(3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15631)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15632)), (long)l3) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1600))), (double)var37_20,  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1601));
                                                Object[] objectArray6 = new Object[3];
                                                objectArray6[2] = c;
                                                objectArray6[1] = h2;
                                                objectArray6[0] = l16;
                                                3b.f("\u00ba", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15633)), (long)l3);
                                                Object[] objectArray7 = new Object[1];
                                                objectArray7[0] = l11;
                                                Object[] objectArray8 = new Object[8];
                                                objectArray8[7] = null;
                                                objectArray8[6] = 3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15636)), (long)l3), (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15637)), (long)l3);
                                                objectArray8[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1602);
                                                objectArray8[4] = c;
                                                objectArray8[3] = 3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15635)), (long)l3);
                                                objectArray8[2] = 3b.b("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1784)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15634)) ^ l3));
                                                objectArray8[1] = h2;
                                                objectArray8[0] = l13;
                                                3b.f("\u00ba", (Object)this, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15638)), (long)l3);
                                                callSite4 = 3b.f("\u00ba", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15639)), (long)l3) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1603));
                                                n2 = n3;
                                                Object[] objectArray9 = new Object[1];
                                                objectArray9[0] = l17;
                                                callSite5 = 3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15640)), (long)l3), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15641)), (long)l3);
                                                try {
                                                    b3 = this;
                                                    callSite6 = callSite5;
                                                    if (n2 != 0) break block17;
                                                    if (callSite6 == null) break block18;
                                                }
                                                catch (2Q q) {
                                                    throw 3b.a(q);
                                                }
                                                callSite6 = callSite5;
                                            }
                                            try {
                                                object2 = 3b.f("\u00ba", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15642)), (long)l3);
                                                if (n2 != 0) break block19;
                                                if (!object2) break block20;
                                            }
                                            catch (2Q q) {
                                                throw 3b.a(q);
                                            }
                                        }
                                        object2 = false;
                                        break block19;
                                    }
                                    Object[] objectArray10 = new Object[5];
                                    objectArray10[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1605);
                                    objectArray10[3] = (double)(var37_20 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1604)));
                                    objectArray10[2] = l8;
                                    objectArray10[1] = callSite5;
                                    objectArray10[0] = h2;
                                    object2 = 3b.f("\u00ba", (Object)3b.f("\u00ba", (Object)this, (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15643)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15644)), (long)l3);
                                }
                                try {
                                    3b.f("\u00aa", (Object)b3, (int)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15645)), (long)l3);
                                    b2 = this;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15646)) <= l3 || n2 != 0) break block21;
                                    if (3b.f("\u00a3", (Object)b2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15647)), (long)l3) > 0) {
                                    }
                                    break block22;
                                }
                                catch (2Q q) {
                                    throw 3b.a(q);
                                }
                                Object[] objectArray11 = new Object[6];
                                objectArray11[5] = (double)(var37_20 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1607)));
                                objectArray11[4] = (double)callSite4;
                                objectArray11[3] = (double)(var35_19 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1606)));
                                objectArray11[2] = l7;
                                objectArray11[1] = callSite5;
                                objectArray11[0] = h2;
                                callSite4 = 3b.f("\u00ba", (Object)this, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15648)), (long)l3);
                            }
                            b2 = this;
                        }
                        try {
                            try {
                                if (n2 != 0) break block23;
                                Object[] objectArray12 = new Object[1];
                                objectArray12[0] = l6;
                                if (3b.f("\u00ba", (Object)b2, (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15649)), (long)l3) == false) break block24;
                            }
                            catch (2Q q) {
                                throw 3b.a(q);
                            }
                            b2 = this;
                        }
                        catch (2Q q) {
                            throw 3b.a(q);
                        }
                    }
                    try {
                        Object[] objectArray13 = new Object[1];
                        objectArray13[0] = l5;
                        Object[] objectArray14 = new Object[1];
                        objectArray14[0] = l4;
                        object = 3b.f("\u00ba", (Object)3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)b2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15650)), (long)l3), (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15651)), (long)l3), (Object)3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15652)), (long)l3), (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15653)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15654)), (long)l3);
                        if (n2 != 0) break block25;
                        if (object != false) break block26;
                    }
                    catch (2Q q) {
                        throw 3b.a(q);
                    }
                    object = true;
                    break block25;
                }
                object = false;
            }
            Object object3 = object;
            try {
                b = this;
                h = h2;
                CallSite callSite2 = 3b.b("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1785)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15655)) ^ l3));
                callSite2 = 3b.b("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1786)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15656)) ^ l3));
                reference v32 = var35_19 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1608));
                v32 = callSite4 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1609));
                double d2 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1610);
                d2 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3b.class, 1611);
                boolean bl = false;
                bl = false;
                callSite = object3 != false ? 3b.f("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15657)), (long)l3) : 3b.f("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15658)), (long)l3);
            }
            catch (2Q q) {
                throw 3b.a(q);
            }
            try {
                runnable = object3 != false ? () -> this.0(l, (byte)n) : null;
            }
            catch (2Q q) {
                throw 3b.a(q);
            }
            Object[] objectArray15 = new Object[12];
            objectArray15[11] = runnable;
            objectArray15[10] = l2;
            objectArray15[9] = callSite;
            objectArray15[8] = bl;
            objectArray15[7] = bl2;
            objectArray15[6] = d2;
            objectArray15[5] = d3;
            objectArray15[4] = (double)v32;
            objectArray15[3] = (double)v31;
            objectArray15[2] = callSite2;
            objectArray15[1] = callSite3;
            objectArray15[0] = h;
            3b.f("\u00ba", (Object)b, (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15659)), (long)l3);
        }
    }

    private boolean 6r(Object[] objectArray) {
        Object object;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15660))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15661));
                int n = 1Z.5();
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    object = 3b.f("\u00ba", (Object)3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15662)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15663)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15664)), (long)l);
                    if (n == 0) break block2;
                    if (object != false) break block3;
                }
                catch (2Q q) {
                    throw 3b.a(q);
                }
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    private void 0(long l, byte by) {
        long l2;
        long l3 = l2 = (l << 8 | (long)by << 56 >>> 56) ^ a;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15665))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15666));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15667))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15668));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15669))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15670));
        long l7 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15671))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15672));
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = 3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15674)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15675)), (long)l2);
        objectArray2[0] = l5;
        3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15673)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15676)), (long)l2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l6;
        3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15677)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15678)), (long)l2);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = 3b.b("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1787)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15679)) ^ l2));
        objectArray4[0] = l7;
        3b.f("\u00ba", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15680)), (long)l2);
    }

    private void 8(long l) {
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15681))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15682));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15683))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15684));
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = 3b.f("\u00ba", (Object)3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15686)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15687)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15688)), (long)l);
        objectArray2[0] = l4;
        3b.f("\u00ba", (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15685)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15689)), (long)l);
        3b.f("\u00ba", (Object)3b.f("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15690)), (long)l), (Object)3b.f("\u00a3", (Object)3b.f("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15691)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15692)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15693)), (long)l);
    }

    private void 9(long l) {
        l = a ^ l;
        3b.f("\u00ba", (Object)3b.f("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15694)), (long)l), (Object)3b.f("\u00a3", (Object)3b.f("\u00d0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15695)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15696)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15697)), (long)l);
    }

    @Override
    protected boolean 0(Object[] objectArray) {
        boolean bl;
        block22: {
            block23: {
                Object object;
                block26: {
                    3b b;
                    long l;
                    long l2;
                    block24: {
                        block25: {
                            Object object2;
                            int n;
                            block20: {
                                boolean bl2 = ((Integer)objectArray[1]).intValue();
                                l2 = (Long)objectArray[2];
                                l = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15698))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15699));
                                n = 1Z.0();
                                try {
                                    try {
                                        block21: {
                                            try {
                                                try {
                                                    try {
                                                        object2 = bl2;
                                                        if (n != 0) break block20;
                                                        if (object2 == 3b.d("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1788)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15700)) ^ l2))) break block21;
                                                    }
                                                    catch (2Q q) {
                                                        throw 3b.a(q);
                                                    }
                                                    bl = bl2;
                                                    if (n != 0) break block22;
                                                }
                                                catch (2Q q) {
                                                    throw 3b.a(q);
                                                }
                                                if (bl != 3b.d("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1789)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15701)) ^ l2))) break block23;
                                            }
                                            catch (2Q q) {
                                                throw 3b.a(q);
                                            }
                                        }
                                        b = this;
                                        if (n != 0) break block24;
                                    }
                                    catch (2Q q) {
                                        throw 3b.a(q);
                                    }
                                    object2 = 3b.f("\u00a3", (Object)b, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15702)), (long)l2);
                                }
                                catch (2Q q) {
                                    throw 3b.a(q);
                                }
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (!object2) break block25;
                                                b = this;
                                                if (n != 0) break block24;
                                            }
                                            catch (2Q q) {
                                                throw 3b.a(q);
                                            }
                                            if (3b.f("\u00a3", (Object)b, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15703)), (long)l2) == null) break block25;
                                        }
                                        catch (2Q q) {
                                            throw 3b.a(q);
                                        }
                                        object = 3b.f("\u00ba", (Object)3b.b("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1790)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15704)) ^ l2)), (Object)3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15705)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15706)), (long)l2);
                                        if (n != 0) break block26;
                                    }
                                    catch (2Q q) {
                                        throw 3b.a(q);
                                    }
                                    if (object) break block25;
                                }
                                catch (2Q q) {
                                    throw 3b.a(q);
                                }
                                return false;
                            }
                            catch (2Q q) {
                                throw 3b.a(q);
                            }
                        }
                        b = this;
                    }
                    3b.f("\u00ba", (Object)b, (long)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15707)), (long)l2);
                    object = true;
                }
                return object;
            }
            bl = false;
        }
        return bl;
    }

    @Override
    protected 3_ 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        return 3b.f("\u00a3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15708)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        3b.a = d.a(-2880880831398815111L, 6474868981235928449L, MethodHandles.lookup().lookupClass()).a(277011448633568L);
                        3b.p = new Object[82];
                        3b.t = new String[82];
                        3b.c();
                        3b.i = new HashMap<K, V>(13);
                        var11 = 3b.a ^ 116024038009333L;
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
                        var17_5 = "\u00c7x\u00eb^w\u0014Fy,\u00ab\u001f\u008aC4\"\u00ce\u0010\u00cf&\u0018_-\u0082j>-\u0096\u0097O<\u008bk\u00a1\u0010\u00f3\u00fd\u00a9\u0097\u00e7N\u00a5\u00b2\u009b\u000e\u00ed\u00a4\u00a9n\u00b4`\u0010\u00f3\u0006\u00990\u000e,\u00cf\u00e3)a\u00e4\u00feKB/\u00aa\u0010\fo\u00bf0\u0004\u00a1l\u00e6\u00caS\u001c\u00a0\u0011\u00f5\u0018d(\u0001\u0081\u0016J\u0090i\u00a7J}9\u0085,\u0099)t\u001f\u00e3H1z\"\u00f2\u0019$\u00d2H\u0086\u0096nY\u00c7\u00dcG\u001a28\u00a9\u00e3\b\u00dd";
                        var19_6 = "\u00c7x\u00eb^w\u0014Fy,\u00ab\u001f\u008aC4\"\u00ce\u0010\u00cf&\u0018_-\u0082j>-\u0096\u0097O<\u008bk\u00a1\u0010\u00f3\u00fd\u00a9\u0097\u00e7N\u00a5\u00b2\u009b\u000e\u00ed\u00a4\u00a9n\u00b4`\u0010\u00f3\u0006\u00990\u000e,\u00cf\u00e3)a\u00e4\u00feKB/\u00aa\u0010\fo\u00bf0\u0004\u00a1l\u00e6\u00caS\u001c\u00a0\u0011\u00f5\u0018d(\u0001\u0081\u0016J\u0090i\u00a7J}9\u0085,\u0099)t\u001f\u00e3H1z\"\u00f2\u0019$\u00d2H\u0086\u0096nY\u00c7\u00dcG\u001a28\u00a9\u00e3\b\u00dd".length();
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
                            var20_3[var18_4++] = 3b.b(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "w\u00ea\u00d0is\u00b2B\u00bf\u00b7T\u00ae\u00aa\u00c0\u0090\u00e5j\u00107\u0001Wa\u00ab\u0098\u001d\u00b2\u0081M|\u00fd\u00ce4T\u00f7";
                            var19_6 = "w\u00ea\u00d0is\u00b2B\u00bf\u00b7T\u00ae\u00aa\u00c0\u0090\u00e5j\u00107\u0001Wa\u00ab\u0098\u001d\u00b2\u0081M|\u00fd\u00ce4T\u00f7".length();
                            var16_7 = 16;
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
                            var20_3[var18_4++] = 3b.b(var21_9).intern();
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
                3b.b = var20_3;
                3b.h = new String[8];
                3b.o = new HashMap<K, V>(13);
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
                var6_12 = new long[6];
                var3_13 = 0;
                var4_14 = "2(\u00b6e\u00c3\u00a2\u00d0\"k>\u001c5z\u00f4\u0018f=\"\u008b\u00d4\u00a0\u00db\u00f4\u0015g\u0099\u007f\u0014QK\u0007n";
                var5_15 = "2(\u00b6e\u00c3\u00a2\u00d0\"k>\u001c5z\u00f4\u0018f=\"\u008b\u00d4\u00a0\u00db\u00f4\u0015g\u0099\u007f\u0014QK\u0007n".length();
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
                    var4_14 = "\u00e8\u00dby~\u00eb\u00ddb\u00a3\u00f2\u008f\u0094\u00f7\u00ba\u00f62I";
                    var5_15 = "\u00e8\u00dby~\u00eb\u00ddb\u00a3\u00f2\u008f\u0094\u00f7\u00ba\u00f62I".length();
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
        3b.j = var6_12;
        3b.n = new Integer[6];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static String b(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1791)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15709))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1792));
        if (h[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8689)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8690)), new IvParameterSpec(new byte[8])};
                    i.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8691), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8692));
            3b.h[n2] = 3b.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 3b.b(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8693)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8694)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8695)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15710))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1793));
        if (3b.n[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = j[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])o.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8696)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8697)), new IvParameterSpec(new byte[8])};
                    o.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8698), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1794))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1795))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1796))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3b.class, 1797));
            3b.n[n2] = n3;
        }
        return 3b.n[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 3b.d(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8699)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8700)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8701)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (t[n3] != null) {
            return n3;
        }
        Object object = p[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 4;
            case 1 -> 46;
            case 2 -> 57;
            case 3 -> 6;
            case 4 -> 36;
            case 5 -> 22;
            case 6 -> 0;
            case 7 -> 40;
            case 8 -> 17;
            case 9 -> 58;
            case 10 -> 24;
            case 11 -> 25;
            case 12 -> 47;
            case 13 -> 26;
            case 14 -> 7;
            case 15 -> 34;
            case 16 -> 52;
            case 17 -> 51;
            case 18 -> 21;
            case 19 -> 61;
            case 20 -> 18;
            case 21 -> 37;
            case 22 -> 8;
            case 23 -> 19;
            case 24 -> 39;
            case 25 -> 55;
            case 26 -> 45;
            case 27 -> 50;
            case 28 -> 10;
            case 29 -> 59;
            case 30 -> 32;
            case 31 -> 27;
            case 32 -> 44;
            case 33 -> 49;
            case 34 -> 60;
            case 35 -> 23;
            case 36 -> 63;
            case 37 -> 14;
            case 38 -> 48;
            case 39 -> 1;
            case 40 -> 15;
            case 41 -> 38;
            case 42 -> 5;
            case 43 -> 31;
            case 44 -> 56;
            case 45 -> 42;
            case 46 -> 28;
            case 47 -> 2;
            case 48 -> 3;
            case 49 -> 53;
            case 50 -> 20;
            case 51 -> 12;
            case 52 -> 54;
            case 53 -> 62;
            case 54 -> 35;
            case 55 -> 9;
            case 56 -> 16;
            case 57 -> 13;
            case 58 -> 41;
            case 59 -> 33;
            case 60 -> 29;
            case 61 -> 30;
            case 62 -> 43;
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
        3b.t[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = p;
        p[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8702);
        objectArray[1] = Boolean.TYPE;
        3b.t[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8703);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8704);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8705);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8706);
        objectArray[5] = Integer.TYPE;
        3b.t[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8707);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8708);
        objectArray[7] = Long.TYPE;
        3b.t[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8709);
        objectArray[8] = Void.TYPE;
        3b.t[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8710);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8711);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8712);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8713);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8714);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8715);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8716);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8717);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8718);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8719);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8720);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8721);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8722);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8723);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8724);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8725);
        objectArray[24] = Double.TYPE;
        3b.t[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8726);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8727);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8728);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8729);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8730);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8731);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8732);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8733);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8734);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8735);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8736);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8737);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8738);
        objectArray[37] = Float.TYPE;
        3b.t[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8739);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8740);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8741);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8742);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8743);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8744);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8745);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8746);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8747);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8748);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8749);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8750);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8751);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8752);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8753);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8754);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8755);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8756);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8757);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8758);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8759);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8760);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8761);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8762);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8763);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8764);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8765);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8766);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8767);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8768);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8769);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8770);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8771);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8772);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8773);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8774);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8775);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8776);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8777);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8778);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8779);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8780);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8781);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8782);
        Object[] objectArray2 = objectArray;
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8783);
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 3b.i(l, l2);
            object = p[n];
            try {
                if (!(object instanceof String)) break block2;
                3b.p[n] = clazz = Class.forName(t[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = 3b.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 3b.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = 3b.i(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            String string = t[n];
            int n2 = string.indexOf(8);
            Class clazz = 3b.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 3b.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 3b.e(clazz3, string2, clazz2)) != null) {
                    3b.p[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 3b.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        3b.p[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8784))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 3b.j( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15711), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8785)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 3b.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 3b.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = 3b.i(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = t[n];
                int n3 = string2.indexOf(8);
                clazz3 = 3b.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 3b.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 3b.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        3b.p[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8786))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 3b.j( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15712), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 3b.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        3b.p[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8787))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 3b.j( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3b.class, 15713), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8788)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8789));
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a3' || c == '\u00aa' || c == '\u00d0' || c == '\u00f3') {
                field = 3b.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00aa' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 3b.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ba' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00f5' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8790)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8791)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8792)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 3b.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8793)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8794)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3b.class, 8795)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(3b.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(3b.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(3b.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

