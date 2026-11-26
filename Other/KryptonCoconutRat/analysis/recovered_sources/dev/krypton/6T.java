/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.3T;
import dev.krypton.4X;
import dev.krypton.4j;
import dev.krypton.4t;
import dev.krypton.5u;
import dev.krypton.71;
import dev.krypton.7G;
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
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2586;
import net.minecraft.class_2627;
import net.minecraft.class_2669;
import net.minecraft.class_2818;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 6T
extends 5u {
    private static final Set 3;
    private static final List 5;
    private 4X 9;
    private 4j 6;
    private 4X 4;
    private 4t 1;
    private final 2l 8;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String fynEtMjkzu = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6T(int n, short s, short s2) {
        long l;
        long l2 = l = ((long)n << 32 | (long)s << 48 >>> 32 | (long)s2 << 48 >>> 48) ^ b;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35956))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35957));
        int n2 = (int)(l3 >>> 48);
        int n3 = (int)(l3 << 16 >>> 48);
        int n4 = (int)(l3 << 32 >>> 32);
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35958))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35959));
        super(l4);
        this.8 = new 2l((short)n2, (char)n3, n4);
    }

    @Override
    public native void 0(Object[] var1);

    private static Map 2(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35960))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35961));
        HashMap hashMap = new HashMap();
        6T.c("E", hashMap, (Object)6T.c("r", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35962)), (long)l), (Object)new 2l((int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4118)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35963)) ^ l)), (int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4119)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35964)) ^ l)), l2, 0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35965)), (long)l);
        6T.c("E", hashMap, (Object)6T.c("r", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35966)), (long)l), (Object)new 2l((int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4120)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35967)) ^ l)), (int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4121)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35968)) ^ l)), l2, 0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35969)), (long)l);
        6T.c("E", hashMap, (Object)6T.c("r", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35970)), (long)l), (Object)new 2l((int)6T.a("i", (int)179, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35971)) ^ l)), 0, l2, (int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4122)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35972)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35973)), (long)l);
        6T.c("E", hashMap, (Object)6T.c("r", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35974)), (long)l), (Object)new 2l((int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4123)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35975)) ^ l)), (int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4124)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35976)) ^ l)), l2, (int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4125)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35977)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35978)), (long)l);
        6T.c("E", hashMap, (Object)6T.c("r", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35979)), (long)l), (Object)new 2l((int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4126)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35980)) ^ l)), (int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4127)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35981)) ^ l)), l2, (int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4128)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35982)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35983)), (long)l);
        6T.c("E", hashMap, (Object)6T.c("r", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35984)), (long)l), (Object)new 2l((int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4129)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35985)) ^ l)), 0, l2, (int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4130)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35986)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35987)), (long)l);
        6T.c("E", hashMap, (Object)6T.c("r", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35988)), (long)l), (Object)new 2l((int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4131)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35989)) ^ l)), (int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4132)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35990)) ^ l)), l2, (int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4133)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35991)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35992)), (long)l);
        6T.c("E", hashMap, (Object)6T.c("r", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35993)), (long)l), (Object)new 2l((int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4134)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35994)) ^ l)), (int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4135)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35995)) ^ l)), l2, (int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4136)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35996)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35997)), (long)l);
        6T.c("E", hashMap, (Object)6T.c("r", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35998)), (long)l), (Object)new 2l((int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4137)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 35999)) ^ l)), (int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4138)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36000)) ^ l)), l2, (int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4139)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36001)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36002)), (long)l);
        6T.c("E", hashMap, (Object)6T.c("r", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36003)), (long)l), (Object)new 2l((int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4140)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36004)) ^ l)), (int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4141)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36005)) ^ l)), l2, 0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36006)), (long)l);
        return hashMap;
    }

    @3T
    public void 2z(71 var1_1) {
        long l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36007));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36008))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36009));
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = var1_1;
        6T.c("E", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36010)), (long)l);
    }

    private 2l 8(Object[] objectArray) {
        CallSite callSite;
        block43: {
            block44: {
                Object object;
                CallSite callSite2;
                0Z[] zArray;
                long l;
                long l2;
                long l3;
                int n;
                long l4;
                block33: {
                    class_2586 class_25862;
                    block34: {
                        CallSite callSite3;
                        block37: {
                            block38: {
                                CallSite callSite4;
                                block35: {
                                    block36: {
                                        block27: {
                                            block28: {
                                                CallSite callSite5;
                                                block31: {
                                                    block32: {
                                                        CallSite callSite6;
                                                        block29: {
                                                            block30: {
                                                                l4 = (Long)objectArray[1];
                                                                class_25862 = (class_2586)objectArray[0];
                                                                n = (Integer)objectArray[2];
                                                                long l5 = l4 = b ^ l4;
                                                                l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36011))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36012));
                                                                l2 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36013))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36014));
                                                                l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36015))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36016));
                                                                zArray = 7G.1();
                                                                callSite2 = 6T.c("E", (Object)6T.c("E", (Object)class_25862, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36017)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36018)), (long)l4);
                                                                try {
                                                                    object = class_25862 instanceof class_2627;
                                                                    if (zArray != null) break block27;
                                                                    if (!object) break block28;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 6T.a(q);
                                                                }
                                                                Object[] objectArray2 = new Object[2];
                                                                objectArray2[1] = callSite2;
                                                                objectArray2[0] = l3;
                                                                callSite6 = 6T.c("E", (Object)6T.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36019)), (long)l4), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36020)), (long)l4);
                                                                try {
                                                                    callSite5 = callSite6;
                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36021)) <= l4 || zArray != null) break block29;
                                                                    if (callSite5 != null) break block30;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 6T.a(q);
                                                                }
                                                                Object[] objectArray3 = new Object[2];
                                                                objectArray3[1] = 6T.c("r", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36023)), (long)l4);
                                                                objectArray3[0] = l3;
                                                                callSite6 = 6T.c("E", (Object)6T.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36022)), (long)l4), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36024)), (long)l4);
                                                            }
                                                            callSite5 = callSite6;
                                                        }
                                                        try {
                                                            try {
                                                                if (zArray != null) break block31;
                                                                if (callSite5 == null) break block32;
                                                            }
                                                            catch (2Q q) {
                                                                throw 6T.a(q);
                                                            }
                                                            Object[] objectArray4 = new Object[2];
                                                            objectArray4[1] = l2;
                                                            objectArray4[0] = callSite6;
                                                            Object[] objectArray5 = new Object[2];
                                                            objectArray5[1] = n;
                                                            objectArray5[0] = l;
                                                            callSite5 = 6T.c("E", (Object)6T.c("E", (Object)6T.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36025)), (long)l4), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36026)), (long)l4), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36027)), (long)l4);
                                                            break block31;
                                                        }
                                                        catch (2Q q) {
                                                            throw 6T.a(q);
                                                        }
                                                    }
                                                    callSite5 = null;
                                                }
                                                return callSite5;
                                            }
                                            object = 6T.c("E", (Object)6T.c("r", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36028)), (long)l4), (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36029)), (long)l4);
                                        }
                                        try {
                                            if (zArray != null) break block33;
                                            if (!object) break block34;
                                        }
                                        catch (2Q q) {
                                            throw 6T.a(q);
                                        }
                                        Object[] objectArray6 = new Object[2];
                                        objectArray6[1] = callSite2;
                                        objectArray6[0] = l3;
                                        callSite4 = 6T.c("E", (Object)6T.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36030)), (long)l4), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36031)), (long)l4);
                                        try {
                                            callSite3 = callSite4;
                                            if (l4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36032)) || zArray != null) break block35;
                                            if (callSite3 != null) break block36;
                                        }
                                        catch (2Q q) {
                                            throw 6T.a(q);
                                        }
                                        Object[] objectArray7 = new Object[2];
                                        objectArray7[1] = 6T.c("r", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36034)), (long)l4);
                                        objectArray7[0] = l3;
                                        callSite4 = 6T.c("E", (Object)6T.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36033)), (long)l4), (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36035)), (long)l4);
                                    }
                                    callSite3 = callSite4;
                                }
                                try {
                                    try {
                                        if (zArray != null) break block37;
                                        if (callSite3 == null) break block38;
                                    }
                                    catch (2Q q) {
                                        throw 6T.a(q);
                                    }
                                    Object[] objectArray8 = new Object[2];
                                    objectArray8[1] = l2;
                                    objectArray8[0] = callSite4;
                                    Object[] objectArray9 = new Object[2];
                                    objectArray9[1] = n;
                                    objectArray9[0] = l;
                                    callSite3 = 6T.c("E", (Object)6T.c("E", (Object)6T.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36036)), (long)l4), (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36037)), (long)l4), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36038)), (long)l4);
                                    break block37;
                                }
                                catch (2Q q) {
                                    throw 6T.a(q);
                                }
                            }
                            callSite3 = null;
                        }
                        return callSite3;
                    }
                    object = class_25862 instanceof class_2669;
                }
                if (object) {
                    CallSite callSite7;
                    block41: {
                        block42: {
                            CallSite callSite8;
                            block39: {
                                block40: {
                                    Object[] objectArray10 = new Object[2];
                                    objectArray10[1] = callSite2;
                                    objectArray10[0] = l3;
                                    callSite8 = 6T.c("E", (Object)6T.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36039)), (long)l4), (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36040)), (long)l4);
                                    try {
                                        callSite7 = callSite8;
                                        if (l4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36041)) || zArray != null) break block39;
                                        if (callSite7 != null) break block40;
                                    }
                                    catch (2Q q) {
                                        throw 6T.a(q);
                                    }
                                    Object[] objectArray11 = new Object[2];
                                    objectArray11[1] = 6T.c("r", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36043)), (long)l4);
                                    objectArray11[0] = l3;
                                    callSite8 = 6T.c("E", (Object)6T.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36042)), (long)l4), (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36044)), (long)l4);
                                }
                                callSite7 = callSite8;
                            }
                            try {
                                try {
                                    if (zArray != null) break block41;
                                    if (callSite7 == null) break block42;
                                }
                                catch (2Q q) {
                                    throw 6T.a(q);
                                }
                                Object[] objectArray12 = new Object[2];
                                objectArray12[1] = l2;
                                objectArray12[0] = callSite8;
                                Object[] objectArray13 = new Object[2];
                                objectArray13[1] = n;
                                objectArray13[0] = l;
                                callSite7 = 6T.c("E", (Object)6T.c("E", (Object)6T.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36045)), (long)l4), (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36046)), (long)l4), (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36047)), (long)l4);
                                break block41;
                            }
                            catch (2Q q) {
                                throw 6T.a(q);
                            }
                        }
                        callSite7 = null;
                    }
                    return callSite7;
                }
                Object[] objectArray14 = new Object[2];
                objectArray14[1] = callSite2;
                objectArray14[0] = l3;
                CallSite callSite9 = 6T.c("E", (Object)6T.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36048)), (long)l4), (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36049)), (long)l4);
                try {
                    try {
                        callSite = callSite9;
                        if (zArray != null) break block43;
                        if (callSite == null) break block44;
                    }
                    catch (2Q q) {
                        throw 6T.a(q);
                    }
                    Object[] objectArray15 = new Object[2];
                    objectArray15[1] = l2;
                    objectArray15[0] = callSite9;
                    Object[] objectArray16 = new Object[2];
                    objectArray16[1] = n;
                    objectArray16[0] = l;
                    callSite = 6T.c("E", (Object)6T.c("E", (Object)6T.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36050)), (long)l4), (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36051)), (long)l4), (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36052)), (long)l4);
                    break block43;
                }
                catch (2Q q) {
                    throw 6T.a(q);
                }
            }
            callSite = null;
        }
        return callSite;
    }

    /*
     * Unable to fully structure code
     */
    private void 2D(Object[] var1_1) {
        var2_2 = (Long)var1_1[1];
        var4_3 = (71)var1_1[0];
        v0 = var2_2 = 6T.b ^ var2_2;
        var5_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36053))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36054));
        var7_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36055))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36056));
        var9_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36057))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36058));
        var11_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36059))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36060));
        var13_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36061))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36062));
        var15_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36063))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36064));
        var17_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36065))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36066));
        var19_11 = 7G.1();
        v1 = new Object[1];
        v1[0] = var9_6;
        var20_12 = 6T.c("E", (Object)6T.c("\u00ee", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36067)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36068)), (long)var2_2);
        block16: while (true) {
            block28: {
                try {
                    if (6T.c("E", (Object)var20_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36069)), (long)var2_2) == false) break;
                    v2 = 6T.c("E", (Object)var20_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36070)), (long)var2_2);
                }
                catch (2Q v3) {
                    throw 6T.a(v3);
                }
                block17: while (true) {
                    var21_13 = (class_2818)v2;
                    v4 = new Object[4];
                    v4[3] = (int)6T.c("h", (Object)6T.c("E", (Object)var21_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36074)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36075)), (long)var2_2);
                    v4[2] = (int)6T.c("h", (Object)6T.c("E", (Object)var21_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36072)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36073)), (long)var2_2);
                    v4[1] = var7_5;
                    v4[0] = 6T.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36071)), (long)var2_2);
                    if (6T.c("\u00ee", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36076)), (long)var2_2) == false) continue block16;
                    var22_14 = 6T.c("E", (Object)6T.c("E", (Object)var21_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36077)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36078)), (long)var2_2);
                    while (6T.c("E", (Object)var22_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36079)), (long)var2_2) != false) {
                        block25: {
                            block26: {
                                block27: {
                                    block24: {
                                        var23_15 = (class_2338)6T.c("E", (Object)var22_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36080)), (long)var2_2);
                                        v2 = this;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36081)) <= var2_2) continue block17;
                                        v2 = 6T.c("E", (Object)6T.c("h", (Object)6T.c("h", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36082)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36083)), (long)var2_2), (Object)var23_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36084)), (long)var2_2);
                                        if (var19_11 == null) ** break;
                                        continue block17;
                                        var24_16 = v2;
                                        if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36085))) continue block16;
                                        try {
                                            if (var24_16 == null) {
                                                continue;
                                            }
                                        }
                                        catch (2Q v5) {
                                            throw 6T.a(v5);
                                        }
                                        v6 = new Object[1];
                                        v6[0] = var15_9;
                                        v7 = new Object[3];
                                        v7[2] = (int)6T.c("E", (Object)6T.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36086)), (long)var2_2), (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36087)), (long)var2_2);
                                        v7[1] = var17_10;
                                        v7[0] = var24_16;
                                        var25_17 = 6T.c("E", (Object)this, (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36088)), (long)var2_2);
                                        try {
                                            if (var25_17 == null) {
                                                continue;
                                            }
                                        }
                                        catch (2Q v8) {
                                            throw 6T.a(v8);
                                        }
                                        var26_18 = (double)6T.c("E", (Object)var23_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36089)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6T.class, 2134));
                                        var28_19 = (double)6T.c("E", (Object)var23_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36090)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6T.class, 2135));
                                        var30_20 = (double)6T.c("E", (Object)var23_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36091)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6T.class, 2136));
                                        var32_21 = (double)6T.c("E", (Object)var23_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36092)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6T.class, 2137));
                                        var34_22 = (double)6T.c("E", (Object)var23_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36093)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6T.class, 2138));
                                        var36_23 = (double)6T.c("E", (Object)var23_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36094)), (long)var2_2) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6T.class, 2139));
                                        try {
                                            try {
                                                v9 = new Object[11];
                                                v9[10] = var13_8;
                                                v9[9] = 0;
                                                v9[8] = 6T.c("r", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36096)), (long)var2_2);
                                                v9[7] = var25_17;
                                                v9[6] = var25_17;
                                                v9[5] = var36_23;
                                                v9[4] = var34_22;
                                                v9[3] = var32_21;
                                                v9[2] = var30_20;
                                                v9[1] = var28_19;
                                                v9[0] = var26_18;
                                                6T.c("E", (Object)6T.c("h", (Object)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36095)), (long)var2_2), (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36097)), (long)var2_2);
                                                v10 = this;
                                                if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36098)) || var19_11 != null) break block24;
                                                if (6T.c("E", (Object)6T.c("h", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36099)), (long)var2_2), (long)var11_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36100)), (long)var2_2) == false) break block25;
                                            }
                                            catch (2Q v11) {
                                                throw 6T.a(v11);
                                            }
                                            v10 = this;
                                        }
                                        catch (2Q v12) {
                                            throw 6T.a(v12);
                                        }
                                    }
                                    try {
                                        try {
                                            v13 = var19_11;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36101)) < var2_2) break block26;
                                            if (v13 != null) break block27;
                                            if (6T.c("h", (Object)6T.c("h", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36102)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36103)), (long)var2_2) == null) break block25;
                                        }
                                        catch (2Q v14) {
                                            throw 6T.a(v14);
                                        }
                                        v10 = this;
                                    }
                                    catch (2Q v15) {
                                        throw 6T.a(v15);
                                    }
                                }
                                v16 = new Object[3];
                                v16[2] = (int)6T.a("i", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4142)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36104)) ^ var2_2));
                                v16[1] = var17_10;
                                v13 = v16;
                                v16[0] = var24_16;
                            }
                            var38_24 = 6T.c("E", (Object)v10, (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36105)), (long)var2_2);
                            if (var2_2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36106))) {
                                try {
                                    if (var38_24 != null) {
                                        v17 = new Object[8];
                                        v17[7] = var38_24;
                                        v17[6] = (double)6T.c("h", (Object)6T.c("r", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36112)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36113)), (long)var2_2);
                                        v17[5] = (double)6T.c("h", (Object)6T.c("r", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36110)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36111)), (long)var2_2);
                                        v17[4] = (double)6T.c("h", (Object)6T.c("r", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36108)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36109)), (long)var2_2);
                                        v17[3] = var30_20 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6T.class, 2142));
                                        v17[2] = var28_19 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6T.class, 2141));
                                        v17[1] = var5_4;
                                        v17[0] = var26_18 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6T.class, 2140));
                                        6T.c("E", (Object)6T.c("h", (Object)var4_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36107)), (long)var2_2), (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36114)), (long)var2_2);
                                    }
                                }
                                catch (2Q v18) {
                                    throw 6T.a(v18);
                                }
                            }
                        }
                        v19 = var19_11;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36115)) >= var2_2) {
                            if (v19 == null) continue;
                        }
                        break block28;
                    }
                    break;
                }
                v19 = var19_11;
            }
            if (v19 != null) break;
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(6T.class, 15);
                6T.b = dev.krypton.d.a(-3126031912034425589L, 1495431961647107607L, MethodHandles.lookup().lookupClass()).a(193726466399253L);
                var11 = 6T.b ^ 102129342775125L;
                6T.i = new Object[137];
                6T.j = new String[137];
                6T.b();
                6T.e = new HashMap<K, V>(13);
                var0_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var11 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var11 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var6_3 = new long[63];
                var3_4 = 0;
                var4_5 = "\u00e3\u00b2\u00c7/\u00ca\u00dcM\u00c6\t`\u009b p\u00a8\u00f7\u00904\u00a2\u00f5\u00b9\\/\u00bd\u00bc?|\u00f7\u00c6#C\u0001\u00e3\u00ff\u0016@4\u0083vH\u00a1Q\u00bc\u0088\u0097\u00c5r[B}\u00f1Q\u00faa\u00ab\u00fd\u00afP<OE((#Y\u00931\u00ee\u00e2\u0016\u00e8$\u00d1\u00f7\u00ab\u008f\u00bb\u00f2\u00d9\u00a6\u009b\u00f7\u001f(9(\u00ce\u0082\u00b8d\u0087\u00b6\u00a3'\u00d1\u0084\u00a6\u0092\u00d7\n6\u00a2\u00de.6o;\u009f\u00be\u0083u\u00e9\u00df8H\u00ba\u00c9T\u0094\u0096\u00a2\u00b7:\u0010s\u00ed\u00d8\u00d3<\u00ef\u00fat\u0018.{\u00a2\u0015\u00b9\u0097F\u0018\u00cc\u00ce\u00c9\u00f9\u0015M@G.\u0092\u007f\u00a8\u00ffA\u00d2\u00ca\u00b9\u00a9\u00e8\u00a1\u0002$\u00e3L\u009f\u0093j.+*\u00a9\u00d5\r\u0093\u00f4\u00e4\u00b9\u00beg\"\u0001\u00d8u\u00f1\u00d9>\u008e@\u00c2?\u00b8f\u008dc4\u00ec\u00c6\u00d2\u0089\u00de\u001f\u00fbm\u00d6\u00c5`\"o\u00f0\u0019\u00d0\u00b2\u00b8^\u0000\u00f9\u00dd;A\u00ab\u00f1\u00de\u0000T\u00b1\u0098\b\u00f0k\u00ec\u00d1z\u0096XB\u00e7U\"\u00bb\u0016\u00aa\u00b2\t]\u00ed\u0002\u00e9\u00fb.\u00ac\u0091O\u00feF+o\u0094\u0086\u00c6\u0081\u00c7\u00baT\u0089\n\u00ec\u00a1u\u0089rr-\u008f3\u001cW\u0015\u00be\u00ec+ 460\u00cbrI\u00fe\u00b7\u00ab\u00d5\u00bb\u0087'\u0085\u00a1\u00ab\u00e5\u0086\u00f2\u008a\u00f6Y\u0093\u00b4\u001d\u00bd?e\u00bd\u0085\u009b>\u0085L\u0010\u0082m\u00dc\u00df\u000b\u008eF\u00b3 \u00f9a\u00c6\u00d9\u00a2\u00cc\u0093\u00daA\u0013\u0011\u00ee\u00b9\u00e7O#0\u00b7\u00ed>\u0082=\u0093\u00ec\u00d0;4l'\u00a5\t\u00b1\u00b5\u00d4\u009aC\u008d\u00be\u00bc<\u00d5\u00c1\u00b3\u00a3\nzDK:\u00b8\u00ac(E\u00c2\u00ab\u0005<;[ec\u0012\u0091S\u00df\u00a3\u0017\u00ce\"t\u00cfv\u00bd\u00aa\u00ec\u00e9\u00f9.[`\u00fb\u000e\u0087\u0086\u009b\u00ab\u0016\u00cb|9\u0016\u0017\u00d0\u00bb\u00e3\u00d1\u00fb\u00f2\u00d6Kk\u00ea\\\u0001L\u00a2\u00e3\u00ce\u00f4\u0095Q**$\u001a\u00bc\r4\u00fe\u0092 \u00e5\u00e4\u00b5\u008ft\u00da\u00f9\u0012\u00d8\u001a\u00f6\u00ad\u0005>\u0013\u00c2\u0092\u0080\u0002N\u008b\u00c2\u0099\u00c1\u00c2\u00b5*!%X;\u00e6\u00d8\u00fc]]\u00a0{\u000f\u00b3\u00fe\u00a1";
                var5_6 = "\u00e3\u00b2\u00c7/\u00ca\u00dcM\u00c6\t`\u009b p\u00a8\u00f7\u00904\u00a2\u00f5\u00b9\\/\u00bd\u00bc?|\u00f7\u00c6#C\u0001\u00e3\u00ff\u0016@4\u0083vH\u00a1Q\u00bc\u0088\u0097\u00c5r[B}\u00f1Q\u00faa\u00ab\u00fd\u00afP<OE((#Y\u00931\u00ee\u00e2\u0016\u00e8$\u00d1\u00f7\u00ab\u008f\u00bb\u00f2\u00d9\u00a6\u009b\u00f7\u001f(9(\u00ce\u0082\u00b8d\u0087\u00b6\u00a3'\u00d1\u0084\u00a6\u0092\u00d7\n6\u00a2\u00de.6o;\u009f\u00be\u0083u\u00e9\u00df8H\u00ba\u00c9T\u0094\u0096\u00a2\u00b7:\u0010s\u00ed\u00d8\u00d3<\u00ef\u00fat\u0018.{\u00a2\u0015\u00b9\u0097F\u0018\u00cc\u00ce\u00c9\u00f9\u0015M@G.\u0092\u007f\u00a8\u00ffA\u00d2\u00ca\u00b9\u00a9\u00e8\u00a1\u0002$\u00e3L\u009f\u0093j.+*\u00a9\u00d5\r\u0093\u00f4\u00e4\u00b9\u00beg\"\u0001\u00d8u\u00f1\u00d9>\u008e@\u00c2?\u00b8f\u008dc4\u00ec\u00c6\u00d2\u0089\u00de\u001f\u00fbm\u00d6\u00c5`\"o\u00f0\u0019\u00d0\u00b2\u00b8^\u0000\u00f9\u00dd;A\u00ab\u00f1\u00de\u0000T\u00b1\u0098\b\u00f0k\u00ec\u00d1z\u0096XB\u00e7U\"\u00bb\u0016\u00aa\u00b2\t]\u00ed\u0002\u00e9\u00fb.\u00ac\u0091O\u00feF+o\u0094\u0086\u00c6\u0081\u00c7\u00baT\u0089\n\u00ec\u00a1u\u0089rr-\u008f3\u001cW\u0015\u00be\u00ec+ 460\u00cbrI\u00fe\u00b7\u00ab\u00d5\u00bb\u0087'\u0085\u00a1\u00ab\u00e5\u0086\u00f2\u008a\u00f6Y\u0093\u00b4\u001d\u00bd?e\u00bd\u0085\u009b>\u0085L\u0010\u0082m\u00dc\u00df\u000b\u008eF\u00b3 \u00f9a\u00c6\u00d9\u00a2\u00cc\u0093\u00daA\u0013\u0011\u00ee\u00b9\u00e7O#0\u00b7\u00ed>\u0082=\u0093\u00ec\u00d0;4l'\u00a5\t\u00b1\u00b5\u00d4\u009aC\u008d\u00be\u00bc<\u00d5\u00c1\u00b3\u00a3\nzDK:\u00b8\u00ac(E\u00c2\u00ab\u0005<;[ec\u0012\u0091S\u00df\u00a3\u0017\u00ce\"t\u00cfv\u00bd\u00aa\u00ec\u00e9\u00f9.[`\u00fb\u000e\u0087\u0086\u009b\u00ab\u0016\u00cb|9\u0016\u0017\u00d0\u00bb\u00e3\u00d1\u00fb\u00f2\u00d6Kk\u00ea\\\u0001L\u00a2\u00e3\u00ce\u00f4\u0095Q**$\u001a\u00bc\r4\u00fe\u0092 \u00e5\u00e4\u00b5\u008ft\u00da\u00f9\u0012\u00d8\u001a\u00f6\u00ad\u0005>\u0013\u00c2\u0092\u0080\u0002N\u008b\u00c2\u0099\u00c1\u00c2\u00b5*!%X;\u00e6\u00d8\u00fc]]\u00a0{\u000f\u00b3\u00fe\u00a1".length();
                var2_7 = 0;
                while (true) {
                    var7_8 = var4_5.substring(var2_7, var2_7 += 8).getBytes("ISO-8859-1");
                    v3 = var6_3;
                    v4 = var3_4++;
                    v5 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[2] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl30:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_7 < var5_6) ** continue;
                    var4_5 = "h\u00a9\u0000\u00ab\u000fI;\u00c6\u00c5\u00da[\u0000\u00b85\u008d\u00b1";
                    var5_6 = "h\u00a9\u0000\u00ab\u000fI;\u00c6\u00c5\u00da[\u0000\u00b85\u008d\u00b1".length();
                    var2_7 = 0;
                    while (true) {
                        var7_8 = var4_5.substring(var2_7, var2_7 += 8).getBytes("ISO-8859-1");
                        v3 = var6_3;
                        v4 = var3_4++;
                        v5 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[2] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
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
                    if (var2_7 < var5_6) ** continue;
                    break block9;
                    break;
                }
            }
            var8_9 = v5;
            var10_10 = var0_1.doFinal(new byte[]{(byte)(var8_9 >>> 56), (byte)(var8_9 >>> 48), (byte)(var8_9 >>> 40), (byte)(var8_9 >>> 32), (byte)(var8_9 >>> 24), (byte)(var8_9 >>> 16), (byte)(var8_9 >>> 8), (byte)var8_9});
            v7 = ((long)var10_10[0] & 255L) << 56 | ((long)var10_10[1] & 255L) << 48 | ((long)var10_10[2] & 255L) << 40 | ((long)var10_10[3] & 255L) << 32 | ((long)var10_10[4] & 255L) << 24 | ((long)var10_10[5] & 255L) << 16 | ((long)var10_10[6] & 255L) << 8 | (long)var10_10[7] & 255L;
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
        6T.c = var6_3;
        6T.d = new Integer[63];
        6T.3 = 6T.c("\u00ee", (Object)6T.c("r", (long)174350777797659030L, (long)var11), (Object)6T.c("r", (long)173642135448640264L, (long)var11), (Object)6T.c("r", (long)179877979374190507L, (long)var11), (Object)6T.c("r", (long)175021989035838107L, (long)var11), (Object)6T.c("r", (long)173978942523750140L, (long)var11), (Object)6T.c("r", (long)173861155901851142L, (long)var11), (Object)6T.c("r", (long)171518213858510526L, (long)var11), (Object)6T.c("r", (long)173753675406460868L, (long)var11), (long)172963431309155084L, (long)var11);
        v8 = new class_2248[6T.a("i", (int)24182, (long)(43879591637108958L ^ var11))];
        v8[0] = 6T.c("r", (long)179672401887041463L, (long)var11);
        v8[1] = 6T.c("r", (long)173296028536857451L, (long)var11);
        v8[2] = 6T.c("r", (long)171469212991413274L, (long)var11);
        v8[3] = 6T.c("r", (long)174350777797659030L, (long)var11);
        v8[4] = 6T.c("r", (long)173642135448640264L, (long)var11);
        v8[5] = 6T.c("r", (long)179877979374190507L, (long)var11);
        v8[6T.a("i", (int)9951, (long)(2652597835824574548L ^ var11))] = 6T.c("r", (long)175021989035838107L, (long)var11);
        v8[6T.a("i", (int)26248, (long)(5084236941493563416L ^ var11))] = 6T.c("r", (long)173978942523750140L, (long)var11);
        v8[6T.a("i", (int)24922, (long)(1583203439249356771L ^ var11))] = 6T.c("r", (long)173861155901851142L, (long)var11);
        v8[6T.a("i", (int)16901, (long)(1975752147535582388L ^ var11))] = 6T.c("r", (long)171518213858510526L, (long)var11);
        v8[6T.a("i", (int)3245, (long)(2155324585142950448L ^ var11))] = 6T.c("r", (long)173753675406460868L, (long)var11);
        v8[6T.a("i", (int)15299, (long)(922227763930738000L ^ var11))] = 6T.c("r", (long)173944099808777139L, (long)var11);
        v8[6T.a("i", (int)19707, (long)(4100346089357564521L ^ var11))] = 6T.c("r", (long)173069982596849826L, (long)var11);
        v8[6T.a("i", (int)11738, (long)(6373133019587525452L ^ var11))] = 6T.c("r", (long)172584536455464799L, (long)var11);
        v8[6T.a("i", (int)1816, (long)(442963702011400637L ^ var11))] = 6T.c("r", (long)172655233119217812L, (long)var11);
        v8[6T.a("i", (int)10820, (long)(3743633671535639758L ^ var11))] = 6T.c("r", (long)171401500292798930L, (long)var11);
        v8[6T.a("i", (int)23836, (long)(93362276666952589L ^ var11))] = 6T.c("r", (long)167347753728927183L, (long)var11);
        v8[6T.a("i", (int)18043, (long)(5578895443179720903L ^ var11))] = 6T.c("r", (long)180000016729861329L, (long)var11);
        v8[6T.a("i", (int)12026, (long)(6424244361509648470L ^ var11))] = 6T.c("r", (long)173151595453591271L, (long)var11);
        v8[6T.a("i", (int)23923, (long)(2178326957032852436L ^ var11))] = 6T.c("r", (long)179162327610619356L, (long)var11);
        v8[6T.a("i", (int)20961, (long)(4274268927232165711L ^ var11))] = 6T.c("r", (long)172189626033341030L, (long)var11);
        v8[6T.a("i", (int)5501, (long)(8890752193730184156L ^ var11))] = 6T.c("r", (long)174401092002066565L, (long)var11);
        v8[6T.a("i", (int)15578, (long)(5552954860498266744L ^ var11))] = 6T.c("r", (long)180126923416103682L, (long)var11);
        v8[6T.a("i", (int)24485, (long)(8378406097667705122L ^ var11))] = 6T.c("r", (long)173229630483154623L, (long)var11);
        v8[6T.a("i", (int)3589, (long)(2899423381483624602L ^ var11))] = 6T.c("r", (long)175415386440407476L, (long)var11);
        v8[6T.a("i", (int)90, (long)(5824241175151122149L ^ var11))] = 6T.c("r", (long)174035716172064412L, (long)var11);
        v8[6T.a("i", (int)3336, (long)(6750751263814228908L ^ var11))] = 6T.c("r", (long)174134355766159427L, (long)var11);
        v8[6T.a("i", (int)32156, (long)(1751787781975304968L ^ var11))] = 6T.c("r", (long)174496460333390678L, (long)var11);
        v8[6T.a("i", (int)9657, (long)(7383240169513857841L ^ var11))] = 6T.c("r", (long)173734515779587731L, (long)var11);
        v8[6T.a("i", (int)10961, (long)(644722802932071530L ^ var11))] = 6T.c("r", (long)174936164989389074L, (long)var11);
        v8[6T.a("i", (int)24329, (long)(3751729462286469512L ^ var11))] = 6T.c("r", (long)172120234050712694L, (long)var11);
        v8[6T.a("i", (int)11402, (long)(6732615097128794684L ^ var11))] = 6T.c("r", (long)172491225201550039L, (long)var11);
        v8[6T.a("i", (int)8087, (long)(2874303567539276047L ^ var11))] = 6T.c("r", (long)174977548007888311L, (long)var11);
        v8[6T.a("i", (int)5485, (long)(8801679397134369777L ^ var11))] = 6T.c("r", (long)171747820742382240L, (long)var11);
        v8[6T.a("i", (int)1189, (long)(7219822872494772759L ^ var11))] = 6T.c("r", (long)180042509341656184L, (long)var11);
        v8[6T.a("i", (int)4949, (long)(2591550295592109525L ^ var11))] = 6T.c("r", (long)172367891869933329L, (long)var11);
        v8[6T.a("i", (int)10453, (long)(5787926139468955224L ^ var11))] = 6T.c("r", (long)179579968337324366L, (long)var11);
        v8[6T.a("i", (int)11342, (long)(4228075764874328778L ^ var11))] = 6T.c("r", (long)179276092436861646L, (long)var11);
        v8[6T.a("i", (int)5796, (long)(7584834233630261259L ^ var11))] = 6T.c("r", (long)172262085016042294L, (long)var11);
        v8[6T.a("i", (int)3340, (long)(2045623881569737621L ^ var11))] = 6T.c("r", (long)167318339416745027L, (long)var11);
        6T.5 = 6T.c("\u00ee", (Object)v8, (long)179464020533114253L, (long)var11);
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36116))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4143));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21481)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21482)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21483), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4144))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4145))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4146))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6T.class, 4147));
            6T.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 6T.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21484)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21485)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21486)) + methodType.toString(), exception);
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
            case 0 -> 54;
            case 1 -> 61;
            case 2 -> 29;
            case 3 -> 7;
            case 4 -> 21;
            case 5 -> 15;
            case 6 -> 18;
            case 7 -> 36;
            case 8 -> 53;
            case 9 -> 4;
            case 10 -> 13;
            case 11 -> 56;
            case 12 -> 43;
            case 13 -> 41;
            case 14 -> 32;
            case 15 -> 60;
            case 16 -> 47;
            case 17 -> 11;
            case 18 -> 28;
            case 19 -> 50;
            case 20 -> 23;
            case 21 -> 58;
            case 22 -> 35;
            case 23 -> 30;
            case 24 -> 33;
            case 25 -> 46;
            case 26 -> 8;
            case 27 -> 31;
            case 28 -> 9;
            case 29 -> 5;
            case 30 -> 42;
            case 31 -> 63;
            case 32 -> 34;
            case 33 -> 51;
            case 34 -> 27;
            case 35 -> 3;
            case 36 -> 2;
            case 37 -> 55;
            case 38 -> 40;
            case 39 -> 20;
            case 40 -> 59;
            case 41 -> 44;
            case 42 -> 49;
            case 43 -> 6;
            case 44 -> 24;
            case 45 -> 52;
            case 46 -> 57;
            case 47 -> 16;
            case 48 -> 0;
            case 49 -> 38;
            case 50 -> 22;
            case 51 -> 37;
            case 52 -> 45;
            case 53 -> 1;
            case 54 -> 25;
            case 55 -> 17;
            case 56 -> 19;
            case 57 -> 48;
            case 58 -> 62;
            case 59 -> 12;
            case 60 -> 14;
            case 61 -> 10;
            case 62 -> 39;
            default -> 26;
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
        6T.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21487);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21488);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21489);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21490);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21491);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21492);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21493);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21494);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21495);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21496);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21497);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21498);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21499);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21500);
        objectArray[14] = Boolean.TYPE;
        6T.j[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21501);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21502);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21503);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21504);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21505);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21506);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21507);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21508);
        objectArray[22] = Void.TYPE;
        6T.j[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21509);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21510);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21511);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21512);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21513);
        objectArray[27] = Integer.TYPE;
        6T.j[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21514);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21515);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21516);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21517);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21518);
        objectArray[32] = Double.TYPE;
        6T.j[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21519);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21520);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21521);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21522);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21523);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21524);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21525);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21526);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21527);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21528);
        objectArray[42] = Long.TYPE;
        6T.j[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21529);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21530);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21531);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21532);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21533);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21534);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21535);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21536);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21537);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21538);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21539);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21540);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21541);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21542);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21543);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21544);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21545);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21546);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21547);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21548);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21549);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21550);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21551);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21552);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21553);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21554);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21555);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21556);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21557);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21558);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21559);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21560);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21561);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21562);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21563);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21564);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21565);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21566);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21567);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21568);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21569);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21570);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21571);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21572);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21573);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21574);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21575);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21576);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21577);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21578);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21579);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21580);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21581);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21582);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21583);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21584);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21585);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21586);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21587);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21588);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21589);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21590);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21591);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21592);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21593);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21594);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21595);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21596);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21597);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21598);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21599);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21600);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21601);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21602);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21603);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21604);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21605);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21606);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21607);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21608);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21609);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21610);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21611);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21612);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21613);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21614);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21615);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21616);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21617);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21618);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21619);
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21620);
        objectArray[134] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21621);
        objectArray[135] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21622);
        Object[] objectArray2 = objectArray;
        objectArray[136] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21623);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 6T.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                6T.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 6T.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 6T.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 6T.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 6T.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6T.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6T.c(clazz3, string2, clazz2)) != null) {
                    6T.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6T.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6T.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21624))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6T.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36117), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21625)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 6T.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 6T.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 6T.e(l, l2);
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
                clazz3 = 6T.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 6T.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6T.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        6T.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21626))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6T.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36118), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6T.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6T.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21627))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6T.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6T.class, 36119), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21628)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21629));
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
            if (c == 'h' || c == '\u00c9' || c == 'r' || c == '\u00fa') {
                field = 6T.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'h' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c9' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'r' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6T.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'E' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00ee' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21630)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21631)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21632)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 6T.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21633)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21634)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6T.class, 21635)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6T.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(6T.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

