/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.2Q;
import dev.krypton.39;
import dev.krypton.6Z;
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
import net.minecraft.class_2680;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 7M {
    private static final long a = dev.krypton.d.a(-7139935623163247301L, 2200542103755021467L, MethodHandles.lookup().lookupClass()).a(42614128646878L);
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String TFNItVcoEx = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 7M() {
    }

    public static boolean 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (boolean)7M.b("\u00ba", (Object)7M.b("\u00ba", (Object)((class_2680)objectArray[1]), (Object)7M.b("\u00eb", (Object)7M.b("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43428)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43429)), (long)l), (Object)7M.b("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43430)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43431)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43432)), (long)l);
    }

    public static boolean 8(Object[] objectArray) {
        Object object;
        block24: {
            block21: {
                int n;
                int n2;
                int n3;
                6Z z;
                String[] stringArray;
                long l;
                long l2;
                long l3;
                block23: {
                    int n4;
                    6Z z2;
                    int n5;
                    int n6;
                    block22: {
                        int n7;
                        int n8;
                        int n9;
                        block20: {
                            block18: {
                                block19: {
                                    n6 = (Integer)objectArray[1];
                                    n5 = (Integer)objectArray[4];
                                    l3 = (Long)objectArray[2];
                                    z2 = (6Z)objectArray[0];
                                    n4 = (Integer)objectArray[3];
                                    long l4 = l3 = a ^ l3;
                                    l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43433))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43434));
                                    l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43435))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43436));
                                    stringArray = 39.3();
                                    try {
                                        try {
                                            z = z2;
                                            if (stringArray == null) break block18;
                                            Object[] objectArray2 = new Object[4];
                                            objectArray2[3] = n5;
                                            objectArray2[2] = l2;
                                            objectArray2[1] = n4;
                                            objectArray2[0] = n6;
                                            Object[] objectArray3 = new Object[2];
                                            objectArray3[1] = 7M.b("\u00ba", (Object)z, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43437)), (long)l3);
                                            objectArray3[0] = l;
                                            if (7M.b("M", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43438)), (long)l3) != false) break block19;
                                        }
                                        catch (2Q q) {
                                            throw 7M.a(q);
                                        }
                                        return false;
                                    }
                                    catch (2Q q) {
                                        throw 7M.a(q);
                                    }
                                }
                                z = z2;
                            }
                            try {
                                try {
                                    try {
                                        n9 = n6 - 1;
                                        n8 = n4;
                                        n7 = n5;
                                        if (l3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43439)) || stringArray == null) break block20;
                                        Object[] objectArray4 = new Object[4];
                                        objectArray4[3] = n7;
                                        objectArray4[2] = l2;
                                        objectArray4[1] = n8;
                                        objectArray4[0] = n9;
                                        Object[] objectArray5 = new Object[2];
                                        objectArray5[1] = 7M.b("\u00ba", (Object)z, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43440)), (long)l3);
                                        objectArray5[0] = l;
                                        if (7M.b("M", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43441)), (long)l3) != false) break block21;
                                    }
                                    catch (2Q q) {
                                        throw 7M.a(q);
                                    }
                                    z = z2;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43442)) < l3 || stringArray == null) break block22;
                                }
                                catch (2Q q) {
                                    throw 7M.a(q);
                                }
                                n9 = n6 + 1;
                                n8 = n4;
                                n7 = n5;
                            }
                            catch (2Q q) {
                                throw 7M.a(q);
                            }
                        }
                        try {
                            Object[] objectArray6 = new Object[4];
                            objectArray6[3] = n7;
                            objectArray6[2] = l2;
                            objectArray6[1] = n8;
                            objectArray6[0] = n9;
                            Object[] objectArray7 = new Object[2];
                            objectArray7[1] = 7M.b("\u00ba", (Object)z, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43443)), (long)l3);
                            objectArray7[0] = l;
                            if (7M.b("M", (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43444)), (long)l3) != false) break block21;
                            z = z2;
                        }
                        catch (2Q q) {
                            throw 7M.a(q);
                        }
                    }
                    try {
                        try {
                            n3 = n6;
                            n2 = n4;
                            n = n5;
                            if (l3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43445))) break block23;
                            n = n - 1;
                            if (stringArray == null) break block23;
                            Object[] objectArray8 = new Object[4];
                            objectArray8[3] = n;
                            objectArray8[2] = l2;
                            objectArray8[1] = n2;
                            objectArray8[0] = n3;
                            Object[] objectArray9 = new Object[2];
                            objectArray9[1] = 7M.b("\u00ba", (Object)z, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43446)), (long)l3);
                            objectArray9[0] = l;
                            if (7M.b("M", (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43447)), (long)l3) != false) break block21;
                        }
                        catch (2Q q) {
                            throw 7M.a(q);
                        }
                        z = z2;
                        n3 = n6;
                        n2 = n4;
                        n = n5 + 1;
                    }
                    catch (2Q q) {
                        throw 7M.a(q);
                    }
                }
                try {
                    Object[] objectArray10 = new Object[4];
                    objectArray10[3] = n;
                    objectArray10[2] = l2;
                    objectArray10[1] = n2;
                    objectArray10[0] = n3;
                    Object[] objectArray11 = new Object[2];
                    objectArray11[1] = 7M.b("\u00ba", (Object)z, (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43448)), (long)l3);
                    objectArray11[0] = l;
                    object = 7M.b("M", (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43449)), (long)l3);
                    if (stringArray == null) break block24;
                    if (object) break block21;
                }
                catch (2Q q) {
                    throw 7M.a(q);
                }
                object = 1;
                break block24;
            }
            object = false;
        }
        return object;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static boolean 7(Object[] var0) {
        block63: {
            block56: {
                block62: {
                    block61: {
                        block60: {
                            block59: {
                                block58: {
                                    block57: {
                                        block55: {
                                            block54: {
                                                block52: {
                                                    block53: {
                                                        block49: {
                                                            block50: {
                                                                block51: {
                                                                    var1_1 = (Integer)var0[3];
                                                                    var4_2 = (Integer)var0[4];
                                                                    var2_3 = (Integer)var0[1];
                                                                    var5_4 = (Long)var0[2];
                                                                    var3_5 = (6Z)var0[0];
                                                                    v0 = var5_4 = 7M.a ^ var5_4;
                                                                    var7_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43450))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43451));
                                                                    var9_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43452))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43453));
                                                                    var11_8 = 39.3();
                                                                    try {
                                                                        try {
                                                                            v1 = var3_5;
                                                                            v2 = var2_3;
                                                                            if (var11_8 == null) break block49;
                                                                            v3 = var1_1;
                                                                            if (var5_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43454))) break block50;
                                                                            v4 = new Object[4];
                                                                            v4[3] = var4_2;
                                                                            v4[2] = var7_6;
                                                                            v4[1] = v3;
                                                                            v4[0] = v2;
                                                                            v5 = new Object[2];
                                                                            v5[1] = 7M.b("\u00ba", (Object)v1, (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43455)), (long)var5_4);
                                                                            v5[0] = var9_7;
                                                                            if (7M.b("M", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43456)), (long)var5_4) != false) break block51;
                                                                        }
                                                                        catch (2Q v6) {
                                                                            throw 7M.a(v6);
                                                                        }
                                                                        return false;
                                                                    }
                                                                    catch (2Q v7) {
                                                                        throw 7M.a(v7);
                                                                    }
                                                                }
                                                                v1 = var3_5;
                                                                v8 = var2_3;
                                                                v3 = 1;
                                                            }
                                                            v2 = v8 + v3;
                                                        }
                                                        try {
                                                            try {
                                                                v9 = var11_8;
                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43457)) >= var5_4) {
                                                                    if (v9 == null) break block52;
                                                                    v10 = new Object[4];
                                                                    v10[3] = var4_2;
                                                                    v10[2] = var7_6;
                                                                    v10[1] = var1_1;
                                                                    v10[0] = v2;
                                                                    v11 = new Object[2];
                                                                    v11[1] = 7M.b("\u00ba", (Object)v1, (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43458)), (long)var5_4);
                                                                    v11[0] = var9_7;
                                                                    if (7M.b("M", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43459)), (long)var5_4) != false) break block53;
                                                                }
                                                                ** GOTO lbl87
                                                            }
                                                            catch (2Q v12) {
                                                                throw 7M.a(v12);
                                                            }
                                                            return false;
                                                        }
                                                        catch (2Q v13) {
                                                            throw 7M.a(v13);
                                                        }
                                                    }
                                                    try {
                                                        v1 = var3_5;
                                                        v2 = var2_3;
                                                        if (var5_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43460)) || var11_8 == null) break block54;
                                                        v2 = v2 + 2;
                                                    }
                                                    catch (2Q v14) {
                                                        throw 7M.a(v14);
                                                    }
                                                }
                                                try {
                                                    v15 = var1_1;
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43461)) < var5_4) ** GOTO lbl103
                                                    v16 = new Object[4];
                                                    v16[3] = var4_2;
                                                    v16[2] = var7_6;
                                                    v9 = v16;
                                                    v16[1] = v15;
lbl87:
                                                    // 2 sources

                                                    v9[0] = v2;
                                                    v17 = new Object[2];
                                                    v17[1] = 7M.b("\u00ba", (Object)v1, (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43462)), (long)var5_4);
                                                    v17[0] = var9_7;
                                                    if (7M.b("M", (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43463)), (long)var5_4) == false) {
                                                        return false;
                                                    }
                                                }
                                                catch (2Q v18) {
                                                    throw 7M.a(v18);
                                                }
                                                try {
                                                    v1 = var3_5;
                                                    v2 = var2_3;
                                                    v15 = 1;
lbl103:
                                                    // 2 sources

                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43464)) <= var5_4 || var11_8 == null) break block55;
                                                    v2 = v2 - v15;
                                                }
                                                catch (2Q v19) {
                                                    throw 7M.a(v19);
                                                }
                                            }
                                            try {
                                                v15 = var1_1;
                                                if (var5_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43465))) break block55;
                                                v20 = new Object[4];
                                                v20[3] = var4_2;
                                                v20[2] = var7_6;
                                                v20[1] = v15;
                                                v20[0] = v2;
                                                v21 = new Object[2];
                                                v21[1] = 7M.b("\u00ba", (Object)v1, (Object)v20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43466)), (long)var5_4);
                                                v21[0] = var9_7;
                                                if (7M.b("M", (Object)v21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43467)), (long)var5_4) != false) break block56;
                                                v1 = var3_5;
                                                v2 = var2_3 + 3;
                                                v15 = var1_1;
                                            }
                                            catch (2Q v22) {
                                                throw 7M.a(v22);
                                            }
                                        }
                                        try {
                                            try {
                                                try {
                                                    v23 = new Object[4];
                                                    v23[3] = var4_2;
                                                    v23[2] = var7_6;
                                                    v23[1] = v15;
                                                    v23[0] = v2;
                                                    v24 = 7M.b("\u00ba", (Object)v1, (Object)v23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43468)), (long)var5_4);
                                                    if (var5_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43469)) || var11_8 == null) break block57;
                                                    v25 = new Object[2];
                                                    v25[1] = v24;
                                                    v25[0] = var9_7;
                                                    if (7M.b("M", (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43470)), (long)var5_4) != false) break block56;
                                                }
                                                catch (2Q v26) {
                                                    throw 7M.a(v26);
                                                }
                                                v27 = var3_5;
                                                v28 = var2_3;
                                                v29 = var1_1;
                                                v30 = var4_2;
                                                if (var5_4 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43471)) && var11_8 != null) {
                                                }
                                                break block58;
                                            }
                                            catch (2Q v31) {
                                                throw 7M.a(v31);
                                            }
                                            v32 = new Object[4];
                                            v32[3] = v30 - 1;
                                            v32[2] = var7_6;
                                            v32[1] = v29;
                                            v32[0] = v28;
                                            v24 = 7M.b("\u00ba", (Object)v27, (Object)v32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43472)), (long)var5_4);
                                        }
                                        catch (2Q v33) {
                                            throw 7M.a(v33);
                                        }
                                    }
                                    try {
                                        v34 = new Object[2];
                                        v34[1] = v24;
                                        v34[0] = var9_7;
                                        if (7M.b("M", (Object)v34, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43473)), (long)var5_4) != false) break block56;
                                        v27 = var3_5;
                                        v28 = var2_3;
                                        v29 = var1_1;
                                        v30 = var4_2 + 1;
                                    }
                                    catch (2Q v35) {
                                        throw 7M.a(v35);
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            if (var11_8 == null) break block59;
                                            v36 = new Object[4];
                                            v36[3] = v30;
                                            v36[2] = var7_6;
                                            v36[1] = v29;
                                            v36[0] = v28;
                                            v37 = new Object[2];
                                            v37[1] = 7M.b("\u00ba", (Object)v27, (Object)v36, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43474)), (long)var5_4);
                                            v37[0] = var9_7;
                                            if (7M.b("M", (Object)v37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43475)), (long)var5_4) != false) break block56;
                                        }
                                        catch (2Q v38) {
                                            throw 7M.a(v38);
                                        }
                                        v27 = var3_5;
                                        v28 = var2_3 + 1;
                                        v29 = var1_1;
                                        v39 = var4_2;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43476)) >= var5_4) {
                                            v40 = 1;
                                            if (var11_8 == null) break block60;
                                        }
                                        ** GOTO lbl255
                                    }
                                    catch (2Q v41) {
                                        throw 7M.a(v41);
                                    }
                                    v30 = v39 - v40;
                                }
                                catch (2Q v42) {
                                    throw 7M.a(v42);
                                }
                            }
                            try {
                                try {
                                    v43 = new Object[4];
                                    v43[3] = v30;
                                    v43[2] = var7_6;
                                    v43[1] = v29;
                                    v43[0] = v28;
                                    v44 = new Object[2];
                                    v44[1] = 7M.b("\u00ba", (Object)v27, (Object)v43, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43477)), (long)var5_4);
                                    v44[0] = var9_7;
                                    if (7M.b("M", (Object)v44, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43478)), (long)var5_4) != false) break block56;
                                    v27 = var3_5;
                                    v45 = var2_3;
                                    v46 = 1;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43479)) <= var5_4 || var11_8 == null) break block61;
                                }
                                catch (2Q v47) {
                                    throw 7M.a(v47);
                                }
                                v28 = v45 + v46;
                                v29 = var1_1;
                                v48 = var4_2;
                                v40 = 1;
                            }
                            catch (2Q v49) {
                                throw 7M.a(v49);
                            }
                        }
                        try {
                            v39 = v48 + v40;
lbl255:
                            // 2 sources

                            v50 = new Object[4];
                            v50[3] = v39;
                            v50[2] = var7_6;
                            v50[1] = v29;
                            v50[0] = v28;
                            v51 = new Object[2];
                            v51[1] = 7M.b("\u00ba", (Object)v27, (Object)v50, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43480)), (long)var5_4);
                            v51[0] = var9_7;
                            if (7M.b("M", (Object)v51, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43481)), (long)var5_4) != false) break block56;
                            v27 = var3_5;
                            v45 = var2_3 + 2;
                            v46 = var1_1;
                        }
                        catch (2Q v52) {
                            throw 7M.a(v52);
                        }
                    }
                    try {
                        try {
                            v53 = var11_8;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43482)) > var5_4) {
                                if (v53 == null) break block62;
                                v54 = new Object[4];
                                v54[3] = var4_2 - 1;
                                v54[2] = var7_6;
                                v54[1] = v46;
                                v54[0] = v45;
                                v55 = new Object[2];
                                v55[1] = 7M.b("\u00ba", (Object)v27, (Object)v54, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43483)), (long)var5_4);
                                v55[0] = var9_7;
                                if (7M.b("M", (Object)v55, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43484)), (long)var5_4) != false) break block56;
                            }
                            ** GOTO lbl310
                        }
                        catch (2Q v56) {
                            throw 7M.a(v56);
                        }
                        v27 = var3_5;
                        v45 = var2_3 + 2;
                        v46 = var1_1;
                    }
                    catch (2Q v57) {
                        throw 7M.a(v57);
                    }
                }
                try {
                    v58 = new Object[4];
                    v58[3] = var4_2 + 1;
                    v53 = v58;
                    v58[2] = var7_6;
lbl310:
                    // 2 sources

                    v53[1] = v46;
                    v53[0] = v45;
                    v59 = new Object[2];
                    v59[1] = 7M.b("\u00ba", (Object)v27, (Object)v53, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43485)), (long)var5_4);
                    v59[0] = var9_7;
                    v60 /* !! */  = 7M.b("M", (Object)v59, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43486)), (long)var5_4);
                    if (var11_8 == null) break block63;
                    if (v60 /* !! */ ) break block56;
                }
                catch (2Q v61) {
                    throw 7M.a(v61);
                }
                v60 /* !! */  = true;
                break block63;
            }
            v60 /* !! */  = false;
        }
        return v60 /* !! */ ;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static boolean 4(Object[] var0) {
        block59: {
            block52: {
                block58: {
                    block57: {
                        block56: {
                            block55: {
                                block54: {
                                    block53: {
                                        block51: {
                                            block49: {
                                                block50: {
                                                    block47: {
                                                        block48: {
                                                            block45: {
                                                                block46: {
                                                                    var4_1 = (Integer)var0[4];
                                                                    var2_2 = (Integer)var0[3];
                                                                    var3_3 = (Integer)var0[2];
                                                                    var1_4 = (6Z)var0[0];
                                                                    var5_5 = (Long)var0[1];
                                                                    v0 = var5_5 = 7M.a ^ var5_5;
                                                                    var7_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43487))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43488));
                                                                    var9_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43489))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43490));
                                                                    var11_8 = 39.3();
                                                                    try {
                                                                        try {
                                                                            v1 = var1_4;
                                                                            v2 = var3_3;
                                                                            v3 = var2_2;
                                                                            v4 = var4_1;
                                                                            if (var11_8 == null) break block45;
                                                                            v5 = new Object[4];
                                                                            v5[3] = v4;
                                                                            v5[2] = var7_6;
                                                                            v5[1] = v3;
                                                                            v5[0] = v2;
                                                                            v6 = new Object[2];
                                                                            v6[1] = 7M.b("\u00ba", (Object)v1, (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43491)), (long)var5_5);
                                                                            v6[0] = var9_7;
                                                                            if (7M.b("M", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43492)), (long)var5_5) != false) break block46;
                                                                        }
                                                                        catch (2Q v7) {
                                                                            throw 7M.a(v7);
                                                                        }
                                                                        return false;
                                                                    }
                                                                    catch (2Q v8) {
                                                                        throw 7M.a(v8);
                                                                    }
                                                                }
                                                                v1 = var1_4;
                                                                v2 = var3_3;
                                                                v3 = var2_2;
                                                                v4 = var4_1 + 1;
                                                            }
                                                            try {
                                                                try {
                                                                    v9 = new Object[4];
                                                                    v9[3] = v4;
                                                                    v9[2] = var7_6;
                                                                    v9[1] = v3;
                                                                    v9[0] = v2;
                                                                    v10 = 7M.b("\u00ba", (Object)v1, (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43493)), (long)var5_5);
                                                                    if (var5_5 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43494)) || var11_8 == null) break block47;
                                                                    v11 = new Object[2];
                                                                    v11[1] = v10;
                                                                    v11[0] = var9_7;
                                                                    if (7M.b("M", (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43495)), (long)var5_5) != false) break block48;
                                                                }
                                                                catch (2Q v12) {
                                                                    throw 7M.a(v12);
                                                                }
                                                                return false;
                                                            }
                                                            catch (2Q v13) {
                                                                throw 7M.a(v13);
                                                            }
                                                        }
                                                        try {
                                                            v14 = var1_4;
                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43496)) < var5_5 || var11_8 == null) break block49;
                                                            v15 = new Object[4];
                                                            v15[3] = var4_1 + 2;
                                                            v15[2] = var7_6;
                                                            v15[1] = var2_2;
                                                            v15[0] = var3_3;
                                                            v10 = 7M.b("\u00ba", (Object)v14, (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43497)), (long)var5_5);
                                                        }
                                                        catch (2Q v16) {
                                                            throw 7M.a(v16);
                                                        }
                                                    }
                                                    try {
                                                        v17 = new Object[2];
                                                        v17[1] = v10;
                                                        v17[0] = var9_7;
                                                        v18 /* !! */  = 7M.b("M", (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43498)), (long)var5_5);
                                                        if (var5_5 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43499))) {
                                                            if (v18 /* !! */  != false) break block50;
                                                            v18 /* !! */  = (CallSite)false;
                                                        }
                                                        return (boolean)v18 /* !! */ ;
                                                    }
                                                    catch (2Q v19) {
                                                        throw 7M.a(v19);
                                                    }
                                                }
                                                v14 = var1_4;
                                            }
                                            try {
                                                try {
                                                    try {
                                                        v20 = var3_3;
                                                        v21 = var2_2;
                                                        v22 = var4_1;
                                                        if (var5_5 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43500)) || var11_8 == null) break block51;
                                                        v23 = new Object[4];
                                                        v23[3] = v22 - 1;
                                                        v23[2] = var7_6;
                                                        v23[1] = v21;
                                                        v23[0] = v20;
                                                        v24 = new Object[2];
                                                        v24[1] = 7M.b("\u00ba", (Object)v14, (Object)v23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43501)), (long)var5_5);
                                                        v24[0] = var9_7;
                                                        if (7M.b("M", (Object)v24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43502)), (long)var5_5) != false) break block52;
                                                    }
                                                    catch (2Q v25) {
                                                        throw 7M.a(v25);
                                                    }
                                                    v14 = var1_4;
                                                    v20 = var3_3;
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43503)) <= var5_5 || var11_8 == null) break block53;
                                                }
                                                catch (2Q v26) {
                                                    throw 7M.a(v26);
                                                }
                                                v21 = var2_2;
                                                v22 = var4_1 + 3;
                                            }
                                            catch (2Q v27) {
                                                throw 7M.a(v27);
                                            }
                                        }
                                        try {
                                            try {
                                                v28 = new Object[4];
                                                v28[3] = v22;
                                                v28[2] = var7_6;
                                                v28[1] = v21;
                                                v28[0] = v20;
                                                v29 = new Object[2];
                                                v29[1] = 7M.b("\u00ba", (Object)v14, (Object)v28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43504)), (long)var5_5);
                                                v29[0] = var9_7;
                                                if (7M.b("M", (Object)v29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43505)), (long)var5_5) != false) break block52;
                                                v14 = var1_4;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43506)) <= var5_5 || var11_8 == null) break block54;
                                            }
                                            catch (2Q v30) {
                                                throw 7M.a(v30);
                                            }
                                            v20 = var3_3 - 1;
                                        }
                                        catch (2Q v31) {
                                            throw 7M.a(v31);
                                        }
                                    }
                                    try {
                                        v32 = new Object[4];
                                        v32[3] = var4_1;
                                        v32[2] = var7_6;
                                        v32[1] = var2_2;
                                        v32[0] = v20;
                                        v33 = new Object[2];
                                        v33[1] = 7M.b("\u00ba", (Object)v14, (Object)v32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43507)), (long)var5_5);
                                        v33[0] = var9_7;
                                        if (7M.b("M", (Object)v33, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43508)), (long)var5_5) != false) break block52;
                                        v14 = var1_4;
                                    }
                                    catch (2Q v34) {
                                        throw 7M.a(v34);
                                    }
                                }
                                try {
                                    try {
                                        v35 = var3_3 + 1;
                                        v36 = var2_2;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43509)) <= var5_5 || var11_8 == null) break block55;
                                        v37 = new Object[4];
                                        v37[3] = var4_1;
                                        v37[2] = var7_6;
                                        v37[1] = v36;
                                        v37[0] = v35;
                                        v38 = new Object[2];
                                        v38[1] = 7M.b("\u00ba", (Object)v14, (Object)v37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43510)), (long)var5_5);
                                        v38[0] = var9_7;
                                        if (7M.b("M", (Object)v38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43511)), (long)var5_5) != false) break block52;
                                    }
                                    catch (2Q v39) {
                                        throw 7M.a(v39);
                                    }
                                    v14 = var1_4;
                                    v35 = var3_3 - 1;
                                    v36 = var2_2;
                                }
                                catch (2Q v40) {
                                    throw 7M.a(v40);
                                }
                            }
                            try {
                                try {
                                    try {
                                        v41 = var11_8;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43512)) >= var5_5) {
                                            if (v41 == null) break block56;
                                            v42 = new Object[4];
                                            v42[3] = var4_1 + 1;
                                            v42[2] = var7_6;
                                            v42[1] = v36;
                                            v42[0] = v35;
                                            v43 = new Object[2];
                                            v43[1] = 7M.b("\u00ba", (Object)v14, (Object)v42, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43513)), (long)var5_5);
                                            v43[0] = var9_7;
                                            if (7M.b("M", (Object)v43, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43514)), (long)var5_5) != false) break block52;
                                        }
                                        ** GOTO lbl245
                                    }
                                    catch (2Q v44) {
                                        throw 7M.a(v44);
                                    }
                                    v14 = var1_4;
                                    if (var5_5 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43515)) || var11_8 == null) break block57;
                                }
                                catch (2Q v45) {
                                    throw 7M.a(v45);
                                }
                                v35 = var3_3 + 1;
                                v36 = var2_2;
                            }
                            catch (2Q v46) {
                                throw 7M.a(v46);
                            }
                        }
                        try {
                            v47 = new Object[4];
                            v47[3] = var4_1 + 1;
                            v41 = v47;
                            v47[2] = var7_6;
lbl245:
                            // 2 sources

                            v41[1] = v36;
                            v41[0] = v35;
                            v48 = new Object[2];
                            v48[1] = 7M.b("\u00ba", (Object)v14, (Object)v41, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43516)), (long)var5_5);
                            v48[0] = var9_7;
                            if (7M.b("M", (Object)v48, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43517)), (long)var5_5) != false) break block52;
                            v14 = var1_4;
                        }
                        catch (2Q v49) {
                            throw 7M.a(v49);
                        }
                    }
                    try {
                        try {
                            v50 = var3_3 - 1;
                            if (var5_5 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43518)) || var11_8 == null) break block58;
                            v51 = new Object[4];
                            v51[3] = var4_1 + 2;
                            v51[2] = var7_6;
                            v51[1] = var2_2;
                            v51[0] = v50;
                            v52 = new Object[2];
                            v52[1] = 7M.b("\u00ba", (Object)v14, (Object)v51, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43519)), (long)var5_5);
                            v52[0] = var9_7;
                            if (7M.b("M", (Object)v52, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43520)), (long)var5_5) != false) break block52;
                        }
                        catch (2Q v53) {
                            throw 7M.a(v53);
                        }
                        v14 = var1_4;
                        v50 = var3_3 + 1;
                    }
                    catch (2Q v54) {
                        throw 7M.a(v54);
                    }
                }
                try {
                    v55 = new Object[4];
                    v55[3] = var4_1 + 2;
                    v55[2] = var7_6;
                    v55[1] = var2_2;
                    v55[0] = v50;
                    v56 = new Object[2];
                    v56[1] = 7M.b("\u00ba", (Object)v14, (Object)v55, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43521)), (long)var5_5);
                    v56[0] = var9_7;
                    v57 /* !! */  = 7M.b("M", (Object)v56, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43522)), (long)var5_5);
                    if (var11_8 == null) break block59;
                    if (v57 /* !! */ ) break block52;
                }
                catch (2Q v58) {
                    throw 7M.a(v58);
                }
                v57 /* !! */  = true;
                break block59;
            }
            v57 /* !! */  = false;
        }
        return v57 /* !! */ ;
    }

    /*
     * Exception decompiling
     */
    public static boolean 0(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [33[DOLOOP]], but top level block is 35[DOLOOP]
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

    private static boolean 5(Object[] objectArray) {
        Object object;
        block14: {
            block12: {
                int n;
                int n2;
                int n3;
                6Z z;
                String[] stringArray;
                long l;
                long l2;
                long l3;
                block13: {
                    Object object2;
                    int n4;
                    int n5;
                    int n6;
                    6Z z2;
                    int n7;
                    block11: {
                        n7 = (Integer)objectArray[4];
                        int n8 = (Integer)objectArray[6];
                        z2 = (6Z)objectArray[0];
                        n6 = (Integer)objectArray[1];
                        l3 = (Long)objectArray[2];
                        n5 = (Integer)objectArray[5];
                        n4 = (Integer)objectArray[3];
                        long l4 = l3 = a ^ l3;
                        l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43556))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43557));
                        l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43558))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43559));
                        stringArray = 39.3();
                        try {
                            try {
                                try {
                                    object2 = n5;
                                    if (stringArray == null) break block11;
                                    if (object2 < n8) break block12;
                                }
                                catch (2Q q) {
                                    throw 7M.a(q);
                                }
                                z = z2;
                                n3 = n6;
                                n2 = n4;
                                n = n7;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43560)) >= l3 && stringArray != null) {
                                }
                                break block13;
                            }
                            catch (2Q q) {
                                throw 7M.a(q);
                            }
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] = n;
                            objectArray2[2] = l2;
                            objectArray2[1] = n2;
                            objectArray2[0] = n3;
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = 7M.b("\u00ba", (Object)z, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43561)), (long)l3);
                            objectArray3[0] = l;
                            object2 = 7M.b("M", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43562)), (long)l3);
                        }
                        catch (2Q q) {
                            throw 7M.a(q);
                        }
                    }
                    try {
                        if (object2 == 0) break block12;
                        z = z2;
                        n3 = n6;
                        n2 = n4 - n5 - 1;
                        n = n7;
                    }
                    catch (2Q q) {
                        throw 7M.a(q);
                    }
                }
                try {
                    Object[] objectArray4 = new Object[4];
                    objectArray4[3] = n;
                    objectArray4[2] = l2;
                    objectArray4[1] = n2;
                    objectArray4[0] = n3;
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = 7M.b("\u00ba", (Object)z, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43563)), (long)l3);
                    objectArray5[0] = l;
                    object = 7M.b("M", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43564)), (long)l3);
                    if (stringArray == null) break block14;
                    if (object) break block12;
                }
                catch (2Q q) {
                    throw 7M.a(q);
                }
                object = 1;
                break block14;
            }
            object = false;
        }
        return object;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = new Object[35];
        f = new String[35];
        7M.a();
        d = new HashMap(13);
        long l = a ^ 0x116136D0AC30L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "S\f\u00afv\u009dl\u0081\u00f4\u00c9C\u0017\u00f8\"3\u00ae9";
        int n2 = "S\f\u00afv\u009dl\u0081\u00f4\u00c9C\u0017\u00f8\"3\u00ae9".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        b = lArray;
        c = new Integer[2];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43565))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7M.class, 5158));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26378)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26379)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26380), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7M.class, 5159))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7M.class, 5160))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7M.class, 5161))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7M.class, 5162));
            7M.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 7M.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26381)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26382)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26383)) + methodType.toString(), exception);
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
            case 0 -> 30;
            case 1 -> 10;
            case 2 -> 51;
            case 3 -> 55;
            case 4 -> 26;
            case 5 -> 33;
            case 6 -> 28;
            case 7 -> 3;
            case 8 -> 54;
            case 9 -> 34;
            case 10 -> 1;
            case 11 -> 62;
            case 12 -> 5;
            case 13 -> 11;
            case 14 -> 47;
            case 15 -> 2;
            case 16 -> 45;
            case 17 -> 59;
            case 18 -> 32;
            case 19 -> 7;
            case 20 -> 46;
            case 21 -> 61;
            case 22 -> 16;
            case 23 -> 17;
            case 24 -> 41;
            case 25 -> 23;
            case 26 -> 42;
            case 27 -> 18;
            case 28 -> 50;
            case 29 -> 31;
            case 30 -> 53;
            case 31 -> 44;
            case 32 -> 40;
            case 33 -> 57;
            case 34 -> 36;
            case 35 -> 37;
            case 36 -> 27;
            case 37 -> 48;
            case 38 -> 12;
            case 39 -> 13;
            case 40 -> 49;
            case 41 -> 0;
            case 42 -> 29;
            case 43 -> 14;
            case 44 -> 24;
            case 45 -> 63;
            case 46 -> 19;
            case 47 -> 56;
            case 48 -> 60;
            case 49 -> 20;
            case 50 -> 52;
            case 51 -> 35;
            case 52 -> 6;
            case 53 -> 4;
            case 54 -> 22;
            case 55 -> 38;
            case 56 -> 8;
            case 57 -> 21;
            case 58 -> 9;
            case 59 -> 25;
            case 60 -> 39;
            case 61 -> 43;
            case 62 -> 15;
            default -> 58;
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
        7M.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26384);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26385);
        objectArray[2] = Boolean.TYPE;
        7M.f[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26386);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26387);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26388);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26389);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26390);
        objectArray[7] = Integer.TYPE;
        7M.f[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26391);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26392);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26393);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26394);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26395);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26396);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26397);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26398);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26399);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26400);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26401);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26402);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26403);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26404);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26405);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26406);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26407);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26408);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26409);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26410);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26411);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26412);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26413);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26414);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26415);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26416);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26417);
        Object[] objectArray2 = objectArray;
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26418);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 7M.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                7M.e[n] = clazz = Class.forName(f[n]);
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
        Field field = 7M.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 7M.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 7M.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 7M.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 7M.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 7M.a(clazz3, string2, clazz2)) != null) {
                    7M.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 7M.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        7M.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26419))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 7M.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43566), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26420)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 7M.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 7M.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 7M.a(l, l2);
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
                clazz3 = 7M.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 7M.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 7M.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        7M.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26421))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 7M.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43567), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 7M.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        7M.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26422))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 7M.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7M.class, 43568), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26423)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26424));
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
            if (c == '\u00eb' || c == 'R' || c == 's' || c == 'f') {
                field = 7M.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00eb' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'R' ? lookup.findSetter(clazz, string2, clazz2) : (c == 's' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 7M.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ba' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'M' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26425)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26426)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26427)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 7M.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26428)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26429)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7M.class, 26430)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(7M.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(7M.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

