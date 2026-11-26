/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0L;
import dev.krypton.2Q;
import dev.krypton.38;
import dev.krypton.3h;
import dev.krypton.4j;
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
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 8M
extends 0L {
    private final 4j 5;
    private double 4;
    private List 3;
    private long 0;
    private int 7;
    private double 8;
    private static final long a = dev.krypton.d.a(7885277584508689277L, -3048010541690938061L, MethodHandles.lookup().lookupClass()).a(234735531334672L);
    private static final long[] d;
    private static final Integer[] e;
    private static final Map f;
    private static final long j;
    private static final Object[] k;
    private static final String[] l;
    private static transient /* synthetic */ String KEwGeVUmQO = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 8M(5M m, 4q q, int n, long l) {
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45970))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45971));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45972))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45973));
        super(m, q, l3, n);
        8M.c("\u00f9", (Object)this, (List)((Object)8M.c("\u00c5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45974)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45975)), (long)l);
        8M.c("\u00f9", (Object)this, (long)j, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45976)), (long)l);
        this.5 = (4j)q;
        8M.c("\u00f9", (Object)this, (double)(8M.c("M", (Object)8M.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45977)), (long)l), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45978)), (long)l) != false ? ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8M.class, 2609)) : ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8M.class, 2610))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45979)), (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    protected void 7(Object[] objectArray) {
        block29: {
            reference v17;
            String[] stringArray;
            long l;
            long l2;
            long l3;
            long l4;
            long l5;
            long l6;
            long l7;
            long l8;
            long l9;
            3h h;
            long l10;
            block27: {
                block28: {
                    8M m;
                    CallSite callSite;
                    block26: {
                        block23: {
                            double d2;
                            CallSite callSite2;
                            8M m2;
                            l10 = (Long)objectArray[3];
                            h = (3h)objectArray[0];
                            long l11 = l10;
                            l9 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45980))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45981));
                            l8 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45982))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45983));
                            l7 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45984))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45985));
                            long l12 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45986))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45987));
                            long l13 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45988))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45989));
                            l6 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45990))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45991));
                            long l14 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45992))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45993));
                            long l15 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45994))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45995));
                            l5 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45996))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45997));
                            l4 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45998))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 45999));
                            l3 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46000))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46001));
                            long l16 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46002))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46003));
                            long l17 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46004))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46005));
                            l2 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46006))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46007));
                            l = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46008))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46009));
                            stringArray = 38.9();
                            try {
                                m2 = this;
                                callSite2 = 8M.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46010)), (long)l10);
                                d2 = 8M.c("M", (Object)8M.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46011)), (long)l10), (long)l13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46012)), (long)l10) != false ? ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8M.class, 2611)) : ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8M.class, 2612));
                            }
                            catch (2Q q) {
                                throw 8M.a(q);
                            }
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8M.class, 2613);
                            objectArray2[2] = l16;
                            objectArray2[1] = d2;
                            objectArray2[0] = (double)callSite2;
                            8M.c("\u00f9", (Object)m2, (double)8M.c("\u00c5", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46013)), (long)l10), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46014)), (long)l10);
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l17;
                            CallSite callSite3 = 8M.c("\u00c5", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46015)), (long)l10);
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l15;
                            callSite = 8M.c("\u00c5", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46016)), (long)l10);
                            try {
                                Object object;
                                8M m3;
                                block24: {
                                    block25: {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (stringArray == null) break block23;
                                                                    m3 = this;
                                                                    object =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46017);
                                                                    if (l10 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46018))) break block24;
                                                                    if (8M.c("M", (Object)8M.c("p", (Object)m3, (long)object, (long)l10), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46019)), (long)l10) != false) break block25;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 8M.a(q);
                                                                }
                                                                m = this;
                                                                if (stringArray == null) break block26;
                                                            }
                                                            catch (2Q q) {
                                                                throw 8M.a(q);
                                                            }
                                                            object =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46020);
                                                            if (l10 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46021))) break block24;
                                                            if (8M.c("p", (Object)m, (long)object, (long)l10) != callSite3) break block25;
                                                        }
                                                        catch (2Q q) {
                                                            throw 8M.a(q);
                                                        }
                                                        m = this;
                                                        if (stringArray == null) break block26;
                                                    }
                                                    catch (2Q q) {
                                                        throw 8M.a(q);
                                                    }
                                                    object =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46022);
                                                    if (l10 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46023))) break block24;
                                                    Object[] objectArray5 = new Object[1];
                                                    objectArray5[0] = l5;
                                                    if (8M.c("p", (Object)m, (long)object, (long)l10) != 8M.c("M", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46024)), (long)l10)) break block25;
                                                }
                                                catch (2Q q) {
                                                    throw 8M.a(q);
                                                }
                                                reference v17 = 8M.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46025)), (long)l10) - callSite;
                                                v17 = v17 == 0 ? 0 : (v17 > 0 ? 1 : -1);
                                                if (stringArray == null) break block27;
                                            }
                                            catch (2Q q) {
                                                throw 8M.a(q);
                                            }
                                            if (v17 == false) break block28;
                                        }
                                        catch (2Q q) {
                                            throw 8M.a(q);
                                        }
                                    }
                                    Object[] objectArray6 = new Object[1];
                                    objectArray6[0] = l12;
                                    Object[] objectArray7 = new Object[1];
                                    objectArray7[0] = l5;
                                    Object[] objectArray8 = new Object[3];
                                    objectArray8[2] = (double)(8M.c("M", (Object)this, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46027)), (long)l10) - 8M.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8M.class, 5418)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46028)) ^ l10)));
                                    objectArray8[1] = l14;
                                    objectArray8[0] = 8M.c("M", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46026)), (long)l10);
                                    8M.c("\u00f9", (Object)this, (List)((Object)8M.c("\u00c5", (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46029)), (long)l10)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46030)), (long)l10);
                                    m3 = this;
                                    object = callSite3;
                                }
                                8M.c("\u00f9", (Object)m3, (long)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46031)), (long)l10);
                                Object[] objectArray9 = new Object[1];
                                objectArray9[0] = l5;
                                8M.c("\u00f9", (Object)this, (int)8M.c("M", (Object)this, (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46032)), (long)l10), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46033)), (long)l10);
                            }
                            catch (2Q q) {
                                throw 8M.a(q);
                            }
                        }
                        m = this;
                    }
                    8M.c("\u00f9", (Object)m, (double)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46034)), (long)l10);
                }
                v17 = 8M.c("\u00c5", (int)2, (int)8M.c("M", (Object)8M.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46035)), (long)l10), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46036)), (long)l10), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46037)), (long)l10);
            }
            reference var40_22 = v17;
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l8;
            reference var41_23 = 8M.c("M", (Object)h, (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46038)), (long)l10) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8M.class, 2614));
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l4;
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = l2;
            Object[] objectArray13 = new Object[3];
            objectArray13[2] = (double)8M.c("M", (Object)this, (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46040)), (long)l10);
            objectArray13[1] = l9;
            objectArray13[0] = (double)8M.c("M", (Object)this, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46039)), (long)l10);
            reference var43_24 = 8M.c("M", (Object)h, (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46041)), (long)l10) - (double)(var40_22 - true) * var41_23 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8M.class, 2615));
            int n = 0;
            block20: while (n < var40_22) {
                try {
                    Object[] objectArray14 = new Object[1];
                    objectArray14[0] = l6;
                    Object[] objectArray15 = new Object[5];
                    objectArray15[4] = 8M.c("e", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46046)), (long)l10);
                    objectArray15[3] = l7;
                    objectArray15[2] = (double)(var43_24 + (double)n * var41_23);
                    objectArray15[1] = (double)(8M.c("M", (Object)this, (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46044)), (long)l10) + 8M.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8M.class, 5419)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46045)) ^ l10)));
                    objectArray15[0] = (String)((Object)8M.c("M", (Object)8M.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46042)), (long)l10), (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46043)), (long)l10));
                    8M.c("M", (Object)h, (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46047)), (long)l10);
                }
                catch (2Q q) {
                    throw 8M.a(q);
                }
                do {
                    if (l10 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46048))) {
                        if (stringArray == null) break block29;
                        ++n;
                    }
                    if (stringArray != null) continue block20;
                } while (l10 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46049)));
            }
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l6;
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l5;
            Object[] objectArray18 = new Object[2];
            objectArray18[1] = (double)8M.c("M", (Object)this, (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46051)), (long)l10);
            objectArray18[0] = (double)8M.c("M", (Object)this, (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46050)), (long)l10);
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l4;
            Object[] objectArray20 = new Object[1];
            objectArray20[0] = l2;
            Object[] objectArray21 = new Object[1];
            objectArray21[0] = l3;
            Object[] objectArray22 = new Object[6];
            objectArray22[5] = 8M.c("\u00c5", (Object)objectArray21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46056)), (long)l10);
            objectArray22[4] = l;
            objectArray22[3] = (double)8M.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46055)), (long)l10);
            objectArray22[2] = (double)8M.c("M", (Object)this, (Object)objectArray19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46053)), (long)l10) + (double)8M.c("M", (Object)this, (Object)objectArray20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46054)), (long)l10) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8M.class, 2616));
            objectArray22[1] = (double)8M.c("\u00c5", (Object)objectArray18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46052)), (long)l10);
            objectArray22[0] = h;
            8M.c("\u00c5", (Object)objectArray22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46057)), (long)l10);
        }
    }

    @Override
    public void 6L(Object[] objectArray) {
        block12: {
            CallSite callSite;
            int n;
            long l;
            long l2;
            block13: {
                8M m;
                String[] stringArray;
                block11: {
                    l2 = (Long)objectArray[0];
                    long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46058))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46059));
                    l = l3 >>> 16;
                    n = (int)(l3 << 48 >>> 48);
                    stringArray = 38.9();
                    try {
                        try {
                            m = this;
                            if (stringArray == null) break block11;
                            if (8M.c("p", (Object)m, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46060)), (long)l2) == false) break block12;
                        }
                        catch (2Q q) {
                            throw 8M.a(q);
                        }
                        m = this;
                    }
                    catch (2Q q) {
                        throw 8M.a(q);
                    }
                }
                try {
                    try {
                        callSite = 8M.c("p", (Object)8M.c("p", (Object)m, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46061)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46062)), (long)l2);
                        if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46063)) || stringArray == null) break block13;
                        if (callSite == false) break block12;
                    }
                    catch (2Q q) {
                        throw 8M.a(q);
                    }
                    callSite = 8M.c("M", (Object)((class_11908)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46064)), (long)l2);
                }
                catch (2Q q) {
                    throw 8M.a(q);
                }
            }
            try {
                if (callSite == 8M.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8M.class, 5420)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46065)) ^ l2))) {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = (int)((short)n);
                    objectArray2[0] = l;
                    8M.c("M", (Object)8M.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46066)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46067)), (long)l2);
                }
            }
            catch (2Q q) {
                throw 8M.a(q);
            }
        }
    }

    @Override
    public void 2(Object[] objectArray) {
        block8: {
            CallSite callSite;
            long l;
            long l2;
            block7: {
                class_11909 class_119092 = (class_11909)objectArray[1];
                l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46068))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46069));
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46070))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46071));
                String[] stringArray = 38.9();
                try {
                    try {
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = (double)8M.c("M", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46073)), (long)l2);
                        objectArray2[1] = (double)8M.c("M", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46072)), (long)l2);
                        objectArray2[0] = l4;
                        callSite = 8M.c("M", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46074)), (long)l2);
                        if (stringArray == null) break block7;
                        if (callSite == false) break block8;
                    }
                    catch (2Q q) {
                        throw 8M.a(q);
                    }
                    callSite = 8M.c("M", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46075)), (long)l2);
                }
                catch (2Q q) {
                    throw 8M.a(q);
                }
            }
            try {
                if (callSite == false) {
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l;
                    8M.c("M", (Object)8M.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46076)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46077)), (long)l2);
                }
            }
            catch (2Q q) {
                throw 8M.a(q);
            }
        }
    }

    @Override
    public void 8(Object[] objectArray) {
        double d2;
        8M m;
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46078))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46079));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46080))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46081));
        try {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l4;
            super.8(objectArray2);
            m = this;
            d2 = 8M.c("M", (Object)8M.c("p", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46082)), (long)l), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46083)), (long)l) != false ? ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8M.class, 2617)) : ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8M.class, 2618));
        }
        catch (2Q q) {
            throw 8M.a(q);
        }
        8M.c("\u00f9", (Object)m, (double)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46084)), (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        k = new Object[79];
        l = new String[79];
        8M.b();
        f = new HashMap(13);
        long l = a ^ 0x2478C7B382E2L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[3];
        int n = 0;
        String string = "{\u00c5\u00b7\u00a4\u00da\u00fe\u009d\u0090\u0094YA\u009f\u00db\u00b6`\f\u00b5\u00c14\u00a3\u0014k\u00ab\u000b";
        int n2 = "{\u00c5\u00b7\u00a4\u00da\u00fe\u009d\u0090\u0094YA\u009f\u00db\u00b6`\f\u00b5\u00c14\u00a3\u0014k\u00ab\u000b".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        d = lArray;
        e = new Integer[3];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray5 = new byte[8];
        byte[] byArray6 = byArray5;
        byArray5[0] = (byte)(l >>> 56);
        int n5 = 1;
        while (true) {
            if (n5 >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray6)), new IvParameterSpec(new byte[8]));
                long l3 = 8633196730637394188L;
                byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                j = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
                return;
            }
            byArray6 = byArray6;
            byArray6[n5] = (byte)(l << n5 * 8 >>> 56);
            ++n5;
        }
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46085))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8M.class, 5421));
        if (e[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = d[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])f.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28127)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28128)), new IvParameterSpec(new byte[8])};
                    f.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28129), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8M.class, 5422))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8M.class, 5423))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8M.class, 5424))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8M.class, 5425));
            8M.e[n2] = n3;
        }
        return e[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 8M.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28130)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28131)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28132)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (8M.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 60;
            case 1 -> 51;
            case 2 -> 25;
            case 3 -> 0;
            case 4 -> 40;
            case 5 -> 43;
            case 6 -> 7;
            case 7 -> 33;
            case 8 -> 30;
            case 9 -> 32;
            case 10 -> 58;
            case 11 -> 61;
            case 12 -> 39;
            case 13 -> 17;
            case 14 -> 52;
            case 15 -> 1;
            case 16 -> 2;
            case 17 -> 50;
            case 18 -> 8;
            case 19 -> 38;
            case 20 -> 34;
            case 21 -> 54;
            case 22 -> 9;
            case 23 -> 29;
            case 24 -> 16;
            case 25 -> 63;
            case 26 -> 24;
            case 27 -> 26;
            case 28 -> 49;
            case 29 -> 47;
            case 30 -> 6;
            case 31 -> 14;
            case 32 -> 48;
            case 33 -> 57;
            case 34 -> 56;
            case 35 -> 46;
            case 36 -> 45;
            case 37 -> 28;
            case 38 -> 18;
            case 39 -> 12;
            case 40 -> 11;
            case 41 -> 53;
            case 42 -> 4;
            case 43 -> 55;
            case 44 -> 23;
            case 45 -> 62;
            case 46 -> 42;
            case 47 -> 59;
            case 48 -> 13;
            case 49 -> 35;
            case 50 -> 3;
            case 51 -> 5;
            case 52 -> 21;
            case 53 -> 22;
            case 54 -> 44;
            case 55 -> 37;
            case 56 -> 36;
            case 57 -> 20;
            case 58 -> 31;
            case 59 -> 15;
            case 60 -> 41;
            case 61 -> 10;
            case 62 -> 19;
            default -> 27;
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
        8M.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28133);
        objectArray[1] = Double.TYPE;
        8M.l[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28134);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28135);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28136);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28137);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28138);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28139);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28140);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28141);
        objectArray[9] = Integer.TYPE;
        8M.l[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28142);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28143);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28144);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28145);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28146);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28147);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28148);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28149);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28150);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28151);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28152);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28153);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28154);
        objectArray[22] = Boolean.TYPE;
        8M.l[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28155);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28156);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28157);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28158);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28159);
        objectArray[27] = Long.TYPE;
        8M.l[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28160);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28161);
        objectArray[29] = Void.TYPE;
        8M.l[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28162);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28163);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28164);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28165);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28166);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28167);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28168);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28169);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28170);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28171);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28172);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28173);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28174);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28175);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28176);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28177);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28178);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28179);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28180);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28181);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28182);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28183);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28184);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28185);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28186);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28187);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28188);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28189);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28190);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28191);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28192);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28193);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28194);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28195);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28196);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28197);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28198);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28199);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28200);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28201);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28202);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28203);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28204);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28205);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28206);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28207);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28208);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28209);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28210);
        Object[] objectArray2 = objectArray;
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28211);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 8M.e(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                8M.k[n] = clazz = Class.forName(8M.l[n]);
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
        Field field = 8M.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 8M.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 8M.e(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = 8M.l[n];
            int n2 = string.indexOf(8);
            Class clazz = 8M.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 8M.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 8M.c(clazz3, string2, clazz2)) != null) {
                    8M.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 8M.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        8M.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28212))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 8M.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46086), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28213)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 8M.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 8M.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 8M.e(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = 8M.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = 8M.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 8M.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 8M.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        8M.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28214))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 8M.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46087), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 8M.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        8M.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28215))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 8M.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8M.class, 46088), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28216)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28217));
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
            if (c == 'p' || c == '\u00f9' || c == 'e' || c == '\u00d1') {
                field = 8M.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'p' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f9' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 8M.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00c5' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28218)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28219)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28220)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 8M.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28221)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28222)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8M.class, 28223)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(8M.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(8M.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

