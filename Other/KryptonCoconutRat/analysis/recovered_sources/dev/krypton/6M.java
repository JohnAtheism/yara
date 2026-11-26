/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.1;
import dev.krypton.2Q;
import dev.krypton.2m;
import dev.krypton.3T;
import dev.krypton.4C;
import dev.krypton.4X;
import dev.krypton.4a;
import dev.krypton.4j;
import dev.krypton.5u;
import dev.krypton.66;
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
public class 6M
extends 5u {
    private 4C 1;
    private 4X 9;
    private 4j 0;
    private 4X 9O;
    private boolean 8;
    private boolean 3;
    private int 5;
    private int 4;
    private int 6;
    private int 85;
    private 66 2;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String ZNorPJXwyr = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6M(long l, short s) {
        long l2 = (l << 16 | (long)s << 48 >>> 48) ^ b;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35559))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35560));
        super(l3);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @3T
    public void 2(4a a2) {
        block76: {
            6M m;
            long l;
            long l2;
            block84: {
                0Z[] zArray;
                long l3;
                long l4;
                block82: {
                    block83: {
                        block81: {
                            CallSite callSite;
                            long l5;
                            block79: {
                                block80: {
                                    block77: {
                                        long l6;
                                        block78: {
                                            6M m2;
                                            block75: {
                                                block71: {
                                                    block72: {
                                                        block73: {
                                                            long l7;
                                                            long l8;
                                                            long l9;
                                                            block69: {
                                                                block70: {
                                                                    block67: {
                                                                        block68: {
                                                                            long l10 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35561));
                                                                            l = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35562))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35563));
                                                                            l9 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35564))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35565));
                                                                            l8 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35566))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35567));
                                                                            l4 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35568))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35569));
                                                                            l6 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35570))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35571));
                                                                            l3 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35572))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35573));
                                                                            l5 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35574))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35575));
                                                                            l7 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35576))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35577));
                                                                            zArray = dev.krypton.1.6();
                                                                            try {
                                                                                try {
                                                                                    m2 = this;
                                                                                    if (zArray == null) break block67;
                                                                                    if (6M.c("t", (Object)6M.c("t", (Object)m2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35578)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35579)), (long)l2) == null) break block68;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 6M.a(q);
                                                                                }
                                                                                return;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 6M.a(q);
                                                                            }
                                                                        }
                                                                        m2 = this;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            if (zArray == null) break block69;
                                                                            if (6M.c("t", (Object)m2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35580)), (long)l2) <= 0) break block70;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 6M.a(q);
                                                                        }
                                                                        6M m3 = this;
                                                                        6M.c("\u00c0", (Object)m3, (int)(6M.c("t", (Object)m3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35581)), (long)l2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35582)), (long)l2);
                                                                        return;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 6M.a(q);
                                                                    }
                                                                }
                                                                m2 = this;
                                                            }
                                                            try {
                                                                block74: {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                if (zArray == null) break block71;
                                                                                                if (6M.c("t", (Object)6M.c("t", (Object)m2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35583)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35584)), (long)l2) == null) break block72;
                                                                                            }
                                                                                            catch (2Q q) {
                                                                                                throw 6M.a(q);
                                                                                            }
                                                                                            m2 = this;
                                                                                            if (zArray == null) break block71;
                                                                                        }
                                                                                        catch (2Q q) {
                                                                                            throw 6M.a(q);
                                                                                        }
                                                                                        Object[] objectArray = new Object[1];
                                                                                        objectArray[0] = l7;
                                                                                        Object[] objectArray2 = new Object[2];
                                                                                        objectArray2[1] = l8;
                                                                                        objectArray2[0] = (int)6M.c("\u00c4", (Object)6M.c("t", (Object)m2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35585)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35586)), (long)l2);
                                                                                        if (6M.c("H", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35587)), (long)l2) == false) break block72;
                                                                                    }
                                                                                    catch (2Q q) {
                                                                                        throw 6M.a(q);
                                                                                    }
                                                                                    m2 = this;
                                                                                    if (zArray == null) break block73;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 6M.a(q);
                                                                                }
                                                                                Object[] objectArray = new Object[1];
                                                                                objectArray[0] = l9;
                                                                                if (6M.c("\u00c4", (Object)6M.c("t", (Object)m2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35588)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35589)), (long)l2) != false) break block74;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 6M.a(q);
                                                                            }
                                                                            m2 = this;
                                                                            if (zArray == null) break block71;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 6M.a(q);
                                                                        }
                                                                        if (6M.c("\u00c4", (Object)6M.c("t", (Object)6M.c("t", (Object)m2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35590)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35591)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35592)), (long)l2) == false) break block72;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 6M.a(q);
                                                                    }
                                                                }
                                                                m2 = this;
                                                            }
                                                            catch (2Q q) {
                                                                throw 6M.a(q);
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if (zArray == null) break block71;
                                                                                        if (6M.c("\u00c4", (Object)6M.c("\u00c4", (Object)6M.c("t", (Object)6M.c("t", (Object)m2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35593)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35594)), (long)l2), (Object)6M.c("v", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35595)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35596)), (long)l2), (Object)6M.c("v", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35597)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35598)), (long)l2) == false) break block72;
                                                                                    }
                                                                                    catch (2Q q) {
                                                                                        throw 6M.a(q);
                                                                                    }
                                                                                    m2 = this;
                                                                                    if (zArray == null) break block71;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 6M.a(q);
                                                                                }
                                                                                if (6M.c("\u00c4", (Object)6M.c("\u00c4", (Object)6M.c("\u00c4", (Object)6M.c("t", (Object)6M.c("t", (Object)m2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35599)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35600)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35601)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35602)), (long)l2), (Object)6M.c("v", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35603)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35604)), (long)l2) != false) break block72;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 6M.a(q);
                                                                            }
                                                                            m2 = this;
                                                                            if (zArray == null) break block71;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 6M.a(q);
                                                                        }
                                                                        if (6M.c("\u00c4", (Object)6M.c("\u00c4", (Object)6M.c("\u00c4", (Object)6M.c("\u00c4", (Object)6M.c("t", (Object)6M.c("t", (Object)m2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35605)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35606)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35607)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35608)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35609)), (long)l2), (Object)6M.c("v", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35610)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35611)), (long)l2) != false) break block72;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 6M.a(q);
                                                                    }
                                                                    m2 = this;
                                                                    if (zArray == null) break block71;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 6M.a(q);
                                                                }
                                                                if (6M.c("\u00c4", (Object)6M.c("\u00c4", (Object)6M.c("t", (Object)6M.c("t", (Object)m2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35612)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35613)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35614)), (long)l2), (Object)6M.c("v", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35615)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35616)), (long)l2) != null) break block72;
                                                            }
                                                            catch (2Q q) {
                                                                throw 6M.a(q);
                                                            }
                                                            6M.c("\u00c0", (Object)this, (boolean)6M.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6M.class, 4067)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35617)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35618)), (long)l2);
                                                        }
                                                        catch (2Q q) {
                                                            throw 6M.a(q);
                                                        }
                                                    }
                                                    m2 = this;
                                                }
                                                try {
                                                    try {
                                                        if (zArray == null) break block75;
                                                        if (6M.c("t", (Object)m2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35619)), (long)l2) == false) break block76;
                                                    }
                                                    catch (2Q q) {
                                                        throw 6M.a(q);
                                                    }
                                                    m2 = this;
                                                }
                                                catch (2Q q) {
                                                    throw 6M.a(q);
                                                }
                                            }
                                            try {
                                                try {
                                                    callSite = 6M.c("t", (Object)m2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35620)), (long)l2);
                                                    if (zArray == null) break block77;
                                                    if (callSite != -1) break block78;
                                                }
                                                catch (2Q q) {
                                                    throw 6M.a(q);
                                                }
                                                6M.c("\u00c0", (Object)this, (int)6M.c("\u00c4", (Object)6M.c("\u00c4", (Object)6M.c("t", (Object)6M.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35621)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35622)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35623)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35624)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35625)), (long)l2);
                                            }
                                            catch (2Q q) {
                                                throw 6M.a(q);
                                            }
                                        }
                                        Object[] objectArray = new Object[2];
                                        objectArray[1] = l6;
                                        objectArray[0] = 6M.c("v", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35626)), (long)l2);
                                        callSite = 6M.c("H", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35627)), (long)l2);
                                    }
                                    try {
                                        try {
                                            if (zArray == null) break block79;
                                            if (callSite != false) break block80;
                                        }
                                        catch (2Q q) {
                                            throw 6M.a(q);
                                        }
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l;
                                        6M.c("\u00c4", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35628)), (long)l2);
                                        return;
                                    }
                                    catch (2Q q) {
                                        throw 6M.a(q);
                                    }
                                }
                                try {
                                    m = this;
                                    if (zArray == null) break block81;
                                    callSite = 6M.c("t", (Object)m, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35629)), (long)l2);
                                }
                                catch (2Q q) {
                                    throw 6M.a(q);
                                }
                            }
                            try {
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l5;
                                if (callSite < 6M.c("\u00c4", (Object)6M.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35630)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35631)), (long)l2)) {
                                    6M m4 = this;
                                    6M.c("\u00c0", (Object)m4, (int)(6M.c("t", (Object)m4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35632)), (long)l2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35633)), (long)l2);
                                    return;
                                }
                            }
                            catch (2Q q) {
                                throw 6M.a(q);
                            }
                            m = this;
                        }
                        try {
                            try {
                                if (zArray == null) break block82;
                                if (6M.c("t", (Object)m, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35634)), (long)l2) != false) break block83;
                            }
                            catch (2Q q) {
                                throw 6M.a(q);
                            }
                            6M.c("\u00c4", (Object)6M.c("t", (Object)6M.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35635)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35636)), (long)l2), (Object)6M.c("t", (Object)6M.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35637)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35638)), (long)l2), (Object)6M.c("v", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35639)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35640)), (long)l2);
                            6M.c("\u00c0", (Object)this, (boolean)6M.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6M.class, 4068)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35641)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35642)), (long)l2);
                        }
                        catch (2Q q) {
                            throw 6M.a(q);
                        }
                    }
                    m = this;
                }
                try {
                    block85: {
                        try {
                            try {
                                if (zArray == null) break block84;
                                if (6M.c("\u00c4", (Object)6M.c("t", (Object)m, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35643)), (long)l2), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35644)), (long)l2) == false) break block85;
                            }
                            catch (2Q q) {
                                throw 6M.a(q);
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l3;
                            6M.c("\u00c4", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35645)), (long)l2);
                            if (zArray != null) break block76;
                        }
                        catch (2Q q) {
                            throw 6M.a(q);
                        }
                    }
                    m = this;
                }
                catch (2Q q) {
                    throw 6M.a(q);
                }
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            6M.c("\u00c4", (Object)m, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35646)), (long)l2);
        }
    }

    private void 6K(Object[] objectArray) {
        6M m;
        long l;
        long l2;
        block4: {
            6M m2;
            long l3;
            long l4;
            long l5;
            block5: {
                block6: {
                    l2 = (Long)objectArray[0];
                    long l6 = l2 = b ^ l2;
                    l = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35647))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35648));
                    l5 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35649))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35650));
                    long l7 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35651))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35652));
                    0Z[] zArray = dev.krypton.1.6();
                    try {
                        try {
                            m = this;
                            if (zArray == null) break block4;
                            l4 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35653);
                            l3 = l2;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35654)) <= l2) break block5;
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l7;
                            if (6M.c("t", (Object)m, (long)l4, (long)l3) >= 6M.c("\u00c4", (Object)6M.c("t", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35655)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35656)), (long)l2)) break block6;
                        }
                        catch (2Q q) {
                            throw 6M.a(q);
                        }
                        6M m3 = this;
                        6M.c("\u00c0", (Object)m3, (int)(6M.c("t", (Object)m3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35657)), (long)l2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35658)), (long)l2);
                        return;
                    }
                    catch (2Q q) {
                        throw 6M.a(q);
                    }
                }
                m2 = this;
                l4 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35659);
                l3 = l2;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = (int)6M.c("t", (Object)m2, (long)l4, (long)l3);
            objectArray3[0] = l5;
            6M.c("H", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35660)), (long)l2);
            m = this;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        6M.c("\u00c4", (Object)m, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35661)), (long)l2);
    }

    private void 6t(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        6M.c("\u00c0", (Object)this, (int)6M.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6M.class, 4069)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35662)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35663)), (long)l);
        6M.c("\u00c0", (Object)this, (int)6M.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6M.class, 4070)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35664)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35665)), (long)l);
        6M.c("\u00c0", (Object)this, (int)6M.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6M.class, 4071)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35666)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35667)), (long)l);
        6M.c("\u00c0", (Object)this, (int)6M.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6M.class, 4072)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35668)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35669)), (long)l);
        6M.c("\u00c0", (Object)this, (boolean)6M.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6M.class, 4073)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35670)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35671)), (long)l);
        6M.c("\u00c0", (Object)this, (boolean)6M.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6M.class, 4074)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35672)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35673)), (long)l);
    }

    @3T
    public void 1(2m m) {
        6M m2;
        long l;
        block7: {
            block8: {
                l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35674));
                0Z[] zArray = dev.krypton.1.6();
                try {
                    try {
                        m2 = this;
                        if (zArray == null) break block7;
                        if (6M.c("\u00c4", (Object)6M.c("\u00c4", (Object)6M.c("t", (Object)6M.c("t", (Object)m2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35675)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35676)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35677)), (long)l), (Object)6M.c("v", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35678)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35679)), (long)l) == false) break block8;
                    }
                    catch (2Q q) {
                        throw 6M.a(q);
                    }
                    6M.c("\u00c0", (Object)this, (boolean)6M.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6M.class, 4075)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35680)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35681)), (long)l);
                }
                catch (2Q q) {
                    throw 6M.a(q);
                }
            }
            m2 = this;
        }
        try {
            if (6M.c("t", (Object)m2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35682)), (long)l) > 0) {
                6M.c("\u00c4", (Object)m, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35683)), (long)l);
            }
        }
        catch (2Q q) {
            throw 6M.a(q);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(6M.class, 134);
                6M.b = dev.krypton.d.a(-6519412202482100061L, -4969383576239701012L, MethodHandles.lookup().lookupClass()).a(22371945089192L);
                6M.i = new Object[97];
                6M.j = new String[97];
                6M.b();
                6M.e = new HashMap<K, V>(13);
                var0 = 6M.b ^ 112501997120579L;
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
                var8_3 = new long[11];
                var5_4 = 0;
                var6_5 = "\u009e\u00bc\u00b5y_\u00bd-\u0098\u00e5D\u001aC0s$\u0012*t\u00e0P\u00c9\u0015\u0086\u0016\u0015MF\u00a3\u001dL$\u00ee\u00c7xg\u00b6M\u0004\u00c6p>\u00ef\u00f6\u00f2\u0085J\u00af\f\u00f4\u00d7h\u00b3\u00a2\u0093\u0002\u0085\u001c<)\u0014C@\u00f3\u00d8-\u00b5/\u00eaF\u00c6\u00fa\u00bf";
                var7_6 = "\u009e\u00bc\u00b5y_\u00bd-\u0098\u00e5D\u001aC0s$\u0012*t\u00e0P\u00c9\u0015\u0086\u0016\u0015MF\u00a3\u001dL$\u00ee\u00c7xg\u00b6M\u0004\u00c6p>\u00ef\u00f6\u00f2\u0085J\u00af\f\u00f4\u00d7h\u00b3\u00a2\u0093\u0002\u0085\u001c<)\u0014C@\u00f3\u00d8-\u00b5/\u00eaF\u00c6\u00fa\u00bf".length();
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
                    var6_5 = "V\u00d4\u00ec^}\u00e6\u00ea\u00b7Zla\u0094\u00a7U\u00a8\u009c";
                    var7_6 = "V\u00d4\u00ec^}\u00e6\u00ea\u00b7Zla\u0094\u00a7U\u00a8\u009c".length();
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
        6M.c = var8_3;
        6M.d = new Integer[11];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35684))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6M.class, 4076));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21125)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21126)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21127), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6M.class, 4077))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6M.class, 4078))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6M.class, 4079))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6M.class, 4080));
            6M.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 6M.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21128)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21129)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21130)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 62;
            case 1 -> 20;
            case 2 -> 18;
            case 3 -> 55;
            case 4 -> 26;
            case 5 -> 37;
            case 6 -> 25;
            case 7 -> 54;
            case 8 -> 22;
            case 9 -> 41;
            case 10 -> 8;
            case 11 -> 34;
            case 12 -> 50;
            case 13 -> 1;
            case 14 -> 59;
            case 15 -> 6;
            case 16 -> 33;
            case 17 -> 57;
            case 18 -> 17;
            case 19 -> 58;
            case 20 -> 11;
            case 21 -> 60;
            case 22 -> 32;
            case 23 -> 46;
            case 24 -> 7;
            case 25 -> 24;
            case 26 -> 13;
            case 27 -> 19;
            case 28 -> 28;
            case 29 -> 39;
            case 30 -> 63;
            case 31 -> 35;
            case 32 -> 10;
            case 33 -> 38;
            case 34 -> 47;
            case 35 -> 30;
            case 36 -> 2;
            case 37 -> 15;
            case 38 -> 43;
            case 39 -> 4;
            case 40 -> 29;
            case 41 -> 3;
            case 42 -> 49;
            case 43 -> 45;
            case 44 -> 51;
            case 45 -> 44;
            case 46 -> 48;
            case 47 -> 31;
            case 48 -> 23;
            case 49 -> 9;
            case 50 -> 42;
            case 51 -> 53;
            case 52 -> 12;
            case 53 -> 21;
            case 54 -> 0;
            case 55 -> 56;
            case 56 -> 5;
            case 57 -> 61;
            case 58 -> 27;
            case 59 -> 40;
            case 60 -> 14;
            case 61 -> 52;
            case 62 -> 36;
            default -> 16;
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
        6M.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21131);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21132);
        objectArray[2] = Void.TYPE;
        6M.j[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21133);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21134);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21135);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21136);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21137);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21138);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21139);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21140);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21141);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21142);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21143);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21144);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21145);
        objectArray[15] = Boolean.TYPE;
        6M.j[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21146);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21147);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21148);
        objectArray[18] = Integer.TYPE;
        6M.j[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21149);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21150);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21151);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21152);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21153);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21154);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21155);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21156);
        objectArray[26] = Long.TYPE;
        6M.j[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21157);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21158);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21159);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21160);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21161);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21162);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21163);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21164);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21165);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21166);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21167);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21168);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21169);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21170);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21171);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21172);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21173);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21174);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21175);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21176);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21177);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21178);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21179);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21180);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21181);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21182);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21183);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21184);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21185);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21186);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21187);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21188);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21189);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21190);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21191);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21192);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21193);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21194);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21195);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21196);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21197);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21198);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21199);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21200);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21201);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21202);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21203);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21204);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21205);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21206);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21207);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21208);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21209);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21210);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21211);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21212);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21213);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21214);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21215);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21216);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21217);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21218);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21219);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21220);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21221);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21222);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21223);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21224);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21225);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21226);
        Object[] objectArray2 = objectArray;
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21227);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 6M.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                6M.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 6M.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 6M.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 6M.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 6M.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6M.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6M.c(clazz3, string2, clazz2)) != null) {
                    6M.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6M.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6M.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21228))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6M.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35685), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21229)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 6M.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 6M.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 6M.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = 6M.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 6M.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6M.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        6M.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21230))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6M.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35686), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6M.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6M.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21231))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6M.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6M.class, 35687), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21232)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21233));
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
            if (c == 't' || c == '\u00c0' || c == 'v' || c == '\u00f8') {
                field = 6M.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'v' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6M.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c4' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'H' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21234)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21235)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21236)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 6M.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21237)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21238)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6M.class, 21239)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6M.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(6M.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

