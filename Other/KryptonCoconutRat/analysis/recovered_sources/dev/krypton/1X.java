/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.3_;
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
import java.util.Map;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11905;
import net.minecraft.class_11908;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 1X {
    private final 3_ 3;
    private final Consumer 5;
    private boolean 9;
    private boolean 6;
    private int 8;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;
    private static transient /* synthetic */ String LPHIOcCIwu = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 1X(long l, 2l l2, Consumer consumer) {
        long l3 = l = a ^ l;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3022))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3023));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3024))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3025));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3026))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3027));
        int n = (int)(l6 >>> 48);
        int n2 = (int)(l6 << 16 >>> 48);
        int n3 = (int)(l6 << 32 >>> 32);
        this.3 = new 3_( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2490), (short)n, (char)n2, (int)1X.b("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 368)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3028)) ^ l)), n3);
        1X.c("\u00d5", (Object)this, (boolean)1X.b("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 369)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3029)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3030)), (long)l);
        1X.c("\u00d5", (Object)this, (int)1X.b("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 370)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3031)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3032)), (long)l);
        this.5 = consumer;
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = false;
        1X.c("k", (Object)1X.c("\u00d1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3033)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3034)), (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = l5;
        1X.c("k", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3035)), (long)l);
    }

    public static String 4(Object[] objectArray) {
        CallSite callSite;
        block6: {
            boolean bl;
            block8: {
                block7: {
                    long l = (Long)objectArray[1];
                    2l l2 = (2l)objectArray[0];
                    l = a ^ l;
                    boolean bl2 = 5M.7();
                    try {
                        callSite = 1X.c("\u00d1", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3036)), (long)l) >= 1X.b("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 371)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3037)) ^ l)) ? 1X.c("\u00e1", (Object)1X.a("x", (int)217, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3038)) ^ l)), (Object)new Object[]{1X.c("\u00e1", (int)1X.c("\u00d1", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3039)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3040)), (long)l), 1X.c("\u00e1", (int)1X.c("\u00d1", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3041)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3042)), (long)l), 1X.c("\u00e1", (int)1X.c("\u00d1", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3043)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3044)), (long)l)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3045)), (long)l) : 1X.c("\u00e1", (Object)1X.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 372)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3046)) ^ l)), (Object)new Object[]{1X.c("\u00e1", (int)1X.c("\u00d1", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3047)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3048)), (long)l), 1X.c("\u00e1", (int)1X.c("\u00d1", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3049)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3050)), (long)l), 1X.c("\u00e1", (int)1X.c("\u00d1", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3051)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3052)), (long)l), 1X.c("\u00e1", (int)1X.c("\u00d1", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3053)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3054)), (long)l)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3055)), (long)l);
                    }
                    catch (2Q q) {
                        throw 1X.a(q);
                    }
                    try {
                        try {
                            if (0Z.5() != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (2Q q) {
                            throw 1X.a(q);
                        }
                        bl = false;
                        break block8;
                    }
                    catch (2Q q) {
                        throw 1X.a(q);
                    }
                }
                bl = true;
            }
            5M.8(bl);
        }
        return callSite;
    }

    public String 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3056))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3057));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return 1X.c("k", (Object)1X.c("\u00d1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3058)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3059)), (long)l);
    }

    public int 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3060))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3061));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3062))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3063));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        return (int)1X.c("\u00e1", (int)1X.c("k", (Object)1X.c("\u00d1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3064)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3065)), (long)l), (int)1X.c("k", (Object)1X.c("k", (Object)1X.c("\u00d1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3066)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3067)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3068)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3069)), (long)l);
    }

    public boolean 4(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (boolean)1X.c("\u00d1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3070)), (long)l);
    }

    public boolean 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (boolean)1X.c("\u00d1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3071)), (long)l);
    }

    public void 7(Object[] objectArray) {
        long l;
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[2];
        int n3 = (Integer)objectArray[0];
        long l2 = l = ((long)n3 << 48 | (long)n << 32 >>> 16 | (long)n2 << 48 >>> 48) ^ a;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3072))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3073));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3074))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3075));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3076))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3077));
        1X.c("\u00d5", (Object)this, (boolean)1X.b("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 373)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3078)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3079)), (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = true;
        1X.c("k", (Object)1X.c("\u00d1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3080)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3081)), (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l5;
        1X.c("k", (Object)1X.c("\u00d1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3082)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3083)), (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l3;
        1X.c("k", (Object)1X.c("\u00d1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3084)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3085)), (long)l);
    }

    public void 3(Object[] objectArray) {
        long l = (Long)objectArray[1];
        2l l2 = (2l)objectArray[0];
        long l3 = l = a ^ l;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3086))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3087));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3088))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3089));
        1X.c("\u00d5", (Object)this, (boolean)1X.b("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 374)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3090)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3091)), (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = false;
        1X.c("k", (Object)1X.c("\u00d1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3092)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3093)), (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l2;
        objectArray3[0] = l5;
        1X.c("k", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3094)), (long)l);
    }

    public void 6(Object[] objectArray) {
        block5: {
            1X x;
            long l;
            2l l2;
            long l3;
            block4: {
                l3 = (Long)objectArray[0];
                l2 = (2l)objectArray[1];
                l = ((l3 = a ^ l3) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3095))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3096));
                boolean bl = 5M.4();
                try {
                    try {
                        x = this;
                        if (bl) break block4;
                        if (1X.c("\u00d1", (Object)x, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3097)), (long)l3) != false) break block5;
                    }
                    catch (2Q q) {
                        throw 1X.a(q);
                    }
                    x = this;
                }
                catch (2Q q) {
                    throw 1X.a(q);
                }
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = l;
            1X.c("k", (Object)x, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3098)), (long)l3);
        }
    }

    private void 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        2l l2 = (2l)objectArray[1];
        long l3 = l = a ^ l;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3099))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3100));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3101))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3102));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3103))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3104));
        1X.c("\u00d5", (Object)this, (boolean)1X.b("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 375)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3105)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3106)), (long)l);
        1X.c("\u00d5", (Object)this, (int)1X.c("\u00d1", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3107)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3108)), (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l6;
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = 1X.c("\u00e1", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3110)), (long)l);
        objectArray3[0] = l4;
        1X.c("k", (Object)1X.c("\u00d1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3109)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3111)), (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l5;
        1X.c("k", (Object)1X.c("\u00d1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3112)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3113)), (long)l);
    }

    public boolean 5(Object[] objectArray) {
        Object object;
        block21: {
            long l;
            long l2;
            class_11908 class_119082;
            long l3;
            block22: {
                Object object2;
                block19: {
                    CallSite callSite;
                    boolean bl;
                    block17: {
                        block18: {
                            l3 = (Long)objectArray[1];
                            class_119082 = (class_11908)objectArray[0];
                            long l4 = l3 = a ^ l3;
                            l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3114))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3115));
                            l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3116))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3117));
                            bl = 5M.4();
                            try {
                                try {
                                    callSite = 1X.c("\u00d1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3118)), (long)l3);
                                    if (bl) break block17;
                                    if (callSite != false) break block18;
                                }
                                catch (2Q q) {
                                    throw 1X.a(q);
                                }
                                return false;
                            }
                            catch (2Q q) {
                                throw 1X.a(q);
                            }
                        }
                        callSite = 1X.c("k", (Object)class_119082, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3119)), (long)l3);
                    }
                    CallSite callSite2 = callSite;
                    try {
                        block20: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                object2 = callSite2;
                                                Object object3 = bl;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3120)) > l3) {
                                                    if (object3) break block19;
                                                    object3 = 1X.b("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 376)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3121)) ^ l3));
                                                }
                                                if (object2 == object3) break block20;
                                            }
                                            catch (2Q q) {
                                                throw 1X.a(q);
                                            }
                                            object2 = callSite2;
                                            if (bl) break block19;
                                        }
                                        catch (2Q q) {
                                            throw 1X.a(q);
                                        }
                                        if (object2 == 1X.b("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 377)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3122)) ^ l3))) break block20;
                                    }
                                    catch (2Q q) {
                                        throw 1X.a(q);
                                    }
                                    object = callSite2;
                                    if (bl) break block21;
                                }
                                catch (2Q q) {
                                    throw 1X.a(q);
                                }
                                if (object != 1X.b("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 378)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3123)) ^ l3))) break block22;
                            }
                            catch (2Q q) {
                                throw 1X.a(q);
                            }
                        }
                        object2 = false;
                    }
                    catch (2Q q) {
                        throw 1X.a(q);
                    }
                }
                return (boolean)object2;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = class_119082;
            objectArray2[0] = l;
            1X.c("k", (Object)1X.c("\u00d1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3124)), (long)l3), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3125)), (long)l3);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l2;
            1X.c("k", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3126)), (long)l3);
            object = true;
        }
        return (boolean)object;
    }

    public boolean 7(Object[] objectArray) {
        int c;
        block23: {
            block20: {
                long l;
                long l2;
                block21: {
                    Object object;
                    int n;
                    int n2;
                    class_11905 class_119052;
                    block22: {
                        int n3;
                        CallSite callSite;
                        int n4;
                        block17: {
                            block18: {
                                CallSite callSite2;
                                block19: {
                                    block16: {
                                        Object object2;
                                        block15: {
                                            class_119052 = (class_11905)objectArray[0];
                                            l2 = (Long)objectArray[1];
                                            long l4 = l2 = a ^ l2;
                                            l4 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3127))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3128));
                                            n2 = (int)(l4 >>> 32);
                                            n = (int)(l4 << 32 >>> 32);
                                            l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3129))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3130));
                                            n4 = 5M.7();
                                            try {
                                                object2 = 1X.c("\u00d1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3131)), (long)l2);
                                                if (n4 == 0) break block15;
                                                if (object2 != false) break block16;
                                            }
                                            catch (2Q q) {
                                                throw 1X.a(q);
                                            }
                                            object2 = false;
                                        }
                                        return (boolean)object2;
                                    }
                                    callSite2 = 1X.c("k", (Object)class_119052, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3132)), (long)l2);
                                    try {
                                        try {
                                            callSite = callSite2;
                                            n3 = n4;
                                            if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3133))) break block17;
                                            if (n3 == 0) break block18;
                                            if (1X.c("k", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3134)), (long)l2) == false) break block19;
                                        }
                                        catch (2Q q) {
                                            throw 1X.a(q);
                                        }
                                        return true;
                                    }
                                    catch (2Q q) {
                                        throw 1X.a(q);
                                    }
                                }
                                callSite = callSite2;
                            }
                            n3 = 0;
                        }
                        CallSite callSite3 = 1X.c("k", (Object)callSite, (int)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3135)), (long)l2);
                        try {
                            try {
                                try {
                                    try {
                                        object = n4;
                                        if (l2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3136))) {
                                            if (object == 0) break block20;
                                            object = callSite3;
                                        }
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3137)) <= l2) break block21;
                                        if (object == 1X.b("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 379)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3138)) ^ l2))) break block22;
                                    }
                                    catch (2Q q) {
                                        throw 1X.a(q);
                                    }
                                    c = callSite3;
                                    if (n4 == 0) break block23;
                                }
                                catch (2Q q) {
                                    throw 1X.a(q);
                                }
                                object = 1X.c("\u00e1", (char)c, (int)1X.b("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 380)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3139)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3140)), (long)l2);
                                if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3141))) break block21;
                                if (object >= 0) break block22;
                            }
                            catch (2Q q) {
                                throw 1X.a(q);
                            }
                            return true;
                        }
                        catch (2Q q) {
                            throw 1X.a(q);
                        }
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = n;
                    objectArray2[1] = n2;
                    objectArray2[0] = class_119052;
                    object = 1X.c("k", (Object)1X.c("\u00d1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3142)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3143)), (long)l2);
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l;
                1X.c("k", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3144)), (long)l2);
            }
            c = true;
        }
        return c != 0;
    }

    private void 5(Object[] objectArray) {
        block6: {
            CallSite callSite;
            long l;
            block7: {
                boolean bl;
                1X x;
                l = (Long)objectArray[0];
                long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3145))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3146));
                boolean bl2 = 5M.4();
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                callSite = 1X.c("k", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3147)), (long)l);
                try {
                    x = this;
                    bl = callSite != null;
                }
                catch (2Q q) {
                    throw 1X.a(q);
                }
                try {
                    try {
                        1X.c("\u00d5", (Object)x, (boolean)bl, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3148)), (long)l);
                        if (bl2) break block6;
                        if (callSite != null) break block7;
                    }
                    catch (2Q q) {
                        throw 1X.a(q);
                    }
                    return;
                }
                catch (2Q q) {
                    throw 1X.a(q);
                }
            }
            1X.c("\u00d5", (Object)this, (int)1X.c("\u00d1", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3149)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3150)), (long)l);
            1X.c("k", (Object)1X.c("\u00d1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3151)), (long)l), (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3152)), (long)l);
        }
    }

    /*
     * Exception decompiling
     */
    public 2l 9(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [10[TRYBLOCK]], but top level block is 11[SWITCH]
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

    private static int 8(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)1X.c("\u00e1", (char)1X.c("k", (String)objectArray[1], (int)((Integer)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3200)), (long)l), (int)1X.b("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 388)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3201)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3202)), (long)l);
    }

    private static int 2(Object[] objectArray) {
        String string = (String)objectArray[1];
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[2];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3203))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3204));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = n;
        objectArray2[1] = string;
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = n + 1;
        objectArray3[1] = string;
        objectArray3[0] = l2;
        return (int)(1X.c("\u00e1", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3205)), (long)l) * 1X.b("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 389)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3206)) ^ l)) + 1X.c("\u00e1", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3207)), (long)l));
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        1X.a = dev.krypton.d.a(5873660266722502991L, 4849172058222545979L, MethodHandles.lookup().lookupClass()).a(152078187419833L);
                        1X.h = new Object[66];
                        1X.i = new String[66];
                        1X.a();
                        1X.d = new HashMap<K, V>(13);
                        var11 = 1X.a ^ 107783111458470L;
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
                        var20_3 = new String[4];
                        var18_4 = 0;
                        var17_5 = "\u00b6\u00f8\u00cd.\u00e1\r?|\u00f0\u00e6\u00f45.Bf\u001b\u0018\u00c9b\u00c1$Q\u00b0\u00ec\u00a9l\u00c9\u0090iY\u0001\u00b3\u00e79\u00c8\u008e-'\u001e\u00b5e";
                        var19_6 = "\u00b6\u00f8\u00cd.\u00e1\r?|\u00f0\u00e6\u00f45.Bf\u001b\u0018\u00c9b\u00c1$Q\u00b0\u00ec\u00a9l\u00c9\u0090iY\u0001\u00b3\u00e79\u00c8\u008e-'\u001e\u00b5e".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = 1X.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u0005\u008e\u0018G6\u00c2\u00bc.\u00d6 JHZh\u00a7(0'j\u00cf\u0016<[\u00dd\u00ac\u00ba\u00df\u00a0\u0085\u00a7\u00ef-\u0005\u001f.d\u0081Ge(\u00c8\u000b\u00af\u0095@\u0091r\u00aa{\u00e4\u0097\u0095\u0015\u00e6\u001e\u00c2n\u0095\u0084\u00d8\u00a9\u00b7\u00a8\u00e7W";
                            var19_6 = "\u0005\u008e\u0018G6\u00c2\u00bc.\u00d6 JHZh\u00a7(0'j\u00cf\u0016<[\u00dd\u00ac\u00ba\u00df\u00a0\u0085\u00a7\u00ef-\u0005\u001f.d\u0081Ge(\u00c8\u000b\u00af\u0095@\u0091r\u00aa{\u00e4\u0097\u0095\u0015\u00e6\u001e\u00c2n\u0095\u0084\u00d8\u00a9\u00b7\u00a8\u00e7W".length();
                            var16_7 = 16;
                            var15_8 = -1;
lbl37:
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
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = 1X.a(var21_9).intern();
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
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                1X.b = var20_3;
                1X.c = new String[4];
                1X.g = new HashMap<K, V>(13);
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
                var6_12 = new long[15];
                var3_13 = 0;
                var4_14 = "ZO\u0010(}\u00c4\u00b0O\u008c\u00b3\u0094\u0098\u00f7\u00fa\u00ba\u0012\u00b3\u00c0\u0007f{/c\u009fK\u00c1\u00e0cw\u00f1tV\u0094\u00bc\u008e\u00d6/x~E\u001f\u00d5\u00b0\u0019<\u001b\u0014i7\u00a4\u00ae\th\u0094}_\u00ac\u00a5\u00f3\u001e\u00e7|'\"\u00e4\u00e0!\u00fe\u00ad\u008c@\u00c4\\\u00e1I\u00e1\u00e1K\u00e9\u0001\u00f6\u00dfx\u00059.\u00ae\u00901\u00ee\u0016\u00fb\u00a6M\u00e04^\r~\u0001\u00b0\u00b2\u000bJ";
                var5_15 = "ZO\u0010(}\u00c4\u00b0O\u008c\u00b3\u0094\u0098\u00f7\u00fa\u00ba\u0012\u00b3\u00c0\u0007f{/c\u009fK\u00c1\u00e0cw\u00f1tV\u0094\u00bc\u008e\u00d6/x~E\u001f\u00d5\u00b0\u0019<\u001b\u0014i7\u00a4\u00ae\th\u0094}_\u00ac\u00a5\u00f3\u001e\u00e7|'\"\u00e4\u00e0!\u00fe\u00ad\u008c@\u00c4\\\u00e1I\u00e1\u00e1K\u00e9\u0001\u00f6\u00dfx\u00059.\u00ae\u00901\u00ee\u0016\u00fb\u00a6M\u00e04^\r~\u0001\u00b0\u00b2\u000bJ".length();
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
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "s\u00d1\u0006\u00d8\u00d9\u00bf\u0002\u00e3]\u001e\u00f0\u0095\u00ff\u00b8\u00a0\u00d9";
                    var5_15 = "s\u00d1\u0006\u00d8\u00d9\u00bf\u0002\u00e3]\u001e\u00f0\u0095\u00ff\u00b8\u00a0\u00d9".length();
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
lbl94:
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
lbl107:
                // 1 sources

                ** continue;
            }
        }
        1X.e = var6_12;
        1X.f = new Integer[15];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 390)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3208))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 391));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2492)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2493)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2494), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2495));
            1X.c[n2] = 1X.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 1X.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2496)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2497)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2498)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3209))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 392));
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2499)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2500)), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2501), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 393))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 394))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 395))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1X.class, 396));
            1X.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 1X.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2502)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2503)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2504)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 14;
            case 1 -> 23;
            case 2 -> 59;
            case 3 -> 56;
            case 4 -> 50;
            case 5 -> 58;
            case 6 -> 32;
            case 7 -> 37;
            case 8 -> 4;
            case 9 -> 5;
            case 10 -> 44;
            case 11 -> 61;
            case 12 -> 35;
            case 13 -> 42;
            case 14 -> 11;
            case 15 -> 28;
            case 16 -> 46;
            case 17 -> 15;
            case 18 -> 19;
            case 19 -> 10;
            case 20 -> 1;
            case 21 -> 45;
            case 22 -> 8;
            case 23 -> 18;
            case 24 -> 12;
            case 25 -> 53;
            case 26 -> 16;
            case 27 -> 54;
            case 28 -> 34;
            case 29 -> 48;
            case 30 -> 40;
            case 31 -> 21;
            case 32 -> 0;
            case 33 -> 33;
            case 34 -> 25;
            case 35 -> 9;
            case 36 -> 29;
            case 37 -> 7;
            case 38 -> 27;
            case 39 -> 41;
            case 40 -> 63;
            case 41 -> 38;
            case 42 -> 36;
            case 43 -> 3;
            case 44 -> 49;
            case 45 -> 20;
            case 46 -> 62;
            case 47 -> 47;
            case 48 -> 39;
            case 49 -> 24;
            case 50 -> 43;
            case 51 -> 2;
            case 52 -> 26;
            case 53 -> 31;
            case 54 -> 55;
            case 55 -> 13;
            case 56 -> 22;
            case 57 -> 52;
            case 58 -> 17;
            case 59 -> 30;
            case 60 -> 57;
            case 61 -> 51;
            case 62 -> 60;
            default -> 6;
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
        1X.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2505);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2506);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2507);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2508);
        objectArray[4] = Integer.TYPE;
        1X.i[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2509);
        objectArray[5] = Character.TYPE;
        1X.i[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2510);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2511);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2512);
        objectArray[8] = Void.TYPE;
        1X.i[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2513);
        objectArray[9] = Boolean.TYPE;
        1X.i[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2514);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2515);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2516);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2517);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2518);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2519);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2520);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2521);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2522);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2523);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2524);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2525);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2526);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2527);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2528);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2529);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2530);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2531);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2532);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2533);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2534);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2535);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2536);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2537);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2538);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2539);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2540);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2541);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2542);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2543);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2544);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2545);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2546);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2547);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2548);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2549);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2550);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2551);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2552);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2553);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2554);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2555);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2556);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2557);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2558);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2559);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2560);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2561);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2562);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2563);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2564);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2565);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2566);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2567);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2568);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2569);
        Object[] objectArray2 = objectArray;
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2570);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 1X.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                1X.h[n] = clazz = Class.forName(i[n]);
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
        Field field = 1X.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 1X.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 1X.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = 1X.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 1X.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 1X.a(clazz3, string2, clazz2)) != null) {
                    1X.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 1X.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        1X.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2571))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 1X.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3210), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2572)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 1X.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 1X.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 1X.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = 1X.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 1X.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 1X.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        1X.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2573))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 1X.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3211), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 1X.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        1X.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2574))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 1X.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1X.class, 3212), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2575)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2576));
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
            if (c == '\u00d1' || c == '\u00d5' || c == '\u00ed' || c == '\u00aa') {
                field = 1X.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d1' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 1X.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'k' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00e1' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2577)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2578)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2579)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 1X.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2580)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2581)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1X.class, 2582)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(1X.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(1X.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(1X.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

