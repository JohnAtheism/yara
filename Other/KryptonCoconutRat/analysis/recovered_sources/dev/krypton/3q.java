/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.3T;
import dev.krypton.4a;
import dev.krypton.5r;
import dev.krypton.7N;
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
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 3q {
    public static 3q 4;
    private boolean 1;
    private 5r 9;
    private boolean 0;
    private int 6;
    private int 7;
    private static int 3;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String oFxNZhKJfk = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 3q(long l) {
        l = a ^ l;
        3q.b("c", (Object)this, (boolean)3q.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1923)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17105)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17106)), (long)l);
        3q.b("c", (Object)this, (boolean)3q.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1924)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17107)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17108)), (long)l);
        3q.b("c", (Object)this, (int)3q.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1925)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17109)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17110)), (long)l);
        3q.b("c", (Object)this, (int)3q.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1926)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17111)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17112)), (long)l);
        3q.b("s", (3q)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17113)), (long)l);
    }

    public void 4(Object[] objectArray) {
        int n;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17114))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17115));
                3q.b("c", (Object)this, (boolean)3q.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1927)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17116)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17117)), (long)l);
                int n2 = 3q.7();
                3q.b("c", (Object)this, (boolean)3q.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1928)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17118)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17119)), (long)l);
                n = n2;
                try {
                    try {
                        3q.b("c", (Object)this, (int)3q.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1929)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17120)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17121)), (long)l);
                        3q.b("c", (Object)this, (int)3q.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1930)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17122)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17123)), (long)l);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l2;
                        3q.b("n", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17124)), (long)l);
                        callSite = 3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17125)), (long)l);
                        if (n == 0) break block7;
                        if (3q.b("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17126)), (long)l) == null) break block8;
                    }
                    catch (2Q q) {
                        throw 3q.a(q);
                    }
                    callSite = 3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17127)), (long)l);
                }
                catch (2Q q) {
                    throw 3q.a(q);
                }
            }
            3q.b("n", (Object)3q.b("f", (Object)3q.b("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17128)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17129)), (long)l), (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17130)), (long)l);
        }
        try {
            if (0Z.5() == null) {
                3q.7(++n);
            }
        }
        catch (2Q q) {
            throw 3q.a(q);
        }
    }

    public void 1(Object[] objectArray) {
        block16: {
            int n;
            long l;
            block15: {
                CallSite callSite;
                block14: {
                    block12: {
                        block13: {
                            l = (Long)objectArray[0];
                            l = a ^ l;
                            3q.b("c", (Object)this, (boolean)3q.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1931)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17131)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17132)), (long)l);
                            3q.b("c", (Object)this, (boolean)3q.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1932)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17133)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17134)), (long)l);
                            int n2 = 3q.7();
                            3q.b("c", (Object)this, (int)3q.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1933)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17135)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17136)), (long)l);
                            3q.b("c", (Object)this, (int)3q.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1934)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17137)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17138)), (long)l);
                            n = n2;
                            try {
                                try {
                                    callSite = 3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17139)), (long)l);
                                    if (n == 0) break block12;
                                    if (3q.b("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17140)), (long)l) == null) break block13;
                                }
                                catch (2Q q) {
                                    throw 3q.a(q);
                                }
                                3q.b("n", (Object)3q.b("f", (Object)3q.b("f", (Object)3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17141)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17142)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17143)), (long)l), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17144)), (long)l);
                            }
                            catch (2Q q) {
                                throw 3q.a(q);
                            }
                        }
                        callSite = 3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17145)), (long)l);
                    }
                    try {
                        try {
                            if (n == 0) break block14;
                            if (3q.b("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17146)), (long)l) == null) break block15;
                        }
                        catch (2Q q) {
                            throw 3q.a(q);
                        }
                        callSite = 3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17147)), (long)l);
                    }
                    catch (2Q q) {
                        throw 3q.a(q);
                    }
                }
                3q.b("n", (Object)3q.b("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17148)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17149)), (long)l);
            }
            try {
                int n3 = n;
                if (l < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17150))) {
                    if (n3 != 0) break block16;
                    n3 = 4;
                }
                0Z.7(new String[n3]);
            }
            catch (2Q q) {
                throw 3q.a(q);
            }
        }
    }

    public boolean 9(Object[] objectArray) {
        Object object;
        block6: {
            block8: {
                block7: {
                    long l = (Long)objectArray[0];
                    l = a ^ l;
                    int n = 3q.9();
                    try {
                        try {
                            try {
                                object = 3q.b("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17151)), (long)l);
                                if (n != 0) break block6;
                                if (object != false) break block7;
                            }
                            catch (2Q q) {
                                throw 3q.a(q);
                            }
                            object = 3q.b("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17152)), (long)l);
                            if (n != 0) break block6;
                        }
                        catch (2Q q) {
                            throw 3q.a(q);
                        }
                        if (object <= 0) break block8;
                    }
                    catch (2Q q) {
                        throw 3q.a(q);
                    }
                }
                object = true;
                break block6;
            }
            object = false;
        }
        return (boolean)object;
    }

    @3T
    public void 8(4a a2) {
        block57: {
            Object object;
            3q q;
            long l;
            long l2;
            block56: {
                3q q2;
                block52: {
                    int n;
                    block53: {
                        block55: {
                            3q q3;
                            long l3;
                            block54: {
                                block51: {
                                    Object object2;
                                    block47: {
                                        block48: {
                                            boolean bl;
                                            3q q4;
                                            block49: {
                                                block50: {
                                                    boolean bl2;
                                                    block46: {
                                                        CallSite callSite;
                                                        long l4;
                                                        block45: {
                                                            3q q5;
                                                            long l5;
                                                            block43: {
                                                                block44: {
                                                                    long l6;
                                                                    block42: {
                                                                        long l7 = l2 = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17153));
                                                                        l4 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17154))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17155));
                                                                        l5 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17156))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17157));
                                                                        l = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17158))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17159));
                                                                        l3 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17160))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17161));
                                                                        l6 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17162))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17163));
                                                                        n = 3q.7();
                                                                        try {
                                                                            try {
                                                                                if (3q.b("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17164)), (long)l2) != false && 3q.b("f", (Object)3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17165)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17166)), (long)l2) != null) break block42;
                                                                            }
                                                                            catch (2Q q6) {
                                                                                throw 3q.a(q6);
                                                                            }
                                                                            return;
                                                                        }
                                                                        catch (2Q q7) {
                                                                            throw 3q.a(q7);
                                                                        }
                                                                    }
                                                                    try {
                                                                        try {
                                                                            q5 = this;
                                                                            if (n == 0) break block43;
                                                                            if (3q.b("f", (Object)q5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17167)), (long)l2) != null) break block44;
                                                                        }
                                                                        catch (2Q q8) {
                                                                            throw 3q.a(q8);
                                                                        }
                                                                        Object[] objectArray = new Object[2];
                                                                        objectArray[1] = l6;
                                                                        objectArray[0] = 5r.class;
                                                                        3q.b("c", (Object)this, (5r)((5r)((Object)3q.b("n", (Object)3q.b("f", (Object)3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17168)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17169)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17170)), (long)l2))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17171)), (long)l2);
                                                                    }
                                                                    catch (2Q q9) {
                                                                        throw 3q.a(q9);
                                                                    }
                                                                }
                                                                q5 = this;
                                                            }
                                                            try {
                                                                try {
                                                                    callSite = 3q.b("f", (Object)q5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17172)), (long)l2);
                                                                    if (n == 0) break block45;
                                                                    Object[] objectArray = new Object[1];
                                                                    objectArray[0] = l5;
                                                                    if (3q.b("n", (Object)callSite, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17173)), (long)l2) == false) break block46;
                                                                }
                                                                catch (2Q q10) {
                                                                    throw 3q.a(q10);
                                                                }
                                                                callSite = 3q.b("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17174)), (long)l2);
                                                            }
                                                            catch (2Q q11) {
                                                                throw 3q.a(q11);
                                                            }
                                                        }
                                                        try {
                                                            Object[] objectArray = new Object[1];
                                                            objectArray[0] = l4;
                                                            if (3q.b("n", (Object)callSite, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17175)), (long)l2) != false) {
                                                                3q.b("n", (Object)3q.b("f", (Object)3q.b("f", (Object)3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17176)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17177)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17178)), (long)l2), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17179)), (long)l2);
                                                                return;
                                                            }
                                                        }
                                                        catch (2Q q12) {
                                                            throw 3q.a(q12);
                                                        }
                                                    }
                                                    try {
                                                        bl2 = 3q.b("f", (Object)3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17180)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17181)), (long)l2) != null;
                                                    }
                                                    catch (2Q q13) {
                                                        throw 3q.a(q13);
                                                    }
                                                    boolean bl3 = bl2;
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    object2 = bl3;
                                                                    if (n == 0) break block47;
                                                                    if (!object2) break block48;
                                                                }
                                                                catch (2Q q14) {
                                                                    throw 3q.a(q14);
                                                                }
                                                                q4 = this;
                                                                bl = true;
                                                                if (n == 0) break block49;
                                                            }
                                                            catch (2Q q15) {
                                                                throw 3q.a(q15);
                                                            }
                                                            3q.b("c", (Object)q4, (boolean)bl, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17182)), (long)l2);
                                                            3q.b("n", (Object)3q.b("f", (Object)3q.b("f", (Object)3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17183)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17184)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17185)), (long)l2), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17186)), (long)l2);
                                                            if (3q.b("f", (Object)3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17187)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17188)), (long)l2) == null) break block50;
                                                        }
                                                        catch (2Q q16) {
                                                            throw 3q.a(q16);
                                                        }
                                                        3q.b("n", (Object)3q.b("f", (Object)3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17189)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17190)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17191)), (long)l2);
                                                    }
                                                    catch (2Q q17) {
                                                        throw 3q.a(q17);
                                                    }
                                                }
                                                q4 = this;
                                                bl = false;
                                            }
                                            3q.b("c", (Object)q4, (int)(bl ? 1 : 0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17192)), (long)l2);
                                            return;
                                        }
                                        try {
                                            q2 = this;
                                            if (n == 0) break block51;
                                            object2 = 3q.b("f", (Object)q2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17193)), (long)l2);
                                        }
                                        catch (2Q q18) {
                                            throw 3q.a(q18);
                                        }
                                    }
                                    try {
                                        if (object2) {
                                            3q.b("c", (Object)this, (boolean)3q.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1935)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17194)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17195)), (long)l2);
                                            3q.b("c", (Object)this, (int)3q.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1936)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17196)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17197)), (long)l2);
                                            3q.b("n", (Object)3q.b("f", (Object)3q.b("f", (Object)3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17198)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17199)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17200)), (long)l2), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17201)), (long)l2);
                                            return;
                                        }
                                    }
                                    catch (2Q q19) {
                                        throw 3q.a(q19);
                                    }
                                    q2 = this;
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (n == 0) break block52;
                                                if (3q.b("f", (Object)q2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17202)), (long)l2) <= 0) break block53;
                                            }
                                            catch (2Q q20) {
                                                throw 3q.a(q20);
                                            }
                                            q3 = this;
                                            if (n == 0) break block54;
                                        }
                                        catch (2Q q21) {
                                            throw 3q.a(q21);
                                        }
                                        3q.b("c", (Object)q3, (int)(3q.b("f", (Object)q3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17203)), (long)l2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17204)), (long)l2);
                                        3q.b("n", (Object)3q.b("f", (Object)3q.b("f", (Object)3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17205)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17206)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17207)), (long)l2), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17208)), (long)l2);
                                        if (3q.b("f", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17209)), (long)l2) != false) break block55;
                                    }
                                    catch (2Q q22) {
                                        throw 3q.a(q22);
                                    }
                                    q3 = this;
                                }
                                catch (2Q q23) {
                                    throw 3q.a(q23);
                                }
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l3;
                            3q.b("n", (Object)q3, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17210)), (long)l2);
                        }
                        return;
                    }
                    try {
                        3q.b("n", (Object)3q.b("f", (Object)3q.b("f", (Object)3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17211)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17212)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17213)), (long)l2), (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17214)), (long)l2);
                        3q q24 = this;
                        q = q24;
                        object = 3q.b("f", (Object)q24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17215)), (long)l2) + true;
                        if (n == 0) break block56;
                        3q.b("c", (Object)q, (int)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17216)), (long)l2);
                        q2 = this;
                    }
                    catch (2Q q25) {
                        throw 3q.a(q25);
                    }
                }
                try {
                    if (3q.b("f", (Object)q2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17217)), (long)l2) < 3q.a("j", (int)126, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17218)) ^ l2))) break block57;
                    q = this;
                    object = 0;
                }
                catch (2Q q26) {
                    throw 3q.a(q26);
                }
            }
            3q.b("c", (Object)q, (int)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17219)), (long)l2);
            3q.b("c", (Object)3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17220)), (long)l2), (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17221)), (long)l2);
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            3q.b("n", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17222)), (long)l2);
        }
    }

    private void 3(Object[] objectArray) {
        block11: {
            CallSite callSite;
            long l;
            block10: {
                int n;
                block8: {
                    long l2;
                    block9: {
                        l = (Long)objectArray[0];
                        l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17223))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17224));
                        n = 3q.9();
                        try {
                            try {
                                callSite = 3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17225)), (long)l);
                                if (n != 0) break block8;
                                if (3q.b("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17226)), (long)l) == null) break block9;
                            }
                            catch (2Q q) {
                                throw 3q.a(q);
                            }
                            3q.b("n", (Object)3q.b("f", (Object)3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17227)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17228)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17229)), (long)l);
                        }
                        catch (2Q q) {
                            throw 3q.a(q);
                        }
                    }
                    3q.b("c", (Object)3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17230)), (long)l), (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17231)), (long)l);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    3q.b("n", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17232)), (long)l);
                    callSite = 3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17233)), (long)l);
                }
                try {
                    try {
                        if (n != 0) break block10;
                        if (3q.b("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17234)), (long)l) == null) break block11;
                    }
                    catch (2Q q) {
                        throw 3q.a(q);
                    }
                    callSite = 3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17235)), (long)l);
                }
                catch (2Q q) {
                    throw 3q.a(q);
                }
            }
            3q.b("n", (Object)3q.b("f", (Object)3q.b("f", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17236)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17237)), (long)l), (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17238)), (long)l);
        }
    }

    private void 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        7N n = (7N)((Object)3q.b("f", (Object)3q.b("f", (Object)3q.b("\u00ef", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17239)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17240)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17241)), (long)l));
        n.setTimesPressed(n.getTimesPressed() + 1);
    }

    public static void 7(int n) {
        3 = n;
    }

    public static int 9() {
        return 3;
    }

    public static int 7() {
        int n = 3q.9();
        if (n == 0) {
            return 122;
        }
        return 0;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                3q.a = dev.krypton.d.a(7776572164543123499L, 2446094407520023274L, MethodHandles.lookup().lookupClass()).a(228483168955064L);
                3q.e = new Object[40];
                3q.f = new String[40];
                3q.a();
                3q.d = new HashMap<K, V>(13);
                var0 = 3q.a ^ 41385966751133L;
                3q.7(0);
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
                var8_3 = new long[5];
                var5_4 = 0;
                var6_5 = "\u00ef\u00c8[\u00d4\u00fd'\u00dcy\u00a6\u00feY\u00f9\u0095\u00c1\u00f51\u00c4\u0005\u00eb\u00d5\u00e7\u00eaPc";
                var7_6 = "\u00ef\u00c8[\u00d4\u00fd'\u00dcy\u00a6\u00feY\u00f9\u0095\u00c1\u00f51\u00c4\u0005\u00eb\u00d5\u00e7\u00eaPc".length();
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
lbl30:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = "|H\u00bf\u00d8\u008e\u0087\u00cb\"U%s\u00ab\u0006_\u0002'";
                    var7_6 = "|H\u00bf\u00d8\u008e\u0087\u00cb\"U%s\u00ab\u0006_\u0002'".length();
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
lbl43:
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
lbl56:
                // 1 sources

                ** continue;
            }
        }
        3q.b = var8_3;
        3q.c = new Integer[5];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17242))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1937));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9482)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9483)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9484), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1938))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1939))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1940))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3q.class, 1941));
            3q.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 3q.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9485)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9486)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9487)) + methodType.toString(), exception);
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
            case 0 -> 14;
            case 1 -> 0;
            case 2 -> 33;
            case 3 -> 5;
            case 4 -> 11;
            case 5 -> 58;
            case 6 -> 1;
            case 7 -> 55;
            case 8 -> 26;
            case 9 -> 12;
            case 10 -> 3;
            case 11 -> 36;
            case 12 -> 60;
            case 13 -> 15;
            case 14 -> 19;
            case 15 -> 32;
            case 16 -> 7;
            case 17 -> 28;
            case 18 -> 24;
            case 19 -> 34;
            case 20 -> 25;
            case 21 -> 59;
            case 22 -> 56;
            case 23 -> 39;
            case 24 -> 54;
            case 25 -> 45;
            case 26 -> 47;
            case 27 -> 4;
            case 28 -> 43;
            case 29 -> 57;
            case 30 -> 16;
            case 31 -> 48;
            case 32 -> 51;
            case 33 -> 23;
            case 34 -> 37;
            case 35 -> 50;
            case 36 -> 20;
            case 37 -> 9;
            case 38 -> 10;
            case 39 -> 27;
            case 40 -> 21;
            case 41 -> 63;
            case 42 -> 31;
            case 43 -> 17;
            case 44 -> 61;
            case 45 -> 13;
            case 46 -> 2;
            case 47 -> 44;
            case 48 -> 38;
            case 49 -> 22;
            case 50 -> 29;
            case 51 -> 46;
            case 52 -> 52;
            case 53 -> 53;
            case 54 -> 42;
            case 55 -> 49;
            case 56 -> 8;
            case 57 -> 35;
            case 58 -> 30;
            case 59 -> 62;
            case 60 -> 6;
            case 61 -> 40;
            case 62 -> 41;
            default -> 18;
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
        3q.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9488);
        objectArray[1] = Integer.TYPE;
        3q.f[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9489);
        objectArray[2] = Boolean.TYPE;
        3q.f[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9490);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9491);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9492);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9493);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9494);
        objectArray[7] = Void.TYPE;
        3q.f[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9495);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9496);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9497);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9498);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9499);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9500);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9501);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9502);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9503);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9504);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9505);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9506);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9507);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9508);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9509);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9510);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9511);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9512);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9513);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9514);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9515);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9516);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9517);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9518);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9519);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9520);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9521);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9522);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9523);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9524);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9525);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9526);
        Object[] objectArray2 = objectArray;
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9527);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 3q.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                3q.e[n] = clazz = Class.forName(f[n]);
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
        Field field = 3q.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 3q.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 3q.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 3q.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 3q.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 3q.a(clazz3, string2, clazz2)) != null) {
                    3q.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 3q.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        3q.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9528))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 3q.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17243), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9529)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 3q.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 3q.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 3q.a(l, l2);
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
                clazz3 = 3q.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 3q.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 3q.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        3q.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9530))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 3q.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17244), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 3q.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        3q.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9531))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 3q.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3q.class, 17245), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9532)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9533));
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
            if (c == 'f' || c == 'c' || c == '\u00ef' || c == 's') {
                field = 3q.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'f' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ef' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 3q.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'n' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'B' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9534)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9535)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9536)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 3q.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9537)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9538)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3q.class, 9539)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(3q.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(3q.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

