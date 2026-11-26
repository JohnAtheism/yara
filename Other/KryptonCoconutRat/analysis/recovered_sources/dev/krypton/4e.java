/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.1Q;
import dev.krypton.2Q;
import dev.krypton.4q;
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
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 4e
extends 4q {
    private final List 7;
    private final Set 9;
    private final int 3;
    public int 4;
    private static final long a;
    private static final long b;
    private static final Object[] g;
    private static final String[] h;
    private static transient /* synthetic */ String JjpmNVikgQ = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 4e(byte by, int n, Enum enum_, int n2, Class clazz, int n3) {
        long l = ((long)by << 56 | (long)n2 << 32 >>> 8 | (long)n3 << 40 >>> 40) ^ a;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20432))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20433));
        super(n, l2);
        this.9 = new HashSet();
        Enum[] enumArray = (Enum[])4e.b("Y", (Object)clazz, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20434)), (long)l);
        this.7 = 4e.b("\u00fe", (Object)enumArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20435)), (long)l);
        4e.b("$", (Object)this, (int)4e.b("Y", (Object)4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20436)), (long)l), (Object)enum_, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20437)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20438)), (long)l);
        this.3 = (int)4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20439)), (long)l);
    }

    public Enum 6(Object[] objectArray) {
        Object object;
        block10: {
            4e e;
            long l;
            long l2;
            block11: {
                block12: {
                    4e e2;
                    block8: {
                        l2 = (Long)objectArray[0];
                        l2 = a ^ l2;
                        int n = 1Q.5();
                        try {
                            block9: {
                                try {
                                    try {
                                        try {
                                            e2 = this;
                                            if (n == 0) break block8;
                                            if (4e.b("s", (Object)e2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20440)), (long)l2) < 0) break block9;
                                        }
                                        catch (2Q q) {
                                            throw 4e.a(q);
                                        }
                                        object = this;
                                        if (n == 0) break block10;
                                    }
                                    catch (2Q q) {
                                        throw 4e.a(q);
                                    }
                                    l =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20441);
                                    if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20442))) break block11;
                                    if (4e.b("s", (Object)object, (long)l, (long)l2) < 4e.b("Y", (Object)4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20443)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20444)), (long)l2)) break block12;
                                }
                                catch (2Q q) {
                                    throw 4e.a(q);
                                }
                            }
                            e2 = this;
                        }
                        catch (2Q q) {
                            throw 4e.a(q);
                        }
                    }
                    4e.b("$", (Object)e2, (int)4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20445)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20446)), (long)l2);
                }
                e = this;
                l =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20447);
            }
            object = 4e.b("Y", (Object)4e.b("s", (Object)e, (long)l, (long)l2), (int)4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20448)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20449)), (long)l2);
        }
        return (Enum)object;
    }

    public void 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20450))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20451));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = (int)4e.b("Y", (Object)4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20452)), (long)l), (Object)objectArray[1], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20453)), (long)l);
        objectArray2[0] = l2;
        4e.b("Y", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20454)), (long)l);
    }

    public int 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20455)), (long)l);
    }

    public void 5M(Object[] objectArray) {
        Object object;
        4e e;
        long l;
        long l2;
        block9: {
            block8: {
                int n;
                int n2;
                block7: {
                    n2 = (Integer)objectArray[1];
                    l2 = (Long)objectArray[0];
                    l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20456))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20457));
                    n = 1Q.3();
                    try {
                        e = this;
                        object = n2;
                        if (n != 0) break block7;
                        if (object < 0) break block8;
                    }
                    catch (2Q q) {
                        throw 4e.a(q);
                    }
                    object = n2;
                }
                try {
                    try {
                        Object object2 = n;
                        if (l2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20458))) {
                            if (object2 != 0) break block9;
                            object2 = 4e.b("Y", (Object)4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20459)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20460)), (long)l2);
                        }
                        if (object >= object2) break block8;
                    }
                    catch (2Q q) {
                        throw 4e.a(q);
                    }
                    object = n2;
                    break block9;
                }
                catch (2Q q) {
                    throw 4e.a(q);
                }
            }
            object = 4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20461)), (long)l2);
        }
        4e.b("$", (Object)e, (int)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20462)), (long)l2);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        4e.b("Y", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20463)), (long)l2);
    }

    public int 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20464)), (long)l);
    }

    public void 2(Object[] objectArray) {
        4e e;
        long l;
        long l2;
        block8: {
            block9: {
                4e e2;
                block6: {
                    l2 = (Long)objectArray[0];
                    l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20465))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20466));
                    int n = 1Q.5();
                    try {
                        block7: {
                            try {
                                try {
                                    e2 = this;
                                    if (n == 0) break block6;
                                    if (4e.b("s", (Object)e2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20467)), (long)l2) >= 4e.b("Y", (Object)4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20468)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20469)), (long)l2) - true) break block7;
                                }
                                catch (2Q q) {
                                    throw 4e.a(q);
                                }
                                e = this;
                                if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20470))) break block8;
                                4e.b("$", (Object)e, (int)(4e.b("s", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20471)), (long)l2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20472)), (long)l2);
                                if (n != 0) break block9;
                            }
                            catch (2Q q) {
                                throw 4e.a(q);
                            }
                        }
                        e2 = this;
                    }
                    catch (2Q q) {
                        throw 4e.a(q);
                    }
                }
                4e.b("$", (Object)e2, (int)((int)b), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20473)), (long)l2);
            }
            e = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        4e.b("Y", (Object)e, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20474)), (long)l2);
    }

    public void 7(Object[] objectArray) {
        4e e;
        long l;
        long l2;
        block8: {
            block9: {
                4e e2;
                block6: {
                    l2 = (Long)objectArray[0];
                    l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20475))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20476));
                    int n = 1Q.3();
                    try {
                        block7: {
                            try {
                                try {
                                    e2 = this;
                                    if (n != 0) break block6;
                                    if (4e.b("s", (Object)e2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20477)), (long)l2) <= 0) break block7;
                                }
                                catch (2Q q) {
                                    throw 4e.a(q);
                                }
                                e = this;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20478)) <= l2) break block8;
                                4e.b("$", (Object)e, (int)(4e.b("s", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20479)), (long)l2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20480)), (long)l2);
                                if (n == 0) break block9;
                            }
                            catch (2Q q) {
                                throw 4e.a(q);
                            }
                        }
                        e2 = this;
                    }
                    catch (2Q q) {
                        throw 4e.a(q);
                    }
                }
                4e.b("$", (Object)e2, (int)(4e.b("Y", (Object)4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20481)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20482)), (long)l2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20483)), (long)l2);
            }
            e = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        4e.b("Y", (Object)e, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20484)), (long)l2);
    }

    public boolean 5(Object[] objectArray) {
        Object object;
        block7: {
            block6: {
                long l = (Long)objectArray[0];
                Enum enum_ = (Enum)objectArray[1];
                l = a ^ l;
                int n = 1Q.3();
                try {
                    try {
                        try {
                            if (enum_ == null) break block6;
                            object = 4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20485)), (long)l);
                            if (n != 0) break block7;
                        }
                        catch (2Q q) {
                            throw 4e.a(q);
                        }
                        if (object != 4e.b("Y", (Object)enum_, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20486)), (long)l)) break block6;
                    }
                    catch (2Q q) {
                        throw 4e.a(q);
                    }
                    object = 1;
                    break block7;
                }
                catch (2Q q) {
                    throw 4e.a(q);
                }
            }
            object = false;
        }
        return object;
    }

    @Override
    public boolean 1(Object[] objectArray) {
        Object object;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                int n = 1Q.5();
                try {
                    try {
                        object = 4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20487)), (long)l);
                        Object object2 = n;
                        if (l <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20488))) {
                            if (object2 == 0) break block5;
                            object2 = 4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20489)), (long)l);
                        }
                        if (object != object2) break block6;
                    }
                    catch (2Q q) {
                        throw 4e.a(q);
                    }
                    object = true;
                    break block5;
                }
                catch (2Q q) {
                    throw 4e.a(q);
                }
            }
            object = false;
        }
        return (boolean)object;
    }

    public List 6(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20490)), (long)l);
    }

    @Override
    public native void 3(Object[] var1);

    @Override
    public native void 9(Object[] var1);

    @Override
    public void 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = l << 16 | (long)n << 48 >>> 48;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20491))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20492));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = (int)4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20493)), (long)l2);
        objectArray2[0] = l3;
        4e.b("Y", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20494)), (long)l2);
    }

    public 4e 8(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = a ^ l;
        4e.b("Y", (Object)4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20495)), (long)l), (Object)4e.b("\u00fe", (int)4e.b("Y", (Object)4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20496)), (long)l), (Object)objectArray[0], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20497)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20498)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20499)), (long)l);
        return this;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public CompletableFuture 9(Object[] var1_1) {
        block4: {
            var2_2 = (Long)var1_1[0];
            v0 = var2_2;
            var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20500))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20501));
            var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20502))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20503));
            var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20504))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20505));
            var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20506))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20507));
            v1 = new Object[1];
            v1[0] = var8_5;
            var13_7 = super.9(v1);
            var14_8 = 4e.b("Y", (Object)4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20508)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20509)), (long)var2_2);
            var12_9 = 1Q.5();
            block2: while (4e.b("Y", (Object)var14_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20510)), (long)var2_2) != false) {
                var15_10 = 4e.b("Y", (Object)((Integer)4e.b("Y", (Object)var14_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20511)), (long)var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20512)), (long)var2_2);
                if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20513))) ** GOTO lbl35
                do {
                    v2 = new Object[1];
                    v2[0] = var4_3;
                    v3 = new Object[1];
                    v3[0] = var6_4;
                    v4 = new Object[4];
                    v4[3] = (int)var15_10;
                    v4[2] = (int)4e.b("Y", (Object)this, (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20515)), (long)var2_2);
                    v4[1] = (int)4e.b("Y", (Object)this, (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20514)), (long)var2_2);
                    v4[0] = var10_6;
                    v5 = 4e.b("\u00fe", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20516)), (long)var2_2);
                    if (var12_9 == 0) break block4;
lbl35:
                    // 2 sources

                    if (var12_9 != 0) continue block2;
                } while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20517)) < var2_2);
                break;
                catch (2Q v6) {
                    throw 4e.a(v6);
                }
            }
            v5 = var13_7;
        }
        return v5;
    }

    @Override
    public String 2(Object[] objectArray) {
        Object object;
        block10: {
            4e e;
            long l;
            block8: {
                block9: {
                    long l2 = (Long)objectArray[0];
                    long l3 = l2;
                    l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20518))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20519));
                    long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20520))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20521));
                    int n = 1Q.5();
                    try {
                        try {
                            e = this;
                            if (n == 0) break block8;
                            if (4e.b("Y", (Object)4e.b("s", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20522)), (long)l2), (Object)4e.b("\u00fe", (int)4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20523)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20524)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20525)), (long)l2) == false) break block9;
                        }
                        catch (2Q q) {
                            throw 4e.a(q);
                        }
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l4;
                        objectArray2[0] = (int)4e.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20526)), (long)l2);
                        object = 4e.b("Y", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20527)), (long)l2);
                        if (n == 0) break block10;
                    }
                    catch (2Q q) {
                        throw 4e.a(q);
                    }
                    Object object2 = object;
                    try {
                        Object object3 = object2;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20528)) >= l2) {
                            if (4e.b("Y", (Object)object3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20529)), (long)l2) != false) break block9;
                            object3 = object2;
                        }
                        return object3;
                    }
                    catch (2Q q) {
                        throw 4e.a(q);
                    }
                }
                e = this;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            object = super.2(objectArray3);
        }
        return object;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a.b804821ee8d998c32.a.init(4e.class, 16);
        a = d.a(1293436080709868950L, 6645711515424669605L, MethodHandles.lookup().lookupClass()).a(93720637592921L);
        g = new Object[53];
        h = new String[53];
        4e.b();
        long l = a ^ 0x385B28E1A97CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 4806780442777699421L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int e(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 40;
            case 2 -> 9;
            case 3 -> 47;
            case 4 -> 43;
            case 5 -> 29;
            case 6 -> 24;
            case 7 -> 36;
            case 8 -> 13;
            case 9 -> 56;
            case 10 -> 58;
            case 11 -> 52;
            case 12 -> 49;
            case 13 -> 10;
            case 14 -> 7;
            case 15 -> 21;
            case 16 -> 61;
            case 17 -> 62;
            case 18 -> 35;
            case 19 -> 38;
            case 20 -> 11;
            case 21 -> 41;
            case 22 -> 59;
            case 23 -> 17;
            case 24 -> 27;
            case 25 -> 50;
            case 26 -> 33;
            case 27 -> 16;
            case 28 -> 45;
            case 29 -> 55;
            case 30 -> 4;
            case 31 -> 6;
            case 32 -> 15;
            case 33 -> 63;
            case 34 -> 2;
            case 35 -> 14;
            case 36 -> 46;
            case 37 -> 57;
            case 38 -> 18;
            case 39 -> 34;
            case 40 -> 23;
            case 41 -> 0;
            case 42 -> 8;
            case 43 -> 25;
            case 44 -> 26;
            case 45 -> 32;
            case 46 -> 22;
            case 47 -> 54;
            case 48 -> 19;
            case 49 -> 42;
            case 50 -> 51;
            case 51 -> 39;
            case 52 -> 48;
            case 53 -> 53;
            case 54 -> 44;
            case 55 -> 20;
            case 56 -> 5;
            case 57 -> 1;
            case 58 -> 37;
            case 59 -> 60;
            case 60 -> 28;
            case 61 -> 30;
            case 62 -> 12;
            default -> 3;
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
        4e.h[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11606);
        objectArray[1] = Integer.TYPE;
        4e.h[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11607);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11608);
        objectArray[3] = Void.TYPE;
        4e.h[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11609);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11610);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11611);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11612);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11613);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11614);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11615);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11616);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11617);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11618);
        objectArray[13] = Boolean.TYPE;
        4e.h[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11619);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11620);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11621);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11622);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11623);
        objectArray[18] = Byte.TYPE;
        4e.h[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11624);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11625);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11626);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11627);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11628);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11629);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11630);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11631);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11632);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11633);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11634);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11635);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11636);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11637);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11638);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11639);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11640);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11641);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11642);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11643);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11644);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11645);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11646);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11647);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11648);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11649);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11650);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11651);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11652);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11653);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11654);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11655);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11656);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11657);
        Object[] objectArray2 = objectArray;
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11658);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 4e.e(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                4e.g[n] = clazz = Class.forName(h[n]);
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
        Field field = 4e.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 4e.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 4e.e(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = 4e.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 4e.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 4e.c(clazz3, string2, clazz2)) != null) {
                    4e.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 4e.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        4e.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11659))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 4e.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20530), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11660)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 4e.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 4e.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 4e.e(l, l2);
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
                clazz3 = 4e.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 4e.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 4e.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        4e.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11661))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 4e.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20531), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 4e.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        4e.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11662))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 4e.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4e.class, 20532), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11663)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11664));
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
            if (c == 's' || c == '$' || c == '\u00f3' || c == '\u00c2') {
                field = 4e.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 's' ? lookup.findGetter(clazz, string2, clazz2) : (c == '$' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 4e.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Y' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00fe' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11665)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11666)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11667)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 4e.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11668)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11669)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4e.class, 11670)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(4e.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

