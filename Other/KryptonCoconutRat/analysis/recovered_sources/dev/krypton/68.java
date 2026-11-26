/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.1;
import dev.krypton.49;
import dev.krypton.4j;
import dev.krypton.5u;
import dev.krypton.Constants;
import dev.krypton.d;
import java.io.InputStream;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10055;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_12079;
import net.minecraft.class_2960;
import net.minecraft.class_7920;
import net.minecraft.class_8685;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 68
extends 5u {
    private static 68 1;
    private 49 3;
    private 4j 8;
    private 4j 4;
    private class_8685 9;
    private String 0;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] i;
    private static final Integer[] j;
    private static final Map k;
    private static final Object[] o;
    private static final String[] p;
    private static transient /* synthetic */ String XnJaHAuiAn = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 68(int n, char c, char c2) {
        long l = ((long)n << 32 | (long)c << 48 >>> 32 | (long)c2 << 48 >>> 48) ^ b;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34628))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34629));
        super(l2);
        68.e("\u00e7", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34630)), (long)l);
        68.e("\u00e7", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20516)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34631)), (long)l);
    }

    public static 68 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        return 68.e("\u00a2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34632)), (long)l);
    }

    @Override
    public native void 0(Object[] var1);

    private static class_1011 7(Object[] objectArray) {
        long l;
        Object object;
        CallSite callSite;
        Object object2;
        Object object3;
        class_1011 class_10112;
        class_1011 class_10113;
        long l2;
        block32: {
            long l3;
            block33: {
                CallSite callSite2;
                long l4;
                block30: {
                    0Z[] zArray;
                    block28: {
                        Object object4;
                        block29: {
                            block26: {
                                CallSite callSite3;
                                block27: {
                                    CallSite callSite4;
                                    block24: {
                                        l2 = (Long)objectArray[0];
                                        class_10113 = (class_1011)objectArray[1];
                                        long l5 = l2 = b ^ l2;
                                        l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34633))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34634));
                                        l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34635))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34636));
                                        zArray = dev.krypton.1.6();
                                        callSite3 = 68.e("\u00da", (Object)class_10113, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34637)), (long)l2);
                                        callSite4 = 68.e("\u00da", (Object)class_10113, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34638)), (long)l2);
                                        try {
                                            block25: {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (zArray == null) break block24;
                                                                    if (callSite4 != 68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3846)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34639)) ^ l2))) break block25;
                                                                }
                                                                catch (IllegalStateException illegalStateException) {
                                                                    throw 68.a(illegalStateException);
                                                                }
                                                                object4 = callSite3;
                                                                if (zArray == null) break block26;
                                                            }
                                                            catch (IllegalStateException illegalStateException) {
                                                                throw 68.a(illegalStateException);
                                                            }
                                                            if (object4 == 68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3847)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34640)) ^ l2))) break block27;
                                                        }
                                                        catch (IllegalStateException illegalStateException) {
                                                            throw 68.a(illegalStateException);
                                                        }
                                                        object4 = callSite3;
                                                        if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34641)) || zArray == null) break block26;
                                                    }
                                                    catch (IllegalStateException illegalStateException) {
                                                        throw 68.a(illegalStateException);
                                                    }
                                                    if (object4 == 68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3848)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34642)) ^ l2))) break block27;
                                                }
                                                catch (IllegalStateException illegalStateException) {
                                                    throw 68.a(illegalStateException);
                                                }
                                            }
                                            68.e("\u00da", (Object)class_10113, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34643)), (long)l2);
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            throw 68.a(illegalStateException);
                                        }
                                    }
                                    throw new IllegalStateException((String)((Object)68.e("\u00da", (Object)68.e("\u00da", (Object)68.e("\u00da", (Object)68.e("\u00da", (Object)68.e("\u00da", (Object)68.e("\u00da", (Object)new StringBuilder(), (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3849)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34644)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34645)), (long)l2), (int)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34646)), (long)l2), (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3850)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34647)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34648)), (long)l2), (int)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34649)), (long)l2), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20517)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34650)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34651)), (long)l2)));
                                }
                                object4 = callSite3;
                            }
                            try {
                                try {
                                    if (zArray == null) break block28;
                                    if (object4 != 68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3851)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34652)) ^ l2))) break block29;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw 68.a(illegalStateException);
                                }
                                object4 = true;
                                break block28;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw 68.a(illegalStateException);
                            }
                        }
                        object4 = callSite2 = (Object)false;
                    }
                    if (l2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34653))) {
                        block31: {
                            try {
                                if (zArray == null) break block30;
                                if (callSite2 == false) break block31;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw 68.a(illegalStateException);
                            }
                            class_1011 class_10114 = new class_1011((int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3852)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34654)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3853)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34655)) ^ l2)), true);
                            68.e("\u00da", (Object)class_10114, (Object)class_10113, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34656)), (long)l2);
                            68.e("\u00da", (Object)class_10113, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34657)), (long)l2);
                            class_10113 = class_10114;
                            68.e("\u00da", (Object)class_10113, (int)0, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3854)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34658)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3855)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34659)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3856)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34660)) ^ l2)), (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34661)), (long)l2);
                            68.e("\u00da", (Object)class_10113, (int)4, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3857)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34662)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3858)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34663)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3859)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34664)) ^ l2)), (int)4, (int)4, (boolean)true, (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34665)), (long)l2);
                            68.e("\u00da", (Object)class_10113, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3860)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34666)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3861)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34667)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3862)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34668)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3863)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34669)) ^ l2)), (int)4, (int)4, (boolean)true, (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34670)), (long)l2);
                            68.e("\u00da", (Object)class_10113, (int)0, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3864)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34671)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3865)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34672)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3866)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34673)) ^ l2)), (int)4, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3867)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34674)) ^ l2)), (boolean)true, (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34675)), (long)l2);
                            68.e("\u00da", (Object)class_10113, (int)4, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3868)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34676)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3869)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34677)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3870)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34678)) ^ l2)), (int)4, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3871)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34679)) ^ l2)), (boolean)true, (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34680)), (long)l2);
                            68.e("\u00da", (Object)class_10113, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3872)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34681)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3873)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34682)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3874)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34683)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3875)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34684)) ^ l2)), (int)4, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3876)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34685)) ^ l2)), (boolean)true, (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34686)), (long)l2);
                            68.e("\u00da", (Object)class_10113, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3877)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34687)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3878)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34688)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3879)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34689)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3880)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34690)) ^ l2)), (int)4, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3881)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34691)) ^ l2)), (boolean)true, (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34692)), (long)l2);
                            68.e("\u00da", (Object)class_10113, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3882)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34693)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3883)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34694)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3884)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34695)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3885)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34696)) ^ l2)), (int)4, (int)4, (boolean)true, (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34697)), (long)l2);
                            68.e("\u00da", (Object)class_10113, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3886)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34698)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3887)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34699)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3888)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34700)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3889)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34701)) ^ l2)), (int)4, (int)4, (boolean)true, (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34702)), (long)l2);
                            68.e("\u00da", (Object)class_10113, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3890)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34703)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3891)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34704)) ^ l2)), (int)0, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3892)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34705)) ^ l2)), (int)4, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3893)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34706)) ^ l2)), (boolean)true, (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34707)), (long)l2);
                            68.e("\u00da", (Object)class_10113, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3894)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34708)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3895)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34709)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3896)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34710)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3897)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34711)) ^ l2)), (int)4, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3898)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34712)) ^ l2)), (boolean)true, (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34713)), (long)l2);
                            68.e("\u00da", (Object)class_10113, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3899)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34714)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3900)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34715)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3901)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34716)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3902)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34717)) ^ l2)), (int)4, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3903)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34718)) ^ l2)), (boolean)true, (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34719)), (long)l2);
                            68.e("\u00da", (Object)class_10113, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3904)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34720)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3905)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34721)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3906)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34722)) ^ l2)), (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3907)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34723)) ^ l2)), (int)4, (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3908)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34724)) ^ l2)), (boolean)true, (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34725)), (long)l2);
                        }
                        try {
                            class_10112 = class_10113;
                            object3 = 0;
                            object2 = 0;
                            callSite = 68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3909)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34726)) ^ l2));
                            object =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3910);
                            l = ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34727)) ^ l2;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34728)) <= l2) break block32;
                            object = 68.c("f", (int)object, (long)l);
                            if (zArray == null) break block33;
                            Object[] objectArray2 = new Object[6];
                            objectArray2[5] = l3;
                            objectArray2[4] = object;
                            objectArray2[3] = (int)callSite;
                            objectArray2[2] = object2;
                            objectArray2[1] = object3;
                            objectArray2[0] = class_10112;
                            68.e("\u00cf", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34729)), (long)l2);
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 68.a(illegalStateException);
                        }
                    }
                }
                try {
                    if (callSite2 != false) {
                        Object[] objectArray3 = new Object[6];
                        objectArray3[5] = (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3913)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34732)) ^ l2));
                        objectArray3[4] = (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3912)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34731)) ^ l2));
                        objectArray3[3] = l4;
                        objectArray3[2] = 0;
                        objectArray3[1] = (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3911)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34730)) ^ l2));
                        objectArray3[0] = class_10113;
                        68.e("\u00cf", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34733)), (long)l2);
                    }
                }
                catch (IllegalStateException illegalStateException) {
                    throw 68.a(illegalStateException);
                }
                Object[] objectArray4 = new Object[6];
                objectArray4[5] = l3;
                objectArray4[4] = (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3916)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34736)) ^ l2));
                objectArray4[3] = (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3915)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34735)) ^ l2));
                objectArray4[2] = (int)68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3914)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34734)) ^ l2));
                objectArray4[1] = 0;
                objectArray4[0] = class_10113;
                68.e("\u00cf", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34737)), (long)l2);
                class_10112 = class_10113;
                object3 = 68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3917)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34738)) ^ l2));
                object2 = 68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3918)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34739)) ^ l2));
                callSite = 68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3919)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34740)) ^ l2));
                object = 68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3920)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34741)) ^ l2));
            }
            l = l3;
        }
        Object[] objectArray5 = new Object[6];
        objectArray5[5] = l;
        objectArray5[4] = object;
        objectArray5[3] = (int)callSite;
        objectArray5[2] = object2;
        objectArray5[1] = object3;
        objectArray5[0] = class_10112;
        68.e("\u00cf", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34742)), (long)l2);
        return class_10113;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void 28(Object[] objectArray) {
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[2];
        long l = (Long)objectArray[5];
        int n3 = (Integer)objectArray[4];
        class_1011 class_10112 = (class_1011)objectArray[0];
        int n4 = (Integer)objectArray[3];
        l = b ^ l;
        0Z[] zArray = dev.krypton.1.6();
        int n5 = n;
        while (n5 < n4) {
            0Z[] zArray2;
            block5: {
                block6: {
                    block3: for (int i = n2; i < n3; ++i) {
                        try {
                            68.e("\u00da", (Object)class_10112, (int)n5, (int)i, (int)(68.e("\u00da", (Object)class_10112, (int)n5, (int)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34743)), (long)l) | 68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3921)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34744)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34745)), (long)l);
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 68.a(illegalStateException);
                        }
                        do {
                            zArray2 = zArray;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34746)) <= l) break block5;
                            if (zArray2 == null) break block6;
                            if (zArray != null) continue block3;
                        } while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34747)) < l);
                    }
                    ++n5;
                }
                zArray2 = zArray;
            }
            if (zArray2 != null) continue;
        }
    }

    /*
     * Exception decompiling
     */
    private static void 2x(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [6[DOLOOP], 7[WHILELOOP]], but top level block is 8[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    public native void 4();

    @Override
    public native void 3();

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void 4k(Object[] objectArray) {
        68 v6;
        CallSite callSite;
        long l;
        long l2;
        block16: {
            block15: {
                CallSite callSite2;
                0Z[] zArray;
                block13: {
                    block14: {
                        block12: {
                            l2 = (Long)objectArray[0];
                            long l3 = l2 = b ^ l2;
                            long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34761))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34762));
                            l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34763))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34764));
                            zArray = dev.krypton.1.6();
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l4;
                            callSite = 68.e("\u00da", (Object)68.e("\u00a5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34765)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34766)), (long)l2);
                            try {
                                callSite2 = callSite;
                                if (zArray == null) break block12;
                                if (callSite2 == null) return;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw 68.a(illegalStateException);
                            }
                            callSite2 = callSite;
                        }
                        try {
                            try {
                                if (zArray == null) break block13;
                                if (68.e("\u00da", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34767)), (long)l2) == false) break block14;
                                return;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw 68.a(illegalStateException);
                            }
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 68.a(illegalStateException);
                        }
                    }
                    callSite2 = callSite;
                }
                try {
                    try {
                        try {
                            if (68.e("\u00da", (Object)callSite2, (Object)68.e("\u00a5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34768)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34769)), (long)l2) == false) break block15;
                            v6 = this;
                            if (zArray == null) break block16;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 68.a(illegalStateException);
                        }
                        if (68.e("\u00a5", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34770)), (long)l2) == null) break block15;
                        return;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 68.a(illegalStateException);
                    }
                }
                catch (IllegalStateException illegalStateException) {
                    throw 68.a(illegalStateException);
                }
            }
            68.e("\u00e7", (Object)this, (String)((Object)callSite), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34771)), (long)l2);
            68.e("\u00e7", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34772)), (long)l2);
            v6 = this;
        }
        68.e("\u00cf", () -> v6.4((String)((Object)callSite), l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34773)), (long)l2);
    }

    public class_8685 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34774))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34775));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34776))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34777));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        CallSite callSite = 68.e("\u00da", (Object)68.e("\u00a5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34778)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34779)), (long)l);
        try {
            if (68.e("\u00da", (Object)callSite, (Object)68.e("\u00a5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34780)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34781)), (long)l) == false) {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                68.e("\u00da", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34782)), (long)l);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw 68.a(illegalStateException);
        }
        return 68.e("\u00a5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34783)), (long)l);
    }

    public boolean 6(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34784))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34785));
        return (boolean)68.e("\u00da", (Object)68.e("\u00a5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34786)), (long)l), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34787)), (long)l);
    }

    public boolean 7(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34788))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34789));
        return (boolean)68.e("\u00da", (Object)68.e("\u00a5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34790)), (long)l), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34791)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static void 2(class_10055 var0, boolean var1_1) {
        block34: {
            block35: {
                block32: {
                    block33: {
                        block30: {
                            block31: {
                                block29: {
                                    block28: {
                                        v0 = var2_2 = 68.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34792));
                                        var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34793))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34794));
                                        var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34795))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34796));
                                        var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34797))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34798));
                                        var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34799))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34800));
                                        var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34801))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34802));
                                        var14_8 = dev.krypton.1.6();
                                        v1 = new Object[1];
                                        v1[0] = var8_5;
                                        var15_9 = 68.e("\u00cf", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34803)), (long)var2_2);
                                        try {
                                            v2 = var15_9;
                                            if (var14_8 == null) break block28;
                                            if (v2 == null) break block29;
                                        }
                                        catch (IllegalStateException v3) {
                                            throw 68.a(v3);
                                        }
                                        v2 = var15_9;
                                    }
                                    try {
                                        v4 = new Object[1];
                                        v4[0] = var4_3;
                                        v5 /* !! */  = 68.e("\u00da", (Object)v2, (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34804)), (long)var2_2);
                                        if (var14_8 == null) break block30;
                                        if (v5 /* !! */  != false) break block31;
                                    }
                                    catch (IllegalStateException v6) {
                                        throw 68.a(v6);
                                    }
                                }
                                return;
                            }
                            v5 /* !! */  = (CallSite)var1_1;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (var14_8 == null) break block32;
                                        if (v5 /* !! */  == false) {
                                        }
                                        ** GOTO lbl77
                                    }
                                    catch (IllegalStateException v7) {
                                        throw 68.a(v7);
                                    }
                                    v8 = var15_9;
                                    if (var14_8 == null) break block33;
                                }
                                catch (IllegalStateException v9) {
                                    throw 68.a(v9);
                                }
                                v10 = new Object[1];
                                v10[0] = var6_4;
                                if (68.e("\u00da", (Object)v8, (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34805)), (long)var2_2) == false) break block34;
                            }
                            catch (IllegalStateException v11) {
                                throw 68.a(v11);
                            }
                            v8 = var15_9;
                        }
                        catch (IllegalStateException v12) {
                            throw 68.a(v12);
                        }
                    }
                    v13 = new Object[1];
                    v13[0] = var10_6;
                    var16_10 = 68.e("\u00da", (Object)v8, (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34806)), (long)var2_2);
                    try {
                        if (var16_10 != null) {
                            68.e("\u00e7", (Object)var0, (class_8685)var16_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34807)), (long)var2_2);
                        }
                    }
                    catch (IllegalStateException v14) {
                        throw 68.a(v14);
                    }
                    try {
                        try {
                            if (var14_8 != null) break block34;
lbl77:
                            // 2 sources

                            v15 = var15_9;
                            if (var14_8 == null) break block35;
                        }
                        catch (IllegalStateException v16) {
                            throw 68.a(v16);
                        }
                        v17 = new Object[1];
                        v17[0] = var12_7;
                        v5 /* !! */  = 68.e("\u00da", (Object)v15, (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34808)), (long)var2_2);
                    }
                    catch (IllegalStateException v18) {
                        throw 68.a(v18);
                    }
                }
                if (v5 /* !! */  == false) break block34;
                v15 = var15_9;
            }
            v19 = new Object[1];
            v19[0] = var10_6;
            var16_10 = 68.e("\u00da", (Object)v15, (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34809)), (long)var2_2);
            try {
                if (var16_10 != null) {
                    68.e("\u00e7", (Object)var0, (class_8685)var16_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34810)), (long)var2_2);
                }
            }
            catch (IllegalStateException v20) {
                throw 68.a(v20);
            }
        }
    }

    public static class_2960 9(class_2960 class_29602) {
        block13: {
            CallSite callSite;
            long l;
            block16: {
                CallSite callSite2;
                0Z[] zArray;
                long l2;
                block15: {
                    CallSite callSite3;
                    long l3;
                    block14: {
                        long l4;
                        block12: {
                            long l5 = l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34811));
                            l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34812))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34813));
                            long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34814))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34815));
                            l2 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34816))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34817));
                            l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34818))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34819));
                            zArray = dev.krypton.1.6();
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l6;
                            callSite3 = 68.e("\u00cf", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34820)), (long)l);
                            try {
                                callSite2 = callSite3;
                                if (zArray == null) break block12;
                                if (callSite2 == null) break block13;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw 68.a(illegalStateException);
                            }
                            callSite2 = callSite3;
                        }
                        try {
                            try {
                                if (zArray == null) break block14;
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l4;
                                if (68.e("\u00da", (Object)callSite2, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34821)), (long)l) == false) break block13;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw 68.a(illegalStateException);
                            }
                            callSite2 = callSite3;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 68.a(illegalStateException);
                        }
                    }
                    try {
                        try {
                            if (zArray == null) break block15;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l3;
                            if (68.e("\u00da", (Object)callSite2, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34822)), (long)l) == false) break block13;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 68.a(illegalStateException);
                        }
                        callSite2 = callSite3;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 68.a(illegalStateException);
                    }
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                CallSite callSite4 = 68.e("\u00da", (Object)callSite2, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34823)), (long)l);
                try {
                    callSite = callSite4;
                    if (zArray == null) break block16;
                    if (callSite == null) break block13;
                }
                catch (IllegalStateException illegalStateException) {
                    throw 68.a(illegalStateException);
                }
                callSite = callSite4;
            }
            return 68.e("\u00da", (Object)68.e("\u00da", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34824)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34825)), (long)l);
        }
        return class_29602;
    }

    /*
     * Unable to fully structure code
     */
    private void 4(String var1_1, long var2_2) {
        block38: {
            v0 = var2_2 = 68.b ^ var2_2;
            var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34826))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34827));
            var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34828))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34829));
            var8_5 = dev.krypton.1.6();
            try {
                block51: {
                    block52: {
                        block53: {
                            block49: {
                                block50: {
                                    block48: {
                                        block45: {
                                            block46: {
                                                block47: {
                                                    block42: {
                                                        block43: {
                                                            block44: {
                                                                block40: {
                                                                    block41: {
                                                                        block36: {
                                                                            block37: {
                                                                                block33: {
                                                                                    block34: {
                                                                                        block35: {
                                                                                            block30: {
                                                                                                block31: {
                                                                                                    block32: {
                                                                                                        var9_6 = 68.e("\u00cf", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34830)), (long)var2_2);
                                                                                                        var10_8 = 68.e("\u00da", (Object)68.e("\u00da", (Object)68.e("\u00da", (Object)68.e("\u00cf", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34831)), (long)var2_2), (Object)68.e("\u00cf", (Object)68.e("\u00da", (Object)68.e("\u00da", (Object)68.e("\u00da", (Object)new StringBuilder(), (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3926)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34832)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34833)), (long)var2_2), (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34834)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34835)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34836)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34837)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34838)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34839)), (long)var2_2);
                                                                                                        var11_9 = 68.e("\u00da", (Object)var9_6, (Object)var10_8, (Object)68.e("\u00cf", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34840)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34841)), (long)var2_2);
                                                                                                        try {
                                                                                                            v1 = var11_9;
                                                                                                            if (var8_5 == null) break block30;
                                                                                                            v2 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34842);
                                                                                                            if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34843))) break block31;
                                                                                                            if (68.e("\u00da", (Object)v1, (long)v2, (long)var2_2) == 68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3927)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34844)) ^ var2_2))) break block32;
                                                                                                        }
                                                                                                        catch (Exception v3) {
                                                                                                            throw 68.a(v3);
                                                                                                        }
                                                                                                        return;
                                                                                                    }
                                                                                                    v4 = var11_9;
                                                                                                    v2 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34845);
                                                                                                }
                                                                                                v1 = 68.e("\u00da", (Object)v4, (long)v2, (long)var2_2);
                                                                                            }
                                                                                            var12_10 = 68.e("\u00da", (Object)68.e("\u00cf", (String)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34846)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34847)), (long)var2_2);
                                                                                            var13_11 = 68.e("\u00da", (Object)68.e("\u00da", (Object)var12_10, (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3928)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34848)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34849)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34850)), (long)var2_2);
                                                                                            var14_12 = 68.e("\u00da", (Object)68.e("\u00da", (Object)68.e("\u00da", (Object)68.e("\u00cf", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34851)), (long)var2_2), (Object)68.e("\u00cf", (Object)68.e("\u00da", (Object)68.e("\u00da", (Object)68.e("\u00da", (Object)new StringBuilder(), (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3929)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34852)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34853)), (long)var2_2), (Object)var13_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34854)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34855)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34856)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34857)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34858)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34859)), (long)var2_2);
                                                                                            var15_13 = 68.e("\u00da", (Object)var9_6, (Object)var14_12, (Object)68.e("\u00cf", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34860)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34861)), (long)var2_2);
                                                                                            try {
                                                                                                v5 = var15_13;
                                                                                                if (var8_5 == null) break block33;
                                                                                                v6 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34862);
                                                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34863)) < var2_2) break block34;
                                                                                                if (68.e("\u00da", (Object)v5, (long)v6, (long)var2_2) == 68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3930)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34864)) ^ var2_2))) break block35;
                                                                                            }
                                                                                            catch (Exception v7) {
                                                                                                throw 68.a(v7);
                                                                                            }
                                                                                            return;
                                                                                        }
                                                                                        v8 = var15_13;
                                                                                        v6 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34865);
                                                                                    }
                                                                                    v5 = 68.e("\u00da", (Object)v8, (long)v6, (long)var2_2);
                                                                                }
                                                                                var16_14 = 68.e("\u00da", (Object)68.e("\u00cf", (String)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34866)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34867)), (long)var2_2);
                                                                                try {
                                                                                    v9 = var16_14;
                                                                                    if (var8_5 == null) break block36;
                                                                                    if (68.e("\u00da", (Object)v9, (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3931)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34868)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34869)), (long)var2_2) != false) break block37;
                                                                                }
                                                                                catch (Exception v10) {
                                                                                    throw 68.a(v10);
                                                                                }
                                                                                return;
                                                                            }
                                                                            v9 = var16_14;
                                                                        }
                                                                        var17_15 = 68.e("\u00da", (Object)v9, (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3932)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34870)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34871)), (long)var2_2);
                                                                        var18_16 = null;
                                                                        var19_17 = 0;
                                                                        while (var19_17 < 68.e("\u00da", (Object)var17_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34872)), (long)var2_2)) {
                                                                            block39: {
                                                                                var20_19 = 68.e("\u00da", (Object)68.e("\u00da", (Object)var17_15, (int)var19_17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34873)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34874)), (long)var2_2);
                                                                                if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34875))) break block38;
                                                                                v11 = var8_5;
                                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34876)) <= var2_2) ** GOTO lbl70
                                                                                if (v11 == null) break block38;
                                                                                try {
                                                                                    block54: {
                                                                                        v11 = var8_5;
lbl70:
                                                                                        // 2 sources

                                                                                        if (v11 == null) continue;
                                                                                        break block54;
                                                                                        catch (Exception v12) {
                                                                                            throw 68.a(v12);
                                                                                        }
                                                                                    }
                                                                                    if (68.e("\u00da", (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3933)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34877)) ^ var2_2)), (Object)68.e("\u00da", (Object)68.e("\u00da", (Object)var20_19, (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3934)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34878)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34879)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34880)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34881)), (long)var2_2) == false) break block39;
                                                                                }
                                                                                catch (Exception v13) {
                                                                                    throw 68.a(v13);
                                                                                }
                                                                                var18_16 = 68.e("\u00da", (Object)68.e("\u00da", (Object)var20_19, (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3935)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34882)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34883)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34884)), (long)var2_2);
                                                                                break;
                                                                            }
                                                                            ++var19_17;
                                                                        }
                                                                        try {
                                                                            v14 = var18_16;
                                                                            if (var8_5 == null) break block40;
                                                                            if (v14 != null) break block41;
                                                                        }
                                                                        catch (Exception v15) {
                                                                            throw 68.a(v15);
                                                                        }
                                                                        return;
                                                                    }
                                                                    v14 = new String((byte[])68.e("\u00da", (Object)68.e("\u00cf", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34885)), (long)var2_2), (Object)var18_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34886)), (long)var2_2));
                                                                }
                                                                var19_18 = v14;
                                                                var20_19 = 68.e("\u00da", (Object)68.e("\u00cf", var19_18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34887)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34888)), (long)var2_2);
                                                                try {
                                                                    v16 = var20_19;
                                                                    if (var8_5 == null) break block42;
                                                                    v17 =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3936);
                                                                    v18 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34889);
                                                                    if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34890))) break block43;
                                                                    if (68.e("\u00da", (Object)v16, (Object)68.a("m", (int)v17, (long)(v18 ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34891)), (long)var2_2) != false) break block44;
                                                                }
                                                                catch (Exception v19) {
                                                                    throw 68.a(v19);
                                                                }
                                                                return;
                                                            }
                                                            v20 = var20_19;
                                                            v17 =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3937);
                                                            v18 = ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34892)) ^ var2_2;
                                                        }
                                                        v16 = 68.e("\u00da", (Object)v20, (Object)68.a("m", (int)v17, (long)v18), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34893)), (long)var2_2);
                                                    }
                                                    var21_20 = v16;
                                                    try {
                                                        v21 = var21_20;
                                                        if (var8_5 == null) break block45;
                                                        v22 = 237;
                                                        v23 = ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34894)) ^ var2_2;
                                                        if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34895))) break block46;
                                                        if (68.e("\u00da", (Object)v21, (Object)68.a("m", (int)v22, (long)v23), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34896)), (long)var2_2) != false) break block47;
                                                    }
                                                    catch (Exception v24) {
                                                        throw 68.a(v24);
                                                    }
                                                    return;
                                                }
                                                v25 = var21_20;
                                                v22 =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3938);
                                                v23 = ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34897)) ^ var2_2;
                                            }
                                            v21 = 68.e("\u00da", (Object)v25, (Object)68.a("m", (int)v22, (long)v23), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34898)), (long)var2_2);
                                        }
                                        var22_21 = v21;
                                        var23_22 = 68.e("\u00da", (Object)68.e("\u00da", (Object)var22_21, (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3939)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34899)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34900)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34901)), (long)var2_2);
                                        var24_23 = 68.e("\u00a2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34902)), (long)var2_2);
                                        v26 = var22_21;
                                        if (var8_5 == null) break block48;
                                        try {
                                            block55: {
                                                if (68.e("\u00da", (Object)v26, (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3940)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34903)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34904)), (long)var2_2) == false) break block49;
                                                break block55;
                                                catch (Exception v27) {
                                                    throw 68.a(v27);
                                                }
                                            }
                                            v26 = 68.e("\u00da", (Object)var22_21, (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3941)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34905)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34906)), (long)var2_2);
                                        }
                                        catch (Exception v28) {
                                            throw 68.a(v28);
                                        }
                                    }
                                    var25_24 = v26;
                                    v29 = 68.e("\u00da", (Object)var25_24, (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3942)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34907)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34908)), (long)var2_2);
                                    if (var8_5 == null) break block50;
                                    try {
                                        block56: {
                                            if (v29 == false) break block49;
                                            break block56;
                                            catch (Exception v30) {
                                                throw 68.a(v30);
                                            }
                                        }
                                        v29 = 68.e("\u00da", (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3943)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34909)) ^ var2_2)), (Object)68.e("\u00da", (Object)68.e("\u00da", (Object)var25_24, (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3944)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34910)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34911)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34912)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34913)), (long)var2_2);
                                    }
                                    catch (Exception v31) {
                                        throw 68.a(v31);
                                    }
                                }
                                if (v29 != false) {
                                    var24_23 = 68.e("\u00a2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34914)), (long)var2_2);
                                }
                            }
                            var25_24 = 68.e("\u00da", (Object)68.e("\u00da", (Object)68.e("\u00da", (Object)68.e("\u00cf", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34915)), (long)var2_2), (Object)68.e("\u00cf", (Object)var23_22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34916)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34917)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34918)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34919)), (long)var2_2);
                            var26_25 = 68.e("\u00da", (Object)var9_6, (Object)var25_24, (Object)68.e("\u00cf", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34920)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34921)), (long)var2_2);
                            try {
                                v32 = var26_25;
                                if (var8_5 == null) break block51;
                                v33 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34922);
                                if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34923))) break block52;
                                if (68.e("\u00da", (Object)v32, (long)v33, (long)var2_2) == 68.c("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3945)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34924)) ^ var2_2))) break block53;
                            }
                            catch (Exception v34) {
                                throw 68.a(v34);
                            }
                            return;
                        }
                        v35 = var26_25;
                        v33 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34925);
                    }
                    v32 = 68.e("\u00da", (Object)v35, (long)v33, (long)var2_2);
                }
                var27_26 = 68.e("\u00cf", (Object)((InputStream)v32), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34926)), (long)var2_2);
                v36 = new Object[2];
                v36[1] = var27_26;
                v36[0] = var6_4;
                var28_27 = 68.e("\u00cf", (Object)v36, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34927)), (long)var2_2);
                var29_28 = 68.e("\u00cf", (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3946)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34928)) ^ var2_2)), (Object)68.e("\u00da", (Object)68.e("\u00da", (Object)68.e("\u00da", (Object)new StringBuilder(), (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3947)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34929)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34930)), (long)var2_2), (Object)68.e("\u00da", var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34931)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34932)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34933)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34934)), (long)var2_2);
                var30_29 = var24_23;
                68.e("\u00da", (Object)68.e("\u00a5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34935)), (long)var2_2), (Object)(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, 8(net.minecraft.class_2960 java.lang.String net.minecraft.class_1011 java.lang.String long net.minecraft.class_7920 ), ()V)((68)this, (class_2960)var29_28, (String)var1_1, (class_1011)var28_27, (String)var23_22, (long)var4_3, (class_7920)var30_29), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34936)), (long)var2_2);
            }
            catch (Exception var9_7) {
                68.e("\u00da", (Object)var9_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34937)), (long)var2_2);
            }
        }
    }

    private void 8(class_2960 class_29602, String string, class_1011 class_10112, String string2, long l, class_7920 class_79202) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34938))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34939));
        int n = (int)(l2 >>> 56);
        long l3 = l2 << 8 >>> 8;
        68.e("\u00da", (Object)68.e("\u00da", (Object)68.e("\u00a5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34940)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34941)), (long)l), (Object)class_29602, (Object)new class_1043(() -> 68.1((byte)n, string, l3), class_10112), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34942)), (long)l);
        68.e("\u00e7", (Object)this, (class_8685)68.e("\u00cf", (Object)new class_12079.class_12080(class_29602, string2), null, null, (Object)class_79202, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34943)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34944)), (long)l);
    }

    private static String 1(byte by, String string, long l) {
        long l2 = ((long)by << 56 | l << 8 >>> 8) ^ b;
        return 68.e("\u00da", (Object)68.e("\u00da", (Object)68.e("\u00da", (Object)new StringBuilder(), (Object)68.a("m", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3948)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34945)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34946)), (long)l2), (Object)68.e("\u00da", string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34947)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34948)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34949)), (long)l2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        a.init(68.class, 183);
                        68.b = dev.krypton.d.a(-1726338771048057167L, 3028918107564580071L, MethodHandles.lookup().lookupClass()).a(206751946999735L);
                        68.o = new Object[121];
                        68.p = new String[121];
                        68.b();
                        68.e = new HashMap<K, V>(13);
                        var11 = 68.b ^ 13928253207019L;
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
                        var20_3 = new String[23];
                        var18_4 = 0;
                        var17_5 = "\u0011\u008c\u0082\u008f\u00ad\u00ad\f\u0010\u00b5w\u00e5\u0094\u00be\u00bd\u00d2\u00f9\u0018\u00a6\u0006\u00ec|z\u00a0\u00a2+G\u00feC\u00cd\u001f;\u00ceN\u0087\u00cd\u00ad\u00e4\u00e9\u00c5\u009c\u0013\u0010p\u00a2\u009d\u00bap\u00e1\\\u00c4=\u00b65sC\u000e\u0016\u0090\u0010\u001cv\u00c0\u00c0&\u0094\u00ec@i\u009aO\u00a0(\u000e{\u00d4\u0010%\u00c6\u00cc+\u001cU{\u00faH\u0081DMf\u00a98\u00e2\u0010\u00ces\u00f4ID>\u00c8\u00c9\u0011\u00f3\u00b2^\u00e8Jc$8\u00c6\u0001\u008cl\u00f5\f\u00f3\u007f\u00f9\u008c\u00ea\u0096\u00c1\u00d3\u00ab/\u00e4\u0088y\u000e \u00c5w\u00d9h`g \u00ef\u00d7\u00bf\n\u00d8r\u0017d \u0098\u0006\u00fc\u00b3\u0011\u009c\u0097\u0011\u00c6M\u00e3\u00c2\u00e0\u0094\u00b3\u0006\u0014\u00d0\u00e5\u0010@Y\u00f0Z\u00f0\u00a7\u009dX\u00d9\u0013\r\t\u008dH\u00ac\u00e8\u0010\r\u00ad\u00f6\u00fa \u00a6\u00dajn\u0083\u00ca\u009d\u00b5&\u00ba\u00e6Xa\u0085\u0005\u00c7\u008c=\u0010\u00e0\u00a5\u001b\n'\u00a64\u00e6\u001a\u0096\u0004\u001c#tC\u00e0\u0018\u00fc\u0016+\u0011\u0085v~\u0086\u00ad\u0003\f%K\u00f9JC\u00faf\u00c1\u0094\u00b7\u00d2\u00da\u00cbm/Y?W\u00b9\u00a3\u00cf\u00ec\u00bct\u00c5\u000e\u00d0\u00e4\u00eeq6'\u009a\u0089\u001b\u000b\u00c2 m\u001d\u00dd\u00acfh\u00d7l.s\u001e8T\u0000\u0000\u0018\u00ba\u00fb4\u000et\to.K\u0019R\u00a6Sc6\u00a2y\u0089\u008f\u00a0.\u00ed\u00a9\u00e9\u0010\u00b4\u0086$\u00e2\u00d9\u00b2(\u009e\u001bp\u0018\u00b1\u00a3\u009b\u00a5\u00b5 \u00eb\u00c1\u00e6\u00cc\u00c7\u0082\u00d6\u0099\u0006\u00b6\u0087Bx\u00af\u00cd1\u0004\u00bd\u00cdO\u008fY\u00e5i\u0013\u00b4dU\u0092\u00b6\u0089\u0014\u0010<\u00a0V^\u00eb^\u00fa\u00d9\u00a0v}\u00dc\u001c\u0083\u0091\u00f7h\u0012\u00daH\u00a1p\u0001\u0003\u0089\u009co\u0012\u00bc9\u00ad\u0095\u00a4\u00f2#^N\u00d9\u0086\u0086\u00dc00\u0019\b=\u00c7\u00a4\u00e6\u00b6X:\u00f3\u00f3\u00ad\u00fd\u00bb\u00c3\nz\u00ca\u000e\u00e0\u00e7\u00fd;n\u00fe\u00d8\u00ed2\u00ca\u0018&F\u00f3{\u0098\u00d6G\u0088\u00f9\u001a\u00bb\u008c-\u0083\u00e0\u00acY\u00a7X\u00a5~\f\u0089\u00b9./x\u00041\u00c1\u00b3\u0098\u00f6\u0018\u0018#\u0007\u009cz7[\u00b2\u0090a\u00b0\u00d6\u00db8 \u00adn\u00e3@\u00db\u00eb\u00d3/tk\u00c7\u00c2e\u00fat\by<\u009b\u00c8\u00e0\u00bc\u001c\u00c7\u00ba}f\u009f\u00a4*K\u00a7\u0018\u00d5\u00b9@\u00ab\u001e\u00cb\u00e8 \u0097\u00bd~\u0093\u00fe\u0015\u00cc\u00eb\u00db\u0003\u0085\u00c3\u00fa#\u00beD\u0010\u00b1\u0012\u00c3[\u00b9\u0000;~\u00ee\u0097\u00bc\u00c1\u00bd\u00d8D~\u0010T\u00e6\u00a6\u00c6\u00d5\n\u00e7Ru=[=~\u00ed\u00a2\u0099 \u00e0\u0016\u00e1r\u009c\u008bT\u00b6\u00a6O\u00adv:Xc\u00d64KYq\u00fa\u0087P\u00d8\u0098n\u008bB\u00ab\u000b\u001e\u00f0\u0010\u00e0\u0098\u00c6$^\u0010\u008ct\u00b4\u0087r%\u009c\u007f\u00a1]";
                        var19_6 = "\u0011\u008c\u0082\u008f\u00ad\u00ad\f\u0010\u00b5w\u00e5\u0094\u00be\u00bd\u00d2\u00f9\u0018\u00a6\u0006\u00ec|z\u00a0\u00a2+G\u00feC\u00cd\u001f;\u00ceN\u0087\u00cd\u00ad\u00e4\u00e9\u00c5\u009c\u0013\u0010p\u00a2\u009d\u00bap\u00e1\\\u00c4=\u00b65sC\u000e\u0016\u0090\u0010\u001cv\u00c0\u00c0&\u0094\u00ec@i\u009aO\u00a0(\u000e{\u00d4\u0010%\u00c6\u00cc+\u001cU{\u00faH\u0081DMf\u00a98\u00e2\u0010\u00ces\u00f4ID>\u00c8\u00c9\u0011\u00f3\u00b2^\u00e8Jc$8\u00c6\u0001\u008cl\u00f5\f\u00f3\u007f\u00f9\u008c\u00ea\u0096\u00c1\u00d3\u00ab/\u00e4\u0088y\u000e \u00c5w\u00d9h`g \u00ef\u00d7\u00bf\n\u00d8r\u0017d \u0098\u0006\u00fc\u00b3\u0011\u009c\u0097\u0011\u00c6M\u00e3\u00c2\u00e0\u0094\u00b3\u0006\u0014\u00d0\u00e5\u0010@Y\u00f0Z\u00f0\u00a7\u009dX\u00d9\u0013\r\t\u008dH\u00ac\u00e8\u0010\r\u00ad\u00f6\u00fa \u00a6\u00dajn\u0083\u00ca\u009d\u00b5&\u00ba\u00e6Xa\u0085\u0005\u00c7\u008c=\u0010\u00e0\u00a5\u001b\n'\u00a64\u00e6\u001a\u0096\u0004\u001c#tC\u00e0\u0018\u00fc\u0016+\u0011\u0085v~\u0086\u00ad\u0003\f%K\u00f9JC\u00faf\u00c1\u0094\u00b7\u00d2\u00da\u00cbm/Y?W\u00b9\u00a3\u00cf\u00ec\u00bct\u00c5\u000e\u00d0\u00e4\u00eeq6'\u009a\u0089\u001b\u000b\u00c2 m\u001d\u00dd\u00acfh\u00d7l.s\u001e8T\u0000\u0000\u0018\u00ba\u00fb4\u000et\to.K\u0019R\u00a6Sc6\u00a2y\u0089\u008f\u00a0.\u00ed\u00a9\u00e9\u0010\u00b4\u0086$\u00e2\u00d9\u00b2(\u009e\u001bp\u0018\u00b1\u00a3\u009b\u00a5\u00b5 \u00eb\u00c1\u00e6\u00cc\u00c7\u0082\u00d6\u0099\u0006\u00b6\u0087Bx\u00af\u00cd1\u0004\u00bd\u00cdO\u008fY\u00e5i\u0013\u00b4dU\u0092\u00b6\u0089\u0014\u0010<\u00a0V^\u00eb^\u00fa\u00d9\u00a0v}\u00dc\u001c\u0083\u0091\u00f7h\u0012\u00daH\u00a1p\u0001\u0003\u0089\u009co\u0012\u00bc9\u00ad\u0095\u00a4\u00f2#^N\u00d9\u0086\u0086\u00dc00\u0019\b=\u00c7\u00a4\u00e6\u00b6X:\u00f3\u00f3\u00ad\u00fd\u00bb\u00c3\nz\u00ca\u000e\u00e0\u00e7\u00fd;n\u00fe\u00d8\u00ed2\u00ca\u0018&F\u00f3{\u0098\u00d6G\u0088\u00f9\u001a\u00bb\u008c-\u0083\u00e0\u00acY\u00a7X\u00a5~\f\u0089\u00b9./x\u00041\u00c1\u00b3\u0098\u00f6\u0018\u0018#\u0007\u009cz7[\u00b2\u0090a\u00b0\u00d6\u00db8 \u00adn\u00e3@\u00db\u00eb\u00d3/tk\u00c7\u00c2e\u00fat\by<\u009b\u00c8\u00e0\u00bc\u001c\u00c7\u00ba}f\u009f\u00a4*K\u00a7\u0018\u00d5\u00b9@\u00ab\u001e\u00cb\u00e8 \u0097\u00bd~\u0093\u00fe\u0015\u00cc\u00eb\u00db\u0003\u0085\u00c3\u00fa#\u00beD\u0010\u00b1\u0012\u00c3[\u00b9\u0000;~\u00ee\u0097\u00bc\u00c1\u00bd\u00d8D~\u0010T\u00e6\u00a6\u00c6\u00d5\n\u00e7Ru=[=~\u00ed\u00a2\u0099 \u00e0\u0016\u00e1r\u009c\u008bT\u00b6\u00a6O\u00adv:Xc\u00d64KYq\u00fa\u0087P\u00d8\u0098n\u008bB\u00ab\u000b\u001e\u00f0\u0010\u00e0\u0098\u00c6$^\u0010\u008ct\u00b4\u0087r%\u009c\u007f\u00a1]".length();
                        var16_7 = 16;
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
                            var20_3[var18_4++] = 68.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u009a\u001b\u00de\u00e3\u00ee\u00ab\u00e6(\u0014U\u0090\u00a0\u00ca\u00fd\u00faB\u00ee_\u0007t\u0017\u0012fn\u00d8\u009c\u00ee\u00fb\u0095@\u00b8+ \u00f90\u008f\u00e5V^\u00b6(\u00cc\u00ef\u0089\u00a8i\u009a&2\u00a4-\u00e9\u00dd\u0001-f\u009e\u0093U\u00e10\u008b.Q,";
                            var19_6 = "\u009a\u001b\u00de\u00e3\u00ee\u00ab\u00e6(\u0014U\u0090\u00a0\u00ca\u00fd\u00faB\u00ee_\u0007t\u0017\u0012fn\u00d8\u009c\u00ee\u00fb\u0095@\u00b8+ \u00f90\u008f\u00e5V^\u00b6(\u00cc\u00ef\u0089\u00a8i\u009a&2\u00a4-\u00e9\u00dd\u0001-f\u009e\u0093U\u00e10\u008b.Q,".length();
                            var16_7 = 32;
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
                            var20_3[var18_4++] = 68.a(var21_9).intern();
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
                68.c = var20_3;
                68.d = new String[23];
                68.k = new HashMap<K, V>(13);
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
                var6_12 = new long[33];
                var3_13 = 0;
                var4_14 = "\u00b1\"R\u0004\u00a4]\u00f1\u00df\u0092\u0002zc\u00f8\u0088\u0001\u008b\u009f|\u00a8_\u0090n\u00eb\u00e4\u009e\u0096\u00bb\u0019w\u00a1>\f\u00ac\u00f5\u00d8,\u0007\u00dc&\u0001\u00f0\u00c7\u0088\u00bc\u00a9\u00f4\u00f9[\u00ed\b\u00b0\u008b\u009e\u000b\u00ad\u000f\u0082&\u00b6x\u0002\u009d\u00a7\u009d\u00dc\u00a0\u0016\u0014\u0013]\u008c\u00ef\u00ad\u00cd\u00de\u0003h:\u00ab\f\u00cd\u00da\u00aa\u00be\u0006\u0003)K>\u00ff'\u00e0Y8\u0003\u0081\u0096\u00b9\u00da'[\u00b8\u0007\u00d5\n\u00d5\u0086\u0000\u00a4S\u00e8^\u00d8'.\u009d\u00f7O\u00b3\u00bf\u00a6.g\u00f6\u00ffxw~\b\u008b\u0010o\u008f\u0013U\"\u001as\u0083\u00da\u0001\u00a1\u00a4\u0013\u00fc\u00edF##\u00d2\u0017\u00a2\u00a7\u00fd]\u00a4\u00b3\u008aP\u0085\u00cf\u00c0G\u00be\u0081\u0013\u00c0\u00c1\u0003\u00d8\u0088\u0080\u00c4\u00f7\u00c7\u00a6\u00bdq\u00ae\u000b,Q\u00f1\u0080\u00aa>\u0096\u00cc\u00dd;\u00ff<\u00f6\u0010[K\u00f0\u00839\u008dp\u00bd\u00dcw\u00e9p\u00bd4\u008fC\u00a4@\u009bF\u0086_\u00ea\u0019\u0091w`\u00bcD\\X\u001fcc\u00f6\u00a2P\u0099\u00f46\u00ce\u00f7\u00e4jR\u00af\u00cd\u0094\u0099\u00ec\u00b0\u0081\u00a3\u00b6";
                var5_15 = "\u00b1\"R\u0004\u00a4]\u00f1\u00df\u0092\u0002zc\u00f8\u0088\u0001\u008b\u009f|\u00a8_\u0090n\u00eb\u00e4\u009e\u0096\u00bb\u0019w\u00a1>\f\u00ac\u00f5\u00d8,\u0007\u00dc&\u0001\u00f0\u00c7\u0088\u00bc\u00a9\u00f4\u00f9[\u00ed\b\u00b0\u008b\u009e\u000b\u00ad\u000f\u0082&\u00b6x\u0002\u009d\u00a7\u009d\u00dc\u00a0\u0016\u0014\u0013]\u008c\u00ef\u00ad\u00cd\u00de\u0003h:\u00ab\f\u00cd\u00da\u00aa\u00be\u0006\u0003)K>\u00ff'\u00e0Y8\u0003\u0081\u0096\u00b9\u00da'[\u00b8\u0007\u00d5\n\u00d5\u0086\u0000\u00a4S\u00e8^\u00d8'.\u009d\u00f7O\u00b3\u00bf\u00a6.g\u00f6\u00ffxw~\b\u008b\u0010o\u008f\u0013U\"\u001as\u0083\u00da\u0001\u00a1\u00a4\u0013\u00fc\u00edF##\u00d2\u0017\u00a2\u00a7\u00fd]\u00a4\u00b3\u008aP\u0085\u00cf\u00c0G\u00be\u0081\u0013\u00c0\u00c1\u0003\u00d8\u0088\u0080\u00c4\u00f7\u00c7\u00a6\u00bdq\u00ae\u000b,Q\u00f1\u0080\u00aa>\u0096\u00cc\u00dd;\u00ff<\u00f6\u0010[K\u00f0\u00839\u008dp\u00bd\u00dcw\u00e9p\u00bd4\u008fC\u00a4@\u009bF\u0086_\u00ea\u0019\u0091w`\u00bcD\\X\u001fcc\u00f6\u00a2P\u0099\u00f46\u00ce\u00f7\u00e4jR\u00af\u00cd\u0094\u0099\u00ec\u00b0\u0081\u00a3\u00b6".length();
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
                    var4_14 = "D\u00b4\u0084\u00e9\u00e3\u00fc\u00f5\u00b8\u00c3\u00c3\u000bN9\u0092\u00d1a";
                    var5_15 = "D\u00b4\u0084\u00e9\u00e3\u00fc\u00f5\u00b8\u00c3\u00c3\u000bN9\u0092\u00d1a".length();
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
        68.i = var6_12;
        68.j = new Integer[33];
    }

    private static Exception a(Exception exception) {
        return exception;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3949)) & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34950))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3950));
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20518)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20519)), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20520), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20521));
            68.d[n2] = 68.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 68.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20522)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20523)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20524)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34951))) ^ 0xE6;
        if (j[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = i[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20525)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20526)), new IvParameterSpec(new byte[8])};
                    k.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20527), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3951))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3952))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3953))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 68.class, 3954));
            68.j[n2] = n3;
        }
        return j[n2];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 68.c(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20528)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20529)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20530)) + methodType.toString(), exception);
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
            case 0 -> 0;
            case 1 -> 19;
            case 2 -> 9;
            case 3 -> 45;
            case 4 -> 31;
            case 5 -> 16;
            case 6 -> 23;
            case 7 -> 7;
            case 8 -> 34;
            case 9 -> 11;
            case 10 -> 51;
            case 11 -> 26;
            case 12 -> 8;
            case 13 -> 44;
            case 14 -> 30;
            case 15 -> 61;
            case 16 -> 25;
            case 17 -> 46;
            case 18 -> 5;
            case 19 -> 47;
            case 20 -> 13;
            case 21 -> 10;
            case 22 -> 3;
            case 23 -> 52;
            case 24 -> 41;
            case 25 -> 2;
            case 26 -> 27;
            case 27 -> 42;
            case 28 -> 15;
            case 29 -> 37;
            case 30 -> 12;
            case 31 -> 49;
            case 32 -> 56;
            case 33 -> 36;
            case 34 -> 59;
            case 35 -> 38;
            case 36 -> 28;
            case 37 -> 6;
            case 38 -> 33;
            case 39 -> 32;
            case 40 -> 54;
            case 41 -> 14;
            case 42 -> 17;
            case 43 -> 35;
            case 44 -> 60;
            case 45 -> 40;
            case 46 -> 53;
            case 47 -> 24;
            case 48 -> 21;
            case 49 -> 22;
            case 50 -> 48;
            case 51 -> 50;
            case 52 -> 57;
            case 53 -> 58;
            case 54 -> 55;
            case 55 -> 62;
            case 56 -> 43;
            case 57 -> 18;
            case 58 -> 4;
            case 59 -> 29;
            case 60 -> 1;
            case 61 -> 20;
            case 62 -> 39;
            default -> 63;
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
        68.p[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = o;
        o[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20531);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20532);
        objectArray[2] = Boolean.TYPE;
        68.p[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20533);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20534);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20535);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20536);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20537);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20538);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20539);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20540);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20541);
        objectArray[11] = Long.TYPE;
        68.p[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20542);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20543);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20544);
        objectArray[14] = Integer.TYPE;
        68.p[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20545);
        objectArray[15] = Void.TYPE;
        68.p[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20546);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20547);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20548);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20549);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20550);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20551);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20552);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20553);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20554);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20555);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20556);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20557);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20558);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20559);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20560);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20561);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20562);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20563);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20564);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20565);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20566);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20567);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20568);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20569);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20570);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20571);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20572);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20573);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20574);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20575);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20576);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20577);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20578);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20579);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20580);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20581);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20582);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20583);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20584);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20585);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20586);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20587);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20588);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20589);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20590);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20591);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20592);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20593);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20594);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20595);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20596);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20597);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20598);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20599);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20600);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20601);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20602);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20603);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20604);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20605);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20606);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20607);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20608);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20609);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20610);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20611);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20612);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20613);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20614);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20615);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20616);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20617);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20618);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20619);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20620);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20621);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20622);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20623);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20624);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20625);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20626);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20627);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20628);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20629);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20630);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20631);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20632);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20633);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20634);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20635);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20636);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20637);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20638);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20639);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20640);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20641);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20642);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20643);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20644);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20645);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20646);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20647);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20648);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20649);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20650);
        Object[] objectArray2 = objectArray;
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20651);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 68.e(l, l2);
            object = o[n];
            try {
                if (!(object instanceof String)) break block2;
                68.o[n] = clazz = Class.forName(p[n]);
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
        Field field = 68.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 68.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 68.e(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            String string = p[n];
            int n2 = string.indexOf(8);
            Class clazz = 68.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 68.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 68.c(clazz3, string2, clazz2)) != null) {
                    68.o[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 68.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        68.o[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20652))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 68.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34952), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20653)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 68.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 68.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 68.e(l, l2);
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
                clazz3 = 68.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 68.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 68.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        68.o[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20654))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 68.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34953), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 68.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        68.o[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20655))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 68.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 68.class, 34954), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20656)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20657));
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
            if (c == '\u00a5' || c == '\u00e7' || c == '\u00a2' || c == 'R') {
                field = 68.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e7' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 68.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00cf' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20658)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20659)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20660)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 68.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20661)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20662)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 68.class, 20663)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(68.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(68.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(68.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

