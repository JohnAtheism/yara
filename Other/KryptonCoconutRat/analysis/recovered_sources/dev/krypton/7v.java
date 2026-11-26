/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.krypton.2H;
import dev.krypton.2Q;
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
public class 7v {
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String ZDPagwReWG = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 7v() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static JsonObject 0(Object[] objectArray) {
        String string;
        int n;
        long l;
        long l2;
        long l3;
        JsonArray jsonArray;
        String string2;
        String string3;
        String string4;
        long l4;
        block36: {
            l4 = (Long)objectArray[0];
            string4 = (String)objectArray[2];
            string3 = (String)objectArray[4];
            string2 = (String)objectArray[3];
            jsonArray = (JsonArray)objectArray[1];
            long l5 = l4 = a ^ l4;
            l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44864))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44865));
            l2 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44866))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44867));
            l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44868))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44869));
            n = 2H.1();
            try {
                try {
                    try {
                        if (jsonArray == null) return null;
                        string = string2;
                        if (l4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44870)) || n == 0) break block36;
                    }
                    catch (2Q q) {
                        throw 7v.a(q);
                    }
                    if (7v.b("G", string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44871)), (long)l4) != false) return null;
                }
                catch (2Q q) {
                    throw 7v.a(q);
                }
                string = string4;
            }
            catch (2Q q) {
                throw 7v.a(q);
            }
        }
        try {
            if (7v.b("G", string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44872)), (long)l4) != false) {
                return null;
            }
        }
        catch (2Q q) {
            throw 7v.a(q);
        }
        CallSite callSite = null;
        int n2 = -1;
        CallSite callSite2 = 7v.b("G", (Object)jsonArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44873)), (long)l4);
        block30: while (true) {
            Object object = 7v.b("G", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44874)), (long)l4);
            while (object != false) {
                block49: {
                    CallSite callSite3;
                    CallSite callSite4;
                    block48: {
                        reference var21_18;
                        CallSite callSite5;
                        block46: {
                            block47: {
                                Object object2;
                                block44: {
                                    block45: {
                                        CallSite callSite6;
                                        CallSite callSite7;
                                        block41: {
                                            String string5;
                                            Long l6;
                                            Object[] objectArray2;
                                            CallSite callSite8;
                                            block42: {
                                                int n3;
                                                Object[] objectArray3;
                                                CallSite callSite9;
                                                block40: {
                                                    block39: {
                                                        JsonElement jsonElement;
                                                        block37: {
                                                            JsonElement jsonElement2 = (JsonElement)7v.b("G", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44875)), (long)l4);
                                                            try {
                                                                try {
                                                                    jsonElement = jsonElement2;
                                                                    if (n == 0) break block37;
                                                                    if (7v.b("G", (Object)jsonElement, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44876)), (long)l4) == false) {
                                                                        continue block30;
                                                                    }
                                                                }
                                                                catch (2Q q) {
                                                                    throw 7v.a(q);
                                                                }
                                                            }
                                                            catch (2Q q) {
                                                                throw 7v.a(q);
                                                            }
                                                            jsonElement = jsonElement2;
                                                        }
                                                        callSite5 = 7v.b("G", (Object)jsonElement, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44877)), (long)l4);
                                                        Object[] objectArray4 = new Object[3];
                                                        objectArray4[2] = 7v.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7v.class, 5315)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44878)) ^ l4));
                                                        objectArray4[1] = l2;
                                                        objectArray4[0] = callSite5;
                                                        callSite8 = 7v.b("\u00dd", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44879)), (long)l4);
                                                        Object[] objectArray5 = new Object[3];
                                                        objectArray5[2] = 7v.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7v.class, 5316)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44880)) ^ l4));
                                                        objectArray5[1] = l2;
                                                        objectArray5[0] = callSite5;
                                                        callSite9 = 7v.b("\u00dd", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44881)), (long)l4);
                                                        try {
                                                            Object[] objectArray6 = new Object[3];
                                                            objectArray6[2] = 7v.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7v.class, 5317)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44882)) ^ l4));
                                                            objectArray6[1] = l2;
                                                            objectArray6[0] = callSite5;
                                                            callSite7 = 7v.b("\u00dd", (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44883)), (long)l4);
                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44884)) <= l4 || n == 0) break block39;
                                                            object = 7v.b("G", (Object)callSite7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44885)), (long)l4);
                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44886)) < l4) continue;
                                                            if (object != false) continue block30;
                                                        }
                                                        catch (2Q q) {
                                                            throw 7v.a(q);
                                                        }
                                                        Object[] objectArray7 = new Object[2];
                                                        objectArray7[1] = string4;
                                                        objectArray7[0] = l3;
                                                        Object[] objectArray8 = new Object[2];
                                                        objectArray8[1] = l;
                                                        objectArray8[0] = 7v.b("\u00dd", (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44887)), (long)l4);
                                                        callSite7 = 7v.b("\u00dd", (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44888)), (long)l4);
                                                    }
                                                    try {
                                                        if (n == 0) break block40;
                                                        Object[] objectArray9 = new Object[2];
                                                        objectArray9[1] = callSite8;
                                                        objectArray9[0] = l3;
                                                        Object[] objectArray10 = new Object[2];
                                                        objectArray10[1] = l;
                                                        objectArray10[0] = 7v.b("\u00dd", (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44889)), (long)l4);
                                                        object = 7v.b("G", (Object)callSite7, (Object)7v.b("\u00dd", (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44890)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44891)), (long)l4);
                                                        if (l4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44892))) continue;
                                                        if (object == false) continue block30;
                                                    }
                                                    catch (2Q q) {
                                                        throw 7v.a(q);
                                                    }
                                                    Object[] objectArray11 = new Object[2];
                                                    objectArray11[1] = string2;
                                                    objectArray11[0] = l3;
                                                    Object[] objectArray12 = new Object[2];
                                                    objectArray12[1] = l;
                                                    objectArray12[0] = 7v.b("\u00dd", (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44893)), (long)l4);
                                                    callSite7 = 7v.b("\u00dd", (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44894)), (long)l4);
                                                }
                                                try {
                                                    try {
                                                        callSite6 = callSite9;
                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44895)) <= l4 || n == 0) break block41;
                                                        Object[] objectArray13 = new Object[2];
                                                        objectArray13[1] = callSite6;
                                                        Object[] objectArray3 = objectArray13;
                                                        objectArray3 = objectArray13;
                                                        l6 = l3;
                                                        n3 = 0;
                                                        if (l4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44896))) break block42;
                                                        objectArray3[n3] = l6;
                                                        Object[] objectArray14 = new Object[2];
                                                        objectArray14[1] = l;
                                                        objectArray14[0] = 7v.b("\u00dd", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44897)), (long)l4);
                                                        if (7v.b("G", (Object)callSite7, (Object)7v.b("\u00dd", (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44898)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44899)), (long)l4) == false) {
                                                            continue block30;
                                                        }
                                                    }
                                                    catch (2Q q) {
                                                        throw 7v.a(q);
                                                    }
                                                }
                                                catch (2Q q) {
                                                    throw 7v.a(q);
                                                }
                                                string5 = string4;
                                                Object[] objectArray3 = new Object[2];
                                                objectArray3 = objectArray3;
                                                objectArray3 = objectArray15;
                                                l6 = l;
                                                n3 = 1;
                                            }
                                            objectArray3[n3] = l6;
                                            objectArray2[0] = string5;
                                            callSite7 = 7v.b("\u00dd", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44900)), (long)l4);
                                            Object[] objectArray16 = new Object[2];
                                            objectArray16[1] = l;
                                            objectArray16[0] = callSite8;
                                            callSite6 = 7v.b("\u00dd", (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44901)), (long)l4);
                                        }
                                        try {
                                            object2 = 7v.b("G", (Object)callSite7, (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44902)), (long)l4);
                                            if (n == 0) break block44;
                                            if (object2 == false) break block45;
                                        }
                                        catch (2Q q) {
                                            throw 7v.a(q);
                                        }
                                        object2 = 2;
                                        break block44;
                                    }
                                    object2 = false;
                                }
                                var21_18 = object2;
                                try {
                                    try {
                                        try {
                                            callSite4 = 7v.b("G", string3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44903)), (long)l4);
                                            if (n == 0) break block46;
                                            if (callSite4 != false) break block47;
                                        }
                                        catch (2Q q) {
                                            throw 7v.a(q);
                                        }
                                        Object[] objectArray17 = new Object[2];
                                        objectArray17[1] = l;
                                        objectArray17[0] = string3;
                                        Object[] objectArray18 = new Object[3];
                                        objectArray18[2] = 7v.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7v.class, 5318)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44905)) ^ l4));
                                        objectArray18[1] = l2;
                                        objectArray18[0] = callSite5;
                                        Object[] objectArray19 = new Object[2];
                                        objectArray19[1] = l;
                                        objectArray19[0] = 7v.b("\u00dd", (Object)objectArray18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44906)), (long)l4);
                                        callSite4 = 7v.b("G", (Object)7v.b("\u00dd", (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44904)), (long)l4), (Object)7v.b("\u00dd", (Object)objectArray19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44907)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44908)), (long)l4);
                                        if (l4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44909)) || n == 0) break block46;
                                    }
                                    catch (2Q q) {
                                        throw 7v.a(q);
                                    }
                                    if (callSite4 == false) break block47;
                                }
                                catch (2Q q) {
                                    throw 7v.a(q);
                                }
                                var21_18 += 10;
                            }
                            callSite4 = var21_18;
                        }
                        try {
                            int n4 = n;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44910)) > l4) {
                                if (n4 == 0) break block48;
                                n4 = callSite3;
                            }
                            if (callSite4 <= n4) break block49;
                        }
                        catch (2Q q) {
                            throw 7v.a(q);
                        }
                        callSite = callSite5;
                        callSite4 = var21_18;
                    }
                    callSite3 = callSite4;
                }
                object = n;
                if (l4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44911))) continue;
                if (object == false) return callSite;
                continue block30;
            }
            break;
        }
        return callSite;
    }

    public static String 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 7v.b("G", (Object)7v.b("G", (Object)7v.b("G", (String)objectArray[1], (Object)7v.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7v.class, 5319)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44912)) ^ l)), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27481)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44913)), (long)l), (Object)7v.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7v.class, 5320)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44914)) ^ l)), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27482)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44915)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44916)), (long)l);
    }

    private static String 2(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = a ^ l;
        return 7v.b("G", (Object)7v.b("G", (Object)7v.b("\u00dd", (Object)7v.b("G", (Object)7v.b("G", (String)objectArray[0], (Object)7v.b("\u00fc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44917)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44918)), (long)l), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27483)), (Object)7v.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7v.class, 5321)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44919)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44920)), (long)l), (Object)7v.b("\u00fc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44921)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44922)), (long)l), (Object)7v.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7v.class, 5322)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44923)) ^ l)), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27484)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44924)), (long)l), (Object)7v.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7v.class, 5323)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44925)) ^ l)), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27485)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44926)), (long)l);
    }

    private static String 7(Object[] objectArray) {
        Object object;
        block12: {
            block9: {
                Object object2;
                long l;
                block10: {
                    JsonObject jsonObject;
                    String string;
                    block11: {
                        Object object3;
                        String string2;
                        JsonObject jsonObject2;
                        block8: {
                            jsonObject2 = (JsonObject)objectArray[0];
                            l = (Long)objectArray[1];
                            string2 = (String)objectArray[2];
                            l = a ^ l;
                            int n = 2H.5();
                            try {
                                try {
                                    try {
                                        object3 = jsonObject2;
                                        if (n != 0) break block8;
                                        if (7v.b("G", (Object)object3, (Object)string2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44927)), (long)l) == false) break block9;
                                    }
                                    catch (2Q q) {
                                        throw 7v.a(q);
                                    }
                                    object2 = jsonObject2;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44928)) <= l) break block10;
                                    string = string2;
                                    if (n != 0) break block11;
                                }
                                catch (2Q q) {
                                    throw 7v.a(q);
                                }
                                object3 = 7v.b("G", (Object)object2, (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44929)), (long)l);
                            }
                            catch (2Q q) {
                                throw 7v.a(q);
                            }
                        }
                        try {
                            if (7v.b("G", (Object)object3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44930)), (long)l) == false) break block9;
                            jsonObject = jsonObject2;
                            string = string2;
                        }
                        catch (2Q q) {
                            throw 7v.a(q);
                        }
                    }
                    object2 = 7v.b("G", (Object)jsonObject, (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44931)), (long)l);
                }
                object = 7v.b("G", (Object)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44932)), (long)l);
                break block12;
            }
            object =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27486);
        }
        return object;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                a.b804821ee8d998c32.a.init(7v.class, 218);
                7v.a = dev.krypton.d.a(-3633514409630380084L, 4114683860588318457L, MethodHandles.lookup().lookupClass()).a(273007610873213L);
                7v.e = new Object[36];
                7v.f = new String[36];
                7v.a();
                7v.d = new HashMap<K, V>(13);
                var0 = 7v.a ^ 101617532339792L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[9];
                var7_4 = 0;
                var6_5 = "\u00ff\u00bb`\u009b\u0085\u00a8\u008a\u00aa.\u00ef\u0002\u00dc\u00c2 \u00cb\u00f9\u00fdC\u00ec\u007f\u00b7W\u0014,\u0010\u009a,<\u0083\u000f\u008c\u00c6\u00df\u00b1\u00d5\u0080\u00a41\u0088'OP\u00e14\u00b8\u00ea\u0018\u00c0.\u00a8%\u00a5\u00a3=\u009a\u00df^\u00f17\u00fc@!\u0084;\u0092\u00baWn\u00bb:\u00cfX\u0092\u0001\"\u00e5\u001a\u00fdF`\u0088\u0007\u009f*`\n\u00e26wM\u00db|\u009et\u00efL\rX\u00c2\u00e4'\u00f2\u00f0\\\u00c3\u008f\u00a7\r\u00e3\u00c5\u00b0\u00d4f\u0094\u00fd\u00a7\u00a3\u00df[\u00ef\u00be\u00a6 \u00e5QvM\u00d6/V\u00f2a\u0099\u008a\u0085\u0083^\u009cA'\u00c9 ~\u00ae+\u00ae\u009f\u00a0TCrS@P\u0092X\u00f9\u00d7\u00168\u00ca31\u001f&\u00b8\u009d\u0014\u00e8\u0085\u00cf\u0095\u00f4\u0017fo\u009bD\u000f\u00edl\u00ba\u00c9c\u0090\u00e8\u00af7/\u00d3\u0005\u00cc&\u008e?\u00d2\u00eb\u00e6\u009c\u0094\u00d8\u008b\u00a2zw}\u00f0\u00ed,<\u00a2J\u00a4\u00a9Dm\u00a1\u00c3Ef\u00fe\u009d\u0003:\u00b8\u0081\u0086\u00e3X\u00b9`\u0086\u0006\u00da\u0018\u00a9\u00cck\u00d6(K?\u00be) ?\u00b5\bc\u00f7`\u00ebu\u00fa\u0012R\u0005\u0013\u001a\b)b\u0015\u0004N\u00cd\u00ce\u0088\u0000\u00e8=z\u00b1e\\eF\u0010\u00829V\u008b*\u00b2\u00c2\r\u0087\u00b3'\u00f6\u00d7v\u0014\u0088";
                var8_6 = "\u00ff\u00bb`\u009b\u0085\u00a8\u008a\u00aa.\u00ef\u0002\u00dc\u00c2 \u00cb\u00f9\u00fdC\u00ec\u007f\u00b7W\u0014,\u0010\u009a,<\u0083\u000f\u008c\u00c6\u00df\u00b1\u00d5\u0080\u00a41\u0088'OP\u00e14\u00b8\u00ea\u0018\u00c0.\u00a8%\u00a5\u00a3=\u009a\u00df^\u00f17\u00fc@!\u0084;\u0092\u00baWn\u00bb:\u00cfX\u0092\u0001\"\u00e5\u001a\u00fdF`\u0088\u0007\u009f*`\n\u00e26wM\u00db|\u009et\u00efL\rX\u00c2\u00e4'\u00f2\u00f0\\\u00c3\u008f\u00a7\r\u00e3\u00c5\u00b0\u00d4f\u0094\u00fd\u00a7\u00a3\u00df[\u00ef\u00be\u00a6 \u00e5QvM\u00d6/V\u00f2a\u0099\u008a\u0085\u0083^\u009cA'\u00c9 ~\u00ae+\u00ae\u009f\u00a0TCrS@P\u0092X\u00f9\u00d7\u00168\u00ca31\u001f&\u00b8\u009d\u0014\u00e8\u0085\u00cf\u0095\u00f4\u0017fo\u009bD\u000f\u00edl\u00ba\u00c9c\u0090\u00e8\u00af7/\u00d3\u0005\u00cc&\u008e?\u00d2\u00eb\u00e6\u009c\u0094\u00d8\u008b\u00a2zw}\u00f0\u00ed,<\u00a2J\u00a4\u00a9Dm\u00a1\u00c3Ef\u00fe\u009d\u0003:\u00b8\u0081\u0086\u00e3X\u00b9`\u0086\u0006\u00da\u0018\u00a9\u00cck\u00d6(K?\u00be) ?\u00b5\bc\u00f7`\u00ebu\u00fa\u0012R\u0005\u0013\u001a\b)b\u0015\u0004N\u00cd\u00ce\u0088\u0000\u00e8=z\u00b1e\\eF\u0010\u00829V\u008b*\u00b2\u00c2\r\u0087\u00b3'\u00f6\u00d7v\u0014\u0088".length();
                var5_7 = 24;
                var4_8 = -1;
lbl24:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = 7v.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0005\u00b1\u0089\u00c8P\u0017\u00a29\u00878\u0010/\u00f5\u0084\u00c9\u00e0dI\u00e6>\u009a\u00b0\u0089\u00afn\u00bc\u001c\u00bd\u009a\u0099\u00a3\u0003\u0018m\u00ae\u0011\u00c0:\b\u00c3\u008c\u008d\u00cd%\u00f0\u00e5M\u00fa5\u00e7\u0006^r\u00f4\u009f6\u008b";
                    var8_6 = "\u0005\u00b1\u0089\u00c8P\u0017\u00a29\u00878\u0010/\u00f5\u0084\u00c9\u00e0dI\u00e6>\u009a\u00b0\u0089\u00afn\u00bc\u001c\u00bd\u009a\u0099\u00a3\u0003\u0018m\u00ae\u0011\u00c0:\b\u00c3\u008c\u008d\u00cd%\u00f0\u00e5M\u00fa5\u00e7\u0006^r\u00f4\u009f6\u008b".length();
                    var5_7 = 32;
                    var4_8 = -1;
lbl38:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl43:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = 7v.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        7v.b = var9_3;
        7v.c = new String[9];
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7v.class, 5324)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44933))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7v.class, 5325));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27487)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27488)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27489), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27490));
            7v.c[n2] = 7v.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 7v.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27491)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27492)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27493)) + methodType.toString(), exception);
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
            case 0 -> 24;
            case 1 -> 2;
            case 2 -> 17;
            case 3 -> 9;
            case 4 -> 15;
            case 5 -> 0;
            case 6 -> 37;
            case 7 -> 23;
            case 8 -> 14;
            case 9 -> 45;
            case 10 -> 21;
            case 11 -> 56;
            case 12 -> 44;
            case 13 -> 57;
            case 14 -> 36;
            case 15 -> 62;
            case 16 -> 46;
            case 17 -> 29;
            case 18 -> 58;
            case 19 -> 39;
            case 20 -> 13;
            case 21 -> 30;
            case 22 -> 49;
            case 23 -> 59;
            case 24 -> 63;
            case 25 -> 5;
            case 26 -> 25;
            case 27 -> 7;
            case 28 -> 1;
            case 29 -> 54;
            case 30 -> 47;
            case 31 -> 40;
            case 32 -> 51;
            case 33 -> 61;
            case 34 -> 28;
            case 35 -> 4;
            case 36 -> 53;
            case 37 -> 60;
            case 38 -> 22;
            case 39 -> 16;
            case 40 -> 3;
            case 41 -> 41;
            case 42 -> 19;
            case 43 -> 26;
            case 44 -> 18;
            case 45 -> 48;
            case 46 -> 33;
            case 47 -> 34;
            case 48 -> 10;
            case 49 -> 12;
            case 50 -> 52;
            case 51 -> 42;
            case 52 -> 38;
            case 53 -> 35;
            case 54 -> 55;
            case 55 -> 6;
            case 56 -> 11;
            case 57 -> 31;
            case 58 -> 32;
            case 59 -> 43;
            case 60 -> 27;
            case 61 -> 20;
            case 62 -> 50;
            default -> 8;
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
        7v.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27494);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27495);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27496);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27497);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27498);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27499);
        objectArray[6] = Boolean.TYPE;
        7v.f[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27500);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27501);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27502);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27503);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27504);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27505);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27506);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27507);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27508);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27509);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27510);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27511);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27512);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27513);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27514);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27515);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27516);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27517);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27518);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27519);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27520);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27521);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27522);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27523);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27524);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27525);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27526);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27527);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27528);
        Object[] objectArray2 = objectArray;
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27529);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 7v.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                7v.e[n] = clazz = Class.forName(f[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static native Field a(Class var0, String var1, Class var2);

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = 7v.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 7v.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 7v.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 7v.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 7v.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 7v.a(clazz3, string2, clazz2)) != null) {
                    7v.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 7v.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        7v.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27530))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 7v.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44934), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27531)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 7v.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 7v.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 7v.a(l, l2);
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
                clazz3 = 7v.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 7v.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 7v.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        7v.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27532))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 7v.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44935), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 7v.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        7v.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27533))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 7v.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7v.class, 44936), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27534)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27535));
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
            if (c == 'Z' || c == 'y' || c == '\u00fc' || c == '\u00f4') {
                field = 7v.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Z' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 7v.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'G' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00dd' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27536)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27537)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27538)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 7v.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27539)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27540)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7v.class, 27541)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(7v.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(7v.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

