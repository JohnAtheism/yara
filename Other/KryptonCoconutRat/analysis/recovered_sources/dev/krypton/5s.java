/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.3h;
import dev.krypton.4c;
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
import net.minecraft.class_1799;
import net.minecraft.class_332;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5s {
    private static final int 0n;
    private static final int 0l;
    private final 2l 0f;
    private int 0w;
    private String 8;
    private class_332 1;
    private class_1799 0;
    private double 9;
    private double 0B;
    private double 5;
    private int 0Y;
    private float 7;
    private boolean 0k;
    private boolean 6;
    private boolean 4;
    private double 2;
    private double 3;
    private double 0z;
    private double 0_;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String YMXfoPqtHB = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 5s(long l) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32212))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32213));
        int n = (int)(l2 >>> 48);
        int n2 = (int)(l2 << 16 >>> 48);
        int n3 = (int)(l2 << 32 >>> 32);
        this.0f = new 2l((short)n, (char)n2, n3);
    }

    private void 5(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = a ^ l;
        5s.b("\u00ba", (Object)this, (boolean)((Boolean)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32214)), (long)l);
        5s.b("\u00ba", (Object)this, (double)((Double)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32215)), (long)l);
        5s.b("\u00ba", (Object)this, (double)((Double)objectArray[3]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32216)), (long)l);
        5s.b("\u00ba", (Object)this, (double)((Double)objectArray[4]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32217)), (long)l);
        5s.b("\u00ba", (Object)this, (double)((Double)objectArray[5]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32218)), (long)l);
    }

    private void 2(Object[] objectArray) {
        long l = (Long)objectArray[2];
        2l l2 = (2l)objectArray[5];
        long l3 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32219))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32220));
        5s.b("\u00ba", (Object)this, (int)5s.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5s.class, 3634)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32221)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32222)), (long)l);
        5s.b("\u00ba", (Object)this, (String)((String)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32223)), (long)l);
        5s.b("\u00ba", (Object)this, (double)((Double)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32224)), (long)l);
        5s.b("\u00ba", (Object)this, (double)((Double)objectArray[3]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32225)), (long)l);
        5s.b("\u00ba", (Object)this, (double)((Double)objectArray[4]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32226)), (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = l2;
        5s.b("\u00ed", (Object)5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32227)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32228)), (long)l);
    }

    private void 1(Object[] objectArray) {
        int n = (Integer)objectArray[3];
        int n2 = (Integer)objectArray[4];
        long l = (Long)objectArray[1];
        l = a ^ l;
        5s.b("\u00ba", (Object)this, (int)5s.a("a", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5s.class, 3635)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32229)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32230)), (long)l);
        5s.b("\u00ba", (Object)this, (class_332)((class_332)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32231)), (long)l);
        5s.b("\u00ba", (Object)this, (class_1799)((class_1799)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32232)), (long)l);
        5s.b("\u00ba", (Object)this, (double)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32233)), (long)l);
        5s.b("\u00ba", (Object)this, (double)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32234)), (long)l);
        5s.b("\u00ba", (Object)this, (int)((Integer)objectArray[5]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32235)), (long)l);
        5s.b("\u00ba", (Object)this, (float)((Float)objectArray[6]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32236)), (long)l);
        5s.b("\u00ba", (Object)this, (boolean)((Boolean)objectArray[7]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32237)), (long)l);
        5s.b("\u00ba", (Object)this, (boolean)((Boolean)objectArray[8]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32238)), (long)l);
    }

    private void 3(Object[] objectArray) {
        5s s;
        long l;
        block8: {
            block9: {
                5s s2;
                long l2;
                block6: {
                    l = (Long)objectArray[0];
                    long l3 = l = a ^ l;
                    l2 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32239))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32240));
                    long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32241))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32242));
                    0Z[] zArray = 3h.1();
                    try {
                        block7: {
                            try {
                                try {
                                    s2 = this;
                                    if (zArray != null) break block6;
                                    if (5s.b("s", (Object)s2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32243)), (long)l) != true) break block7;
                                }
                                catch (2Q q) {
                                    throw 5s.a(q);
                                }
                                s = this;
                                if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32244))) break block8;
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l4;
                                5s.b("\u00ed", (Object)s, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32245)), (long)l);
                                if (zArray == null) break block9;
                            }
                            catch (2Q q) {
                                throw 5s.a(q);
                            }
                        }
                        s2 = this;
                    }
                    catch (2Q q) {
                        throw 5s.a(q);
                    }
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l2;
                5s.b("\u00ed", (Object)s2, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32246)), (long)l);
            }
            5s.b("\u00ba", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32247)), (long)l);
            5s.b("\u00ba", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32248)), (long)l);
            s = this;
        }
        5s.b("\u00ba", (Object)s, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32249)), (long)l);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    private void 0(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        block7: {
            5s s;
            block6: {
                l3 = (Long)objectArray[0];
                long l4 = l3 = a ^ l3;
                l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32250))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32251));
                l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32252))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32253));
                0Z[] zArray = 3h.1();
                s = this;
                if (zArray != null) break block6;
                try {
                    block8: {
                        if (5s.b("s", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32254)), (long)l3) != false) break block7;
                        break block8;
                        catch (2Q q) {
                            throw 5s.a(q);
                        }
                    }
                    s = this;
                }
                catch (2Q q) {
                    throw 5s.a(q);
                }
            }
            Object[] objectArray2 = new Object[6];
            objectArray2[5] = l2;
            objectArray2[4] = 5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32259)), (long)l3);
            objectArray2[3] = (double)5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32258)), (long)l3);
            objectArray2[2] = (double)5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32257)), (long)l3);
            objectArray2[1] = (double)5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32256)), (long)l3);
            objectArray2[0] = 5s.b("s", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32255)), (long)l3);
            5s.b("\u00fd", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32260)), (long)l3);
            return;
        }
        4c c = (4c)((Object)5s.b("\u00fd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32261)), (long)l3));
        CallSite callSite = 5s.b("\u00ed", (Object)5s.b("\u00ed", (Object)5s.b("\u00cb", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32262)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32263)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32264)), (long)l3);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        CallSite callSite2 = 5s.b("\u00fd", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32265)), (long)l3);
        int n = (int)5s.b("\u00fd", (double)(5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32266)), (long)l3) * callSite2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32267)), (long)l3);
        int n2 = (int)5s.b("\u00fd", (double)(5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32268)), (long)l3) * callSite2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32269)), (long)l3);
        int n3 = (int)5s.b("\u00fd", (double)((5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32270)), (long)l3) + 5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32271)), (long)l3)) * callSite2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32272)), (long)l3);
        int n4 = (int)5s.b("\u00fd", (double)((5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32273)), (long)l3) + 5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32274)), (long)l3)) * callSite2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32275)), (long)l3);
        5s.b("\u00ed", (Object)c, (int)n, (int)(callSite - n4), (int)5s.b("\u00fd", (int)0, (int)(n3 - n), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32276)), (long)l3), (int)5s.b("\u00fd", (int)0, (int)(n4 - n2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32277)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32278)), (long)l3);
        try {
            Object[] objectArray4 = new Object[6];
            objectArray4[5] = l2;
            objectArray4[4] = 5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32283)), (long)l3);
            objectArray4[3] = (double)5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32282)), (long)l3);
            objectArray4[2] = (double)5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32281)), (long)l3);
            objectArray4[1] = (double)5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32280)), (long)l3);
            objectArray4[0] = 5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32279)), (long)l3);
            5s.b("\u00fd", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32284)), (long)l3);
        }
        catch (Throwable throwable) {
            5s.b("\u00ed", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32286)), (long)l3);
            throw throwable;
        }
        5s.b("\u00ed", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32285)), (long)l3);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 7(Object[] var1_1) {
        block22: {
            block21: {
                block20: {
                    block19: {
                        var2_2 = (Long)var1_1[0];
                        v0 = var2_2 = 5s.a ^ var2_2;
                        var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32287))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32288));
                        var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32289))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32290));
                        var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32291))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32292));
                        var10_6 = 3h.1();
                        try {
                            v1 = this;
                            if (var10_6 == null) {
                                if (5s.b("s", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32293)), (long)var2_2) == false) break block19;
                            }
                            ** GOTO lbl26
                        }
                        catch (2Q v2) {
                            throw 5s.a(v2);
                        }
                        v3 = new Object[1];
                        v3[0] = var6_4;
                        var11_7 = 5s.b("\u00fd", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32294)), (long)var2_2) / (double)5s.b("\u00ed", (Object)5s.b("\u00ed", (Object)5s.b("\u00cb", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32295)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32296)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32297)), (long)var2_2);
                        5s.b("\u00ed", (Object)5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32298)), (long)var2_2), (int)((int)5s.b("\u00fd", (double)(5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32299)), (long)var2_2) * var11_7), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32300)), (long)var2_2)), (int)((int)5s.b("\u00fd", (double)(5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32301)), (long)var2_2) * var11_7), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32302)), (long)var2_2)), (int)((int)5s.b("\u00fd", (double)((5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32303)), (long)var2_2) + 5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32304)), (long)var2_2)) * var11_7), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32305)), (long)var2_2)), (int)((int)5s.b("\u00fd", (double)((5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32306)), (long)var2_2) + 5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32307)), (long)var2_2)) * var11_7), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32308)), (long)var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32309)), (long)var2_2);
                    }
                    try {
                        block25: {
                            block26: {
                                v1 = this;
lbl26:
                                // 3 sources

                                if (var10_6 != null) break block25;
                                if (5s.b("s", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32310)), (long)var2_2) == false) ** GOTO lbl51
                                break block26;
                                catch (2Q v4) {
                                    throw 5s.a(v4);
                                }
                            }
                            try {
                                block27: {
                                    v5 = this;
                                    if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32311))) ** GOTO lbl90
                                    v6 = new Object[7];
                                    v6[6] = Float.valueOf((float)5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32317)), (long)var2_2));
                                    v6[5] = (int)5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32316)), (long)var2_2);
                                    v6[4] = (int)5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32315)), (long)var2_2);
                                    v6[3] = (int)5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32314)), (long)var2_2);
                                    v6[2] = 5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32313)), (long)var2_2);
                                    v6[1] = var4_3;
                                    v6[0] = 5s.b("s", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32312)), (long)var2_2);
                                    5s.b("\u00fd", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32318)), (long)var2_2);
                                    if (var10_6 == null) break block20;
                                    break block27;
                                    catch (2Q v7) {
                                        throw 5s.a(v7);
                                    }
                                }
                                v1 = this;
                            }
                            catch (2Q v8) {
                                throw 5s.a(v8);
                            }
                        }
                        v9 = var8_5;
                        v10 = new Object[7];
                        v10[6] = (boolean)5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32324)), (long)var2_2);
                        v10[5] = Float.valueOf((float)5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32323)), (long)var2_2));
                        v10[4] = (int)5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32322)), (long)var2_2);
                        v10[3] = v9;
                        v10[2] = (int)5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32321)), (long)var2_2);
                        v10[1] = 5s.b("s", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32320)), (long)var2_2);
                        v10[0] = 5s.b("s", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32319)), (long)var2_2);
                        5s.b("\u00fd", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32325)), (long)var2_2);
                    }
                    catch (Throwable var13_8) {
                        block24: {
                            block23: {
                                try {
                                    try {
                                        v11 = this;
                                        if (var10_6 != null) break block23;
                                        if (5s.b("s", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32329)), (long)var2_2) == false) break block24;
                                    }
                                    catch (2Q v12) {
                                        throw 5s.a(v12);
                                    }
                                    v11 = this;
                                }
                                catch (2Q v13) {
                                    throw 5s.a(v13);
                                }
                            }
                            5s.b("\u00ed", (Object)5s.b("s", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32330)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32331)), (long)var2_2);
                        }
                        throw var13_8;
                    }
                }
                try {
                    try {
                        v5 = this;
lbl90:
                        // 2 sources

                        if (var10_6 != null) break block21;
                        if (5s.b("s", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32326)), (long)var2_2) == false) break block22;
                    }
                    catch (2Q v14) {
                        throw 5s.a(v14);
                    }
                    v5 = this;
                }
                catch (2Q v15) {
                    throw 5s.a(v15);
                }
            }
            5s.b("\u00ed", (Object)5s.b("s", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32327)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32328)), (long)var2_2);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                5s.a = dev.krypton.d.a(-947218696930249788L, -4801974855800790351L, MethodHandles.lookup().lookupClass()).a(24079624179090L);
                5s.e = new Object[64];
                5s.f = new String[64];
                5s.a();
                5s.d = new HashMap<K, V>(13);
                var0 = 5s.a ^ 133217267573307L;
                var2_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var8_3 = new long[4];
                var5_4 = 0;
                var6_5 = "\u00fcg\\\u00a2I\u00b3T\u00c5aS\f\u008bB\u00ac\u00c6\u00a0";
                var7_6 = "\u00fcg\\\u00a2I\u00b3T\u00c5aS\f\u008bB\u00ac\u00c6\u00a0".length();
                var4_7 = 0;
                while (true) {
                    var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                    v3 = var8_3;
                    v4 = var5_4++;
                    v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = "R\u001dM\u00ac\u00df\u0080<Ad \u00a4\u001db\u0018\u00ddj";
                    var7_6 = "R\u001dM\u00ac\u00df\u0080<Ad \u00a4\u001db\u0018\u00ddj".length();
                    var4_7 = 0;
                    while (true) {
                        var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                        v3 = var8_3;
                        v4 = var5_4++;
                        v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    break block9;
                    break;
                }
            }
            var10_9 = v5;
            var12_10 = var2_1.doFinal(new byte[]{(byte)(var10_9 >>> 56), (byte)(var10_9 >>> 48), (byte)(var10_9 >>> 40), (byte)(var10_9 >>> 32), (byte)(var10_9 >>> 24), (byte)(var10_9 >>> 16), (byte)(var10_9 >>> 8), (byte)var10_9});
            v7 = ((long)var12_10[0] & 255L) << 56 | ((long)var12_10[1] & 255L) << 48 | ((long)var12_10[2] & 255L) << 40 | ((long)var12_10[3] & 255L) << 32 | ((long)var12_10[4] & 255L) << 24 | ((long)var12_10[5] & 255L) << 16 | ((long)var12_10[6] & 255L) << 8 | (long)var12_10[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl55:
                // 1 sources

                ** continue;
            }
        }
        5s.b = var8_3;
        5s.c = new Integer[4];
        5s.0n = (int)5s.a("a", (int)496, (long)(var0 ^ 6726158696717568195L));
        5s.0l = (int)5s.a("a", (int)30451, (long)(var0 ^ 5552983033400803266L));
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32332))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5s.class, 3636));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18612)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18613)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18614), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5s.class, 3637))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5s.class, 3638))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5s.class, 3639))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5s.class, 3640));
            5s.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5s.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18615)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18616)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18617)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 13;
            case 1 -> 7;
            case 2 -> 57;
            case 3 -> 9;
            case 4 -> 21;
            case 5 -> 18;
            case 6 -> 31;
            case 7 -> 61;
            case 8 -> 26;
            case 9 -> 19;
            case 10 -> 17;
            case 11 -> 1;
            case 12 -> 54;
            case 13 -> 2;
            case 14 -> 56;
            case 15 -> 47;
            case 16 -> 15;
            case 17 -> 52;
            case 18 -> 23;
            case 19 -> 6;
            case 20 -> 59;
            case 21 -> 11;
            case 22 -> 28;
            case 23 -> 12;
            case 24 -> 63;
            case 25 -> 14;
            case 26 -> 49;
            case 27 -> 16;
            case 28 -> 24;
            case 29 -> 22;
            case 30 -> 34;
            case 31 -> 33;
            case 32 -> 5;
            case 33 -> 37;
            case 34 -> 43;
            case 35 -> 29;
            case 36 -> 4;
            case 37 -> 36;
            case 38 -> 3;
            case 39 -> 40;
            case 40 -> 60;
            case 41 -> 35;
            case 42 -> 58;
            case 43 -> 50;
            case 44 -> 25;
            case 45 -> 55;
            case 46 -> 62;
            case 47 -> 32;
            case 48 -> 10;
            case 49 -> 45;
            case 50 -> 44;
            case 51 -> 42;
            case 52 -> 41;
            case 53 -> 27;
            case 54 -> 0;
            case 55 -> 20;
            case 56 -> 38;
            case 57 -> 51;
            case 58 -> 8;
            case 59 -> 48;
            case 60 -> 30;
            case 61 -> 53;
            case 62 -> 39;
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
        5s.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18618);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18619);
        objectArray[2] = Double.TYPE;
        5s.f[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18620);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18621);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18622);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18623);
        objectArray[6] = Integer.TYPE;
        5s.f[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18624);
        objectArray[7] = Void.TYPE;
        5s.f[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18625);
        objectArray[8] = Boolean.TYPE;
        5s.f[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18626);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18627);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18628);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18629);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18630);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18631);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18632);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18633);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18634);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18635);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18636);
        objectArray[19] = Float.TYPE;
        5s.f[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18637);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18638);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18639);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18640);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18641);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18642);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18643);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18644);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18645);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18646);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18647);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18648);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18649);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18650);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18651);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18652);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18653);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18654);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18655);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18656);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18657);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18658);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18659);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18660);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18661);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18662);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18663);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18664);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18665);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18666);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18667);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18668);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18669);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18670);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18671);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18672);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18673);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18674);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18675);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18676);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18677);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18678);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18679);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18680);
        Object[] objectArray2 = objectArray;
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18681);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5s.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                5s.e[n] = clazz = Class.forName(f[n]);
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
        Field field = 5s.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5s.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 5s.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 5s.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5s.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5s.a(clazz3, string2, clazz2)) != null) {
                    5s.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5s.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5s.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18682))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5s.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32333), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18683)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5s.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5s.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 5s.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = 5s.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5s.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5s.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        5s.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18684))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5s.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32334), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5s.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5s.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18685))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5s.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5s.class, 32335), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18686)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18687));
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
            if (c == 's' || c == '\u00ba' || c == '\u00cb' || c == '\u00e3') {
                field = 5s.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 's' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ba' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5s.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00fd' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18688)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18689)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18690)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5s.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18691)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18692)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5s.class, 18693)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5s.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5s.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

