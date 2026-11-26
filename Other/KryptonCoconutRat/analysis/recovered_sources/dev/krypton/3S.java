/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.0w;
import dev.krypton.1C;
import dev.krypton.2Q;
import dev.krypton.38;
import dev.krypton.3M;
import dev.krypton.3_;
import dev.krypton.3h;
import dev.krypton.4D;
import dev.krypton.7t;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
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
import net.minecraft.class_332;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 3S
extends 3M {
    private static final int 9j;
    private final 4D 0;
    private final List 4;
    private final 3_ 9h;
    private 7t 7;
    private String 1;
    private double 9R;
    private double 9X;
    private double 9S;
    private long 91;
    private boolean 2;
    private double 9E;
    private 1C 3h;
    private static final long a;
    private static final String[] b;
    private static final String[] h;
    private static final Map i;
    private static final long[] j;
    private static final Integer[] n;
    private static final Map o;
    private static final Object[] p;
    private static final String[] t;
    private static transient /* synthetic */ String HVcpxTiKZM = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private 3S(byte var1_1, int var2_2, int var3_3, 4D var4_4) {
        v0 = var5_5 = ((long)var1_1 << 56 | (long)var2_2 << 32 >>> 8 | (long)var3_3 << 40 >>> 40) ^ 3S.a;
        var7_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13380))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13381));
        var9_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13382))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13383));
        var11_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13384))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13385));
        var13_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13386))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13387));
        var15_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13388))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13389));
        v1 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13390))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13391));
        var17_11 = (int)(v1 >>> 48);
        var18_12 = (int)(v1 << 16 >>> 48);
        var19_13 = (int)(v1 << 32 >>> 32);
        v2 = new Object[1];
        v2[0] = var11_8;
        super(var7_6, var4_4.0(v2));
        this.4 = new ArrayList<E>();
        v3 = 38.9();
        this.9h = new 3_( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7973), (short)var17_11, (char)var18_12, (int)3S.d("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1585)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13392)) ^ var5_5)), var19_13);
        3S.f("\u00e5", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7974)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13393)), (long)var5_5);
        this.0 = var4_4;
        var20_14 = v3;
        v4 = new Object[1];
        v4[0] = var13_9;
        var21_15 = 3S.f("f", (Object)3S.f("f", (Object)var4_4, (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13394)), (long)var5_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13395)), (long)var5_5);
        block2: while (3S.f("f", (Object)var21_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13396)), (long)var5_5) != false) {
            var22_16 = (String)3S.f("f", (Object)var21_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13397)), (long)var5_5);
            if (var3_3 <= 0) ** GOTO lbl35
            try {
                while (var20_14 != null) {
                    3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13398)), (long)var5_5), (Object)new 7t(var15_10, var22_16), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13399)), (long)var5_5);
lbl35:
                    // 2 sources

                    if (var20_14 != null) continue block2;
                    if (var2_2 < 0) continue;
                    break block2;
                }
                return;
            }
            catch (2Q v5) {
                throw 3S.a(v5);
            }
        }
        v6 = new Object[3];
        v6[2] = var9_7;
        v6[1] = 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13401)), (long)var5_5);
        v6[0] = 3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1586)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13400)) ^ var5_5));
        3S.f("f", (Object)this, (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13402)), (long)var5_5);
    }

    @Override
    public void method_25394(class_332 class_3322, int n, int n2, float f) {
        block9: {
            CallSite callSite;
            long l;
            block10: {
                CallSite callSite2;
                block8: {
                    l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13403));
                    String[] stringArray = 38.9();
                    try {
                        try {
                            try {
                                callSite2 = 3S.f("\u00eb", (Object)3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13404)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13405)), (long)l);
                                if (stringArray == null) break block8;
                                if (callSite2 != this) break block9;
                            }
                            catch (2Q q) {
                                throw 3S.a(q);
                            }
                            callSite = 3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13406)), (long)l);
                            if (stringArray == null) break block10;
                        }
                        catch (2Q q) {
                            throw 3S.a(q);
                        }
                        callSite2 = 3S.f("\u00eb", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13407)), (long)l);
                    }
                    catch (2Q q) {
                        throw 3S.a(q);
                    }
                }
                if (callSite2 == null) break block9;
                callSite = 3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13408)), (long)l);
            }
            3S.f("f", (Object)3S.f("\u00eb", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13409)), (long)l), (Object)class_3322, (int)0, (int)0, (float)f, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13410)), (long)l);
        }
    }

    public void method_25419() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13411));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13412))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13413));
        int n = (int)(l2 >>> 48);
        long l3 = l2 << 16 >>> 16;
        3S.f("f", (Object)this, (short)((short)n), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13414)), (long)l);
    }

    @Override
    protected double 6(Object[] objectArray) {
        return  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1282);
    }

    @Override
    protected double 6q(Object[] objectArray) {
        Object object;
        block6: {
            block5: {
                3S s;
                long l;
                block4: {
                    l = (Long)objectArray[0];
                    String[] stringArray = 38.9();
                    try {
                        try {
                            s = this;
                            if (stringArray == null) break block4;
                            if (!(3S.f("\u00eb", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13415)), (long)l) > ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1283)))) break block5;
                        }
                        catch (2Q q) {
                            throw 3S.a(q);
                        }
                        s = this;
                    }
                    catch (2Q q) {
                        throw 3S.a(q);
                    }
                }
                object = 3S.f("\u00eb", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13416)), (long)l);
                break block6;
            }
            object =  /* dynamic constant */ (Object)(Object)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1284);
        }
        return (double)object;
    }

    @Override
    protected void 3E(Object[] objectArray) {
        block12: {
            Object[] objectArray2;
            3S s;
            long l;
            block10: {
                CallSite callSite;
                long l2;
                block11: {
                    CallSite callSite2;
                    String[] stringArray;
                    long l3;
                    String string;
                    block9: {
                        block8: {
                            l = (Long)objectArray[0];
                            string = (String)objectArray[1];
                            long l4 = l;
                            l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13417))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13418));
                            l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13419))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13420));
                            stringArray = 38.9();
                            try {
                                try {
                                    if (3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13421)), (long)l) == null || 3S.f("f", (Object)3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1587)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13422)) ^ l)), (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13423)), (long)l) != false) break block8;
                                }
                                catch (2Q q) {
                                    throw 3S.a(q);
                                }
                                callSite2 = 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13424)), (long)l);
                                break block9;
                            }
                            catch (2Q q) {
                                throw 3S.a(q);
                            }
                        }
                        callSite2 = null;
                    }
                    callSite = callSite2;
                    try {
                        try {
                            s = this;
                            objectArray2 = stringArray;
                            if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13425))) break block10;
                            if (objectArray2 == null) break block11;
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = string;
                            objectArray3[0] = l3;
                            super.3E(objectArray3);
                            if (callSite == null) break block12;
                        }
                        catch (2Q q) {
                            throw 3S.a(q);
                        }
                        s = this;
                    }
                    catch (2Q q) {
                        throw 3S.a(q);
                    }
                }
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l2;
                objectArray2 = objectArray4;
                objectArray4[0] = callSite;
            }
            3S.f("f", (Object)s, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13426)), (long)l);
        }
    }

    @Override
    protected void 2u(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13427))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13428));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1285);
        objectArray2[2] = l2;
        objectArray2[1] = (double)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13430)), (long)l);
        objectArray2[0] = (double)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13429)), (long)l);
        3S.f("\u00e5", (Object)this, (double)3S.f("j", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13431)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13432)), (long)l);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    protected void 8x(Object[] var1_1) {
        block36: {
            block29: {
                block30: {
                    block31: {
                        block26: {
                            block27: {
                                block28: {
                                    block24: {
                                        block25: {
                                            block38: {
                                                block37: {
                                                    var2_2 = (Long)var1_1[0];
                                                    var4_3 = (3h)var1_1[1];
                                                    v0 = var2_2;
                                                    var5_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13433))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13434));
                                                    var7_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13435))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13436));
                                                    var9_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13437))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13438));
                                                    var11_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13439))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13440));
                                                    var13_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13441))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13442));
                                                    var15_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13443))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13444));
                                                    var17_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13445))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13446));
                                                    v1 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13447))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13448));
                                                    var19_11 = (int)(v1 >>> 32);
                                                    var20_12 = (int)(v1 << 32 >>> 48);
                                                    var21_13 = (int)(v1 << 48 >>> 48);
                                                    var22_14 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13449))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13450));
                                                    var24_15 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13451))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13452));
                                                    var26_16 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13453))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13454));
                                                    var28_17 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13455))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13456));
                                                    v2 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13457))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13458));
                                                    var30_18 = (int)(v2 >>> 48);
                                                    var31_19 = v2 << 16 >>> 16;
                                                    var33_20 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13459))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13460));
                                                    var35_21 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13461))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13462));
                                                    v3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13463))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13464));
                                                    var37_22 = (int)(v3 >>> 32);
                                                    var38_23 = (int)(v3 << 32 >>> 56);
                                                    var39_24 = (int)(v3 << 40 >>> 40);
                                                    v4 = new Object[12];
                                                    v4[11] = (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, 0(int char short ), ()V)((3S)this, (int)var19_11, (char)((char)var20_12), (short)((short)var21_13));
                                                    v4[10] = var11_7;
                                                    v4[9] = 3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13471)), (long)var2_2);
                                                    v4[8] = false;
                                                    v4[7] = false;
                                                    v4[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1289);
                                                    v4[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1288);
                                                    v4[4] = (double)(3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13469)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13470)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1287)));
                                                    v4[3] = (double)(3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13467)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13468)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1286)));
                                                    v4[2] = 3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1589)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13466)) ^ var2_2));
                                                    v4[1] = 3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1588)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13465)) ^ var2_2));
                                                    v4[0] = var4_3;
                                                    3S.f("f", (Object)this, (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13472)), (long)var2_2);
                                                    v5 = 38.9();
                                                    v6 = new Object[1];
                                                    v6[0] = var7_5;
                                                    v7 = new Object[7];
                                                    v7[6] = true;
                                                    v7[5] = 3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13481)), (long)var2_2);
                                                    v7[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1294);
                                                    v7[3] = new 1C((double)(3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13475)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13476)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1290))), (double)(3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13477)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13478)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1291))), (double)(3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13479)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13480)), (long)var2_2) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1292))),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1293));
                                                    v7[2] = 3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13473)), (long)var2_2), (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13474)), (long)var2_2);
                                                    v7[1] = var5_4;
                                                    v7[0] = var4_3;
                                                    3S.f("f", (Object)this, (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13482)), (long)var2_2);
                                                    var46_25 = v5;
                                                    v8 = new Object[12];
                                                    v8[11] = (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, 9(short long ), ()V)((3S)this, (short)((short)var30_18), (long)var31_19);
                                                    v8[10] = var11_7;
                                                    v8[9] = 3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13489)), (long)var2_2);
                                                    v8[8] = true;
                                                    v8[7] = true;
                                                    v8[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1298);
                                                    v8[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1297);
                                                    v8[4] = (double)(3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13487)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13488)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1296)));
                                                    v8[3] = (double)(3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13485)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13486)), (long)var2_2) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1295)));
                                                    v8[2] = 3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1591)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13484)) ^ var2_2));
                                                    v8[1] = 3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1590)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13483)) ^ var2_2));
                                                    v8[0] = var4_3;
                                                    3S.f("f", (Object)this, (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13490)), (long)var2_2);
                                                    var47_26 = 3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13491)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13492)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1299));
                                                    var49_27 = 3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13493)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13494)), (long)var2_2) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1300));
                                                    3S.f("\u00e5", (Object)this, (1C)new 1C((double)3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13495)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13496)), (long)var2_2), (double)(3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13497)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13498)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1301))), (double)3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13499)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13500)), (long)var2_2), (double)(3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13501)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13502)), (long)var2_2) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1302)))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13503)), (long)var2_2);
                                                    var51_28 /* !! */  = 3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13504)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13505)), (long)var2_2);
                                                    v9 = new Object[1];
                                                    v9[0] = var26_16;
                                                    var52_29 = 3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13506)), (long)var2_2), (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13507)), (long)var2_2);
                                                    v10 = var52_29;
                                                    if (var46_25 == null) break block24;
                                                    if (v10 == null) ** GOTO lbl121
                                                    break block37;
                                                    catch (2Q v11) {
                                                        throw 3S.a(v11);
                                                    }
                                                }
                                                v10 = var52_29;
                                                if (var46_25 == null) break block24;
                                                break block38;
                                                catch (2Q v12) {
                                                    throw 3S.a(v12);
                                                }
                                            }
                                            try {
                                                block39: {
                                                    if (3S.f("f", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13508)), (long)var2_2) == false) break block25;
                                                    break block39;
                                                    catch (2Q v13) {
                                                        throw 3S.a(v13);
                                                    }
                                                }
                                                v10 = 3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1592)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13509)) ^ var2_2));
                                                break block24;
                                            }
                                            catch (2Q v14) {
                                                throw 3S.a(v14);
                                            }
                                        }
                                        v10 = var52_29;
                                    }
                                    var53_30 = v10;
                                    v15 = new Object[5];
                                    v15[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1304);
                                    v15[3] = (double)(var49_27 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1303)));
                                    v15[2] = var22_14;
                                    v15[1] = var53_30;
                                    v15[0] = var4_3;
                                    var54_31 = (double)(3S.f("f", (Object)3S.f("f", (Object)this, (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13510)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13511)), (long)var2_2) * 3S.d("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1593)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13512)) ^ var2_2)));
                                    3S.f("\u00e5", (Object)this, (double)(( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1305)) + (double)(var51_28 /* !! */  + true) * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1306)) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1307)) + var54_31 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1308))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13513)), (long)var2_2);
                                    v16 = 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13514)), (long)var2_2);
                                    if (var46_25 == null) break block26;
                                    try {
                                        block40: {
                                            v17 /* !! */  =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1309);
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13515)) < var2_2) break block27;
                                            if (v16 != v17 /* !! */ ) break block28;
                                            break block40;
                                            catch (2Q v18) {
                                                throw 3S.a(v18);
                                            }
                                        }
                                        v19 = new Object[4];
                                        v19[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1313);
                                        v19[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1312);
                                        v19[1] = var13_8;
                                        v19[0] = ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1310)) + 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13516)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1311));
                                        3S.f("\u00e5", (Object)this, (double)3S.f("j", (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13517)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13518)), (long)var2_2);
                                    }
                                    catch (2Q v20) {
                                        throw 3S.a(v20);
                                    }
                                }
                                v21 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1314);
                                v17 /* !! */  = (double)(3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13519)), (long)var2_2) - 3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13520)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13521)), (long)var2_2));
                            }
                            v16 = var56_32 = 3S.f("j", (double)v21, (double)v17 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13522)), (long)var2_2);
                        }
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13523)) < var2_2) break block29;
                        if (var46_25 == null) break block29;
                        try {
                            block41: {
                                v22 = this;
                                if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13524))) break block30;
                                if (3S.f("\u00eb", (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13525)), (long)var2_2) == false) break block31;
                                break block41;
                                catch (2Q v23) {
                                    throw 3S.a(v23);
                                }
                            }
                            3S.f("\u00e5", (Object)this, (boolean)3S.d("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1594)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13526)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13527)), (long)var2_2);
                            3S.f("\u00e5", (Object)this, (double)var56_32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13528)), (long)var2_2);
                        }
                        catch (2Q v24) {
                            throw 3S.a(v24);
                        }
                    }
                    v25 = new Object[4];
                    v25[3] = (double)var56_32;
                    v25[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1315);
                    v25[1] = var13_8;
                    v25[0] = (double)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13529)), (long)var2_2);
                    3S.f("\u00e5", (Object)this, (double)3S.f("j", (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13530)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13531)), (long)var2_2);
                    v22 = this;
                }
                v26 = new Object[4];
                v26[3] = (double)var56_32;
                v26[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1316);
                v26[1] = var13_8;
                v26[0] = (double)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13532)), (long)var2_2);
                3S.f("\u00e5", (Object)v22, (double)3S.f("j", (Object)v26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13533)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13534)), (long)var2_2);
                v27 = new Object[5];
                v27[4] = (double)3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13541)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13542)), (long)var2_2);
                v27[3] = var15_9;
                v27[2] = (double)3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13539)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13540)), (long)var2_2);
                v27[1] = (double)3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13537)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13538)), (long)var2_2);
                v27[0] = (double)3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13535)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13536)), (long)var2_2);
                3S.f("f", (Object)var4_3, (Object)v27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13543)), (long)var2_2);
            }
            try {
                block34: {
                    block35: {
                        block33: {
                            block32: {
                                try {
                                    v28 = this;
                                    v29 = var4_3;
                                    v30 /* !! */  = var51_28 /* !! */ ;
                                    if (var2_2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13544))) {
                                        if (v30 /* !! */  != true) break block32;
                                        v30 /* !! */  =  /* dynamic constant */ (CallSite)(CallSite)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1595);
                                    }
                                    v31 = 3S.b("n", (int)v30 /* !! */ , (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13545)) ^ var2_2));
                                    break block33;
                                }
                                catch (2Q v32) {
                                    throw 3S.a(v32);
                                }
                            }
                            v31 = 3S.f("f", (Object)3S.f("f", (Object)3S.f("f", (Object)new StringBuilder(), (int)var51_28 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13546)), (long)var2_2), (Object)3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1596)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13547)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13548)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13549)), (long)var2_2);
                        }
                        var40_33 = 3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13550)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13551)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1317)) - 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13552)), (long)var2_2);
                        var42_34 = var47_26;
                        var44_35 = v31;
                        var45_36 = v29;
                        v33 = new Object[5];
                        v33[4] = (double)var40_33;
                        v33[3] = (double)var42_34;
                        v33[2] = var44_35;
                        v33[1] = var45_36;
                        v33[0] = var28_17;
                        var58_37 = 3S.f("f", (Object)v28, (Object)v33, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13553)), (long)var2_2);
                        var60_38 = new 1C((double)var47_26, (double)var58_37, (double)var49_27, (double)(var51_28 /* !! */  + true) * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1318)));
                        v34 = new Object[3];
                        v34[2] = var60_38;
                        v34[1] = var4_3;
                        v34[0] = var24_15;
                        3S.f("f", (Object)this, (Object)v34, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13554)), (long)var2_2);
                        for (var61_39 = 0; var61_39 < var51_28 /* !! */ ; ++var61_39) {
                            try {
                                v35 = this;
                                v36 = var46_25;
                                if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13555))) break block34;
                                if (v36 == null) break block35;
                                v37 = new Object[8];
                                v37[7] = (7t)3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13556)), (long)var2_2), (int)var61_39, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13557)), (long)var2_2);
                                v37[6] = var39_24;
                                v37[5] = (int)((byte)var38_23);
                                v37[4] = var37_22;
                                v37[3] = (int)(var51_28 /* !! */  + true);
                                v37[2] = var61_39;
                                v37[1] = var60_38;
                                v37[0] = var4_3;
                                3S.f("f", (Object)v35, (Object)v37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13558)), (long)var2_2);
                                if (var46_25 != null) continue;
                            }
                            catch (2Q v38) {
                                throw 3S.a(v38);
                            }
                            if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13559))) break block36;
                            0Z.7(new String[4]);
                            break;
                        }
                        v39 = new Object[4];
                        v39[3] = (int)var51_28 /* !! */ ;
                        v39[2] = var9_6;
                        v39[1] = var60_38;
                        v39[0] = var4_3;
                        3S.f("f", (Object)this, (Object)v39, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13560)), (long)var2_2);
                        v35 = this;
                    }
                    v40 = new Object[6];
                    v40[5] = (double)(var49_27 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1321)));
                    v40[4] = (double)(3S.f("f", (Object)var60_38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13561)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1320)));
                    v40[3] = (double)(var47_26 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1319)));
                    v40[2] = var33_20;
                    v40[1] = var53_30;
                    v36 = v40;
                    v40[0] = var4_3;
                }
                3S.f("f", (Object)v35, (Object)v36, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13562)), (long)var2_2);
            }
            catch (Throwable var62_40) {
                v41 = new Object[1];
                v41[0] = var17_10;
                3S.f("f", (Object)var4_3, (Object)v41, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13564)), (long)var2_2);
                throw var62_40;
            }
            v42 = new Object[1];
            v42[0] = var17_10;
            3S.f("f", (Object)var4_3, (Object)v42, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13563)), (long)var2_2);
        }
        v43 = new Object[7];
        v43[6] = (long)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13568)), (long)var2_2);
        v43[5] = (double)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13567)), (long)var2_2);
        v43[4] = (double)var56_32;
        v43[3] = (double)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13566)), (long)var2_2);
        v43[2] = 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13565)), (long)var2_2);
        v43[1] = var4_3;
        v43[0] = var35_21;
        3S.f("f", (Object)this, (Object)v43, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13569)), (long)var2_2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void 7(Object[] objectArray) {
        Object[] objectArray2;
        3S s;
        long l;
        block35: {
            CallSite callSite;
            long l2;
            3h h;
            block36: {
                CallSite callSite2;
                3h h2;
                1C c;
                String[] stringArray;
                long l3;
                long l4;
                long l5;
                long l6;
                long l7;
                int n;
                int n2;
                int n3;
                7t t;
                block37: {
                    int n4;
                    long l8;
                    block30: {
                        long l9;
                        Object[] objectArray3;
                        3S s2;
                        block31: {
                            reference var44_27;
                            long l10;
                            long l11;
                            long l12;
                            block32: {
                                int n5;
                                CallSite callSite3;
                                3h h3;
                                3S s3;
                                long l13;
                                block33: {
                                    block34: {
                                        int n6;
                                        block29: {
                                            String[] stringArray2;
                                            block27: {
                                                block28: {
                                                    CallSite callSite4;
                                                    long l14;
                                                    int n7;
                                                    block26: {
                                                        CallSite callSite5;
                                                        CallSite callSite6;
                                                        block25: {
                                                            h = (3h)objectArray[0];
                                                            n7 = (Integer)objectArray[5];
                                                            t = (7t)objectArray[7];
                                                            n3 = (Integer)objectArray[4];
                                                            1C c2 = (1C)objectArray[1];
                                                            n6 = (Integer)objectArray[6];
                                                            n2 = (Integer)objectArray[3];
                                                            n = (Integer)objectArray[2];
                                                            long l15 = l = ((long)n3 << 32 | (long)n7 << 56 >>> 32 | (long)n6 << 40 >>> 40) ^ a;
                                                            long l16 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13570))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13571));
                                                            l8 = l16 >>> 8;
                                                            n4 = (int)(l16 << 56 >>> 56);
                                                            l14 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13572))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13573));
                                                            l12 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13574))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13575));
                                                            l7 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13576))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13577));
                                                            l13 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13578))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13579));
                                                            l6 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13580))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13581));
                                                            l5 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13582))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13583));
                                                            l11 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13584))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13585));
                                                            l4 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13586))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13587));
                                                            l10 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13588))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13589));
                                                            long l17 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13590))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13591));
                                                            l3 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13592))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13593));
                                                            l2 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13594))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13595));
                                                            stringArray = 38.9();
                                                            Object[] objectArray4 = new Object[3];
                                                            objectArray4[2] = n;
                                                            objectArray4[1] = l17;
                                                            objectArray4[0] = c2;
                                                            callSite = 3S.f("f", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13596)), (long)l);
                                                            try {
                                                                try {
                                                                    try {
                                                                        callSite6 = 3S.f("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13597)), (long)l);
                                                                        callSite5 = 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13598)), (long)l);
                                                                        if (stringArray == null) break block25;
                                                                        if (callSite6 < 3S.f("f", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13599)), (long)l)) return;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 3S.a(q);
                                                                    }
                                                                    callSite4 = callSite;
                                                                    if (stringArray == null) break block26;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 3S.a(q);
                                                                }
                                                                callSite6 = 3S.f("f", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13600)), (long)l);
                                                                callSite5 = 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13601)), (long)l);
                                                            }
                                                            catch (2Q q) {
                                                                throw 3S.a(q);
                                                            }
                                                        }
                                                        try {
                                                            if (callSite6 > 3S.f("f", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13602)), (long)l)) {
                                                                return;
                                                            }
                                                        }
                                                        catch (2Q q) {
                                                            throw 3S.a(q);
                                                        }
                                                        callSite4 = callSite;
                                                    }
                                                    var44_27 = 3S.f("f", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13603)), (long)l) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1322));
                                                    try {
                                                        try {
                                                            stringArray2 = stringArray;
                                                            if (n7 <= 0) break block27;
                                                            if (stringArray2 == null) break block28;
                                                            if (3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13604)), (long)l) != t) break block29;
                                                        }
                                                        catch (2Q q) {
                                                            throw 3S.a(q);
                                                        }
                                                        Object[] objectArray5 = new Object[8];
                                                        objectArray5[7] = 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13611)), (long)l);
                                                        objectArray5[6] = 3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1598)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13610)) ^ l));
                                                        objectArray5[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1325);
                                                        objectArray5[4] = new 1C((double)(var44_27 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1323))), (double)3S.f("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13607)), (long)l), (double)(3S.f("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13608)), (long)l) - var44_27 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1324))), (double)3S.f("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13609)), (long)l));
                                                        objectArray5[3] = 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13606)), (long)l);
                                                        objectArray5[2] = 3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1597)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13605)) ^ l));
                                                        objectArray5[1] = h;
                                                        objectArray5[0] = l14;
                                                        3S.f("f", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13612)), (long)l);
                                                    }
                                                    catch (2Q q) {
                                                        throw 3S.a(q);
                                                    }
                                                }
                                                stringArray2 = stringArray;
                                            }
                                            if (stringArray2 != null) break block37;
                                        }
                                        c = new 1C((double)(var44_27 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1326))), (double)3S.f("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13613)), (long)l), (double)(3S.f("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13614)), (long)l) - var44_27 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1327))), (double)3S.f("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13615)), (long)l));
                                        try {
                                            try {
                                                try {
                                                    if (stringArray == null) break block30;
                                                    s2 = this;
                                                    Object[] objectArray6 = new Object[4];
                                                    objectArray6[3] = 0;
                                                    objectArray6[2] = 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13616)), (long)l);
                                                    objectArray6[1] = l7;
                                                    objectArray3 = objectArray6;
                                                    objectArray6[0] = c;
                                                    l9 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13617);
                                                    if (n6 <= 0) break block31;
                                                    if (3S.f("f", (Object)s2, (Object)objectArray3, (long)l9, (long)l) == false) break block32;
                                                }
                                                catch (2Q q) {
                                                    throw 3S.a(q);
                                                }
                                                s3 = this;
                                                h3 = h;
                                                callSite3 = callSite;
                                                n5 = n;
                                                if (stringArray == null) break block33;
                                            }
                                            catch (2Q q) {
                                                throw 3S.a(q);
                                            }
                                            if (n5 != 0) break block34;
                                        }
                                        catch (2Q q) {
                                            throw 3S.a(q);
                                        }
                                        n5 = 1;
                                        break block33;
                                    }
                                    n5 = 0;
                                }
                                boolean bl = false;
                                int n8 = n5;
                                CallSite callSite7 = callSite3;
                                Object[] objectArray7 = new Object[5];
                                objectArray7[4] = bl;
                                objectArray7[3] = n8 != 0;
                                objectArray7[2] = callSite7;
                                objectArray7[1] = l13;
                                objectArray7[0] = h3;
                                3S.f("f", (Object)s3, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13618)), (long)l);
                            }
                            s2 = this;
                            Object[] objectArray8 = new Object[5];
                            objectArray8[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1329);
                            objectArray8[3] = (double)(3S.f("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13620)), (long)l) - var44_27 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1328)));
                            objectArray8[2] = l12;
                            objectArray8[1] = 3S.f("\u00eb", (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13619)), (long)l);
                            objectArray8[0] = h;
                            Object[] objectArray9 = new Object[5];
                            objectArray9[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1330);
                            objectArray9[3] = (double)3S.f("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13623)), (long)l);
                            objectArray9[2] = (double)3S.f("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13622)), (long)l);
                            objectArray9[1] = h;
                            objectArray9[0] = l11;
                            Object[] objectArray10 = new Object[7];
                            objectArray10[6] = 3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13625)), (long)l);
                            objectArray10[5] = l10;
                            objectArray10[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1331);
                            objectArray10[3] = (double)3S.f("f", (Object)this, (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13624)), (long)l);
                            objectArray10[2] = (double)var44_27;
                            objectArray10[1] = 3S.f("f", (Object)this, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13621)), (long)l);
                            objectArray3 = objectArray10;
                            objectArray10[0] = h;
                            l9 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13626);
                        }
                        3S.f("f", (Object)s2, (Object)objectArray3, (long)l9, (long)l);
                    }
                    Object[] objectArray11 = new Object[9];
                    objectArray11[8] = 0;
                    objectArray11[7] = 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13631)), (long)l);
                    objectArray11[6] = null;
                    objectArray11[5] = () -> this.5(l8, t, (byte)n4);
                    objectArray11[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1332);
                    objectArray11[3] = c;
                    objectArray11[2] = l3;
                    objectArray11[1] = 3S.f("f", (Object)3S.f("f", (Object)3S.f("f", (Object)new StringBuilder(), (Object)3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1599)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13627)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13628)), (long)l), (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13629)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13630)), (long)l);
                    objectArray11[0] = h;
                    3S.f("f", (Object)this, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13632)), (long)l);
                }
                c = new 1C((double)(3S.f("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13633)), (long)l) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1333))), (double)(3S.f("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13634)), (long)l) + (3S.f("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13635)), (long)l) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1334))) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1335))),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1336),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1337));
                reference var47_32 = 3S.f("f", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13636)), (long)l) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1338));
                reference var49_33 = 3S.f("f", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13637)), (long)l) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1339));
                try {
                    h2 = h;
                    Object[] objectArray12 = new Object[4];
                    objectArray12[3] = 0;
                    objectArray12[2] = 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13638)), (long)l);
                    objectArray12[1] = l7;
                    objectArray12[0] = c;
                    callSite2 = 3S.f("f", (Object)this, (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13639)), (long)l) != false ? 3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13640)), (long)l) : 3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13641)), (long)l);
                }
                catch (2Q q) {
                    throw 3S.a(q);
                }
                try {
                    try {
                        Object[] objectArray13 = new Object[5];
                        objectArray13[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1340);
                        objectArray13[3] = (double)var49_33;
                        objectArray13[2] = l6;
                        objectArray13[1] = (double)var47_32;
                        objectArray13[0] = callSite2;
                        3S.f("f", (Object)h2, (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13642)), (long)l);
                        Object[] objectArray14 = new Object[7];
                        objectArray14[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1345);
                        objectArray14[5] = (double)(var49_33 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1344)));
                        objectArray14[4] = l4;
                        objectArray14[3] = (double)(var47_32 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1343)));
                        objectArray14[2] = (double)(var49_33 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1342)));
                        objectArray14[1] = (double)(var47_32 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1341)));
                        objectArray14[0] = 3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13643)), (long)l);
                        3S.f("f", (Object)h, (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13644)), (long)l);
                        s = this;
                        objectArray2 = stringArray;
                        if (n3 < 0) break block35;
                        if (objectArray2 == null) break block36;
                        Object[] objectArray15 = new Object[9];
                        objectArray15[8] = 0;
                        objectArray15[7] = 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13649)), (long)l);
                        objectArray15[6] = null;
                        objectArray15[5] = () -> this.0(t, l5);
                        objectArray15[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1346);
                        objectArray15[3] = c;
                        objectArray15[2] = l3;
                        objectArray15[1] = 3S.f("f", (Object)3S.f("f", (Object)3S.f("f", (Object)new StringBuilder(), (Object)3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1600)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13645)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13646)), (long)l), (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13647)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13648)), (long)l);
                        objectArray15[0] = h;
                        3S.f("f", (Object)s, (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13650)), (long)l);
                        if (n >= n2 - 1) return;
                    }
                    catch (2Q q) {
                        throw 3S.a(q);
                    }
                    s = this;
                }
                catch (2Q q) {
                    throw 3S.a(q);
                }
            }
            Object[] objectArray16 = new Object[4];
            objectArray16[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1347);
            objectArray16[2] = l2;
            objectArray16[1] = callSite;
            objectArray2 = objectArray16;
            objectArray16[0] = h;
        }
        3S.f("f", (Object)s, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13651)), (long)l);
    }

    private void 0(Object[] objectArray) {
        block43: {
            CallSite callSite;
            double d2;
            CallSite callSite2;
            reference v30;
            CallSite callSite3;
            3h h;
            3S s;
            CallSite callSite4;
            CallSite callSite5;
            long l;
            long l2;
            long l3;
            long l4;
            long l5;
            3h h2;
            block42: {
                Object object;
                block40: {
                    block41: {
                        CallSite callSite6;
                        3h h3;
                        long l6;
                        long l7;
                        block36: {
                            boolean bl;
                            CallSite callSite7;
                            3h h4;
                            3S s2;
                            long l8;
                            block38: {
                                block39: {
                                    String[] stringArray;
                                    boolean bl2;
                                    block37: {
                                        CallSite callSite8;
                                        block35: {
                                            Object object2;
                                            long l9;
                                            block33: {
                                                block34: {
                                                    block31: {
                                                        block32: {
                                                            block30: {
                                                                CallSite callSite9;
                                                                block29: {
                                                                    h2 = (3h)objectArray[0];
                                                                    1C c = (1C)objectArray[1];
                                                                    bl2 = ((Integer)objectArray[3]).intValue();
                                                                    l5 = (Long)objectArray[2];
                                                                    long l10 = l5 = a ^ l5;
                                                                    l4 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13652))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13653));
                                                                    l3 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13654))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13655));
                                                                    l7 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13656))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13657));
                                                                    l2 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13658))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13659));
                                                                    l9 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13660))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13661));
                                                                    l8 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13662))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13663));
                                                                    l6 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13664))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13665));
                                                                    long l11 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13666))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13667));
                                                                    l = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13668))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13669));
                                                                    stringArray = 38.9();
                                                                    Object[] objectArray2 = new Object[3];
                                                                    objectArray2[2] = bl2 ? 1 : 0;
                                                                    objectArray2[1] = l11;
                                                                    objectArray2[0] = c;
                                                                    callSite5 = 3S.f("f", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13670)), (long)l5);
                                                                    try {
                                                                        try {
                                                                            callSite9 = callSite5;
                                                                            if (stringArray == null) break block29;
                                                                            if (3S.f("f", (Object)callSite9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13671)), (long)l5) < 3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13672)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13673)), (long)l5)) break block30;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 3S.a(q);
                                                                        }
                                                                        callSite9 = callSite5;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 3S.a(q);
                                                                    }
                                                                }
                                                                try {
                                                                    reference cfr_temp_0 = 3S.f("f", (Object)callSite9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13674)), (long)l5) - 3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13675)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13676)), (long)l5);
                                                                    object2 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13677)) < l5 || stringArray == null) break block31;
                                                                    if (object2 <= 0) break block32;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 3S.a(q);
                                                                }
                                                            }
                                                            return;
                                                        }
                                                        object2 = 3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13678)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13679)), (long)l5);
                                                    }
                                                    try {
                                                        try {
                                                            if (stringArray == null) break block33;
                                                            if (object2 >= 3S.d("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1601)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13680)) ^ l5))) break block34;
                                                        }
                                                        catch (2Q q) {
                                                            throw 3S.a(q);
                                                        }
                                                        object2 = true;
                                                        break block33;
                                                    }
                                                    catch (2Q q) {
                                                        throw 3S.a(q);
                                                    }
                                                }
                                                object2 = false;
                                            }
                                            callSite4 = object2;
                                            try {
                                                try {
                                                    try {
                                                        callSite8 = callSite4;
                                                        if (stringArray == null) break block35;
                                                        if (callSite8 == false) break block36;
                                                    }
                                                    catch (2Q q) {
                                                        throw 3S.a(q);
                                                    }
                                                    s2 = this;
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13681)) >= l5 && stringArray != null) {
                                                    }
                                                    break block37;
                                                }
                                                catch (2Q q) {
                                                    throw 3S.a(q);
                                                }
                                                Object[] objectArray3 = new Object[4];
                                                objectArray3[3] = 0;
                                                objectArray3[2] = 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13682)), (long)l5);
                                                objectArray3[1] = l9;
                                                objectArray3[0] = callSite5;
                                                callSite8 = 3S.f("f", (Object)s2, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13683)), (long)l5);
                                            }
                                            catch (2Q q) {
                                                throw 3S.a(q);
                                            }
                                        }
                                        if (callSite8 == false) break block36;
                                        s2 = this;
                                    }
                                    try {
                                        h4 = h2;
                                        callSite7 = callSite5;
                                        bl = bl2;
                                        if (stringArray == null) break block38;
                                        if (bl) break block39;
                                    }
                                    catch (2Q q) {
                                        throw 3S.a(q);
                                    }
                                    bl = true;
                                    break block38;
                                }
                                bl = false;
                            }
                            boolean bl3 = true;
                            boolean bl4 = bl;
                            CallSite callSite10 = callSite7;
                            Object[] objectArray4 = new Object[5];
                            objectArray4[4] = bl3;
                            objectArray4[3] = bl4;
                            objectArray4[2] = callSite10;
                            objectArray4[1] = l8;
                            objectArray4[0] = h4;
                            3S.f("f", (Object)s2, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13684)), (long)l5);
                        }
                        reference var31_21 = 3S.f("f", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13685)), (long)l5) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1348));
                        reference var33_22 = 3S.f("f", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13686)), (long)l5) + 3S.f("f", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13687)), (long)l5) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1349));
                        try {
                            h3 = h2;
                            callSite6 = callSite4 != false ? 3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13688)), (long)l5) : 3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13689)), (long)l5);
                        }
                        catch (2Q q) {
                            throw 3S.a(q);
                        }
                        try {
                            Object[] objectArray5 = new Object[5];
                            objectArray5[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1350);
                            objectArray5[3] = (double)var33_22;
                            objectArray5[2] = l6;
                            objectArray5[1] = (double)var31_21;
                            objectArray5[0] = callSite6;
                            3S.f("f", (Object)h3, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13690)), (long)l5);
                            Object[] objectArray6 = new Object[6];
                            objectArray6[5] = 3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13692)), (long)l5);
                            objectArray6[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1353);
                            objectArray6[3] = (double)(var33_22 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1352)));
                            objectArray6[2] = (double)(var31_21 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1351)));
                            objectArray6[1] = 3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1602)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13691)) ^ l5));
                            objectArray6[0] = l7;
                            3S.f("f", (Object)h2, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13693)), (long)l5);
                            s = this;
                            h = h2;
                            object = callSite4;
                            if (l5 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13694))) break block40;
                            if (object == false) break block41;
                            callSite3 = 3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1603)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13695)) ^ l5));
                            break block42;
                        }
                        catch (2Q q) {
                            throw 3S.a(q);
                        }
                    }
                    object =  /* dynamic constant */ (Object)(Object)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1604);
                }
                callSite3 = 3S.b("n", (int)object, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13696)) ^ l5));
            }
            try {
                v30 = 3S.f("f", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13697)), (long)l5) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1354));
                Object[] objectArray7 = new Object[5];
                objectArray7[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1355);
                objectArray7[3] = (double)3S.f("f", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13699)), (long)l5);
                objectArray7[2] = (double)3S.f("f", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13698)), (long)l5);
                objectArray7[1] = h2;
                objectArray7[0] = l3;
                callSite2 = 3S.f("f", (Object)this, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13700)), (long)l5);
                d2 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1356);
                callSite = callSite4 != false ? 3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13701)), (long)l5) : 3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13702)), (long)l5);
            }
            catch (2Q q) {
                throw 3S.a(q);
            }
            try {
                Object[] objectArray8 = new Object[7];
                objectArray8[6] = callSite;
                objectArray8[5] = l2;
                objectArray8[4] = d2;
                objectArray8[3] = (double)callSite2;
                Object[] objectArray9 = objectArray8;
                objectArray8[2] = (double)v30;
                if (l5 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13703))) {
                    objectArray9[1] = callSite3;
                    objectArray9[0] = h;
                    3S.f("f", (Object)s, (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13704)), (long)l5);
                    if (callSite4 == false) break block43;
                    s = this;
                    h = h2;
                    callSite3 = 3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1605)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13705)) ^ l5));
                    Object[] objectArray10 = new Object[9];
                    objectArray10[8] = 0;
                    objectArray10[7] = 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13706)), (long)l5);
                    objectArray10[6] = null;
                    objectArray10[5] = () -> this.1(l4);
                    objectArray10[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1357);
                    objectArray10[3] = callSite5;
                    objectArray9 = objectArray10;
                    objectArray10[2] = l;
                }
                objectArray9[1] = callSite3;
                objectArray9[0] = h;
                3S.f("f", (Object)s, (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13707)), (long)l5);
            }
            catch (2Q q) {
                throw 3S.a(q);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void 1(Object[] objectArray) {
        Object[] objectArray2;
        3S s;
        long l;
        block9: {
            long l2;
            block10: {
                3S s2;
                long l3;
                long l4;
                block11: {
                    long l5;
                    7t t;
                    block12: {
                        String[] stringArray;
                        block8: {
                            t = (7t)objectArray[0];
                            l = (Long)objectArray[1];
                            long l6 = l = a ^ l;
                            l5 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13708))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13709));
                            l4 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13710))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13711));
                            l2 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13712))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13713));
                            stringArray = 38.9();
                            try {
                                try {
                                    s = this;
                                    if (stringArray == null) break block8;
                                    if (3S.f("\u00eb", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13714)), (long)l) == t) return;
                                }
                                catch (2Q q) {
                                    throw 3S.a(q);
                                }
                                s = this;
                            }
                            catch (2Q q) {
                                throw 3S.a(q);
                            }
                        }
                        try {
                            try {
                                objectArray2 = stringArray;
                                if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13715))) break block9;
                                if (objectArray2 == null) break block10;
                                l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13716);
                                if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13717))) break block11;
                                if (3S.f("f", (Object)3S.f("\u00eb", (Object)s, (long)l3, (long)l), (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13718)), (long)l) != false) break block12;
                                return;
                            }
                            catch (2Q q) {
                                throw 3S.a(q);
                            }
                        }
                        catch (2Q q) {
                            throw 3S.a(q);
                        }
                    }
                    3S.f("\u00e5", (Object)this, (7t)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13719)), (long)l);
                    3S.f("\u00e5", (Object)this, (String)((Object)3S.f("\u00eb", (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13720)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13721)), (long)l);
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = 3S.f("\u00eb", (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13723)), (long)l);
                    objectArray3[0] = l5;
                    3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13722)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13724)), (long)l);
                    s2 = this;
                    l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13725);
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l4;
                3S.f("f", (Object)3S.f("\u00eb", (Object)s2, (long)l3, (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13726)), (long)l);
                s = this;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = 3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1606)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13727)) ^ l));
            objectArray2 = objectArray5;
            objectArray5[0] = l2;
        }
        3S.f("f", (Object)s, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13728)), (long)l);
    }

    private void 2(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        long l3;
        7t t;
        block16: {
            block15: {
                CallSite callSite2;
                block14: {
                    3S s;
                    String[] stringArray;
                    block12: {
                        block13: {
                            t = (7t)objectArray[0];
                            l3 = (Long)objectArray[1];
                            long l4 = l3 = a ^ l3;
                            l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13729))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13730));
                            long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13731))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13732));
                            l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13733))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13734));
                            stringArray = 38.9();
                            try {
                                try {
                                    s = this;
                                    if (stringArray == null) break block12;
                                    3S.f("\u00e5", (Object)s, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13735)), (long)l3);
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l5;
                                    3S.f("\u00e5", (Object)t, (String)((Object)3S.f("f", (Object)3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13736)), (long)l3), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13737)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13738)), (long)l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13739)), (long)l3);
                                    if (3S.f("f", (Object)3S.f("\u00eb", (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13740)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13741)), (long)l3) != false) break block13;
                                }
                                catch (2Q q) {
                                    throw 3S.a(q);
                                }
                                return;
                            }
                            catch (2Q q) {
                                throw 3S.a(q);
                            }
                        }
                        s = this;
                    }
                    callSite = 3S.f("f", (Object)3S.f("\u00eb", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13742)), (long)l3), (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13743)), (long)l3);
                    try {
                        try {
                            3S s2 = this;
                            long l6 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13744);
                            long l7 = l3;
                            if (l3 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13745))) {
                                callSite2 = 3S.f("f", (Object)3S.f("\u00eb", (Object)s2, (long)l6, (long)l7), (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13746)), (long)l3);
                                if (stringArray == null) break block14;
                                s2 = this;
                                l6 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13747);
                                l7 = l3;
                            }
                            if (3S.f("f", (Object)3S.f("\u00eb", (Object)s2, (long)l6, (long)l7), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13748)), (long)l3) != false) break block15;
                        }
                        catch (2Q q) {
                            throw 3S.a(q);
                        }
                        callSite2 = callSite;
                    }
                    catch (2Q q) {
                        throw 3S.a(q);
                    }
                }
                if (callSite2 >= 0) break block16;
            }
            return;
        }
        CallSite callSite3 = 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13749)), (long)l3);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = () -> this.1(t, (String)((Object)callSite3), l2, (int)callSite);
        objectArray3[2] = 3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1607)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13751)) ^ l3));
        objectArray3[1] = l;
        objectArray3[0] = 3S.b("n", (int)47, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13750)) ^ l3));
        3S.f("f", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13752)), (long)l3);
    }

    private void 1(long l) {
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13753))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13754));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13755))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13756));
        try {
            if (3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13757)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13758)), (long)l) >= 3S.d("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1608)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13759)) ^ l))) {
                return;
            }
        }
        catch (2Q q) {
            throw 3S.a(q);
        }
        7t t = new 7t(l3,  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7975));
        3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13760)), (long)l), (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13761)), (long)l);
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = t;
        3S.f("f", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13762)), (long)l);
        3S.f("\u00e5", (Object)this, (boolean)3S.d("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1609)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13763)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13764)), (long)l);
    }

    private void 6(Object[] objectArray) {
        7t t;
        CallSite callSite;
        long l;
        long l2;
        7t t2;
        long l3;
        block14: {
            block15: {
                String[] stringArray;
                block11: {
                    3S s;
                    long l4;
                    Object object;
                    block12: {
                        block13: {
                            l3 = (Long)objectArray[1];
                            t2 = (7t)objectArray[0];
                            long l5 = l3 = a ^ l3;
                            l2 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13765))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13766));
                            long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13767))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13768));
                            l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13769))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13770));
                            stringArray = 38.9();
                            callSite = 3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13771)), (long)l3), (Object)t2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13772)), (long)l3);
                            try {
                                if (callSite < 0) {
                                    return;
                                }
                            }
                            catch (2Q q) {
                                throw 3S.a(q);
                            }
                            try {
                                try {
                                    object = this;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13773)) < l3 || stringArray == null) break block11;
                                    l4 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13774);
                                    if (l3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13775))) break block12;
                                    if (3S.f("\u00eb", (Object)object, (long)l4, (long)l3) != t2) break block13;
                                }
                                catch (2Q q) {
                                    throw 3S.a(q);
                                }
                                3S.f("\u00e5", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13776)), (long)l3);
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = null;
                                objectArray2[0] = l6;
                                super.3E(objectArray2);
                            }
                            catch (2Q q) {
                                throw 3S.a(q);
                            }
                        }
                        s = this;
                        l4 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13777);
                    }
                    object = 3S.f("f", (Object)3S.f("\u00eb", (Object)s, (long)l4, (long)l3), (int)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13778)), (long)l3);
                }
                try {
                    try {
                        t = t2;
                        if (stringArray == null) break block14;
                        if (3S.f("f", (Object)3S.f("\u00eb", (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13779)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13780)), (long)l3) == false) break block15;
                    }
                    catch (2Q q) {
                        throw 3S.a(q);
                    }
                    return;
                }
                catch (2Q q) {
                    throw 3S.a(q);
                }
            }
            t = t2;
        }
        CallSite callSite2 = 3S.f("\u00eb", (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13781)), (long)l3);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = () -> this.1(t2, (String)((Object)callSite2), l2, (int)callSite);
        objectArray3[2] = 3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1611)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13783)) ^ l3));
        objectArray3[1] = l;
        objectArray3[0] = 3S.b("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1610)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13782)) ^ l3));
        3S.f("f", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13784)), (long)l3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void 3(Object[] objectArray) {
        3S s;
        7t t;
        long l;
        block10: {
            CallSite callSite;
            block9: {
                l = (Long)objectArray[1];
                t = (7t)objectArray[0];
                l = a ^ l;
                String[] stringArray = 38.9();
                try {
                    try {
                        try {
                            callSite = 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13785)), (long)l);
                            if (stringArray == null) break block9;
                            if (3S.f("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13786)), (long)l) >= 3S.d("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1612)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13787)) ^ l))) return;
                        }
                        catch (2Q q) {
                            throw 3S.a(q);
                        }
                        s = this;
                        if (stringArray == null) break block10;
                    }
                    catch (2Q q) {
                        throw 3S.a(q);
                    }
                    callSite = 3S.f("\u00eb", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13788)), (long)l);
                }
                catch (2Q q) {
                    throw 3S.a(q);
                }
            }
            try {
                if (3S.f("f", (Object)callSite, (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13789)), (long)l) != false) {
                    return;
                }
            }
            catch (2Q q) {
                throw 3S.a(q);
            }
            3S.f("\u00e5", (Object)t, (String)((String)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13790)), (long)l);
            s = this;
        }
        3S.f("f", (Object)3S.f("\u00eb", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13791)), (long)l), (int)3S.f("j", (int)((Integer)objectArray[3]), (int)3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13792)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13793)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13794)), (long)l), (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13795)), (long)l);
    }

    private void 9(short s, long l) {
        block14: {
            CallSite callSite;
            String[] stringArray;
            long l2;
            long l3;
            block13: {
                3S s2;
                long l4;
                block12: {
                    long l5 = l3 = ((long)s << 48 | l << 16 >>> 16) ^ a;
                    l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13796))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13797));
                    l2 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13798))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13799));
                    stringArray = 38.9();
                    try {
                        try {
                            s2 = this;
                            if (stringArray == null) break block12;
                            if (3S.f("\u00eb", (Object)s2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13800)), (long)l3) == null) break block13;
                        }
                        catch (2Q q) {
                            throw 3S.a(q);
                        }
                        s2 = this;
                    }
                    catch (2Q q) {
                        throw 3S.a(q);
                    }
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = null;
                objectArray[0] = l4;
                3S.f("f", (Object)s2, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13801)), (long)l3);
            }
            ArrayList arrayList = new ArrayList();
            CallSite callSite2 = 3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13802)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13803)), (long)l3);
            block10: while (3S.f("f", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13804)), (long)l3) != false) {
                callSite = 3S.f("f", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13805)), (long)l3);
                do {
                    block15: {
                        7t t = (7t)((Object)callSite);
                        try {
                            CallSite callSite3;
                            try {
                                try {
                                    if (stringArray == null) break block14;
                                    callSite3 = 3S.f("f", (Object)3S.f("\u00eb", (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13806)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13807)), (long)l3);
                                    if (stringArray == null) break block15;
                                }
                                catch (2Q q) {
                                    throw 3S.a(q);
                                }
                                if (callSite3 != false) break block15;
                            }
                            catch (2Q q) {
                                throw 3S.a(q);
                            }
                            callSite3 = 3S.f("f", arrayList, (Object)3S.f("f", (Object)3S.f("\u00eb", (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13808)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13809)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13810)), (long)l3);
                        }
                        catch (2Q q) {
                            throw 3S.a(q);
                        }
                    }
                    if (stringArray != null) continue block10;
                    callSite = 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13811)), (long)l3);
                } while (s < 0);
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = arrayList;
            objectArray[0] = l2;
            3S.f("f", (Object)callSite, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13812)), (long)l3);
            3S.f("f", (Object)3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13813)), (long)l3), (Object)3S.f("\u00eb", (Object)3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13814)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13815)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13816)), (long)l3);
        }
    }

    private void 0(int n, char c, short s) {
        long l = ((long)n << 32 | (long)c << 48 >>> 32 | (long)s << 48 >>> 48) ^ a;
        3S.f("f", (Object)3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13817)), (long)l), (Object)3S.f("\u00eb", (Object)3S.f("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13818)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13819)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13820)), (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    protected boolean 4(Object[] objectArray) {
        3S s;
        long l;
        block9: {
            double d2;
            block10: {
                String[] stringArray;
                block8: {
                    d2 = (Double)objectArray[3];
                    l = (Long)objectArray[1];
                    stringArray = 38.9();
                    try {
                        try {
                            s = this;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13821)) < l || stringArray == null) break block8;
                            if (3S.f("\u00eb", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13822)), (long)l) == null) return false;
                        }
                        catch (2Q q) {
                            throw 3S.a(q);
                        }
                        s = this;
                    }
                    catch (2Q q) {
                        throw 3S.a(q);
                    }
                }
                try {
                    try {
                        if (stringArray == null) break block9;
                        if (3S.f("f", (Object)3S.f("\u00eb", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13823)), (long)l), (double)((Double)objectArray[0]), (double)((Double)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13824)), (long)l) != false) break block10;
                        return false;
                    }
                    catch (2Q q) {
                        throw 3S.a(q);
                    }
                }
                catch (2Q q) {
                    throw 3S.a(q);
                }
            }
            3S s2 = this;
            3S.f("\u00e5", (Object)s2, (double)(3S.f("\u00eb", (Object)s2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13825)), (long)l) + -d2 * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1358))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13826)), (long)l);
            s = this;
        }
        3S.f("\u00e5", (Object)s, (long)3S.f("j", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13827)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13828)), (long)l);
        return true;
    }

    @Override
    protected void 07(Object[] objectArray) {
        block15: {
            CallSite callSite;
            CallSite callSite2;
            long l;
            block13: {
                CallSite callSite3;
                String[] stringArray;
                block11: {
                    block12: {
                        l = (Long)objectArray[1];
                        stringArray = 38.9();
                        try {
                            callSite3 = 3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13829)), (long)l);
                            if (stringArray == null) break block11;
                            if (callSite3 != null) break block12;
                        }
                        catch (2Q q) {
                            throw 3S.a(q);
                        }
                        return;
                    }
                    callSite3 = 3S.f("f", (Object)((0w)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13830)), (long)l);
                }
                callSite2 = callSite3;
                try {
                    block14: {
                        try {
                            try {
                                callSite = 3S.f("f", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13831)), (long)l);
                                if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13832)) || stringArray == null) break block13;
                                if (!(callSite < 3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13833)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13834)), (long)l))) break block14;
                            }
                            catch (2Q q) {
                                throw 3S.a(q);
                            }
                            3S s = this;
                            3S.f("\u00e5", (Object)s, (double)(3S.f("\u00eb", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13835)), (long)l) - (3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13836)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13837)), (long)l) - 3S.f("f", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13838)), (long)l) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1359)))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13839)), (long)l);
                            if (stringArray != null) break block15;
                        }
                        catch (2Q q) {
                            throw 3S.a(q);
                        }
                    }
                    callSite = 3S.f("f", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13840)), (long)l);
                }
                catch (2Q q) {
                    throw 3S.a(q);
                }
            }
            try {
                if (callSite > 3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13841)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13842)), (long)l)) {
                    3S s = this;
                    3S.f("\u00e5", (Object)s, (double)(3S.f("\u00eb", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13843)), (long)l) + (3S.f("f", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13844)), (long)l) - 3S.f("f", (Object)3S.f("\u00eb", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13845)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13846)), (long)l) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 3S.class, 1360)))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13847)), (long)l);
                }
            }
            catch (2Q q) {
                throw 3S.a(q);
            }
        }
    }

    @Override
    protected boolean 5(Object[] objectArray) {
        3S s;
        long l;
        long l2;
        block4: {
            block5: {
                l2 = (Long)objectArray[0];
                l = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13848))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13849));
                String[] stringArray = 38.9();
                try {
                    try {
                        s = this;
                        if (stringArray == null) break block4;
                        if (3S.f("\u00eb", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13850)), (long)l2) != null) break block5;
                    }
                    catch (2Q q) {
                        throw 3S.a(q);
                    }
                    return false;
                }
                catch (2Q q) {
                    throw 3S.a(q);
                }
            }
            s = this;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = null;
        objectArray2[0] = l;
        3S.f("f", (Object)s, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13851)), (long)l2);
        return true;
    }

    @Override
    protected boolean 0(Object[] objectArray) {
        int n;
        block8: {
            block9: {
                int n2 = (Integer)objectArray[1];
                int n3 = ((Boolean)objectArray[3]).booleanValue();
                long l = (Long)objectArray[2];
                long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13852))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13853));
                String[] stringArray = 38.9();
                try {
                    try {
                        try {
                            try {
                                n = n3;
                                if (stringArray == null) break block8;
                                if (n == 0) break block9;
                            }
                            catch (2Q q) {
                                throw 3S.a(q);
                            }
                            n = n2;
                            if (stringArray == null) break block8;
                        }
                        catch (2Q q) {
                            throw 3S.a(q);
                        }
                        if (n != 3S.d("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1613)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13854)) ^ l))) break block9;
                    }
                    catch (2Q q) {
                        throw 3S.a(q);
                    }
                    3S.f("f", (Object)this, (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13855)), (long)l);
                    return true;
                }
                catch (2Q q) {
                    throw 3S.a(q);
                }
            }
            n = 0;
        }
        return n != 0;
    }

    private void 1(7t t, String string, long l, int n) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13856))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13857));
        Object[] objectArray = new Object[4];
        objectArray[3] = n;
        objectArray[2] = string;
        objectArray[1] = l2;
        objectArray[0] = t;
        3S.f("f", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13858)), (long)l);
    }

    private void 0(7t t, long l) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13859))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13860));
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = t;
        3S.f("f", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13861)), (long)l);
    }

    private void 5(long l, 7t t, byte by) {
        long l2 = (l << 8 | (long)by << 56 >>> 56) ^ a;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13862))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13863));
        Object[] objectArray = new Object[2];
        objectArray[1] = l3;
        objectArray[0] = t;
        3S.f("f", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13864)), (long)l2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        3S.a = d.a(6306494359268286205L, -830634101095722310L, MethodHandles.lookup().lookupClass()).a(237666253638717L);
                        3S.p = new Object[167];
                        3S.t = new String[167];
                        3S.c();
                        3S.i = new HashMap<K, V>(13);
                        var11 = 3S.a ^ 5520943496458L;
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
                        var20_3 = new String[20];
                        var18_4 = 0;
                        var17_5 = "4\u00c0\u00cf\u00c6\u00fe\u008d=\u00b2\u00ec\u001c\u009f'\u00a5:\u00b1\u0096\u00b9\t\u00c8\u00f9\u00e5_w-\u00a2\u0087^\u00ac\u0010\u00eb\u00c4\u00f2\u0010&\u0087 b\u00e5\u00cd\u00be\u00d7UT?\u0011JP\u00fd2 ^\u00be\u001c;\u00fe\u00b4\u00b8\u00bb\u00ce\u00db9J\u00df\u0087\u00ac\u0083m\u00aa\u001f\u0097\u008b\u00a3\u00d9\u00d5\u00b8J,\u0092L\u00ef\u0013\u0002 ,\u001f\u00ac\u0082p\u00030j\u00dbn\u0014\u00eeA_Ur#\u00e6\u001c\u00e6\u0081\u00bcr\u0097\u009b3\u00de\bX\u00df\bY\u0010V\u00c1\u00cd#\u00ae\u00d4=\u00afH/9\u00d08\u0010\u00e3\u00b1\u0010\u0004u\u0092\u00cf\u0014\u00fd\u00b4\u0093B^\u00ba\u00b2\u0094\u0098\u0086\u00a7P\u0000\u0014J\u00ddI\u0084\u001ed\u00cbZ\u00e3qA\u00d2g\u0081\u00c6G\u00d9\u0019] \u009b\u00e5\u00fekV\u00d9\u00ac\u0083D\u00a7\u001f\u00f4\u00d8\u00a52c\u00a3\u00b0\u00c9(\u00e6\u00d1\u0091\u00ef\u00eb\u00d0:\u0086\u0010TJ\u008d-\u00c6\u00c1\u0011o9\u00fc\u00f6\u00b9\u0011\u00172\u00c9\u00a1\u00fc\u00dfN4\u00ca\u00a0\u00fe7$\u00a5\u00ab\u00c1\u0010\u00a2\u0085\u00aa\u00cd^s\u00d9\u0088\u0011\r\u00f0\u00c8\u00f1Yg\u0007\u0010e\u00b1f\u00c78\u00e4\u00c9\"\u009a\u00d6\u0019\u009b\u00aahL\u008b\u0010\u00d0\u0083\u00d1\u00afe\u00bf\u0085\u008c:\u00853JC\u00bc\u008a\u00f9 \u00fd\u00b5\u00a7wM|\u00bbL\u00ea\u00a11\u00e53\u0093\u00b4\u00ff\u00b6\u00c1~\u00fa;sF\u001c\u001d\u00aa\u0085\u0093\u00cf\u0082{\u00ce\u0010\u00b7 \u001e\u00e9K\u00c3^\u00a6\u00cfc\u00cf\u00930R\u00df\u00be\u0010\u00ce\u00b7\u00e9\u008dE\u00ee@\u00a9\"\u008cs\u00a6\u00ebRb\u00f0\u0010s\u00efoFZ\u007f=\u00deVz\u00cf\u0086-\u00ac\u0006\u00d8\u0010j\u00ae\\\t\u009e\u00d8\u00d6;\u00af\u00e1 #\u001d\u00ad\u00f5C\u0010\u00bb\u00a5\u00ad\u0097\u0005\u00cb\u0012\u00f4X\u00cdk6\u00cfYn\u00f2\u0018\u00fa8\u00ba\u0017\u00ac\u0006\u0000<\f\u009f\u0085\u00e4'\u00f7\u00de{\u00a6\u00ad\u001a6\u008a\u00c9\u0087\u001a\u0010\u00c2\u00ce\u00df\u0019Stw\u0004S\u00d0\u0013\u00ce\u009a3\u00a5+";
                        var19_6 = "4\u00c0\u00cf\u00c6\u00fe\u008d=\u00b2\u00ec\u001c\u009f'\u00a5:\u00b1\u0096\u00b9\t\u00c8\u00f9\u00e5_w-\u00a2\u0087^\u00ac\u0010\u00eb\u00c4\u00f2\u0010&\u0087 b\u00e5\u00cd\u00be\u00d7UT?\u0011JP\u00fd2 ^\u00be\u001c;\u00fe\u00b4\u00b8\u00bb\u00ce\u00db9J\u00df\u0087\u00ac\u0083m\u00aa\u001f\u0097\u008b\u00a3\u00d9\u00d5\u00b8J,\u0092L\u00ef\u0013\u0002 ,\u001f\u00ac\u0082p\u00030j\u00dbn\u0014\u00eeA_Ur#\u00e6\u001c\u00e6\u0081\u00bcr\u0097\u009b3\u00de\bX\u00df\bY\u0010V\u00c1\u00cd#\u00ae\u00d4=\u00afH/9\u00d08\u0010\u00e3\u00b1\u0010\u0004u\u0092\u00cf\u0014\u00fd\u00b4\u0093B^\u00ba\u00b2\u0094\u0098\u0086\u00a7P\u0000\u0014J\u00ddI\u0084\u001ed\u00cbZ\u00e3qA\u00d2g\u0081\u00c6G\u00d9\u0019] \u009b\u00e5\u00fekV\u00d9\u00ac\u0083D\u00a7\u001f\u00f4\u00d8\u00a52c\u00a3\u00b0\u00c9(\u00e6\u00d1\u0091\u00ef\u00eb\u00d0:\u0086\u0010TJ\u008d-\u00c6\u00c1\u0011o9\u00fc\u00f6\u00b9\u0011\u00172\u00c9\u00a1\u00fc\u00dfN4\u00ca\u00a0\u00fe7$\u00a5\u00ab\u00c1\u0010\u00a2\u0085\u00aa\u00cd^s\u00d9\u0088\u0011\r\u00f0\u00c8\u00f1Yg\u0007\u0010e\u00b1f\u00c78\u00e4\u00c9\"\u009a\u00d6\u0019\u009b\u00aahL\u008b\u0010\u00d0\u0083\u00d1\u00afe\u00bf\u0085\u008c:\u00853JC\u00bc\u008a\u00f9 \u00fd\u00b5\u00a7wM|\u00bbL\u00ea\u00a11\u00e53\u0093\u00b4\u00ff\u00b6\u00c1~\u00fa;sF\u001c\u001d\u00aa\u0085\u0093\u00cf\u0082{\u00ce\u0010\u00b7 \u001e\u00e9K\u00c3^\u00a6\u00cfc\u00cf\u00930R\u00df\u00be\u0010\u00ce\u00b7\u00e9\u008dE\u00ee@\u00a9\"\u008cs\u00a6\u00ebRb\u00f0\u0010s\u00efoFZ\u007f=\u00deVz\u00cf\u0086-\u00ac\u0006\u00d8\u0010j\u00ae\\\t\u009e\u00d8\u00d6;\u00af\u00e1 #\u001d\u00ad\u00f5C\u0010\u00bb\u00a5\u00ad\u0097\u0005\u00cb\u0012\u00f4X\u00cdk6\u00cfYn\u00f2\u0018\u00fa8\u00ba\u0017\u00ac\u0006\u0000<\f\u009f\u0085\u00e4'\u00f7\u00de{\u00a6\u00ad\u001a6\u008a\u00c9\u0087\u001a\u0010\u00c2\u00ce\u00df\u0019Stw\u0004S\u00d0\u0013\u00ce\u009a3\u00a5+".length();
                        var16_7 = 32;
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
                            var20_3[var18_4++] = 3S.b(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "n\u00ff#\u00e1\u0083~GZ\u00d2T\u008f\r\u00bdDx}\u00c6\u00baO\u00c0\u001asH|\u00c2=S\u00bd\u000b:\u00bd\u00f4\u0010\u00c78{4\u00e34\n\u00acJ\u00b8,\u00dfa\r\u00e0\f";
                            var19_6 = "n\u00ff#\u00e1\u0083~GZ\u00d2T\u008f\r\u00bdDx}\u00c6\u00baO\u00c0\u001asH|\u00c2=S\u00bd\u000b:\u00bd\u00f4\u0010\u00c78{4\u00e34\n\u00acJ\u00b8,\u00dfa\r\u00e0\f".length();
                            var16_7 = 32;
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
                            var20_3[var18_4++] = 3S.b(var21_9).intern();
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
                3S.b = var20_3;
                3S.h = new String[20];
                3S.o = new HashMap<K, V>(13);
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
                var6_12 = new long[8];
                var3_13 = 0;
                var4_14 = "\u009e\u00be\u0091\u00f0\u00dd\u00aa\u00a9\u00f3DQ\u001d6b\u0087\u00a8\u00cd\u00f1A\u009f\u00d6\u00ae\u008d\u00d8\u00c8k\u0010,\u0082\u00b2:\u00a3\u00c7\u00ff\u00ca\u00d9BhE>l\u0084\u00fc\u00eb\u00e2\u00efL*$";
                var5_15 = "\u009e\u00be\u0091\u00f0\u00dd\u00aa\u00a9\u00f3DQ\u001d6b\u0087\u00a8\u00cd\u00f1A\u009f\u00d6\u00ae\u008d\u00d8\u00c8k\u0010,\u0082\u00b2:\u00a3\u00c7\u00ff\u00ca\u00d9BhE>l\u0084\u00fc\u00eb\u00e2\u00efL*$".length();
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
                    var4_14 = "\u0083\u00ed\u00ee\u00c8\u00f8VW)\u0093P\u0093\u00a1\u0089^\u00bf\u00c2";
                    var5_15 = "\u0083\u00ed\u00ee\u00c8\u00f8VW)\u0093P\u0093\u00a1\u0089^\u00bf\u00c2".length();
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
        3S.j = var6_12;
        3S.n = new Integer[8];
        3S.9j = (int)3S.d("l", (int)4698, (long)(var11 ^ 4153879937852509572L));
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1614)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13865))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1615));
        if (h[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7976)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7977)), new IvParameterSpec(new byte[8])};
                    i.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7978), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7979));
            3S.h[n2] = 3S.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 3S.b(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7980)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7981)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7982)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13866))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1616));
        if (3S.n[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = j[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])o.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7983)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7984)), new IvParameterSpec(new byte[8])};
                    o.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7985), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1617))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1618))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1619))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3S.class, 1620));
            3S.n[n2] = n3;
        }
        return 3S.n[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 3S.d(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7986)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7987)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7988)) + methodType.toString(), exception);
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
            case 0 -> 36;
            case 1 -> 29;
            case 2 -> 16;
            case 3 -> 28;
            case 4 -> 26;
            case 5 -> 3;
            case 6 -> 52;
            case 7 -> 37;
            case 8 -> 38;
            case 9 -> 0;
            case 10 -> 11;
            case 11 -> 7;
            case 12 -> 42;
            case 13 -> 17;
            case 14 -> 32;
            case 15 -> 12;
            case 16 -> 53;
            case 17 -> 9;
            case 18 -> 48;
            case 19 -> 34;
            case 20 -> 60;
            case 21 -> 63;
            case 22 -> 23;
            case 23 -> 49;
            case 24 -> 30;
            case 25 -> 41;
            case 26 -> 54;
            case 27 -> 14;
            case 28 -> 59;
            case 29 -> 4;
            case 30 -> 33;
            case 31 -> 56;
            case 32 -> 22;
            case 33 -> 24;
            case 34 -> 39;
            case 35 -> 15;
            case 36 -> 45;
            case 37 -> 19;
            case 38 -> 1;
            case 39 -> 31;
            case 40 -> 5;
            case 41 -> 61;
            case 42 -> 27;
            case 43 -> 18;
            case 44 -> 25;
            case 45 -> 47;
            case 46 -> 10;
            case 47 -> 58;
            case 48 -> 44;
            case 49 -> 57;
            case 50 -> 13;
            case 51 -> 55;
            case 52 -> 21;
            case 53 -> 43;
            case 54 -> 2;
            case 55 -> 62;
            case 56 -> 6;
            case 57 -> 50;
            case 58 -> 35;
            case 59 -> 51;
            case 60 -> 40;
            case 61 -> 8;
            case 62 -> 20;
            default -> 46;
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
        3S.t[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = p;
        p[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7989);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7990);
        objectArray[2] = Boolean.TYPE;
        3S.t[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7991);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7992);
        objectArray[4] = Void.TYPE;
        3S.t[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7993);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7994);
        objectArray[6] = Integer.TYPE;
        3S.t[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7995);
        objectArray[7] = Short.TYPE;
        3S.t[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7996);
        objectArray[8] = Long.TYPE;
        3S.t[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7997);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7998);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 7999);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8000);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8001);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8002);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8003);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8004);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8005);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8006);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8007);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8008);
        objectArray[20] = Double.TYPE;
        3S.t[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8009);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8010);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8011);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8012);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8013);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8014);
        objectArray[26] = Float.TYPE;
        3S.t[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8015);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8016);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8017);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8018);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8019);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8020);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8021);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8022);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8023);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8024);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8025);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8026);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8027);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8028);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8029);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8030);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8031);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8032);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8033);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8034);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8035);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8036);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8037);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8038);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8039);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8040);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8041);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8042);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8043);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8044);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8045);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8046);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8047);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8048);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8049);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8050);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8051);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8052);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8053);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8054);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8055);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8056);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8057);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8058);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8059);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8060);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8061);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8062);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8063);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8064);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8065);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8066);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8067);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8068);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8069);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8070);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8071);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8072);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8073);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8074);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8075);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8076);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8077);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8078);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8079);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8080);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8081);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8082);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8083);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8084);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8085);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8086);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8087);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8088);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8089);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8090);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8091);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8092);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8093);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8094);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8095);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8096);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8097);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8098);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8099);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8100);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8101);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8102);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8103);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8104);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8105);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8106);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8107);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8108);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8109);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8110);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8111);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8112);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8113);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8114);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8115);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8116);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8117);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8118);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8119);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8120);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8121);
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8122);
        objectArray[134] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8123);
        objectArray[135] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8124);
        objectArray[136] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8125);
        objectArray[137] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8126);
        objectArray[138] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8127);
        objectArray[139] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8128);
        objectArray[140] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8129);
        objectArray[141] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8130);
        objectArray[142] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8131);
        objectArray[143] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8132);
        objectArray[144] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8133);
        objectArray[145] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8134);
        objectArray[146] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8135);
        objectArray[147] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8136);
        objectArray[148] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8137);
        objectArray[149] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8138);
        objectArray[150] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8139);
        objectArray[151] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8140);
        objectArray[152] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8141);
        objectArray[153] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8142);
        objectArray[154] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8143);
        objectArray[155] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8144);
        objectArray[156] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8145);
        objectArray[157] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8146);
        objectArray[158] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8147);
        objectArray[159] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8148);
        objectArray[160] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8149);
        objectArray[161] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8150);
        objectArray[162] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8151);
        objectArray[163] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8152);
        objectArray[164] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8153);
        objectArray[165] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8154);
        Object[] objectArray2 = objectArray;
        objectArray[166] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8155);
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 3S.i(l, l2);
            object = p[n];
            try {
                if (!(object instanceof String)) break block2;
                3S.p[n] = clazz = Class.forName(t[n]);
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
        Field field = 3S.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 3S.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = 3S.i(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            String string = t[n];
            int n2 = string.indexOf(8);
            Class clazz = 3S.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 3S.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 3S.e(clazz3, string2, clazz2)) != null) {
                    3S.p[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 3S.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        3S.p[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8156))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 3S.j( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13867), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8157)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 3S.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 3S.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = 3S.i(l, l2);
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
                clazz3 = 3S.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 3S.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 3S.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        3S.p[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8158))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 3S.j( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13868), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 3S.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        3S.p[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8159))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 3S.j( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3S.class, 13869), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8160)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8161));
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
            if (c == '\u00eb' || c == '\u00e5' || c == 'O' || c == 'N') {
                field = 3S.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00eb' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e5' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 3S.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'f' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'j' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8162)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8163)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8164)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 3S.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8165)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8166)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3S.class, 8167)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(3S.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(3S.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(3S.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

