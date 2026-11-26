/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.1;
import dev.krypton.2Q;
import dev.krypton.2q;
import dev.krypton.3T;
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
import net.minecraft.class_1799;
import net.minecraft.class_1820;
import net.minecraft.class_2202;
import net.minecraft.class_2211;
import net.minecraft.class_2397;
import net.minecraft.class_2680;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 6o
extends 5u {
    private 4j 0;
    private 4X 8;
    private boolean 9;
    private int 85;
    private int 6;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String XFVcujrtPV = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6o(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41191))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41192));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static double 7(Object[] var0) {
        block41: {
            block46: {
                block48: {
                    block45: {
                        block42: {
                            block43: {
                                block44: {
                                    block40: {
                                        block38: {
                                            block39: {
                                                block37: {
                                                    var2_1 = (Long)var0[3];
                                                    var4_2 = (class_2680)var0[1];
                                                    var1_3 = (class_1799)var0[0];
                                                    var6_4 = ((var2_1 = 6o.b ^ var2_1) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41193))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41194));
                                                    var8_5 = 1.6();
                                                    try {
                                                        try {
                                                            try {
                                                                v0 = 6o.c("\u00db", (Object)((Predicate)var0[2]), (Object)var1_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41195)), (long)var2_1);
                                                                if (var8_5 == null) break block37;
                                                                if (v0 != false) {
                                                                }
                                                                ** GOTO lbl34
                                                            }
                                                            catch (2Q v1) {
                                                                throw 6o.a(v1);
                                                            }
                                                            v2 = var1_3;
                                                            if (var2_1 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41196)) || var8_5 == null) break block38;
                                                        }
                                                        catch (2Q v3) {
                                                            throw 6o.a(v3);
                                                        }
                                                        v4 = new Object[2];
                                                        v4[1] = var6_4;
                                                        v4[0] = v2;
                                                        v0 = 6o.c("T", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41197)), (long)var2_1);
                                                    }
                                                    catch (2Q v5) {
                                                        throw 6o.a(v5);
                                                    }
                                                }
                                                try {
                                                    if (v0 != false) break block39;
lbl34:
                                                    // 2 sources

                                                    return  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6o.class, 2390);
                                                }
                                                catch (2Q v6) {
                                                    throw 6o.a(v6);
                                                }
                                            }
                                            v2 = var1_3;
                                        }
                                        try {
                                            try {
                                                v7 = var8_5;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41198)) > var2_1) {
                                                    if (v7 == null) break block40;
                                                    if (6o.c("\u00db", (Object)v2, (Object)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41199)), (long)var2_1) != false) break block41;
                                                }
                                                ** GOTO lbl60
                                            }
                                            catch (2Q v8) {
                                                throw 6o.a(v8);
                                            }
                                            v2 = var1_3;
                                        }
                                        catch (2Q v9) {
                                            throw 6o.a(v9);
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    v7 = var8_5;
lbl60:
                                                    // 2 sources

                                                    if (v7 == null) break block42;
                                                    if (6o.c("\u00db", (Object)v2, (Object)6o.c("o", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41200)), (long)var2_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41201)), (long)var2_1) == false) break block43;
                                                }
                                                catch (2Q v10) {
                                                    throw 6o.a(v10);
                                                }
                                                v11 = 6o.c("\u00db", (Object)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41202)), (long)var2_1);
                                                if (var2_1 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41203)) || var8_5 == null) break block44;
                                            }
                                            catch (2Q v12) {
                                                throw 6o.a(v12);
                                            }
                                            if (v11 instanceof class_2211) break block41;
                                        }
                                        catch (2Q v13) {
                                            throw 6o.a(v13);
                                        }
                                        v11 = 6o.c("\u00db", (Object)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41204)), (long)var2_1);
                                    }
                                    catch (2Q v14) {
                                        throw 6o.a(v14);
                                    }
                                }
                                try {
                                    v15 /* !! */  = v11 instanceof class_2202;
                                    if (var2_1 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41205)) || var8_5 == null) break block45;
                                    if (v15 /* !! */ ) break block41;
                                }
                                catch (2Q v16) {
                                    throw 6o.a(v16);
                                }
                            }
                            v2 = var1_3;
                        }
                        v15 /* !! */  = 6o.c("\u00db", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41206)), (long)var2_1) instanceof class_1820;
                    }
                    try {
                        block47: {
                            try {
                                try {
                                    try {
                                        if (var8_5 == null) break block46;
                                        if (!v15 /* !! */ ) break block47;
                                    }
                                    catch (2Q v17) {
                                        throw 6o.a(v17);
                                    }
                                    v18 = var4_2;
                                    if (var8_5 == null) break block48;
                                }
                                catch (2Q v19) {
                                    throw 6o.a(v19);
                                }
                                if (6o.c("\u00db", (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41207)), (long)var2_1) instanceof class_2397) break block41;
                            }
                            catch (2Q v20) {
                                throw 6o.a(v20);
                            }
                        }
                        v18 = var4_2;
                    }
                    catch (2Q v21) {
                        throw 6o.a(v21);
                    }
                }
                v15 /* !! */  = 6o.c("\u00db", (Object)v18, (Object)6o.c("o", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41208)), (long)var2_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41209)), (long)var2_1);
            }
            try {
                if (!v15 /* !! */ ) {
                    return  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6o.class, 2391);
                }
            }
            catch (2Q v22) {
                throw 6o.a(v22);
            }
        }
        var9_6 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6o.class, 2392);
        return var9_6 += (double)(6o.c("\u00db", (Object)var1_3, (Object)var4_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41210)), (long)var2_1) * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6o.class, 764)));
    }

    public static boolean 8(Object[] objectArray) {
        Object object;
        block18: {
            block20: {
                block19: {
                    long l = (Long)objectArray[1];
                    class_1799 class_17992 = (class_1799)objectArray[0];
                    l = b ^ l;
                    0Z[] zArray = 1.6();
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        object = 6o.c("\u00db", (Object)class_17992, (Object)6o.c("o", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41211)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41212)), (long)l);
                                                        if (zArray == null) break block18;
                                                        if (object != false) break block19;
                                                    }
                                                    catch (2Q q) {
                                                        throw 6o.a(q);
                                                    }
                                                    object = 6o.c("\u00db", (Object)class_17992, (Object)6o.c("o", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41213)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41214)), (long)l);
                                                    if (zArray == null) break block18;
                                                }
                                                catch (2Q q) {
                                                    throw 6o.a(q);
                                                }
                                                if (object != false) break block19;
                                            }
                                            catch (2Q q) {
                                                throw 6o.a(q);
                                            }
                                            object = 6o.c("\u00db", (Object)class_17992, (Object)6o.c("o", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41215)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41216)), (long)l);
                                            if (zArray == null) break block18;
                                        }
                                        catch (2Q q) {
                                            throw 6o.a(q);
                                        }
                                        if (object != false) break block19;
                                    }
                                    catch (2Q q) {
                                        throw 6o.a(q);
                                    }
                                    object = 6o.c("\u00db", (Object)class_17992, (Object)6o.c("o", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41217)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41218)), (long)l);
                                    if (zArray == null) break block18;
                                }
                                catch (2Q q) {
                                    throw 6o.a(q);
                                }
                                if (object != false) break block19;
                            }
                            catch (2Q q) {
                                throw 6o.a(q);
                            }
                            object = 6o.c("\u00db", (Object)class_17992, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41219)), (long)l) instanceof class_1820;
                            if (zArray == null) break block18;
                        }
                        catch (2Q q) {
                            throw 6o.a(q);
                        }
                        if (object == false) break block20;
                    }
                    catch (2Q q) {
                        throw 6o.a(q);
                    }
                }
                object = true;
                break block18;
            }
            object = false;
        }
        return (boolean)object;
    }

    @3T
    public void 8(4a a2) {
        block17: {
            6o o;
            long l;
            block15: {
                l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41220));
                long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41221))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41222));
                0Z[] zArray = 1.6();
                try {
                    block16: {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                o = this;
                                                if (zArray == null) break block15;
                                                if (6o.c("\u00a5", (Object)o, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41223)), (long)l) > 0) break block16;
                                            }
                                            catch (2Q q) {
                                                throw 6o.a(q);
                                            }
                                            o = this;
                                            if (zArray == null) break block15;
                                        }
                                        catch (2Q q) {
                                            throw 6o.a(q);
                                        }
                                        if (6o.c("\u00a5", (Object)o, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41224)), (long)l) == false) break block16;
                                    }
                                    catch (2Q q) {
                                        throw 6o.a(q);
                                    }
                                    o = this;
                                    if (zArray == null) break block15;
                                }
                                catch (2Q q) {
                                    throw 6o.a(q);
                                }
                                if (6o.c("\u00a5", (Object)o, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41225)), (long)l) != -1) {
                                }
                                break block16;
                            }
                            catch (2Q q) {
                                throw 6o.a(q);
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = (int)6o.c("\u00a5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41226)), (long)l);
                            objectArray[0] = l2;
                            6o.c("T", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41227)), (long)l);
                            6o.c("I", (Object)this, (boolean)6o.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6o.class, 4965)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41228)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41229)), (long)l);
                            if (zArray != null) break block17;
                        }
                        catch (2Q q) {
                            throw 6o.a(q);
                        }
                    }
                    o = this;
                }
                catch (2Q q) {
                    throw 6o.a(q);
                }
            }
            6o.c("I", (Object)o, (int)(6o.c("\u00a5", (Object)o, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41230)), (long)l) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41231)), (long)l);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @3T
    public void 2(2q var1_1) {
        block43: {
            block41: {
                block42: {
                    block38: {
                        block39: {
                            block37: {
                                block33: {
                                    v0 = var2_2 = 6o.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41232));
                                    var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41233))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41234));
                                    var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41235))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41236));
                                    v1 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41237))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41238));
                                    var8_5 = (int)(v1 >>> 32);
                                    var9_6 = (int)(v1 << 32 >>> 40);
                                    var10_7 = (int)(v1 << 56 >>> 56);
                                    var11_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41239))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41240));
                                    var13_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41241))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41242));
                                    var16_10 = 6o.c("\u00db", (Object)6o.c("\u00a5", (Object)6o.c("\u00a5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41243)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41244)), (long)var2_2), (Object)6o.c("\u00a5", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41245)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41246)), (long)var2_2);
                                    var17_11 = 6o.c("\u00db", (Object)6o.c("\u00a5", (Object)6o.c("\u00a5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41247)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41248)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41249)), (long)var2_2);
                                    var18_12 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6o.class, 2393);
                                    var15_13 = 1.6();
                                    6o.c("I", (Object)this, (int)6o.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6o.class, 4966)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41250)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41251)), (long)var2_2);
                                    for (var20_14 = 0; var20_14 < 6o.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6o.class, 4967)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41252)) ^ var2_2)); ++var20_14) {
                                        block36: {
                                            block34: {
                                                var21_15 = 6o.c("\u00db", (Object)6o.c("\u00db", (Object)6o.c("\u00a5", (Object)6o.c("\u00a5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41253)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41254)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41255)), (long)var2_2), (int)var20_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41256)), (long)var2_2);
                                                v2 = new Object[4];
                                                v2[3] = var11_8;
                                                v2[2] = (Predicate<class_1799>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, 6(int int byte net.minecraft.class_1799 ), (Lnet/minecraft/class_1799;)Z)((6o)this, (int)var8_5, (int)var9_6, (byte)((byte)var10_7));
                                                v2[1] = var16_10;
                                                v2[0] = var21_15;
                                                var22_16 = 6o.c("T", (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41257)), (long)var2_2);
                                                try {
                                                    try {
                                                        try {
                                                            if (var15_13 == null) break block33;
                                                            v3 = var22_16;
                                                            if (var15_13 == null) break block34;
                                                        }
                                                        catch (2Q v4) {
                                                            throw 6o.a(v4);
                                                        }
                                                        if (v3 < ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6o.class, 2394))) {
                                                            continue;
                                                        }
                                                    }
                                                    catch (2Q v5) {
                                                        throw 6o.a(v5);
                                                    }
                                                }
                                                catch (2Q v6) {
                                                    throw 6o.a(v6);
                                                }
                                                v3 = var22_16;
                                            }
                                            try {
                                                try {
                                                    if (var15_13 == null) break block36;
                                                    if (!(v3 > var18_12)) continue;
                                                }
                                                catch (2Q v7) {
                                                    throw 6o.a(v7);
                                                }
                                                v3 = var22_16;
                                            }
                                            catch (2Q v8) {
                                                throw 6o.a(v8);
                                            }
                                        }
                                        var18_12 = (double)v3;
                                        6o.c("I", (Object)this, (int)var20_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41258)), (long)var2_2);
                                        if (var15_13 != null) continue;
                                    }
                                    try {
                                        try {
                                            try {
                                                v9 = this;
                                                if (var15_13 == null) break block37;
                                                if (6o.c("\u00a5", (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41259)), (long)var2_2) == -1) break block33;
                                            }
                                            catch (2Q v10) {
                                                throw 6o.a(v10);
                                            }
                                            v11 = new Object[4];
                                            v11[3] = var11_8;
                                            v11[2] = (Predicate<class_1799>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, 6(int int byte net.minecraft.class_1799 ), (Lnet/minecraft/class_1799;)Z)((6o)this, (int)var8_5, (int)var9_6, (byte)((byte)var10_7));
                                            v11[1] = var16_10;
                                            v11[0] = var17_11;
                                            cfr_temp_0 = var18_12 - 6o.c("T", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41260)), (long)var2_2);
                                            v12 /* !! */  = (CallSite)(cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1));
                                            if (var15_13 == null) break block38;
                                        }
                                        catch (2Q v13) {
                                            throw 6o.a(v13);
                                        }
                                        if (v12 /* !! */  <= 0) {
                                        }
                                        ** GOTO lbl115
                                    }
                                    catch (2Q v14) {
                                        throw 6o.a(v14);
                                    }
                                }
                                v9 = this;
                            }
                            try {
                                block40: {
                                    try {
                                        try {
                                            try {
                                                if (var15_13 == null) break block39;
                                                v15 = new Object[2];
                                                v15[1] = var17_11;
                                                v15[0] = var6_4;
                                                if (6o.c("\u00db", (Object)v9, (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41261)), (long)var2_2) != false) break block40;
                                            }
                                            catch (2Q v16) {
                                                throw 6o.a(v16);
                                            }
                                            v17 = var17_11;
                                            if (var15_13 == null) break block41;
                                        }
                                        catch (2Q v18) {
                                            throw 6o.a(v18);
                                        }
                                        v19 = new Object[2];
                                        v19[1] = var13_9;
                                        v19[0] = v17;
                                        if (6o.c("T", (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41262)), (long)var2_2) != false) break block42;
                                    }
                                    catch (2Q v20) {
                                        throw 6o.a(v20);
                                    }
                                }
                                v9 = this;
                            }
                            catch (2Q v21) {
                                throw 6o.a(v21);
                            }
                        }
                        v12 /* !! */  = 6o.c("\u00a5", (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41263)), (long)var2_2);
                    }
                    v22 = new Object[2];
                    v22[1] = (int)v12 /* !! */ ;
                    v22[0] = var4_3;
                    6o.c("T", (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41264)), (long)var2_2);
                }
                v17 = 6o.c("\u00db", (Object)6o.c("\u00a5", (Object)6o.c("\u00a5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41265)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41266)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41267)), (long)var2_2);
            }
            if (var15_13 != null) {
                var17_11 = v17;
                try {
                    v23 = new Object[2];
                    v23[1] = var17_11;
                    v23[0] = var6_4;
                    if (6o.c("\u00db", (Object)this, (Object)v23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41268)), (long)var2_2) == false) break block43;
                    v17 = var17_11;
                }
                catch (2Q v24) {
                    throw 6o.a(v24);
                }
            }
            try {
                v25 = new Object[2];
                v25[1] = var13_9;
                v25[0] = v17;
                if (6o.c("T", (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41269)), (long)var2_2) != false) {
                    6o.c("\u00db", (Object)6o.c("\u00a5", (Object)6o.c("\u00a5", (Object)6o.c("\u00a5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41270)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41271)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41272)), (long)var2_2), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41273)), (long)var2_2);
                    6o.c("\u00db", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41274)), (long)var2_2);
                }
            }
            catch (2Q v26) {
                throw 6o.a(v26);
            }
        }
    }

    private boolean 9(Object[] objectArray) {
        int n;
        block10: {
            block9: {
                Object object;
                long l;
                long l2;
                class_1799 class_17992;
                block8: {
                    class_17992 = (class_1799)objectArray[1];
                    l2 = (Long)objectArray[0];
                    long l3 = l2 = b ^ l2;
                    long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41275))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41276));
                    l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41277))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41278));
                    0Z[] zArray = 1.6();
                    try {
                        try {
                            try {
                                object = 6o.c("\u00db", (Object)6o.c("\u00a5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41279)), (long)l2), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41280)), (long)l2);
                                if (zArray == null) break block8;
                                if (object == false) break block9;
                            }
                            catch (2Q q) {
                                throw 6o.a(q);
                            }
                            n = 6o.c("\u00db", (Object)class_17992, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41281)), (long)l2);
                            if (zArray == null) break block10;
                        }
                        catch (2Q q) {
                            throw 6o.a(q);
                        }
                        object = n - 6o.c("\u00db", (Object)class_17992, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41282)), (long)l2);
                    }
                    catch (2Q q) {
                        throw 6o.a(q);
                    }
                }
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l;
                    if (object >= 6o.c("\u00db", (Object)class_17992, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41283)), (long)l2) * 6o.c("\u00db", (Object)6o.c("\u00a5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41284)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41285)), (long)l2) / 6o.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6o.class, 4968)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41286)) ^ l2))) break block9;
                    n = 1;
                    break block10;
                }
                catch (2Q q) {
                    throw 6o.a(q);
                }
            }
            n = false;
        }
        return n != 0;
    }

    private boolean 6(int n, int n2, byte by, class_1799 class_17992) {
        Object object;
        block2: {
            block3: {
                long l = ((long)n << 32 | (long)n2 << 40 >>> 32 | (long)by << 56 >>> 56) ^ b;
                long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41287))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41288));
                0Z[] zArray = 1.6();
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = class_17992;
                    objectArray[0] = l2;
                    object = 6o.c("\u00db", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41289)), (long)l);
                    if (zArray == null) break block2;
                    if (object != false) break block3;
                }
                catch (2Q q) {
                    throw 6o.a(q);
                }
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(6o.class, 201);
                6o.b = dev.krypton.d.a(8272068874926859649L, -4922207393443269277L, MethodHandles.lookup().lookupClass()).a(32437343344384L);
                6o.i = new Object[83];
                6o.j = new String[83];
                6o.b();
                6o.e = new HashMap<K, V>(13);
                var0 = 6o.b ^ 88669884225315L;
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
                var8_3 = new long[7];
                var5_4 = 0;
                var6_5 = "\u00fcb:\u00d4S\u00ce\u0091\u00cb\u00b95p?\u0083cJ*\u00e3\u00bb\u00e5\u00a2\u009a\u00b7@\\\u00aa\u00ab\u00b8\u00c5\\U\u00be\u00f7B-\u00cab\u00f3j\u009a(";
                var7_6 = "\u00fcb:\u00d4S\u00ce\u0091\u00cb\u00b95p?\u0083cJ*\u00e3\u00bb\u00e5\u00a2\u009a\u00b7@\\\u00aa\u00ab\u00b8\u00c5\\U\u00be\u00f7B-\u00cab\u00f3j\u009a(".length();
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
                    var6_5 = "\u001cv\u0081l\u00bf1\u00d6\u00da\u00edXd\u00b0\u00edv\u00c6(";
                    var7_6 = "\u001cv\u0081l\u00bf1\u00d6\u00da\u00edXd\u00b0\u00edv\u00c6(".length();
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
        6o.c = var8_3;
        6o.d = new Integer[7];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41290))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6o.class, 4969));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24657)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24658)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24659), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6o.class, 4970))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6o.class, 4971))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6o.class, 4972))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6o.class, 4973));
            6o.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 6o.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24660)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24661)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24662)) + methodType.toString(), exception);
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
            case 0 -> 25;
            case 1 -> 41;
            case 2 -> 16;
            case 3 -> 0;
            case 4 -> 8;
            case 5 -> 50;
            case 6 -> 21;
            case 7 -> 33;
            case 8 -> 4;
            case 9 -> 63;
            case 10 -> 13;
            case 11 -> 12;
            case 12 -> 18;
            case 13 -> 38;
            case 14 -> 9;
            case 15 -> 35;
            case 16 -> 60;
            case 17 -> 15;
            case 18 -> 5;
            case 19 -> 14;
            case 20 -> 1;
            case 21 -> 11;
            case 22 -> 28;
            case 23 -> 26;
            case 24 -> 58;
            case 25 -> 6;
            case 26 -> 59;
            case 27 -> 62;
            case 28 -> 49;
            case 29 -> 34;
            case 30 -> 19;
            case 31 -> 48;
            case 32 -> 32;
            case 33 -> 37;
            case 34 -> 57;
            case 35 -> 39;
            case 36 -> 20;
            case 37 -> 56;
            case 38 -> 22;
            case 39 -> 45;
            case 40 -> 51;
            case 41 -> 17;
            case 42 -> 43;
            case 43 -> 31;
            case 44 -> 10;
            case 45 -> 53;
            case 46 -> 23;
            case 47 -> 7;
            case 48 -> 30;
            case 49 -> 40;
            case 50 -> 36;
            case 51 -> 61;
            case 52 -> 44;
            case 53 -> 47;
            case 54 -> 24;
            case 55 -> 46;
            case 56 -> 52;
            case 57 -> 55;
            case 58 -> 54;
            case 59 -> 27;
            case 60 -> 3;
            case 61 -> 2;
            case 62 -> 29;
            default -> 42;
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
        6o.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24663);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24664);
        objectArray[2] = Boolean.TYPE;
        6o.j[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24665);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24666);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24667);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24668);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24669);
        objectArray[7] = Float.TYPE;
        6o.j[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24670);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24671);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24672);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24673);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24674);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24675);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24676);
        objectArray[14] = Integer.TYPE;
        6o.j[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24677);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24678);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24679);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24680);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24681);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24682);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24683);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24684);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24685);
        objectArray[23] = Void.TYPE;
        6o.j[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24686);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24687);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24688);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24689);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24690);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24691);
        objectArray[29] = Double.TYPE;
        6o.j[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24692);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24693);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24694);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24695);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24696);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24697);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24698);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24699);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24700);
        objectArray[38] = Long.TYPE;
        6o.j[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24701);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24702);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24703);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24704);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24705);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24706);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24707);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24708);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24709);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24710);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24711);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24712);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24713);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24714);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24715);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24716);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24717);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24718);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24719);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24720);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24721);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24722);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24723);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24724);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24725);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24726);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24727);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24728);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24729);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24730);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24731);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24732);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24733);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24734);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24735);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24736);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24737);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24738);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24739);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24740);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24741);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24742);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24743);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24744);
        Object[] objectArray2 = objectArray;
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24745);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 6o.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                6o.i[n] = clazz = Class.forName(j[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static native Field c(Class var0, String var1, Class var2);

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = 6o.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 6o.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 6o.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 6o.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6o.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6o.c(clazz3, string2, clazz2)) != null) {
                    6o.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6o.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6o.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24746))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6o.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41291), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24747)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        int n = 6o.e(l, l2);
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
                clazz3 = 6o.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 6o.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6o.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        6o.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24748))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6o.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41292), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6o.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6o.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24749))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6o.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6o.class, 41293), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24750)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24751));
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
            if (c == '\u00a5' || c == 'I' || c == 'o' || c == 'M') {
                field = 6o.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'I' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'o' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6o.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00db' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'T' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24752)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24753)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24754)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 6o.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24755)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24756)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6o.class, 24757)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6o.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(6o.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

