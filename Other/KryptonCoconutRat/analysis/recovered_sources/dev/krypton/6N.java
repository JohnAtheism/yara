/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.1;
import dev.krypton.24;
import dev.krypton.2Q;
import dev.krypton.3T;
import dev.krypton.4C;
import dev.krypton.4X;
import dev.krypton.4a;
import dev.krypton.4j;
import dev.krypton.5u;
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
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1792;
import net.minecraft.class_1799;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 6N
extends 5u {
    private 4C 4;
    private 4X 2;
    private 4j 1;
    private 4X 8;
    private 4j 6;
    private boolean 4J;
    private boolean 3;
    private int 5;
    private int 85;
    private int 9;
    private int 0;
    private class_1799 49;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String mOmJrFMVbq = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6N(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35688))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35689));
        super(l2);
        6N.c("A", (Object)this, (boolean)6N.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6N.class, 4081)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35690)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35691)), (long)l);
        6N.c("A", (Object)this, (boolean)6N.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6N.class, 4082)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35692)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35693)), (long)l);
        6N.c("A", (Object)this, (int)6N.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6N.class, 4083)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35694)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35695)), (long)l);
        6N.c("A", (Object)this, (int)6N.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6N.class, 4084)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35696)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35697)), (long)l);
        6N.c("A", (Object)this, (int)6N.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6N.class, 4085)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35698)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35699)), (long)l);
        6N.c("A", (Object)this, (int)6N.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6N.class, 4086)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35700)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35701)), (long)l);
        6N.c("A", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35702)), (long)l);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @3T
    public void 0(24 var1_1) {
        block8: {
            24 v0;
            long l;
            block7: {
                l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35703));
                long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35704))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35705));
                0Z[] zArray = dev.krypton.1.6();
                try {
                    try {
                        v0 = var1_1;
                        if (zArray == null) break block7;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        if (6N.c("X", (Object)6N.c("\u00f5", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35706)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35707)), (long)l) != 6N.c("X", (Object)6N.c("\u00f5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35708)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35709)), (long)l)) break block8;
                    }
                    catch (2Q q) {
                        throw 6N.a(q);
                    }
                    v0 = var1_1;
                }
                catch (2Q q) {
                    throw 6N.a(q);
                }
            }
            try {
                if (6N.c("\u00f5", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35710)), (long)l) == true) {
                    6N.c("A", (Object)this, (boolean)6N.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6N.class, 4087)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35711)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35712)), (long)l);
                }
            }
            catch (2Q q) {
                throw 6N.a(q);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @3T
    public void 7(4a a2) {
        6N n;
        long l;
        long l2;
        block76: {
            CallSite callSite;
            long l3;
            block75: {
                0Z[] zArray;
                block69: {
                    block70: {
                        CallSite callSite2;
                        long l4;
                        block73: {
                            block74: {
                                block71: {
                                    block72: {
                                        block68: {
                                            CallSite callSite3;
                                            long l5;
                                            block66: {
                                                block67: {
                                                    block64: {
                                                        long l6;
                                                        block65: {
                                                            6N n2;
                                                            block62: {
                                                                block63: {
                                                                    block60: {
                                                                        block61: {
                                                                            block58: {
                                                                                block59: {
                                                                                    block57: {
                                                                                        block56: {
                                                                                            long l7 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35713));
                                                                                            l4 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35714))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35715));
                                                                                            l3 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35716))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35717));
                                                                                            l6 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35718))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35719));
                                                                                            l5 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35720))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35721));
                                                                                            l = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35722))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35723));
                                                                                            zArray = dev.krypton.1.6();
                                                                                            try {
                                                                                                try {
                                                                                                    n2 = this;
                                                                                                    if (zArray == null) break block56;
                                                                                                    if (6N.c("\u00f5", (Object)6N.c("\u00f5", (Object)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35724)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35725)), (long)l2) != null) return;
                                                                                                }
                                                                                                catch (2Q q) {
                                                                                                    throw 6N.a(q);
                                                                                                }
                                                                                                n2 = this;
                                                                                            }
                                                                                            catch (2Q q) {
                                                                                                throw 6N.a(q);
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                if (zArray == null) break block57;
                                                                                                if (6N.c("\u00f5", (Object)6N.c("\u00f5", (Object)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35726)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35727)), (long)l2) == null) return;
                                                                                            }
                                                                                            catch (2Q q) {
                                                                                                throw 6N.a(q);
                                                                                            }
                                                                                            n2 = this;
                                                                                        }
                                                                                        catch (2Q q) {
                                                                                            throw 6N.a(q);
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            if (zArray == null) break block58;
                                                                                            if (6N.c("\u00f5", (Object)6N.c("\u00f5", (Object)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35728)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35729)), (long)l2) != null) break block59;
                                                                                            return;
                                                                                        }
                                                                                        catch (2Q q) {
                                                                                            throw 6N.a(q);
                                                                                        }
                                                                                    }
                                                                                    catch (2Q q) {
                                                                                        throw 6N.a(q);
                                                                                    }
                                                                                }
                                                                                n2 = this;
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    if (zArray == null) break block60;
                                                                                    if (6N.c("\u00f5", (Object)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35730)), (long)l2) <= 0) break block61;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 6N.a(q);
                                                                                }
                                                                                6N n3 = this;
                                                                                6N.c("A", (Object)n3, (int)(6N.c("\u00f5", (Object)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35731)), (long)l2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35732)), (long)l2);
                                                                                return;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 6N.a(q);
                                                                            }
                                                                        }
                                                                        n2 = this;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            if (zArray == null) break block62;
                                                                            if (6N.c("\u00f5", (Object)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35733)), (long)l2) != false) break block63;
                                                                            return;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 6N.a(q);
                                                                        }
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 6N.a(q);
                                                                    }
                                                                }
                                                                n2 = this;
                                                            }
                                                            try {
                                                                try {
                                                                    callSite3 = 6N.c("\u00f5", (Object)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35734)), (long)l2);
                                                                    if (zArray == null) break block64;
                                                                    if (callSite3 != -1) break block65;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 6N.a(q);
                                                                }
                                                                6N.c("A", (Object)this, (int)6N.c("X", (Object)6N.c("X", (Object)6N.c("\u00f5", (Object)6N.c("\u00f5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35735)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35736)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35737)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35738)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35739)), (long)l2);
                                                                6N.c("A", (Object)this, (class_1799)6N.c("X", (Object)6N.c("\u00f5", (Object)6N.c("\u00f5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35740)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35741)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35742)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35743)), (long)l2);
                                                            }
                                                            catch (2Q q) {
                                                                throw 6N.a(q);
                                                            }
                                                        }
                                                        Object[] objectArray = new Object[2];
                                                        objectArray[1] = l6;
                                                        objectArray[0] = 6N.c("\u00cd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35744)), (long)l2);
                                                        callSite3 = 6N.c("\u00d6", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35745)), (long)l2);
                                                    }
                                                    try {
                                                        try {
                                                            if (zArray == null) break block66;
                                                            if (callSite3 != false) break block67;
                                                        }
                                                        catch (2Q q) {
                                                            throw 6N.a(q);
                                                        }
                                                        Object[] objectArray = new Object[1];
                                                        objectArray[0] = l4;
                                                        6N.c("X", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35746)), (long)l2);
                                                        return;
                                                    }
                                                    catch (2Q q) {
                                                        throw 6N.a(q);
                                                    }
                                                }
                                                try {
                                                    n = this;
                                                    if (zArray == null) break block68;
                                                    callSite3 = 6N.c("\u00f5", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35747)), (long)l2);
                                                }
                                                catch (2Q q) {
                                                    throw 6N.a(q);
                                                }
                                            }
                                            try {
                                                Object[] objectArray = new Object[1];
                                                objectArray[0] = l5;
                                                if (callSite3 < 6N.c("X", (Object)6N.c("\u00f5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35748)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35749)), (long)l2)) {
                                                    6N n4 = this;
                                                    6N.c("A", (Object)n4, (int)(6N.c("\u00f5", (Object)n4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35750)), (long)l2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35751)), (long)l2);
                                                    return;
                                                }
                                            }
                                            catch (2Q q) {
                                                throw 6N.a(q);
                                            }
                                            n = this;
                                        }
                                        try {
                                            if (zArray == null) break block69;
                                            if (6N.c("\u00f5", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35752)), (long)l2) != false) break block70;
                                        }
                                        catch (2Q q) {
                                            throw 6N.a(q);
                                        }
                                        CallSite callSite4 = 6N.c("X", (Object)6N.c("\u00f5", (Object)6N.c("\u00f5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35753)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35754)), (long)l2), (Object)6N.c("\u00f5", (Object)6N.c("\u00f5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35755)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35756)), (long)l2), (Object)6N.c("\u00cd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35757)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35758)), (long)l2);
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (zArray == null) break block71;
                                                                if (6N.c("X", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35759)), (long)l2) == false) break block72;
                                                            }
                                                            catch (2Q q) {
                                                                throw 6N.a(q);
                                                            }
                                                            callSite2 = 6N.c("X", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35760)), (long)l2);
                                                            if (zArray == null) break block73;
                                                        }
                                                        catch (2Q q) {
                                                            throw 6N.a(q);
                                                        }
                                                        if (callSite2 == false) break block72;
                                                    }
                                                    catch (2Q q) {
                                                        throw 6N.a(q);
                                                    }
                                                    callSite = 6N.c("\u00f5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35761)), (long)l2);
                                                    if (zArray == null) break block74;
                                                }
                                                catch (2Q q) {
                                                    throw 6N.a(q);
                                                }
                                                if (6N.c("X", (Object)callSite, (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35762)), (long)l2) != false) break block72;
                                            }
                                            catch (2Q q) {
                                                throw 6N.a(q);
                                            }
                                            6N.c("X", (Object)6N.c("\u00f5", (Object)6N.c("\u00f5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35763)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35764)), (long)l2), (Object)6N.c("\u00cd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35765)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35766)), (long)l2);
                                        }
                                        catch (2Q q) {
                                            throw 6N.a(q);
                                        }
                                    }
                                    6N.c("A", (Object)this, (boolean)6N.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6N.class, 4088)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35767)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35768)), (long)l2);
                                }
                                callSite = 6N.c("\u00f5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35769)), (long)l2);
                            }
                            try {
                                if (zArray == null) break block75;
                                callSite2 = 6N.c("X", (Object)callSite, (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35770)), (long)l2);
                            }
                            catch (2Q q) {
                                throw 6N.a(q);
                            }
                        }
                        try {
                            if (callSite2 == false) {
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l4;
                                6N.c("X", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35771)), (long)l2);
                            }
                        }
                        catch (2Q q) {
                            throw 6N.a(q);
                        }
                    }
                    n = this;
                }
                try {
                    if (zArray == null) break block76;
                    callSite = 6N.c("\u00f5", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35772)), (long)l2);
                }
                catch (2Q q) {
                    throw 6N.a(q);
                }
            }
            try {
                if (6N.c("X", (Object)callSite, (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35773)), (long)l2) == false) return;
                n = this;
            }
            catch (2Q q) {
                throw 6N.a(q);
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        6N.c("X", (Object)n, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35774)), (long)l2);
    }

    /*
     * Unable to fully structure code
     */
    private void 15(Object[] var1_1) {
        block21: {
            block22: {
                block20: {
                    block18: {
                        block16: {
                            block17: {
                                var2_2 = (Long)var1_1[0];
                                v0 = var2_2 = 6N.b ^ var2_2;
                                var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35775))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35776));
                                var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35777))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35778));
                                var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35779))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35780));
                                var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35781))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35782));
                                var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35783))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35784));
                                var14_8 = dev.krypton.1.6();
                                try {
                                    try {
                                        v1 = this;
                                        if (var14_8 == null) break block16;
                                        v2 = new Object[1];
                                        v2[0] = var10_6;
                                        if (6N.c("\u00f5", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35785)), (long)var2_2) >= 6N.c("X", (Object)6N.c("\u00f5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35786)), (long)var2_2), (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35787)), (long)var2_2)) break block17;
                                    }
                                    catch (2Q v3) {
                                        throw 6N.a(v3);
                                    }
                                    v4 = this;
                                    6N.c("A", (Object)v4, (int)(6N.c("\u00f5", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35788)), (long)var2_2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35789)), (long)var2_2);
                                    return;
                                }
                                catch (2Q v5) {
                                    throw 6N.a(v5);
                                }
                            }
                            v1 = this;
                        }
                        try {
                            block19: {
                                try {
                                    try {
                                        v6 = var14_8;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35790)) > var2_2) {
                                            if (v6 == null) break block18;
                                            if (6N.c("\u00f5", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35791)), (long)var2_2) == null) break block19;
                                        }
                                        ** GOTO lbl60
                                    }
                                    catch (2Q v7) {
                                        throw 6N.a(v7);
                                    }
                                    v8 = new Object[2];
                                    v8[1] = var4_3;
                                    v8[0] = (Predicate<class_1792>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, 3(long net.minecraft.class_1792 ), (Lnet/minecraft/class_1792;)Z)((6N)this, (long)var12_7);
                                    6N.c("\u00d6", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35792)), (long)var2_2);
                                    if (var14_8 != null) break block20;
                                }
                                catch (2Q v9) {
                                    throw 6N.a(v9);
                                }
                            }
                            v1 = this;
                        }
                        catch (2Q v10) {
                            throw 6N.a(v10);
                        }
                    }
                    try {
                        try {
                            v6 = var14_8;
lbl60:
                            // 2 sources

                            if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35793))) break block21;
                            if (v6 == null) break block22;
                            if (6N.c("\u00f5", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35794)), (long)var2_2) != -1) {
                            }
                            break block20;
                        }
                        catch (2Q v11) {
                            throw 6N.a(v11);
                        }
                        v12 = new Object[2];
                        v12[1] = (int)6N.c("\u00f5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35795)), (long)var2_2);
                        v12[0] = var6_4;
                        6N.c("\u00d6", (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35796)), (long)var2_2);
                    }
                    catch (2Q v13) {
                        throw 6N.a(v13);
                    }
                }
                v1 = this;
            }
            v14 = new Object[1];
            v6 = v14;
            v14[0] = var8_5;
        }
        6N.c("X", (Object)v1, (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35797)), (long)var2_2);
    }

    private void 1g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        6N.c("A", (Object)this, (int)6N.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6N.class, 4089)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35798)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35799)), (long)l);
        6N.c("A", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35800)), (long)l);
        6N.c("A", (Object)this, (int)6N.a("v", (int)56, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35801)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35802)), (long)l);
        6N.c("A", (Object)this, (int)6N.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6N.class, 4090)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35803)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35804)), (long)l);
        6N.c("A", (Object)this, (int)6N.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6N.class, 4091)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35805)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35806)), (long)l);
        6N.c("A", (Object)this, (boolean)6N.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6N.class, 4092)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35807)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35808)), (long)l);
        6N.c("A", (Object)this, (boolean)6N.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6N.class, 4093)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35809)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35810)), (long)l);
    }

    private boolean 3(long l, class_1792 class_17922) {
        boolean bl;
        l = b ^ l;
        try {
            bl = class_17922 == 6N.c("X", (Object)6N.c("\u00f5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35811)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35812)), (long)l);
        }
        catch (2Q q) {
            throw 6N.a(q);
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(6N.class, 108);
                6N.b = dev.krypton.d.a(4402715247700783490L, -1269128296004653017L, MethodHandles.lookup().lookupClass()).a(145996673336599L);
                6N.i = new Object[78];
                6N.j = new String[78];
                6N.b();
                6N.e = new HashMap<K, V>(13);
                var0 = 6N.b ^ 17905768202401L;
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
                var8_3 = new long[13];
                var5_4 = 0;
                var6_5 = "zw\u0095v0`rg\u00ad\u00c8\\\u008e\u0002\u008b\u0013\u00a3\u0011\u009d\u00b1\u0099^V~\u00b9\u00ca\u0080\u001fC\u00a1\u00d7\u00ef<=[\u0082\u0089\u00a2\u0001B\u00f1\u00c3\u00fbl\u009d|\u001e2\u0090\u00f0C\\P\u00b1\u00111+ \u00c4\u00f00\u00aa\u0097\u0092*5\u0016\u00cdcz\u008eXJ\u00fe\u00d8\u00ebt\u00ff\u00cc]o;a\u00eb\u00d4o\u009b3\u00cd";
                var7_6 = "zw\u0095v0`rg\u00ad\u00c8\\\u008e\u0002\u008b\u0013\u00a3\u0011\u009d\u00b1\u0099^V~\u00b9\u00ca\u0080\u001fC\u00a1\u00d7\u00ef<=[\u0082\u0089\u00a2\u0001B\u00f1\u00c3\u00fbl\u009d|\u001e2\u0090\u00f0C\\P\u00b1\u00111+ \u00c4\u00f00\u00aa\u0097\u0092*5\u0016\u00cdcz\u008eXJ\u00fe\u00d8\u00ebt\u00ff\u00cc]o;a\u00eb\u00d4o\u009b3\u00cd".length();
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
                    var6_5 = "\u00d6\u00c2\u000f\u0010O\u00a9\u00f9X6\u00f3\u00ad\u00a9\u00b8/\bv";
                    var7_6 = "\u00d6\u00c2\u000f\u0010O\u00a9\u00f9X6\u00f3\u00ad\u00a9\u00b8/\bv".length();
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
        6N.c = var8_3;
        6N.d = new Integer[13];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35813))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6N.class, 4094));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21240)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21241)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21242), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6N.class, 4095))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6N.class, 4096))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6N.class, 4097))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6N.class, 4098));
            6N.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 6N.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21243)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21244)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21245)) + methodType.toString(), exception);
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
            case 0 -> 49;
            case 1 -> 40;
            case 2 -> 51;
            case 3 -> 6;
            case 4 -> 21;
            case 5 -> 1;
            case 6 -> 31;
            case 7 -> 41;
            case 8 -> 45;
            case 9 -> 35;
            case 10 -> 39;
            case 11 -> 17;
            case 12 -> 24;
            case 13 -> 30;
            case 14 -> 16;
            case 15 -> 44;
            case 16 -> 57;
            case 17 -> 33;
            case 18 -> 8;
            case 19 -> 46;
            case 20 -> 20;
            case 21 -> 12;
            case 22 -> 50;
            case 23 -> 23;
            case 24 -> 62;
            case 25 -> 28;
            case 26 -> 11;
            case 27 -> 4;
            case 28 -> 2;
            case 29 -> 3;
            case 30 -> 55;
            case 31 -> 52;
            case 32 -> 27;
            case 33 -> 22;
            case 34 -> 14;
            case 35 -> 10;
            case 36 -> 60;
            case 37 -> 48;
            case 38 -> 58;
            case 39 -> 63;
            case 40 -> 19;
            case 41 -> 38;
            case 42 -> 7;
            case 43 -> 15;
            case 44 -> 29;
            case 45 -> 61;
            case 46 -> 9;
            case 47 -> 5;
            case 48 -> 0;
            case 49 -> 36;
            case 50 -> 56;
            case 51 -> 42;
            case 52 -> 47;
            case 53 -> 59;
            case 54 -> 34;
            case 55 -> 18;
            case 56 -> 32;
            case 57 -> 37;
            case 58 -> 54;
            case 59 -> 53;
            case 60 -> 25;
            case 61 -> 26;
            case 62 -> 43;
            default -> 13;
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
        6N.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21246);
        objectArray[1] = Integer.TYPE;
        6N.j[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21247);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21248);
        objectArray[3] = Boolean.TYPE;
        6N.j[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21249);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21250);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21251);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21252);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21253);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21254);
        objectArray[9] = Void.TYPE;
        6N.j[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21255);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21256);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21257);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21258);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21259);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21260);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21261);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21262);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21263);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21264);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21265);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21266);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21267);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21268);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21269);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21270);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21271);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21272);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21273);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21274);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21275);
        objectArray[30] = Long.TYPE;
        6N.j[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21276);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21277);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21278);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21279);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21280);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21281);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21282);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21283);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21284);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21285);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21286);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21287);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21288);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21289);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21290);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21291);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21292);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21293);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21294);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21295);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21296);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21297);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21298);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21299);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21300);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21301);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21302);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21303);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21304);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21305);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21306);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21307);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21308);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21309);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21310);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21311);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21312);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21313);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21314);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21315);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21316);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21317);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21318);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21319);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21320);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21321);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21322);
        Object[] objectArray2 = objectArray;
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21323);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 6N.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                6N.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 6N.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 6N.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 6N.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 6N.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6N.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6N.c(clazz3, string2, clazz2)) != null) {
                    6N.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6N.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6N.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21324))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6N.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35814), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21325)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 6N.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 6N.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 6N.e(l, l2);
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
                clazz3 = 6N.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 6N.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6N.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        6N.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21326))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6N.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35815), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6N.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6N.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21327))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6N.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6N.class, 35816), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21328)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21329));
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
            if (c == '\u00f5' || c == 'A' || c == '\u00cd' || c == 'o') {
                field = 6N.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'A' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6N.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'X' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00d6' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21330)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21331)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21332)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 6N.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21333)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21334)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6N.class, 21335)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6N.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(6N.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

