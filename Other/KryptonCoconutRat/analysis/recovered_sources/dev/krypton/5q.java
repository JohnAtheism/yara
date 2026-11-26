/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.3T;
import dev.krypton.4X;
import dev.krypton.4a;
import dev.krypton.4e;
import dev.krypton.4j;
import dev.krypton.5u;
import dev.krypton.94;
import dev.krypton.9J;
import dev.krypton.9b;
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
import java.util.Map;
import java.util.Random;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1657;
import net.minecraft.class_1723;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_490;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5q
extends 5u {
    private 4e 0;
    private 4X 9;
    private 4j 4;
    private 4X 3S;
    private 4j 1;
    private 4j 5;
    private 4j 3;
    private 4X 2;
    int 6;
    int 85;
    private boolean 8;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String uucmaPJGuB = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5q(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31865))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31866));
        super(l2);
        5q.c("i", (Object)this, (int)5q.a("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5q.class, 3607)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31867)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31868)), (long)l);
        5q.c("i", (Object)this, (int)5q.a("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5q.class, 3608)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31869)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31870)), (long)l);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @Override
    public native void 3();

    @3T
    public void 9(94 var1_1) {
        5q q;
        long l;
        long l2;
        block10: {
            block11: {
                0Z[] zArray;
                block8: {
                    block9: {
                        long l3 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31871));
                        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31872))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31873));
                        l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31874))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31875));
                        zArray = 9J.5();
                        try {
                            try {
                                q = this;
                                if (zArray == null) break block8;
                                Object[] objectArray = new Object[2];
                                objectArray[1] = 5q.c("\u00de", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31877)), (long)l2);
                                objectArray[0] = l4;
                                if (5q.c("\u00fb", (Object)5q.c("x", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31876)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31878)), (long)l2) != false) break block9;
                            }
                            catch (2Q q2) {
                                throw 5q.a(q2);
                            }
                            return;
                        }
                        catch (2Q q3) {
                            throw 5q.a(q3);
                        }
                    }
                    q = this;
                }
                try {
                    try {
                        if (zArray == null) break block10;
                        if (5q.c("x", (Object)5q.c("x", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31879)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31880)), (long)l2) != null) break block11;
                    }
                    catch (2Q q4) {
                        throw 5q.a(q4);
                    }
                    return;
                }
                catch (2Q q5) {
                    throw 5q.a(q5);
                }
            }
            5q.c("i", (Object)this, (boolean)5q.a("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5q.class, 3609)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31881)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31882)), (long)l2);
            q = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        5q.c("i", (Object)q, (int)5q.c("\u00fb", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31883)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31884)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31885)), (long)l2);
    }

    @3T
    public void 7(4a a2) {
        block96: {
            5q q;
            long l;
            long l2;
            block106: {
                block107: {
                    0Z[] zArray;
                    block105: {
                        long l3;
                        block104: {
                            long l4;
                            block100: {
                                block103: {
                                    CallSite callSite;
                                    CallSite callSite2;
                                    long l5;
                                    block99: {
                                        block97: {
                                            block98: {
                                                block95: {
                                                    block93: {
                                                        block94: {
                                                            5q q2;
                                                            block91: {
                                                                block92: {
                                                                    block89: {
                                                                        block90: {
                                                                            block87: {
                                                                                block88: {
                                                                                    block85: {
                                                                                        block86: {
                                                                                            block83: {
                                                                                                block84: {
                                                                                                    long l6;
                                                                                                    block81: {
                                                                                                        block82: {
                                                                                                            long l7 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31886));
                                                                                                            long l8 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31887))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31888));
                                                                                                            l5 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31889))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31890));
                                                                                                            l6 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31891))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31892));
                                                                                                            l4 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31893))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31894));
                                                                                                            l3 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31895))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31896));
                                                                                                            l = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31897))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31898));
                                                                                                            zArray = 9J.5();
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            q2 = this;
                                                                                                                            if (zArray == null) break block81;
                                                                                                                            Object[] objectArray = new Object[2];
                                                                                                                            objectArray[1] = 5q.c("\u00de", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31900)), (long)l2);
                                                                                                                            objectArray[0] = l8;
                                                                                                                            if (5q.c("\u00fb", (Object)5q.c("x", (Object)q2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31899)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31901)), (long)l2) == false) break block82;
                                                                                                                        }
                                                                                                                        catch (2Q q3) {
                                                                                                                            throw 5q.a(q3);
                                                                                                                        }
                                                                                                                        q2 = this;
                                                                                                                        if (zArray == null) break block81;
                                                                                                                    }
                                                                                                                    catch (2Q q4) {
                                                                                                                        throw 5q.a(q4);
                                                                                                                    }
                                                                                                                    if (5q.c("x", (Object)q2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31902)), (long)l2) != false) break block82;
                                                                                                                }
                                                                                                                catch (2Q q5) {
                                                                                                                    throw 5q.a(q5);
                                                                                                                }
                                                                                                                return;
                                                                                                            }
                                                                                                            catch (2Q q6) {
                                                                                                                throw 5q.a(q6);
                                                                                                            }
                                                                                                        }
                                                                                                        q2 = this;
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    if (zArray == null) break block83;
                                                                                                                    Object[] objectArray = new Object[1];
                                                                                                                    objectArray[0] = l6;
                                                                                                                    if (5q.c("\u00fb", (Object)q2, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31903)), (long)l2) == false) break block84;
                                                                                                                }
                                                                                                                catch (2Q q7) {
                                                                                                                    throw 5q.a(q7);
                                                                                                                }
                                                                                                                q2 = this;
                                                                                                                if (zArray == null) break block83;
                                                                                                            }
                                                                                                            catch (2Q q8) {
                                                                                                                throw 5q.a(q8);
                                                                                                            }
                                                                                                            if (5q.c("\u00fb", (Object)5q.c("x", (Object)q2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31904)), (long)l2), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31905)), (long)l2) == false) break block84;
                                                                                                        }
                                                                                                        catch (2Q q9) {
                                                                                                            throw 5q.a(q9);
                                                                                                        }
                                                                                                        5q.c("\u00fb", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31906)), (long)l2), (Object)((Object)new 9b((class_1657)5q.c("x", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31907)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31908)), (long)l2))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31909)), (long)l2);
                                                                                                    }
                                                                                                    catch (2Q q10) {
                                                                                                        throw 5q.a(q10);
                                                                                                    }
                                                                                                }
                                                                                                q2 = this;
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            if (zArray == null) break block85;
                                                                                                            if (5q.c("x", (Object)5q.c("x", (Object)q2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31910)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31911)), (long)l2) instanceof class_490) break block86;
                                                                                                        }
                                                                                                        catch (2Q q11) {
                                                                                                            throw 5q.a(q11);
                                                                                                        }
                                                                                                        q2 = this;
                                                                                                        if (zArray == null) break block85;
                                                                                                    }
                                                                                                    catch (2Q q12) {
                                                                                                        throw 5q.a(q12);
                                                                                                    }
                                                                                                    if (5q.c("x", (Object)5q.c("x", (Object)q2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31912)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31913)), (long)l2) instanceof 9b) break block86;
                                                                                                }
                                                                                                catch (2Q q13) {
                                                                                                    throw 5q.a(q13);
                                                                                                }
                                                                                                5q.c("i", (Object)this, (int)5q.a("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5q.class, 3610)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31914)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31915)), (long)l2);
                                                                                                5q.c("i", (Object)this, (int)5q.a("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5q.class, 3611)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31916)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31917)), (long)l2);
                                                                                                return;
                                                                                            }
                                                                                            catch (2Q q14) {
                                                                                                throw 5q.a(q14);
                                                                                            }
                                                                                        }
                                                                                        q2 = this;
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            if (zArray == null) break block87;
                                                                                            if (5q.c("x", (Object)q2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31918)), (long)l2) != -1) break block88;
                                                                                        }
                                                                                        catch (2Q q15) {
                                                                                            throw 5q.a(q15);
                                                                                        }
                                                                                        Object[] objectArray = new Object[1];
                                                                                        objectArray[0] = l;
                                                                                        5q.c("i", (Object)this, (int)5q.c("\u00fb", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31919)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31920)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31921)), (long)l2);
                                                                                    }
                                                                                    catch (2Q q16) {
                                                                                        throw 5q.a(q16);
                                                                                    }
                                                                                }
                                                                                q2 = this;
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    if (zArray == null) break block89;
                                                                                    if (5q.c("x", (Object)q2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31922)), (long)l2) != -1) break block90;
                                                                                }
                                                                                catch (2Q q17) {
                                                                                    throw 5q.a(q17);
                                                                                }
                                                                                Object[] objectArray = new Object[1];
                                                                                objectArray[0] = l;
                                                                                5q.c("i", (Object)this, (int)5q.c("\u00fb", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31923)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31924)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31925)), (long)l2);
                                                                            }
                                                                            catch (2Q q18) {
                                                                                throw 5q.a(q18);
                                                                            }
                                                                        }
                                                                        q2 = this;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            if (zArray == null) break block91;
                                                                            if (5q.c("x", (Object)q2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31926)), (long)l2) <= 0) break block92;
                                                                        }
                                                                        catch (2Q q19) {
                                                                            throw 5q.a(q19);
                                                                        }
                                                                        5q q20 = this;
                                                                        5q.c("i", (Object)q20, (int)(5q.c("x", (Object)q20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31927)), (long)l2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31928)), (long)l2);
                                                                    }
                                                                    catch (2Q q21) {
                                                                        throw 5q.a(q21);
                                                                    }
                                                                }
                                                                q2 = this;
                                                            }
                                                            callSite2 = 5q.c("\u00fb", (Object)5q.c("x", (Object)5q.c("x", (Object)q2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31929)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31930)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31931)), (long)l2);
                                                            try {
                                                                try {
                                                                    q = this;
                                                                    if (zArray == null) break block93;
                                                                    if (5q.c("\u00fb", (Object)5q.c("x", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31932)), (long)l2), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31933)), (long)l2) == false) break block94;
                                                                }
                                                                catch (2Q q22) {
                                                                    throw 5q.a(q22);
                                                                }
                                                                Object[] objectArray = new Object[1];
                                                                objectArray[0] = l;
                                                                5q.c("\u00fb", (Object)callSite2, (int)(5q.c("\u00fb", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31934)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31935)), (long)l2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31936)), (long)l2);
                                                            }
                                                            catch (2Q q23) {
                                                                throw 5q.a(q23);
                                                            }
                                                        }
                                                        q = this;
                                                    }
                                                    try {
                                                        try {
                                                            if (zArray == null) break block95;
                                                            if (5q.c("x", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31937)), (long)l2) > 0) break block96;
                                                        }
                                                        catch (2Q q24) {
                                                            throw 5q.a(q24);
                                                        }
                                                        q = this;
                                                    }
                                                    catch (2Q q25) {
                                                        throw 5q.a(q25);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (zArray == null) break block97;
                                                        if (5q.c("\u00fb", (Object)5q.c("\u00fb", (Object)5q.c("x", (Object)5q.c("x", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31938)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31939)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31940)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31941)), (long)l2) == 5q.c("\u00de", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31942)), (long)l2)) break block98;
                                                    }
                                                    catch (2Q q26) {
                                                        throw 5q.a(q26);
                                                    }
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l5;
                                                    callSite = 5q.c("\u00fb", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31943)), (long)l2);
                                                    if (zArray == null) break block99;
                                                }
                                                catch (2Q q27) {
                                                    throw 5q.a(q27);
                                                }
                                                CallSite callSite3 = callSite;
                                                try {
                                                    if (callSite3 != -1) {
                                                        5q.c("\u00fb", (Object)5q.c("x", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31944)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31945)), (long)l2), (int)5q.c("x", (Object)((class_1723)5q.c("\u00fb", (Object)((class_490)5q.c("x", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31946)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31947)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31948)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31949)), (long)l2), (int)callSite3, (int)5q.a("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5q.class, 3612)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31950)) ^ l2)), (Object)5q.c("\u00de", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31951)), (long)l2), (Object)5q.c("x", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31952)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31953)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31954)), (long)l2);
                                                        5q.c("i", (Object)this, (boolean)5q.a("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5q.class, 3613)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31955)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31956)), (long)l2);
                                                        return;
                                                    }
                                                }
                                                catch (2Q q28) {
                                                    throw 5q.a(q28);
                                                }
                                            }
                                            q = this;
                                        }
                                        try {
                                            if (zArray == null) break block100;
                                            callSite = 5q.c("\u00fb", (Object)5q.c("x", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31957)), (long)l2), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31958)), (long)l2);
                                        }
                                        catch (2Q q29) {
                                            throw 5q.a(q29);
                                        }
                                    }
                                    if (callSite != false) {
                                        CallSite callSite4;
                                        block101: {
                                            CallSite callSite5 = 5q.c("\u00fb", (Object)5q.c("x", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31959)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31960)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31961)), (long)l2);
                                            try {
                                                try {
                                                    block102: {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        callSite4 = 5q.c("\u00fb", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31962)), (long)l2);
                                                                        if (zArray == null) break block101;
                                                                        if (callSite4 != false) break block102;
                                                                    }
                                                                    catch (2Q q30) {
                                                                        throw 5q.a(q30);
                                                                    }
                                                                    q = this;
                                                                    if (zArray == null) break block100;
                                                                }
                                                                catch (2Q q31) {
                                                                    throw 5q.a(q31);
                                                                }
                                                                if (5q.c("\u00fb", (Object)5q.c("x", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31963)), (long)l2), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31964)), (long)l2) == false) break block103;
                                                            }
                                                            catch (2Q q32) {
                                                                throw 5q.a(q32);
                                                            }
                                                            if (5q.c("\u00fb", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31965)), (long)l2) == 5q.c("\u00de", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31966)), (long)l2)) break block103;
                                                        }
                                                        catch (2Q q33) {
                                                            throw 5q.a(q33);
                                                        }
                                                    }
                                                    q = this;
                                                    if (zArray == null) break block100;
                                                }
                                                catch (2Q q34) {
                                                    throw 5q.a(q34);
                                                }
                                                Object[] objectArray = new Object[1];
                                                objectArray[0] = l5;
                                                callSite4 = 5q.c("\u00fb", (Object)q, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31967)), (long)l2);
                                            }
                                            catch (2Q q35) {
                                                throw 5q.a(q35);
                                            }
                                        }
                                        CallSite callSite6 = callSite4;
                                        try {
                                            if (callSite6 != -1) {
                                                5q.c("\u00fb", (Object)5q.c("x", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31968)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31969)), (long)l2), (int)5q.c("x", (Object)((class_1723)5q.c("\u00fb", (Object)((class_490)5q.c("x", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31970)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31971)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31972)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31973)), (long)l2), (int)callSite6, (int)5q.c("\u00fb", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31974)), (long)l2), (Object)5q.c("\u00de", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31975)), (long)l2), (Object)5q.c("x", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31976)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31977)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31978)), (long)l2);
                                                return;
                                            }
                                        }
                                        catch (2Q q36) {
                                            throw 5q.a(q36);
                                        }
                                    }
                                }
                                q = this;
                            }
                            try {
                                try {
                                    if (zArray == null) break block104;
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l4;
                                    if (5q.c("\u00fb", (Object)q, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31979)), (long)l2) == false) break block96;
                                }
                                catch (2Q q37) {
                                    throw 5q.a(q37);
                                }
                                q = this;
                            }
                            catch (2Q q38) {
                                throw 5q.a(q38);
                            }
                        }
                        try {
                            try {
                                if (zArray == null) break block105;
                                if (5q.c("\u00fb", (Object)5q.c("x", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31980)), (long)l2), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31981)), (long)l2) == false) break block96;
                            }
                            catch (2Q q39) {
                                throw 5q.a(q39);
                            }
                            q = this;
                        }
                        catch (2Q q40) {
                            throw 5q.a(q40);
                        }
                    }
                    try {
                        try {
                            if (zArray == null) break block106;
                            if (5q.c("x", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31982)), (long)l2) == false) break block107;
                        }
                        catch (2Q q41) {
                            throw 5q.a(q41);
                        }
                        5q q42 = this;
                        5q.c("i", (Object)q42, (int)(5q.c("x", (Object)q42, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31983)), (long)l2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31984)), (long)l2);
                        return;
                    }
                    catch (2Q q43) {
                        throw 5q.a(q43);
                    }
                }
                5q.c("\u00fb", (Object)5q.c("x", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31985)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31986)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31987)), (long)l2);
                q = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            5q.c("i", (Object)q, (int)5q.c("\u00fb", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31988)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31989)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31990)), (long)l2);
        }
    }

    public boolean 8(Object[] objectArray) {
        boolean bl;
        block28: {
            block27: {
                5q q;
                0Z[] zArray;
                long l;
                block26: {
                    block20: {
                        block21: {
                            boolean bl2;
                            block25: {
                                block23: {
                                    5q q2;
                                    block24: {
                                        block22: {
                                            l = (Long)objectArray[0];
                                            long l2 = l = b ^ l;
                                            long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31991))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31992));
                                            long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31993))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31994));
                                            zArray = 9J.5();
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            q = this;
                                                            if (zArray == null) break block20;
                                                            if (5q.c("\u00fb", (Object)5q.c("x", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31995)), (long)l), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31996)), (long)l) == false) break block21;
                                                        }
                                                        catch (2Q q3) {
                                                            throw 5q.a(q3);
                                                        }
                                                        q2 = this;
                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31997)) <= l || zArray == null) break block22;
                                                    }
                                                    catch (2Q q4) {
                                                        throw 5q.a(q4);
                                                    }
                                                    Object[] objectArray2 = new Object[1];
                                                    objectArray2[0] = l4;
                                                    if (5q.c("\u00fb", (Object)5q.c("\u00fb", (Object)5q.c("\u00fb", (Object)5q.c("x", (Object)5q.c("x", (Object)q2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31998)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 31999)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32000)), (long)l), (int)(5q.c("\u00fb", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32001)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32002)), (long)l) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32003)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32004)), (long)l) != 5q.c("\u00de", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32005)), (long)l)) break block23;
                                                }
                                                catch (2Q q5) {
                                                    throw 5q.a(q5);
                                                }
                                                q2 = this;
                                            }
                                            catch (2Q q6) {
                                                throw 5q.a(q6);
                                            }
                                        }
                                        try {
                                            try {
                                                if (zArray == null) break block24;
                                                if (5q.c("\u00fb", (Object)5q.c("\u00fb", (Object)5q.c("x", (Object)5q.c("x", (Object)q2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32006)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32007)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32008)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32009)), (long)l) != 5q.c("\u00de", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32010)), (long)l)) break block23;
                                            }
                                            catch (2Q q7) {
                                                throw 5q.a(q7);
                                            }
                                            q2 = this;
                                        }
                                        catch (2Q q8) {
                                            throw 5q.a(q8);
                                        }
                                    }
                                    try {
                                        bl2 = 5q.c("x", (Object)5q.c("x", (Object)q2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32011)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32012)), (long)l) instanceof 9b;
                                        if (zArray == null) break block25;
                                        if (!bl2) break block23;
                                    }
                                    catch (2Q q9) {
                                        throw 5q.a(q9);
                                    }
                                    bl2 = true;
                                    break block25;
                                }
                                bl2 = false;
                            }
                            return bl2;
                        }
                        q = this;
                    }
                    try {
                        try {
                            if (zArray == null) break block26;
                            if (5q.c("\u00fb", (Object)5q.c("\u00fb", (Object)5q.c("x", (Object)5q.c("x", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32013)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32014)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32015)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32016)), (long)l) != 5q.c("\u00de", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32017)), (long)l)) break block27;
                        }
                        catch (2Q q10) {
                            throw 5q.a(q10);
                        }
                        q = this;
                    }
                    catch (2Q q11) {
                        throw 5q.a(q11);
                    }
                }
                try {
                    bl = 5q.c("x", (Object)5q.c("x", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32018)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32019)), (long)l) instanceof 9b;
                    if (zArray == null) break block28;
                    if (!bl) break block27;
                }
                catch (2Q q12) {
                    throw 5q.a(q12);
                }
                bl = true;
                break block28;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public boolean 9(Object[] var1_1) {
        block41: {
            block39: {
                block40: {
                    block38: {
                        block31: {
                            block32: {
                                block37: {
                                    block35: {
                                        block36: {
                                            block33: {
                                                var2_2 = (Long)var1_1[0];
                                                v0 = var2_2 = 5q.b ^ var2_2;
                                                var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32020))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32021));
                                                var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32022))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32023));
                                                var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32024))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32025));
                                                var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32026))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32027));
                                                var12_7 = 9J.5();
                                                try {
                                                    block34: {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            v1 = this;
                                                                            if (var12_7 == null) break block31;
                                                                            if (5q.c("\u00fb", (Object)5q.c("x", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32028)), (long)var2_2), (long)var8_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32029)), (long)var2_2) == false) break block32;
                                                                        }
                                                                        catch (2Q v2) {
                                                                            throw 5q.a(v2);
                                                                        }
                                                                        v3 = this;
                                                                        if (var12_7 == null) break block33;
                                                                    }
                                                                    catch (2Q v4) {
                                                                        throw 5q.a(v4);
                                                                    }
                                                                    if (5q.c("\u00fb", (Object)5q.c("\u00fb", (Object)5q.c("x", (Object)5q.c("x", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32030)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32031)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32032)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32033)), (long)var2_2) != 5q.c("\u00de", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32034)), (long)var2_2)) break block34;
                                                                }
                                                                catch (2Q v5) {
                                                                    throw 5q.a(v5);
                                                                }
                                                                v3 = this;
                                                                if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32035)) || var12_7 == null) break block33;
                                                            }
                                                            catch (2Q v6) {
                                                                throw 5q.a(v6);
                                                            }
                                                            v7 = new Object[1];
                                                            v7[0] = var10_6;
                                                            if (5q.c("\u00fb", (Object)5q.c("\u00fb", (Object)5q.c("\u00fb", (Object)5q.c("x", (Object)5q.c("x", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32036)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32037)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32038)), (long)var2_2), (int)(5q.c("\u00fb", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32039)), (long)var2_2), (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32040)), (long)var2_2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32041)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32042)), (long)var2_2) == 5q.c("\u00de", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32043)), (long)var2_2)) break block35;
                                                        }
                                                        catch (2Q v8) {
                                                            throw 5q.a(v8);
                                                        }
                                                    }
                                                    v3 = this;
                                                }
                                                catch (2Q v9) {
                                                    throw 5q.a(v9);
                                                }
                                            }
                                            try {
                                                try {
                                                    v10 = var12_7;
                                                    if (var2_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32044))) {
                                                        if (v10 == null) break block36;
                                                        if (5q.c("x", (Object)5q.c("x", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32045)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32046)), (long)var2_2) instanceof 9b) break block35;
                                                    }
                                                    ** GOTO lbl71
                                                }
                                                catch (2Q v11) {
                                                    throw 5q.a(v11);
                                                }
                                                v3 = this;
                                            }
                                            catch (2Q v12) {
                                                throw 5q.a(v12);
                                            }
                                        }
                                        try {
                                            v13 = new Object[2];
                                            v13[1] = (Predicate<class_1792>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, 9(long net.minecraft.class_1792 ), (Lnet/minecraft/class_1792;)Z)((long)var4_3);
                                            v10 = v13;
                                            v13[0] = var6_4;
lbl71:
                                            // 2 sources

                                            v14 /* !! */  = 5q.c("\u00fb", (Object)v3, (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32047)), (long)var2_2);
                                            if (var12_7 == null) break block37;
                                            if (v14 /* !! */  == false) break block35;
                                        }
                                        catch (2Q v15) {
                                            throw 5q.a(v15);
                                        }
                                        v14 /* !! */  = (CallSite)true;
                                        break block37;
                                    }
                                    v14 /* !! */  = (CallSite)false;
                                }
                                return (boolean)v14 /* !! */ ;
                            }
                            v1 = this;
                        }
                        try {
                            try {
                                v16 = var12_7;
                                if (var2_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32048))) {
                                    if (v16 == null) break block38;
                                    if (5q.c("\u00fb", (Object)5q.c("\u00fb", (Object)5q.c("x", (Object)5q.c("x", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32049)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32050)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32051)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32052)), (long)var2_2) == 5q.c("\u00de", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32053)), (long)var2_2)) break block39;
                                }
                                ** GOTO lbl104
                            }
                            catch (2Q v17) {
                                throw 5q.a(v17);
                            }
                            v1 = this;
                        }
                        catch (2Q v18) {
                            throw 5q.a(v18);
                        }
                    }
                    try {
                        try {
                            v16 = var12_7;
lbl104:
                            // 2 sources

                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32054)) >= var2_2) {
                                if (v16 == null) break block40;
                                if (5q.c("x", (Object)5q.c("x", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32055)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32056)), (long)var2_2) instanceof 9b) break block39;
                            }
                            ** GOTO lbl123
                        }
                        catch (2Q v19) {
                            throw 5q.a(v19);
                        }
                        v1 = this;
                    }
                    catch (2Q v20) {
                        throw 5q.a(v20);
                    }
                }
                try {
                    v21 = new Object[2];
                    v21[1] = (Predicate<class_1792>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, 9(long net.minecraft.class_1792 ), (Lnet/minecraft/class_1792;)Z)((long)var4_3);
                    v16 = v21;
                    v21[0] = var6_4;
lbl123:
                    // 2 sources

                    v22 /* !! */  = 5q.c("\u00fb", (Object)v1, (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32057)), (long)var2_2);
                    if (var12_7 == null) break block41;
                    if (v22 /* !! */  == false) break block39;
                }
                catch (2Q v23) {
                    throw 5q.a(v23);
                }
                v22 /* !! */  = (CallSite)true;
                break block41;
            }
            v22 /* !! */  = (CallSite)false;
        }
        return (boolean)v22 /* !! */ ;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private int 3(Object[] var1_1) {
        block13: {
            block14: {
                block11: {
                    var2_2 = (Long)var1_1[0];
                    var4_3 = ((var2_2 = 5q.b ^ var2_2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32058))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32059));
                    var7_4 = 5q.c("\u00fb", (Object)5q.c("x", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32060)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32061)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32062)), (long)var2_2);
                    var8_5 = new Random();
                    var9_6 = new ArrayList<E>();
                    v0 = new Object[2];
                    v0[1] = var4_3;
                    v0[0] = 0L;
                    var10_7 = (int)5q.c("\u00fb", (Object)this, (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32063)), (long)var2_2);
                    var6_8 = 9J.5();
                    var11_9 = 5q.a("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5q.class, 3614)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32064)) ^ var2_2));
                    while (var11_9 < var10_7) {
                        block12: {
                            try {
                                try {
                                    v1 = var7_4;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32065)) > var2_2) {
                                        if (var6_8 == null) break block11;
                                        v1 = 5q.c("\u00fb", (Object)5q.c("\u00fb", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32066)), (long)var2_2), (int)var11_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32067)), (long)var2_2);
                                    }
                                    if (5q.c("\u00fb", (Object)((class_1799)v1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32068)), (long)var2_2) != 5q.c("\u00de", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32069)), (long)var2_2)) break block12;
                                }
                                catch (2Q v2) {
                                    throw 5q.a(v2);
                                }
                                5q.c("\u00fb", var9_6, (Object)5q.c("H", (int)var11_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32070)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32071)), (long)var2_2);
                            }
                            catch (2Q v3) {
                                throw 5q.a(v3);
                            }
                        }
                        ++var11_9;
lbl34:
                        // 2 sources

                        ** while (var6_8 == null)
lbl35:
                        // 1 sources

                    }
lbl36:
                    // 2 sources

                    if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32072))) ** GOTO lbl34
                    try {
                        try {
                            v4 /* !! */  = 5q.c("\u00fb", var9_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32073)), (long)var2_2);
                            if (var6_8 == null) break block13;
                            if (v4 /* !! */  != false) break block14;
                        }
                        catch (2Q v5) {
                            throw 5q.a(v5);
                        }
                        v6 = 5q.c("\u00fb", var9_6, (int)5q.c("\u00fb", (Object)var8_5, (int)5q.c("\u00fb", var9_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32074)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32075)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32076)), (long)var2_2);
                    }
                    catch (2Q v7) {
                        throw 5q.a(v7);
                    }
                }
                return (int)5q.c("\u00fb", (Object)((Integer)v6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32077)), (long)var2_2);
            }
            v4 /* !! */  = (CallSite)-1;
        }
        return (int)v4 /* !! */ ;
    }

    /*
     * WARNING - void declaration
     */
    private int 9(Object[] objectArray) {
        Object object;
        block7: {
            void var8_6;
            long l = (Long)objectArray[0];
            l = b ^ l;
            CallSite callSite = 5q.c("\u00fb", (Object)5q.c("x", (Object)5q.c("x", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32078)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32079)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32080)), (long)l);
            int n = 0;
            CallSite callSite2 = 5q.a("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5q.class, 3615)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32081)) ^ l));
            0Z[] zArray = 9J.5();
            while (var8_6 < 5q.a("k", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5q.class, 3616)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32082)) ^ l))) {
                0Z[] zArray2;
                block5: {
                    block6: {
                        block8: {
                            CallSite callSite3 = 5q.c("\u00fb", (Object)callSite, (int)var8_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32083)), (long)l);
                            try {
                                try {
                                    zArray2 = zArray;
                                    if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32084))) break block5;
                                    if (zArray2 == null) break block6;
                                    object = 5q.c("\u00fb", (Object)((Predicate)objectArray[1]), (Object)5q.c("\u00fb", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32085)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32086)), (long)l);
                                    if (zArray == null) break block7;
                                }
                                catch (2Q q) {
                                    throw 5q.a(q);
                                }
                                if (object == 0) break block8;
                            }
                            catch (2Q q) {
                                throw 5q.a(q);
                            }
                            n += 5q.c("\u00fb", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32087)), (long)l);
                        }
                        ++var8_6;
                    }
                    zArray2 = zArray;
                }
                if (zArray2 != null) continue;
            }
            object = n;
        }
        return object;
    }

    private static boolean 9(long l, class_1792 class_17922) {
        boolean bl;
        l = b ^ l;
        try {
            bl = class_17922 == 5q.c("\u00de", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32088)), (long)l);
        }
        catch (2Q q) {
            throw 5q.a(q);
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(5q.class, 100);
                5q.b = dev.krypton.d.a(3635284186483472629L, -4338111849688214275L, MethodHandles.lookup().lookupClass()).a(258597043798584L);
                5q.i = new Object[93];
                5q.j = new String[93];
                5q.b();
                5q.e = new HashMap<K, V>(13);
                var0 = 5q.b ^ 23449541466999L;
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
                var8_3 = new long[21];
                var5_4 = 0;
                var6_5 = "\u00c1\u00b3\t\u000e\u00afX\u009f4M=\u00c82\u00de\u0012\u00f1\u00cf\u00a9\u001fq\u00c00L{\u0085\u009a\u0018\u0083e\u0099ar=|\u00f1,zl\u00a1\u00d5~ r\u00bd[5;x##\u0013\u00d0`\u00d1N\u0081\u0003\u00b9U\u00c2W\u009bh\u0013I\\\u0082&\u0095\u0005\u00cc\u001e\u00aa?\u0086\u00867\u00ef\u00fd\u00b0\u0010\u0090\u000f\r\u0006\u00b7\u00edR\u009f\u00c5\u00f8a3\u00ba\u00dc5U\u00d1-\u008a\u001b\u00d2\u000bZ\u00a9\u0002*}\u0088\u0003K\u0095\u00dcM~\u0099\u00aa\u0085\u0015\u00e2\u00ffA\u0095\u0006\u000f\u00bf\u0006\u00b0\u00a9r\u008d5M\u0092\"\u00e2\u00a8\u00d9\u0087@\u00b2\u00b1}\u001f\u00a4\u00b4\u00fcdA\u00ff+s\u007f";
                var7_6 = "\u00c1\u00b3\t\u000e\u00afX\u009f4M=\u00c82\u00de\u0012\u00f1\u00cf\u00a9\u001fq\u00c00L{\u0085\u009a\u0018\u0083e\u0099ar=|\u00f1,zl\u00a1\u00d5~ r\u00bd[5;x##\u0013\u00d0`\u00d1N\u0081\u0003\u00b9U\u00c2W\u009bh\u0013I\\\u0082&\u0095\u0005\u00cc\u001e\u00aa?\u0086\u00867\u00ef\u00fd\u00b0\u0010\u0090\u000f\r\u0006\u00b7\u00edR\u009f\u00c5\u00f8a3\u00ba\u00dc5U\u00d1-\u008a\u001b\u00d2\u000bZ\u00a9\u0002*}\u0088\u0003K\u0095\u00dcM~\u0099\u00aa\u0085\u0015\u00e2\u00ffA\u0095\u0006\u000f\u00bf\u0006\u00b0\u00a9r\u008d5M\u0092\"\u00e2\u00a8\u00d9\u0087@\u00b2\u00b1}\u001f\u00a4\u00b4\u00fcdA\u00ff+s\u007f".length();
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
                    var6_5 = "h\u00c9&\u00b0\u00b0\u00f2\u0084{d* G\u0089\u00b9T\u0010";
                    var7_6 = "h\u00c9&\u00b0\u00b0\u00f2\u0084{d* G\u0089\u00b9T\u0010".length();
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
        5q.c = var8_3;
        5q.d = new Integer[21];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32089))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5q.class, 3617));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18413)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18414)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18415), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5q.class, 3618))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5q.class, 3619))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5q.class, 3620))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5q.class, 3621));
            5q.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5q.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18416)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18417)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18418)) + methodType.toString(), exception);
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
            case 0 -> 0;
            case 1 -> 25;
            case 2 -> 32;
            case 3 -> 8;
            case 4 -> 33;
            case 5 -> 21;
            case 6 -> 5;
            case 7 -> 52;
            case 8 -> 49;
            case 9 -> 26;
            case 10 -> 58;
            case 11 -> 44;
            case 12 -> 38;
            case 13 -> 53;
            case 14 -> 6;
            case 15 -> 47;
            case 16 -> 20;
            case 17 -> 22;
            case 18 -> 29;
            case 19 -> 60;
            case 20 -> 7;
            case 21 -> 10;
            case 22 -> 39;
            case 23 -> 54;
            case 24 -> 42;
            case 25 -> 55;
            case 26 -> 19;
            case 27 -> 3;
            case 28 -> 40;
            case 29 -> 1;
            case 30 -> 62;
            case 31 -> 18;
            case 32 -> 28;
            case 33 -> 27;
            case 34 -> 63;
            case 35 -> 48;
            case 36 -> 37;
            case 37 -> 13;
            case 38 -> 11;
            case 39 -> 51;
            case 40 -> 56;
            case 41 -> 12;
            case 42 -> 57;
            case 43 -> 2;
            case 44 -> 17;
            case 45 -> 30;
            case 46 -> 4;
            case 47 -> 31;
            case 48 -> 14;
            case 49 -> 50;
            case 50 -> 9;
            case 51 -> 24;
            case 52 -> 41;
            case 53 -> 16;
            case 54 -> 45;
            case 55 -> 23;
            case 56 -> 46;
            case 57 -> 43;
            case 58 -> 15;
            case 59 -> 35;
            case 60 -> 59;
            case 61 -> 61;
            case 62 -> 36;
            default -> 34;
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
        5q.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18419);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18420);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18421);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18422);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18423);
        objectArray[5] = Long.TYPE;
        5q.j[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18424);
        objectArray[6] = Boolean.TYPE;
        5q.j[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18425);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18426);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18427);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18428);
        objectArray[10] = Integer.TYPE;
        5q.j[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18429);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18430);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18431);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18432);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18433);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18434);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18435);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18436);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18437);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18438);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18439);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18440);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18441);
        objectArray[23] = Void.TYPE;
        5q.j[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18442);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18443);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18444);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18445);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18446);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18447);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18448);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18449);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18450);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18451);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18452);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18453);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18454);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18455);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18456);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18457);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18458);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18459);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18460);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18461);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18462);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18463);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18464);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18465);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18466);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18467);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18468);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18469);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18470);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18471);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18472);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18473);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18474);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18475);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18476);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18477);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18478);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18479);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18480);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18481);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18482);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18483);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18484);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18485);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18486);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18487);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18488);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18489);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18490);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18491);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18492);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18493);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18494);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18495);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18496);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18497);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18498);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18499);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18500);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18501);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18502);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18503);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18504);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18505);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18506);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18507);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18508);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18509);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18510);
        Object[] objectArray2 = objectArray;
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18511);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5q.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                5q.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 5q.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5q.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5q.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 5q.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5q.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5q.c(clazz3, string2, clazz2)) != null) {
                    5q.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5q.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5q.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18512))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5q.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32090), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18513)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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

    private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method h(long l, long l2) {
        int n = 5q.e(l, l2);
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
                clazz3 = 5q.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5q.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5q.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5q.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18514))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5q.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32091), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5q.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5q.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18515))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5q.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5q.class, 32092), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18516)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18517));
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
            if (c == 'x' || c == 'i' || c == '\u00de' || c == 'Y') {
                field = 5q.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'x' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5q.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fb' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'H' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18518)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18519)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18520)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5q.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18521)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18522)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5q.class, 18523)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5q.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5q.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

