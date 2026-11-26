/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.1Q;
import dev.krypton.2Q;
import dev.krypton.2l;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 4T
extends 4q {
    private final 2l 0;
    private final 2l 6;
    private double 4;
    private static final long a;
    private static final long b;
    private static final Object[] g;
    private static final String[] h;
    private static transient /* synthetic */ String YczIaYcoJU = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 4T(long l, int n, 2l l2) {
        long l3 = l = a ^ l;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20086))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20087));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20088))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20089));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20090))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20091));
        super(n, l6);
        4T.b("w", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4T.class, 1884)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20092)), (long)l);
        Object[] objectArray = new Object[1];
        objectArray[0] = l5;
        this.6 = 4T.b("g", (Object)l2, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20093)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        this.0 = 4T.b("g", (Object)l2, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20094)), (long)l);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = null;
        objectArray3[3] = l4;
        objectArray3[2] = (int)4T.b("\u00e6", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20097)), (long)l);
        objectArray3[1] = (int)4T.b("\u00e6", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20096)), (long)l);
        objectArray3[0] = (int)4T.b("\u00e6", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20095)), (long)l);
        CallSite callSite = 4T.b("\u00ff", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20098)), (long)l);
        4T.b("w", (Object)this, (double)((double)(callSite[0] * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4T.class, 241)))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20099)), (long)l);
    }

    public 4T(long l, int n, int n2, int n3, int n4) {
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20100))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20101));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20102))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20103));
        this(l4, n, new 2l(n2, n3, n4, (int)b, l3));
    }

    public 4T(int n, int n2, int n3, int n4, int n5, long l) {
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20104))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20105));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20106))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20107));
        this(l4, n, new 2l(n2, n3, n4, n5, l3));
    }

    public 2l 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20108)), (long)l);
    }

    public void 7(Object[] objectArray) {
        2l l = (2l)objectArray[1];
        long l2 = (Long)objectArray[0];
        long l3 = l2 = a ^ l2;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20109))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20110));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20111))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20112));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = l;
        4T.b("g", (Object)4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20113)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20114)), (long)l2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l5;
        4T.b("g", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20115)), (long)l2);
    }

    public void 2(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[3];
        long l = (Long)objectArray[1];
        int n3 = (Integer)objectArray[4];
        int n4 = (Integer)objectArray[2];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20116))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20117));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20118))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20119));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = n3;
        objectArray2[3] = n2;
        objectArray2[2] = n4;
        objectArray2[1] = n;
        objectArray2[0] = l3;
        4T.b("g", (Object)4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20120)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20121)), (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        4T.b("g", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20122)), (long)l);
    }

    public 2l 7(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20123)), (long)l);
    }

    public int 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)4T.b("\u00e6", (Object)4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20124)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20125)), (long)l);
    }

    public int 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)4T.b("\u00e6", (Object)4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20126)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20127)), (long)l);
    }

    public int 7(Object[] objectArray) {
        int n = (Integer)objectArray[2];
        int n2 = (Integer)objectArray[0];
        int n3 = (Integer)objectArray[1];
        long l = ((long)n2 << 48 | (long)n3 << 32 >>> 16 | (long)n << 48 >>> 48) ^ a;
        return (int)4T.b("\u00e6", (Object)4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20128)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20129)), (long)l);
    }

    public int 4(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)4T.b("\u00e6", (Object)4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20130)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20131)), (long)l);
    }

    public int 3(Object[] objectArray) {
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[0];
        int n3 = (Integer)objectArray[2];
        long l = ((long)n2 << 32 | (long)n << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ a;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20132))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20133));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return (int)4T.b("g", (Object)4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20134)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20135)), (long)l);
    }

    public 2l 8(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20136))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20137));
        return new 2l((int)4T.b("\u00e6", (Object)4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20138)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20139)), (long)l), (int)4T.b("\u00e6", (Object)4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20140)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20141)), (long)l), (int)4T.b("\u00e6", (Object)4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20142)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20143)), (long)l), (int)4T.b("\u00e6", (Object)4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20144)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20145)), (long)l), l2);
    }

    public double 4(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (double)4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20146)), (long)l);
    }

    public void 5(Object[] objectArray) {
        long l = (Long)objectArray[2];
        int n = (Integer)objectArray[1];
        long l2 = ((long)n << 32 | l << 32 >>> 32) ^ a;
        4T.b("w", (Object)this, (double)((Double)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20147)), (long)l2);
    }

    @Override
    public boolean 1(Object[] objectArray) {
        int n;
        block21: {
            block18: {
                CallSite callSite;
                int n2;
                long l;
                block20: {
                    4T t;
                    CallSite callSite2;
                    block19: {
                        CallSite callSite3;
                        block17: {
                            l = (Long)objectArray[0];
                            n2 = 1Q.3();
                            try {
                                try {
                                    callSite3 = 4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20148)), (long)l);
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20149)) <= l || n2 != 0) break block17;
                                    if (4T.b("\u00e6", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20150)), (long)l) != 4T.b("\u00e6", (Object)4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20151)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20152)), (long)l)) break block18;
                                }
                                catch (2Q q) {
                                    throw 4T.a(q);
                                }
                                callSite3 = 4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20153)), (long)l);
                            }
                            catch (2Q q) {
                                throw 4T.a(q);
                            }
                        }
                        try {
                            try {
                                try {
                                    callSite2 = 4T.b("\u00e6", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20154)), (long)l);
                                    t = this;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20155)) <= l || n2 != 0) break block19;
                                    if (callSite2 != 4T.b("\u00e6", (Object)4T.b("\u00e6", (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20156)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20157)), (long)l)) break block18;
                                }
                                catch (2Q q) {
                                    throw 4T.a(q);
                                }
                                callSite = 4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20158)), (long)l);
                                if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20159)) || n2 != 0) break block20;
                            }
                            catch (2Q q) {
                                throw 4T.a(q);
                            }
                            callSite2 = 4T.b("\u00e6", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20160)), (long)l);
                            t = this;
                        }
                        catch (2Q q) {
                            throw 4T.a(q);
                        }
                    }
                    try {
                        if (callSite2 != 4T.b("\u00e6", (Object)4T.b("\u00e6", (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20161)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20162)), (long)l)) break block18;
                        callSite = 4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20163)), (long)l);
                    }
                    catch (2Q q) {
                        throw 4T.a(q);
                    }
                }
                try {
                    try {
                        n = 4T.b("\u00e6", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20164)), (long)l);
                        Object object = n2;
                        if (l < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20165))) {
                            if (object != 0) break block21;
                            object = 4T.b("\u00e6", (Object)4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20166)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20167)), (long)l);
                        }
                        if (n != object) break block18;
                    }
                    catch (2Q q) {
                        throw 4T.a(q);
                    }
                    n = 1;
                    break block21;
                }
                catch (2Q q) {
                    throw 4T.a(q);
                }
            }
            n = false;
        }
        return n != 0;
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
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20168))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20169));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = (int)4T.b("\u00e6", (Object)4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20176)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20177)), (long)l2);
        objectArray2[3] = (int)4T.b("\u00e6", (Object)4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20174)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20175)), (long)l2);
        objectArray2[2] = (int)4T.b("\u00e6", (Object)4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20172)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20173)), (long)l2);
        objectArray2[1] = l3;
        objectArray2[0] = (int)4T.b("\u00e6", (Object)4T.b("\u00e6", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20170)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20171)), (long)l2);
        4T.b("g", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20178)), (long)l2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a.b804821ee8d998c32.a.init(4T.class, 166);
        a = d.a(4555216115864259654L, -5769093668741068278L, MethodHandles.lookup().lookupClass()).a(13738387135767L);
        g = new Object[40];
        h = new String[40];
        4T.b();
        long l = a ^ 0x39FCA91604DDL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -2159174657292420358L;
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
            case 0 -> 41;
            case 1 -> 5;
            case 2 -> 42;
            case 3 -> 50;
            case 4 -> 63;
            case 5 -> 1;
            case 6 -> 2;
            case 7 -> 56;
            case 8 -> 30;
            case 9 -> 15;
            case 10 -> 38;
            case 11 -> 21;
            case 12 -> 34;
            case 13 -> 23;
            case 14 -> 46;
            case 15 -> 51;
            case 16 -> 52;
            case 17 -> 29;
            case 18 -> 31;
            case 19 -> 22;
            case 20 -> 17;
            case 21 -> 24;
            case 22 -> 20;
            case 23 -> 28;
            case 24 -> 16;
            case 25 -> 47;
            case 26 -> 32;
            case 27 -> 58;
            case 28 -> 49;
            case 29 -> 57;
            case 30 -> 25;
            case 31 -> 55;
            case 32 -> 36;
            case 33 -> 9;
            case 34 -> 54;
            case 35 -> 59;
            case 36 -> 11;
            case 37 -> 14;
            case 38 -> 43;
            case 39 -> 60;
            case 40 -> 7;
            case 41 -> 4;
            case 42 -> 18;
            case 43 -> 12;
            case 44 -> 44;
            case 45 -> 10;
            case 46 -> 26;
            case 47 -> 27;
            case 48 -> 62;
            case 49 -> 13;
            case 50 -> 8;
            case 51 -> 40;
            case 52 -> 37;
            case 53 -> 39;
            case 54 -> 6;
            case 55 -> 53;
            case 56 -> 19;
            case 57 -> 48;
            case 58 -> 3;
            case 59 -> 61;
            case 60 -> 33;
            case 61 -> 35;
            case 62 -> 45;
            default -> 0;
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
        4T.h[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11313);
        objectArray[1] = Double.TYPE;
        4T.h[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11314);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11315);
        objectArray[3] = Integer.TYPE;
        4T.h[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11316);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11317);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11318);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11319);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11320);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11321);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11322);
        objectArray[10] = Void.TYPE;
        4T.h[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11323);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11324);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11325);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11326);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11327);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11328);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11329);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11330);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11331);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11332);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11333);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11334);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11335);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11336);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11337);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11338);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11339);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11340);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11341);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11342);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11343);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11344);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11345);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11346);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11347);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11348);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11349);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11350);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11351);
        Object[] objectArray2 = objectArray;
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11352);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 4T.e(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                4T.g[n] = clazz = Class.forName(h[n]);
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
        Field field = 4T.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 4T.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 4T.e(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = 4T.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 4T.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 4T.c(clazz3, string2, clazz2)) != null) {
                    4T.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 4T.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        4T.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11353))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 4T.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20179), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11354)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 4T.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 4T.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 4T.e(l, l2);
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
                clazz3 = 4T.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 4T.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 4T.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        4T.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11355))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 4T.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20180), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 4T.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        4T.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11356))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 4T.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4T.class, 20181), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11357)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11358));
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
            if (c == '\u00e6' || c == 'w' || c == 'j' || c == '\u00d5') {
                field = 4T.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e6' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'w' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'j' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 4T.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'g' ? lookup.findVirtual(clazz, string3, methodType2) : (c == ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4T.class, 2243)) ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11359)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11360)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11361)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 4T.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11362)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11363)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4T.class, 11364)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(4T.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

