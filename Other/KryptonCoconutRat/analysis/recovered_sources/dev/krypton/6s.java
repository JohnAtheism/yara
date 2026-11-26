/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.1;
import dev.krypton.2Q;
import dev.krypton.3T;
import dev.krypton.49;
import dev.krypton.4Q;
import dev.krypton.4X;
import dev.krypton.4a;
import dev.krypton.4j;
import dev.krypton.5p;
import dev.krypton.5u;
import dev.krypton.7f;
import dev.krypton.Constants;
import dev.krypton.d;
import java.io.IOException;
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
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_2661;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 6s
extends 5u {
    private 4X 0;
    private 49 2;
    private 4j 5;
    private int 85;
    private 5p 9;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] i;
    private static final Integer[] j;
    private static final Map k;
    private static final Object[] o;
    private static final String[] p;
    private static transient /* synthetic */ String KRiXMDdtpj = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6s(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42222))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42223));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @3T
    public void 4(4a a2) {
        6s s;
        0Z[] zArray;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        long l8;
        long l9;
        long l10;
        long l11;
        long l12;
        block32: {
            block33: {
                block30: {
                    block31: {
                        block29: {
                            long l13 = l12 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42224));
                            l11 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42225))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42226));
                            l10 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42227))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42228));
                            l9 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42229))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42230));
                            l8 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42231))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42232));
                            l7 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42233))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42234));
                            l6 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42235))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42236));
                            l5 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42237))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42238));
                            l4 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42239))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42240));
                            l3 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42241))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42242));
                            l2 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42243))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42244));
                            l = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42245))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42246));
                            zArray = 1.6();
                            try {
                                try {
                                    s = this;
                                    if (zArray == null) break block29;
                                    if (6s.e("S", (Object)6s.e("S", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42247)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42248)), (long)l12) == null) return;
                                }
                                catch (2Q q) {
                                    throw 6s.a(q);
                                }
                                s = this;
                            }
                            catch (2Q q) {
                                throw 6s.a(q);
                            }
                        }
                        try {
                            try {
                                if (zArray == null) break block30;
                                if (6s.e("S", (Object)6s.e("S", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42249)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42250)), (long)l12) != null) break block31;
                                return;
                            }
                            catch (2Q q) {
                                throw 6s.a(q);
                            }
                        }
                        catch (2Q q) {
                            throw 6s.a(q);
                        }
                    }
                    s = this;
                }
                try {
                    try {
                        if (zArray == null) break block32;
                        if (6s.e("S", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42251)), (long)l12) <= 0) break block33;
                    }
                    catch (2Q q) {
                        throw 6s.a(q);
                    }
                    6s s2 = this;
                    6s.e("\u00fd", (Object)s2, (int)(6s.e("S", (Object)s2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42252)), (long)l12) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42253)), (long)l12);
                    return;
                }
                catch (2Q q) {
                    throw 6s.a(q);
                }
            }
            s = this;
        }
        CallSite callSite = 6s.e("A", (Object)6s.e("S", (Object)6s.e("S", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42254)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42255)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42256)), (long)l12);
        CallSite callSite2 = 6s.e("A", (Object)6s.e("A", (Object)6s.e("S", (Object)6s.e("S", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42257)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42258)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42259)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42260)), (long)l12);
        while (6s.e("A", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42261)), (long)l12) != false) {
            class_1657 class_16572;
            block35: {
                6s s3;
                block34: {
                    class_16572 = (class_1657)6s.e("A", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42262)), (long)l12);
                    try {
                        if (class_16572 == 6s.e("S", (Object)6s.e("S", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42263)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42264)), (long)l12)) {
                            continue;
                        }
                    }
                    catch (2Q q) {
                        throw 6s.a(q);
                    }
                    try {
                        try {
                            s3 = this;
                            if (zArray == null) break block34;
                            if (6s.e("A", (Object)6s.e("S", (Object)s3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42265)), (long)l12), (long)l6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42266)), (long)l12) == false) break block35;
                        }
                        catch (2Q q) {
                            throw 6s.a(q);
                        }
                        s3 = this;
                    }
                    catch (2Q q) {
                        throw 6s.a(q);
                    }
                }
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l;
                    objectArray[0] = class_16572;
                    if (6s.e("A", (Object)6s.e("S", (Object)s3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42267)), (long)l12), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42268)), (long)l12) != false) {
                        continue;
                    }
                }
                catch (2Q q) {
                    throw 6s.a(q);
                }
            }
            CallSite callSite3 = 6s.e("A", (Object)callSite, (Object)6s.e("A", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42269)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42270)), (long)l12);
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l8;
                if (callSite3 > 6s.e("A", (Object)6s.e("S", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42271)), (long)l12), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42272)), (long)l12)) {
                    continue;
                }
            }
            catch (2Q q) {
                throw 6s.a(q);
            }
            CallSite callSite4 = 6s.e("A", (Object)6s.e("A", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42273)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42274)), (long)l12);
            CallSite callSite5 = 6s.e("W", (Object)6s.e("A", (Object)6s.e("A", (Object)6s.e("A", (Object)6s.e("A", (Object)new StringBuilder(), (Object)6s.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5034)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42275)) ^ l12)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42276)), (long)l12), (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42277)), (long)l12), (Object)6s.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5035)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42278)) ^ l12)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42279)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42280)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42281)), (long)l12);
            6s.e("A", (Object)6s.e("S", (Object)6s.e("S", (Object)6s.e("S", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42282)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42283)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42284)), (long)l12), (Object)new class_2661((class_2561)callSite5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42285)), (long)l12);
            6s.e("\u00fd", (Object)this, (int)6s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5036)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42286)) ^ l12)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42287)), (long)l12);
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            CallSite callSite6 = 6s.e("A", (Object)6s.e("S", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42288)), (long)l12), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42289)), (long)l12);
            try {
                if (6s.e("A", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42290)), (long)l12) != false) {
                    continue;
                }
            }
            catch (2Q q) {
                throw 6s.a(q);
            }
            CallSite callSite7 = 6s.e("A", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42291)), (long)l12);
            CallSite callSite8 = 6s.e("A", (Object)6s.e("A", (Object)6s.e("A", (Object)6s.e("A", (Object)new StringBuilder(), (Object)6s.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5037)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42292)) ^ l12)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42293)), (long)l12), (Object)6s.e("A", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42294)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42295)), (long)l12), (Object)6s.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5038)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42296)) ^ l12)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42297)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42298)), (long)l12);
            4Q q = new 4Q((String)((Object)callSite6));
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l11;
            objectArray2[0] = 6s.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5039)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42299)) ^ l12));
            6s.e("A", (Object)q, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42300)), (long)l12);
            7f f = new 7f();
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = 6s.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5040)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42301)) ^ l12));
            objectArray3[0] = l7;
            6s.e("A", (Object)f, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42302)), (long)l12);
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = 6s.e("F", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42303)), (long)l12);
            objectArray4[0] = l2;
            6s.e("A", (Object)f, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42304)), (long)l12);
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l5;
            objectArray5[0] = callSite8;
            6s.e("A", (Object)f, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42305)), (long)l12);
            Object[] objectArray6 = new Object[4];
            objectArray6[3] = l10;
            objectArray6[2] = true;
            objectArray6[1] = callSite4;
            objectArray6[0] = 6s.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5041)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42306)) ^ l12));
            6s.e("A", (Object)f, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42307)), (long)l12);
            Object[] objectArray7 = new Object[4];
            objectArray7[3] = l10;
            objectArray7[2] = true;
            objectArray7[1] = 6s.e("W", (Object)6s.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5043)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42309)) ^ l12)), (Object)new Object[]{6s.e("W", (double)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42310)), (long)l12)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42311)), (long)l12);
            objectArray7[0] = 6s.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5042)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42308)) ^ l12));
            6s.e("A", (Object)f, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42312)), (long)l12);
            Object[] objectArray8 = new Object[4];
            objectArray8[3] = l10;
            objectArray8[2] = false;
            objectArray8[1] = 6s.e("A", (Object)6s.e("A", (Object)6s.e("A", (Object)6s.e("A", (Object)6s.e("A", (Object)6s.e("A", (Object)6s.e("A", (Object)new StringBuilder(), (Object)6s.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5045)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42314)) ^ l12)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42315)), (long)l12), (int)6s.e("A", (Object)callSite7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42316)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42317)), (long)l12), (Object)6s.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5046)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42318)) ^ l12)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42319)), (long)l12), (int)6s.e("A", (Object)callSite7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42320)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42321)), (long)l12), (Object)6s.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5047)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42322)) ^ l12)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42323)), (long)l12), (int)6s.e("A", (Object)callSite7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42324)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42325)), (long)l12), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42326)), (long)l12);
            objectArray8[0] = 6s.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5044)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42313)) ^ l12));
            6s.e("A", (Object)f, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42327)), (long)l12);
            Object[] objectArray9 = new Object[2];
            objectArray9[1] = f;
            objectArray9[0] = l9;
            6s.e("A", (Object)q, (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42328)), (long)l12);
            6s.e("W", () -> 6s.5(l3, q), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42329)), (long)l12);
            return;
        }
    }

    private static void 5(long l, 4Q q) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42330))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42331));
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            6s.e("A", (Object)q, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42332)), (long)l);
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        a.init(6s.class, 93);
                        6s.b = dev.krypton.d.a(1419743748950863051L, -2740435534385850808L, MethodHandles.lookup().lookupClass()).a(46415723268653L);
                        6s.o = new Object[101];
                        6s.p = new String[101];
                        6s.b();
                        6s.e = new HashMap<K, V>(13);
                        var11 = 6s.b ^ 133190386593210L;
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
                        var20_3 = new String[13];
                        var18_4 = 0;
                        var17_5 = "\u009c\u00eea1\u00d5\u008b\u0088\u0018u\u00c3\u0090\u00f6Y\u00a6%\u008c5\u0082\u00f3\u0099\u0083\u00c0;q|pc\u00f6OU`\u00f9(\u00b8\u001a\u0018\u00c2ZI\u00fdz\u009ag\u009f\u00dfjo\u00d3\u00c9\u00ad\u00d2\u00a6\u00ec\u00e7\u00f8\u00ecs\u00b2\r\u00c2\u00bc!\u00f7\u00a2\u00bba\\\u00fa\u0085\u0084\u00fa\u00c4\u001a \u009dZ\u00d0\u001d\u0002\u00ca\u008b\u00ac^V\u00b5\u0091@\u000fB\u00ac\u000f\u00f2\bW\u00f0\u00c1$4g\"\u0017$\u00bd\u00d1\u00e7\u00c4\u0010|\u00ea\u00f2\u00fe:\u00f2*H\u00ab0\u008b\u00feS\u00beY\u0086\u0010\u00ecz\u00c2J\u00c2\u00ce\u00d86&]j\u00bf\u000f\u009d\u00fc\u0092 \u00cby)\u0088@PzF\u00a3\u00cb%\u0081\u00a5HQ\u008c\u0013\u00a2|z)\u0013\u00e5\u00b0$\u00e8\u001b\u00e8\u0088\u00f3\u0091\u00c7@\u0098\u0015S\u0003\u00fb\u0084C\u00d3\u0000\u00145E\u001c\u00fbr\u0015\u00ebX'\u00de\u00de\u00e0l)P\u00fb\u00f3\u0089^\u0011\u00b3\u0005]IsG4\u00bf\u00f3S\u008e\u0019@O\u009e$\u00b0*\u00beT~\u001e\u00a3;\u00d5M)Ce\u00f2\u00b0J\u00a4h0\u001a\u009e\u001d\u00cck#]\u00a8\u000e\u00feZ\u00eb\\n\u00d7 \u00cdB\u00c3\u009caR \u00f9t\u00c4\u0007\u00cd\u0019\u00e4\u00f6\u0090\u00ea\u00a1W\u00e8\u00e5J}\u001br^\u00a6i\u00a6\u00e5\u00f3\u00b3(\u00a7(\u00b1\u00ba@\u0098\u001f\u0086\u00dd\u00e3\u001biO\u00e6\u00d6\u00af\u00b9\u00c8\u00eb\u001d\u00d2(\u001e\u00baH\u0092\u00d8\u00abL\u00af\u001d\u00a9~\u008b\u00e0\u00b8\u0005\u0094$5\u0018\u00b6\u0092\u001d\u00d8\u00a2\u00a1\u00a6q\u0019\u0095\u009a\u0084\u00cd\u00e4\u00fajg\u00a2\u00d3\u00fb\u008c\u00880\u00fd\u0018Q\u00ed\u00cc-\u0019U\u00fc\u00e5\u00cc\u00c9\u00da\u00a8\u00d8\u00a6M/\u0088\u00ac\u00b1|\u00ec\u00a4\n\u0092";
                        var19_6 = "\u009c\u00eea1\u00d5\u008b\u0088\u0018u\u00c3\u0090\u00f6Y\u00a6%\u008c5\u0082\u00f3\u0099\u0083\u00c0;q|pc\u00f6OU`\u00f9(\u00b8\u001a\u0018\u00c2ZI\u00fdz\u009ag\u009f\u00dfjo\u00d3\u00c9\u00ad\u00d2\u00a6\u00ec\u00e7\u00f8\u00ecs\u00b2\r\u00c2\u00bc!\u00f7\u00a2\u00bba\\\u00fa\u0085\u0084\u00fa\u00c4\u001a \u009dZ\u00d0\u001d\u0002\u00ca\u008b\u00ac^V\u00b5\u0091@\u000fB\u00ac\u000f\u00f2\bW\u00f0\u00c1$4g\"\u0017$\u00bd\u00d1\u00e7\u00c4\u0010|\u00ea\u00f2\u00fe:\u00f2*H\u00ab0\u008b\u00feS\u00beY\u0086\u0010\u00ecz\u00c2J\u00c2\u00ce\u00d86&]j\u00bf\u000f\u009d\u00fc\u0092 \u00cby)\u0088@PzF\u00a3\u00cb%\u0081\u00a5HQ\u008c\u0013\u00a2|z)\u0013\u00e5\u00b0$\u00e8\u001b\u00e8\u0088\u00f3\u0091\u00c7@\u0098\u0015S\u0003\u00fb\u0084C\u00d3\u0000\u00145E\u001c\u00fbr\u0015\u00ebX'\u00de\u00de\u00e0l)P\u00fb\u00f3\u0089^\u0011\u00b3\u0005]IsG4\u00bf\u00f3S\u008e\u0019@O\u009e$\u00b0*\u00beT~\u001e\u00a3;\u00d5M)Ce\u00f2\u00b0J\u00a4h0\u001a\u009e\u001d\u00cck#]\u00a8\u000e\u00feZ\u00eb\\n\u00d7 \u00cdB\u00c3\u009caR \u00f9t\u00c4\u0007\u00cd\u0019\u00e4\u00f6\u0090\u00ea\u00a1W\u00e8\u00e5J}\u001br^\u00a6i\u00a6\u00e5\u00f3\u00b3(\u00a7(\u00b1\u00ba@\u0098\u001f\u0086\u00dd\u00e3\u001biO\u00e6\u00d6\u00af\u00b9\u00c8\u00eb\u001d\u00d2(\u001e\u00baH\u0092\u00d8\u00abL\u00af\u001d\u00a9~\u008b\u00e0\u00b8\u0005\u0094$5\u0018\u00b6\u0092\u001d\u00d8\u00a2\u00a1\u00a6q\u0019\u0095\u009a\u0084\u00cd\u00e4\u00fajg\u00a2\u00d3\u00fb\u008c\u00880\u00fd\u0018Q\u00ed\u00cc-\u0019U\u00fc\u00e5\u00cc\u00c9\u00da\u00a8\u00d8\u00a6M/\u0088\u00ac\u00b1|\u00ec\u00a4\n\u0092".length();
                        var16_7 = 32;
                        var15_8 = -1;
lbl24:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = 6s.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00ea\u00ed \u008d\u00beF6\u00c3$\u00c3\u00129{\u00cf\u0007=\u00bb\u00c0\u00d1\u009f\u00ae\u00b2~\u00e8\u0010\u0098\u000b[\u0094\u00da17@4V\b\r\u009dSq\u00d7";
                            var19_6 = "\u00ea\u00ed \u008d\u00beF6\u00c3$\u00c3\u00129{\u00cf\u0007=\u00bb\u00c0\u00d1\u009f\u00ae\u00b2~\u00e8\u0010\u0098\u000b[\u0094\u00da17@4V\b\r\u009dSq\u00d7".length();
                            var16_7 = 24;
                            var15_8 = -1;
lbl38:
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
lbl43:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = 6s.a(var21_9).intern();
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
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                6s.c = var20_3;
                6s.d = new String[13];
                6s.k = new HashMap<K, V>(13);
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
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "\u00a8\u00b1-\u00a9\u00b6\u0094\u00ba*=\u00e2+\u00d2\\\u00e3\u00a0\u0081\u001crAH\u00b83R:";
                var5_15 = "\u00a8\u00b1-\u00a9\u00b6\u0094\u00ba*=\u00e2+\u00d2\\\u00e3\u00a0\u0081\u001crAH\u00b83R:".length();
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
lbl82:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "BG\u00b0\u00edv\u00cdP$\u007f\u0002\u008e\u00dc\u0090\u00ba2\u0015";
                    var5_15 = "BG\u00b0\u00edv\u00cdP$\u007f\u0002\u008e\u00dc\u0090\u00ba2\u0015".length();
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
lbl95:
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
lbl108:
                // 1 sources

                ** continue;
            }
        }
        6s.i = var6_12;
        6s.j = new Integer[5];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static native String a(byte[] var0);

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42333))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5048));
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25278)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25279)), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25280), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25281));
            6s.d[n2] = 6s.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static native Object a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25282)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25283)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25284)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42334))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5049));
        if (j[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = i[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25285)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25286)), new IvParameterSpec(new byte[8])};
                    k.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25287), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5050))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5051))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5052))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6s.class, 5053));
            6s.j[n2] = n3;
        }
        return j[n2];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 6s.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25288)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25289)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25290)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (p[n3] != null) {
            return n3;
        }
        Object object = o[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 4;
            case 1 -> 50;
            case 2 -> 28;
            case 3 -> 37;
            case 4 -> 43;
            case 5 -> 18;
            case 6 -> 3;
            case 7 -> 36;
            case 8 -> 19;
            case 9 -> 1;
            case 10 -> 38;
            case 11 -> 13;
            case 12 -> 11;
            case 13 -> 40;
            case 14 -> 57;
            case 15 -> 7;
            case 16 -> 52;
            case 17 -> 14;
            case 18 -> 29;
            case 19 -> 41;
            case 20 -> 47;
            case 21 -> 0;
            case 22 -> 10;
            case 23 -> 60;
            case 24 -> 8;
            case 25 -> 54;
            case 26 -> 26;
            case 27 -> 6;
            case 28 -> 20;
            case 29 -> 23;
            case 30 -> 46;
            case 31 -> 42;
            case 32 -> 58;
            case 33 -> 9;
            case 34 -> 51;
            case 35 -> 32;
            case 36 -> 45;
            case 37 -> 55;
            case 38 -> 48;
            case 39 -> 5;
            case 40 -> 21;
            case 41 -> 27;
            case 42 -> 39;
            case 43 -> 22;
            case 44 -> 35;
            case 45 -> 62;
            case 46 -> 15;
            case 47 -> 33;
            case 48 -> 53;
            case 49 -> 34;
            case 50 -> 61;
            case 51 -> 59;
            case 52 -> 12;
            case 53 -> 49;
            case 54 -> 63;
            case 55 -> 24;
            case 56 -> 31;
            case 57 -> 56;
            case 58 -> 16;
            case 59 -> 17;
            case 60 -> 30;
            case 61 -> 25;
            case 62 -> 44;
            default -> 2;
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
        6s.p[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = o;
        o[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25291);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25292);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25293);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25294);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25295);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25296);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25297);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25298);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25299);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25300);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25301);
        objectArray[11] = Integer.TYPE;
        6s.p[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25302);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25303);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25304);
        objectArray[14] = Double.TYPE;
        6s.p[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25305);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25306);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25307);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25308);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25309);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25310);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25311);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25312);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25313);
        objectArray[23] = Void.TYPE;
        6s.p[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25314);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25315);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25316);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25317);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25318);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25319);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25320);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25321);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25322);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25323);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25324);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25325);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25326);
        objectArray[36] = Boolean.TYPE;
        6s.p[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25327);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25328);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25329);
        objectArray[39] = Long.TYPE;
        6s.p[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25330);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25331);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25332);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25333);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25334);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25335);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25336);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25337);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25338);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25339);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25340);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25341);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25342);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25343);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25344);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25345);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25346);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25347);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25348);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25349);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25350);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25351);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25352);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25353);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25354);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25355);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25356);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25357);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25358);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25359);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25360);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25361);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25362);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25363);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25364);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25365);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25366);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25367);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25368);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25369);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25370);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25371);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25372);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25373);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25374);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25375);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25376);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25377);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25378);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25379);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25380);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25381);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25382);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25383);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25384);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25385);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25386);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25387);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25388);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25389);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25390);
        Object[] objectArray2 = objectArray;
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25391);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 6s.e(l, l2);
            object = o[n];
            try {
                if (!(object instanceof String)) break block2;
                6s.o[n] = clazz = Class.forName(p[n]);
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
        Field field = 6s.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 6s.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 6s.e(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            String string = p[n];
            int n2 = string.indexOf(8);
            Class clazz = 6s.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6s.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6s.c(clazz3, string2, clazz2)) != null) {
                    6s.o[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6s.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6s.o[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25392))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6s.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42335), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25393)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 6s.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 6s.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 6s.e(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = p[n];
                int n3 = string2.indexOf(8);
                clazz3 = 6s.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 6s.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6s.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        6s.o[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25394))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6s.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42336), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6s.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6s.o[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25395))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6s.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6s.class, 42337), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25396)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25397));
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
            if (c == 'S' || c == '\u00fd' || c == 'F' || c == '\u00df') {
                field = 6s.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'S' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fd' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'F' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6s.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'A' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'W' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25398)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25399)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25400)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static native Object b(MethodHandles.Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25401)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25402)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6s.class, 25403)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6s.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(6s.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(6s.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

