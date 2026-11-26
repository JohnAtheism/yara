/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.1Z;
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
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 0W {
    private static final long a = dev.krypton.d.a(5835195431102942103L, 3856095344124639885L, MethodHandles.lookup().lookupClass()).a(9617146297298L);
    private static final long b;
    private static final Object[] c;
    private static final String[] d;
    private static transient /* synthetic */ String yNPCcsbAXM = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 0W() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static List 4(Object[] objectArray) {
        CallSite callSite;
        ArrayList arrayList;
        int n;
        long l;
        double d2;
        String string;
        long l2;
        block24: {
            Object object;
            block25: {
                block23: {
                    String string2;
                    block22: {
                        l2 = (Long)objectArray[1];
                        string = (String)objectArray[0];
                        d2 = (Double)objectArray[2];
                        l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1060))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1061));
                        n = 1Z.0();
                        arrayList = new ArrayList();
                        try {
                            string2 = string;
                            if (n != 0) break block22;
                            if (string2 == null) return arrayList;
                        }
                        catch (2Q q) {
                            throw 0W.a(q);
                        }
                        string2 = string;
                    }
                    try {
                        try {
                            object = 0W.a("\u00c4", string2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1062)), (long)l2);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1063)) <= l2 || n != 0) break block23;
                            if (object != false) return arrayList;
                        }
                        catch (2Q q) {
                            throw 0W.a(q);
                        }
                        double d3 = d2 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 0W.class, 40));
                        object = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                    }
                    catch (2Q q) {
                        throw 0W.a(q);
                    }
                }
                try {
                    try {
                        if (n != 0) break block24;
                        if (object > 0) break block25;
                        return arrayList;
                    }
                    catch (2Q q) {
                        throw 0W.a(q);
                    }
                }
                catch (2Q q) {
                    throw 0W.a(q);
                }
            }
            object = callSite = (Object)false;
        }
        while (callSite <= 0W.a("\u00c4", string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1064)), (long)l2)) {
            block30: {
                CallSite callSite2;
                Object object;
                CallSite callSite3;
                block31: {
                    CallSite callSite4;
                    CallSite callSite5;
                    block28: {
                        CallSite callSite6;
                        block29: {
                            block27: {
                                CallSite callSite7;
                                block26: {
                                    callSite5 = 0W.a("\u00c4", string, (int)((int)b), (int)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1065)), (long)l2);
                                    try {
                                        try {
                                            callSite7 = callSite5;
                                            if (n != 0) break block26;
                                            if (callSite7 >= 0) break block27;
                                        }
                                        catch (2Q q) {
                                            throw 0W.a(q);
                                        }
                                        callSite7 = 0W.a("\u00c4", string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1066)), (long)l2);
                                    }
                                    catch (2Q q) {
                                        throw 0W.a(q);
                                    }
                                }
                                callSite5 = callSite7;
                            }
                            callSite6 = 0W.a("\u00c4", string, (int)callSite, (int)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1067)), (long)l2);
                            try {
                                callSite4 = callSite6;
                                if (n != 0) break block28;
                                if (0W.a("\u00c4", (Object)callSite4, (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 858)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1068)), (long)l2) == false) break block29;
                            }
                            catch (2Q q) {
                                throw 0W.a(q);
                            }
                            callSite6 = 0W.a("\u00c4", (Object)callSite6, (int)0, (int)(0W.a("\u00c4", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1069)), (long)l2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1070)), (long)l2);
                        }
                        callSite4 = 0W.a("\u00c4", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1071)), (long)l2);
                    }
                    ArrayList arrayList2 = arrayList;
                    double d4 = d2;
                    CallSite callSite8 = callSite4;
                    try {
                        try {
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] = arrayList2;
                            objectArray2[2] = d4;
                            objectArray2[1] = callSite8;
                            objectArray2[0] = l;
                            0W.a("K", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1072)), (long)l2);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1073)) <= l2) break block30;
                            callSite3 = callSite5;
                            if (n != 0) break block30;
                            object = 0W.a("\u00c4", string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1074)), (long)l2);
                            if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1075))) break block31;
                            if (callSite3 == object) {
                                return arrayList;
                            }
                        }
                        catch (2Q q) {
                            throw 0W.a(q);
                        }
                    }
                    catch (2Q q) {
                        throw 0W.a(q);
                    }
                    callSite2 = callSite5;
                    object = true;
                }
                callSite3 = callSite = callSite2 + object;
            }
            if (n == 0) continue;
        }
        return arrayList;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static void 4(Object[] var0) {
        block27: {
            block28: {
                var4_1 = (String)var0[1];
                var3_2 = (List)var0[3];
                var1_3 = (Long)var0[0];
                var5_4 = (Double)var0[2];
                v0 = var1_3 = 0W.a ^ var1_3;
                var7_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1076))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1077));
                var9_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1078))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1079));
                var11_7 = 1Z.0();
                try {
                    try {
                        v1 = var4_1;
                        if (var11_7 != 0) break block27;
                        if (0W.a("\u00c4", v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1080)), (long)var1_3) == false) break block28;
                    }
                    catch (2Q v2) {
                        throw 0W.a(v2);
                    }
                    0W.a("\u00c4", (Object)var3_2, (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 859)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1081)), (long)var1_3);
                    return;
                }
                catch (2Q v3) {
                    throw 0W.a(v3);
                }
            }
            v1 = var4_1;
        }
        var12_8 = v1;
        v4 = new Object[1];
        v4[0] = var7_5;
        var13_9 = 0W.a("K", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1082)), (long)var1_3);
        while (0W.a("\u00c4", (Object)var12_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1083)), (long)var1_3) == false) {
            block38: {
                block39: {
                    block36: {
                        block37: {
                            block31: {
                                block29: {
                                    try {
                                        block30: {
                                            try {
                                                try {
                                                    v5 = new Object[2];
                                                    v5[1] = var12_8;
                                                    v5[0] = var9_6;
                                                    cfr_temp_0 = 0W.a("\u00c4", (Object)var13_9, (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1084)), (long)var1_3) - var5_4;
                                                    v6 /* !! */  = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                                                    if (var11_7 != 0) break block29;
                                                    if (v6 /* !! */  > 0) break block30;
                                                }
                                                catch (2Q v7) {
                                                    throw 0W.a(v7);
                                                }
                                                0W.a("\u00c4", (Object)var3_2, (Object)var12_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1085)), (long)var1_3);
                                                if (var11_7 == 0) break;
                                            }
                                            catch (2Q v8) {
                                                throw 0W.a(v8);
                                            }
                                        }
lbl54:
                                        // 2 sources

                                        while (true) {
                                            v6 /* !! */  = 0;
                                            break;
                                        }
                                    }
                                    catch (2Q v9) {
                                        throw 0W.a(v9);
                                    }
                                }
                                var14_10 /* !! */  = v6 /* !! */ ;
                                var15_11 = -1;
                                while (var14_10 /* !! */  < 0W.a("\u00c4", (Object)var12_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1086)), (long)var1_3)) {
                                    block34: {
                                        block35: {
                                            block32: {
                                                block33: {
                                                    v10 /* !! */  = (int)0W.a("\u00c4", (Object)var12_8, (int)var14_10 /* !! */ , (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1087)), (long)var1_3);
                                                    if (var1_3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1088)) || var11_7 != 0) break block31;
                                                    var16_12 /* !! */  = v10 /* !! */ ;
                                                    try {
                                                        try {
                                                            try {
                                                                v11 = new Object[2];
                                                                v11[1] = 0W.a("\u00c4", (Object)var12_8, (int)0, (int)var16_12 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1089)), (long)var1_3);
                                                                v11[0] = var9_6;
                                                                cfr_temp_1 = 0W.a("\u00c4", (Object)var13_9, (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1090)), (long)var1_3) - var5_4;
                                                                v12 /* !! */  = cfr_temp_1 == 0 ? 0 : (cfr_temp_1 > 0 ? 1 : -1);
                                                                if (var11_7 != 0) break block32;
                                                                if (v12 /* !! */  <= 0) break block33;
                                                            }
                                                            catch (2Q v13) {
                                                                throw 0W.a(v13);
                                                            }
                                                            v12 /* !! */  = (reference)var14_10 /* !! */ ;
                                                            if (var11_7 != 0) break block32;
                                                        }
                                                        catch (2Q v14) {
                                                            throw 0W.a(v14);
                                                        }
                                                        if (v12 /* !! */  <= 0) break block33;
                                                    }
                                                    catch (2Q v15) {
                                                        throw 0W.a(v15);
                                                    }
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1091)) > var1_3) break;
                                                }
                                                try {
                                                    v16 /* !! */  = (int)0W.a("\u00c4", (Object)var12_8, (int)var14_10 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1092)), (long)var1_3);
                                                    if (var1_3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1093))) break block34;
                                                    if (var11_7 != 0) break block35;
                                                    v12 /* !! */  = 0W.a("K", (int)v16 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1094)), (long)var1_3);
                                                }
                                                catch (2Q v17) {
                                                    throw 0W.a(v17);
                                                }
                                            }
                                            if (v12 /* !! */  != false) {
                                                var15_11 = var14_10 /* !! */ ;
                                            }
                                            v18 /* !! */  = var16_12 /* !! */ ;
                                        }
                                        var14_10 /* !! */  = v18 /* !! */ ;
                                        v16 /* !! */  = var11_7;
                                    }
                                    if (v16 /* !! */  == 0) continue;
                                }
                                if (var1_3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1095))) break block38;
                                v10 /* !! */  = var15_11;
                            }
                            try {
                                v19 = var11_7;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1096)) >= var1_3) {
                                    if (v19 != 0) break block36;
                                    if (v10 /* !! */  <= 0) break block37;
                                }
                                ** GOTO lbl127
                            }
                            catch (2Q v20) {
                                throw 0W.a(v20);
                            }
                            var14_10 /* !! */  = var15_11;
                        }
                        v10 /* !! */  = var14_10 /* !! */ ;
                    }
                    try {
                        v19 = var11_7;
lbl127:
                        // 2 sources

                        if (v19 != 0) break block38;
                        if (v10 /* !! */  != 0) break block39;
                    }
                    catch (2Q v21) {
                        throw 0W.a(v21);
                    }
                    var14_10 /* !! */  = (int)0W.a("\u00c4", (Object)var12_8, (int)0, (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1097)), (long)var1_3);
                }
                v10 /* !! */  = (int)0W.a("\u00c4", (Object)var3_2, (Object)0W.a("\u00c4", (Object)0W.a("\u00c4", (Object)var12_8, (int)0, (int)var14_10 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1098)), (long)var1_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1099)), (long)var1_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1100)), (long)var1_3);
            }
            var12_8 = 0W.a("\u00c4", (Object)0W.a("\u00c4", (Object)var12_8, (int)var14_10 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1101)), (long)var1_3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1102)), (long)var1_3);
            if (var11_7 == 0) continue;
        }
        ** while (var1_3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1103)))
lbl139:
        // 1 sources

    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = new Object[30];
        d = new String[30];
        0W.a();
        long l = a ^ 0x3AB122A7BA39L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 6363048443723671998L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 60;
            case 1 -> 33;
            case 2 -> 27;
            case 3 -> 12;
            case 4 -> 31;
            case 5 -> 52;
            case 6 -> 50;
            case 7 -> 24;
            case 8 -> 41;
            case 9 -> 53;
            case 10 -> 30;
            case 11 -> 45;
            case 12 -> 13;
            case 13 -> 61;
            case 14 -> 19;
            case 15 -> 32;
            case 16 -> 8;
            case 17 -> 23;
            case 18 -> 5;
            case 19 -> 49;
            case 20 -> 15;
            case 21 -> 14;
            case 22 -> 39;
            case 23 -> 59;
            case 24 -> 11;
            case 25 -> 18;
            case 26 -> 26;
            case 27 -> 6;
            case 28 -> 55;
            case 29 -> 36;
            case 30 -> 54;
            case 31 -> 3;
            case 32 -> 43;
            case 33 -> 0;
            case 34 -> 9;
            case 35 -> 38;
            case 36 -> 34;
            case 37 -> 10;
            case 38 -> 29;
            case 39 -> 21;
            case 40 -> 16;
            case 41 -> 7;
            case 42 -> 58;
            case 43 -> 42;
            case 44 -> 47;
            case 45 -> 1;
            case 46 -> 48;
            case 47 -> 40;
            case 48 -> 51;
            case 49 -> 22;
            case 50 -> 17;
            case 51 -> 56;
            case 52 -> 4;
            case 53 -> 25;
            case 54 -> 35;
            case 55 -> 37;
            case 56 -> 20;
            case 57 -> 63;
            case 58 -> 44;
            case 59 -> 57;
            case 60 -> 2;
            case 61 -> 46;
            case 62 -> 62;
            default -> 28;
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
        0W.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 860);
        objectArray[1] = Boolean.TYPE;
        0W.d[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 861);
        objectArray[2] = Integer.TYPE;
        0W.d[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 862);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 863);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 864);
        objectArray[5] = Void.TYPE;
        0W.d[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 865);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 866);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 867);
        objectArray[8] = Double.TYPE;
        0W.d[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 868);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 869);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 870);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 871);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 872);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 873);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 874);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 875);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 876);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 877);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 878);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 879);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 880);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 881);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 882);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 883);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 884);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 885);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 886);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 887);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 888);
        Object[] objectArray2 = objectArray;
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 889);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 0W.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                0W.c[n] = clazz = Class.forName(d[n]);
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
        Field field = 0W.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 0W.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 0W.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = 0W.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 0W.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 0W.a(clazz3, string2, clazz2)) != null) {
                    0W.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 0W.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        0W.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 890))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 0W.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1104), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 891)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 0W.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 0W.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 0W.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = 0W.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 0W.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 0W.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        0W.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 892))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 0W.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1105), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 0W.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        0W.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 893))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 0W.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0W.class, 1106), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 894)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 895));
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
            if (c == 'V' || c == 'H' || c == '\u00ce' || c == '\u00e1') {
                field = 0W.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'V' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 0W.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c4' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'K' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 896)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 897)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 898)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 0W.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 899)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 900)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0W.class, 901)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(0W.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

