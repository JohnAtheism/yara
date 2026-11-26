/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.google.gson.JsonObject;
import dev.krypton.2Q;
import dev.krypton.3N;
import dev.krypton.3l;
import dev.krypton.7a;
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
import java.util.function.BiConsumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 3O {
    private static BiConsumer 6;
    private static 3l 0;
    private static Runnable 3;
    private static boolean 1;
    private static JsonObject 8;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;
    private static transient /* synthetic */ String gualKNtXHO = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public static void 1(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = a ^ l;
        3O.c("\u00cf", (BiConsumer)((BiConsumer)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13170)), (long)l);
    }

    public static boolean 7(Object[] objectArray) {
        long l;
        long l2;
        block4: {
            Object object;
            block5: {
                block6: {
                    l2 = (Long)objectArray[1];
                    long l3 = l2 = a ^ l2;
                    long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13171))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13172));
                    l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13173))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13174));
                    long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13175))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13176));
                    boolean bl = 3N.9();
                    try {
                        try {
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = arg_0 -> 3O.4(l5, arg_0);
                            objectArray2[0] = l4;
                            3O.c("\u00cf", (3l)((Object)3O.c("q", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13177)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13178)), (long)l2);
                            if (bl) break block4;
                            object = 3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13179)), (long)l2);
                            if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13180))) break block5;
                            if (object != null) break block6;
                        }
                        catch (2Q q) {
                            throw 3O.a(q);
                        }
                        return false;
                    }
                    catch (2Q q) {
                        throw 3O.a(q);
                    }
                }
                object = objectArray[2];
            }
            3O.c("\u00cf", (Runnable)((Runnable)object), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13181)), (long)l2);
        }
        JsonObject jsonObject = new JsonObject();
        3O.c("\u00f2", (Object)jsonObject, (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7782)), (Object)3O.c("q", (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13182)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13183)), (long)l2);
        3O.c("\u00f2", (Object)jsonObject, (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1553)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13184)) ^ l2)), (Object)3O.c("q", (long)((Long)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13185)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13186)), (long)l2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l;
        objectArray3[1] = jsonObject;
        objectArray3[0] = 3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13188)), (long)l2);
        3O.c("\u00f2", (Object)3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13187)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13189)), (long)l2);
        return true;
    }

    public static boolean 2(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = a ^ l;
        try {
            bl = 3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13190)), (long)l) != null;
        }
        catch (2Q q) {
            throw 3O.a(q);
        }
        return bl;
    }

    public static void 9(Object[] objectArray) {
        long l = (Long)objectArray[1];
        3N n = (3N)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13191))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13192));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13193))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13194));
        try {
            if (3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13195)), (long)l) == null) {
                return;
            }
        }
        catch (2Q q) {
            throw 3O.a(q);
        }
        try {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l4;
            3O.c("\u00cf", (JsonObject)3O.c("\u00f2", (Object)n, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13196)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13197)), (long)l);
            if (l < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13198)) && 3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13199)), (long)l) != false) {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l3;
                3O.c("q", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13200)), (long)l);
            }
        }
        catch (2Q q) {
            throw 3O.a(q);
        }
    }

    public static void 5(Object[] objectArray) {
        block3: {
            CallSite callSite;
            long l;
            long l2;
            block2: {
                l2 = (Long)objectArray[0];
                l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13201))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13202));
                boolean bl = 3N.9();
                try {
                    callSite = 3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13203)), (long)l2);
                    if (bl) break block2;
                    if (callSite == null) break block3;
                }
                catch (2Q q) {
                    throw 3O.a(q);
                }
                callSite = 3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13204)), (long)l2);
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            3O.c("\u00f2", (Object)callSite, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13205)), (long)l2);
            int n =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1554);
            3O.c("\u00cf", null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13206)), (long)l2);
            long l3 = ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13207)) ^ l2;
            3O.c("\u00cf", null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13208)), (long)l2);
            3O.c("\u00cf", (boolean)3O.b("c", (int)n, (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13209)), (long)l2);
            3O.c("\u00cf", null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13210)), (long)l2);
        }
    }

    private static void 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13211))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13212));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13213))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13214));
        JsonObject jsonObject = new JsonObject();
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        3O.c("\u00f2", (Object)jsonObject, (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1555)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13215)) ^ l)), (Object)3O.c("q", (int)3O.c("q", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13216)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13217)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13218)), (long)l);
        3O.c("\u00f2", (Object)jsonObject, (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1556)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13219)) ^ l)), (Object)3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13220)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13221)), (long)l);
        JsonObject jsonObject2 = new JsonObject();
        3O.c("\u00f2", (Object)jsonObject2, (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1557)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13222)) ^ l)), (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1558)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13223)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13224)), (long)l);
        3O.c("\u00f2", (Object)jsonObject2, (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1559)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13225)) ^ l)), (Object)jsonObject, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13226)), (long)l);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l3;
        objectArray3[1] = jsonObject2;
        objectArray3[0] = 3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13228)), (long)l);
        3O.c("\u00f2", (Object)3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13227)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13229)), (long)l);
        3O.c("\u00cf", null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13230)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static void 4(long var0, 7a var2_1) {
        block41: {
            block51: {
                block50: {
                    block49: {
                        block48: {
                            block44: {
                                block43: {
                                    block47: {
                                        block45: {
                                            block46: {
                                                block42: {
                                                    block37: {
                                                        block40: {
                                                            block38: {
                                                                block39: {
                                                                    v0 = var0 = 3O.a ^ var0;
                                                                    var3_2 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13231))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13232));
                                                                    var5_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13233))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13234));
                                                                    var7_4 = 3N.6();
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                v1 = 3O.c("\u00f2", (Object)var2_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13235)), (long)var0);
                                                                                if (var7_4 == 0) break block37;
                                                                                if (v1 == 3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13236)), (long)var0)) {
                                                                                }
                                                                                ** GOTO lbl40
                                                                            }
                                                                            catch (2Q v2) {
                                                                                throw 3O.a(v2);
                                                                            }
                                                                            v3 = 3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13237)), (long)var0);
                                                                            v4 /* !! */  = var7_4;
                                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13238)) < var0) break block38;
                                                                            if (v4 /* !! */  == 0) break block39;
                                                                        }
                                                                        catch (2Q v5) {
                                                                            throw 3O.a(v5);
                                                                        }
                                                                        if (v3 == null) break block40;
                                                                    }
                                                                    catch (2Q v6) {
                                                                        throw 3O.a(v6);
                                                                    }
                                                                    v3 = 3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13239)), (long)var0);
                                                                }
                                                                v4 /* !! */  = (int)3O.c("\u00f2", (Object)3O.c("\u00f2", (Object)3O.c("\u00f2", (Object)var2_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13240)), (long)var0), (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1560)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13241)) ^ var0)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13242)), (long)var0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13243)), (long)var0);
                                                            }
                                                            3O.c("\u00f2", (Object)v3, (Object)3O.c("q", (int)v4 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13244)), (long)var0), (Object)3O.c("\u00f2", (Object)3O.c("\u00f2", (Object)3O.c("\u00f2", (Object)var2_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13245)), (long)var0), (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1561)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13246)) ^ var0)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13247)), (long)var0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13248)), (long)var0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13249)), (long)var0);
                                                        }
                                                        try {
                                                            try {
                                                                v7 = new Object[1];
                                                                v7[0] = var3_2;
                                                                3O.c("q", (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13250)), (long)var0);
                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13251)) >= var0 && var7_4 != 0) break block41;
lbl40:
                                                                // 2 sources

                                                                v8 = var2_1;
                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13252)) < var0 || var7_4 == 0) break block42;
                                                            }
                                                            catch (2Q v9) {
                                                                throw 3O.a(v9);
                                                            }
                                                            v1 = 3O.c("\u00f2", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13253)), (long)var0);
                                                        }
                                                        catch (2Q v10) {
                                                            throw 3O.a(v10);
                                                        }
                                                    }
                                                    try {
                                                        if (v1 != 3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13254)), (long)var0)) break block41;
                                                        v8 = var2_1;
                                                    }
                                                    catch (2Q v11) {
                                                        throw 3O.a(v11);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            v12 = var7_4;
                                                            if (var0 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13255))) ** GOTO lbl103
                                                            if (v12 == 0) break block43;
                                                            if (3O.c("\u00f2", (Object)3O.c("\u00f2", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13256)), (long)var0), (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1562)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13257)) ^ var0)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13258)), (long)var0) != false) {
                                                            }
                                                            ** GOTO lbl96
                                                        }
                                                        catch (2Q v13) {
                                                            throw 3O.a(v13);
                                                        }
                                                        v14 = 3O.c("\u00f2", (Object)var2_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13259)), (long)var0);
                                                        if (var0 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13260)) || var7_4 == 0) break block44;
                                                    }
                                                    catch (2Q v15) {
                                                        throw 3O.a(v15);
                                                    }
                                                    if (3O.c("\u00f2", (Object)3O.c("\u00f2", (Object)3O.c("\u00f2", (Object)v14, (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1563)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13261)) ^ var0)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13262)), (long)var0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13263)), (long)var0), (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1564)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13264)) ^ var0)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13265)), (long)var0) != false) {
                                                    }
                                                    ** GOTO lbl96
                                                }
                                                catch (2Q v16) {
                                                    throw 3O.a(v16);
                                                }
                                                var8_5 = 3O.c("\u00f2", (Object)3O.c("\u00f2", (Object)var2_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13266)), (long)var0), (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1565)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13267)) ^ var0)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13268)), (long)var0);
                                                try {
                                                    v17 = 3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13269)), (long)var0);
                                                    v18 /* !! */  = var7_4;
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13270)) <= var0) break block45;
                                                    if (v18 /* !! */  == 0) break block46;
                                                    if (v17 == null) break block47;
                                                }
                                                catch (2Q v19) {
                                                    throw 3O.a(v19);
                                                }
                                                v17 = 3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13271)), (long)var0);
                                            }
                                            v18 /* !! */  = (int)3O.c("\u00f2", (Object)3O.c("\u00f2", (Object)var8_5, (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1566)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13272)) ^ var0)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13273)), (long)var0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13274)), (long)var0);
                                        }
                                        3O.c("\u00f2", (Object)v17, (Object)3O.c("q", (int)v18 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13275)), (long)var0), (Object)3O.c("\u00f2", (Object)3O.c("\u00f2", (Object)var8_5, (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1567)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13276)) ^ var0)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13277)), (long)var0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13278)), (long)var0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13279)), (long)var0);
                                    }
                                    try {
                                        if (var7_4 != 0) break block41;
lbl96:
                                        // 3 sources

                                        v8 = var2_1;
                                    }
                                    catch (2Q v20) {
                                        throw 3O.a(v20);
                                    }
                                }
                                try {
                                    v12 = var7_4;
lbl103:
                                    // 2 sources

                                    if (v12 == 0) break block48;
                                    v14 = 3O.c("\u00f2", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13280)), (long)var0);
                                }
                                catch (2Q v21) {
                                    throw 3O.a(v21);
                                }
                            }
                            try {
                                if (3O.c("\u00f2", (Object)v14, (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1568)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13281)) ^ var0)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13282)), (long)var0) == false) break block41;
                                v8 = var2_1;
                            }
                            catch (2Q v22) {
                                throw 3O.a(v22);
                            }
                        }
                        try {
                            v23 /* !! */  = 3O.c("\u00f2", (Object)3O.c("\u00f2", (Object)3O.c("\u00f2", (Object)3O.c("\u00f2", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13283)), (long)var0), (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1569)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13284)) ^ var0)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13285)), (long)var0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13286)), (long)var0), (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1570)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13287)) ^ var0)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13288)), (long)var0);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13289)) <= var0 || var7_4 == 0) break block49;
                            if (v23 /* !! */  == false) break block41;
                        }
                        catch (2Q v24) {
                            throw 3O.a(v24);
                        }
                        v23 /* !! */  = (CallSite)true;
                    }
                    try {
                        3O.c("\u00cf", (boolean)v23 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13290)), (long)var0);
                        v25 = 3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13291)), (long)var0);
                        if (var7_4 == 0) break block50;
                        if (v25 == null) break block51;
                    }
                    catch (2Q v26) {
                        throw 3O.a(v26);
                    }
                    v25 = 3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13292)), (long)var0);
                }
                3O.c("\u00f2", (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13293)), (long)var0);
            }
            try {
                v27 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13294);
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13295)) >= var0) {
                    if (3O.c("R", (long)v27, (long)var0) == null) break block41;
                    v27 = var5_3;
                }
                v28 = new Object[1];
                v28[0] = v27;
                3O.c("q", (Object)v28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13296)), (long)var0);
            }
            catch (2Q v29) {
                throw 3O.a(v29);
            }
        }
    }

    private static int 8(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        CallSite callSite = 3O.c("\u00f2", (Object)3O.c("q", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13297)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13298)), (long)l);
        return (int)3O.c("q", (Object)3O.c("\u00f2", (Object)callSite, (int)0, (int)3O.c("\u00f2", (Object)callSite, (int)3O.b("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1571)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13299)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13300)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13301)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13302)), (long)l);
    }

    private static void 7(long l, int n, String string) {
        l = a ^ l;
        3O.c("\u00f2", (Object)3O.c("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13303)), (long)l), (Object)3O.c("\u00f2", (Object)3O.c("\u00f2", (Object)3O.c("\u00f2", (Object)3O.c("\u00f2", (Object)3O.c("\u00f2", (Object)new StringBuilder(), (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1572)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13304)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13305)), (long)l), (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13306)), (long)l), (Object)3O.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1573)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13307)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13308)), (long)l), (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13309)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13310)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13311)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        3O.a = dev.krypton.d.a(9212350688620263699L, -278991274164963166L, MethodHandles.lookup().lookupClass()).a(74625267673142L);
                        var20 = 3O.a ^ 24139764832730L;
                        var22_1 = (var20 ^ 198461502708434481L) & -198580607012461348L;
                        3O.h = new Object[70];
                        3O.i = new String[70];
                        3O.a();
                        3O.d = new HashMap<K, V>(13);
                        var11_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var12_3 = 1; var12_3 < 8; ++var12_3) {
                            v2 = v2;
                            v2[var12_3] = (byte)(var20 << var12_3 * 8 >>> 56);
                        }
                        var11_2.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var18_4 = new String[18];
                        var16_5 = 0;
                        var15_6 = "\u00d5f\u0015~\u00de\u00b5\u00a3Z\u00f9\n\u0013A\u00fe\u00ab\u00fej(\u00f3\u00fe=m`\u0015cIeD\u00c0F\u0005\u008f\u00d8\u00ae$).%m\u00f0\u00cf,_\u00ed\u009c\u000e\u00f8\u0005\u00b1\u0090\u00f1^/\u00e5\u008a>\u00c4\u00bb\u0010kJ\u0011AG\u0099\u009d\u00df\u00bd\u0010\u00c9|\u00ce\u00e8\u00d3\u00df \u0000$\u00d9\b\u00c8GB\u0095DQ\u00a6/\u0019\u000b3'\u008c\u00a6\t\u0098\u00a4\u0094\u00ed\u0091\u00aa\u0013\u0082\u00bd\u00c9\u00e8\u000e\t\u0010\u00b7\u00c7\u009f\u0080\u008c\u00ca\u0004\u00f1H\u0016\u00d5\u001c\u008b\u00ee|\u00a2 \u00ad\u001e\u00a1\u00bbm\u009a\u00ea\u00aa\u0003\u00ab\u00af\f\u00ac\u00c9\u0006\u00a8\u00a8F\u0087%\u00ceI\b\u008f\u0088\u00a9\u0016\u00a2*(\u00fb\u00c5\u0010\u00ccq[\u00fcj\u00be\u0010\u00b2\u0000]\"k\u00df\u001c4,\u0010\u00a0\u00e03S\u0016\u00c4jT\u00e4\u00ca\u00e7[m\u00ad\u00d0\u00d5\u0010T\u00fb\u00b9\u00cf\u0014\u0015\u0081\u00af<\u00ea\u00cb\u00f0#\u00a7P\u009a\u00101\u00e6\"\u000fz\u008fP\u00b3\u00b8.]\u0098\u0017$\u00db|\u0018\u00adY\u0003y\u00e5\u00aa^\u0090\u00feW\u00c8x\u00f7\u0015\u00f6\u00ba{\u00d9\u00cd\u001ak*\u00e1\u000e\u0010\u00eb@7U\u0000D\u00b3\u001f\u0015\u00ba%\u00a2\u00cb\u001b\u00f4\u0000\u0010^\u00cf\u00ea}\u00b2\u009f\u0084\u00d8N\u00a5AH\u00ab\u00ef7.\u0018\b d\u00fc\u001d.\u00eb\u00d4ZZ'\u00adwn=\u00e5e\u0081a\u0083\u001a\n@h \u009b\u00c7\u000e\u009b\u001c=\u00cbb\"\u00ae\u00ae\u00a1\u00fb\u0092\u00bdN\u0012\u00e6\u00c9\u00d3P,\u00c7\u009a\u00ef\u00a0_t\u00d5-\u008e9\u0010V\u0086o3\u009e\u008e4\u000b)$\u00d8M\u00de\u00f5\u00bcK";
                        var17_7 = "\u00d5f\u0015~\u00de\u00b5\u00a3Z\u00f9\n\u0013A\u00fe\u00ab\u00fej(\u00f3\u00fe=m`\u0015cIeD\u00c0F\u0005\u008f\u00d8\u00ae$).%m\u00f0\u00cf,_\u00ed\u009c\u000e\u00f8\u0005\u00b1\u0090\u00f1^/\u00e5\u008a>\u00c4\u00bb\u0010kJ\u0011AG\u0099\u009d\u00df\u00bd\u0010\u00c9|\u00ce\u00e8\u00d3\u00df \u0000$\u00d9\b\u00c8GB\u0095DQ\u00a6/\u0019\u000b3'\u008c\u00a6\t\u0098\u00a4\u0094\u00ed\u0091\u00aa\u0013\u0082\u00bd\u00c9\u00e8\u000e\t\u0010\u00b7\u00c7\u009f\u0080\u008c\u00ca\u0004\u00f1H\u0016\u00d5\u001c\u008b\u00ee|\u00a2 \u00ad\u001e\u00a1\u00bbm\u009a\u00ea\u00aa\u0003\u00ab\u00af\f\u00ac\u00c9\u0006\u00a8\u00a8F\u0087%\u00ceI\b\u008f\u0088\u00a9\u0016\u00a2*(\u00fb\u00c5\u0010\u00ccq[\u00fcj\u00be\u0010\u00b2\u0000]\"k\u00df\u001c4,\u0010\u00a0\u00e03S\u0016\u00c4jT\u00e4\u00ca\u00e7[m\u00ad\u00d0\u00d5\u0010T\u00fb\u00b9\u00cf\u0014\u0015\u0081\u00af<\u00ea\u00cb\u00f0#\u00a7P\u009a\u00101\u00e6\"\u000fz\u008fP\u00b3\u00b8.]\u0098\u0017$\u00db|\u0018\u00adY\u0003y\u00e5\u00aa^\u0090\u00feW\u00c8x\u00f7\u0015\u00f6\u00ba{\u00d9\u00cd\u001ak*\u00e1\u000e\u0010\u00eb@7U\u0000D\u00b3\u001f\u0015\u00ba%\u00a2\u00cb\u001b\u00f4\u0000\u0010^\u00cf\u00ea}\u00b2\u009f\u0084\u00d8N\u00a5AH\u00ab\u00ef7.\u0018\b d\u00fc\u001d.\u00eb\u00d4ZZ'\u00adwn=\u00e5e\u0081a\u0083\u001a\n@h \u009b\u00c7\u000e\u009b\u001c=\u00cbb\"\u00ae\u00ae\u00a1\u00fb\u0092\u00bdN\u0012\u00e6\u00c9\u00d3P,\u00c7\u009a\u00ef\u00a0_t\u00d5-\u008e9\u0010V\u0086o3\u009e\u008e4\u000b)$\u00d8M\u00de\u00f5\u00bcK".length();
                        var14_8 = 16;
                        var13_9 = -1;
lbl25:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_9;
                            v4 = var15_6.substring(v3, v3 + var14_8);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl30:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = 3O.a(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "1\u0013\u00ce(\u00b0aSP\u009d\u00a8\u00d4\u0081{\u00dc\u00b21\u0010\u00c0>\u00daw\u0013\u00dc\u00f4\u00a1\u0082\u0081tZ\u0003\u00ac{\u007f";
                            var17_7 = "1\u0013\u00ce(\u00b0aSP\u009d\u00a8\u00d4\u0081{\u00dc\u00b21\u0010\u00c0>\u00daw\u0013\u00dc\u00f4\u00a1\u0082\u0081tZ\u0003\u00ac{\u007f".length();
                            var14_8 = 16;
                            var13_9 = -1;
lbl39:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_9;
                                v4 = var15_6.substring(v6, v6 + var14_8);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl44:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = 3O.a(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_10 = var11_2.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl56:
                        // 1 sources

                        ** continue;
                    }
                }
                3O.b = var18_4;
                3O.c = new String[18];
                3O.g = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    v9 = v9;
                    v9[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[2];
                var3_14 = 0;
                var4_15 = "\u00a5\u00d0JS{d\u0081\u00c5\u00ce\u000b\u00e4\u00cb\u00df\u0082\u0083\u00b1";
                var5_16 = "\u00a5\u00d0JS{d\u0081\u00c5\u00ce\u000b\u00e4\u00cb\u00df\u0082\u0083\u00b1".length();
                var2_17 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl78:
                // 1 sources

                while (true) {
                    var6_13[v10] = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[2] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
                    if (var2_17 < var5_16) ** continue;
                    break block16;
                    break;
                }
            }
            var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
            v10 = var3_14++;
            var8_19 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[2] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            ** while (true)
        }
        3O.e = var6_13;
        3O.f = new Integer[2];
        3O.c("\u00cf", (BiConsumer<Integer, String>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, 7(long int java.lang.String ), (Ljava/lang/Integer;Ljava/lang/String;)V)((long)var22_1), (long)9170668651662934326L, (long)var20);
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1574)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13312))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1575));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7783)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7784)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7785), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7786));
            3O.c[n2] = 3O.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 3O.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7787)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7788)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7789)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13313))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1576));
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7790)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7791)), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7792), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1577))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1578))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1579))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3O.class, 1580));
            3O.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 3O.b(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7793)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7794)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7795)) + methodType.toString(), exception);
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
            case 0 -> 42;
            case 1 -> 27;
            case 2 -> 5;
            case 3 -> 4;
            case 4 -> 60;
            case 5 -> 3;
            case 6 -> 24;
            case 7 -> 19;
            case 8 -> 15;
            case 9 -> 17;
            case 10 -> 26;
            case 11 -> 14;
            case 12 -> 23;
            case 13 -> 25;
            case 14 -> 22;
            case 15 -> 29;
            case 16 -> 58;
            case 17 -> 12;
            case 18 -> 13;
            case 19 -> 55;
            case 20 -> 7;
            case 21 -> 2;
            case 22 -> 37;
            case 23 -> 61;
            case 24 -> 53;
            case 25 -> 0;
            case 26 -> 51;
            case 27 -> 21;
            case 28 -> 54;
            case 29 -> 10;
            case 30 -> 9;
            case 31 -> 8;
            case 32 -> 1;
            case 33 -> 34;
            case 34 -> 44;
            case 35 -> 36;
            case 36 -> 63;
            case 37 -> 56;
            case 38 -> 38;
            case 39 -> 30;
            case 40 -> 11;
            case 41 -> 32;
            case 42 -> 41;
            case 43 -> 6;
            case 44 -> 57;
            case 45 -> 50;
            case 46 -> 39;
            case 47 -> 52;
            case 48 -> 33;
            case 49 -> 28;
            case 50 -> 46;
            case 51 -> 43;
            case 52 -> 18;
            case 53 -> 59;
            case 54 -> 31;
            case 55 -> 45;
            case 56 -> 49;
            case 57 -> 20;
            case 58 -> 35;
            case 59 -> 62;
            case 60 -> 40;
            case 61 -> 16;
            case 62 -> 48;
            default -> 47;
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
        3O.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7796);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7797);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7798);
        objectArray[3] = Void.TYPE;
        3O.i[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7799);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7800);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7801);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7802);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7803);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7804);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7805);
        objectArray[10] = Integer.TYPE;
        3O.i[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7806);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7807);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7808);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7809);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7810);
        objectArray[15] = Boolean.TYPE;
        3O.i[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7811);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7812);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7813);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7814);
        objectArray[19] = Long.TYPE;
        3O.i[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7815);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7816);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7817);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7818);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7819);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7820);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7821);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7822);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7823);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7824);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7825);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7826);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7827);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7828);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7829);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7830);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7831);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7832);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7833);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7834);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7835);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7836);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7837);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7838);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7839);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7840);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7841);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7842);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7843);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7844);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7845);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7846);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7847);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7848);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7849);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7850);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7851);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7852);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7853);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7854);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7855);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7856);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7857);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7858);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7859);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7860);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7861);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7862);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7863);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7864);
        Object[] objectArray2 = objectArray;
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7865);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 3O.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                3O.h[n] = clazz = Class.forName(i[n]);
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
        Field field = 3O.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 3O.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 3O.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = 3O.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 3O.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 3O.a(clazz3, string2, clazz2)) != null) {
                    3O.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 3O.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        3O.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7866))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 3O.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13314), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7867)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 3O.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 3O.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 3O.a(l, l2);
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
                clazz3 = 3O.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 3O.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 3O.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        3O.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7868))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 3O.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13315), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 3O.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        3O.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7869))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 3O.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3O.class, 13316), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7870)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7871));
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
            if (c == '\u00d4' || c == '\u00c7' || c == 'R' || c == '\u00cf') {
                field = 3O.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c7' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'R' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 3O.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f2' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'q' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7872)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7873)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7874)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 3O.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7875)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7876)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3O.class, 7877)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(3O.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(3O.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(3O.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

